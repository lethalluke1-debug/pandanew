package com.lethalauction.m;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Client-side Twitch live check + avatar. The worker only reports what its
 * server-side scrape saw, which is often stale, so Twitch channels can show as
 * offline while actually live. This runs on the player's own PC using Twitch's
 * public GraphQL endpoint (the well-known public web Client-ID, unauthenticated),
 * which answers live status, viewer count, title and the channel avatar. Results
 * are cached ~45s and refreshed off-thread.
 */
public final class K81 {
    private static final HttpClient HTTP = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10L))
        .build();
    // Public web Client-ID used by twitch.tv itself; valid for unauthenticated GQL reads.
    private static final String CLIENT_ID = "kimne78kx3ncx6brgo4mv6wki5h1ko";
    private static final long FRESH_MS = 45000L;

    public static final class Result {
        public final boolean live;
        public final int viewers;
        public final String title, avatar;
        final long at;
        Result(boolean live, int viewers, String title, String avatar) {
            this.live = live;
            this.viewers = viewers;
            this.title = title == null ? "" : title;
            this.avatar = avatar == null ? "" : avatar;
            this.at = System.currentTimeMillis();
        }
    }

    private static final ConcurrentHashMap<String, Result> CACHE = new ConcurrentHashMap<>();
    private static final Set<String> INFLIGHT = ConcurrentHashMap.newKeySet();

    private K81() {}

    public static Result get(String handle) {
        String h = key(handle);
        if (h.isEmpty()) return null;
        Result r = CACHE.get(h);
        if (r == null || System.currentTimeMillis() - r.at > FRESH_MS) refresh(h);
        return r;
    }

    public static String avatar(String handle) {
        Result r = get(handle);
        return r != null && !r.avatar.isEmpty() ? r.avatar : null;
    }

    private static String key(String handle) {
        return handle == null ? "" : handle.trim().replaceFirst("^@", "").toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_]", "");
    }

    private static void refresh(String h) {
        if (!INFLIGHT.add(h)) return;
        Thread t = new Thread(() -> {
            try { Result r = check(h); if (r != null) CACHE.put(h, r); }
            catch (Throwable ignored) {}
            finally { INFLIGHT.remove(h); }
        }, "lethal-twitch-live");
        t.setDaemon(true);
        t.start();
    }

    private static Result check(String login) {
        // Plain (non-persisted) GraphQL query so it doesn't depend on rotating query hashes.
        String query = "query($login:String!){user(login:$login){profileImageURL(width:150) stream{id type title viewersCount}}}";
        String body = "{\"query\":" + jsonStr(query) + ",\"variables\":{\"login\":" + jsonStr(login) + "}}";
        try {
            HttpRequest req = HttpRequest.newBuilder(URI.create("https://gql.twitch.tv/gql"))
                .timeout(Duration.ofSeconds(12L))
                .header("Client-ID", CLIENT_ID)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
            HttpResponse<String> res = HTTP.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() != 200) return null;
            JsonObject root = JsonParser.parseString(res.body()).getAsJsonObject();
            JsonObject data = root.has("data") && root.get("data").isJsonObject() ? root.getAsJsonObject("data") : null;
            if (data == null) return null;
            JsonElement ue = data.get("user");
            if (ue == null || ue.isJsonNull()) return new Result(false, 0, "", "");
            JsonObject user = ue.getAsJsonObject();
            String avatar = user.has("profileImageURL") && !user.get("profileImageURL").isJsonNull()
                ? user.get("profileImageURL").getAsString() : "";
            JsonElement se = user.get("stream");
            if (se == null || se.isJsonNull()) return new Result(false, 0, "", avatar);
            JsonObject stream = se.getAsJsonObject();
            String type = stream.has("type") && !stream.get("type").isJsonNull() ? stream.get("type").getAsString() : "";
            boolean live = "live".equalsIgnoreCase(type);
            int viewers = stream.has("viewersCount") && !stream.get("viewersCount").isJsonNull() ? stream.get("viewersCount").getAsInt() : 0;
            String title = stream.has("title") && !stream.get("title").isJsonNull() ? stream.get("title").getAsString() : "";
            return new Result(live, viewers, title, avatar);
        } catch (Throwable t) {
            return null;
        }
    }

    private static String jsonStr(String s) {
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
                    else sb.append(c);
            }
        }
        return sb.append('"').toString();
    }
}

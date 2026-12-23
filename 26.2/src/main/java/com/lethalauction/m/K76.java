/*
 * Lethal Client — Live Streams data fetcher.
 * Polls the worker's /api/streams (cached server-side) off-thread and exposes the result
 * for the Live Streams tab. Self-throttles; safe to poke every frame while the tab is open.
 */
package com.lethalauction.m;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public final class K76 {
    public static final class Stream {
        public final String uuid, name, handle, url, title, thumb, avatar;
        public final int platform; // 0 = twitch, 1 = youtube
        public final boolean live;
        public final int viewers;
        Stream(String uuid, String name, String handle, String url, String title, String thumb, String avatar, int platform, boolean live, int viewers) {
            this.uuid = uuid;
            this.name = name;
            this.handle = handle;
            this.url = url;
            this.title = title;
            this.thumb = thumb;
            this.avatar = avatar;
            this.platform = platform;
            this.live = live;
            this.viewers = viewers;
        }
    }

    private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();
    private static volatile List<Stream> STREAMS = new ArrayList<Stream>();
    private static volatile long updated = 0L;
    private static volatile boolean polling = false;
    private static volatile boolean everTried = false;
    private static long lastPoll = 0L;

    private K76() {
    }

    public static List<Stream> streams() {
        return STREAMS;
    }

    // Like streams(), but YouTube entries are corrected by a client-side live check
    // (K80), which runs on the player's own PC where YouTube answers normally. This
    // fixes creators the worker wrongly reports offline. Non-blocking: reads K80's
    // cache and schedules refreshes. Call this from the Live Streams tab each frame.
    public static List<Stream> streamsLive() {
        List<Stream> src = STREAMS;
        ArrayList<Stream> out = new ArrayList<Stream>(src.size());
        for (Stream s : src) {
            if (s.handle == null || s.handle.isEmpty()) { out.add(s); continue; }
            if (s.platform == 1) {
                K80.Result r = K80.get(s.handle);
                if (r == null) { out.add(s); continue; } // not checked yet: keep worker's value
                boolean live = r.live;
                String url = live && !r.videoId.isEmpty() ? "https://www.youtube.com/watch?v=" + r.videoId : s.url;
                String title = live && !r.title.isEmpty() ? r.title : s.title;
                String thumb = live && !r.thumb.isEmpty() ? r.thumb : (live ? s.thumb : "");
                int viewers = live ? (r.viewers > 0 ? r.viewers : s.viewers) : 0;
                out.add(new Stream(s.uuid, s.name, s.handle, url, title, thumb, s.avatar, 1, live, viewers));
            } else {
                // Twitch: correct live status client-side (worker value is often stale).
                K81.Result r = K81.get(s.handle);
                if (r == null) { out.add(s); continue; } // not checked yet: keep worker's value
                boolean live = r.live;
                String title = live && !r.title.isEmpty() ? r.title : s.title;
                String avatar = !s.avatar.isEmpty() ? s.avatar : r.avatar;
                int viewers = live ? (r.viewers > 0 ? r.viewers : s.viewers) : 0;
                out.add(new Stream(s.uuid, s.name, s.handle, s.url, title, s.thumb, avatar, 0, live, viewers));
            }
        }
        return out;
    }

    public static long updatedAt() {
        return updated;
    }

    public static boolean everTried() {
        return everTried;
    }

    // Poke each frame while the Live Streams tab is open; refreshes at most ~every 45s.
    public static void ensureFresh() {
        long now = System.currentTimeMillis();
        if (polling || now - lastPoll < 45000L) return;
        lastPoll = now;
        polling = true;
        Thread th = new Thread(K76::poll, "lethal-streams");
        th.setDaemon(true);
        th.start();
    }

    private static void poll() {
        try {
            String base = serverBase();
            if (base == null) return;
            HttpRequest req = HttpRequest.newBuilder(URI.create(base + "/api/streams"))
                .timeout(Duration.ofSeconds(10L)).GET().build();
            HttpResponse<String> res = HTTP.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() / 100 == 2) {
                JsonObject o = JsonParser.parseString(res.body()).getAsJsonObject();
                ArrayList<Stream> list = new ArrayList<Stream>();
                if (o.has("streams") && o.get("streams").isJsonArray()) {
                    JsonArray arr = o.getAsJsonArray("streams");
                    for (JsonElement el : arr) {
                        if (!el.isJsonObject()) continue;
                        JsonObject s = el.getAsJsonObject();
                        list.add(new Stream(
                            str(s, "uuid"), str(s, "name"), str(s, "handle"), str(s, "url"),
                            str(s, "title"), str(s, "thumb"), str(s, "avatar"),
                            "youtube".equalsIgnoreCase(str(s, "platform")) ? 1 : 0,
                            s.has("live") && !s.get("live").isJsonNull() && s.get("live").getAsBoolean(),
                            s.has("viewers") && !s.get("viewers").isJsonNull() ? s.get("viewers").getAsInt() : 0));
                    }
                }
                STREAMS = list;
                updated = o.has("updated") && !o.get("updated").isJsonNull() ? o.get("updated").getAsLong() : System.currentTimeMillis();
            }
        } catch (Exception ignored) {
        } finally {
            everTried = true;
            polling = false;
        }
    }

    private static String str(JsonObject o, String k) {
        return o.has(k) && !o.get(k).isJsonNull() ? o.get(k).getAsString() : "";
    }

    private static String serverBase() {
        String override = System.getProperty("lethalauction.licenseServer");
        if (override != null && !override.isBlank()) return override.replaceAll("/+$", "");
        try (InputStream in = K76.class.getResourceAsStream("/assets/lethalauction/license.json");){
            if (in == null) return null;
            JsonObject o = JsonParser.parseString(new String(in.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
            String url = o.has("server") ? o.get("server").getAsString().trim().replaceAll("/+$", "") : "";
            return url.startsWith("http") && !url.contains("CHANGE-ME") ? url : null;
        } catch (Exception e) {
            return null;
        }
    }
}

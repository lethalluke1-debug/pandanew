package com.lethalauction.m;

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
 * Client-side YouTube live check. The worker's server-side detection sometimes
 * reads a live channel as offline (YouTube serves the Cloudflare IP a bot/consent
 * page). This runs on the player's own PC, where YouTube answers normally, by
 * reading the channel's /live page directly. Results are cached ~60s and
 * refreshed off-thread, so the Live Streams tab can trust it over the worker.
 */
public final class K80 {
    private static final HttpClient HTTP = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10L))
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build();
    private static final String UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static final long FRESH_MS = 60000L;

    public static final class Result {
        public final boolean live;
        public final String videoId, title, thumb;
        public final int viewers;
        final long at;
        Result(boolean live, String videoId, String title, String thumb, int viewers) {
            this.live = live; this.videoId = videoId; this.title = title; this.thumb = thumb; this.viewers = viewers;
            this.at = System.currentTimeMillis();
        }
    }

    private static final ConcurrentHashMap<String, Result> CACHE = new ConcurrentHashMap<String, Result>();
    private static final Set<String> INFLIGHT = ConcurrentHashMap.newKeySet();

    /** Non-blocking: returns the cached result (may be null the first time) and
     *  schedules a background refresh when stale. Safe to call every frame. */
    public static Result get(String handle) {
        String h = key(handle);
        if (h.isEmpty()) return null;
        Result r = CACHE.get(h);
        if (r == null || System.currentTimeMillis() - r.at > FRESH_MS) refresh(h);
        return r;
    }

    private static String key(String handle) {
        return handle == null ? "" : handle.trim().replaceFirst("^@", "").toLowerCase(Locale.ROOT);
    }

    private static void refresh(String h) {
        if (!INFLIGHT.add(h)) return;
        Thread t = new Thread(() -> {
            try { CACHE.put(h, check(h)); }
            catch (Throwable ignored) {}
            finally { INFLIGHT.remove(h); }
        }, "lethal-yt-live");
        t.setDaemon(true);
        t.start();
    }

    private static Result check(String handle) {
        String html = fetch("https://www.youtube.com/@" + handle + "/live");
        if (html == null) return new Result(false, "", "", "", 0);

        String videoId = "", title = "";
        boolean live = false;
        String pr = extractJsonObject(html, "ytInitialPlayerResponse");
        if (pr != null) {
            try {
                JsonObject o = JsonParser.parseString(pr).getAsJsonObject();
                JsonObject vd = o.has("videoDetails") ? o.getAsJsonObject("videoDetails") : null;
                String status = o.has("playabilityStatus") && o.getAsJsonObject("playabilityStatus").has("status")
                    ? o.getAsJsonObject("playabilityStatus").get("status").getAsString() : "";
                if (vd != null && vd.has("isLive") && vd.get("isLive").getAsBoolean() && "OK".equals(status)) {
                    live = true;
                    videoId = vd.has("videoId") ? vd.get("videoId").getAsString() : "";
                    title = vd.has("title") ? vd.get("title").getAsString() : "";
                }
            } catch (Throwable ignored) {}
        }
        if (!live) {
            // fallback: /live resolved to a watch page (canonical) only when live
            String canon = extractString(html, "<link rel=\"canonical\" href=\"https://www.youtube.com/watch?v=");
            if (canon != null) { int q = canon.indexOf('"'); videoId = q < 0 ? canon : canon.substring(0, q); live = !videoId.isEmpty(); }
        }
        if (!live) return new Result(false, "", "", "", 0);

        int viewers = 0;
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("\"(?:originalViewCount|concurrentViewers)\":\"(\\d+)\"").matcher(html);
        if (m.find()) { try { viewers = Integer.parseInt(m.group(1)); } catch (NumberFormatException ignored) {} }
        if (viewers == 0) {
            java.util.regex.Matcher m2 = java.util.regex.Pattern.compile("([\\d,]+) watching now").matcher(html);
            if (m2.find()) { try { viewers = Integer.parseInt(m2.group(1).replace(",", "")); } catch (NumberFormatException ignored) {} }
        }
        String thumb = videoId.isEmpty() ? "" : "https://i.ytimg.com/vi/" + videoId + "/hqdefault_live.jpg";
        return new Result(true, videoId, title, thumb, viewers);
    }

    private static String fetch(String url) {
        try {
            HttpRequest req = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(15L))
                .header("User-Agent", UA)
                .header("Accept-Language", "en-US,en;q=0.9")
                .header("Cookie", "CONSENT=YES+1; SOCS=CAI")
                .GET().build();
            HttpResponse<String> res = HTTP.send(req, HttpResponse.BodyHandlers.ofString());
            return res.statusCode() == 200 ? res.body() : null;
        } catch (Throwable t) { return null; }
    }

    private static String extractString(String html, String marker) {
        int i = html.indexOf(marker);
        if (i < 0) return null;
        int start = i + marker.length();
        StringBuilder b = new StringBuilder();
        for (int j = start; j < html.length(); ++j) {
            char c = html.charAt(j);
            if (c == '\\') { if (j + 1 < html.length()) { b.append(html.charAt(j + 1)); j++; } continue; }
            if (c == '"') break;
            b.append(c);
        }
        return b.toString();
    }

    private static String extractJsonObject(String html, String name) {
        int i = html.indexOf(name + " = {");
        int open;
        if (i >= 0) open = html.indexOf('{', i);
        else { i = html.indexOf("\"" + name + "\":{"); if (i < 0) return null; open = html.indexOf('{', i); }
        if (open < 0) return null;
        int depth = 0; boolean inStr = false;
        for (int j = open; j < html.length(); ++j) {
            char c = html.charAt(j);
            if (inStr) { if (c == '\\') j++; else if (c == '"') inStr = false; continue; }
            if (c == '"') inStr = true;
            else if (c == '{') depth++;
            else if (c == '}') { depth--; if (depth == 0) return html.substring(open, j + 1); }
        }
        return null;
    }

    private K80() {}
}

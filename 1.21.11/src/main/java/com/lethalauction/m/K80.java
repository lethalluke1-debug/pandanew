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
        // live storyboard (grid of recent frames) for the current-frame preview; sbBase null if unavailable
        final String sbBase, sbSig;
        final int sbCols, sbRows;
        final long sbIntervalMs, sbStartMs;
        Result(boolean live, String videoId, String title, String thumb, int viewers) {
            this(live, videoId, title, thumb, viewers, null, null, 0, 0, 0L, 0L);
        }
        Result(boolean live, String videoId, String title, String thumb, int viewers,
               String sbBase, String sbSig, int sbCols, int sbRows, long sbIntervalMs, long sbStartMs) {
            this.live = live; this.videoId = videoId; this.title = title; this.thumb = thumb; this.viewers = viewers;
            this.sbBase = sbBase; this.sbSig = sbSig; this.sbCols = sbCols; this.sbRows = sbRows;
            this.sbIntervalMs = sbIntervalMs; this.sbStartMs = sbStartMs;
            this.at = System.currentTimeMillis();
        }
    }

    // A single current-frame tile request: which tile of which sprite image is "now".
    public static final class Frame {
        public final String url; public final int cols, rows, tile;
        Frame(String url, int cols, int rows, int tile) { this.url = url; this.cols = cols; this.rows = rows; this.tile = tile; }
    }

    // The current live frame for a handle, as a storyboard sprite URL + which tile to crop.
    // Null when not live, when no storyboard is available, or when the start time is unknown.
    public static Frame liveFrame(String handle) {
        Result r = get(handle);
        if (r == null || !r.live || r.sbBase == null || r.sbStartMs <= 0L || r.sbIntervalMs <= 0L || r.sbCols <= 0 || r.sbRows <= 0) {
            return null;
        }
        long elapsed = System.currentTimeMillis() - r.sbStartMs;
        if (elapsed < 0L) return null;
        long frame = elapsed / r.sbIntervalMs;
        int per = r.sbCols * r.sbRows;
        long sprite = frame / (long) per;
        int tile = (int) (frame % (long) per);
        String url = r.sbBase.replace("$M", Long.toString(sprite));
        if (r.sbSig != null && !r.sbSig.isEmpty() && !url.contains("sigh=")) {
            url = url + (url.contains("?") ? "&" : "?") + "sigh=" + r.sbSig;
        }
        return new Frame(url, r.sbCols, r.sbRows, tile);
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

    // Channel avatar (works even when offline): scraped once from the channel page, then cached.
    private static final java.util.Map<String, String> AVATARS = new java.util.concurrent.ConcurrentHashMap<>();
    private static final java.util.Set<String> AV_INFLIGHT = java.util.concurrent.ConcurrentHashMap.newKeySet();

    public static String avatar(String handle) {
        String h = key(handle);
        if (h.isEmpty()) return null;
        String v = AVATARS.get(h);
        if (v != null) return v.isEmpty() ? null : v;
        if (AV_INFLIGHT.add(h)) {
            Thread t = new Thread(() -> {
                try {
                    String html = fetch("https://www.youtube.com/@" + h);
                    String url = html == null ? null : extractAvatar(html);
                    AVATARS.put(h, url == null ? "" : url);
                } catch (Throwable ignored) { AVATARS.put(h, ""); }
                finally { AV_INFLIGHT.remove(h); }
            }, "lethal-yt-avatar");
            t.setDaemon(true);
            t.start();
        }
        return null;
    }

    private static String extractAvatar(String html) {
        // Try the embedded channel-metadata avatar first (highest quality), then social-card meta tags.
        String[] patterns = {
            "\"avatar\":\\{\"thumbnails\":\\[\\{\"url\":\"([^\"]+)\"",
            "\"channelMetadataRenderer\":\\{[^}]*\"avatar\":\\{\"thumbnails\":\\[\\{\"url\":\"([^\"]+)\"",
            "<meta property=\"og:image\" content=\"([^\"]+)\"",
            "<meta name=\"twitter:image\" content=\"([^\"]+)\"",
            "<link rel=\"image_src\" href=\"([^\"]+)\""
        };
        for (String p : patterns) {
            java.util.regex.Matcher m = java.util.regex.Pattern.compile(p).matcher(html);
            if (m.find()) {
                String url = m.group(1).replace("\\/", "/");
                if (url.startsWith("http") && (url.contains("ggpht") || url.contains("googleusercontent") || url.contains("ytimg"))) {
                    return url;
                }
                if (p.startsWith("<meta") || p.startsWith("<link")) return url; // meta tags are already a full image URL
            }
        }
        return null;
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
        String sbBase = null, sbSig = null;
        int sbCols = 0, sbRows = 0;
        long sbInterval = 0L, sbStart = 0L;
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
                // live storyboard spec: a rolling grid of recent frames -> the current frame
                if (live && o.has("storyboards")) {
                    JsonObject sb = o.getAsJsonObject("storyboards");
                    if (sb.has("playerLiveStoryboardSpecRenderer")) {
                        JsonObject lsr = sb.getAsJsonObject("playerLiveStoryboardSpecRenderer");
                        if (lsr.has("spec")) {
                            String[] p = lsr.get("spec").getAsString().split("#");
                            if (p.length >= 7 && p[0].contains("$M")) {
                                try {
                                    sbBase = p[0];
                                    sbCols = Integer.parseInt(p[4].trim());
                                    sbRows = Integer.parseInt(p[5].trim());
                                    sbInterval = Long.parseLong(p[6].trim());
                                    sbSig = p[p.length - 1].trim();
                                } catch (NumberFormatException nfe) { sbBase = null; }
                            }
                        }
                    }
                }
                // live start time, to compute which sprite/tile is "now"
                if (live && o.has("microformat")) {
                    try {
                        JsonObject mf = o.getAsJsonObject("microformat").getAsJsonObject("playerMicroformatRenderer");
                        if (mf.has("liveBroadcastDetails")) {
                            JsonObject lbd = mf.getAsJsonObject("liveBroadcastDetails");
                            if (lbd.has("startTimestamp")) {
                                // format is e.g. "2024-01-02T15:59:30+00:00" (offset, not Z) -> OffsetDateTime
                                sbStart = java.time.OffsetDateTime.parse(lbd.get("startTimestamp").getAsString()).toInstant().toEpochMilli();
                            }
                        }
                    } catch (Throwable ignored) {}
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
        return new Result(true, videoId, title, thumb, viewers, sbBase, sbSig, sbCols, sbRows, sbInterval, sbStart);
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

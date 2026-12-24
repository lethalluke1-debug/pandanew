package com.lethalauction.m;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Reads a YouTube channel's live chat with no API key and no quota, by polling
 * the same innertube endpoint (youtubei/v1/live_chat/get_live_chat) the web
 * player uses. Resolves @handle -> current live videoId, grabs the initial
 * continuation + INNERTUBE_API_KEY from the live_chat popout page, then follows
 * the continuation stream. Same technique as pytchat / chat-downloader.
 */
final class K79 {
    private static final HttpClient HTTP = HttpClient.newBuilder()
        .connectTimeout(Duration.ofSeconds(10L))
        .followRedirects(HttpClient.Redirect.NORMAL)
        .build();
    private static final String UA = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    private static final String FALLBACK_CLIENT_VERSION = "2.20240730.00.00";

    private final String handle; // no '@'
    private final AtomicBoolean stop = new AtomicBoolean(false);
    private Thread worker;

    K79(String handle) { this.handle = handle.replaceFirst("^@", "").trim(); }

    void start() {
        if (handle.isEmpty()) { K77.setYoutubeState(K77.ERROR); return; }
        K77.setYoutubeState(K77.CONNECTING);
        worker = new Thread(this::run, "LethalYouTubeChat");
        worker.setDaemon(true);
        worker.start();
    }

    void stop() { stop.set(true); if (worker != null) worker.interrupt(); }

    private void run() {
        while (!stop.get()) {
            try {
                if (!pumpOnce()) {
                    // not live / chat ended: wait, then retry (stream may come back)
                    K77.setYoutubeState(K77.CONNECTING);
                    sleep(30000L);
                }
            } catch (Throwable t) {
                K77.setYoutubeState(K77.ERROR);
                sleep(15000L);
            }
        }
        K77.setYoutubeState(K77.OFF);
    }

    // one full session for the current live video; returns false if not live
    private boolean pumpOnce() throws Exception {
        String videoId = resolveLiveVideo();
        if (videoId == null || videoId.isEmpty()) return false;

        String page = get("https://www.youtube.com/live_chat?is_popout=1&v=" + videoId);
        if (page == null) return false;
        String key = extractString(page, "\"INNERTUBE_API_KEY\":\"");
        String ver = extractString(page, "\"INNERTUBE_CLIENT_VERSION\":\"");
        if (ver == null) ver = extractString(page, "\"clientVersion\":\"");
        if (ver == null) ver = FALLBACK_CLIENT_VERSION;
        if (key == null) return false;
        // visitorData identifies the anonymous session; recent innertube rejects requests without it.
        String visitor = extractString(page, "\"visitorData\":\"");
        String visCtx = visitor == null || visitor.isEmpty() ? "" : ",\"visitorData\":\"" + visitor + "\"";

        String cont = initialContinuation(page);
        if (cont == null) return false;

        K77.setYoutubeState(K77.LIVE);
        String endpoint = "https://www.youtube.com/youtubei/v1/live_chat/get_live_chat?key=" + key + "&prettyPrint=false";

        while (!stop.get()) {
            String body = "{\"context\":{\"client\":{\"clientName\":\"WEB\",\"clientVersion\":\"" + ver + "\",\"hl\":\"en\"" + visCtx + "}},\"continuation\":\"" + cont + "\"}";
            HttpRequest.Builder rb = HttpRequest.newBuilder(URI.create(endpoint))
                .timeout(Duration.ofSeconds(20L))
                .header("User-Agent", UA)
                .header("Content-Type", "application/json")
                .header("Accept-Language", "en-US,en;q=0.9")
                .header("Origin", "https://www.youtube.com")
                .header("Referer", "https://www.youtube.com/live_chat?is_popout=1&v=" + videoId)
                .header("X-YouTube-Client-Name", "1")
                .header("X-YouTube-Client-Version", ver);
            if (visitor != null && !visitor.isEmpty()) rb.header("X-Goog-Visitor-Id", visitor);
            HttpRequest req = rb.POST(HttpRequest.BodyPublishers.ofString(body)).build();
            HttpResponse<String> res = HTTP.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() != 200) return false;

            JsonObject root = JsonParser.parseString(res.body()).getAsJsonObject();
            JsonObject lcc = path(root, "continuationContents", "liveChatContinuation");
            if (lcc == null) return false; // chat ended

            emit(lcc);

            long timeout = 2000L;
            String next = null;
            JsonArray conts = arr(lcc, "continuations");
            if (conts != null && conts.size() > 0) {
                JsonObject c0 = conts.get(0).getAsJsonObject();
                JsonObject cd = firstObj(c0, "invalidationContinuationData", "timedContinuationData",
                    "reloadContinuationData", "liveChatReplayContinuationData");
                if (cd != null) {
                    if (cd.has("continuation")) next = cd.get("continuation").getAsString();
                    if (cd.has("timeoutMs")) timeout = cd.get("timeoutMs").getAsLong();
                }
            }
            if (next == null) return false; // no more
            cont = next;
            sleep(Math.max(900L, Math.min(timeout, 6000L)));
        }
        return true;
    }

    // @handle/live -> the current live videoId (or null if offline)
    private String resolveLiveVideo() throws Exception {
        // Prefer K80's result (same check that drives the Live Streams preview, and it's cached).
        try {
            K80.Result r = K80.get(handle);
            if (r != null && r.live && r.videoId != null && !r.videoId.isEmpty()) return r.videoId;
        } catch (Throwable ignored) {}
        String html = get("https://www.youtube.com/@" + handle + "/live");
        if (html == null) return null;
        // the player's own video is the live one; videoDetails is authoritative
        String pr = extractJsonObject(html, "ytInitialPlayerResponse");
        if (pr != null) {
            try {
                JsonObject o = JsonParser.parseString(pr).getAsJsonObject();
                JsonObject vd = o.has("videoDetails") ? o.getAsJsonObject("videoDetails") : null;
                if (vd != null && vd.has("isLive") && vd.get("isLive").getAsBoolean() && vd.has("videoId"))
                    return vd.get("videoId").getAsString();
            } catch (Throwable ignored) {}
        }
        // fallback: canonical watch url present only when live
        String canon = extractString(html, "<link rel=\"canonical\" href=\"https://www.youtube.com/watch?v=");
        if (canon != null) { int amp = canon.indexOf('"'); return amp < 0 ? canon : canon.substring(0, amp); }
        return null;
    }

    private String initialContinuation(String page) {
        String data = extractJsonObject(page, "ytInitialData");
        if (data != null) {
            try {
                JsonObject o = JsonParser.parseString(data).getAsJsonObject();
                JsonObject lcr = path(o, "contents", "liveChatRenderer");
                if (lcr != null) {
                    JsonArray conts = arr(lcr, "continuations");
                    if (conts != null && conts.size() > 0) {
                        JsonObject c0 = conts.get(0).getAsJsonObject();
                        JsonObject cd = firstObj(c0, "reloadContinuationData", "invalidationContinuationData", "timedContinuationData");
                        if (cd != null && cd.has("continuation")) return cd.get("continuation").getAsString();
                    }
                }
            } catch (Throwable ignored) {}
        }
        // Fallback: first continuation token found anywhere in the page.
        String c = extractString(page, "\"continuation\":\"");
        return c == null || c.isEmpty() ? null : c;
    }

    private void emit(JsonObject lcc) {
        JsonArray actions = arr(lcc, "actions");
        if (actions == null) return;
        for (JsonElement ae : actions) {
            try {
                JsonObject a = ae.getAsJsonObject();
                JsonObject item = path(a, "addChatItemAction", "item");
                if (item == null) continue;
                JsonObject r = item.has("liveChatTextMessageRenderer") ? item.getAsJsonObject("liveChatTextMessageRenderer") : null;
                if (r == null) continue;
                String name = text(r.getAsJsonObject("authorName"));
                StringBuilder msg = new StringBuilder();
                if (r.has("message")) {
                    JsonArray runs = r.getAsJsonObject("message").getAsJsonArray("runs");
                    if (runs != null) for (JsonElement re : runs) {
                        JsonObject run = re.getAsJsonObject();
                        if (run.has("text")) msg.append(run.get("text").getAsString());
                        else if (run.has("emoji")) {
                            JsonObject em = run.getAsJsonObject("emoji");
                            if (em.has("shortcuts")) { JsonArray sc = em.getAsJsonArray("shortcuts"); if (sc.size() > 0) msg.append(sc.get(0).getAsString()); }
                        }
                    }
                }
                if (name != null) K77.post(K77.YOUTUBE, name, msg.toString(), 0xFFFF6B6B);
            } catch (Throwable ignored) {}
        }
    }

    // ---- small helpers ----
    private static String text(JsonObject o) {
        if (o == null) return null;
        if (o.has("simpleText")) return o.get("simpleText").getAsString();
        if (o.has("runs")) { StringBuilder b = new StringBuilder(); for (JsonElement e : o.getAsJsonArray("runs")) { JsonObject r = e.getAsJsonObject(); if (r.has("text")) b.append(r.get("text").getAsString()); } return b.toString(); }
        return null;
    }
    private static JsonObject path(JsonObject o, String... keys) {
        JsonObject cur = o;
        for (String k : keys) { if (cur == null || !cur.has(k) || !cur.get(k).isJsonObject()) return null; cur = cur.getAsJsonObject(k); }
        return cur;
    }
    private static JsonArray arr(JsonObject o, String k) { return o != null && o.has(k) && o.get(k).isJsonArray() ? o.getAsJsonArray(k) : null; }
    private static JsonObject firstObj(JsonObject o, String... keys) { for (String k : keys) if (o.has(k) && o.get(k).isJsonObject()) return o.getAsJsonObject(k); return null; }

    private String get(String url) {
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

    // value of a "key":"value" marker, up to the next unescaped quote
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

    // balanced-brace object following `name = {` or `"name":{`
    private static String extractJsonObject(String html, String name) {
        int i = html.indexOf(name + " = {");
        int open;
        if (i >= 0) open = html.indexOf('{', i);
        else {
            i = html.indexOf("\"" + name + "\":{");
            if (i < 0) return null;
            open = html.indexOf('{', i);
        }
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

    private void sleep(long ms) { try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }
}

package com.lethalauction.m;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/**
 * Direct, client-side chat reader for the Chat Games tab. Connects the user's own
 * Twitch + YouTube channels straight from the client (Twitch IRC over WebSocket,
 * YouTube innertube over HTTPS) and (a) buffers messages for the on-screen chat
 * box and (b) routes every line to K55.a(platform, name, text) so "!join
 * <username>" giveaway entries work with no backend and no API keys. Works even
 * when the relay server (K58) is down.
 */
public final class K77 {
    public static final int TWITCH = 0, YOUTUBE = 1;
    public static final int OFF = 0, CONNECTING = 1, LIVE = 2, ERROR = 3;

    public static final class Msg {
        public final int plat; public final String user, text; public final int color; public final long ts;
        Msg(int plat, String user, String text, int color) {
            this.plat = plat; this.user = user; this.text = text; this.color = color; this.ts = System.currentTimeMillis();
        }
    }

    private static volatile int twitchState = OFF, youtubeState = OFF;
    private static K78 twitch;
    private static K79 youtube;
    private static volatile boolean on = false;

    private static final ArrayDeque<Msg> BUF = new ArrayDeque<Msg>();
    private static final int BUF_CAP = 250;

    public static synchronized void connect() {
        disconnect();
        String tw = K9.ae == null ? "" : K9.ae.trim().replaceFirst("^#", "");
        String yt = K9.af == null ? "" : K9.af.trim().replaceFirst("^@", "");
        if (!tw.isEmpty()) { twitch = new K78(tw); twitch.start(); }
        if (!yt.isEmpty()) { youtube = new K79(yt); youtube.start(); }
        on = !tw.isEmpty() || !yt.isEmpty();
    }

    public static synchronized void disconnect() {
        if (twitch != null) { twitch.stop(); twitch = null; }
        if (youtube != null) { youtube.stop(); youtube = null; }
        twitchState = OFF; youtubeState = OFF; on = false;
    }

    public static boolean running() { return on; }
    public static int twitchState() { return twitchState; }
    public static int youtubeState() { return youtubeState; }
    static void setTwitchState(int s) { twitchState = s; }
    static void setYoutubeState(int s) { youtubeState = s; }

    // called by the readers for every chat line
    static void post(int plat, String user, String text, int color) {
        if (user == null) user = "";
        if (text == null) text = "";
        Msg m = new Msg(plat, user, text, color);
        synchronized (BUF) {
            BUF.addLast(m);
            while (BUF.size() > BUF_CAP) BUF.removeFirst();
        }
        try { K54.a(plat == YOUTUBE ? "youtube" : "twitch", user, text); } catch (Throwable ignored) {}
    }

    // ---- live viewer counts for the giveaway overlay (-1 = unknown/offline) ----
    private static volatile int twViewers = -1;
    private static volatile long twViewersAt = 0L;
    private static volatile boolean twViewersLoading = false;

    public static int youtubeViewers() {
        String yt = K9.af == null ? "" : K9.af.trim();
        if (yt.isEmpty()) return -1;
        K80.Result r = K80.get(yt);
        return r != null && r.live ? r.viewers : -1;
    }

    public static int twitchViewers() {
        if (!on) return -1;
        String ch = K9.ae == null ? "" : K9.ae.trim().replaceFirst("^#", "");
        if (ch.isEmpty()) return -1;
        long now = System.currentTimeMillis();
        if (!twViewersLoading && now - twViewersAt > 30000L) {
            twViewersLoading = true;
            twViewersAt = now;
            final String c = ch.toLowerCase();
            Thread t = new Thread(() -> {
                try { twViewers = fetchTwitchViewers(c); }
                catch (Throwable e) {}
                finally { twViewersLoading = false; }
            }, "lethal-tw-viewers");
            t.setDaemon(true);
            t.start();
        }
        return twViewers;
    }

    // anonymous Twitch GQL (public web client-id) — no account/token, runs on the user's PC
    private static int fetchTwitchViewers(String channel) throws Exception {
        java.net.http.HttpClient c = java.net.http.HttpClient.newBuilder().connectTimeout(java.time.Duration.ofSeconds(8L)).build();
        String body = "[{\"operationName\":\"UseLive\",\"variables\":{\"channelLogin\":\"" + channel
            + "\"},\"query\":\"query UseLive($channelLogin: String!) { user(login: $channelLogin) { stream { id viewersCount } } }\"}]";
        java.net.http.HttpRequest req = java.net.http.HttpRequest.newBuilder(java.net.URI.create("https://gql.twitch.tv/gql"))
            .timeout(java.time.Duration.ofSeconds(10L))
            .header("Client-Id", "kimne78kx3ncx6brgo4mv6wki5h1ko")
            .header("Content-Type", "application/json")
            .POST(java.net.http.HttpRequest.BodyPublishers.ofString(body)).build();
        java.net.http.HttpResponse<String> res = c.send(req, java.net.http.HttpResponse.BodyHandlers.ofString());
        if (res.statusCode() / 100 != 2) return -1;
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("\"viewersCount\":(\\d+)").matcher(res.body());
        return m.find() ? Integer.parseInt(m.group(1)) : -1;
    }

    public static List<Msg> recent(int n) {
        synchronized (BUF) {
            int skip = Math.max(0, BUF.size() - n);
            ArrayList<Msg> out = new ArrayList<Msg>(Math.min(n, BUF.size()));
            int i = 0;
            for (Msg m : BUF) { if (i++ < skip) continue; out.add(m); }
            return out;
        }
    }

    private K77() {}
}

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
        try { K55.a(plat == YOUTUBE ? "youtube" : "twitch", user, text); } catch (Throwable ignored) {}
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

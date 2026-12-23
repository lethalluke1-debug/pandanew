package com.lethalauction.m;

/**
 * Direct, client-side chat reader for the Chat Games giveaway. Connects the
 * user's own Twitch + YouTube channels straight from the client (Twitch IRC over
 * WebSocket, YouTube innertube over HTTPS) and routes every message to
 * K55.a(platform, name, text) so "!join <username>" entries work with no backend
 * and no API keys. This is a fallback/alternative to the relay in K58 so the
 * giveaway works even when the relay server is down.
 */
public final class K77 {
    public static final int TWITCH = 0, YOUTUBE = 1;
    public static final int OFF = 0, CONNECTING = 1, LIVE = 2, ERROR = 3;

    private static volatile int twitchState = OFF, youtubeState = OFF;
    private static K78 twitch;
    private static K79 youtube;
    private static volatile boolean on = false;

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

    // called by the readers for every chat line -> feed the giveaway entry hook
    static void post(int plat, String user, String text, int color) {
        if (user == null) user = "";
        if (text == null) text = "";
        try { K55.a(plat == YOUTUBE ? "youtube" : "twitch", user, text); } catch (Throwable ignored) {}
    }

    private K77() {}
}

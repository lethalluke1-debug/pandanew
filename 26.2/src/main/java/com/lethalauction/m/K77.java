package com.lethalauction.m;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.fabricmc.loader.api.FabricLoader;

/**
 * Live chat hub. Connects the user's own Twitch + YouTube handles directly from
 * the client (Twitch IRC over WebSocket, YouTube innertube over HTTPS) and
 * exposes a merged message stream for the in-game chatbox, plus a simple
 * keyword "!join" giveaway that draws entrants from whichever chats are live.
 * No backend and no API keys: everything runs in this client.
 */
public final class K77 {
    public static final int TWITCH = 0, YOUTUBE = 1;

    // one chat line
    public static final class Msg {
        public final int plat; public final String user, text; public final int color; public final long ts;
        Msg(int plat, String user, String text, int color) {
            this.plat = plat; this.user = user; this.text = text; this.color = color; this.ts = System.currentTimeMillis();
        }
    }
    // one giveaway entrant
    public static final class Entrant {
        public final String user; public final int plat; public final long ts;
        Entrant(String user, int plat) { this.user = user; this.plat = plat; this.ts = System.currentTimeMillis(); }
    }

    // connection state per platform
    public static final int OFF = 0, CONNECTING = 1, LIVE = 2, ERROR = 3;

    private static final Path FILE = FabricLoader.getInstance().getConfigDir()
        .resolve("lethalauction").resolve("livechat.json");

    private static String twitchChannel = "";
    private static String youtubeHandle = "";

    private static volatile int twitchState = OFF, youtubeState = OFF;
    private static K78 twitch;
    private static K79 youtube;

    private static final ArrayDeque<Msg> BUF = new ArrayDeque<Msg>();
    private static final int BUF_CAP = 250;

    // join toasts: recent entrants to animate in, newest last
    private static final ArrayDeque<Entrant> TOASTS = new ArrayDeque<Entrant>();

    // ---- giveaway state ----
    private static volatile boolean gActive = false;
    private static String gKeyword = "!join";
    private static String gPrize = "";
    private static int gWinners = 1;
    private static long gEndsAt = 0L;
    private static final LinkedHashMap<String, Entrant> ENTRANTS = new LinkedHashMap<String, Entrant>();
    private static final List<Entrant> WINNERS = new ArrayList<Entrant>();

    static { load(); }

    // ---- config ----
    public static String twitch() { return twitchChannel; }
    public static String youtube() { return youtubeHandle; }
    public static void setTwitch(String s) { twitchChannel = s == null ? "" : s.trim().replaceFirst("^#", ""); save(); }
    public static void setYoutube(String s) { youtubeHandle = s == null ? "" : s.trim().replaceFirst("^@", ""); save(); }

    public static int twitchState() { return twitchState; }
    public static int youtubeState() { return youtubeState; }
    static void setTwitchState(int s) { twitchState = s; }
    static void setYoutubeState(int s) { youtubeState = s; }

    public static boolean anyConnected() { return twitchState == LIVE || youtubeState == LIVE; }
    public static boolean anyConfigured() { return !twitchChannel.isEmpty() || !youtubeHandle.isEmpty(); }

    // ---- connect / disconnect ----
    public static synchronized void connect() {
        if (!twitchChannel.isEmpty()) {
            if (twitch != null) twitch.stop();
            twitch = new K78(twitchChannel);
            twitch.start();
        }
        if (!youtubeHandle.isEmpty()) {
            if (youtube != null) youtube.stop();
            youtube = new K79(youtubeHandle);
            youtube.start();
        }
    }

    public static synchronized void disconnect() {
        if (twitch != null) { twitch.stop(); twitch = null; }
        if (youtube != null) { youtube.stop(); youtube = null; }
        twitchState = OFF; youtubeState = OFF;
    }

    // called by the readers
    static void post(int plat, String user, String text, int color) {
        if (user == null) user = ""; if (text == null) text = "";
        Msg m = new Msg(plat, user, text, color);
        synchronized (BUF) {
            BUF.addLast(m);
            while (BUF.size() > BUF_CAP) BUF.removeFirst();
        }
        handleGiveaway(m);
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

    // ---- giveaway ----
    public static synchronized void startGiveaway(String keyword, String prize, int winners, int seconds) {
        gKeyword = (keyword == null || keyword.trim().isEmpty()) ? "!join" : keyword.trim();
        gPrize = prize == null ? "" : prize.trim();
        gWinners = Math.max(1, winners);
        gEndsAt = seconds > 0 ? System.currentTimeMillis() + (long) seconds * 1000L : 0L;
        ENTRANTS.clear();
        WINNERS.clear();
        TOASTS.clear();
        gActive = true;
    }
    public static synchronized void stopGiveaway() { gActive = false; }
    public static synchronized void clearGiveaway() { gActive = false; ENTRANTS.clear(); WINNERS.clear(); TOASTS.clear(); gEndsAt = 0L; }

    public static boolean giveawayActive() { return gActive; }
    public static String giveawayKeyword() { return gKeyword; }
    public static String giveawayPrize() { return gPrize; }
    public static int giveawayWinnerCount() { return gWinners; }
    public static long giveawayEndsAt() { return gEndsAt; }

    public static synchronized List<Entrant> entrants() { return new ArrayList<Entrant>(ENTRANTS.values()); }
    public static synchronized int entrantCount() { return ENTRANTS.size(); }
    public static synchronized List<Entrant> winners() { return new ArrayList<Entrant>(WINNERS); }

    // newest join toasts (up to n), newest last; non-destructive
    public static List<Entrant> toasts(int n) {
        synchronized (TOASTS) {
            int skip = Math.max(0, TOASTS.size() - n);
            ArrayList<Entrant> out = new ArrayList<Entrant>();
            int i = 0;
            for (Entrant e : TOASTS) { if (i++ < skip) continue; out.add(e); }
            return out;
        }
    }

    private static void handleGiveaway(Msg m) {
        if (!gActive) return;
        if (gEndsAt > 0 && System.currentTimeMillis() > gEndsAt) return; // time's up: stop accepting
        String t = m.text == null ? "" : m.text.trim();
        if (!t.equalsIgnoreCase(gKeyword)) {
            // also accept "!join <anything>" style: first token must equal the keyword
            int sp = t.indexOf(' ');
            String first = sp < 0 ? t : t.substring(0, sp);
            if (!first.equalsIgnoreCase(gKeyword)) return;
        }
        String key = m.plat + "|" + m.user.toLowerCase(Locale.ROOT);
        synchronized (K77.class) {
            if (ENTRANTS.containsKey(key)) return;
            Entrant e = new Entrant(m.user, m.plat);
            ENTRANTS.put(key, e);
            synchronized (TOASTS) { TOASTS.addLast(e); while (TOASTS.size() > 12) TOASTS.removeFirst(); }
        }
    }

    public static synchronized List<Entrant> drawWinners() {
        WINNERS.clear();
        ArrayList<Entrant> pool = new ArrayList<Entrant>(ENTRANTS.values());
        java.util.Collections.shuffle(pool);
        int n = Math.min(gWinners, pool.size());
        for (int i = 0; i < n; ++i) WINNERS.add(pool.get(i));
        gActive = false;
        return new ArrayList<Entrant>(WINNERS);
    }

    // ---- persistence ----
    private static void load() {
        try {
            if (!Files.exists(FILE)) return;
            JsonObject o = JsonParser.parseString(Files.readString(FILE, StandardCharsets.UTF_8)).getAsJsonObject();
            if (o.has("twitch")) twitchChannel = o.get("twitch").getAsString();
            if (o.has("youtube")) youtubeHandle = o.get("youtube").getAsString();
            if (o.has("keyword")) gKeyword = o.get("keyword").getAsString();
            if (o.has("prize")) gPrize = o.get("prize").getAsString();
            if (o.has("winners")) gWinners = o.get("winners").getAsInt();
        } catch (Throwable ignored) {}
    }
    private static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            JsonObject o = new JsonObject();
            o.addProperty("twitch", twitchChannel);
            o.addProperty("youtube", youtubeHandle);
            o.addProperty("keyword", gKeyword);
            o.addProperty("prize", gPrize);
            o.addProperty("winners", gWinners);
            Files.writeString(FILE, o.toString(), StandardCharsets.UTF_8);
        } catch (Throwable ignored) {}
    }
    public static void saveGiveawayDefaults(String keyword, String prize, int winners) {
        gKeyword = keyword; gPrize = prize; gWinners = Math.max(1, winners); save();
    }

    private K77() {}
}

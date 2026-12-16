package com.lethalauction.m;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Giveaway engine. Collects entries from configured chat sources (Minecraft
 * chat, Twitch) when a viewer types the keyword, counts them down, and picks
 * a random winner. Twitch is read anonymously over its IRC WebSocket.
 */
public final class K66 {
    private static volatile boolean active;
    private static volatile long endAt;
    private static volatile long winnerAt;
    private static volatile String winner = "";
    private static final Map<String, String> entrants = new LinkedHashMap<>();
    private static volatile WebSocket twitch;

    private K66() {}

    // ------------------------------------------------------------- lifecycle
    public static synchronized void start() {
        entrants.clear();
        winner = "";
        active = true;
        endAt = System.currentTimeMillis() + Math.max(1, K9.gaMinutes) * 60000L;
        if (K9.gaTwitch) startTwitch();
    }

    public static synchronized void stop() {
        active = false;
        winner = "";
        winnerAt = 0L;
        stopTwitch();
    }

    public static void tick() {
        if (active && System.currentTimeMillis() >= endAt) {
            finish();
        }
    }

    private static synchronized void finish() {
        if (!active) return;
        active = false;
        stopTwitch();
        List<String> names = new ArrayList<>(entrants.values());
        if (names.isEmpty()) {
            winner = "";
            winnerAt = System.currentTimeMillis();
            try { K21.a("Giveaway", "Ended with no entries."); } catch (Throwable ignored) {}
            return;
        }
        winner = names.get(ThreadLocalRandom.current().nextInt(names.size()));
        winnerAt = System.currentTimeMillis();
        try {
            String prize = K9.gaPrize == null ? "" : K9.gaPrize.trim();
            K21.a("Giveaway winner", winner + " won" + (prize.isEmpty() ? "!" : " " + prize + "!"));
        } catch (Throwable ignored) {}
    }

    /** Re-rolls a new winner from the same entries (after a giveaway finished). */
    public static synchronized void reroll() {
        List<String> names = new ArrayList<>(entrants.values());
        if (names.isEmpty()) return;
        winner = names.get(ThreadLocalRandom.current().nextInt(names.size()));
        winnerAt = System.currentTimeMillis();
        try { K21.a("Giveaway winner", winner + " won (re-roll)!"); } catch (Throwable ignored) {}
    }

    // ----------------------------------------------------------------- state
    public static boolean active() { return active; }
    public static int count() { return entrants.size(); }
    public static String winner() { return winner; }

    public static long secondsLeft() {
        long s = (endAt - System.currentTimeMillis()) / 1000L;
        return s < 0L ? 0L : s;
    }

    /** True while the HUD card should be on screen (running, or showing a winner for a few seconds). */
    public static boolean visible() {
        return active || (winnerAt > 0L && System.currentTimeMillis() - winnerAt < 12000L);
    }

    // ----------------------------------------------------------------- entries
    private static void entry(String name) {
        if (name == null) return;
        String n = name.trim();
        if (n.isEmpty()) return;
        String key = n.toLowerCase(Locale.ROOT);
        synchronized (entrants) {
            entrants.putIfAbsent(key, n);
        }
    }

    private static boolean matches(String text) {
        if (text == null) return false;
        String kw = K9.gaKeyword == null ? "" : K9.gaKeyword.trim().toLowerCase(Locale.ROOT);
        if (kw.isEmpty()) return false;
        String t = text.toLowerCase(Locale.ROOT);
        for (String tok : t.split("\\s+")) {
            if (tok.equals(kw)) return true;
        }
        return t.contains(kw);
    }

    /** Fed from the Minecraft game-chat hook. */
    public static void mcChat(String plain) {
        if (!active || !K9.gaMc || plain == null) return;
        if (!matches(plain)) return;
        String name = parseName(plain);
        entry(name.isEmpty() ? "player" : name);
    }

    private static String parseName(String s) {
        int idx = -1;
        for (String sep : new String[]{":", "\u00bb", "\u279c", "\u203a", ">"}) {
            int i = s.indexOf(sep);
            if (i >= 0 && (idx < 0 || i < idx)) idx = i;
        }
        String head = idx > 0 ? s.substring(0, idx) : s;
        String[] parts = head.trim().split("\\s+");
        for (int i = parts.length - 1; i >= 0; --i) {
            String p = parts[i].replaceAll("[^A-Za-z0-9_]", "");
            if (p.length() >= 3) return p;
        }
        return "";
    }

    // ------------------------------------------------------------- twitch chat
    private static void startTwitch() {
        String ch = K9.ae == null ? "" : K9.ae.trim().toLowerCase(Locale.ROOT).replace("#", "");
        if (ch.isEmpty()) return;
        try {
            HttpClient.newHttpClient().newWebSocketBuilder()
                    .buildAsync(URI.create("wss://irc-ws.chat.twitch.tv:443"), new TwitchListener(ch))
                    .thenAccept(ws -> twitch = ws);
        } catch (Throwable ignored) {}
    }

    private static void stopTwitch() {
        WebSocket ws = twitch;
        twitch = null;
        if (ws != null) {
            try { ws.sendClose(WebSocket.NORMAL_CLOSURE, "done"); } catch (Throwable ignored) {}
        }
    }

    private static final class TwitchListener implements WebSocket.Listener {
        private final String channel;
        private final StringBuilder buf = new StringBuilder();
        TwitchListener(String channel) { this.channel = channel; }

        public void onOpen(WebSocket ws) {
            try {
                int r = ThreadLocalRandom.current().nextInt(10000, 99999);
                ws.sendText("CAP REQ :twitch.tv/tags\r\nNICK justinfan" + r + "\r\nJOIN #" + channel + "\r\n", true);
            } catch (Throwable ignored) {}
            ws.request(1L);
        }

        public CompletionStage<?> onText(WebSocket ws, CharSequence data, boolean last) {
            buf.append(data);
            if (last) {
                int nl;
                while ((nl = buf.indexOf("\r\n")) >= 0) {
                    String line = buf.substring(0, nl);
                    buf.delete(0, nl + 2);
                    handle(ws, line);
                }
            }
            ws.request(1L);
            return null;
        }

        private void handle(WebSocket ws, String line) {
            try {
                if (line.startsWith("PING")) {
                    ws.sendText("PONG :tmi.twitch.tv\r\n", true);
                    return;
                }
                int pm = line.indexOf(" PRIVMSG ");
                if (pm < 0) return;
                int msgAt = line.indexOf(" :", pm);
                if (msgAt < 0) return;
                String msg = line.substring(msgAt + 2);
                if (!K66.matches(msg)) return;
                String name = "";
                if (line.startsWith("@")) {
                    int dn = line.indexOf("display-name=");
                    if (dn >= 0) {
                        int end = line.indexOf(';', dn);
                        int sp = line.indexOf(' ', dn);
                        int e = end < 0 ? sp : (sp < 0 ? end : Math.min(end, sp));
                        name = line.substring(dn + 13, e < 0 ? line.length() : e);
                    }
                }
                if (name.isEmpty()) {
                    int bang = line.indexOf('!');
                    int colon = line.indexOf(':');
                    if (bang > 0 && colon >= 0 && colon < bang) name = line.substring(colon + 1, bang);
                }
                K66.entry(name);
            } catch (Throwable ignored) {}
        }

        public void onError(WebSocket ws, Throwable error) {
            K66.twitch = null;
        }

        public CompletionStage<?> onClose(WebSocket ws, int statusCode, String reason) {
            K66.twitch = null;
            return null;
        }
    }
}

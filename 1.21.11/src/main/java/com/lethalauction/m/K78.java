package com.lethalauction.m;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.time.Duration;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Reads a Twitch channel's chat anonymously over IRC-via-WebSocket
 * (wss://irc-ws.chat.twitch.tv). No account, no token, no API quota. Same
 * approach Nightbot/StreamElements and every chat overlay uses.
 */
final class K78 {
    private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10L)).build();

    private final String channel;      // lowercase, no '#'
    private final AtomicBoolean stop = new AtomicBoolean(false);
    private volatile WebSocket ws;
    private volatile boolean joined = false;

    K78(String channel) { this.channel = channel.toLowerCase().replaceFirst("^#", "").trim(); }

    void start() {
        if (channel.isEmpty()) { K77.setTwitchState(K77.ERROR); return; }
        K77.setTwitchState(K77.CONNECTING);
        open();
    }

    void stop() {
        stop.set(true);
        WebSocket w = ws;
        if (w != null) { try { w.sendClose(WebSocket.NORMAL_CLOSURE, "bye"); } catch (Throwable ignored) {} }
    }

    private void open() {
        if (stop.get()) return;
        HTTP.newWebSocketBuilder()
            .connectTimeout(Duration.ofSeconds(10L))
            .buildAsync(URI.create("wss://irc-ws.chat.twitch.tv:443"), new L())
            .whenComplete((w, e) -> {
                if (e != null) { K77.setTwitchState(K77.ERROR); scheduleReconnect(); }
                else this.ws = w;
            });
    }

    private void scheduleReconnect() {
        if (stop.get()) return;
        Thread t = new Thread(() -> {
            try { Thread.sleep(5000L); } catch (InterruptedException ignored) { return; }
            if (!stop.get()) open();
        }, "LethalTwitchChat-reconnect");
        t.setDaemon(true);
        t.start();
    }

    // send a raw IRC line; returns the stage so we can chain the handshake in order
    private static CompletionStage<WebSocket> send(WebSocket w, String line) {
        return w.sendText(line + "\r\n", true);
    }

    private final class L implements WebSocket.Listener {
        private final StringBuilder buf = new StringBuilder();

        @Override
        public void onOpen(WebSocket w) {
            // anonymous read-only login, then request tags for display name + color
            int n = 10000 + (int) (Math.random() * 80000);
            send(w, "CAP REQ :twitch.tv/tags twitch.tv/commands")
                .thenCompose(x -> send(x, "NICK justinfan" + n))
                .thenCompose(x -> send(x, "JOIN #" + channel))
                .whenComplete((x, e) -> { if (e == null) { joined = true; K77.setTwitchState(K77.LIVE); } });
            w.request(1);
        }

        @Override
        public CompletionStage<?> onText(WebSocket w, CharSequence data, boolean last) {
            buf.append(data);
            if (last) {
                String whole = buf.toString();
                buf.setLength(0);
                for (String line : whole.split("\r\n")) {
                    if (!line.isEmpty()) handle(w, line);
                }
            }
            w.request(1);
            return null;
        }

        @Override
        public CompletionStage<?> onClose(WebSocket w, int code, String reason) {
            if (!stop.get()) { K77.setTwitchState(K77.CONNECTING); scheduleReconnect(); }
            return null;
        }

        @Override
        public void onError(WebSocket w, Throwable error) {
            if (!stop.get()) { K77.setTwitchState(K77.ERROR); scheduleReconnect(); }
        }
    }

    private void handle(WebSocket w, String line) {
        if (line.startsWith("PING")) { send(w, "PONG :tmi.twitch.tv"); return; }
        // optional @tags prefix
        String tags = "";
        String rest = line;
        if (line.startsWith("@")) {
            int sp = line.indexOf(' ');
            if (sp < 0) return;
            tags = line.substring(1, sp);
            rest = line.substring(sp + 1);
        }
        // we only care about PRIVMSG
        int pm = rest.indexOf(" PRIVMSG ");
        if (pm < 0) return;
        // :nick!user@host PRIVMSG #chan :message
        String prefix = rest.startsWith(":") ? rest.substring(1, pm) : rest.substring(0, pm);
        String nick = prefix;
        int bang = prefix.indexOf('!');
        if (bang > 0) nick = prefix.substring(0, bang);
        int colon = rest.indexOf(" :", pm);
        if (colon < 0) return;
        String msg = rest.substring(colon + 2);

        String display = nick;
        int color = 0xFFB9A3FF; // default twitch-ish purple
        if (!tags.isEmpty()) {
            for (String kv : tags.split(";")) {
                int eq = kv.indexOf('=');
                if (eq < 0) continue;
                String k = kv.substring(0, eq), v = kv.substring(eq + 1);
                if (k.equals("display-name") && !v.isEmpty()) display = v;
                else if (k.equals("color") && v.startsWith("#") && v.length() == 7) {
                    try { color = 0xFF000000 | Integer.parseInt(v.substring(1), 16); } catch (NumberFormatException ignored) {}
                }
            }
        }
        K77.post(K77.TWITCH, display, msg, color);
    }
}

/*
 * Lethal Client — giveaway elimination games (remake).
 * Fully local: no network, no mc-heads, just simple blocky mini-figures and name tags.
 * Curved + transparent arena so the world shows through. Every game animates the
 * !join entrants down to the predetermined winner (K55.j()) at an unrushed pace.
 */
package com.lethalauction.m;

import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class K56 {
    static final String[] NAMES = new String[]{"Claw", "50/50 Lava", "Trapdoor", "Meteor"};

    // tag palette (twitch/youtube-ish + a couple extras) for name tags / shirts
    private static final int[] TAGS = new int[]{0xFF54C7D4, 0xFFD99A4E, 0xFFD46BA0, 0xFF6BBE5A, 0xFF9B8CEA, 0xFFE0C04E};

    private K56() {
    }

    static void a(GuiGraphicsExtractor g, int game, List<K55.C106> e, int n, int winner, float p, boolean running, int ax, int ay, int aw, int ah) {
        switch (game) {
            case 0: { claw(g, e, n, winner, p, ax, ay, aw, ah); break; }
            case 1: { lava(g, e, n, winner, p, ax, ay, aw, ah); break; }
            case 2: { trapdoor(g, e, n, winner, p, ax, ay, aw, ah); break; }
            case 3: { meteor(g, e, n, winner, p, ax, ay, aw, ah); break; }
            default: { claw(g, e, n, winner, p, ax, ay, aw, ah); }
        }
    }

    // ---- easing / helpers ----
    private static float ease(float p) { return 1.0f - (float)Math.pow(1.0f - p, 3.0); }
    private static float easeIn(float p) { return p * p; }
    private static float easeIO(float p) { return p < 0.5f ? 2.0f * p * p : 1.0f - (float)Math.pow(-2.0f * p + 2.0f, 2.0) / 2.0f; }
    private static float lerp(float a, float b, float t) { return a + (b - a) * t; }
    private static long now() { return System.currentTimeMillis(); }
    private static float clamp01(float v) { return v < 0.0f ? 0.0f : (v > 1.0f ? 1.0f : v); }
    private static float rnd(int seed) {
        int h = seed * 374761393 + 668265263;
        h = (h ^ h >>> 13) * 1274126177;
        h ^= h >>> 16;
        return (float)(h & 0xFFFFFF) / 1.6777216E7f;
    }
    private static int tagCol(int idx) { return TAGS[Math.floorMod(idx * 7 + 3, TAGS.length)]; }

    // alive counter shown top-right: N at p=0, 1 at p=1
    private static int alive(int n, float p) { return Math.max(1, n - Math.round(p * (float)(n - 1))); }

    // which entrants to show (winner always included), capped for readability
    private static int[] vis(int n, int winner, int max) {
        if (n <= max) {
            int[] v = new int[Math.max(0, n)];
            for (int i = 0; i < n; ++i) v[i] = i;
            return v;
        }
        int[] v = new int[max];
        for (int i = 0; i < max; ++i) v[i] = i;
        if (winner >= max) v[max - 1] = winner;
        return v;
    }
    private static int winPos(int[] vis, int winner) {
        for (int i = 0; i < vis.length; ++i) if (vis[i] == winner) return i;
        return 0;
    }
    // elimination order among the m shown slots (winner slot last): rank[slot] = step it goes out
    private static int[] ranks(int m, int wp) {
        int[] ord = new int[m];
        int k = 0;
        for (int i = 1; i < m; ++i) ord[k++] = (wp + i) % m;
        if (m > 0) ord[m - 1] = wp;
        int[] r = new int[m];
        for (int i = 0; i < m; ++i) r[ord[i]] = i;
        return r;
    }
    // progress at which a slot is eliminated (winner => >1, never within the round)
    private static float elimP(int rank, int m) {
        return rank >= m - 1 ? 2.0f : (float)(rank + 1) / (float)Math.max(1, m - 1);
    }
    private static String name(List<K55.C106> e, int i) {
        return i >= 0 && e != null && i < e.size() ? e.get(i).a : "?";
    }
    private static String fit(String s, float size, float maxW) {
        if (s == null) return "";
        if (K18.a(s, size, K18.MC) <= maxW) return s;
        while (s.length() > 1 && K18.a(s + "\u2026", size, K18.MC) > maxW) s = s.substring(0, s.length() - 1);
        return s + "\u2026";
    }

    // ---- shared chrome: curved + transparent arena with a festive pixel border ----
    private static final int[] FRAME = new int[]{0xFFE0453E, 0xFF3A7BD5, 0xFF46B14B, 0xFFF2C14E, 0xFF9146FF, 0xFFE07BD0};
    private static void frame(GuiGraphicsExtractor g, int ax, int ay, int aw, int ah, int border) {
        // translucent rounded panel so the world shows through
        K18.a(g, ax, ay, aw, ah, 14, 0x66080A10, K18.a(border, 0.85f));
        // festive dotted border along the top and bottom edges
        int sq = 6, step = 14;
        for (int x = ax + 10; x < ax + aw - 10; x += step) {
            int ci = (x - ax) / step;
            K18.a(g, x, ay - 2, sq, sq, 1, FRAME[Math.floorMod(ci, FRAME.length)]);
            K18.a(g, x, ay + ah - 4, sq, sq, 1, FRAME[Math.floorMod(ci + 3, FRAME.length)]);
        }
    }
    // the inner play area (also translucent); returns {ix,iy,iw,ih}
    private static int[] arena(GuiGraphicsExtractor g, int ax, int ay, int aw, int ah) {
        int ix = ax + 12, iy = ay + 34, iw = aw - 24, ih = ah - 46;
        K18.a(g, ix, iy, iw, ih, 8, 0x55000000, 0x33FFFFFF);
        return new int[]{ix, iy, iw, ih};
    }
    private static void header(GuiGraphicsExtractor g, int ax, int ay, int aw, String title, int titleCol, String sub, int n, float p, String extra) {
        K18.a(g, title, (float)(ax + 14), (float)(ay + 14), 12.0f, titleCol, K18.MC);
        float tw = K18.a(title + "  ", 12.0f, K18.MC);
        K18.a(g, sub, (float)(ax + 14) + tw, (float)(ay + 14), 9.0f, 0xFF9AA2AE, K18.MC);
        K18.c(g, "ALIVE " + alive(n, p) + " / " + n, (float)(ax + aw - 14), (float)(ay + 14), 11.0f, -1, K18.MC);
        if (extra != null) K18.c(g, extra, (float)(ax + aw - 14), (float)(ay + 30), 9.0f, 0xFFB9C0CC, K18.MC);
    }

    // ---- a small blocky mini-figure (no custom heads) ----
    private static void figure(GuiGraphicsExtractor g, float cx, float feetY, float h, int shirt, float a) {
        int skin = 0xFFD9A066;
        int pants = 0xFF3C4A6B;
        float hd = h * 0.34f;
        float bodyH = h * 0.38f;
        float legH = Math.max(2.0f, h - hd - bodyH);
        float w = h * 0.5f;
        float topY = feetY - h;
        // head
        K18.a(g, Math.round(cx - hd / 2.0f), Math.round(topY), Math.max(2, Math.round(hd)), Math.max(2, Math.round(hd)), 1, K18.a(skin, a));
        int ew = Math.max(1, Math.round(hd * 0.16f));
        K18.a(g, Math.round(cx - hd * 0.26f), Math.round(topY + hd * 0.4f), ew, ew, K18.a(0xFF27314A, a));
        K18.a(g, Math.round(cx + hd * 0.12f), Math.round(topY + hd * 0.4f), ew, ew, K18.a(0xFF27314A, a));
        // body
        K18.a(g, Math.round(cx - w * 0.3f), Math.round(topY + hd), Math.max(2, Math.round(w * 0.6f)), Math.max(2, Math.round(bodyH)), 1, K18.a(shirt, a));
        // legs
        float ly = topY + hd + bodyH;
        K18.a(g, Math.round(cx - w * 0.28f), Math.round(ly), Math.max(1, Math.round(w * 0.22f)), Math.max(1, Math.round(legH)), 1, K18.a(pants, a));
        K18.a(g, Math.round(cx + w * 0.06f), Math.round(ly), Math.max(1, Math.round(w * 0.22f)), Math.max(1, Math.round(legH)), 1, K18.a(pants, a));
    }
    // a small rounded name tag (dark text on a coloured chip)
    private static void nametag(GuiGraphicsExtractor g, String nm, float cx, float cy, int bg, float a) {
        String s = fit(nm, 7.0f, 72.0f);
        float w = K18.a(s, 7.0f, K18.MC) + 8.0f;
        float h = 11.0f;
        K18.a(g, Math.round(cx - w / 2.0f), Math.round(cy - h / 2.0f), Math.round(w), Math.round(h), 2, K18.a(bg, a));
        K18.b(g, s, cx, cy, 7.0f, K18.a(0xFF161B12, Math.min(1.0f, a + 0.1f)), K18.MC);
    }

    // =====================  CLAW  =====================
    private static void claw(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        int acc = K32.a();
        frame(g, ax, ay, aw, ah, 0xFFF2A341);
        header(g, ax, ay, aw, "CLAW", 0xFFF2C14E, "The claw picks its prize", n, p, null);
        int[] A = arena(g, ax, ay, aw, ah);
        int ix = A[0], iy = A[1], iw = A[2], ih = A[3];
        int railY = iy + 10;
        K18.a(g, ix + 10, railY, iw - 20, 2, 0x66FFFFFF);
        for (int x = ix + 16; x < ix + iw - 14; x += 42) K18.a(g, x, railY - 1, 3, 3, 0xFFE0453E);

        int CAP = Math.min(Math.max(n, 1), 44);
        int[] vs = vis(n, winner, CAP);
        int m = vs.length;
        int wp = winPos(vs, winner);
        int[] rk = ranks(m, wp);
        boolean finale = p > 0.86f;
        // next grab target among non-winner slots
        int target = -1; float tE = 2.0f;
        for (int i = 0; i < m; ++i) {
            if (i == wp) continue;
            float ev = elimP(rk[i], m);
            if (ev > p && ev < tE) { tE = ev; target = i; }
        }
        float grabX = ix + iw / 2.0f, grabY = iy + 40.0f;
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            float px = ix + 20.0f + rnd(idx * 31 + 5) * (float)(iw - 46);
            float py = iy + 30.0f + rnd(idx * 17 + 9) * (float)(ih - 52);
            if (win) {
                if (finale) {
                    float lift = ease(clamp01((p - 0.86f) / 0.14f));
                    float wx = ix + iw / 2.0f;
                    float wy = lerp(py, railY + 22.0f, lift);
                    grabX = wx; grabY = wy;
                    nametag(g, name(e, idx), wx, wy, acc, 1.0f);
                } else {
                    nametag(g, name(e, idx), px, py, acc, 1.0f);
                }
                continue;
            }
            float ev = elimP(rk[i], m);
            if (p >= ev) continue;   // already grabbed away
            float gy = py, a = 1.0f;
            if (i == target && !finale) {
                float gp = clamp01(1.0f - (ev - p) / 0.05f);
                grabX = px; 
                if (gp > 0.0f) { gy = lerp(py, railY + 18.0f, ease(gp)); a = 1.0f - gp * 0.35f; grabY = gy; }
                else grabY = py;
            }
            nametag(g, name(e, idx), px, gy, tagCol(idx), a);
        }
        // the claw: cable from rail down to the grab point + two prongs
        float cableTop = railY;
        float cx = finale ? grabX : (target >= 0 ? grabX : ix + iw / 2.0f + (float)Math.sin(now() / 650.0) * (iw * 0.3f));
        float cy = (target >= 0 || finale) ? grabY - 10.0f : railY + 20.0f;
        K18.a(g, Math.round(cx - 1), Math.round(cableTop), 2, Math.max(1, Math.round(cy - cableTop)), 0xFFBfC6D2);
        K18.a(g, Math.round(cx - 6), Math.round(cy), 12, 3, 1, 0xFFD6DCE6);        // wrist
        K18.a(g, Math.round(cx - 7), Math.round(cy + 2), 2, 8, 1, 0xFFB9C0CC);     // left prong
        K18.a(g, Math.round(cx + 5), Math.round(cy + 2), 2, 8, 1, 0xFFB9C0CC);     // right prong
        K18.c(g, "!splat {IGN}", (float)(ix + iw - 8), (float)(iy + ih - 12), 9.0f, 0x66FFFFFF, K18.MC);
    }

    // =====================  50/50 LAVA  =====================
    private static void lava(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        int acc = K32.a();
        int rounds = 7;
        int round = Math.min(rounds, (int)(p * rounds) + 1);
        frame(g, ax, ay, aw, ah, 0xFFE0453E);
        header(g, ax, ay, aw, "50/50 LAVA", 0xFFE0453E, "Half the floor is lava. Pick a side!", n, p, "ROUND " + round + " / " + rounds);
        int[] A = arena(g, ax, ay, aw, ah);
        int ix = A[0], iy = A[1], iw = A[2], ih = A[3];

        int CAP = Math.min(Math.max(n, 1), 120);
        int[] vs = vis(n, winner, CAP);
        int m = vs.length;
        int wp = winPos(vs, winner);
        // grid dims
        int cols = Math.max(4, (int)Math.ceil(Math.sqrt((double)m * (double)iw / (double)Math.max(1, ih))));
        int rowsN = (int)Math.ceil((double)m / (double)cols);
        float cw = (float)(iw - 8) / (float)cols;
        float chH = (float)(ih - 8) / (float)Math.max(1, rowsN);
        // which half is lava this round (alternate sides), winner always on safe side
        boolean leftLava = (round & 1) == 0;
        float roundP = p * rounds - (float)(round - 1);   // 0..1 within the round
        float heat = easeIn(clamp01(roundP));
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            int r = i / cols, c = i % cols;
            float x0 = ix + 4 + c * cw;
            float y0 = iy + 4 + r * chH;
            boolean onLeft = c < cols / 2;
            boolean lava = (onLeft == leftLava) && !win;
            // cell floor
            int floorCol = 0xFF6B4A2E;
            if (lava) {
                int hot = K18.a(0xFF3A1A0E, 0xFFFF6A1E, heat);
                K18.a(g, Math.round(x0 + 1), Math.round(y0 + 1), Math.max(2, Math.round(cw - 2)), Math.max(2, Math.round(chH - 2)), 1, hot);
                // bubbling glow
                if (((idx + round) & 3) == 0) K18.a(g, x0 + cw * 0.5f, y0 + chH * 0.5f, 1.6f + heat * 1.6f, K18.a(0xFFFFD36A, 0.6f * heat));
            } else {
                K18.a(g, Math.round(x0 + 1), Math.round(y0 + 1), Math.max(2, Math.round(cw - 2)), Math.max(2, Math.round(chH - 2)), 1, K18.a(floorCol, 0.8f));
            }
            // player: dim/fall when their cell is lava late in the round
            float a = 1.0f;
            float drop = 0.0f;
            if (lava && roundP > 0.55f) {
                float t = clamp01((roundP - 0.55f) / 0.45f);
                a = 1.0f - t; drop = easeIn(t) * chH * 0.8f;
            }
            if (a > 0.02f) {
                float fx = x0 + cw * 0.5f;
                float fy = y0 + chH * 0.52f + drop;
                figure(g, fx, fy, Math.min(13.0f, chH * 0.6f), win ? acc : tagCol(idx), a);
                if (cw > 44.0f) {
                    String nm = fit(name(e, idx), 6.5f, cw - 8.0f);
                    K18.b(g, nm, fx, y0 + chH - 4.0f, 6.5f, K18.a(win ? acc : -1, a), K18.MC);
                }
            }
        }
        K18.b(g, "50 / 50. No pressure.", (float)(ix + iw / 2), (float)(iy + ih - 9), 9.0f, 0x88FFFFFF, K18.MC);
    }

    // =====================  TRAPDOOR  =====================
    private static void trapdoor(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        int acc = K32.a();
        frame(g, ax, ay, aw, ah, 0xFF5AA0E0);
        header(g, ax, ay, aw, "TRAPDOOR", 0xFF8AC4FF, "Last one standing wins", n, p, null);
        int[] A = arena(g, ax, ay, aw, ah);
        int ix = A[0], iy = A[1], iw = A[2], ih = A[3];

        int CAP = Math.min(Math.max(n, 1), 60);
        int[] vs = vis(n, winner, CAP);
        int m = vs.length;
        int wp = winPos(vs, winner);
        int[] rk = ranks(m, wp);
        int cols = Math.max(4, (int)Math.ceil(Math.sqrt((double)m * (double)iw / (double)Math.max(1, ih))));
        int rowsN = (int)Math.ceil((double)m / (double)cols);
        float cw = (float)(iw - 8) / (float)cols;
        float chH = (float)(ih - 8) / (float)Math.max(1, rowsN);
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            int r = i / cols, c = i % cols;
            float x0 = ix + 4 + c * cw;
            float y0 = iy + 4 + r * chH;
            float ev = elimP(rk[i], m);
            float openT = win ? 0.0f : clamp01((p - (ev - 0.06f)) / 0.06f);   // panel opens just before elim
            // panel (shrinks as it opens)
            float inset = openT * (Math.min(cw, chH) * 0.5f);
            int panel = win ? K18.a(0xFF7FA8D8, 0.9f) : K18.a(0xFF6E89A8, 0.85f * (1.0f - openT));
            if (openT < 0.99f) {
                K18.a(g, Math.round(x0 + 1 + inset), Math.round(y0 + 1 + inset), Math.max(1, Math.round(cw - 2 - inset * 2)), Math.max(1, Math.round(chH - 2 - inset * 2)), 1, panel);
            }
            // figure stands, then falls through
            float a = 1.0f, drop = 0.0f;
            if (!win && p >= ev - 0.06f) {
                float t = clamp01((p - (ev - 0.06f)) / 0.12f);
                drop = easeIn(t) * chH * 1.3f; a = 1.0f - clamp01((t - 0.4f) / 0.6f);
            }
            if (a > 0.02f) {
                float fx = x0 + cw * 0.5f;
                float fy = y0 + chH * 0.54f + drop;
                figure(g, fx, fy, Math.min(13.0f, chH * 0.62f), win ? acc : tagCol(idx), a);
            }
        }
        // winner spotlight at the very end
        if (p > 0.9f) {
            int r = wp / cols, c = wp % cols;
            float fx = ix + 4 + c * cw + cw * 0.5f;
            float fy = iy + 4 + r * chH + chH * 0.5f;
            K18.a(g, fx, fy, 18.0f, K18.a(acc, 0.18f));
        }
    }

    // =====================  METEOR  =====================
    private static void meteor(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        int acc = K32.a();
        frame(g, ax, ay, aw, ah, 0xFFB06BE0);
        header(g, ax, ay, aw, "METEOR", 0xFFC79BEA, "Dodge the falling meteors", n, p, null);
        int[] A = arena(g, ax, ay, aw, ah);
        int ix = A[0], iy = A[1], iw = A[2], ih = A[3];
        long t = now();
        // starfield
        for (int i = 0; i < 26; ++i) {
            float sx = ix + 8 + rnd(i * 13) * (iw - 16);
            float sy = iy + 8 + rnd(i * 29 + 1) * (ih - 16);
            K18.a(g, Math.round(sx), Math.round(sy), 1, 1, K18.a(-1, 0.18f + 0.12f * (float)Math.sin(t / 500.0 + i)));
        }
        // falling meteors
        for (int i = 0; i < 5; ++i) {
            float ph = (float)((t / 9.0 + i * 420) % (double)(ih + 40)) - 20.0f;
            float mx = ix + 20 + rnd(i * 53 + (int)(t / 3200)) * (iw - 40);
            float my = iy + ph;
            for (int k = 0; k < 6; ++k) {
                float a = 0.9f - k * 0.14f;
                K18.a(g, mx + k * 1.2f, my - k * 3.0f, 2.6f - k * 0.3f, K18.a(k < 2 ? 0xFFFFD36A : 0xFFE0643A, a));
            }
        }
        int CAP = Math.min(Math.max(n, 1), 50);
        int[] vs = vis(n, winner, CAP);
        int m = vs.length;
        int wp = winPos(vs, winner);
        int[] rk = ranks(m, wp);
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            float px = ix + 22.0f + rnd(idx * 37 + 2) * (float)(iw - 44);
            float py = iy + 26.0f + rnd(idx * 19 + 6) * (float)(ih - 46);
            // idle bob
            float bob = (float)Math.sin(t / 240.0 + idx) * 1.2f;
            float ev = elimP(rk[i], m);
            float a = 1.0f;
            if (!win) {
                if (p >= ev) {
                    float td = clamp01((p - ev) / 0.05f);
                    if (td >= 1.0f) continue;
                    a = 1.0f - td;
                    // impact burst
                    K18.a(g, px, py, 3.0f + td * 6.0f, K18.a(0xFFFF7A3A, (1.0f - td) * 0.8f));
                }
            }
            figure(g, px, py + bob, 13.0f, win ? acc : tagCol(idx), a);
            if (win && p > 0.9f) K18.a(g, px, py - 1.0f, 12.0f, K18.a(acc, 0.16f));
        }
    }
}

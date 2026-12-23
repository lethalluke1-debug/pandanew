/*
 * Lethal Client — giveaway elimination games.
 * Fully local: no network, no allocations in hot paths beyond small per-frame arrays, no lag.
 * Each game animates every !join entrant (username shown) down to the predetermined winner (K55.j()).
 */
package com.lethalauction.m;

import com.lethalauction.m.K18;
import com.lethalauction.m.K55;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.joml.Matrix3x2fStack;

final class K56 {
    private static final int a = -15986400;
    private static final int b = -15459282;
    private static final int c = -14536622;
    private static final int d = -1;
    private static final int e = -5327162;

    private K56() {
    }

    static void a(GuiGraphicsExtractor g, int game, List<K55.C106> e, int n, int winner, float p, boolean running, int ax, int ay, int aw, int ah) {
        switch (game) {
            case 0: { K56.redlight(g, e, n, winner, p, ax, ay, aw, ah); break; }
            case 1: { K56.archery(g, e, n, winner, p, ax, ay, aw, ah); break; }
        }
    }

    // ---- shared easing / helpers ----
    private static float ease(float p) { return 1.0f - (float)Math.pow(1.0f - p, 3.0); }
    private static float easeIn(float p) { return p * p; }
    private static float easeIO(float p) { return p < 0.5f ? 2.0f * p * p : 1.0f - (float)Math.pow(-2.0f * p + 2.0f, 2.0) / 2.0f; }
    private static float lerp(float a, float b, float t) { return a + (b - a) * t; }
    private static int col(int i) { return K55.a(i); }
    private static long now() { return System.currentTimeMillis(); }
    private static float clamp01(float v) { return v < 0.0f ? 0.0f : (v > 1.0f ? 1.0f : v); }

    // which entrants to show (winner always included), capped for readability
    private static int[] vis(int n, int winner, int max) {
        if (n <= max) {
            int[] v = new int[n];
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
    // elimination order among the m shown slots (winner slot last), returns rank[slot] = when it's out
    private static int[] ranks(int m, int wp) {
        int[] ord = new int[m];
        int k = 0;
        for (int i = 1; i < m; ++i) ord[k++] = (wp + i) % m;
        ord[m - 1] = wp;
        int[] r = new int[m];
        for (int i = 0; i < m; ++i) r[ord[i]] = i;
        return r;
    }
    // progress point at which this slot is eliminated (winner => >1, never within the round)
    private static float elimP(int rank, int m) {
        return rank >= m - 1 ? 2.0f : (float)(rank + 1) / (float)Math.max(1, m - 1);
    }
    private static int leftCount(int m, float p) {
        return m - Math.min(m - 1, (int)(p * (float)(m - 1) + 1.0E-4f));
    }
    private static String name(List<K55.C106> e, int i) {
        return i >= 0 && i < e.size() ? e.get((int)i).a : "?";
    }
    private static String fit(String s, float size, float maxW) {
        if (s == null) return "";
        if (K18.a(s, size, K18.c) <= maxW) return s;
        while (s.length() > 1 && K18.a(s + "\u2026", size, K18.c) > maxW) s = s.substring(0, s.length() - 1);
        return s + "\u2026";
    }
    // soft panel background for an arena
    private static void field(GuiGraphicsExtractor g, int ax, int ay, int aw, int ah, int top, int bot) {
        K18.d(g, ax + 4, ay + 6, aw - 8, ah - 12, top, bot);
        K18.a(g, ax + 4, ay + 6, aw - 8, ah - 12, 6, 0, 0x22FFFFFF);
    }
    // small star/sparkle burst used for knock-outs
    private static void burst(GuiGraphicsExtractor g, float x, float y, float r, int c, float a) {
        K18.a(g, x, y, r, K18.a(c, 0.9f * a));
        K18.a(g, x, y, r * 0.55f, K18.a(-1, a));
    }

    // ---- Steve-body actors with the player's real head (or a Steve head) + MC-font name tags ----
    // Real player head (mc-heads serves a Steve head for unknown names); null only while loading.
    private static K75.Avatar headTex(String name) {
        String n = name == null ? "" : name.replaceAll("[^A-Za-z0-9_]", "");
        if (n.isEmpty() || n.length() > 16) {
            n = "MHF_Steve";
        }
        return K75.getRect("https://mc-heads.net/avatar/" + n + "/8.png");
    }
    // Simple Steve head placeholder shown while the real head is still loading.
    private static void steveHead(GuiGraphicsExtractor g, int x, int y, int s, float a) {
        K18.a(g, x, y, s, s, 1, K18.a(0xFFB58C64, a));
        K18.a(g, x, y, s, Math.max(1, Math.round((float)s * 0.3f)), 1, K18.a(0xFF3A2A1A, a));
        int ew = Math.max(1, Math.round((float)s * 0.16f));
        K18.a(g, Math.round((float)x + (float)s * 0.22f), Math.round((float)y + (float)s * 0.44f), ew, ew, K18.a(0xFF2B2B5A, a));
        K18.a(g, Math.round((float)x + (float)s * 0.6f), Math.round((float)y + (float)s * 0.44f), ew, ew, K18.a(0xFF2B2B5A, a));
    }
    // A Steve-ish body with the player's real head on top; feet at feetY, total height h.
    private static void actor(GuiGraphicsExtractor g, String name, float cx, float feetY, float h, float alpha, boolean win) {
        float w = h * 0.52f;
        float headS = h * 0.36f;
        float torsoH = h * 0.40f;
        float legH = Math.max(2.0f, h - headS - torsoH);
        int topY = Math.round(feetY - h);
        int acc = K32.a();
        int skin = 0xFFB58C64;
        int shirt = win ? acc : 0xFF2BAFAF;
        int pants = 0xFF46497F;
        if (win) {
            K18.a(g, cx, feetY - h * 0.5f, w * 0.95f, K18.a(acc, 0.24f * alpha));
        }
        int ty = Math.round((float)topY + headS);
        K18.a(g, Math.round(cx - w * 0.33f), ty, Math.max(1, Math.round(w * 0.66f)), Math.max(1, Math.round(torsoH)), 1, K18.a(shirt, alpha));
        K18.a(g, Math.round(cx - w * 0.5f), ty, Math.max(1, Math.round(w * 0.16f)), Math.max(1, Math.round(torsoH * 0.92f)), 1, K18.a(skin, alpha));
        K18.a(g, Math.round(cx + w * 0.34f), ty, Math.max(1, Math.round(w * 0.16f)), Math.max(1, Math.round(torsoH * 0.92f)), 1, K18.a(skin, alpha));
        int ly = Math.round((float)ty + torsoH);
        K18.a(g, Math.round(cx - w * 0.33f), ly, Math.max(1, Math.round(w * 0.31f)), Math.max(1, Math.round(legH)), 1, K18.a(pants, alpha));
        K18.a(g, Math.round(cx + w * 0.02f), ly, Math.max(1, Math.round(w * 0.31f)), Math.max(1, Math.round(legH)), 1, K18.a(pants, alpha));
        int hs = Math.max(3, Math.round(headS));
        int hx = Math.round(cx - (float)hs / 2.0f);
        K75.Avatar hd = K56.headTex(name);
        if (hd != null) {
            K18.a(g, hd.id, hx, topY, hs, hs, hd.w, hd.h, K18.a(-1, alpha));
        } else {
            K56.steveHead(g, hx, topY, hs, alpha);
        }
    }
    // Minecraft-font username tag centred at (cx, cy) with a subtle dark pill behind it.
    private static void tag(GuiGraphicsExtractor g, String name, float cx, float cy, float size, boolean win, float alpha) {
        String nm = K56.fit2(name, size, 96.0f);
        float tw = K18.a(nm, size, K18.MC) + 6.0f;
        float th = size + 3.0f;
        K18.a(g, Math.round(cx - tw / 2.0f), Math.round(cy - th / 2.0f), Math.max(1, Math.round(tw)), Math.max(1, Math.round(th)), 2, K18.a(0xCC000000, 0.72f * alpha));
        K18.b(g, nm, cx, cy, size, K18.a(win ? K32.a() : -1, alpha), K18.MC);
    }
    private static String fit2(String s, float size, float maxW) {
        if (s == null) return "";
        if (K18.a(s, size, K18.MC) <= maxW) return s;
        while (s.length() > 1 && K18.a(s + "\u2026", size, K18.MC) > maxW) s = s.substring(0, s.length() - 1);
        return s + "\u2026";
    }
    // stable pseudo-random in [0,1) from an integer seed (so positions don't jitter each frame)
    private static float rnd(int seed) {
        int h = seed * 374761393 + 668265263;
        h = (h ^ h >>> 13) * 1274126177;
        h ^= h >>> 16;
        return (float)(h & 0xFFFFFF) / 1.6777216E7f;
    }

    // =====================================================================================
    // 0 — PAPER PLANES : each entrant throws; shortest flight is eliminated, winner glides furthest
    // =====================================================================================
    // 0 — TOWER CLIMB : everyone scales a wall with their skin + name; winner reaches the TOP.
    private static void climb(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        // translucent brick wall so the world still shows through
        K18.d(g, ax, ay, aw, ah, 0xD69AA0A6, 0xD67E848A);
        for (int yy = ay + 18; yy < ay + ah; yy += 18) {
            K18.a(g, ax, yy, aw, 1, 0x22000000);
        }
        long t = K56.now();
        int acc = K32.a();
        int CAP = Math.min(n, 48);
        int[] vs = K56.vis(n, winner, CAP);
        int m = vs.length;
        int wp = K56.winPos(vs, winner);
        int[] rk = K56.ranks(m, wp);
        float topY = ay + 42.0f;
        float baseY = ay + ah - 24.0f;
        float lane = baseY - topY;
        // TOP line + a mid height marker
        K18.a(g, ax + 6, Math.round(topY), aw - 12, 1, 0x40FFFFFF);
        K18.a(g, "TOP", (float)(ax + 10), topY - 5.0f, 8.0f, 0xFFFFC24A, K18.MC);
        K18.a(g, ax + 6, Math.round((topY + baseY) / 2.0f), aw - 12, 1, 0x24FFFFFF);
        float wh = 0.0f;
        String wname = K56.name(e, winner);
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            float ep = K56.elimP(rk[i], m);
            float goal = win ? 1.0f : Math.min(0.9f, 0.22f + 0.66f * (1.0f - (float)rk[i] / (float)m));
            float cf = K56.ease(K56.clamp01(p / (win ? 1.0f : Math.max(0.2f, ep)))) * goal;
            float colx = ax + 22.0f + (aw - 44.0f) * K56.rnd(idx * 2 + 1);
            float wob = (float)Math.sin(t / 300.0 + (double)idx) * 2.0f;
            float feetY = baseY - lane * cf + wob;
            float hgt = 26.0f;
            K56.actor(g, K56.name(e, idx), colx, feetY, hgt, 1.0f, win && p >= 1.0f);
            K56.tag(g, K56.name(e, idx), colx, feetY - hgt - 6.0f, 7.0f, win, 1.0f);
            if (win) {
                wh = cf;
            }
        }
        // leaderboard pill, top-centre
        int metres = Math.round(40.0f + wh * 260.0f);
        String lead = "1st: " + K56.fit2(wname, 8.5f, 120.0f) + "  " + metres + "m";
        float lw = K18.a(lead, 8.5f, K18.MC) + 14.0f;
        float lx = ax + aw / 2.0f;
        K18.a(g, Math.round(lx - lw / 2.0f), ay + 6, Math.round(lw), 16, 3, K18.a(0xFF141414, 0.92f), K18.a(acc, 0.85f));
        K18.b(g, lead, lx, ay + 14.0f, 8.5f, 0xFFFFC24A, K18.MC);
    }

    // =====================================================================================
    // 1 — LAST STAND : fighters in a line, a strike takes one each round, last standing wins
    // =====================================================================================
    private static void laststand(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        K56.field(g, ax, ay, aw, ah, 0xFF241020, 0xFF120812);
        int CAP = 8;
        int[] vs = K56.vis(n, winner, CAP);
        int m = vs.length;
        int wp = K56.winPos(vs, winner);
        int[] rk = K56.ranks(m, wp);
        long t = K56.now();
        int acc = K32.a();
        float base = ay + ah - 20.0f;
        float slot = (aw - 24.0f) / (float)m;
        for (int i = 0; i < m; ++i) {
            float cx = ax + 12.0f + slot * ((float)i + 0.5f);
            int c0 = K56.col(vs[i]);
            float ep = K56.elimP(rk[i], m);
            boolean alive = p < ep;
            boolean win = i == wp && p >= 1.0f;
            float fell = alive ? 0.0f : K56.clamp01((p - ep) / 0.14f);
            float a = alive ? 1.0f : 1.0f - 0.8f * fell;
            float bob = alive ? (float)Math.sin(t / 260.0 + (double)i * 1.3) * 1.5f : 0.0f;
            float drop = fell * 20.0f;
            float h = 22.0f * (1.0f - 0.5f * fell);
            float hx = cx, hy = base - h + bob + drop;
            // body (capsule) + head
            K18.a(g, (int)(cx - 3.0f), (int)(hy), 6, (int)h, 3, K18.a(c0, a));
            K18.a(g, hx, hy - 1.0f, 3.4f, K18.a(win ? acc : c0, a));
            if (win) {
                K18.a(g, hx, hy - 1.0f, 6.0f, K18.a(acc, 0.3f));
                // little crown
                K18.a(g, (int)(cx - 4.0f), (int)(hy - 8.0f), 8, 3, K18.a(acc, 1.0f));
            }
            if (!alive && fell < 0.6f) K56.burst(g, hx, hy, 4.5f * (1.0f - fell), 0xFFFF5A5A, 1.0f - fell);
            // strike flash on the one being eliminated right now
            if (!alive && fell < 0.25f) {
                K18.a(g, (int)(cx - slot / 2.0f), (int)(ay + 8.0f), (int)slot, (int)(base - ay), K18.a(0xFFFF4D4D, 0.18f * (1.0f - fell / 0.25f)));
            }
            String nm = K56.fit(K56.name(e, vs[i]), 6.5f, slot - 1.0f);
            K18.b(g, nm, cx, base + 6.0f, 6.5f, K18.a(win ? acc : 0xFFD8DEE9, Math.max(0.35f, a)), K18.c);
        }
        // crosshair sweeping to the next target
        float sweep = (ax + 12.0f) + (aw - 24.0f) * K56.clamp01(p) * 0.98f;
        K18.a(g, (int)sweep, (int)(ay + 8.0f), 1, (int)(base - ay - 4.0f), K18.a(acc, 0.25f));
    }

    // =====================================================================================
    // 2 — DODGEBALL : dots on a court, balls streak across and knock players out, winner dodges
    // =====================================================================================
    private static void dodgeball(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        K56.field(g, ax, ay, aw, ah, 0xFF0C2030, 0xFF081521);
        int CAP = 10;
        int[] vs = K56.vis(n, winner, CAP);
        int m = vs.length;
        int wp = K56.winPos(vs, winner);
        int[] rk = K56.ranks(m, wp);
        long t = K56.now();
        int acc = K32.a();
        float cxA = ax + 10.0f, cyA = ay + 12.0f, wA = aw - 20.0f, hA = ah - 34.0f;
        // center court line
        K18.a(g, (int)(ax + aw / 2.0f), (int)cyA, 1, (int)hA, 0x33FFFFFF);
        int cols = Math.min(m, 4);
        int rows = (m + cols - 1) / cols;
        for (int i = 0; i < m; ++i) {
            int rcol = i % cols, rrow = i / cols;
            float px = cxA + wA * ((float)rcol + 0.5f) / (float)cols;
            float py = cyA + hA * ((float)rrow + 0.5f) / (float)rows;
            int c0 = K56.col(vs[i]);
            float ep = K56.elimP(rk[i], m);
            boolean alive = p < ep;
            boolean win = i == wp && p >= 1.0f;
            float hit = alive ? 0.0f : K56.clamp01((p - ep) / 0.13f);
            float a = alive ? 1.0f : 1.0f - 0.75f * hit;
            float dodge = alive ? (float)Math.sin(t / 220.0 + (double)i * 2.1) * 2.0f : hit * 6.0f;
            float r = win ? 6.0f : 5.0f;
            if (win) K18.a(g, px + dodge, py, r + 3.0f, K18.a(acc, 0.3f));
            K18.a(g, px + dodge, py, r, K18.a(win ? acc : c0, a));
            K18.a(g, px + dodge, py, r * 0.45f, K18.a(-1, 0.5f * a));
            if (!alive && hit < 0.5f) K56.burst(g, px + dodge, py, 5.0f * (1.0f - hit), 0xFFFFFFFF, 1.0f - hit);
            String nm = K56.fit(K56.name(e, vs[i]), 6.0f, wA / (float)cols - 2.0f);
            K18.b(g, nm, px + dodge, py + r + 1.0f, 6.0f, K18.a(win ? acc : 0xFFD8DEE9, Math.max(0.3f, a)), K18.c);
        }
        // a couple of balls streaking across
        for (int k = 0; k < 3; ++k) {
            float ph = ((t / 1000.0f) + k * 0.4f) % 1.0f;
            float bx = cxA + wA * (k % 2 == 0 ? ph : 1.0f - ph);
            float by = cyA + hA * (0.25f + 0.25f * k);
            K18.a(g, bx, by, 2.6f, K18.a(0xFFFFFFFF, 0.8f));
            K18.a(g, (int)(bx - 7.0f), (int)by, 7, 1, K18.a(0xFFFFFFFF, 0.3f));
        }
    }

    // =====================================================================================
    // 3 — KING OF THE HILL : players crowd a hill, the pushed-off slide away, last on top wins
    // =====================================================================================
    // 3 — MUSICAL CHAIRS : players orbit a ring of chairs; each round loses one; last one sits.
    private static void chairs(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        long t = K56.now();
        int acc = K32.a();
        int CAP = Math.min(n, 40);
        int[] vs = K56.vis(n, winner, CAP);
        int m = vs.length;
        int wp = K56.winPos(vs, winner);
        int[] rk = K56.ranks(m, wp);
        float cx = ax + aw / 2.0f;
        float cy = ay + ah / 2.0f + 8.0f;
        int rounds = Math.max(1, m - 1);
        int curRound = Math.min(rounds, 1 + (int)(p * (float)rounds));
        int chairsN = Math.max(1, m - curRound);
        int live = K56.leftCount(m, p);
        // chair ring (slowly rotating)
        float rx = aw * 0.30f;
        float ry = ah * 0.26f;
        int ring = Math.max(8, chairsN);
        for (int c = 0; c < ring; ++c) {
            double a = (double)c / (double)ring * Math.PI * 2.0 - Math.PI / 2.0 + t / 4200.0;
            float sxp = cx + (float)Math.cos(a) * rx;
            float syp = cy + (float)Math.sin(a) * ry;
            K18.a(g, Math.round(sxp - 3.0f), Math.round(syp - 3.0f), 6, 6, 1, K18.a(0xFFB07A3A, 0.85f));
            K18.a(g, Math.round(sxp - 3.0f), Math.round(syp - 1.0f), 6, 3, 1, K18.a(0xFF8A5A24, 0.85f));
        }
        // players orbit a larger ring; winner takes the centre at the end
        float orx = aw * 0.44f;
        float ory = ah * 0.40f;
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            float ep = K56.elimP(rk[i], m);
            boolean alive = p < ep || win;
            float fade = alive ? 1.0f : Math.max(0.12f, 1.0f - K56.clamp01((p - ep) / 0.14f));
            double a = (double)i / (double)m * Math.PI * 2.0 + t / 2600.0;
            float px = cx + (float)Math.cos(a) * orx;
            float py = cy + (float)Math.sin(a) * ory;
            if (win && p >= 1.0f) {
                px = cx;
                py = cy + 6.0f;
            }
            float hgt = 22.0f;
            K56.actor(g, K56.name(e, idx), px, py + hgt * 0.5f, hgt, fade, win && p >= 1.0f);
            K56.tag(g, K56.name(e, idx), px, py - hgt * 0.62f, 6.5f, win, fade);
        }
        // centre round announcement
        String r1 = "ROUND " + curRound + ": " + chairsN + " CHAIRS";
        K18.b(g, r1, cx, cy - 7.0f, 11.0f, 0xCC000000, K18.MC);
        K18.b(g, r1, cx, cy - 8.0f, 11.0f, -1, K18.MC);
        int out = m - live;
        if (out > 0 && p < 1.0f) {
            K18.b(g, out + (out == 1 ? " player had no chair!" : " players had no chair!"), cx, cy + 8.0f, 7.5f, 0xFFFF6B6B, K18.MC);
        }
    }

    // =====================================================================================
    // 4 — SNOWBALL FIGHT : row of players, snowballs splat the eliminated, winner glows
    // =====================================================================================
    // 2 — SNOWBALL FIGHT : a crowd pelted by a volley of snowballs; the hit topple, winner stands.
    private static void snowball(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        K18.d(g, ax, ay, aw, ah, 0xC81C2740, 0xC80D1626);
        K18.d(g, ax, ay + ah - Math.round((float)ah * 0.22f), aw, Math.round((float)ah * 0.22f), 0xDEE8F0FF, 0xDEC2D2E8);
        long t = K56.now();
        // falling snow
        for (int s = 0; s < 44; ++s) {
            float sx = ax + 6.0f + (float)(((long)(s * 61) + t / 22L) % (long)(aw - 12));
            float sy = ay + 6.0f + (float)(((long)(s * 47) + t / 12L) % (long)(ah - 12));
            K18.a(g, sx, sy, 1.2f, 0x66FFFFFF);
        }
        int CAP = Math.min(n, 40);
        int[] vs = K56.vis(n, winner, CAP);
        int m = vs.length;
        int wp = K56.winPos(vs, winner);
        int[] rk = K56.ranks(m, wp);
        int cols = Math.min(m, 10);
        int rows = (m + cols - 1) / cols;
        float cxA = ax + 34.0f, cyA = ay + 58.0f, wA = aw - 68.0f, hA = ah - 104.0f;
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            int rcol = i % cols;
            int rrow = i / cols;
            float px = cxA + wA * ((float)rcol + 0.5f) / (float)cols;
            float feetY = cyA + hA * ((float)rrow + 0.5f) / (float)Math.max(1, rows) + (float)Math.sin(t / 300.0 + (double)idx) * 1.5f;
            boolean win = i == wp;
            float ep = K56.elimP(rk[i], m);
            boolean alive = p < ep || win;
            float hit = alive ? 0.0f : K56.clamp01((p - ep) / 0.12f);
            float a = alive ? 1.0f : Math.max(0.12f, 1.0f - 0.8f * hit);
            K56.actor(g, K56.name(e, idx), px, feetY + hit * 14.0f, 22.0f, a, win && p >= 1.0f);
            K56.tag(g, K56.name(e, idx), px, feetY - 26.0f, 6.5f, win, a);
            if (!alive && hit < 0.5f) {
                float sp = hit / 0.5f;
                for (int k = 0; k < 6; ++k) {
                    double aa = (double)k / 6.0 * Math.PI * 2.0;
                    K18.a(g, px + (float)Math.cos(aa) * (4.0f + 8.0f * sp), feetY - 11.0f + (float)Math.sin(aa) * (4.0f + 8.0f * sp), 1.6f * (1.0f - sp), K18.a(-1, 1.0f - sp));
                }
            }
        }
        // a volley of snowballs streaking across
        for (int b = 0; b < 3; ++b) {
            float ph = ((float)t / 700.0f + (float)b * 0.33f) % 1.0f;
            float bx = K56.lerp(ax + 12.0f, ax + aw - 12.0f, ph);
            float by = (float)ay + 50.0f + (float)Math.sin((double)(ph * (float)Math.PI) + (double)b) * -18.0f + (float)ah * 0.3f;
            K18.a(g, bx, by, 3.0f, K18.a(-1, 0.95f));
            K18.a(g, bx, by, 5.0f, 0x44FFFFFF);
        }
    }

    // =====================================================================================
    // 5 — ARCHERY : a ranking list of shots; worst each round drops, winner lands the bullseye
    // =====================================================================================
    // 3 — ARCHERY : archers fire at a big target; wide shots drop out, winner hits the bullseye.
    private static void archery(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        K18.d(g, ax, ay, aw, ah, 0xC8201A10, 0xC8130F08);
        long t = K56.now();
        int acc = K32.a();
        int CAP = Math.min(n, 24);
        int[] vs = K56.vis(n, winner, CAP);
        int m = vs.length;
        int wp = K56.winPos(vs, winner);
        int[] rk = K56.ranks(m, wp);
        // big target on the right
        float tcx = ax + aw - 74.0f;
        float tcy = ay + ah * 0.5f;
        int[] rings = new int[]{0xFFEDEDED, 0xFF2B2B2B, 0xFF3A7BD5, 0xFFE0453E, 0xFFF2C14E};
        float[] rr = new float[]{50.0f, 39.0f, 28.0f, 18.0f, 9.0f};
        for (int r = 0; r < rings.length; ++r) {
            K18.a(g, tcx, tcy, rr[r], rings[r]);
        }
        K18.a(g, tcx, tcy, 4.0f, 0xFF111111);
        float left = ax + 44.0f;
        float top = ay + 56.0f;
        float bottom = ay + ah - 28.0f;
        float rowH = (bottom - top) / (float)Math.max(1, m);
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            float cy = top + rowH * ((float)i + 0.5f);
            float ep = K56.elimP(rk[i], m);
            boolean alive = p < ep || win;
            float fade = alive ? 0.0f : K56.clamp01((p - ep) / 0.14f);
            float a = alive ? 1.0f : Math.max(0.18f, 1.0f - 0.7f * fade);
            float bob = alive ? (float)Math.sin(t / 240.0 + (double)idx) * 1.2f : 6.0f * fade;
            K56.actor(g, K56.name(e, idx), left, cy + 11.0f + bob, 22.0f, a, win && p >= 1.0f);
            K56.tag(g, K56.name(e, idx), left, cy - 15.0f, 6.0f, win, a);
            // a bow beside the archer
            float bowX = left + 12.0f;
            K18.a(g, Math.round(bowX), Math.round(cy - 9.0f), 2, 18, K18.a(win ? acc : 0xFF8A5A2B, a));
            K18.a(g, Math.round(bowX - 1.0f), Math.round(cy - 9.0f), 1, 18, K18.a(0x66FFFFFF, a * 0.6f));
            // everyone keeps loosing big, clearly-visible arrows on a repeating cycle
            if (alive) {
                boolean stick = win && p >= 1.0f;
                float fc = stick ? 1.0f : ((float)t / 1150.0f + K56.rnd(idx)) % 1.0f;
                float endX = win ? tcx : tcx + 14.0f + K56.rnd(idx * 7) * 16.0f;
                float endY = win ? tcy : tcy + (K56.rnd(idx * 3) - 0.5f) * 54.0f;
                int shaft = win ? acc : 0xFFE8C87A;
                float arx;
                float ary;
                if (fc < 0.22f) {
                    float d = K56.clamp01(fc / 0.22f);   // drawing the arrow back on the bow
                    arx = bowX + 18.0f - 7.0f * d;
                    ary = cy;
                } else {
                    float fly = K56.ease(K56.clamp01((fc - 0.22f) / 0.62f));
                    arx = K56.lerp(bowX + 18.0f, endX, fly);
                    ary = K56.lerp(cy, endY, fly) - (float)Math.sin((double)fly * Math.PI) * 16.0f;  // arc through the air
                }
                // shaft
                K18.a(g, Math.round(arx - 18.0f), Math.round(ary - 1.0f), 18, 2, K18.a(shaft, a));
                // arrowhead + barbs
                K18.a(g, arx + 1.0f, ary, 2.4f, K18.a(win ? acc : 0xFFF4E4AC, a));
                K18.a(g, Math.round(arx - 3.0f), Math.round(ary - 3.0f), 3, 2, K18.a(shaft, a));
                K18.a(g, Math.round(arx - 3.0f), Math.round(ary + 2.0f), 3, 2, K18.a(shaft, a));
                // fletching (red/blue feathers at the tail)
                K18.a(g, Math.round(arx - 20.0f), Math.round(ary - 3.0f), 4, 2, K18.a(0xFFE24A4A, a));
                K18.a(g, Math.round(arx - 20.0f), Math.round(ary + 1.0f), 4, 2, K18.a(0xFF4A86E2, a));
            }
        }
        if (p >= 1.0f) {
            K18.a(g, tcx, tcy, 54.0f, K18.a(acc, 0.22f));
        }
    }

    // =====================================================================================
    // 6 — RED LIGHT, GREEN LIGHT : advance on green, anyone moving on red is out, winner reaches the line
    // =====================================================================================
    // 4 — RED LIGHT, GREEN LIGHT : advance on green; the ones caught topple, winner crosses.
    // Cumulative GREEN progress consumed by game-progress x, over PH alternating phases.
    private static float greenElapsed(float x, int PH, float band) {
        float total = 0.0f;
        for (int ph = 0; ph < PH; ++ph) {
            if ((ph & 1) == 0) {
                float a = (float)ph * band;
                float lo = Math.min(Math.max(x, a), a + band);
                total += lo - a;
            }
        }
        return total;
    }

    // RED LIGHT / GREEN LIGHT (Squid Game): all start on the line; a doll turns around.
    // Move while it's RED and you get shot; reach the FINISH line and you win.
    private static void redlight(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        K18.d(g, ax, ay, aw, ah, 0xC8241014, 0xC8120A0C);
        long t = K56.now();
        int acc = K32.a();
        int CAP = Math.min(n, 28);
        int[] vs = K56.vis(n, winner, CAP);
        int m = vs.length;
        int wp = K56.winPos(vs, winner);
        int[] rk = K56.ranks(m, wp);
        // alternating light phases over the game's progress, so shots land on RED
        int PH = 9;
        float band = 1.0f / (float)PH;
        int phase = Math.min(PH - 1, (int)(p * (float)PH));
        boolean green = (phase & 1) == 0;                 // doll faces AWAY on green (safe to move)
        float into = p * (float)PH - (float)phase;        // 0..1 through the current band
        int light = green ? 0xFF35D06A : 0xFFE5484D;
        float maxGreen = K56.greenElapsed(1.0f, PH, band);

        float startX = ax + 52.0f;
        float finishX = ax + aw - 70.0f;
        float lane = finishX - startX;
        float top = ay + 60.0f;
        float bottom = ay + ah - 20.0f;
        float rowH = (bottom - top) / (float)Math.max(1, m);

        // START + FINISH lines
        K18.a(g, (int)startX, (int)top - 6, 2, (int)(bottom - top) + 10, 0x66FFFFFF);
        K18.a(g, (int)finishX, (int)top - 6, 3, (int)(bottom - top) + 10, 0xAAFFE24A);
        K18.b(g, "START", startX, ay + 50.0f, 7.0f, 0xFF9AA2B3, K18.MC);
        K18.b(g, "FINISH", finishX, ay + 50.0f, 7.0f, 0xFFFFE24A, K18.MC);

        // the doll at the finish line, turning around
        float dcx = finishX + 28.0f;
        float dcy = ay + ah * 0.5f;
        float turn = K56.clamp01(into / 0.12f);           // narrows right after it spins
        float ws = 0.28f + 0.72f * turn;
        int dress = 0xFFE8862E, topc = 0xFFF2C84B, skin = 0xFFEFC9A0, hair = 0xFF3A2516;
        float bw = 18.0f * ws;
        K18.a(g, Math.round(dcx - bw / 2.0f), Math.round(dcy - 2.0f), Math.max(2, Math.round(bw)), 26, 2, dress);
        K18.a(g, Math.round(dcx - bw / 2.0f), Math.round(dcy - 10.0f), Math.max(2, Math.round(bw)), 9, 1, topc);
        float hw = 7.0f * ws;
        K18.a(g, dcx, dcy - 16.0f, Math.max(2.0f, hw), skin);
        if (green) {
            K18.a(g, dcx, dcy - 16.0f, Math.max(2.0f, hw), hair);     // back of head
            K18.a(g, dcx - hw, dcy - 15.0f, 2.4f, hair);              // pigtails
            K18.a(g, dcx + hw, dcy - 15.0f, 2.4f, hair);
        } else {
            K18.a(g, dcx, dcy - 20.0f, Math.max(2.0f, hw * 0.9f), hair);
            K18.a(g, dcx - hw * 0.4f, dcy - 16.0f, 1.5f, 0xFF111111);  // eyes
            K18.a(g, dcx + hw * 0.4f, dcy - 16.0f, 1.5f, 0xFF111111);
            K18.b(g, "!", dcx, dcy - 32.0f, 13.0f, 0xFFE5484D, K18.MC);
        }

        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            float cy = top + rowH * ((float)i + 0.5f);
            float ep = win ? 1.0f : K56.elimP(rk[i], m);
            boolean alive = p < ep || win;
            float dead = alive ? 0.0f : K56.clamp01((p - ep) / 0.09f);
            float a = alive ? 1.0f : Math.max(0.12f, 1.0f - 0.85f * dead);
            // distance travelled = GREEN time elapsed (frozen during RED); winner reaches the line
            float reachP = K56.greenElapsed(Math.min(p, win ? 1.0f : ep), PH, band) / maxGreen;
            float walk = alive && green ? (float)Math.sin(t / 90.0 + (double)idx * 1.6) * 2.2f : 0.0f;
            float px = startX + lane * reachP + (alive && green ? Math.abs(walk) : 0.0f);
            K56.actor(g, K56.name(e, idx), px, cy + 11.0f + walk + dead * 13.0f, 20.0f, a, win && p >= 1.0f);
            K56.tag(g, K56.name(e, idx), px, cy - 14.0f, 6.0f, win, a);
            // caught moving on red -> shot
            if (!alive && dead < 0.55f) {
                K56.burst(g, px, cy, 5.0f * (1.0f - dead), 0xFFE5484D, 1.0f - dead);
                K18.b(g, "\u2715", px, cy - 2.0f, 9.0f, K18.a(0xFFE5484D, 1.0f - dead), K18.c);
            }
        }
        // light banner
        String lbl = green ? "GREEN LIGHT" : "RED LIGHT";
        float lw = K18.a(lbl, 11.0f, K18.MC) + 16.0f;
        float lx = ax + aw / 2.0f;
        K18.a(g, Math.round(lx - lw / 2.0f), ay + 8, Math.round(lw), 18, 4, K18.a(light, 0.92f));
        K18.b(g, lbl, lx, ay + 17.0f, 11.0f, 0xFF0B0D12, K18.MC);
    }

    // =====================================================================================
    // 7 — SHRINKING ISLAND : the island sinks, outer players fall into the water, center survives
    // =====================================================================================
    private static void island(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        K56.field(g, ax, ay, aw, ah, 0xFF0A2A3A, 0xFF061A26);
        int CAP = 10;
        int[] vs = K56.vis(n, winner, CAP);
        int m = vs.length;
        int wp = K56.winPos(vs, winner);
        int[] rk = K56.ranks(m, wp);
        long t = K56.now();
        int acc = K32.a();
        float cx = ax + aw / 2.0f, cy = ay + ah / 2.0f + 2.0f;
        float maxR = Math.min(aw, ah) / 2.0f - 14.0f;
        float curR = K56.lerp(maxR, maxR * 0.2f, K56.easeIO(K56.clamp01(p)));
        // water rings
        for (int w = 0; w < 3; ++w) {
            float wr = maxR + 2.0f + (float)((t / 40.0f + w * 10) % 10.0f);
            K18.a(g, cx, cy, wr, K18.a(0xFF2E7FB0, 0.12f));
        }
        // island
        K18.a(g, cx, cy, curR + 2.0f, 0xFF6B4A2A);
        K18.a(g, cx, cy, curR, 0xFF3FA564);
        K18.a(g, cx, cy, curR * 0.6f, 0xFF4FBE74);
        for (int i = 0; i < m; ++i) {
            int c0 = K56.col(vs[i]);
            float ep = K56.elimP(rk[i], m);
            boolean alive = p < ep;
            boolean win = i == wp && p >= 1.0f;
            float sink = alive ? 0.0f : K56.clamp01((p - ep) / 0.16f);
            float a = alive ? 1.0f : 1.0f - 0.82f * sink;
            // survivors crowd toward the center as it shrinks; winner ends dead center
            float ringFrac = win ? 0.0f : (alive ? 0.4f + 0.45f * K56.clamp01(p / Math.max(0.001f, ep)) : 1.05f);
            double ang = (double)i / (double)m * Math.PI * 2.0 + t / 1600.0;
            float rr = (win ? curR * 0.0f : curR * ringFrac);
            float px = cx + (float)Math.cos(ang) * rr;
            float py = cy + (float)Math.sin(ang) * rr + sink * 14.0f;
            float r = win ? 5.5f : 4.5f;
            if (win) K18.a(g, px, py, r + 3.0f, K18.a(acc, 0.3f));
            K18.a(g, px, py, r, K18.a(win ? acc : c0, a));
            K18.a(g, px, py - 0.5f, r * 0.45f, K18.a(-1, 0.5f * a));
            if (!alive && sink < 0.5f) {
                K18.a(g, px, py, r + 5.0f * (sink / 0.5f), K18.a(0xFF2E7FB0, 0.4f * (1.0f - sink / 0.5f)));
            }
            String nm = K56.fit(K56.name(e, vs[i]), 6.0f, 42.0f);
            K18.b(g, nm, px, py + r + 1.0f, 6.0f, K18.a(win ? acc : 0xFFE6ECF5, Math.max(0.3f, a)), K18.c);
        }
    }
}

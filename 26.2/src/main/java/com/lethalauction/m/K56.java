/*
 * Lethal Client — giveaway elimination games (remake, detailed pass).
 * Fully local: no network, no mc-heads. Simple blocky mini-figures + username chips.
 * Curved + transparent arena (no string lights). Random elimination order, real deaths,
 * a claw that lowers / grabs / carries / drops, unrushed pacing.
 */
package com.lethalauction.m;

import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class K56 {
    static final String[] NAMES = new String[]{"50/50 Lava", "Trapdoor", "Meteor"};
    private static final int[] TAGS = new int[]{0xFF54C7D4, 0xFFD99A4E, 0xFFD46BA0, 0xFF6BBE5A, 0xFF9B8CEA, 0xFFE0C04E, 0xFFE0643A, 0xFF4EC98B};

    private K56() {
    }

    static void a(GuiGraphicsExtractor g, int game, List<K55.C106> e, int n, int winner, float p, boolean running, int ax, int ay, int aw, int ah) {
        switch (game) {
            case 0: { lava(g, e, n, winner, p, ax, ay, aw, ah); break; }
            case 1: { trapdoor(g, e, n, winner, p, ax, ay, aw, ah); break; }
            case 2: { meteor(g, e, n, winner, p, ax, ay, aw, ah); break; }
            default: { lava(g, e, n, winner, p, ax, ay, aw, ah); }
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
    // RANDOM elimination order (stable per game), winner always last out
    private static int[] ranks(int m, int wp) {
        int[] order = new int[m];
        int k = 0;
        for (int i = 0; i < m; ++i) if (i != wp) order[k++] = i;
        for (int i = k - 1; i > 0; --i) {
            int j = (int)(rnd(wp * 131 + i * 977 + 5) * (float)(i + 1));
            if (j < 0) j = 0; if (j > i) j = i;
            int t = order[i]; order[i] = order[j]; order[j] = t;
        }
        if (m > 0) order[m - 1] = wp;
        int[] r = new int[m];
        for (int i = 0; i < m; ++i) r[order[i]] = i;
        return r;
    }
    private static float elimP(int rank, int m) {
        // Every non-winner is eliminated within the first 88% so only the winner is left
        // standing for the finale (no "3 people left and a winner gets picked").
        return rank >= m - 1 ? 2.0f : 0.88f * (float)(rank + 1) / (float)Math.max(1, m - 1);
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

    // ---- chrome: full-screen games are frameless; only the small HUD widget keeps a panel ----
    private static void frame(GuiGraphicsExtractor g, int ax, int ay, int aw, int ah, int border) {
        if (aw < 420) {
            K18.a(g, ax, ay, aw, ah, 14, 0x5E0A0D14, K18.a(border, 0.9f));
            K18.a(g, ax + 2, ay + 2, aw - 4, ah - 4, 12, 0, 0x14FFFFFF);
        }
    }
    private static int[] arena(GuiGraphicsExtractor g, int ax, int ay, int aw, int ah) {
        if (aw < 420) {
            int ix = ax + 12, iy = ay + 36, iw = aw - 24, ih = ah - 48;
            K18.a(g, ix, iy, iw, ih, 8, 0x4D000000, 0x26FFFFFF);
            return new int[]{ix, iy, iw, ih};
        }
        // full-screen: no panel; leave room up top for the header + eliminated feed
        return new int[]{ax + 18, ay + 44, aw - 36, ah - 60};
    }
    private static void header(GuiGraphicsExtractor g, int ax, int ay, int aw, String title, int titleCol, String sub, int aliveN, int totalN, String extra) {
        K18.a(g, title, (float)(ax + 16), (float)(ay + 15), 12.0f, titleCol, K18.MC);
        float tw = K18.a(title + "  ", 12.0f, K18.MC);
        K18.a(g, sub, (float)(ax + 16) + tw, (float)(ay + 15), 9.0f, 0xFF9AA2AE, K18.MC);
        K18.c(g, "ALIVE " + aliveN + " / " + totalN, (float)(ax + aw - 16), (float)(ay + 15), 11.0f, -1, K18.MC);
        if (extra != null) K18.c(g, extra, (float)(ax + aw - 16), (float)(ay + 31), 9.0f, 0xFFB9C0CC, K18.MC);
    }

    // ---- figures + chips ----
    // a few "skins" so the crowd isn't all Steve: normal tones, plus zombie / husk / pale
    private static final int[] SKIN = new int[]{0xFFD9A066, 0xFFF0C8A0, 0xFFB5794B, 0xFF8D5A3A, 0xFF5FA860, 0xFFC98F6B, 0xFF7FA98A, 0xFFE8D2B0};
    private static final int ZOMBIE = 0xFF5FA860, HUSK = 0xFF7FA98A;
    private static void figure(GuiGraphicsExtractor g, float cx, float feetY, float h, int shirt, float a, int idx) {
        int skin = SKIN[Math.floorMod(idx * 5 + 1, SKIN.length)];
        boolean mob = skin == ZOMBIE || skin == HUSK;
        int pants = mob ? 0xFF35506E : 0xFF3C4A6B;
        int sh = mob ? (skin == ZOMBIE ? 0xFF2E6B8E : 0xFF9C8A5E) : shirt;   // mobs wear their own torn shirt
        float hd = h * 0.34f;
        float bodyH = h * 0.38f;
        float legH = Math.max(2.0f, h - hd - bodyH);
        float w = h * 0.5f;
        float topY = feetY - h;
        K18.a(g, Math.round(cx - hd / 2.0f), Math.round(topY), Math.max(2, Math.round(hd)), Math.max(2, Math.round(hd)), 1, K18.a(skin, a));
        int ew = Math.max(1, Math.round(hd * 0.16f));
        int eye = mob ? 0xFF101A10 : 0xFF27314A;
        K18.a(g, Math.round(cx - hd * 0.26f), Math.round(topY + hd * 0.42f), ew, ew, K18.a(eye, a));
        K18.a(g, Math.round(cx + hd * 0.12f), Math.round(topY + hd * 0.42f), ew, ew, K18.a(eye, a));
        K18.a(g, Math.round(cx - w * 0.3f), Math.round(topY + hd), Math.max(2, Math.round(w * 0.6f)), Math.max(2, Math.round(bodyH)), 1, K18.a(sh, a));
        float ly = topY + hd + bodyH;
        K18.a(g, Math.round(cx - w * 0.28f), Math.round(ly), Math.max(1, Math.round(w * 0.22f)), Math.max(1, Math.round(legH)), 1, K18.a(pants, a));
        K18.a(g, Math.round(cx + w * 0.06f), Math.round(ly), Math.max(1, Math.round(w * 0.22f)), Math.max(1, Math.round(legH)), 1, K18.a(pants, a));
    }
    // figure with the username chip under it
    private static void who(GuiGraphicsExtractor g, String nm, float cx, float feetY, float h, int shirt, float a, boolean win, float maxW, int idx) {
        // No winner highlight during play — the winner must stay a mystery until the reveal.
        figure(g, cx, feetY, h, shirt, a, idx);
        String s = fit(nm, 6.5f, maxW);
        if (!s.isEmpty()) {
            K18.b(g, s, cx + 0.6f, feetY + 6.0f, 6.5f, K18.a(0xFF0A0C10, a * 0.6f), K18.MC);
            K18.b(g, s, cx, feetY + 5.4f, 6.5f, K18.a(-1, a), K18.MC);
        }
    }
    // big winner figure for the full-screen zoom-in reveal
    static void bigFigure(GuiGraphicsExtractor g, float cx, float feetY, float h, int idx) {
        K18.a(g, cx, feetY - h * 0.5f, h * 0.64f, K18.a(K32.a(), 0.18f));
        K18.a(g, cx, feetY - h * 0.5f, h * 0.44f, K18.a(K32.a(), 0.16f));
        figure(g, cx, feetY, h, K32.a(), 1.0f, idx);
    }
    private static void chip(GuiGraphicsExtractor g, String nm, float cx, float cy, int bg, float a) {
        String s = fit(nm, 7.0f, 76.0f);
        float w = K18.a(s, 7.0f, K18.MC) + 9.0f;
        float h = 12.0f;
        K18.a(g, Math.round(cx - w / 2.0f), Math.round(cy - h / 2.0f) + 1, Math.round(w), Math.round(h), 3, K18.a(0xFF0A0C10, 0.35f * a));
        K18.a(g, Math.round(cx - w / 2.0f), Math.round(cy - h / 2.0f), Math.round(w), Math.round(h), 3, K18.a(bg, a));
        K18.b(g, s, cx, cy, 7.0f, K18.a(0xFF161B12, Math.min(1.0f, a + 0.12f)), K18.MC);
    }

    // top-right "ELIMINATED" feed: who just got knocked out (newest on top)
    private static void feed(GuiGraphicsExtractor g, List<K55.C106> e, int[] vs, int[] rk, int m, float p, int ix, int iy, int iw) {
        int cap = 8;
        float[] be = new float[cap];
        int[] bs = new int[cap];
        int cnt = 0;
        for (int i = 0; i < m; ++i) {
            float ev = elimP(rk[i], m);
            if (ev > p || ev > 1.0f) continue;
            if (cnt < cap) { be[cnt] = ev; bs[cnt] = i; ++cnt; }
            else {
                int mi = 0;
                for (int k = 1; k < cap; ++k) if (be[k] < be[mi]) mi = k;
                if (ev > be[mi]) { be[mi] = ev; bs[mi] = i; }
            }
        }
        if (cnt == 0) return;
        for (int a = 0; a < cnt; ++a) for (int b = a + 1; b < cnt; ++b) if (be[b] > be[a]) {
            float te = be[a]; be[a] = be[b]; be[b] = te; int ts = bs[a]; bs[a] = bs[b]; bs[b] = ts;
        }
        float rx = ix + iw - 8;
        float ry = iy + 6;
        K18.c(g, "ELIMINATED", rx, ry, 9.0f, 0xFF86E08A, K18.MC);
        for (int i = 0; i < cnt; ++i) {
            float age = p - be[i];
            float a = clamp01(1.0f - age / 0.6f) * 0.55f + 0.45f;
            String s = fit(name(e, vs[bs[i]]), 8.0f, 150.0f) + " out";
            float w = K18.a(s, 8.0f, K18.MC);
            K18.a(g, Math.round(rx - w - 5), Math.round(ry + 11 + i * 12), Math.round(w + 7), 11, 2, K18.a(0xFF000000, 0.4f * a));
            K18.c(g, s, rx, ry + 16.5f + i * 12, 8.0f, K18.a(0xFFCDEFCE, a), K18.MC);
        }
    }

    // =====================  CLAW  =====================
    private static void claw(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        int acc = K32.a();
        frame(g, ax, ay, aw, ah, 0xFFF2A341);
        int[] A = arena(g, ax, ay, aw, ah);
        int ix = A[0], iy = A[1], iw = A[2], ih = A[3];
        int railY = iy + 14;
        int CAP = Math.min(Math.max(n, 1), 46);
        int[] vs = vis(n, winner, CAP);
        int m = vs.length;
        int wp = winPos(vs, winner);
        int[] rk = ranks(m, wp);
        int aliveV = 0;
        for (int i = 0; i < m; ++i) if (p < elimP(rk[i], m)) ++aliveV;
        int aliveN = Math.max(1, Math.round((float)n * (float)aliveV / (float)Math.max(1, m)));
        header(g, ax, ay, aw, "CLAW", 0xFFF2C14E, "The claw picks its prize", aliveN, n, null);

        // rail + the OUT chute at the far right
        K18.a(g, ix + 10, railY, iw - 20, 2, 0x55FFFFFF);
        for (int x = ix + 18; x < ix + iw - 14; x += 46) K18.a(g, x, railY - 1, 3, 3, 0xFFE0453E);
        int binW = 46, binH = 30;
        int binX = ix + iw - binW - 8, binY = iy + ih - binH - 6;
        K18.a(g, binX, binY, binW, binH, 4, 0x80000000, 0x44FFFFFF);
        K18.a(g, binX + 5, binY + 5, binW - 10, binH - 14, 2, 0xB3000000);
        K18.b(g, "OUT", (float)(binX + binW / 2), (float)(binY + binH - 6), 7.5f, 0xFFE0453E, K18.MC);
        float binMouthX = binX + binW / 2.0f, binMouthY = binY + 4.0f;

        boolean finale = p > 0.88f;
        // which chip the claw is currently working on = next one due out
        int target = -1; float tE = 2.0f;
        for (int i = 0; i < m; ++i) {
            if (i == wp) continue;
            float ev = elimP(rk[i], m);
            if (ev > p && ev < tE) { tE = ev; target = i; }
        }
        // claw cycle phase derived from the imminent elimination window
        float cycleP;
        if (finale) cycleP = clamp01((p - 0.88f) / 0.12f);
        else if (target >= 0) {
            float prevE = tE - (1.0f / (float)Math.max(1, m - 1));
            cycleP = clamp01((p - prevE) / Math.max(1.0E-4f, tE - prevE));
        } else cycleP = 0.0f;

        // draw all living chips at their field spots (the grabbed one is drawn on the claw)
        float tgx = ix + iw / 2.0f, tgy = iy + ih * 0.5f;
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            float px = ix + 24.0f + rnd(idx * 31 + 5) * (float)(iw - 90);
            float py = iy + 34.0f + rnd(idx * 17 + 9) * (float)(ih - 60);
            if (win) { tgx = px; tgy = py; }
            float ev = elimP(rk[i], m);
            if (!win && p >= ev) continue;               // already removed
            if (i == target && cycleP > 0.45f && !finale) { tgx = px; tgy = py; continue; } // on the claw now
            if (win && finale) continue;                  // winner rides the claw in the finale
            float a = 1.0f;
            if (!win && i == target && cycleP > 0.3f) a = 1.0f;
            chip(g, name(e, idx), px, py, tagCol(idx), a);
        }

        // ---- the claw itself: approach -> lower -> grab -> lift -> carry -> drop ----
        float clawX, tipY; boolean closed; float carried = -1.0f; // carried chip alpha (-1 none)
        float restX = ix + 26.0f;
        if (finale) {
            // grab winner, lift to centre-top as the prize
            float ph = cycleP;
            float cxp = tgx, cyp = tgy;
            if (ph < 0.3f) { clawX = lerp(restX, tgx, ease(ph / 0.3f)); tipY = railY + 10.0f; closed = false; }
            else if (ph < 0.5f) { clawX = tgx; tipY = lerp(railY + 10.0f, tgy - 8.0f, ease((ph - 0.3f) / 0.2f)); closed = false; }
            else { float u = ease(clamp01((ph - 0.5f) / 0.5f)); clawX = lerp(tgx, ix + iw / 2.0f, u); tipY = lerp(tgy - 8.0f, railY + 30.0f, u); closed = true; }
            if (ph >= 0.5f) chip(g, name(e, winner), clawX, tipY + 12.0f, tagCol(winner), 1.0f);
        } else if (target >= 0) {
            float ph = cycleP;
            if (ph < 0.25f) { clawX = lerp(restX, tgx, ease(ph / 0.25f)); tipY = railY + 10.0f; closed = false; }
            else if (ph < 0.45f) { clawX = tgx; tipY = lerp(railY + 10.0f, tgy - 8.0f, ease((ph - 0.25f) / 0.2f)); closed = false; }
            else if (ph < 0.55f) { clawX = tgx; tipY = tgy - 8.0f; closed = true; }
            else if (ph < 0.72f) { float u = ease((ph - 0.55f) / 0.17f); clawX = tgx; tipY = lerp(tgy - 8.0f, railY + 10.0f, u); closed = true; carried = 1.0f; }
            else if (ph < 0.9f) { float u = ease((ph - 0.72f) / 0.18f); clawX = lerp(tgx, binMouthX, u); tipY = railY + 10.0f; closed = true; carried = 1.0f; }
            else { float u = ease((ph - 0.9f) / 0.1f); clawX = binMouthX; tipY = lerp(railY + 10.0f, binMouthY, u); closed = u < 0.7f; carried = u < 0.7f ? 1.0f : 0.0f; }
            if (carried > 0.0f) chip(g, name(e, vs[target]), clawX, tipY + 12.0f, tagCol(vs[target]), carried);
        } else {
            clawX = ix + iw / 2.0f + (float)Math.sin(now() / 650.0) * (iw * 0.28f);
            tipY = railY + 10.0f; closed = false;
        }
        // cable + head + prongs
        K18.a(g, Math.round(clawX - 1), railY, 2, Math.max(1, Math.round(tipY - railY)), 0xFFBFC6D2);
        K18.a(g, Math.round(clawX - 7), Math.round(tipY - 2), 14, 4, 1, 0xFFE2E7EF);           // wrist/motor
        K18.a(g, Math.round(clawX - 8), Math.round(tipY - 5), 16, 3, 1, 0xFFAAB2BE);
        int spread = closed ? 2 : 7;
        K18.a(g, Math.round(clawX - spread - 2), Math.round(tipY + 2), 3, 9, 1, 0xFFC6CCD6);   // left prong
        K18.a(g, Math.round(clawX + spread - 1), Math.round(tipY + 2), 3, 9, 1, 0xFFC6CCD6);   // right prong
        K18.a(g, Math.round(clawX - spread - 2), Math.round(tipY + 9), 4, 3, 1, 0xFFAAB2BE);   // left tip
        K18.a(g, Math.round(clawX + spread - 2), Math.round(tipY + 9), 4, 3, 1, 0xFFAAB2BE);   // right tip

        feed(g, e, vs, rk, m, p, ix, iy, iw);
    }

    // =====================  50/50 LAVA  =====================
    private static void lava(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        int acc = K32.a();
        long t = now();
        int rounds = 7;
        int round = Math.min(rounds, (int)(p * rounds) + 1);
        frame(g, ax, ay, aw, ah, 0xFFE0453E);
        int[] A = arena(g, ax, ay, aw, ah);
        int ix = A[0], iy = A[1], iw = A[2], ih = A[3];
        int CAP = Math.min(Math.max(n, 1), 120);
        int[] vs = vis(n, winner, CAP);
        int m = vs.length;
        int wp = winPos(vs, winner);
        int[] rk = ranks(m, wp);
        int aliveV = 0;
        for (int i = 0; i < m; ++i) if (p < elimP(rk[i], m)) ++aliveV;
        int aliveN = Math.max(1, Math.round((float)n * (float)aliveV / (float)Math.max(1, m)));
        header(g, ax, ay, aw, "50/50 LAVA", 0xFFE0453E, "Half the floor is lava. Pick a side!", aliveN, n, "ROUND " + round + " / " + rounds);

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
            float heat = win ? 0.0f : clamp01((p - (ev - 0.10f)) / 0.10f);   // this cell turns to lava before its occupant dies
            boolean dead = !win && p >= ev;
            // floor cell
            if (dead) {
                K18.a(g, Math.round(x0 + 1), Math.round(y0 + 1), Math.max(2, Math.round(cw - 2)), Math.max(2, Math.round(chH - 2)), 1, 0xC0160A06); // charred pit
            } else if (heat > 0.01f) {
                int hot = K18.a(0xFF5A2410, 0xFFFF6A1E, easeIn(heat));
                K18.a(g, Math.round(x0 + 1), Math.round(y0 + 1), Math.max(2, Math.round(cw - 2)), Math.max(2, Math.round(chH - 2)), 1, hot);
                // bubbling lava specks
                for (int b = 0; b < 2; ++b) {
                    float bx = x0 + 3 + rnd(idx * 7 + b) * (cw - 6);
                    float by = y0 + 3 + ((rnd(idx * 5 + b) + (float)(t % 1000) / 1000.0f) % 1.0f) * (chH - 6);
                    K18.a(g, bx, by, 1.2f + heat, K18.a(0xFFFFD36A, 0.7f * heat));
                }
            } else {
                // All alive cells look identical — the winner must NOT be a different colour (no highlight).
                K18.a(g, Math.round(x0 + 1), Math.round(y0 + 1), Math.max(2, Math.round(cw - 2)), Math.max(2, Math.round(chH - 2)), 1, K18.a(0xFF6B4A2E, 0.85f));
            }
            // occupant: stand, then burn + fall into the lava at death
            float a = 1.0f, drop = 0.0f;
            if (dead) continue;
            if (!win && p >= ev - 0.06f) {
                float td = clamp01((p - (ev - 0.06f)) / 0.06f);
                a = 1.0f - td * 0.85f; drop = easeIn(td) * chH * 0.7f;
            }
            who(g, name(e, idx), x0 + cw * 0.5f, y0 + chH * 0.62f + drop, Math.min(13.0f, chH * 0.56f), tagCol(idx), a, win, cw - 6.0f, idx);
        }
        feed(g, e, vs, rk, m, p, ix, iy, iw);
        K18.b(g, "50 / 50. No pressure.", (float)(ix + iw / 2), (float)(iy + ih - 8), 9.0f, 0x88FFFFFF, K18.MC);
    }

    // =====================  TRAPDOOR  =====================
    private static void trapdoor(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        int acc = K32.a();
        frame(g, ax, ay, aw, ah, 0xFF5AA0E0);
        int[] A = arena(g, ax, ay, aw, ah);
        int ix = A[0], iy = A[1], iw = A[2], ih = A[3];
        int CAP = Math.min(Math.max(n, 1), 60);
        int[] vs = vis(n, winner, CAP);
        int m = vs.length;
        int wp = winPos(vs, winner);
        int[] rk = ranks(m, wp);   // random order -> players drop in no particular arrangement
        int aliveV = 0;
        for (int i = 0; i < m; ++i) if (p < elimP(rk[i], m)) ++aliveV;
        int aliveN = Math.max(1, Math.round((float)n * (float)aliveV / (float)Math.max(1, m)));
        header(g, ax, ay, aw, "TRAPDOOR", 0xFF8AC4FF, "Keep dropping \u2014 last one wins", aliveN, n, null);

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
            float openT = win ? 0.0f : clamp01((p - (ev - 0.05f)) / 0.05f);
            float inset = openT * (Math.min(cw, chH) * 0.5f);
            // panel with a seam down the middle (two hatches swinging open)
            if (openT < 0.99f) {
                // Winner's panel looks exactly like any other closed panel — no highlight.
                int panel = win ? K18.a(0xFF6E89A8, 0.9f) : K18.a(0xFF6E89A8, 0.9f * (1.0f - openT));
                K18.a(g, Math.round(x0 + 1 + inset), Math.round(y0 + 1 + inset), Math.max(1, Math.round(cw - 2 - inset * 2)), Math.max(1, Math.round(chH - 2 - inset * 2)), 1, panel);
                if (openT < 0.1f) K18.a(g, Math.round(x0 + cw * 0.5f), Math.round(y0 + 2), 1, Math.max(1, Math.round(chH - 4)), 0x33000000);
            } else {
                K18.a(g, Math.round(x0 + 1), Math.round(y0 + 1), Math.max(2, Math.round(cw - 2)), Math.max(2, Math.round(chH - 2)), 1, 0x66000000); // void
            }
            float a = 1.0f, drop = 0.0f;
            if (!win && p >= ev - 0.05f) {
                float td = clamp01((p - (ev - 0.05f)) / 0.14f);
                drop = easeIn(td) * chH * 1.6f; a = 1.0f - clamp01((td - 0.45f) / 0.55f);
            }
            if (p >= ev && a <= 0.02f) continue;
            who(g, name(e, idx), x0 + cw * 0.5f, y0 + chH * 0.6f + drop, Math.min(13.0f, chH * 0.58f), tagCol(idx), a, win, cw - 6.0f, idx);
        }
        feed(g, e, vs, rk, m, p, ix, iy, iw);
    }

    // =====================  METEOR  =====================
    private static void meteor(GuiGraphicsExtractor g, List<K55.C106> e, int n, int winner, float p, int ax, int ay, int aw, int ah) {
        int acc = K32.a();
        long t = now();
        frame(g, ax, ay, aw, ah, 0xFFB06BE0);
        int[] A = arena(g, ax, ay, aw, ah);
        int ix = A[0], iy = A[1], iw = A[2], ih = A[3];
        for (int i = 0; i < 30; ++i) {
            float sx = ix + 8 + rnd(i * 13) * (iw - 16);
            float sy = iy + 8 + rnd(i * 29 + 1) * (ih - 16);
            K18.a(g, Math.round(sx), Math.round(sy), 1, 1, K18.a(-1, 0.16f + 0.12f * (float)Math.sin(t / 500.0 + i)));
        }
        int CAP = Math.min(Math.max(n, 1), 50);
        int[] vs = vis(n, winner, CAP);
        int m = vs.length;
        int wp = winPos(vs, winner);
        int[] rk = ranks(m, wp);
        int aliveV = 0;
        for (int i = 0; i < m; ++i) if (p < elimP(rk[i], m)) ++aliveV;
        int aliveN = Math.max(1, Math.round((float)n * (float)aliveV / (float)Math.max(1, m)));
        header(g, ax, ay, aw, "METEOR", 0xFFC79BEA, "Dodge the falling meteors", aliveN, n, null);
        // each player is struck by a meteor that actually dives onto them at the elimination moment
        for (int i = 0; i < m; ++i) {
            int idx = vs[i];
            boolean win = i == wp;
            float px = ix + 24.0f + rnd(idx * 37 + 2) * (float)(iw - 48);
            float py = iy + 30.0f + rnd(idx * 19 + 6) * (float)(ih - 52);
            float bob = (float)Math.sin(t / 240.0 + idx) * 1.2f;
            float ev = elimP(rk[i], m);
            if (win) {   // winner is never hit — last one standing
                who(g, name(e, idx), px, py + bob, 13.0f, tagCol(idx), 1.0f, win, 72.0f, idx);
                continue;
            }
            if (p >= ev) {   // meteor has landed: impact crater burst, figure gone
                float td = clamp01((p - ev) / 0.06f);
                if (td >= 1.0f) continue;
                K18.a(g, px, py, 5.0f + td * 16.0f, K18.a(0xFFFF7A3A, (1.0f - td) * 0.8f));
                K18.a(g, px, py, 2.0f + td * 8.0f, K18.a(0xFFFFE6A0, (1.0f - td) * 0.75f));
                who(g, name(e, idx), px, py + bob, 13.0f, tagCol(idx), 1.0f - td, win, 72.0f, idx);
                continue;
            }
            who(g, name(e, idx), px, py + bob, 13.0f, tagCol(idx), 1.0f, win, 72.0f, idx);
            // meteor diving straight toward this player in the final moments before the hit
            float mprog = clamp01((p - (ev - 0.09f)) / 0.09f);
            if (mprog > 0.0f) {
                float e2 = easeIn(mprog);
                float my = lerp((float)(iy - 24), py - 8.0f, e2);
                float mx = px + (1.0f - e2) * 8.0f;
                for (int k = 0; k < 8; ++k) {
                    float a = (0.95f - k * 0.11f) * Math.min(1.0f, mprog * 2.0f);
                    if (a <= 0.0f) continue;
                    K18.a(g, mx + k * 1.0f, my - k * 3.4f, 3.2f - k * 0.3f, K18.a(k < 2 ? 0xFFFFE08A : (k < 4 ? 0xFFFF9A3A : 0xFFE0643A), a));
                }
            }
        }
        feed(g, e, vs, rk, m, p, ix, iy, iw);
    }
}

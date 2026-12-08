package com.lethalauction.m;

import com.lethalauction.auction.Auctions;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;

/**
 * A phone in Minecraft: a home screen of apps you tap into, including a vertical
 * swipe/scroll feed. Pure 2D on the K18 draw API; never pauses the game so music
 * keeps playing. Opened with the Phone key.
 */
public class K67 extends Screen {

    private static final class Hit {
        final float x, y, w, h; final Runnable r;
        Hit(float x, float y, float w, float h, Runnable r) { this.x = x; this.y = y; this.w = w; this.h = h; this.r = r; }
        boolean in(double px, double py) { return px >= x && px < x + w && py >= y && py < y + h; }
    }

    // ---- feed content ----
    private static final String[] FEED_USER = {"@notch", "@donutsmp", "@creeper_aw", "@enderman", "@diamond_hoe", "@speedrunner", "@villager", "@steve"};
    private static final String[] FEED_CAP = {
        "when the auction hits for 2b coins", "POV: you just found diamonds",
        "rating every mob 1-10", "he said \"it's just a prank\"",
        "the trade that broke the server", "sub 10 any% is possible",
        "hmm... hmm... HMMMM", "me and the boys mining at 3am"};
    private static final String[] FEED_TAG = {"#dsmp", "#minecraft", "#fyp", "#lol", "#trade", "#speedrun", "#villager", "#gaming"};
    private static final int[][] FEED_COL = {
        {0xFF7C3AED, 0xFFDB2777}, {0xFF0EA5A5, 0xFF1E3A8A}, {0xFF16A34A, 0xFF065F46},
        {0xFFF97316, 0xFFDB2777}, {0xFFEAB308, 0xFFDC2626}, {0xFF2563EB, 0xFF7C3AED},
        {0xFF059669, 0xFF0EA5A5}, {0xFF334155, 0xFF0F172A}};
    private static final int[] FEED_LIKES = {12400, 88200, 3400, 230000, 9800, 45100, 1200, 67000};
    private static final int[] FEED_COMM = {842, 5600, 120, 19000, 430, 2100, 56, 3300};
    private static final boolean[] liked = new boolean[8];

    private int app = -1;            // -1 = home
    private float scrollPx = 0, targetScroll = 0;
    private int feedIndex = 0;
    private float dragY = Float.NaN, dragStartScroll = 0;
    private float[] volRegion = null;

    private final List<Hit> hits = new ArrayList<Hit>();

    // phone rect (recomputed each frame)
    private int px, py, pw, ph, sx, sy, sw, sh;

    public K67() { super(Component.literal("Phone")); }

    @Override
    public boolean isPauseScreen() { return false; }

    private static int acc() {
        try { return 0xFF000000 | (K32.a() & 0xFFFFFF); } catch (Throwable t) { return 0xFF3B82F6; }
    }
    private void click(float x, float y, float w, float h, Runnable r) { this.hits.add(new Hit(x, y, w, h, r)); }

    private void layout() {
        this.ph = Math.min(this.height - 28, 540);
        this.pw = (int) (this.ph * 0.49f);
        this.px = (this.width - this.pw) / 2;
        this.py = (this.height - this.ph) / 2;
        this.sx = this.px + 7; this.sy = this.py + 7;
        this.sw = this.pw - 14; this.sh = this.ph - 14;
    }

    public void extractBackground(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        K18.a(g, 0, 0, this.width, this.height, 0xB4000000);
    }

    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        this.hits.clear();
        this.volRegion = null;
        layout();

        // phone body + screen
        K18.a(g, px - 3, py - 3, pw + 6, ph + 6, 30, 0xFF2B2B33, 0xFF43434F); // metal frame
        K18.a(g, px, py, pw, ph, 28, 0xFF000000);                             // body
        K18.a(g, sx, sy, sw, sh, 22, 0xFF07070B);                             // screen

        // content
        if (this.app == 4) {
            drawFeed(g);
        } else if (this.app >= 0) {
            drawApp(g);
        } else {
            drawHome(g);
        }

        // status bar overlay (time + battery)
        drawStatusBar(g);
        // home indicator / back
        drawHomeBar(g);

        // tap-outside-to-close hint
        K18.b(g, "ESC or tap outside to close", this.width / 2.0f, this.py + this.ph + 16.0f, 8.5f, 0x80FFFFFF, K18.a);
    }

    private void drawStatusBar(GuiGraphicsExtractor g) {
        java.time.LocalTime lt = java.time.LocalTime.now();
        int h12 = lt.getHour() % 12; if (h12 == 0) h12 = 12;
        String time = String.format("%d:%02d", h12, lt.getMinute());
        boolean light = this.app == 4; // feed has a dark image behind; keep white
        int col = 0xFFFFFFFF;
        K18.a(g, time, sx + 14.0f, sy + 13.0f, 10.0f, col, K18.c);
        // battery on the right
        int bw = 20, bh = 10, bx = sx + sw - 30, by = sy + 8;
        K18.a(g, bx, by, bw, bh, 2, 0, col);
        K18.a(g, bx + bw, by + 3, 2, 4, 1, col);
        K18.a(g, bx + 2, by + 2, bw - 4, bh - 4, 1, col);
        // signal dots
        for (int i = 0; i < 3; ++i) K18.a(g, (float) (bx - 10 - i * 5), sy + 13.0f, 1.6f, col);
    }

    private void drawHomeBar(GuiGraphicsExtractor g) {
        int w = 90, x = sx + sw / 2 - w / 2, y = sy + sh - 10;
        K18.a(g, x, y, w, 4, 2, 0x88FFFFFF);
        // tapping the bar goes home (from an app) or closes (from home)
        this.click(x - 30, y - 8, w + 60, 20, () -> {
            if (this.app >= 0) { this.app = -1; } else { close(); }
        });
    }

    // ================= HOME =================
    private void drawHome(GuiGraphicsExtractor g) {
        // wallpaper gradient
        int[][] wc = {{0xFF1E3A8A, 0xFF0EA5A5}, {0xFFF97316, 0xFFDB2777}, {0xFF0F172A, 0xFF334155}};
        int wi = Math.max(0, Math.min(2, K9.phoneWallpaper));
        for (int r = 0; r < sh; r += 2) {
            int c = K18.a(wc[wi][0], wc[wi][1], (float) r / sh);
            K18.a(g, sx, sy + r, sw, 2, 0, c);
        }
        // big clock on the wallpaper
        java.time.LocalTime lt = java.time.LocalTime.now();
        int h12 = lt.getHour() % 12; if (h12 == 0) h12 = 12;
        K18.b(g, String.format("%d:%02d", h12, lt.getMinute()), sx + sw / 2.0f, sy + 54.0f, 40.0f, 0xFFFFFFFF, K18.c);
        K18.b(g, java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("EEEE, MMM d")), sx + sw / 2.0f, sy + 84.0f, 10.0f, 0xE6FFFFFF, K18.b);

        // app grid
        String[] names = {"Clock", "Music", "Stats", "Wallet", "Feed"};
        int cols = 4, cell = sw / cols, iconS = 34;
        int gx = sx + (sw - cols * cell) / 2 + (cell - iconS) / 2;
        int gy = sy + 110;
        for (int i = 0; i < names.length; ++i) {
            int c = i % cols, row = i / cols;
            int ix = sx + c * cell + (cell - iconS) / 2;
            int iy = gy + row * (iconS + 22);
            appIcon(g, i, ix, iy, iconS);
            K18.b(g, names[i], ix + iconS / 2.0f, iy + iconS + 9.0f, 8.5f, 0xFFFFFFFF, K18.b);
            int idx = i;
            this.click(ix, iy, iconS, iconS, () -> { this.app = idx; this.scrollPx = 0; this.targetScroll = 0; this.feedIndex = 0; });
        }

        // dock
        int dockY = sy + sh - 64, dockH = 52, dockX = sx + 10, dockW = sw - 20;
        K18.a(g, dockX, dockY, dockW, dockH, 18, 0x40FFFFFF);
        int dn = 4, dcell = dockW / dn, dicon = 32;
        int[] dockApps = {0, 1, 4, 3};
        for (int i = 0; i < dn; ++i) {
            int ix = dockX + i * dcell + (dcell - dicon) / 2;
            int iy = dockY + (dockH - dicon) / 2;
            appIcon(g, dockApps[i], ix, iy, dicon);
            int idx = dockApps[i];
            this.click(ix, iy, dicon, dicon, () -> { this.app = idx; this.scrollPx = 0; this.targetScroll = 0; this.feedIndex = 0; });
        }
    }

    private void appIcon(GuiGraphicsExtractor g, int appId, int x, int y, int s) {
        int acc = acc();
        float cx = x + s / 2.0f, cy = y + s / 2.0f;
        switch (appId) {
            case 0 -> { // Clock
                K18.a(g, x, y, s, s, 9, 0xFF101014);
                K18.a(g, cx, cy, s / 2.0f - 4.0f, 0xFFFFFFFF);
                K18.a(g, cx, cy, s / 2.0f - 6.0f, 0xFF101014);
                K18.a(g, x + s / 2, y + 7, 2, s / 2 - 7, 1, 0xFFFFFFFF);
                K18.a(g, x + s / 2, y + s / 2, s / 2 - 9, 2, 1, acc);
            }
            case 1 -> { // Music
                for (int r = 0; r < s; r += 2) K18.a(g, x, y + r, s, 2, 0, K18.a(0xFFF9A826, 0xFFF43E6E, (float) r / s));
                // eighth-note: two note heads + a beam
                K18.a(g, (float) (x + 11), y + s - 12, 3.5f, 0xFFFFFFFF);
                K18.a(g, (float) (x + s - 12), y + s - 16, 3.5f, 0xFFFFFFFF);
                K18.a(g, x + 12, y + 9, 2, s - 22, 1, 0xFFFFFFFF);
                K18.a(g, x + s - 11, y + 5, 2, s - 22, 1, 0xFFFFFFFF);
                K18.a(g, x + 12, y + 7, s - 23, 3, 1, 0xFFFFFFFF);
            }
            case 2 -> { // Stats
                K18.a(g, x, y, s, s, 9, 0xFF0B1220);
                int bx = x + 8;
                int[] hts = {8, 14, 20};
                for (int i = 0; i < 3; ++i) K18.a(g, bx + i * 7, y + s - 8 - hts[i], 4, hts[i], 1, acc);
            }
            case 3 -> { // Wallet
                K18.a(g, x, y, s, s, 9, 0xFF14532D);
                K18.b(g, "$", cx, cy - 1, 20.0f, 0xFF6BE86A, K18.c);
            }
            default -> { // Feed (TikTok-style)
                K18.a(g, x, y, s, s, 9, 0xFF0A0A0A);
                K18.a(g, (float) (x + s / 2 + 3), cy, 4.0f, 0xFF25F4EE);
                K18.a(g, (float) (x + s / 2 + 1), cy - 1, 4.0f, 0xFFFE2C55);
                K18.a(g, (float) (x + s / 2 + 2), cy, 4.0f, 0xFFFFFFFF);
                K18.a(g, x + s / 2 + 5, y + 9, 2, s / 2 - 2, 1, 0xFFFFFFFF);
            }
        }
    }

    // ================= APPS (clock / music / stats / wallet) =================
    private void drawApp(GuiGraphicsExtractor g) {
        int ax = sx + 12, ay = sy + 30, aw = sw - 24, ah = sh - 30 - 20;
        // app title
        String[] titles = {"Clock", "Music", "Stats", "Wallet"};
        K18.b(g, titles[this.app], sx + sw / 2.0f, sy + 24.0f, 11.0f, 0xFFFFFFFF, K18.c);
        switch (this.app) {
            case 1 -> appMusic(g, ax, ay, aw, ah);
            case 2 -> appStats(g, ax, ay, aw, ah);
            case 3 -> appWallet(g, ax, ay, aw, ah);
            default -> appClock(g, ax, ay, aw, ah);
        }
    }

    private void appClock(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2;
        java.time.LocalTime lt = java.time.LocalTime.now();
        int hr = lt.getHour(), mn = lt.getMinute(), sec = lt.getSecond();
        boolean pm = hr >= 12; int h12 = hr % 12; if (h12 == 0) h12 = 12;
        K18.b(g, String.format("%d:%02d", h12, mn), cx, y + h / 2 - 20, 56.0f, 0xFFFFFFFF, K18.c);
        K18.b(g, (pm ? "PM" : "AM") + "   :" + String.format("%02d", sec), cx, y + h / 2 + 16, 13.0f, acc(), K18.b);
        K18.b(g, java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("EEEE, MMMM d")), cx, y + h / 2 + 42, 11.0f, 0xFFB8B8C4, K18.b);
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level != null) {
                long clock = mc.level.getOverworldClockTime();
                long dt = clock % 24000L, day = clock / 24000L;
                boolean night = dt >= 13000L && dt < 23000L;
                K18.b(g, (night ? "Night" : "Day") + "  -  Day " + day, cx, y + h - 6, 10.0f, 0xFF9A9AA6, K18.b);
            }
        } catch (Throwable t) {}
    }

    private void appMusic(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2, acc = acc();
        K64.Track tr = K64.track();
        // album art
        int art = Math.min(w - 20, 120), artX = cx - art / 2, artY = y + 6;
        for (int r = 0; r < art; r += 2) K18.a(g, artX, artY + r, art, 2, 0, K18.a(acc, 0xFF1A1A22, (float) r / art));
        K18.a(g, artX, artY, art, art, 14, 0, 0x22FFFFFF);
        K18.a(g, (float) (artX + art / 2), (float) (artY + art / 2), 12.0f, 0x55000000);
        K18.a(g, (float) (artX + art / 2), (float) (artY + art / 2), 4.0f, 0xFFFFFFFF);
        int ty = artY + art + 16;
        K18.b(g, trim(tr.title, w - 10, 14.0f), cx, ty, 14.0f, 0xFFFFFFFF, K18.c);
        K18.b(g, tr.artist, cx, ty + 17, 10.5f, 0xFFA8A8B4, K18.a);
        // progress
        int by = ty + 34, bx = x + 8, bw = w - 16;
        int el = K64.elapsed(), du = Math.max(1, K64.duration());
        float frac = Math.max(0.0f, Math.min(1.0f, (float) el / (float) du));
        K18.a(g, bx, by, bw, 4, 2, 0xFF2A2A34);
        K18.a(g, bx, by, (int) (bw * frac), 4, 2, acc);
        K18.a(g, bx + (int) (bw * frac), by + 2.0f, 4.0f, 0xFFFFFFFF);
        K18.a(g, mmss(el), (float) bx, by + 16, 8.5f, 0xFF9A9AA6, K18.a);
        K18.c(g, mmss(du), (float) (bx + bw), by + 16, 8.5f, 0xFF9A9AA6, K18.a);
        // transport
        int btnY = by + 34, bs = 40, gap = 20, pcx = cx;
        transport(g, pcx - bs - gap - bs / 2, btnY, bs, "|<", false, K64::prev);
        transport(g, pcx - bs / 2, btnY, bs, K64.isPlaying() ? "||" : ">", true, K64::toggle);
        transport(g, pcx + gap + bs / 2, btnY, bs, ">|", false, K64::next);
        // volume
        int vy = btnY + bs + 16, vx = x + 16, vw = w - 32;
        K18.a(g, vx, vy, vw, 4, 2, 0xFF2A2A34);
        K18.a(g, vx, vy, (int) (vw * K64.volume()), 4, 2, acc);
        K18.a(g, vx + vw * K64.volume(), vy + 2.0f, 5.0f, 0xFFFFFFFF);
        this.volRegion = new float[]{vx, vy - 6, vw};
    }

    private void transport(GuiGraphicsExtractor g, int ccx, int y, int s, String glyph, boolean primary, Runnable r) {
        int fill = primary ? acc() : 0xFF20202A;
        int txt = primary ? 0xFF0B0B10 : 0xFFEDEDF2;
        K18.a(g, ccx - s / 2, y, s, s, s / 2, fill);
        K18.b(g, glyph, ccx, y + s / 2 - 1, primary ? 17.0f : 14.0f, txt, K18.c);
        this.click(ccx - s / 2, y, s, s, r);
    }

    private void appStats(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2;
        Minecraft mc = Minecraft.getInstance();
        float hp = 1, food = 1; int armor = 0; double gx = 0, gy = 0, gz = 0; int fps = 0;
        try {
            if (mc.player != null) {
                hp = Math.max(0, Math.min(1, mc.player.getHealth() / Math.max(1.0f, mc.player.getMaxHealth())));
                food = Math.max(0, Math.min(1, mc.player.getFoodData().getFoodLevel() / 20.0f));
                armor = mc.player.getArmorValue();
                gx = mc.player.getX(); gy = mc.player.getY(); gz = mc.player.getZ();
            }
            fps = mc.getFps();
        } catch (Throwable t) {}
        int ry = y + 50, rr = 30, sp = w / 3;
        ring(g, x + sp / 2, ry, rr, hp, 0xFFFF4D5E, "HP");
        ring(g, x + sp + sp / 2, ry, rr, food, 0xFFFFB13D, "FOOD");
        ring(g, x + sp * 2 + sp / 2, ry, rr, Math.min(1, armor / 20.0f), 0xFF4FC3F7, "ARMOR");
        int ly = ry + rr + 34;
        card(g, x, ly, w, 30, "Location", String.format("%.0f, %.0f, %.0f", gx, gy, gz));
        card(g, x, ly + 38, w, 30, "FPS", fps + "");
    }

    private void card(GuiGraphicsExtractor g, int x, int y, int w, int h, String label, String val) {
        K18.a(g, x, y, w, h, 8, 0xFF13131A);
        K18.a(g, label, x + 10.0f, y + h / 2.0f, 9.5f, 0xFF9A9AA6, K18.a);
        K18.c(g, val, (float) (x + w - 10), y + h / 2.0f, 10.5f, 0xFFFFFFFF, K18.c);
    }

    private void ring(GuiGraphicsExtractor g, int ccx, int ccy, int r, float frac, int col, String label) {
        K18.a(g, (float) ccx, (float) ccy, (float) r, 0xFF23232C);
        K18.a(g, (float) ccx, (float) ccy, (float) r - 4.0f, 0xFF0A0A0E);
        int n = 28, lit = (int) (n * frac);
        for (int i = 0; i < n; ++i) {
            double ang = -Math.PI / 2 + (double) i / n * Math.PI * 2;
            K18.a(g, (float) (ccx + Math.cos(ang) * (r - 3)), (float) (ccy + Math.sin(ang) * (r - 3)), 2.2f, i < lit ? col : 0xFF2A2A34);
        }
        K18.b(g, Math.round(frac * 100) + "", ccx, ccy - 4, 12.0f, 0xFFFFFFFF, K18.c);
        K18.b(g, label, ccx, ccy + r + 9, 8.0f, 0xFF8A8A96, K18.b);
    }

    private void appWallet(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2, acc = acc();
        int cardY = y + 10, cardH = 88;
        for (int r = 0; r < cardH; r += 2) K18.a(g, x, cardY + r, w, 2, 0, K18.a(acc, 0xFF111118, (float) r / cardH));
        K18.a(g, x, cardY, w, cardH, 12, 0, 0x33FFFFFF);
        K18.a(g, "BALANCE", x + 14.0f, cardY + 18.0f, 8.5f, 0xCCFFFFFF, K18.b);
        K18.a(g, "$ --", x + 14.0f, cardY + 48.0f, 30.0f, 0xFFFFFFFF, K18.c);
        K18.a(g, "syncs on DonutSMP", x + 14.0f, cardY + 72.0f, 8.5f, 0xB0FFFFFF, K18.a);
        String st;
        try {
            Auctions.C66 a = Auctions.d();
            st = (a != null && a.item() != null && !a.item().isEmpty()) ? "Auction live now" : "No live auction";
        } catch (Throwable t) { st = "--"; }
        card(g, x, cardY + cardH + 14, w, 32, "Auction", st);
    }

    // ================= FEED (scrollable) =================
    private void drawFeed(GuiGraphicsExtractor g) {
        // smooth scroll toward target
        this.scrollPx += (this.targetScroll - this.scrollPx) * 0.3f;
        if (Math.abs(this.targetScroll - this.scrollPx) < 0.4f) this.scrollPx = this.targetScroll;
        int n = FEED_USER.length;
        long t = System.currentTimeMillis();
        for (int i = 0; i < n; ++i) {
            int top = Math.round(sy + i * sh - this.scrollPx);
            if (top + sh <= sy || top >= sy + sh) continue;
            drawVideo(g, i, top, t);
        }
        // mask vertical overflow so cards don't spill past the screen
        K18.a(g, px, py - 6, pw, sy - (py - 6), 0, 0xFF000000);
        K18.a(g, px, sy + sh, pw, (py + ph + 6) - (sy + sh), 0, 0xFF000000);
    }

    private void drawVideo(GuiGraphicsExtractor g, int i, int top, long t) {
        int[] c = FEED_COL[i];
        float phase = (float) ((t / 40.0 + i * 120) % 360) / 360.0f;
        // animated gradient background
        for (int r = 0; r < sh; r += 2) {
            float f = (float) r / sh;
            float ff = (float) (0.5 + 0.5 * Math.sin((f * 3.0 + phase * 6.283)));
            K18.a(g, sx, top + r, sw, 2, 0, K18.a(c[0], c[1], ff));
        }
        // big floating glyph
        float bob = (float) Math.sin(t / 500.0 + i) * 6.0f;
        K18.b(g, pick(i), sx + sw / 2.0f, top + sh / 2.0f - 30 + bob, 60.0f, 0x33FFFFFF, K18.c);

        // right rail
        int rx = sx + sw - 34, ry = top + sh - 150;
        // profile bubble
        K18.a(g, (float) rx, (float) ry, 15.0f, 0xFFFFFFFF);
        K18.a(g, (float) rx, (float) ry, 13.0f, FEED_COL[i][0]);
        K18.b(g, FEED_USER[i].substring(1, 2).toUpperCase(), rx, ry - 4, 12.0f, 0xFFFFFFFF, K18.c);
        K18.a(g, (float) rx, (float) (ry + 16), 6.0f, 0xFFFE2C55);
        K18.b(g, "+", rx, ry + 12, 9.0f, 0xFFFFFFFF, K18.c);
        // like
        int ly = ry + 46;
        boolean lk = liked[i];
        heart(g, rx, ly, 11.0f, lk ? 0xFFFE2C55 : 0xFFFFFFFF);
        K18.b(g, fmt(FEED_LIKES[i] + (lk ? 1 : 0)), rx, ly + 15, 8.0f, 0xFFFFFFFF, K18.b);
        final int fi = i;
        this.click(rx - 16, ly - 14, 32, 30, () -> liked[fi] = !liked[fi]);
        // comment
        int cy = ly + 40;
        bubble(g, rx, cy, 11.0f, 0xFFFFFFFF);
        K18.b(g, fmt(FEED_COMM[i]), rx, cy + 15, 8.0f, 0xFFFFFFFF, K18.b);
        // share
        int shy = cy + 38;
        shareIcon(g, rx, shy, 11.0f, 0xFFFFFFFF);
        K18.b(g, "Share", rx, shy + 14, 7.5f, 0xFFFFFFFF, K18.b);

        // "Open in TikTok" pill (launches the real TikTok page in the browser)
        int pillW = 150, pillH = 22, pillX = sx + sw / 2 - pillW / 2, pillY = top + sh - 102;
        K18.a(g, pillX, pillY, pillW, pillH, 11, 0xFFFE2C55);
        // little play triangle
        for (int k2 = 0; k2 < 7; k2++) { int ch2 = Math.max(1, 9 * (7 - k2) / 7); K18.a(g, pillX + 16 + k2, (int) (pillY + pillH / 2.0f - ch2 / 2.0f), 1, ch2, 0, 0xFFFFFFFF); }
        K18.b(g, "Open in TikTok", sx + sw / 2.0f + 8, pillY + pillH / 2.0f - 1, 9.5f, 0xFFFFFFFF, K18.c);
        final String url = "https://www.tiktok.com/tag/" + FEED_TAG[i].substring(1);
        this.click(pillX, pillY, pillW, pillH, () -> openUrl(url));

        // bottom-left caption block
        int bx = sx + 14, byy = top + sh - 74;
        K18.a(g, FEED_USER[i], (float) bx, (float) byy, 12.0f, 0xFFFFFFFF, K18.c);
        K18.a(g, trim(FEED_CAP[i], sw - 70, 10.0f), (float) bx, (float) (byy + 18), 10.0f, 0xFFFFFFFF, K18.a);
        K18.a(g, FEED_TAG[i], (float) bx, (float) (byy + 34), 10.0f, acc(), K18.b);
        // spinning sound disc + ticker
        float ang = (t / 12.0f) % 360.0f;
        K18.a(g, (float) (bx + 6), (float) (byy + 54), 7.0f, 0xFF222222);
        K18.a(g, (float) (bx + 6 + Math.cos(Math.toRadians(ang)) * 3), (float) (byy + 54 + Math.sin(Math.toRadians(ang)) * 3), 2.0f, 0xFFFFFFFF);
        K18.a(g, "original sound - " + FEED_USER[i].substring(1), bx + 18.0f, byy + 54.0f, 8.5f, 0xE6FFFFFF, K18.a);

        // page dots
        // (index indicator)
    }

    private void heart(GuiGraphicsExtractor g, float cx, float cy, float r, int color) {
        K18.a(g, cx - r * 0.42f, cy - r * 0.22f, r * 0.52f, color);
        K18.a(g, cx + r * 0.42f, cy - r * 0.22f, r * 0.52f, color);
        int h = (int) (r * 1.15f);
        for (int k = 0; k <= h; k++) {
            float ww = r * (1.0f - (float) k / h);
            K18.a(g, (int) (cx - ww), (int) (cy - r * 0.05f) + k, (int) (ww * 2.0f), 1, 0, color);
        }
    }

    private void bubble(GuiGraphicsExtractor g, float cx, float cy, float r, int color) {
        K18.a(g, (int) (cx - r), (int) (cy - r * 0.85f), (int) (r * 2), (int) (r * 1.5f), 3, 0, color);
        K18.a(g, (int) (cx - r * 0.55f), (int) (cy + r * 0.55f), 3, 4, 0, color);
    }

    private void shareIcon(GuiGraphicsExtractor g, float cx, float cy, float r, int color) {
        int w = (int) (r * 1.6f), hgt = (int) (r * 1.7f);
        for (int c = 0; c < w; c++) {
            int colh = Math.max(1, hgt * (w - c) / w);
            K18.a(g, (int) (cx - r * 0.7f) + c, (int) (cy - colh / 2.0f), 1, colh, 0, color);
        }
    }

    private static String pick(int i) {
        String[] g = {"LOL", "WOW", "GG", "OMG", "NO WAY", "W", "???", "fr"};
        return g[i % g.length];
    }

    // ================= input =================
    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) return true;
        double x = event.x(), y = event.y();
        // tap outside the phone closes it
        if (x < px - 4 || x > px + pw + 4 || y < py - 4 || y > py + ph + 4) { close(); return true; }
        if (this.app == 4 && doubleClick) { // double-tap to like in the feed
            liked[this.feedIndex] = true; return true;
        }
        if (this.volRegion != null) {
            float vx = this.volRegion[0], vw = this.volRegion[2], vy = this.volRegion[1];
            if (x >= vx - 8 && x <= vx + vw + 8 && y >= vy && y <= vy + 18) {
                K64.setVolume((float) ((x - vx) / vw)); return true;
            }
        }
        for (Hit hh : new ArrayList<Hit>(this.hits)) {
            if (hh.in(x, y)) { if (hh.r != null) hh.r.run(); return true; }
        }
        // start a feed drag
        if (this.app == 4) { this.dragY = (float) y; this.dragStartScroll = this.targetScroll; }
        return true;
    }

    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (this.app == 4 && !Float.isNaN(this.dragY)) {
            float delta = this.dragY - (float) event.y();
            this.targetScroll = this.dragStartScroll + delta;
            this.scrollPx = this.targetScroll; // follow finger directly
            clampScroll();
            return true;
        }
        if (this.volRegion != null) {
            float vx = this.volRegion[0], vw = this.volRegion[2];
            K64.setVolume((float) ((event.x() - vx) / vw));
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    public boolean mouseReleased(MouseButtonEvent event) {
        if (this.app == 4 && !Float.isNaN(this.dragY)) {
            this.dragY = Float.NaN;
            snapToNearest();
        }
        return super.mouseReleased(event);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        if (this.app == 4) {
            this.feedIndex = Math.max(0, Math.min(FEED_USER.length - 1, this.feedIndex + (scrollY < 0 ? 1 : -1)));
            this.targetScroll = this.feedIndex * this.sh;
            return true;
        }
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    private void clampScroll() {
        float max = (FEED_USER.length - 1) * (float) this.sh;
        if (this.targetScroll < 0) this.targetScroll = 0;
        if (this.targetScroll > max) this.targetScroll = max;
        if (this.scrollPx < 0) this.scrollPx = 0;
        if (this.scrollPx > max) this.scrollPx = max;
    }

    private void snapToNearest() {
        this.feedIndex = Math.round(this.targetScroll / Math.max(1, this.sh));
        this.feedIndex = Math.max(0, Math.min(FEED_USER.length - 1, this.feedIndex));
        this.targetScroll = this.feedIndex * this.sh;
    }

    private void close() { this.minecraft.gui.setScreen(null); }

    private void openUrl(String url) {
        try { Util.getPlatform().openUri(new java.net.URI(url)); } catch (Throwable t) {}
    }

    // helpers
    private static String mmss(int sec) { if (sec < 0) sec = 0; return sec / 60 + ":" + String.format("%02d", sec % 60); }
    private static String fmt(int n) {
        if (n >= 1000000) return String.format("%.1fM", n / 1000000.0);
        if (n >= 1000) return String.format("%.1fK", n / 1000.0);
        return Integer.toString(n);
    }
    private static String trim(String s, int maxW, float size) {
        if (s == null) return "";
        if (K18.a(s, size, K18.a) <= maxW) return s;
        while (s.length() > 1 && K18.a(s + "…", size, K18.a) > maxW) s = s.substring(0, s.length() - 1);
        return s + "…";
    }
}

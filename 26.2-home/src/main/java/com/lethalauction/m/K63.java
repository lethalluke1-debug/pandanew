package com.lethalauction.m;

import com.lethalauction.auction.Auctions;
import com.lethalauction.m.K9;
import com.lethalauction.m.K18;
import com.lethalauction.m.K32;
import com.lethalauction.m.K64;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

/**
 * The smartwatch screen: your arm raised into view with a watch on the wrist.
 * Three selectable face styles and four apps (clock, music, stats, money).
 * Pure 2D using the K18 draw API; never pauses the game so music keeps playing.
 */
public class K63 extends Screen {

    private static final class Hit {
        final float x, y, w, h; final Runnable r;
        Hit(float x, float y, float w, float h, Runnable r) { this.x = x; this.y = y; this.w = w; this.h = h; this.r = r; }
        boolean in(double px, double py) { return px >= x && px < x + w && py >= y && py < y + h; }
    }

    private final List<Hit> hits = new ArrayList<Hit>();
    private float draggingVol = -1.0f;

    public K63() { super(Component.literal("Watch")); }

    @Override
    public boolean isPauseScreen() { return false; }

    private static int acc() { return 0xFF000000 | (K32.a() & 0xFFFFFF); }

    private void click(float x, float y, float w, float h, Runnable r) { this.hits.add(new Hit(x, y, w, h, r)); }

    public void extractBackground(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        K18.a(g, 0, 0, this.width, this.height, 0xB4000000);
    }

    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        this.hits.clear();
        this.volRegion = null;
        int cx = this.width / 2;
        int style = K9.watchStyle;
        // face geometry
        int fw, fh, fr;
        if (style == 1) { fw = 248; fh = 248; fr = 124; }
        else if (style == 2) { fw = 240; fh = 176; fr = 14; }
        else { fw = 224; fh = 280; fr = 48; }
        int fcy = this.height / 2 - 34;
        int fx = cx - fw / 2;
        int fy = fcy - fh / 2;

        drawArm(g, cx, fy, fh, fw, style);
        drawFace(g, fx, fy, fw, fh, fr, style);

        // content area inside the face (leave room for the dock at the bottom)
        int pad = style == 2 ? 14 : 22;
        int dockH = 34;
        int ax = fx + pad, ay = fy + pad, aw = fw - pad * 2, ah = fh - pad * 2 - dockH;
        switch (K9.watchApp) {
            case 1 -> appMusic(g, ax, ay, aw, ah);
            case 2 -> appStats(g, ax, ay, aw, ah);
            case 3 -> appMoney(g, ax, ay, aw, ah);
            default -> appClock(g, ax, ay, aw, ah);
        }
        drawDock(g, fx, fy + fh - dockH - (style == 1 ? 26 : 8), fw, dockH, mouseX, mouseY);

        // hint + close
        K18.b(g, "Press ESC to close", cx, this.height - 16, 9.0f, 0x80FFFFFF, K18.a);
    }

    // ---- arm + band ----
    private void drawArm(GuiGraphicsExtractor g, int cx, int fy, int fh, int fw, int style) {
        int armW = Math.min(fw + 40, 150);
        int armX = cx - armW / 2;
        int top = fy + fh / 2;
        int bottom = this.height + 20;
        // forearm (skin) + sleeve
        int skin = 0xFFE7B892;
        int skinSh = 0xFFCE9B74;
        K18.a(g, armX, top, armW, bottom - top, 26, skin);
        K18.a(g, armX, top, 10, bottom - top, 0, skinSh); // left shade
        K18.a(g, armX + armW - 10, top, 10, bottom - top, 0, 0x33000000); // right shade
        int sleeveY = fy + fh + 36;
        K18.a(g, armX - 6, sleeveY, armW + 12, bottom - sleeveY, 20, acc());
        K18.a(g, armX - 6, sleeveY, armW + 12, 10, 0, 0x30FFFFFF);
        // watch straps above & below the face
        int bandW = fw - 44;
        K18.a(g, cx - bandW / 2, fy - 20, bandW, 34, 10, 0xFF1A1A22);
        K18.a(g, cx - bandW / 2, fy + fh - 14, bandW, 40, 10, 0xFF1A1A22);
    }

    // ---- face shell ----
    private void drawFace(GuiGraphicsExtractor g, int fx, int fy, int fw, int fh, int fr, int style) {
        int acc = acc();
        if (style == 1) {
            float ccx = fx + fw / 2.0f, ccy = fy + fh / 2.0f;
            K18.a(g, ccx, ccy, fw / 2.0f + 5.0f, 0xFF2B2B34);       // bezel
            K18.a(g, ccx, ccy, fw / 2.0f + 2.0f, acc);              // accent ring
            K18.a(g, ccx, ccy, fw / 2.0f - 3.0f, 0xFF08080C);       // screen
        } else if (style == 2) {
            K18.a(g, fx - 8, fy - 8, fw + 16, fh + 16, 16, 0xFF3A3A30, 0xFF52523E); // casing
            K18.a(g, fx, fy, fw, fh, fr, 0xFF26301F, acc);          // LCD bezel
            K18.a(g, fx + 6, fy + 6, fw - 12, fh - 12, 8, 0xFF2E3A24); // LCD glass
        } else {
            K18.a(g, fx - 6, fy - 6, fw + 12, fh + 12, fr + 6, 0xFF2B2B34, acc); // bezel
            K18.a(g, fx, fy, fw, fh, fr, 0xFF08080C);               // screen
            // digital crown nub on the right
            K18.a(g, fx + fw + 2, fy + fh / 2 - 14, 7, 28, 3, acc);
        }
    }

    // ---- apps ----
    private void appClock(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2;
        java.time.LocalTime lt = java.time.LocalTime.now();
        int hr = lt.getHour(); int mn = lt.getMinute();
        boolean pm = hr >= 12; int h12 = hr % 12; if (h12 == 0) h12 = 12;
        boolean classic = K9.watchStyle == 2;
        int main = classic ? 0xFFBFE86A : 0xFFFFFFFF;
        String time = String.format("%d:%02d", h12, mn);
        K18.b(g, time, cx, y + h / 2 - 14, classic ? 46.0f : 54.0f, main, K18.c);
        K18.b(g, (pm ? "PM" : "AM") + "  :" + String.format("%02d", lt.getSecond()), cx, y + h / 2 + 24, 13.0f, 0xFFB8B8C4, K18.b);
        String date = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("EEE, MMM d"));
        K18.b(g, date, cx, y + 16, 12.0f, acc(), K18.b);
        // in-game day/night
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level != null) {
                long clock = mc.level.getOverworldClockTime();
                long dt = clock % 24000L;
                long day = clock / 24000L;
                boolean night = dt >= 13000L && dt < 23000L;
                K18.b(g, (night ? "Night" : "Day") + "  -  Day " + day, cx, y + h - 6, 11.0f, 0xFF9A9AA6, K18.b);
            }
        } catch (Throwable t) {}
    }

    private void appMusic(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2;
        int acc = acc();
        K64.Track tr = K64.track();
        K18.b(g, "NOW PLAYING", cx, y + 8, 9.5f, acc, K18.b);
        K18.b(g, K20safe(tr.title, w - 6, 15.0f), cx, y + 30, 15.0f, 0xFFFFFFFF, K18.c);
        K18.b(g, tr.artist, cx, y + 48, 11.0f, 0xFFA8A8B4, K18.a);
        // progress bar
        int by = y + 70, bx = x + 6, bw = w - 12;
        int el = K64.elapsed(); int du = Math.max(1, K64.duration());
        float frac = Math.max(0.0f, Math.min(1.0f, (float) el / (float) du));
        K18.a(g, bx, by, bw, 4, 2, 0xFF2A2A34);
        K18.a(g, bx, by, (int) (bw * frac), 4, 2, acc);
        K18.a(g, mmss(el), (float) bx, by + 16, 9.0f, 0xFF9A9AA6, K18.a);
        K18.c(g, mmss(du), (float) (bx + bw), by + 16, 9.0f, 0xFF9A9AA6, K18.a);
        // transport buttons
        int btnY = by + 30, bs = 34, gap = 16;
        int pcx = cx;
        int prevX = pcx - bs - gap - bs / 2;
        int playX = pcx - bs / 2;
        int nextX = pcx + gap + bs / 2;
        transport(g, prevX, btnY, bs, "|<", false, K64::prev);
        transport(g, playX, btnY, bs, K64.isPlaying() ? "||" : ">", true, K64::toggle);
        transport(g, nextX, btnY, bs, ">|", false, K64::next);
        // volume
        int vy = btnY + bs + 14, vx = x + 16, vw = w - 32;
        K18.b(g, "VOL", cx, vy - 8, 8.0f, 0xFF7A7A86, K18.b);
        K18.a(g, vx, vy + 4, vw, 4, 2, 0xFF2A2A34);
        K18.a(g, vx, vy + 4, (int) (vw * K64.volume()), 4, 2, acc);
        float kx = vx + vw * K64.volume();
        K18.a(g, kx, vy + 6.0f, 6.0f, 0xFFFFFFFF);
        // slider region handled in mouseClicked/mouseDragged via volRegion
        this.volRegion = new float[]{vx, vy, vw};
    }

    private float[] volRegion = null;

    private void transport(GuiGraphicsExtractor g, int ccx, int y, int s, String glyph, boolean primary, Runnable r) {
        int fill = primary ? acc() : 0xFF20202A;
        int txt = primary ? 0xFF101016 : 0xFFEDEDF2;
        K18.a(g, ccx - s / 2, y, s, s, s / 2, fill);
        K18.b(g, glyph, ccx, y + s / 2 - 1, primary ? 16.0f : 13.0f, txt, K18.c);
        this.click(ccx - s / 2, y, s, s, r);
    }

    private void appStats(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2;
        K18.b(g, "ACTIVITY", cx, y + 8, 9.5f, acc(), K18.b);
        Minecraft mc = Minecraft.getInstance();
        float hp = 1.0f, food = 1.0f; int armor = 0; double px = 0, py = 0, pz = 0;
        try {
            if (mc.player != null) {
                hp = Math.max(0.0f, Math.min(1.0f, mc.player.getHealth() / Math.max(1.0f, mc.player.getMaxHealth())));
                food = Math.max(0.0f, Math.min(1.0f, mc.player.getFoodData().getFoodLevel() / 20.0f));
                armor = mc.player.getArmorValue();
                px = mc.player.getX(); py = mc.player.getY(); pz = mc.player.getZ();
            }
        } catch (Throwable t) {}
        // three rings
        int ry = y + 56; int rr = 26; int spacing = w / 3;
        ring(g, x + spacing / 2, ry, rr, hp, 0xFFFF4D5E, "HP");
        ring(g, x + spacing + spacing / 2, ry, rr, food, 0xFFFFB13D, "FOOD");
        ring(g, x + spacing * 2 + spacing / 2, ry, rr, Math.min(1.0f, armor / 20.0f), 0xFF4FC3F7, "ARM");
        // coords + fps
        int ly = ry + rr + 24;
        int fps = 0;
        try { fps = mc.getFps(); } catch (Throwable t) {}
        K18.b(g, String.format("XYZ  %.0f  %.0f  %.0f", px, py, pz), cx, ly, 10.5f, 0xFFD0D0DA, K18.b);
        K18.b(g, fps + " FPS", cx, ly + 16, 10.0f, 0xFF9A9AA6, K18.b);
    }

    private void ring(GuiGraphicsExtractor g, int ccx, int ccy, int r, float frac, int col, String label) {
        K18.a(g, (float) ccx, (float) ccy, (float) r, 0xFF23232C);
        K18.a(g, (float) ccx, (float) ccy, (float) r - 4.0f, 0xFF0C0C10);
        // arc approximation: draw small dots around the circle up to frac
        int n = 24; int lit = (int) (n * frac);
        for (int i = 0; i < n; ++i) {
            double ang = -Math.PI / 2.0 + (double) i / n * Math.PI * 2.0;
            float dx = (float) (Math.cos(ang) * (r - 2));
            float dy = (float) (Math.sin(ang) * (r - 2));
            K18.a(g, ccx + dx, ccy + dy, 2.2f, i < lit ? col : 0xFF2A2A34);
        }
        K18.b(g, Math.round(frac * 100) + "%", ccx, ccy - 4, 10.0f, 0xFFFFFFFF, K18.c);
        K18.b(g, label, ccx, ccy + r + 8, 8.5f, 0xFF8A8A96, K18.b);
    }

    private void appMoney(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2;
        K18.b(g, "WALLET", cx, y + 8, 9.5f, acc(), K18.b);
        K18.b(g, "$ --", cx, y + h / 2 - 20, 30.0f, 0xFF6BE86A, K18.c);
        K18.b(g, "balance syncs on DonutSMP", cx, y + h / 2 + 6, 9.0f, 0xFF8A8A96, K18.a);
        // auction status
        String st; int stc;
        try {
            Auctions.C66 a = Auctions.d();
            if (a != null && a.item() != null && !a.item().isEmpty()) { st = "Auction live"; stc = acc(); }
            else { st = "No live auction"; stc = 0xFF8A8A96; }
        } catch (Throwable t) { st = "--"; stc = 0xFF8A8A96; }
        K18.b(g, st, cx, y + h - 10, 10.5f, stc, K18.b);
    }

    // ---- app dock ----
    private void drawDock(GuiGraphicsExtractor g, int fx, int dy, int fw, int dh, int mouseX, int mouseY) {
        String[] names = {"Clock", "Music", "Fit", "Wallet"};
        int n = names.length;
        int gap = 6;
        int cellW = (fw - 24 - (n - 1) * gap) / n;
        int startX = fx + 12;
        for (int i = 0; i < n; ++i) {
            int bx = startX + i * (cellW + gap);
            boolean on = K9.watchApp == i;
            K18.a(g, bx, dy, cellW, dh - 2, 8, on ? acc() : 0xFF1C1C24);
            K18.b(g, names[i], bx + cellW / 2.0f, dy + (dh - 2) / 2.0f - 1.0f, 8.5f, on ? 0xFF101016 : 0xFFB8B8C4, K18.b);
            final int app = i;
            this.click(bx, dy, cellW, dh - 2, () -> { K9.watchApp = app; K9.b(); });
        }
    }

    // ---- helpers ----
    private static String mmss(int sec) {
        if (sec < 0) sec = 0;
        return sec / 60 + ":" + String.format("%02d", sec % 60);
    }

    private static String K20safe(String s, int maxW, float size) {
        if (s == null) return "";
        if (K18.a(s, size, K18.c) <= maxW) return s;
        while (s.length() > 1 && K18.a(s + "…", size, K18.c) > maxW) s = s.substring(0, s.length() - 1);
        return s + "…";
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) return true;
        double x = event.x(), y = event.y();
        if (this.volRegion != null) {
            float vx = this.volRegion[0], vw = this.volRegion[2], vy = this.volRegion[1];
            if (x >= vx - 8 && x <= vx + vw + 8 && y >= vy - 8 && y <= vy + 22) {
                K64.setVolume((float) ((x - vx) / vw));
                this.draggingVol = 1.0f;
                return true;
            }
        }
        for (Hit hh : new ArrayList<Hit>(this.hits)) {
            if (hh.in(x, y)) { if (hh.r != null) hh.r.run(); return true; }
        }
        return true;
    }

    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (this.draggingVol > 0 && this.volRegion != null) {
            float vx = this.volRegion[0], vw = this.volRegion[2];
            K64.setVolume((float) ((event.x() - vx) / vw));
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }
}

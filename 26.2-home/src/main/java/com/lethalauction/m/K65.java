package com.lethalauction.m;

import com.lethalauction.auction.Auctions;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import org.joml.Matrix3x2fStack;

/**
 * The watch on your real first-person view. When enabled it always sits small on
 * your wrist (lower corner); tapping the Watch key "raises your arm" and enlarges
 * it into view (glance). Double-tap the key to open the full clickable screen
 * (K63). View-only here; never pauses the game.
 */
public class K65 implements HudElement {

    private static boolean raised = false;
    private static long changeAt = 0L;
    private static final long ANIM = 200L;
    private static final float REST = 0.52f; // scale when resting on the wrist

    public static boolean isRaised() { return raised; }
    public static void setRaised(boolean v) {
        if (v == raised) return;
        raised = v;
        changeAt = System.currentTimeMillis();
    }
    public static void toggle() { setRaised(!raised); }

    private static int acc() {
        try { return 0xFF000000 | (K32.a() & 0xFFFFFF); } catch (Throwable t) { return 0xFF3B82F6; }
    }

    private static float progress() {
        long dt = System.currentTimeMillis() - changeAt;
        float f = Math.max(0.0f, Math.min(1.0f, (float) dt / (float) ANIM));
        f = 1.0f - (1.0f - f) * (1.0f - f); // ease-out
        return raised ? f : 1.0f - f;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, DeltaTracker deltaTracker) {
        try {
            if (!K9.watchEnabled) return;
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null || mc.player == null) return;
            if (mc.gui.hud.isHidden()) return;
            if (mc.gui.screen() != null) return; // any menu / the full screen (K63) is open
            draw(g);
        } catch (Throwable t) {}
    }

    private void draw(GuiGraphicsExtractor g) {
        int sw = g.guiWidth();
        int sh = g.guiHeight();
        int style = K9.watchStyle;
        boolean right = K9.watchArm != 0;
        float prog = progress();

        // full (raised) face geometry
        int fw, fh, fr;
        if (style == 1) { fw = 136; fh = 136; fr = 68; }
        else if (style == 2) { fw = 142; fh = 106; fr = 10; }
        else { fw = 124; fh = 154; fr = 28; }

        int margin = 16;
        int fx = right ? sw - margin - fw : margin;
        int fy = sh - fh - 40;

        // scale about the bottom outer corner (the wrist), so it grows up from there
        float scale = REST + (1.0f - REST) * prog;
        float pivotX = right ? (fx + fw) : fx;
        float pivotY = fy + fh;

        Matrix3x2fStack p = g.pose();
        p.pushMatrix();
        p.translate(pivotX, pivotY);
        p.scale(scale);
        p.translate(-pivotX, -pivotY);

        drawArm(g, fx, fy, fw, fh, sh);
        drawFace(g, fx, fy, fw, fh, fr, style);

        int pad = style == 2 ? 12 : 16;
        int ax = fx + pad, ay = fy + pad, aw = fw - pad * 2, ah = fh - pad * 2;
        try {
            switch (K9.watchApp) {
                case 1 -> appMusic(g, ax, ay, aw, ah, style);
                case 2 -> appStats(g, ax, ay, aw, ah);
                case 3 -> appMoney(g, ax, ay, aw, ah);
                default -> appClock(g, ax, ay, aw, ah, style);
            }
        } catch (Throwable t) {}

        if (prog > 0.5f) {
            K18.b(g, "double-tap to open", fx + fw / 2.0f, fy + fh + 10.0f, 7.5f, (int) (0x66 * ((prog - 0.5f) * 2.0f)) << 24 | 0xFFFFFF, K18.a);
        }

        p.popMatrix();
    }

    // ---- arm + band ----
    private void drawArm(GuiGraphicsExtractor g, int fx, int fy, int fw, int fh, int sh) {
        int armW = fw + 34;
        int armX = fx + fw / 2 - armW / 2;
        int top = fy + fh / 2;
        int bottom = sh + 60;
        int skin = 0xFFE7B892;
        K18.a(g, armX, top, armW, bottom - top, 24, skin);
        K18.a(g, armX, top, 8, bottom - top, 0, 0x33000000);
        K18.a(g, armX + armW - 8, top, 8, bottom - top, 0, 0x33000000);
        int sleeveY = fy + fh + 30;
        K18.a(g, armX - 5, sleeveY, armW + 10, bottom - sleeveY, 16, acc());
        K18.a(g, armX - 5, sleeveY, armW + 10, 8, 0, 0x30FFFFFF);
        int bandW = fw - 30;
        K18.a(g, fx + fw / 2 - bandW / 2, fy - 16, bandW, 28, 8, 0xFF1A1A22);
        K18.a(g, fx + fw / 2 - bandW / 2, fy + fh - 12, bandW, 32, 8, 0xFF1A1A22);
    }

    // ---- face shell ----
    private void drawFace(GuiGraphicsExtractor g, int fx, int fy, int fw, int fh, int fr, int style) {
        int acc = acc();
        if (style == 1) {
            float ccx = fx + fw / 2.0f, ccy = fy + fh / 2.0f;
            K18.a(g, ccx, ccy, fw / 2.0f + 5.0f, 0xFF2B2B34);
            K18.a(g, ccx, ccy, fw / 2.0f + 2.0f, acc);
            K18.a(g, ccx, ccy, fw / 2.0f - 3.0f, 0xFF08080C);
        } else if (style == 2) {
            K18.a(g, fx - 7, fy - 7, fw + 14, fh + 14, 14, 0xFF3A3A30, 0xFF52523E);
            K18.a(g, fx, fy, fw, fh, fr, 0xFF26301F, acc);
            K18.a(g, fx + 5, fy + 5, fw - 10, fh - 10, 6, 0xFF2E3A24);
        } else {
            K18.a(g, fx - 5, fy - 5, fw + 10, fh + 10, fr + 5, 0xFF2B2B34, acc);
            K18.a(g, fx, fy, fw, fh, fr, 0xFF08080C);
            K18.a(g, fx + fw + 1, fy + fh / 2 - 11, 6, 22, 3, acc);
        }
    }

    // ---- apps (compact, view-only) ----
    private void appClock(GuiGraphicsExtractor g, int x, int y, int w, int h, int style) {
        int cx = x + w / 2;
        java.time.LocalTime lt = java.time.LocalTime.now();
        int hr = lt.getHour(), mn = lt.getMinute();
        boolean pm = hr >= 12; int h12 = hr % 12; if (h12 == 0) h12 = 12;
        boolean classic = style == 2;
        int main = classic ? 0xFFBFE86A : 0xFFFFFFFF;
        K18.b(g, java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("EEE, MMM d")), cx, y + 10, 9.0f, acc(), K18.b);
        K18.b(g, String.format("%d:%02d", h12, mn), cx, y + h / 2 - 10, classic ? 34.0f : 40.0f, main, K18.c);
        K18.b(g, pm ? "PM" : "AM", cx, y + h / 2 + 18, 10.0f, 0xFFB8B8C4, K18.b);
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level != null) {
                long clock = mc.level.getOverworldClockTime();
                long dt = clock % 24000L, day = clock / 24000L;
                boolean night = dt >= 13000L && dt < 23000L;
                K18.b(g, (night ? "Night" : "Day") + " - Day " + day, cx, y + h - 6, 9.0f, 0xFF9A9AA6, K18.b);
            }
        } catch (Throwable t) {}
    }

    private void appMusic(GuiGraphicsExtractor g, int x, int y, int w, int h, int style) {
        int cx = x + w / 2;
        int acc = acc();
        K64.Track tr = K64.track();
        K18.b(g, "NOW PLAYING", cx, y + 6, 8.0f, acc, K18.b);
        K18.b(g, trim(tr.title, w, 12.0f), cx, y + 24, 12.0f, 0xFFFFFFFF, K18.c);
        K18.b(g, trim(tr.artist, w, 9.0f), cx, y + 40, 9.0f, 0xFFA8A8B4, K18.a);
        int by = y + h - (style == 1 ? 40 : 26), bx = x + 2, bw = w - 4;
        int el = K64.elapsed(), du = Math.max(1, K64.duration());
        float frac = Math.max(0.0f, Math.min(1.0f, (float) el / (float) du));
        K18.a(g, bx, by, bw, 4, 2, 0xFF2A2A34);
        K18.a(g, bx, by, (int) (bw * frac), 4, 2, acc);
        K18.b(g, K64.isPlaying() ? "> playing" : "|| paused", cx, by + 16, 8.5f, 0xFF9A9AA6, K18.b);
    }

    private void appStats(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2;
        K18.b(g, "ACTIVITY", cx, y + 6, 8.0f, acc(), K18.b);
        Minecraft mc = Minecraft.getInstance();
        float hp = 1.0f, food = 1.0f; int armor = 0;
        try {
            if (mc.player != null) {
                hp = Math.max(0.0f, Math.min(1.0f, mc.player.getHealth() / Math.max(1.0f, mc.player.getMaxHealth())));
                food = Math.max(0.0f, Math.min(1.0f, mc.player.getFoodData().getFoodLevel() / 20.0f));
                armor = mc.player.getArmorValue();
            }
        } catch (Throwable t) {}
        int ry = y + h / 2 - 2, rr = 18, spacing = w / 3;
        ring(g, x + spacing / 2, ry, rr, hp, 0xFFFF4D5E, "HP");
        ring(g, x + spacing + spacing / 2, ry, rr, food, 0xFFFFB13D, "FOOD");
        ring(g, x + spacing * 2 + spacing / 2, ry, rr, Math.min(1.0f, armor / 20.0f), 0xFF4FC3F7, "ARM");
    }

    private void ring(GuiGraphicsExtractor g, int ccx, int ccy, int r, float frac, int col, String label) {
        K18.a(g, (float) ccx, (float) ccy, (float) r, 0xFF23232C);
        K18.a(g, (float) ccx, (float) ccy, (float) r - 3.0f, 0xFF0C0C10);
        int n = 20, lit = (int) (n * frac);
        for (int i = 0; i < n; ++i) {
            double ang = -Math.PI / 2.0 + (double) i / n * Math.PI * 2.0;
            float dx = (float) (Math.cos(ang) * (r - 2));
            float dy = (float) (Math.sin(ang) * (r - 2));
            K18.a(g, ccx + dx, ccy + dy, 1.8f, i < lit ? col : 0xFF2A2A34);
        }
        K18.b(g, Math.round(frac * 100) + "", ccx, ccy - 3, 8.5f, 0xFFFFFFFF, K18.c);
        K18.b(g, label, ccx, ccy + r + 7, 7.0f, 0xFF8A8A96, K18.b);
    }

    private void appMoney(GuiGraphicsExtractor g, int x, int y, int w, int h) {
        int cx = x + w / 2;
        K18.b(g, "WALLET", cx, y + 6, 8.0f, acc(), K18.b);
        K18.b(g, "$ --", cx, y + h / 2 - 12, 24.0f, 0xFF6BE86A, K18.c);
        String st; int stc;
        try {
            Auctions.C66 a = Auctions.d();
            if (a != null && a.item() != null && !a.item().isEmpty()) { st = "Auction live"; stc = acc(); }
            else { st = "No live auction"; stc = 0xFF8A8A96; }
        } catch (Throwable t) { st = "--"; stc = 0xFF8A8A96; }
        K18.b(g, st, cx, y + h - 8, 9.0f, stc, K18.b);
    }

    private static String trim(String s, int maxW, float size) {
        if (s == null) return "";
        if (K18.a(s, size, K18.c) <= maxW) return s;
        while (s.length() > 1 && K18.a(s + "…", size, K18.c) > maxW) s = s.substring(0, s.length() - 1);
        return s + "…";
    }
}

package com.lethalauction.m;

import java.util.Locale;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;

/** On-screen giveaway card (title, "type X to join", entries/time/prize, winner). */
public class K67 implements HudElement {
    public void extractRenderState(GuiGraphicsExtractor g, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        if (!K9.gaHud || mc.gui.hud.isHidden() || !K66.visible()) {
            return;
        }
        float sc = Math.max(0.5f, K9.gaScale);
        float cx = K9.gaX * (float)g.guiWidth();
        float y = K9.gaY * (float)g.guiHeight();

        String title = (K9.gaTitle == null || K9.gaTitle.isEmpty()) ? "GIVEAWAY" : K9.gaTitle;
        boolean running = K66.active();
        String line2;
        String sub;
        int line2col;
        if (running) {
            String kw = K9.gaKeyword == null ? "" : K9.gaKeyword;
            line2 = "Type " + kw + " to join!";
            line2col = 0xFFFFFFFF;
            long s = K66.secondsLeft();
            String tl = (s / 60L) + ":" + String.format(Locale.ROOT, "%02d", s % 60L);
            String prize = K9.gaPrize == null ? "" : K9.gaPrize.trim();
            sub = K66.count() + " entered   -   " + tl + " left" + (prize.isEmpty() ? "" : "   -   " + prize);
        } else {
            String w = K66.winner();
            if (w.isEmpty()) {
                line2 = "No entries";
                line2col = 0xFFB0B0B8;
                sub = "Giveaway ended";
            } else {
                line2 = "Winner: " + w;
                line2col = 0xFF7CE495;
                String prize = K9.gaPrize == null ? "" : K9.gaPrize.trim();
                sub = prize.isEmpty() ? "Congrats!" : ("Won " + prize);
            }
        }

        float tW = K18.a(title, 16.0f * sc, K18.c);
        float l2W = K18.a(line2, 13.0f * sc, K18.c);
        float sW = K18.a(sub, 10.0f * sc, K18.a);
        float w = Math.max(tW, Math.max(l2W, sW)) + 44.0f * sc;
        float h = 72.0f * sc;
        int x = Math.round(cx - w / 2.0f);
        int iy = Math.round(y);
        K18.a(g, x, iy, Math.round(w), Math.round(h), Math.round(10.0f * sc), 0xE6101014, 0x33FFFFFF);
        K18.a(g, x, iy, Math.round(w), Math.round(3.0f * sc), Math.round(10.0f * sc), 0xFFFFC21E);
        K18.b(g, title, cx, y + 20.0f * sc, 16.0f * sc, 0xFFFFC21E, K18.c);
        K18.b(g, line2, cx, y + 41.0f * sc, 13.0f * sc, line2col, K18.c);
        K18.b(g, sub, cx, y + 58.0f * sc, 10.0f * sc, 0xFFBFBFC8, K18.a);
    }
}

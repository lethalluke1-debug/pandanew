/*
 * On-login greeting: "Welcome, <name>" that fades in, holds, and fades out.
 */
package com.lethalauction.m;

import com.lethalauction.m.K18;
import com.lethalauction.m.K32;
import com.lethalauction.m.K37;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class K82
implements HudElement {
    private static volatile long at = 0L;
    private static volatile String name = "";
    private static final long FADE_IN = 420L;
    private static final long HOLD = 2600L;
    private static final long FADE_OUT = 1100L;

    // Called once on world/server join to play the greeting.
    public static void show(String who) {
        name = who == null ? "" : who;
        at = System.currentTimeMillis();
    }

    public void extractRenderState(GuiGraphicsExtractor g, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null || mc.gui.hud.isHidden() || !K37.c()) {
            return;
        }
        if (at == 0L || name.isEmpty()) {
            return;
        }
        long now = System.currentTimeMillis();
        long t = now - at;
        long total = FADE_IN + HOLD + FADE_OUT;
        if (t < 0L || t > total) {
            return;
        }
        float alpha;
        float rise;
        if (t < FADE_IN) {
            float k = (float)t / (float)FADE_IN;
            alpha = 1.0f - (float)Math.pow(1.0f - k, 3.0);
            rise = (1.0f - alpha) * 10.0f;
        } else if (t < FADE_IN + HOLD) {
            alpha = 1.0f;
            rise = 0.0f;
        } else {
            float k = (float)(t - FADE_IN - HOLD) / (float)FADE_OUT;
            alpha = 1.0f - k;
            rise = -k * 10.0f;
        }
        if (alpha <= 0.01f) {
            return;
        }
        int accent = K32.a();
        float cx = (float)g.guiWidth() / 2.0f;
        float cy = (float)g.guiHeight() * 0.3f + rise;
        float prev = K18.h;
        K18.h = prev * alpha;
        K18.b(g, "Welcome, " + name, cx, cy, 22.0f, -1, K18.c);
        K18.b(g, "LETHAL CLIENT", cx, cy + 20.0f, 9.0f, K18.a(accent, 0.9f), K18.b);
        K18.h = prev;
    }
}

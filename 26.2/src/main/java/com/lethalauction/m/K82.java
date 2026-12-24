/*
 * First-login welcome GUI: a frosted (blurred) accent wash with "Welcome, <name>"
 * that fades in, holds, and fades out over ~3s. Shows once per Minecraft launch.
 */
package com.lethalauction.m;

import com.lethalauction.m.K18;
import com.lethalauction.m.K32;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class K82
extends Screen {
    private static volatile boolean pending = false;
    private static volatile boolean shown = false;
    private static volatile String pendingName = "";
    private static final long FADE_IN = 350L;
    private static final long HOLD = 1900L;
    private static final long FADE_OUT = 750L;
    private final String name;
    private final long start = System.currentTimeMillis();
    private boolean closed = false;

    public K82(String n) {
        super((Component)Component.literal((String)"Welcome"));
        this.name = n == null ? "" : n;
    }

    // Armed on world/server join; only the first join of this launch counts.
    public static void arm(String who) {
        if (shown) {
            return;
        }
        pendingName = who == null ? "" : who;
        pending = true;
    }

    // Called every client tick: open the greeting once the world is in and no
    // other screen (e.g. the loading screen) is up.
    public static void tickOpen(Minecraft mc) {
        if (!pending || shown) {
            return;
        }
        if (mc.player == null || mc.level == null || mc.gui.screen() != null) {
            return;
        }
        pending = false;
        shown = true;
        mc.gui.setScreen((Screen)new K82(pendingName));
    }

    public boolean isPauseScreen() {
        return false;
    }

    public void tick() {
        long t = System.currentTimeMillis() - this.start;
        if (!this.closed && t >= FADE_IN + HOLD + FADE_OUT) {
            this.closed = true;
            this.minecraft.gui.setScreen((Screen)null);
        }
    }

    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(g, mouseX, mouseY, partialTick);
        long now = System.currentTimeMillis();
        long t = now - this.start;
        long total = FADE_IN + HOLD + FADE_OUT;
        float alpha;
        if (t < FADE_IN) {
            float k = (float)t / (float)FADE_IN;
            alpha = 1.0f - (float)Math.pow(1.0f - k, 3.0);
        } else if (t < FADE_IN + HOLD) {
            alpha = 1.0f;
        } else if (t < total) {
            alpha = 1.0f - (float)(t - FADE_IN - HOLD) / (float)FADE_OUT;
        } else {
            alpha = 0.0f;
        }
        if (alpha <= 0.0f) {
            return;
        }
        int accent = K32.a();
        K18.a(g, 0, 0, this.width, this.height, K18.a(accent, 0.34f * alpha));
        K18.a(g, 0, 0, this.width, this.height, K18.a(-16777216, 0.12f * alpha));
        float prev = K18.h;
        K18.h = prev * alpha;
        float cx = (float)this.width / 2.0f;
        float cy = (float)this.height / 2.0f;
        K18.b(g, "Welcome, " + this.name, cx, cy - 10.0f, 24.0f, -1, K18.c);
        K18.b(g, "LETHAL CLIENT", cx, cy + 16.0f, 10.0f, K18.a(-1, 0.85f), K18.b);
        K18.h = prev;
    }
}

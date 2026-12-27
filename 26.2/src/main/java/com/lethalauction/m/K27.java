/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement
 *  net.minecraft.client.DeltaTracker
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.PlayerFaceExtractor
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.client.resources.DefaultPlayerSkin
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.PlayerSkin
 *  org.joml.Matrix3x2fStack
 */
package com.lethalauction.m;

import com.lethalauction.auction.Auctions;
import com.lethalauction.auction.Transactions;
import com.lethalauction.mixin.TabOverlayAccessor;
import net.minecraft.client.multiplayer.PlayerInfo;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.lethalauction.m.K18;
import com.lethalauction.m.K19;
import com.lethalauction.m.K24;
import com.lethalauction.m.K37;
import com.lethalauction.m.K9;
import com.mojang.authlib.GameProfile;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.PlayerSkin;
import org.joml.Matrix3x2fStack;

public class K27
implements HudElement {
    public static final int a = 250;
    public static final int b = 84;
    public static final float c = 0.62f;
    private static final int e = -12200829;
    private static final int f = -42401;
    public static final K24 d = new K24(){

        @Override
        public String a() {
            return "the profit display";
        }

        @Override
        public float b() {
            return 250.0f * K27.a();
        }

        @Override
        public float c() {
            return 84.0f * K27.a();
        }

        @Override
        public float d() {
            return K9.v;
        }

        @Override
        public float e() {
            return K9.w;
        }

        @Override
        public void a(float fx, float fy) {
            K9.v = fx;
            K9.w = fy;
        }

        @Override
        public float f() {
            return K9.x;
        }

        @Override
        public void a(float size) {
            K9.x = size;
        }

        @Override
        public void g() {
            K9.v = 0.01f;
            K9.w = 0.32f;
            K9.x = 1.0f;
        }

        @Override
        public void a(GuiGraphicsExtractor g, float x, float y) {
            K27.a(g, x, y);
        }
    };

    public void extractRenderState(GuiGraphicsExtractor g, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        if (!K9.t || !K37.c() || mc.gui.hud.isHidden() || mc.gui.screen() instanceof K19) {
            return;
        }
        K27.a(g, K27.a(g.guiWidth()), K27.b(g.guiHeight()));
    }

    // Brief win/loss popup state (+1 on a win, "- All" on a loss).
    public static long flashAt = 0L;
    public static boolean flashWin = true;

    public static void flash(boolean win) {
        flashWin = win;
        flashAt = System.currentTimeMillis();
    }

    // The player's real skin can be a default placeholder right after launch
    // while it loads. A SkinManager lookup actively drives the load and reflects
    // the real skin once it arrives, so the head stops showing Steve/Alex.
    private static java.util.function.Supplier<PlayerSkin> skinLookup;
    private static java.util.UUID skinFor;

    private static PlayerSkin head(Minecraft mc) {
        try {
            if (mc.player != null) {
                if (skinLookup == null || !mc.player.getUUID().equals(skinFor)) {
                    skinFor = mc.player.getUUID();
                    skinLookup = mc.getSkinManager().createLookup(mc.player.getGameProfile(), false);
                }
                PlayerSkin sk = skinLookup.get();
                if (sk != null) {
                    return sk;
                }
                return mc.player.getSkin();
            }
        } catch (Throwable t) {
            // ignore
        }
        return mc.player != null ? mc.player.getSkin() : DefaultPlayerSkin.get(mc.getGameProfile());
    }

    // DonutSMP balance, read from the tab list (player entry / footer / header).
    private static final Pattern BAL = Pattern.compile("\\$\\s*([0-9][0-9,]*(?:\\.[0-9]+)?\\s*[kmbtKMBT]?)");
    private static long balAt = 0L;
    private static String balStr = "";

    private static String balIn(String s) {
        if (s == null) return null;
        Matcher m = BAL.matcher(s);
        if (m.find()) return "$" + m.group(1).replace(" ", "").toUpperCase(java.util.Locale.ROOT);
        return null;
    }

    private static String balance(Minecraft mc) {
        long now = System.currentTimeMillis();
        if (now - balAt < 500L) return balStr;
        balAt = now;
        try {
            if (mc.getConnection() != null && mc.player != null) {
                String b;
                PlayerInfo info = mc.getConnection().getPlayerInfo(mc.player.getUUID());
                if (info != null && info.getTabListDisplayName() != null && (b = balIn(info.getTabListDisplayName().getString())) != null) { balStr = b; return b; }
                TabOverlayAccessor tab = (TabOverlayAccessor)mc.gui.hud.getTabList();
                if (tab.lethalauction$footer() != null && (b = balIn(tab.lethalauction$footer().getString())) != null) { balStr = b; return b; }
                if (tab.lethalauction$header() != null && (b = balIn(tab.lethalauction$header().getString())) != null) { balStr = b; return b; }
            }
        } catch (Throwable t) {
            // ignore
        }
        return balStr;
    }

    public static float a() {
        return 0.54f * K9.x;
    }

    public static float a(int guiWidth) {
        return K9.v * Math.max(1.0f, (float)guiWidth - 250.0f * K27.a());
    }

    public static float b(int guiHeight) {
        return K9.w * Math.max(1.0f, (float)guiHeight - 84.0f * K27.a());
    }

    // Fills a rounded rectangle with a top->bottom gradient that FOLLOWS the corner
    // curve, so the gradient reaches the rounded edges cleanly (no squared-off / black
    // corners). Each row is inset by the circle equation inside the corner zones.
    public static void glassGrad(GuiGraphicsExtractor g, int x, int y, int w, int h, int r, int top, int bottom) {
        r = Math.max(0, Math.min(r, Math.min(w, h) / 2));
        for (int i = 0; i < h; ++i) {
            int inset = 0;
            if (r > 0 && i < r) {
                int dy = r - i;
                inset = (int)Math.round((double)r - Math.sqrt((double)(r * r - dy * dy)));
            } else if (r > 0 && i >= h - r) {
                int dy = r - (h - 1 - i);
                inset = (int)Math.round((double)r - Math.sqrt((double)(r * r - dy * dy)));
            }
            int col = K18.a(top, bottom, h <= 1 ? 0.0f : (float)i / (float)(h - 1));
            K18.a(g, x + inset, y + i, w - 2 * inset, 1, col);
        }
    }

    public static void a(GuiGraphicsExtractor g, float x, float y) {
        Minecraft mc = Minecraft.getInstance();
        long[] session = Transactions.d();
        long profit = session[0] - session[1];
        boolean up = profit >= 0L;
        int color = up ? -12200829 : -42401;
        float s = K27.a();
        float t = (float)(System.currentTimeMillis() % 3600000L) / 1000.0f;
        Matrix3x2fStack p = g.pose();
        p.pushMatrix();
        p.translate(x, y);
        p.scale(s);
        // frosted-glass card: a white->black vertical gradient that follows the rounded
        // corners (no squared-off black corners), a crisp top highlight, and a clean
        // white rounded outline — matching the music card.
        int rr = 16;
        K18.a(g, -3, -1, 256, 90, 18, K18.a(-16777216, 0.30f));          // soft drop shadow
        K27.glassGrad(g, 0, 0, 250, 84, rr, 0x50C8D0DA, 0xA805070C);     // light(top) -> near-black(bottom) glass
        K18.a(g, rr, 1, 250 - 2 * rr, 1, K18.a(-1, 0.30f));              // crisp white highlight line on top
        K18.a(g, 0, 0, 250, 84, rr, 0, K18.a(-1, 0.42f));               // clean white rounded outline
        K18.a(g, 12, 12, 60, 60, 10, -15722458);
        // Always render the player's head (the skin-model toggle was removed).
        PlayerFaceExtractor.extractRenderState((GuiGraphicsExtractor)g, (PlayerSkin)K27.head(mc), (int)18, (int)18, (int)48);
        // Title, big amount, then the win streak stacked directly below it (no balance line).
        K18.a(g, "PROFIT OF THE DAY", 86.0f, 17.0f, 10.0f, -7695450, K18.b);
        String amount = (up ? "+" : "-") + Auctions.a(Math.abs(profit));
        K18.a(g, amount, 86.0f, 41.0f, 21.0f, color, K18.c);
        // Win streak, directly under the profit — "Win streak: N", with a brief +1 / -All popup.
        if (K9.winStreakOn) {
            int orange = 0xFFFF8A3D;
            float wy = 65.0f;
            K18.a(g, "Win streak: ", 86.0f, wy, 11.0f, -7695450, K18.b);
            float lw = K18.a("Win streak: ", 11.0f, K18.b);
            String ws = Integer.toString(K9.winStreak);
            K18.a(g, ws, 86.0f + lw, wy, 11.0f, orange, K18.b);
            long since = System.currentTimeMillis() - flashAt;
            if (since >= 0L && since < 1100L) {
                float a = 1.0f - (float)since / 1100.0f;
                int col = flashWin ? 0xFF4DE07A : 0xFFFF5555;
                String txt = flashWin ? "+1" : "- All";
                K18.a(g, txt, 86.0f + lw + K18.a(ws + "  ", 11.0f, K18.b), wy, 11.0f, K18.a(col, a), K18.b);
            }
        }
        p.popMatrix();
    }
}


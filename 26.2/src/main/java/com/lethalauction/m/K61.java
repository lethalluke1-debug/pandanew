/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.NativeImage
 *  net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement
 *  net.fabricmc.loader.api.FabricLoader
 *  net.minecraft.client.DeltaTracker
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.PlayerFaceExtractor
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.multiplayer.PlayerInfo
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  net.minecraft.client.renderer.texture.DynamicTexture
 *  net.minecraft.resources.Identifier
 *  net.minecraft.world.entity.player.PlayerSkin
 *  org.joml.Matrix3x2fStack
 *  org.lwjgl.PointerBuffer
 *  org.lwjgl.system.MemoryStack
 *  org.lwjgl.util.tinyfd.TinyFileDialogs
 */
package com.lethalauction.m;

import com.lethalauction.m.K18;
import com.lethalauction.m.K24;
import com.lethalauction.m.K37;
import com.lethalauction.m.K55;
import com.lethalauction.m.K56;
import com.lethalauction.m.K57;
import com.lethalauction.m.K59;
import com.lethalauction.m.K9;
import com.mojang.blaze3d.platform.NativeImage;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.entity.player.PlayerSkin;
import org.joml.Matrix3x2fStack;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

public class K61
implements HudElement {
    public static final int a = 182;
    public static final float b = 0.72f;
    static final int c = 256;
    static final int d = 26;
    private static final int f = -435548650;
    private static final int g = 0x30FFFFFF;
    private static final int h = -7695450;
    private static int i = -1;
    private static Identifier j;
    private static int k;
    private static final long l = 10000L;
    private static final long m = 1000L;
    private static final List<K55.C106> n;
    private static String o;
    private static Identifier p;
    private static int q;
    private static int r;
    private static int s;
    private static volatile boolean t;
    public static final K24 e;

    public void extractRenderState(GuiGraphicsExtractor g, DeltaTracker deltaTracker) {
        if (Minecraft.getInstance().gui.screen() == null) {
            K61.a(g);
        }
    }

    public static void a(GuiGraphicsExtractor g) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) {
            return;
        }
        if (!K9.an || !K37.c() || mc.gui.hud.isHidden()) {
            return;
        }
        if (!K55.d() && !K55.e() && K55.j() < 0) {
            return;
        }
        float alpha = 1.0f;
        if (K55.i()) {
            long age = System.currentTimeMillis() - K55.k();
            if (age >= 11000L) {
                return;
            }
            if (age > 10000L) {
                alpha = 1.0f - (float)(age - 10000L) / 1000.0f;
            }
        }
        float prev = K18.h;
        K18.h = prev * Math.max(0.0f, Math.min(1.0f, alpha));
        if (K55.e() || K55.i()) {
            K61.fullscreen(g);
        } else {
            K61.a(g, e.a(g.guiWidth()), e.b(g.guiHeight()));
        }
        K18.h = prev;
    }

    // Full-screen giveaway "announcement": a dimmed backdrop, the game name in big Minecraft
    // font, the live entrant count, the game animation, then the winner reveal with their head.
    private static void fullscreen(GuiGraphicsExtractor g) {
        int W = g.guiWidth();
        int H = g.guiHeight();
        int game = K55.a();
        java.util.List<K55.C106> entries = K55.b();
        int n = entries.size();
        int acc = K32.a();
        int gold = 0xFFFFC24A;
        int goldHi = 0xFFFFD98A;
        // backdrop: a solid dark background if enabled, else a light dim so the world shows through
        K18.a(g, 0, 0, W, H, K9.bn ? 0xF2080A10 : 0x3C000000);
        if (K55.i()) {
            // Winner reveal: no game frame, zoom in on the winner full-screen.
            String win = K55.l();
            int widx = K55.j();
            float age = (float)(System.currentTimeMillis() - K55.k());
            float zin = K61.clamp01(age / 500.0f);
            float cy = (float)H * 0.46f;
            float big = 72.0f + 54.0f * K61.a(zin);          // pop-scale the figure in
            // Real 3D model winner reveal: render a full rotating player model on the podium
            // when we're in-world; fall back to the 2D hero figure otherwise.
            Minecraft rmc = Minecraft.getInstance();
            if (rmc.player != null) {
                // soft spotlight glow behind the model
                K18.a(g, (float)W / 2.0f, cy, big * 1.15f, K18.a(acc, 0.16f));
                K18.a(g, (float)W / 2.0f, cy, big * 0.78f, K18.a(acc, 0.14f));
                int cxp = W / 2, cyp = Math.round(cy + big * 0.5f);
                int half = Math.round(big);
                int x0 = cxp - half, x1 = cxp + half;
                int y0 = Math.round(cy - big * 0.75f), y1 = cyp + Math.round(big * 0.2f);
                int size = Math.max(10, Math.round(big * 0.95f));
                // slow turntable: swing the look target so the model rotates on its podium
                float ang = (float)((System.currentTimeMillis() % 5000L) / 5000.0 * Math.PI * 2.0);
                float lookX = cxp + (float)Math.sin(ang) * 900.0f;
                float lookY = cyp - big * 1.4f;
                InventoryScreen.extractEntityInInventoryFollowsMouse((GuiGraphicsExtractor)g, x0, y0, x1, y1, size, 0.0625f, lookX, lookY, (LivingEntity)rmc.player);
            } else {
                K56.bigFigure(g, (float)W / 2.0f, cy + big * 0.5f, big, widx);
            }
            // ---------- winner banner (bottom), styled like a stream giveaway card ----------
            java.util.List<K55.C106> el = K55.b();
            K55.C106 went = (widx >= 0 && widx < el.size()) ? el.get(widx) : null;
            String plat = went == null || went.b == null ? "" : went.b;
            boolean isTw = plat.equalsIgnoreCase("twitch");
            boolean isYt = plat.equalsIgnoreCase("youtube");
            String platLabel = isTw ? "Twitch" : (isYt ? "YouTube" : null);
            int platCol = isTw ? 0xFFB69BFF : (isYt ? 0xFFFF6A7A : 0xFF9AA2AE);
            String prize = K9.bh == null ? "" : K9.bh.trim();
            float pop = K61.a(K61.clamp01(age / 480.0f));

            float bw = Math.min(640.0f, (float)W * 0.72f);
            float bh = 96.0f;
            float bx = ((float)W - bw) / 2.0f;
            float byy = (float)H - bh - 88.0f;
            K18.a(g, Math.round(bx - 4.0f), Math.round(byy - 4.0f), Math.round(bw + 8.0f), Math.round(bh + 8.0f), 18, K18.a(gold, 0.16f * pop)); // gold halo
            K18.a(g, Math.round(bx), Math.round(byy), Math.round(bw), Math.round(bh), 15, K18.a(0xF00E1017, pop), K18.a(gold, pop)); // card + gold rim
            K18.a(g, Math.round(bx + 14.0f), Math.round(byy + 1.0f), Math.round(bw - 28.0f), 1, K18.a(-1, 0.18f * pop));       // top sheen
            // face (left): viewers have no MC skin, so this uses the client's skin as the avatar
            float fsz = bh - 30.0f;
            float fx = bx + 16.0f, fy = byy + 15.0f;
            K18.a(g, Math.round(fx - 3.0f), Math.round(fy - 3.0f), Math.round(fsz + 6.0f), Math.round(fsz + 6.0f), 6, K18.a(gold, 0.22f * pop), K18.a(gold, 0.5f * pop));
            if (rmc.player != null) {
                PlayerFaceExtractor.extractRenderState((GuiGraphicsExtractor)g, rmc.player.getSkin(), Math.round(fx), Math.round(fy), Math.round(fsz));
            }
            // WINNER + name + platform (left aligned)
            float tx = fx + fsz + 18.0f;
            K18.a(g, "WINNER", tx, byy + 20.0f, 10.0f, K18.a(gold, pop), K18.MC);
            float nmSize = win != null && win.length() > 14 ? 20.0f : 26.0f;
            K18.a(g, win, tx + 1.5f, byy + 38.0f + 1.5f, nmSize, K18.a(0xCC000000, pop), K18.MC);
            K18.a(g, win, tx, byy + 38.0f, nmSize, K18.a(goldHi, pop), K18.MC);
            if (platLabel != null) {
                K18.a(g, platLabel + ": " + win, tx, byy + bh - 16.0f, 9.0f, K18.a(platCol, pop), K18.MC);
            }
            // WINS badge (right)
            if (!prize.isEmpty()) {
                float gw = 156.0f, gh = bh - 30.0f;
                float gx = bx + bw - gw - 15.0f, gy = byy + 15.0f;
                K18.a(g, Math.round(gx), Math.round(gy), Math.round(gw), Math.round(gh), 11, K18.a(0xFF1C7A3A, pop), K18.a(0xFF52E888, pop));
                K18.b(g, "WINS", gx + gw / 2.0f, gy + 15.0f, 9.0f, K18.a(0xFFBFF5D2, pop), K18.MC);
                K18.b(g, prize.toUpperCase(java.util.Locale.ROOT), gx + gw / 2.0f, gy + gh - 14.0f, 14.0f, K18.a(-1, pop), K18.MC);
            }
            // Play again / Close buttons (visual) + ESC hint
            float btY = byy + bh + 16.0f;
            float btW = 150.0f, btH = 30.0f, gap2 = 18.0f;
            float paX = (float)W / 2.0f - btW - gap2 / 2.0f;
            K18.a(g, Math.round(paX), Math.round(btY), Math.round(btW), Math.round(btH), 8, K18.a(0xFF222A42, pop), K18.a(-1, 0.18f * pop));
            K18.b(g, "Play again", paX + btW / 2.0f, btY + btH / 2.0f + 0.5f, 11.0f, K18.a(-1, pop), K18.MC);
            float clX = (float)W / 2.0f + gap2 / 2.0f;
            K18.a(g, Math.round(clX), Math.round(btY), Math.round(btW), Math.round(btH), 8, K18.a(gold, pop), K18.a(gold, pop));
            K18.b(g, "Close", clX + btW / 2.0f, btY + btH / 2.0f + 0.5f, 11.0f, K18.a(0xFF1A1206, pop), K18.MC);
            K18.b(g, "Press ESC to close", (float)W / 2.0f, btY + btH + 13.0f, 8.0f, K18.a(-1, 0.5f * pop), K18.MC);
        } else {
            // Announcement plays fully FIRST, then the game fades in (no overlap) full-screen.
            float prog = K55.r();
            float titleA = 1.0f - K61.clamp01((prog - 0.12f) / 0.08f);   // announcement gone by ~20%
            float gameA = K61.clamp01((prog - 0.20f) / 0.08f);           // game only starts at 20%
            if (gameA > 0.01f && n >= 2) {
                float prevG = K18.h;
                K18.h = prevG * gameA;
                K56.a(g, game, entries, n, K55.j(), K55.r(), K55.e(), 0, 0, W, H);   // full-screen, frameless
                K18.h = prevG;
                // prize centred at the very top (game draws its own title + ALIVE on the sides)
                String pz = K9.bh == null ? "" : K9.bh.trim();
                if (!pz.isEmpty()) {
                    K18.b(g, "Prize: " + pz, (float)W / 2.0f, 15.0f, 11.0f, gold, K18.MC);
                }
            }
            if (titleA > 0.01f) {
                String gname = game >= 0 && game < K55.n.length ? K55.n[game].toUpperCase(java.util.Locale.ROOT) : "GIVEAWAY";
                float ty = (float)H * 0.42f;
                float pop = K61.clamp01(prog / 0.10f);
                float sz = 30.0f + 16.0f * pop;
                float prevA = K18.h;
                K18.h = prevA * titleA;
                K18.b(g, "THE GAME IS", (float)W / 2.0f, ty - 46.0f, 15.0f, 0xFFEFF3F8, K18.MC);
                K18.b(g, gname, (float)W / 2.0f + 3.0f, ty + 3.0f, sz, 0xCC000000, K18.MC);
                K18.b(g, gname, (float)W / 2.0f, ty, sz, goldHi, K18.MC);
                K18.b(g, n + " players entered", (float)W / 2.0f, ty + 40.0f, 16.0f, acc, K18.MC);
                K18.h = prevA;
            }
        }
    }

    public static float a() {
        return 0.72f * K9.aq;
    }

    public static int b() {
        return 208;
    }

    public static void a(GuiGraphicsExtractor g, float x, float y) {
        K61.a(g, x, y, K61.a());
    }

    public static void a(GuiGraphicsExtractor g, float x, float y, float s) {
        Matrix3x2fStack p = g.pose();
        p.pushMatrix();
        p.translate(x, y);
        p.scale(s);
        K61.b(g);
        p.popMatrix();
    }

    // Minecraft player head for an entrant name (async-loaded, cached). Null for names that
    // can't be a Minecraft IGN, so the caller falls back to a platform-coloured dot.
    private static K75.Avatar head(String name) {
        if (name == null) return null;
        String n = name.replaceAll("[^A-Za-z0-9_]", "");
        if (n.length() < 3 || n.length() > 16) return null;
        return K75.getRect("https://mc-heads.net/avatar/" + n + "/16.png");
    }

    private static int platColor(String p) {
        return "youtube".equals(p) ? 0xFFFF3B30 : ("twitch".equals(p) ? 0xFF9146FF : 0xFFFFAA00);
    }

    // Render any Minecraft item as a small icon centred at (cx, cy) — the prize "emoji".
    static void item(GuiGraphicsExtractor g, float cx, float cy, float size, String id) {
        try {
            Identifier rid = id.contains(":") ? Identifier.parse(id) : Identifier.fromNamespaceAndPath("minecraft", id);
            Item it = (Item)BuiltInRegistries.ITEM.getValue(rid);
            ItemStack stack = new ItemStack((ItemLike)it);
            if (stack.isEmpty()) {
                return;
            }
            Matrix3x2fStack p = g.pose();
            p.pushMatrix();
            p.translate(cx - size / 2.0f, cy - size / 2.0f);
            p.scale(size / 16.0f);
            g.item(stack, 0, 0);
            p.popMatrix();
        } catch (Exception exception) {
            // empty catch block
        }
    }

    // Giveaway lobby shown while entries are open: GIVEAWAY header, timer, !join prompt, prize,
    // progress bar, entrant list and join toasts. When the timer ends / START is pressed,
    // b() falls through to the chosen game.
    private static void lobby(GuiGraphicsExtractor g) {
        java.util.List<K55.C106> entries = K55.b();
        int n = entries.size();
        int acc = K32.a();                        // theme accent
        int accHi = K18.a(acc, -1, 0.5f);         // lightened accent (readable on dark)
        int W = 182;
        int rowH = 14;
        int maxRows = 6;
        int shown = Math.min(n, maxRows);
        int listTop = 68;
        int H = n > 0 ? listTop + Math.max(rowH, shown * rowH) + 6 : 64;
        // frosted-glass panel: a white->black vertical gradient that follows the rounded
        // corners, plus a clean white outline — matching the client's other frosted cards.
        K27.glassGrad(g, 0, 0, W, H, 11, 0x46B8C0CC, 0xCC06080C);
        K18.a(g, 0, 0, W, H, 11, 0, K18.a(-1, 0.30f));
        // header: GIVEAWAY (left) + ? (right) — vanilla Minecraft font to match the reference
        K18.a(g, "GIVEAWAY", 10.0f, 12.0f, 9.0f, -1, K18.MC);
        // live entrant count beside the header — kept OFF the "Type in chat" row so it
        // can never overlap that text.
        if (n > 0) {
            float gw = K18.a("GIVEAWAY", 9.0f, K18.MC);
            K18.a(g, n + " joined", 10.0f + gw + 8.0f, 13.0f, 8.0f, 0xFF4ADE80, K18.MC);
        }
        K18.c(g, "?", (float)(W - 9), 12.0f, 11.0f, 0xFF8A8F98, K18.MC);
        // live viewer counts, subtle, left of the ?
        float vx = (float)(W - 20);
        int ytv = K77.youtubeViewers();
        int twv = K77.twitchViewers();
        if (ytv >= 0) {
            String s = Integer.toString(ytv);
            K18.c(g, s, vx, 13.0f, 8.0f, -1, K18.MC);
            vx -= K18.a(s, 8.0f, K18.MC) + 3.0f;
            K18.b(g, K22.a(60560), vx, 17.0f, 8.0f, 0xFFFF3B30, K22.a);
            vx -= 12.0f;
        }
        if (twv >= 0) {
            String s = Integer.toString(twv);
            K18.c(g, s, vx, 13.0f, 8.0f, -1, K18.MC);
            vx -= K18.a(s, 8.0f, K18.MC) + 3.0f;
            K18.b(g, K22.a(60677), vx, 17.0f, 8.0f, 0xFF9146FF, K22.a);
        }
        // big timer, top-left
        int secs = K55.n();
        String tm = secs >= 0 ? secs / 60 + ":" + (secs % 60 < 10 ? "0" : "") + secs % 60 : Integer.toString(n);
        K18.a(g, tm, 9.0f, 27.0f, 22.0f, -1, K18.MC);
        // prize directly under the timer: "Prize:" + optional item icon + text
        String prize = K9.bh == null ? "" : K9.bh.trim();
        String pitem = K9.bi == null ? "" : K9.bi.trim();
        if (!prize.isEmpty() || !pitem.isEmpty()) {
            float lw = K18.a("Prize: ", 8.5f, K18.MC);
            K18.a(g, "Prize:", 9.0f, 47.0f, 8.5f, 0xFFFFC24A, K18.MC);
            float px = 9.0f + lw;
            if (!pitem.isEmpty()) {
                K61.item(g, px + 5.5f, 47.0f, 12.0f, pitem);   // centred on the prize text (cy = 47)
                px += 14.0f;
            }
            if (!prize.isEmpty()) {
                String pv = K61.b(prize, pitem.isEmpty() ? 110.0f : 96.0f);
                K18.a(g, pv, px, 47.0f, 8.5f, -1, K18.MC);
            }
        }
        // right column: type-in-chat prompt (the entrant count now lives in the header)
        K18.a(g, "Type in chat:", 78.0f, 24.0f, 9.0f, 0xFFB9B9C3, K18.MC);
        K18.a(g, "!join <username>", 78.0f, 37.0f, 11.0f, accHi, K18.MC);
        // subtle progress track with a bright knob (reference style)
        float frac = secs >= 0 && K9.av > 0 ? Math.max(0.0f, Math.min(1.0f, (float)K55.o() / (float)((long)K9.av * 1000L))) : 0.0f;
        K18.a(g, 10, 57, W - 20, 4, 2, 0x33FFFFFF);
        if (frac > 0.0f) {
            K18.a(g, 10, 57, Math.max(2, (int)((float)(W - 20) * frac)), 4, 2, K18.a(acc, 0.6f));
            K18.a(g, 10.0f + (float)(W - 20) * frac, 59.0f, 3.4f, -1);
        }
        // entrant list (only once people join; the empty state matches the reference)
        for (int i = 0; i < shown; ++i) {
            K55.C106 e = entries.get(n - 1 - i);
            int ry = listTop + i * rowH;
            int col = K61.platColor(e.b);
            long age = System.currentTimeMillis() - e.c;
            // join animation: a freshly joined row eases in from the right, and its head
            // spins once. Older rows (age past the windows below) sit still.
            float in = Math.min(1.0f, (float)age / 340.0f);
            float ease = 1.0f - (1.0f - in) * (1.0f - in);           // easeOutQuad
            float slide = (1.0f - ease) * 24.0f;
            var p = g.pose();
            p.pushMatrix();
            p.translate(slide, 0.0f);
            K75.Avatar hd = K61.head(e.a);
            if (hd != null) {
                if (age < 720L) {                                   // one quick spin on join
                    float sp = 1.0f - (float)age / 720.0f;
                    p.pushMatrix();
                    p.translate(13.5f, (float)ry + 5.5f);
                    p.rotate(sp * 6.2831855f);
                    p.translate(-13.5f, -((float)ry + 5.5f));
                    K18.a(g, hd.id, 8, ry, 11, 11, hd.w, hd.h);
                    p.popMatrix();
                } else {
                    K18.a(g, hd.id, 8, ry, 11, 11, hd.w, hd.h);
                }
                K18.a(g, 6, ry + 9, 4, 4, 1, col);
            } else {
                K18.a(g, 9, ry + 2, 7, 7, 2, col);
            }
            // name left-aligned, right next to the head; age right-aligned, both vertically centred on the head (centre = ry+5.5)
            K18.a(g, K61.b(e.a, 118.0f), 23.0f, (float)ry + 5.5f, 9.5f, -1, K18.MC);
            K18.c(g, age < 4000L ? "now" : age / 1000L + "s", (float)(W - 8), (float)ry + 5.5f, 9.0f, 0xFF8A8F98, K18.MC);
            p.popMatrix();
        }
        if (n > shown) {
            K18.b(g, "+" + (n - shown) + " more", (float)W / 2.0f, (float)(listTop + shown * rowH) + 1.0f, 7.5f, 0xFF8A8F98, K18.MC);
        }
        // join message: bottom-right under the box, right-aligned, accent-coloured — matches the screenshot.
        int shownToasts = 0;
        long now2 = System.currentTimeMillis();
        for (int i = n - 1; i >= 0 && shownToasts < 2; --i) {
            K55.C106 e = entries.get(i);
            long age = now2 - e.c;
            if (age > 2600L) continue;
            float in = age < 200L ? (float)age / 200.0f : 1.0f;
            float fade = age > 2200L ? 1.0f - (float)(age - 2200L) / 400.0f : 1.0f;
            float a = Math.max(0.0f, Math.min(1.0f, in * fade));
            String nm = K61.b(e.a, 112.0f);
            String full = "+ " + nm + " joined!";
            K75.Avatar hd = K61.head(e.a);
            boolean hasHead = hd != null;
            float txtW = K18.a(full, 9.0f, K18.MC);
            int bw = Math.round(txtW + (hasHead ? 25.0f : 14.0f));
            int ty = H + 6 + shownToasts * 19;
            int rightEdge = W - 4;
            int x0 = rightEdge - bw + (int)((1.0f - in) * 8.0f);   // right-aligned, tiny slide-in
            // dark pill + accent border (height 16 → centre at ty+8)
            K18.a(g, x0, ty, bw, 16, 4, K18.a(0xFF0B0D12, 0.82f * a), K18.a(acc, 0.9f * a));
            float cyT = (float)(ty + 8);
            float tx = hasHead ? (float)(x0 + 18) : (float)(x0 + 7);
            if (hasHead) {
                K18.a(g, hd.id, x0 + 5, ty + 3, 10, 10, hd.w, hd.h, K18.a(-1, a));
                K18.a(g, x0 + 4, ty + 11, 3, 3, 1, K18.a(K61.platColor(e.b), a));
            }
            // text, vertically centred, with a soft shadow
            K18.a(g, full, tx + 1.0f, cyT + 1.0f, 9.0f, K18.a(0xFF000000, 0.55f * a), K18.MC);
            K18.a(g, full, tx, cyT, 9.0f, K18.a(acc, a), K18.MC);
            ++shownToasts;
        }
    }

    static void b(GuiGraphicsExtractor g) {
        if (K55.d() && !K55.e() && !K55.i()) {
            K61.lobby(g);
            return;
        }
        int game;
        List<K55.C106> entries = K55.b();
        int n = entries.size();
        K18.a(g, 0, 0, 182, 208, 14, -435548650, 0x30FFFFFF);
        game = K55.e() || K55.i() ? K55.a() : (K9.ax < 0 || K9.ax >= K55.n.length ? 0 : K9.ax);
        if (n < 2) {
            K61.a(g, game);
            K61.b(g, n);
            K61.b(g, entries, n);
            K61.e(g);
            K61.d(g);
            return;
        }
        if (game == -1) {
            K61.c(g);
        } else {
            K56.a(g, game, entries, n, K55.j(), K55.r(), K55.e(), 6, 6, 170, 170);
        }
        K61.d(g);
        K61.b(g, n);
        K61.b(g, entries, n);
        K61.e(g);
        if (K55.i()) {
            K61.b(g, 91.0f, 91.0f, 81.0f);
        }
    }

    private static void a(GuiGraphicsExtractor g, List<K55.C106> entries, int n) {
        boolean showNames;
        float cx = 91.0f;
        float cy = 91.0f;
        float R = 81.0f;
        K61.a(n);
        double rot = K55.g();
        double seg = Math.PI * 2 / (double)n;
        K18.a(g, cx, cy, R + 3.0f, 0x22000000);
        Matrix3x2fStack p = g.pose();
        p.pushMatrix();
        p.translate(cx, cy);
        p.rotate((float)rot);
        if (j != null) {
            K18.a(g, j, Math.round(-R), Math.round(-R), Math.round(2.0f * R), Math.round(2.0f * R), 256, 256);
        }
        float nameStart = R * 0.3f;
        boolean bl = showNames = (float)(Math.PI * 2 * (double)(R * 0.55f) / (double)n) >= 8.0f;
        if (showNames) {
            for (int i = 0; i < n; ++i) {
                double a = (double)i * seg + seg / 2.0;
                p.pushMatrix();
                p.rotate((float)a);
                String nm = K61.b(entries.get((int)i).a, R - nameStart - 6.0f);
                K18.a(g, nm, nameStart, 0.3f, 8.0f, -1072688617, K18.c);
                K18.a(g, nm, nameStart, 0.0f, 8.0f, -1, K18.c);
                p.popMatrix();
            }
        }
        p.popMatrix();
        K61.b(g, cx, cy);
        K61.a(g, cx, cy - R - 4.0f, 11.0f, 13.0f, -1);
    }

    private static List<K55.C106> d() {
        ArrayList<K55.C106> l = new ArrayList<K55.C106>();
        for (int i = 0; i < 6; ++i) {
            l.add(new K55.C106("", "game"));
        }
        return l;
    }

    private static void a(GuiGraphicsExtractor g, int game) {
        if (game == -1) {
            K61.c(g);
        } else {
            K56.a(g, game, n, n.size(), -1, 0.0f, false, 6, 6, 170, 170);
        }
        String msg = K55.c() == 0 ? "Waiting for entries" : "Need 2+ to start";
        float w = K18.a(msg, 9.0f, K18.c) + 18.0f;
        float x = 91.0f - w / 2.0f;
        K18.a(g, Math.round(x), 152, Math.round(w), 17, 8, -871756266);
        K18.b(g, msg, 91.0f, 160.5f, 9.0f, -4208940, K18.c);
    }

    private static void c(GuiGraphicsExtractor g) {
        float t = (float)System.currentTimeMillis() / 1000.0f;
        int[] cols = new int[]{-45702, -11548161, -15797, -10888821, -5215233, -26051};
        for (int i = 0; i < 9; ++i) {
            float bx = 24 + i * 53 % 134;
            float by = 30 + i * 37 % 122;
            float fx = bx + (float)Math.sin((double)t * 0.7 + (double)i) * 7.0f;
            float fy = by + (float)Math.cos((double)t * 0.6 + (double)i * 1.3) * 7.0f;
            float a = 0.18f + 0.12f * (float)Math.sin(t + (float)i);
            K18.b(g, "?", fx, fy, 16.0f + (float)(i % 3 * 6), K18.a(cols[i % cols.length], Math.max(0.08f, a)), K18.c);
        }
        K18.b(g, "?", 91.0f, 91.0f, 40.0f, 0x22FFFFFF, K18.c);
        K18.b(g, "RANDOM", 91.0f, 125.0f, 10.0f, -4208940, K18.c);
    }

    private static void d(GuiGraphicsExtractor g) {
        long ms = K55.o();
        if (ms < 0L) {
            return;
        }
        int secs = (int)Math.ceil((double)ms / 1000.0);
        boolean low = secs <= 10;
        float shake = 0.0f;
        if (ms <= 10000L && ms > 9000L) {
            shake = 2.0f * (float)(ms - 9000L) / 1000.0f;
        } else if (ms <= 5000L) {
            shake = 0.4f + 0.7f * (1.0f - (float)ms / 5000.0f);
        }
        float t = (float)System.currentTimeMillis() / 1000.0f;
        float dx = (float)(Math.sin(t * 55.0f) * (double)shake);
        String txt = secs >= 60 ? secs / 60 + ":" + String.format("%02d", secs % 60) : secs + "s";
        float w = K18.a(txt, 10.0f, K18.c) + 20.0f;
        float x = 91.0f - w / 2.0f + dx;
        K18.a(g, Math.round(x), 6, Math.round(w), 17, 8, low ? -231074794 : -435022046);
        K18.b(g, txt, x + w / 2.0f, 14.5f, 10.0f, low ? -41907 : -1, K18.c);
    }

    private static float a(float p) {
        float c1 = 1.70158f;
        float c3 = c1 + 1.0f;
        float k = p - 1.0f;
        return 1.0f + c3 * k * k * k + c1 * k * k;
    }

    private static float clamp01(float v) {
        return v < 0.0f ? 0.0f : (v > 1.0f ? 1.0f : v);
    }

    private static void b(GuiGraphicsExtractor g, float cx, float cy, float R) {
        float age = System.currentTimeMillis() - K55.k();
        if (age < 0.0f) {
            return;
        }
        int pieces = 70;
        float dur = 2600.0f;
        for (int i = 0; i < pieces; ++i) {
            float seed = (float)(i * 1297 % 1000) / 1000.0f;
            float t = age / dur - seed * 0.25f;
            if (t < 0.0f || t > 1.0f) continue;
            float sx = (float)(i * 73 % 100) / 100.0f * 172.0f + 5.0f;
            float driftX = (float)Math.sin(age / 240.0f + (float)i) * 6.0f;
            float py = -6.0f + t * 206.0f;
            float a2 = 1.0f - t;
            int col = K55.a(i);
            float w = 3 + i % 3;
            float h = 2 + i % 2;
            float prev = K18.h;
            K18.h = prev * Math.max(0.0f, Math.min(1.0f, a2));
            K18.a(g, Math.round(sx + driftX), Math.round(py), Math.round(w), Math.round(h), 1, col);
            K18.h = prev;
        }
        float in = Math.min(1.0f, age / 320.0f);
        float s = 0.6f + 0.4f * K61.a(in);
        Matrix3x2fStack p = g.pose();
        p.pushMatrix();
        p.translate(cx, cy - R * 0.42f);
        p.scale(s);
        K18.b(g, "CONGRATULATIONS", 0.6f, 0.6f, 15.0f, -872415232, K18.c);
        K18.b(g, "CONGRATULATIONS", 0.0f, 0.0f, 15.0f, -7605, K18.c);
        p.popMatrix();
    }

    private static void b(GuiGraphicsExtractor g, List<K55.C106> entries, int n) {
        float cx = 91.0f;
        float sy = 195.0f;
        if (K55.i()) {
            String lbl = "WINNER ";
            float wl = K18.a(lbl, 8.5f, K18.b);
            String w = K61.a(K55.l(), 162.0f - wl);
            float wn = K18.a(w, 12.0f, K18.c);
            float x = cx - (wl + wn) / 2.0f;
            K18.a(g, lbl, x, sy, 8.5f, -10888821, K18.b);
            K18.a(g, w, x + wl, sy, 12.0f, -1, K18.c);
        } else if (K55.e()) {
            K18.b(g, "Spinning\u2026", cx, sy, 10.0f, -2893598, K18.c);
        } else if (K55.d()) {
            K18.b(g, K61.f(), cx, sy, 9.5f, -1578256, K18.c);
        } else {
            K18.b(g, n + " entries", cx, sy, 9.5f, -7695450, K18.b);
        }
    }

    private static void e(GuiGraphicsExtractor g) {
        long age = System.currentTimeMillis() - K55.f();
        String nm = K55.t();
        if (nm == null || nm.isEmpty() || age > 2200L) {
            return;
        }
        float in = Math.min(1.0f, (float)age / 220.0f);
        float out = age > 1700L ? 1.0f - (float)(age - 1700L) / 500.0f : 1.0f;
        float ease = 1.0f - (float)Math.pow(1.0f - in, 3.0);
        float rise = (1.0f - ease) * 8.0f;
        String txt = "+ " + nm;
        float tw = K18.a(txt, 9.0f, K18.c);
        float w = tw + 18.0f;
        float x = 91.0f - w / 2.0f;
        float y = 28.0f + rise;
        float prev = K18.h;
        K18.h = prev * Math.max(0.0f, Math.min(1.0f, out));
        K18.a(g, Math.round(x), Math.round(y), Math.round(w), 16, 8, -435153118);
        K18.a(g, "+", x + 8.0f, y + 8.0f, 9.5f, -10888821, K18.c);
        K18.a(g, nm, x + 8.0f + K18.a("+ ", 9.0f, K18.c), y + 8.0f, 9.0f, -1, K18.c);
        K18.h = prev;
    }

    private static void b(GuiGraphicsExtractor g, float cx, float cy) {
        K18.a(g, cx, cy, 19.0f, -15657697);
        K18.a(g, cx, cy, 17.0f, -14999248);
        Identifier img = K61.e();
        if (img != null) {
            float s = 32.0f;
            K18.a(g, img, Math.round(cx - s / 2.0f), Math.round(cy - s / 2.0f), Math.round(s), Math.round(s), q, r);
        } else {
            K18.a(g, cx, cy, 13.0f, -15797);
            K18.b(g, "$", cx, cy - 0.5f, 15.0f, -12965114, K18.c);
        }
    }

    public static void c() {
        if (t) {
            return;
        }
        t = true;
        Thread thread = new Thread(() -> {
            try {
                String chosen;
                try (MemoryStack stack = MemoryStack.stackPush();){
                    PointerBuffer filters = stack.mallocPointer(1);
                    filters.put(stack.UTF8((CharSequence)"*.png"));
                    filters.flip();
                    chosen = TinyFileDialogs.tinyfd_openFileDialog((CharSequence)"Choose a PNG for the wheel center", (CharSequence)"", (PointerBuffer)filters, (CharSequence)"PNG images", (boolean)false);
                }
                if (chosen == null) {
                    return;
                }
                byte[] bytes = Files.readAllBytes(Path.of(chosen, new String[0]));
                try (NativeImage check = NativeImage.read((byte[])bytes);){
                    if (check.getWidth() < 1) {
                        return;
                    }
                }
                Path dir = FabricLoader.getInstance().getConfigDir().resolve("lethalauction");
                Files.createDirectories(dir, new FileAttribute[0]);
                Path dest = dir.resolve("wheel-center.png");
                Files.write(dest, bytes, new OpenOption[0]);
                Minecraft.getInstance().execute(() -> {
                    K9.aw = dest.toString();
                    K9.b();
                    o = null;
                });
            }
            catch (Exception exception) {
            }
            finally {
                t = false;
            }
        }, "Lethal wheel image picker");
        thread.setDaemon(true);
        thread.start();
    }

    private static Identifier e() {
        String path;
        String string = path = K9.aw == null ? "" : K9.aw.trim();
        if (path.isEmpty()) {
            p = null;
            o = "";
            return null;
        }
        if (path.equals(o)) {
            return p;
        }
        o = path;
        try {
            byte[] bytes = Files.readAllBytes(Path.of(path, new String[0]));
            NativeImage img = NativeImage.read((byte[])bytes);
            q = img.getWidth();
            r = img.getHeight();
            K61.a(img);
            Identifier loc = Identifier.fromNamespaceAndPath((String)"lethalauction", (String)("wheel/center_" + ++s));
            Minecraft.getInstance().getTextureManager().register(loc, (AbstractTexture)new DynamicTexture(() -> "Lethal wheel center", img));
            p = loc;
        }
        catch (Exception e) {
            p = null;
        }
        return p;
    }

    private static void a(NativeImage img) {
        int w = img.getWidth();
        int h = img.getHeight();
        float cx = (float)w / 2.0f;
        float cy = (float)h / 2.0f;
        float r = (float)Math.min(w, h) / 2.0f;
        for (int y = 0; y < h; ++y) {
            for (int x = 0; x < w; ++x) {
                float dx = (float)x + 0.5f - cx;
                float dy = (float)y + 0.5f - cy;
                float d = (float)Math.sqrt(dx * dx + dy * dy);
                float keep = Math.max(0.0f, Math.min(1.0f, r - d + 0.5f));
                if (keep >= 1.0f) continue;
                int p = img.getPixel(x, y);
                int a = Math.round((float)(p >>> 24 & 0xFF) * keep);
                img.setPixel(x, y, p & 0xFFFFFF | a << 24);
            }
        }
    }

    private static void b(GuiGraphicsExtractor g, int n) {
        String label = n + (n == 1 ? " entry" : " entries");
        float tw = K18.a(label, 8.5f, K18.c);
        float w = tw + 22.0f;
        K18.a(g, 8, 6, Math.round(w), 17, 8, -435022046);
        K59.a(g, 60402, 19.0f, 14.5f, 10.0f, -4208940);
        K18.a(g, label, 27.0f, 14.5f, 8.5f, -1, K18.c);
    }

    private static void a(GuiGraphicsExtractor g, K55.C106 e, float cx, float cy, float s) {
        Identifier tex;
        if (s < 1.0f) {
            return;
        }
        int size = Math.round(s);
        int x = Math.round(cx - (float)size / 2.0f);
        int y = Math.round(cy - (float)size / 2.0f);
        K18.a(g, x - 1, y - 1, size + 2, size + 2, 2, 0x66000000);
        PlayerSkin skin = K61.b(e.a);
        if (skin != null) {
            try {
                PlayerFaceExtractor.extractRenderState((GuiGraphicsExtractor)g, (PlayerSkin)skin, (int)x, (int)y, (int)size);
                return;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (K61.a(e.b)) {
            int col = K59.c(e.b);
            K18.a(g, x, y, size, size, 2, K18.a(col, -15986922, 0.55f));
            K59.a(g, K59.b(e.b), cx, cy, (float)size * 0.8f, col);
            return;
        }
        String url = K61.c(e.a);
        Identifier identifier = tex = url == null ? null : K57.a(url);
        if (tex != null) {
            K18.a(g, tex, x, y, size, size, K57.c(url), K57.d(url));
        } else {
            K18.a(g, x, y, size, size, 2, -13946042);
        }
    }

    private static boolean a(String p) {
        return "twitch".equals(p) || "youtube".equals(p) || "tiktok".equals(p);
    }

    private static PlayerSkin b(String name) {
        if (name == null || name.isEmpty()) {
            return null;
        }
        Minecraft mc = Minecraft.getInstance();
        ClientPacketListener conn = mc.getConnection();
        if (conn == null) {
            return null;
        }
        try {
            for (PlayerInfo info : conn.getOnlinePlayers()) {
                if (!info.getProfile().name().equalsIgnoreCase(name)) continue;
                return info.getSkin();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private static String c(String name) {
        if (name == null) {
            return null;
        }
        String n = name.trim();
        if (!n.matches("[A-Za-z0-9_]{1,16}")) {
            return null;
        }
        return "https://mc-heads.net/avatar/" + n + "/16.png";
    }

    private static String f() {
        String custom;
        String string = custom = K9.au == null ? "" : K9.au.trim();
        if (!custom.isEmpty()) {
            return custom;
        }
        String amt = K9.at == null || K9.at.isBlank() ? "1" : K9.at.trim();
        return "pay $" + amt + " to enter";
    }

    private static void a(GuiGraphicsExtractor g, float cx, float topY, float w, float h, int color) {
        int rows = Math.round(h);
        for (int r = 0; r < rows; ++r) {
            float t = (float)r / (float)rows;
            float hw = w / 2.0f * (1.0f - t);
            K18.a(g, Math.round(cx - hw), Math.round(topY + (float)r), Math.max(1, Math.round(hw * 2.0f)), 1, color);
        }
    }

    private static String a(String s, float maxW) {
        if (s == null) {
            return "";
        }
        if (K18.a(s, 12.0f, K18.c) <= maxW) {
            return s;
        }
        while (s.length() > 1 && K18.a(s + "\u2026", 12.0f, K18.c) > maxW) {
            s = s.substring(0, s.length() - 1);
        }
        return s + "\u2026";
    }

    private static String b(String s, float maxW) {
        if (s == null) {
            return "";
        }
        if (K18.a(s, 8.0f, K18.c) <= maxW) {
            return s;
        }
        while (s.length() > 1 && K18.a(s + "\u2026", 8.0f, K18.c) > maxW) {
            s = s.substring(0, s.length() - 1);
        }
        return s + "\u2026";
    }

    private static void a(int n) {
        if (n == i && j != null) {
            return;
        }
        i = n;
        try {
            NativeImage img = K61.b(n);
            Identifier loc = Identifier.fromNamespaceAndPath((String)"lethalauction", (String)("wheel/w_" + ++k));
            DynamicTexture tex = new DynamicTexture(() -> "Lethal wheel", img);
            Minecraft.getInstance().getTextureManager().register(loc, (AbstractTexture)tex);
            j = loc;
        }
        catch (Exception e) {
            j = null;
        }
    }

    private static NativeImage b(int n) {
        NativeImage img = new NativeImage(256, 256, true);
        double c = 128.0;
        double r = c - 4.0;
        double seg = Math.PI * 2 / (double)n;
        for (int y = 0; y < 256; ++y) {
            for (int x = 0; x < 256; ++x) {
                double dx = (double)x + 0.5 - c;
                double dy = (double)y + 0.5 - c;
                double d = Math.sqrt(dx * dx + dy * dy);
                if (d > r || d < 17.0) {
                    img.setPixel(x, y, 0);
                    continue;
                }
                double ang = Math.atan2(dy, dx);
                if (ang < 0.0) {
                    ang += Math.PI * 2;
                }
                int si = (int)(ang / seg) % n;
                int col = K55.a(si);
                double within = ang - (double)si * seg;
                double edge = Math.min(within, seg - within) * d;
                if (edge < 1.1) {
                    col = -15986664;
                } else if (d > r - 5.0) {
                    col = K61.a(col, 0.72f);
                } else if (d > r - 9.0) {
                    col = K61.a(col, 0.88f);
                }
                img.setPixel(x, y, col);
            }
        }
        return img;
    }

    private static int a(int argb, float f) {
        int a = argb >>> 24;
        int rr = Math.round((float)(argb >> 16 & 0xFF) * f);
        int gg = Math.round((float)(argb >> 8 & 0xFF) * f);
        int bb = Math.round((float)(argb & 0xFF) * f);
        return a << 24 | rr << 16 | gg << 8 | bb;
    }

    static {
        n = K61.d();
        q = 1;
        r = 1;
        e = new K24(){

            @Override
            public String a() {
                return "the Chat Games wheel";
            }

            @Override
            public float b() {
                return 182.0f * K61.a();
            }

            @Override
            public float c() {
                return (float)K61.b() * K61.a();
            }

            @Override
            public float d() {
                return K9.ao;
            }

            @Override
            public float e() {
                return K9.ap;
            }

            @Override
            public void a(float fx, float fy) {
                K9.ao = fx;
                K9.ap = fy;
            }

            @Override
            public float f() {
                return K9.aq;
            }

            @Override
            public void a(float size) {
                K9.aq = size;
            }

            @Override
            public void g() {
                K9.ao = 0.5f;
                K9.ap = 0.2f;
                K9.aq = 1.0f;
            }

            @Override
            public void a(GuiGraphicsExtractor g, float x, float y) {
                K61.a(g, x, y);
            }
        };
    }
}


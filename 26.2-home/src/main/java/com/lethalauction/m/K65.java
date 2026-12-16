package com.lethalauction.m;

import com.lethalauction.LethalAuctionClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

/**
 * Dedicated, standalone account-switcher screen (opened from the title screen).
 * Not part of the main Lethal Client menu - its own window.
 */
public class K65 extends Screen {
    private final Screen parent;
    private final List<Hit> hits = new ArrayList<>();

    public K65(Screen parent) {
        super((Component)Component.literal((String)"Accounts"));
        this.parent = parent;
    }

    public boolean isPauseScreen() {
        return false;
    }

    public void onClose() {
        if (this.minecraft != null) {
            this.minecraft.gui.setScreen(this.parent);
        }
    }

    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        this.hits.clear();
        int acc = K32.a();
        int accBorder = K18.a(acc, 0.45f);
        int cardFill = 0x14FFFFFF;
        int cardBorder = 0x1FFFFFFF;
        int title = 0xFFF5F5FA;
        int muted = 0xFF9A9AA8;
        int subtle = 0xFF7A7A88;

        List<K63.Acc> accs = K63.list();
        int st = K63.addState();
        int rows = accs.size();
        int statusH = st == K63.WAITING ? 92 : (st == K63.WORKING ? 50 : ((st == K63.DONE || st == K63.FAIL) ? 50 : 0));
        int listH = rows == 0 ? 72 : rows * 62;
        int panelW = 480;
        int panelH = 64 + (statusH > 0 ? statusH + 12 : 0) + listH + 12 + 44 + 24;
        if (panelH > this.height - 20) panelH = this.height - 20;
        int px = (this.width - panelW) / 2;
        int py = Math.max(10, (this.height - panelH) / 2);

        // background + panel
        K18.a(g, 0, 0, this.width, this.height, 0xFF0E0E12);
        K18.a(g, px, py, panelW, panelH, 14, 0xF21A1A24, accBorder);

        // header
        K18.b(g, K22.a(60237), (float)(px + 32), (float)(py + 36), 18.0f, acc, K22.a);
        K18.a(g, "Accounts", (float)(px + 52), (float)(py + 24), 15.0f, title, K18.c);
        K18.a(g, "Sign in with Microsoft and switch without restarting.", (float)(px + 52), (float)(py + 43), 10.0f, muted, K18.a);

        int bx = px + panelW - 20 - 120;
        if (st == K63.WAITING || st == K63.WORKING) {
            this.btn(g, mouseX, mouseY, bx, py + 22, 120, 26, "Cancel", 0xFF3A1C1F, 0xFF5A2A2E, 0xFFFF8A8A, K63::cancelAdd);
        } else {
            this.btn(g, mouseX, mouseY, bx, py + 22, 120, 26, "Add account", K32.c(), K18.a(acc, 0.5f), K32.d(), K63::beginAdd);
        }

        int cy = py + 64;
        if (st == K63.WAITING) {
            K18.a(g, px + 20, cy, panelW - 40, statusH, 10, cardFill, cardBorder);
            K18.a(g, "Finish sign-in in your browser", (float)(px + 36), (float)(cy + 22), 11.5f, title, K18.c);
            K18.a(g, "If it didn't open, go to the link and enter this code:", (float)(px + 36), (float)(cy + 40), 9.5f, muted, K18.a);
            K18.a(g, K63.userCode(), (float)(px + 36), (float)(cy + 66), 15.0f, K32.d(), K18.c);
            K18.a(g, K63.verifyUri(), (float)(px + 150), (float)(cy + 68), 10.0f, subtle, K18.a);
            this.btn(g, mouseX, mouseY, px + panelW - 20 - 110, cy + 14, 110, 24, "Open page", K32.c(), K18.a(acc, 0.5f), K32.d(),
                    () -> { try { Util.getPlatform().openUri(K63.verifyUri()); } catch (Throwable ignored) {} });
            this.btn(g, mouseX, mouseY, px + panelW - 20 - 110, cy + 44, 110, 24, "Copy code", 0xFF26262F, 0xFF3A3A44, 0xFFE0E0E8,
                    () -> { try { Minecraft.getInstance().keyboardHandler.setClipboard(K63.userCode()); } catch (Throwable ignored) {} });
            cy += statusH + 12;
        } else if (st == K63.WORKING) {
            K18.a(g, px + 20, cy, panelW - 40, statusH, 10, cardFill, cardBorder);
            K18.a(g, K63.addMsg().isEmpty() ? "Working..." : K63.addMsg(), (float)(px + 36), (float)(cy + 30), 11.0f, title, K18.a);
            cy += statusH + 12;
        } else if (st == K63.DONE || st == K63.FAIL) {
            K18.a(g, px + 20, cy, panelW - 40, statusH, 10, cardFill, cardBorder);
            K18.a(g, K63.addMsg(), (float)(px + 36), (float)(cy + 30), 11.0f, st == K63.FAIL ? 0xFFFF7A7A : 0xFF86E39B, K18.a);
            this.btn(g, mouseX, mouseY, px + panelW - 20 - 76, cy + 12, 76, 26, "OK", 0xFF26262F, 0xFF3A3A44, 0xFFE0E0E8, K63::clearAddResult);
            cy += statusH + 12;
        }

        if (rows == 0 && st == K63.IDLE) {
            K18.a(g, px + 20, cy, panelW - 40, 72, 10, cardFill, cardBorder);
            K18.b(g, "No accounts yet", (float)(px + panelW / 2), (float)(cy + 32), 12.0f, title, K18.c);
            K18.b(g, "Click \"Add account\" to sign in with Microsoft.", (float)(px + panelW / 2), (float)(cy + 50), 9.5f, subtle, K18.a);
            cy += 84;
        } else {
            for (K63.Acc a : accs) {
                boolean cur = K63.isActive(a);
                int rx = px + 20, ry = cy, rw = panelW - 40;
                K18.a(g, rx, ry, rw, 54, 10, cardFill, cur ? accBorder : cardBorder);
                int hx = rx + 11, hy = ry + 11, hs = 32;
                K18.a(g, hx - 2, hy - 2, hs + 4, hs + 4, 6, 0xFF2A2A33);
                String id = a.uuid();
                Identifier hd = K63.head(id);
                if (hd != null) {
                    K20.accHead(g, hd, hx, hy, hs);
                } else {
                    String ini = a.name().isEmpty() ? "?" : a.name().substring(0, 1).toUpperCase(Locale.ROOT);
                    K18.b(g, ini, (float)(hx + hs / 2), (float)(hy + hs / 2 - 6), 15.0f, muted, K18.c);
                }
                K18.a(g, a.name(), (float)(rx + 56), (float)(ry + 21), 12.0f, title, K18.c);
                K18.a(g, id.length() >= 8 ? id.substring(0, 8) + "…" : id, (float)(rx + 56), (float)(ry + 36), 9.0f, subtle, K18.a);
                final K63.Acc fa = a;
                int remX = rx + rw - 88, swX = remX - 92;
                if (cur) {
                    K18.a(g, swX, ry + 14, 84, 26, 6, K18.a(acc, 0.16f), accBorder);
                    K18.b(g, "Active", (float)(swX + 42), (float)(ry + 27), 10.5f, K32.d(), K18.c);
                } else {
                    this.btn(g, mouseX, mouseY, swX, ry + 14, 84, 26, "Switch", K32.c(), K18.a(acc, 0.5f), K32.d(),
                            () -> new Thread(() -> K63.switchTo(fa), "lethal-acc-switch").start());
                }
                this.btn(g, mouseX, mouseY, remX, ry + 14, 84, 26, "Remove", 0xFF3A1C1F, 0xFF5A2A2E, 0xFFFF8A8A, () -> K63.remove(fa));
                cy += 62;
            }
        }

        // footer
        int doneY = py + panelH - 20 - 26;
        this.btn(g, mouseX, mouseY, px + panelW - 20 - 100, doneY, 100, 26, "Done", 0xFF26262F, 0xFF3A3A44, 0xFFE0E0E8, this::onClose);
        K18.a(g, "Switching lasts until you close the game.", (float)(px + 20), (float)(doneY + 9), 9.0f, subtle, K18.a);
    }

    private void btn(GuiGraphicsExtractor g, int mx, int my, int x, int y, int w, int h, String label, int fill, int border, int textColor, Runnable r) {
        boolean hv = mx >= x && mx < x + w && my >= y && my < y + h;
        K18.a(g, x, y, w, h, 6, hv ? K18.a(fill, -1, 0.12f) : fill, border);
        K18.b(g, label, (float)x + (float)w / 2.0f, (float)y + (float)h / 2.0f - 4.0f, 10.5f, textColor, K18.c);
        this.hits.add(new Hit(x, y, w, h, r));
    }

    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) return true;
        int mx = (int)event.x(), my = (int)event.y();
        for (Hit h : new ArrayList<>(this.hits)) {
            if (h.in(mx, my)) {
                if (h.r != null) h.r.run();
                LethalAuctionClient.playClick();
                return true;
            }
        }
        return true;
    }

    private static final class Hit {
        final int x, y, w, h;
        final Runnable r;
        Hit(int x, int y, int w, int h, Runnable r) { this.x = x; this.y = y; this.w = w; this.h = h; this.r = r; }
        boolean in(int mx, int my) { return mx >= this.x && mx < this.x + this.w && my >= this.y && my < this.y + this.h; }
    }
}

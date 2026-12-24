/*
 * Lethal Client — on-screen Text overlays. Client-side only. Each overlay is a
 * line of text (optionally with inline {item} icons) drawn on the HUD, always
 * horizontally centred. It stays visible over the pause screen, the player list
 * and the chat box (registered both as a HUD element and on the screen overlay
 * hook). Per-overlay: font, colour, bold, underline, shadow, size, vertical
 * position and an animation. Saved to a config file so they survive restarts.
 */
package com.lethalauction.m;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.lethalauction.LethalAuctionClient;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_7923;
import net.minecraft.class_9779;
import org.joml.Matrix3x2fStack;

public final class K82 implements HudElement {
    public static final String[] ANIM = new String[]{"None", "Pulse", "Rainbow", "Wave", "Glow", "Typewriter"};
    public static final String[] FONT_LABEL = new String[]{"Default", "Small Caps"};
    public static final String[] FONT_ID = new String[]{"", "font_smallcaps"};
    // colour-picker palette (ARGB, opaque)
    public static final int[] PALETTE = new int[]{
        0xFFFFFFFF, 0xFFFFC24A, 0xFFE0453E, 0xFFEC6AA0, 0xFFB06BE0, 0xFF6AA0FF,
        0xFF4EC98B, 0xFF54C7D4, 0xFFF2E14E, 0xFFFF8A3A, 0xFF9AA2AE, 0xFF11131A };

    public static final class Txt {
        public String text = "Your text here";
        public String font = "";
        public int color = 0xFFFFFFFF;
        public boolean bold = false;
        public boolean underline = false;
        public boolean shadow = true;
        public float size = 1.4f;      // 0.5 .. 4.0
        public float x = 0.5f;         // horizontal 0..1 (kept centred)
        public float y = 0.18f;        // vertical 0..1
        public int anim = 0;           // index into ANIM
        public boolean on = true;

        public Txt() {
        }
    }

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("lethalauction-text.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final List<Txt> list = new ArrayList<Txt>();
    private static boolean loaded;

    public K82() {
    }

    // ===== model / persistence =====
    public static synchronized List<Txt> list() {
        K82.load();
        return list;
    }

    public static synchronized Txt add() {
        K82.load();
        Txt t = new Txt();
        t.color = K32.a() | 0xFF000000;   // start in the accent colour
        list.add(t);
        K82.save();
        return t;
    }

    public static synchronized void remove(int i) {
        K82.load();
        if (i >= 0 && i < list.size()) {
            list.remove(i);
            K82.save();
        }
    }

    private static synchronized void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        try {
            if (Files.exists(FILE)) {
                try (Reader rd = Files.newBufferedReader(FILE);){
                    List<Txt> saved = GSON.fromJson(rd, new TypeToken<List<Txt>>(){}.getType());
                    if (saved != null) {
                        for (Txt t : saved) {
                            if (t != null && t.text != null) {
                                if (t.font == null) t.font = "";
                                list.add(t);
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            LethalAuctionClient.LOGGER.warn("Could not read text overlays", (Throwable)e);
        }
    }

    public static synchronized void save() {
        try {
            if (FILE.getParent() != null) {
                Files.createDirectories(FILE.getParent());
            }
            try (Writer w = Files.newBufferedWriter(FILE);){
                GSON.toJson(list, w);
            }
        } catch (Exception e) {
            LethalAuctionClient.LOGGER.warn("Could not save text overlays", (Throwable)e);
        }
    }

    // ===== rendering =====
    @Override
    public void render(class_332 g, class_9779 deltaTracker) {
        try {
            class_310 mc = class_310.method_1551();
            if (mc != null && mc.field_1690 != null && mc.field_1690.field_1842) {
                return;   // respect F1 (hide HUD) during normal play
            }
        } catch (Throwable t) {
            // ignore
        }
        K82.render(g);
    }

    // Draw every enabled overlay. Called from the HUD element (gameplay / chat /
    // tab list) and from the screen overlay hook (pause and other menus).
    public static void render(class_332 g) {
        try {
            K82.load();
            if (list.isEmpty()) {
                return;
            }
            int sw = g.method_51421();
            int sh = g.method_51443();
            long t = System.currentTimeMillis();
            for (Txt o : list) {
                if (o == null || !o.on || o.text == null || o.text.isEmpty()) {
                    continue;
                }
                K82.one(g, o, sw, sh, t);
            }
        } catch (Throwable t) {
            // never break the HUD
        }
    }

    private static void one(class_332 g, Txt o, int sw, int sh, long t) {
        class_2960 font = o.font == null || o.font.isEmpty() ? K18.MC : K18.a(o.font);
        float ts = Math.max(5.0f, o.size * 12.0f);
        if (o.anim == 1) {   // Pulse
            ts *= 1.0f + 0.06f * (float)Math.sin(t / 170.0);
        }
        boolean perChar = o.anim == 2 || o.anim == 3 || o.anim == 5;   // Rainbow / Wave / Typewriter
        List<Object> segs = K82.parse(o.text);
        float itemW = ts * 1.15f;
        // measure + count drawable units
        float totalW = 0.0f;
        int units = 0;
        for (Object s : segs) {
            if (s instanceof String) {
                String str = (String)s;
                totalW += K18.a(str, ts, font);
                units += str.length();
            } else {
                totalW += itemW;
                ++units;
            }
        }
        float cx = (float)sw * o.x;
        float baseY = (float)sh * o.y;
        float startX = cx - totalW / 2.0f;
        int reveal = o.anim == 5 ? (int)(t / 90L % (long)(units + 10)) : units;
        float x = startX;
        int ci = 0;
        for (Object s : segs) {
            if (s instanceof String) {
                String str = (String)s;
                if (perChar) {
                    float runStart = x;
                    for (int k = 0; k < str.length(); ++k) {
                        String ch = String.valueOf(str.charAt(k));
                        float cwid = K18.a(ch, ts, font);
                        boolean show = o.anim != 5 || ci < reveal;
                        if (show) {
                            int col = o.anim == 2 ? K82.hsv((float)(t / 1000.0) * 0.6f + (float)ci * 0.07f, 0.75f, 1.0f) : o.color;
                            float yoff = o.anim == 3 ? (float)Math.sin(t / 200.0 + (double)ci * 0.5) * ts * 0.16f : 0.0f;
                            K82.emit(g, ch, x, baseY + yoff, ts, col, font, o.bold, o.shadow, false);
                        }
                        x += cwid;
                        ++ci;
                    }
                    if (o.underline && x > runStart) {
                        K18.a(g, Math.round(runStart), Math.round(baseY + ts * 0.46f), Math.max(1, Math.round(x - runStart)), Math.max(1, Math.round(ts / 11.0f)), o.color);
                    }
                } else {
                    boolean glow = o.anim == 4;
                    float runStart = x;
                    K82.emit(g, str, x, baseY, ts, o.color, font, o.bold, o.shadow, glow);
                    float w = K18.a(str, ts, font);
                    if (o.underline) {
                        K18.a(g, Math.round(runStart), Math.round(baseY + ts * 0.46f), Math.max(1, Math.round(w)), Math.max(1, Math.round(ts / 11.0f)), o.color);
                    }
                    x += w;
                    ci += str.length();
                }
            } else {
                String id = (String)((Object[])s)[0];
                boolean show = o.anim != 5 || ci < reveal;
                if (show) {
                    K82.item(g, x + itemW / 2.0f, baseY, itemW, id);
                }
                x += itemW;
                ++ci;
            }
        }
    }

    // Draw one left-aligned string with optional glow halo, drop shadow and faux-bold.
    private static void emit(class_332 g, String s, float x, float cy, float ts, int color, class_2960 font, boolean bold, boolean shadow, boolean glow) {
        if (glow) {
            long t = System.currentTimeMillis();
            float ga = 0.10f + 0.08f * (float)Math.sin(t / 240.0);
            int gc = K18.a(color, Math.max(0.04f, ga));
            for (int k = 0; k < 8; ++k) {
                double a = (double)k / 8.0 * 6.2832;
                K18.a(g, s, x + (float)Math.cos(a) * 1.7f, cy + (float)Math.sin(a) * 1.7f, ts, gc, font);
            }
        }
        if (shadow) {
            float sa = 0.55f * (float)((color >>> 24) & 0xFF) / 255.0f;
            K18.a(g, s, x + 1.0f, cy + 1.0f, ts, K18.a(0xFF000000, sa), font);
        }
        K18.a(g, s, x, cy, ts, color, font);
        if (bold) {
            K18.a(g, s, x + Math.max(0.6f, ts * 0.045f), cy, ts, color, font);
        }
    }

    // Render any Minecraft item as a small icon centred at (cx, cy) — the inline {item} glyph.
    private static void item(class_332 g, float cx, float cy, float size, String id) {
        try {
            class_2960 rid = id.contains(":") ? class_2960.method_60654((String)id) : class_2960.method_60655((String)"minecraft", (String)id);
            class_1792 it = (class_1792)class_7923.field_41178.method_63535(rid);
            class_1799 stack = new class_1799((class_1935)it);
            if (stack.method_7960()) {
                return;
            }
            Matrix3x2fStack p = g.method_51448();
            p.pushMatrix();
            p.translate(cx - size / 2.0f, cy - size / 2.0f);
            p.scale(size / 16.0f);
            g.method_51427(stack, 0, 0);
            p.popMatrix();
        } catch (Exception exception) {
            // empty catch block
        }
    }

    // Split text into a list whose entries are either a String (plain text run)
    // or a one-element Object[] holding an item id (from a {item} token).
    private static List<Object> parse(String s) {
        ArrayList<Object> out = new ArrayList<Object>();
        if (s == null) {
            return out;
        }
        StringBuilder cur = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c == '{') {
                int e = s.indexOf(125, i);   // '}'
                if (e > i) {
                    String id = s.substring(i + 1, e).trim().toLowerCase(java.util.Locale.ROOT);
                    if (cur.length() > 0) {
                        out.add(cur.toString());
                        cur.setLength(0);
                    }
                    if (!id.isEmpty()) {
                        out.add(new Object[]{id});
                    }
                    i = e;
                    continue;
                }
            }
            cur.append(c);
        }
        if (cur.length() > 0) {
            out.add(cur.toString());
        }
        return out;
    }

    private static int hsv(float h, float s, float v) {
        h = (h % 1.0f + 1.0f) % 1.0f;
        float i = (float)Math.floor(h * 6.0f);
        float f = h * 6.0f - i;
        float p = v * (1.0f - s);
        float q = v * (1.0f - f * s);
        float tt = v * (1.0f - (1.0f - f) * s);
        float r, g, b;
        switch ((int)i % 6) {
            case 0: r = v; g = tt; b = p; break;
            case 1: r = q; g = v; b = p; break;
            case 2: r = p; g = v; b = tt; break;
            case 3: r = p; g = q; b = v; break;
            case 4: r = tt; g = p; b = v; break;
            default: r = v; g = p; b = q;
        }
        return 0xFF000000 | (int)(r * 255.0f) << 16 | (int)(g * 255.0f) << 8 | (int)(b * 255.0f);
    }
}

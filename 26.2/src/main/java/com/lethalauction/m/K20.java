/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.blaze3d.platform.InputConstants
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphicsExtractor
 *  net.minecraft.client.gui.components.PlayerFaceExtractor
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.InventoryScreen
 *  net.minecraft.client.input.CharacterEvent
 *  net.minecraft.client.input.KeyEvent
 *  net.minecraft.client.input.MouseButtonEvent
 *  net.minecraft.client.renderer.RenderPipelines
 *  net.minecraft.client.resources.DefaultPlayerSkin
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.Identifier
 *  net.minecraft.util.Util
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.PlayerSkin
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  org.joml.Matrix3x2fStack
 */
package com.lethalauction.m;

import com.lethalauction.LethalAuctionClient;
import com.lethalauction.auction.Auctions;
import com.lethalauction.auction.Transactions;
import com.lethalauction.m.K1;
import com.lethalauction.m.K12;
import com.lethalauction.m.K14;
import com.lethalauction.m.K16;
import com.lethalauction.m.K18;
import com.lethalauction.m.K19;
import com.lethalauction.m.K2;
import com.lethalauction.m.K22;
import com.lethalauction.m.K25;
import com.lethalauction.m.K27;
import com.lethalauction.m.K29;
import com.lethalauction.m.K30;
import com.lethalauction.m.K31;
import com.lethalauction.m.K32;
import com.lethalauction.m.K37;
import com.lethalauction.m.K39;
import com.lethalauction.m.K4;
import com.lethalauction.m.K40;
import com.lethalauction.m.K47;
import com.lethalauction.m.K48;
import com.lethalauction.m.K49;
import com.lethalauction.m.K50;
import com.lethalauction.m.K53;
import com.lethalauction.m.K55;
import com.lethalauction.m.K58;
import com.lethalauction.m.K59;
import com.lethalauction.m.K6;
import com.lethalauction.m.K61;
import com.lethalauction.m.K8;
import com.lethalauction.m.K9;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.platform.InputConstants;
import java.awt.Color;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.PlayerFaceExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

public class K20
extends Screen {
    static final int a = 1036;
    static final int b = 518;
    static final int c = -789515;
    static final int d = -1842200;
    static final int e = -6578268;
    static final int f = -5001030;
    static final int g = -7371369;
    static final int h = -15724264;
    static final int i = -15002078;
    static final int j = -15461606;
    static final int k = -13356484;
    static final int l = -3927012;
    static final int m = 61328;
    static final int n = 60394;
    static final int o = 60192;
    static final int p = 60161;
    static final int q = 60188;
    static final int r = 60000;
    static final int s = 60001;
    static final int t = 59999;
    static final int u = 60041;
    static final int v = 60156;
    static final int w = 60245;
    static final int x = 60181;
    static final int y = 63191;
    static final int z = 60024;
    static final int A = 61082;
    static final int B = 60231;
    static final int C = 60077;
    static final int D = 60225;
    static final Identifier E = K18.a("textures/gui/frame.png");
    static final Identifier F = K18.a("textures/gui/sidebar.png");
    static final Identifier G = K18.a("textures/gui/content.png");
    static final String[] H = new String[]{"Limelight", "Sunset", "Electric", "Nebula", "Goldrush", "Emerald", "Christmas", "Crimson"};
    static final int[][] I = new int[][]{{12122374, 15268192, 326015, 1580036}, {16646258, 16607492, 11546111, 1966632}, {3042046, 311038, 6257407, 660016}, {10374911, 13073407, 5970121, 1441842}, {16694536, 16767081, 16619528, 2824202}, {515470, 3405747, 500337, 795424}, {14826811, 3123788, 16765514, 797206}, {16660068, 16611167, 13762567, 1835017}};
    static final int J = 232;
    static final int K = 54;
    static final int L = 1027;
    static final int M = 508;
    private static C82 N = K20.b();
    private C82 O = N;
    private final float[] P = new float[C82.values().length];
    private final float[] Q = new float[C82.values().length];
    private final float[] R = new float[C82.values().length];
    private final List<C81> S = new ArrayList<C81>();
    // ----- Live Streams tab state (mock data for now) -----
    private int lsFeatured = 0;
    private int lsFilter = 0;          // 0=all, 1=Twitch, 2=YouTube
    private long lsPreviewAt = System.currentTimeMillis();
    private int lsCurFrame = 0;
    private int lsPrevFrame = 2;
    private final float[] lsRowAnim = new float[16];
    private static final String[] LS_NAME = {"nightvisionenvy", "MiNoSpeakk", "maze102109", "BagelKing", "snowytrades", "donut_god"};
    private static final int[] LS_PLAT = {0, 0, 1, 0, 1, 0};   // 0=Twitch, 1=YouTube
    private static final int[] LS_VIEW = {38, 13, 6, 52, 21, 9};
    private static final String[] LS_TITLE = {"BAGELSMP GRIND — !drop", "chill mining asmr", "late night donuts", "TOP 1 NETWORTH GRIND", "snow shards farming", "HOLY A9 BBO"};
    // placeholder profile pictures (swapped for real Twitch/YouTube avatars once the backend feeds URLs)
    private static final String[] LS_PFP = {
        "https://mc-heads.net/avatar/nightvisionenvy/32",
        "https://mc-heads.net/avatar/MiNoSpeakk/32",
        "https://mc-heads.net/avatar/maze102109/32",
        "https://mc-heads.net/avatar/BagelKing/32",
        "https://mc-heads.net/avatar/snowytrades/32",
        "https://mc-heads.net/avatar/Notch/32"
    };
    private KeyMapping T;
    private boolean U;
    private float V = 1.0f;
    private float W;
    private float X;
    private long Y = System.currentTimeMillis();
    private static final float Z = 320.0f;
    private int aa;
    private int ab = 0;
    private int ac;
    private int ad;
    private int ae = -1;
    private long af = System.currentTimeMillis();
    private long ag;
    private static final String[] ah = new String[]{"DonutSMP"};
    private long ai;
    private String aj = "";
    private int ak;
    private int al;
    private int am;
    private int an;
    private float ao;
    private static final int ap = 247;
    private static final int aq = 128;
    private static final int ar = 381;
    private static final int as = 369;
    private static final int at = 38;
    private static final int au = 41;
    private static final int av = 9;
    private final K31 aw = K31.a(40);
    private final K31 ax = K31.b(12);
    private final K31 ay = K31.a(K9.bc, 5);
    private final K31 az = K31.a(K9.bd, 5);
    private final K31 aA = K31.b(12);
    private final K31 aB = K31.a(32);
    private final K31 aC = K31.a("1", 5);
    private final K31 aD = K31.b(12);
    private final K31 aE = K31.a(16);
    private final K31 hsField = K31.b(12);
    private static int aF;
    private final K31 aG = K31.b(12);
    private final K31 aH = K31.a("60", 5);
    private boolean aI;
    private boolean aJ;
    private int aK;
    private ItemStack aL = ItemStack.EMPTY;
    private K31 aM;
    // ----- bookmarks (filter presets) -----
    private boolean bmEdit = false;      // editor overlay open
    private int bmSel = 0;               // selected chip: 0 = All, 1.. = custom preset (index+1)
    private int bmEditIdx = -1;          // custom preset being edited in the panel; -1 = none
    private int bmNameBound = -2;        // which preset the rename field is currently seeded from
    private final K31 bmNameField = K31.a(16);
    private java.util.List<BmPreset> bmModel = null;  // live editing copy while the editor is open
    private List<ItemStack> aN = List.of();
    private List<ItemStack> aO = List.of();
    private String aP;
    private ItemStack aQ = ItemStack.EMPTY;
    private float aR;
    private float aS;
    private float aT;
    private float aU;
    private float aV;
    private int aW = -1;
    private int aX;
    private int aY;
    private long aZ;
    private long ba;
    private static final int bb = 836;
    private static final int bc = 144;
    private int bd;
    private boolean be;
    private static final int bf = 60164;
    private static final int bg = 241;
    private static final int bh = 500;
    private static final int bi = 360;
    private K4.C63 bj;
    private final K31 bk = K31.a(24);
    private final K31 bl = K31.a(24);
    private static final IntPredicate bm;
    private final K31 bn = new K31(K9.ae, 40, bm);
    private final K31 bo = new K31(K9.af, 40, bm);
    private final K31 bp = new K31(K9.ag, 40, bm);
    private final K31 bq = new K31(K9.au, 40, c -> c >= 32 && c != 127);
    private final K31 br = new K31(K9.at, 12, c -> c >= 48 && c <= 57 || c == 46 || c == 107 || c == 109 || c == 98 || c == 116 || c == 75 || c == 77 || c == 66 || c == 84);
    private final K31 bs = new K31(K9.C, 12, c -> c >= 48 && c <= 57 || c == 46 || c == 107 || c == 109 || c == 98 || c == 116 || c == 75 || c == 77 || c == 66 || c == 84);
    private final K31 bt = new K31("", 16, c -> c >= 97 && c <= 122 || c >= 65 && c <= 90 || c >= 48 && c <= 57 || c == 95);
    private final K31 prizeField = new K31(K9.bh, 40, c -> c >= 32 && c != 127);
    private final K31 txtField = new K31("", 64, c -> c >= 32 && c != 127);
    private int txtSel = 0;
    private final K31 pkq = new K31("", 24, c -> c >= 97 && c <= 122 || c >= 65 && c <= 90 || c >= 48 && c <= 57 || c == 95 || c == 32);
    private boolean pk = false;   // prize item picker open
    private boolean bu;
    private K4.C64 bv;
    private boolean bw;
    private float bx;
    private float by;
    private int bz;
    private int bA;
    private float bB = 1.0f;
    private int bC;
    private C83 bD;
    private GuiGraphicsExtractor bE;
    private int bF = -1;
    private int bG = 0;
    private final K31 bH = new K31(K37.n(), 40, c -> c >= 97 && c <= 122 || c >= 65 && c <= 90 || c >= 48 && c <= 57 || c == 45);
    private boolean bI;
    private volatile boolean bJ;
    private volatile String bK = "";
    private volatile boolean bL;
    private static final String[] bM;
    private static final int[] bN;
    private static final String[] bO;
    private static final int[] bP;
    private float[] bQ;
    private boolean[] bR;

    static int a(int p, int k) {
        if (p >= 0 && p < I.length) {
            return I[p][k];
        }
        int c = p - I.length;
        if (c >= 0 && c < K9.c.length) {
            return K9.c[c][k];
        }
        return I[2][k];
    }

    public K20() {
        super((Component)Component.literal((String)"Lethal Client"));
        this.ax.b = K9.bb;
        this.aA.b = K9.be;
        this.aB.b = K9.bf;
    }

    private static C82 b() {
        for (C82 p : C82.values()) {
            if (!p.name().equals(K9.ba)) continue;
            return p == C82.CROSSHAIR ? C82.STATS : p;
        }
        return C82.AUCTION;
    }

    private void c() {
        K9.ba = this.O.name();
        K9.bb = this.ax.b;
        K9.bc = this.ay.b.isEmpty() ? "1" : this.ay.b;
        K9.bd = this.az.b.isEmpty() ? "60" : this.az.b;
        K9.be = this.aA.b;
        K9.bf = this.aB.b;
        this.d();
        K9.b();
    }

    private void d() {
        K9.ae = this.bn.b.trim();
        K9.af = this.bo.b.trim();
        K9.ag = this.bp.b.trim();
        K9.au = this.bq.b.trim();
        String amt = this.br.b.trim();
        K9.at = amt.isEmpty() ? "1" : amt;
    }

    public void removed() {
        this.c();
        super.removed();
    }

    public boolean isPauseScreen() {
        return false;
    }

    private void e() {
        this.V = Math.min((float)this.width * 0.564f / 1036.0f, (float)this.height * 0.94f / 518.0f);
        this.W = ((float)this.width - 1036.0f * this.V) / 2.0f;
        this.X = ((float)this.height - 518.0f * this.V) / 2.0f;
    }

    private float a(double mx) {
        return (float)((mx - (double)this.W) / (double)this.V);
    }

    private float b(double my) {
        return (float)((my - (double)this.X) / (double)this.V);
    }

    private void f() {
        this.ak = K32.a();
        this.an = K32.b();
        this.al = K32.c();
        this.am = K32.d();
        this.ao = K9.d ? 0.72f : 1.0f;
    }

    private int a(int color) {
        return K18.a(color, this.ao);
    }

    private int a(int base, float amount) {
        return K18.a(base, this.ak, amount);
    }

    private void a(int x, int y, int w, int h, Runnable action) {
        if (this.U) {
            int top = Math.max(y, 54);
            int bottom = Math.min(y + h, 508);
            if (bottom <= top) {
                return;
            }
            this.S.add(new C81(x, top, w, bottom - top, action));
        } else {
            this.S.add(new C81(x, y, w, h, action));
        }
    }

    public void extractBackground(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        if (this.minecraft.level != null && !K9.e) {
            this.extractMenuBackground(g);
        } else {
            super.extractBackground(g, mouseX, mouseY, partialTick);
        }
    }

    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float partialTick) {
        this.e();
        this.aX = mouseX;
        this.aY = mouseY;
        this.aU = this.a((double)mouseX);
        this.aV = this.b((double)mouseY);
        this.f();
        this.S.clear();
        int pi = this.O.ordinal();
        this.Q[pi] = this.Q[pi] + (this.P[pi] - this.Q[pi]) * 0.35f;
        if (Math.abs(this.P[pi] - this.Q[pi]) < 0.3f) {
            this.Q[pi] = this.P[pi];
        }
        Matrix3x2fStack p = g.pose();
        p.pushMatrix();
        p.translate(this.W, this.X);
        p.scale(this.V);
        K18.a(g, E, 0, 0, 1036, 518, 2072, 1036, this.a(-1));
        this.a(g, this.a((double)mouseX), this.b((double)mouseY));
        if (K9.f) {
            K18.a(g, G, 232, 7, 795, 502, 1590, 1004, this.a(this.an));
        } else {
            K18.a(g, 232, 7, 795, 502, 14, this.a(-15856108));
            K18.a(g, 241, 48, 776, 1, this.ak);
        }
        this.a(g);
        float k = Math.min(1.0f, (float)(System.currentTimeMillis() - this.Y) / 320.0f);
        float ease = 1.0f - (float)Math.pow(1.0f - k, 3.0);
        int revealBottom = 54 + Math.round(454.0f * ease);
        g.enableScissor(232, 54, 1027, Math.max(55, revealBottom));
        K18.h = 0.35f + 0.65f * ease;
        this.U = true;
        int top = Math.round(-this.Q[pi] - (1.0f - ease) * 12.0f);
        int contentBottom = switch (this.O.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> this.a(g, top);
            case 13 -> this.c(g, top);
            case 12 -> this.u(g, top);
            case 1 -> this.d(g, top);
            case 3 -> this.t(g, top);
            case 4 -> this.e(g, top);
            case 5 -> this.o(g, top);
            case 8 -> this.r(g, top);
            case 9 -> this.q(g, top);
            case 10 -> this.h(g, top);
            case 2 -> this.i(g, top);
            case 11 -> this.s(g, top);
            case 6 -> this.j(g, top);
            case 7 -> this.k(g, top);
            case 14 -> this.liveStreams(g, top);
            case 15 -> this.textTab(g, top);
        };
        this.U = false;
        K18.h = 1.0f;
        g.disableScissor();
        float contentHeight = contentBottom - top;
        this.R[pi] = Math.max(0.0f, contentHeight - 454.0f + 6.0f);
        this.b(g, contentHeight, this.Q[pi]);
        // Creator Apply / Support button at the right end of the "Hello," greeting bar,
        // drawn BEFORE xmas so the festive lights drape over it.
        int wbW = 176, wbH = 24, wbX = 1008 - wbW, wbY = 17;
        boolean wbHov = this.aU >= wbX && this.aU <= wbX + wbW && this.aV >= wbY && this.aV <= wbY + wbH;
        this.a(g, wbX, wbY, wbW, wbH, "Creator Apply/Support",
            this.a(wbHov ? -14538173 : -15592942), this.a(this.ak), this.a(-1),
            () -> this.openUrl("https://lethalclient.com/tickets"));
        this.xmas(g);
        if (this.O == C82.MUSIC) {
            this.nowPlayingCard(g);
        }
        if (this.bmEdit) {
            this.drawBookmarkEditor(g);
        }
        p.popMatrix();
    }

    // Spotify-style "now playing" card, docked to the left of the window while
    // the Music tab is open (like the reference design).
    private static String mmss(long ms) {
        if (ms < 0L) ms = 0L;
        long s = ms / 1000L;
        return s / 60L + ":" + String.format("%02d", s % 60L);
    }

    private void nowPlayingCard(GuiGraphicsExtractor g) {
        int x0 = -238;
        int y0 = 7;
        int w = 222;
        int h = 496;
        int panel = -15592942;
        int dim = -7568235;
        int green = -12200829;
        com.lethalauction.m.K47.C97 t = com.lethalauction.m.K47.c();
        boolean has = t != null && t.a();
        // intro animation: the card fades in and its rows load top-to-bottom
        // each time the Music tab is opened (this.Y = last tab switch).
        float prevH = K18.h;
        long el = System.currentTimeMillis() - this.Y;
        float base = Math.min(1.0f, (float)el / 170.0f);
        // card background
        K18.h = base;
        K18.a(g, x0 - 2, y0 - 2, w + 4, h + 4, 16, K18.a(this.ak, 0.16f));
        K18.a(g, x0, y0, w, h, 14, panel, K18.a(this.ak, 0.35f));
        // header: source dot + labels (dot uses the selected theme accent)
        K18.h = this.revA(el, base, (float)(y0 + 18), y0);
        K18.a(g, (float)(x0 + 24), (float)(y0 + 24), 8.0f, this.ak);
        K18.a(g, has ? t.c().label : "Spotify", (float)(x0 + 40), (float)(y0 + 18), 11.5f, -789515, K18.c);
        K18.a(g, has && t.f() ? "Now playing" : "Paused", (float)(x0 + 40), (float)(y0 + 33), 8.5f, dim, K18.a);
        // album art
        int ax = x0 + 18;
        int ay = y0 + 50;
        int as = w - 36;
        K18.h = this.revA(el, base, (float)ay, y0);
        K18.a(g, ax, ay, as, as, 12, -16447732);
        Identifier art = com.lethalauction.m.K47.n();
        if (has && art != null) {
            K18.a(g, art, ax, ay, as, as, Math.max(1, com.lethalauction.m.K47.o()), Math.max(1, com.lethalauction.m.K47.p()));
        } else {
            K18.a(g, 60156, (float)ax + (float)as / 2.0f, (float)ay + (float)as / 2.0f, 46.0f, -868993537);
        }
        // title + artist
        int iy = ay + as + 20;
        K18.h = this.revA(el, base, (float)iy, y0);
        K18.a(g, K20.a(has ? t.d() : "Nothing playing", (float)(w - 36), 15.0f, K18.c), (float)(x0 + 18), (float)iy, 15.0f, -789515, K18.c);
        K18.a(g, K20.a(has ? (t.e().isEmpty() ? "Unknown artist" : t.e()) : "Open Spotify to see it here", (float)(w - 36), 11.0f, K18.b), (float)(x0 + 18), (float)(iy + 18), 11.0f, dim, K18.b);
        // progress bar
        long pos = has ? K47.pos() : 0L;
        long dur = has ? t.h() : 0L;
        float frac = dur > 0L ? Math.max(0.0f, Math.min(1.0f, (float)pos / (float)dur)) : 0.0f;
        int by = iy + 40;
        K18.h = this.revA(el, base, (float)by, y0);
        K18.a(g, x0 + 18, by, w - 36, 4, 2, -14013910);
        if (frac > 0.0f) {
            K18.a(g, x0 + 18, by, Math.round((float)(w - 36) * frac), 4, 2, this.ak);
        }
        K18.a(g, K20.mmss(pos), (float)(x0 + 18), (float)(by + 14), 8.5f, dim, K18.b);
        K18.c(g, K20.mmss(dur), (float)(x0 + w - 18), (float)(by + 14), 8.5f, dim, K18.b);
        // controls: prev / play-pause / next (clickable)
        int cy = by + 42;
        float cxm = (float)(x0 + w / 2);
        K18.h = this.revA(el, base, (float)(cy - 12), y0);
        K20.playTri(g, cxm - 46.0f, (float)cy, 8.0f, -789515, false);
        K18.a(g, cxm, (float)cy, 17.0f, -789515);
        if (has && t.f()) {
            K18.a(g, Math.round(cxm - 4.0f), cy - 6, 3, 12, -16777216);
            K18.a(g, Math.round(cxm + 1.0f), cy - 6, 3, 12, -16777216);
        } else {
            K20.playTri(g, cxm + 1.0f, (float)cy, 9.0f, -16777216, true);
        }
        K20.playTri(g, cxm + 46.0f, (float)cy, 8.0f, -789515, true);
        this.a(Math.round(cxm - 56.0f), cy - 11, 22, 22, () -> com.lethalauction.m.K48.control("prev"));
        this.a(Math.round(cxm - 17.0f), cy - 17, 34, 34, () -> com.lethalauction.m.K48.control("play"));
        this.a(Math.round(cxm + 34.0f), cy - 11, 22, 22, () -> com.lethalauction.m.K48.control("next"));
        K18.h = prevH;
    }

    // Per-row reveal alpha for the music card's intro: a front sweeps down from
    // the card top, so rows fade in one after another; multiplied by the card's
    // overall fade (base).
    private float revA(long el, float base, float y, int top) {
        float front = (float)top + 4.0f + (float)Math.max(0L, el - 60L) * 0.85f;
        float a = (front - y) / 26.0f;
        a = a < 0.0f ? 0.0f : (a > 1.0f ? 1.0f : a);
        return base * a;
    }

    // A small filled triangle pointing right (forward) or left (back).
    private static void playTri(GuiGraphicsExtractor g, float cx, float cy, float s, int col, boolean right) {
        int n = Math.round(s);
        for (int i = 0; i < n; ++i) {
            int hh = Math.max(1, (right ? (n - i) : (i + 1)) * 2);
            K18.a(g, Math.round(cx - s / 2.0f + (float)i), Math.round(cy - (float)hh / 2.0f), 1, hh, col);
        }
    }

    // Festive overlay: a garland of jingle bells + twinkling lights across the
    // top, Christmas lights down the sides and bottom, snow caps on the panels,
    // Santa in his sleigh by the logo, and gentle falling snow.
    private void xmas(GuiGraphicsExtractor g) {
        long ms = System.currentTimeMillis();
        int[] bulbs = new int[]{0xFFFF5555, 0xFFFFE24A, 0xFF58E058, 0xFF5AA0FF, 0xFFFF7ACF, 0xFFFFA030};
        int wire = 0xFF155C22;
        int gold = 0xFFFFD24A;
        int white = 0xFFFFFFFF;
        // garland wire with a gentle sag across the whole top
        for (int x = 12; x <= 1024; x += 3) {
            int yw = 7 + (int)Math.round(5.0 * Math.sin((double)x * 0.045));
            K18.a(g, x, yw, 3, 3, wire);
        }
        // alternating jingle bells and twinkling bulbs hanging from the wire
        int idx = 0;
        for (int x = 28; x <= 1012; x += 48) {
            int yw = 7 + (int)Math.round(5.0 * Math.sin((double)x * 0.045));
            if (idx % 2 == 0) {
                K18.a(g, x, yw + 1, 2, 5, gold);
                K18.a(g, (float)x + 1.0f, (float)(yw + 10), 5.5f, gold);
                K18.a(g, x - 1, yw + 5, 5, 3, 0xFFFFE89A);
                K18.a(g, (float)x + 1.0f, (float)(yw + 15), 1.6f, 0xFF8A6A12);
            } else {
                int c = bulbs[(int)((ms / 300L + (long)idx) % (long)bulbs.length)];
                K18.a(g, x, yw + 1, 2, 4, wire);
                K18.a(g, (float)x + 1.0f, (float)(yw + 9), 4.5f, c);
            }
            ++idx;
        }
        // Christmas lights along the bottom
        int li = 0;
        for (int x = 40; x <= 1000; x += 46) {
            K18.a(g, (float)x, 512.0f, 3.5f, bulbs[(int)((ms / 350L + (long)li) % (long)bulbs.length)]);
            ++li;
        }
        // Santa in his sleigh, next to the LETHAL logo (scaled down so it doesn't crowd the brand)
        Matrix3x2fStack sp = g.pose();
        sp.pushMatrix();
        sp.translate(158.0f, 40.0f);
        sp.scale(0.62f);
        this.xmasSanta(g, 0, 0);
        sp.popMatrix();
        // gentle falling snow over the whole GUI
        for (int i = 0; i < 44; ++i) {
            float sx = (float)((i * 61) % 1030) + 4.0f + (float)Math.sin(ms / 600.0 + (double)i) * 3.0f;
            float speed = 16.0f + (float)(i % 5) * 7.0f;
            float sy = (float)(((double)ms / 1000.0 * (double)speed + (double)(i * 37)) % 520.0);
            float r = i % 3 == 0 ? 1.8f : 1.2f;
            K18.a(g, sx, sy, r, 0x55FFFFFF);
        }
    }

    // Tiny Santa + sleigh pixel drawing with a little snow under the runners.
    private void xmasSanta(GuiGraphicsExtractor g, int x, int y) {
        int red = 0xFFD23A3A;
        int white = 0xFFFFFFFF;
        int skin = 0xFFF0C9A0;
        int gold = 0xFFFFD24A;
        int green = 0xFF2FA84C;
        // snow under the sleigh
        K18.a(g, x - 2, y + 26, 44, 4, 2, white);
        // sleigh body + front curl
        K18.a(g, x, y + 14, 34, 11, 4, red);
        K18.a(g, x + 29, y + 5, 10, 20, 6, red);
        K18.a(g, x + 2, y + 24, 36, 2, gold);
        // gifts in the back
        K18.a(g, x + 1, y + 7, 9, 9, 3, green, 0);
        K18.a(g, x + 11, y + 9, 6, 7, 2, gold);
        // Santa: coat, belt, face, hat
        K18.a(g, x + 17, y + 4, 12, 12, 4, red);
        K18.a(g, x + 17, y + 13, 12, 3, white);
        K18.a(g, (float)(x + 23), (float)(y + 2), 4.5f, skin);
        K18.a(g, x + 19, y - 3, 10, 5, 3, red);
        K18.a(g, x + 18, y + 1, 12, 2, white);
        K18.a(g, (float)(x + 29), (float)(y - 3), 2.0f, white);
        K18.a(g, x + 19, y + 6, 9, 3, white);
    }

    private void a(GuiGraphicsExtractor g, float mx, float my) {
        if (K9.f) {
            K18.a(g, F, 8, 7, 215, 500, 430, 1000, this.a(this.an));
        } else {
            K18.a(g, 8, 7, 215, 500, 14, this.a(-15593192), -14278100);
        }
        K18.a(g, 24, 25, 40, 40, 12, K18.a(this.ak, 0.22f));
        K18.a(g, 26, 27, 36, 36, 10, this.al);
        K18.a(g, 26, 27, 36, 27, 10, K18.a(this.ak, this.al, 0.25f));
        K18.a(g, 26, 27, 36, 18, 10, this.ak);
        K18.a(g, 61328, 44.0f, 45.0f, 20.0f, -1);
        K18.a(g, "LETHAL", 74.0f, 45.0f, 12.0f, -1186062, K18.d);
        K18.a(g, 26, 83, 178, 1, 0x66FFFFFF & this.a(-14013904, 0.3f));
        // ---- bookmark preset chips (filter the module list) ----
        int accc = this.ak;
        boolean feat = K9.bookmarksShown;
        java.util.List<BmPreset> presets = this.bmModel != null ? this.bmModel : bmLoad();
        if (this.bmSel > presets.size()) this.bmSel = 0;
        int ty, step, half, iconSz, barH, barY;
        float labelSz;
        if (feat) {
            K18.a(g, "BOOKMARKS", 26.0f, 100.0f, 10.0f, -7568235, K18.a);
            float bxr = 26.0f;
            int chips = 1 + presets.size();
            String hoverName = null;
            float hoverX = 0.0f;
            for (int ci = 0; ci < chips; ++ci) {
                boolean on = this.bmSel == ci;
                boolean hv = mx >= bxr && mx < bxr + 27.0f && my >= 108.0f && my < 130.0f;
                K18.a(g, Math.round(bxr), 108, 27, 22, 6,
                    on ? K18.a(this.a(-14013902, 0.22f), 0.6f) : (hv ? 1077289536 : 0x0CFFFFFF),
                    on ? accc : 0x14FFFFFF);
                int icol = on ? K18.a(accc, -1, 0.08f) : -5924947;
                if (ci == 0) {
                    K18.b(g, "All", bxr + 13.5f, 119.0f, 10.0f, icol, K18.c);
                } else {
                    K18.b(g, K22.a(presets.get(ci - 1).icon), bxr + 13.5f, 119.0f, 15.0f, icol, K22.a);
                }
                if (hv) {
                    boolean show = ci == 0 || presets.get(ci - 1).showName;
                    if (show) { hoverName = ci == 0 ? "All" : presets.get(ci - 1).name; hoverX = bxr + 13.5f; }
                }
                final int fci = ci;
                this.a(Math.round(bxr), 108, 27, 22, () -> { this.bmSel = fci; LethalAuctionClient.playClick(); });
                bxr += 29.0f;
            }
            if (hoverName != null) {
                float tw = K18.a(hoverName, 9.5f, K18.c) + 12.0f;
                float tx = Math.max(26.0f, Math.min(hoverX - tw / 2.0f, 204.0f - tw));
                K18.a(g, Math.round(tx), 131, Math.round(tw), 15, 4, 0xE6121820, K18.a(accc, 0.5f));
                K18.b(g, hoverName, tx + tw / 2.0f, 138.5f, 9.5f, -789515, K18.c);
            }
            K18.a(g, 26, 136, 178, 1, 0x66FFFFFF & this.a(-14013904, 0.3f));
            K18.a(g, "MODULES", 26.0f, 150.0f, 12.5f, -7568235, K18.a);
            ty = 166; step = 20; half = 10; iconSz = 18; labelSz = 12.0f; barH = 12; barY = 6;
        } else {
            K18.a(g, "MODULES", 26.0f, 105.0f, 12.5f, -7568235, K18.a);
            ty = 128; step = 22; half = 11; iconSz = 20; labelSz = 12.5f; barH = 13; barY = 6;
        }
        for (C82 pg : C82.values()) {
            if (pg == C82.CROSSHAIR || pg == C82.MUSIC || pg == C82.ROOM) continue;
            if (!this.bmTabShown(pg, presets)) continue;
            boolean active = pg == this.O;
            boolean hover = mx >= 24.0f && mx < 212.0f && my >= (float)(ty - half) && my < (float)(ty + half);
            if (active) {
                K18.a(g, 24, ty - half, 188, half * 2, 7, K18.a(this.a(-14013902, 0.22f), 0.6f));
                K18.a(g, 20, ty - barY, 3, barH, 1, this.ak);
            } else if (hover) {
                K18.a(g, 24, ty - half, 188, half * 2, 7, 1077289536);
            }
            int activeColor = K18.a(this.ak, -1, 0.08f);
            K18.b(g, K22.a(pg.icon), 47.0f, (float)ty, (float)iconSz, active ? activeColor : -5924947, pg.iconFont);
            K18.a(g, pg.label, 75.0f, (float)ty, labelSz, active ? activeColor : -4477500, active ? K18.c : K18.b);
            this.a(24, ty - half, 188, half * 2, () -> {
                if (this.O != pg) {
                    this.Y = System.currentTimeMillis();
                }
                this.O = pg;
                N = pg;
                K9.ba = pg.name();
            });
            ty += step;
        }
        K18.a(g, 26, 439, 178, 1, 0x66FFFFFF & this.a(-14013904, 0.3f));
        K18.a(g, 20, 449, 192, 50, 10, this.a(-15789287), -14411222);
        PlayerFaceExtractor.extractRenderState((GuiGraphicsExtractor)g, (PlayerSkin)this.h(), (int)31, (int)459, (int)28);
        K18.a(g, K20.a(K20.g(), 100.0f, 13.0f, K18.c), 75.0f, 465.0f, 13.0f, -789515, K18.c);
        K18.a(g, K14.a(K37.h()), 75.0f, 483.0f, 11.5f, -7371369, K18.a);
        K18.a(g, 191.0f, 473.0f, 7.0f, 860081279);
        K18.a(g, 191.0f, 473.0f, 4.5f, 2000931967);
        K18.a(g, 191.0f, 473.0f, 3.5f, -12333953);
    }

    private void bmOpenEditor(boolean open) {
        if (open) {
            this.bmModel = bmLoad();
            this.bmEditIdx = -1;
            this.bmNameBound = -2;
            this.bmEdit = true;
        } else {
            if (this.bmModel != null) bmSave(this.bmModel);
            this.bmModel = null;
            this.aM = null;
            this.bmEdit = false;
        }
        LethalAuctionClient.playClick();
    }

    private void drawBookmarkEditor(GuiGraphicsExtractor g) {
        int acc = this.ak;
        float mx = this.aU, my = this.aV;
        if (this.bmModel == null) this.bmModel = bmLoad();
        java.util.List<BmPreset> model = this.bmModel;
        // dim everything and take over every click (modal)
        this.S.clear();
        this.U = false;
        K18.a(g, 0, 0, 1036, 518, 0xB6000000);
        int x = 400, y = 88, w = 460, h = 392;
        K18.a(g, x - 2, y - 2, w + 4, h + 4, 18, K18.a(acc, 0.14f));
        K18.a(g, x, y, w, h, 16, 0xF4121820, K18.a(acc, 0.4f));
        K18.a(g, "EDIT BOOKMARKS", (float)(x + 24), (float)(y + 26), 15.0f, -789515, K18.d);
        // close X
        boolean cxh = mx >= (float)(x + w - 34) && mx < (float)(x + w - 14) && my >= (float)(y + 14) && my < (float)(y + 34);
        K18.a(g, x + w - 34, y + 14, 20, 20, 6, cxh ? 0x33FF5555 : 0x18FFFFFF);
        K18.b(g, K22.a(60245), (float)(x + w - 24), (float)(y + 28), 12.0f, cxh ? -1 : -5924947, K22.a);
        this.a(x + w - 34, y + 14, 20, 20, () -> this.bmOpenEditor(false));
        // master enable toggle
        K18.a(g, "Show bookmarks bar", (float)(x + 24), (float)(y + 52), 11.5f, -789515, K18.c);
        this.a(g, x + w - 58, y + 52, K9.bookmarksShown, () -> { K9.bookmarksShown = !K9.bookmarksShown; K9.b(); LethalAuctionClient.playClick(); });
        K18.a(g, x + 20, y + 70, w - 40, 1, 0x22FFFFFF);
        // preset selector row: All + customs + add
        float cx = x + 24;
        int cy = y + 84;
        boolean allSel = this.bmEditIdx < 0;
        K18.a(g, Math.round(cx), cy, 44, 26, 7, allSel ? K18.a(acc, 0.22f) : 0x10FFFFFF, allSel ? acc : 0x18FFFFFF);
        K18.b(g, "All", cx + 22.0f, (float)(cy + 13), 10.5f, allSel ? -1 : -6710887, K18.c);
        this.a(Math.round(cx), cy, 44, 26, () -> { this.bmEditIdx = -1; this.bmNameBound = -2; this.aM = null; });
        cx += 50.0f;
        for (int i = 0; i < model.size(); ++i) {
            boolean sel = this.bmEditIdx == i;
            K18.a(g, Math.round(cx), cy, 36, 26, 7, sel ? K18.a(acc, 0.22f) : 0x10FFFFFF, sel ? acc : 0x18FFFFFF);
            K18.b(g, K22.a(model.get(i).icon), cx + 18.0f, (float)(cy + 13), 14.0f, sel ? -1 : -6710887, K22.a);
            final int fi = i;
            this.a(Math.round(cx), cy, 36, 26, () -> { this.bmEditIdx = fi; this.bmNameBound = -2; this.aM = null; });
            cx += 42.0f;
        }
        if (model.size() < BM_MAX) {
            boolean ah = mx >= cx && mx < cx + 30.0f && my >= (float)cy && my < (float)(cy + 26);
            K18.a(g, Math.round(cx), cy, 30, 26, 7, ah ? K18.a(acc, 0.3f) : 0x10FFFFFF, 0x22FFFFFF);
            K18.b(g, "+", cx + 15.0f, (float)(cy + 13), 15.0f, -789515, K18.c);
            this.a(Math.round(cx), cy, 30, 26, () -> {
                BmPreset np = new BmPreset("New", BM_ICONS[this.bmModel.size() % BM_ICONS.length], true);
                this.bmModel.add(np);
                this.bmEditIdx = this.bmModel.size() - 1;
                this.bmNameBound = -2;
                bmSave(this.bmModel);
                LethalAuctionClient.playClick();
            });
        }
        if (this.bmEditIdx < 0 || this.bmEditIdx >= model.size()) {
            K18.b(g, "Select a preset to edit, or tap + to add one (max " + (BM_MAX + 1) + ").", (float)(x + w / 2), (float)(y + 210), 11.0f, -8355712, K18.a);
        } else {
            BmPreset pe = model.get(this.bmEditIdx);
            if (this.bmNameBound != this.bmEditIdx) { this.bmNameField.b = pe.name; this.bmNameField.c = false; this.bmNameBound = this.bmEditIdx; }
            pe.name = this.bmNameField.b;
            // name field + name-on-hover toggle
            K18.a(g, "NAME", (float)(x + 24), (float)(y + 126), 8.5f, -8355712, K18.c);
            this.a(g, this.bmNameField, x + 24, y + 136, 184, 26, "Bookmark name");
            K18.a(g, "Name on hover", (float)(x + 224), (float)(y + 150), 10.5f, -789515, K18.a);
            this.a(g, x + w - 58, y + 150, pe.showName, () -> { pe.showName = !pe.showName; bmSave(this.bmModel); LethalAuctionClient.playClick(); });
            // icon picker (2 rows of 10)
            K18.a(g, "ICON", (float)(x + 24), (float)(y + 180), 8.5f, -8355712, K18.c);
            for (int k = 0; k < BM_ICONS.length; ++k) {
                float gx = x + 24 + (k % 10) * 22;
                int gy = y + 190 + (k / 10) * 22;
                boolean cur = pe.icon == BM_ICONS[k];
                boolean gh = mx >= gx && mx < gx + 20.0f && my >= (float)gy && my < (float)(gy + 20);
                K18.a(g, Math.round(gx), gy, 20, 20, 5, cur ? K18.a(acc, 0.25f) : (gh ? 0x18FFFFFF : 0x0CFFFFFF), cur ? acc : 0x14FFFFFF);
                K18.b(g, K22.a(BM_ICONS[k]), gx + 10.0f, (float)(gy + 10), 12.0f, cur ? -1 : -6710887, K22.a);
                final int fk = k;
                this.a(Math.round(gx), gy, 20, 20, () -> { pe.icon = BM_ICONS[fk]; bmSave(this.bmModel); LethalAuctionClient.playClick(); });
            }
            // tabs in this preset (3 columns)
            K18.a(g, "TABS IN THIS PRESET", (float)(x + 24), (float)(y + 244), 8.5f, -8355712, K18.c);
            java.util.List<C82> vis = bmVisibleTabs();
            int tcol = 0, trow = 0;
            for (C82 tb : vis) {
                float gx = x + 24 + tcol * 138;
                int gy = y + 254 + trow * 22;
                boolean inc = pe.tabs.contains(tb.name());
                boolean gh = mx >= gx && mx < gx + 132.0f && my >= (float)gy && my < (float)(gy + 20);
                K18.a(g, Math.round(gx), gy, 132, 20, 6, inc ? K18.a(acc, 0.18f) : (gh ? 0x16FFFFFF : 0x0AFFFFFF), inc ? acc : 0x14FFFFFF);
                K18.b(g, K22.a(tb.icon), gx + 13.0f, (float)(gy + 10), 11.0f, inc ? -1 : -7368817, tb.iconFont);
                K18.a(g, tb.label, (float)(gx + 25), (float)(gy + 10), 9.5f, inc ? -789515 : -7368817, K18.a);
                final C82 ftb = tb;
                this.a(Math.round(gx), gy, 132, 20, () -> {
                    if (pe.tabs.contains(ftb.name())) pe.tabs.remove(ftb.name());
                    else pe.tabs.add(ftb.name());
                    bmSave(this.bmModel);
                    LethalAuctionClient.playClick();
                });
                if (++tcol >= 3) { tcol = 0; ++trow; }
            }
            // delete this preset
            boolean dh = mx >= (float)(x + w - 94) && mx < (float)(x + w - 24) && my >= (float)(y + h - 34) && my < (float)(y + h - 10);
            K18.a(g, x + w - 94, y + h - 34, 70, 24, 7, dh ? 0x44FF4444 : 0x18FF5555, 0x55FF5555);
            K18.b(g, "Delete", (float)(x + w - 59), (float)(y + h - 21), 10.5f, dh ? -1 : 0xFFFF8888, K18.c);
            this.a(x + w - 94, y + h - 34, 70, 24, () -> {
                if (this.bmEditIdx >= 0 && this.bmEditIdx < this.bmModel.size()) {
                    this.bmModel.remove(this.bmEditIdx);
                    this.bmEditIdx = -1;
                    this.bmNameBound = -2;
                    if (this.bmSel > this.bmModel.size()) this.bmSel = 0;
                    bmSave(this.bmModel);
                    this.aM = null;
                }
                LethalAuctionClient.playClick();
            });
        }
        // clicking empty panel space does nothing; clicking outside closes
        this.a(x, y, w, h, () -> {});
        this.a(0, 0, 1036, 518, () -> this.bmOpenEditor(false));
    }

    // ----- bookmarks: filter presets (a fixed "All" chip plus up to 4 custom) -----
    static final int[] BM_ICONS = {60206, 60690, 61488, 60261, 60264, 60058, 60402, 60427, 60751, 61430, 63191, 61929, 60161, 60208, 60170, 60194, 60081, 60237, 60302, 61944};
    static final int BM_MAX = 4; // custom presets; with the built-in "All" that is 5 chips total

    static final class BmPreset {
        String name;
        int icon;
        boolean showName;
        final java.util.List<String> tabs = new java.util.ArrayList<String>();
        BmPreset(String name, int icon, boolean showName) { this.name = name; this.icon = icon; this.showName = showName; }
    }

    private static java.util.List<BmPreset> bmLoad() {
        java.util.ArrayList<BmPreset> out = new java.util.ArrayList<BmPreset>();
        for (String chunk : K9.bookmarkPresets.split(";")) {
            if (chunk.trim().isEmpty()) continue;
            String[] f = chunk.split("\\|", -1);
            String name = f.length > 0 && !f[0].trim().isEmpty() ? f[0] : "Bookmark";
            int icon = 60206;
            try { if (f.length > 1) icon = Integer.parseInt(f[1].trim()); } catch (Exception e) {}
            boolean sn = f.length <= 2 || !"0".equals(f[2].trim());
            BmPreset p = new BmPreset(name, icon, sn);
            if (f.length > 3) {
                for (String tn : f[3].split(",")) {
                    String t = tn.trim();
                    if (!t.isEmpty()) p.tabs.add(t);
                }
            }
            out.add(p);
            if (out.size() >= BM_MAX) break;
        }
        return out;
    }

    private static void bmSave(java.util.List<BmPreset> list) {
        StringBuilder sb = new StringBuilder();
        for (BmPreset p : list) {
            if (sb.length() > 0) sb.append(';');
            String nm = p.name.replace(';', ' ').replace('|', ' ').trim();
            if (nm.isEmpty()) nm = "Bookmark";
            sb.append(nm).append('|').append(p.icon).append('|').append(p.showName ? '1' : '0').append('|');
            StringBuilder tb = new StringBuilder();
            for (String t : p.tabs) { if (tb.length() > 0) tb.append(','); tb.append(t); }
            sb.append(tb);
        }
        K9.bookmarkPresets = sb.toString();
        K9.b();
    }

    private static java.util.List<C82> bmVisibleTabs() {
        java.util.ArrayList<C82> out = new java.util.ArrayList<C82>();
        for (C82 pg : C82.values()) {
            if (pg == C82.CROSSHAIR || pg == C82.MUSIC || pg == C82.ROOM) continue;
            out.add(pg);
        }
        return out;
    }

    // is `tab` shown under the currently selected bookmark chip? ("All" / feature off => everything)
    private boolean bmTabShown(C82 tab, java.util.List<BmPreset> presets) {
        if (!K9.bookmarksShown || this.bmSel <= 0) return true;
        int ci = this.bmSel - 1;
        if (ci >= presets.size()) return true;
        return presets.get(ci).tabs.contains(tab.name());
    }

    // ===================== Live Streams tab =====================
    private static final int[] LS_FRAME = {0xFF14212B, 0xFF231826, 0xFF112219};
    // default Steve head when a streamer has no profile picture
    private static final String STEVE_PFP = "https://mc-heads.net/avatar/MHF_Steve/64";

    // one display row = one creator, merging their Twitch + YouTube entries (for the All tab)
    private static final class Disp {
        String uuid, name;
        boolean live;
        int viewers;    // total viewers across the platforms they're live on
        int platsLive;  // bitmask of LIVE platforms (bit 0 = twitch, bit 1 = youtube)
        int platsAll;   // bitmask of registered platforms
        K76.Stream primary; // best stream for the preview/avatar/title/watch button

        static Disp single(K76.Stream s) {
            Disp d = new Disp();
            d.uuid = s.uuid;
            d.name = s.name;
            d.platsAll = 1 << s.platform;
            d.primary = s;
            if (s.live) {
                d.live = true;
                d.viewers = s.viewers;
                d.platsLive = 1 << s.platform;
            }
            return d;
        }

        void merge(K76.Stream s) {
            this.platsAll |= 1 << s.platform;
            if (s.live) {
                this.viewers += s.viewers;
                this.platsLive |= 1 << s.platform;
                if (!this.live || this.primary == null || !this.primary.live || s.viewers > this.primary.viewers) this.primary = s;
                this.live = true;
            } else if (this.primary == null) {
                this.primary = s;
            }
            if (this.name == null || this.name.isEmpty()) this.name = s.name;
        }

        // which platform icons to show next to the viewer count: the live ones, or all registered if offline
        int iconMask() { return this.platsLive != 0 ? this.platsLive : this.platsAll; }
    }

    // draw the platform icons in `mask` right-aligned ending at `rightX`, return the x of the leftmost icon
    private float lsPlatIcons(GuiGraphicsExtractor g, int mask, float rightX, float cy, float size, boolean dim) {
        float x = rightX;
        if ((mask & 2) != 0) { K18.b(g, K22.a(60560), x, cy, size, dim ? 0x55FFFFFF : 0xFFFF3B30, K22.a); x -= size + 3.0f; }
        if ((mask & 1) != 0) { K18.b(g, K22.a(60677), x, cy, size, dim ? 0x55FFFFFF : 0xFF9146FF, K22.a); x -= size + 3.0f; }
        return x;
    }

    private int liveStreams(GuiGraphicsExtractor g, int t) {
        int acc = this.ak;
        int fg = -789515, muted = -5001030, faint = -8355712;
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        long now = System.currentTimeMillis();
        float pulse = 0.5f + 0.5f * (float)Math.sin((double)now / 350.0);
        float savedH = K18.h;

        // ---- data source: live from the worker ----
        K76.ensureFresh();
        java.util.List<K76.Stream> base = K76.streamsLive();

        // ---- header ----
        K18.b(g, K22.a(61929), 258.0f, (float)(t + 84), 19.0f, acc, K22.a);
        K18.a(g, "LIVE", 276.0f, (float)(t + 80), 19.0f, fg, K18.d);
        float lw = K18.a("LIVE ", 19.0f, K18.d);
        K18.a(g, "STREAMS", 276.0f + lw, (float)(t + 80), 19.0f, acc, K18.d);

        // ---- filter chips ----
        String[] fnames = {"All", "Twitch", "YouTube"};
        float fx = 258.0f;
        for (int i = 0; i < 3; ++i) {
            boolean on = this.lsFilter == i;
            float fw = K18.a(fnames[i], 11.0f, K18.c) + 22.0f;
            boolean hov = this.aU >= fx && this.aU < fx + fw && this.aV >= (float)(t + 104) && this.aV < (float)(t + 126);
            K18.a(g, Math.round(fx), t + 104, Math.round(fw), 22, 7,
                on ? K18.a(acc, 0.18f) : (hov ? 0x14FFFFFF : 0x0AFFFFFF), on ? acc : 0x14FFFFFF);
            K18.b(g, fnames[i], fx + fw / 2.0f, (float)(t + 115), 11.0f, on ? fg : -4477500, on ? K18.c : K18.b);
            final int fi = i;
            this.a(Math.round(fx), t + 104, Math.round(fw), 22, () -> { this.lsFilter = fi; this.lsPreviewAt = System.currentTimeMillis(); });
            fx += fw + 7.0f;
        }

        // ---- build display rows: platform tabs show that platform; All merges a creator's platforms ----
        java.util.ArrayList<Disp> rows = new java.util.ArrayList<Disp>();
        if (this.lsFilter == 1 || this.lsFilter == 2) {
            int want = this.lsFilter == 1 ? 0 : 1;
            for (K76.Stream s : base) if (s.platform == want) rows.add(Disp.single(s));
        } else {
            java.util.LinkedHashMap<String, Disp> map = new java.util.LinkedHashMap<String, Disp>();
            for (K76.Stream s : base) {
                String k = (s.uuid != null && !s.uuid.isEmpty()) ? s.uuid : ("h" + s.platform + ":" + s.handle);
                Disp d = map.get(k);
                if (d == null) map.put(k, Disp.single(s));
                else d.merge(s);
            }
            rows.addAll(map.values());
        }
        rows.sort((a, b) -> a.live != b.live ? (a.live ? -1 : 1) : (b.viewers - a.viewers));

        int liveN = 0;
        for (Disp d : rows) if (d.live) ++liveN;
        String lc = liveN + " live";
        float lcw = K18.a(lc, 11.0f, K18.a);
        K18.a(g, 1012.0f - lcw - 12.0f, (float)(t + 84), 3.4f, (((int)(pulse * 200.0f) + 55) << 24) | 0xF04747);
        K18.c(g, lc, 1012.0f, (float)(t + 84), 11.0f, muted, K18.a);

        // ---- empty / loading state ----
        if (rows.isEmpty()) {
            boolean loading = !K76.everTried();
            K18.a(g, 240, t + 132, 500, 268, 14, 0x12FFFFFF, cardBorder);
            K18.b(g, K22.a(loading ? 61929 : 60656), 490.0f, (float)(t + 248), 30.0f, 0x44FFFFFF, K22.a);
            K18.b(g, loading ? "Loading streams..." : "No one is live right now", 490.0f, (float)(t + 286), 13.0f, -5001030, K18.c);
            K18.b(g, "Creators show up here when they go live.", 490.0f, (float)(t + 306), 10.0f, -8355712, K18.a);
            return t + 450;
        }
        if (this.lsFeatured < 0 || this.lsFeatured >= rows.size()) this.lsFeatured = 0;
        int f = this.lsFeatured;
        Disp fd = rows.get(f);
        K76.Stream fs = fd.primary;
        boolean fLive = fd.live;

        // ---- featured preview panel (real thumbnail, else animated placeholder) ----
        int px = 240, py = t + 132, pw = 500, ph = 268;
        K75.Avatar thumb = null;
        if (fs.platform == 1 && fLive) { // YouTube live: highest-quality thumbnail available, full preview
            K80.Result yr = K80.get(fs.handle);
            String vid = yr != null ? yr.videoId : null;
            if (vid != null && !vid.isEmpty()) {
                String ytBase = "https://i.ytimg.com/vi/" + vid + "/";
                // Try crispest first; fall through to variants that always exist so it never gets stuck
                // on a blurry frame. The _live variants auto-update; the plain ones are the still thumbnail.
                String[] names = { "maxresdefault_live.jpg", "maxresdefault.jpg", "hq720_live.jpg", "hq720.jpg", "sddefault_live.jpg", "sddefault.jpg", "hqdefault_live.jpg", "hqdefault.jpg" };
                for (String nm : names) {
                    thumb = K75.getLive(ytBase + nm, 20000L);
                    if (thumb != null) break;
                }
            }
        } else if (fs.platform == 0 && fLive) { // Twitch live: auto-updating preview image
            String login = fs.handle.toLowerCase().replaceAll("[^a-z0-9_]", "");
            if (!login.isEmpty()) thumb = K75.getLive("https://static-cdn.jtvnw.net/previews-ttv/live_user_" + login + "-640x360.jpg", 60000L);
        }
        if (thumb == null && !fs.thumb.isEmpty()) thumb = K75.getLive(fs.thumb, 10000L);
        if (thumb != null) {
            // Cover-fit: scale the thumbnail to fill the whole preview without distortion,
            // centered, cropping the small overflow (clipped to the preview rect).
            int iw = thumb.w > 0 ? thumb.w : pw;
            int ih = thumb.h > 0 ? thumb.h : ph;
            float sc = Math.max((float)pw / (float)iw, (float)ph / (float)ih);
            int dw = Math.max(pw, Math.round((float)iw * sc));
            int dh = Math.max(ph, Math.round((float)ih * sc));
            int dx = px + (pw - dw) / 2;
            int dy = py + (ph - dh) / 2;
            g.enableScissor(px, py, px + pw, py + ph);
            K18.a(g, thumb.id, dx, dy, dw, dh, iw, ih, -1);
            g.disableScissor();
        } else {
            K18.a(g, px, py, pw, ph, 12, 0xFF151A24);
            if (now - this.lsPreviewAt > 4000L) {
                this.lsPrevFrame = this.lsCurFrame;
                this.lsCurFrame = (this.lsCurFrame + 1) % LS_FRAME.length;
                this.lsPreviewAt = now;
            }
            float fade = Math.min(1.0f, (float)(now - this.lsPreviewAt) / 600.0f);
            this.lsFrame(g, px, py, pw, ph, this.lsPrevFrame, 1.0f - fade, now);
            this.lsFrame(g, px, py, pw, ph, this.lsCurFrame, fade, now);
        }
        if (fLive) {
            K18.a(g, px + 12, py + 12, 54, 20, 6, 0xB0000000);
            K18.a(g, (float)(px + 24), (float)(py + 22), 3.2f, (((int)(pulse * 180.0f) + 75) << 24) | 0xF04747);
            K18.a(g, "LIVE", (float)(px + 32), (float)(py + 22), 10.0f, -1, K18.c);
        } else {
            K18.a(g, px + 12, py + 12, 62, 20, 6, 0xB0000000);
            K18.a(g, "OFFLINE", (float)(px + 19), (float)(py + 22), 9.0f, -6710887, K18.c);
        }
        int by = py + 12;
        if ((fd.platsLive & 3) == 3) {
            // Live on BOTH: two separate rounded pills side by side — YouTube (red), then Twitch (purple).
            int twW = this.platPillW("Twitch");
            int ytW = this.platPillW("YouTube");
            int twX = px + pw - 12 - twW;
            int ytX = twX - 6 - ytW;
            this.platPill(g, ytX, by, "YouTube", 60560, 0xFFFF3B30);
            this.platPill(g, twX, by, "Twitch", 60677, 0xFF9146FF);
        } else {
            boolean yt = fs.platform == 1;
            int w = this.platPillW(yt ? "YouTube" : "Twitch");
            this.platPill(g, px + pw - 12 - w, by, yt ? "YouTube" : "Twitch", yt ? 60560 : 60677, yt ? 0xFFFF3B30 : 0xFF9146FF);
        }
        for (int i = 0; i < 68; ++i) {
            int a = (int)(((float)i / 68.0f) * 185.0f);
            K18.a(g, px, py + ph - 68 + i, pw, 1, a << 24);
        }
        int infoX = px + 18;
        String favUrl = fs.avatar;
        if (favUrl.isEmpty()) {
            String av = fs.platform == 1 ? K80.avatar(fs.handle) : K81.avatar(fs.handle);
            if (av != null) favUrl = av;
        }
        K75.Avatar fp = K75.get(favUrl.isEmpty() ? STEVE_PFP : favUrl);
        if (fp != null) {
            K18.a(g, fp.id, px + 16, py + ph - 54, 36, 36, fp.w, fp.h, -1);
            infoX = px + 60;
        }
        float fNameW = (float)(px + pw - 14 - infoX);
        K18.a(g, lsFit(lsClean(fd.name), fNameW, 19.0f, K18.c), (float)infoX, (float)(py + ph - 37), 19.0f, -1, K18.c);
        // platform icon(s) — both when live on both — then the total viewer count + title
        int fmask = fd.iconMask();
        float ix = (float)(infoX + 8);
        if ((fmask & 1) != 0) { K18.b(g, K22.a(60677), ix, (float)(py + ph - 19), 12.0f, fLive ? 0xFF9146FF : 0x66FFFFFF, K22.a); ix += 16.0f; }
        if ((fmask & 2) != 0) { K18.b(g, K22.a(60560), ix, (float)(py + ph - 19), 12.0f, fLive ? 0xFFFF3B30 : 0x66FFFFFF, K22.a); ix += 16.0f; }
        float ftextX = ix;
        String fttl = lsClean(fs.title);
        String fline = fLive ? fd.viewers + " watching" + (fttl.isEmpty() ? "" : "  -  " + fttl) : (fttl.isEmpty() ? "Offline" : fttl);
        fline = lsFit(fline, (float)(px + pw - 14) - ftextX, 10.5f, K18.c);
        K18.a(g, fline, ftextX, (float)(py + ph - 20), 10.5f, -2500135, K18.c);

        // Round the 4 corners of the preview by masking them with the content background,
        // then frame it with a clean rounded border so the thumbnail sits in its own preview.
        this.roundCorners(g, px, py, pw, ph, 12, this.a(K9.f ? -15592942 : -15856108));
        K18.a(g, px, py, pw, ph, 12, 0, cardBorder);

        // ---- WATCH LIVE button ----
        final K76.Stream fsb = fs;
        this.a(g, px, py + ph + 8, pw, 34, fLive ? "WATCH LIVE" : "VIEW CHANNEL", 0xFFF0892A, 0xFFFFA544, 0xFF1A1206, () -> this.watchLive(fsb));

        // ---- right-hand streamer list (staggered fade-in) ----
        int lx = 752, lwid = 265;
        int ly = t + 132;
        K18.a(g, "STREAMERS", (float)lx, (float)(t + 120), 8.5f, -8355712, K18.c);
        int maxRows = 7;
        for (int r = 0; r < rows.size() && r < maxRows; ++r) {
            Disp d = rows.get(r);
            K76.Stream s = d.primary;
            float a = Math.max(0.0f, Math.min(1.0f, (float)(now - this.Y - (long)r * 55L) / 220.0f));
            if (r < this.lsRowAnim.length) this.lsRowAnim[r] = a;
            K18.h = savedH * a;
            int rowY = ly + r * 44;
            float ox = (1.0f - a) * 16.0f;
            boolean sel = r == f;
            boolean hov = this.aU >= (float)lx && this.aU < (float)(lx + lwid) && this.aV >= (float)rowY && this.aV < (float)(rowY + 40);
            K18.a(g, Math.round((float)lx + ox), rowY, lwid, 40, 9,
                sel ? K18.a(acc, 0.16f) : (hov ? 0x12FFFFFF : cardFill), sel ? acc : cardBorder);
            int avx = Math.round((float)lx + ox) + 8;
            int avy = rowY + 8;
            String rowAv = s.avatar;
            if (rowAv.isEmpty()) {
                String av = s.platform == 1 ? K80.avatar(s.handle) : K81.avatar(s.handle);
                if (av != null) rowAv = av;
            }
            K75.Avatar pfp = K75.get(rowAv.isEmpty() ? STEVE_PFP : rowAv);
            if (pfp != null) {
                K18.a(g, pfp.id, avx, avy, 24, 24, pfp.w, pfp.h, -1);
            } else {
                K18.a(g, (float)(avx + 12), (float)(avy + 12), 12.0f, 0x22FFFFFF);
                K18.b(g, d.name.isEmpty() ? "?" : d.name.substring(0, 1).toUpperCase(Locale.ROOT), (float)avx + 12.0f, (float)(avy + 12), 12.0f, -1, K18.c);
            }
            float rowTxtW = (float)(lwid - 40 - 58);
            K18.a(g, lsFit(lsClean(d.name), rowTxtW, 12.0f, K18.c), (float)lx + ox + 40.0f, (float)(rowY + 15), 12.0f, sel ? fg : -3947572, K18.c);
            String rttl = d.live ? (lsClean(s.title).isEmpty() ? "live" : lsClean(s.title)) : "offline";
            K18.a(g, lsFit(rttl, rowTxtW, 8.5f, K18.c), (float)lx + ox + 40.0f, (float)(rowY + 29), 8.5f, faint, K18.c);
            // platform icon(s) + total viewers, right-aligned; both icons when live on both platforms
            float vx = (float)(lx + lwid) + ox - 9.0f;
            if (d.live) {
                String vs = Integer.toString(d.viewers);
                K18.c(g, vs, vx, (float)(rowY + 26), 11.0f, -2500135, K18.c);
                float vsw = K18.a(vs, 11.0f, K18.c);
                this.lsPlatIcons(g, d.iconMask(), vx - vsw - 10.0f, (float)(rowY + 25), 11.5f, false);
            } else {
                this.lsPlatIcons(g, d.iconMask(), vx - 5.0f, (float)(rowY + 25), 11.5f, true);
            }
            final int fr = r;
            this.a(lx, rowY, lwid, 40, () -> {
                if (this.lsFeatured != fr) {
                    this.lsFeatured = fr;
                    this.lsPrevFrame = this.lsCurFrame;
                    this.lsPreviewAt = System.currentTimeMillis();
                }
            });
        }
        K18.h = savedH;
        return t + 450;
    }

    // status-dot color for a K77 connection state
    private static int lsDot(int s) {
        return s == K77.LIVE ? 0xFF2ECC71 : s == K77.CONNECTING ? 0xFFF0A020 : s == K77.ERROR ? 0xFFE74C3C : 0x55FFFFFF;
    }

    // human-readable label for a K77 connection state
    private static String stateLabel(int s) {
        return s == K77.LIVE ? "Live" : s == K77.CONNECTING ? "Connecting\u2026" : s == K77.ERROR ? "Error" : "Off";
    }

    // strip characters the client font can't render (emoji, non-Latin) so titles never show tofu squares
    private static String lsClean(String s) {
        if (s == null) return "";
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c >= 0x20 && c <= 0x7E) b.append(c);
        }
        return b.toString().replaceAll("\\s+", " ").trim();
    }

    // trim text with an ellipsis so it never overflows its column
    private static String lsFit(String s, float maxW, float size, net.minecraft.resources.Identifier font) {
        if (s == null || s.isEmpty()) return "";
        if (K18.a(s, size, font) <= maxW) return s;
        float dw = K18.a("...", size, font);
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            if (K18.a(b.toString() + s.charAt(i), size, font) + dw > maxW) break;
            b.append(s.charAt(i));
        }
        return b.toString().trim() + "...";
    }

    private void lsFrame(GuiGraphicsExtractor g, int x, int y, int w, int h, int frame, float alpha, long now) {
        if (alpha <= 0.01f) return;
        int base = LS_FRAME[frame % LS_FRAME.length];
        int af = Math.min(255, (int)(alpha * 255.0f));
        K18.a(g, x, y, w, h, 12, af << 24 | (base & 0xFFFFFF));
        int sweep = (int)(now / 24L % (long)(w + 120)) - 60;
        int sa = (int)(alpha * 24.0f);
        for (int i = 0; i < 60; ++i) {
            int sx = x + sweep + i;
            if (sx < x || sx >= x + w) continue;
            K18.a(g, sx, y, 1, h, sa << 24 | 0xFFFFFF);
        }
    }

    private void watchLive(K76.Stream s) {
        String name = s.name;
        String url = !s.url.isEmpty() ? s.url : (s.platform == 1 ? "https://www.youtube.com/@" + s.handle + "/live" : "https://www.twitch.tv/" + s.handle);
        try {
            net.minecraft.network.chat.MutableComponent link = net.minecraft.network.chat.Component.literal(url).withStyle(st -> st
                .withClickEvent(new net.minecraft.network.chat.ClickEvent.OpenUrl(java.net.URI.create(url)))
                .withUnderlined(Boolean.TRUE)
                .withColor(0x4FC3F7));
            net.minecraft.network.chat.MutableComponent msg = net.minecraft.network.chat.Component.literal("")
                .append((net.minecraft.network.chat.Component)net.minecraft.network.chat.Component.literal("[Lethal] ").withStyle(st -> st.withColor(this.ak & 0xFFFFFF).withBold(Boolean.TRUE)))
                .append((net.minecraft.network.chat.Component)net.minecraft.network.chat.Component.literal("Watch " + name + " \u2192 ").withStyle(st -> st.withColor(0xF0F0F5)))
                .append((net.minecraft.network.chat.Component)link);
            Minecraft mc = Minecraft.getInstance();
            if (mc.player != null) {
                mc.player.sendSystemMessage((net.minecraft.network.chat.Component)msg);
            }
            mc.gui.setScreen((net.minecraft.client.gui.screens.Screen)null);
        } catch (Exception ignored) {}
        LethalAuctionClient.playClick();
    }

    // Opens a URL (the website / Support page) in the player's default browser.
    private void openUrl(String url) {
        try {
            Util.getPlatform().openUri(url);
        } catch (Exception ignored) {}
        LethalAuctionClient.playClick();
    }

    // A rounded platform pill (coloured fill + lighter border, white icon + label), like the single badge.
    private int platPillW(String label) {
        return Math.round(24.0f + K18.a(label, 9.5f, K18.c) + 10.0f);
    }

    private void platPill(GuiGraphicsExtractor g, int x, int y, String label, int icon, int color) {
        int w = this.platPillW(label);
        K18.a(g, x, y, w, 20, 6, 0xF0000000 | (color & 0xFFFFFF), this.a(color, 0.35f));
        K18.b(g, K22.a(icon), (float)(x + 14), (float)(y + 11), 11.0f, -1, K22.a);
        K18.a(g, label, (float)(x + 24), (float)(y + 10), 9.5f, -1, K18.c);
    }

    // Carves rounded corners into content (image/gradient) that can't be clipped directly.
    // On the textured theme (K9.f) the background is an image, so a solid fill never matches —
    // instead we redraw the real content-background texture in the corner wedges so they vanish.
    private void roundCorners(GuiGraphicsExtractor g, int x, int y, int w, int h, int r, int bg) {
        boolean tex = K9.f;
        double rr = (double) r * (double) r;
        for (int i = 0; i < r; ++i) {
            int off = r - i;
            int dx = (int) Math.ceil((double) r - Math.sqrt(Math.max(0.0, rr - (double) off * (double) off)));
            if (dx <= 0) continue;
            if (tex) {
                this.cornerBg(g, x, y + i, dx);
                this.cornerBg(g, x + w - dx, y + i, dx);
                this.cornerBg(g, x, y + h - 1 - i, dx);
                this.cornerBg(g, x + w - dx, y + h - 1 - i, dx);
            } else {
                K18.a(g, x, y + i, dx, 1, bg);
                K18.a(g, x + w - dx, y + i, dx, 1, bg);
                K18.a(g, x, y + h - 1 - i, dx, 1, bg);
                K18.a(g, x + w - dx, y + h - 1 - i, dx, 1, bg);
            }
        }
    }
    // Repaint a 1px-high slice of the real content-background texture at (sx,sy), width sw.
    private void cornerBg(GuiGraphicsExtractor g, int sx, int sy, int sw) {
        g.enableScissor(sx, sy, sx + sw, sy + 1);
        K18.a(g, G, 232, 7, 795, 502, 1590, 1004, this.a(this.an));
        g.disableScissor();
    }

    private static String g() {
        if (K9.m) {
            return "Player";
        }
        return Minecraft.getInstance().getUser().getName();
    }

    private PlayerSkin h() {
        Minecraft mc = Minecraft.getInstance();
        if (K9.m) {
            return DefaultPlayerSkin.getDefaultSkin();
        }
        return mc.player != null ? mc.player.getSkin() : DefaultPlayerSkin.get((GameProfile)mc.getGameProfile());
    }

    private void a(GuiGraphicsExtractor g) {
        K18.a(g, 235, 11, 779, 36, 10, this.a(-15658471));
        float hx = 253.0f;
        K18.a(g, "Hello, ", hx, 29.0f, 13.0f, -3947572, K18.a);
        K18.a(g, K20.g(), hx + K18.a("Hello, ", 13.0f, K18.a), 29.0f, 13.0f, -789515, K18.c);
    }

    private void b(GuiGraphicsExtractor g, float contentHeight, float offset) {
        float view = 454.0f;
        if (!(contentHeight <= view + 6.0f)) {
            float trackTop = 58.0f;
            float trackH = 446.0f;
            float thumbH = Math.max(30.0f, trackH * view / contentHeight);
            float maxS = contentHeight - view + 6.0f;
            float t = maxS <= 0.0f ? 0.0f : offset / maxS;
            int y = Math.round(trackTop + (trackH - thumbH) * t);
            K18.a(g, 1021, y, 3, Math.round(thumbH), 1, -11646378);
        }
    }

    private List<ItemStack> i() {
        String q;
        if (this.aN.isEmpty()) {
            ArrayList<ItemStack> list = new ArrayList<ItemStack>();
            try {
                for (Item item : BuiltInRegistries.ITEM) {
                    if (item == Items.AIR) continue;
                    list.add(new ItemStack((ItemLike)item));
                }
            }
            catch (RuntimeException var6) {
                return List.of();
            }
            this.aN = list;
            this.aP = null;
        }
        if (!(q = this.aw.b.trim().toLowerCase(Locale.ROOT)).equals(this.aP)) {
            this.aP = q;
            if (q.isEmpty()) {
                this.aO = this.aN;
            } else {
                String idQuery = q.replace(' ', '_');
                ArrayList<ItemStack> list = new ArrayList<ItemStack>();
                for (ItemStack stack : this.aN) {
                    if (!stack.getHoverName().getString().toLowerCase(Locale.ROOT).contains(q) && !BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath().contains(idQuery)) continue;
                    list.add(stack);
                }
                this.aO = list;
            }
            this.aS = 0.0f;
            this.aR = 0.0f;
        }
        return this.aO;
    }

    private boolean a(float x, float y) {
        return x >= 247.0f && x < 628.0f && y >= 128.0f && y < 497.0f;
    }

    private int a(GuiGraphicsExtractor g, int t) {
        long each2;
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        List<ItemStack> list = this.i();
        K18.a(g, 235, 58, 405, 447, 12, cardFill, cardBorder);
        K18.a(g, 254.0f, 76.0f, 3.5f, this.ak);
        K18.a(g, "New Auction", 263.0f, 76.0f, 13.5f, -789515, K18.c);
        K18.c(g, list.size() + (list.size() == 1 ? " item" : " items"), 627.0f, 76.0f, 12.0f, -5001030, K18.a);
        this.a(g, this.aw, 247, 92, 381, 28, "Search items...");
        K18.a(g, 247, 128, 381, 369, 10, this.a(-15987951), -14541270);
        int x0 = 255;
        int y0 = 136;
        int viewH = 353;
        int rows = (list.size() + 9 - 1) / 9;
        int contentH = Math.max(0, rows * 41 - 3);
        this.aT = Math.max(0, contentH - viewH);
        this.aS = Math.max(0.0f, Math.min(this.aT, this.aS));
        this.aR += (this.aS - this.aR) * 0.35f;
        if (Math.abs(this.aS - this.aR) < 0.3f) {
            this.aR = this.aS;
        }
        int scrollPx = Math.round(this.aR);
        int gridTop = 130;
        int gridBottom = 495;
        g.enableScissor(248, gridTop, 627, gridBottom);
        int firstRow = Math.max(0, (scrollPx - 8) / 41);
        int lastRow = Math.min(rows - 1, (scrollPx + viewH + 8) / 41 + 1);
        ItemStack hovered = ItemStack.EMPTY;
        for (int row = firstRow; row <= lastRow; ++row) {
            int i;
            for (int col = 0; col < 9 && (i = row * 9 + col) < list.size(); ++col) {
                boolean hover;
                ItemStack stack = list.get(i);
                int cx = x0 + col * 41;
                int cy = y0 + row * 41 - scrollPx;
                boolean isSelected = !this.aQ.isEmpty() && this.aQ.getItem() == stack.getItem() || this.aJ && !this.aL.isEmpty() && this.aL.getItem() == stack.getItem();
                boolean bl = hover = this.a(this.aU, this.aV) && this.aU >= (float)cx && this.aU < (float)(cx + 38) && this.aV >= (float)cy && this.aV < (float)(cy + 38) && this.aV >= (float)gridTop && this.aV < (float)gridBottom;
                if (isSelected) {
                    K18.a(g, cx, cy, 38, 38, 7, this.a(-15330020, 0.25f), this.ak);
                } else {
                    K18.a(g, cx, cy, 38, 38, 7, hover ? -14409172 : -15330020);
                }
                if (hover) {
                    hovered = stack;
                }
                Matrix3x2fStack pose = g.pose();
                pose.pushMatrix();
                pose.translate((float)(cx + 7), (float)(cy + 7));
                pose.scale(1.5f);
                g.item(stack, 0, 0);
                pose.popMatrix();
                int top = Math.max(cy, gridTop);
                int bottom = Math.min(cy + 38, gridBottom);
                if (bottom <= top) continue;
                this.a(cx, top, 38, bottom - top, () -> this.a(stack));
            }
        }
        g.disableScissor();
        if (list.isEmpty()) {
            K18.b(g, "No items match your search", 437.5f, 168.0f, 12.5f, -5001030, K18.a);
        }
        if (this.aT > 0.0f) {
            float thumbH = Math.max(24.0f, (float)viewH * (float)viewH / (float)contentH);
            int ty = Math.round(136.0f + ((float)viewH - thumbH) * (this.aR / this.aT));
            K18.a(g, 622, ty, 3, Math.round(thumbH), 1, K18.a(this.ak, 0.75f));
        }
        if (!hovered.isEmpty()) {
            g.setTooltipForNextFrame(this.font, hovered.getHoverName(), this.aX, this.aY);
        }
        K18.a(g, 652, 58, 361, 82, 12, cardFill, cardBorder);
        if (!this.aJ) {
            K18.a(g, 664, 69, 60, 60, 10, this.a(-15987951));
            if (this.aQ.isEmpty()) {
                K18.a(g, "No item yet", 738.0f, 88.0f, 13.0f, -789515, K18.c);
                K18.a(g, "Pick one on the left", 738.0f, 108.0f, 12.0f, -5001030, K18.a);
            } else {
                Matrix3x2fStack pose = g.pose();
                pose.pushMatrix();
                pose.translate(674.0f, 79.0f);
                pose.scale(2.5f);
                g.item(this.aQ, 0, 0);
                pose.popMatrix();
                K18.a(g, K20.a(this.aQ.getHoverName().getString(), 170.0f, 14.0f, K18.c), 738.0f, 99.0f, 14.0f, -789515, K18.c);
            }
            if (!this.aI) {
                this.a(g, 917, 86, 84, 26, "+ 2nd item", this.a(-15395813), -13356484, -789515, () -> {
                    this.aJ = true;
                    this.aK = this.aQ.isEmpty() ? 0 : 1;
                });
            }
        } else {
            this.a(g, 664, 69, 60, this.aQ, this.aK == 0, 0);
            this.a(g, 732, 69, 60, this.aL, this.aK == 1, 1);
            String n1 = this.aQ.isEmpty() ? "Pick item 1" : this.aQ.getHoverName().getString();
            String n2 = this.aL.isEmpty() ? "Pick item 2" : this.aL.getHoverName().getString();
            K18.a(g, K20.a(n1, 110.0f, 12.0f, K18.c), 804.0f, 86.0f, 12.0f, this.aQ.isEmpty() ? -5001030 : -789515, K18.c);
            K18.a(g, K20.a(n2, 110.0f, 12.0f, K18.c), 804.0f, 108.0f, 12.0f, this.aL.isEmpty() ? -5001030 : -789515, K18.c);
            this.a(g, 921, 86, 80, 26, "Remove 2nd", this.a(-15395813), -13356484, -789515, () -> {
                this.aJ = false;
                this.aL = ItemStack.EMPTY;
                this.aK = 0;
            });
        }
        this.b(g);
        if (this.aI) {
            return this.b(g, t);
        }
        long bid = Auctions.e(this.ax.b);
        int qty = K20.b(this.ay.b);
        int secs = K20.b(this.az.b);
        long each = this.aA.b.isBlank() ? 0L : Auctions.e(this.aA.b);
        int qty2 = K20.b(this.aC.b);
        long l = each2 = this.aG.b.isBlank() ? 0L : Auctions.e(this.aG.b);
        if (!this.aJ) {
            K18.a(g, "Minimum bid", 664.0f, 178.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.ax, 652, 188, 361, 32, "e.g. 10k");
            K18.a(g, "Quantity", 664.0f, 238.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.ay, 652, 248, 174, 32, "1");
            K18.a(g, "Timer (sec)", 851.0f, 238.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.az, 839, 248, 174, 32, "60");
            K18.a(g, "Worth of one item", 664.0f, 298.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.aA, 652, 308, 361, 32, "Optional");
        } else {
            K18.a(g, "Minimum bid (for both)", 664.0f, 178.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.ax, 652, 188, 361, 32, "e.g. 10k");
            K18.a(g, "Qty item 1", 664.0f, 238.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.ay, 652, 248, 113, 32, "1");
            K18.a(g, "Qty item 2", 788.0f, 238.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.aC, 776, 248, 113, 32, "1");
            K18.a(g, "Timer (sec)", 912.0f, 238.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.az, 900, 248, 113, 32, "60");
            K18.a(g, "Worth of one (item 1)", 664.0f, 298.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.aA, 652, 308, 174, 32, "Optional");
            K18.a(g, "Worth of one (item 2)", 851.0f, 298.0f, 12.5f, -1842200, K18.b);
            this.a(g, this.aG, 839, 308, 174, 32, "Optional");
        }
        K18.a(g, "Note on the auction card", 664.0f, 358.0f, 12.5f, -1842200, K18.b);
        this.a(g, this.aB, 652, 368, 361, 32, "e.g. Pay over = I keep");
        boolean secondOk = !this.aJ || !this.aL.isEmpty() && qty2 > 0 && each2 >= 0L;
        boolean ready = !this.aQ.isEmpty() && bid > 0L && qty > 0 && secs > 0 && each >= 0L && secondOk;
        long total = each * (long)qty + (this.aJ ? each2 * (long)qty2 : 0L);
        Object hint = null;
        int hintColor = -5001030;
        if (System.currentTimeMillis() < this.aZ) {
            hint = "Auction started! See Recent Auctions.";
            hintColor = this.am;
        } else if (System.currentTimeMillis() < this.ba) {
            hint = "Auction cancelled.";
            hintColor = -30059;
        } else if (!this.aQ.isEmpty() && !this.ax.b.isEmpty() && bid <= 0L) {
            hint = "Enter a valid minimum bid (e.g. 2500 or 2.5k).";
        } else if (this.aJ && this.aL.isEmpty()) {
            hint = this.aQ.isEmpty() ? "Pick the two items on the left." : "Now pick item 2 on the left.";
        } else if (ready && total > 0L) {
            hint = "Total worth: " + Auctions.a(total);
        }
        if (hint != null) {
            K18.b(g, (String)hint, 832.5f, 409.0f, 12.0f, hintColor, K18.b);
        }
        if (ready) {
            this.a(g, 652, 420, 361, 32, "Start Auction", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, () -> {
                if (this.aJ) {
                    Auctions.a(this.aQ, qty, each, this.aL, qty2, each2, bid, secs, this.aB.b.trim());
                } else {
                    Auctions.a(this.aQ, qty, bid, each, secs, this.aB.b.trim());
                }
                this.c();
                this.aZ = System.currentTimeMillis() + 3000L;
                this.k();
            });
        } else {
            K18.a(g, 652, 420, 361, 32, 6, this.a(-15395813), -14474966);
            K18.b(g, "Start Auction", 832.5f, 436.5f, 12.5f, -10593178, K18.c);
        }
        Auctions.C66 running = Auctions.d();
        if (running != null) {
            this.a(g, 652, 462, 361, 32, "Cancel Auction", this.a(-14020844), -8773072, -30059, () -> {
                running.cancel();
                this.ba = System.currentTimeMillis() + 3000L;
                this.aZ = 0L;
            });
        } else {
            this.a(g, 652, 462, 361, 32, "Cancel", this.a(-15395813), -13356484, -789515, this::k);
        }
        return t + 452;
    }

    private void b(GuiGraphicsExtractor g) {
        String[] modes = new String[]{"Standard", "Reset"};
        int y = 146;
        int h = 18;
        int gap = 8;
        int x0 = 652;
        int tabW = (361 - gap) / 2;
        K18.a(g, x0 - 2, y - 2, 365, h + 4, 11, this.a(-15987951));
        int i = 0;
        while (i < 2) {
            int tx = x0 + i * (tabW + gap);
            boolean on = i == 1 == this.aI;
            K18.a(g, tx, y, tabW, h, 8, on ? this.al : this.a(-14935012), on ? this.ak : this.a(-14804444, 0.18f));
            K18.b(g, modes[i], (float)tx + (float)tabW / 2.0f, (float)y + (float)h / 2.0f, 11.5f, on ? this.am : -4539718, K18.c);
            int fi = i++;
            this.a(tx, y, tabW, h, () -> {
                boolean bl = this.aI = fi == 1;
                if (this.aI) {
                    this.aJ = false;
                    this.aL = ItemStack.EMPTY;
                    this.aK = 0;
                }
                this.aM = null;
            });
        }
    }

    private int b(GuiGraphicsExtractor g, int t) {
        long price = Auctions.e(this.ax.b);
        int qty = K20.b(this.ay.b);
        int secs = K20.b(this.aH.b);
        K18.a(g, "Exact price to pay", 664.0f, 178.0f, 12.5f, -1842200, K18.b);
        this.a(g, this.ax, 652, 188, 361, 32, "e.g. 25m");
        K18.a(g, "Quantity", 664.0f, 238.0f, 12.5f, -1842200, K18.b);
        this.a(g, this.ay, 652, 248, 174, 32, "1");
        K18.a(g, "Reset timer (sec)", 851.0f, 238.0f, 12.5f, -1842200, K18.b);
        this.a(g, this.aH, 839, 248, 174, 32, "60");
        K18.a(g, "Note on the auction card", 664.0f, 298.0f, 12.5f, -1842200, K18.b);
        this.a(g, this.aB, 652, 308, 361, 32, "e.g. Last to pay wins");
        K18.a(g, "Only pays of exactly this price count. Each one restarts the", 652.0f, 352.0f, 10.5f, -6513498, K18.a);
        K18.a(g, "timer; when it runs out, the last person to pay wins.", 652.0f, 367.0f, 10.5f, -6513498, K18.a);
        boolean ready = !this.aQ.isEmpty() && price > 0L && qty > 0 && secs > 0;
        Object hint = null;
        int hintColor = -5001030;
        if (System.currentTimeMillis() < this.aZ) {
            hint = "Auction started! See Recent Auctions.";
            hintColor = this.am;
        } else if (System.currentTimeMillis() < this.ba) {
            hint = "Auction cancelled.";
            hintColor = -30059;
        } else if (!this.aQ.isEmpty() && !this.ax.b.isEmpty() && price <= 0L) {
            hint = "Enter a valid price (e.g. 25m).";
        } else if (ready) {
            hint = "Pay " + Auctions.a(price) + " \u2192 " + secs + "s timer, last payer wins.";
        }
        if (hint != null) {
            K18.b(g, (String)hint, 832.5f, 404.0f, 12.0f, hintColor, K18.b);
        }
        if (ready) {
            this.a(g, 652, 420, 361, 32, "Start Reset Auction", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, () -> {
                Auctions.a(this.aQ, qty, price, secs, this.aB.b.trim());
                this.c();
                this.aZ = System.currentTimeMillis() + 3000L;
                this.k();
            });
        } else {
            K18.a(g, 652, 420, 361, 32, 6, this.a(-15395813), -14474966);
            K18.b(g, "Start Reset Auction", 832.5f, 436.5f, 12.5f, -10593178, K18.c);
        }
        Auctions.C66 running = Auctions.d();
        if (running != null) {
            this.a(g, 652, 462, 361, 32, "Cancel Auction", this.a(-14020844), -8773072, -30059, () -> {
                running.cancel();
                this.ba = System.currentTimeMillis() + 3000L;
                this.aZ = 0L;
            });
        } else {
            this.a(g, 652, 462, 361, 32, "Cancel", this.a(-15395813), -13356484, -789515, this::k);
        }
        return t + 452;
    }

    private List<K31> j() {
        if (this.aI) {
            return List.of(this.aw, this.ax, this.ay, this.aH, this.aB);
        }
        return this.aJ ? List.of(this.aw, this.ax, this.ay, this.aC, this.az, this.aA, this.aG, this.aB) : List.of(this.aw, this.ax, this.ay, this.az, this.aA, this.aB);
    }

    private void a(ItemStack stack) {
        if (this.aJ && this.aK == 1) {
            this.aL = stack;
        } else {
            this.aQ = stack;
            if (this.aJ && this.aL.isEmpty()) {
                this.aK = 1;
            }
        }
    }

    private void a(GuiGraphicsExtractor g, int x, int y, int size, ItemStack stack, boolean active, int slot) {
        if (active) {
            K18.a(g, x, y, size, size, 10, this.a(-15987951), this.ak);
        } else {
            K18.a(g, x, y, size, size, 10, this.a(-15987951));
        }
        if (stack.isEmpty()) {
            K18.b(g, "+", (float)x + (float)size / 2.0f, (float)y + (float)size / 2.0f, 20.0f, active ? this.am : -9541000, K18.b);
        } else {
            Matrix3x2fStack pose = g.pose();
            pose.pushMatrix();
            pose.translate((float)x + ((float)size - 35.2f) / 2.0f, (float)y + ((float)size - 35.2f) / 2.0f);
            pose.scale(2.2f);
            g.item(stack, 0, 0);
            pose.popMatrix();
        }
        K18.a(g, x + 3, y + 3, 14, 14, 7, active ? this.ak : -14409172);
        K18.b(g, Integer.toString(slot + 1), (float)x + 10.0f, (float)y + 10.5f, 9.0f, -1, K18.c);
        this.a(x, y, size, size, () -> {
            this.aK = slot;
        });
    }

    private void k() {
        this.aQ = ItemStack.EMPTY;
        this.aL = ItemStack.EMPTY;
        this.aJ = false;
        this.aK = 0;
        this.aC.b = "1";
        this.aG.b = "";
        this.ax.b = "";
        this.ay.b = "1";
        this.az.b = "60";
        this.aA.b = "";
        this.aM = null;
    }

    private static int b(String s) {
        try {
            return s.isEmpty() ? 0 : Integer.parseInt(s);
        }
        catch (NumberFormatException var2) {
            return 0;
        }
    }

    private static String a(String s, float maxWidth, float size, Identifier font) {
        if (K18.a(s, size, font) <= maxWidth) {
            return s;
        }
        while (s.length() > 1 && K18.a(s + "...", size, font) > maxWidth) {
            s = s.substring(0, s.length() - 1);
        }
        return s + "...";
    }

    private void a(GuiGraphicsExtractor g, K31 box, int x, int y, int w, int h, String placeholder) {
        boolean isFocused = this.aM == box;
        K18.a(g, x, y, w, h, 8, this.a(-15987951), isFocused ? this.ak : -14014925);
        float cy = (float)y + (float)h / 2.0f;
        float maxW = w - 26;
        if (box.b.isEmpty() && !isFocused) {
            K18.a(g, placeholder, (float)(x + 12), cy, 13.0f, -10593178, K18.b);
        } else {
            String shown = box.b;
            while (!shown.isEmpty() && K18.a(shown, 13.0f, K18.b) > maxW) {
                shown = shown.substring(1);
            }
            if (isFocused && box.c && !shown.isEmpty()) {
                K18.a(g, x + 10, Math.round(cy - 9.0f), Math.round(K18.a(shown, 13.0f, K18.b) + 4.0f), 18, 3, K18.a(this.ak, 0.45f));
            }
            K18.a(g, shown, (float)(x + 12), cy, 13.0f, -789515, K18.b);
            if (isFocused && !box.c && System.currentTimeMillis() / 500L % 2L == 0L) {
                int cx = Math.round((float)(x + 13) + K18.a(shown, 13.0f, K18.b));
                K18.a(g, cx, Math.round(cy - 7.0f), 1, 14, -789515);
            }
        }
        this.a(x, y, w, h, () -> {
            this.aM = box;
            box.c = false;
        });
    }

    private void a(GuiGraphicsExtractor g, int x, int cy, boolean on, Runnable action) {
        if (on) {
            K18.a(g, x, cy - 8, 32, 16, 8, this.ak);
            K18.a(g, x + 24, cy, 6.0f, -1);
        } else {
            K18.a(g, x, cy - 8, 32, 16, 8, -13749959);
            K18.a(g, x + 8, cy, 6.0f, -6380886);
        }
        this.a(x - 2, cy - 10, 36, 20, action);
    }

    private void a(GuiGraphicsExtractor g, int x, int cy, int w, float frac) {
        K18.a(g, x, cy - 2, w, 4, 2, -13621444);
        int fw = Math.round((float)w * frac);
        if (fw > 0) {
            K18.a(g, x, cy - 2, Math.max(4, fw), 4, 2, K18.a(this.ak, -16777216, 0.2f));
        }
        K18.a(g, x + fw, cy, 5.0f, -1);
    }

    private void a(GuiGraphicsExtractor g, int x, int cy, int w, String value) {
        K18.a(g, x, cy - 12, w, 25, 6, -16448505, this.a(-15462376, 0.15f));
        K18.a(g, 60000, (float)(x + 11), (float)cy, 12.0f, -6513498);
        K18.a(g, 60001, (float)(x + w - 11), (float)cy, 12.0f, -6513498);
        K18.b(g, value, (float)x + (float)w / 2.0f, (float)cy, 12.5f, -789515, K18.b);
        this.a(x, cy - 12, w, 25, (Runnable)null);
    }

    private void a(GuiGraphicsExtractor g, int x, int y, int w, int h, String label, int fill, int border, int color, Runnable action) {
        K18.a(g, x, y, w, h, 6, fill, border);
        K18.b(g, label, (float)x + (float)w / 2.0f, (float)y + (float)h / 2.0f + 0.5f, 12.5f, color, K18.c);
        this.a(x, y, w, h, action);
    }

    private void a(GuiGraphicsExtractor g, int x, int y, int w, int h, String label) {
        this.a(g, x, y, w, h, label, this.al, K18.a(this.ak, -16777216, 0.3f), this.am, null);
    }

    private int c(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        int boxFill = this.a(this.a(-15790828, 0.04f));
        int boxBorder = -14015437;
        K18.a(g, 60192, 253.0f, (float)(t + 80), 22.0f, head);
        K18.a(g, "Settings", 272.0f, (float)(t + 76), 13.5f, -789515, K18.c);
        K18.a(g, "Configure interface, security, and system behavior.", 272.0f, (float)(t + 92), 10.5f, -5001030, K18.a);
        K18.a(g, 235, t + 120, 778, 266, 12, cardFill, cardBorder);
        K18.a(g, 60041, 261.0f, (float)(t + 150), 16.0f, head);
        K18.a(g, "Interface", 280.0f, (float)(t + 150), 13.0f, -789515, K18.c);
        K18.a(g, "GUI Settings", 250.0f, (float)(t + 176), 10.5f, -5001030, K18.a);
        K18.a(g, 250, t + 192, 746, 56, 10, boxFill, boxBorder);
        K18.a(g, "Menu Bind", 268.0f, (float)(t + 220), 12.5f, -789515, K18.b);
        K18.a(g, "Click, then press a key to open the menu with.", 268.0f, (float)(t + 236), 9.5f, -7568235, K18.a);
        this.a(g, 876, t + 208, LethalAuctionClient.openMenu());
        K18.a(g, 250, t + 254, 746, 56, 10, boxFill, boxBorder);
        K18.a(g, "Figure Waypoint", 268.0f, (float)(t + 282), 12.5f, -789515, K18.b);
        K18.a(g, "Look at a block and press this to send your mini figure to it; press again to recall. Press Delete while binding to unbind.", 268.0f, (float)(t + 298), 9.5f, -7568235, K18.a);
        this.a(g, 876, t + 270, LethalAuctionClient.figureWaypoint());
        K18.a(g, 250, t + 316, 746, 56, 10, boxFill, boxBorder);
        K18.a(g, "Lethal title screen", 268.0f, (float)(t + 338), 12.5f, -789515, K18.b);
        K18.a(g, "Custom menu background and branding.", 268.0f, (float)(t + 354), 9.5f, -7568235, K18.a);
        this.a(g, 945, t + 344, K9.G, () -> {
            K9.G = !K9.G;
            K9.b();
        });
        int s0 = t + 400;
        K18.a(g, 235, s0, 778, 184, 12, cardFill, cardBorder);
        K18.a(g, 60156, 260.0f, (float)(s0 + 29), 16.0f, head);
        K18.a(g, "Sounds", 281.0f, (float)(s0 + 30), 13.0f, -789515, K18.c);
        K18.a(g, "Client Sounds", 250.0f, (float)(s0 + 56), 10.5f, -5001030, K18.a);
        K18.a(g, 250, s0 + 72, 746, 96, 10, boxFill, boxBorder);
        K18.a(g, "Module Sound", 268.0f, (float)(s0 + 96), 12.5f, -789515, K18.b);
        this.a(g, 945, s0 + 96, K9.g, () -> {
            K9.g = !K9.g;
            K9.b();
        });
        K18.a(g, 258, s0 + 119, 730, 1, -14542295);
        K18.a(g, "Volume", 268.0f, (float)(s0 + 143), 12.5f, -789515, K18.b);
        K18.c(g, Math.round(K9.h * 100.0f) + "%", 822.0f, (float)(s0 + 142), 12.0f, -3947572, K18.b);
        this.bd = s0 + 142;
        this.a(g, 836, this.bd, 144, K9.h);
        this.a(830, this.bd - 9, 156, 18, () -> {
            this.be = true;
            this.a(this.aU);
        });
        // ---- Bookmarks ----
        int sb = s0 + 198;
        K18.a(g, 235, sb, 778, 150, 12, cardFill, cardBorder);
        K18.b(g, K22.a(60206), 260.0f, (float)(sb + 29), 16.0f, head, K22.a);
        K18.a(g, "Bookmarks", 281.0f, (float)(sb + 30), 13.0f, -789515, K18.c);
        K18.a(g, "Sidebar filter presets", 250.0f, (float)(sb + 56), 10.5f, -5001030, K18.a);
        K18.a(g, 250, sb + 72, 746, 36, 10, boxFill, boxBorder);
        K18.a(g, "Show bookmarks bar", 268.0f, (float)(sb + 90), 12.5f, -789515, K18.b);
        this.a(g, 945, sb + 90, K9.bookmarksShown, () -> { K9.bookmarksShown = !K9.bookmarksShown; K9.b(); });
        this.a(g, 250, sb + 116, 746, 30, "Edit bookmark presets", K18.a(this.ak, 0.22f), this.ak, -789515, () -> this.bmOpenEditor(true));
        return sb + 150 + 10;
    }

    private int a(GuiGraphicsExtractor g, int s1, int head, int cardFill, int cardBorder, int boxFill, int boxBorder) {
        int statusColor;
        String status;
        K18.a(g, 235, s1, 778, 160, 12, cardFill, cardBorder);
        K18.b(g, K22.a(60130), 260.0f, (float)(s1 + 29), 16.0f, head, K22.a);
        K18.a(g, "License", 281.0f, (float)(s1 + 30), 13.0f, -789515, K18.c);
        K18.a(g, "Security", 250.0f, (float)(s1 + 56), 10.5f, -5001030, K18.a);
        String ver = "Current version " + K37.a;
        if (K39.a() == K39.C93.READY) {
            ver = ver + "  \u00b7  " + K39.b() + " downloaded, restart to update";
        }
        K18.c(g, ver, 996.0f, (float)(s1 + 30), 11.5f, -5001030, K18.b);
        K18.a(g, 250, s1 + 72, 746, 72, 10, boxFill, boxBorder);
        if (K37.d()) {
            K18.a(g, "Free", 268.0f, (float)(s1 + 96), 12.5f, -789515, K18.b);
            String freeStatus = K37.a() ? "Active \u00b7 Lethal Client is free, no key needed" : (K37.m().isEmpty() ? "Connecting..." : K37.m());
            int freeColor = K37.a() ? -13315969 : -5001030;
            K18.a(g, "\u2022 " + K20.a(freeStatus, 700.0f, 10.5f, K18.a), 268.0f, (float)(s1 + 118), 10.5f, freeColor, K18.a);
            return s1 + 173;
        }
        K18.a(g, "License Key", 268.0f, (float)(s1 + 96), 12.5f, -789515, K18.b);
        if (!this.bK.isEmpty()) {
            status = this.bK;
            statusColor = this.bL ? -42401 : -13315969;
        } else if (K37.a()) {
            long exp = K37.o();
            status = exp > 0L ? "Active on this PC \u00b7 expires " + String.valueOf(LocalDate.ofInstant(Instant.ofEpochMilli(exp), ZoneId.systemDefault())) : "Active on this PC";
            statusColor = -13315969;
        } else {
            status = K37.m().isEmpty() ? "Not activated" : K37.m();
            statusColor = -42401;
        }
        K18.a(g, "\u2022 " + K20.a(status, 260.0f, 10.5f, K18.a), 268.0f, (float)(s1 + 118), 10.5f, statusColor, K18.a);
        ArrayList<K22.C85> spots = new ArrayList<K22.C85>();
        K22.a(g, this.bH, 560, s1 + 92, 300, 32, this.bI, this.aM == this.bH, this.ak, "Enter license key", () -> {
            this.bI = !this.bI;
        }, spots);
        for (K22.C85 sp : spots) {
            this.a(sp.a(), sp.b(), sp.c(), sp.d(), sp.e());
        }
        this.a(560, s1 + 92, 270, 32, () -> {
            this.aM = this.bH;
            this.bH.c = false;
        });
        this.a(g, 870, s1 + 93, 110, 30, this.bJ ? "Checking..." : "Save", this.al, K18.a(this.ak, -16777216, 0.3f), this.am, this::l);
        return s1 + 173;
    }

    private void l() {
        if (this.bJ) {
            return;
        }
        this.aM = null;
        this.bJ = true;
        this.bK = "";
        K37.a(this.bH.b).thenAccept(r -> {
            this.bJ = false;
            this.bL = !r.a();
            this.bK = r.a() ? "Key saved \u00b7 active on this PC" : r.c();
        });
    }

    private void a(float designX) {
        K9.h = (float)Math.round(Math.max(0.0f, Math.min(1.0f, (designX - 836.0f) / 144.0f)) * 100.0f) / 100.0f;
    }

    private int d(GuiGraphicsExtractor g, int t) {
        List<Auctions.C66> recent = Auctions.f();
        int head = K18.a(this.ak, -1, 0.05f);
        K18.a(g, 60394, 253.0f, (float)(t + 80), 17.0f, head);
        K18.a(g, "Recent Auctions", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        int bx = Math.round(272.0f + K18.a("Recent Auctions", 13.0f, K18.c) + 10.0f);
        String count = Integer.toString(recent.size());
        int bw = Math.max(26, Math.round(K18.a(count, 11.5f, K18.c) + 16.0f));
        K18.a(g, bx, t + 66, bw, 18, 9, this.al);
        K18.b(g, count, (float)bx + (float)bw / 2.0f, (float)(t + 75), 11.5f, -789515, K18.c);
        K18.a(g, "Your auction history. Press Redo to run one again.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        this.a(g, 892, t + 69, 108, 26, "Clear History", -15461606, -13356484, recent.isEmpty() ? -9541000 : -789515, recent.isEmpty() ? null : Auctions::g);
        if (recent.isEmpty()) {
            K18.a(g, 241, t + 105, 765, 135, 8, this.a(-15789287), -14673364);
            K18.a(g, 61328, 623.0f, (float)(t + 132), 22.0f, -12960186);
            K18.b(g, "No auctions yet", 623.0f, (float)(t + 162), 12.5f, -789515, K18.c);
            K18.b(g, "Pick an item on the Auction tab and press Start Auction.", 623.0f, (float)(t + 179), 12.5f, -3947061, K18.a);
            this.a(g, 568, t + 199, 111, 27, "New Auction", -15461093, -13881803, -789515, () -> {
                this.Y = System.currentTimeMillis();
                this.O = C82.AUCTION;
                N = C82.AUCTION;
            });
            return t + 250;
        }
        int y = t + 108;
        for (Auctions.C66 a : recent) {
            String qtyText;
            boolean live = !a.ended();
            K18.a(g, 241, y, 765, 54, 10, this.a(-15724264), -15002078);
            if (live) {
                K18.a(g, 242, y + 11, 3, 32, 1, this.ak);
            }
            K18.a(g, 253, y + 9, 36, 36, 8, this.a(-15987951));
            Matrix3x2fStack pose = g.pose();
            pose.pushMatrix();
            pose.translate(259.0f, (float)(y + 15));
            pose.scale(1.5f);
            g.item(a.item(), 0, 0);
            pose.popMatrix();
            if (a.hasSecondItem()) {
                pose.pushMatrix();
                pose.translate(273.0f, (float)(y + 29));
                pose.scale(1.0f);
                g.item(a.item2(), 0, 0);
                pose.popMatrix();
            }
            String name = K20.a(a.title(), 200.0f, 13.0f, K18.c);
            K18.a(g, name, 301.0f, (float)(y + 20), 13.0f, -789515, K18.c);
            String string = qtyText = a.hasSecondItem() ? "x" + a.quantity() + " + x" + a.quantity2() : "x" + a.quantity();
            String sub = qtyText + "  \u00b7  " + (a.hasBid() ? (live ? "top bid by " : "won by ") + a.topBidder() : a.timerSeconds() + "s timer");
            K18.a(g, K20.a(sub, 205.0f, 11.5f, K18.a), 301.0f, (float)(y + 37), 11.5f, -5001030, K18.a);
            this.a(g, 515, y, "MIN BID", a.minimumBid() > 0L ? Auctions.a(a.minimumBid()) : "None");
            this.a(g, 612, y, "TOP BID", a.hasBid() ? Auctions.a(a.topBid()) : "-");
            if (a.hasSecondItem()) {
                this.a(g, 709, y, "WORTH", a.totalWorth() > 0L ? Auctions.a(a.totalWorth()) : "-");
            } else {
                this.a(g, 709, y, "WORTH EACH", a.worthEach() > 0L ? Auctions.a(a.worthEach()) : "-");
            }
            if (live) {
                K18.a(g, 806, y + 15, 74, 24, 6, this.a(-15395813), -14474966);
                K18.b(g, "Redo", 843.0f, (float)y + 27.5f, 12.0f, -10593178, K18.c);
            } else {
                boolean busy;
                boolean bl = busy = Auctions.d() != null;
                if (busy) {
                    K18.a(g, 806, y + 15, 74, 24, 6, this.a(-15395813), -14474966);
                    K18.b(g, "Redo", 843.0f, (float)y + 27.5f, 12.0f, -10593178, K18.c);
                } else {
                    this.a(g, 806, y + 15, 74, 24, "Redo", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, () -> Auctions.a(a));
                }
            }
            if (live) {
                K18.a(g, 888, y + 15, 76, 24, 12, this.al);
                K18.b(g, Auctions.c(a.secondsLeft()), 926.0f, (float)y + 27.5f, 12.0f, this.am, K18.c);
            } else if (a.cancelled()) {
                K18.a(g, 888, y + 15, 76, 24, 12, -14020844);
                K18.b(g, "Cancelled", 926.0f, (float)y + 27.5f, 11.5f, -30059, K18.c);
            } else if (a.hasBid()) {
                K18.a(g, 888, y + 15, 76, 24, 12, -15583964);
                K18.b(g, "Sold", 926.0f, (float)y + 27.5f, 12.0f, -12197750, K18.c);
            } else {
                K18.a(g, 888, y + 15, 76, 24, 12, -14409172);
                K18.b(g, "Ended", 926.0f, (float)y + 27.5f, 12.0f, -6513498, K18.c);
            }
            K18.a(g, 972, y + 15, 24, 24, 6, -15461606, -12303794);
            K18.a(g, 60245, 984.0f, (float)(y + 27), 11.0f, -789515);
            this.a(972, y + 15, 24, 24, () -> Auctions.b(a));
            y += 62;
        }
        return y;
    }

    private void a(GuiGraphicsExtractor g, int x, int y, String label, String value) {
        K18.a(g, label, (float)x, (float)(y + 19), 9.5f, -7568235, K18.b);
        K18.a(g, value, (float)x, (float)(y + 36), 13.0f, -789515, K18.c);
    }

    private int e(GuiGraphicsExtractor g, int t) {
        int x;
        boolean full;
        K4.C64 pending = K4.b();
        if (pending != null) {
            return this.a(g, t, pending);
        }
        int head = K18.a(this.ak, -1, 0.05f);
        K18.a(g, 61082, 253.0f, (float)(t + 80), 18.0f, head);
        K18.a(g, "Cape", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Only you can see this cape. It replaces the cape you are wearing.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        List<K4.C63> capes = K4.a();
        boolean bl = full = capes.size() >= 5;
        if (full) {
            K18.a(g, 778, t + 69, 120, 26, 6, this.a(-15395813), -14474966);
            K18.b(g, "Slots full", 838.0f, (float)t + 82.5f, 12.5f, -10593178, K18.c);
        } else {
            this.a(g, 778, t + 69, 120, 26, "Upload Cape", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, K4::i);
        }
        this.a(g, 904, t + 69, 100, 26, "Open Folder", -15461606, -13356484, -789515, () -> {
            K4.h();
            Util.getPlatform().openPath(K4.a);
        });
        String status = K4.l();
        if (!status.isEmpty()) {
            K18.c(g, status, 1004.0f, (float)(t + 108), 11.0f, this.am, K18.b);
        }
        K4.C63 current = K4.f();
        int y = t + 120;
        for (int i = 0; i <= 5; ++i) {
            x = 235 + i * 130;
            if (i == 0) {
                this.a(g, x, y, (K4.C63)null, current == null && !K1.a(K9.i));
                continue;
            }
            if (i - 1 < capes.size()) {
                K4.C63 cape = capes.get(i - 1);
                this.a(g, x, y, cape, current != null && current.a().equals(cape.a()));
                continue;
            }
            this.a(g, x, y);
        }
        int dy = y + 194;
        for (x = 241; x < 1005; x += 10) {
            K18.a(g, x, dy, 5, 1, 0x40FFFFFF);
        }
        int ay = this.f(g, dy + 22);
        for (int x2 = 241; x2 < 1005; x2 += 10) {
            K18.a(g, x2, ay, 5, 1, 0x40FFFFFF);
        }
        return this.g(g, ay + 22);
    }

    private int f(GuiGraphicsExtractor g, int y) {
        K18.b(g, "Animated Capes", 623.0f, (float)(y + 4), 15.0f, -789515, K18.c);
        K18.b(g, "Made for Lethal Client. Other players with the client see them moving too.", 623.0f, (float)(y + 22), 10.5f, -5001030, K18.a);
        int top = y + 40;
        int w = 122;
        int h = 150;
        for (int i = 0; i < K1.b.size(); ++i) {
            K1.C62 d = K1.b.get(i);
            int x = 233 + i * 131;
            boolean selected = d.a().equals(K9.i);
            if (selected) {
                K18.a(g, x - 3, top - 3, w + 6, h + 6, 10, K18.a(this.ak, 0.18f));
                K18.a(g, x - 1, top - 1, w + 2, h + 2, 9, 0, this.ak);
                K18.a(g, x, top, w, h, 8, this.a(-15001054), K18.a(this.ak, 0.6f));
            } else {
                K18.a(g, x, top, w, h, 8, this.a(-15001054));
            }
            K18.a(g, x + 6, top + 6, w - 12, 110, 6, this.a(-15987951));
            Identifier tex = K1.b(d.b());
            if (tex != null) {
                K20.a(g, tex, 128, 64, x + w / 2, top + 61, 36, 58);
            }
            if (selected) {
                K18.a(g, x + w - 15, top + 15, 6.0f, this.ak);
                K18.a(g, x + w - 15, top + 15, 4.8f, -16052716);
                K18.a(g, x + w - 15, top + 15, 3.6f, this.ak);
            }
            int nameColor = selected ? K18.a(this.ak, -1, 0.15f) : -2039834;
            K18.b(g, d.c(), (float)x + (float)w / 2.0f, (float)(top + 134), 12.0f, nameColor, K18.c);
            this.a(x, top, w, h, () -> K4.a(d.a()));
        }
        return top + h + 16;
    }

    private void a(GuiGraphicsExtractor g, int x, int y, K4.C63 cape, boolean selected) {
        int nameColor;
        int w = 122;
        int h = 178;
        if (selected) {
            K18.a(g, x - 3, y - 3, w + 6, h + 6, 10, K18.a(this.ak, 0.18f));
            K18.a(g, x - 1, y - 1, w + 2, h + 2, 9, 0, this.ak);
            K18.a(g, x, y, w, h, 8, this.a(-15001054), K18.a(this.ak, 0.6f));
        } else {
            K18.a(g, x, y, w, h, 8, this.a(-15001054));
        }
        K18.a(g, x + 6, y + 6, w - 12, 110, 6, this.a(-15987951));
        int pcx = x + w / 2;
        int pcy = y + 61;
        if (cape == null) {
            K18.a(g, 60245, (float)pcx, (float)pcy, 30.0f, -11909548);
        } else {
            K20.a(g, cape.b(), cape.c(), cape.d(), pcx, pcy, 36, 58);
        }
        if (selected) {
            K18.a(g, x + w - 15, y + 15, 6.0f, this.ak);
            K18.a(g, x + w - 15, y + 15, 4.8f, -16052716);
            K18.a(g, x + w - 15, y + 15, 3.6f, this.ak);
        }
        int n = nameColor = selected ? K18.a(this.ak, -1, 0.15f) : -2039834;
        if (cape == null) {
            K18.b(g, "Normal cape", (float)pcx, (float)(y + 134), 12.0f, nameColor, K18.c);
            K18.b(g, "Your real cape", (float)pcx, (float)(y + 154), 10.5f, -5001030, K18.a);
            this.a(x, y, w, h, () -> K4.a(""));
        } else if (this.bj == cape) {
            this.a(g, this.bk, x + 6, y + 122, w - 12, 24, "Name");
            this.a(g, x + 6, y + 150, w - 12, 22, "Save", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, this::m);
        } else {
            String label = K20.a(cape.a().replaceAll("(?i)\\.png$", ""), w - 16, 12.0f, K18.c);
            K18.b(g, label, (float)pcx, (float)(y + 134), 12.0f, nameColor, K18.c);
            int bw = (w - 18) / 2;
            K18.a(g, x + 6, y + 148, bw, 24, 6, -15461606, -13356484);
            K18.a(g, 60164, (float)(x + 6) + (float)bw / 2.0f, (float)(y + 160), 13.0f, this.am);
            this.a(x + 6, y + 148, bw, 24, () -> {
                this.bj = cape;
                this.bk.b = cape.a().replaceAll("(?i)\\.png$", "");
                this.bk.c = true;
                this.aM = this.bk;
            });
            K18.a(g, x + 12 + bw, y + 148, bw, 24, 6, -14020844, -10871256);
            K18.a(g, 60225, (float)(x + 12 + bw) + (float)bw / 2.0f, (float)(y + 160), 13.0f, -30059);
            this.a(x + 12 + bw, y + 148, bw, 24, () -> K4.a(cape));
            this.a(x, y, w, 140, () -> K4.a(cape.a()));
        }
    }

    private void a(GuiGraphicsExtractor g, int x, int y) {
        int i;
        int w = 122;
        int h = 178;
        int dash = K18.a(-1, 0.18f);
        for (i = 6; i < w - 6; i += 8) {
            K18.a(g, x + i, y, 4, 1, dash);
            K18.a(g, x + i, y + h - 1, 4, 1, dash);
        }
        for (i = 6; i < h - 6; i += 8) {
            K18.a(g, x, y + i, 1, 4, dash);
            K18.a(g, x + w - 1, y + i, 1, 4, dash);
        }
        K18.a(g, 60231, (float)x + (float)w / 2.0f, (float)(y + 72), 22.0f, -9541000);
        K18.b(g, "Empty slot", (float)x + (float)w / 2.0f, (float)(y + 104), 11.5f, -7568235, K18.b);
        K18.b(g, "Click to upload", (float)x + (float)w / 2.0f, (float)(y + 120), 10.0f, -9541000, K18.a);
        this.a(x, y, w, h, K4::i);
    }

    private void m() {
        if (this.bj == null || K4.a(this.bj, this.bk.b)) {
            this.bj = null;
            this.aM = null;
        }
    }

    private int g(GuiGraphicsExtractor g, int y) {
        int i;
        K18.b(g, "Auction Cape", 623.0f, (float)(y + 4), 15.0f, -789515, K18.c);
        K18.b(g, "Wear a live timer on your back during auctions. Your chosen cape comes back afterwards.", 623.0f, (float)(y + 22), 10.5f, -5001030, K18.a);
        int cx = 333;
        int cy = y + 38;
        int cw = 580;
        int ch = 150;
        float tm = (float)(System.currentTimeMillis() % 100000L) / 1000.0f;
        K18.a(g, cx - 3, cy - 3, cw + 6, ch + 6, 16, K18.a(this.ak, 0.12f + 0.06f * (float)Math.sin(tm * 2.0f)));
        K18.a(g, cx, cy, cw, ch, 14, this.a(K18.a(-16053744, this.ak, 0.1f)), K18.a(this.ak, 0.55f));
        g.enableScissor(cx + 1, Math.max(cy + 1, 54), cx + cw - 1, Math.min(cy + ch - 1, 508));
        for (i = 0; i < 6; ++i) {
            float bx = (float)cx + (float)cw * (0.15f + 0.7f * (0.5f + 0.5f * (float)Math.sin(tm * (0.35f + (float)i * 0.09f) + (float)i * 1.7f)));
            float by = (float)cy + (float)ch * (0.5f + 0.42f * (float)Math.sin(tm * (0.5f + (float)i * 0.07f) + (float)i * 2.3f));
            float r = 38 + i % 3 * 12;
            int col = i % 2 == 0 ? this.ak : K18.a(this.ak, -1, 0.35f);
            K18.a(g, bx, by, r, K18.a(col, 0.1f));
            K18.a(g, bx, by, r * 0.55f, K18.a(col, 0.1f));
        }
        for (i = -ch; i < cw; i += 26) {
            int sx = cx + i + (int)(tm * 18.0f % 26.0f);
            for (int k = 0; k < ch; k += 2) {
                K18.a(g, sx + k, cy + k, 2, 2, 0xDFFFFFF);
            }
        }
        g.disableScissor();
        Auctions.C66 live = Auctions.c();
        K2.a(live != null && !live.cancelled() ? live : null);
        K18.a(g, cx + 22, cy + 16, 84, 118, 10, -1442446070);
        K20.a(g, K2.a, 512, 256, cx + 64, cy + 75, 64, 102, true);
        K18.a(g, "Live timer cape", (float)(cx + 128), (float)(cy + 30), 14.0f, -789515, K18.c);
        K18.a(g, "Switches on by itself when an auction starts and", (float)(cx + 128), (float)(cy + 52), 11.0f, -2698530, K18.a);
        K18.a(g, "shows the time left, the top bid and a progress bar.", (float)(cx + 128), (float)(cy + 68), 11.0f, -2698530, K18.a);
        K18.a(g, "When nothing is being auctioned you keep your cape.", (float)(cx + 128), (float)(cy + 84), 11.0f, -2698530, K18.a);
        K18.a(g, K9.k ? "Enabled" : "Disabled", (float)(cx + 128), (float)(cy + 118), 12.5f, K9.k ? this.am : -6513498, K18.c);
        this.a(g, cx + cw - 58, cy + 118, K9.k, () -> {
            K9.k = !K9.k;
            K9.b();
        });
        return cy + ch + 16;
    }

    private static void a(GuiGraphicsExtractor g, Identifier tex, int texW, int texH, int cx, int cy, int w, int h) {
        K20.a(g, tex, texW, texH, cx, cy, w, h, false);
    }

    private static void a(GuiGraphicsExtractor g, Identifier tex, int texW, int texH, int cx, int cy, int w, int h, boolean single) {
        float sx = (float)texW / 64.0f;
        float sy = (float)texH / 32.0f;
        int rw = Math.round(10.0f * sx);
        int rh = Math.round(16.0f * sy);
        if (single) {
            g.blit(RenderPipelines.GUI_TEXTURED, tex, cx - w / 2, cy - h / 2, sx, sy, w, h, rw, rh, texW, texH);
        } else {
            g.blit(RenderPipelines.GUI_TEXTURED, tex, cx - w - 3, cy - h / 2, sx, sy, w, h, rw, rh, texW, texH);
            g.blit(RenderPipelines.GUI_TEXTURED, tex, cx + 3, cy - h / 2, 12.0f * sx, sy, w, h, rw, rh, texW, texH);
        }
    }

    private int a(GuiGraphicsExtractor g, int t, K4.C64 p) {
        if (this.bv != p) {
            this.bv = p;
            this.bl.b = p.b;
            this.bl.c = false;
        }
        int head = K18.a(this.ak, -1, 0.05f);
        K18.a(g, 61082, 253.0f, (float)(t + 80), 18.0f, head);
        K18.a(g, "Pick your cape area", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Drag the frame to choose which part of the picture goes on your cape.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        int bx = 241;
        int by = t + 112;
        int bw = 500;
        int bh = 360;
        this.bC = by;
        K18.a(g, bx, by, bw, bh, 10, this.a(-15987951), -14014925);
        int iw = p.a.getWidth();
        int ih = p.a.getHeight();
        this.bB = Math.min((float)(bw - 24) / (float)iw, (float)(bh - 24) / (float)ih);
        int dw = Math.round((float)iw * this.bB);
        int dh = Math.round((float)ih * this.bB);
        int ix = bx + (bw - dw) / 2;
        int iy = by + (bh - dh) / 2;
        g.blit(RenderPipelines.GUI_TEXTURED, p.a(), ix, iy, 0.0f, 0.0f, dw, dh, iw, ih, iw, ih);
        int fx = ix + Math.round((float)p.e * this.bB);
        int fy = iy + Math.round((float)p.f * this.bB);
        int fw = Math.round((float)p.c * this.bB);
        int fh = Math.round((float)p.d * this.bB);
        int shade = -1342177280;
        K18.a(g, ix, iy, dw, fy - iy, shade);
        K18.a(g, ix, fy + fh, dw, iy + dh - fy - fh, shade);
        K18.a(g, ix, fy, fx - ix, fh, shade);
        K18.a(g, fx + fw, fy, ix + dw - fx - fw, fh, shade);
        K18.a(g, fx - 1, fy - 1, fw + 2, fh + 2, 3, 0, this.ak);
        K18.a(g, fx, fy, fw, fh, 2, 0, K18.a(-1, 0.5f));
        if (p.c < iw && fw > 40) {
            K18.a(g, 60000, (float)(fx + 10), (float)fy + (float)fh / 2.0f, 14.0f, -1);
            K18.a(g, 60001, (float)(fx + fw - 10), (float)fy + (float)fh / 2.0f, 14.0f, -1);
        }
        this.a(ix, iy, dw, dh, () -> {
            this.bw = true;
            this.bx = this.aU;
            this.by = this.aV;
            this.bz = p.e;
            this.bA = p.f;
        });
        int px = 757;
        K18.a(g, "Preview", (float)px, (float)(t + 122), 12.5f, -1842200, K18.b);
        K18.a(g, px, t + 134, 248, 186, 10, this.a(-15987951));
        int pw = 96;
        int ph = Math.round((float)pw / 0.625f);
        g.blit(RenderPipelines.GUI_TEXTURED, p.a(), px + 124 - pw / 2, t + 227 - ph / 2, (float)p.e, (float)p.f, pw, ph, p.c, p.d, iw, ih);
        K18.a(g, "Name", (float)px, (float)(t + 332), 12.5f, -1842200, K18.b);
        this.a(g, this.bl, px, t + 342, 248, 28, "Cape name");
        K18.a(g, "Zoom", (float)px, (float)(t + 386), 12.5f, -1842200, K18.b);
        K18.c(g, String.format(Locale.ROOT, "%.1fx", Float.valueOf(p.g)), (float)(px + 248), (float)(t + 386), 12.0f, -3947572, K18.b);
        this.a(g, px + 52, t + 386, 150, (p.g - 1.0f) / 4.0f, (Float f) -> p.a(1.0f + f.floatValue() * 4.0f));
        this.a(g, px, t + 404, 248, 28, "Save Cape", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, () -> {
            K4.b().b = this.bl.b.isBlank() ? K4.b().b : this.bl.b;
            K4.j();
            this.aM = null;
        });
        this.a(g, px, t + 438, 248, 28, "Cancel", this.a(-15395813), -13356484, -789515, () -> {
            K4.k();
            this.aM = null;
        });
        return t + 480;
    }

    private void a(int x, int cy, int w, float frac, Consumer<Float> set) {
        this.a(this.n(), x, cy, w, frac, set);
    }

    private void a(GuiGraphicsExtractor g, int x, int cy, int w, float frac, Consumer<Float> set) {
        this.a(g, x, cy, w, frac);
        this.a(x - 6, cy - 9, w + 12, 18, () -> {
            this.bD = new C83(x, w, set);
            set.accept(Float.valueOf(Math.max(0.0f, Math.min(1.0f, (this.aU - (float)x) / (float)w))));
        });
    }

    private GuiGraphicsExtractor n() {
        return this.bE;
    }

    private int h(GuiGraphicsExtractor g, int t) {
        this.bE = g;
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        K18.a(g, 61201, 253.0f, (float)(t + 80), 17.0f, head);
        K18.a(g, "Scoreboard", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Change the size, corners and background of the scoreboard on the right of your screen.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        this.a(g, 912, t + 69, 88, 26, "Reset", -15461606, -13356484, -789515, () -> {
            K9.aS = 1.0f;
            K9.aT = false;
            K9.aX = 0;
            K9.aY = 0.8f;
            K9.aZ = 0.45f;
            K9.b();
        });
        int x0 = 235;
        int w0 = 500;
        int y = t + 116;
        K18.a(g, x0, y, w0, 64, 12, cardFill, cardBorder);
        K18.a(g, "DonutSMP scoreboard", (float)(x0 + 18), (float)(y + 22), 13.0f, -789515, K18.c);
        K18.a(g, "Clean DonutSMP-style board: gradient title, no name, real region + ping", (float)(x0 + 18), (float)(y + 42), 10.5f, -5001030, K18.a);
        this.a(g, x0 + w0 - 52, y + 32, K9.aV, () -> {
            K9.aV = !K9.aV;
            K9.b();
        });
        K18.a(g, x0, y += 76, w0, 64, 12, cardFill, cardBorder);
        K18.a(g, "Size", (float)(x0 + 18), (float)(y + 22), 13.0f, -789515, K18.c);
        K18.a(g, "Make it bigger or smaller", (float)(x0 + 18), (float)(y + 42), 10.5f, -5001030, K18.a);
        K18.c(g, Math.round(K9.aS * 100.0f) + "%", (float)(x0 + 260), (float)(y + 32), 12.0f, -3947572, K18.b);
        this.a(x0 + 276, y + 32, 200, K9.aS - 0.5f, (Float f) -> {
            K9.aS = (float)Math.round((0.5f + f.floatValue()) * 20.0f) / 20.0f;
        });
        K18.a(g, x0, y += 76, w0, 64, 12, cardFill, cardBorder);
        K18.a(g, "Rounded corners", (float)(x0 + 18), (float)(y + 22), 13.0f, -789515, K18.c);
        K18.a(g, "Smooth corners instead of a square box", (float)(x0 + 18), (float)(y + 42), 10.5f, -5001030, K18.a);
        this.a(g, x0 + w0 - 52, y + 32, K9.aT, () -> {
            K9.aT = !K9.aT;
            K9.b();
        });
        K18.a(g, x0, y += 76, w0, 64, 12, cardFill, cardBorder);
        K18.a(g, "Player head", (float)(x0 + 18), (float)(y + 22), 13.0f, -789515, K18.c);
        K18.a(g, "Show your head next to the name at the top", (float)(x0 + 18), (float)(y + 42), 10.5f, -5001030, K18.a);
        this.a(g, x0 + w0 - 52, y + 32, K9.aU, () -> {
            K9.aU = !K9.aU;
            K9.b();
        });
        boolean custom = K9.aX == 2;
        int bh = custom ? 168 : 96;
        K18.a(g, x0, y += 76, w0, bh, 12, cardFill, cardBorder);
        K18.a(g, "Background", (float)(x0 + 18), (float)(y + 22), 13.0f, -789515, K18.c);
        int segX = x0 + 18;
        int segY = y + 40;
        int segW = w0 - 36;
        int opt = (segW - 6) / 4;
        K18.a(g, segX, segY, segW, 32, 8, -15987951);
        int i = 0;
        while (i < 4) {
            boolean on;
            int ox = segX + 3 + i * opt;
            boolean bl = on = K9.aX == i;
            if (on) {
                K18.a(g, ox, segY + 3, opt, 26, 6, this.al);
            }
            K18.b(g, K29.a[i], (float)ox + (float)opt / 2.0f, (float)segY + 16.5f, 12.0f, on ? this.am : -3552560, K18.c);
            int which = i++;
            this.a(ox, segY + 3, opt, 26, () -> {
                K9.aX = which;
                K9.b();
            });
        }
        if (custom) {
            K18.a(g, "Colour", (float)(x0 + 18), (float)(y + 96), 12.0f, -1842200, K18.b);
            int hx = x0 + 120;
            int hw = w0 - 138;
            for (int i2 = 0; i2 < hw; ++i2) {
                K18.a(g, hx + i2, y + 91, 1, 10, 0xFF000000 | Color.HSBtoRGB((float)i2 / (float)hw, 0.75f, 0.85f));
            }
            int kx = hx + Math.round(K9.aY * (float)hw);
            K18.a(g, kx, y + 96, 7.0f, -1);
            K18.a(g, kx, y + 96, 5.0f, 0xFF000000 | Color.HSBtoRGB(K9.aY, 0.75f, 0.85f));
            this.a(hx - 6, y + 87, hw + 12, 18, () -> {
                this.bD = new C83(hx, hw, f -> {
                    K9.aY = f.floatValue();
                });
                K9.aY = Math.max(0.0f, Math.min(1.0f, (this.aU - (float)hx) / (float)hw));
            });
            K18.a(g, "Opacity", (float)(x0 + 18), (float)(y + 132), 12.0f, -1842200, K18.b);
            K18.c(g, Math.round(K9.aZ * 100.0f) + "%", (float)(x0 + w0 - 18), (float)(y + 132), 12.0f, -3947572, K18.b);
            this.a(x0 + 120, y + 132, w0 - 190, K9.aZ, (Float f) -> {
                K9.aZ = (float)Math.round(f.floatValue() * 100.0f) / 100.0f;
            });
        }
        int px = 751;
        int pw = 254;
        int ph = 300;
        int py = t + 116;
        K18.a(g, px, py, pw, ph, 12, this.a(-15987951), cardBorder);
        K18.a(g, "Preview", (float)(px + 14), (float)(py + 18), 12.0f, -1842200, K18.b);
        this.d(g, px + pw / 2, py + ph / 2 + 12);
        return Math.max(y + bh, py + ph) + 12;
    }

    private int i(GuiGraphicsExtractor g, int t) {
        boolean on;
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        int green = -12200829;
        int red = -30107;
        if (this.aD.b.isEmpty() && !K9.s.isEmpty() && this.aM != this.aD) {
            this.aD.b = K9.s;
        }
        if (!this.aD.b.equals(K9.s)) {
            K9.s = this.aD.b;
            K9.b();
        }
        if (this.hsField.b.isEmpty() && !K9.hideSmallStr.isEmpty() && this.aM != this.hsField) {
            this.hsField.b = K9.hideSmallStr;
        }
        if (!this.hsField.b.equals(K9.hideSmallStr)) {
            K9.hideSmallStr = this.hsField.b;
            K9.b();
        }
        long hideThr = K9.hideSmall && !K9.hideSmallStr.isBlank() ? Math.max(0L, Auctions.e(K9.hideSmallStr)) : 0L;
        List<Transactions.C69> all = Transactions.a();
        long min = this.aD.b.isBlank() ? 0L : Math.max(0L, Auctions.e(this.aD.b));
        String q = this.aE.b.trim().toLowerCase(Locale.ROOT);
        ArrayList<Transactions.C69> shown = new ArrayList<Transactions.C69>();
        long received = 0L;
        long sent = 0L;
        long taxTotal = 0L;
        for (Transactions.C69 tx : all) {
            if (tx.amount() < min || hideThr > 0L && tx.amount() <= hideThr || aF == 1 && !tx.received() || aF == 2 && tx.received() || !q.isEmpty() && !tx.player().toLowerCase(Locale.ROOT).contains(q)) continue;
            shown.add(tx);
            taxTotal += tx.tax();
            if (tx.received()) {
                received += tx.amount();
                continue;
            }
            sent += tx.amount();
        }
        K18.b(g, K22.a(61940), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Transactions", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        int bx = Math.round(272.0f + K18.a("Transactions", 13.0f, K18.c) + 10.0f);
        String count = Integer.toString(shown.size());
        int bw = Math.max(26, Math.round(K18.a(count, 11.5f, K18.c) + 16.0f));
        K18.a(g, bx, t + 66, bw, 18, 9, this.al);
        K18.b(g, count, (float)bx + (float)bw / 2.0f, (float)(t + 75), 11.5f, -789515, K18.c);
        K18.a(g, "Money you got and sent in chat. Set a minimum to only see the big ones.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        this.a(g, 892, t + 69, 108, 26, "Clear History", -15461606, -13356484, all.isEmpty() ? -9541000 : -789515, all.isEmpty() ? null : Transactions::e);
        int y = t + 110;
        int cw = 182;
        String[] labels = new String[]{"RECEIVED", "SENT", "TAXES"};
        String[] values = new String[]{"+" + Auctions.a(received), "-" + Auctions.a(sent), Auctions.a(taxTotal)};
        int[] colors = new int[]{-12200829, -30107, 0xFFFFD24A};
        for (int i = 0; i < 3; ++i) {
            int x = 241 + i * (cw + 12);
            K18.a(g, x, y, cw, 54, 10, cardFill, cardBorder);
            K18.a(g, labels[i], (float)(x + 16), (float)(y + 19), 9.5f, -7568235, K18.b);
            K18.a(g, values[i], (float)(x + 16), (float)(y + 38), 15.0f, colors[i], K18.c);
        }
        long[] session = Transactions.d();
        long profit = session[0] - session[1];
        int pc = profit >= 0L ? green : -42401;
        int sx = 241 + 3 * (cw + 12);
        K18.a(g, sx, y, cw, 54, 10, cardFill, K18.a(pc, 0.45f));
        K18.a(g, "SESSION", (float)(sx + 16), (float)(y + 19), 9.5f, -7568235, K18.b);
        K18.a(g, (profit >= 0L ? "+" : "-") + Auctions.a(Math.abs(profit)), (float)(sx + 16), (float)(y + 38), 15.0f, pc, K18.c);
        this.a(g, sx + cw - 64, y + 15, 54, 24, "Reset", this.a(-15395813), -13356484, -789515, Transactions::c);
        y += 66;
        this.moneyGraph(g, all, hideThr, 241, y, 765, 118, cardFill, cardBorder);
        y += 130;
        K18.a(g, 241, y, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Profit display", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Shows this session's profit on screen with your head. Red when you're down.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        K18.a(g, "Win streak", 640.0f, (float)(y + 25), 11.0f, -3947581, K18.b);
        this.a(g, 724, y + 25, K9.winStreakOn, () -> {
            K9.winStreakOn = !K9.winStreakOn;
            K9.b();
        });
        this.a(g, 806, y + 13, 110, 24, "Edit position", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, () -> {
            K9.t = true;
            K9.b();
            this.minecraft.gui.setScreen((Screen)new K19(this, K27.d));
        });
        this.a(g, 960, y + 25, K9.t, () -> {
            K9.t = !K9.t;
            K9.b();
        });
        y += 62;
        K18.a(g, 241, y, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Hide small payments", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Any payment at or below this is ignored - not shown, counted or saved.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        K18.a(g, "$", 716.0f, (float)(y + 20), 12.0f, -5001030, K18.c);
        this.a(g, this.hsField, 728, y + 10, 150, 30, "e.g. 1m");
        this.a(g, 960, y + 25, K9.hideSmall, () -> {
            K9.hideSmall = !K9.hideSmall;
            K9.b();
        });
        K18.a(g, "Minimum", 241.0f, (float)((y += 66) + 15), 11.5f, -1842200, K18.b);
        this.a(g, this.aD, 300, y, 118, 30, "Any, e.g. 5m");
        String[][] quick = new String[][]{{"Any", ""}, {"100k+", "100k"}, {"1m+", "1m"}, {"5m+", "5m"}, {"10m+", "10m"}};
        int qx = 426;
        for (String[] option : quick) {
            int w = Math.round(K18.a(option[0], 11.5f, K18.b) + 20.0f);
            on = this.aD.b.equalsIgnoreCase(option[1]);
            K18.a(g, qx, y + 3, w, 24, 12, on ? this.al : this.a(-15395813), on ? this.ak : -13356484);
            K18.b(g, option[0], (float)qx + (float)w / 2.0f, (float)(y + 15), 11.5f, on ? -1 : -3947581, K18.b);
            this.a(qx, y + 3, w, 24, () -> {
                this.aD.b = option[1];
                this.aM = null;
            });
            qx += w + 6;
        }
        String[] types = new String[]{"All", "Received", "Sent"};
        int tx0 = 718;
        int i = 0;
        while (i < 3) {
            int w = 62;
            int x = tx0 + i * w;
            on = aF == i;
            K18.a(g, x, y + 3, w - 2, 24, 7, on ? this.al : this.a(-15395813));
            K18.b(g, types[i], (float)x + (float)(w - 2) / 2.0f, (float)(y + 15), 11.5f, on ? -1 : -3947581, K18.b);
            int pick = i++;
            this.a(x, y + 3, w - 2, 24, () -> {
                aF = pick;
            });
        }
        this.a(g, this.aE, 906, y, 100, 30, "Player");
        y += 42;
        if (shown.isEmpty()) {
            K18.a(g, 241, y, 765, 110, 10, this.a(-15789287), -14673364);
            String msg = all.isEmpty() ? "No transactions yet" : "Nothing matches these filters";
            String sub = all.isEmpty() ? "When someone pays you, or you pay someone, it shows up here." : "Lower the minimum or pick All.";
            K18.b(g, msg, 623.5f, (float)(y + 45), 12.5f, -789515, K18.c);
            K18.b(g, sub, 623.5f, (float)(y + 65), 11.5f, -5001030, K18.a);
            return y + 122;
        }
        long now = System.currentTimeMillis();
        for (Transactions.C69 tx : shown) {
            if (y + 44 >= 40 && y <= 520) {
                int c = tx.received() ? green : red;
                K18.a(g, 241, y, 765, 44, 9, this.a(-15724264), -15002078);
                K18.a(g, 265.0f, (float)y + 22.0f, 12.0f, K18.a(c, 0.16f));
                K18.b(g, K22.a(tx.received() ? 59923 : 59940), 265.0f, (float)y + 22.5f, 14.0f, c, K22.a);
                K18.a(g, tx.player(), 287.0f, (float)(y + 16), 12.5f, -789515, K18.c);
                K18.a(g, (tx.received() ? "Paid you" : "You paid") + "  \u00b7  " + K20.a(now - tx.at()), 287.0f, (float)(y + 31), 10.5f, -5001030, K18.a);
                String amount = (tx.received() ? "+" : "-") + Auctions.a(tx.amount());
                K18.c(g, amount, 992.0f, (float)(y + 17), 14.0f, c, K18.c);
                K18.c(g, String.format(Locale.ROOT, "%,d", tx.amount()), 992.0f, (float)(y + 32), 10.0f, -7568235, K18.a);
            }
            y += 50;
        }
        return y;
    }

    private void moneyGraph(GuiGraphicsExtractor g, List<Transactions.C69> all, long hideThr, int x, int y, int w, int h, int cardFill, int cardBorder) {
        K18.a(g, x, y, w, h, 10, cardFill, cardBorder);
        K18.a(g, "MONEY THIS SESSION", (float)(x + 16), (float)(y + 18), 9.5f, -7568235, K18.b);
        long start = Transactions.b();
        long now = System.currentTimeMillis();
        ArrayList<Transactions.C69> chrono = new ArrayList<Transactions.C69>();
        for (Transactions.C69 tx : all) {
            if (tx.at() < start || hideThr > 0L && tx.amount() <= hideThr) continue;
            chrono.add(tx);
        }
        java.util.Collections.reverse(chrono);
        int px = x + 16;
        int pw = w - 32;
        int pyTop = y + 34;
        int ph = h - 50;
        long span = Math.max(1L, now - start);
        long cum = 0L;
        long minV = 0L;
        long maxV = 0L;
        ArrayList<long[]> pts = new ArrayList<long[]>();
        pts.add(new long[]{start, 0L});
        for (Transactions.C69 tx : chrono) {
            cum += tx.received() ? tx.amount() : -tx.amount();
            pts.add(new long[]{tx.at(), cum});
            if (cum < minV) minV = cum;
            if (cum > maxV) maxV = cum;
        }
        pts.add(new long[]{now, cum});
        long pad = Math.max(1L, (maxV - minV) / 8L);
        long lo = minV - pad;
        long hi = maxV + pad;
        long range = Math.max(1L, hi - lo);
        int zeroY = pyTop + ph - (int)((0L - lo) * (long)ph / range);
        int color = cum >= 0L ? -12200829 : -42401;
        int[] colY = new int[pw + 1];
        int pi = 0;
        for (int c = 0; c <= pw; ++c) {
            long tt = start + (long)c * span / pw;
            while (pi + 1 < pts.size() && pts.get(pi + 1)[0] <= tt) {
                ++pi;
            }
            long v = pts.get(pi)[1];
            colY[c] = pyTop + ph - (int)((v - lo) * (long)ph / range);
        }
        int fillCol = K18.a(color, 0.13f);
        for (int c = 0; c <= pw; ++c) {
            int top = Math.min(colY[c], zeroY);
            int bot = Math.max(colY[c], zeroY);
            if (bot > top) {
                K18.a(g, px + c, top, 1, bot - top, fillCol);
            }
        }
        K18.a(g, px, zeroY, pw, 1, this.a(-14804444, 0.6f));
        for (int c = 1; c <= pw; ++c) {
            K20.line(g, px + c - 1, colY[c - 1], px + c, colY[c], 2, color);
        }
        String val = (cum >= 0L ? "+" : "-") + Auctions.a(Math.abs(cum));
        K18.c(g, val, (float)(x + w - 16), (float)(y + 18), 12.0f, color, K18.c);
        float mx = this.aU;
        float my = this.aV;
        if (mx >= (float)px && mx <= (float)(px + pw) && my >= (float)pyTop && my <= (float)(pyTop + ph)) {
            int c = Math.max(0, Math.min(pw, (int)(mx - (float)px)));
            long tt = start + (long)c * span / pw;
            int hpi = 0;
            while (hpi + 1 < pts.size() && pts.get(hpi + 1)[0] <= tt) {
                ++hpi;
            }
            long hv = pts.get(hpi)[1];
            int hy = colY[c];
            K18.a(g, px + c, pyTop, 1, ph, this.a(-1, 0.22f));
            K18.a(g, (float)(px + c), (float)hy, 3.2f, color);
            String tv = (hv >= 0L ? "+" : "-") + Auctions.a(Math.abs(hv));
            String tlabel = K20.a(now - tt);
            int tipw = Math.max(Math.round(K18.a(tv, 10.5f, K18.c)), Math.round(K18.a(tlabel, 9.0f, K18.a))) + 16;
            int txx = Math.min(px + c + 10, px + pw - tipw);
            int tyy = Math.max(pyTop, hy - 36);
            K18.a(g, txx, tyy, tipw, 32, 6, this.a(-15724264), this.ak);
            K18.a(g, tv, (float)(txx + 8), (float)(tyy + 13), 10.5f, color, K18.c);
            K18.a(g, tlabel, (float)(txx + 8), (float)(tyy + 25), 9.0f, -7568235, K18.a);
        }
    }

    private static void line(GuiGraphicsExtractor g, int x1, int y1, int x2, int y2, int thick, int color) {
        int dx = x2 - x1;
        int dy = y2 - y1;
        int steps = Math.max(Math.abs(dx), Math.abs(dy));
        if (steps == 0) {
            K18.a(g, x1, y1, thick, thick, color);
            return;
        }
        for (int i = 0; i <= steps; ++i) {
            int qx = x1 + dx * i / steps;
            int qy = y1 + dy * i / steps;
            K18.a(g, qx, qy, thick, thick, color);
        }
    }

    private static String a(long ms) {
        long s = ms / 1000L;
        if (s < 60L) {
            return "just now";
        }
        if (s < 3600L) {
            return s / 60L + " min ago";
        }
        if (s < 86400L) {
            return s / 3600L + " h ago";
        }
        return s / 86400L + (s < 172800L ? " day ago" : " days ago");
    }

    private int j(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        K18.a(g, 60156, 253.0f, (float)(t + 80), 17.0f, head);
        K18.a(g, "Music", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Show your Spotify / system song with synced lyrics and a top ticker.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        if (K9.U) {
            com.lethalauction.m.K48.c();
        }
        int y = t + 116;
        // Enable music
        K18.a(g, 241, y, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Enable music", 257.0f, (float)(y + 20), 12.5f, -789515, K18.c);
        K18.a(g, "Reads your current Windows now-playing (Spotify, Apple Music, etc.).", 257.0f, (float)(y + 37), 10.0f, -5001030, K18.a);
        this.a(g, 962, y + 25, K9.U, () -> {
            K9.U = !K9.U;
            if (K9.U) {
                com.lethalauction.m.K48.c();
            }
            K9.b();
        });
        y += 62;
        // Sky lyrics
        K18.a(g, 241, y, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Sky lyrics", 257.0f, (float)(y + 20), 12.5f, -789515, K18.c);
        K18.a(g, "Float the lyric words out into the world around you.", 257.0f, (float)(y + 37), 10.0f, -5001030, K18.a);
        this.a(g, 962, y + 25, K9.ay, () -> {
            K9.ay = !K9.ay;
            K9.b();
        });
        y += 62;
        return y + 6;
    }

    private int k(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        this.d();
        K18.b(g, K22.a(60206), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Giveaways", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Viewers type !join in your stream chat to enter, then a game picks the winner.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        int y = t + 116;
        y = this.chatBoxSection(g, y, cardFill, cardBorder);
        K18.a(g, "Giveaway", 253.0f, (float)(y + 4), 12.0f, -789515, K18.c);
        K18.a(g, "A game picks one winner from everyone who typed !join.", 340.0f, (float)(y + 4), 10.0f, -5001030, K18.b);
        y += 22;
        y = this.b(g, y, cardFill, cardBorder);
        return y + 6;
    }

    // Connect your channels so viewers can type !join (chat box removed for now).
    private int chatBoxSection(GuiGraphicsExtractor g, int y, int cardFill, int cardBorder) {
        int muted = -5001030;
        int h = 92;
        K18.a(g, 241, y, 765, h, 10, cardFill, cardBorder);
        K18.a(g, "Your channels", 257.0f, (float)(y + 24), 12.5f, -789515, K18.c);
        K18.a(g, "Connect Twitch + YouTube so viewers can type !join.", 384.0f, (float)(y + 24), 10.0f, muted, K18.b);
        // connect row: handle fields + status dots + button
        K20.b(g, 265.0f, (float)(y + 56), 13.0f, 1.0f);
        this.a(g, this.bn, 283, y + 46, 250, 24, "your_twitch_username");
        K18.a(g, 545.0f, (float)(y + 57), 3.0f, lsDot(K77.twitchState()));
        K20.a(g, 562.0f, (float)(y + 56), 13.0f, 1.0f);
        this.a(g, this.bo, 580, y + 46, 250, 24, "@handle or channel");
        K18.a(g, 842.0f, (float)(y + 57), 3.0f, lsDot(K77.youtubeState()));
        boolean run = K77.running();
        this.a(g, 856, y + 44, 146, 28, run ? "Reconnect" : "Connect", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, () -> {
            this.d();
            K77.connect();
        });
        return y + h + 12;
    }

    private int a(GuiGraphicsExtractor g, int y, int cardFill, int cardBorder) {
        K18.a(g, 241, y, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Show chat on screen", 257.0f, (float)(y + 20), 12.5f, -789515, K18.c);
        K18.a(g, "Merges your Twitch, YouTube and TikTok chat into one on-screen overlay.", 257.0f, (float)(y + 37), 10.0f, -5001030, K18.a);
        this.b(g, 918, y + 25);
        this.a(g, 962, y + 25, K9.ab, () -> {
            K9.ab = !K9.ab;
            K9.ac = true;
            K9.b();
        });
        int ch = 128;
        K18.a(g, 241, y += 62, 765, ch, 10, cardFill, cardBorder);
        K18.a(g, "Your channels", 257.0f, (float)(y + 22), 12.5f, -789515, K18.c);
        K18.a(g, "Enter your handle for each platform you stream on \u2014 leave one blank to skip it.", 368.0f, (float)(y + 22), 10.0f, -5001030, K18.b);
        int ry = y + 38;
        K20.b(g, 270.0f, (float)(ry + 14), 15.0f, 1.0f);
        K18.a(g, "Twitch", 288.0f, (float)(ry + 14), 11.0f, -789515, K18.b);
        this.a(g, this.bn, 366, ry + 2, 634, 26, "your_twitch_username");
        K20.a(g, 270.0f, (float)((ry += 30) + 14), 15.0f, 1.0f);
        K18.a(g, "YouTube", 288.0f, (float)(ry + 14), 11.0f, -789515, K18.b);
        this.a(g, this.bo, 366, ry + 2, 634, 26, "@handle or channel ID");
        K20.c(g, 270.0f, (ry += 30) + 14, 15.0f, 1.0f);
        K18.a(g, "TikTok", 288.0f, (float)(ry + 14), 11.0f, -789515, K18.b);
        this.a(g, this.bp, 366, ry + 2, 634, 26, "your_tiktok_username");
        K18.a(g, 241, y += ch + 12, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Overlay", 257.0f, (float)(y + 20), 12.5f, -789515, K18.c);
        K18.a(g, "Chat lines shown", 257.0f, (float)(y + 37), 10.0f, -5001030, K18.a);
        int[] lines = new int[]{4, 6, 8};
        for (int i = 0; i < lines.length; ++i) {
            int fl = lines[i];
            this.a(g, 470 + i * 50, y + 12, 44, K9.ak == fl, Integer.toString(fl), () -> {
                K9.ak = fl;
                K9.b();
            });
        }
        K18.a(g, "Show on screen", 596.0f, (float)(y + 25), 10.0f, -789515, K18.a);
        this.a(g, 724, y + 17, K9.bj, () -> {
            K9.bj = !K9.bj;
            K9.b();
        });
        this.a(g, 884, y + 12, 118, 26, "Move chat box", this.a(-15395813), -13356484, -789515, () -> {
            K9.ac = true;
            K9.ab = true;
            K9.bj = true;
            K9.b();
            this.minecraft.gui.setScreen((Screen)new K19(this, K59.Z));
        });
        return y += 62;
    }

    private int b(GuiGraphicsExtractor g, int y, int cardFill, int cardBorder) {
        K9.bh = this.prizeField.b;
        K18.a(g, 241, y, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Prize", 257.0f, (float)(y + 20), 12.5f, -789515, K18.c);
        K18.a(g, "Pick an item icon, then type the amount.", 257.0f, (float)(y + 37), 10.0f, -5001030, K18.a);
        // item "emoji" slot — click to pick any Minecraft item
        int sx = 520;
        int sy = y + 11;
        K18.a(g, sx, sy, 28, 28, 6, this.a(-15395813), this.pk ? this.ak : -13356484);
        if (K9.bi != null && !K9.bi.isEmpty()) {
            this.a(g, (float)(sx + 14), (float)(sy + 14), 18.0f, K9.bi);
        } else {
            K18.b(g, "+", (float)(sx + 14), (float)(sy + 8), 15.0f, -7568235, K18.c);
        }
        this.a(sx, sy, 28, 28, () -> {
            this.pk = !this.pk;
            this.aM = this.pk ? this.pkq : null;
            LethalAuctionClient.playClick();
        });
        this.a(g, this.prizeField, 560, y + 11, 442, 28, "e.g. 85m, 1B, Nether Star");
        if (this.pk) {
            int py0 = y + 56;
            int ph = 150;
            K18.a(g, 241, py0, 765, ph, 10, this.a(-15987951), cardBorder);
            this.a(g, this.pkq, 257, py0 + 10, 360, 26, "Search items\u2026 elytra, diamond, star");
            this.a(g, 628, py0 + 10, 90, 26, "None", this.a(-15395813), -13356484, -789515, () -> {
                K9.bi = "";
                K9.b();
            });
            this.a(g, 724, py0 + 10, 90, 26, "Done", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, () -> {
                this.pk = false;
                this.aM = null;
            });
            this.pickerGrid(g, 257, py0 + 44, this.pkq.b);
            y += ph + 6;
        }
        K18.a(g, 241, y += 62, 765, 92, 10, cardFill, cardBorder);
        K18.a(g, "Timer", 257.0f, (float)(y + 20), 12.5f, -789515, K18.c);
        K18.a(g, "How long entries stay open.", 257.0f, (float)(y + 37), 10.0f, -5001030, K18.a);
        // presets (equal size, equally spaced, right-aligned): clicking one snaps the slider
        int[] secs = new int[]{30, 60, 120, 300};
        String[] slab = new String[]{"30s", "1m", "2m", "5m"};
        int pcw = 104;
        int pgap = 12;
        int pstart = 1002 - (slab.length * pcw + (slab.length - 1) * pgap);
        for (int i = 0; i < secs.length; ++i) {
            int fs = secs[i];
            this.a(g, pstart + i * (pcw + pgap), y + 12, pcw, K9.av == fs, slab[i], () -> {
                K9.av = fs;
                K9.b();
            });
        }
        // live time read-out (Minecraft font) + slider below, 5s..600s
        String tv = K9.av <= 0 ? "Off" : String.format(Locale.ROOT, "%d:%02d", K9.av / 60, K9.av % 60);
        K18.a(g, tv, 257.0f, (float)(y + 70), 16.0f, -1, K18.MC);
        float tfrac = K9.av < 5 ? 0.0f : Math.min(1.0f, (float)(K9.av - 5) / 595.0f);
        this.a(g, 340, y + 70, 656, tfrac, (Float f) -> {
            K9.av = Math.round(5.0f + f.floatValue() * 595.0f);
            K9.b();
        });
        K18.a(g, 241, y += 104, 765, 62, 10, cardFill, cardBorder);
        boolean open = K55.d();
        boolean spinning = K55.e();
        int count = K55.c();
        K18.a(g, open ? "Collecting entries\u2026" : (spinning ? "Running\u2026" : "Ready"), 257.0f, (float)(y + 24), 12.5f, open ? -10888821 : -789515, K18.c);
        K18.a(g, count + " entered", 257.0f, (float)(y + 42), 10.5f, -5001030, K18.b);
        int gbw = 210;
        int gbgap = 12;
        int gbstart = 1002 - (2 * gbw + gbgap);
        this.a(g, gbstart, y + 18, gbw, 26, open ? "Close entries" : "Start Giveaway", open ? -8769997 : this.al, open ? -4694948 : K18.a(this.ak, -16777216, 0.15f), this.am, () -> {
            boolean openNow = !K55.d();
            K55.a(openNow);
            if (openNow) { this.d(); K77.connect(); }
        });
        this.a(g, gbstart + gbw + gbgap, y + 18, gbw, 26, "Move overlay", this.a(-15395813), -13356484, -789515, () -> {
            K9.an = true;
            K9.b();
            K55.a(true);
            this.minecraft.gui.setScreen((Screen)new K19(this, K61.e));
        });
        // Game-mode selector: clip left/right through the games, one at a time.
        K18.a(g, "GAME MODE", 257.0f, (float)((y += 74) + 8), 10.0f, -5001030, K18.b);
        y += 22;
        int selX = 257;
        int selY = y;
        int selW = 605;
        int selH = 38;
        int chW = 46;
        int gc = K55.n.length;
        int cur = K9.ax < 0 || K9.ax >= gc ? 0 : K9.ax;
        // Match the rest of the tab's cards (theme-tinted) instead of a stark black box.
        K18.a(g, selX, selY, selW, selH, 9, cardFill, cardBorder);
        boolean lh = this.aU >= (float)selX && this.aU < (float)(selX + chW) && this.aV >= (float)selY && this.aV < (float)(selY + selH);
        boolean rh = this.aU >= (float)(selX + selW - chW) && this.aU < (float)(selX + selW) && this.aV >= (float)selY && this.aV < (float)(selY + selH);
        if (lh || rh) {
            K18.a(g, lh ? selX : selX + selW - chW, selY, chW, selH, 9, K18.a(this.ak, 0.16f), cardBorder);
        }
        K18.b(g, "<", (float)(selX + chW / 2), (float)selY + (float)selH / 2.0f, 20.0f, lh ? this.am : -789515, K18.c);
        K18.b(g, ">", (float)(selX + selW - chW / 2), (float)selY + (float)selH / 2.0f, 20.0f, rh ? this.am : -789515, K18.c);
        K18.b(g, K55.n[cur], (float)(selX + selW / 2), (float)selY + (float)selH / 2.0f, 15.0f, this.ak, K18.MC);
        int gcc = gc;
        this.a(selX, selY, chW, selH, () -> {
            K9.ax = (K9.ax % gcc + gcc - 1) % gcc;
            K9.b();
            LethalAuctionClient.playClick();
        });
        this.a(selX + selW - chW, selY, chW, selH, () -> {
            K9.ax = (K9.ax % gcc + 1) % gcc;
            K9.b();
            LethalAuctionClient.playClick();
        });
        // Preview button: run the chosen game with fake players, no live giveaway needed.
        // Drawn manually with a larger corner radius so the corners are smoothly rounded (not squared).
        int pbx = selX + selW + 12, pbw = 1002 - pbx;
        // Solid filled button (like Start Giveaway) — no translucent hover that exposed the border as a square outline.
        K18.a(g, pbx, selY, pbw, selH, 12, this.al, K18.a(this.ak, -16777216, 0.15f));
        K18.b(g, "Preview Game", (float)pbx + (float)pbw / 2.0f, (float)selY + (float)selH / 2.0f + 0.5f, 12.5f, this.am, K18.c);
        this.a(pbx, selY, pbw, selH, () -> {
            K9.an = true;
            K9.b();
            int gv = K9.ax < 0 || K9.ax >= K55.n.length ? 0 : K9.ax;
            K55.preview(gv);
        });
        // Giveaway background toggle: solid dark backdrop vs the world showing through
        int by2 = selY + selH + 14;
        K18.a(g, "Dark background behind games", 257.0f, (float)(by2 + 7), 11.5f, -789515, K18.b);
        K18.a(g, "Fills the screen behind the games instead of showing the world.", 257.0f, (float)(by2 + 22), 9.0f, -7568235, K18.a);
        this.a(g, 945, by2, K9.bn, () -> { K9.bn = !K9.bn; K9.b(); });
        return by2 + 42;
    }

    private void a(GuiGraphicsExtractor g, int game, int x, int y, int w, int h) {
        int[] C = new int[]{-41862, -11548161, -15797, -10888821, -5215233, -26051};
        float cx = (float)x + (float)w / 2.0f;
        float cy = (float)y + (float)h / 2.0f;
        switch (game) {
            case 0: { // Tower Climb: a wall with climbers heading up
                K18.a(g, x + 6, y + 10, w - 12, 1, K18.a(-1, 0.5f));
                for (int i = 0; i < 6; ++i) {
                    float px = (float)(x + 12) + (float)(i * 19 % Math.max(1, w - 24));
                    float py = (float)(y + h - 10) - (float)i * ((float)(h - 24) / 6.0f);
                    K18.a(g, Math.round(px - 2.0f), Math.round(py - 6.0f), 4, 6, 1, C[i % 6]);
                    K18.a(g, Math.round(px - 2.0f), Math.round(py - 11.0f), 4, 4, 1, -1250856);
                }
                break;
            }
            case 1: { // Musical Chairs: a ring of chairs with players around it
                float rx = (float)w * 0.28f;
                float ry = (float)h * 0.24f;
                for (int c = 0; c < 10; ++c) {
                    double a = (double)c / 10.0 * 6.283;
                    K18.a(g, cx + (float)Math.cos(a) * rx - 1.5f, cy + (float)Math.sin(a) * ry - 1.5f, 3.0f, -8363713);
                }
                for (int i = 0; i < 6; ++i) {
                    double a = (double)i / 6.0 * 6.283 + 0.3;
                    K18.a(g, cx + (float)Math.cos(a) * rx * 1.5f, cy + (float)Math.sin(a) * ry * 1.5f, 3.0f, C[i]);
                }
                break;
            }
            case 2: { // Snowball: players in a row, snow, a snowball
                for (int s = 0; s < 6; ++s) K18.a(g, (float)(x + 8 + s * 11 % Math.max(1, w - 16)), (float)(y + 6 + s * 9 % Math.max(1, h - 14)), 1.0f, 0x66FFFFFF);
                for (int i = 0; i < 4; ++i) {
                    float px = (float)(x + 12) + (float)(i * (w - 24)) / 4.0f;
                    K18.a(g, px, cy, 4.0f, C[i]);
                }
                K18.a(g, cx, y + 10, 3.0f, -1);
                break;
            }
            case 3: { // Archery: a target + an arrow
                float r = (float)Math.min(w, h) / 2.0f - 4.0f;
                float tcx = cx + 8.0f;
                float tcy = cy;
                int[] rings = new int[]{-1184275, -13421773, -13402155, -2080962, -877234};
                for (int rr = 0; rr < 5; ++rr) K18.a(g, tcx, tcy, r - (float)rr * (r / 6.0f), rings[rr]);
                K18.a(g, tcx, tcy, 2.0f, -16777216);
                K18.a(g, x + 6, Math.round(cy), Math.round(tcx - 6.0f - (float)(x + 6)), 1, C[0]);
                K18.a(g, tcx - 2.0f, tcy, 2.0f, C[0]);
                break;
            }
            case 4: { // Red Light: a signal light, players advancing to a finish
                K18.a(g, x + w - 6, y + 6, 2, h - 12, 0x55FFFFFF);
                K18.a(g, x + 9.0f, y + 9.0f, 3.5f, -13381526);
                for (int i = 0; i < 4; ++i) K18.a(g, (float)(x + 12) + (float)(i * (w - 26)) / 4.0f, (float)(y + 14 + i * 7), 3.5f, C[i]);
                break;
            }
            default: {
                float t = (float)System.currentTimeMillis() / 1000.0f;
                for (int i = 0; i < 5; ++i) {
                    float fx = (float)(x + 10 + i * 29 % Math.max(1, w - 20)) + (float)Math.sin(t + (float)i) * 4.0f;
                    float fy = y + 8 + i * 17 % Math.max(1, h - 16);
                    K18.b(g, "?", fx, fy, 12.0f + (float)(i % 3 * 5), K18.a(C[i], 0.5f), K18.c);
                }
                K18.b(g, "?", cx, cy, (float)Math.min(w, h) * 0.5f, 0x33FFFFFF, K18.c);
            }
        }
    }

    private void a(GuiGraphicsExtractor g, float cx, float cy, float size, String id) {
        try {
            Identifier rid = id.contains(":") ? Identifier.parse((String)id) : Identifier.fromNamespaceAndPath((String)"minecraft", (String)id);
            Item item = (Item)BuiltInRegistries.ITEM.getValue(rid);
            ItemStack stack = new ItemStack((ItemLike)item);
            if (stack.isEmpty()) {
                return;
            }
            Matrix3x2fStack p = g.pose();
            p.pushMatrix();
            p.translate(cx - size / 2.0f, cy - size / 2.0f);
            p.scale(size / 16.0f);
            g.item(stack, 0, 0);
            p.popMatrix();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    // Prize item picker: a filtered grid of every Minecraft item; click one to use it as the prize icon.
    private void pickerGrid(GuiGraphicsExtractor g, int x, int y, String query) {
        String q = query == null ? "" : query.toLowerCase(java.util.Locale.ROOT).trim();
        int cols = 14;
        int cell = 30;
        int max = cols * 3;
        int shown = 0;
        for (Identifier id : BuiltInRegistries.ITEM.keySet()) {
            if (shown >= max) break;
            String path = id.getPath();
            if (path.equals("air")) continue;
            if (!q.isEmpty() && !path.contains(q)) continue;
            int cx = x + shown % cols * cell;
            int cy = y + shown / cols * cell;
            final String full = id.toString();
            boolean sel = full.equals(K9.bi) || path.equals(K9.bi);
            K18.a(g, cx, cy, cell - 4, cell - 4, 5, sel ? this.a(K18.a(this.ak, -16777216, 0.25f)) : this.a(-15395813), sel ? this.ak : -13356484);
            this.a(g, (float)(cx + (cell - 4) / 2), (float)(cy + (cell - 4) / 2), 18.0f, full);
            this.a(cx, cy, cell - 4, cell - 4, () -> {
                K9.bi = full;
                K9.b();
                this.pk = false;
                this.aM = null;
                LethalAuctionClient.playClick();
            });
            ++shown;
        }
        if (shown == 0) {
            K18.a(g, "No items match \u2014 try \u201celytra\u201d, \u201cdiamond\u201d, \u201cstar\u201d", (float)x, (float)(y + 8), 11.0f, -5001030, K18.a);
        }
    }

    private void a(GuiGraphicsExtractor g, int x, int y, int w, boolean active, String label, Runnable set) {
        if (active) {
            this.a(g, x, y, w, 24, label, this.al, this.ak, this.am, () -> {});
        } else {
            this.a(g, x, y, w, 24, label, this.a(-15395813), -13356484, -789515, set);
        }
    }

    private int a(GuiGraphicsExtractor g, int y, int icon, int color, String label, K31 box, String placeholder) {
        float cy = y + 15;
        K18.b(g, K22.a(icon), 266.0f, cy, 14.0f, color, K22.a);
        K18.a(g, label, 282.0f, cy, 11.5f, -789515, K18.b);
        this.a(g, box, 370, y, 630, 30, placeholder);
        return y + 38;
    }

    private void b(GuiGraphicsExtractor g, int rx, int cy) {
        String txt;
        int st = K58.a();
        int dot = switch (st) {
            case 2 -> {
                txt = "Connected";
                yield -11938144;
            }
            case 1 -> {
                txt = "Connecting";
                yield -2055606;
            }
            case 3 -> {
                txt = K58.b().isEmpty() ? "Offline" : K58.b();
                yield -2074022;
            }
            default -> {
                txt = K9.ab ? "Idle" : "Off";
                yield -9735032;
            }
        };
        float tw = K18.a(txt, 9.5f, K18.b);
        float w = tw + 26.0f;
        float x = (float)rx - w;
        K18.a(g, Math.round(x), cy - 9, Math.round(w), 18, 9, 0x22FFFFFF);
        K18.a(g, x + 12.0f, cy, 3.0f, dot);
        K18.a(g, txt, x + 20.0f, (float)cy, 9.5f, -3947581, K18.b);
    }

    private void a(GuiGraphicsExtractor g, int x, int y, boolean active, String label, Runnable set) {
        if (active) {
            this.a(g, x, y, 100, 24, label, this.al, this.ak, this.am, () -> {});
        } else {
            this.a(g, x, y, 100, 24, label, this.a(-15395813), -13356484, -789515, set);
        }
    }

    private void a(GuiGraphicsExtractor g, int boxX, int boxY, int boxW, int boxH) {
        float cx = (float)boxX + (float)boxW / 2.0f;
        float cy = (float)(boxY + 30) + (float)(boxH - 30) / 2.0f;
        int color = K53.a(K9.aC) & 0xFFFFFF;
        float sizeF = Math.max(0.75f, Math.min(1.35f, K9.aD));
        long now = System.currentTimeMillis();
        String[] words = new String[]{"as", "your", "shadow", "crosses", "mine"};
        float[][] p = new float[][]{{-150.0f, -28.0f, 1.0f, 0.0f}, {-30.0f, -42.0f, 1.15f, 1.1f}, {118.0f, -22.0f, 1.35f, 2.0f}, {-96.0f, 28.0f, 1.1f, 3.0f}, {72.0f, 36.0f, 1.25f, 4.2f}};
        for (int i = 0; i < words.length; ++i) {
            float alpha;
            float ph = p[i][3];
            float bob = (float)Math.sin((double)now / 900.0 + (double)ph) * 3.0f;
            float cycle = (float)(((double)now / 1000.0 + (double)ph) % 4.0);
            alpha = cycle < 0.3f ? cycle / 0.3f : (cycle > 3.4f ? Math.max(0.0f, (4.0f - cycle) / 0.6f) : 1.0f);
            if (alpha <= 0.02f) continue;
            float size = 15.0f * p[i][2] * sizeF;
            float wx = cx + p[i][0];
            float wy = cy + p[i][1] + bob;
            for (int gq = 0; gq < 3; ++gq) {
                double ang = (double)gq * Math.PI * 2.0 / 3.0 + 0.4;
                int gcol = Math.round(alpha * 60.0f) << 24 | color;
                K18.b(g, words[i], wx + (float)Math.cos(ang) * 1.6f, wy + (float)Math.sin(ang) * 1.6f, size, gcol, K18.e);
            }
            int main = Math.round(alpha * 255.0f) << 24 | color;
            K18.b(g, words[i], wx, wy, size, main, K18.e);
        }
    }

    private int c(GuiGraphicsExtractor g, int y, int cardFill, int cardBorder) {
        K18.a(g, "Nametag", 243.0f, (float)(y + 8), 12.5f, -789515, K18.c);
        boolean canToggle = Math.max(K37.h(), K37.i()) >= 4;
        int cardH = 92;
        K18.a(g, 241, y += 22, 765, cardH, 10, cardFill, cardBorder);
        K18.a(g, "Show nametag icons", 257.0f, (float)(y + 22), 12.5f, -789515, K18.c);
        K18.a(g, canToggle ? "Your role icon and sticker on your nametag, shown to other Lethal Client players. Pick stickers in the Locker." : "Your role icon and sticker on your nametag. Pick stickers in the Locker. Creator rank and above can hide this.", 257.0f, (float)(y + 40), 10.0f, -5001030, K18.a);
        int rank = Math.max(K37.h(), K37.i());
        this.a(g, 257, y + 54, "On", true, rank);
        this.a(g, 420, y + 54, "Off", false, rank);
        if (canToggle) {
            this.a(g, 960, y + 29, K9.l, () -> {
                K9.l = !K9.l;
                K9.b();
            });
        } else {
            K18.a(g, 960, y + 21, 32, 16, 8, K18.a(this.ak, 0.4f));
            K18.a(g, 984.0f, y + 29, 6.0f, -1275068417);
            K18.b(g, K22.a(60130), 944.0f, (float)(y + 29), 11.0f, -7568235, K22.a);
        }
        int cardH2 = 72;
        K18.a(g, 241, y += cardH + 10, 765, cardH2, 10, cardFill, cardBorder);
        K18.a(g, "Fake player name", 257.0f, (float)(y + 22), 12.5f, -789515, K18.c);
        K18.a(g, "Shows \"Player\" above your head instead of your username. Only you see it; others still see your real name.", 257.0f, (float)(y + 42), 10.0f, -5001030, K18.a);
        this.a(g, 960, y + 29, K9.m, () -> {
            K9.m = !K9.m;
            K9.b();
        });
        return y + cardH2 + 4;
    }

    private void a(GuiGraphicsExtractor g, int x, int y, String label, boolean withBadge, int rank) {
        String name = "You";
        float pad = 8.0f;
        float badgeW = withBadge ? 11.0f : 0.0f;
        float nameW = K18.a(name, 10.0f, K18.b);
        int w = Math.round(pad * 2.0f + badgeW + nameW);
        K18.a(g, x, y, Math.max(44, w), 20, 6, -1291845632);
        float tx = (float)x + pad;
        if (withBadge) {
            K18.a(g, K14.c(rank), tx, (float)(y + 10), 11.0f, -1, K14.c());
            tx += badgeW + 2.0f;
        }
        K18.a(g, name, tx, (float)(y + 10), 10.0f, -1, K18.b);
        boolean shown = K9.l || rank < 4;
        boolean active = withBadge == shown;
        K18.a(g, label, (float)x, (float)(y + 30), 9.0f, active ? this.am : -7568235, K18.b);
    }

    private int l(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        K18.b(g, K22.a(60237), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Mini Figures", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Pick a pack on the left, choose a figure, and it follows you around.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        long now = System.currentTimeMillis();
        List<K12.C79> figs = K12.all();
        int railX = 235;
        int railW = 190;
        int y = t + 120;
        String[] packs = new String[]{"DonutSMP"};
        for (int pk = 0; pk < packs.length; ++pk) {
            boolean open = this.ab == pk;
            K18.a(g, railX, y, railW, 32, 9, open ? this.al : this.a(-15395813), open ? this.ak : cardBorder);
            K18.a(g, railX + 17, y + 16, 3.8f, open ? this.am : -7568235);
            K18.a(g, packs[pk], (float)(railX + 30), (float)(y + 20), 11.5f, open ? this.am : -789515, K18.c);
            K18.c(g, open ? "\u2013" : "+", (float)(railX + railW - 14), (float)(y + 21), 13.0f, open ? this.am : -7568235, K18.c);
            int fpk = pk;
            this.a(railX, y, railW, 32, () -> {
                this.ab = this.ab == fpk ? -1 : fpk;
            });
            y += 36;
            if (!open) continue;
            for (K12.C79 fig : figs) {
                boolean eq = fig.a().equals(K9.aI);
                K18.a(g, railX + 12, y, railW - 12, 26, 7, eq ? K18.a(this.ak, 0.18f) : cardFill, eq ? this.ak : cardBorder);
                K18.a(g, fig.b(), (float)(railX + 26), (float)(y + 17), 10.5f, eq ? this.am : -2039834, eq ? K18.c : K18.a);
                if (eq) {
                    K18.a(g, railX + railW - 16, y + 13, 3.4f, this.ak);
                }
                this.a(railX + 12, y, railW - 12, 26, () -> this.a(fig));
                y += 29;
            }
            y += 6;
        }
        int railBottom = y;
        int pvX = railX + railW + 18;
        int pvW = 1013 - pvX;
        int pvY = t + 120;
        int pvH = 352;
        K18.a(g, pvX, pvY, pvW, pvH, 12, this.a(this.a(-16053235, 0.05f)), cardBorder);
        K18.a(g, "PREVIEW", (float)pvX + 16.0f, (float)(pvY + 20), 10.0f, -7568235, K18.b);
        K12.C79 worn = K12.a();
        if (worn == null) {
            K18.b(g, "Pick a figure from the pack", (float)pvX + (float)pvW / 2.0f, (float)pvY + (float)pvH / 2.0f - 6.0f, 12.0f, -5001030, K18.b);
            K18.b(g, "on the left to preview and summon it", (float)pvX + (float)pvW / 2.0f, (float)pvY + (float)pvH / 2.0f + 12.0f, 11.0f, -7568235, K18.a);
        } else {
            K18.a(g, (float)pvX + (float)pvW / 2.0f, pvY + 150, 70.0f, 0x12FFFFFF);
            K20.a(g, K12.tex(worn), K12.slim(worn), pvX + pvW / 2, pvY + 70, 6);
            K18.b(g, worn.b(), (float)pvX + (float)pvW / 2.0f, (float)(pvY + pvH - 86), 15.0f, K18.a(this.ak, -1, 0.15f), K18.c);
            K18.b(g, "DonutSMP", (float)pvX + (float)pvW / 2.0f, (float)(pvY + pvH - 66), 10.0f, this.am, K18.a);
            int bw = 150;
            int bx = Math.round((float)pvX + (float)pvW / 2.0f - (float)bw / 2.0f);
            this.a(g, bx, pvY + pvH - 48, bw, 30, "Put away", this.a(-15395813), -13356484, -789515, () -> this.a(worn));
        }
        int iy = Math.max(railBottom, pvY + pvH) + 12;
        K18.a(g, 235, iy, 778, 58, 12, cardFill, cardBorder);
        K18.a(g, "See others' figures", 253.0f, (float)(iy + 23), 12.5f, -789515, K18.c);
        K18.a(g, "Show other Lethal Client players' figures following them. Turn off to hide them from your view.", 253.0f, (float)(iy + 41), 10.5f, -5001030, K18.a);
        this.a(g, 961, iy + 29, K9.aK, () -> {
            K9.aK = !K9.aK;
            K9.b();
        });
        return iy + 70;
    }

    private void a(GuiGraphicsExtractor g, int x, int y, int w, int h, K12.C79 fig, long now) {
        boolean on = fig.a().equals(K9.aI);
        int pcx = x + w / 2;
        if (on) {
            K18.a(g, x - 3, y - 3, w + 6, h + 6, 12, K18.a(this.ak, 0.16f));
            K18.a(g, x, y, w, h, 10, this.a(-15001054), this.ak);
        } else {
            K18.a(g, x, y, w, h, 10, this.a(-15462119), this.a(-14804444, 0.12f));
        }
        K18.a(g, x + 8, y + 8, w - 16, 120, 7, this.a(-15987951));
        float bob = (float)Math.sin((double)now / 520.0 + (double)(fig.a().hashCode() & 0xFF)) * 2.2f;
        float pivotY = y + 70;
        float pop = 1.0f;
        if (on && fig.a().equals(this.aj)) {
            float k = Math.min(1.0f, (float)(now - this.ai) / 440.0f);
            float e = K20.b(k);
            pop = 1.0f + (1.0f - e) * 0.42f;
            if (now - this.ai < 380L) {
                float rk = (float)(now - this.ai) / 380.0f;
                K18.a(g, pcx, pivotY, 22.0f + rk * 40.0f, K18.a(this.ak, (1.0f - rk) * 0.28f));
            }
        }
        Matrix3x2fStack p = g.pose();
        p.pushMatrix();
        p.translate((float)pcx, pivotY);
        p.scale(pop, pop);
        p.translate((float)(-pcx), -pivotY);
        K20.a(g, K12.tex(fig), K12.slim(fig), pcx, Math.round((float)(y + 20) - bob), 3);
        p.popMatrix();
        if (on) {
            K18.a(g, x + w - 16, y + 16, 7.0f, this.ak);
            K18.a(g, x + w - 16, y + 16, 5.4f, -16052716);
            K18.a(g, x + w - 16, y + 16, 3.4f, this.ak);
        }
        int nameColor = on ? K18.a(this.ak, -1, 0.15f) : -2039834;
        K18.b(g, K20.a(fig.b(), w - 20, 12.5f, K18.c), (float)pcx, (float)(y + 146), 12.5f, nameColor, K18.c);
        K18.b(g, on ? "Equipped" : "DonutSMP", (float)pcx, (float)(y + 163), 9.5f, on ? this.am : -7568235, K18.a);
        String label = on ? "Unequip" : "Equip";
        this.a(g, x + 14, y + h - 40, w - 28, 28, label, on ? this.a(-15395813) : this.al, on ? -13356484 : K18.a(this.ak, -16777216, 0.3f), on ? -789515 : this.am, () -> this.a(fig));
    }

    private void a(K12.C79 fig) {
        boolean wasOn = fig.a().equals(K9.aI);
        K12.c(fig.a());
        if (!wasOn) {
            this.ai = System.currentTimeMillis();
            this.aj = fig.a();
        } else {
            this.aj = "";
        }
    }

    private static float b(float k) {
        float c1 = 1.70158f;
        float c3 = c1 + 1.0f;
        float km = k - 1.0f;
        return 1.0f + c3 * km * km * km + c1 * km * km;
    }

    private int m(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        K18.b(g, K22.a(60237), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Skins", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Changes your real Minecraft skin, so everyone sees it, even without the client.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        List<K49.C99> skins = K49.a();
        boolean hist = this.bu;
        this.a(g, 696, t + 69, 96, 26, "History", hist ? this.al : -15461606, hist ? K18.a(this.ak, -16777216, 0.15f) : -13356484, hist ? this.am : -789515, () -> {
            this.bu = !this.bu;
        });
        if (skins.size() >= 5) {
            K18.a(g, 798, t + 69, 108, 26, 6, this.a(-15395813), -14474966);
            K18.b(g, "Slots full", 852.0f, (float)t + 82.5f, 12.0f, -10593178, K18.c);
        } else {
            this.a(g, 798, t + 69, 108, 26, "Upload Skin", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, K49::g);
        }
        this.a(g, 912, t + 69, 92, 26, "Open Folder", -15461606, -13356484, -789515, () -> {
            K49.f();
            Util.getPlatform().openPath(K49.a);
        });
        String status = K49.d();
        if (!status.isEmpty()) {
            K18.c(g, status, 1004.0f, (float)(t + 108), 11.0f, this.am, K18.b);
        }
        if (this.bu) {
            return this.n(g, t);
        }
        this.a(g, this.bt, 233, t + 118, 250, 30, "Type a player's username...");
        if (!K49.b() && !K49.e()) {
            this.a(g, 491, t + 118, 120, 30, "Get Skin", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, () -> K49.a(this.bt.b));
        } else {
            K18.a(g, 491, t + 118, 120, 30, 8, this.a(-15395813), -14474966);
            K18.b(g, K49.e() ? "Grabbing..." : "Slots full", 551.0f, (float)t + 133.5f, 12.0f, -10593178, K18.c);
        }
        K18.a(g, "Looks a player up and drops their skin into a free slot.", 623.0f, (float)t + 133.5f, 10.5f, -7568235, K18.a);
        K49.C99 current = K49.c();
        int y = t + 162;
        for (int i = 0; i <= 5; ++i) {
            int x = 233 + i * 131;
            if (i == 0) {
                this.a(g, x, y, (K49.C99)null, current == null);
                continue;
            }
            if (i - 1 < skins.size()) {
                K49.C99 skin = skins.get(i - 1);
                this.a(g, x, y, skin, current != null && current.a().equals(skin.a()));
                continue;
            }
            this.c(g, x, y);
        }
        int iy = y + 196;
        K18.a(g, 235, iy, 778, 66, 12, this.a(this.a(-15462119, 0.07f)), this.a(-14804444, 0.12f));
        K18.a(g, "How it works", 253.0f, (float)(iy + 20), 12.5f, -789515, K18.c);
        K18.a(g, "Click a skin to wear it. You see it straight away; other players see it after you rejoin the server.", 253.0f, (float)(iy + 38), 10.5f, -5001030, K18.a);
        K18.a(g, "Use 64x64 skin PNGs. Slim (Alex) arms are spotted by themselves. Normal skin puts your old one back.", 253.0f, (float)(iy + 53), 10.5f, -5001030, K18.a);
        return iy + 78;
    }

    private int n(GuiGraphicsExtractor g, int t) {
        List<K49.C98> recent = K49.h();
        int y = t + 120;
        if (recent.isEmpty()) {
            K18.a(g, 235, y, 778, 130, 12, this.a(this.a(-15462119, 0.07f)), this.a(-14804444, 0.12f));
            K18.a(g, 60225, 624.0f, (float)(y + 46), 22.0f, -9541000);
            K18.b(g, "No history yet", 624.0f, (float)(y + 76), 13.0f, -789515, K18.c);
            K18.b(g, "Wear a skin and it shows up here, so you can switch back in one click.", 624.0f, (float)(y + 96), 10.5f, -7568235, K18.a);
            return y + 150;
        }
        int shown = Math.min(recent.size(), 10);
        for (int i = 0; i < shown; ++i) {
            int x = 233 + i % 5 * 131;
            int cy = y + i / 5 * 190;
            this.a(g, x, cy, recent.get(i));
        }
        int rows = (shown + 4) / 5;
        int iy = y + rows * 190 + 4;
        K18.a(g, 235, iy, 778, 56, 12, this.a(this.a(-15462119, 0.07f)), this.a(-14804444, 0.12f));
        K18.a(g, "Skin history", 253.0f, (float)(iy + 22), 12.5f, -789515, K18.c);
        K18.a(g, "The last skins you wore. Click one to bring it back into a slot and wear it again.", 253.0f, (float)(iy + 39), 10.5f, -5001030, K18.a);
        return iy + 68;
    }

    private void a(GuiGraphicsExtractor g, int x, int y, K49.C98 recent) {
        int w = 122;
        int h = 178;
        K18.a(g, x, y, w, h, 8, this.a(-15001054));
        K18.a(g, x + 6, y + 6, w - 12, 110, 6, this.a(-15987951));
        int pcx = x + w / 2;
        K20.a(g, recent.c(), recent.d(), pcx, y + 14, 3);
        K18.b(g, K20.a(recent.b(), w - 16, 12.0f, K18.c), (float)pcx, (float)(y + 134), 12.0f, -2039834, K18.c);
        K18.a(g, x + 6, y + 148, w - 12, 24, 6, this.al, K18.a(this.ak, 0.6f));
        K18.b(g, "Wear again", (float)pcx, (float)(y + 160), 11.0f, this.am, K18.c);
        this.a(x, y, w, h, () -> K49.a(recent));
    }

    private void a(GuiGraphicsExtractor g, int x, int y, K49.C99 skin, boolean selected) {
        int nameColor;
        int w = 122;
        int h = 178;
        if (selected) {
            K18.a(g, x - 3, y - 3, w + 6, h + 6, 10, K18.a(this.ak, 0.18f));
            K18.a(g, x - 1, y - 1, w + 2, h + 2, 9, 0, this.ak);
            K18.a(g, x, y, w, h, 8, this.a(-15001054), K18.a(this.ak, 0.6f));
        } else {
            K18.a(g, x, y, w, h, 8, this.a(-15001054));
        }
        K18.a(g, x + 6, y + 6, w - 12, 110, 6, this.a(-15987951));
        int pcx = x + w / 2;
        if (skin == null) {
            PlayerFaceExtractor.extractRenderState((GuiGraphicsExtractor)g, (PlayerSkin)this.h(), (int)(pcx - 24), (int)(y + 37), (int)48);
        } else {
            K20.a(g, skin.b(), skin.c(), pcx, y + 14, 3);
        }
        if (selected) {
            K18.a(g, x + w - 15, y + 15, 6.0f, this.ak);
            K18.a(g, x + w - 15, y + 15, 4.8f, -16052716);
            K18.a(g, x + w - 15, y + 15, 3.6f, this.ak);
        }
        int n = nameColor = selected ? K18.a(this.ak, -1, 0.15f) : -2039834;
        if (skin == null) {
            K18.b(g, "Normal skin", (float)pcx, (float)(y + 134), 12.0f, nameColor, K18.c);
            K18.b(g, "Your own skin", (float)pcx, (float)(y + 154), 10.5f, -5001030, K18.a);
            this.a(x, y, w, h, () -> K49.b(""));
        } else {
            K18.b(g, K20.a(skin.a().replaceAll("(?i)\\.png$", ""), w - 16, 12.0f, K18.c), (float)pcx, (float)(y + 134), 12.0f, nameColor, K18.c);
            K18.a(g, x + 6, y + 148, w - 12, 24, 6, -14020844, -10871256);
            K18.a(g, 60225, (float)pcx, (float)(y + 160), 13.0f, -30059);
            this.a(x + 6, y + 148, w - 12, 24, () -> K49.a(skin));
            this.a(x, y, w, 140, () -> K49.b(skin.a()));
        }
    }

    private static void a(GuiGraphicsExtractor g, Identifier tex, boolean slim, int cx, int top, int s) {
        int arm = slim ? 3 : 4;
        int bx = cx - 4 * s;
        K20.a(g, tex, bx, top, 8, 8, 8, 8, s);
        K20.a(g, tex, bx, top, 40, 8, 8, 8, s);
        K20.a(g, tex, bx, top + 8 * s, 20, 20, 8, 12, s);
        K20.a(g, tex, bx, top + 8 * s, 20, 36, 8, 12, s);
        K20.a(g, tex, bx - arm * s, top + 8 * s, 44, 20, arm, 12, s);
        K20.a(g, tex, bx - arm * s, top + 8 * s, 44, 36, arm, 12, s);
        K20.a(g, tex, bx + 8 * s, top + 8 * s, 36, 52, arm, 12, s);
        K20.a(g, tex, bx + 8 * s, top + 8 * s, 52, 52, arm, 12, s);
        K20.a(g, tex, bx, top + 20 * s, 4, 20, 4, 12, s);
        K20.a(g, tex, bx, top + 20 * s, 4, 36, 4, 12, s);
        K20.a(g, tex, bx + 4 * s, top + 20 * s, 20, 52, 4, 12, s);
        K20.a(g, tex, bx + 4 * s, top + 20 * s, 4, 52, 4, 12, s);
    }

    private static void a(GuiGraphicsExtractor g, Identifier tex, int cx, int top, int s) {
        int hs = Math.round((float)s * 1.5f);
        int hx = cx - 4 * hs;
        K20.a(g, tex, hx, top, 8, 8, 8, 8, hs);
        K20.a(g, tex, hx, top, 40, 8, 8, 8, hs);
        int by = top + 8 * hs;
        int bx = cx - 4 * s;
        int arm = 4;
        K20.a(g, tex, bx, by, 20, 20, 8, 12, s);
        K20.a(g, tex, bx, by, 20, 36, 8, 12, s);
        K20.a(g, tex, bx - arm * s, by, 44, 20, arm, 12, s);
        K20.a(g, tex, bx - arm * s, by, 44, 36, arm, 12, s);
        K20.a(g, tex, bx + 8 * s, by, 36, 52, arm, 12, s);
        K20.a(g, tex, bx + 8 * s, by, 52, 52, arm, 12, s);
        K20.a(g, tex, bx, by + 12 * s, 4, 20, 4, 12, s);
        K20.a(g, tex, bx, by + 12 * s, 4, 36, 4, 12, s);
        K20.a(g, tex, bx + 4 * s, by + 12 * s, 20, 52, 4, 12, s);
        K20.a(g, tex, bx + 4 * s, by + 12 * s, 4, 52, 4, 12, s);
    }

    private static void a(GuiGraphicsExtractor g, Identifier tex, int x, int y, int u, int v, int w, int h, int s) {
        g.blit(RenderPipelines.GUI_TEXTURED, tex, x, y, (float)u, (float)v, w * s, h * s, w, h, 64, 64);
    }

    private void c(GuiGraphicsExtractor g, int x, int y) {
        int i;
        int w = 122;
        int h = 178;
        int dash = K18.a(-1, 0.18f);
        for (i = 6; i < w - 6; i += 8) {
            K18.a(g, x + i, y, 4, 1, dash);
            K18.a(g, x + i, y + h - 1, 4, 1, dash);
        }
        for (i = 6; i < h - 6; i += 8) {
            K18.a(g, x, y + i, 1, 4, dash);
            K18.a(g, x + w - 1, y + i, 1, 4, dash);
        }
        K18.a(g, 60231, (float)x + (float)w / 2.0f, (float)(y + 72), 22.0f, -9541000);
        K18.b(g, "Empty slot", (float)x + (float)w / 2.0f, (float)(y + 104), 11.5f, -7568235, K18.b);
        K18.b(g, "Click to upload", (float)x + (float)w / 2.0f, (float)(y + 120), 10.0f, -9541000, K18.a);
        this.a(x, y, w, h, K49::g);
    }

    private int o(GuiGraphicsExtractor g, int t) {
        int bottom;
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        int head = K18.a(this.ak, -1, 0.05f);
        K18.b(g, K22.a(60237), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Mini Locker", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Your mini figure and its cosmetics. Other Lethal Client players see what you equip.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        int cx = 235;
        int cw = 1013 - cx;
        String[] tabs = new String[]{"Figures", "Hats", "Accessories", "Shoes", "Emotes"};
        int ty = t + 118;
        int tgap = 8;
        int tabW = (cw - (tabs.length - 1) * tgap) / tabs.length;
        int i = 0;
        while (i < tabs.length) {
            int tx = cx + i * (tabW + tgap);
            boolean on = this.aa == i;
            K18.a(g, tx, ty, tabW, 32, 9, on ? this.al : this.a(-15395813), on ? this.ak : cardBorder);
            K18.b(g, tabs[i], (float)tx + (float)tabW / 2.0f, (float)ty + 16.5f, 11.5f, on ? this.am : -789515, K18.c);
            int fi = i++;
            this.a(tx, ty, tabW, 32, () -> {
                this.aa = fi;
            });
        }
        int pvY = ty + 44;
        int pvH = 230;
        K18.a(g, cx, pvY, cw, pvH, 12, this.a(this.a(-16053235, 0.05f)), cardBorder);
        K18.a(g, "PREVIEW", (float)cx + 16.0f, (float)(pvY + 20), 10.0f, -7568235, K18.b);
        K12.C79 worn = K12.a();
        if (worn == null) {
            K18.b(g, "Pick a figure below to preview and summon it", (float)cx + (float)cw / 2.0f, (float)pvY + (float)pvH / 2.0f, 12.0f, -5001030, K18.b);
        } else {
            K20.a(g, K12.tex(worn), cx + cw / 2, pvY + 22, 5);
            K18.b(g, worn.b(), (float)cx + (float)cw / 2.0f, (float)(pvY + pvH - 16), 14.0f, K18.a(this.ak, -1, 0.15f), K18.c);
        }
        int sy = pvY + pvH + 30;
        if (this.aa == 0) {
            if (this.Y != this.ag) {
                this.ag = this.Y;
                this.af = System.currentTimeMillis();
            }
            bottom = this.ae < 0 ? this.b(g, cx, cw, sy, cardBorder) : this.c(g, cx, cw, sy, cardBorder);
        } else if (this.aa == 3) {
            K18.a(g, "Your shoes", (float)(cx + 2), (float)(sy + 6), 12.5f, -789515, K18.c);
            K18.a(g, "Click Wear to put a pair on your plushie's feet.", (float)(cx + 2), (float)(sy + 24), 10.0f, -5001030, K18.a);
            bottom = this.a(g, cx, cw, sy + 42, K6.C74.SHOES, cardFill, cardBorder);
        } else {
            K18.a(g, cx, sy, cw, 130, 12, cardFill, cardBorder);
            K18.b(g, K22.a(60130), (float)cx + (float)cw / 2.0f, (float)(sy + 50), 20.0f, head, K22.a);
            K18.b(g, "Coming soon", (float)cx + (float)cw / 2.0f, (float)(sy + 82), 12.5f, -789515, K18.c);
            K18.b(g, tabs[this.aa] + " for your mini figure drop here soon.", (float)cx + (float)cw / 2.0f, (float)(sy + 100), 10.0f, -5001030, K18.a);
            bottom = sy + 130;
        }
        return bottom + 10;
    }

private static final int[] bShoeSil = new int[]{0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000001, 0x000003, 0x000003, 0x000003, 0x000003, 0x000003, 0x000003, 0x000003, 0x000003, 0x000003, 0x000003, 0x000003, 0x000003, 0x000003, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000001, 0x000001, 0x000001, 0x000001, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000002, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000002, 0x000000, 0x000000, 0x000003, 0x000003, 0x000003, 0x000002, 0x000003, 0x000003, 0x000001, 0x000003, 0x000001, 0x000001, 0x000000, 0x000003, 0x000002, 0x000002, 0x000000, 0x000000, 0x000002, 0x000002, 0x000000, 0x000002, 0x000002, 0x000002, 0x000000, 0x000001, 0x000002, 0x000002, 0x000003};
    private static final int[] bShoeBase = new int[]{0xE8E8E8, 0x141414, 0x141414, 0xBFBFBF, 0xE9E2D6, 0xE8E8E8, 0xE8E8E8, 0x141414, 0xE8E8E8, 0xC4C4C4, 0x1A1A1A, 0x24503A, 0xE8E8E8, 0x141414, 0x1A1A1A, 0xE8E8E8, 0xE8E8E8, 0x1A1A1A, 0x1A1A1A, 0xE8E8E8, 0x141414, 0xF2F2F2, 0x8D9196, 0xE8E8E8, 0x1A1A1A, 0x1A1A1A, 0x141414, 0xF2F2F2, 0x141414, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2C01E, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0x45484C, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xE8E8E8, 0x2A2A2A, 0xC9CDD2, 0xE8E8E8, 0xF2F2F2, 0x141414, 0x1A1A1A, 0x141414, 0x1A1A1A, 0xF2F2F2, 0x8C8C8C, 0x161616, 0xE9E2D6, 0x1A1A1A, 0xCFC8BC, 0x6E5A5A, 0xCBB892, 0xD8CFBF, 0x141414, 0x2E6FBF, 0xF2F2F2, 0xF2F2F2, 0x141414, 0x1F7A4D, 0xF2F2F2, 0x8E9398, 0x9AA0A6, 0xC9C3B8, 0xC9CDD2, 0x141414, 0xF2F2F2, 0x141414, 0xCE1126, 0x141414, 0xF2F2F2, 0x141414, 0xF2F2F2, 0x2A2340, 0xE79BB4, 0x2FBF5B, 0xF2F2F2, 0xF2F2F2, 0x3A3F45, 0x141414, 0x141414, 0x1A1A1A, 0x1A1A1A, 0x1A3A8F, 0xF2F2F2, 0xE8E8E8, 0xE9E2D6, 0xC8A86B};
    private static final int[] bShoeAcc = new int[]{0xCE1126, 0xCE1126, 0x1A3A8F, 0x3A3A3A, 0x6B4A37, 0x7BA7D6, 0x1E5631, 0x5B2A86, 0xF5C518, 0x1A3A8F, 0x5A3C2E, 0xE9E2D6, 0xCE1126, 0xCFE02A, 0xCE1126, 0x9AA0A6, 0x141414, 0xE4482B, 0xB0B0B0, 0x9AA0A6, 0xCE1126, 0x141414, 0x5A5E63, 0xCE1126, 0xE4482B, 0xCE1126, 0xCE1126, 0xE8E8E8, 0x202020, 0x141414, 0xE79BB4, 0xCFE02A, 0x141414, 0x7BA7D6, 0x16233F, 0xE4601E, 0x2E6FBF, 0xCE1126, 0x9AA0A6, 0x2A2D31, 0x5AA9E6, 0x5B2A86, 0xCE1126, 0x1F7A4D, 0x141414, 0xE4601E, 0x141414, 0x1E5631, 0xE4482B, 0xCFE02A, 0xCE1126, 0xCE1126, 0xE8E8E8, 0x242424, 0xE4482B, 0xE4601E, 0x202020, 0x141414, 0xE4601E, 0x101418, 0xE9E2D6, 0xCE1126, 0x7A8491, 0x3E3230, 0xB89A86, 0xC9BFAE, 0xF2F2F2, 0xF2F2F2, 0x141414, 0x1A3A8F, 0x303030, 0xF2F2F2, 0x1F7A4D, 0x565B61, 0x565B61, 0x8A8F96, 0x5AA9E6, 0xF2F2F2, 0x141414, 0xF2F2F2, 0xCE1126, 0xF2F2F2, 0x141414, 0xF2F2F2, 0x141414, 0xCFE02A, 0xF2F2F2, 0xCE1126, 0xE79BB4, 0xC8A24B, 0xCFE02A, 0x157A6E, 0x1F7A4D, 0xCE1126, 0x5AA9E6, 0xF2F2F2, 0x7BA7D6, 0x7A1F2B, 0xE4601E, 0x6B4A2E};
    private static final int[] bShoeSole = new int[]{0xF2F2F2, 0xE8E8E8, 0xE8E8E8, 0xE8E8E8, 0xEDE6DA, 0xF2F2F2, 0xF2F2F2, 0xE8E8E8, 0xF2F2F2, 0xE8E8E8, 0xE8E8E8, 0xEDE6DA, 0xF2F2F2, 0xE8E8E8, 0x9A9A9A, 0xCE1126, 0x9AA0A6, 0x9A9A9A, 0xE8E8E8, 0xCE1126, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xC9CDD2, 0xC9CDD2, 0x9A9A9A, 0xE8E8E8, 0xF2F2F2, 0x1A1A1A, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xE9E2D6, 0xE9E2D6, 0xF2F2F2, 0xE8E8E8, 0xC9CDD2, 0xF2F2F2, 0xF2F2F2, 0x1A1A1A, 0x2A2A2A, 0xF2F2F2, 0x202020, 0xF2F2F2, 0x7A7A7A, 0x161616, 0xEDE6DA, 0x1A1A1A, 0xBDB6A8, 0x5A4A4A, 0xCBB892, 0xD8CFBF, 0xC8A24B, 0xDAD2BE, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xDAD2BE, 0xE8E8E8, 0xDADDE0, 0xDADDE0, 0xDADDE0, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xE9E2D6, 0xE9E2D6, 0xE9E2D6, 0xF2F2F2, 0x201A33, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0xF2F2F2, 0x23262B, 0xF2F2F2, 0x222222, 0x222222, 0x222222, 0xC8A24B, 0xF2F2F2, 0xF2F2F2, 0xDAD2BE, 0xC8A86B};
    private static final int[] bShoeAnim = new int[]{0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000002, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000005, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000001, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000004, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000003, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000, 0x000000};
    private static final String[] bShoeName = new String[]{"Jordan 1 Chicago", "Jordan 1 Bred", "Jordan 1 Royal", "Jordan 1 Shadow", "Jordan 1 Mocha", "Jordan 1 UNC", "Jordan 1 Pine Green", "Jordan 1 Court Purple", "Jordan 1 Taxi", "Jordan 1 Hyper Royal", "Jordan 1 Dark Mocha", "Jordan 1 Gorge Green", "Jordan 1 Heritage", "Jordan 1 Volt", "Jordan 4 Bred", "Jordan 4 White Cement", "Jordan 4 Military Black", "Jordan 4 Red Thunder", "Jordan 3 Black Cement", "Jordan 3 White Cement", "Jordan 11 Bred", "Jordan 11 Concord", "Jordan 11 Cool Grey", "Jordan 5 Fire Red", "Jordan 6 Infrared", "Jordan 12 Flu Game", "Jordan 13 Bred", "AF1 Triple White", "AF1 Triple Black", "AF1 White Black", "AF1 Shadow Pink", "AF1 Utility Volt", "Dunk Panda", "Dunk UNC", "Dunk Michigan", "Dunk Syracuse", "Dunk Kentucky", "Dunk Chicago", "Dunk Grey Fog", "Dunk Georgetown", "Dunk Coast", "Dunk Court Purple", "Dunk Championship Red", "Dunk Team Green", "Dunk High Panda", "Dunk High Syracuse", "Blazer Mid Black", "Blazer Mid Green", "Air Max 90 Infrared", "Air Max 95 Neon", "Air Max 97 Silver Bullet", "Air Max 1 Red", "Air Max 90 Triple White", "Air Max 97 Triple Black", "Air Max 270 Black", "Air Max Plus Sunset", "VaporMax Black", "Yeezy 350 Zebra", "Yeezy 350 Beluga", "Yeezy 350 Black", "Yeezy 350 Cream", "Yeezy 350 Bred", "Yeezy 700 Wave Runner", "Yeezy 700 Mauve", "Yeezy 500 Blush", "Yeezy Slide Bone", "adidas Samba", "adidas Gazelle Blue", "adidas Superstar", "adidas Forum Low", "adidas Ultraboost", "adidas Campus Green", "NB 550 White Green", "NB 990 Grey", "NB 2002R Grey", "NB 9060 Sea Salt", "NB 530 Silver", "Vans Old Skool", "Vans Checkerboard", "Vans Sk8-Hi", "Vans Authentic Red", "Chuck Taylor Hi Black", "Chuck Taylor Hi White", "Chuck Taylor Low Black", "Converse Run Star", "LeBron 20 Violet", "KD 15 Aunt Pearl", "Kobe 6 Grinch", "Kobe 6 Mambacita", "Curry Flow 10", "Ja 1 Phantom", "Kyrie Infinity", "Giannis Freak 5", "Harden Vol 7", "PG 6 Black", "Puma Suede Blue", "Reebok Question Blue", "ASICS Gel-Lyte III", "New Balance 327", "Timberland Boot"};

    private static java.util.Set<Integer> bStarred() {
        java.util.LinkedHashSet<Integer> s = new java.util.LinkedHashSet<Integer>();
        for (String part : K9.starredShoes.split(",")) {
            String q = part.trim();
            if (q.isEmpty()) continue;
            try { s.add(Integer.valueOf(Integer.parseInt(q))); } catch (NumberFormatException e) {}
        }
        return s;
    }

    private static void bToggleStar(int id) {
        java.util.Set<Integer> s = K20.bStarred();
        if (!s.remove(Integer.valueOf(id))) {
            s.add(Integer.valueOf(id));
        }
        java.util.ArrayList<String> parts = new java.util.ArrayList<String>();
        for (Integer v : s) {
            parts.add(v.toString());
        }
        K9.starredShoes = String.join(",", parts);
        K9.b();
    }

    private static void bShoe(GuiGraphicsExtractor g, int cx, int cy, int sil, int base, int acc, int sole) {
        int b = 0xFF000000 | base;
        int a = 0xFF000000 | acc;
        int s = 0xFF000000 | sole;
        int heel = sil == 1 ? 24 : (sil == 3 ? 18 : 10);
        int top = cy - 4 - heel;
        K18.a(g, cx - 24, top, 14, cy + 12 - top, 5, b);
        K18.a(g, cx - 24, cy - 4, 50, 18, 7, b);
        K18.a(g, cx + 12, cy - 2, 18, 14, 6, a);
        K18.a(g, cx - 28, cy + 10, 62, 8, 4, s);
        if (sil == 0) {
            K18.a(g, cx - 10, cy - 2, 26, 4, 2, a);
        } else if (sil == 1) {
            K18.a(g, cx - 24, top, 14, 5, 2, a);
            K18.a(g, cx - 12, cy - 2, 26, 4, 2, a);
        } else if (sil == 2) {
            K18.a(g, cx - 18, cy + 2, 34, 3, 1, a);
            K18.a(g, cx - 8, cy - 2, 20, 3, 1, a);
        } else {
            K18.a(g, cx - 24, cy + 4, 50, 4, 2, a);
            K18.a(g, cx - 2, top, 12, heel, 4, a);
        }
    }

    private int shoeCatalog(GuiGraphicsExtractor g, int cx, int cw, int sy, int cardFill, int cardBorder) {
        java.util.Set<Integer> starred = K20.bStarred();
        K18.a(g, "Shoes for your mini plushie", (float)(cx + 2), (float)(sy + 6), 12.5f, -789515, K18.c);
        K18.a(g, "Browse all 100 designs. Star the ones you like, then tell me which to add.  (" + starred.size() + " starred)", (float)(cx + 2), (float)(sy + 24), 10.0f, -5001030, K18.a);
        int cols = 5;
        int gap = 12;
        int cardW = (cw - (cols - 1) * gap) / cols;
        int cardH = 120;
        int y0 = sy + 42;
        int count = bShoeName.length;
        for (int id = 0; id < count; ++id) {
            int fid = id;
            int col = id % cols;
            int row = id / cols;
            int bx = cx + col * (cardW + gap);
            int by = y0 + row * (cardH + gap);
            boolean st = starred.contains(Integer.valueOf(id));
            if (st) {
                K18.a(g, bx - 2, by - 2, cardW + 4, cardH + 4, 11, K18.a(0xFFF2C94C, 0.18f));
                K18.a(g, bx, by, cardW, cardH, 10, cardFill, 0xFFF2C94C);
            } else {
                K18.a(g, bx, by, cardW, cardH, 10, cardFill, cardBorder);
            }
            int sil = bShoeSil[id];
            int base = bShoeBase[id];
            int acc = bShoeAcc[id];
            int sole = bShoeSole[id];
            K20.bShoe(g, bx + cardW / 2, by + 42, sil, base, acc, sole);
            if (bShoeAnim[id] != 0) {
                float pulse = 0.5f + 0.5f * (float)Math.sin((double)System.currentTimeMillis() / 300.0 + (double)id);
                int gold = K18.a(0xFFF2C94C, 0.3f + 0.55f * pulse);
                K18.a(g, bx + 3, by + 3, cardW - 6, cardH - 6, 10, 0, gold);
                K18.a(g, (float)(bx + cardW - 11), (float)(by + 11), 4.0f, gold);
            }
            K18.b(g, "#" + (id + 1), (float)(bx + cardW / 2), (float)(by + 66), 11.0f, -1, K18.c);
            K18.b(g, bShoeName[id % bShoeName.length], (float)(bx + cardW / 2), (float)(by + 82), 9.5f, -5001030, K18.b);
            int bw = cardW - 20;
            int bbx = bx + 10;
            int bby = by + cardH - 28;
            if (st) {
                this.a(g, bbx, bby, bw, 20, "Starred", 0xFFF2C94C, 0xFFF2C94C, 0xFF111111, () -> K20.bToggleStar(fid));
            } else {
                this.a(g, bbx, bby, bw, 20, "Star", this.a(-15395813), -13356484, -789515, () -> K20.bToggleStar(fid));
            }
        }
        int rows = (count + cols - 1) / cols;
        return y0 + rows * (cardH + gap) + 10;
    }

    private int b(int i) {
        return bP[(i % bP.length + bP.length) % bP.length];
    }

    private static void a(GuiGraphicsExtractor g, float x, float y, int size, int color, boolean left) {
        for (int k = 0; k <= size; ++k) {
            int px = Math.round(left ? x + (float)(size - k) : x + (float)k);
            K18.a(g, px, Math.round(y + (float)k), 2, 2, color);
            K18.a(g, px, Math.round(y + (float)(2 * size) - (float)k), 2, 2, color);
        }
    }

    private static void a(GuiGraphicsExtractor g, float x, float y, float tw, float th, int color) {
        int n = Math.max(1, Math.round(tw));
        for (int i = 0; i < n; ++i) {
            int barH = Math.max(1, Math.round(th * (1.0f - (float)i / (float)n)));
            K18.a(g, Math.round(x + (float)i), Math.round(y - (float)barH / 2.0f), 1, barH, color);
        }
    }

    private static void a(GuiGraphicsExtractor g, float cx, float cy, float s, float a) {
        int red = K18.a(-65536, a);
        int white = K18.a(-1, Math.min(1.0f, a + 0.25f));
        int w = Math.round(s * 1.06f);
        int h = Math.round(s * 0.62f);
        K18.a(g, Math.round(cx - (float)w / 2.0f), Math.round(cy - (float)h / 2.0f), w, h, Math.max(4, Math.round((float)h * 0.34f)), red);
        K20.a(g, cx - s * 0.1f, cy, s * 0.26f, s * 0.34f, white);
    }

    private static void b(GuiGraphicsExtractor g, float cx, float cy, float s, float a) {
        int pur = K18.a(-7256321, a);
        int white = K18.a(-1, Math.min(1.0f, a + 0.25f));
        int w = Math.round(s * 0.74f);
        int h = Math.round(s * 0.8f);
        int x = Math.round(cx - (float)w / 2.0f);
        int y = Math.round(cy - (float)h / 2.0f);
        K18.a(g, x, y, w, h, 3, pur);
        K18.a(g, x + Math.round((float)w * 0.62f), y + h, Math.round((float)w * 0.22f), Math.round(s * 0.14f), pur);
        int barW = Math.max(2, Math.round(s * 0.11f));
        int barH = Math.round((float)h * 0.42f);
        K18.a(g, Math.round(cx - s * 0.17f), Math.round(cy - (float)h * 0.16f), barW, barH, white);
        K18.a(g, Math.round(cx + s * 0.06f), Math.round(cy - (float)h * 0.16f), barW, barH, white);
    }

    private static void c(GuiGraphicsExtractor g, float cx, float cy, float s, float a) {
        K20.a(g, cx - s * 0.08f, cy - s * 0.06f, s, K18.a(-14289682, a));
        K20.a(g, cx + s * 0.08f, cy + s * 0.06f, s, K18.a(-119723, a));
        K20.a(g, cx, cy, s, K18.a(-1, Math.min(1.0f, a + 0.2f)));
    }

    private static void a(GuiGraphicsExtractor g, float cx, float cy, float s, int col) {
        int stemW = Math.max(3, Math.round(s * 0.13f));
        int stemH = Math.round(s * 0.56f);
        K18.a(g, Math.round(cx + s * 0.04f), Math.round(cy - s * 0.3f), stemW, stemH, col);
        K18.a(g, Math.round(cx + s * 0.04f), Math.round(cy - s * 0.3f), Math.round(s * 0.3f), stemW, col);
        K18.a(g, Math.round(cx + s * 0.3f), Math.round(cy - s * 0.3f), stemW, Math.round(s * 0.16f), col);
        K18.a(g, cx - s * 0.04f, cy + s * 0.24f, s * 0.16f, col);
    }

    private static void b(GuiGraphicsExtractor g, Identifier tex, int x, int y, int s) {
        K20.a(g, tex, x, y, 8, 8, 8, 8, s);
        K20.a(g, tex, x, y, 40, 8, 8, 8, s);
    }

    private int b(GuiGraphicsExtractor g, int cx, int cw, int sy, int cardBorder) {
        boolean chov;
        List<K12.C80> packs = K12.a;
        long now = System.currentTimeMillis();
        float ga0 = K18.h;
        int total = packs.size();
        if (this.bQ == null || this.bQ.length != total) {
            this.bQ = new float[total];
            this.bR = new boolean[total];
        }
        int cols = 3;
        int gap = 16;
        int bw = 240;
        int bh = 88;
        int headRoom = 26;
        int rowGap = headRoom + 18;
        int topPad = headRoom + 6;
        K12.C80 creator = packs.get(0);
        int pink = -36941;
        int cbw = 272;
        int cbx = cx + (cw - cbw) / 2;
        int cby = sy + topPad;
        float craw = (float)(now - this.af) / 360.0f;
        boolean bl = chov = craw > 0.0f && this.aU >= (float)cbx && this.aU < (float)(cbx + cbw) && this.aV >= (float)(cby - headRoom) && this.aV < (float)(cby + bh);
        if (chov && !this.bR[0]) {
            LethalAuctionClient.playClick();
        }
        this.bR[0] = chov;
        this.bQ[0] = this.bQ[0] + ((chov ? 1.0f : 0.0f) - this.bQ[0]) * 0.22f;
        float chp = this.bQ[0];
        if (craw > 0.0f) {
            float cease = K20.b(Math.min(1.0f, craw));
            float cgrow = 1.0f - (float)Math.pow(1.0f - Math.min(1.0f, craw), 3.0);
            int cdy = Math.round((1.0f - cease) * 18.0f);
            K18.h = ga0 * Math.min(1.0f, craw * 1.5f);
            int gpx = Math.round(chp * 5.0f);
            int ex = cbx - gpx;
            int ey = cby + cdy - gpx;
            int ew = cbw + gpx * 2;
            int eh = bh + gpx * 2;
            int acc = K18.a(pink, this.am, chp);
            float cpulse = 0.1f + 0.03f * (float)Math.sin((double)now / 750.0) + chp * 0.13f;
            K18.a(g, ex - 4, ey - 4, ew + 8, eh + 8, 14, K18.a(pink, cpulse));
            K18.a(g, ex, ey, ew, eh, 11, this.a(-15724011), pink);
            int hs = 3;
            int faceW = 8 * hs;
            int tileW = faceW + 8;
            int tileH = faceW + 8;
            int tgap = 6;
            int hy = ey - 18;
            int cshown = Math.min(4, creator.c().size());
            int tW = cshown * tileW + (cshown - 1) * tgap;
            int hxC = ex + (ew - tW) / 2;
            for (int h = 0; h < cshown; ++h) {
                int tx = hxC + h * (tileW + tgap);
                K18.a(g, tx, hy, tileW, tileH, 7, this.a(-15987951), K18.a(pink, 0.6f));
                K20.b(g, creator.c().get(h).c(), tx + (tileW - faceW) / 2, hy + (tileH - faceW) / 2, hs);
            }
            K18.a(g, creator.b(), (float)ex + 18.0f, (float)(ey + 34), 15.5f, pink, K18.c);
            K18.a(g, "Exclusive figures", (float)ex + 18.0f, (float)(ey + 52), 11.0f, -7568235, K18.a);
            K18.a(g, "Open box", (float)ex + 18.0f, (float)(ey + eh - 16), 12.0f, acc, K18.c);
            K20.a(g, (float)(ex + ew - 26) + chp * 3.0f, (float)(ey + eh - 22), 6, acc, false);
            int fUW = ew - 32;
            int cuw = Math.max(4, Math.round((float)fUW * cgrow));
            K18.a(g, ex + 16 + (fUW - cuw) / 2, ey + eh - 6, cuw, 3, 2, K18.a(pink, 0.82f + chp * 0.15f));
            K18.h = ga0;
            this.a(cbx, cby - headRoom, cbw, bh + headRoom, () -> {
                this.ae = 0;
                this.af = System.currentTimeMillis();
            });
        }
        int gridW = cols * bw + (cols - 1) * gap;
        int startX = cx + Math.max(0, (cw - gridW) / 2);
        int rows = (packs.size() - 1 + cols - 1) / cols;
        int baseY = cby + bh + rowGap;
        for (int i = 1; i < packs.size(); ++i) {
            boolean hov;
            int gi = i - 1;
            int hi = i;
            int bx = startX + gi % cols * (bw + gap);
            int by = baseY + gi / cols * (bh + rowGap);
            int pc = this.b(i);
            float raw = (float)(now - this.af - (long)hi * 80L) / 360.0f;
            boolean bl2 = hov = raw > 0.0f && this.aU >= (float)bx && this.aU < (float)(bx + bw) && this.aV >= (float)(by - headRoom) && this.aV < (float)(by + bh);
            if (hov && !this.bR[hi]) {
                LethalAuctionClient.playClick();
            }
            this.bR[hi] = hov;
            int n = hi;
            this.bQ[n] = this.bQ[n] + ((hov ? 1.0f : 0.0f) - this.bQ[hi]) * 0.22f;
            float hp = this.bQ[hi];
            if (raw <= 0.0f) continue;
            float ease = K20.b(Math.min(1.0f, raw));
            float grow = 1.0f - (float)Math.pow(1.0f - Math.min(1.0f, raw), 3.0);
            int dy = Math.round((1.0f - ease) * 18.0f);
            K18.h = ga0 * Math.min(1.0f, raw * 1.5f);
            int gpx = Math.round(hp * 5.0f);
            int ex = bx - gpx;
            int ey = by + dy - gpx;
            int ew = bw + gpx * 2;
            int eh = bh + gpx * 2;
            int accent = K18.a(pc, this.am, hp);
            float pulse = 0.09f + 0.025f * (float)Math.sin((double)now / 950.0) + hp * 0.13f;
            K18.a(g, ex - 4, ey - 4, ew + 8, eh + 8, 14, K18.a(pc, pulse));
            K18.a(g, ex, ey, ew, eh, 11, this.a(-15724011), pc);
            int hs = 3;
            int faceW = 8 * hs;
            int tileW = faceW + 8;
            int tileH = faceW + 8;
            int tgap = 6;
            int hy = ey - 18;
            K12.C80 pack = packs.get(i);
            int shown = Math.min(4, pack.c().size());
            int extra = pack.c().size() - shown;
            int chipW = extra > 0 ? 28 : 0;
            int headW = shown * tileW + (shown - 1 + (extra > 0 ? 1 : 0)) * tgap + chipW;
            int hxStart = ex + (ew - headW) / 2;
            for (int h = 0; h < shown; ++h) {
                int tx = hxStart + h * (tileW + tgap);
                K18.a(g, tx, hy, tileW, tileH, 7, this.a(-15987951), K18.a(pc, 0.55f));
                K20.b(g, pack.c().get(h).c(), tx + (tileW - faceW) / 2, hy + (tileH - faceW) / 2, hs);
            }
            if (extra > 0) {
                int tx = hxStart + shown * (tileW + tgap);
                K18.a(g, tx, hy, chipW, tileH, 7, this.a(-15724011), K18.a(pc, 0.55f));
                K18.b(g, "+" + extra, (float)tx + (float)chipW / 2.0f, (float)hy + (float)tileH / 2.0f, 11.0f, accent, K18.c);
            }
            K18.a(g, pack.b(), (float)ex + 18.0f, (float)(ey + 34), 15.5f, -789515, K18.c);
            K18.a(g, pack.c().size() + " figures", (float)ex + 18.0f, (float)(ey + 52), 11.0f, -7568235, K18.a);
            if (pack.a().equals("christmas")) {
                String tag = "Holiday Special";
                float ts = 9.0f;
                int nbw = Math.round(K18.a(tag, ts, K18.c) + 16.0f);
                int nbh = 18;
                int nbx = ex + ew - nbw - 9;
                int nby = ey + 8;
                float gl = 0.4f + 0.22f * (float)((Math.sin((double)now / 420.0) + 1.0) / 2.0);
                K18.a(g, nbx - 3, nby - 3, nbw + 6, nbh + 6, 11, K18.a(0xFFE74C3C, gl));
                K18.a(g, nbx, nby, nbw, nbh, 9, 0xFFC0392B);
                K18.b(g, tag, (float)nbx + (float)nbw / 2.0f, (float)nby + (float)nbh / 2.0f, ts, 0xFFFFF4D6, K18.c);
            }
            K18.a(g, "Open box", (float)ex + 18.0f, (float)(ey + eh - 16), 12.0f, accent, K18.c);
            K20.a(g, (float)(ex + ew - 26) + hp * 3.0f, (float)(ey + eh - 22), 6, accent, false);
            int fullUW = ew - 32;
            int uw = Math.max(4, Math.round((float)fullUW * grow));
            K18.a(g, ex + 16 + (fullUW - uw) / 2, ey + eh - 6, uw, 3, 2, K18.a(pc, 0.82f + hp * 0.15f));
            K18.h = ga0;
            int fi = i;
            this.a(bx, by + dy - headRoom, bw, bh + headRoom, () -> {
                this.ae = fi;
                this.af = System.currentTimeMillis();
            });
        }
        K18.h = ga0;
        return baseY + rows * (bh + rowGap);
    }

    private static int a(float h, float s, float v) {
        float g;
        float r;
        h = (h % 1.0f + 1.0f) % 1.0f;
        int i = (int)(h * 6.0f) % 6;
        float f = h * 6.0f - (float)((int)(h * 6.0f));
        float p = v * (1.0f - s);
        float q = v * (1.0f - f * s);
        float t = v * (1.0f - (1.0f - f) * s);
        float bch = switch (i) {
            case 0 -> {
                r = v;
                g = t;
                yield p;
            }
            case 1 -> {
                r = q;
                g = v;
                yield p;
            }
            case 2 -> {
                r = p;
                g = v;
                yield t;
            }
            case 3 -> {
                r = p;
                g = q;
                yield v;
            }
            case 4 -> {
                r = t;
                g = p;
                yield v;
            }
            default -> {
                r = v;
                g = p;
                yield q;
            }
        };
        return 0xFF000000 | (int)(r * 255.0f) << 16 | (int)(g * 255.0f) << 8 | (int)(bch * 255.0f);
    }

    private int c(GuiGraphicsExtractor g, int cx, int cw, int sy, int cardBorder) {
        List<K12.C80> packs = K12.a;
        int idx = Math.max(0, Math.min(this.ae, packs.size() - 1));
        K12.C80 pack = packs.get(idx);
        int pc = this.b(idx);
        boolean bHov = this.aU >= (float)cx && this.aU < (float)(cx + 122) && this.aV >= (float)sy && this.aV < (float)(sy + 30);
        K18.a(g, cx, sy, 122, 30, 9, this.a(-15462119), bHov ? pc : cardBorder);
        K20.a(g, (float)(cx + 16), (float)(sy + 10), 5, bHov ? -789515 : -7568235, true);
        K18.a(g, "All packs", (float)cx + 32.0f, (float)(sy + 15), 11.5f, bHov ? -789515 : -7568235, K18.c);
        this.a(cx, sy, 122, 30, () -> {
            this.ae = -1;
            this.af = System.currentTimeMillis();
        });
        K18.a(g, cx + 140, sy + 7, 4, 16, 2, pc);
        K18.a(g, pack.b(), (float)cx + 152.0f, (float)(sy + 15), 15.0f, -789515, K18.c);
        return this.a(g, cx, cw, sy + 46, pack, cardBorder, pc);
    }

    private int a(GuiGraphicsExtractor g, int cx, int cw, int y, K12.C80 pack, int cardBorder, int pc) {
        int cols = 4;
        int gap = 12;
        int cardW = (cw - (cols - 1) * gap) / cols;
        int cardH = 166;
        int rowGap = 12;
        long now = System.currentTimeMillis();
        float ga0 = K18.h;
        int col = 0;
        int rowY = y;
        List<K12.C79> figs = K12.packFigs(pack);
        for (int i = 0; i < figs.size(); ++i) {
            K12.C79 fig = figs.get(i);
            int fx = cx + col * (cardW + gap);
            float raw = (float)(now - this.af - (long)i * 55L) / 320.0f;
            if (raw > 0.0f) {
                boolean hov;
                float ease = 1.0f - (float)Math.pow(1.0f - Math.min(1.0f, raw), 3.0);
                int ry = rowY + Math.round((1.0f - ease) * 14.0f);
                K18.h = ga0 * Math.min(1.0f, raw * 1.6f);
                boolean on = fig.a().equals(K9.aI);
                boolean bl = hov = this.aU >= (float)fx && this.aU < (float)(fx + cardW) && this.aV >= (float)ry && this.aV < (float)(ry + cardH);
                if (on) {
                    K18.a(g, fx - 3, ry - 3, cardW + 6, cardH + 6, 12, K18.a(this.ak, 0.16f));
                    K18.a(g, fx, ry, cardW, cardH, 10, this.a(-15001054), this.ak);
                } else {
                    K18.a(g, fx, ry, cardW, cardH, 10, this.a(-15462119), hov ? pc : cardBorder);
                }
                K18.a(g, fx + 8, ry + 8, cardW - 16, 116, 7, this.a(-15987951));
                K20.a(g, K12.tex(fig), fx + cardW / 2, ry + 16, 3);
                if (on) {
                    K18.a(g, fx + cardW - 15, ry + 15, 6.5f, this.ak);
                    K18.a(g, fx + cardW - 15, ry + 15, 3.0f, -16052716);
                }
                int nameColor = on ? K18.a(this.ak, -1, 0.15f) : -2039834;
                K18.b(g, K20.a(fig.b(), cardW - 16, 12.0f, K18.c), (float)fx + (float)cardW / 2.0f, (float)(ry + 140), 12.0f, nameColor, K18.c);
                K18.b(g, on ? "Equipped" : pack.b(), (float)fx + (float)cardW / 2.0f, (float)(ry + 156), 9.0f, on ? this.am : -7568235, K18.a);
                K18.h = ga0;
                this.a(fx, ry, cardW, cardH, () -> this.a(fig));
            }
            if (++col < cols) continue;
            col = 0;
            rowY += cardH + rowGap;
        }
        K18.h = ga0;
        return (col > 0 ? rowY + cardH : rowY) + 4;
    }

    private int a(GuiGraphicsExtractor g, int cx, int cw, int y, K12.C80 pack, int cardBorder) {
        int cols = 4;
        int gap = 12;
        int cardW = (cw - (cols - 1) * gap) / cols;
        int cardH = 166;
        int rowGap = 12;
        int col = 0;
        int rowY = y;
        for (K12.C79 fig : K12.packFigs(pack)) {
            int fx = cx + col * (cardW + gap);
            boolean on = fig.a().equals(K9.aI);
            if (on) {
                K18.a(g, fx - 3, rowY - 3, cardW + 6, cardH + 6, 12, K18.a(this.ak, 0.16f));
                K18.a(g, fx, rowY, cardW, cardH, 10, this.a(-15001054), this.ak);
            } else {
                K18.a(g, fx, rowY, cardW, cardH, 10, this.a(-15462119), cardBorder);
            }
            K18.a(g, fx + 8, rowY + 8, cardW - 16, 116, 7, this.a(-15987951));
            K20.a(g, K12.tex(fig), fx + cardW / 2, rowY + 16, 3);
            if (on) {
                K18.a(g, fx + cardW - 15, rowY + 15, 6.5f, this.ak);
                K18.a(g, fx + cardW - 15, rowY + 15, 3.0f, -16052716);
            }
            int nameColor = on ? K18.a(this.ak, -1, 0.15f) : -2039834;
            K18.b(g, K20.a(fig.b(), cardW - 16, 12.0f, K18.c), (float)fx + (float)cardW / 2.0f, (float)(rowY + 140), 12.0f, nameColor, K18.c);
            K18.b(g, on ? "Equipped" : pack.b(), (float)fx + (float)cardW / 2.0f, (float)(rowY + 156), 9.0f, on ? this.am : -7568235, K18.a);
            this.a(fx, rowY, cardW, cardH, () -> this.a(fig));
            if (++col < cols) continue;
            col = 0;
            rowY += cardH + rowGap;
        }
        return (col > 0 ? rowY + cardH : rowY) + 4;
    }

    private int b(GuiGraphicsExtractor g, int cx, int cw, int y, int cardBorder, int head) {
        String[][] emotes = new String[][]{{"popcorn", "Popcorn"}};
        boolean has = K12.a() != null;
        K18.a(g, "Emotes", (float)cx + 2.0f, (float)(y + 10), 12.5f, -789515, K18.c);
        int rowY = y + 20;
        int cols = 4;
        int gap = 12;
        int cardW = (cw - (cols - 1) * gap) / cols;
        int cardH = 150;
        int col = 0;
        for (String[] em : emotes) {
            int fx = cx + col * (cardW + gap);
            K18.a(g, fx, rowY, cardW, cardH, 10, this.a(-15462119), cardBorder);
            K18.a(g, fx + 8, rowY + 8, cardW - 16, 100, 7, this.a(-15987951));
            K18.b(g, K22.a(60156), (float)fx + (float)cardW / 2.0f, (float)(rowY + 64), 26.0f, head, K22.a);
            K18.b(g, em[1], (float)fx + (float)cardW / 2.0f, (float)(rowY + 124), 12.0f, -2039834, K18.c);
            K18.b(g, has ? "Click to play" : "Equip a figure first", (float)fx + (float)cardW / 2.0f, (float)(rowY + 140), 9.0f, has ? this.am : -7568235, K18.a);
            String id = em[0];
            if (has) {
                this.a(fx, rowY, cardW, cardH, () -> {
                    K12.d(id);
                    this.onClose();
                });
            }
            if (++col < cols) continue;
            col = 0;
            rowY += cardH + 12;
        }
        return (col > 0 ? rowY + cardH : rowY) + 4;
    }

    private int c(GuiGraphicsExtractor g, int rx, int rw, int y, int cardFill, int cardBorder) {
        int idx;
        int h = 40;
        int cardW = 150;
        int gap = 8;
        int innerX = rx + 24;
        int innerW = rw - 48;
        int perPage = Math.max(1, (innerW + gap) / (cardW + gap));
        int pages = Math.max(1, (ah.length + perPage - 1) / perPage);
        if (this.ac >= pages) {
            this.ac = pages - 1;
        }
        if (pages > 1) {
            this.a(g, rx, y + 8, 20, h - 16, "\u2039", this.a(-15395813), -13356484, -789515, () -> {
                this.ac = Math.max(0, this.ac - 1);
            });
            this.a(g, rx + rw - 20, y + 8, 20, h - 16, "\u203a", this.a(-15395813), -13356484, -789515, () -> {
                this.ac = Math.min(pages - 1, this.ac + 1);
            });
        }
        int start = this.ac * perPage;
        for (int i = 0; i < perPage && (idx = start + i) < ah.length; ++i) {
            int cxp = innerX + i * (cardW + gap);
            boolean on = this.ad == idx;
            K18.a(g, cxp, y, cardW, h, 10, on ? this.al : cardFill, on ? this.ak : cardBorder);
            K18.a(g, cxp + 18, (float)y + (float)h / 2.0f, 4.0f, on ? this.am : -7568235);
            K18.a(g, ah[idx], (float)(cxp + 32), (float)y + (float)h / 2.0f + 4.0f, 11.0f, on ? this.am : -789515, K18.c);
            int fi = idx;
            this.a(cxp, y, cardW, h, () -> {
                this.ad = fi;
            });
        }
        return y + h + 10;
    }

    private void d(GuiGraphicsExtractor g, int px, int py, int pw, int ph, int cardBorder) {
        K18.a(g, px, py, pw, ph, 12, this.a(this.a(-16053235, 0.05f)), cardBorder);
        K18.a(g, "PREVIEW", (float)px + 16.0f, (float)(py + 20), 10.0f, -7568235, K18.b);
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            K18.b(g, "Join a world to see", (float)px + (float)pw / 2.0f, (float)py + (float)ph / 2.0f - 8.0f, 11.0f, -5001030, K18.b);
            K18.b(g, "yourself wearing them", (float)px + (float)pw / 2.0f, (float)py + (float)ph / 2.0f + 8.0f, 11.0f, -5001030, K18.b);
            return;
        }
        int x0 = Math.round(this.W + (float)(px + 10) * this.V);
        int y0 = Math.round(this.X + (float)(py + 34) * this.V);
        int x1 = Math.round(this.W + (float)(px + pw - 10) * this.V);
        int y1 = Math.round(this.X + (float)(py + ph - 10) * this.V);
        int size = Math.round((float)(y1 - y0) * 0.34f);
        InventoryScreen.extractEntityInInventoryFollowsMouse((GuiGraphicsExtractor)g, (int)x0, (int)y0, (int)x1, (int)y1, (int)size, (float)0.0625f, (float)this.aX, (float)this.aY, (LivingEntity)mc.player);
    }

    private int a(GuiGraphicsExtractor g, int rx, int rw, int y, K6.C74 slot, int cardFill, int cardBorder) {
        Map<K6.C74, K6.C75> worn = K6.b(K9.aG);
        K6.C75 current = worn.get((Object)slot);
        if (current != null) {
            this.a(g, 927, y - 30, 86, 22, "Take off", this.a(-15395813), -13356484, -789515, () -> K6.a(slot));
        }
        int cols = 3;
        int gap = 10;
        int cw = (rw - (cols - 1) * gap) / cols;
        int col = 0;
        int cardY = y;
        for (K6.C72 item : K6.b) {
            if (item.c != slot) continue;
            int cx = rx + col * (cw + gap);
            this.a(g, cx, cardY, cw, item, current, cardFill, cardBorder);
            if (++col < cols) continue;
            col = 0;
            cardY += 138;
        }
        return (col > 0 ? cardY + 138 : cardY) + 6;
    }

    private void a(GuiGraphicsExtractor g, int cx, int y, int cw, K6.C72 item, K6.C75 current, int cardFill, int cardBorder) {
        int shownVariant;
        boolean wearing = current != null && current.a() == item;
        int n = shownVariant = wearing ? current.b() : 0;
        if (wearing) {
            K18.a(g, cx - 3, y - 3, cw + 6, 126, 12, K18.a(this.ak, 0.16f));
            K18.a(g, cx, y, cw, 120, 10, cardFill, this.ak);
        } else {
            K18.a(g, cx, y, cw, 120, 10, cardFill, cardBorder);
        }
        K18.a(g, (float)cx + (float)cw / 2.0f, y + 38, 34.0f, 0x14FFFFFF);
        K18.a(g, (float)cx + (float)cw / 2.0f, y + 38, 26.0f, 0x10FFFFFF);
        this.a(g, item, item.d.get(shownVariant), (float)cx + (float)cw / 2.0f, (float)(y + 38));
        K18.b(g, item.b, (float)cx + (float)cw / 2.0f, (float)(y + 78), 12.0f, wearing ? K18.a(this.ak, -1, 0.2f) : -789515, K18.c);
        if (item.d.size() == 1) {
            int bw = 90;
            int bx = Math.round((float)cx + (float)cw / 2.0f - (float)bw / 2.0f);
            if (wearing) {
                this.a(g, bx, y + 90, bw, 22, "Wearing", this.al, this.ak, -1, () -> K6.a(item, 0));
            } else {
                this.a(g, bx, y + 90, bw, 22, "Wear", this.a(-15395813), -13356484, -789515, () -> K6.a(item, 0));
            }
            return;
        }
        int v = 0;
        while (v < item.d.size()) {
            boolean on;
            K6.C73 pal = item.d.get(v);
            float dx = (float)cx + (float)cw / 2.0f + (float)(v - 1) * 30.0f;
            float dy = y + 101;
            boolean bl = on = wearing && current.b() == v;
            if (on) {
                K18.a(g, dx, dy, 11.5f, -1);
            }
            K18.a(g, dx, dy, 10.0f, 0xFF000000 | pal.b());
            K18.a(g, dx + 3.5f, dy + 3.5f, 4.0f, 0xFF000000 | pal.c());
            int variant = v++;
            this.a(Math.round(dx - 12.0f), Math.round(dy - 12.0f), 24, 24, () -> K6.a(item, variant));
        }
    }

    private int p(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        K18.b(g, K22.a(60426), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Cosmetics", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Hats and shoes. They sit over your helmet and boots too. Other Lethal Client users see them.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        int px = 235;
        int py = Math.max(t + 110, 62);
        int pw = 220;
        int ph = 336;
        K18.a(g, px, py, pw, ph, 12, this.a(this.a(-16053235, 0.05f)), cardBorder);
        K18.a(g, "PREVIEW", (float)(px + 16), (float)(py + 20), 10.0f, -7568235, K18.b);
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            K18.b(g, "Join a world to see", (float)px + (float)pw / 2.0f, (float)py + (float)ph / 2.0f - 8.0f, 11.0f, -5001030, K18.b);
            K18.b(g, "yourself wearing them", (float)px + (float)pw / 2.0f, (float)py + (float)ph / 2.0f + 8.0f, 11.0f, -5001030, K18.b);
        } else {
            int x0 = Math.round(this.W + (float)(px + 10) * this.V);
            int y0 = Math.round(this.X + (float)(py + 30) * this.V);
            int x1 = Math.round(this.W + (float)(px + pw - 10) * this.V);
            int y1 = Math.round(this.X + (float)(py + ph - 10) * this.V);
            int size = Math.round((float)(y1 - y0) * 0.36f);
            InventoryScreen.extractEntityInInventoryFollowsMouse((GuiGraphicsExtractor)g, (int)x0, (int)y0, (int)x1, (int)y1, (int)size, (float)0.0625f, (float)this.aX, (float)this.aY, (LivingEntity)mc.player);
        }
        Map<K6.C74, K6.C75> worn = K6.b(K9.aG);
        int x = 467;
        int y = t + 110;
        for (K6.C74 slot : K6.C74.values()) {
            if (slot == K6.C74.AUDIO) continue;
            K18.a(g, slot.title, (float)(x + 2), (float)(y + 10), 12.5f, -789515, K18.c);
            K6.C75 current = worn.get((Object)slot);
            if (current != null) {
                this.a(g, 927, y - 2, 86, 22, "Take off", this.a(-15395813), -13356484, -789515, () -> K6.a(slot));
            }
            y += 26;
            int cw = (1013 - x - 24) / 3;
            int cx = x;
            for (K6.C72 item : K6.b) {
                int shownVariant;
                if (item.c != slot) continue;
                boolean wearing = current != null && current.a() == item;
                int n = shownVariant = wearing ? current.b() : 0;
                if (wearing) {
                    K18.a(g, cx - 3, y - 3, cw + 6, 126, 12, K18.a(this.ak, 0.16f));
                    K18.a(g, cx, y, cw, 120, 10, cardFill, this.ak);
                } else {
                    K18.a(g, cx, y, cw, 120, 10, cardFill, cardBorder);
                }
                K18.a(g, (float)cx + (float)cw / 2.0f, y + 38, 34.0f, 0x14FFFFFF);
                K18.a(g, (float)cx + (float)cw / 2.0f, y + 38, 26.0f, 0x10FFFFFF);
                this.a(g, item, item.d.get(shownVariant), (float)cx + (float)cw / 2.0f, (float)(y + 38));
                K18.b(g, item.b, (float)cx + (float)cw / 2.0f, (float)(y + 78), 12.0f, wearing ? K18.a(this.ak, -1, 0.2f) : -789515, K18.c);
                if (item.d.size() == 1) {
                    int bw = 90;
                    int bx = Math.round((float)cx + (float)cw / 2.0f - (float)bw / 2.0f);
                    if (wearing) {
                        this.a(g, bx, y + 90, bw, 22, "Wearing", this.al, this.ak, -1, () -> K6.a(item, 0));
                    } else {
                        this.a(g, bx, y + 90, bw, 22, "Wear", this.a(-15395813), -13356484, -789515, () -> K6.a(item, 0));
                    }
                    cx += cw + 12;
                    continue;
                }
                int v = 0;
                while (v < item.d.size()) {
                    boolean on;
                    K6.C73 pal = item.d.get(v);
                    float dx = (float)cx + (float)cw / 2.0f + (float)(v - 1) * 30.0f;
                    float dy = y + 101;
                    boolean bl = on = wearing && current.b() == v;
                    if (on) {
                        K18.a(g, dx, dy, 11.5f, -1);
                    }
                    K18.a(g, dx, dy, 10.0f, 0xFF000000 | pal.b());
                    K18.a(g, dx + 3.5f, dy + 3.5f, 4.0f, 0xFF000000 | pal.c());
                    int variant = v++;
                    this.a(Math.round(dx - 12.0f), Math.round(dy - 12.0f), 24, 24, () -> K6.a(item, variant));
                }
                cx += cw + 12;
            }
            y += 138;
        }
        return Math.max(t + 110 + ph, y) + 10;
    }

    private int d(GuiGraphicsExtractor g, int t, int cardFill, int cardBorder, int head) {
        K18.b(g, "\ue025", 253.0f, (float)(t + 82), 15.0f, -1, K14.c());
        K18.a(g, "Stickers", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Decorate your nametag \u2014 everyone running Lethal Client sees it. Click to equip; click again to remove.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        List<K8.C77> all = K8.a;
        String worn = K9.aH;
        int left = 241;
        int right = 1013;
        int cols = 6;
        int gap = 12;
        int cw = (right - left - gap * (cols - 1)) / cols;
        int ch = 94;
        int y0 = t + 122;
        for (int i = 0; i < all.size(); ++i) {
            int border;
            K8.C77 s = all.get(i);
            int col = i % cols;
            int row = i / cols;
            int cx = left + col * (cw + gap);
            int cy = y0 + row * (ch + gap);
            boolean on = s.a().equals(worn);
            int n = border = on ? this.ak : cardBorder;
            if (on) {
                K18.a(g, cx - 3, cy - 3, cw + 6, ch + 6, 12, K18.a(this.ak, 0.16f));
            }
            K18.a(g, cx, cy, cw, ch, 10, cardFill, border);
            K18.a(g, (float)cx + (float)cw / 2.0f, cy + 40, 27.0f, 0x14FFFFFF);
            K18.b(g, s.c(), (float)cx + (float)cw / 2.0f, (float)(cy + 46), 30.0f, -1, K14.c());
            K18.b(g, s.b(), (float)cx + (float)cw / 2.0f, (float)(cy + ch - 14), 11.0f, on ? K18.a(this.ak, -1, 0.2f) : -789515, K18.c);
            if (on) {
                K18.b(g, "\u2713 Equipped", (float)cx + (float)cw / 2.0f, (float)(cy + 15), 8.0f, K18.a(this.ak, -1, 0.3f), K18.b);
            }
            String id = s.a();
            this.a(cx, cy, cw, ch, () -> K8.d(id));
        }
        int rows = (all.size() + cols - 1) / cols;
        return y0 + rows * (ch + gap) + 20;
    }

    private void a(GuiGraphicsExtractor g, K6.C72 item, K6.C73 pal, float cx, float cy) {
        int p = 0xFF000000 | pal.b();
        int s2 = 0xFF000000 | pal.c();
        int a = 0xFF000000 | pal.d();
        int x = Math.round(cx);
        int y = Math.round(cy);
        switch (item.a) {
            case "tophat": {
                K18.a(g, x - 34, y + 16, 68, 8, 3, p);
                K18.a(g, x - 20, y - 26, 40, 44, 4, p);
                K18.a(g, x - 20, y + 6, 40, 7, s2);
                break;
            }
            case "beanie": {
                K18.a(g, x - 26, y - 18, 52, 40, 20, p);
                K18.a(g, x - 28, y + 12, 56, 12, 4, s2);
                K18.a(g, x, y - 22, 8.0f, a);
                break;
            }
            case "cap": {
                K18.a(g, x - 24, y - 16, 48, 34, 18, p);
                K18.a(g, x - 10, y + 12, 46, 8, 4, s2);
                K18.a(g, x - 6, y - 6, 12, 9, 2, a);
                break;
            }
            case "backwardscap": {
                K18.a(g, x - 24, y - 16, 48, 34, 18, p);
                K18.a(g, x - 36, y + 12, 46, 8, 4, s2);
                K18.a(g, x + 6, y - 6, 14, 10, 2, a);
                break;
            }
            case "jordanlows":
            case "basketball":
            case "running":
            case "jordan1_chicago":
            case "dunk_panda":
            case "airmax95_neon": {
                boolean high = item.a.equals("basketball") || item.a.equals("jordan1_chicago");
                int top = high ? y - 22 : y - 8;
                K18.a(g, x - 26, top, 30, y + 14 - top, 6, p);
                K18.a(g, x - 26, y - 6, 56, 20, 8, p);
                K18.a(g, x - 30, y + 12, 64, 8, 4, s2);
                if (high) {
                    K18.a(g, x - 26, top + 8, 30, 6, 3, a);
                    K18.a(g, x - 14, y - 2, 30, 6, 3, a);
                    break;
                }
                if (item.a.equals("running") || item.a.equals("airmax95_neon")) {
                    K18.a(g, x - 16, y + 2, 38, 4, 2, a);
                    K18.a(g, x - 8, y - 4, 22, 4, 2, a);
                    K18.a(g, x - 30, y + 10, 64, 10, 5, s2);
                    break;
                }
                K18.a(g, x + 12, y - 6, 18, 18, 8, s2);
                K18.a(g, x - 26, top, 10, y + 14 - top, 4, s2);
                K18.a(g, x - 26, top, 30, 4, 2, s2);
                K18.a(g, x - 18, y + 2, 30, 4, 2, a);
                break;
            }
            case "headphones": {
                K18.a(g, x - 26, y - 20, 52, 10, 5, s2);
                K18.a(g, x - 26, y - 16, 6, 24, 3, s2);
                K18.a(g, x + 20, y - 16, 6, 24, 3, s2);
                K18.a(g, x - 30, y - 8, 12, 20, 5, p);
                K18.a(g, x + 18, y - 8, 12, 20, 5, p);
                K18.a(g, x - 27, y - 4, 5, 12, 2, a);
                K18.a(g, x + 22, y - 4, 5, 12, 2, a);
                break;
            }
        }
    }

    private int q(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        K18.b(g, K22.a(60081), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Utilities", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "FPS & ping display, freelook and zoom. Keys can also be changed in Minecraft's Controls.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        int y = t + 116;
        K18.a(g, "FPS & Ping", 243.0f, (float)(y + 8), 12.5f, -789515, K18.c);
        K18.a(g, 241, y += 22, 765, 120, 12, this.a(this.a(-16053235, 0.05f)), cardBorder);
        K18.a(g, "PREVIEW", 257.0f, (float)(y + 18), 10.0f, -7568235, K18.b);
        float ps = 1.5f;
        float pw = K30.d.b() / K30.a() * ps;
        K30.a(g, 623.5f - pw / 2.0f, (float)(y + 60) - 50.0f * ps / 2.0f, ps);
        K18.a(g, 241, y += 132, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Show on screen", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Drag it anywhere and make it bigger or smaller.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 806, y + 13, 110, 24, "Edit position", this.al, K18.a(this.ak, -16777216, 0.15f), this.am, () -> {
            K9.y = true;
            K9.b();
            this.minecraft.gui.setScreen((Screen)new K19(this, K30.d));
        });
        this.a(g, 960, y + 25, K9.y, () -> {
            K9.y = !K9.y;
            K9.b();
        });
        K18.a(g, 241, y += 62, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "FPS", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Frames per second. Green at 60 or more, yellow at 30 or more, red below that.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 960, y + 25, K9.z, () -> {
            K9.z = !K9.z;
            K9.b();
        });
        K18.a(g, 241, y += 62, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Ping", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Your connection to the server in ms. Green under 80, yellow under 150, red above.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 960, y + 25, K9.A, () -> {
            K9.A = !K9.A;
            K9.b();
        });
        y += 62;
        K18.a(g, "Freelook", 243.0f, (float)((y += 14) + 8), 12.5f, -789515, K18.c);
        K18.a(g, 241, y += 22, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Freelook", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Look around without turning your player. Let go and you look where you were before.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 806, y + 13, K40.a);
        this.a(g, 960, y + 25, K9.K, () -> {
            K9.K = !K9.K;
            K9.b();
        });
        K18.a(g, 241, y += 62, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Key works by", 257.0f, (float)(y + 25), 11.5f, -3947581, K18.b);
        this.a(g, 345, y + 13, K9.L, (Boolean on) -> {
            K9.L = on;
        });
        K18.a(g, "Third person while looking", 690.0f, (float)(y + 25), 11.5f, -3947581, K18.b);
        this.a(g, 960, y + 25, K9.M, () -> {
            K9.M = !K9.M;
            K9.b();
        });
        y += 62;
        K18.a(g, "Zoom", 243.0f, (float)((y += 14) + 8), 12.5f, -789515, K18.c);
        K18.a(g, 241, y += 22, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Zoom", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Zooms in smoothly. Your hand stays normal and the mouse slows down to aim easier.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 806, y + 13, K40.b);
        this.a(g, 960, y + 25, K9.N, () -> {
            K9.N = !K9.N;
            K9.b();
        });
        K18.a(g, 241, y += 62, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Key works by", 257.0f, (float)(y + 25), 11.5f, -3947581, K18.b);
        this.a(g, 345, y + 13, K9.O, (Boolean on) -> {
            K9.O = on;
        });
        K18.a(g, "Zoom amount", 690.0f, (float)(y + 25), 11.5f, -3947581, K18.b);
        this.a(g, 850, y + 13, 26, 24, "-", this.a(-15395813), -13356484, -789515, () -> {
            K9.P = Math.max(1.5f, K9.P - 0.5f);
            K9.b();
        });
        K18.b(g, String.format(Locale.ROOT, "%.1fx", Float.valueOf(K9.P)), 913.0f, (float)(y + 25), 12.0f, -789515, K18.c);
        this.a(g, 950, y + 13, 26, 24, "+", this.a(-15395813), -13356484, -789515, () -> {
            K9.P = Math.min(10.0f, K9.P + 0.5f);
            K9.b();
        });
        K18.a(g, 241, y += 62, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Scroll to zoom more", 257.0f, (float)(y + 25), 11.5f, -3947581, K18.b);
        this.a(g, 450, y + 25, K9.Q, () -> {
            K9.Q = !K9.Q;
            K9.b();
        });
        K18.a(g, "Smooth zoom", 690.0f, (float)(y + 25), 11.5f, -3947581, K18.b);
        this.a(g, 960, y + 25, K9.R, () -> {
            K9.R = !K9.R;
            K9.b();
        });
        K18.a(g, 241, y += 62, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Zoom sound", 257.0f, (float)(y + 18), 11.5f, -3947581, K18.b);
        K18.a(g, "Plays the spyglass sound when you zoom in and out.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 960, y + 25, K9.S, () -> {
            K9.S = !K9.S;
            K9.b();
        });
        y += 62;
        K18.a(g, "Interface", 243.0f, (float)((y += 14) + 8), 12.5f, -789515, K18.c);
        K18.a(g, 241, y += 22, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "See-through menus", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Hides the dark blur behind inventories and menus, so you can watch the world while they're open.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 960, y + 25, K9.seeThroughGui, () -> {
            K9.seeThroughGui = !K9.seeThroughGui;
            K9.b();
        });
        y += 62;
        K9.C = this.bs.b.trim().isEmpty() ? "1m" : this.bs.b.trim();
        K18.a(g, "Safety", 243.0f, (float)((y += 14) + 8), 12.5f, -789515, K18.c);
        K18.a(g, 241, y += 22, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Confirm big payments", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "A /pay of the amount below or more pops up a confirm box, so you can't fat-finger it.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 960, y + 25, K9.B, () -> {
            K9.B = !K9.B;
            K9.b();
        });
        K18.a(g, 241, y += 62, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Confirm at", 257.0f, (float)(y + 25), 12.5f, -789515, K18.c);
        K18.a(g, "Payments this big or bigger ask first. Supports 1k / 1m / 1b.", 430.0f, (float)(y + 25), 10.0f, -5001030, K18.b);
        K18.a(g, "$", 772.0f, (float)(y + 22), 13.0f, -5001030, K18.c);
        this.a(g, this.bs, 784, y + 11, 218, 28, "e.g. 1m");
        y += 62;
        K18.a(g, "World", 243.0f, (float)((y += 14) + 8), 12.5f, -789515, K18.c);
        K18.a(g, 241, y += 22, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Fullbright", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Lights up the whole world so you can see in caves and at night. No FPS cost.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 806, y + 13, LethalAuctionClient.fullbright());
        this.a(g, 960, y + 25, K9.T, () -> {
            K9.T = !K9.T;
            K9.b();
        });
        y += 62;
        // Show own nametag
        K18.a(g, 241, y, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Show own nametag", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "See your own nametag above your head in third person, the way other players see it.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 960, y + 25, K9.selfNametag, () -> {
            K9.selfNametag = !K9.selfNametag;
            K9.b();
        });
        y += 62;
        y += 14;
        y = this.c(g, y, cardFill, cardBorder);
        K18.a(g, "Font", 243.0f, (float)((y += 14) + 8), 12.5f, -789515, K18.c);
        y += 22;
        String[][] fontOpts = new String[][]{{"", "Default"}, {"font_smallcaps", "Small Caps"}};
        for (String[] fo : fontOpts) {
            boolean sel = K9.font.equals(fo[0]);
            float cy = (float)y + 25.0f;
            K18.a(g, 241, y, 765, 50, 10, cardFill, sel ? this.ak : cardBorder);
            K18.a(g, fo[1], 257.0f, cy, 12.5f, sel ? -1 : -789515, K18.c);
            Identifier pf = fo[0].isEmpty() ? Identifier.fromNamespaceAndPath("minecraft", "default") : K18.a(fo[0]);
            K18.a(g, "Aa Bb  Hello 123", 540.0f, cy, 14.0f, sel ? -1 : -2039584, pf);
            String fv = fo[0];
            this.a(241, y, 765, 50, () -> {
                K9.font = fv;
                K9.b();
            });
            y += 58;
        }
        return y + 6;
    }

    private void a(GuiGraphicsExtractor g, int x, int y, KeyMapping key) {
        String label;
        boolean waiting;
        boolean bl = waiting = this.T == key;
        label = waiting ? "Press · Esc=clear" : (key.isUnbound() ? "Not set" : key.getTranslatedKeyMessage().getString());
        if (waiting) {
            this.a(g, x, y, 110, 24, label, this.al, this.ak, this.am, () -> {
                this.T = key;
            });
        } else {
            this.a(g, x, y, 110, 24, label, this.a(-15395813), -13356484, -789515, () -> {
                this.T = key;
            });
        }
    }

    private void a(GuiGraphicsExtractor g, int x, int y, boolean toggle, Consumer<Boolean> set) {
        String[] labels = new String[]{"Holding", "Pressing once"};
        for (int i = 0; i < 2; ++i) {
            boolean on = i == 1 == toggle;
            boolean value = i == 1;
            int w = i == 0 ? 80 : 110;
            int bx = x + (i == 0 ? 0 : 86);
            Runnable action = () -> {
                set.accept(value);
                K9.b();
            };
            if (on) {
                this.a(g, bx, y, w, 24, labels[i], this.al, this.ak, this.am, action);
                continue;
            }
            this.a(g, bx, y, w, 24, labels[i], this.a(-15395813), -13356484, -3947581, action);
        }
    }

    private int r(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        K18.b(g, K22.a(60478), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Font", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Changes the font of all text in the game, like a resource pack. Each preview below is drawn in that font.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        int y = t + 116;
        String[][] opts = new String[][]{{"", "Default"}, {"font_smallcaps", "Small Caps"}};
        for (String[] o : opts) {
            boolean sel = K9.font.equals(o[0]);
            float cy = (float)y + 31.0f;
            K18.a(g, 241, y, 765, 62, 10, cardFill, sel ? this.ak : cardBorder);
            K18.a(g, o[1], 257.0f, cy, 12.5f, sel ? -1 : -789515, K18.c);
            Identifier pf = o[0].isEmpty() ? Identifier.fromNamespaceAndPath("minecraft", "default") : K18.a(o[0]);
            K18.a(g, "Aa Bb Gg  Hello 123", 430.0f, cy, 17.0f, sel ? -1 : -2039584, pf);
            String fv = o[0];
            this.a(241, y, 765, 62, () -> {
                K9.font = fv;
                K9.b();
            });
            y += 72;
        }
        return y + 6;
    }

    // Rotating isometric 3D preview of a decoration: project its boxes and paint
    // each face as a shaded parallelogram (painter's order), all in the 2D GUI.
    private void roomPreview(GuiGraphicsExtractor g, int type, float cx, float cy, float sz) {
        java.util.List<float[]> boxes = K62.model(type);
        if (boxes.isEmpty()) {
            return;
        }
        float minx = 1.0E9f, miny = 1.0E9f, minz = 1.0E9f, maxx = -1.0E9f, maxy = -1.0E9f, maxz = -1.0E9f;
        for (float[] b : boxes) {
            minx = Math.min(minx, b[0]); miny = Math.min(miny, b[1]); minz = Math.min(minz, b[2]);
            maxx = Math.max(maxx, b[3]); maxy = Math.max(maxy, b[4]); maxz = Math.max(maxz, b[5]);
        }
        float ccx = (minx + maxx) / 2.0f, ccy = (miny + maxy) / 2.0f, ccz = (minz + maxz) / 2.0f;
        float extent = Math.max(maxy - miny, Math.max(maxx - minx, maxz - minz));
        if (extent <= 0.0f) {
            extent = 1.0f;
        }
        float scale = sz / extent;
        float yaw = (float)(System.currentTimeMillis() % 8000L) / 8000.0f * 6.2831855f;
        float cp = (float)Math.cos(Math.toRadians(26.0));
        float sp = (float)Math.sin(Math.toRadians(26.0));
        float cyw = (float)Math.cos(yaw), syw = (float)Math.sin(yaw);
        int[][] F = new int[][]{{1, 5, 6, 2}, {0, 3, 7, 4}, {4, 7, 6, 5}, {0, 1, 2, 3}, {3, 2, 6, 7}, {0, 4, 5, 1}};
        float[] sh = new float[]{0.74f, 0.66f, 1.0f, 0.42f, 0.88f, 0.56f};
        // Sort whole boxes back-to-front (by centre depth); within each box sort its
        // own faces back-to-front. Keeping a box's faces together avoids the
        // flicker a global face sort gives where boxes intersect.
        int n = boxes.size();
        final float[] bdep = new float[n];
        Integer[] border = new Integer[n];
        for (int i = 0; i < n; ++i) {
            float[] b = boxes.get(i);
            float px = (b[0] + b[3]) / 2.0f - ccx, py = (b[1] + b[4]) / 2.0f - ccy, pz = (b[2] + b[5]) / 2.0f - ccz;
            float rz = px * syw + pz * cyw;
            bdep[i] = py * sp + rz * cp;
            border[i] = i;
        }
        java.util.Arrays.sort(border, (a, b) -> Float.compare(bdep[a], bdep[b]));
        for (int oi = 0; oi < n; ++oi) {
            float[] b = boxes.get(border[oi]);
            int rgb = Float.floatToRawIntBits(b[6]);
            float[][] corn = new float[][]{{b[0], b[1], b[2]}, {b[3], b[1], b[2]}, {b[3], b[1], b[5]}, {b[0], b[1], b[5]}, {b[0], b[4], b[2]}, {b[3], b[4], b[2]}, {b[3], b[4], b[5]}, {b[0], b[4], b[5]}};
            float[][] sc = new float[8][3];
            for (int i = 0; i < 8; ++i) {
                float px = corn[i][0] - ccx, py = corn[i][1] - ccy, pz = corn[i][2] - ccz;
                float rx = px * cyw - pz * syw;
                float rz = px * syw + pz * cyw;
                float dy = py * cp - rz * sp;
                float dz = py * sp + rz * cp;
                sc[i][0] = cx + rx * scale;
                sc[i][1] = cy - dy * scale;
                sc[i][2] = dz;
            }
            final float[] fdep = new float[6];
            Integer[] forder = new Integer[6];
            for (int f = 0; f < 6; ++f) {
                int[] q = F[f];
                fdep[f] = (sc[q[0]][2] + sc[q[1]][2] + sc[q[2]][2] + sc[q[3]][2]) / 4.0f;
                forder[f] = f;
            }
            java.util.Arrays.sort(forder, (a, c) -> Float.compare(fdep[a], fdep[c]));
            for (int fi = 0; fi < 6; ++fi) {
                int f = forder[fi];
                int[] q = F[f];
                float ax = sc[q[0]][0], ay = sc[q[0]][1];
                int col = K20.roomShade(rgb, sh[f]);
                K20.roomQuad(g, ax, ay, sc[q[1]][0] - ax, sc[q[1]][1] - ay, sc[q[3]][0] - ax, sc[q[3]][1] - ay, col);
            }
        }
    }

    private static int roomShade(int rgb, float s) {
        int r = Math.min(255, (int)((float)(rgb >> 16 & 0xFF) * s));
        int g = Math.min(255, (int)((float)(rgb >> 8 & 0xFF) * s));
        int b = Math.min(255, (int)((float)(rgb & 0xFF) * s));
        return 0xFF000000 | r << 16 | g << 8 | b;
    }

    private static void roomQuad(GuiGraphicsExtractor g, float p0x, float p0y, float e1x, float e1y, float e2x, float e2y, int argb) {
        Matrix3x2fStack p = g.pose();
        p.pushMatrix();
        p.mul(new Matrix3x2f(e1x, e1y, e2x, e2y, p0x, p0y));
        g.blit(RenderPipelines.GUI_TEXTURED, K10.a, 0, 0, 0.0f, 0.0f, 1, 1, 4, 4, 4, 4, argb);
        p.popMatrix();
    }

    private int u(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        K18.b(g, K22.a(60237), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Room", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Decorate your space with holograms only you can see. Pick one, turn on Placing mode, then press the Room key (default N) while looking at a block to place it - press again on it to remove.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        int y = t + 122;
        K18.a(g, 241, y, 765, 50, 10, cardFill, cardBorder);
        K18.a(g, "Placing mode", 257.0f, (float)(y + 18), 12.5f, -789515, K18.c);
        K18.a(g, "Shows a live preview of the selected decoration where you're looking.", 257.0f, (float)(y + 35), 10.0f, -5001030, K18.a);
        this.a(g, 960, y + 25, K62.editing, () -> {
            K62.toggleEditing();
        });
        y += 62;
        K18.a(g, 241, y, 765, 44, 10, cardFill, cardBorder);
        K18.a(g, "Place / remove key", 257.0f, (float)(y + 26), 12.5f, -789515, K18.c);
        this.a(g, 886, y + 10, LethalAuctionClient.roomPlace());
        y += 54;
        K18.a(g, "Decorations", 243.0f, (float)(y + 8), 12.5f, -789515, K18.c);
        y += 26;
        int cols = 3;
        int gap = 10;
        int cw = (765 - gap * (cols - 1)) / cols;
        int ch = 104;
        for (int i = 0; i < K62.NAMES.length; ++i) {
            int col = i % cols;
            int row = i / cols;
            int cx = 241 + col * (cw + gap);
            int cy = y + row * (ch + gap);
            boolean seld = K62.sel == i;
            K18.a(g, cx, cy, cw, ch, 10, this.a(this.a(-16053235, 0.05f)), seld ? this.ak : cardBorder);
            this.roomPreview(g, i, (float)cx + (float)cw / 2.0f, (float)(cy + 44), 56.0f);
            K18.b(g, K62.NAMES[i], (float)cx + (float)cw / 2.0f, (float)(cy + 86), 11.0f, seld ? -1 : -789515, K18.b);
            int idx = i;
            this.a(cx, cy, cw, ch, () -> {
                K62.select(idx);
                K62.editing = true;
            });
        }
        int rows = (K62.NAMES.length + cols - 1) / cols;
        y += rows * (ch + gap) + 4;
        K18.a(g, 241, y, 765, 46, 10, cardFill, cardBorder);
        K18.a(g, "Size", 257.0f, (float)(y + 27), 12.5f, -789515, K18.c);
        this.a(g, 724, y + 11, 48, 24, "-", this.a(-15395813), -13356484, -3947581, () -> {
            K62.scaleDown();
        });
        K18.b(g, String.format("%.2fx", Float.valueOf(K62.scl)), 843.0f, (float)(y + 27), 13.0f, -789515, K18.c);
        this.a(g, 914, y + 11, 48, 24, "+", this.a(-15395813), -13356484, -3947581, () -> {
            K62.scaleUp();
        });
        y += 56;
        this.a(g, 241, y, 182, 28, "Rotate", this.a(-15395813), -13356484, -3947581, () -> {
            K62.rotate();
        });
        this.a(g, 435, y, 182, 28, "Bring to me", this.a(-15062359), -13356484, -3342388, () -> {
            K62.bringHere(this.minecraft);
        });
        this.a(g, 629, y, 182, 28, "Remove last", this.a(-15395813), -13356484, -3947581, () -> {
            K62.removeLast();
        });
        this.a(g, 823, y, 183, 28, "Clear all", this.a(-15395813), -13356484, -3947581, () -> {
            K62.clearAll();
        });
        y += 36;
        K18.a(g, K62.count() + " placed  ·  rotation " + K62.rot * 90 + "  ·  Bring to me moves them to you", 243.0f, (float)(y + 6), 10.5f, -7568235, K18.a);
        return y + 20;
    }

    private int s(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        K18.b(g, K22.a(60022), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Sky", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "A night sky with northern lights and shooting stars, only on your screen.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        int px = 235;
        int pw = 778;
        int y = t + 112;
        K18.a(g, px, y, pw, 58, 12, cardFill, cardBorder);
        K18.a(g, "Custom sky", (float)(px + 18), (float)(y + 21), 13.0f, -789515, K18.c);
        K18.a(g, "Replaces the normal sky in the overworld. Pick a look below.", (float)(px + 18), (float)(y + 39), 10.5f, -5001030, K18.a);
        this.a(g, px + pw - 52, y + 29, K9.o, () -> {
            K9.o = !K9.o;
            K9.b();
        });
        y += 70;
        int cols = 4;
        int gap = 12;
        int cw = (pw - gap * (cols - 1)) / cols;
        int ch = 112;
        float time = (float)(System.currentTimeMillis() % 3600000L) / 1000.0f;
        for (int i = 0; i < K50.a.size(); ++i) {
            K50.C100 ps = K50.a.get(i);
            int x = px + i % cols * (cw + gap);
            int cy = y + i / cols * (ch + 30);
            if (cy > 516 || cy + ch + 30 < 50) continue;
            boolean on = K9.p == i;
            this.a(g, ps, x, cy, cw, ch, time, i);
            K18.a(g, x - 1, cy - 1, cw + 2, ch + 2, 10, 0, on ? this.ak : -14014925);
            if (on) {
                K18.a(g, x - 3, cy - 3, cw + 6, ch + 6, 12, 0, K18.a(this.ak, 0.35f));
            }
            K18.a(g, ps.a(), (float)(x + 4), (float)(cy + ch + 15), 12.0f, on ? K18.a(this.ak, -1, 0.3f) : -2039584, K18.c);
            int pick = i;
            this.a(x, cy, cw, ch + 24, () -> {
                K9.p = pick;
                K9.o = true;
                K9.b();
            });
        }
        int rows = (K50.a.size() + cols - 1) / cols;
        K18.a(g, px, y += rows * (ch + 30) + 4, pw, 58, 12, cardFill, cardBorder);
        K18.a(g, "Shooting stars", (float)(px + 18), (float)(y + 21), 13.0f, -789515, K18.c);
        K18.a(g, "Streaks flying across the sky every few seconds.", (float)(px + 18), (float)(y + 39), 10.5f, -5001030, K18.a);
        this.a(g, px + pw - 52, y + 29, K9.q, () -> {
            K9.q = !K9.q;
            K9.b();
        });
        K18.a(g, px, y += 68, pw, 58, 12, cardFill, cardBorder);
        K18.a(g, "Hide clouds", (float)(px + 18), (float)(y + 21), 13.0f, -789515, K18.c);
        K18.a(g, "White clouds don't suit a night sky. Turn off to keep them.", (float)(px + 18), (float)(y + 39), 10.5f, -5001030, K18.a);
        this.a(g, px + pw - 52, y + 29, K9.r, () -> {
            K9.r = !K9.r;
            K9.b();
        });
        return y + 70;
    }

    private void a(GuiGraphicsExtractor g, K50.C100 ps, int x, int y, int w, int h, float time, int seed) {
        float period;
        float phase;
        float k;
        int i;
        int top = 0xFF000000 | ps.b();
        int bottom = 0xFF000000 | ps.c();
        for (int row = 0; row < h; row += 2) {
            float k2 = (float)Math.pow((float)row / (float)h, 1.6f);
            K18.a(g, x, y + row, w, Math.min(2, h - row), K18.a(top, bottom, k2));
        }
        Random rnd = new Random((long)seed * 7919L + 11L);
        int stars = Math.round(40.0f * ps.g());
        for (i = 0; i < stars; ++i) {
            float sx = (float)(x + 3) + rnd.nextFloat() * (float)(w - 6);
            float sy = (float)(y + 3) + rnd.nextFloat() * ((float)h * 0.8f);
            float tw = 0.45f + 0.55f * (float)(0.5 + 0.5 * Math.sin((double)time * (1.5 + (double)rnd.nextFloat() * 3.0) + (double)i));
            K18.a(g, Math.round(sx), Math.round(sy), 1, 1, K18.a(-1, tw));
        }
        if (ps.h() > 0.0f) {
            for (i = 0; i < 36; ++i) {
                float k3 = (float)i / 36.0f;
                float gx = (float)x + k3 * (float)w;
                float gy = (float)y + (float)h * (0.85f - k3 * 0.7f) + (float)Math.sin((double)k3 * 9.0 + (double)seed) * 4.0f;
                int c = K18.a(0xFF000000 | ps.d(), 0xFF000000 | ps.e(), k3);
                K18.a(g, gx, gy, 5.0f, K18.a(c, 0.12f * ps.h()));
            }
        }
        if (ps.f() > 0.0f) {
            for (int band = 0; band < 2; ++band) {
                for (int i2 = 0; i2 < w; i2 += 4) {
                    k = (float)i2 / (float)w;
                    float wave = (float)Math.sin((double)k * 6.0 + (double)time * 0.6 + (double)band * 1.8) * 7.0f + (float)Math.sin((double)k * 13.0 - (double)time * 0.4) * 3.0f;
                    float base = (float)y + (float)h * (0.36f + (float)band * 0.16f) + wave;
                    int c = K18.a(0xFF000000 | ps.d(), 0xFF000000 | ps.e(), (float)(0.5 + 0.5 * Math.sin((double)k * 4.0 + (double)time * 0.3 + (double)band)));
                    float a = Math.min(1.0f, ps.f()) * (0.35f + 0.25f * (float)Math.sin((double)k * 25.0 + (double)time * 1.3 + (double)(band * 3)));
                    K18.a(g, x + i2, Math.round(base - 10.0f), 4, 12, K18.a(c, a * 0.45f));
                    K18.a(g, x + i2, Math.round(base - 3.0f), 4, 4, K18.a(c, a));
                }
            }
        }
        if (ps.i() > 0.0f && (phase = (time + (float)seed * 0.7f) % (period = 3.0f / ps.i())) < 0.7f) {
            k = phase / 0.7f;
            Random sr = new Random((long)((time + (float)seed * 0.7f) / period) * 31L + (long)seed);
            float sx = (float)(x + 10) + sr.nextFloat() * ((float)w * 0.6f);
            float sy = (float)(y + 6) + sr.nextFloat() * ((float)h * 0.3f);
            for (int i3 = 0; i3 < 14; ++i3) {
                float tk = k - (float)i3 * 0.02f;
                if (!(tk >= 0.0f)) continue;
                K18.a(g, Math.round(sx + tk * 60.0f), Math.round(sy + tk * 26.0f), 2, 1, K18.a(-1, (1.0f - (float)i3 / 14.0f) * (float)Math.sin((double)k * Math.PI)));
            }
        }
    }

    private void d(GuiGraphicsExtractor g, int cx, int cy) {
        Font font = this.minecraft.font;
        int lineH = 10;
        String title = "Player";
        int width = font.width(title);
        for (String v : bO) {
            width = Math.max(width, 11 + font.width(v));
        }
        width += 6;
        int h = bO.length * lineH + 2;
        Matrix3x2fStack p = g.pose();
        p.pushMatrix();
        p.translate((float)cx, (float)cy);
        p.scale(1.8f * K9.aS);
        int x0 = -width / 2;
        int x1 = x0 + width;
        int bottom = h / 2;
        int bodyTop = bottom - h;
        K29.a(g, x0 - 2, bodyTop - lineH - 1, x1, bodyTop - 1, 0x66000000);
        K29.b(g, x0 - 2, bodyTop - 1, x1, bottom, 0x4C000000);
        int titleX = x0 + (width - font.width(title)) / 2 - 1;
        K29.b(g, font, (Component)Component.literal((String)title), titleX, bodyTop - lineH, -1, false);
        int rowX = x0 - (K9.aU ? 10 : 0);
        for (int i = 0; i < bO.length; ++i) {
            int ly = bodyTop + 1 + i * lineH;
            String bits = bM[i];
            for (int r = 0; r < 7; ++r) {
                for (int c = 0; c < 7; ++c) {
                    if (bits.charAt(r * 7 + c) != '1') continue;
                    K18.a(g, rowX + c, ly + r, 1, 1, bN[i]);
                }
            }
            g.text(font, bO[i], rowX + 11, ly, -1, false);
        }
        p.popMatrix();
    }

    private int t(GuiGraphicsExtractor g, int t) {
        int[] cx = new int[]{249, 436, 623, 810};
        int total = H.length + K9.c.length;
        int i = 0;
        while (i < total) {
            boolean selected;
            int x = cx[i % 4];
            int y = t + 60 + i / 4 * 69;
            boolean custom = i >= H.length;
            String name = custom ? "Custom " + (i - H.length + 1) : H[i];
            boolean bl = selected = K9.b == i;
            if (selected) {
                K18.a(g, x - 3, y - 3, 190, 66, 9, K18.a(this.ak, 0.18f));
                K18.a(g, x - 1, y - 1, 186, 62, 7, 0, this.ak);
                K18.a(g, x, y, 184, 60, 6, this.a(-15001054), K18.a(this.ak, 0.6f));
            } else {
                K18.a(g, x, y, 184, 60, 6, this.a(-14409172));
            }
            K18.a(g, name, (float)(x + 6), (float)(y + 13), 12.0f, selected ? K18.a(this.ak, -1, 0.15f) : -2039834, selected ? K18.c : K18.a);
            if (custom) {
                int bw = 32;
                int bx = x + 184 - bw - 5;
                K18.a(g, bx, y + 6, bw, 14, 4, this.a(-14409172), K18.a(this.ak, 0.45f));
                K18.b(g, "Edit", (float)bx + (float)bw / 2.0f, (float)(y + 13), 7.5f, -2039834, K18.b);
                int ct = i - H.length;
                this.a(bx - 2, y + 3, bw + 6, 20, () -> {
                    this.bF = ct;
                    this.bG = 0;
                });
            } else if (selected) {
                K18.a(g, x + 174, y + 12, 6.0f, this.ak);
                K18.a(g, x + 174, y + 12, 4.8f, -16052716);
                K18.a(g, x + 174, y + 12, 3.6f, this.ak);
            }
            int sx = x + 3;
            int sw = 178;
            int sy = y + 26;
            int sh = 32;
            int seg = Math.round((float)sw * 0.25f);
            int ox = sx;
            for (int k = 0; k < 4; ++k) {
                int w = k < 3 ? seg : sx + sw - ox;
                K18.a(g, ox, sy, w, sh, 0xFF000000 | K20.a(i, k));
                ox += w;
            }
            int index = i++;
            this.a(x, y, 184, 60, () -> {
                K9.b = index;
                K9.b();
            });
        }
        int rows = (total + 3) / 4;
        int a = t + 60 + rows * 69 + 13;
        int head = K18.a(this.ak, -1, 0.05f);
        K18.a(g, 233, a, 780, 239, 10, this.a(this.a(-15396325, 0.08f)), this.a(-14541270, 0.14f));
        K18.a(g, 63191, 256.0f, (float)(a + 25), 14.0f, head);
        K18.a(g, "EFFECTS", 276.0f, (float)(a + 25), 12.5f, -3292202, K18.b);
        this.a(g, 915, a + 13, 82, 24, "Reset", -15461606, -13356484, -789515, () -> {
            K9.c();
            K9.b();
        });
        String[][] fx = new String[][]{{"See-Through GUI", "Allow background blur and transparency."}, {"Frosted Blur", "Apply frosted glass blur to surfaces."}, {"Ambient Background", "Enable the ambient gradient background."}};
        boolean[] state = new boolean[]{K9.d, K9.e, K9.f};
        for (int i2 = 0; i2 < 3; ++i2) {
            int ry = a + 69 + i2 * 57;
            K18.a(g, fx[i2][0], 252.0f, (float)ry, 12.5f, -789515, K18.c);
            K18.a(g, fx[i2][1], 252.0f, (float)(ry + 16), 10.0f, -5001030, K18.a);
            int which = i2;
            this.a(g, 942, ry + 8, state[i2], () -> {
                switch (which) {
                    case 0: {
                        K9.d = !K9.d;
                        break;
                    }
                    case 1: {
                        K9.e = !K9.e;
                        break;
                    }
                    default: {
                        K9.f = !K9.f;
                    }
                }
                K9.b();
            });
            K18.a(g, 60181, 989.0f, (float)(ry + 8), 10.0f, -7371369);
            boolean def = which != 0;
            this.a(982, ry + 1, 14, 14, () -> {
                switch (which) {
                    case 0: {
                        K9.d = def;
                        break;
                    }
                    case 1: {
                        K9.e = def;
                        break;
                    }
                    default: {
                        K9.f = def;
                    }
                }
                K9.b();
            });
        }
        if (this.bF >= 0) {
            this.c(g);
        }
        return a + 255;
    }

    private void c(GuiGraphicsExtractor g) {
        this.S.clear();
        int e = this.bF;
        if (e < 0 || e >= K9.c.length) {
            this.bF = -1;
            return;
        }
        int[] pal = K9.c[e];
        int pw = 430;
        int ph = 258;
        int px = 629 - pw / 2;
        int py = 281 - ph / 2;
        K18.a(g, 232, 54, 795, 454, -1275068416);
        K18.a(g, px, py, pw, ph, 12, this.a(-15461356), K18.a(this.ak, 0.5f));
        K18.a(g, "Custom " + (e + 1), (float)(px + 20), (float)(py + 24), 14.0f, -1, K18.c);
        K18.a(g, "Pick a slot, then set its colour", (float)(px + 20), (float)(py + 40), 9.5f, -7108970, K18.a);
        int slotW = 48;
        int slotH = 30;
        int gap = 12;
        int slotsX = px + 20;
        int slotsY = py + 54;
        int k = 0;
        while (k < 4) {
            boolean sel;
            int sxk = slotsX + k * (slotW + gap);
            boolean bl = sel = this.bG == k;
            if (sel) {
                K18.a(g, sxk - 2, slotsY - 2, slotW + 4, slotH + 4, 7, 0, this.ak);
            }
            K18.a(g, sxk, slotsY, slotW, slotH, 6, 0xFF000000 | pal[k] & 0xFFFFFF, K18.a(-1, 0.3f));
            int kk = k++;
            this.a(sxk, slotsY, slotW, slotH, () -> {
                this.bG = kk;
            });
        }
        int cur = pal[this.bG] & 0xFFFFFF;
        int r = cur >> 16 & 0xFF;
        int gg = cur >> 8 & 0xFF;
        int b = cur & 0xFF;
        K18.a(g, px + pw - 86, py + 54, 66, 30, 6, 0xFF000000 | cur, K18.a(-1, 0.3f));
        K18.a(g, String.format("#%06X", cur), (float)(px + 20), (float)(py + 104), 11.0f, -2039834, K18.b);
        int slX = px + 60;
        int slW = pw - 60 - 56;
        int slY = py + 128;
        this.a(g, "R", px + 20, slX, slY, slW, r, f -> this.a(e, 16, f.floatValue()));
        this.a(g, "G", px + 20, slX, slY + 30, slW, gg, f -> this.a(e, 8, f.floatValue()));
        this.a(g, "B", px + 20, slX, slY + 60, slW, b, f -> this.a(e, 0, f.floatValue()));
        this.a(g, px + 20, py + ph - 38, 130, 27, "Use this theme", -15461606, -13356484, -789515, () -> {
            K9.b = H.length + e;
            K9.b();
        });
        this.a(g, px + pw - 92, py + ph - 38, 72, 27, "Done", this.ak, this.ak, -16777216, () -> {
            K9.b();
            this.bF = -1;
        });
        this.a(px, py, pw, ph, () -> {});
        this.a(232, 54, 795, 454, () -> {
            K9.b();
            this.bF = -1;
        });
    }

    private void a(GuiGraphicsExtractor g, String label, int labelX, int x, int cy, int w, int val, Consumer<Float> set) {
        K18.a(g, label, (float)labelX, (float)(cy + 4), 10.5f, -2039834, K18.c);
        this.a(g, x, cy, w, (float)val / 255.0f, set);
        K18.c(g, Integer.toString(val), (float)(x + w + 44), (float)(cy + 4), 10.0f, -3947572, K18.b);
    }

    private void a(int e, int shift, float frac) {
        int v = Math.max(0, Math.min(255, Math.round(frac * 255.0f)));
        int c = K9.c[e][this.bG] & 0xFFFFFF;
        K9.c[e][this.bG] = c = c & ~(255 << shift) | v << shift;
    }

    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() != 0) {
            return true;
        }
        this.e();
        float x = this.a(event.x());
        float y = this.b(event.y());
        this.aM = null;
        this.T = null;
        for (C81 h : List.copyOf(this.S)) {
            if (!h.a(x, y)) continue;
            if (h.e() != null) {
                h.e().run();
            }
            LethalAuctionClient.playClick();
            return true;
        }
        return true;
    }

    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (this.bD != null) {
            this.e();
            this.bD.c().accept(Float.valueOf(Math.max(0.0f, Math.min(1.0f, (this.a(event.x()) - (float)this.bD.a()) / (float)this.bD.b()))));
            return true;
        }
        K4.C64 crop = K4.b();
        if (this.bw && crop != null) {
            this.e();
            float mx = this.a(event.x());
            float my = this.b(event.y());
            crop.a(this.bz + Math.round((mx - this.bx) / this.bB), this.bA + Math.round((my - this.by) / this.bB));
            return true;
        }
        if (this.be) {
            this.e();
            this.a(this.a(event.x()));
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    public boolean mouseReleased(MouseButtonEvent event) {
        if (this.bD != null) {
            this.bD = null;
            K9.b();
            return true;
        }
        if (this.bw) {
            this.bw = false;
            return true;
        }
        if (this.be) {
            this.be = false;
            K9.b();
            LethalAuctionClient.playClick();
            return true;
        }
        return super.mouseReleased(event);
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        this.e();
        if (this.bmEdit) {
            return true;
        }
        if (this.O == C82.AUCTION && this.a(this.a(mouseX), this.b(mouseY))) {
            this.aS = (float)Math.max(0.0, Math.min((double)this.aT, (double)this.aS - scrollY * 41.0));
            return true;
        }
        int pi = this.O.ordinal();
        this.P[pi] = (float)Math.max(0.0, Math.min((double)this.R[pi], (double)this.P[pi] - scrollY * 32.0));
        return true;
    }

    public boolean charTyped(CharacterEvent event) {
        if (this.aM != null) {
            if (this.aM.a(event.codepointAsString()) && this.aM == this.bH) {
                this.bK = "";
            }
            return true;
        }
        return super.charTyped(event);
    }

    public boolean keyPressed(KeyEvent event) {
        if (this.bmEdit && this.aM == null && event.isEscape()) {
            this.bmOpenEditor(false);
            return true;
        }
        if (this.T != null) {
            int kc = event.key();
            if (kc == 261 || kc == 259 || kc == 256) {
                this.T.setKey(InputConstants.UNKNOWN);
                KeyMapping.resetMapping();
                this.minecraft.options.save();
            } else {
                this.T.setKey(InputConstants.getKey((KeyEvent)event));
                KeyMapping.resetMapping();
                this.minecraft.options.save();
            }
            this.T = null;
            return true;
        }
        if (this.aM == null) {
            if (LethalAuctionClient.openMenu().matches(event)) {
                this.onClose();
                return true;
            }
            return super.keyPressed(event);
        }
        int key = event.key();
        if (this.aM == this.bH && event.isConfirmation()) {
            this.l();
            return true;
        }
        if (this.aM == this.bt && event.isConfirmation()) {
            K49.a(this.bt.b);
            return true;
        }
        if (this.aM == this.bH && (event.isCopy() || event.isCut())) {
            return true;
        }
        if (this.aM != this.bk || !event.isConfirmation() && !event.isEscape()) {
            if (key == 259) {
                this.aM.a(event.hasControlDown());
            } else if (key == 261) {
                if (this.aM.c) {
                    this.aM.a(true);
                }
            } else if (event.isSelectAll()) {
                this.aM.c = !this.aM.b.isEmpty();
            } else if (event.isEscape() || event.isConfirmation()) {
                this.aM = null;
            } else if (event.isCycleFocus() && this.j().contains(this.aM)) {
                List<K31> order = this.j();
                int i = order.indexOf(this.aM);
                int next = event.hasShiftDown() ? i - 1 + order.size() : i + 1;
                this.aM = order.get(next % order.size());
            } else if (event.isPaste()) {
                this.aM.a(this.minecraft.keyboardHandler.getClipboard());
            } else if (event.isCut()) {
                this.minecraft.keyboardHandler.setClipboard(this.aM.b);
                this.aM.b = "";
                this.aM.c = false;
            } else if (event.isCopy()) {
                this.minecraft.keyboardHandler.setClipboard(this.aM.b);
            } else if (key == 263 || key == 262 || key == 268 || key == 269) {
                this.aM.c = false;
            }
            return true;
        }
        if (event.isConfirmation()) {
            this.m();
        } else {
            this.bj = null;
            this.aM = null;
        }
        return true;
    }

    public void a() {
        this.aQ = new ItemStack((ItemLike)Items.ELYTRA);
        this.ax.b = "45k";
        this.aA.b = "50k";
        this.aw.b = "ely";
        this.aB.b = "Pay over = I keep";
        this.aM = this.aw;
        this.aw.c = true;
    }

    public K20 a(String name) {
        for (C82 pg : C82.values()) {
            if (!pg.name().equalsIgnoreCase(name)) continue;
            this.O = pg;
        }
        return this;
    }

    static {
        bm = c -> c >= 97 && c <= 122 || c >= 65 && c <= 90 || c >= 48 && c <= 57 || c == 95 || c == 45 || c == 46 || c == 64;
        bM = new String[]{"0001000011111001010000111110000101001111100001000", "0001000001110011111110111110001110001101100100010", "0000011000011100011101011100011100000100001010000", "0111110111111110010011111111011111001010100000000"};
        bN = new int[]{-12594881, -5750785, -2084806, -30177};
        bO = new String[]{"1T", "1000", "1", "1"};
        bP = new int[]{-11548161, -13510, -26051, -41892, -10888821, -5215233, -36955, -13730305, -4618434};
    }

    private int textTab(GuiGraphicsExtractor g, int t) {
        int head = K18.a(this.ak, -1, 0.05f);
        int cardFill = this.a(this.a(-15462119, 0.07f));
        int cardBorder = this.a(-14804444, 0.12f);
        K18.b(g, K22.a(60478), 253.0f, (float)(t + 80), 17.0f, head, K22.a);
        K18.a(g, "Text", 272.0f, (float)(t + 77), 13.0f, -789515, K18.c);
        K18.a(g, "Show custom text on your screen \u2014 it stays over the pause menu, the tab list and chat. Type {item_name} for an item icon, e.g. {diamond}.", 272.0f, (float)(t + 94), 10.5f, -5001030, K18.a);
        java.util.List<K82.Txt> items = K82.list();
        int y = t + 120;
        this.a(g, 241, y, 180, 28, "+ Add text", this.a(-15062359), -13356484, -3342388, () -> {
            this.txtSel = K82.list().size();
            K82.add();
        });
        if (this.txtSel >= items.size()) {
            this.txtSel = items.size() - 1;
        }
        if (this.txtSel < 0) {
            this.txtSel = 0;
        }
        y += 38;
        if (items.isEmpty()) {
            K18.a(g, 241, y, 765, 60, 10, cardFill, cardBorder);
            K18.b(g, "No text yet \u2014 click \u201c+ Add text\u201d to create one.", 623.5f, (float)(y + 33), 12.0f, -8355712, K18.b);
            return y + 72;
        }
        // ---- left: list of overlays ----
        int listX = 241, listW = 250, rowH = 30;
        for (int i = 0; i < items.size(); ++i) {
            K82.Txt o = items.get(i);
            int ry = y + i * (rowH + 6);
            boolean seld = i == this.txtSel;
            K18.a(g, listX, ry, listW, rowH, 8, seld ? this.a(this.ak, 0.18f) : cardFill, seld ? this.ak : cardBorder);
            this.a(g, listX + listW - 44, ry + 3, o.on, () -> {
                o.on = !o.on;
                K82.save();
            });
            String prev = o.text.length() > 24 ? o.text.substring(0, 24) + "\u2026" : o.text;
            K18.a(g, prev.isEmpty() ? "(empty)" : prev, (float)(listX + 10), (float)ry + (float)rowH / 2.0f + 0.5f, 10.5f, seld ? -1 : -789515, K18.c);
            int idx = i;
            this.a(listX, ry, listW - 48, rowH, () -> {
                this.txtSel = idx;
                this.aM = null;
            });
        }
        int listBottom = y + items.size() * (rowH + 6) + 2;
        this.a(g, listX, listBottom, listW, 26, "Remove selected", this.a(-15395813), -13356484, -3947581, () -> {
            K82.remove(this.txtSel);
        });
        // ---- right: editor for the selected overlay ----
        K82.Txt o = items.get(this.txtSel);
        if (this.aM == this.txtField) {
            if (!o.text.equals(this.txtField.b)) {
                o.text = this.txtField.b;
                K82.save();
            }
        } else if (!this.txtField.b.equals(o.text)) {
            this.txtField.b = o.text;
        }
        int ex = 505, ew = 501;
        int ey = y;
        K18.a(g, "Text", (float)ex, (float)(ey + 8), 11.0f, -789515, K18.c);
        this.a(g, this.txtField, ex, ey + 16, ew, 28, "Type here \u2014 use {diamond} for an item");
        ey += 54;
        // font
        K18.a(g, "Font", (float)ex, (float)(ey + 9), 11.0f, -789515, K18.c);
        for (int i = 0; i < K82.FONT_LABEL.length; ++i) {
            int bx = ex + 70 + i * 150;
            boolean on = o.font.equals(K82.FONT_ID[i]);
            int fi = i;
            this.a(g, bx, ey, 140, 24, K82.FONT_LABEL[i], on ? this.a(this.ak, 0.85f) : this.a(-15395813), -13356484, on ? -1 : -3947581, () -> {
                o.font = K82.FONT_ID[fi];
                K82.save();
            });
        }
        ey += 34;
        // colour palette
        K18.a(g, "Color", (float)ex, (float)(ey + 9), 11.0f, -789515, K18.c);
        int sw0 = 26, sgap = 6, scx = ex + 70;
        for (int i = 0; i < K82.PALETTE.length; ++i) {
            int bx = scx + i * (sw0 + sgap);
            boolean on = (o.color | 0xFF000000) == (K82.PALETTE[i] | 0xFF000000);
            K18.a(g, bx, ey, sw0, 24, 6, K82.PALETTE[i], on ? -1 : this.a(-1, 0.25f));
            int ci = i;
            this.a(bx, ey, sw0, 24, () -> {
                o.color = K82.PALETTE[ci];
                K82.save();
            });
        }
        ey += 34;
        // style toggles
        K18.a(g, "Bold", (float)ex, (float)(ey + 9), 11.0f, -789515, K18.c);
        this.a(g, ex + 54, ey, o.bold, () -> {
            o.bold = !o.bold;
            K82.save();
        });
        K18.a(g, "Underline", (float)(ex + 120), (float)(ey + 9), 11.0f, -789515, K18.c);
        this.a(g, ex + 206, ey, o.underline, () -> {
            o.underline = !o.underline;
            K82.save();
        });
        K18.a(g, "Shadow", (float)(ex + 290), (float)(ey + 9), 11.0f, -789515, K18.c);
        this.a(g, ex + 366, ey, o.shadow, () -> {
            o.shadow = !o.shadow;
            K82.save();
        });
        ey += 34;
        // size
        K18.a(g, "Size", (float)ex, (float)(ey + 9), 11.0f, -789515, K18.c);
        this.a(g, ex + 70, ey, 40, 24, "-", this.a(-15395813), -13356484, -3947581, () -> {
            o.size = Math.max(0.6f, Math.round((o.size - 0.1f) * 10.0f) / 10.0f);
            K82.save();
        });
        K18.b(g, String.format("%.1fx", Float.valueOf(o.size)), (float)(ex + 150), (float)(ey + 13), 12.0f, -789515, K18.c);
        this.a(g, ex + 190, ey, 40, 24, "+", this.a(-15395813), -13356484, -3947581, () -> {
            o.size = Math.min(3.0f, Math.round((o.size + 0.1f) * 10.0f) / 10.0f);
            K82.save();
        });
        // vertical position
        K18.a(g, "Height", (float)(ex + 260), (float)(ey + 9), 11.0f, -789515, K18.c);
        this.a(g, ex + 330, ey, 40, 24, "-", this.a(-15395813), -13356484, -3947581, () -> {
            o.y = Math.max(0.02f, Math.round((o.y - 0.03f) * 100.0f) / 100.0f);
            K82.save();
        });
        K18.b(g, Math.round(o.y * 100.0f) + "%", (float)(ex + 410), (float)(ey + 13), 12.0f, -789515, K18.c);
        this.a(g, ex + 450, ey, 40, 24, "+", this.a(-15395813), -13356484, -3947581, () -> {
            o.y = Math.min(0.95f, Math.round((o.y + 0.03f) * 100.0f) / 100.0f);
            K82.save();
        });
        ey += 34;
        // animation
        K18.a(g, "Animation", (float)ex, (float)(ey + 9), 11.0f, -789515, K18.c);
        this.a(g, ex + 80, ey, 30, 24, "<", this.a(-15395813), -13356484, -3947581, () -> {
            o.anim = (o.anim + K82.ANIM.length - 1) % K82.ANIM.length;
            K82.save();
        });
        K18.b(g, K82.ANIM[o.anim], (float)(ex + 215), (float)(ey + 13), 12.0f, K18.a(this.ak, -1, 0.2f), K18.c);
        this.a(g, ex + 320, ey, 30, 24, ">", this.a(-15395813), -13356484, -3947581, () -> {
            o.anim = (o.anim + 1) % K82.ANIM.length;
            K82.save();
        });
        ey += 40;
        // live preview
        K18.a(g, ex, ey, ew, 70, 10, this.a(-16777216, 0.4f), cardBorder);
        K18.a(g, "PREVIEW", (float)(ex + 12), (float)(ey + 14), 8.5f, -8355712, K18.c);
        net.minecraft.resources.Identifier pf = o.font.isEmpty() ? K18.MC : K18.a(o.font);
        String pt = o.text.isEmpty() ? "Your text here" : o.text.replaceAll("\\{[^}]*\\}", "\u25a0");
        float psz = Math.min(o.size * 12.0f, 20.0f);
        float pw = K18.a(pt, psz, pf);
        if (pw > (float)(ew - 24)) {
            psz *= (float)(ew - 24) / pw;
        }
        K18.b(g, pt, (float)ex + (float)ew / 2.0f, (float)(ey + 44), psz, o.color, pf);
        if (o.underline) {
            float uw = K18.a(pt, psz, pf);
            K18.a(g, Math.round((float)ex + (float)ew / 2.0f - uw / 2.0f), Math.round((float)(ey + 44) + psz * 0.46f), Math.max(1, Math.round(uw)), 1, o.color);
        }
        ey += 80;
        return Math.max(listBottom + 40, ey);
    }

    static enum C82 {
        AUCTION("Auction", 61328, 130),
        RECENT("Recent Auctions", 60394, 154),
        TRANSACTIONS("Transactions", 61940, 178, K22.a),
        THEME("Theme", 60161, 202),
        CAPE("Cape", 61082, 226),
        COSMETICS("Mini Locker", 60237, 250, K22.a),
        MUSIC("Music", 60156, 274),
        STREAM("Stream", 61929, 298, K22.a),
        CROSSHAIR("Font", 60478, 322, K22.a),
        STATS("Utilities", 60081, 346, K22.a),
        SCOREBOARD("Scoreboard", 61201, 370),
        SKY("Sky", 60022, 394, K22.a),
        ROOM("Room", 60237, 418, K22.a),
        SETTINGS("Settings", 60192, 442),
        LIVESTREAMS("Live Streams", 61929, 466, K22.a),
        TEXT("Text", 60478, 490, K22.a);

        final String label;
        final int icon;
        final int y;
        final Identifier iconFont;

        private C82(String label, int icon, int y) {
            this(label, icon, y, K18.f);
        }

        private C82(String label, int icon, int y, Identifier iconFont) {
            this.label = label;
            this.icon = icon;
            this.y = y;
            this.iconFont = iconFont;
        }
    }

    private static final class C81 {
        private final int a;
        private final int b;
        private final int c;
        private final int d;
        private final Runnable e;
        C81(int a, int b, int c, int d, Runnable e) { this.a = a; this.b = b; this.c = c; this.d = d; this.e = e; }
        public int a() { return this.a; }
        public int b() { return this.b; }
        public int c() { return this.c; }
        public int d() { return this.d; }
        public Runnable e() { return this.e; }
        boolean a(float px, float py) {
            return px >= (float)this.a && px < (float)(this.a + this.c) && py >= (float)this.b && py < (float)(this.b + this.d);
        }



    }

    private static final class C83 {
        private final int a;
        private final int b;
        private final Consumer<Float> c;
        C83(int a, int b, Consumer<Float> c) { this.a = a; this.b = b; this.c = c; }
        public int a() { return this.a; }
        public int b() { return this.b; }
        public Consumer<Float> c() { return this.c; }


    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 */
package com.lethalauction.m;

import com.lethalauction.auction.Auctions;
import com.lethalauction.m.K9;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

public final class K55 {
    public static final int a = 0;
    public static final int b = 1;
    private static final int q = 300;
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 4;
    public static final int h = 5;
    public static final int i = 6;
    public static final int j = 7;
    public static final int k = 8;
    public static final int l = 9;
    public static final int m = 10;
    public static final String[] n = new String[]{"50/50 Lava", "Trapdoor", "Meteor", "Lightning", "Sumo", "Minefield", "Black Hole", "Shark Tank"};
    private static final long[] r = new long[]{22000L, 18000L, 19000L, 20000L, 21000L, 20000L, 23000L, 21000L};
    public static final int[] o = new int[]{0, 1, 2, 3};
    private static volatile int s = 0;
    public static final int[] p = new int[]{-41862, -11548161, -15797, -10888821, -5215233, -26051, -11677471, -2073973, -7617718, -8485121, -36797, -14235942};
    private static final List<C106> t = new ArrayList<C106>();
    private static final List<C106> pt = new ArrayList<C106>();   // preview-only fake players (never the real entries)
    private static boolean P;                                      // true while a Preview is running
    private static volatile boolean u;
    private static volatile boolean v;
    private static long w;
    private static long x;
    private static double y;
    private static double z;
    private static double A;
    private static volatile int B;
    private static volatile long C;
    private static volatile String D;
    private static long E;
    private static final double F = 2.2E-4;
    private static double G;
    private static long H;
    private static int I;
    private static int V = -1;
    private static long L;
    private static boolean J;
    private static volatile long K;

    private K55() {
    }

    public static int a() {
        return s;
    }

    public static synchronized List<C106> b() {
        return new ArrayList<C106>(P ? pt : t);
    }

    public static synchronized int c() {
        return (P ? pt : t).size();
    }

    public static boolean d() {
        return u;
    }

    public static boolean e() {
        return v;
    }

    public static long f() {
        return C;
    }

    public static double g() {
        long now = System.currentTimeMillis();
        if (v) {
            float p = x <= 0L ? 1.0f : Math.max(0.0f, Math.min(1.0f, (float)(now - w) / (float)x));
            double ease = 1.0 - Math.pow(1.0f - p, 3.0);
            return y + (z - y) * ease;
        }
        if (u && B < 0) {
            return G + (double)(now - H) * 2.2E-4;
        }
        return A;
    }

    public static boolean h() {
        return v && System.currentTimeMillis() >= w + x;
    }

    public static boolean i() {
        return !v && B >= 0;
    }

    public static int j() {
        return B;
    }

    public static long k() {
        return K;
    }

    public static synchronized String l() {
        List<C106> ls = P ? pt : t;
        return B >= 0 && B < ls.size() ? ls.get((int)K55.B).a : "";
    }

    public static synchronized void a(boolean collecting) {
        u = collecting;
        if (collecting) {
            // A new giveaway: wipe everyone from the previous round so no one carries over.
            P = false;
            t.clear();
            B = -1;
            E = System.currentTimeMillis();
            G = A;
            H = E;
        }
    }

    public static synchronized void m() {
        t.clear();
        pt.clear();
        P = false;
        B = -1;
        v = false;
        A = 0.0;
        G = 0.0;
        H = System.currentTimeMillis();
    }

    public static int n() {
        if (!u || K9.av <= 0 || v) {
            return -1;
        }
        long elapsed = System.currentTimeMillis() - E;
        int left = (int)Math.ceil((double)((long)K9.av * 1000L - elapsed) / 1000.0);
        return Math.max(0, left);
    }

    public static long o() {
        if (!u || K9.av <= 0 || v) {
            return -1L;
        }
        return Math.max(0L, (long)K9.av * 1000L - (System.currentTimeMillis() - E));
    }

    public static void p() {
        K55.q();
    }

    public static synchronized void q() {
        int w;
        int n = t.size();
        if (n < 2 || v) {
            return;
        }
        u = false;
        P = false;   // real giveaway, not a preview
        int type = K9.ax;
        // Honor the picked game directly (type 0-3).
        s = K55.b(type);
        B = w = (int)(Math.random() * (double)n);
        x = r[K55.b(s)] + (long)(Math.random() * 500.0);
        K55.w = System.currentTimeMillis();
        v = true;
        J = false;
        I = -1;
        V = -1;
    }

    private static int b(int t) {
        return t < 0 || t >= r.length ? 0 : t;
    }

    // Preview a game with fake players so you can watch it without a live giveaway.
    private static final String[] FAKE = new String[]{
        "burrocpvp", "ely_ion", "goose", "Denfial", "roman", "noode", "shado", "Inwont",
        "rando", "MBAJa", "KillJu", "ollebol", "v0_tt", "Ori_oid", "xGl_chi", "T8_obi",
        "aquati_han", "ch0pkins", "artakosi", "smuff_ave", "Luan2_962", "Itzzz5id", "stuffie_lax",
        "braningo", "Rosso_X", "EmerKnight", "alk_o", "pro_d_o37", "Hareb_an1", "benjo_214",
        "Crack_rge", "riu5633", "ItzNobyss", "ibfel", "svarteorn", "Jayteeob", "pickles_Z",
        "d4rf14", "alexehim", "Liamuey13", "spikie_es1", "Jadex345", "Mgamer0", "M2LD", "gurken_ffr" };

    public static synchronized void preview(int game) {
        // Preview is a pure visual demo: it fills its OWN fake list and never touches real entries.
        P = true;
        pt.clear();
        int count = 60 + (int)(Math.random() * 44.0);
        for (int i = 0; i < count; ++i) {
            String base = FAKE[i % FAKE.length];
            String nm = i < FAKE.length ? base : base + (i / FAKE.length + 1);
            pt.add(new C106(nm, i % 2 == 0 ? "twitch" : "youtube"));
        }
        s = K55.b(game);
        int nn = pt.size();
        B = (int)(Math.random() * (double)nn);
        x = r[K55.b(s)] + (long)(Math.random() * 500.0);
        K55.w = System.currentTimeMillis();
        v = true;
        u = false;
        J = false;
        I = -1;
        V = -1;
    }

    public static float r() {
        if (!v) {
            return B >= 0 ? 1.0f : 0.0f;
        }
        return x <= 0L ? 1.0f : Math.max(0.0f, Math.min(1.0f, (float)(System.currentTimeMillis() - w) / (float)x));
    }

    public static synchronized void s() {
        if (u && !v && K9.av > 0 && t.size() >= 2 && System.currentTimeMillis() - E >= (long)K9.av * 1000L) {
            K55.p();
        }
        if (v) {
            // Fire a game-specific sound each time a player is eliminated (burn for Lava, etc.).
            long now = System.currentTimeMillis();
            float prog = K55.r();
            float gp = Math.max(0.0f, (prog - 0.2f) / 0.8f);   // eliminations run once the game is up
            int nn = Math.max(2, (P ? pt : t).size());
            int elim = (int)(gp * (float)(nn - 1));
            if (elim != I) {
                I = elim;
                if (now - L >= 170L) {   // throttle so big lobbies don't machine-gun
                    L = now;
                    K55.elim();
                }
            }
            if (System.currentTimeMillis() >= w + x) {
                v = false;
                A = z;
                G = z;
                H = System.currentTimeMillis();
                K = System.currentTimeMillis();
                if (!J) {
                    J = true;
                    K55.v();
                }
            }
        }
    }

    private static void elim() {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null) {
            return;
        }
        try {
            float r = (float)Math.random();
            switch (s) {
                case 0: {   // 50/50 Lava: a burning sizzle only when someone burns
                    mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)SoundEvents.FIRE_EXTINGUISH, (float)(0.9f + r * 0.3f), (float)0.4f));
                    break;
                }
                case 1: {   // Trapdoor: a low wooden thud as the floor gives way
                    mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)((SoundEvent)SoundEvents.NOTE_BLOCK_BASS.value()), (float)(0.7f + r * 0.3f), (float)0.35f));
                    break;
                }
                case 3: {   // Lightning: a sharp high crack
                    mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)((SoundEvent)SoundEvents.NOTE_BLOCK_SNARE.value()), (float)(1.4f + r * 0.4f), (float)0.4f));
                    break;
                }
                case 4: {   // Sumo: a heavy shove / thud
                    mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)((SoundEvent)SoundEvents.NOTE_BLOCK_BASS.value()), (float)(0.5f + r * 0.15f), (float)0.4f));
                    break;
                }
                case 5: {   // Minefield: a low boom
                    mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)((SoundEvent)SoundEvents.NOTE_BLOCK_BASS.value()), (float)(0.4f + r * 0.1f), (float)0.5f));
                    mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)((SoundEvent)SoundEvents.NOTE_BLOCK_SNARE.value()), (float)(0.55f + r * 0.2f), (float)0.4f));
                    break;
                }
                case 6: {   // Black Hole: a deep ominous drone
                    mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)((SoundEvent)SoundEvents.NOTE_BLOCK_BASS.value()), (float)(0.4f + r * 0.08f), (float)0.35f));
                    break;
                }
                case 7: {   // Shark Tank: a watery hiss/splash
                    mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)SoundEvents.FIRE_EXTINGUISH, (float)(0.7f + r * 0.25f), (float)0.4f));
                    break;
                }
                default: {   // Meteor: a sharp impact
                    mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)((SoundEvent)SoundEvents.NOTE_BLOCK_SNARE.value()), (float)(0.8f + r * 0.3f), (float)0.35f));
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static void shoot() {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null) {
            return;
        }
        try {
            float pitch = 0.9f + (float)(Math.random() * (double)0.3f);
            mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)SoundEvents.ARROW_SHOOT, (float)pitch, (float)0.7f));
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static void v() {
        Minecraft mc = Minecraft.getInstance();
        if (mc == null) {
            return;
        }
        try {
            mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)SoundEvents.PLAYER_LEVELUP, (float)1.15f, (float)0.8f));
            mc.getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)((SoundEvent)SoundEvents.NOTE_BLOCK_BELL.value()), (float)1.2f, (float)0.6f));
        }
        catch (Exception exception) {
            // empty catch block
        }
        K55.announce();
    }

    // Force the giveaway to finish right now (ESC): pick a winner if needed, reveal and announce.
    public static synchronized void endEarly() {
        int nn = K55.t.size();
        if (nn < 2) {
            return;
        }
        if (K55.B < 0 || K55.B >= nn) {
            K55.B = (int)(Math.random() * (double)nn);
        }
        if (K55.s < 0 || K55.s > 1) {
            K55.s = K55.b(K9.ax);
        }
        K55.u = false;
        K55.v = false;
        K55.A = K55.z;
        K55.G = K55.z;
        K55.H = System.currentTimeMillis();
        K55.K = System.currentTimeMillis();
        if (!K55.J) {
            K55.J = true;
            K55.v();
        }
    }

    // Type the winner into the server chat so viewers can see the result.
    private static void announce() {
        if (P) return;   // a Preview never posts to chat
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc == null || mc.getConnection() == null) {
                return;
            }
            String win = K55.l();
            if (win == null || win.isEmpty()) {
                return;
            }
            String prize = K9.bh == null ? "" : K9.bh.trim();
            // No brackets/symbols — servers (DonutSMP) reject bracketed tags that look like staff prefixes
            // ("You can't send that message"). Keep it a plain player-style sentence so it posts.
            String msg = "Giveaway winner is " + win + (prize.isEmpty() ? "! Congrats" : " and won " + prize + "! Congrats");
            mc.getConnection().sendChat(msg);
            // local confirmation shows exactly what was announced (in case the server filters it)
            if (mc.player != null) {
                mc.player.sendSystemMessage((net.minecraft.network.chat.Component)net.minecraft.network.chat.Component.literal((String)("\u00a7e[Giveaway] \u00a7fWinner: \u00a7a" + win + (prize.isEmpty() ? "" : "\u00a7f won \u00a7e" + prize))));
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    // Chat entry hook: a viewer joins the giveaway by typing "!join <username>" in
    // the connected stream chat. The username they type is what's entered (falls back
    // to their chat name). One entry per name; only while entries are open.
    public static void a(String platform, String name, String text) {
        if (!u || v || text == null) {
            return;
        }
        String msg = text.trim();
        String low = msg.toLowerCase(java.util.Locale.ROOT);
        if (!low.equals("!join") && !low.startsWith("!join ") && !low.startsWith("!join\t")) {
            return;
        }
        String who = msg.length() > 5 ? msg.substring(5).trim() : "";
        if (who.isEmpty()) {
            who = name == null ? "" : name;
        }
        who = who.replaceFirst("^@", "").trim();
        if (who.length() > 24) {
            who = who.substring(0, 24);
        }
        // One entry per real chatter: key on the sender's own platform+username, so typing
        // "!join someoneelse" (or !join repeatedly) can't stack multiple entries for one person.
        String src = platform + ":" + (name == null ? who : name).toLowerCase(java.util.Locale.ROOT).trim();
        K55.a(who, platform, src, false);
    }

    public static void a(String plain) {
        long need;
        if (!u || v) {
            return;
        }
        Matcher in = Auctions.d(Auctions.c(plain));
        if (in == null) {
            return;
        }
        long amount = Auctions.e(in.group("amount").replace(" ", ""));
        if (amount != (need = Math.max(1L, Auctions.e(K9.at.trim())))) {
            return;
        }
        K55.a(in.group("name"), "game", "game:" + in.group("name").toLowerCase(java.util.Locale.ROOT), false);
    }

    private static synchronized void a(String name, String platform, String src, boolean allowDupe) {
        if (v || t.size() >= 300) {
            return;
        }
        if ((name = name.trim()).isEmpty()) {
            return;
        }
        if (!allowDupe) {
            for (C106 e : t) {
                // Reject if the same entry name is already in, OR this exact chatter already joined.
                if (e.a.equalsIgnoreCase(name) || (!src.isEmpty() && src.equalsIgnoreCase(e.d))) {
                    return;
                }
            }
        }
        t.add(new C106(name, platform, src));
        C = System.currentTimeMillis();
        D = name;
    }

    public static String t() {
        return D;
    }

    public static int a(int i) {
        return p[Math.floorMod(i, p.length)];
    }

    static {
        B = -1;
        D = "";
        I = -1;
    }

    public static final class C106 {
        public final String a;
        public final String b;
        public final long c;
        public final String d;   // sender identity ("platform:chatter"), used to stop one person joining twice

        C106(String name, String platform) {
            this(name, platform, platform + ":" + (name == null ? "" : name.toLowerCase(java.util.Locale.ROOT)));
        }

        C106(String name, String platform, String src) {
            this.a = name;
            this.b = platform;
            this.c = System.currentTimeMillis();
            this.d = src == null ? "" : src;
        }
    }
}


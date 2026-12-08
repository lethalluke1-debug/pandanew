package com.lethalauction.m;

import com.lethalauction.m.K9;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

/**
 * Smartwatch music backend. Plays Minecraft's own music-disc tracks so no audio
 * assets need shipping. Controls: play/pause, next, prev, volume. Auto-advances
 * when a track finishes. Everything is wrapped so it can never crash the client.
 */
public final class K64 {

    public static final class Track {
        public final Holder<SoundEvent> sound;
        public final String title;
        public final String artist;
        public final int seconds;
        Track(Holder<SoundEvent> sound, String title, String artist, int seconds) {
            this.sound = sound; this.title = title; this.artist = artist; this.seconds = seconds;
        }
    }

    private static final Track[] TRACKS = new Track[]{
        new Track(SoundEvents.MUSIC_DISC_CAT, "cat", "C418", 185),
        new Track(SoundEvents.MUSIC_DISC_13, "13", "C418", 178),
        new Track(SoundEvents.MUSIC_DISC_BLOCKS, "blocks", "C418", 345),
        new Track(SoundEvents.MUSIC_DISC_CHIRP, "chirp", "C418", 185),
        new Track(SoundEvents.MUSIC_DISC_FAR, "far", "C418", 174),
        new Track(SoundEvents.MUSIC_DISC_MALL, "mall", "C418", 197),
        new Track(SoundEvents.MUSIC_DISC_MELLOHI, "mellohi", "C418", 96),
        new Track(SoundEvents.MUSIC_DISC_STAL, "stal", "C418", 150),
        new Track(SoundEvents.MUSIC_DISC_STRAD, "strad", "C418", 188),
        new Track(SoundEvents.MUSIC_DISC_WARD, "ward", "C418", 251),
        new Track(SoundEvents.MUSIC_DISC_11, "11", "C418", 71),
        new Track(SoundEvents.MUSIC_DISC_WAIT, "wait", "C418", 238),
        new Track(SoundEvents.MUSIC_DISC_PIGSTEP, "Pigstep", "Lena Raine", 148),
        new Track(SoundEvents.MUSIC_DISC_OTHERSIDE, "otherside", "Lena Raine", 195),
        new Track(SoundEvents.MUSIC_DISC_PRECIPICE, "Precipice", "Lena Raine", 299),
        new Track(SoundEvents.MUSIC_DISC_5, "5", "Samuel Aberg", 178),
        new Track(SoundEvents.MUSIC_DISC_RELIC, "Relic", "Aaron Cherof", 218),
        new Track(SoundEvents.MUSIC_DISC_CREATOR, "Creator", "Aaron Cherof", 176),
    };

    private static SimpleSoundInstance current;
    private static boolean playing = false;
    private static long startMs = 0L;

    private K64() {}

    public static int count() { return TRACKS.length; }

    public static int index() {
        int i = K9.phoneMusicTrack;
        if (i < 0 || i >= TRACKS.length) i = 0;
        return i;
    }

    public static Track track() { return TRACKS[index()]; }
    public static Track track(int i) { return TRACKS[Math.floorMod(i, TRACKS.length)]; }
    public static boolean isPlaying() { return playing; }

    public static float volume() {
        float v = K9.phoneMusicVol;
        if (v < 0.0f) v = 0.0f; if (v > 1.0f) v = 1.0f;
        return v;
    }

    public static void setVolume(float v) {
        if (v < 0.0f) v = 0.0f; if (v > 1.0f) v = 1.0f;
        K9.phoneMusicVol = v;
        K9.b();
    }

    // Seconds elapsed in the current track (estimate).
    public static int elapsed() {
        if (!playing) return 0;
        return (int)((System.currentTimeMillis() - startMs) / 1000L);
    }

    public static int duration() { return track().seconds; }

    private static void stopCurrent() {
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc != null && current != null) mc.getSoundManager().stop((SoundInstance)current);
        } catch (Throwable t) {}
        current = null;
    }

    public static void play() {
        try {
            Minecraft mc = Minecraft.getInstance();
            if (mc == null) return;
            stopCurrent();
            current = SimpleSoundInstance.forUI((SoundEvent)track().sound.value(), 1.0f, volume());
            mc.getSoundManager().play((SoundInstance)current);
            playing = true;
            startMs = System.currentTimeMillis();
        } catch (Throwable t) {
            playing = false;
        }
    }

    public static void pause() {
        stopCurrent();
        playing = false;
    }

    public static void toggle() {
        if (playing) pause();
        else play();
    }

    public static void setTrack(int i) {
        K9.phoneMusicTrack = Math.floorMod(i, TRACKS.length);
        K9.b();
        if (playing) play();
    }

    public static void next() { setTrack(index() + 1); }
    public static void prev() { setTrack(index() - 1); }

    // Called each client tick: auto-advance when a track ends.
    public static void tick() {
        try {
            if (!playing || current == null) return;
            Minecraft mc = Minecraft.getInstance();
            if (mc == null) return;
            // give it a moment to register, then watch for the sound finishing
            long el = System.currentTimeMillis() - startMs;
            if (el > 1500L && !mc.getSoundManager().isActive((SoundInstance)current)) {
                next();
            }
        } catch (Throwable t) {}
    }
}

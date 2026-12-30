package com.lethalauction.m;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

/**
 * Client-side weather + time-of-day override.
 *
 * Everything here only touches the LOCAL client level, so it changes what the
 * player sees and never the server or anyone else. Weather is forced by pinning
 * the client rain/thunder gradients each tick; the time of day is locked by
 * re-asserting the client game time (which drives the overworld sky clock).
 */
public final class K83 {
    private static final long DAY = 24000L;
    // captured game-time for "Keep current time"; MIN_VALUE = not captured yet
    private static long keepTarget = Long.MIN_VALUE;

    private K83() {
    }

    public static void a(Minecraft mc) {
        if (mc == null) {
            return;
        }
        ClientLevel level = mc.level;
        if (level == null) {
            keepTarget = Long.MIN_VALUE;
            return;
        }

        // ---- weather ----
        switch (K9.weatherMode) {
            case 1: // clear
                level.setRainLevel(0.0f);
                level.setThunderLevel(0.0f);
                break;
            case 2: // rain
                level.setRainLevel(1.0f);
                level.setThunderLevel(0.0f);
                break;
            case 3: // rain + thunder
                level.setRainLevel(1.0f);
                level.setThunderLevel(1.0f);
                break;
            default: // 0 = off: leave the server's weather alone
                break;
        }

        // ---- time of day ----
        int tm = K9.timeMode;
        if (tm <= 0) {
            keepTarget = Long.MIN_VALUE;
            return;
        }
        long now = level.getLevelData().getGameTime();
        long target;
        if (tm == 5) {
            // keep current: freeze at whatever it was when the mode turned on
            if (keepTarget == Long.MIN_VALUE) {
                keepTarget = now;
            }
            target = keepTarget;
        } else {
            keepTarget = Long.MIN_VALUE;
            long offset;
            switch (tm) {
                case 1:
                    offset = 23000L; // sunrise
                    break;
                case 2:
                    offset = 6000L;  // day / noon (brightest)
                    break;
                case 3:
                    offset = 12000L; // sunset
                    break;
                case 4:
                    offset = 18000L; // night / midnight
                    break;
                default:
                    offset = 6000L;
                    break;
            }
            long dayStart = now - Math.floorMod(now, DAY);
            target = dayStart + offset;
        }
        level.setTimeFromServer(target);
    }
}

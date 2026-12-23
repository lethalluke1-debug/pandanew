/*
 * Lethal Client — async profile-picture / avatar loader.
 * URL -> downloaded image (off-thread) -> GPU texture (main thread), cached by URL.
 * Returns null while loading or on failure so callers can draw a fallback.
 */
package com.lethalauction.m;

import com.mojang.blaze3d.platform.NativeImage;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public final class K75 {
    public static final class Avatar {
        public final Identifier id;
        public final int w;
        public final int h;
        Avatar(Identifier id, int w, int h) {
            this.id = id;
            this.w = w;
            this.h = h;
        }
    }

    private static final Map<String, Avatar> CACHE = new ConcurrentHashMap<String, Avatar>();
    private static final Set<String> LOADING = ConcurrentHashMap.newKeySet();

    private K75() {
    }

    // Circular avatar, or null while it downloads / on failure. Safe to call every frame.
    public static Avatar get(String url) {
        return fetch(url, true);
    }

    // Rectangular image (e.g. a stream thumbnail), or null while it downloads / on failure.
    public static Avatar getRect(String url) {
        return fetch(url, false);
    }

    private static Avatar fetch(String url, boolean circle) {
        if (url == null || url.isEmpty()) {
            return null;
        }
        String key = (circle ? "c|" : "r|") + url;
        Avatar a = CACHE.get(key);
        if (a != null) {
            return a;
        }
        if (LOADING.add(key)) {
            Thread th = new Thread(() -> K75.load(url, circle, key), "lethal-image");
            th.setDaemon(true);
            th.start();
        }
        return null;
    }

    private static void load(String url, boolean circle, String key) {
        try {
            HttpURLConnection c = (HttpURLConnection)URI.create(url).toURL().openConnection();
            c.setConnectTimeout(6000);
            c.setReadTimeout(6000);
            c.setInstanceFollowRedirects(true);
            c.setRequestProperty("User-Agent", "LethalClient");
            if (c.getResponseCode() / 100 != 2) {
                c.disconnect();
                LOADING.remove(key);
                return;
            }
            byte[] bytes;
            try (InputStream in = c.getInputStream();){
                bytes = in.readAllBytes();
            }
            c.disconnect();
            BufferedImage bi = ImageIO.read((InputStream)new ByteArrayInputStream(bytes));
            if (bi == null) {
                LOADING.remove(key);
                return;
            }
            int w = bi.getWidth();
            int h = bi.getHeight();
            NativeImage img = new NativeImage(w, h, true);
            float cx = (w - 1) / 2.0f;
            float cy = (h - 1) / 2.0f;
            float rad = Math.min(w, h) / 2.0f;
            for (int y = 0; y < h; ++y) {
                for (int x = 0; x < w; ++x) {
                    int a = 255;
                    if (circle) {
                        // circular alpha mask with a ~1.5px soft edge
                        float dx = x - cx;
                        float dy = y - cy;
                        float d = (float)Math.sqrt(dx * dx + dy * dy);
                        if (d > rad) a = 0;
                        else if (d > rad - 1.5f) a = (int)(255.0f * (rad - d) / 1.5f);
                    }
                    img.setPixel(x, y, a << 24 | bi.getRGB(x, y) & 0xFFFFFF);
                }
            }
            Minecraft.getInstance().execute(() -> K75.register(key, img, w, h));
        } catch (Throwable t) {
            LOADING.remove(key);
        }
    }

    private static void register(String key, NativeImage img, int w, int h) {
        try {
            String path = "img/" + Integer.toHexString(key.hashCode() & Integer.MAX_VALUE);
            Identifier id = Identifier.fromNamespaceAndPath((String)"lethalauction", (String)path);
            DynamicTexture tex = new DynamicTexture(() -> "Lethal Client image", img);
            Minecraft.getInstance().getTextureManager().register(id, (AbstractTexture)tex);
            CACHE.put(key, new Avatar(id, w, h));
        } catch (Throwable t) {
            // ignore
        } finally {
            LOADING.remove(key);
        }
    }
}

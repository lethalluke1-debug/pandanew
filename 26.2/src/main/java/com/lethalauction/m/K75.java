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

    // ---- live-ish preview: one reusable slot per URL, re-fetched on an interval so the frame updates ----
    static final class Live {
        volatile long bucket = -1L;
        volatile boolean loading = false;
        volatile Avatar cur = null;
    }
    private static final Map<String, Live> LIVE = new ConcurrentHashMap<String, Live>();

    // A preview frame for `url` that refreshes every refreshMs. Returns the latest frame (or null until
    // the first one is ready). Reuses a single GPU texture per URL — old frames are released, no leak.
    public static Avatar getLive(String url, long refreshMs) {
        if (url == null || url.isEmpty()) {
            return null;
        }
        Live lv = LIVE.computeIfAbsent(url, k -> new Live());
        long bucket = System.currentTimeMillis() / refreshMs;
        if (bucket != lv.bucket && !lv.loading) {
            lv.loading = true;
            lv.bucket = bucket;
            final long b = bucket;
            Thread th = new Thread(() -> K75.loadLive(url, b, lv), "lethal-live");
            th.setDaemon(true);
            th.start();
        }
        return lv.cur;
    }

    private static void loadLive(String url, long bucket, Live lv) {
        try {
            // cache-bust so the CDN hands us the newest frame instead of a cached one
            String fetchUrl = url + (url.contains("?") ? "&" : "?") + "cb=" + bucket;
            HttpURLConnection c = (HttpURLConnection)URI.create(fetchUrl).toURL().openConnection();
            c.setConnectTimeout(6000);
            c.setReadTimeout(6000);
            c.setInstanceFollowRedirects(true);
            c.setRequestProperty("User-Agent", "LethalClient");
            if (c.getResponseCode() / 100 != 2) {
                c.disconnect();
                lv.loading = false;
                return;
            }
            byte[] bytes;
            try (InputStream in = c.getInputStream();){
                bytes = in.readAllBytes();
            }
            c.disconnect();
            BufferedImage bi = ImageIO.read((InputStream)new ByteArrayInputStream(bytes));
            if (bi == null) {
                lv.loading = false;
                return;
            }
            int w = bi.getWidth();
            int h = bi.getHeight();
            NativeImage img = new NativeImage(w, h, true);
            // round the corners into the image's own alpha so the preview box has no black corners
            float r = Math.min(w, h) * 0.07f;
            for (int y = 0; y < h; ++y) {
                for (int x = 0; x < w; ++x) {
                    int a = 255;
                    float ax = -1.0f, ay = -1.0f;
                    if (x < r && y < r) { ax = r; ay = r; }
                    else if (x >= w - r && y < r) { ax = w - 1 - r; ay = r; }
                    else if (x < r && y >= h - r) { ax = r; ay = h - 1 - r; }
                    else if (x >= w - r && y >= h - r) { ax = w - 1 - r; ay = h - 1 - r; }
                    if (ax >= 0.0f) {
                        float d = (float)Math.sqrt((x - ax) * (x - ax) + (y - ay) * (y - ay));
                        if (d > r) a = 0;
                        else if (d > r - 1.5f) a = (int)(255.0f * (r - d) / 1.5f);
                    }
                    img.setPixel(x, y, a << 24 | bi.getRGB(x, y) & 0xFFFFFF);
                }
            }
            Minecraft.getInstance().execute(() -> {
                try {
                    Identifier id = Identifier.fromNamespaceAndPath((String)"lethalauction", (String)("live/" + Integer.toHexString((url + bucket).hashCode() & Integer.MAX_VALUE)));
                    DynamicTexture tex = new DynamicTexture(() -> "Lethal Client live preview", img);
                    Minecraft.getInstance().getTextureManager().register(id, (AbstractTexture)tex);
                    Avatar old = lv.cur;
                    lv.cur = new Avatar(id, w, h);
                    if (old != null && !old.id.equals(id)) {
                        try { Minecraft.getInstance().getTextureManager().release(old.id); } catch (Throwable t) {}
                    }
                } catch (Throwable t) {
                    // ignore
                } finally {
                    lv.loading = false;
                }
            });
        } catch (Throwable t) {
            lv.loading = false;
        }
    }

    // Like getLive, but `url` is a storyboard sprite (a cols x rows grid of frames) and we crop
    // the single `tile`. Used for the YouTube live current-frame preview. Null until ready / on failure.
    public static Avatar getLiveCrop(String url, int cols, int rows, int tile, long refreshMs) {
        if (url == null || url.isEmpty() || cols <= 0 || rows <= 0) {
            return null;
        }
        String key = url + "#t" + tile;
        Live lv = LIVE.computeIfAbsent(key, k -> new Live());
        long bucket = System.currentTimeMillis() / refreshMs;
        if (bucket != lv.bucket && !lv.loading) {
            lv.loading = true;
            lv.bucket = bucket;
            final long b = bucket;
            final int cc = cols, rr = rows, tt = tile;
            Thread th = new Thread(() -> K75.loadLiveTile(url, key, b, lv, cc, rr, tt), "lethal-live");
            th.setDaemon(true);
            th.start();
        }
        return lv.cur;
    }

    private static void loadLiveTile(String url, String key, long bucket, Live lv, int cols, int rows, int tile) {
        try {
            HttpURLConnection c = (HttpURLConnection)URI.create(url).toURL().openConnection();
            c.setConnectTimeout(6000);
            c.setReadTimeout(6000);
            c.setInstanceFollowRedirects(true);
            c.setRequestProperty("User-Agent", "LethalClient");
            if (c.getResponseCode() / 100 != 2) {
                c.disconnect();
                lv.loading = false;
                return;
            }
            byte[] bytes;
            try (InputStream in = c.getInputStream();){
                bytes = in.readAllBytes();
            }
            c.disconnect();
            BufferedImage full = ImageIO.read((InputStream)new ByteArrayInputStream(bytes));
            if (full == null) { lv.loading = false; return; }
            int tw = full.getWidth() / cols;
            int th = full.getHeight() / rows;
            if (tw <= 0 || th <= 0) { lv.loading = false; return; }
            int ox = tile % cols * tw;
            int oy = tile / cols * th;
            if (oy + th > full.getHeight()) oy = full.getHeight() - th;
            if (ox + tw > full.getWidth()) ox = full.getWidth() - tw;
            final int fox = Math.max(0, ox), foy = Math.max(0, oy);
            NativeImage img = new NativeImage(tw, th, true);
            float r = Math.min(tw, th) * 0.07f;
            for (int y = 0; y < th; ++y) {
                for (int x = 0; x < tw; ++x) {
                    int a = 255;
                    float ax = -1.0f, ay = -1.0f;
                    if ((float)x < r && (float)y < r) { ax = r; ay = r; }
                    else if ((float)x >= (float)tw - r && (float)y < r) { ax = (float)tw - 1.0f - r; ay = r; }
                    else if ((float)x < r && (float)y >= (float)th - r) { ax = r; ay = (float)th - 1.0f - r; }
                    else if ((float)x >= (float)tw - r && (float)y >= (float)th - r) { ax = (float)tw - 1.0f - r; ay = (float)th - 1.0f - r; }
                    if (ax >= 0.0f) {
                        float d = (float)Math.sqrt(((float)x - ax) * ((float)x - ax) + ((float)y - ay) * ((float)y - ay));
                        if (d > r) a = 0;
                        else if (d > r - 1.5f) a = (int)(255.0f * (r - d) / 1.5f);
                    }
                    img.setPixel(x, y, a << 24 | full.getRGB(fox + x, foy + y) & 0xFFFFFF);
                }
            }
            Minecraft.getInstance().execute(() -> {
                try {
                    Identifier id = Identifier.fromNamespaceAndPath((String)"lethalauction", (String)("live/" + Integer.toHexString((key + bucket).hashCode() & Integer.MAX_VALUE)));
                    DynamicTexture tex = new DynamicTexture(() -> "Lethal Client live frame", img);
                    Minecraft.getInstance().getTextureManager().register(id, (AbstractTexture)tex);
                    Avatar old = lv.cur;
                    lv.cur = new Avatar(id, tw, th);
                    if (old != null && !old.id.equals(id)) {
                        try { Minecraft.getInstance().getTextureManager().release(old.id); } catch (Throwable t) {}
                    }
                } catch (Throwable t) {
                } finally {
                    lv.loading = false;
                }
            });
        } catch (Throwable t) {
            lv.loading = false;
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

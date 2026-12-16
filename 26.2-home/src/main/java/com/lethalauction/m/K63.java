package com.lethalauction.m;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lethalauction.mixin.MinecraftUserAccessor;
import com.mojang.blaze3d.platform.NativeImage;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

/**
 * Microsoft-account switcher (Essential-style). Adds accounts through the
 * Microsoft device-code OAuth flow, stores them locally, and swaps the live
 * game session so you can jump between accounts without restarting.
 */
public final class K63 {
    // Minecraft's own Azure AD app id (public client) - supports the v2.0
    // device-code flow on the consumer tenant with the Xbox sign-in scope.
    private static final String CLIENT_ID = "389b1b32-b5d5-43b2-bddc-84ce938d6737";
    private static final String DEVICE_URL = "https://login.microsoftonline.com/consumers/oauth2/v2.0/devicecode";
    private static final String TOKEN_URL = "https://login.microsoftonline.com/consumers/oauth2/v2.0/token";
    private static final String SCOPE = "XboxLive.signin offline_access";
    private static final String XBL_URL = "https://user.auth.xboxlive.com/user/authenticate";
    private static final String XSTS_URL = "https://xsts.auth.xboxlive.com/xsts/authorize";
    private static final String MC_LOGIN = "https://api.minecraftservices.com/authentication/login_with_xbox";
    private static final String MC_PROFILE = "https://api.minecraftservices.com/minecraft/profile";

    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("lethalauction_accounts.json");
    private static final Gson GSON = new Gson();
    private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15L)).followRedirects(HttpClient.Redirect.NORMAL).build();

    private static final List<Acc> ACCOUNTS = new CopyOnWriteArrayList<>();
    private static String activeUuid = "";
    private static boolean loaded = false;

    // ---- add-flow state (read by the GUI) ----
    public static final int IDLE = 0, WAITING = 1, WORKING = 2, DONE = 3, FAIL = 4;
    private static volatile int addState = IDLE;
    private static volatile String addMsg = "";
    private static volatile String userCode = "";
    private static volatile String verifyUri = "";
    private static volatile Thread addThread = null;

    public static final class Acc {
        String name, uuid, mcToken, refresh, xuid;
        Acc() {}
        Acc(String name, String uuid, String mcToken, String refresh, String xuid) {
            this.name = name; this.uuid = uuid; this.mcToken = mcToken; this.refresh = refresh; this.xuid = xuid;
        }
        public String name() { return name == null ? "?" : name; }
        public String uuid() { return uuid == null ? "" : uuid; }
    }

    private K63() {}

    // ---------------------------------------------------------------- listing
    public static List<Acc> list() {
        ensureLoaded();
        return new ArrayList<>(ACCOUNTS);
    }

    public static String activeUuid() {
        ensureLoaded();
        if (activeUuid.isEmpty()) {
            try {
                UUID u = Minecraft.getInstance().getUser().getProfileId();
                if (u != null) activeUuid = u.toString().replace("-", "");
            } catch (Throwable ignored) {}
        }
        return activeUuid;
    }

    public static boolean isActive(Acc a) {
        return a != null && !a.uuid().isEmpty() && a.uuid().equalsIgnoreCase(activeUuid());
    }

    public static int addState() { return addState; }
    public static String addMsg() { return addMsg; }
    public static String userCode() { return userCode; }
    public static String verifyUri() { return verifyUri; }

    // ------------------------------------------------------------- apply/swap
    /** Swaps the live game session to this account. Returns an error string, or "" on success. */
    public static String apply(Acc a) {
        if (a == null) return "No account";
        try {
            UUID id = parseUuid(a.uuid);
            if (id == null) return "Bad account id";
            User u = new User(a.name, id, a.mcToken == null ? "" : a.mcToken,
                    Optional.ofNullable(a.xuid == null || a.xuid.isEmpty() ? null : a.xuid),
                    Optional.empty());
            ((MinecraftUserAccessor)(Object)Minecraft.getInstance()).lethalauction$setUser(u);
            activeUuid = a.uuid;
            return "";
        } catch (Throwable t) {
            return "Switch failed: " + t.getMessage();
        }
    }

    /**
     * Switches to an account the way a button handler wants: renews the token
     * from the saved session first (so a day-old account still joins servers),
     * falling back to the stored token if the renew fails. Runs network calls,
     * so callers should invoke it on a background thread. Updates add-state so
     * the GUI can show progress. Returns ""/error.
     */
    public static String switchTo(Acc a) {
        if (a == null) return "No account";
        addState = WORKING;
        addMsg = "Switching to " + a.name() + "...";
        String err;
        if (a.refresh != null && !a.refresh.isEmpty()) {
            err = refresh(a);
            if (!err.isEmpty()) err = apply(a); // offline / expired session: use stored token
        } else {
            err = apply(a);
        }
        if (err.isEmpty()) { addState = DONE; addMsg = "Switched to " + a.name() + "."; }
        else { addState = FAIL; addMsg = err; }
        return err;
    }

    public static void remove(Acc a) {
        if (a == null) return;
        ensureLoaded();
        ACCOUNTS.removeIf(x -> x.uuid != null && x.uuid.equalsIgnoreCase(a.uuid));
        save();
    }

    // -------------------------------------------------------- add (device code)
    public static void beginAdd() {
        if (addState == WAITING || addState == WORKING) return;
        addState = WORKING;
        addMsg = "Contacting Microsoft...";
        userCode = "";
        verifyUri = "";
        addThread = new Thread(K63::runDeviceFlow, "lethal-ms-login");
        addThread.setDaemon(true);
        addThread.start();
    }

    public static void cancelAdd() {
        Thread t = addThread;
        if (t != null) t.interrupt();
        addThread = null;
        addState = IDLE;
        addMsg = "";
        userCode = "";
        verifyUri = "";
    }

    public static void clearAddResult() {
        if (addState == DONE || addState == FAIL) {
            addState = IDLE;
            addMsg = "";
        }
    }

    private static void runDeviceFlow() {
        try {
            // 1. device code
            JsonObject dev = postForm(DEVICE_URL, "client_id=" + CLIENT_ID + "&scope=" + enc(SCOPE));
            String deviceCode = str(dev, "device_code");
            userCode = str(dev, "user_code");
            verifyUri = str(dev, "verification_uri");
            if (verifyUri.isEmpty()) verifyUri = "https://microsoft.com/link";
            int interval = dev.has("interval") ? dev.get("interval").getAsInt() : 5;
            if (deviceCode.isEmpty() || userCode.isEmpty()) {
                String e = str(dev, "error_description");
                if (e.isEmpty()) e = str(dev, "error");
                fail(e.isEmpty() ? "Microsoft did not return a code." : ("Microsoft: " + e));
                return;
            }
            addState = WAITING;
            // One-click: open the browser straight to the sign-in page. The
            // "complete" URL pre-fills the code so there is nothing to type.
            String complete = str(dev, "verification_uri_complete");
            try { Util.getPlatform().openUri(complete.isEmpty() ? verifyUri : complete); } catch (Throwable ignored) {}
            addMsg = complete.isEmpty() ? ("Enter the code at " + verifyUri) : "Finish sign-in in your browser.";

            // 2. poll for the token
            String msToken = null, msRefresh = null;
            long deadline = System.currentTimeMillis() + 15L * 60L * 1000L;
            while (System.currentTimeMillis() < deadline) {
                if (Thread.currentThread().isInterrupted()) return;
                Thread.sleep(Math.max(1, interval) * 1000L);
                HttpResponse<String> r = raw(TOKEN_URL,
                        "grant_type=urn:ietf:params:oauth:grant-type:device_code&client_id=" + CLIENT_ID + "&device_code=" + enc(deviceCode));
                JsonObject jo = JsonParser.parseString(r.body()).getAsJsonObject();
                if (r.statusCode() == 200) {
                    msToken = str(jo, "access_token");
                    msRefresh = str(jo, "refresh_token");
                    break;
                }
                String err = str(jo, "error");
                if (err.equals("authorization_pending")) continue;
                if (err.equals("slow_down")) { interval += 2; continue; }
                if (err.equals("expired_token") || err.equals("expired_device_code")) { fail("The code expired. Try again."); return; }
                if (err.equals("authorization_declined")) { fail("Sign-in was declined."); return; }
                fail("Microsoft error: " + (err.isEmpty() ? ("HTTP " + r.statusCode()) : err));
                return;
            }
            if (msToken == null) { fail("Timed out waiting for sign-in."); return; }

            addState = WORKING;
            addMsg = "Signing in to Xbox Live...";
            Acc acc = xboxToMinecraft(msToken, msRefresh);
            if (acc == null) return; // fail() already set
            addAccount(acc);
            apply(acc);
            addState = DONE;
            addMsg = "Added " + acc.name + " and switched to it.";
        } catch (InterruptedException ie) {
            // cancelled
        } catch (Throwable t) {
            fail("Login failed: " + t.getMessage());
        } finally {
            addThread = null;
        }
    }

    /** Runs XBL -> XSTS -> Minecraft -> profile. Returns the account, or null (with fail() set). */
    private static Acc xboxToMinecraft(String msToken, String msRefresh) throws Exception {
        // 3. Xbox Live
        JsonObject xblReq = new JsonObject();
        JsonObject xblProps = new JsonObject();
        xblProps.addProperty("AuthMethod", "RPS");
        xblProps.addProperty("SiteName", "user.auth.xboxlive.com");
        xblProps.addProperty("RpsTicket", "d=" + msToken);
        xblReq.add("Properties", xblProps);
        xblReq.addProperty("RelyingParty", "http://auth.xboxlive.com");
        xblReq.addProperty("TokenType", "JWT");
        JsonObject xbl = postJson(XBL_URL, xblReq, null);
        String xblToken = str(xbl, "Token");
        if (xblToken.isEmpty()) { fail("Xbox Live sign-in failed."); return null; }

        // 4. XSTS
        addMsg = "Authorizing with Xbox...";
        JsonObject xstsReq = new JsonObject();
        JsonObject xstsProps = new JsonObject();
        xstsProps.addProperty("SandboxId", "RETAIL");
        JsonArray toks = new JsonArray();
        toks.add(xblToken);
        xstsProps.add("UserTokens", toks);
        xstsReq.add("Properties", xstsProps);
        xstsReq.addProperty("RelyingParty", "rp://api.minecraftservices.com/");
        xstsReq.addProperty("TokenType", "JWT");
        HttpResponse<String> xstsRes = rawJson(XSTS_URL, xstsReq, null);
        if (xstsRes.statusCode() == 401) {
            long xerr = 0L;
            try { xerr = JsonParser.parseString(xstsRes.body()).getAsJsonObject().get("XErr").getAsLong(); } catch (Throwable ignored) {}
            if (xerr == 2148916233L) fail("This Microsoft account has no Xbox profile. Create one at xbox.com, then try again.");
            else if (xerr == 2148916235L) fail("Xbox Live is not available in this account's country.");
            else if (xerr == 2148916236L || xerr == 2148916237L) fail("This account needs adult verification.");
            else if (xerr == 2148916238L) fail("This is a child account; add it to a Family to continue.");
            else fail("Xbox authorization failed (" + xerr + ").");
            return null;
        }
        JsonObject xsts = JsonParser.parseString(xstsRes.body()).getAsJsonObject();
        String xstsToken = str(xsts, "Token");
        String uhs = "";
        String xid = "";
        try {
            JsonObject claim = xsts.getAsJsonObject("DisplayClaims").getAsJsonArray("xui").get(0).getAsJsonObject();
            uhs = claim.has("uhs") ? claim.get("uhs").getAsString() : "";
            xid = claim.has("xid") ? claim.get("xid").getAsString() : "";
        } catch (Throwable ignored) {}
        if (xstsToken.isEmpty() || uhs.isEmpty()) { fail("Xbox authorization returned no token."); return null; }

        // 5. Minecraft services login
        addMsg = "Signing in to Minecraft...";
        JsonObject mcReq = new JsonObject();
        mcReq.addProperty("identityToken", "XBL3.0 x=" + uhs + ";" + xstsToken);
        JsonObject mc = postJson(MC_LOGIN, mcReq, null);
        String mcToken = str(mc, "access_token");
        if (mcToken.isEmpty()) { fail("Minecraft sign-in failed."); return null; }

        // 6. profile (name + uuid). No profile => account owns no copy of the game.
        addMsg = "Loading profile...";
        HttpResponse<String> profRes = HTTP.send(HttpRequest.newBuilder(URI.create(MC_PROFILE))
                .header("Authorization", "Bearer " + mcToken)
                .timeout(Duration.ofSeconds(20L)).GET().build(), HttpResponse.BodyHandlers.ofString());
        if (profRes.statusCode() != 200) { fail("This account doesn't own Minecraft (profile " + profRes.statusCode() + ")."); return null; }
        JsonObject prof = JsonParser.parseString(profRes.body()).getAsJsonObject();
        String name = str(prof, "name");
        String id = str(prof, "id");
        if (id.isEmpty()) { fail("No Minecraft profile on this account."); return null; }
        return new Acc(name, id, mcToken, msRefresh, xid);
    }

    /** Refreshes an account's token via its stored refresh token. Returns ""/error. */
    public static String refresh(Acc a) {
        if (a == null) return "No account";
        if (a.refresh == null || a.refresh.isEmpty()) return "No saved session; use Add account again.";
        try {
            JsonObject jo = postForm(TOKEN_URL,
                    "grant_type=refresh_token&client_id=" + CLIENT_ID + "&refresh_token=" + enc(a.refresh) + "&scope=" + enc(SCOPE));
            String msToken = str(jo, "access_token");
            String msRefresh = str(jo, "refresh_token");
            if (msToken.isEmpty()) return "Session expired; use Add account again.";
            addState = WORKING;
            Acc fresh = xboxToMinecraft(msToken, msRefresh.isEmpty() ? a.refresh : msRefresh);
            addState = IDLE;
            if (fresh == null) { String m = addMsg; addMsg = ""; return m.isEmpty() ? "Refresh failed." : m; }
            fresh.refresh = msRefresh.isEmpty() ? a.refresh : msRefresh;
            addAccount(fresh);
            return apply(fresh);
        } catch (Throwable t) {
            addState = IDLE;
            return "Refresh failed: " + t.getMessage();
        }
    }

    // ------------------------------------------------------------- head avatars
    private static final Map<String, Identifier> HEADS = new ConcurrentHashMap<>();
    private static final Set<String> HEAD_PENDING = ConcurrentHashMap.newKeySet();
    private static final Identifier HEAD_FAILED = Identifier.fromNamespaceAndPath("lethalauction", "acchead_failed");

    /** Returns the player-head skin texture for a uuid, or null while it loads (kicks an async fetch). */
    public static Identifier head(String uuid) {
        if (uuid == null || uuid.isEmpty()) return null;
        String key = uuid.replace("-", "").toLowerCase(java.util.Locale.ROOT);
        Identifier id = HEADS.get(key);
        if (id != null) return id == HEAD_FAILED ? null : id;
        if (HEAD_PENDING.add(key)) {
            Thread th = new Thread(() -> loadHead(key), "lethal-head");
            th.setDaemon(true);
            th.start();
        }
        return null;
    }

    private static void loadHead(String key) {
        try {
            HttpResponse<String> prof = HTTP.send(HttpRequest.newBuilder(
                    URI.create("https://sessionserver.mojang.com/session/minecraft/profile/" + key))
                    .timeout(Duration.ofSeconds(15L)).GET().build(), HttpResponse.BodyHandlers.ofString());
            if (prof.statusCode() != 200) { HEADS.put(key, HEAD_FAILED); return; }
            JsonObject o = JsonParser.parseString(prof.body()).getAsJsonObject();
            JsonArray props = o.getAsJsonArray("properties");
            String b64 = null;
            if (props != null) {
                for (int i = 0; i < props.size(); ++i) {
                    JsonObject p = props.get(i).getAsJsonObject();
                    if ("textures".equals(str(p, "name"))) { b64 = str(p, "value"); break; }
                }
            }
            if (b64 == null) { HEADS.put(key, HEAD_FAILED); return; }
            JsonObject tex = JsonParser.parseString(new String(Base64.getDecoder().decode(b64), StandardCharsets.UTF_8)).getAsJsonObject();
            String url = tex.getAsJsonObject("textures").getAsJsonObject("SKIN").get("url").getAsString();
            byte[] png = HTTP.send(HttpRequest.newBuilder(URI.create(url))
                    .timeout(Duration.ofSeconds(20L)).GET().build(), HttpResponse.BodyHandlers.ofByteArray()).body();
            Minecraft mc = Minecraft.getInstance();
            mc.execute(() -> {
                try {
                    NativeImage img = NativeImage.read(png);
                    Identifier id = Identifier.fromNamespaceAndPath("lethalauction", "acchead/" + key);
                    mc.getTextureManager().register(id, new DynamicTexture(() -> "Lethal account head " + key, img));
                    HEADS.put(key, id);
                } catch (Throwable t) {
                    HEADS.put(key, HEAD_FAILED);
                }
            });
        } catch (Throwable t) {
            HEADS.put(key, HEAD_FAILED);
        } finally {
            HEAD_PENDING.remove(key);
        }
    }

    // --------------------------------------------------------------- internals
    private static void addAccount(Acc a) {
        ensureLoaded();
        ACCOUNTS.removeIf(x -> x.uuid != null && x.uuid.equalsIgnoreCase(a.uuid));
        ACCOUNTS.add(a);
        save();
    }

    private static void fail(String msg) {
        addState = FAIL;
        addMsg = msg;
        userCode = "";
    }

    private static synchronized void ensureLoaded() {
        if (loaded) return;
        loaded = true;
        try {
            if (Files.exists(FILE)) {
                String body = Files.readString(FILE);
                JsonObject root = JsonParser.parseString(body).getAsJsonObject();
                if (root.has("active")) activeUuid = root.get("active").getAsString();
                JsonArray arr = root.getAsJsonArray("accounts");
                if (arr != null) {
                    for (int i = 0; i < arr.size(); ++i) {
                        Acc a = GSON.fromJson(arr.get(i), Acc.class);
                        if (a != null && a.uuid != null) ACCOUNTS.add(a);
                    }
                }
            }
        } catch (Throwable ignored) {}
    }

    private static synchronized void save() {
        try {
            JsonObject root = new JsonObject();
            root.addProperty("active", activeUuid);
            JsonArray arr = new JsonArray();
            for (Acc a : ACCOUNTS) arr.add(GSON.toJsonTree(a));
            root.add("accounts", arr);
            Files.writeString(FILE, GSON.toJson(root));
        } catch (Throwable ignored) {}
    }

    // ---- http helpers ----
    private static JsonObject postForm(String url, String body) throws Exception {
        HttpResponse<String> r = raw(url, body);
        return JsonParser.parseString(r.body()).getAsJsonObject();
    }

    private static HttpResponse<String> raw(String url, String body) throws Exception {
        return HTTP.send(HttpRequest.newBuilder(URI.create(url))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(30L))
                .POST(HttpRequest.BodyPublishers.ofString(body)).build(), HttpResponse.BodyHandlers.ofString());
    }

    private static JsonObject postJson(String url, JsonObject body, String bearer) throws Exception {
        return JsonParser.parseString(rawJson(url, body, bearer).body()).getAsJsonObject();
    }

    private static HttpResponse<String> rawJson(String url, JsonObject body, String bearer) throws Exception {
        HttpRequest.Builder b = HttpRequest.newBuilder(URI.create(url))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(30L))
                .POST(HttpRequest.BodyPublishers.ofString(GSON.toJson(body)));
        if (bearer != null) b.header("Authorization", "Bearer " + bearer);
        return HTTP.send(b.build(), HttpResponse.BodyHandlers.ofString());
    }

    private static String str(JsonObject o, String key) {
        try { return o.has(key) && !o.get(key).isJsonNull() ? o.get(key).getAsString() : ""; }
        catch (Throwable t) { return ""; }
    }

    private static String enc(String s) {
        return URLEncoder.encode(s, StandardCharsets.UTF_8);
    }

    private static UUID parseUuid(String id) {
        if (id == null) return null;
        try {
            String s = id.replace("-", "");
            if (s.length() != 32) return UUID.fromString(id);
            return UUID.fromString(s.substring(0, 8) + "-" + s.substring(8, 12) + "-" + s.substring(12, 16)
                    + "-" + s.substring(16, 20) + "-" + s.substring(20));
        } catch (Throwable t) { return null; }
    }
}

# Lethal Client — Website

This is the website / backend code, all in one Cloudflare Worker.

- **`worker.js`** — the whole site: the landing/buy page, login + dashboard,
  the admin panel, key verification, cosmetics/capes, Stripe billing, and the
  per-Minecraft-version download + auto-update endpoints.

## Deploying

`worker.js` runs as a Cloudflare Worker. Deploy it with Wrangler, or paste its
contents into the Worker in the Cloudflare dashboard. It needs the `LICENSES`
KV namespace (stores jars + capes) and the `DB` D1 database bound to it.

The newest website code is always this file — download `worker.js` from here.

## Live Streams (optional)

The client's **Live Streams** tab reads `GET /api/streams`. To make it show real
streamers, set these as Worker **Secrets** (Settings → Variables and Secrets):

- `TWITCH_CLIENT_ID`, `TWITCH_SECRET` — from a Twitch application
  (https://dev.twitch.tv/console/apps). Twitch checks up to 100 streamers in one
  call, so it's essentially free.
- `YT_API_KEY` — a YouTube Data API v3 key (Google Cloud console). YouTube's free
  quota is 10k units/day; the worker polls YouTube at most every 3 min and caches
  per channel to stay well under it. Twitch-only setups don't need this key.

If the keys are missing the endpoint still works — every creator just shows as
offline. No keys are ever stored in the code; they live only in Worker secrets.

**Registering a creator** (admin API, same `Authorization: Bearer <ADMIN_PASSWORD>`):

- `POST /api/admin/stream-set` `{ "uuid": "<player uuid>", "platform": "twitch"|"youtube", "handle": "<channel>" }`
  — the player must already have the **Creator** rank (set it with the existing
  `setrole` action); otherwise this is rejected.
- `POST /api/admin/stream-remove` `{ "uuid": "<player uuid>" }`
- `GET  /api/admin/stream-list` — lists registered creators + their live state.

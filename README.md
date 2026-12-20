# KeyflawX (`com.eureka.keytools` 1.7.1, versionCode 46)

Open-source workspace recovered from the shipped APK.

- `app/` — **source of truth**: apktool-decoded smali, resources, manifest, assets, native libs. Resources and layouts are unchanged, so the rebuilt app looks identical.
- `reference-java/` — jadx Java decompile, **read-only reference** (not rebuildable; ~130 methods failed to decompile — use the smali in `app/`).
- `reports/` — class/method/field indexes.
- `.github/workflows/build.yml` — builds, aligns and signs the APK on every push.

## Build
GitHub Actions: push, then download the `KeyflawX-apk` artifact. For a stable signature add secrets
`KEYSTORE_B64` (base64 of your keystore), `KEYSTORE_PASSWORD`, `KEY_ALIAS`. Without them a throwaway key is used
(installs as a different signature than the original, so uninstall the old app first).

Local: `java -jar apktool.jar b -o unsigned.apk app` then zipalign + apksigner.

## Before making this public
- `app/res/values/strings.xml` contains a Google/Firebase API key. Restrict it in Google Cloud (package + SHA-1) or rotate it.
- Never commit your keystore.
- Third-party components keep their own licenses (see `app/assets/depth/` notices for the depth models, MediaPipe, Firebase, etc.). Add a LICENSE for your own code.
- Names are obfuscated, so the code is hard to read; commit a rename map as you go.

## Network / account-gate transparency
So this is upfront for anyone reviewing the source: the app's login uses Firebase Identity
Toolkit (`com.alluka.keyflawx.auth.AuthConfig`, `FirebaseAuthRestClient`), and there is a remote
account-gating layer (`AccountPolicyManager`, `TelegramGateOverlay`) that talks to a Cloudflare
Worker at `https://keyflawx-bot.kagedrop.workers.dev` and can lock/unlock accounts (e.g. a
"join our Telegram" gate). This is a licensing/anti-abuse mechanism, not hidden telemetry — it's
called out here so it's documented rather than discovered. `MANAGE_EXTERNAL_STORAGE` is used for
the app's own media import/export; Google ad/analytics SDKs (AdMob, Firebase Analytics, AdServices)
are bundled as normal for a free app with ads.

## Changelog
- **Removed the remote account-gate.** The original build (`com.alluka.keyflawx.auth`) polled a
  hardcoded Cloudflare Worker for an "account policy" that could remotely mark the app
  banned/suspended, and locked paid/AI features behind linking a Telegram account via a
  full-screen overlay. It was traced, confirmed live in the compiled app (5 call sites across
  the editor code), and stripped: `AccountPolicyManager`/`ProfileSheetAction` are now
  always-permissive stubs with no network calls; `AuthConfig`, `FirebaseAuthRestClient`,
  `SecureAuthStore`, `AccountPolicy`, and `TelegramGateOverlay` (incl. all their inner classes)
  were deleted outright since nothing else referenced them. Also removed: an unused duplicate
  `com.alluka.keyflawx.MainActivity`/`KeyflowMainBase`/`NativeGuardBridge` that were dead code,
  never wired into the real app entry point. Verified by rebuilding, re-decoding, and diffing
  against the original decode — no dangling references, byte-identical elsewhere.
- Rebuilt, zipaligned and signed with `uber-apk-signer` (pure-Java, bundles its own zipalign) —
  verified v2/v3 signature. Still contains an unrelated Pairip/native license check (untouched,
  see "Before making this public").

## Class renaming (2026-12-19)
1,488 obfuscated classes were renamed for readability — see `docs/RENAMING.md` for what each
confidence tier actually means (11 are specifically verified, ~1,477 are category-only guesses,
~9,960 remain untouched/unknown). Rebuilt, re-decoded, and diffed against the pre-rename app:
identical file counts, zero dangling references. `reports/rename_map.csv` has the full mapping.

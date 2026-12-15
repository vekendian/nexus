# Releasing Nexus

Releases are manual. There is no CI workflow: nothing is built, tagged or
published on a push, and nothing is published unless someone runs
`release.sh publish` themselves. The pipeline is four resumable stages that
all live in one script.

```bash
bash release.sh fetch     # official GG download -> verify -> decode -> preflight
bash release.sh build     # apply -> postflight -> engine check -> tests -> APK
bash release.sh verify    # artifact gates only (cheap; rerun any time)
bash release.sh publish   # explicit DRAFT upload; never called implicitly
```

`bash release.sh all` runs `fetch`, `build` and `verify`. It never publishes.

Everything lands in `build/release/` (gitignored), so a failed run leaves no
tracked file behind and publishes nothing.

## What each stage guarantees

### fetch

1. Reads the newest `profiles/gg-*.json` (override with `NEXUS_PROFILE`), and
   its `download` block: version id, URL, sha256 and size.
2. Downloads the official APK through the forum's three-step flow — download
   page, `confirm=1` terms link, one-shot `r=…&t=1` link, then the
   `d.gameguardian.net` redirect — with a browser UA and a cookie jar.
3. Verifies **sha256 and size** against the profile before touching it. The
   cached `build/release/gg-<version>.apk` is reused on later runs, because a
   guest gets only two downloads a day.
4. Decodes with the pinned `tools/apktool-2.8.1.jar` **without `-s`** — the
   patch edits smali, and `-s` skips it.
5. Asserts the tree's `version_number` matches the profile, then runs
   `nexus.py check` (preflight) and requires `PASS`.

If the forum markup or Cloudflare challenge changes, `fetch` stops and tells
you to download the APK in a browser. Then:

```bash
bash release.sh fetch --gg-apk ~/Download/GameGuardian-101.4.apk
```

The file must still match the pinned sha256. Use `--allow-unpinned-gg` only
when deliberately porting Nexus to a new GameGuardian release; it prints a
warning and skips the pin.

### build

1. Settles the engine outputs **before** patching: `build-engine.sh --check`
   first, and if the committed smali/dex differ from this toolchain's own
   output (d8 scheduling is not byte-stable across versions), regenerates
   from `resources/java` and builds from that. Either way the APK ships engine
   code generated from current sources, never unverified committed smali.
   `NEXUS_ENGINE=check|regen|skip` overrides this; CI uses `regen`.
2. `nexus.py apply --force` into `build/release/patched` (the decoded source
   is never modified), then postflight `check` on the patch.
3. `pytest -q tests` as a hard gate. `--skip-tests` exists for iteration; a
   release should not use it.
4. Refuses to build if tag `v<version>` already exists.
5. Builds with `NEXUS_AAPT`, `NEXUS_KEYSTORE`, `NEXUS_KEYALIAS` and
   `NEXUS_KEYPASS` passed explicitly, so the signing key does not depend on
   the shell's `HOME`.

Version comes from `nexus/manifest.py` (`NEW_VERSION_NAME` /
`NEW_VERSION_CODE`). Bump both there before building.

### verify

Cheap gates on the built artifact:

- **Signing certificate** must be the v1.0.0 key
  `A0:A1:AF:66:5F:D6:14:8F:DF:C6:6D:98:69:7F:C7:D5:16:E1:C2:28:5D:80:E1:ED:42:43:1F:F3:D7:B8:45:25`.
  This is the upgrade check: an APK signed by any other key cannot install
  over v1.0.0. If this fails, the build used the wrong keystore — rebuild, do
  not re-sign the old file.
- Badging must say `org.vekendian.nexus`, the expected version name and code.
- Both `lib/arm64-v8a/libnexusdis.so` and `lib/x86_64/libnexusdis.so` present.
- Writes `Nexus-v<version>.apk.sha256` next to the APK.
- `--install` runs `adb install -r` as an optional smoke test (off by default).

### publish

An explicit command, never reachable from the other stages:

1. Requires the APK, its `.sha256` file and `docs/release-notes/v<version>.md`.
2. Refuses if release `v<version>` already exists on the repo.
3. Uploads a **draft** with `gh release create … --draft`.

Inspect the draft, then publish it by hand:

```bash
gh release edit v1.1.0 --repo vekendian/nexus --draft=false
```

Delete the draft if anything is wrong; the tag is only created when the
release is published.

`gh` reads a `#` in an attachment path as a label separator, so uploading
straight from this checkout (`/mnt/sdcard/#Vekendian/…`) fails with
`read /mnt/sdcard/: is a directory`. The script copies the assets to a
`mktemp -d` directory first; do the same if you upload by hand.

## Running the compute on GitHub Actions

The same three compute stages can run on GitHub instead of this device. The
workflow is `.github/workflows/release-build.yml`, and it is **manual only**:
it has no `push`/tag trigger, requests read-only repository access, and has no
release step. It fetches the official APK, patches, runs the tests, builds,
runs the verify gates, and uploads `Nexus-v<version>.apk` plus its `.sha256`
as a workflow artifact.

```bash
gh workflow run release-build.yml --repo vekendian/nexus
```

One secret is required, the v1.0.0 signing key, base64-encoded (never printed):

```bash
base64 -w0 /root/.android/debug.keystore \
  | gh secret set NEXUS_KEYSTORE_B64 --repo vekendian/nexus
```

The GG APK is cached across runs by **GameGuardian version + pinned sha256**,
so a routine release downloads it once and every later run reuses the cache.
Changing the Nexus target (a new `profiles/gg-*.json` with a new version or
hash) changes the cache key and downloads the new official APK. A cached file
that fails verification is re-downloaded automatically. If the runner is
challenged by the forum, the run fails at `fetch` with a clear error and
nothing is uploaded; download the APK where a browser works and use the local
pipeline with `--gg-apk` instead.

Publishing after a CI build stays a human step:

```bash
TMPDIR=/tmp/opencode gh run download -R vekendian/nexus \
  -n Nexus-v1.1.0 -D build/release
bash release.sh publish
```

`publish` re-checks the artifact, the checksum and the release notes, then
creates the draft. Nothing publishes itself.

## Signing key

Releases must be signed with `/root/.android/debug.keystore` (alias
`androiddebugkey`, password `android`) until a deliberate key migration with
an uninstall note. Termux's own `~/.android/debug.keystore` is a **different**
key, and so is the stale `nexus-1.1.0.apk` at the repo root — neither may be
published. `release.sh verify` enforces this.

## Porting to a new GameGuardian release

`release.sh fetch --allow-unpinned-gg --gg-apk <new.apk>` gets a tree decoded
for inspection. Then copy `profiles/gg-101.4.json` to
`gg-<version>.json`, fix what changed, and pin the new `download` block
(version id, sha256, size) before the first real release on it.

## Recovery

- Download denied (quota): use a browser and `--gg-apk`; the cached APK keeps
  working after that.
- Bad artifact: delete `build/release/Nexus-v*.apk*` and rerun `build` and
  `verify`; nothing was published.
- Wrong draft: `gh release delete v<version> --repo vekendian/nexus --yes`
  (unpublished drafts can be deleted safely), fix, republish.
- Never move a published tag: ship a new version instead.

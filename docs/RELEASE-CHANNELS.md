# Release channels

Nexus v2 ships through four channels. They share one application id
(`org.vekendian.nexus`) and differ only in version metadata and where the
build is published.

| Channel | Tag pattern | Version name | versionCode | Audience | Published as |
|---|---|---|---|---|---|
| **nightly** | rolling tag `nightly` | `X.Y.Z-nightly.YYYYMMDD.HHMM` | `base + 3xx` | maintainers, testers | rolling GitHub pre-release + workflow artifact (14 days) |
| **alpha** | `vX.Y.Z-alpha.N` | `X.Y.Z-alpha.N` | `base + 2xx` | early testers | GitHub pre-release |
| **beta** | `vX.Y.Z-beta.N` | `X.Y.Z-beta.N` | `base + 1xx` | wider testers / RCs | GitHub pre-release |
| **stable** | `vX.Y.Z` | `X.Y.Z` | `base` | everyone | GitHub latest release |

## Versioning

- `versionName` is SemVer 2.0.0: `MAJOR.MINOR.PATCH[-alpha.N|-beta.N|-nightly.YYYYMMDD.HHMM]`.
- `versionCode` is derived from the version and channel so it only ever moves
  forward, and a channel's build never collides with another:

  ```
  base    = major * 10_000_000 + minor * 100_000 + patch * 1_000
  stable  = base
  beta    = base + 100 + N
  alpha   = base + 200 + N
  nightly = base + 300 + (day serial mod 100)
  ```

  Examples: `2.0.0` → `20000000`, `2.0.0-beta.1` → `20000101`,
  `2.0.0-alpha.3` → `20000203`.

- The build accepts `-PnexusVersionName=…` / `-PnexusVersionCode=…`
  (or `NEXUS_VERSION_NAME` / `NEXUS_VERSION_CODE`). Local builds default to
  `2.0.0-dev` / `20000300`.

## Branch & tag flow

```
feature branches → main (development) → tag v2.0.0-alpha.1 → … → v2.0.0-beta.1 → … → v2.0.0
```

- `main` is the development branch and carries stable releases: a release
  is simply a `vX.Y.Z` tag on `main`.
- Release tags are protected; stable tags must be signed/annotated.
- After a stable release, the `vX.Y.Z` tag is merged into `main`.

## Workflows

- **`.github/workflows/android.yml`** — debug build on every push / PR.
- **`.github/workflows/nightly.yml`** — daily build of `main`
  (`03:00 UTC` + manual dispatch). Uploads `Nexus-X.Y.Z-nightly.YYYYMMDD.HHMM.apk` as a
  workflow artifact (kept 14 days) **and** refreshes the rolling `nightly`
  GitHub pre-release (assets are replaced with `--clobber` each run). Unsigned
  debug build; never touches the alpha/beta/stable stream.
- **`.github/workflows/release.yml`** — triggered by a `v*` tag push or by
  manual dispatch (`version`, `channel`). Builds `:app:assembleRelease` with
  the release keystore, computes versionName/versionCode from the tag, writes
  `Nexus-<version>.apk` + `.sha256`, and creates the GitHub release
  (`--prerelease` for alpha/beta, latest for stable).

### Required secrets

| Secret | Purpose |
|---|---|
| `NEXUS_KEYSTORE_B64` | base64 of `keystore/release.jks` |
| `NEXUS_KEYSTORE_PASSWORD` | keystore password (passed as `GG_KEYSTORE_PASSWORD`) |
| `NEXUS_KEY_ALIAS` | key alias (passed as `GG_KEY_ALIAS`) |
| `NEXUS_KEY_PASSWORD` | key password (passed as `GG_KEY_PASSWORD`) |

The release workflow fails closed (before building) if the keystore secret is
missing.

## In-app channel

- Settings → About shows the channel and version (`version_number`).
- The Nexus update checker (replacing the disabled GameGuardian check) reads
  GitHub Releases, filters by the user's chosen channel
  (Nightly / Alpha / Beta / Stable) and offers the download link. It never
  auto-installs.
- The selected channel is stored in app preferences; switching channels only
  changes which releases are offered — the app id never changes.

## Promotion checklist

1. `android.yml` + `assembleRelease` green on the tag commit.
2. Smoke test on a real device:
   - boot, home tabs, accent + theme pickers, power card;
   - a Lua script via `nexus.*` and via the `gg.*` mirror;
   - `nexus.modules.install` / `import` (Lua + JAR) and uninstall;
   - `nexus.watch.*`, x86_64 disassembly, Nexus Link agent;
   - script end cleans its dialogs/views and heap (no module dex accumulation).
3. `docs/release-notes/vX.Y.Z.md` written; README version references updated.
4. Tag the promotion (`git tag -a vX.Y.Z-beta.1 -m "..." && git push --tags`),
   let `release.yml` publish; review the release body.
5. Stable only: merge the `vX.Y.Z` tag into `main` and mark the release latest.

## Release notes

One Markdown file per version under `docs/release-notes/` named after the tag
without the leading `v` (`v2.0.0-alpha.1.md`, `v2.0.0.md`). The workflow adds
the file's contents to the top of the auto-generated release notes when it
exists.

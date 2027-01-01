# Nexus v2

Nexus, rebuilt as a Java/Gradle project on top of the remapped GameGuardian
101.4 source. No APK patching, no smali — the Nexus changes are made directly
in readable Java and Android resources and built into the APK from source.

## Credits

- **GameGuardian 101.4 remapped Java source** — by
  [cutewi](https://github.com/cutewi), from
  [`cutewi/gameguardian-source`](https://github.com/cutewi/gameguardian-source).
  This branch is a snapshot of that work as its base (see
  [`docs/PROVENANCE.md`](docs/PROVENANCE.md) and
  [`LICENSE-GameGuardian`](LICENSE-GameGuardian)).
- **Nexus** — Vekendian Organization. The original v1 APK patcher is retired
  and archived under [`legacy/`](legacy/README.md).
- GameGuardian is a commercial product of GameGuardian Ltd. This project is
  not affiliated with or endorsed by GameGuardian Ltd.

## Requirements

- JDK 17+
- Android SDK with `platforms/android-34` and `build-tools/34.0.0`

## Build

```bash
export ANDROID_HOME=/path/to/android-sdk
./gradlew :app:assembleDebug      # app/build/outputs/apk/debug/app-debug.apk
```

For a signed release, supply your own signing keystore at
`keystore/release.jks` and set `GG_KEYSTORE_PASSWORD`, `GG_KEY_ALIAS`, and
`GG_KEY_PASSWORD` before running `./gradlew :app:assembleRelease`.

CI (`.github/workflows/android.yml`) builds the debug APK on every push and
pull request.

## Layout

```
app/src/main/java/com/gameguardian/   application code (remapped GG 101.4)
  ui/  widget/  config/  script/  service/  util/  core/  io/  data/  system/
  lua/                                 Lua runtime and compiler
app/src/main/java/com/application/entry/   manifest components
app/src/main/res/                      resources
docs/remap/                            name tables used by the build
docs/                                  reconstruction notes (provenance, behaviour)
tools/                                 build and test helpers
legacy/                                retired Nexus v1 patcher (archived, not used)
```

## Legacy

The original Nexus patcher (`nexus.py`, `resources/`, `profiles/`,
`release.sh`, its tests and docs) lives unchanged under `legacy/` for
reference. It is no longer built or used.

## License

- Nexus code: MIT — see [`LICENSE`](LICENSE).
- GameGuardian 101.4 reconstruction: see
  [`LICENSE-GameGuardian`](LICENSE-GameGuardian).

<div align="center">

<img src="docs/nexus-logo.png" alt="Nexus icon" width="128" height="128" />

# Nexus v2

**The modern GameGuardian mod — rebuilt from source, remapped to readable Java, extended with a first-class Lua module runtime.**

[![Android](https://img.shields.io/badge/Android-5.0%2B-3DDC84?logo=android&logoColor=white)](#requirements)
[![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)](#requirements)
[![Lua](https://img.shields.io/badge/Lua-5.3-2C2D72?logo=lua&logoColor=white)](#scripting)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)

</div>

---

## What is Nexus?

Nexus takes GameGuardian 101.4 and turns it into something that feels like a
modern app: a dark, accent-tinted interface with a three-tab home page, a power
card, an ENVIRONMENT readout, a themed settings sheet, restyled dialogs and
keyboard, a floating interface for the game screen — and on top of that a real
scripting platform that goes far beyond `gg.*`: installable modules, native
watchpoints, an encrypted Nexus Link to drive scripts from a PC, and an
x86_64 disassembler.

Nexus v2 is built **directly from readable Java source**, not patched smali:
GameGuardian's obfuscated bytecode was remapped to a clean Java tree
([credit below](#credits)), and every Nexus feature is implemented there in
normal Java and Android resources.

> **A note on compatibility:** the classic GameGuardian Lua API still works.
> Every script that used `gg.*` keeps running unchanged — `gg` is bound to the
> same table as `nexus`, so `nexus.searchNumber(...)` and
> `gg.searchNumber(...)` are the same function. See [Scripting](#scripting).

---

## Highlights

### Modern interface

- **Home page** — a three-tab layout (Home / Extensions / Settings) with an
  animated pill nav bar, glassy cards, an accent-aware power card (ring, glow
  and title react to state), and a live ENVIRONMENT readout (device, Android
  version, ABI, root/access state).
- **Theming** — orange or Material-You accent, light/dark/follow-system mode,
  dialogs, buttons, inputs, spinners, selection handles and the keyboard all
  follow it. The theme is applied at the base context so every window inherits
  it, and the cached configuration is kept in sync on every resume.
- **Theming everywhere** — stock toasts are routed through the Nexus toast,
  every search/editor dialog, settings row, history row and result adapter is
  recoloured, and the row highlight/selection colours follow the chosen accent.
- **Nexus settings** — the float settings screen gets Nexus section bands,
  accent-tinted rows, label/value columns, custom icons and a permissions row.

### Extensions (modules) engine

- **`nexus.modules.install(path | {content=...})`** — installs `.lua` scripts
  and `.jar`/`.dex` modules into app storage. Lua modules run with
  `loadstring`; Java modules run on their own `DexClassLoader` and expose
  `@Export`-annotated methods directly as Lua functions.
- **`nexus.modules.import(name)`** — returns a live module table: exported
  methods as callable fields, module classes resolved lazily
  (`mod.Probe(...)`), arguments marshalled as plain Lua values and results
  retyped (`v`→true, `s`→string, `n`→number, `b`→boolean).
- **`nexus.modules.list()` / `uninstall()`** — state, version, autostart, type
  and description for every module; running modules are stopped cleanly and
  their loaders released.
- **Permissions** — every privileged `nexus.*` call asks once with a
  Remember/Allow-once/Deny sheet and can be managed later from
  Settings → Permissions. Capabilities are named after the action
  (`modules.install`, `modules.import`, `watch.use`, ...).
- **Extras** — module cards on the Extensions tab with live state, an add
  button that opens the SAF picker, autostart on interface power-on, and
  clean teardown of script dialogs/views/loaders when a script or module ends.

### Scripting — the `nexus` Lua API

The full GameGuardian API lives on the `nexus` table, and `gg` mirrors it:

```lua
-- classic scripts keep working
gg.searchNumber('12345', gg.TYPE_DWORD)

-- and the same call is available as nexus.*
nexus.searchNumber('12345', nexus.TYPE_DWORD)
```

On top of that:

| API | What it does |
|---|---|
| `nexus.version` | running Nexus release |
| `nexus.modules.install / uninstall / list / import` | module engine (Lua, JAR, DEX) |
| `nexus.watch.set / list / events / clear` | hardware watchpoints with backtraces, hit counts and JSON events |
| `nexus.disasm` | ARM, Thumb, ARM64 and **x86_64** disassembly (`nexus.ASM_X86_64 = 7`, hex string opcodes for instructions > 4 bytes) |
| `nexus.import(...)` | LuaJava `import()` — bring Java classes into a script |
| `luajava.*` | full LuaJava bridge: `bindClass`, `newInstance`, `new`, proxy interfaces |
| `require` | package/require support, plus `nexus.modules.import` for module tables |

The in-app help includes the complete `nexus.*` reference; the same text is
available as `nexus_str_lua_help`.

### Nexus Link & Agent

- A local HTTP bridge (loopback, optional Wi-Fi HTTPS) that lets a PC run
  scripts and modules on the device through the `agent` principal, with a
  token gate, private-network-only connections and lockout on failed attempts.
- The **Agent** tab in the float shows connection details, live activity and
  the server toggle; the **Debug** tab hosts the watchpoint/pwatch controls.

### Under the hood

- Readable remapped Java source instead of smali: one Gradle project, one
  APK, every edit in normal Java.
- Pure-source build: no dex overlay, no post-processing.
- Native `libnexusdis.so` (arm64-v8a + x86_64) for x86_64 disassembly.
- Damage control: a script that ends takes its dialogs, overlays and module
  class loaders with it; leaked module dexes are a thing of the past.

---

## Requirements

- **JDK 17+**
- **Android SDK** with `platforms/android-34` and `build-tools/34.0.0`
- `ANDROID_HOME` pointing at the SDK

## Build

```bash
export ANDROID_HOME=/path/to/android-sdk
./gradlew :app:assembleDebug      # app/build/outputs/apk/debug/app-debug.apk
```

Release builds need your own keystore at `keystore/release.jks` and the
`GG_KEYSTORE_PASSWORD`, `GG_KEY_ALIAS`, `GG_KEY_PASSWORD` environment
variables:

```bash
./gradlew :app:assembleRelease
```

CI (`.github/workflows/android.yml`) builds the debug APK on every push and
pull request.

## Layout

```
app/
├── src/main/java/org/vekendian/nexus/
│   ├── ...                  remapped GameGuardian core (service, ui, script, lua, ...)
│   ├── ...                  GameGuardian entry point (entry/)
│   ├── host/                NexusMain — home page, tabs, power card, ENVIRONMENT
│   ├── modules/             module engine bridge, permissions, Nexus Link, cleanup
│   ├── link/                Nexus Link (HTTP(S) server, Lua runner, agent)
│   ├── debug/               Debug tab host + pwatch
│   ├── disasm/              x86_64 disassembler (native + Java)
│   ├── saf/                 SAF mode for scripts, modules and folders
│   ├── fleet/               fleet provider (sibling instances discovery)
│   └── lua/                 the nexus.* Lua namespace (NexusLua)
├── src/main/res/            layouts, drawables, Nexus styles/strings, ids
└── src/main/jniLibs/        libnexusdis.so (arm64-v8a, x86_64)

docs/                        reconstruction notes + remap tables (docs/remap)
tools/                       build, verification and repair helpers
```

## Releases

Nexus ships through four channels — **nightly**, **alpha**, **beta** and
**stable**. Versioning, tag patterns, workflows and the promotion checklist
are documented in [`docs/RELEASE-CHANNELS.md`](docs/RELEASE-CHANNELS.md).

## Credits

- **GameGuardian 101.4** — original application, Lua API, native daemon and
  resources; all rights belong to its authors (gameguardian.net).
- **GameGuardian 101.4 remapped Java source** — by [cutewi](https://github.com/cutewi),
  from [`cutewi/gameguardian-source`](https://github.com/cutewi/gameguardian-source).
  Nexus v2 is built on that reconstruction; without it this project would not
  exist.
- **pwatch** — hardware watchpoint sidecar by
  [ri-char](https://github.com/ri-char), from
  [`ri-char/pwatch`](https://github.com/ri-char/pwatch).
- **LuaJ / LuaJava** — Lua interpreter and Java bridge, originally from the
  Kepler Project / luaj.org.
- **Nexus** — Vekendian Organization. The original v1 APK patcher is archived on
  the [`legacy`](../../tree/legacy) branch.
- GameGuardian is a commercial product of GameGuardian Ltd. Nexus is an
  independent modification and is not affiliated with or endorsed by
  GameGuardian Ltd.

## License

- Nexus code: MIT — see [`LICENSE`](LICENSE).
- GameGuardian 101.4 reconstruction: see
  [`LICENSE-GameGuardian`](LICENSE-GameGuardian).

---

<div align="center">
<sub>Built with the Nexus v2 source tree. Game on.</sub>
</div>

# Nexus patcher

<div align="center">
<table><tr><td align="left">
<pre>
  
                      .cc:;;,.                   ..
                     :xcdxxxxd.              .,lxc
                    :xxxcoxxxxx.           .oxxxl
                   cxxxx, lxxxxx.         .xxxxl
                  cxxxx'   lxxxxx'       .xxxxl
                 cxxxx'     lxxxxx,     .dxxxl
                :xxxx,       :xxxxx;   .dxxxc
               cxxxx,         ;xxxxx: .dxxxl
              cxxxx,           ,xxxxx;xxxxl
             cxxxx,             ;xxxldxxxl
            lxxxx'               ,x:dxxxl
           cxxxx;                 ,xxxxl
          cxxxo,                  'xxxl
         cd:'                      .xc
         .                          .
</pre>
</td></tr></table>
</div>

Mods GameGuardian into **Nexus** on an apktool-decoded GG 101.4 tree: navbar and
card panels, a power card, an ENVIRONMENT readout, localised settings rows, a
modern dialog theme, a restyled keyboard, a Nexus-branded floating interface
(the icon, its speed controls and the time-jump panel, all of which sit over a
game screen), and a rebrand to `org.vekendian.nexus` v1.1.0 (the source
package is read from the tree — GameGuardian randomizes it per build).

Bring your own GameGuardian 101.4 APK — that is the only release Nexus
currently targets, because every edit anchors on exact blocks from it. The
patcher makes no network calls and never modifies the tree you point it at.

## Install

Grab `Nexus-v1.1.0.apk` from the
[latest release](https://github.com/vekendian/nexus/releases/latest). Allow
"Install unknown apps" for the browser or file manager you use, then install
over an older Nexus. If the official GameGuardian is still installed, uninstall
it first — keep only one of the two. The `.sha256` file beside the APK is its
checksum.

GameGuardian needs a rooted device or a working virtual space for most of its
functions, and Nexus inherits that — it is a patched GameGuardian, not a
separate memory engine.

---

## Quick start

```bash
# 1. decode. apktool 2.8.1 is pinned and ships in tools/; pass the aapt2 you
#    want used, because `aapt2` on PATH is not always runnable.
#    Do NOT pass -s: the patch edits smali, which -s skips entirely.
java -jar tools/apktool-2.8.1.jar d -f gg-101.4.apk -o gg_src

# 2. sanity-check the tree without modifying anything
python3 nexus.py check --src gg_src

# 3. patch -> writes a patched COPY to gg_src_nexus_output (gg_src is untouched)
python3 nexus.py apply --src gg_src

# 4. build a signed APK
NEXUS_APKTOOL=tools/apktool-2.8.1.jar \
NEXUS_AAPT=/usr/lib/android-sdk/build-tools/debian/aapt2 \
bash build.sh --src gg_src_nexus_output --out nexus-1.1.0.apk

# 5. install
adb install -r nexus-1.1.0.apk
```

To start over, delete `gg_src_nexus_output` (or re-run `apply` with `--force`).
There is no revert: your original tree is never modified.
Use `--out <dir>` to write somewhere else.

---

## Commands

| Command | What it does | Exit codes |
|---|---|---|
| `check --src T` | Read-only. Runs **preflight** on an unpatched tree, **postflight** on a patched one. | 0 pass · 1 fail · 2 bad input |
| `apply --src T [--out D] [--force]` | Preflight, then clone `T` to `T_nexus_output` (or `D`) and patch the clone. `T` is never modified. | 0 ok · 1 abort · 2 bad input |
| `ids --src T` | Prints the ID lock file, resolves every GameGuardian binding against the tree, and reports drift. | 0 ok · 1 collision or missing binding |

## Agent access (MCP)

`nexus_mcp.py` is an MCP server that drives **Nexus Link**, the loopback
listener the patch adds, so an agent can read and write game memory. Its main
tool is `nexus_run`: one Lua chunk with the full `gg.*` environment, its return
value back. Memory operations are ordinary Lua in those chunks
(`gg.getValues`, `gg.setValues`, `gg.searchNumber`, ...); there are
deliberately no per-call memory tools, because one chunk can search, read and
write in a single run.

### Where the agent runs

By default Nexus Link binds `127.0.0.1` **inside the phone**, and
`nexus_mcp.py` refuses any other host on purpose. There is also an opt-in
**Wireless (Wi-Fi)** mode in the Agent tab: it serves the same link over
encrypted HTTPS on the phone's Wi-Fi address only, with a per-install
certificate the client pins by fingerprint, the bearer token inside that
TLS, private-network peers only, and a lockout after repeated failed
token attempts. Plain `http://` to a network address is refused by both
ends, always.

| the agent runs | what to do |
|---|---|
| on the phone — OpenCode, Claude Code, anything in Termux | nothing, use `http://127.0.0.1:<port>` as is |
| on a computer with USB debugging | `adb forward tcp:<port> tcp:<port>`, then `http://127.0.0.1:<port>` |
| anywhere else that can SSH | `ssh -L <port>:127.0.0.1:<port> -p 8022 <user>@<phone>` with Termux's sshd |
| on a computer on the same Wi-Fi | enable **Wireless (Wi-Fi)** in the Agent tab, then use `https://<phone-wi-fi-ip>:<port>` with `--tls-fingerprint <fingerprint>` from the same panel |

The port is random per install: read it in the **Agent** tab, and redo the
forward if you press **New port**.

### Install it in any agent

1. **Turn on the link.** In Nexus, open the **Agent** tab and switch the
   server on. The panel shows the address, the port and the token; the port is
   random per install, so read it rather than guessing. If the agent is not on
   the phone itself, forward the port first — see *Where the agent runs* above.
2. **Run the installer.** It copies the server, writes a `nexus-mcp` shim and
   merges the client config, without asking anything, so an agent can run it
   unattended:

   ```bash
   bash install-mcp.sh --url http://127.0.0.1:43128 --token <token> --check
   ```

   `--client claude|claude-code|cursor|vscode|opencode|codex|cline` picks the
   config file; the default, `json`, is for clients you wire by hand.
   `--check` probes the link, and `--uninstall` reverses the install.
3. **Or wire it by hand.** `--print-config` prints the entry it would merge
   (connection in `args`). A hand-written client can put the same two values in
   `env` instead — `nexus_mcp.py` reads either:

   ```json
   {
     "mcpServers": {
       "nexus": {
         "command": "python3",
         "args": ["/path/to/nexus_mcp.py"],
         "env": {
           "NEXUS_LINK_URL": "http://127.0.0.1:43128",
           "NEXUS_LINK_TOKEN": "<token>"
         }
       }
     }
   }
   ```

4. **Hand the agent the rules.** `--print-usage-prompt` prints the operating
   rules to paste after the install (one run at a time, user scripts get
   priority, a busy link means ask), and `--print-prompt` prints the install
   line itself. For an agent with no filesystem, add `--no-files` to drop
   `nexus_run_file`.

Stdlib only, and the config the installer prints carries no token (the
fingerprint, when wireless mode is used, is not a secret). The tool table, the exact file each `--client` writes, agent-side
failure messages and troubleshooting are in
[docs/NEXUS-MCP.md](docs/NEXUS-MCP.md).

---

## Why it fails loudly

Every edit targets an **exact literal block** copied from a known GG release. If
a weekly GG update changes one of those blocks, `check` fails with the name of
the anchor that drifted instead of producing an APK that is subtly wrong. That
is the intended behaviour — a loud failure costs a minute, a silent one costs a
debugging session.

`apply` runs preflight *before* writing anything, so a failed preflight leaves
the tree untouched.

---

## Resource IDs

`nexus_ids.json` is the lock file. It holds two very different kinds of ID:

**Nexus IDs** — the ids Nexus itself declares (view ids, drawables and strings).
These are **pinned**, so generated smali is byte-stable across rebuilds. If a
future GG release grows into this id range, preflight reports a collision and
they must be bumped.

**GameGuardian bindings** — views GG owns that Nexus attaches to (`id:check`,
`id:fix_it`, `id:language`, …). These are **resolved by name** from the tree's
`public.xml` at apply time, so a GG release that renumbers ids keeps working
with no code change.

`gg_observed` in the lock file records the hex each binding had in the GG
release the patcher was developed against. It is a **record, not a source of
truth**. If GG renumbers, `ids` reports the drift and the patch still succeeds.
If GG *removes* a view Nexus binds to, that is a hard error — silently binding
to something else would be much worse.

```bash
python3 nexus.py ids --src gg_src
```

```
Nexus id ids (38):
  0x7f050160  nexus_tab_home
  ...
GameGuardian bindings (resolved by name from public.xml):
  0x7f050025  check
  0x7f0500a5  help

Drift vs the recorded lock (expected on a new GG release; not fatal):
  - check: 0x7f050025 -> 0x7f050099
```

---

## Layout

```
nexus.py              thin entry point -> nexus.cli:main()
nexus/
  cli.py              argparse, dispatch, exit codes
  ids.py              ID resolver (nexus_ids.json lock file)
  anchors.py          PatchError, replace_once — the exact-anchor engine
  smali.py            all Nexus smali templates + render()
  layout.py            main.xml blocks: navbar, panels, ENVIRONMENT cards;
                       the floating interface (hot_point_view, time_jump_panel)
  manifest.py         rebrand: package, label, version
  checks.py           preflight / postflight / ID audit
  tree.py             resolve_tree, output clone, read/write
profiles/             one JSON per GG release; gg-101.4.json is the current one
nexus_ids.json        pinned IDs + observed GG bindings
docs/NEXUS-API-DOCS.md  the nexus.* Lua API reference
docs/UI-AUDIT-AND-PLANS.md  UI audit findings + pwatch / better-Link plans
nexus_mcp.py          MCP server for Nexus Link (stdio; see docs/NEXUS-MCP.md)
resources/res/        static drawables, values, icons
tests/                pytest suite + fixtures
  make_fixture.py     regenerates the mini r.smali fixture from live anchors
  test_mcp.py         the MCP server against a fake loopback link
build.sh              apktool b -> zipalign -> apksigner -> verify
release.sh            manual fetch/build/verify/publish pipeline (docs/RELEASING.md)
```

Importing `nexus.*` is side-effect free, so the tests need no tree on disk.

---

## Tests

```bash
python3 -m pytest tests/ -q
```

If `pytest` is missing from your `python3`, note that Termux keeps its own
interpreter separate from `/usr/bin/python3`:

```bash
/data/data/com.termux/files/usr/bin/python3 -m pytest tests/ -q
```

`tests/fixtures/mini_r.smali` is generated from the live anchor constants by
`tests/make_fixture.py` — regenerate it after changing any anchor.

---

## Environment

Two jars ship in `tools/`, so decoding, patching and the engine build need no
downloads: `apktool-2.8.1.jar` (the pinned decoder/builder) and
`android-34.jar` (the API 34 framework used by `build-engine.sh` and the API
resolution tests). `aapt2` is a platform binary and is not bundled -- point
`NEXUS_AAPT` at one, or have it on `PATH`.

| Variable | Default | Purpose |
|---|---|---|
| `NEXUS_APKTOOL` | `tools/apktool-2.8.1.jar` | apktool jar, or a full path to one |
| `NEXUS_ANDROID_JAR` | `tools/android-34.jar` | android.jar for javac and API resolution |
| `NEXUS_AAPT` | `aapt2` on `PATH` | aapt2 binary |
| `NEXUS_KEYSTORE` | `~/.android/debug.keystore` | signing key |
| `NEXUS_KEYALIAS` | `androiddebugkey` | signing alias |
| `NEXUS_KEYPASS` | `android` | signing password |

**Release signing:** the defaults are a *debug* key, fine for personal installs.
For a real release, set `NEXUS_KEYSTORE` / `NEXUS_KEYALIAS` / `NEXUS_KEYPASS`
to your own key. An APK signed with a different key than the installed one will
be rejected by `pm install -r`.

Nexus's own releases use one fixed key for upgrade continuity, download GG,
build, verify and publish by hand in four resumable stages — see
[`docs/RELEASING.md`](docs/RELEASING.md). Nothing publishes automatically.

---

## Gotchas

- **Run `build.sh` with `bash`.** Android shared storage cannot set the exec
  bit, so `./build.sh` fails with a permission error.
- **`apply` won't overwrite an existing output folder** unless you pass
  `--force`, and `--force` only deletes folders that look like an apktool tree.
- **`MainService$m.smali` must keep the old download URL.** It uses that literal
  as `charAt(11) - 0x6a` to derive an array index, not as a URL. Rewriting it
  silently retargets a service-list button. `check` asserts this stays untouched.

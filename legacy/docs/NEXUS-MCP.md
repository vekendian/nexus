# Nexus MCP

`nexus_mcp.py` lets an agent drive Nexus without knowing Lua. It is a Model
Context Protocol server: JSON-RPC 2.0 over stdio, one process per client, no
dependencies beyond `python3`. On the other side of it is **Nexus Link**, the
loopback listener inside the patched build, which runs one Lua chunk per request
with the full `gg.*` environment.

```
MCP client  <-- stdio JSON-RPC -->  nexus_mcp.py  <-- HTTP loopback, or pinned HTTPS on Wi-Fi -->  Nexus Link  ->  gg.*
```

So the agent gets memory access the same way a script does, but through tools
with names and schemas instead of a Lua prompt.

---

## Before you start

1. The installed APK must be built from a tree patched by this repo: Nexus Link
   ships in it, in the **Agent** tab. If `GET /v1/health` fails on a build that
   runs fine otherwise, that build predates the link.
2. In the app: **Agent tab > Turn on**. The panel shows the address
   (`127.0.0.1:<port>`), the port and the token. The port is random per install,
   so read it rather than guessing.
3. The MCP server must reach the phone. By default the listener binds
   `127.0.0.1` only, and `nexus_mcp.py` refuses a non-loopback `http://` URL
   instead of failing slowly. An agent running on the phone (Termux) needs
   nothing; from a computer, forward the port first:

   ```bash
   adb forward tcp:43128 tcp:43128                 # USB, until adb restarts
   ssh -L 43128:127.0.0.1:43128 -p 8022 u@phone    # Termux sshd
   ```

   Then use `http://127.0.0.1:43128` on the computer as usual. Redo the
   forward if the port is reset in the Agent tab.

   Or skip the tunnel: enable **Wireless (Wi-Fi)** in the Agent tab and
   point the client at the phone's Wi-Fi address over pinned HTTPS (see
   *Wireless mode* below).

---

## Wireless (Wi-Fi) mode

Wireless mode is a separate, off-by-default opt-in in the Agent tab. When
it is on, the listener binds one thing only: the phone's site-local Wi-Fi
IPv4 address (never a wildcard, never a tunnel or cellular address),
serving HTTPS with a per-install self-signed certificate kept in the app's
private storage. If no Wi-Fi address is available the listener stays off
and the panel says why; it never falls back to loopback or plain HTTP
while claiming to be wireless.

```bash
bash install-mcp.sh --url https://192.168.1.9:43128 --token <token> \
    --tls-fingerprint <fingerprint> --check
# or by hand / in env:
NEXUS_LINK_URL=https://192.168.1.9:43128 NEXUS_LINK_TOKEN=<token> \
NEXUS_LINK_TLS_FINGERPRINT=<fingerprint> python3 nexus_mcp.py
```

The protections, on both ends:

- **Pinned TLS, no fallback.** The client compares the certificate's
  SHA-256 fingerprint with `--tls-fingerprint` /
  `NEXUS_LINK_TLS_FINGERPRINT` before sending anything, and refuses an
  `https://` URL without one. There is no unverified-TLS mode.
- **No plain HTTP off loopback.** `http://` to a non-loopback address is
  refused by the client, and the phone never serves HTTP on a network
  address at all.
- **Token inside TLS, rate-limited.** The bearer token travels only inside
  the encrypted connection, is still compared in constant time, and five
  failed attempts from one address lock that address out for a minute
  (`429`). `/v1/health` stays open but now also sits behind TLS.
- **Private peers only.** A connection whose source address is public is
  dropped; a public IP literal in the client URL is refused. Browser
  requests (`Origin`) and credential-style Host values are rejected as in
  local mode.
- **The fingerprint rotates with the network.** Joining a different Wi-Fi
  address regenerates the certificate, so an old pin fails closed with a
  "certificate changed" message; copy the new fingerprint from the Agent
  tab. Rotating the token invalidates every configured client as before.

Treat the Wi-Fi network as hostile anyway: anyone on it can reach the
login, so only enable wireless mode on networks you trust, only connect
clients you trust, and leave it off when you are done.

---

## Quick start

```bash
# probe first: this needs no token and proves the link is up
python3 nexus_mcp.py --url http://127.0.0.1:43128 --check

# then run a chunk
python3 nexus_mcp.py --url http://127.0.0.1:43128 --token "$TOKEN" \
    --print-config
```

`--check` prints one line and exits `0`, or prints the reason and exits `1`:

```
Nexus Link is up at http://127.0.0.1:43128 (version 1).
Docs: /v1/help and /v1/rules.
```

`--print-config` prints a client stanza with this file's absolute path filled
in, so there is nothing to hand-assemble:

```json
{
  "mcpServers": {
    "nexus": {
      "command": "/data/data/com.termux/files/usr/bin/python3",
      "args": ["/path/to/nexus_mcp.py", "--url", "http://127.0.0.1:43128"]
    }
  }
}
```

The token is deliberately not printed; pass it through the environment.

---

## Configuration

Flags win over the environment, which wins over the token file.

| Setting | Flag | Environment | Default |
|---|---|---|---|
| Address | `--url` | `NEXUS_LINK_URL` | built from the port |
| Port | `--port` | `NEXUS_LINK_PORT` | none |
| Token | `--token` | `NEXUS_LINK_TOKEN` | `~/.nexus-link-token` if it exists |
| Token file | `--token-file` | `NEXUS_LINK_TOKEN_FILE` | `~/.nexus-link-token` |
| Run timeout | `--timeout` | `NEXUS_LINK_TIMEOUT` | 30 seconds |

A token file keeps the token out of process lists and shell history:

```bash
printf '%s' '<token>' > ~/.nexus-link-token
chmod 600 ~/.nexus-link-token
```

---

## Install (one command, no prompts)

The installer prints two one-line prompts, because installing and *using* the
link are different pastes:

* **Agent prompt** (before install) — `--print-prompt`. Paste into an agent
  that has a shell. It needs no checkout and no git: it pipes the remote
  installer from this repo and fetches `nexus_mcp.py` from the same raw base,
  then verifies. The line says what the task is before the command it runs.
* **Usage prompt** (after install) — `--print-usage-prompt`. How to drive the
  `nexus_*` tools. It carries **no token** (the client config already has it),
  just the address and the operating rules.

`--client` picks where the config lands
(`json`, `claude`, `claude-code`, `cursor`, `vscode`, `opencode`, `codex`,
`cline`, `none`). `NEXUS_MCP_REPO` / `NEXUS_MCP_RAW_BASE` override the
remote URLs the prompts point at (for forks and mirrors).

```text
Install and verify the Nexus Link MCP server from its remote installer — run this command exactly as written, then confirm the check passes: curl -fsSL https://raw.githubusercontent.com/vekendian/nexus/main/install-mcp.sh | bash -s -- --from-url https://raw.githubusercontent.com/vekendian/nexus/main/nexus_mcp.py --url http://127.0.0.1:43128 --token <token> --check
```

```text
Use the installed Nexus MCP server (tools named nexus_*): start with nexus_health, then nexus_target to see the attached process. For memory work call nexus_run with one Lua chunk and return its value (print output is not returned); add timeout_ms for long searches and format=json for structured results. If a run says a user script is running, ask me to stop it: never retry in a loop and never stop it yourself. For long work use nexus_run_async, then nexus_run_status and nexus_run_result. Nexus Link: http://127.0.0.1:43128 — the token is already in your MCP config; do not ask me for it and do not print it.
```

After a successful install the installer also prints the usage prompt, so
the second paste is in the same terminal output as the first's result.

`install-mcp.sh` does the whole setup: copies the server, writes a `nexus-mcp`
shim, writes or merges the client config, and can verify the result. It never
asks a question, so an agent can run it unattended. Run it directly from a
checkout when you do not need the spoken sentence:

```bash
# from a checkout
bash install-mcp.sh --url http://127.0.0.1:43128 --token <token> --check

# from a git repo, nothing else on disk
bash install-mcp.sh --repo https://example.com/nexus.git --token <token> --check

# straight from a URL, piped
curl -fsSL https://example.com/nexus/install-mcp.sh | bash -s -- --from-url https://example.com/nexus/nexus_mcp.py --token <token>

# an agent with no filesystem: the file tool is never advertised
bash install-mcp.sh --token <token> --no-files

# what would be written, without writing it
bash install-mcp.sh --print-config --token <token>

# take it back out
bash install-mcp.sh --uninstall
```

| Flag | Default | Notes |
|---|---|---|
| `--from DIR` | this script's directory | a checkout with `nexus_mcp.py` |
| `--repo URL` | | `git clone --depth 1`, any git URL including `file://` |
| `--from-url URL` | | fetches `nexus_mcp.py` alone |
| `--prefix DIR` | `~/.local/share/nexus-mcp` | resolved to an absolute path |
| `--client` | `json` | `json`, `claude`, `claude-code`, `cursor`, `vscode`, `none` |
| `--no-files` | off | drops `nexus_run_file` from the tool list |
| `--check` | off | exits 5 if the link does not answer |
| `--print-prompt` | off | print the remote install prompt and exit |
| `--print-usage-prompt` | off | print the after-install usage prompt and exit |
| `--json` | off | one JSON object on stdout, warnings on stderr |

Exit codes: `0` ok, `2` bad usage, `3` no source, `4` python older than 3.8,
`5` verification failed. Re-running is a no-op; `--uninstall` removes the entry
it added and nothing else.

---

## Client setup

Manual setup, if you would rather not use the installer:

**Claude Code**

```bash
claude mcp add nexus -- python3 /path/to/nexus_mcp.py --url http://127.0.0.1:43128
```

**Any JSON-configured client** (Claude Desktop, Cursor, and others): paste the
`--print-config` output into its `mcpServers` block, or write it by hand with
the token in `env`:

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

**opencode** (`~/.config/opencode/opencode.json`, or a project `opencode.json`):
servers live under `mcp.servers`, and `command` is one array, executable first.

```json
{
  "mcp": {
    "servers": {
      "nexus": {
        "type": "local",
        "command": ["/home/you/.local/share/nexus-mcp/bin/nexus-mcp",
                    "--url", "http://127.0.0.1:43128", "--token", "<token>"]
      }
    }
  }
}
```

**codex** (`~/.codex/config.toml`): one section per server.

```toml
[mcp_servers.nexus]
command = "/home/you/.local/share/nexus-mcp/bin/nexus-mcp"
args = ["--url", "http://127.0.0.1:43128", "--token", "<token>"]
```

**cline** (`cline_mcp_settings.json`, under
`~/.config/Code/User/globalStorage/saoudrizwan.claude-dev/settings/`, or
`~/.cline/data/settings/`): the Claude shape plus the two flags its UI writes.

```json
{
  "mcpServers": {
    "nexus": {
      "command": "/home/you/.local/share/nexus-mcp/bin/nexus-mcp",
      "args": ["--url", "http://127.0.0.1:43128", "--token", "<token>"],
      "disabled": false,
      "autoApprove": []
    }
  }
}
```

`install-mcp.sh --client opencode|codex|cline` writes exactly these, merging
into an existing file rather than replacing it.

**A Superagent workspace**: `.agents/mcps/config.json` takes the same stdio
shape. Keep the token out of that file by saving it as a secret and referring
to it as `${NEXUS_LINK_TOKEN}`.

---

## Tools

| Tool | Arguments | What it does |
|---|---|---|
| `nexus_run` | `source` | One Lua chunk with full `gg.*`; returns its value |
| `nexus_run_file` | `path` | Same contract, but `path` is a script file **on the device** and Nexus loads it the way GG's Execute-script dialog does: a real `Script(File)`, so compiled/binary chunks, files past the `nexus_run` size cap, and scripts that use `gg.getFile()` or relative `require` all work (see below) |
| `nexus_target` | none | Attached package plus `gg.getTargetInfo()` |
| `nexus_health` | none | Liveness, no token needed |
| `nexus_help` | none | The link's `/v1/help` text |
| `nexus_rules` | none | The link's `/v1/rules` text |
| `nexus_cancel` | none | Interrupt the running agent run (never a user script) |
| `nexus_run_async` | `source` | Queue a chunk as a job; returns its id (`kind=file` runs a device path) |
| `nexus_run_status` | `id` | Job status: queued/running/ok/error/timeout/interrupted |
| `nexus_run_result` | `id` | A finished job's result; says not-ready while it runs |
| `nexus_run_cancel` | `id` | Cancel one job |
| `nexus_watch_set` | address or module+offset | Install a hardware watchpoint (pwatch; needs the engine on a rooted device) |
| `nexus_watch_list` | none | Watchpoints with status, hits and lost counts |
| `nexus_watch_events` | `id` | Hit events since a cursor |
| `nexus_watch_clear` | `id` | Remove one watchpoint |

`nexus_run` also accepts `timeout_ms` (a server-side deadline; expiry
interrupts the run and reports a timeout — never an unbounded join) and
`format=json` (the chunk's return value as a JSON document instead of
GameGuardian's text rendering). `/v1/health` now advertises a `features`
list (`run`, `run-file`, `cancel`, `runs`, `watch`) for capability checks.

There are deliberately no per-call memory tools: memory work is Lua in a
`nexus_run` chunk (`gg.getValues`, `gg.setValues`, `gg.searchNumber`,
`gg.getResults`, ...), so a search, a read and a write can happen in one run
instead of three round trips. `nexus_run` returns whatever the chunk returned,
as Link serialized it: a string for a string, a number for a number, and a
table rendered by GameGuardian's own `tojstring`. Build JSON in Lua when you
want JSON back.

---

## Agents with no file access

`nexus_run_file` takes a path on the device, not on the agent's machine: only
the path crosses the wire and Nexus opens the file itself, the same way GG's
Execute-script dialog runs a file. That is what makes binary/compiled chunks
and oversized scripts runnable at all -- as source text they would be mangled
in transit or refused by the chunk cap. A hosted agent that cannot name a
device path gains nothing from it, so `--no-files` still hides the tool.
Everything else the link can do is expressible as inline Lua, so the server
can be started without the file tool at all:

```bash
python3 nexus_mcp.py --url http://127.0.0.1:43128 --no-files
# or, for a client that passes only env:
NEXUS_MCP_NO_FILES=1
```

`--no-files` removes `nexus_run_file` from `tools/list`, and a call to it comes
back as an error that names the alternative (`nexus_run` with `source`). The
rest of the surface is unchanged, because `nexus_run` takes the chunk as text:

```
nexus_run(source="return gg.getTargetPackage()")
nexus_run(source="gg.clearResults(); gg.setRanges(gg.REGION_ANONYMOUS); "
                 "gg.searchNumber('1337', gg.TYPE_DWORD, false); "
                 "return gg.getResultsCount()")
```

That second one is the shape of every search: build it in Lua, return the
answer, and read it from the serialized result.

---

## A session, end to end

```
nexus_target()
  -> {"package":"com.example.game","info":{...}}

nexus_run(source="gg.clearResults(); gg.setRanges(gg.REGION_ANONYMOUS); "
                 "gg.searchNumber('1337', gg.TYPE_DWORD, false); "
                 "return gg.getResultsCount()")
  -> "412"

nexus_run(source="return gg.getResults(50)")
  -> "{ -- table(...)\n\t[1] = {['address'] = 140234567890, ['value'] = 1337, ...}, ...}"

nexus_run(source="gg.setValues({{address = 140234567890, flags = gg.TYPE_DWORD, "
                 "value = 9999}}); return gg.getValues({{address = 140234567890, "
                 "flags = gg.TYPE_DWORD}})[1].value")
  -> "9999"
```

When the tools are not enough, drop to Lua. One chunk per call, and return what
you want to see:

```lua
local count = gg.getResultsCount()
gg.clearResults()
return 'results were ' .. tostring(count)
```

---

## Rules and limits

These are Link's rules, enforced by the server and repeated in the errors this
client produces.

| Rule | What it means in practice |
|---|---|
| One chunk per request | Do not batch unrelated work into one run; a failure loses all of it |
| One run at a time | A new agent run interrupts the previous one; long runs do not survive |
| User scripts have priority | A `409` means a script is running in GameGuardian. Ask the user to stop it. Never retry in a loop |
| Interrupts are cooperative | Only blocking calls check them; an unbounded loop turns the next call into `409 stuck` |
| `print` is not returned | Return a value instead |
| 64 KiB body cap | Refused locally before the request, with the size named |
| Loopback only off-loopback-plain | A non-loopback `http://` URL is refused before any connection; wireless mode is pinned-HTTPS only |
| Wireless is Wi-Fi only | Public source addresses are dropped, public URL literals refused, and repeated bad tokens lock an address out for a minute (`429`) |
| The token is control | Anyone holding it can run `gg.*` on the device. Do not paste it into chat or commit it |

---

## The token and port stay put

Both live in `nexus_link`, a preferences file of Link's own, and neither is
regenerated by a restart. The token is created once, on the first read, and
`token()` returns whatever is stored; the port is written the first time a bind
succeeds and kept, including when a later bind fails because something else took
it. That failure is reported in the dialog and the next app resume retries the
same port, so an MCP config never has to be edited because the phone restarted.

Upgrading from a build that kept them in `nexus_perms` migrates them once, so
the token already in your client config keeps working.

The only things that change either value are the two buttons that say so: **New
port** and a deliberate token rotation.

## Troubleshooting

| Message | Cause | Fix |
|---|---|---|
| `Nexus Link is not configured` | No URL or port in the environment | Set `NEXUS_LINK_URL` or `NEXUS_LINK_PORT` |
| `Could not reach Nexus Link ... turn it on` | Server off, wrong port, or the port is not forwarded | Turn it on, read the address in the Agent tab, and forward the port if the agent is not on the phone |
| `Nexus Link rejected the token` | Wrong or rotated token | Copy it again from the Agent tab |
| `A user script is running in GameGuardian (...)` | A script owns the Lua thread | Ask the user to stop it, then retry once |
| `The previous agent run would not stop` | An earlier run ignored its interrupt | Stop it from GameGuardian, then retry |
| `Nexus Link does not serve this route (HTTP 404)` | The build's link is older than this client | Check `/v1/health`; rebuild from a current tree |
| `... uses plain http:// to a non-loopback address ...` | The URL is a LAN `http://` address | Use `http://127.0.0.1:<port>`, or enable Wireless (Wi-Fi) and use its `https://` address with `--tls-fingerprint` |
| `Nexus Link wireless mode requires certificate pinning` | An `https://` URL with no `--tls-fingerprint` | Copy the fingerprint from the Agent tab (wireless mode) and pin it |
| `certificate fingerprint does not match the pinned fingerprint` | The phone's certificate changed (new Wi-Fi address) or the wrong server answered | Re-copy the fingerprint from the Agent tab and update the pin; nothing was sent |
| `locked this address after too many failed token attempts` | Five bad tokens from this address in a minute | Wait a minute; if it was not you, rotate the token |

---

## Tests

```bash
python3 -m pytest tests/test_mcp.py -q
```

The suite runs against a fake loopback listener (`FakeLink` in the test file),
so it needs no device, no APK and no token. It asserts the wire format, the
generated Lua for each memory tool, and the wording an agent sees for every
failure the link can return.

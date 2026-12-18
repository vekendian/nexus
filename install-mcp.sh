#!/usr/bin/env bash
# Install the Nexus MCP server, non-interactively.
#
#   bash install-mcp.sh                          # from this checkout
#   bash install-mcp.sh --url http://127.0.0.1:43128 --token 3f9c...
#   curl -fsSL <raw-url>/install-mcp.sh | bash -s -- --repo <git-url>
#
# What "install" means here: the server is one stdlib-only file, so there is
# nothing to compile and no virtualenv to poison. The installer copies it to a
# prefix, writes a `nexus-mcp` shim, and writes (or merges) the MCP client
# config that points at it. Every step is idempotent; running it twice is a
# no-op, and --uninstall reverses it.
#
# The one thing it cannot invent is the token: Nexus Link shows it in its
# dialog, and the token is what proves the agent is talking to this device.
#
# Exit codes: 0 ok, 2 bad usage, 3 no source, 4 python too old, 5 verify failed.

set -euo pipefail

VERSION="1.0.0"

# Where the one-line prompt says to clone from. The Server dialog builds the
# same line (LinkPrompt.java); tests/test_link.py asserts the two constants
# match, so the dialog and the script cannot drift apart.
REPO_URL="${NEXUS_MCP_REPO:-https://github.com/vekendian/nexus.git}"
RAW_BASE="${NEXUS_MCP_RAW_BASE:-https://raw.githubusercontent.com/vekendian/nexus/main}"
NAME="nexus-mcp"
DEFAULT_PREFIX="${HOME}/.local/share/nexus-mcp"
DEFAULT_URL="http://127.0.0.1:43128"

say() { printf '%s\n' "$*"; }
die() { printf 'install-mcp: %s\n' "$*" >&2; exit "${2:-1}"; }

usage() {
    cat <<'USAGE'
Install the Nexus MCP server for an MCP client.

Source (pick one):
  --from DIR           a checkout containing nexus_mcp.py (default: this script's dir)
  --from-url URL       fetch nexus_mcp.py directly
  --repo URL           git clone URL (https://, ssh://, or file:///path)
                       also NEXUS_MCP_REPO, which the prompt line uses
                       NEXUS_MCP_RAW_BASE overrides the raw-download base URL

Placement:
  --prefix DIR         install here (default: ~/.local/share/nexus-mcp)
  --python PATH        interpreter to use (default: python3)

Connection baked into the config:
  --url URL            Nexus Link address (default: http://127.0.0.1:43128)
  --tls-fingerprint FP SHA-256 certificate fingerprint (wireless https:// only)
  --token TOKEN        bearer token from the Server dialog
  --no-files           hide the file-based tool: for agents with no filesystem

Client config:
  --client NAME        json (default), claude, claude-code, cursor, vscode,
                       opencode, codex, cline, none
  --print-config       print the JSON block and exit
  --print-prompt       print the one-line prompt a user pastes into an agent
   --print-usage-prompt print the after-install usage prompt (no token needed)
   --instances-file F   copy a fleet JSON file to ~/.nexus-instances.json

Other:
  --check              verify the install against the running link
  --json               machine-readable summary on stdout
  --uninstall          remove the install and the config entry
  -h, --help           this text
USAGE
}

SOURCE_DIR=""
FROM_URL=""
REPO=""
PREFIX="$DEFAULT_PREFIX"
PYTHON="python3"
LINK_URL="${NEXUS_LINK_URL:-$DEFAULT_URL}"
TOKEN="${NEXUS_LINK_TOKEN:-}"
TLS_FINGERPRINT="${NEXUS_LINK_TLS_FINGERPRINT:-}"
NO_FILES=0
CLIENT="json"
PRINT_ONLY=0
PRINT_PROMPT=0
PRINT_USAGE=0
INSTANCES_FILE=""
DO_CHECK=0
AS_JSON=0
UNINSTALL=0

while [ $# -gt 0 ]; do
    case "$1" in
        --from)        SOURCE_DIR="${2:-}"; shift 2 ;;
        --from-url)    FROM_URL="${2:-}"; shift 2 ;;
        --repo)        REPO="${2:-}"; shift 2 ;;
        --prefix)      PREFIX="${2:-}"; shift 2 ;;
        --python)      PYTHON="${2:-}"; shift 2 ;;
        --url)         LINK_URL="${2:-}"; shift 2 ;;
        --token)       TOKEN="${2:-}"; shift 2 ;;
        --tls-fingerprint) TLS_FINGERPRINT="${2:-}"; shift 2 ;;
        --client)      CLIENT="${2:-}"; shift 2 ;;
        --no-files)    NO_FILES=1; shift ;;
        --print-config) PRINT_ONLY=1; shift ;;
        --print-prompt) PRINT_PROMPT=1; shift ;;
        --print-usage-prompt) PRINT_USAGE=1; shift ;;
        --instances-file) INSTANCES_FILE="${2:-}"; shift 2 ;;
        --check)       DO_CHECK=1; shift ;;
        --json)        AS_JSON=1; shift ;;
        --uninstall)   UNINSTALL=1; shift ;;
        -h|--help)     usage; exit 0 ;;
        *)             usage >&2; die "unknown option: $1" 2 ;;
    esac
done

# The fingerprint is a pin, not a secret, but it must be a fingerprint:
# 64 hex characters, colons optional. A typo here would otherwise only
# surface as a failed --check against a live phone.
if [ -n "$TLS_FINGERPRINT" ]; then
    _fp_clean="$(printf '%s' "$TLS_FINGERPRINT" | tr -d ':[:space:]')"
    [ "${#_fp_clean}" = 64 ] \
        || die "--tls-fingerprint must be a SHA-256 fingerprint (64 hex characters)" 2
fi

# A relative prefix would be baked into the client config as a relative path,
# which the client resolves against its own cwd and never finds. Resolve now.
case "$PREFIX" in
    /*) ;;
    *) PREFIX="$(pwd)/$PREFIX" ;;
esac
case "$SOURCE_DIR" in
    ""|/*) ;;
    *) SOURCE_DIR="$(pwd)/$SOURCE_DIR" ;;
esac

# --------------------------------------------------------------- helpers ---

# JSON merge/remove without jq: python3 is a hard dependency of the server, so
# it is the one tool guaranteed to exist by the time this runs.
json_tool() {
    "$PYTHON" - "$@" <<'PY'
import json, os, sys

op = sys.argv[1]
path, name, command, args = sys.argv[2], sys.argv[3], sys.argv[4], json.loads(sys.argv[5])

def load(p):
    if not os.path.isfile(p):
        return {}
    try:
        with open(p) as fh:
            return json.load(fh)
    except Exception:
        return {}

def write(p, data):
    os.makedirs(os.path.dirname(p) or ".", exist_ok=True)
    tmp = p + ".tmp"
    with open(tmp, "w") as fh:
        json.dump(data, fh, indent=2)
        fh.write("\n")
    os.replace(tmp, p)

entry = {"command": command, "args": args}

def write_opencode(path, name):
    data = load(path)
    if "$schema" not in data:
        data["$schema"] = "https://opencode.ai/config.json"
    mcp = data.setdefault("mcp", {})
    # V2 nests the servers under mcp.servers; V1 put them directly under mcp.
    # Follow whichever the file already uses so an existing setup keeps working.
    if "servers" in mcp or not any(isinstance(v, dict) and v.get("type") for v in mcp.values()):
        target = mcp.setdefault("servers", {})
    else:
        target = mcp
    target[name] = {"type": "local", "command": [command] + list(args)}
    write(path, data)
    print("merged %s into %s" % (name, path))

if op == "opencode":
    write_opencode(path, name)
elif op == "cline":
    data = load(path)
    servers = data.setdefault("mcpServers", {})
    servers[name] = {"command": command, "args": args,
                     "disabled": False, "autoApprove": []}
    write(path, data)
    print("merged %s into %s" % (name, path))
elif op == "merge":
    data = load(path)
    servers = data.setdefault("mcpServers", {})
    servers[name] = entry
    write(path, data)
    print("merged %s into %s" % (name, path))
elif op == "remove":
    data = load(path)
    servers = data.get("mcpServers") or {}
    if name in servers:
        del servers[name]
        write(path, data)
        print("removed %s from %s" % (name, path))
    else:
        print("no %s entry in %s" % (name, path))
elif op == "block":
    print(json.dumps({"mcpServers": {name: entry}}, indent=2))
PY
}

sha256_of() {
    if command -v sha256sum >/dev/null 2>&1; then sha256sum "$1" | cut -d' ' -f1
    elif command -v shasum >/dev/null 2>&1; then shasum -a 256 "$1" | cut -d' ' -f1
    else echo ""; fi
}

# --------------------------------------------------------------- source ---

WORK=""
cleanup() {
    if [ -n "$WORK" ] && [ -d "$WORK" ]; then
        rm -rf "$WORK"
    fi
    return 0
}
trap cleanup EXIT

fetch_source() {
    if [ -n "$SOURCE_DIR" ]; then
        [ -f "$SOURCE_DIR/nexus_mcp.py" ] || die "no nexus_mcp.py in $SOURCE_DIR" 3
        SRC="$SOURCE_DIR/nexus_mcp.py"
        DOC="$SOURCE_DIR/docs/NEXUS-MCP.md"
        return
    fi
    if [ -z "$REPO" ] && [ -z "$FROM_URL" ]; then
        here="$(cd "$(dirname "${BASH_SOURCE[0]:-$0}")" && pwd)"
        if [ -f "$here/nexus_mcp.py" ]; then
            SRC="$here/nexus_mcp.py"
            DOC="$here/docs/NEXUS-MCP.md"
            return
        fi
        die "no nexus_mcp.py next to this script; pass --from, --from-url or --repo" 3
    fi
    WORK="$(mktemp -d)"
    if [ -n "$REPO" ]; then
        command -v git >/dev/null 2>&1 || die "git is required for --repo" 3
        git clone --depth 1 "$REPO" "$WORK/src" >/dev/null 2>&1 \
            || die "git clone failed: $REPO" 3
        SRC="$WORK/src/nexus_mcp.py"
        DOC="$WORK/src/docs/NEXUS-MCP.md"
    else
        command -v curl >/dev/null 2>&1 || die "curl is required for --from-url" 3
        curl -fsSL "$FROM_URL" -o "$WORK/nexus_mcp.py" \
            || die "download failed: $FROM_URL" 3
        SRC="$WORK/nexus_mcp.py"
        DOC=""
    fi
    [ -f "$SRC" ] || die "source did not contain nexus_mcp.py" 3
}

# ---------------------------------------------------------------- python ---

check_python() {
    command -v "$PYTHON" >/dev/null 2>&1 || die "$PYTHON not found" 4
    "$PYTHON" - <<'PY' || exit 4
import sys
if sys.version_info < (3, 8):
    sys.stderr.write("install-mcp: python 3.8 or newer is required, found %s\n"
                     % sys.version.split()[0])
    sys.exit(1)
PY
}

# ------------------------------------------------------------- placement ---

BIN="$PREFIX/bin"
SHIM="$BIN/$NAME"

write_shim() {
    mkdir -p "$BIN"
    cat > "$SHIM" <<SHIM
#!/usr/bin/env bash
# Generated by install-mcp.sh $VERSION. Re-run the installer to replace it.
exec "$PYTHON" "$PREFIX/nexus_mcp.py" "\$@"
SHIM
    chmod 755 "$SHIM"
}

write_env() {
    cat > "$PREFIX/nexus-mcp.env" <<ENV
# Sourced by nothing automatically: the client config carries these instead.
NEXUS_LINK_URL=$LINK_URL
NEXUS_LINK_TOKEN=$TOKEN
NEXUS_LINK_TLS_FINGERPRINT=$TLS_FINGERPRINT
ENV
    chmod 600 "$PREFIX/nexus-mcp.env"
}

# Args handed to the server in every client config. --no-files is a promise to
# the agent: the file tool is not in the list, so it will not try to use it.
server_args() {
    # The shim already names the script, so the args are only the connection.
    # The fingerprint (wireless mode) is a pin, not a secret, so it rides
    # along in the clear like the url; empty stays byte-identical to the
    # loopback form.
    local extra=""
    if [ -n "$TLS_FINGERPRINT" ]; then
        extra=", \"--tls-fingerprint\", \"$TLS_FINGERPRINT\""
    fi
    if [ "$NO_FILES" = 1 ]; then
        printf '%s' "[\"--url\", \"$LINK_URL\", \"--token\", \"$TOKEN\"${extra}, \"--no-files\"]"
    else
        printf '%s' "[\"--url\", \"$LINK_URL\", \"--token\", \"$TOKEN\"${extra}]"
    fi
}

# The single line a user pastes into an agent. One line on purpose: it is what
# the Server dialog's Copy button puts on the clipboard.
prompt_line() {
    local url="$1" token="$2" files="$3"
    local tail="--url $url --token $token"
    if [ -n "$TLS_FINGERPRINT" ]; then
        tail="$tail --tls-fingerprint $TLS_FINGERPRINT"
    fi
    # Keep this lead in sync with LinkPrompt.java: the line is pasted into a
    # chat, so it says what it does before the command it runs. The primary
    # form needs no checkout and no git: the remote installer fetches
    # nexus_mcp.py from the same raw base it was piped from (--from-url).
    local lead="Install and verify the Nexus Link MCP server from its remote installer — run this command exactly as written, then confirm the check passes: "
    if [ "$files" = "1" ]; then
        tail="$tail --no-files"
    fi
    if [ -n "$RAW_BASE" ]; then
        printf '%scurl -fsSL %s/install-mcp.sh | bash -s -- --from-url %s/nexus_mcp.py %s --check\n' "$lead" "$RAW_BASE" "$RAW_BASE" "$tail"
    elif [ -n "$REPO_URL" ]; then
        printf '%sgit clone %s /tmp/nexus-mcp && bash /tmp/nexus-mcp/install-mcp.sh %s --check\n' "$lead" "$REPO_URL" "$tail"
    else
        printf '%sbash install-mcp.sh %s --check\n' "$lead" "$tail"
    fi
}

# The after-install prompt: how to use the nexus_* tools. No token on
# purpose — the client config written by the installer already carries
# it, and a prompt pasted into a chat is no place to repeat a secret.
# Keep the wording in sync with LinkPrompt.usage() in LinkPrompt.java.
usage_prompt() {
    local url="$1"
    printf 'Use the installed Nexus MCP server (tools named nexus_*): start with nexus_health, then nexus_target to see the attached process. For memory work call nexus_run with one Lua chunk and return its value (print output is not returned); add timeout_ms for long searches and format=json for structured results. If a run says a user script is running, ask me to stop it: never retry in a loop and never stop it yourself. For long work use nexus_run_async, then nexus_run_status and nexus_run_result. Nexus Link: %s — the token is already in your MCP config; do not ask me for it and do not print it.\n' "$url"
}

cline_settings() {
    local c
    for c in "${HOME}/.cline/data/settings/cline_mcp_settings.json" \
             "${HOME}/.config/Code/User/globalStorage/saoudrizwan.claude-dev/settings/cline_mcp_settings.json" \
             "${HOME}/.config/Cursor/User/globalStorage/saoudrizwan.claude-dev/settings/cline_mcp_settings.json"; do
        if [ -f "$c" ]; then
            printf '%s' "$c"
            return 0
        fi
    done
    printf '%s' "${HOME}/.config/Code/User/globalStorage/saoudrizwan.claude-dev/settings/cline_mcp_settings.json"
}

# Codex keeps MCP servers in ~/.codex/config.toml as [mcp_servers.<name>]
# sections. Rewriting that one section is enough: everything else in the file
# belongs to the user and stays byte for byte.
toml_tool() {
    "$PYTHON" - "$@" <<'PY'
import os, re, sys

op, path, name, command = sys.argv[1], sys.argv[2], sys.argv[3], sys.argv[4]
args = list(sys.argv[5:])


def q(value):
    return '"' + value.replace("\\", "\\\\").replace('"', '\\"') + '"'


def section(name, command, args):
    lines = ["[mcp_servers.%s]" % name, "command = %s" % q(command)]
    lines.append("args = [%s]" % ", ".join(q(a) for a in args))
    return "\n".join(lines) + "\n"


header = re.compile(r"^\[mcp_servers\.%s\]\s*$" % re.escape(name), re.M)
text = ""
if os.path.isfile(path):
    with open(path) as fh:
        text = fh.read()


def cut(text, match):
    """Drop the matched section: from its header to the next header."""
    rest = text[match.end():]
    nxt = re.search(r"^\[", rest, re.M)
    tail = rest[nxt.start():] if nxt else ""
    return text[:match.start()] + tail


match = header.search(text)
if op == "remove":
    if not match:
        print("no %s entry in %s" % (name, path))
        sys.exit(0)
    with open(path, "w") as fh:
        fh.write(cut(text, match))
    print("removed %s from %s" % (name, path))
    sys.exit(0)

if match:
    text = cut(text, match)
text = text.rstrip("\n")
if text:
    text += "\n\n"
text += section(name, command, args)
os.makedirs(os.path.dirname(path) or ".", exist_ok=True)
tmp = path + ".tmp"
with open(tmp, "w") as fh:
    fh.write(text)
os.replace(tmp, path)
print("merged %s into %s" % (name, path))
PY
}

config_target() {
    case "$CLIENT" in
        json)        printf '%s' "$PREFIX/mcp.json" ;;
        claude)      printf '%s' "${HOME}/.config/Claude/claude_desktop_config.json" ;;
        cursor)      printf '%s' "${HOME}/.cursor/mcp.json" ;;
        vscode)      printf '%s' "$(pwd)/.vscode/mcp.json" ;;
        claude-code) printf '%s' "$(pwd)/.mcp.json" ;;
        opencode)    printf '%s' "${OPENCODE_CONFIG:-${HOME}/.config/opencode/opencode.json}" ;;
        codex)       printf '%s' "${HOME}/.codex/config.toml" ;;
        cline)       cline_settings ;;
        none)        printf '' ;;
        *)           die "unknown client: $CLIENT" 2 ;;
    esac
}

# ------------------------------------------------------------- uninstall ---

if [ "$UNINSTALL" = 1 ]; then
    target="$(config_target)"
    if [ -n "$target" ]; then
        case "$CLIENT" in
            codex) toml_tool remove "$target" "$NAME" "$SHIM" || true ;;
            *)     json_tool remove "$target" "$NAME" "$SHIM" '[]' || true ;;
        esac
    fi
    if [ -d "$PREFIX" ]; then
        rm -rf "$PREFIX"
        say "removed $PREFIX"
    else
        say "nothing installed at $PREFIX"
    fi
    if [ "$AS_JSON" = 1 ]; then
        printf '{"ok": true, "uninstalled": "%s"}\n' "$PREFIX"
    fi
    exit 0
fi

# ------------------------------------------------------------------ plan ---

if [ "$PRINT_USAGE" = 1 ]; then
    usage_prompt "$LINK_URL"
    exit 0
fi

check_python
fetch_source

if [ "$PRINT_PROMPT" = 1 ]; then
    prompt_line "$LINK_URL" "$TOKEN" "$NO_FILES"
    exit 0
fi

if [ "$PRINT_ONLY" = 1 ]; then
    json_tool block "$(config_target)" "$NAME" "$SHIM" "$(server_args)"
    exit 0
fi

[ -n "$TOKEN" ] || printf 'install-mcp: no --token given; the config will carry an empty token until you set one\n' >&2

# --------------------------------------------------------------- install ---

mkdir -p "$PREFIX"
cp "$SRC" "$PREFIX/nexus_mcp.py"
if [ -n "${DOC:-}" ] && [ -f "${DOC:-}" ]; then
    mkdir -p "$PREFIX/docs"
    cp "$DOC" "$PREFIX/docs/NEXUS-MCP.md"
fi
write_shim
write_env

# Fleet registry (parallel workers): validate + install where the MCP
# server looks for it by default (~/.nexus-instances.json).
if [ -n "$INSTANCES_FILE" ]; then
    [ -f "$INSTANCES_FILE" ] || die "instances file not found: $INSTANCES_FILE" 3
    "$PYTHON" -c 'import json,sys; json.load(open(sys.argv[1]))' "$INSTANCES_FILE" \
        || die "instances file is not valid JSON: $INSTANCES_FILE" 3
    cp "$INSTANCES_FILE" "$HOME/.nexus-instances.json"
    say "  fleet    $HOME/.nexus-instances.json"
fi

DIGEST="$(sha256_of "$PREFIX/nexus_mcp.py")"
"$PYTHON" -c 'import ast,sys; ast.parse(open(sys.argv[1]).read())' "$PREFIX/nexus_mcp.py" \
    || die "installed server does not parse" 5

TARGET="$(config_target)"
if [ -n "$TARGET" ]; then
    case "$CLIENT" in
        opencode) json_tool opencode "$TARGET" "$NAME" "$SHIM" "$(server_args)" >/dev/null ;;
        codex)
            TOML_ARGS=(--url "$LINK_URL" --token "$TOKEN")
            if [ -n "$TLS_FINGERPRINT" ]; then
                TOML_ARGS+=(--tls-fingerprint "$TLS_FINGERPRINT")
            fi
            if [ "$NO_FILES" = 1 ]; then
                TOML_ARGS+=(--no-files)
            fi
            toml_tool set "$TARGET" "$NAME" "$SHIM" "${TOML_ARGS[@]}" >/dev/null
            ;;
        cline)    json_tool cline "$TARGET" "$NAME" "$SHIM" "$(server_args)" >/dev/null ;;
        *)        json_tool merge "$TARGET" "$NAME" "$SHIM" "$(server_args)" >/dev/null ;;
    esac
fi

# ---------------------------------------------------------------- verify ---

CHECK_OUT=""
CHECK_OK="skipped"
if [ "$DO_CHECK" = 1 ]; then
    # The check has to carry the same connection the config does; the shim alone
    # knows nothing about the url or the token.
    CHECK_CMD=("$PYTHON" "$PREFIX/nexus_mcp.py" --url "$LINK_URL" --token "$TOKEN")
    if [ -n "$TLS_FINGERPRINT" ]; then
        CHECK_CMD+=(--tls-fingerprint "$TLS_FINGERPRINT")
    fi
    [ "$NO_FILES" = 1 ] && CHECK_CMD+=(--no-files)
    CHECK_CMD+=(--check)
    if CHECK_OUT="$("${CHECK_CMD[@]}" 2>&1)"; then
        CHECK_OK="ok"
    else
        CHECK_OK="failed"
    fi
fi

# ---------------------------------------------------------------- report ---

if [ "$AS_JSON" = 1 ]; then
    "$PYTHON" - "$PREFIX" "$SHIM" "$TARGET" "$LINK_URL" "$NO_FILES" "$DIGEST" \
        "$CHECK_OK" "$CHECK_OUT" "$VERSION" <<'PY'
import json, sys
prefix, shim, target, url, no_files, digest, check, out, version = sys.argv[1:10]
print(json.dumps({
    "ok": check != "failed",
    "version": version,
    "prefix": prefix,
    "shim": shim,
    "config": target or None,
    "url": url,
    "no_files": no_files == "1",
    "sha256": digest or None,
    "check": check,
    "check_output": out.strip() or None,
}, indent=2))
PY
    if [ "$CHECK_OK" = "failed" ]; then
        exit 5
    fi
    exit 0
fi

say ""
say "Nexus MCP $VERSION installed"
say "  server   $PREFIX/nexus_mcp.py"
say "  shim     $SHIM"
say "  config   ${TARGET:-(none)}"
say "  link     $LINK_URL"
say "  files    $([ "$NO_FILES" = 1 ] && echo 'hidden (code-only)' || echo 'enabled')"
say ""
if [ -n "$TARGET" ]; then
    say "Client entry:"
    json_tool block "$TARGET" "$NAME" "$SHIM" "$(server_args)"
    say ""
fi
case "$CLIENT" in
    claude-code) say "Register it with:  claude mcp add nexus -- $SHIM --url $LINK_URL --token $TOKEN${TLS_FINGERPRINT:+ --tls-fingerprint $TLS_FINGERPRINT}" ;;
    claude)      say "Restart the client to pick it up." ;;
    vscode)      say "Open the folder in VS Code; .vscode/mcp.json is picked up on start." ;;
esac
if [ "$DO_CHECK" = 1 ]; then
    say ""
    if [ "$CHECK_OK" = "ok" ]; then
        say "Verified: $CHECK_OUT"
    else
        say "Verification failed: $CHECK_OUT"
        say "Turn the link on in Nexus (Settings > Nexus Link > Server), then re-run with --check."
        exit 5
    fi
fi

say ""
say "Next, paste this usage prompt into your agent:"
usage_prompt "$LINK_URL"

exit 0

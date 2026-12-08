"""Nexus MCP - the agent's half of Nexus Link.

Nexus Link (docs/plans/2026-10-30-nexus-link-agent-server.md) is the loopback
listener inside the patched build: one Lua chunk per ``POST /v1/run``, run with
the full ``gg.*`` environment. That is how an agent reads and writes game
memory without a Lua library, an extension jar or LAN access.

This file is the other end. It is an MCP server (JSON-RPC 2.0, newline
delimited, stdio) with no dependencies, so an MCP client can launch it with the
same ``python3`` that runs the patcher:

    python3 nexus_mcp.py --url http://127.0.0.1:43128 --token <token>

The workhorse is ``nexus_run``: one chunk in, its return value out. The memory
tools are thin Lua generators over ``gg.getValues`` / ``gg.setValues`` /
``gg.searchNumber``, so an agent does not have to remember the signatures for
the three things it does most.

Two rules from Link's own ``/v1/rules`` are baked into the wording of errors,
because an agent that guesses them gets it wrong every time:

* ``print`` output is not returned, so return a value instead;
* a ``409`` means a user script is running. Ask the user to stop it. Never
  retry in a loop, and never try to stop a user script yourself.

Configuration, all optional, all overridable by the flags below:

    NEXUS_LINK_URL       http://127.0.0.1:43128   (wins over the port)
    NEXUS_LINK_PORT      43128
    NEXUS_LINK_TOKEN     the bearer token from Nexus > Settings > Nexus Link
    NEXUS_LINK_TIMEOUT   seconds to wait for a run (default 30)
    NEXUS_LINK_TOKEN_FILE  a file holding just the token (default
                         ~/.nexus-link-token, read only if it exists)
"""

from __future__ import annotations

import argparse
import json
import os
import re
import sys
import urllib.error
import urllib.request
from pathlib import Path

SERVER_NAME = "nexus"
SERVER_VERSION = "1.1.0"

# The revisions this server speaks. A client asking for one of them gets it
# echoed back; anything else gets the oldest, which every client understands.
PROTOCOL_VERSIONS = ("2024-11-05", "2025-06-18")
PROTOCOL_FALLBACK = PROTOCOL_VERSIONS[0]

DEFAULT_TIMEOUT = 30.0
MAX_SOURCE = 65536  # LinkServer's body cap; refuse locally instead of a 400
TOKEN_FILE = Path.home() / ".nexus-link-token"
LOOPBACK = {"127.0.0.1", "::1", "localhost"}

HINT_UNREACHABLE = (
    "Nexus Link is probably off, or the port changed. Ask the user to open "
    "Nexus > Settings > Nexus Link > Server and turn it on, then set "
    "NEXUS_LINK_URL to the address it shows (or NEXUS_LINK_PORT to its port).")
HINT_AUTH = (
    "Ask the user for the token in Nexus > Settings > Nexus Link > Server and "
    "put it in NEXUS_LINK_TOKEN (or ~/.nexus-link-token). Do not guess it.")
HINT_BUSY = (
    "A user script has priority. Ask the user to stop it in GameGuardian, then "
    "retry once. Do not retry in a loop.")
HINT_STUCK = (
    "The previous agent run ignored its interrupt. Ask the user to stop it "
    "from GameGuardian, then retry.")
HINT_UNCONFIGURED = (
    "Set NEXUS_LINK_URL (or NEXUS_LINK_PORT) and NEXUS_LINK_TOKEN, or pass "
    "--url and --token on the command line.")

INSTRUCTIONS = (
    "Nexus Link runs Lua inside GameGuardian on the user's device. Use "
    "nexus_run for anything the memory tools do not cover: one chunk per call, "
    "and the chunk's return value is the result; print() output is dropped, "
    "so return a value. If a run reports a script already running, ask the "
    "user to stop it rather than retrying in a loop. A run has full gg.* "
    "access, so keep writes deliberate.")


# --------------------------------------------------------------- failures ---

class LinkError(Exception):
    """A request that produced no result, phrased for the agent.

    ``kind`` is the machine-readable half (``unconfigured``, ``unreachable``,
    ``auth``, ``busy``, ``stuck``, ``bad``, ``remote``), so a tool can decide
    what to say without parsing text. ``hint`` is the sentence that tells the
    agent (or the user) what to do next.
    """

    def __init__(self, kind: str, message: str, hint: str = "") -> None:
        super().__init__(message)
        self.kind = kind
        self.message = message
        self.hint = hint

    def text(self) -> str:
        return f"{self.message}\n\n{self.hint}" if self.hint else self.message


def _both(server_hint: str, rule: str) -> str:
    """The server's hint, then the rule this client will not let an agent skip."""
    return f"{server_hint}\n{rule}" if server_hint else rule


def _from_status(status: int, body: str) -> LinkError:
    """Turn an HTTP failure into the kind of thing an agent can act on."""
    detail = {}
    try:
        detail = json.loads(body)
    except (json.JSONDecodeError, TypeError):
        detail = {}
    if not isinstance(detail, dict):
        detail = {}
    error = str(detail.get("error") or "")
    hint = str(detail.get("hint") or "")

    if status == 401:
        return LinkError("auth", "Nexus Link rejected the token.", HINT_AUTH)
    if status == 409 and error == "script-running":
        label = detail.get("script")
        named = f" ({label})" if label else ""
        return LinkError(
            "busy", f"A user script is running in GameGuardian{named}.",
            _both(hint, HINT_BUSY))
    if status == 409:
        return LinkError("stuck", "The previous agent run would not stop.",
                         _both(hint, HINT_STUCK))
    if status == 400:
        return LinkError("bad", f"Nexus Link refused the request: {error or 'bad request'}.")
    if status in (404, 405):
        return LinkError(
            "remote",
            f"Nexus Link does not serve this route (HTTP {status}).",
            "The build may be older than this client; check GET /v1/health.")
    return LinkError("remote", f"Nexus Link failed: {error or body.strip() or f'HTTP {status}'}.",
                     hint)


# ------------------------------------------------------------------- link ---

class Link:
    """One configured Nexus Link listener."""

    def __init__(self, url: str = "", token: str = "", timeout: float = DEFAULT_TIMEOUT) -> None:
        self.url = url.rstrip("/")
        self.token = token
        self.timeout = timeout
        self.problem = self._validate()
        # Loopback is the whole security model of the link; an env var that
        # points somewhere else is a mistake worth naming, not a route to try.
        self._opener = urllib.request.build_opener(urllib.request.ProxyHandler({}))

    def _validate(self) -> str:
        if not self.url:
            return f"Nexus Link is not configured. {HINT_UNCONFIGURED}"
        match = re.match(r"^http://([^/:]+)(?::(\d+))?$", self.url)
        if not match:
            return (f"{self.url!r} is not an http://host:port address. "
                    "Nexus Link listens on http://127.0.0.1:<port>.")
        host = match.group(1).strip("[]").lower()
        if host not in LOOPBACK:
            return (f"Nexus Link is loopback only, so {host} will never answer. "
                    "Use http://127.0.0.1:<port>.")
        return ""

    @classmethod
    def from_env(cls) -> "Link":
        url = os.environ.get("NEXUS_LINK_URL", "").strip()
        port = os.environ.get("NEXUS_LINK_PORT", "").strip()
        if not url and port:
            url = f"http://127.0.0.1:{port}"
        token = os.environ.get("NEXUS_LINK_TOKEN", "").strip()
        if not token:
            path = Path(os.environ.get("NEXUS_LINK_TOKEN_FILE", "") or TOKEN_FILE)
            if path.is_file():
                token = path.read_text(encoding="utf-8").strip()
        try:
            timeout = float(os.environ.get("NEXUS_LINK_TIMEOUT", "") or DEFAULT_TIMEOUT)
        except ValueError:
            timeout = DEFAULT_TIMEOUT
        return cls(url=url, token=token, timeout=timeout)

    # -- transport --------------------------------------------------------

    def _request(self, method: str, path: str, body: str | None = None) -> tuple:
        if self.problem:
            raise LinkError("unconfigured", self.problem)
        url = self.url + path
        headers = {"Accept": "application/json"}
        data = None
        if body is not None:
            data = body.encode("utf-8")
            headers["Content-Type"] = "text/plain; charset=utf-8"
        if self.token:
            headers["Authorization"] = f"Bearer {self.token}"
        request = urllib.request.Request(url, data=data, headers=headers, method=method)
        try:
            with self._opener.open(request, timeout=self.timeout) as response:
                return response.status, response.read().decode("utf-8", "replace")
        except urllib.error.HTTPError as error:
            return error.code, error.read().decode("utf-8", "replace")
        except urllib.error.URLError as error:
            reason = getattr(error, "reason", error)
            raise LinkError("unreachable", f"Could not reach Nexus Link at {url}: {reason}.",
                            HINT_UNREACHABLE) from error
        except OSError as error:  # timeouts, resets
            raise LinkError("unreachable", f"Could not reach Nexus Link at {url}: {error}.",
                            HINT_UNREACHABLE) from error

    def _json(self, method: str, path: str, body: str | None = None) -> dict:
        status, text = self._request(method, path, body)
        if status != 200:
            raise _from_status(status, text)
        try:
            parsed = json.loads(text)
        except json.JSONDecodeError as error:
            raise LinkError(
                "remote",
                f"Nexus Link sent something that is not JSON: {text[:200]}") from error
        if not isinstance(parsed, dict):
            raise LinkError(
                "remote", f"Nexus Link sent an unexpected body: {text[:200]}")
        return parsed

    # -- routes -----------------------------------------------------------

    def health(self) -> dict:
        return self._json("GET", "/v1/health")

    def help(self) -> str:
        status, text = self._request("GET", "/v1/help")
        if status != 200:
            raise _from_status(status, text)
        return text

    def rules(self) -> str:
        status, text = self._request("GET", "/v1/rules")
        if status != 200:
            raise _from_status(status, text)
        return text

    def run(self, source: str) -> str:
        """Run one Lua chunk and return its result as the link serialized it."""
        if not source.strip():
            raise LinkError("bad", "The Lua source is empty.")
        if len(source.encode("utf-8")) > MAX_SOURCE:
            raise LinkError(
                "bad",
                f"The chunk is {len(source.encode('utf-8'))} bytes; Nexus Link "
                f"takes at most {MAX_SOURCE}. Split it into several runs.")
        answer = self._json("POST", "/v1/run", source)
        result = answer.get("result")
        if result is None:
            return "(the chunk returned nothing)"
        return result if isinstance(result, str) else json.dumps(result)


# ------------------------------------------------------------- Lua pieces ---

GG_TYPES = {
    "auto": "TYPE_AUTO", "byte": "TYPE_BYTE", "word": "TYPE_WORD",
    "dword": "TYPE_DWORD", "qword": "TYPE_QWORD", "float": "TYPE_FLOAT",
    "double": "TYPE_DOUBLE", "xor": "TYPE_XOR",
}
TYPE_SIZES = {
    "auto": 4, "byte": 1, "word": 2, "dword": 4, "qword": 8, "float": 4,
    "double": 8, "xor": 4,
}

REGIONS = {
    name.lower(): f"REGION_{name}"
    for name in ("ANONYMOUS", "ASHMEM", "BAD", "CODE_APP", "CODE_SYS", "C_ALLOC",
                 "C_BSS", "C_DATA", "C_HEAP", "JAVA", "JAVA_HEAP", "OTHER",
                 "PPSSPP", "STACK", "VIDEO")
}
# What GameGuardian's own search starts with ("Other" plus the C++ and Java
# heaps) is the sane default; "all" is everything the user can select.
RANGE_PRESETS = {
    "game": ["anonymous", "c_alloc", "c_bss", "c_data", "c_heap", "java_heap"],
    "all": ["anonymous", "ashmem", "bad", "code_app", "code_sys", "c_alloc",
            "c_bss", "c_data", "c_heap", "java", "java_heap", "other", "ppsspp",
            "stack", "video"],
}

NUMBER = re.compile(r"^-?(?:0[xX][0-9a-fA-F]+|\d+(?:\.\d+)?(?:[eE][-+]?\d+)?)$")


def _lua_string(text: str) -> str:
    """A single-quoted Lua literal; backslash first or the escapes double."""
    body = (text.replace("\\", "\\\\").replace("'", "\\'")
                .replace("\n", "\\n").replace("\r", "\\r"))
    return f"'{body}'"


def _lua_address(value) -> str:
    """An address as a Lua number literal. Hex is exact and reads back as one."""
    if isinstance(value, bool):
        raise LinkError("bad", "address must be a number, not a boolean.")
    if isinstance(value, int):
        number = value
    else:
        text = str(value).strip().replace("_", "").lower()
        if text.startswith("0x"):
            text = text[2:]
            base = 16
        # Bare digits are decimal; anything with an a-f digit in it can only be
        # hex, so 7f001000 means what the user meant by it.
        else:
            base = 16 if re.search(r"[a-f]", text) else 10
        try:
            number = int(text, base)
        except ValueError:
            raise LinkError(
                "bad", f"address {value!r} is not an integer or 0x hex value.") from None
    if number <= 0:
        raise LinkError("bad", f"address {value!r} must be positive.")
    return f"0x{number:x}"


def _lua_value(value, type_: str) -> str:
    """A value literal for setValues: numbers unquoted, strings quoted."""
    if isinstance(value, bool):
        return "true" if value else "false"
    if isinstance(value, (int, float)):
        if type_ in ("qword", "xor") and abs(value) > 2 ** 53:
            return _lua_string(str(int(value)))  # beyond a double's exact range
        return repr(value) if isinstance(value, float) else str(value)
    text = str(value).strip()
    if not text:
        raise LinkError("bad", "value is empty.")
    if NUMBER.match(text):
        return text  # gg reads numeric strings, and this keeps qwords exact
    return _lua_string(text)


def _gg_type(name) -> str:
    key = str(name or "dword").strip().lower()
    if key not in GG_TYPES:
        raise LinkError(
            "bad", f"type {name!r} is not one of: {', '.join(sorted(GG_TYPES))}.")
    return f"gg.{GG_TYPES[key]}"


def _gg_ranges(spec) -> str:
    """A setRanges() argument from a preset name or a comma-separated list."""
    if spec is None or str(spec).strip() == "":
        spec = "game"
    names = [part for part in re.split(r"[,\s]+", str(spec).strip().lower()) if part]
    if len(names) == 1 and names[0] in RANGE_PRESETS:
        names = RANGE_PRESETS[names[0]]
    unknown = [name for name in names if name not in REGIONS]
    if unknown:
        raise LinkError(
            "bad",
            f"unknown memory region(s): {', '.join(unknown)}. Use a preset "
            f"({', '.join(sorted(RANGE_PRESETS))}) or any of: "
            f"{', '.join(sorted(REGIONS))}.")
    return " | ".join(f"gg.{REGIONS[name]}" for name in names)


def _count(value, name: str, limit: int = 4096) -> int:
    try:
        number = int(value)
    except (TypeError, ValueError):
        raise LinkError("bad", f"{name} must be a whole number.") from None
    if number < 1 or number > limit:
        raise LinkError("bad", f"{name} must be between 1 and {limit}.")
    return number


# ------------------------------------------------------------------ tools ---

def tool_read(args: dict, link: Link) -> str:
    type_key = str(args.get("type") or "dword").strip().lower()
    type_ = _gg_type(type_key)
    address = args.get("address")
    if address is None:
        raise LinkError("bad", "address is required (decimal or 0x hex).")
    count = _count(args.get("count", 1), "count")
    step = TYPE_SIZES.get(type_key, 4)
    first = int(_lua_address(address), 16)
    rows = ", ".join(
        f"{{address = 0x{first + index * step:x}, flags = {type_}}}"
        for index in range(count))
    source = f"""local req = {{{rows}}}
local values = gg.getValues(req)
if type(values) ~= 'table' then return '{{"ok":false,"error":"' .. tostring(values) .. '"}}' end
local out = {{}}
for i = 1, #values do
  out[#out + 1] = '{{"address":"' .. tostring(values[i].address) ..
    '","value":"' .. tostring(values[i].value) .. '"}}'
end
return '{{"ok":true,"values":[' .. table.concat(out, ',') .. ']}}'"""
    return link.run(source)


def tool_write(args: dict, link: Link) -> str:
    type_key = str(args.get("type") or "dword").strip().lower()
    type_ = _gg_type(type_key)
    address = args.get("address")
    if address is None:
        raise LinkError("bad", "address is required (decimal or 0x hex).")
    if "value" not in args:
        raise LinkError("bad", "value is required.")
    literal = _lua_value(args["value"], type_key)
    target = _lua_address(address)
    source = f"""local ok = gg.setValues({{{{address = {target},
  flags = {type_}, value = {literal}}}}})
if ok == true then return '{{"ok":true}}' end
return '{{"ok":false,"error":"' .. tostring(ok) .. '"}}'"""
    return link.run(source)


def tool_search(args: dict, link: Link) -> str:
    value = args.get("value")
    if value is None or str(value).strip() == "":
        raise LinkError(
            "bad",
            "value is required: gg's search text, e.g. '100', '1~99', '100;200::5'.")
    type_ = _gg_type(args.get("type"))
    ranges = _gg_ranges(args.get("ranges"))
    limit = _count(args.get("limit", 50), "limit", limit=1000)
    source = f"""gg.clearResults()
gg.setRanges({ranges})
local ok = gg.searchNumber({_lua_string(str(value))}, {type_}, false)
if ok ~= true then return '{{"ok":false,"error":"' .. tostring(ok) .. '"}}' end
local total = gg.getResultsCount()
local results = gg.getResults({limit})
if type(results) ~= 'table' then return '{{"ok":false,"error":"' .. tostring(results) .. '"}}' end
local out = {{}}
for i = 1, #results do
  out[#out + 1] = '{{"address":"' .. tostring(results[i].address) ..
    '","value":"' .. tostring(results[i].value) .. '"}}'
end
return '{{"ok":true,"count":' .. tostring(total) .. ',"shown":' .. tostring(#results) ..
  ',"results":[' .. table.concat(out, ',') .. ']}}'"""
    return link.run(source)


def tool_target(args: dict, link: Link) -> str:
    source = """local package = gg.getTargetPackage()
local info = gg.getTargetInfo()
local parts = {}
if type(info) == 'table' then
  for key, value in pairs(info) do
    parts[#parts + 1] = '"' .. tostring(key) .. '":"' .. tostring(value) .. '"'
  end
end
return '{"package":"' .. tostring(package) .. '","info":{' .. table.concat(parts, ',') .. '}}'"""
    return link.run(source)


def tool_health(args: dict, link: Link) -> str:
    health = link.health()
    lines = [f"Nexus Link is up at {link.url} (version {health.get('version', '?')}).",
             f"Docs: {health.get('help', '/v1/help')} and {health.get('rules', '/v1/rules')}."]
    if not link.token:
        lines.append("No token is configured, so only this probe works. "
                     "Set NEXUS_LINK_TOKEN to run anything.")
    return "\n".join(lines)


def tool_help(args: dict, link: Link) -> str:
    return link.help()


def tool_rules(args: dict, link: Link) -> str:
    return link.rules()


def tool_run(args: dict, link: Link) -> str:
    source = args.get("source")
    if not isinstance(source, str) or not source.strip():
        raise LinkError("bad", "source is required: the Lua chunk to run.")
    return link.run(source)


def tool_run_file(args: dict, link: Link) -> str:
    raw = args.get("path")
    if not isinstance(raw, str) or not raw.strip():
        raise LinkError("bad", "path is required: a .lua file this machine can read.")
    path = Path(raw).expanduser()
    if not path.is_file():
        raise LinkError("bad", f"{path} is not a file.")
    return link.run(path.read_text(encoding="utf-8"))


# The tools that read a path. An agent with no filesystem (a hosted agent, a
# sandbox, anything that cannot see the device's storage) must not be offered
# them: the tool would fail with ENOENT and the agent would spend a turn
# discovering a limitation it was told about. Everything the link can do is
# expressible as inline Lua through nexus_run, which is why this is a filter
# and not a second server.
FILE_TOOLS = frozenset({"nexus_run_file"})

TOOLS = [
    {
        "name": "nexus_run",
        "description": (
            "Run one Lua chunk inside Nexus with the full GameGuardian "
            "environment (gg.*, nexus.*, require, io/os) and return its value. "
            "The chunk is passed as text, so this works for an agent with no "
            "filesystem. "
            "The chunk's return value is the result; print() output is not "
            "returned, so return what you want to see. Runs are synchronous and "
            "one at a time: a new run interrupts the previous agent run, and a "
            "user script running in GameGuardian blocks the call (ask the user "
            "to stop it; do not retry in a loop)."),
        "inputSchema": {
            "type": "object",
            "properties": {
                "source": {
                    "type": "string",
                    "description": "Lua source, at most 65536 bytes. Return a "
                                   "value; tables come back serialized.",
                },
            },
            "required": ["source"],
        },
    },
    {
        "name": "nexus_run_file",
        "description": (
            "Run a local .lua file inside Nexus. Same contract as nexus_run, but "
            "the source comes from disk, which suits iterating on a script "
            "without pasting it into every call."),
        "inputSchema": {
            "type": "object",
            "properties": {
                "path": {"type": "string",
                         "description": "Absolute path to a .lua file on this machine."},
            },
            "required": ["path"],
        },
    },
    {
        "name": "nexus_memory_read",
        "description": (
            "Read one or more values from game memory with gg.getValues. "
            "count reads consecutive addresses, stepping by the type's width."),
        "inputSchema": {
            "type": "object",
            "properties": {
                "address": {"type": "string", "description": "Decimal or 0x hex address."},
                "type": {"type": "string", "enum": sorted(GG_TYPES),
                         "description": "Value type (default dword)."},
                "count": {"type": "integer", "minimum": 1, "maximum": 4096,
                          "description": "How many consecutive values (default 1)."},
            },
            "required": ["address"],
        },
    },
    {
        "name": "nexus_memory_write",
        "description": (
            "Write a value to game memory with gg.setValues. The write is "
            "immediate and permanent for the session; read the address first if "
            "you are not certain what lives there."),
        "inputSchema": {
            "type": "object",
            "properties": {
                "address": {"type": "string", "description": "Decimal or 0x hex address."},
                "type": {"type": "string", "enum": sorted(GG_TYPES),
                         "description": "Value type (default dword)."},
                "value": {"type": ["string", "number"], "description": "The value to write."},
            },
            "required": ["address", "value"],
        },
    },
    {
        "name": "nexus_memory_search",
        "description": (
            "Search memory for a value with gg.searchNumber and return the first "
            "results with their addresses. Clears previous results first. The "
            "search text is GameGuardian's own syntax: '100', '1~99', "
            "'100;200::5'."),
        "inputSchema": {
            "type": "object",
            "properties": {
                "value": {"type": "string", "description": "GameGuardian search text."},
                "type": {"type": "string", "enum": sorted(GG_TYPES),
                         "description": "Value type (default dword)."},
                "ranges": {"type": "string",
                           "description": "Preset ('game' or 'all') or a comma-"
                                          "separated region list such as "
                                          "'anonymous,java_heap'. Default game."},
                "limit": {"type": "integer", "minimum": 1, "maximum": 1000,
                          "description": "How many addresses to return (default 50)."},
            },
            "required": ["value"],
        },
    },
    {
        "name": "nexus_target",
        "description": (
            "Report the process Nexus is attached to: package name, target info "
            "and its fields. Use it before searching so you know what you are "
            "reading."),
        "inputSchema": {"type": "object", "properties": {}},
    },
    {
        "name": "nexus_health",
        "description": (
            "Probe Nexus Link without a token. Use it to tell 'the link is off' "
            "apart from 'the token is wrong' before blaming a script."),
        "inputSchema": {"type": "object", "properties": {}},
    },
    {
        "name": "nexus_help",
        "description": "Fetch Nexus Link's own /v1/help text: endpoints, auth, run semantics.",
        "inputSchema": {"type": "object", "properties": {}},
    },
    {
        "name": "nexus_rules",
        "description": (
            "Fetch Nexus Link's operating rules (/v1/rules): one chunk per "
            "request, one run at a time, user scripts have priority."),
        "inputSchema": {"type": "object", "properties": {}},
    },
]

HANDLERS = {
    "nexus_run": tool_run,
    "nexus_run_file": tool_run_file,
    "nexus_memory_read": tool_read,
    "nexus_memory_write": tool_write,
    "nexus_memory_search": tool_search,
    "nexus_target": tool_target,
    "nexus_health": tool_health,
    "nexus_help": tool_help,
    "nexus_rules": tool_rules,
}


# ------------------------------------------------------------------- MCP ---

def visible_tools(allow_files: bool) -> list:
    """The tool list an agent is offered, minus the ones it cannot use."""
    if allow_files:
        return TOOLS
    return [tool for tool in TOOLS if tool["name"] not in FILE_TOOLS]


def call_tool(name: str, arguments: dict, link: Link) -> dict:
    """One tools/call, as an MCP result. Tool failures ride in isError."""
    handler = HANDLERS.get(name)
    if handler is None:
        raise KeyError(name)
    if arguments is None:
        arguments = {}
    if not isinstance(arguments, dict):
        return _content("arguments must be an object.", error=True)
    try:
        return _content(handler(arguments, link))
    except LinkError as error:
        return _content(error.text(), error=True)
    except Exception as error:  # never take the server down for one call
        return _content(f"The Nexus MCP server failed on {name}: {error}", error=True)


def _content(text: str, error: bool = False) -> dict:
    return {"content": [{"type": "text", "text": text}], "isError": error}


def _result(message_id, result: dict) -> dict:
    return {"jsonrpc": "2.0", "id": message_id, "result": result}


def _error(message_id, code: int, message: str) -> dict:
    return {"jsonrpc": "2.0", "id": message_id, "error": {"code": code, "message": message}}


def handle(message: dict, link: Link, allow_files: bool = True) -> dict | None:
    """Answer one JSON-RPC message; None for notifications."""
    method = message.get("method")
    message_id = message.get("id")
    notification = "id" not in message
    params = message.get("params") or {}

    if method is None:
        return None if notification else _error(message_id, -32600, "Invalid Request")

    if notification:
        return None  # notifications/initialized, notifications/cancelled, ...

    if method == "initialize":
        asked = params.get("protocolVersion") if isinstance(params, dict) else None
        version = asked if asked in PROTOCOL_VERSIONS else PROTOCOL_FALLBACK
        return _result(message_id, {
            "protocolVersion": version,
            "capabilities": {"tools": {"listChanged": False}},
            "serverInfo": {"name": SERVER_NAME, "version": SERVER_VERSION},
            "instructions": INSTRUCTIONS,
        })
    if method == "ping":
        return _result(message_id, {})
    if method == "tools/list":
        return _result(message_id, {"tools": visible_tools(allow_files)})
    if method == "tools/call":
        if not isinstance(params, dict):
            return _error(message_id, -32602, "Invalid params")
        name = params.get("name")
        if name in FILE_TOOLS and not allow_files:
            return _result(message_id, _content(
                "This agent has no file access, so nexus_run_file is off. Send the "
                "Lua chunk as nexus_run's source instead; it is the same runner.",
                error=True))
        try:
            return _result(message_id, call_tool(name, params.get("arguments"), link))
        except KeyError:
            return _error(message_id, -32602, f"Unknown tool: {name}")
    if method == "resources/list":
        return _result(message_id, {"resources": []})
    if method == "prompts/list":
        return _result(message_id, {"prompts": []})
    return _error(message_id, -32601, f"Method not found: {method}")


def serve(stdin=None, stdout=None, link: Link | None = None,
          allow_files: bool = True) -> None:
    """The stdio loop. Nothing but JSON-RPC may reach stdout."""
    stdin = stdin or sys.stdin
    stdout = stdout or sys.stdout
    link = link or Link.from_env()
    for line in stdin:
        line = line.strip()
        if not line:
            continue
        try:
            message = json.loads(line)
        except json.JSONDecodeError:
            print(json.dumps(_error(None, -32700, "Parse error")), file=stdout, flush=True)
            continue
        if not isinstance(message, dict):
            print(json.dumps(_error(None, -32600, "Invalid Request")), file=stdout, flush=True)
            continue
        answer = handle(message, link, allow_files)
        if answer is not None:
            print(json.dumps(answer), file=stdout, flush=True)


# ------------------------------------------------------------------- CLI ---

def _config_snippet(link: Link) -> str:
    args = [str(Path(__file__).resolve())]
    if link.url:
        args += ["--url", link.url]
    if link.token:
        args += ["--token", "<token>"]
    return json.dumps({"mcpServers": {SERVER_NAME: {
        "command": sys.executable or "python3", "args": args}}}, indent=2)


def main(argv: list | None = None) -> int:
    parser = argparse.ArgumentParser(
        prog="nexus_mcp.py",
        description="MCP server for Nexus Link: run Lua inside Nexus, read and "
                    "write game memory. Speaks MCP on stdio.")
    parser.add_argument("--url", help="Link base URL, e.g. http://127.0.0.1:43128")
    parser.add_argument("--port", type=int, help="Link port; builds the loopback URL")
    parser.add_argument("--token", help="Link bearer token")
    parser.add_argument("--token-file", help="File holding just the token")
    parser.add_argument("--timeout", type=float, help="Seconds to wait for a run")
    parser.add_argument("--no-files", action="store_true",
                        help="Do not offer nexus_run_file: for an agent with no "
                             "filesystem, which runs Lua by passing source")
    parser.add_argument("--check", action="store_true",
                        help="Probe the link, print the result, and exit")
    parser.add_argument("--print-config", action="store_true",
                        help="Print an MCP client config stanza for this setup and exit")
    args = parser.parse_args(argv)

    link = Link.from_env()
    if args.url:
        link = Link(args.url, link.token, link.timeout)
    elif args.port:
        link = Link(f"http://127.0.0.1:{args.port}", link.token, link.timeout)
    token = args.token
    if not token and args.token_file:
        path = Path(args.token_file).expanduser()
        if not path.is_file():
            print(f"token file not found: {path}", file=sys.stderr)
            return 2
        token = path.read_text(encoding="utf-8").strip()
    if token or args.timeout:
        link = Link(link.url, token or link.token, args.timeout or link.timeout)

    if args.print_config:
        print(_config_snippet(link))
        return 0

    if args.check:
        try:
            print(tool_health({}, link))
        except LinkError as error:
            print(error.text(), file=sys.stderr)
            return 1
        return 0

    allow_files = not (args.no_files or os.environ.get("NEXUS_MCP_NO_FILES") == "1")
    serve(link=link, allow_files=allow_files)
    return 0


if __name__ == "__main__":
    sys.exit(main())

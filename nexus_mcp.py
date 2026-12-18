"""Nexus MCP - the agent's half of Nexus Link.

Nexus Link (docs/plans/2026-10-30-nexus-link-agent-server.md) is the loopback
listener inside the patched build: one Lua chunk per ``POST /v1/run``, run with
the full ``gg.*`` environment. That is how an agent reads and writes game
memory without a Lua library, an extension jar or LAN access.

This file is the other end. It is an MCP server (JSON-RPC 2.0, newline
delimited, stdio) with no dependencies, so an MCP client can launch it with the
same ``python3`` that runs the patcher:

    python3 nexus_mcp.py --url http://127.0.0.1:43128 --token <token>

The workhorse is ``nexus_run``: one chunk in, its return value out. Memory
work is ordinary Lua in that chunk -- ``gg.getValues``, ``gg.setValues``,
``gg.searchNumber`` and friends -- because an agent that can write the chunk
does not need a generator for each signature, and a long search is one chunk
the agent can shape (and time out) itself.

Two rules from Link's own ``/v1/rules`` are baked into the wording of errors,
because an agent that guesses them gets it wrong every time:

* ``print`` output is not returned, so return a value instead;
* a ``409`` means a user script is running. Ask the user to stop it. Never
  retry in a loop, and never try to stop a user script yourself.

Configuration, all optional, all overridable by the flags below:

    NEXUS_LINK_URL       http://127.0.0.1:43128   (wins over the port)
    NEXUS_LINK_PORT      43128
    NEXUS_LINK_TOKEN     the bearer token from Nexus > Settings > Nexus Link
    NEXUS_LINK_TLS_FINGERPRINT  SHA-256 fingerprint of the phone's TLS
                         certificate (wireless mode only; required for
                         https:// URLs, see below)
    NEXUS_LINK_TIMEOUT   seconds to wait for a run (default 30)

Wireless (Wi-Fi) mode: when the user enables it in Nexus Link, the phone
serves the same routes over HTTPS on its Wi-Fi address. Point this client
at https://<phone-wi-fi-ip>:<port> and pin the certificate fingerprint
the dialog shows (--tls-fingerprint). Plain http:// to a
non-loopback address is refused — the token would cross the Wi-Fi network
in clear — and an https URL without a pin, or to a public IP literal, is
refused too. Loopback http stays the no-setup local transport.
    NEXUS_LINK_TOKEN_FILE  a file holding just the token (default
                         ~/.nexus-link-token, read only if it exists)
    NEXUS_INSTANCES_FILE a fleet JSON file of named Links (parallel workers)
"""

from __future__ import annotations

import argparse
import hashlib
import hmac
import http.client
import ipaddress
import json
import os
import re
import ssl
import sys
import urllib.error
import urllib.request
from pathlib import Path

SERVER_NAME = "nexus"
SERVER_VERSION = "1.0.0"

# The revisions this server speaks. A client asking for one of them gets it
# echoed back; anything else gets the oldest, which every client understands.
PROTOCOL_VERSIONS = ("2024-11-05", "2025-06-18")
PROTOCOL_FALLBACK = PROTOCOL_VERSIONS[0]

DEFAULT_TIMEOUT = 30.0
MAX_SOURCE = 65536  # LinkServer's body cap; refuse locally instead of a 400
TOKEN_FILE = Path.home() / ".nexus-link-token"
LOOPBACK = {"127.0.0.1", "::1", "[::1]", "localhost"}

# Addresses wireless mode may serve or be dialled at: the user's own
# networks (loopback, RFC1918, link-local, CGNAT/Tailscale space, IPv6
# unique/link-local), never a public literal. Mirrors LinkLan's peer filter.
_PRIVATE_NETS = tuple(ipaddress.ip_network(net) for net in (
    "127.0.0.0/8", "10.0.0.0/8", "172.16.0.0/12", "192.168.0.0/16",
    "169.254.0.0/16", "100.64.0.0/10",
    "::1/128", "fc00::/7", "fe80::/10"))


def normalize_fingerprint(value) -> str:
    """A certificate SHA-256 fingerprint as bare lowercase hex ('' if none)."""
    return re.sub(r"[^0-9a-fA-F]", "", str(value or "")).lower()


def fingerprint_valid(value) -> bool:
    return len(normalize_fingerprint(value)) == 64


def _looks_like_ip(host: str) -> bool:
    try:
        ipaddress.ip_address(host.strip("[]"))
        return True
    except ValueError:
        return False


def _is_private_or_local(host: str) -> bool:
    try:
        address = ipaddress.ip_address(host)
    except ValueError:
        return False
    return any(address in net for net in _PRIVATE_NETS
               if net.version == address.version)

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
    "nexus_run for everything, memory work included: gg.getValues, "
    "gg.setValues and gg.searchNumber are ordinary calls inside the chunk. "
    "One chunk per call, and the chunk's return value is the result; "
    "print() output is dropped, so return a value. If a run reports a script "
    "already running, ask the user to stop it rather than retrying in a loop. "
    "A run has full gg.* access, so keep writes deliberate.")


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
    if status == 429:
        return LinkError(
            "rate-limited",
            "Nexus Link locked this address after too many failed token "
            "attempts.",
            "Wait a minute, then retry once. If you did not cause these "
            "attempts, rotate the token in Nexus > Settings > Nexus Link "
            "> Server.")
    if status == 409 and error == "script-running":
        label = detail.get("script")
        named = f" ({label})" if label else ""
        return LinkError(
            "busy", f"A user script is running in GameGuardian{named}.",
            _both(hint, HINT_BUSY))
    if status == 409:
        return LinkError("stuck", "The previous agent run would not stop.",
                         _both(hint, HINT_STUCK))
    if status == 504:
        return LinkError("timeout", "The Nexus Link run timed out and was interrupted.",
                         "Retry once with a larger timeout_ms, or split the chunk. "
                         "Do not loop.")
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

class _PinnedHTTPSConnection(http.client.HTTPSConnection):
    """HTTPS connection that pins the server certificate by fingerprint.

    The socket is wrapped with hostname/chain verification off, then the
    peer certificate SHA-256 fingerprint is compared (constant time) with
    the configured pin inside connect() -- before urllib sends a single
    request byte. A mismatch therefore leaks neither the token nor the
    chunk, and there is no fallback path: wrong pin, no wire.
    """

    def __init__(self, *args, pin="", **kwargs):
        super().__init__(*args, **kwargs)
        self._pin = pin

    def connect(self):
        super().connect()
        der = self.sock.getpeercert(binary_form=True) if self.sock else None
        seen = hashlib.sha256(der).hexdigest() if der else ""
        if not der or not hmac.compare_digest(seen, self._pin):
            if self.sock is not None:
                try:
                    self.sock.close()
                except OSError:
                    pass
            raise LinkError(
                "tls",
                "Nexus Link's certificate fingerprint does not match the "
                "pinned fingerprint, so nothing was sent.",
                "The phone's certificate may have changed (a new Wi-Fi "
                "address regenerates it), or this is the wrong server. "
                "Copy the fingerprint shown in Nexus > Settings > Nexus "
                "Link > Server (wireless mode) and update "
                "--tls-fingerprint / NEXUS_LINK_TLS_FINGERPRINT.")


class _PinnedHTTPSHandler(urllib.request.HTTPSHandler):
    def __init__(self, context, pin):
        super().__init__(context=context)
        self._pin = pin

    def https_open(self, req):
        def connect(host, **kwargs):
            kwargs.pop("check_hostname", None)
            return _PinnedHTTPSConnection(host, pin=self._pin, **kwargs)

        return self.do_open(connect, req, context=self._context)


class Link:
    """One configured Nexus Link listener."""

    def __init__(self, url: str = "", token: str = "", timeout: float = DEFAULT_TIMEOUT,
                 tls_fingerprint: str = "") -> None:
        self.url = url.rstrip("/")
        self.token = token
        self.timeout = timeout
        self.tls_fingerprint = normalize_fingerprint(tls_fingerprint)
        self.problem = self._validate()
        # Loopback is the whole security model of local mode, and pinned
        # TLS is the whole security model of wireless mode; an env var
        # that points somewhere less safe is a mistake worth naming, not
        # a route to try. Proxies are never consulted either way.
        handlers = [urllib.request.ProxyHandler({})]
        if self.url.lower().startswith("https://"):
            context = ssl.SSLContext(ssl.PROTOCOL_TLS_CLIENT)
            context.check_hostname = False
            context.verify_mode = ssl.CERT_NONE
            context.minimum_version = ssl.TLSVersion.TLSv1_2
            handlers.append(_PinnedHTTPSHandler(context, self.tls_fingerprint))
        self._opener = urllib.request.build_opener(*handlers)

    def _validate(self) -> str:
        if not self.url:
            return f"Nexus Link is not configured. {HINT_UNCONFIGURED}"
        match = re.match(r"^(https?)://(\[[0-9a-fA-F:]+\]|[^/:]+)(?::(\d+))?$",
                         self.url, re.IGNORECASE)
        if not match:
            return (f"{self.url!r} is not an http(s)://host:port address. "
                    "Local mode listens on http://127.0.0.1:<port>; wireless "
                    "(Wi-Fi) mode on https://<phone-wi-fi-ip>:<port>.")
        scheme = match.group(1).lower()
        host = match.group(2).strip("[]").lower()
        if scheme == "http":
            if host in LOOPBACK or host == "[::1]":
                return ""
            return (f"{self.url!r} uses plain http:// to a non-loopback "
                    f"address ({host}), so the token and every run would "
                    "cross the Wi-Fi network in clear and could be read or "
                    "injected by anyone on it. Refusing. Use loopback "
                    "http://127.0.0.1:<port>, or enable Wireless (Wi-Fi) in "
                    "Nexus > Settings > Nexus Link > Server and use "
                    "https://<phone-wi-fi-ip>:<port> with "
                    "--tls-fingerprint <fingerprint>.")
        # https: a pin is mandatory (no unverified-TLS fallback, ever),
        # and a public IP literal is refused outright.
        if not fingerprint_valid(self.tls_fingerprint):
            raw = match.group(2)
            if _looks_like_ip(raw) and not _is_private_or_local(host):
                return (f"{host} is a public address. Wireless mode only "
                        "serves the phone's private Wi-Fi address, so this "
                        "can never be a Nexus Link wireless listener; "
                        "refusing to send a token there.")
            return ("Nexus Link wireless mode requires certificate "
                    "pinning: set --tls-fingerprint (or "
                    "NEXUS_LINK_TLS_FINGERPRINT) to the certificate "
                    "fingerprint shown in Nexus > Settings > Nexus Link > "
                    "Server. Refusing to connect to an unpinned https:// "
                    "address, because any server could be impersonating "
                    "the phone.")
        raw = match.group(2)
        if _looks_like_ip(raw) and not _is_private_or_local(host):
            return (f"{host} is a public address. Wireless mode only "
                    "serves the phone's private Wi-Fi address, so this "
                    "can never be a Nexus Link wireless listener; "
                    "refusing to send a token there.")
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
        pin = os.environ.get("NEXUS_LINK_TLS_FINGERPRINT", "").strip()
        return cls(url=url, token=token, timeout=timeout, tls_fingerprint=pin)

    # -- transport --------------------------------------------------------

    def _short_timeout(self) -> float:
        return self.timeout if self.timeout < 5 else 5.0

    def _request(self, method: str, path: str, body: str | None = None,
                 timeout: float | None = None, extra_headers: dict | None = None) -> tuple:
        if self.problem:
            raise LinkError("unconfigured", self.problem)
        url = self.url + path
        headers = {"Accept": "application/json"}
        if extra_headers:
            headers.update(extra_headers)
        data = None
        if body is not None:
            data = body.encode("utf-8")
            headers["Content-Type"] = "text/plain; charset=utf-8"
        if self.token:
            headers["Authorization"] = f"Bearer {self.token}"
        request = urllib.request.Request(url, data=data, headers=headers, method=method)
        try:
            with self._opener.open(request, timeout=timeout or self.timeout) as response:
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
        status, text = self._request("GET", "/v1/health", timeout=self._short_timeout())
        if status != 200:
            raise _from_status(status, text)
        return json.loads(text)

    def help(self) -> str:
        status, text = self._request("GET", "/v1/help", timeout=self._short_timeout())
        if status != 200:
            raise _from_status(status, text)
        return text

    def rules(self) -> str:
        status, text = self._request("GET", "/v1/rules", timeout=self._short_timeout())
        if status != 200:
            raise _from_status(status, text)
        return text

    @staticmethod
    def _timeout_headers(timeout_ms) -> tuple:
        if timeout_ms is None:
            return {}, None
        try:
            ms = int(timeout_ms)
        except (TypeError, ValueError):
            raise LinkError("bad", "timeout_ms must be an integer number of milliseconds.")
        if ms < 0 or ms > 600000:
            raise LinkError("bad", "timeout_ms must be between 0 and 600000.")
        grace = ms / 1000.0 + 5.0 if ms > 0 else None
        return {"X-Nexus-Timeout-Ms": str(ms)}, grace

    def run(self, source: str, timeout_ms=None, format: str | None = None) -> str:
        """Run one Lua chunk and return its result as the link serialized it."""
        if not source.strip():
            raise LinkError("bad", "The Lua source is empty.")
        if len(source.encode("utf-8")) > MAX_SOURCE:
            raise LinkError(
                "bad",
                f"The chunk is {len(source.encode('utf-8'))} bytes; Nexus Link "
                f"takes at most {MAX_SOURCE}. Split it into several runs.")
        headers, grace = self._timeout_headers(timeout_ms)
        path = "/v1/run?format=json" if format == "json" else "/v1/run"
        status, text = self._request("POST", path, source, timeout=grace,
                                       extra_headers=headers)
        if status != 200:
            raise _from_status(status, text)
        return self._result_text(json.loads(text))

    def run_file(self, path: str, timeout_ms=None) -> str:
        """Run a script file on the device, by device path.

        Only the path crosses the wire: Nexus opens the file itself, so
        compiled/binary chunks and files past the /v1/run body cap run
        exactly as they do from GG's Execute-script dialog.
        """
        if not isinstance(path, str) or not path.strip():
            raise LinkError(
                "bad", "path is required: an absolute script path on the device.")
        if len(path.encode("utf-8")) > MAX_SOURCE:
            raise LinkError("bad", "The device path is implausibly long.")
        headers, grace = self._timeout_headers(timeout_ms)
        status, text = self._request("POST", "/v1/run-file", path.strip(),
                                       timeout=grace, extra_headers=headers)
        if status != 200:
            raise _from_status(status, text)
        return self._result_text(json.loads(text))

    def cancel(self) -> dict:
        """Interrupt the running agent run (never a user script)."""
        return self._json("POST", "/v1/cancel")

    def run_async(self, source: str, kind: str = "run", timeout_ms=None,
                  format: str | None = None) -> dict:
        if not source.strip():
            raise LinkError("bad", "The Lua source is empty.")
        headers, _grace = self._timeout_headers(timeout_ms)
        qs = "kind=" + ("file" if kind == "file" else "run")
        if format == "json":
            qs += "&format=json"
        status, text = self._request("POST", f"/v1/runs?{qs}", source,
                                       timeout=self._short_timeout(),
                                       extra_headers=headers)
        if status != 202:
            raise _from_status(status, text)
        return json.loads(text)

    def run_status(self, job_id: str) -> dict:
        return self._json("GET", f"/v1/runs/{job_id}")

    def run_result(self, job_id: str) -> str:
        status, text = self._request("GET", f"/v1/runs/{job_id}/result",
                                      timeout=self._short_timeout())
        if status == 409:
            detail = {}
            try:
                detail = json.loads(text)
            except ValueError:
                pass
            return f"(not ready: {detail.get('status', 'running')})"
        if status != 200:
            raise _from_status(status, text)
        return self._result_text(json.loads(text))

    def run_cancel(self, job_id: str) -> dict:
        return self._json("DELETE", f"/v1/runs/{job_id}")

    def watch_create(self, spec: dict) -> dict:
        lines = []
        for key in ("address", "module", "offset"):
            if spec.get(key) not in (None, ""):
                lines.append(f"{key}={spec[key]}")
        lines.append(f"type={spec.get('type') or 'w'}")
        lines.append(f"len={spec.get('len') or 4}")
        lines.append(f"backtrace={'true' if spec.get('backtrace') else 'false'}")
        lines.append(f"mode={spec.get('mode') or 'sampled'}")
        status, text = self._request("POST", "/v1/watch", "\n".join(lines))
        try:
            parsed = json.loads(text)
        except ValueError:
            parsed = {}
        if status >= 400:
            watch = parsed.get("watch") if isinstance(parsed, dict) else None
            reason = (watch or {}).get("error") or parsed.get("error") or text
            raise LinkError("unavailable", f"Nexus watch failed: {reason}",
                            "Watchpoints need the pwatch engine on a rooted "
                            "device; see nexus_watch_list for current state.")
        return parsed

    @staticmethod
    def _result_text(answer: dict) -> str:
        result = answer.get("result")
        if result is None:
            return "(the chunk returned nothing)"
        return result if isinstance(result, str) else json.dumps(result)


# ------------------------------------------------------------------- fleet ---

class Fleet:
    """Named Nexus Link instances (primary + workers) for parallel work.

    Each worker is a separate Nexus install (own package, own daemon,
    own Link) — two or more can attach to the same target process, so
    independent searches genuinely run concurrently, one per instance.
    Routing is by the optional ``instance`` argument on the existing
    tools; there is deliberately no new Lua ``nexus.*`` surface and no
    new Link endpoint for this — workers are driven with plain ``gg.*``
    chunks over their existing ``/v1/run``.
    """

    def __init__(self, links: dict) -> None:
        self.links = dict(links)

    def names(self) -> list:
        return list(self.links.keys())

    def default(self) -> Link:
        return next(iter(self.links.values()))

    def get(self, name: str | None) -> Link:
        if not name:
            return self.default()
        link = self.links.get(name)
        if link is None:
            raise LinkError(
                "bad",
                f"Unknown instance {name!r}. Known instances: "
                f"{', '.join(self.names()) or '(none)'}")
        return link


def load_fleet(path: str) -> Fleet:
    """Fleet registry from a JSON file: a list of
    {"name", "url", "token"|"tokenFile"} entries (or a name->entry map)."""
    data = json.loads(Path(path).expanduser().read_text(encoding="utf-8"))
    entries = data.get("instances") if isinstance(data, dict) else data
    if isinstance(entries, dict):
        entries = [dict(v, name=k) for k, v in entries.items()]
    links = {}
    for entry in entries or []:
        name = str(entry.get("name") or "primary")
        token = str(entry.get("token") or "").strip()
        token_file = entry.get("tokenFile") or entry.get("token_file")
        if not token and token_file:
            token_path = Path(token_file).expanduser()
            if token_path.is_file():
                token = token_path.read_text(encoding="utf-8").strip()
        pin = (entry.get("tlsFingerprint") or entry.get("tls_fingerprint")
               or entry.get("fingerprint") or "")
        links[name] = Link(str(entry.get("url") or ""), token,
                           tls_fingerprint=str(pin))
    if not links:
        raise LinkError("unconfigured",
                        f"No instances found in fleet file {path!r}.")
    return Fleet(links)


# ------------------------------------------------------------------ tools ---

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
    if health.get("wireless"):
        lines.append("Wireless mode: encrypted HTTPS to the phone's Wi-Fi "
                     "address, certificate pinned by fingerprint"
                     + (f" ({health.get('fingerprint')})." if health.get("fingerprint") else "."))
    return "\n".join(lines)


def tool_help(args: dict, link: Link) -> str:
    return link.help()


def tool_rules(args: dict, link: Link) -> str:
    return link.rules()


def tool_run(args: dict, link: Link) -> str:
    source = args.get("source")
    if not isinstance(source, str) or not source.strip():
        raise LinkError("bad", "source is required: the Lua chunk to run.")
    return link.run(source, timeout_ms=args.get("timeout_ms"),
                    format=args.get("format"))


def tool_run_file(args: dict, link: Link) -> str:
    raw = args.get("path")
    if not isinstance(raw, str) or not raw.strip():
        raise LinkError(
            "bad", "path is required: an absolute script path on the device.")
    # Deliberately no local read: the path is the device's, and Nexus loads
    # the file itself. A path that does not exist there comes back as the
    # run's error, which is clearer than a local ENOENT about the wrong disk.
    return link.run_file(raw.strip())


def tool_cancel(args: dict, link: Link) -> str:
    answer = link.cancel()
    if answer.get("interrupted"):
        return "Interrupted the running agent run."
    return f"Nothing interrupted: {answer.get('reason', 'idle')}."


def tool_run_async(args: dict, link: Link) -> str:
    source = args.get("source")
    if not isinstance(source, str) or not source.strip():
        raise LinkError("bad", "source is required: the Lua chunk to run.")
    answer = link.run_async(source, kind=args.get("kind") or "run",
                            timeout_ms=args.get("timeout_ms"),
                            format=args.get("format"))
    return json.dumps(answer)


def _job_id(args: dict) -> str:
    job_id = args.get("id")
    if not isinstance(job_id, str) or not job_id.strip():
        raise LinkError("bad", "id is required: the job id from nexus_run_async.")
    return job_id.strip()


def tool_run_status(args: dict, link: Link) -> str:
    return json.dumps(link.run_status(_job_id(args)))


def tool_run_result(args: dict, link: Link) -> str:
    return link.run_result(_job_id(args))


def tool_run_cancel(args: dict, link: Link) -> str:
    return json.dumps(link.run_cancel(_job_id(args)))


def tool_watch_set(args: dict, link: Link) -> str:
    answer = link.watch_create(args)
    return json.dumps(answer.get("watch", answer))


def tool_watch_list(args: dict, link: Link) -> str:
    return json.dumps(link._json("GET", "/v1/watch"))


def tool_watch_events(args: dict, link: Link) -> str:
    watch_id = args.get("id")
    if watch_id is None:
        raise LinkError("bad", "id is required: the watch id from nexus_watch_set.")
    since = args.get("since") or 0
    return json.dumps(link._json("GET", f"/v1/watch/{watch_id}/events?since={since}"))


def tool_watch_clear(args: dict, link: Link) -> str:
    watch_id = args.get("id")
    if watch_id is None:
        raise LinkError("bad", "id is required: the watch id from nexus_watch_set.")
    return json.dumps(link._json("DELETE", f"/v1/watch/{watch_id}"))


# The tool that runs a file by path. It is filtered only when the operator
# passes --no-files (the old contract for agents with no filesystem): the
# path is still a file the agent must be able to name, and everything it can
# do is expressible as inline Lua through nexus_run, which is why this is a
# filter and not a second server.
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
                "timeout_ms": {"type": "integer",
                               "description": "Server-side deadline in ms; "
                                              "0/absent means no deadline."},
                "format": {"type": "string", "enum": ["lua", "json"],
                           "description": "json returns the chunk's value as a "
                                          "JSON document instead of gg's text rendering."},
            },
            "required": ["source"],
        },
    },
    {
        "name": "nexus_run_file",
        "description": (
            "Run a script file on the device by absolute device path (e.g. "
            "/sdcard/Download/probe.lua). Same contract as nexus_run, but "
            "Nexus loads the file itself -- compiled/binary chunks and files "
            "past the nexus_run size cap included -- which suits iterating "
            "on a script that lives on the device."),
        "inputSchema": {
            "type": "object",
            "properties": {
                "path": {"type": "string",
                         "description": "Absolute path to a script file on the device."},
            },
            "required": ["path"],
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
    {
        "name": "nexus_cancel",
        "description": ("Interrupt the currently running agent run and report "
                        "whether one was interrupted. Never stops a user script."),
        "inputSchema": {"type": "object", "properties": {}},
    },
    {
        "name": "nexus_run_async",
        "description": ("Queue one Lua chunk as a job and return its id immediately. "
                        "Poll nexus_run_status / nexus_run_result. kind=file runs a "
                        "device path given as source."),
        "inputSchema": {
            "type": "object",
            "properties": {
                "source": {"type": "string", "description": "Lua source (or device path when kind=file)."},
                "kind": {"type": "string", "enum": ["run", "file"]},
                "timeout_ms": {"type": "integer"},
                "format": {"type": "string", "enum": ["lua", "json"]},
            },
            "required": ["source"],
        },
    },
    {
        "name": "nexus_run_status",
        "description": "Status of an async job: queued/running/ok/error/timeout/interrupted.",
        "inputSchema": {"type": "object",
                        "properties": {"id": {"type": "string"}},
                        "required": ["id"]},
    },
    {
        "name": "nexus_run_result",
        "description": "Result of a finished async job; says not-ready while it runs.",
        "inputSchema": {"type": "object",
                        "properties": {"id": {"type": "string"}},
                        "required": ["id"]},
    },
    {
        "name": "nexus_run_cancel",
        "description": "Cancel one async job (queued jobs are dropped; running jobs are interrupted).",
        "inputSchema": {"type": "object",
                        "properties": {"id": {"type": "string"}},
                        "required": ["id"]},
    },
    {
        "name": "nexus_watch_set",
        "description": ("Install a hardware watchpoint on the attached process "
                        "(address hex, or module+offset). Needs the pwatch engine "
                        "on a rooted device; otherwise reports engine-unavailable."),
        "inputSchema": {
            "type": "object",
            "properties": {
                "address": {"type": "string", "description": "Hex address, e.g. 0x7c00000000."},
                "module": {"type": "string", "description": "Module name, e.g. libfoo.so (with offset)."},
                "offset": {"type": "string", "description": "Hex offset within module."},
                "type": {"type": "string", "enum": ["r", "w", "rw", "x"], "default": "w"},
                "len": {"type": "integer", "enum": [1, 2, 4, 8], "default": 4},
                "backtrace": {"type": "boolean", "default": False},
                "mode": {"type": "string", "enum": ["count", "sampled", "full"],
                         "default": "sampled"},
            },
        },
    },
    {
        "name": "nexus_watch_list",
        "description": "List watchpoints with status, hits and lost counts.",
        "inputSchema": {"type": "object", "properties": {}},
    },
    {
        "name": "nexus_watch_events",
        "description": "Watchpoint hit events since a stored-events cursor.",
        "inputSchema": {"type": "object",
                        "properties": {"id": {"type": "integer"},
                                       "since": {"type": "integer", "default": 0}},
                        "required": ["id"]},
    },
    {
        "name": "nexus_watch_clear",
        "description": "Remove one watchpoint by id.",
        "inputSchema": {"type": "object",
                        "properties": {"id": {"type": "integer"}},
                        "required": ["id"]},
    },
]

# Every tool may be routed to a fleet instance by name. Optional, so
# single-instance deployments (and their schemas' required lists) are
# unchanged; unknown names fail with the known list.
for _tool in TOOLS:
    _tool["inputSchema"]["properties"]["instance"] = {
        "type": "string",
        "description": "Fleet instance name (primary/worker); default is "
                       "the first entry in the instances file."}


HANDLERS = {
    "nexus_run": tool_run,
    "nexus_run_file": tool_run_file,
    "nexus_target": tool_target,
    "nexus_health": tool_health,
    "nexus_help": tool_help,
    "nexus_rules": tool_rules,
    "nexus_cancel": tool_cancel,
    "nexus_run_async": tool_run_async,
    "nexus_run_status": tool_run_status,
    "nexus_run_result": tool_run_result,
    "nexus_run_cancel": tool_run_cancel,
    "nexus_watch_set": tool_watch_set,
    "nexus_watch_list": tool_watch_list,
    "nexus_watch_events": tool_watch_events,
    "nexus_watch_clear": tool_watch_clear,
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


def handle(message: dict, link: Link, allow_files: bool = True,
           fleet: Fleet | None = None) -> dict | None:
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
        if name == "nexus_run_async" and not allow_files and \
                isinstance(params.get("arguments"), dict) and \
                params["arguments"].get("kind") == "file":
            return _result(message_id, _content(
                "This agent has no file access, so nexus_run_async with "
                "kind=file is off. Send the Lua chunk as source instead.",
                error=True))
        if name in FILE_TOOLS and not allow_files:
            return _result(message_id, _content(
                "This agent has no file access, so nexus_run_file is off. Send the "
                "Lua chunk as nexus_run's source instead; it is the same runner.",
                error=True))
        arguments = params.get("arguments")
        target = link
        if fleet is not None:
            wanted = arguments.get("instance") if isinstance(arguments, dict) else None
            try:
                target = fleet.get(wanted)
            except LinkError as error:
                return _result(message_id, _content(error.text(), error=True))
            if isinstance(arguments, dict) and "instance" in arguments:
                arguments = {k: v for k, v in arguments.items() if k != "instance"}
        try:
            return _result(message_id, call_tool(name, arguments, target))
        except KeyError:
            return _error(message_id, -32602, f"Unknown tool: {name}")
    if method == "resources/list":
        return _result(message_id, {"resources": []})
    if method == "prompts/list":
        return _result(message_id, {"prompts": []})
    return _error(message_id, -32601, f"Method not found: {method}")


def serve(stdin=None, stdout=None, link: Link | None = None,
          allow_files: bool = True, fleet: Fleet | None = None) -> None:
    """The stdio loop. Nothing but JSON-RPC may reach stdout."""
    stdin = stdin or sys.stdin
    stdout = stdout or sys.stdout
    if fleet is not None:
        link = fleet.default()
    else:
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
        answer = handle(message, link, allow_files, fleet=fleet)
        if answer is not None:
            print(json.dumps(answer), file=stdout, flush=True)


# ------------------------------------------------------------------- CLI ---

def _config_snippet(link: Link) -> str:
    args = [str(Path(__file__).resolve())]
    if link.url:
        args += ["--url", link.url]
    if link.token:
        args += ["--token", "<token>"]
    if link.tls_fingerprint:
        # A fingerprint is not a secret; it is what lets the client prove
        # it is talking to this phone, so it belongs in the stanza.
        args += ["--tls-fingerprint", link.tls_fingerprint]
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
    parser.add_argument("--tls-fingerprint",
                        help="SHA-256 fingerprint of the phone's TLS "
                             "certificate (required for wireless https:// URLs)")
    parser.add_argument("--token-file", help="File holding just the token")
    parser.add_argument("--timeout", type=float, help="Seconds to wait for a run")
    parser.add_argument("--instances-file",
                        help="Fleet registry JSON (named Links for parallel "
                             "workers); env NEXUS_INSTANCES_FILE")
    parser.add_argument("--no-files", action="store_true",
                        help="Do not offer nexus_run_file (running a script "
                             "file by device path)")
    parser.add_argument("--check", action="store_true",
                        help="Probe the link, print the result, and exit")
    parser.add_argument("--print-config", action="store_true",
                        help="Print an MCP client config stanza for this setup and exit")
    args = parser.parse_args(argv)

    link = Link.from_env()
    if args.url:
        link = Link(args.url, link.token, link.timeout, link.tls_fingerprint)
    elif args.port:
        link = Link(f"http://127.0.0.1:{args.port}", link.token, link.timeout,
                    link.tls_fingerprint)
    token = args.token
    if not token and args.token_file:
        path = Path(args.token_file).expanduser()
        if not path.is_file():
            print(f"token file not found: {path}", file=sys.stderr)
            return 2
        token = path.read_text(encoding="utf-8").strip()
    if token or args.timeout or args.tls_fingerprint:
        link = Link(link.url, token or link.token, args.timeout or link.timeout,
                    args.tls_fingerprint or link.tls_fingerprint)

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
    fleet = None
    instances_file = (args.instances_file
                        or os.environ.get("NEXUS_INSTANCES_FILE", "")
                        or (str(Path.home() / ".nexus-instances.json")
                            if (Path.home() / ".nexus-instances.json").is_file() else ""))
    if instances_file:
        try:
            fleet = load_fleet(instances_file)
        except (OSError, ValueError, LinkError) as error:
            print(f"instances file not usable: {error}", file=sys.stderr)
            return 2
        if args.check:
            for name in fleet.names():
                try:
                    print(f"{name}: {tool_health({}, fleet.get(name))}")
                except LinkError as error:
                    print(f"{name}: {error.text()}", file=sys.stderr)
                    return 1
            return 0
    serve(link=link, allow_files=allow_files, fleet=fleet)
    return 0


if __name__ == "__main__":
    sys.exit(main())

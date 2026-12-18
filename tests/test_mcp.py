"""Nexus MCP against a stand-in for Nexus Link.

The MCP server is the only piece of the agent path that can be tested without a
device, so the tests treat a fake loopback listener as the contract: what goes
over the wire, what comes back, and what the agent is told when it does not.

The wording matters as much as the plumbing. A 409 that does not say "ask the
user to stop it" invites a retry loop, which is exactly the failure the rules
in /v1/rules exist to prevent.
"""

import io
import json
import socket
import ssl
import sys
import threading
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

import nexus_mcp as mcp                                        # noqa: E402


class FakeLink(BaseHTTPRequestHandler):
    """The four routes, with the failures the agent has to handle."""

    protocol_version = "HTTP/1.1"

    def log_message(self, *args):  # keep pytest's output clean
        pass

    def _send(self, status, body, content_type="application/json"):
        payload = body.encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", content_type + "; charset=utf-8")
        self.send_header("Content-Length", str(len(payload)))
        self.end_headers()
        self.wfile.write(payload)

    def _record(self, body=""):
        self.server.requests.append({
            "method": self.command,
            "path": self.path,
            "auth": self.headers.get("Authorization"),
            "body": body,
        })

    def store(self):
        if not hasattr(self.server, "jobs"):
            self.server.jobs = {}
            self.server.job_seq = 0
            self.server.watches = {}
            self.server.watch_seq = 0
        return self.server

    def do_DELETE(self):
        self.store()
        self._record()
        path = self.path.split("?")[0]
        if path.startswith("/v1/runs/"):
            job_id = path[len("/v1/runs/"):]
            job = self.server.jobs.get(job_id)
            if job is None:
                self._send(404, json.dumps({"error": "unknown-run"}))
            else:
                job["status"] = "cancelled"
                self._send(200, json.dumps({"ok": True, "id": job_id, "status": "cancelled"}))
            return
        if path.startswith("/v1/watch/"):
            watch_id = path[len("/v1/watch/"):]
            self.server.watches.pop(watch_id, None)
            self._send(200, json.dumps({"ok": True, "cleared": True}))
            return
        self._send(404, json.dumps({"error": "not found"}))

    def do_GET(self):
        self.store()
        self._record()
        if self.path == "/v1/health":
            self._send(200, json.dumps({"ok": True, "link": "nexus", "version": 1,
                                        "help": "/v1/help", "rules": "/v1/rules",
                                        "auth": "bearer"}))
        elif self.path == "/v1/help" and self.headers.get("Authorization") == "Bearer tok":
            self._send(200, "Nexus Link v1\nPOST /v1/run", "text/plain")
        elif self.path == "/v1/rules" and self.headers.get("Authorization") == "Bearer tok":
            self._send(200, "1. One command per request.", "text/plain")
        elif self.path.split("?")[0] == "/v1/runs" and self.headers.get("Authorization") == "Bearer tok":
            runs = [dict(j) for j in self.server.jobs.values()]
            self._send(200, json.dumps({"ok": True, "runs": runs}))
        elif self.path.split("?")[0].startswith("/v1/runs/") and self.headers.get("Authorization") == "Bearer tok":
            rest = self.path.split("?")[0][len("/v1/runs/"):]
            if rest.endswith("/result"):
                job = self.server.jobs.get(rest[:-len("/result")])
                if job is None:
                    self._send(404, json.dumps({"error": "unknown-run"}))
                else:
                    self._send(200, json.dumps({"ok": True, "result": "42", "ms": 5}))
            else:
                job = self.server.jobs.get(rest)
                if job is None:
                    self._send(404, json.dumps({"error": "unknown-run"}))
                else:
                    self._send(200, json.dumps({"ok": True, **job}))
        elif self.path.split("?")[0] == "/v1/watch" and self.headers.get("Authorization") == "Bearer tok":
            self._send(200, json.dumps({"ok": True, "watches": list(self.server.watches.values())}))
        elif self.path.split("?")[0].startswith("/v1/watch/") and self.headers.get("Authorization") == "Bearer tok":
            rest = self.path.split("?")[0][len("/v1/watch/"):]
            if rest.endswith("/events"):
                self._send(200, json.dumps({"ok": True, "events": [], "cursor": 0, "hits": 0, "lost": 0, "status": "running"}))
            else:
                watch = self.server.watches.get(rest)
                if watch is None:
                    self._send(404, json.dumps({"error": "unknown-watch"}))
                else:
                    self._send(200, json.dumps({"ok": True, "watch": watch}))
        else:
            self._send(401, json.dumps({"ok": False, "error": "token-required"}))

    def do_POST(self):
        length = int(self.headers.get("Content-Length") or 0)
        body = self.rfile.read(length).decode("utf-8") if length else ""
        self._record(body)
        self.store()
        bare = self.path.split("?")[0]
        if bare == "/v1/cancel":
            if self.headers.get("Authorization") != "Bearer tok":
                self._send(401, json.dumps({"ok": False, "error": "token-required"}))
            else:
                self._send(200, json.dumps({"ok": True, "interrupted": True}))
            return
        if bare == "/v1/runs":
            if self.headers.get("Authorization") != "Bearer tok":
                self._send(401, json.dumps({"ok": False, "error": "token-required"}))
                return
            self.server.job_seq += 1
            job_id = f"run-{self.server.job_seq}"
            self.server.jobs[job_id] = {"id": job_id, "status": "ok", "kind": "run", "ms": 5}
            self._send(202, json.dumps({"ok": True, "id": job_id, "status": "queued"}))
            return
        if bare == "/v1/watch":
            if self.headers.get("Authorization") != "Bearer tok":
                self._send(401, json.dumps({"ok": False, "error": "token-required"}))
                return
            self.server.watch_seq += 1
            watch = {"id": self.server.watch_seq, "status": "running", "type": "w", "len": 4}
            self.server.watches[str(self.server.watch_seq)] = watch
            self._send(201, json.dumps({"ok": True, "watch": watch}))
            return
        if bare not in ("/v1/run", "/v1/run-file"):
            self._send(404, json.dumps({"error": "not found"}))
            return
        if self.headers.get("Authorization") != "Bearer tok":
            self._send(401, json.dumps({"ok": False, "error": "token-required",
                                        "hint": "Send Authorization: Bearer <token>."}))
        elif "raise" in body:
            self._send(500, json.dumps({"ok": False, "error": "attempt to index a nil value"}))
        elif "busy" in body:
            self._send(409, json.dumps({
                "error": "script-running", "script": "/sdcard/x.lua",
                "hint": "Ask the user to stop the running script, then retry."}))
        elif "stuck" in body:
            self._send(409, json.dumps({"error": "stuck", "hint": "Stop it from GameGuardian."}))
        elif "nothing" in body:
            self._send(200, json.dumps({"ok": True, "ms": 3}))
        else:
            self._send(200, json.dumps({"ok": True, "result": "42", "ms": 12}))


@pytest.fixture
def link():
    server = ThreadingHTTPServer(("127.0.0.1", 0), FakeLink)
    server.requests = []
    threading.Thread(target=server.serve_forever, daemon=True).start()
    client = mcp.Link(f"http://127.0.0.1:{server.server_address[1]}", "tok")
    client.requests = server.requests  # what the fake actually received
    try:
        yield client
    finally:
        server.shutdown()
        server.server_close()


def _call(link, name, **arguments):
    result = mcp.call_tool(name, arguments, link)
    return result["content"][0]["text"], result["isError"]


def _last(link):
    assert link.requests, "the server made no request"
    return link.requests[-1]


# ------------------------------------------------------------- protocol ---

def test_initialize_echoes_the_clients_protocol_version(link):
    answer = mcp.handle({"jsonrpc": "2.0", "id": 1, "method": "initialize",
                         "params": {"protocolVersion": "2025-06-18"}}, link)
    result = answer["result"]
    assert result["protocolVersion"] == "2025-06-18"
    assert result["serverInfo"]["name"] == "nexus"
    assert "tools" in result["capabilities"]
    assert "return a value" in result["instructions"]


def test_initialize_falls_back_on_an_unknown_version(link):
    answer = mcp.handle({"jsonrpc": "2.0", "id": 1, "method": "initialize",
                         "params": {"protocolVersion": "1999-01-01"}}, link)
    assert answer["result"]["protocolVersion"] == mcp.PROTOCOL_FALLBACK


def test_notifications_get_no_answer(link):
    assert mcp.handle({"jsonrpc": "2.0", "method": "notifications/initialized"}, link) is None


def test_unknown_method_is_a_jsonrpc_error(link):
    answer = mcp.handle({"jsonrpc": "2.0", "id": 7, "method": "tools/delete"}, link)
    assert answer["error"]["code"] == -32601


def test_tools_list_is_complete_and_described(link):
    tools = mcp.handle({"jsonrpc": "2.0", "id": 2, "method": "tools/list"}, link)["result"]["tools"]
    assert {tool["name"] for tool in tools} == set(mcp.HANDLERS)
    for tool in tools:
        assert tool["description"].strip(), tool["name"]
        assert tool["inputSchema"]["type"] == "object"


def test_every_schema_requires_what_its_handler_needs(link):
    tools = {tool["name"]: tool for tool in mcp.TOOLS}
    assert tools["nexus_run"]["inputSchema"]["required"] == ["source"]
    assert tools["nexus_run_file"]["inputSchema"]["required"] == ["path"]
    assert set(tools["nexus_health"]["inputSchema"]["properties"]) == {"instance"}


def test_unknown_tool_is_an_invalid_params_error(link):
    answer = mcp.handle({"jsonrpc": "2.0", "id": 3, "method": "tools/call",
                         "params": {"name": "nexus_nope", "arguments": {}}}, link)
    assert answer["error"]["code"] == -32602


def test_stdio_loop_answers_requests_and_ignores_noise(link):
    stdin = io.StringIO("\n".join([
        json.dumps({"jsonrpc": "2.0", "method": "notifications/initialized"}),
        "{not json",
        json.dumps({"jsonrpc": "2.0", "id": 5, "method": "ping"}),
    ]) + "\n")
    stdout = io.StringIO()
    mcp.serve(stdin=stdin, stdout=stdout, link=link)
    lines = [json.loads(line) for line in stdout.getvalue().splitlines()]
    assert lines[0]["error"]["code"] == -32700
    assert lines[1]["result"] == {}
    assert len(lines) == 2, "a notification must not produce a reply"


# ---------------------------------------------------------------- running ---

def test_run_posts_the_chunk_as_text_with_the_token(link):
    text, failed = _call(link, "nexus_run", source="return 6 * 7")
    assert not failed and text == "42"
    request = _last(link)
    assert request["method"] == "POST"
    assert request["path"] == "/v1/run"
    assert request["body"] == "return 6 * 7"
    assert request["auth"] == "Bearer tok"


def test_run_says_so_when_the_chunk_returns_nothing(link):
    text, failed = _call(link, "nexus_run", source="print('nothing')")
    assert not failed
    assert "returned nothing" in text


def test_a_running_user_script_tells_the_agent_to_ask(link):
    text, failed = _call(link, "nexus_run", source="return busy")
    assert failed
    assert "/sdcard/x.lua" in text
    assert "retry in a loop" in text


def test_a_stuck_run_is_not_a_retry(link):
    text, failed = _call(link, "nexus_run", source="return stuck")
    assert failed
    assert "GameGuardian" in text


def test_a_bad_token_names_the_dialog_it_lives_in(link):
    text, failed = _call(mcp.Link(link.url, "wrong"), "nexus_run", source="return 1")
    assert failed
    assert "Nexus > Settings > Nexus Link > Server" in text


def test_a_lua_error_comes_back_as_the_error_text(link):
    text, failed = _call(link, "nexus_run", source="return raise")
    assert failed
    assert "attempt to index a nil value" in text


def test_an_empty_chunk_never_reaches_the_wire(link):
    text, failed = _call(link, "nexus_run", source="   ")
    assert failed and "source is required" in text
    assert link.requests == []


def test_an_oversized_chunk_is_refused_before_the_request(link):
    text, failed = _call(link, "nexus_run", source="x" * (mcp.MAX_SOURCE + 1))
    assert failed and "65536" in text
    assert link.requests == []


def test_run_file_sends_the_device_path_not_the_source(link):
    """Nexus loads the file itself, so only the path crosses the wire -- a
    path that exists nowhere on this machine still goes out."""
    text, failed = _call(link, "nexus_run_file", path="/sdcard/Download/probe.lua")
    assert not failed and text == "42"
    request = _last(link)
    assert request["method"] == "POST"
    assert request["path"] == "/v1/run-file"
    assert request["body"] == "/sdcard/Download/probe.lua"


def test_run_file_rejects_an_empty_path(link):
    text, failed = _call(link, "nexus_run_file", path="   ")
    assert failed and "device" in text
    assert link.requests == []


# ------------------------------------------------------------ script only ---

def test_there_are_no_memory_tools(link):
    """Memory work is Lua in nexus_run; per-call generators stay removed."""
    names = {tool["name"] for tool in mcp.TOOLS}
    assert not any(name.startswith("nexus_memory") for name in names)
    assert names == set(mcp.HANDLERS)
    answer = mcp.handle({"jsonrpc": "2.0", "id": 9, "method": "tools/call",
                         "params": {"name": "nexus_memory_read",
                                    "arguments": {"address": "0x1000"}}}, link)
    assert answer["error"]["code"] == -32602
    assert link.requests == [], "a removed tool must not reach the wire"


def test_target_asks_for_package_and_info(link):
    _call(link, "nexus_target")
    body = _last(link)["body"]
    assert "gg.getTargetPackage()" in body and "gg.getTargetInfo()" in body


# ------------------------------------------------------------ connection ---

def test_health_needs_no_token(link):
    text, failed = _call(mcp.Link(link.url), "nexus_health")
    assert not failed
    assert "version 1" in text
    assert "NEXUS_LINK_TOKEN" in text, "a tokenless client is told what is missing"
    assert _last(link)["auth"] is None


def test_help_and_rules_are_fetched_as_text(link):
    assert "POST /v1/run" in _call(link, "nexus_help")[0]
    assert "One command" in _call(link, "nexus_rules")[0]


def test_an_unconfigured_link_explains_the_variables(link):
    text, failed = _call(mcp.Link(), "nexus_health")
    assert failed
    assert "NEXUS_LINK_URL" in text and "NEXUS_LINK_TOKEN" in text


def test_a_non_loopback_url_is_refused_locally(link):
    text, failed = _call(mcp.Link("http://192.168.1.9:43128", "tok"), "nexus_health")
    assert failed and "loopback" in text
    assert link.requests == []


def test_a_dead_port_says_the_link_is_off(link):
    probe = socket.socket()
    probe.bind(("127.0.0.1", 0))
    port = probe.getsockname()[1]
    probe.close()
    text, failed = _call(mcp.Link(f"http://127.0.0.1:{port}", "tok", timeout=2.0),
                         "nexus_run", source="return 1")
    assert failed
    assert "turn it on" in text


def test_env_configuration_builds_the_loopback_url(monkeypatch):
    monkeypatch.setenv("NEXUS_LINK_PORT", "43128")
    monkeypatch.delenv("NEXUS_LINK_URL", raising=False)
    monkeypatch.setenv("NEXUS_LINK_TOKEN", "abc")
    built = mcp.Link.from_env()
    assert built.url == "http://127.0.0.1:43128"
    assert built.token == "abc"
    assert built.problem == ""


def test_the_config_stanza_never_embeds_the_token(link):
    snippet = mcp._config_snippet(link)
    assert "<token>" in snippet
    assert '"tok"' not in snippet


def test_check_mode_reports_the_health_line(link, capsys):
    assert mcp.main(["--url", link.url, "--token", "tok", "--check"]) == 0
    assert "Nexus Link is up" in capsys.readouterr().out


def test_check_mode_fails_loudly_when_the_link_is_off(capsys):
    assert mcp.main(["--url", "http://127.0.0.1:1", "--check"]) == 1
    assert "Nexus Link" in capsys.readouterr().err


# ------------------------------------------------- agents with no filesystem ---

def test_a_code_only_agent_is_not_offered_file_tools(link):
    tools = mcp.visible_tools(False)
    names = {tool["name"] for tool in tools}
    assert "nexus_run_file" not in names
    assert "nexus_run" in names, "the code path is the one that must stay"
    assert names == set(mcp.HANDLERS) - mcp.FILE_TOOLS


def test_a_code_only_agent_still_lists_a_full_schema(link):
    answer = mcp.handle({"jsonrpc": "2.0", "id": 1, "method": "tools/list"}, link,
                        allow_files=False)
    for tool in answer["result"]["tools"]:
        assert tool["description"].strip()
        assert tool["inputSchema"]["type"] == "object"


def test_calling_a_hidden_tool_says_what_to_do_instead(link):
    answer = mcp.handle({"jsonrpc": "2.0", "id": 2, "method": "tools/call",
                         "params": {"name": "nexus_run_file",
                                    "arguments": {"path": "/sdcard/x.lua"}}},
                        link, allow_files=False)
    text = answer["result"]["content"][0]["text"]
    assert answer["result"]["isError"]
    assert "nexus_run" in text and "no file access" in text
    assert link.requests == [], "a refused tool must not reach the link"


def test_the_code_path_needs_no_filesystem(link):
    text, failed = _call(link, "nexus_run", source="return gg.VERSION")
    assert not failed and text == "42"
    assert _last(link)["body"] == "return gg.VERSION"


def test_no_files_mode_is_a_cli_flag_and_an_env_var(monkeypatch, capsys):
    monkeypatch.setenv("NEXUS_MCP_NO_FILES", "1")
    seen = {}
    monkeypatch.setattr(mcp, "serve", lambda **kw: seen.update(kw))
    assert mcp.main([]) == 0
    assert seen["allow_files"] is False
    seen.clear()
    monkeypatch.delenv("NEXUS_MCP_NO_FILES")
    assert mcp.main(["--no-files"]) == 0
    assert seen["allow_files"] is False
    seen.clear()
    assert mcp.main([]) == 0
    assert seen["allow_files"] is True


def test_cancel_tool_reports_the_interrupt(link):
    text, failed = _call(link, "nexus_cancel")
    assert not failed, text
    assert "Interrupted" in text
    assert _last(link)["path"] == "/v1/cancel"


def test_async_job_round_trip(link):
    text, failed = _call(link, "nexus_run_async", source="return 42")
    assert not failed, text
    job_id = json.loads(text)["id"]
    assert job_id.startswith("run-")
    status, failed = _call(link, "nexus_run_status", id=job_id)
    assert not failed and '"ok"' in status, status
    result, failed = _call(link, "nexus_run_result", id=job_id)
    assert not failed and result == "42", result
    cancelled, failed = _call(link, "nexus_run_cancel", id=job_id)
    assert not failed and "cancelled" in cancelled, cancelled


def test_watch_tools_round_trip(link):
    text, failed = _call(link, "nexus_watch_set", address="0x1000", type="w", len=4)
    assert not failed, text
    watch = json.loads(text)
    assert watch["status"] == "running" and watch["id"] == 1
    listed, failed = _call(link, "nexus_watch_list")
    assert not failed and '"running"' in listed, listed
    events, failed = _call(link, "nexus_watch_events", id=1, since=0)
    assert not failed and '"events"' in events, events
    cleared, failed = _call(link, "nexus_watch_clear", id=1)
    assert not failed and "cleared" in cleared, cleared


def test_run_accepts_timeout_ms_and_format(link):
    text, failed = _call(link, "nexus_run", source="return 1",
                         timeout_ms=5000, format="json")
    assert not failed, text
    req = _last(link)
    assert req["path"] == "/v1/run?format=json", req


def test_fleet_routing_sends_calls_to_the_named_instance(tmp_path):
    """Two fake Links: a call with instance=w2 must land on w2's server,
    the default (no instance) on the primary, and an unknown name fails
    with the known list. Routing rides the existing tools — no new
    Lua/Link API for parallel search."""
    servers = []
    links = {}
    for name in ("primary", "w2"):
        server = ThreadingHTTPServer(("127.0.0.1", 0), FakeLink)
        server.requests = []
        threading.Thread(target=server.serve_forever, daemon=True).start()
        servers.append(server)
        links[name] = mcp.Link(f"http://127.0.0.1:{server.server_address[1]}", "tok")
    try:
        fleet = mcp.Fleet(links)
        def call(arguments):
            msg = {"jsonrpc": "2.0", "id": 9, "method": "tools/call",
                   "params": {"name": "nexus_run", "arguments": arguments}}
            answer = mcp.handle(msg, links["primary"], fleet=fleet)
            return answer["result"]["content"][0]["text"], answer["result"].get("isError", False)

        text, failed = call({"source": "return 1", "instance": "w2"})
        assert not failed, text
        assert servers[1].requests and servers[1].requests[-1]["path"] == "/v1/run"
        assert not servers[0].requests or servers[0].requests[-1]["path"] != "/v1/run"
        text, failed = call({"source": "return 2"})
        assert not failed, text
        assert servers[0].requests[-1]["path"] == "/v1/run"
        text, failed = call({"source": "return 3", "instance": "nope"})
        assert failed and "primary" in text and "w2" in text, text
    finally:
        for server in servers:
            server.shutdown()
            server.server_close()


def test_load_fleet_from_file(tmp_path):
    path = tmp_path / "fleet.json"
    path.write_text(json.dumps({"instances": [
        {"name": "primary", "url": "http://127.0.0.1:43128", "token": "t1"},
        {"name": "w2", "url": "http://127.0.0.1:43129", "tokenFile": str(tmp_path / "tok")},
    ]}), encoding="utf-8")
    (tmp_path / "tok").write_text("t2\n", encoding="utf-8")
    fleet = mcp.load_fleet(str(path))
    assert fleet.names() == ["primary", "w2"]
    assert fleet.get("w2").token == "t2"


# ------------------------------------------------------------ wireless ---

# A throwaway self-signed certificate for the pinned-TLS tests below.
# Test-only key material; the fingerprint is computed from this exact
# certificate, so the pin tests exercise the real comparison.
TEST_CERT = """-----BEGIN CERTIFICATE-----
MIIDHDCCAgSgAwIBAgIUH8LmMaM8Nxvv+h7I4coEXxsdh8QwDQYJKoZIhvcNAQEL
BQAwFTETMBEGA1UEAwwKTmV4dXMgTGluazAeFw0yNjEyMTgwMDUwMzRaFw0zNjEy
MTUwMDUwMzRaMBUxEzARBgNVBAMMCk5leHVzIExpbmswggEiMA0GCSqGSIb3DQEB
AQUAA4IBDwAwggEKAoIBAQCa5dpPGXniKMgnB+22U3qrcPeBVew43o/bP4RPyhdL
4gVTNE5NytMa9xyqlxNAx1x+Gj98HIQlALzy8dUuVIJV7UMY/aF0avis764HLXnR
RhuCnxnmeBIeEsH3zwMXMlfHJfTz+FCrTQYBBW/tUkmFy3i475CPdLkZzAqy7DGh
qCtBVh5lkPct0jT8wVrswJ7wQ0/6y93eGn7izmGD0H3DjfHcaIqZgIqx5H/41ktx
NkGILeJKc6Wi5chL1ZD0grjdOho/VPVif+juUhEiPa4zmQW4XL2kTItHRgupGYCM
BUTAytPHgauHzMF83mECnqze+9/Y15LBUDNkrGHcr1CXAgMBAAGjZDBiMB0GA1Ud
DgQWBBQgydUkPHe9Uv14oO0ScH6AssQwFDAfBgNVHSMEGDAWgBQgydUkPHe9Uv14
oO0ScH6AssQwFDAPBgNVHRMBAf8EBTADAQH/MA8GA1UdEQQIMAaHBH8AAAEwDQYJ
KoZIhvcNAQELBQADggEBAEy4lLpWUT/IeAYLLr0ymKvTv8vivhgXkbOQVqi5jeGn
hMMkOydIWJVZogS5TgAQmeesH6iA1h0ZZ2AoARzdeVa2vGLPrhs/E7euH42Bqd5H
7jrbTLWklD8P1gb4cNYRyUYZXLJBDnXtkbf6pnAnZvqOA2HDgtIUdP/23NcXvH2y
8y6fgR5Bspha2ephJeLKEo6UyLiSceYlavLWt0h/u6fO61pdCC+Jx1tntf1pxskM
5oqVxfsh17haZATEbFrTLE5kiZsoD0wFm3R179bB5M/8zmoqUdmZ9F76KxiOCiBX
SdonaZEaC98bzRxzbL+iczG2F0jxW87mlhQXPHGIr1o=
-----END CERTIFICATE-----"""
TEST_KEY = """-----BEGIN PRIVATE KEY-----
MIIEvQIBADANBgkqhkiG9w0BAQEFAASCBKcwggSjAgEAAoIBAQCa5dpPGXniKMgn
B+22U3qrcPeBVew43o/bP4RPyhdL4gVTNE5NytMa9xyqlxNAx1x+Gj98HIQlALzy
8dUuVIJV7UMY/aF0avis764HLXnRRhuCnxnmeBIeEsH3zwMXMlfHJfTz+FCrTQYB
BW/tUkmFy3i475CPdLkZzAqy7DGhqCtBVh5lkPct0jT8wVrswJ7wQ0/6y93eGn7i
zmGD0H3DjfHcaIqZgIqx5H/41ktxNkGILeJKc6Wi5chL1ZD0grjdOho/VPVif+ju
UhEiPa4zmQW4XL2kTItHRgupGYCMBUTAytPHgauHzMF83mECnqze+9/Y15LBUDNk
rGHcr1CXAgMBAAECggEABHy1GsZ/p+QLjEnoAnifnJjMqrP9AFa+LxlDcXZGv32A
Lv1caVd/TxAqheyTc7RywvpqrWM8FsBTOOx1gv6Suf+CCpbKVw+EPapBzdZs6XmQ
8XM/clQ3HiTn9pBKJCFitpOsaWbfm17DVkM8j1DrbVNMH3tdIjK86/jjtHQwKeEk
MApUpnBpMmqzkmx3RNHAmpfjYSsekocH8rdpkDCykyEB2jlF93gFyMaSazdvmhuQ
EgPUK1oWxJWFJjJ/rEj9tgc1ZFkl3AiXB/JWdlJMim13quXh6bnL6AnD8V/tb3mD
6Hcdi7dRJHuf0U91wmVwl6rAjiHk8XUJ7OLqFzRVRQKBgQDYQekp8jds9gQmmpUg
Pv7FTOPJbm05BhF4SuK10nZKi80i1JfQ1nCDozeuOzgFZu72oNW0pEzW2NcvokCT
3AtA50+/Ni3EjUXp3gi2c1F146h0OIF5Big71Gwys+PenyhVJEaS2ddpKVNS/wKY
MQvAL5gORJEu6E589Uhnor4TiwKBgQC3XTTm3Mn7GuUMaVB54byIwMUiN57uhBTT
7SkN2ElxmzBk4LGeWyrTxtKvHU8lIevYRsJ6NzVJinCHTkXrqZp2ALa4rUCDZmRl
Vlr2rO6qbTMZxthCchZWFAhwO66/VZNTzXYpN/t0OHrf1hN3H3yKxkRNhAh8nIgq
0KJYdz0opQKBgCCnkzWqRYRGgcnyfaIo4P+Z5Kt96TA7IlgvtpwN856+DXO89k+q
kcLO2pGMj6EBMgQ7tQlZ5eBrTdL7hRTOnURnqTsOS0rqqivuQxKJxzst7Tnfbm1/
6INgSBY/46CyF70DhUSXcFeIzfQyXYntngCfLy64W9PhcDieMRi1Ek6RAoGBAIS2
13VI1IAEhUeoafDta5HnREdxznx/6LtC6fX1V6L8WdiJsMUW4zaIrzDDm+caWCMf
g98FWnIx2yRziLP6+6rw9U9RRmJUl9Go4QmtPMjpZJUBkMD25ifDNCBXcjFV9N4w
1Zcbx8nknzqnLUuI5JFk00bvi1z1xrCGdRpmo0NpAoGAOreFDfN2gEL1qy3P1j0I
n4CW6SaC2nN5sRqr+NvhfCq4gMS7dBAfaX/mobDWtuRw9ohn1Ct//rThyt3QS15e
JHYDMqhDDhqTIIY3U1YPQ9tMJBemyTIv0h+eA3kEt8bqxOob6u7s+NzHP7mucCCH
w6MWe517IDM/vLsmELuOtR4=
-----END PRIVATE KEY-----"""
TEST_FINGERPRINT = "1A:06:50:EC:32:1C:E9:C8:31:9E:B2:89:67:E5:0B:F6:7E:A0:82:2E:E3:C2:54:34:64:E8:C1:22:65:77:F6:E0"


@pytest.fixture
def tls_link(tmp_path):
    cert = tmp_path / "cert.pem"
    key = tmp_path / "key.pem"
    cert.write_text(TEST_CERT)
    key.write_text(TEST_KEY)
    server = ThreadingHTTPServer(("127.0.0.1", 0), FakeLink)
    server.requests = []
    context = ssl.SSLContext(ssl.PROTOCOL_TLS_SERVER)
    context.load_cert_chain(str(cert), str(key))
    server.socket = context.wrap_socket(server.socket, server_side=True)
    threading.Thread(target=server.serve_forever, daemon=True).start()
    client = mcp.Link(f"https://127.0.0.1:{server.server_address[1]}", "tok",
                      tls_fingerprint=TEST_FINGERPRINT)
    client.requests = server.requests
    try:
        yield client
    finally:
        server.shutdown()
        server.server_close()


def test_pinned_https_run_sends_the_token_inside_tls(tls_link):
    assert tls_link.problem == ""
    text, failed = _call(tls_link, "nexus_run", source="return 6 * 7")
    assert not failed and text == "42"
    assert _last(tls_link)["auth"] == "Bearer tok"


def test_a_wrong_fingerprint_sends_nothing(tls_link):
    wrong = mcp.Link(tls_link.url, "tok", tls_fingerprint="00" * 32)
    text, failed = _call(wrong, "nexus_run", source="return 1")
    assert failed and "fingerprint" in text
    assert tls_link.requests == [], "a pin mismatch must not reach the wire"


def test_https_without_a_pin_is_refused_before_any_connection(tls_link):
    unpinned = mcp.Link(tls_link.url, "tok")
    assert "pinning" in unpinned.problem
    text, failed = _call(unpinned, "nexus_health")
    assert failed
    assert tls_link.requests == []


def test_https_to_a_public_address_is_refused_even_with_a_pin():
    public = mcp.Link("https://8.8.8.8:43128", "tok",
                      tls_fingerprint=TEST_FINGERPRINT)
    assert "public" in public.problem


def test_plain_http_to_a_lan_address_points_at_wireless_mode():
    refused = mcp.Link("http://192.168.1.9:43128", "tok")
    assert "https://" in refused.problem and "--tls-fingerprint" in refused.problem


def test_the_fingerprint_comes_from_the_environment(monkeypatch):
    monkeypatch.setenv("NEXUS_LINK_URL", "https://192.168.1.9:43128")
    monkeypatch.setenv("NEXUS_LINK_TOKEN", "tok")
    monkeypatch.setenv("NEXUS_LINK_TLS_FINGERPRINT", TEST_FINGERPRINT)
    built = mcp.Link.from_env()
    assert built.tls_fingerprint == mcp.normalize_fingerprint(TEST_FINGERPRINT)
    assert built.problem == ""


def test_check_mode_accepts_a_pinned_https_link(tls_link, capsys):
    rc = mcp.main(["--url", tls_link.url, "--token", "tok",
                   "--tls-fingerprint", TEST_FINGERPRINT, "--check"])
    assert rc == 0
    assert "Nexus Link is up" in capsys.readouterr().out


def test_a_fleet_entry_can_carry_the_fingerprint(tmp_path):
    path = tmp_path / "fleet.json"
    path.write_text(json.dumps({"instances": [
        {"name": "remote", "url": "https://192.168.1.9:43128", "token": "t",
         "tlsFingerprint": TEST_FINGERPRINT},
    ]}))
    fleet = mcp.load_fleet(str(path))
    assert fleet.get("remote").tls_fingerprint == \
        mcp.normalize_fingerprint(TEST_FINGERPRINT)
    assert fleet.get("remote").problem == ""

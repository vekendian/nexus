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

    def do_GET(self):
        self._record()
        if self.path == "/v1/health":
            self._send(200, json.dumps({"ok": True, "link": "nexus", "version": 1,
                                        "help": "/v1/help", "rules": "/v1/rules",
                                        "auth": "bearer"}))
        elif self.path == "/v1/help" and self.headers.get("Authorization") == "Bearer tok":
            self._send(200, "Nexus Link v1\nPOST /v1/run", "text/plain")
        elif self.path == "/v1/rules" and self.headers.get("Authorization") == "Bearer tok":
            self._send(200, "1. One command per request.", "text/plain")
        else:
            self._send(401, json.dumps({"ok": False, "error": "token-required"}))

    def do_POST(self):
        length = int(self.headers.get("Content-Length") or 0)
        body = self.rfile.read(length).decode("utf-8") if length else ""
        self._record(body)
        if self.path != "/v1/run":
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
    assert tools["nexus_memory_write"]["inputSchema"]["required"] == ["address", "value"]
    assert tools["nexus_health"]["inputSchema"]["properties"] == {}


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


def test_run_file_reads_from_disk(link, tmp_path):
    script = tmp_path / "probe.lua"
    script.write_text("return 6 * 7", encoding="utf-8")
    text, failed = _call(link, "nexus_run_file", path=str(script))
    assert not failed and text == "42"
    assert _last(link)["body"] == "return 6 * 7"


def test_run_file_missing_is_a_clear_error(link, tmp_path):
    text, failed = _call(link, "nexus_run_file", path=str(tmp_path / "nope.lua"))
    assert failed and "not a file" in text


# --------------------------------------------------------------- memory ---

def test_memory_read_builds_one_getvalues_table(link):
    _call(link, "nexus_memory_read", address="0x1000", type="dword", count=3)
    body = _last(link)["body"]
    assert "gg.getValues" in body
    assert "{address = 0x1000, flags = gg.TYPE_DWORD}" in body
    assert "{address = 0x1004, flags = gg.TYPE_DWORD}" in body, "dword steps by 4"
    assert "{address = 0x1008, flags = gg.TYPE_DWORD}" in body


def test_memory_read_accepts_decimal_and_bare_hex_addresses(link):
    _call(link, "nexus_memory_read", address=4096, type="byte")
    assert "address = 0x1000" in _last(link)["body"]
    _call(link, "nexus_memory_read", address="7f001000", type="byte")
    assert "address = 0x7f001000" in _last(link)["body"]


def test_memory_read_rejects_a_non_address(link):
    text, failed = _call(link, "nexus_memory_read", address="the health bar")
    assert failed and "0x hex" in text
    assert link.requests == []


def test_memory_write_keeps_numbers_unquoted(link):
    _call(link, "nexus_memory_write", address="0x1000", type="dword", value=999)
    assert "value = 999" in _last(link)["body"]


def test_memory_write_quotes_text_and_escapes_it(link):
    _call(link, "nexus_memory_write", address="0x1000", type="byte", value="it's")
    assert r"value = 'it\'s'" in _last(link)["body"]


def test_memory_write_keeps_big_qwords_exact(link):
    big = 2 ** 60 + 7
    _call(link, "nexus_memory_write", address="0x1000", type="qword", value=big)
    assert f"value = '{big}'" in _last(link)["body"], \
        "a double would round this; gg takes the digits as a string"


def test_memory_search_expands_the_game_preset(link):
    _call(link, "nexus_memory_search", value="1337", type="dword", limit=10)
    body = _last(link)["body"]
    assert "gg.clearResults()" in body
    assert "gg.REGION_ANONYMOUS" in body and "gg.REGION_JAVA_HEAP" in body
    assert "gg.REGION_STACK" not in body, "the game preset is not every region"
    assert "gg.searchNumber('1337', gg.TYPE_DWORD, false)" in body
    assert "gg.getResults(10)" in body


def test_memory_search_takes_an_explicit_region_list(link):
    _call(link, "nexus_memory_search", value="1~99", ranges="anonymous, code_app")
    assert "gg.REGION_ANONYMOUS | gg.REGION_CODE_APP" in _last(link)["body"]


def test_memory_search_names_an_unknown_region(link):
    text, failed = _call(link, "nexus_memory_search", value="1", ranges="heap")
    assert failed and "heap" in text
    assert link.requests == []


def test_memory_search_rejects_an_unknown_type(link):
    text, failed = _call(link, "nexus_memory_search", value="1", type="quad")
    assert failed and "dword" in text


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

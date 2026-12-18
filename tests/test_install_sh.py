"""install-mcp.sh, run the way an agent would run it.

The installer is the part of the agent path that has to work with nobody
watching: no prompts, a useful exit code, and a config that names the shim in
absolute terms. These tests shell out to it and read the files it leaves, which
is the only honest way to check a shell script.
"""

import json
import os
import shutil
import subprocess
import sys
from pathlib import Path

import pytest

ROOT = Path(__file__).resolve().parent.parent
SCRIPT = ROOT / "install-mcp.sh"

pytestmark = pytest.mark.skipif(
    shutil.which("bash") is None or not SCRIPT.is_file(),
    reason="bash or install-mcp.sh not available")


def run(*args, home=None, expect=0):
    env = dict(os.environ)
    if home is not None:
        env["HOME"] = str(home)
    done = subprocess.run(["bash", str(SCRIPT), *args], capture_output=True,
                          text=True, env=env, cwd=str(ROOT))
    assert done.returncode == expect, done.stderr + done.stdout
    return done


@pytest.fixture()
def prefix(tmp_path):
    return tmp_path / "prefix"


def test_a_local_checkout_installs_without_arguments(prefix):
    run("--from", str(ROOT), "--prefix", str(prefix), "--client", "json",
        "--url", "http://127.0.0.1:43128", "--token", "tok")
    assert (prefix / "nexus_mcp.py").is_file()
    shim = prefix / "bin" / "nexus-mcp"
    assert shim.is_file() and os.access(shim, os.X_OK)
    assert str(prefix / "nexus_mcp.py") in shim.read_text()


def test_the_client_entry_names_the_shim_and_only_the_connection(prefix):
    run("--from", str(ROOT), "--prefix", str(prefix), "--client", "json",
        "--url", "http://127.0.0.1:43128", "--token", "tok")
    entry = json.loads((prefix / "mcp.json").read_text())["mcpServers"]["nexus-mcp"]
    assert entry["command"] == str(prefix / "bin" / "nexus-mcp")
    assert entry["args"] == ["--url", "http://127.0.0.1:43128",
                             "--token", "tok"]


def test_the_no_files_flag_is_baked_into_the_config(prefix):
    run("--from", str(ROOT), "--prefix", str(prefix), "--client", "json",
        "--url", "http://127.0.0.1:43128", "--token", "tok", "--no-files")
    entry = json.loads((prefix / "mcp.json").read_text())["mcpServers"]["nexus-mcp"]
    assert entry["args"][-1] == "--no-files"


def test_the_printed_install_prompt_is_remote_and_one_line():
    out = run("--print-prompt", "--url", "http://127.0.0.1:43128", "--token", "tok")
    line = out.stdout.strip()
    assert "\n" not in line
    assert line.startswith("Install and verify the Nexus Link MCP server from its remote installer")
    assert "curl -fsSL https://raw.githubusercontent.com/vekendian/nexus/main/install-mcp.sh" in line
    assert "--from-url https://raw.githubusercontent.com/vekendian/nexus/main/nexus_mcp.py" in line
    assert "--token tok" in line and line.endswith("--check")


def test_the_printed_usage_prompt_carries_no_token():
    out = run("--print-usage-prompt", "--url", "http://127.0.0.1:43128")
    line = out.stdout.strip()
    assert "nexus_run" in line and "nexus_run_async" in line
    assert "never retry in a loop" in line
    assert "--token" not in line and "do not print it" in line


def test_a_second_run_is_a_no_op(prefix):
    args = ("--from", str(ROOT), "--prefix", str(prefix), "--client", "json",
            "--url", "http://127.0.0.1:43128", "--token", "tok")
    run(*args)
    first = (prefix / "mcp.json").read_text()
    run(*args)
    assert (prefix / "mcp.json").read_text() == first


def test_merging_keeps_the_other_servers_and_the_other_keys(tmp_path, prefix):
    home = tmp_path / "home"
    target = home / ".config" / "Claude" / "claude_desktop_config.json"
    target.parent.mkdir(parents=True)
    target.write_text(json.dumps({"mcpServers": {"other": {"command": "x"}},
                                  "theme": "dark"}))
    run("--from", str(ROOT), "--prefix", str(prefix), "--client", "claude",
        "--token", "tok", home=home)
    data = json.loads(target.read_text())
    assert sorted(data["mcpServers"]) == ["nexus-mcp", "other"]
    assert data["theme"] == "dark"


def test_uninstall_removes_our_entry_and_leaves_the_rest(tmp_path, prefix):
    home = tmp_path / "home"
    target = home / ".config" / "Claude" / "claude_desktop_config.json"
    target.parent.mkdir(parents=True)
    target.write_text(json.dumps({"mcpServers": {"other": {"command": "x"}},
                                  "theme": "dark"}))
    run("--from", str(ROOT), "--prefix", str(prefix), "--client", "claude",
        "--token", "tok", home=home)
    run("--prefix", str(prefix), "--client", "claude", "--uninstall", home=home)
    data = json.loads(target.read_text())
    assert sorted(data["mcpServers"]) == ["other"]
    assert not prefix.exists()


def test_print_config_writes_nothing(prefix):
    done = run("--from", str(ROOT), "--prefix", str(prefix), "--token", "tok",
               "--client", "json", "--print-config")
    block = json.loads(done.stdout)["mcpServers"]["nexus-mcp"]
    assert block["args"][-1] == "tok"
    assert not prefix.exists()


def test_json_summary_is_parseable_and_says_where_things_went(prefix):
    done = run("--from", str(ROOT), "--prefix", str(prefix), "--client", "json",
               "--token", "tok", "--json")
    summary = json.loads(done.stdout)
    assert summary["ok"] is True
    assert summary["prefix"] == str(prefix)
    assert summary["config"] == str(prefix / "mcp.json")
    assert len(summary["sha256"]) == 64


def test_a_relative_prefix_is_resolved_before_it_reaches_the_config(tmp_path):
    run("--from", str(ROOT), "--prefix", "relprefix", "--client", "json",
        "--token", "tok")
    try:
        entry = json.loads((ROOT / "relprefix" / "mcp.json").read_text())
        command = entry["mcpServers"]["nexus-mcp"]["command"]
        assert command.startswith("/"), command
    finally:
        shutil.rmtree(ROOT / "relprefix", ignore_errors=True)


def test_a_repo_url_is_cloned(tmp_path, prefix):
    if shutil.which("git") is None:
        pytest.skip("git not available")
    repo = tmp_path / "remote"
    repo.mkdir()
    (repo / "nexus_mcp.py").write_text((ROOT / "nexus_mcp.py").read_text())
    subprocess.run(["git", "init", "-q", str(repo)], check=True)
    subprocess.run(["git", "-C", str(repo), "add", "-A"], check=True)
    subprocess.run(["git", "-C", str(repo), "-c", "user.email=a@b",
                    "-c", "user.name=t", "commit", "-qm", "init"], check=True)
    run("--repo", f"file://{repo}", "--prefix", str(prefix), "--client", "json",
        "--token", "tok")
    assert (prefix / "nexus_mcp.py").read_text() == (ROOT / "nexus_mcp.py").read_text()


def test_a_missing_source_fails_with_its_own_exit_code(tmp_path, prefix):
    done = run("--from", str(tmp_path), "--prefix", str(prefix), expect=3)
    assert "nexus_mcp.py" in done.stderr


def test_check_reports_the_live_link(tmp_path, prefix):
    from test_mcp import FakeLink
    from http.server import ThreadingHTTPServer
    import threading

    server = ThreadingHTTPServer(("127.0.0.1", 0), FakeLink)
    server.requests = []
    threading.Thread(target=server.serve_forever, daemon=True).start()
    try:
        url = f"http://127.0.0.1:{server.server_address[1]}"
        done = run("--from", str(ROOT), "--prefix", str(prefix), "--client", "json",
                   "--url", url, "--token", "tok", "--check", "--json")
        summary = json.loads(done.stdout)
        assert summary["check"] == "ok", summary
        assert url in summary["check_output"]
    finally:
        server.shutdown()
        server.server_close()


def test_check_fails_loudly_when_the_link_is_off(prefix):
    done = run("--from", str(ROOT), "--prefix", str(prefix), "--client", "json",
               "--url", "http://127.0.0.1:1", "--token", "tok", "--check",
               "--json", expect=5)
    summary = json.loads(done.stdout)
    assert summary["ok"] is False
    assert summary["check"] == "failed"


def test_a_tls_fingerprint_is_baked_into_the_config(prefix):
    fp = "ab" * 32
    run("--from", str(ROOT), "--prefix", str(prefix), "--client", "json",
        "--url", "https://192.168.1.9:43128", "--token", "tok",
        "--tls-fingerprint", fp)
    entry = json.loads((prefix / "mcp.json").read_text())["mcpServers"]["nexus-mcp"]
    assert entry["args"] == ["--url", "https://192.168.1.9:43128",
                             "--token", "tok",
                             "--tls-fingerprint", fp]


def test_a_malformed_tls_fingerprint_is_refused(prefix):
    done = run("--from", str(ROOT), "--prefix", str(prefix), "--client", "json",
               "--url", "https://192.168.1.9:43128", "--token", "tok",
               "--tls-fingerprint", "not-a-fingerprint", expect=2)
    assert "SHA-256 fingerprint" in done.stderr

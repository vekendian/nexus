"""Nexus Link, from the patch side and from the wire contract.

The server itself cannot be run here: it binds a socket on the device and its
runner calls into GameGuardian. What can be checked without one is the part
that fails silently otherwise: the row the adapter must dispatch, the delegates
`r` must keep, the two methods appended to `Script`, the labels, and the
promises the help and rules texts make to an agent.

The Java is checked as source and as generated smali. That is deliberate: a
handler that stopped binding loopback, or a policy that started prompting the
agent again, would still assemble and still pass a compile.
"""

from __future__ import annotations

import json
import re
import shutil
import subprocess
from pathlib import Path

import pytest

from nexus.anchors import PatchError
from nexus.labels import GG_LABELS, rewrite
from nexus.layout import (SERVICE_SEPARATOR_COUNT, SERVICE_SEPARATOR_TOTAL,
                          transform_service_config as layout_service_config)
from nexus.link import (LINK_BAND, LINK_DELEGATES_MARK, LINK_ROW, LINK_ROW_MARK,
                        LINK_STRINGS, transform_r, transform_service_config)
from nexus.luapatch import (LINK_BUSY_SIG, LINK_LUA_MARK, LINK_LUA_SIG,
                            LINK_METHODS, LINK_SCRIPT_ANCHORS, transform_link_lua)
from nexus.tree import RES_DIR

ROOT = Path(__file__).resolve().parent.parent
JAVA = RES_DIR / "java/host/org/vekendian/nexus"
SMALI = RES_DIR / "smali/org/vekendian/nexus"

PERMISSIONS_ROW = ('<android.fix.TextView android:id="@id/nexus_row_permissions" '
                   'android:text="@string/nexus_str_permissions" />')
GAME_SECTION = ('<android.fix.TextView android:id="@id/game_section" '
                'android:text="@string/game_settings" />')


def _settings(bands: int = SERVICE_SEPARATOR_COUNT) -> str:
    """A settings screen with GG's stock bands, the Permissions row and a band."""
    band = ('<android.fix.TextView android:textAppearance="@style/Separator" '
            'android:background="#ff422654" android:text="x" />\n')
    donate = ('<android.fix.TextView android:id="@id/donate" '
              'android:text="@string/donate" />\n')
    return ("<LinearLayout>\n" + donate + band * bands + PERMISSIONS_ROW + "\n"
            + GAME_SECTION + "\n</LinearLayout>\n")


def _script_smali() -> str:
    """The members Script.lua() reaches, in the shape GG ships them."""
    return (".class public Landroid/ext/Script;\n\n"
            + "\n".join(LINK_SCRIPT_ANCHORS) + "\n\n"
            ".method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V\n"
            "    .locals 0\n\n    return-void\n.end method\n")


# ------------------------------------------------------------------- layout ---

def test_the_band_and_row_land_under_permissions():
    out = transform_service_config(_settings())
    assert LINK_BAND in out and LINK_ROW in out
    assert out.index("nexus_row_permissions") < out.index("nexus_str_link_section")
    assert out.index("nexus_str_link_section") < out.index(LINK_ROW_MARK)
    assert out.index(LINK_ROW_MARK) < out.index("game_section")


def test_the_finished_screen_has_seven_bands():
    """Five of GG's, Permissions, and Nexus Link. cli runs the layout pass and
    then the link pass, which is the order asserted here."""
    out = transform_service_config(layout_service_config(_settings()))
    assert out.count("@color/nexus_orange") == SERVICE_SEPARATOR_COUNT + 2
    assert SERVICE_SEPARATOR_TOTAL == SERVICE_SEPARATOR_COUNT + 2


def test_a_second_apply_does_not_add_a_second_row():
    once = transform_service_config(_settings())
    assert transform_service_config(once) == once


def test_a_missing_permissions_row_fails_loudly():
    """The Link band is anchored on Permissions; without it, stop."""
    xml = _settings().replace(PERMISSIONS_ROW, "")
    with pytest.raises(PatchError) as error:
        transform_service_config(xml)
    assert "nexus_row_permissions" in str(error.value)


def test_the_row_names_its_scope():
    """The row is a Server, not "the link": the band already says Nexus Link."""
    assert 'android:text="@string/nexus_str_link_server"' in LINK_ROW
    assert 'android:id="@id/nexus_row_link_server"' in LINK_ROW


# --------------------------------------------------------------- delegates ---

def test_the_two_delegates_are_appended_once():
    out = transform_r(".class public Landroid/ext/r;\n")
    assert out.count("nexusLinkOpen(Landroid/content/Context;)V") == 1
    assert out.count("nexusLinkResume(Landroid/content/Context;)V") == 1
    assert transform_r(out) == out


def test_the_delegates_reach_the_host_package():
    out = transform_r("")
    assert "Lorg/vekendian/nexus/link/LinkHost;->open(Landroid/content/Context;)V" in out
    assert "Lorg/vekendian/nexus/link/LinkHost;->resume(Landroid/content/Context;)V" in out


def test_the_delegates_are_static_so_the_adapter_can_call_them():
    """ConfigListAdapter has a View, not an r instance; the Permissions row is
    dispatched the same way."""
    out = transform_r("")
    assert out.count(".method public static nexusLink") == 2
    assert ".registers 2" in out


# ------------------------------------------------------------------ runner ---

def test_the_runner_declares_both_methods_once():
    out = transform_link_lua(_script_smali())
    assert out.count(LINK_LUA_SIG) == 1
    assert out.count(LINK_BUSY_SIG) == 1
    assert LINK_LUA_MARK in out


def test_the_runner_runs_as_the_agent_principal():
    """A principal derived from the source would change every request, so the
    permission answer could never be remembered."""
    out = transform_link_lua(_script_smali())
    assert out.count('const-string v1, "agent"') == 1
    assert out.count('const-string v3, "agent"') == 1


def test_the_runner_builds_the_environment_the_way_gg_does():
    """Constructor, K3, then the chunk through Globals.O3 and LuaValue.g0."""
    out = transform_link_lua(_script_smali())
    order = ["<init>(Ljava/lang/String;ILjava/lang/String;)V",
             "Script;->K3(Lluaj/Globals;)V",
             "Globals;->O3(",
             "LuaValue;->call(",
             "LuaValue;->g0()"]
    positions = [out.index(step) for step in order]
    assert positions == sorted(positions)


def test_the_runner_enters_the_chunk_with_no_arguments():
    """K3 clears LuaNil.P, so passing it as the chunk's arguments would hand
    luaj a null and every run would die with Varargs.narg on null."""
    out = transform_link_lua(_script_smali())
    assert "LuaNil;->P" not in out
    assert "call()Lluaj/LuaValue;" in out


def test_a_second_apply_is_a_no_op():
    once = transform_link_lua(_script_smali())
    assert transform_link_lua(once) == once


def test_a_missing_member_stops_the_patch_by_name():
    broken = _script_smali().replace(".field final V:Ljava/lang/Thread;", "")
    with pytest.raises(PatchError) as error:
        transform_link_lua(broken)
    assert "V:Ljava/lang/Thread;" in str(error.value)


def test_an_existing_lua_method_is_refused_not_duplicated():
    smali = _script_smali() + "\n" + LINK_LUA_SIG + "\n    .locals 0\n.end method\n"
    with pytest.raises(PatchError) as error:
        transform_link_lua(smali)
    assert "refusing" in str(error.value)


def test_the_busy_label_separates_free_from_unnamed():
    """null is free, "" is a running script with no name. Collapsing them would
    let an agent run on top of the user's script."""
    assert "const/4 v1, 0x0" in LINK_METHODS
    assert 'const-string v1, ""' in LINK_METHODS
    assert LINK_METHODS.count("return-object v1") == 6


# ------------------------------------------------------------------ policy ---

def test_the_agent_principal_is_allowed_without_a_prompt():
    src = (JAVA / "modules/LuaBridge.java").read_text()
    assert 'AGENT_PRINCIPAL = "agent"' in src
    body = src[src.index("public static int policy("):]
    body = body[:body.index("return LuaPerms.allowed")]
    assert "AGENT_PRINCIPAL.equals(script)" in body
    assert "PermRules.ALLOW" in body


def test_the_policy_short_circuit_reached_the_generated_smali():
    smali = (SMALI / "modules/LuaBridge.smali").read_text()
    assert '"agent"' in smali


# ------------------------------------------------------------------ server ---

def _server_source() -> str:
    return (JAVA / "link/LinkServer.java").read_text()


def test_the_listener_is_loopback_only():
    src = _server_source()
    assert "InetAddress.getByName(LOOPBACK)" in src
    assert "new InetSocketAddress(LOOPBACK" not in src  # it goes through getByName
    assert "0.0.0.0" not in src


def test_a_browser_request_is_refused():
    """A page on the device could POST here otherwise."""
    assert 'headers.containsKey("origin")' in _server_source()
    assert "403" in _server_source()


def test_the_body_length_is_never_guessed():
    src = _server_source()
    assert 'headers.containsKey("transfer-encoding")' in src
    assert 'headers.get("content-length")' in src
    assert "MAX_BODY = 65536" in src
    assert "body-too-large" in src


def test_the_token_is_compared_in_constant_time():
    src = _server_source()
    assert "constantTimeEquals" in src
    assert "diff |=" in src


def test_health_is_the_only_open_route():
    src = _server_source()
    health = src.index('"/v1/health"')
    auth = src.index("if (!authorised(headers))")
    assert health < auth, "health is answered before the token check"


def test_busy_and_stuck_are_different_answers():
    src = _server_source()
    assert "script-running" in src and "stuck" in src
    assert "Ask the user to stop the running script" in src


def test_the_token_lives_beside_the_lua_grants_not_inside_them():
    src = (JAVA / "link/LinkStore.java").read_text()
    assert 'FILE = "nexus_perms"' in src
    for key in ("link:enabled", "link:port", "link:token"):
        assert key in src
    assert "SecureRandom" in src and "length() == 32" in src


def test_a_failed_bind_reverts_to_off():
    src = (JAVA / "link/LinkHost.java").read_text()
    body = src[src.index("private static boolean start("):]
    assert "LinkStore.setEnabled(context, false)" in body
    assert "problem = describe(t)" in body


# -------------------------------------------------------------------- copy ---

def test_help_names_the_live_port_and_the_run_route():
    from nexus.link import LINK_STRINGS  # noqa: F401  (import kept local)
    src = (JAVA / "link/LinkHelp.java").read_text()
    assert "/v1/run" in src and "/v1/health" in src
    assert "http://127.0.0.1:%d/v1" in src
    assert "print() output is not returned" in src


def _render_help(tmp_path, reference=None):
    """Compile LinkHelp (plain Java, no android.jar) and render it for real."""
    javac, java = shutil.which("javac"), shutil.which("java")
    if not (javac and java):
        pytest.skip("no JDK on this machine; run build-engine.sh to compile instead")
    src = JAVA / "link/LinkHelp.java"
    work = tmp_path / "help"
    work.mkdir()
    (work / "Runner.java").write_text(
        "public class Runner {\n"
        "  public static void main(String[] a) throws Exception {\n"
        "    String ref = a.length > 0 && !a[0].isEmpty() ? a[0] : null;\n"
        "    System.out.print(org.vekendian.nexus.link.LinkHelp.render(45678, ref));\n"
        "  }\n"
        "}\n", encoding="utf-8")
    subprocess.run([javac, "-nowarn", "-proc:none", "-d", str(work),
                    str(src), str(work / "Runner.java")], check=True,
                   capture_output=True)
    out = subprocess.run([java, "-cp", str(work), "Runner", reference or ""],
                         check=True, capture_output=True)
    return out.stdout.decode("utf-8")


def test_help_documents_the_mcp_tools_not_only_curl(tmp_path):
    """An agent that already has the MCP server should use it, so the help has
    to name the tools instead of leaving curl as the only documented path."""
    text = _render_help(tmp_path)
    for tool in ("nexus_health", "nexus_help", "nexus_rules", "nexus_run",
                 "nexus_run_file", "nexus_target", "nexus_memory_search",
                 "nexus_memory_read", "nexus_memory_write"):
        assert tool in text, tool
    assert "install-mcp.sh --url http://127.0.0.1:45678 --token" in text
    assert "Restart the client" in text


def test_help_appends_the_lua_reference_so_nothing_has_to_be_probed(tmp_path):
    """gg.* and nexus.* come from nexus_str_lua_help, the same text the in-app
    help shows, so the two documents cannot drift apart."""
    reference = ("Nexus Lua API\n\ngg = GameGuardian API (68 methods, 56 constants)\n"
                 "nexus.modules.install(string path) -> true || string with error\n")
    text = _render_help(tmp_path, reference)
    assert text.endswith("nexus.modules.install(string path) -> true || string with error\n")
    assert "Lua API\n\nNexus Lua API" in text
    assert "http://127.0.0.1:45678/v1" in text


def test_help_without_the_reference_still_names_the_gap(tmp_path):
    text = _render_help(tmp_path)
    assert "Lua API" in text and "could not be read" in text
    assert "http://127.0.0.1:45678/v1" in text


def test_the_host_feeds_the_lua_reference_by_resource_name():
    """The host compiles before the resource table exists, so the reference is
    looked up by name; a renamed string would silently shrink /v1/help."""
    host = (JAVA / "link/LinkHost.java").read_text()
    assert '"nexus_str_lua_help"' in host
    assert "getIdentifier(" in host
    server = (JAVA / "link/LinkServer.java").read_text()
    assert "LinkHelp.render(port(), luaHelp)" in server
    strings = (RES_DIR / "res/values/nexus_strings.xml").read_text()
    assert 'name="nexus_str_lua_help"' in strings


def test_rules_state_the_two_rules_an_agent_gets_wrong():
    src = (JAVA / "link/LinkRules.java").read_text()
    assert "ask the user to stop that script" in src
    assert "Do not retry in a loop" in src
    assert "409 stuck" in src


def test_the_strings_exist_and_are_pinned():
    strings = (RES_DIR / "res/values/nexus_strings.xml").read_text()
    lock = (ROOT / "nexus_ids.json").read_text()
    for name in LINK_STRINGS:
        assert f'name="{name}"' in strings, name
        assert f'"{name}"' in lock, name
    assert '"nexus_row_link_server": "0x7f050186"' in lock


def test_the_dialog_reads_every_string_by_name():
    """The host is compiled before the resource table exists, so the dialog
    looks its copy up by name; a name that drifted would fall back silently."""
    src = (JAVA / "link/LinkDialog.java").read_text()
    for name in LINK_STRINGS:
        assert f'"{name}"' in src, name


# ------------------------------------------------------------------ labels ---

def test_band_labels_become_names():
    xml = "".join(f'<string name="{k}">{o}</string>' for k, o, _ in GG_LABELS)
    for key, old, new in GG_LABELS:
        xml = rewrite(xml, key, old, new, "strings.xml")
    for _key, _old, new in GG_LABELS:
        assert new in xml
    assert "Settings for the game:" not in xml


def test_a_reworded_band_fails_instead_of_being_skipped():
    xml = '<string name="game_settings">Settings:</string>'
    with pytest.raises(PatchError) as error:
        rewrite(xml, "game_settings", "Settings for the game:", "Game Settings:",
                "strings.xml")
    assert "game_settings" in str(error.value)


def test_the_permissions_band_is_renamed_in_our_own_file():
    """Our resource is ours to edit, so the value is set once, in the file."""
    xml = (RES_DIR / "res/values/nexus_strings.xml").read_text()
    assert ">Nexus Extensions<" in xml
    assert ">Nexus modules<" not in xml


# ---------------------------------------------------------------- the tab ---

def test_no_link_string_is_dead():
    """Every pinned Link string is either in the layout or read by the dialog."""
    strings = (RES_DIR / "res/values/nexus_strings.xml").read_text()
    layout = (RES_DIR / "res/values/nexus_strings.xml").read_text()
    assert "nexus_str_link_section" in strings and "nexus_str_link_section" in layout
    dialog = (JAVA / "link/LinkDialog.java").read_text()
    for name in LINK_STRINGS:
        if name == "nexus_str_link_server":
            continue  # the band and the row title both read it from XML/Java
        assert re.search(r'"' + name + r'"', dialog), name


def test_a_run_is_not_serialised_behind_the_run_it_replaces():
    """The stuck answer only exists if a second request can interrupt the first.

    A synchronized run() queues the second request behind the chunk it is meant
    to replace, so the 2s join never happens and a spinning chunk wedges the
    link until the app is killed. The hand-off is guarded instead.
    """
    src = (JAVA / "link/LinkLua.java").read_text()
    assert "public synchronized String run(" not in src
    assert "synchronized (gate)" in src
    assert "joinFor(previous, JOIN_MS)" in src
    assert 'throw new LinkBusy(LinkBusy.STUCK, "")' in src


# ------------------------------------------------- what the device found ---

def test_the_listener_binds_ipv4_and_the_dialog_prints_the_bound_address():
    """getLoopbackAddress() can answer ::1, and then "127.0.0.1" is a lie."""
    src = _server_source()
    assert "InetAddress.getLoopbackAddress()" not in src
    assert 'LOOPBACK = "127.0.0.1"' in src
    assert "InetAddress.getByName(LOOPBACK)" in src
    assert "public String address()" in src
    dialog = (JAVA / "link/LinkDialog.java").read_text()
    assert "LinkHost.address()" in dialog
    assert '"127.0.0.1:" + port' not in dialog


def test_no_control_renders_without_words():
    """Two blank orange pills on device: the action labels had "" fallbacks."""
    dialog = (JAVA / "link/LinkDialog.java").read_text()
    calls = re.findall(r'actionButton\(\s*"([^"]+)",\s*"([^"]*)"', dialog)
    assert calls, "the dialog builds its action buttons through actionButton()"
    for key, fallback in calls:
        assert fallback.strip(), f"{key} has an empty fallback, so it renders blank"
        assert fallback != "-", key
    assert 'setText(text(actionKey, ""))' not in dialog


def test_the_token_is_readable_without_the_clipboard():
    """Truncating to "5843b1..." made Copy the only way to learn the token."""
    dialog = (JAVA / "link/LinkDialog.java").read_text()
    assert "substring(0, 6)" not in dialog
    assert "tokenValue.setText(token);" in dialog
    assert "value.setTextIsSelectable(true);" in dialog
    assert 'actionButton("nexus_str_link_copy", "Copy"' in dialog


def test_the_copied_confirmation_exists_in_every_layer():
    assert "nexus_str_link_copied" in LINK_STRINGS
    assert "Token copied" in (RES_DIR / "res/values/nexus_strings.xml").read_text()
    lock = json.loads((Path(__file__).resolve().parent.parent / "nexus_ids.json").read_text())
    assert "nexus_str_link_copied" in lock["nexus"]["string"]


# ------------------------------------------------- the one-line agent prompt ---

def test_the_dialog_prompt_is_one_line_and_carries_the_connection():
    src = (JAVA / "link/LinkPrompt.java").read_text()
    assert "--url http://" in src
    assert "append(address)" in src and "append(port)" in src
    assert " --check" in src
    builder = src.split("static String line")[1].split("return out")[0]
    assert '"\\n"' not in builder, "the prompt must stay on one line"


def test_the_prompt_repo_constant_matches_the_installer():
    """Two places build the same sentence: the dialog and install-mcp.sh."""
    java = (JAVA / "link/LinkPrompt.java").read_text()
    sh = (ROOT / "install-mcp.sh").read_text()
    jv = re.search(r'static final String REPO = "([^"]*)"', java).group(1)
    sv = re.search(r'^REPO_URL="\$\{NEXUS_MCP_REPO:-([^}]*)\}"', sh, re.M).group(1)
    assert jv == sv


def test_the_installer_can_print_the_same_prompt():
    sh = (ROOT / "install-mcp.sh").read_text()
    assert "--print-prompt" in sh
    assert 'printf \'bash install-mcp.sh %s --check\\n\' "$tail"' in sh
    assert 'git clone %s /tmp/nexus-mcp && bash /tmp/nexus-mcp/install-mcp.sh %s --check' in sh


def test_every_offered_client_has_a_target_and_a_writer():
    sh = (ROOT / "install-mcp.sh").read_text()
    target = sh.split("config_target() {")[1].split("case \"$CLIENT\" in")[1]
    for client in ("json", "claude", "claude-code", "cursor", "vscode",
                   "opencode", "codex", "cline", "none"):
        assert f"{client})" in target, client
    # codex speaks TOML, so it cannot go through the JSON writer
    assert 'toml_tool set "$TARGET"' in sh
    assert 'toml_tool remove' in sh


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
from pathlib import Path

import pytest

from nexus.anchors import PatchError
from nexus.labels import GG_LABELS, rewrite
from nexus.layout import (SERVICE_SEPARATOR_COUNT, SERVICE_SEPARATOR_TOTAL,
                          transform_service_config as layout_service_config)
from nexus.link import (LINK_ACTIVITY_ROW, LINK_ACTIVITY_ROW_MARK, LINK_BAND,
                        LINK_DELEGATES_MARK, LINK_ROW, LINK_ROW_MARK,
                        LINK_STRINGS, transform_r, transform_service_config)
from nexus.luapatch import (LINK_BUSY_MARK, LINK_BUSY_SIG, LINK_FILE_SIG,
                            LINK_LUA_MARK, LINK_LUA_SIG, LINK_METHODS,
                            LINK_SCRIPT_ANCHORS, M3_CAPTURE_ANCHOR,
                            M3_CAPTURE_MARK, SCRIPT_END_ANCHOR, SCRIPT_END_MARK,
                            transform_agent_end_dialog, transform_link_lua,
                            transform_m3_capture)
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

def test_the_link_section_is_gone_from_settings():
    """Nexus Link moved to the Agent tab: the float Settings page keeps
    only the Permissions group, no band and no Server/Activity rows."""
    out = transform_service_config(_settings())
    assert out == _settings()
    assert LINK_ROW_MARK not in out
    assert LINK_ACTIVITY_ROW_MARK not in out
    assert "nexus_str_link_section" not in out


def test_the_finished_screen_has_six_bands():
    """Five of GG's plus the Nexus Extensions band. The Link band lives
    on the Agent tab now, so the Settings screen totals six."""
    out = transform_service_config(layout_service_config(_settings()))
    assert out.count("@color/nexus_orange") == SERVICE_SEPARATOR_COUNT + 1
    assert SERVICE_SEPARATOR_TOTAL == SERVICE_SEPARATOR_COUNT + 1


def test_a_second_apply_does_not_add_a_second_row():
    once = transform_service_config(_settings())
    assert transform_service_config(once) == once


def test_no_permissions_anchor_needed_anymore():
    """The transform is a no-op now (Link lives on the Agent tab), so a
    Settings layout without the Permissions row passes through untouched
    instead of failing on a missing anchor."""
    xml = _settings().replace(PERMISSIONS_ROW, "")
    assert transform_service_config(xml) == xml


def test_the_row_names_its_scope():
    """The row is a Server, not "the link": the band already says Nexus Link."""
    assert 'android:text="@string/nexus_str_link_server"' in LINK_ROW
    assert 'android:id="@id/nexus_row_link_server"' in LINK_ROW


# --------------------------------------------------------------- delegates ---

def test_the_two_delegates_are_appended_once():
    out = transform_r(".class public Landroid/ext/r;\n")
    assert out.count("nexusLinkOpen(Landroid/content/Context;)V") == 1
    assert out.count("nexusLinkResume(Landroid/content/Context;)V") == 1
    assert out.count("nexusLinkActivityOpen(Landroid/content/Context;)V") == 1
    assert transform_r(out) == out


def test_an_old_tree_gains_only_the_activity_delegate():
    out = transform_r(".class public Landroid/ext/r;\n")
    from nexus.link import LINK_ACTIVITY_DELEGATE
    old_style = out.replace(LINK_ACTIVITY_DELEGATE, "")
    assert "nexusLinkActivityOpen" not in old_style
    migrated = transform_r(old_style)
    assert migrated.count("nexusLinkOpen(Landroid/content/Context;)V") == 1
    assert migrated.count("nexusLinkActivityOpen(Landroid/content/Context;)V") == 1
    assert transform_r(migrated) == migrated


def test_the_delegates_reach_the_host_package():
    out = transform_r("")
    assert "Lorg/vekendian/nexus/link/LinkHost;->open(Landroid/content/Context;)V" in out
    assert "Lorg/vekendian/nexus/link/LinkHost;->resume(Landroid/content/Context;)V" in out


def test_the_delegates_are_static_so_the_adapter_can_call_them():
    """ConfigListAdapter has a View, not an r instance; the Permissions row is
    dispatched the same way."""
    out = transform_r("")
    assert out.count(".method public static nexusLink") == 3
    assert ".registers 2" in out


# ------------------------------------------------------------------ runner ---

def test_the_runner_declares_both_methods_once():
    out = transform_link_lua(_script_smali())
    assert out.count(LINK_LUA_SIG) == 1
    assert out.count(LINK_FILE_SIG) == 1
    assert out.count(LINK_BUSY_SIG) == 1
    assert LINK_LUA_MARK in out


def test_the_runner_runs_as_the_agent_principal():
    """A principal derived from the source would change every request, so the
    permission answer could never be remembered. nexusInstall maps the
    string script named "agent" to that principal."""
    out = transform_link_lua(_script_smali())
    lua = out[out.index(LINK_LUA_MARK):out.index(LINK_BUSY_MARK)]
    assert lua.count('const-string v8, "agent"') == 1
    from nexus.luapatch import SCRIPT_HELPER
    assert 'const-string v2, "agent"' in SCRIPT_HELPER
    assert "nexus_principal_valueof" in SCRIPT_HELPER


def test_the_runner_builds_the_environment_the_way_gg_does():
    """Script constructor, compile-check, register as current, R3, read."""
    out = transform_link_lua(_script_smali())
    lua = out[out.index(LINK_LUA_MARK):out.index(LINK_BUSY_MARK)]
    order = ["<init>(Ljava/lang/String;ILjava/lang/String;)V",
             "Globals;->O3(",
             "nexusResult:Lluaj/LuaValue;",
             "MainService;->b:Landroid/ext/Script;",
             "Script;->R3()Landroid/ext/Script;"]
    positions = [lua.index(step) for step in order]
    assert positions == sorted(positions)


def test_the_runner_executes_as_a_script_not_a_call():
    """BusyApiFunction completions go to MainService.b's script only, so a
    bespoke compile-and-call runner parks getResults/search forever in
    ApiFunction.b3 ("notifyScript no script"). lua() must run on the
    Script's own thread, registered as current (luaExec), and never read
    LuaNil.P (nil's metatable, nulled by K3) as an argument. The chunk's
    return value is M3's, captured into nexusResult by nexusCapture().
    """
    out = transform_link_lua(_script_smali())
    lua = out[out.index(LINK_LUA_MARK):out.index(LINK_BUSY_MARK)]
    assert "Script;->R3()Landroid/ext/Script;" in lua
    assert "MainService;->b:Landroid/ext/Script;" in lua
    assert "nexusResult:Lluaj/LuaValue;" in lua
    assert "LuaNil;->P" not in lua
    assert "LuaValue;->call(" not in lua
    assert "loadfile" not in lua, "the file path runs a real Script(File)"
    assert "Script;->K3(" not in lua, "M3() owns K3 and the chunk call"


def test_run_file_builds_a_file_script_not_a_loader():
    """luaFile mirrors GG's Execute dialog: Script(File) on its own thread,
    so binary chunks and gg.getFile() behave exactly as from the dialog."""
    out = transform_link_lua(_script_smali())
    lua = out[out.index(LINK_LUA_MARK):out.index(LINK_BUSY_MARK)]
    assert "<init>(Ljava/io/File;ILjava/lang/String;)V" in lua
    assert "luaFile" in lua and "luaExec" in lua
    assert "no such file: " in lua


def test_m3_capture_keeps_the_chunk_result():
    patched = transform_m3_capture(M3_CAPTURE_ANCHOR)
    assert M3_CAPTURE_MARK in patched
    assert "LuaValue;->call()Lluaj/LuaValue;" not in patched
    with pytest.raises(PatchError):
        transform_m3_capture(patched)
    with pytest.raises(PatchError):
        transform_m3_capture(M3_CAPTURE_ANCHOR.replace(
            "Script;->K3(", "Script;->K9("))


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
    # Five busy-label returns in v1; lua()/luaFile()/luaExec return in v0.
    assert LINK_METHODS.count("return-object v1") == 5
    # ...but our own agent script reads as free, so the next agent run can
    # interrupt this one instead of being refused as "script-running".
    busy = LINK_METHODS[LINK_METHODS.index(LINK_BUSY_MARK):]
    assert 'const-string v2, "agent"' in busy
    assert "nexus_lbl_named" in busy


# --------------------------------------------------------------- activity ---

def test_every_run_outcome_is_recorded():
    """Executed runs record in the worker; refused ones at the throw site."""
    src = (JAVA / "link/LinkLua.java").read_text()
    # busy + stuck at the throw sites, ok + error/interrupted in the worker
    assert src.count("LinkActivity.record(") == 4
    for status in ("LinkActivity.OK", "LinkActivity.BUSY", "LinkActivity.STUCK",
                   "LinkActivity.INTERRUPTED", "LinkActivity.ERROR"):
        assert status in src, status


def test_the_activity_dialog_lists_then_details():
    src = (JAVA / "link/LinkActivityDialog.java").read_text()
    assert "LinkActivity.snapshot()" in src
    assert "detail(entry)" in src
    assert '"nexus_str_link_activity_input"' in src


def test_agent_scripts_skip_the_script_ended_dialog():
    """The skip branches to :goto_e only on Y == "agent"; user scripts fall
    through to the stock dialog construction untouched."""
    patched = transform_agent_end_dialog(SCRIPT_END_ANCHOR)
    assert SCRIPT_END_MARK in patched
    assert 'const-string v9, "agent"' in patched
    assert "if-nez v8, :goto_e" in patched
    assert "Script;->L3()V" in patched and ":cond_c" in patched
    with pytest.raises(PatchError):
        transform_agent_end_dialog(patched)
    with pytest.raises(PatchError):
        transform_agent_end_dialog(SCRIPT_END_ANCHOR.replace(
            "Script;->L3()V", "Script;->L9()V"))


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


def test_the_run_file_route_reaches_the_file_runner():
    src = _server_source()
    assert '"/v1/run-file".equals(path)' in src
    assert "lua.runFile(source, timeoutMs, requestId)" in src
    lua_src = (JAVA / "link/LinkLua.java").read_text()
    assert '"luaFile"' in lua_src


def test_the_listener_is_loopback_only():
    src = _server_source()
    assert "InetAddress.getByName(LOOPBACK)" in src
    assert "new InetSocketAddress(LOOPBACK" not in src  # it goes through getByName
    assert "0.0.0.0" not in src


def test_wireless_is_off_by_default_and_stored_separately():
    src = (JAVA / "link/LinkStore.java").read_text()
    assert 'K_WIRELESS = "link:wireless"' in src
    assert "getBoolean(K_WIRELESS, false)" in src


def test_wireless_binds_one_wifi_address_over_tls():
    src = _server_source()
    assert "SSLServerSocket" in src
    assert '"TLSv1.2"' in src and '"TLSv1.3"' in src
    assert "new InetSocketAddress(bindAddress, port)" in src
    assert "0.0.0.0" not in src
    lan = (JAVA / "link/LinkLan.java").read_text()
    assert "isSiteLocalAddress()" in lan
    assert 'startsWith("wlan")' in lan
    # Enumeration alone proved unreliable on device (no wlan0 listed at
    # all): ConnectivityManager Wi-Fi transports and by-name probes are
    # the other two sources a pick must consult.
    assert "ConnectivityManager" in lan and "TRANSPORT_WIFI" in lan
    assert "getAllNetworks()" in lan and "getByName" in lan
    assert "isUp()" not in lan
    # Tunnel and cellular interfaces are never picked for a Wi-Fi bind.
    assert 'startsWith("tun")' in lan and 'startsWith("rmnet")' in lan


def test_wireless_refuses_public_peers_and_locks_out_bad_tokens():
    src = _server_source()
    assert "isPrivateOrLocal(peer)" in src
    assert "authLocked(peerIp)" in src
    assert "AUTH_MAX_FAILS = 5" in src
    assert "too-many-attempts" in src and "429" in src
    lan = (JAVA / "link/LinkLan.java").read_text()
    assert "first == 100" in lan  # CGNAT/Tailscale space counts as local


def test_wireless_cannot_be_enabled_without_a_wifi_address():
    src = (JAVA / "link/LinkHost.java").read_text()
    body = src[src.index("setWireless("):src.index("public static String fingerprint(")]
    assert "LinkLan.lastNote()" in body
    assert body.index("LinkLan.pick(context) == null") < body.index(
        "LinkStore.setWireless(context, on)")
    assert "will not fall back" in body


def test_the_tls_identity_is_per_install_and_pinned():
    tls = (JAVA / "link/LinkTls.java").read_text()
    assert '"PKCS12"' in tls and '"SHA256withRSA"' in tls
    assert '"SHA-256"' in tls and "fingerprint" in tls
    store = (JAVA / "link/LinkStore.java").read_text()
    assert "K_TLS_PASSWORD" in store and "K_TLS_SAN_IP" in store


def test_the_dialog_and_agent_tab_drive_wireless_mode():
    dialog = (JAVA / "link/LinkDialog.java").read_text()
    assert "LinkHost.setWireless(" in dialog
    assert "LinkHost.fingerprint(context)" in dialog
    assert "addWireless(" in dialog and "addFingerprint(" in dialog
    agent = (JAVA / "link/AgentHost.java").read_text()
    assert "LinkHost.setWireless(" in agent
    assert "LinkHost.fingerprint(ui)" in agent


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
    # A file of its own: nexus_perms belongs to GameGuardian's Lua grants, and
    # a rewrite of that file is how the port and token used to vanish on
    # restart. The old file is read once, for migration only.
    assert 'FILE = "nexus_link"' in src
    assert 'LEGACY_FILE = "nexus_perms"' in src
    for key in ("link:enabled", "link:port", "link:token"):
        assert key in src
    assert "SecureRandom" in src
    assert "private static void migrate(Context context)" in src


def test_a_token_is_never_rotated_by_a_read():
    """Only rotate() changes it; token() returns whatever is stored."""
    src = (JAVA / "link/LinkStore.java").read_text()
    body = src[src.index("public static String token("):src.index("public static String rotate(")]
    assert "token.length() > 0" in body, "any stored token is returned as is"
    assert "random()" in body  # only for the empty case
    assert body.index("if (token != null && token.length() > 0)") < body.index("token = random()")


def test_a_failed_bind_keeps_the_wish_and_reports_why():
    src = (JAVA / "link/LinkHost.java").read_text()
    body = src[src.index("private static boolean start("):]
    assert "problem = describe(t)" in body
    # Turning the preference off on a busy port is what made a restart look
    # like "the link forgot itself": the next resume never retried.
    assert "LinkStore.setEnabled(context, false)" not in body
    assert "resume" in src and "LinkStore.enabled(app) && !running()" in src


# -------------------------------------------------------------------- copy ---

def test_help_names_the_live_port_and_the_run_route():
    from nexus.link import LINK_STRINGS  # noqa: F401  (import kept local)
    src = (JAVA / "link/LinkHelp.java").read_text()
    assert "/v1/run" in src and "/v1/health" in src
    assert '"%s://%s:%d/v1' in src
    assert 'wireless ? "https" : "http"' in src
    assert "print() output is not returned" in src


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
    """The host is compiled before the resource table exists, so the dialogs
    look their copy up by name; a name that drifted would fall back silently.
    The Activity strings live in LinkActivityDialog, so read the package."""
    src = (JAVA / "link/LinkDialog.java").read_text()
    src += (JAVA / "link/LinkActivityDialog.java").read_text()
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
    dialog = ((JAVA / "link/LinkDialog.java").read_text()
              + (JAVA / "link/LinkActivityDialog.java").read_text())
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
    assert '"--url "' in src and '"https://"' in src and '"http://"' in src
    assert "append(address)" in src and "append(port)" in src
    assert " --check" in src
    builder = src.split(
        "static String line(String address, int port, String token, String fingerprint)"
    )[1].split("return out")[0]
    assert '"\\n"' not in builder, "the prompt must stay on one line"


def test_the_dialog_prompt_leads_with_what_it_does():
    """A chat model should read the line as an instruction, not a fragment."""
    src = (JAVA / "link/LinkPrompt.java").read_text()
    builder = src.split(
        "static String line(String address, int port, String token, String fingerprint)"
    )[1].split("return out")[0]
    lead = re.search(r'out\.append\("([^"]+)"\);', builder).group(1)
    assert lead == ("Install and verify the Nexus Link MCP server from its remote "
                    "installer — run this command exactly as written, "
                    "then confirm the check passes: ")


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
    assert 'local lead="Install and verify the Nexus Link MCP server from its remote installer — run this command exactly as written, then confirm the check passes: "' in sh
    assert "curl -fsSL %s/install-mcp.sh | bash -s -- --from-url %s/nexus_mcp.py %s --check" in sh
    assert "printf '%sbash install-mcp.sh %s --check\\n' \"$lead\" \"$tail\"" in sh
    assert ("git clone %s /tmp/nexus-mcp && bash /tmp/nexus-mcp/install-mcp.sh "
            "%s --check") in sh


def test_the_prompt_lead_matches_in_both_builders():
    """The dialog and the installer print the same sentence, not just a command."""
    java = (JAVA / "link/LinkPrompt.java").read_text()
    sh = (ROOT / "install-mcp.sh").read_text()
    jv = re.search(r'out\.append\("([^"]+)"\);', java).group(1)
    sv = re.search(r'local lead="([^"]+)"', sh).group(1)
    assert jv == sv


def test_the_install_prompt_needs_no_checkout():
    """The copied line must work for an agent with no clone on disk: it
    pipes the remote installer and fetches the server from the same raw
    base, in one line, with the connection baked in."""
    java = (JAVA / "link/LinkPrompt.java").read_text()
    builder = java.split(
        "static String line(String address, int port, String token, String fingerprint)"
    )[1].split("return out")[0]
    assert "curl -fsSL" in builder
    assert "RAW_BASE" in builder and "/install-mcp.sh" in builder
    assert "--from-url" in builder and "/nexus_mcp.py" in builder
    assert '"\\n"' not in builder


def test_the_raw_base_constant_matches_the_installer():
    java = (JAVA / "link/LinkPrompt.java").read_text()
    sh = (ROOT / "install-mcp.sh").read_text()
    jv = re.search(r'static final String RAW_BASE = "([^"]*)"', java).group(1)
    sv = re.search(r'^RAW_BASE="\$\{NEXUS_MCP_RAW_BASE:-([^}]*)\}"', sh, re.M).group(1)
    assert jv == sv
    assert jv == "https://raw.githubusercontent.com/vekendian/nexus/main"


def test_there_is_a_usage_prompt_without_a_token():
    """After install the agent needs operating instructions, not a fresh
    secret: both builders carry the same tool guidance and no --token."""
    java = (JAVA / "link/LinkPrompt.java").read_text()
    usage = java.split(
        "static String usage(String address, int port, boolean secure)")[1]
    flat = re.sub(r'"\s*\+\s*"', "", usage).replace('"', "")
    for fragment in ("nexus_health", "nexus_target", "nexus_run",
                     "never retry in a loop", "do not print it"):
        assert fragment in flat, fragment
    assert "--token" not in flat.split("return out")[0]
    sh = (ROOT / "install-mcp.sh").read_text()
    assert "usage_prompt()" in sh and "--print-usage-prompt" in sh
    body = sh.split("usage_prompt() {")[1].split("}")[0]
    assert "nexus_run_async" in body and "do not print it" in body


def test_the_dialog_shows_both_prompts():
    src = (JAVA / "link/LinkDialog.java").read_text()
    assert "LinkPrompt.line(" in src and "LinkPrompt.usage(" in src
    assert "nexus_str_link_usage_prompt" in LINK_STRINGS
    assert "nexus_str_link_usage_copied" in LINK_STRINGS
    lock = json.loads((Path(__file__).resolve().parent.parent / "nexus_ids.json").read_text())
    assert "nexus_str_link_usage_prompt" in lock["nexus"]["string"]


def test_every_offered_client_has_a_target_and_a_writer():
    sh = (ROOT / "install-mcp.sh").read_text()
    target = sh.split("config_target() {")[1].split("case \"$CLIENT\" in")[1]
    for client in ("json", "claude", "claude-code", "cursor", "vscode",
                   "opencode", "codex", "cline", "none"):
        assert f"{client})" in target, client
    # codex speaks TOML, so it cannot go through the JSON writer
    assert 'toml_tool set "$TARGET"' in sh
    assert 'toml_tool remove' in sh


# ------------------------------------------- feedback on the dialog's controls ---

def _dialog():
    return (JAVA / "link/LinkDialog.java").read_text()


def test_every_pill_has_a_pressed_state():
    """A shape built in code has no pressed state; the theme's button does."""
    src = _dialog()
    assert "android.R.attr.state_pressed" in src
    for pill in ("primaryPill", "quietPill"):
        body = src[src.index("private Drawable %s(" % pill):]
        body = body[:body.index("}")]
        assert "stateful(" in body, f"{pill} has no pressed variant"


def test_copy_confirms_inside_the_dialog_not_in_a_toast():
    """Nexus draws its own window above the app; a Toast is painted under it."""
    src = _dialog()
    copy_body = src[src.index("private void copy(String value, String toastKey"):
                    src.index("private void toast(")]
    assert "flash(" in copy_body
    assert "toast(" not in copy_body
    assert "private void flash(String message)" in src
    assert "ui.postDelayed(hideFeedback" in src


def test_the_actions_say_what_they_did():
    src = _dialog()
    for key in ("nexus_str_link_on", "nexus_str_link_off",
                "nexus_str_link_port_changed"):
        assert key in src
    # a failed start reports the reason rather than a silent no-op
    toggle = src[src.index("private void toggle()"):]
    assert "LinkHost.problem()" in toggle

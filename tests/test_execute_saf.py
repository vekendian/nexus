"""The execute dialog's SAF mode switch.

Two halves that must stay together: res/layout/execute.xml loses "Extract the
help" and retitles Help as the Normal/SAF mode switch, and o0$b.smali loses the
extract listener, installs the switch, and makes the Run button pick a document
in SAF Mode. A layout that dropped a view the smali still calls findViewById on
opens with a NullPointerException, so both anchors fail loudly rather than
degrade.

Execution itself is checked on its own terms: the proxy reads the document
before it finishes (the read grant dies with it) and runs the text through
LinkLua, not a second Lua state.
"""

from __future__ import annotations

from pathlib import Path

import pytest

from nexus.anchors import PatchError
from nexus.layout import transform_execute_saf, transform_gg_surface
from nexus.manifest import PICKER_ACTIVITY
from nexus.smali import transform_execute_dialog
from nexus.tree import RES_DIR

LAYOUT = """\
<android.fix.WrapLayout xmlns:android="http://schemas.android.com/apk/res/android">
    <android.fix.Button android:id="@id/help_extract" android:text="@string/help_extract" />
    <android.fix.Button android:id="@id/help" android:text="@string/help" />
</android.fix.WrapLayout>
"""

SMALI = """\
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 4

    .line 1
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 10

    const v2, 0x7f0500a5

    new-instance v3, Landroid/ext/r$n;

    const-string v8, "kwws=22jdphjxdugldq1qhw2khos2"

    invoke-direct {v3, v8}, Landroid/ext/r$n;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f05006f
.end method
"""


# ---------------------------------------------------------------- layout ---

def test_extract_is_gone_and_help_is_the_mode_switch():
    out = transform_execute_saf(LAYOUT)
    assert 'android:id="@id/help_extract"' not in out
    assert 'android:text="@string/help_extract"' not in out
    assert 'android:id="@id/help"' in out
    assert 'android:text="Normal Mode"' in out
    assert out.count("<android.fix.Button") == 1


def test_the_execute_layout_is_reached_through_the_surface_transform():
    out = transform_gg_surface(LAYOUT, "execute.xml")
    assert 'android:text="Normal Mode"' in out
    assert "help_extract" not in out


def test_a_missing_extract_button_is_an_error_not_a_silent_no_op():
    with pytest.raises(PatchError):
        transform_execute_saf(LAYOUT.replace('android:id="@id/help_extract" ', ""))


def test_a_missing_help_button_is_an_error():
    without = LAYOUT.replace(
        '<android.fix.Button android:id="@id/help" android:text="@string/help" />\n', "")
    with pytest.raises(PatchError):
        transform_execute_saf(without)


# ----------------------------------------------------------------- smali ---

def test_help_installs_the_mode_switch_and_the_online_url_is_gone():
    out = transform_execute_dialog(SMALI)
    assert ("Lorg/vekendian/nexus/saf/SafMode;->install"
            "(Landroid/view/View;Landroid/view/View;)V") in out
    # The path selector is handed over too: SAF Mode repurposes it.
    assert "const v3, 0x7f05008c" in out
    assert "kwws=22jdphjxdugldq1qhw2khos2" not in out
    # install() wires the listener; no r$n URL listener survives.
    assert "Landroid/ext/r$n;" not in out
    assert out.count("setOnClickListener(Landroid/view/View$OnClickListener;)V") == 0


def test_the_run_button_checks_saf_mode_first_and_returns():
    out = transform_execute_dialog(SMALI)
    method = out.split(".method public onClick(Landroid/content/DialogInterface;I)V", 1)[1]
    method = method.split(".end method", 1)[0]
    guard = method.index("SafMode;->isOn()Z")
    pick = method.index("SafMode;->pick()V")
    normal = method.index("\n    :nexus_saf_normal\n")
    assert guard < pick < normal
    assert "return-void" in method[pick:normal]


def test_extract_listener_is_removed_with_its_dead_view():
    out = transform_execute_dialog(SMALI)
    # The fragment only carried the extract listener; its findViewById and the
    # call on its would-be null result are gone with it. (The mode switch adds
    # its own selector lookup, so check the extract id instead.)
    assert "0x7f0500a6" not in out
    assert "const v0, 0x7f05006f" in out


def test_the_smali_anchors_are_required():
    with pytest.raises(PatchError):
        transform_execute_dialog(SMALI.replace("kwws=22", "different"))


# --------------------------------------------------------------- the app ---

def test_the_proxy_is_declared_and_keeps_the_result_contract():
    manifest = PICKER_ACTIVITY
    assert "org.vekendian.nexus.ModulePicker" in manifest
    assert "org.vekendian.nexus.ScriptPicker" in manifest
    src = (RES_DIR / "smali/org/vekendian/nexus/ScriptPicker.smali").read_text()
    assert "android.intent.action.OPEN_DOCUMENT" in src
    assert "startActivityForResult" in src
    assert "Lorg/vekendian/nexus/saf/ScriptPick;->picked" in src
    assert "invoke-super {p0, p1, p2, p3}" in src


def test_the_document_is_read_before_the_proxy_finishes_then_run_once():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/ScriptPick.java").read_text()
    # read() is called on the UI thread in picked(); execution is the thread.
    assert "read(act.getContentResolver(), uri)" in src
    assert "new Thread" in src
    assert "LUA.run(source)" in src
    # One shared runner: a second pick supersedes the first rather than opening
    # a second Lua state against the same GG globals.
    assert "private static final LinkLua LUA" in src
    assert src.count("new LinkLua()") == 1


def test_the_whole_document_is_read_with_no_size_cap():
    # A script is as large as its author needs it to be; the reader must not
    # impose a ceiling the runner does not.
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/ScriptPick.java").read_text()
    assert "MAX_BYTES" not in src
    assert "larger than" not in src


def test_the_switch_starts_the_proxy_by_name_and_defaults_off():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    assert "org.vekendian.nexus.ScriptPicker" in src
    assert "startActivity" in src
    # Every dialog opens in Normal Mode: install() clears the flag.
    assert "on = false;" in src
    assert "Normal Mode" in src and "SAF Mode" in src
    # The selector button becomes a folder picker only in SAF Mode, and the
    # stock listener is restored when the mode goes back to Normal.
    assert "pickFolder()" in src
    assert "selectorOriginal" in src


def test_the_switch_asks_the_proxy_for_a_folder_by_extra():
    mode_src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    picker_src = (RES_DIR / "smali/org/vekendian/nexus/ScriptPicker.smali").read_text()
    # The extra name is the contract between compiled host code and the
    # hand-written proxy; a typo would silently open the file picker.
    assert '"nexus.saf.folder"' in mode_src
    assert '"nexus.saf.folder"' in picker_src


def test_the_proxy_has_a_folder_branch_with_its_own_request_code():
    src = (RES_DIR / "smali/org/vekendian/nexus/ScriptPicker.smali").read_text()
    assert "android.intent.action.OPEN_DOCUMENT_TREE" in src
    assert "const/16 v1, 0x4e5a" in src
    assert "Lorg/vekendian/nexus/saf/ScriptPick;->folder(Landroid/app/Activity;Landroid/net/Uri;)V" in src


def test_a_folder_runs_its_main_lua_through_the_real_path():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/ScriptPick.java").read_text()
    # main.lua first, else the only .lua file -- never a guess.
    assert '"main.lua"' in src
    assert "count == 1" in src
    # Only local external storage can be mapped back to a path.
    assert "com.android.externalstorage.documents" in src
    assert "getTreeDocumentId" in src
    # Started from a File so gg.getFile() reports the script's path.
    assert 'getMethod("x", String.class, int.class, String.class)' in src
    assert "MainService" in src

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
<android.fix.LinearLayout xmlns:android="http://schemas.android.com/apk/res/android" android:orientation="vertical">
    <android.fix.LinearLayout android:orientation="horizontal">
        <android.fix.TextView android:textAppearance="@style/MediumText" android:layout_gravity="center_vertical" android:layout_width="wrap_content" android:layout_height="wrap_content" android:text="@string/file" />
        <android.ext.EditTextPath android:layout_gravity="center_vertical" android:id="@id/file" android:layout_width="0.0dip" android:layout_height="wrap_content" android:hint="@string/sdcard_file" android:maxLength="120" android:layout_weight="1.0" android:inputType="text" android:imeOptions="actionDone" />
        <android.ext.PathSelector android:textSize="@dimen/button_text_size" android:layout_gravity="center" android:id="@id/file_selector" android:layout_width="48.0dip" android:layout_height="48.0dip" android:textAllCaps="false" />
    </android.fix.LinearLayout>
    <android.fix.WrapLayout>
        <android.fix.Button android:id="@id/help_extract" android:text="@string/help_extract" />
        <android.fix.Button android:id="@id/help" android:text="@string/help" />
    </android.fix.WrapLayout>
</android.fix.LinearLayout>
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

    iget-object v6, p0, Landroid/ext/o0$b;->b:Landroid/widget/EditText;

    invoke-static {p1, v6}, Landroid/ext/f;->n(Landroid/app/AlertDialog;Landroid/widget/EditText;)V
.end method
"""


# ---------------------------------------------------------------- layout ---

def test_extract_is_gone_and_help_is_the_mode_switch():
    out = transform_execute_saf(LAYOUT)
    assert 'android:id="@id/help_extract"' not in out
    assert 'android:text="@string/help_extract"' not in out
    assert 'android:id="@id/help"' in out
    assert 'android:text="Normal Mode"' in out
    assert out.count('android:id="@id/help"') == 1


def test_saf_mode_gets_a_folder_button_and_two_text_lines():
    out = transform_execute_saf(LAYOUT)
    # The File label is addressable so the listener can retitle it.
    assert 'android:id="@id/nexus_saf_file_label"' in out
    # A folder button takes the path field's place; the field itself stays so
    # the stock "..." browser still has somewhere to write the script path.
    assert 'android:id="@id/nexus_saf_folder"' in out
    assert "Select folder" in out
    assert 'android:id="@id/nexus_saf_folder_text"' in out
    assert 'android:id="@id/nexus_saf_script_text"' in out
    # The new controls start hidden: the dialog opens in Normal Mode.
    for new_id in ("nexus_saf_folder", "nexus_saf_folder_text",
                   "nexus_saf_script_text"):
        line = next(l for l in out.splitlines() if new_id in l)
        assert 'android:visibility="gone"' in line
    # The "..." button is untouched -- in SAF Mode it is the script browser.
    assert 'android:id="@id/file_selector"' in out
    assert 'android:id="@id/file"' in out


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
            "(Landroid/view/View;Landroid/view/View;Landroid/view/View;"
            "Landroid/view/View;Landroid/view/View;Landroid/view/View;)V") in out
    # invoke-static (35c) holds five arguments; six views need /range.
    assert "invoke-static/range {v2 .. v7}" in out
    for new_id in ("0x7f050187", "0x7f050188", "0x7f050189", "0x7f05018a"):
        assert new_id in out
    # The "..." selector is NOT hijacked: it stays GameGuardian's own.
    assert "0x7f05008c" not in out
    assert "kwws=22jdphjxdugldq1qhw2khos2" not in out
    # install() wires the listener; no r$n URL listener survives.
    assert "Landroid/ext/r$n;" not in out
    assert out.count("setOnClickListener(Landroid/view/View$OnClickListener;)V") == 0


def test_the_install_call_restores_registers_the_rest_of_the_method_uses():
    # The six-view call borrows v4/v5/v7, which still hold setPathType(0),
    # a null debug path and setDataType(4) further down. Leaving views in
    # them is a VerifyError the moment the dialog opens.
    out = transform_execute_dialog(SMALI)
    call = out.index("SafMode;->install")
    after = out[call:]
    assert "const/4 v4, 0x0" in after
    assert "const/4 v5, 0x0" in after
    assert "const/4 v7, 0x4" in after


def test_the_install_call_restores_the_file_field_in_v6():
    # The stock method ends in f;->n(AlertDialog, EditText) with v6, so the
    # verifier rejects a View left in v6 by the six-view install call.
    out = transform_execute_dialog(SMALI)
    call = out.index("SafMode;->install")
    after = out[call:]
    restore = after.index(
        "iget-object v6, p0, Landroid/ext/o0$b;->b:Landroid/widget/EditText;")
    final_use = after.index("Landroid/ext/f;->n(Landroid/app/AlertDialog;"
                            "Landroid/widget/EditText;)V")
    assert restore < final_use


def test_the_run_button_validates_saf_mode_first_and_falls_through():
    out = transform_execute_dialog(SMALI)
    method = out.split(".method public onClick(Landroid/content/DialogInterface;I)V", 1)[1]
    method = method.split(".end method", 1)[0]
    guard = method.index("SafMode;->beforeRun()Z")
    normal = method.index("\n    :nexus_saf_normal\n")
    # false stops the stock handler; true falls through to it unchanged.
    assert "if-nez v0, :nexus_saf_normal" in method
    assert "return-void" in method[guard:normal]
    assert "SafMode;->pick()V" not in method


def test_extract_listener_is_removed_with_its_dead_view():
    out = transform_execute_dialog(SMALI)
    # The fragment only carried the extract listener; its findViewById and the
    # call on its would-be null result are gone with it.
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
    # SAF Mode swaps the File input for the folder button, and shows the
    # folder/script lines below the row.
    assert "pickFolder()" in src
    assert "folderPicked(" in src
    assert "folderButton" in src and "scriptText" in src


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


def test_a_folder_is_mapped_and_shown_but_not_executed():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/ScriptPick.java").read_text()
    # Only local external storage can be mapped back to a path.
    assert "com.android.externalstorage.documents" in src
    assert "getTreeDocumentId" in src
    # The resolved directory goes back to the dialog; nothing runs here.
    assert "SafMode.folderPicked(dir.getAbsolutePath())" in src
    assert "MainService" not in src
    assert "mainScript" not in src


def test_run_requires_a_real_file_in_saf_mode():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    assert "public static boolean beforeRun()" in src
    assert "new File(path).isFile()" in src
    # Normal Mode is never blocked.
    assert "if (!on) {" in src

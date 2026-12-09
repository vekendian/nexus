"""The execute dialog's SAF mode switch.

SAF Mode is its own way of choosing a script, not Normal Mode with an extra
button. The dialog keeps GameGuardian's File field but hides it, gives the
row a "Select folder" button, and resolves the granted tree to the local
directory it stands for. From there "..." opens GameGuardian's own browser
inside that folder, held there by SafBrowse, and the picked script's real
path goes into the hidden field so Run is one ordinary file.

Two halves must stay together: res/layout/execute.xml loses "Extract the
help" together with the "File:" label, and turns Help into the icon-only mode
switch that takes the label's slot; o0$b.smali loses the extract listener,
installs the switch, and makes Run validate SAF state first. A layout that
dropped a view the smali still calls findViewById on opens with a
NullPointerException, so both anchors fail loudly rather than degrade.
"""

from __future__ import annotations

import pytest

from nexus.anchors import PatchError
from nexus.layout import transform_execute_saf, transform_gg_surface
from nexus.manifest import PICKER_ACTIVITY
from nexus.profile import PROFILE_DIR, Profile
from nexus.smali import (PATH_SELECTOR_DIALOG_OLD, PATH_SELECTOR_UP_OLD,
                         transform_execute_dialog, transform_path_selector)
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
        <android.fix.Button android:id="@id/download_scripts" android:text="@string/download_scripts" />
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

    const v2, 0x7f050075

    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    new-instance v3, Landroid/ext/r$n;

    const-string v8, "kwws=22jdphjxdugldq1qhw2iruxp2ilohv2fdwhjru|290oxd0vfulswv2"

    invoke-direct {v3, v8}, Landroid/ext/r$n;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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

# GameGuardian's own browser, cut down to the two anchors the patch rewrites:
# the upward step and the point where the AlertDialog is built.
PATH_SMALI = """\
.method private h()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroid/ext/PathSelector$c;->e:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    iput-object v0, p0, Landroid/ext/PathSelector$c;->e:Ljava/io/File;

    if-nez v0, :cond_0

    new-instance v0, Ljava/io/File;

    const-string v1, "/"

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Landroid/ext/PathSelector$c;->e:Ljava/io/File;

    :cond_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    iput-object p1, p0, Landroid/ext/PathSelector$c;->g:Landroid/app/AlertDialog;

    invoke-static {p1}, Landroid/ext/f;->m(Landroid/app/AlertDialog;)Landroid/app/AlertDialog;

    return-void
.end method
"""


# ---------------------------------------------------------------- layout ---

def test_extract_and_download_are_gone_and_help_is_the_mode_switch():
    out = transform_execute_saf(LAYOUT)
    assert 'android:id="@id/help_extract"' not in out
    assert 'android:text="@string/help_extract"' not in out
    assert 'android:id="@id/download_scripts"' not in out
    assert 'android:text="@string/download_scripts"' not in out
    assert 'android:id="@id/help"' in out
    # The switch is an icon, not a label: a 48dp ImageView wearing the
    # Normal Mode pill.
    help_line = next(l for l in out.splitlines() if 'android:id="@id/help"' in l)
    assert "<android.fix.ImageView" in help_line
    assert 'android:background="@drawable/nexus_bg_mode_normal"' in help_line
    assert 'android:layout_width="48.0dip"' in help_line
    assert 'android:layout_height="48.0dip"' in help_line
    assert "android:text=" not in help_line
    assert out.count('android:id="@id/help"') == 1


def test_the_file_label_is_replaced_by_the_mode_switch_not_kept():
    out = transform_execute_saf(LAYOUT)
    assert 'android:text="@string/file"' not in out
    assert 'android:id="@id/nexus_saf_file_label"' not in out
    # Nothing in the smali should still look the label up.
    assert "0x7f050187" not in transform_execute_dialog(SMALI)


def test_saf_mode_gets_a_folder_button_and_two_text_lines():
    out = transform_execute_saf(LAYOUT)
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
    # The "..." button is untouched -- in SAF Mode it opens the script browser.
    assert 'android:id="@id/file_selector"' in out
    assert 'android:id="@id/file"' in out
    # The other buttons in the same row are untouched.
    assert 'android:id="@id/help_extract"' not in out
    assert 'android:id="@id/download_scripts"' not in out


def test_the_browse_button_wears_the_file_input_glyph():
    out = transform_execute_saf(LAYOUT)
    selector = next(l for l in out.splitlines()
                    if 'android:id="@id/file_selector"' in l)
    assert 'android:background="@drawable/nexus_bg_file_input"' in selector
    # The glyph fills the 48dp box through the background; the stock "..."
    # text is cleared at run time, so the drawable must exist.
    assert 'android:padding="12.0dip"' in selector
    assert (RES_DIR / "res/drawable/nexus_bg_file_input.xml").is_file()
    assert (RES_DIR / "res/drawable/nexus_ic_file_input.xml").is_file()


def test_the_file_field_takes_a_real_path_not_the_stock_120_chars():
    # The granted folder is written into the field before the browser opens,
    # and a deep tree exceeds GameGuardian's cap; a truncated path would fail
    # to open with nothing on screen explaining why.
    out = transform_execute_saf(LAYOUT)
    field = next(l for l in out.splitlines() if 'android:id="@id/file"' in l)
    assert 'android:maxLength="1024"' in field
    assert 'android:maxLength="120"' not in out


def test_a_field_without_a_cap_is_an_error_not_a_silent_no_op():
    with pytest.raises(PatchError):
        transform_execute_saf(LAYOUT.replace(' android:maxLength="120"', ""))


def test_the_execute_layout_is_reached_through_the_surface_transform():
    out = transform_gg_surface(LAYOUT, "execute.xml")
    assert 'android:background="@drawable/nexus_bg_mode_normal"' in out
    assert "help_extract" not in out


def test_the_mode_switch_has_an_icon_for_each_state():
    # Both states ship as pill-and-glyph layer-lists, so the run-time swap is
    # one setBackgroundResource and the glyph can never leave the pill.
    for state in ("normal", "saf"):
        bg = (RES_DIR / f"res/drawable/nexus_bg_mode_{state}.xml").read_text()
        assert "@drawable/nexus_bg_button" in bg
        assert f"@drawable/nexus_mode_{state}" in bg
        assert 'android:left="12dp"' in bg
        assert 'android:top="12dp"' in bg
        assert (RES_DIR / f"res/drawable/nexus_mode_{state}.xml").is_file()


def test_a_missing_extract_button_is_an_error_not_a_silent_no_op():
    with pytest.raises(PatchError):
        transform_execute_saf(LAYOUT.replace('android:id="@id/help_extract" ', ""))


def test_a_missing_download_button_is_an_error():
    # Dropping the smali listener without the view (or the other way round)
    # leaves a dialog that either crashes or keeps a dead button.
    without = LAYOUT.replace(
        '<android.fix.Button android:id="@id/download_scripts" '
        'android:text="@string/download_scripts" />\n', "")
    with pytest.raises(PatchError):
        transform_execute_saf(without)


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
    for new_id in ("0x7f050188", "0x7f050189", "0x7f05018a"):
        assert new_id in out
    # The label the second argument used to name is gone from the layout, so
    # the slot is null rather than a lookup that would return null anyway.
    assert "0x7f050187" not in out
    assert "const/4 v3, 0x0" in out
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


def test_download_listener_is_removed_with_its_dead_view():
    out = transform_execute_dialog(SMALI)
    # The layout no longer carries the button, so the findViewById would yield
    # null and setOnClickListener would NPE on dialog open.
    assert "0x7f050075" not in out
    assert "kwws=22jdphjxdugldq1qhw2iruxp2ilohv2fdwhjru" not in out
    assert "download_scripts is gone" in out


def test_the_smali_anchors_are_required():
    with pytest.raises(PatchError):
        transform_execute_dialog(SMALI.replace("kwws=22", "different"))


# --------------------------------------------------- GameGuardian browser ---

def test_the_browser_walks_up_through_the_granted_folder_only():
    out = transform_path_selector(PATH_SMALI)
    # h() no longer calls File.getParentFile() itself; the clamp reproduces
    # the stock step when no folder is being browsed.
    assert ("invoke-virtual {v0}, Ljava/io/File;->getParentFile()"
            "Ljava/io/File;") not in out
    assert ("Lorg/vekendian/nexus/saf/SafBrowse;->up"
            "(Ljava/io/File;)Ljava/io/File;") in out
    # The stock "/" fallback survives, for the no-root case and a deleted root.
    assert 'const-string v1, "/"' in out


def test_the_browser_releases_the_clamp_when_its_dialog_closes():
    out = transform_path_selector(PATH_SMALI)
    # Without this, the clamp would follow the user into Save/Dump/Prompt.
    assert ("Lorg/vekendian/nexus/saf/SafBrowse;->DISMISS"
            ":Landroid/content/DialogInterface$OnDismissListener;") in out
    assert "setOnDismissListener" in out


def test_the_browser_anchors_are_required():
    with pytest.raises(PatchError):
        transform_path_selector(PATH_SMALI.replace(PATH_SELECTOR_UP_OLD, ""))
    with pytest.raises(PatchError):
        transform_path_selector(
            PATH_SMALI.replace(PATH_SELECTOR_DIALOG_OLD, ""))


def test_the_path_selector_patch_is_wired_from_the_release_profile():
    profile = Profile.load(PROFILE_DIR / "gg-101.4.json")
    assert profile.file("path_selector") == "smali/android/ext/PathSelector$c.smali"


# --------------------------------------------------------------- the app ---

def test_the_proxy_is_declared_and_requests_only_a_folder():
    manifest = PICKER_ACTIVITY
    assert "org.vekendian.nexus.ModulePicker" in manifest
    assert "org.vekendian.nexus.ScriptPicker" in manifest
    src = (RES_DIR / "smali/org/vekendian/nexus/ScriptPicker.smali").read_text()
    assert "android.intent.action.OPEN_DOCUMENT_TREE" in src
    assert "const/16 v1, 0x4e5a" in src
    # No second shape: the script itself is picked with GG's browser.
    assert "0x4e59" not in src
    assert "action.OPEN_DOCUMENT\"" not in src
    assert ("Lorg/vekendian/nexus/saf/ScriptPick;->folder"
            "(Landroid/app/Activity;Landroid/net/Uri;)V") in src
    assert "startActivityForResult" in src
    assert "invoke-super {p0, p1, p2, p3}" in src


def test_a_result_is_matched_by_equality_not_by_a_negated_jump():
    src = (RES_DIR / "smali/org/vekendian/nexus/ScriptPicker.smali").read_text()
    assert "if-ne p1, v0, :sp_finish" in src
    assert "if-eq p1, v0" not in src


def test_a_folder_is_mapped_to_a_local_directory_and_nothing_is_executed():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/ScriptPick.java").read_text()
    assert "com.android.externalstorage.documents" in src
    assert "com.android.providers.downloads.documents" in src
    assert 'id.startsWith("raw:")' in src
    assert "getTreeDocumentId" in src
    assert '"/storage/emulated/0"' in src
    # The tree becomes an ordinary script path; the dialog does the running.
    assert "SafMode.folderPicked(" in src
    assert "LinkLua" not in src
    assert "new Thread" not in src
    assert "mainScript" not in src


def test_a_provider_without_a_path_maps_to_null():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/ScriptPick.java").read_text()
    # Unknown authorities and non-raw download ids return null, and folder()
    # hands that null straight to the dialog so "..." reports no path instead
    # of opening an unrelated directory.
    assert "return null;" in src
    assert "folderPicked(safPath(tree, id), resolve(tree, id))" in src


def test_the_browser_clamp_never_leaves_the_root():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafBrowse.java").read_text()
    assert "public static File up(File current)" in src
    assert "public static boolean under(String path, String dir)" in src
    assert "public static void enter(String dir)" in src
    assert "public static void leave()" in src
    assert "getCanonicalPath" in src
    assert "DISMISS" in src
    # A deleted root returns null so stock's "/" fallback ends the climb
    # instead of looping forever.
    assert "return new File(top).isDirectory() ? current : null;" in src


def test_saf_mode_prefills_the_field_and_opens_the_stock_browser():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    # getContext/startActivity wiring for the folder picker proxy.
    assert "org.vekendian.nexus.ScriptPicker" in src
    assert "pickFolder()" in src
    assert "folderPicked(" in src
    # "..." starts the stock browser at the granted folder, confined.
    assert "setField(dir);" in src
    assert "SafBrowse.enter(dir);" in src
    assert "browse.performClick();" in src
    # A folder with no path does not open some other directory.
    assert "NEED_PATH" in src
    # The field/browser is not used to run the script; Run does that.
    assert "LUA.run" not in src


def test_mode_and_saf_selection_survive_a_reopened_dialog():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    install = src.index("public static void install(")
    body = src[install:src.index("public static boolean isOn()")]
    # A rebuilt dialog paints the state it was left in rather than resetting.
    assert "on = false;" not in body
    assert "folderLabel = null;" not in body
    assert "folderDir = null;" not in body
    assert "picked = null;" not in body
    assert "if (!on) {" in body
    assert "normalText = filePath();" in body
    assert "restoreSafField();" in body
    # The browser clamp itself is per-open and must be released on install.
    assert "SafBrowse.leave();" in body


def test_the_remembered_saf_script_is_put_back_into_the_field():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    helper = src.index("private static void restoreSafField()")
    end = src.index("private static void applyMode()")
    body = src[helper:end]
    assert "String path = picked;" in body
    assert "path = folderDir;" in body
    assert 'setField(path == null ? "" : path);' in body


def test_the_mode_switch_takes_the_file_labels_slot():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    place = src.index("private static void placeModeButton()")
    body = src[place:src.index("private static void placeHelpButton()")]
    # The slot the "File:" label used to occupy: first child of the File row,
    # sized like the "..." button beside it.
    assert "ViewGroup row = (ViewGroup) field.getParent();" in body
    assert "row.addView(switchView, 0, params);" in body
    assert "dp(switchView, 48), dp(switchView, 48)" in body
    # Both views are moved, not rebuilt: ids and listeners must survive.
    assert "detach(switchView);" in body
    assert "new TextView(" not in body
    assert "new Button(" not in body


def test_the_switch_swaps_its_icon_with_the_mode():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    icon = src.index("private static void modeIcon(boolean saf)")
    body = src[icon:src.index("private static void showFolder()")]
    assert '"nexus_bg_mode_saf" : "nexus_bg_mode_normal"' in body
    assert "setBackgroundResource(id)" in body
    # The state is painted through the icon, not as a button label.
    apply = src.index("private static void applyMode()")
    assert "modeIcon(saf);" in src[apply:src.index("private static void modeIcon")]


def test_the_help_icon_moves_to_the_alert_dialogs_button_bar():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    place = src.index("private static void placeHelpButton()")
    body = src[place:src.index("private static View findHelpIcon(")]
    # The bar does not exist until the dialog is shown, so the move is posted
    # from the mode switch and resolves the bar from the attached root.
    assert "anchor.post(new Runnable()" in body
    assert "moveHelpIcon(anchor);" in body
    assert "android.R.id.button1" in body
    assert "bar.addView(icon, 0, params);" in body
    assert "LinearLayout.LayoutParams params" in body
    # The icon keeps its id and stock listener; only its parent changes.
    assert "setOnClickListener" not in body


def test_the_help_icon_is_the_dialogs_own_examples_view():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    finder = src.index("private static View findHelpIcon(")
    body = src[finder:src.index("private static void detach(")]
    # @id/examples has no compile-time constant here, so it is resolved by
    # name from the dialog's root context...
    assert '"examples", "id"' in body
    assert "root.findViewById(id)" in body
    # ...and a sibling scan is gone: the mode switch is an icon too, so
    # "first ImageView in the row" would grab the wrong view.
    assert "ImageView" not in body


def test_the_picked_script_still_names_the_stock_browser():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    assert "private static View siblingAfter(View field, View folder)" in src
    assert "browse = siblingAfter(file, folder);" in src
    # The button's text is cleared once at install; the glyph is the label.
    assert "clearBrowseText(browse);" in src
    helper = src.index("private static void clearBrowseText(View view)")
    assert '((TextView) view).setText("")' in src[helper:]


def test_run_requires_a_real_file_inside_the_granted_folder():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    assert "public static boolean beforeRun()" in src
    assert "SafBrowse.under(path, folderDir)" in src
    assert "new File(path).isFile()" in src
    # Normal Mode is never blocked.
    assert "if (!on) {" in src


def test_the_field_mirror_rules_out_a_path_outside_the_folder():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    assert "private static final class Mirror implements TextWatcher" in src
    assert "!SafBrowse.under(value, dir)" in src
    # The folder path itself written into the field is not a script.
    assert "value.equals(dir)" in src


def test_switching_back_to_normal_mode_restores_the_field():
    src = (RES_DIR / "java/host/org/vekendian/nexus/saf/SafMode.java").read_text()
    assert "normalText = filePath();" in src
    assert "setField(normalText);" in src
    # Leaving SAF Mode does not throw the grant away: switching back in
    # restores the same folder and script.
    toggle = src.index("public void onClick(View view)")
    body = src[toggle:src.index("private static void restoreSafField()")]
    assert "picked = null;" not in body
    assert "folderDir = null;" not in body

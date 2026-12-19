"""Device-reported fixes: sidecar provisioning, duplicated settings
icons, f.w() dialog chrome, parallel-search fallback, accent setting.

Each item was found by running the build on a real rooted device:
the Debug tab said the engine was unavailable (nothing installed
the sidecar), Parallel search dismissed the dialog into nothing
with no workers attached, float Settings showed GG's stock icon
layered over the Nexus one, the power card / float frame stayed
Nexus orange with no way to switch to Material You, and dialogs
shown outside the f.t funnel (e.g. the daemon "Fix it" dialog)
kept the stock chrome.
"""

from __future__ import annotations

import json
from pathlib import Path

from ggtree import gg_tree

import pytest

from nexus.ids import Ids
from nexus.layout import SETTINGS_ROWS, transform_main
from nexus.smali import (CONFIG_P_NOOP_ANCHOR, COUNT_NEW, DIALOG_W_ANCHOR,
                         _ARRAY_NEXUS, transform_config_adapter_p_noop,
                         transform_dialog_w)

ROOT = Path(__file__).resolve().parent.parent
GG_TREE = gg_tree()
HOST = ROOT / "resources/java/host/org/vekendian/nexus/modules"


def _ids() -> Ids:
    return Ids.load(ROOT / "nexus_ids.json", "")


def test_stock_settings_icons_disabled():
    fixture = CONFIG_P_NOOP_ANCHOR + "\n\n    return-void\n.end method\n"
    out = transform_config_adapter_p_noop(fixture)
    assert "nexus_no_stock_icons" in out
    assert out.index("return-void") < out.index("getId()I")
    assert transform_config_adapter_p_noop(out) == out


def test_dialog_w_gets_funnel_chrome():
    fixture = DIALOG_W_ANCHOR + "\n    :try_end_0\n.end method\n"
    out = transform_dialog_w(fixture, _ids())
    assert "nexus_w_pos_done" in out
    assert "nexus_bg_dialog" not in out  # rendered to the pinned id
    assert "0x7f040073" in out and "0x7f040074" in out
    assert out.index("setBackgroundDrawable") < out.index("Dialog;->show()V")
    assert transform_dialog_w(out, _ids()) == out


def test_accent_row_wiring():
    assert "nexus_row_accent" in _ARRAY_NEXUS
    assert "0x12" in COUNT_NEW
    rows = {r[0]: r for r in SETTINGS_ROWS}
    assert "nexus_row_accent" in rows
    assert rows["nexus_row_accent"][1] == "@string/nexus_str_accent"
    lock = json.loads((ROOT / "nexus_ids.json").read_text())
    assert lock["nexus"]["id"]["nexus_row_accent"] == "0x7f05019c"
    strings = (ROOT / "resources/res/values/nexus_strings.xml").read_text()
    for name in ("nexus_str_accent", "nexus_str_accent_nexus"):
        assert f'name="{name}"' in strings
    assert (ROOT / "resources/res/drawable/nexus_ic_palette.xml").is_file()


def test_sidecar_raw_resources_pinned_and_present():
    lock = json.loads((ROOT / "nexus_ids.json").read_text())
    assert lock["nexus"]["raw"]["ydw_pwatch_arm64"] == "0x7f080022"
    assert lock["nexus"]["raw"]["ydw_pwatch_x86_64"] == "0x7f080023"
    for abi in ("arm64", "x86_64"):
        blob = ROOT / f"resources/res/raw/ydw_pwatch_{abi}"
        assert blob.is_file(), f"run build-native.sh ({abi} sidecar missing)"
        assert blob.read_bytes()[:4] == b"\x7fELF"


def test_java_sidecar_and_parallel_fallback_paths():
    watch = (HOST / "WatchHost.java").read_text()
    assert "ensureInstalled" in watch
    assert "ydw_pwatch_arm64" in watch
    assert "android.ext.e2" in watch and "launchSidecar" in watch
    host = (HOST / "NexusHost.java").read_text()
    scan = (HOST / "ScanHost.java").read_text()
    assert "WatchHost.launchSidecar" in scan
    # Parallel intercept consults the fleet cache before taking the
    # search, and declines into the stock single search when empty.
    assert "fleetCache" in host
    assert "nexus_str_search_no_workers_single" in host
    assert "applyPowerCardAccent" in host
    assert "tintFloatFrame" in host
    assert "showAccentPicker" in host


@pytest.mark.skipif(not GG_TREE.is_dir(), reason="no stock GG tree on disk")
def test_real_tree_dialog_w_and_p_noop():
    f_src = (GG_TREE / "smali/android/ext/f.smali").read_text(encoding="utf-8")
    out = transform_dialog_w(f_src, _ids())
    assert "nexus_w_pos_done" in out
    assert transform_dialog_w(out, _ids()) == out
    ca = (GG_TREE / "smali/android/ext/ConfigListAdapter.smali").read_text(
        encoding="utf-8")
    out2 = transform_config_adapter_p_noop(ca)
    assert "nexus_no_stock_icons" in out2


def test_n1_x86_64_format_and_no_watch_button():
    from nexus.smali import transform_n1
    ids = _ids()
    src = GG_TREE / "smali/android/ext/n1.smali"
    if not src.is_file():
        pytest.skip("no stock GG tree on disk")
    out = transform_n1(src.read_text(encoding="utf-8"), ids)
    assert "nexus_x64_format" in out
    assert '"X86_64"' in out
    assert "disasmLong" in out
    assert "nexus_watch_btn" not in out and "watchButtonListener" not in out
    assert transform_n1(out, ids) == out


def test_q0b_x86_search_checkbox():
    """Round 12: the search dialog grows an eighth format checkbox
    (bit 14) so x86_64 opcodes can be picked for the values list."""
    from nexus.smali import transform_q0b_x86
    ids = _ids()
    src = GG_TREE / "smali/android/ext/q0$b.smali"
    if not src.is_file():
        pytest.skip("no stock GG tree on disk")
    out = transform_q0b_x86(src.read_text(encoding="utf-8"), ids)
    assert "nexus_x86_check_label" in out
    assert "        0x4000\n" in out
    assert ids.hex("nexus_x86_check") in out
    assert "const/16 p1, 0x8" in out and "const/16 v0, 0x8" in out
    assert transform_q0b_x86(out, ids) == out


def test_filter_search_x86_checkbox_layout():
    from nexus.layout import transform_gg_surface, transform_filter_search_x86
    arm8 = ('<android.fix.CheckBox android:textAppearance="@style/SmallText" '
            'android:layout_gravity="start|center" android:id="@id/value_arm8" '
            'android:layout_width="wrap_content" android:layout_height="wrap_content" '
            'android:text="@string/format_asm_opcodes" />\n')
    fixture = arm8 + "</android.fix.LinearLayout>\n"
    out = transform_gg_surface(fixture, "service_filter_search.xml")
    assert out.count('android:id="@id/nexus_x86_check"') == 1
    assert out.index("value_arm8") < out.index("nexus_x86_check")
    assert transform_filter_search_x86(out) == out


def test_agent_tab_index_shift_transforms():
    """Round 12: stock tab-index comparisons (Search=1, Saved=2,
    Memory=3) shift by the inserted Agent tab everywhere GG picks a
    format mask or branches on the current tab."""
    from nexus.smali import (transform_editor_listener_tabs,
                             transform_hex_converter_tabs,
                             transform_item_context_tabs, transform_n1,
                             transform_n1_b)
    ids = _ids()
    cases = [
        ("smali/android/ext/HexConverter.smali", transform_hex_converter_tabs),
        ("smali/android/ext/ItemContextMenu.smali", transform_item_context_tabs),
        ("smali/android/ext/EditorListener$b.smali", transform_editor_listener_tabs),
    ]
    for rel, fn in cases:
        src = GG_TREE / rel
        if not src.is_file():
            pytest.skip("no stock GG tree on disk")
        out = fn(src.read_text(encoding="utf-8"))
        assert "nexus_tab_shift" in out, rel
        assert fn(out) == out, rel
    n1_src = GG_TREE / "smali/android/ext/n1.smali"
    n1b_src = GG_TREE / "smali/android/ext/n1$b.smali"
    if n1_src.is_file() and n1b_src.is_file():
        out = transform_n1(n1_src.read_text(encoding="utf-8"), ids)
        assert "nexus_tab_shift" in out and "nexus_x64_optin" in out
        assert "nexus_x86_saved_slot" in out
        assert "nexus_x86_saved_list" in out
        assert "nexus_span_ink" in out and "0x7f020012" in out
        assert out.count("disasmLong") >= 2
        assert transform_n1(out, ids) == out
        out_b = transform_n1_b(n1b_src.read_text(encoding="utf-8"))
        assert "nexus_x64_optin" in out_b and "-0x7e7f" in out_b
        assert "nexus_x86_saved_list" in out_b
        assert "nexus_x86_saved_clear" in out_b
        assert transform_n1_b(out_b) == out_b


def test_x64_prefix_combine_and_mem_reorder():
    """Round 13: prefix is X64 (not X, which Xor keeps); the n1.c
    slot combines ARM64 + x86_64 instead of x86 overriding ARM64;
    the full Value Format dialog lists x86_64 just below
    ARM (x64) (display order only, bits unchanged)."""
    from nexus.smali import transform_n1, transform_n1_b
    ids = _ids()
    src = GG_TREE / "smali/android/ext/n1.smali"
    src_b = GG_TREE / "smali/android/ext/n1$b.smali"
    if not src.is_file() or not src_b.is_file():
        pytest.skip("no stock GG tree on disk")
    out = transform_n1(src.read_text(encoding="utf-8"), ids)
    assert '"X64"' in out
    assert "nexus_x86_combine" in out and "nexus_mem_reorder" in out
    assert transform_n1(out, ids) == out
    out_b = transform_n1_b(src_b.read_text(encoding="utf-8"))
    assert "nexus_x86_mem_reorder" in out_b and "nexus_mem_loop" in out_b
    assert transform_n1_b(out_b) == out_b


def test_scroll_chrome_and_selection_accent():
    """Round 13: overscroll glow, scrollbar thumb and the text
    selection highlight/handles follow the runtime accent instead
    of the static orange theme token."""
    host = (HOST / "NexusHost.java").read_text(encoding="utf-8")
    for needle in ("applyScrollChrome", "getEdgeEffectFactory",
                   "mScrollBarThumb", "applySelectionLook",
                   "setHighlightColor", "loadHandleDrawables"):
        assert needle in host, needle
    import xml.etree.ElementTree as ET
    for name in ("nexus_ic_handle_left", "nexus_ic_handle_center",
                 "nexus_ic_handle_right"):
        ET.fromstring((ROOT / "resources/res/drawable"
                       / f"{name}.xml").read_text(encoding="utf-8"))
    styles = (ROOT / "resources/res/values/nexus_styles.xml").read_text(
        encoding="utf-8")
    assert "textSelectHandleLeft" in styles
    assert "@color/nexus_highlight" in styles
    from nexus.layout import STYLES_ITEMS, STYLES_NEW
    for item in STYLES_ITEMS:
        assert item in STYLES_NEW


def test_round14_tab_shift_scrollbar_and_case():
    """Round 14: $h visibility checks shift by the Agent tab
    (info_mem/Value Format on Memory, saved_format on Saved,
    info_cnt on Search); scrollbar thumb is a theme drawable;
    handles fall back to palette ink; disassembly is uppercased
    except the x in 0x."""
    from nexus.debugtab import transform_main_service_h
    src = GG_TREE / "smali/android/ext/MainService$h.smali"
    if src.is_file():
        out = transform_main_service_h(src.read_text(encoding="utf-8"))
        assert "nexus_tab_shift_h" in out
        assert transform_main_service_h(out) == out
    host = (HOST / "NexusHost.java").read_text(encoding="utf-8")
    assert "toDisplayCase" not in host  # lives in X86Disasm, not host
    disasm = (ROOT / "resources/java/host/org/vekendian/nexus/disasm"
              / "X86Disasm.java").read_text(encoding="utf-8")
    assert "toDisplayCase" in disasm and "charAt(i - 1) == '0'" in disasm
    thumb = (ROOT / "resources/res/drawable"
             / "nexus_scrollbar_thumb.xml").read_text(encoding="utf-8")
    assert "state_pressed" in thumb
    handle = (ROOT / "resources/res/drawable"
              / "nexus_ic_handle_center.xml").read_text(encoding="utf-8")
    assert "@color/nexus_text" in handle
    from nexus.layout import (GG_SCROLL_ATTRS, STYLES_ITEMS, STYLES_NEW,
                              transform_gg_surface)
    assert GG_SCROLL_ATTRS == [
        'android:scrollbarThumbHorizontal="@drawable/nexus_scrollbar_thumb"',
        'android:scrollbarThumbVertical="@drawable/nexus_scrollbar_thumb"']
    fixture = '<android.fix.ListView android:id="@id/addr_list" />\n'
    out = transform_gg_surface(fixture, "service_saved_item.xml")
    assert 'android:scrollbarThumbVertical="@drawable/nexus_scrollbar_thumb"' in out
    for item in STYLES_ITEMS:
        assert item in STYLES_NEW


def test_round15_x64_copy_and_colour():
    """Round 15: Copy X86_64 opcode entry in ItemContextMenu;
    nexus_x64 token + NexusHost.x64Color helper; row combine
    adds "; " spacing and colours only the x86_64 span."""
    from nexus.smali import transform_item_context_x86, transform_n1
    ids = _ids()
    src = GG_TREE / "smali/android/ext/ItemContextMenu.smali"
    if src.is_file():
        out = transform_item_context_x86(src.read_text(encoding="utf-8"))
        assert "nexus_x64_copy" in out
        assert out.count("const/4 v2, 0x4") >= 1
        assert "disasmLong" in out and '"X86_64"' in out
        assert transform_item_context_x86(out) == out
    n1 = GG_TREE / "smali/android/ext/n1.smali"
    if n1.is_file():
        out = transform_n1(n1.read_text(encoding="utf-8"), ids)
        assert "SpannableStringBuilder" in out
        assert "ForegroundColorSpan" in out
        assert "x64Color" in out
    host = (HOST / "NexusHost.java").read_text(encoding="utf-8")
    assert "public static int x64Color()" in host
    assert '"nexus_x64"' in host
    light = (ROOT / "resources/res/values/nexus_colors.xml").read_text(
        encoding="utf-8")
    night = (ROOT / "resources/res/values-night/nexus_colors.xml").read_text(
        encoding="utf-8")
    assert 'name="nexus_x64"' in light and 'name="nexus_x64"' in night


def test_dialog_checkbox_order_and_text_remap():
    """Round 12: CompoundButton (checkbox/radio/switch) must be
    matched before Button in the dialog walk — CheckBox extends
    Button, so the old order left search-dialog checkboxes orange
    and painted their labels with on-pill ink (dark-on-dark)."""
    host = (HOST / "NexusHost.java").read_text(encoding="utf-8")
    walk = host[host.index("tintAllDialogButtonsNode"):]
    walk = walk[:walk.index("tintDialogText", 50)]
    assert walk.index("instanceof android.widget.Switch") \
        < walk.index("instanceof Button")
    assert walk.index("instanceof android.widget.CompoundButton") \
        < walk.index("instanceof Button")
    # RadioButton takes the radio selector, plain compound buttons the
    # checkbox one; ToggleButton (own track/thumb) is left alone.
    look = host[host.index("applyCheckboxLook"):]
    look = look[:look.index("paletteRemap", 50)]
    assert '"nexus_ic_radio"' in look and '"nexus_ic_checkbox"' in look
    assert "ToggleButton" in look
    # Dialog text: palette remap covers compound-button labels and
    # edit-field text/hints, not just plain TextViews.
    assert "paletteRemap(wrapped)" in host
    dlg = host[host.index("tintDialogTextNode"):]
    dlg = dlg[:dlg.index("tintModeButton", 50)]
    assert "CompoundButton" in dlg and "getHintTextColors" in dlg
    assert "0xFFFFFFFF" in dlg and "0xFFAAAAAA" in dlg
    # White foreground spans (n1.g() entries 0-3) are rewritten too.
    assert "fixWhiteSpans" in dlg and "ForegroundColorSpan" in host


def test_address_item_has_no_debug_button():
    """The per-row debug button was removed (Round 11); the row layout
    the surface transform emits must not resurrect it."""
    from nexus.layout import transform_gg_surface
    fixture = ('<android.fix.LinearLayout>\n'
               '<android.fix.CheckBox android:id="@id/ch" '
               'android:layout_width="wrap_content" />\n'
               '</android.fix.LinearLayout>\n')
    out = transform_gg_surface(fixture, "service_address_item.xml")
    assert "nexus_watch_btn" not in out
    assert "@id/ch" in out


def test_row_colours_follow_accent_selected_darker():
    from nexus.smali import transform_row_tints
    host = (HOST / "NexusHost.java").read_text()
    assert "rowSelectedColor" in host and "rowHighlightColor" in host
    # Selected (97 alpha) must be darker than highlight (41 alpha).
    assert "accentWithAlpha(context, 97)" in host
    assert "accentWithAlpha(context, 41)" in host
    b3 = GG_TREE / "smali/android/ext/b3.smali"
    if not b3.is_file():
        pytest.skip("no stock GG tree on disk")
    out = transform_row_tints(b3.read_text(encoding="utf-8"),
                              "smali/android/ext/b3.smali")
    assert "rowSelectedColor" in out and "rowHighlightColor" in out
    assert "-0x7f8bbd6c" not in out and "-0x7f6b6bbe" not in out
    assert transform_row_tints(out, "smali/android/ext/b3.smali") == out


def test_accent_follow_system_string_and_fallbacks():
    strings = (ROOT / "resources/res/values/nexus_strings.xml").read_text()
    assert '<string name="nexus_str_theme_follow">Follow system</string>' in strings
    host = (HOST / "NexusHost.java").read_text()
    assert "getWallpaperColors" in host  # API 27-30 follow-system fallback
    assert "system_accent1_300" in host


def test_float_ring_replaces_the_static_orange_frame_when_tinted():
    """The layout background is the static orange ring drawable. Follow-system
    paints the dynamic ring into the foreground; leaving the orange background
    underneath made the ring edge read slightly orange."""
    host = (HOST / "NexusHost.java").read_text(encoding="utf-8")
    layer = host[host.index("private static void applyFrameLayer("):]
    layer = layer[:layer.index("private static void clipFloatIcon(")]
    assert "iconView.setForeground(layer);" in layer
    assert "iconView.setBackground(null);" in layer
    assert layer.index("setBackground(null);") < layer.index("setForeground(layer);")
    frame = host[host.index("public static void tintFloatFrame(View iconView)"):]
    frame = frame[:frame.index("private static void applyFrameLayer(")] if "private static void applyFrameLayer(" in frame else frame[:frame.index("/** Stamp the frame ring")] if "/** Stamp the frame ring" in frame else frame
    # The material branch still builds the ring from the live accent colour.
    assert "int accent = accentColor(context);" in frame
    assert "ring.setStroke(" in frame and ", accent);" in frame


def test_power_card_accent_refresh_hook():
    """The card re-applies its accent on every tab settle (nexusApplyTab
    tail), not only on power toggles and picker taps."""
    host = (HOST / "NexusHost.java").read_text()
    assert "refreshPowerCardAccent" in host
    smali = (ROOT / "nexus/smali.py").read_text()
    assert "refreshPowerCardAccent(Landroid/app/Activity;)V" in smali


def test_live_theme_is_forced_into_la_b_and_toast_palette_is_wrapped():
    """Changing appearance without restart must reach La/b's cached config and
    NexusToast's palette: syncLaBConfig initializes/replaces d, the La/b smali
    hooks force g() and ensure getResources() has d, and toast/accent resolve
    colours through wrapUiMode while prefs still come from the raw context."""
    from nexus.profile import PROFILE_DIR, Profile

    host = (HOST / "NexusHost.java").read_text(encoding="utf-8")
    assert "public static void applyUiModeToConfig(Configuration cfg)" in host
    assert "public static void ensureLaBConfig()" in host
    assert "syncLaBConfig(value)" in host
    assert "new Configuration((Configuration) value)" in host
    assert "field.set(null, cfg)" in host
    # accentColor resolves palette/colour through the wrapped UI context.
    assert "Context ui = wrapUiMode(" in host
    assert "ui.getColor(id)" in host
    toast = (HOST / "NexusToast.java").read_text(encoding="utf-8")
    assert "NexusHost.wrapUiMode(base)" in toast
    assert "showText(Context context, String message, int duration)" in toast
    profile = Profile.load(PROFILE_DIR / "gg-101.4.json")
    assert profile.file("theme_wrapper") == "smali/a/b.smali"
    assert profile.file("tools_toast") == "smali/android/ext/Tools$b.smali"
    assert profile.file("exception_toast") == "smali/android/ext/n0$g.smali"


def test_la_b_smali_forces_ui_mode_and_initializes_config():
    from nexus.smali import transform_la_b_live_theme

    src = GG_TREE / "smali/a/b.smali"
    if not src.is_file():
        pytest.skip("no stock GG tree on disk")
    out = transform_la_b_live_theme(src.read_text(encoding="utf-8"))
    assert "NexusHost;->applyUiModeToConfig" in out
    assert "NexusHost;->ensureLaBConfig" in out
    g_start = out.index(
        ".method public static g(Landroid/content/res/Configuration;Ljava/util/Locale;)V")
    g = out[g_start:out.index(".end method", g_start)]
    assert g.index("La/b;->c(") < g.index("applyUiModeToConfig")
    r_start = out.index(
        ".method public getResources()Landroid/content/res/Resources;")
    res = out[r_start:out.index(".end method", r_start)]
    assert (res.index("La/b;->d:Landroid/content/res/Configuration;")
            < res.index("if-nez v0, :cond_nexus_lab_ready")
            < res.index("ensureLaBConfig")
            < res.index("\n    :cond_nexus_lab_ready\n"))
    assert transform_la_b_live_theme(out) == out


def test_stock_toast_sites_route_through_nexus_toast():
    from nexus.smali import transform_n0_g_toast, transform_tools_b_toast

    sites = (("smali/android/ext/Tools$b.smali", transform_tools_b_toast),
             ("smali/android/ext/n0$g.smali", transform_n0_g_toast))
    for rel, transform in sites:
        src = GG_TREE / rel
        if not src.is_file():
            pytest.skip("no stock GG tree on disk")
        original = src.read_text(encoding="utf-8")
        assert "Toast;->makeText" in original
        out = transform(original)
        assert "Lorg/vekendian/nexus/modules/NexusToast;->showText" in out
        assert "Toast;->makeText" not in out
        assert transform(out) == out
    blank = GG_TREE / "smali/android/ext/p2$a$a.smali"
    if blank.is_file():
        text = blank.read_text(encoding="utf-8")
        assert text.count("Toast;->makeText") == 1
        assert 'const-string v1, " "' in text


def test_theme_setting_wiring():
    """Light/Dark/Follow-system in the app Settings tab: row + dispatch
    + picker + uiMode override application."""
    from nexus.layout import SETTINGS_ROWS
    from nexus.smali import COUNT_NEW, _ARRAY_NEXUS
    rows = {r[0]: r for r in SETTINGS_ROWS}
    assert rows["nexus_row_theme"][1] == "@string/nexus_str_theme"
    assert "nexus_row_theme" in _ARRAY_NEXUS
    assert "0x12" in COUNT_NEW
    strings = (ROOT / "resources/res/values/nexus_strings.xml").read_text()
    for name in ("nexus_str_theme", "nexus_str_theme_follow",
                 "nexus_str_theme_light", "nexus_str_theme_dark"):
        assert f'name="{name}"' in strings
    assert (ROOT / "resources/res/drawable/nexus_ic_theme.xml").is_file()
    host = (HOST / "NexusHost.java").read_text()
    assert "showThemePicker" in host and "wrapUiMode" in host
    assert "UI_MODE_NIGHT_MASK" in host
    assert "createConfigurationContext" in host
    smali = (ROOT / "nexus/smali.py").read_text()
    assert "showThemePicker(Landroid/content/Context;)V" in smali


def test_dialog_height_clamp_wired():
    """Every dialog path clamps window height at 85% of the screen:
    the f.t funnel, f.w, and NexusHost.showDialog all call
    clampDialogHeight; LinkDialog secondaries share styleQuiet."""
    host = (ROOT / "resources/java/host/org/vekendian/nexus/modules/NexusHost.java").read_text()
    assert host.count("clampDialogHeight") >= 2  # definition + showDialog call
    smali = (ROOT / "nexus/smali.py").read_text()
    assert smali.count("clampDialogHeight") >= 2  # f.t and f.w templates
    link = (ROOT / "resources/java/host/org/vekendian/nexus/link/LinkDialog.java").read_text()
    assert "styleQuiet(button)" in link
    assert "styleQuiet(close)" in link
    assert "actionPill" not in link

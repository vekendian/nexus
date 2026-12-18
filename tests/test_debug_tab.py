"""The Debug tab (fifth tab): transforms, ids, and the pwatch host seam.

The stock-shape transforms are exercised against synthetic fixtures built
from the same anchor constants the transforms use, plus — when a decoded
GG 101.4 tree is on disk (``GG_TREE``) — against the real thing, the same
pattern as test_modules_ui. What these cannot assert: that the tab renders
or a watchpoint traps. That needs a rooted device (§5.2 spikes).
"""

from __future__ import annotations

import re
import shutil
import subprocess
from pathlib import Path

from ggtree import gg_tree

import pytest

from nexus.debugtab import (AGENT_N_ANCHOR, C1_SHOW_ANCHOR, CLONE_LOOP_ANCHOR,
                            DEBUG_H_ANCHOR, DEBUG_N_ANCHOR, D_ANCHOR,
                            H_TAB_S_ANCHOR, H_TAB_V_ANCHOR, H_TAB_W_ANCHOR,
                            H_TAB_Z_ANCHOR, Q1_DIDX_ANCHOR, Z0_ANCHOR, Z0_NEW,
                            transform_main_service, transform_main_service_h,
                            transform_service_dialog)
from nexus.tree import RES_DIR

ROOT = Path(__file__).resolve().parent.parent
GG_TREE = gg_tree()
JAVA = RES_DIR / "java"


class _Ids:
    _NEXUS = {
        "nexus_tab_debug": "0x7f050194",
        "nexus_debug_tab_icon": "0x7f050195",
        "nexus_panel_debug": "0x7f050196",
        "nexus_tab_agent": "0x7f05019f",
        "nexus_agent_tab_icon": "0x7f0501a0",
        "nexus_panel_agent": "0x7f0501a1",
    }
    _GG = {"toolbar_row": "0x7f05013d"}

    def hex(self, name):
        return self._NEXUS[name]

    def gg(self, name):
        return self._GG[name]


SERVICE_DIALOG_FIXTURE = """<?xml version="1.0" encoding="utf-8"?>
<android.fix.TabHost android:orientation="vertical" android:layout_width="fill_parent" android:layout_height="fill_parent">
    <android.fix.LinearLayout android:orientation="vertical" android:layout_width="fill_parent" android:layout_height="fill_parent">
        <android.fix.LinearLayout android:id="@id/tabs" android:layout_width="fill_parent" android:layout_height="wrap_content">
            <android.fix.LinearLayout android:visibility="gone" android:layout_width="wrap_content" android:layout_height="wrap_content">
                <android.fix.FrameLayout android:layout_gravity="center" android:id="@id/config_tab" android:layout_width="wrap_content" android:layout_height="wrap_content" android:minHeight="48.0dip">
                    <android.fix.ImageView android:layout_gravity="center" android:id="@id/config_tab_icon" android:padding="12.0dip" android:layout_width="48.0dip" android:layout_height="48.0dip" android:src="@drawable/ic_tune_white_24dp" />
                </android.fix.FrameLayout>
                <android.fix.FrameLayout android:layout_gravity="center" android:id="@id/memory_tab" android:layout_width="wrap_content" android:layout_height="wrap_content">
                    <android.fix.ImageView android:layout_gravity="center" android:id="@id/memory_tab_icon" android:padding="12.0dip" android:layout_width="48.0dip" android:layout_height="48.0dip" android:src="@drawable/ic_format_list_bulleted_white_24dp" />
                </android.fix.FrameLayout>
            </android.fix.LinearLayout>
        </android.fix.LinearLayout>
        <android.fix.FrameLayout android:id="@android:id/tabcontent" android:layout_width="fill_parent" android:layout_height="0.0dip" android:layout_weight="1.0">
            <android.fix.LinearLayout android:orientation="vertical" android:id="@id/saved_page" android:layout_width="fill_parent" android:layout_height="fill_parent">
                <android.fix.ListView android:id="@id/saved_list" android:layout_width="fill_parent" android:layout_height="wrap_content" />
            </android.fix.LinearLayout>
        </android.fix.FrameLayout>
        <android.fix.TextButtonView android:id="@id/status_bar" android:layout_width="fill_parent" android:layout_height="wrap_content" />
    </android.fix.LinearLayout>
</android.fix.TabHost>
"""


def test_service_dialog_gains_template_and_page_once():
    out = transform_service_dialog(SERVICE_DIALOG_FIXTURE)
    assert out.count('android:id="@id/nexus_tab_debug"') == 1
    assert out.count('android:id="@id/nexus_debug_tab_icon"') == 1
    assert out.count('android:id="@id/nexus_panel_debug"') == 1
    assert '@drawable/nexus_ic_bug' in out
    assert out.count('android:id="@id/nexus_tab_agent"') == 1
    assert out.count('android:id="@id/nexus_agent_tab_icon"') == 1
    assert out.count('android:id="@id/nexus_panel_agent"') == 1
    assert '@drawable/nexus_ic_agent' in out
    # Placement: templates inside the hidden container, pages inside
    # tabcontent (before status_bar).
    assert out.index('memory_tab') < out.index('nexus_tab_debug')
    assert out.index('config_tab') < out.index('nexus_tab_agent')
    assert out.index('tabcontent') < out.index('nexus_panel_debug') < out.index('status_bar')
    assert out.index('tabcontent') < out.index('nexus_panel_agent') < out.index('status_bar')
    # Idempotent: a second pass changes nothing.
    assert transform_service_dialog(out) == out


def test_main_service_gains_fifth_tab_and_clone_branch():
    fixture = (DEBUG_N_ANCHOR + "\n\n" + AGENT_N_ANCHOR + "\n\n"
               + CLONE_LOOP_ANCHOR + "\n\n" + Q1_DIDX_ANCHOR + "\n\n"
               + C1_SHOW_ANCHOR + "\n\n"
               + Z0_ANCHOR + "\n\n" + D_ANCHOR + "\n")
    out = transform_main_service(fixture, _Ids())
    assert 'const-string v0, "debug"' in out
    assert "0x7f050195" in out and "0x7f050196" in out
    assert ":cond_nexus_debug" in out and "0x7f050194" in out
    assert 'const-string v8, "agent"' in out
    assert "0x7f0501a0" in out and "0x7f0501a1" in out
    assert ":cond_nexus_agent" in out and "0x7f05019f" in out
    assert "nexus_agent_didx" in out
    assert "nexusDebugTab" in out
    assert "0x7f05013d" in out  # toolbar_row resolved by name


def test_h_hook_calls_the_delegate_at_the_tail():
    fixture = (DEBUG_H_ANCHOR + "\n" + H_TAB_S_ANCHOR + "\n"
               + H_TAB_Z_ANCHOR + "\n" + H_TAB_V_ANCHOR + "\n"
               + H_TAB_W_ANCHOR + "\n")
    out = transform_main_service_h(fixture)
    assert out.count("nexusDebugTab") == 1
    assert "MainService$h;->a:Landroid/ext/MainService;" in out
    assert "nexus_tab_shift_h" in out
    assert transform_main_service_h(out) == out


def test_real_tree_transforms_when_present():
    src = GG_TREE / "res/layout/service_dialog.xml"
    if not src.is_file():
        pytest.skip("no stock GG tree on disk")
    out = transform_service_dialog(src.read_text(encoding="utf-8"))
    assert out.count('android:id="@id/nexus_tab_debug"') == 1
    ms = (GG_TREE / "smali/android/ext/MainService.smali").read_text(encoding="utf-8")
    from nexus.ids import Ids
    ids = Ids.load(ROOT / "nexus_ids.json",
                   (GG_TREE / "res/values/public.xml").read_text(encoding="utf-8"))
    out2 = transform_main_service(ms, ids)
    assert 'const-string v0, "debug"' in out2


def test_bug_icon_and_pins_exist():
    icon = RES_DIR / "res/drawable/nexus_ic_bug.xml"
    assert icon.is_file()
    import xml.etree.ElementTree as ET
    ET.fromstring(icon.read_text(encoding="utf-8"))
    import json
    lock = json.loads((ROOT / "nexus_ids.json").read_text())
    for name in ("nexus_tab_debug", "nexus_debug_tab_icon", "nexus_panel_debug"):
        assert name in lock["nexus"]["id"], name
    assert "nexus_ic_bug" in lock["nexus"]["drawable"]
    strings = (RES_DIR / "res/values/nexus_strings.xml").read_text(encoding="utf-8")
    assert 'name="nexus_str_tab_debug">Debug<' in strings


def test_debug_host_renders_the_panel_and_validates_specs():
    src = (JAVA / "host/org/vekendian/nexus/debug/DebugHost.java").read_text()
    assert "onTabShown" in src and "onTabHidden" in src
    assert "nexus_panel_debug" in src
    # Round 12: the panel shows only the work-in-progress note; engine
    # and watch/scan status lines are gone (WatchHost itself remains).
    assert "nexus_str_debug_wip" in src
    assert "WatchHost" not in src and "ScanHost" not in src
    assert "engineAvailable" not in src and "No watches yet" not in src
    assert "infoLine(" in src and '"nexus_text2"' in src
    assert "actionButton(" not in src and "showAddDialog" not in src
    assert "showScanDialog" not in src
    watch = (JAVA / "host/org/vekendian/nexus/modules/WatchHost.java").read_text()
    for call in ("WatchSpec.validateType", "WatchSpec.validateLen",
                 "WatchSpec.validateMode", "WatchSpec.validateTarget"):
        assert call in watch, call
    for old in ("bad-type", "bad-len", "bad-mode", "bad-address"):
        assert old not in watch, old
    assert "engine-unavailable" in watch
    spec = (JAVA / "host/org/vekendian/nexus/modules/WatchSpec.java").read_text()
    for message in ("bad watch type: ", "bad watch len: ", "bad watch mode: ",
                    "bad watch address: ", "bad watch spec: "):
        assert message in spec, message


def test_nexus_anim_scale_math(tmp_path):
    """scaledDuration is pure Java: compile NexusAnim and run the cases
    for real instead of asserting on source text."""
    javac, java = shutil.which("javac"), shutil.which("java")
    if not (javac and java):
        pytest.skip("no JDK on this machine")
    src = JAVA / "host/org/vekendian/nexus/modules/NexusAnim.java"
    android_jar = ROOT / "tools/android-34.jar"
    work = tmp_path / "anim"
    work.mkdir()
    (work / "Runner.java").write_text(
        "public class Runner {\n"
        "  public static void main(String[] a) throws Exception {\n"
        "    Class<?> c = Class.forName(\"org.vekendian.nexus.modules.NexusAnim\");\n"
        "    java.lang.reflect.Method m = c.getMethod(\"scaledDuration\", long.class, float.class);\n"
        "    System.out.println(m.invoke(null, 150L, 0f));\n"
        "    System.out.println(m.invoke(null, 150L, 1f));\n"
        "    System.out.println(m.invoke(null, 220L, 2f));\n"
        "    System.out.println(m.invoke(null, 10000L, 1f));\n"
        "    System.out.println(m.invoke(null, 0L, 1f));\n"
        "  }\n"
        "}\n", encoding="utf-8")
    subprocess.run([javac, "-nowarn", "-proc:none",
                    "-classpath", str(android_jar),
                    "-d", str(work), str(src), str(work / "Runner.java")],
                   check=True, capture_output=True)
    out = subprocess.run([java, "-cp", f"{work}:{android_jar}", "Runner"],
                         check=True, capture_output=True)
    assert out.stdout.decode().split() == ["0", "150", "440", "600", "0"]


def test_h_hook_uses_virtual_dispatch_for_the_delegate():
    """Regression (found on emulator): nexusDebugTab is a public virtual
    method on MainService; invoke-direct from MainService$h throws
    IncompatibleClassChangeError the first time onTabChanged fires."""
    from nexus.debugtab import DEBUG_H_NEW
    assert "invoke-virtual {v1, v0}, Landroid/ext/MainService;->nexusDebugTab(I)V" in DEBUG_H_NEW
    assert "invoke-direct {v1, v0}, Landroid/ext/MainService;->nexusDebugTab" not in DEBUG_H_NEW


def test_z0_grown_and_d_size_restored():
    """Regression (found on emulator): q1() indexes z0[currentTab-1];
    with stock length 3, switching to Debug (tab 4) throws
    ArrayIndexOutOfBoundsException: length=3; index=3 and kills the
    process. z0 grows to 4; the shared size register is restored to 3
    before D's allocation so D keeps its stock length. Idempotent."""
    fixture = (DEBUG_N_ANCHOR + "\n\n" + AGENT_N_ANCHOR + "\n\n"
               + CLONE_LOOP_ANCHOR + "\n\n" + Q1_DIDX_ANCHOR + "\n\n"
               + C1_SHOW_ANCHOR + "\n\n"
               + Z0_ANCHOR + "\n\n" + D_ANCHOR + "\n")
    out = transform_main_service(fixture, _Ids())
    assert Z0_NEW in out
    assert "const/4 v3, 0x5\n\n    new-array v4, v3, [I" in out
    assert "const/4 v3, 0x3\n\n    new-array p1, v3, [Landroid/fix/WrapLayout;" in out
    assert transform_main_service(out, _Ids()) == out


def test_delegate_branch_direction():
    """Regression (found on emulator): the nexusDebugTab entry branch was
    inverted (`if-eq p1, 4, :nexus_dbg_hide`), sending Debug (4) to the
    hide/settings path and every other tab to the Debug fall-through —
    populateSettingsValues was unreachable and the toolbar visibility
    was backwards. Entry must skip to hide when NOT Debug."""
    from nexus.debugtab import DEBUG_DELEGATE
    assert "if-ne p1, v0, :nexus_dbg_hide" in DEBUG_DELEGATE
    assert "if-eq p1, v0, :nexus_dbg_hide" not in DEBUG_DELEGATE

"""The Debug tab: a fifth tab in GameGuardian's floating interface.

GameGuardian's service dialog is a TabHost with four tabs created in
code by ``MainService.N(tag, contentId, iconId)`` (settings, search,
saved, memory — indices 0..3, matching ``gg.TAB_*``). This module adds
Debug as tab 4 with a bug icon (plan §5.6, verified against the decoded
GG 101.4 tree):

* ``service_dialog.xml``: a ``nexus_tab_debug`` template ``FrameLayout``
  in the hidden template container (the stock loop in ``MainService.Z``
  moves each template into its TabWidget child), plus a
  ``nexus_panel_debug`` page inside ``@android:id/tabcontent`` (TabHost
  shows/hides pages by content id — no visibility patching needed).
* ``MainService.smali`` ``Z()``: a fifth ``N("debug", …)`` call and an
  ``index == 4`` branch in the template-clone loop; plus an appended
  ``nexusDebugTab(I)`` delegate (hides the toolbar row on Debug, hands
  the TabHost to ``DebugHost``).
* ``MainService$h.smali``: ``onTabChanged`` calls the delegate with the
  current index at its tail (the instance is re-read from the synthetic
  field there — ``p1`` holds the adapter by then, not the service).

All anchors are exact blocks from GG 101.4; preflight re-checks them.
"""

from __future__ import annotations

import re

from .anchors import PatchError, replace_once

# --- service_dialog.xml anchors ------------------------------------------

MEMORY_TAB_RE = re.compile(
    r'<android\.fix\.FrameLayout\b[^>]*android:id="@id/memory_tab"[^>]*>'
    r'(?:(?!</android\.fix\.FrameLayout>).)*'
    r'</android\.fix\.FrameLayout>', re.S)

TABCONTENT_CLOSE_RE = re.compile(
    r'(</android\.fix\.FrameLayout>\s*)'
    r'(<android\.fix\.TextButtonView\b[^>]*android:id="@id/status_bar")')

DEBUG_TEMPLATE = (
    '\n                <android.fix.FrameLayout android:layout_gravity="center" '
    'android:id="@id/nexus_tab_debug" android:layout_width="wrap_content" '
    'android:layout_height="wrap_content" android:minHeight="48.0dip">'
    '\n                    <android.fix.ImageView android:layout_gravity="center" '
    'android:id="@id/nexus_debug_tab_icon" android:padding="12.0dip" '
    'android:layout_width="48.0dip" android:layout_height="48.0dip" '
    'android:src="@drawable/nexus_ic_bug" '
    'android:contentDescription="@string/nexus_str_tab_debug" />'
    '\n                </android.fix.FrameLayout>')

DEBUG_PANEL = (
    '\n            <android.fix.LinearLayout android:orientation="vertical" '
    'android:id="@id/nexus_panel_debug" android:layout_width="fill_parent" '
    'android:layout_height="fill_parent" />')


def transform_service_dialog(xml: str) -> str:
    """Add the Debug template tab and page to service_dialog.xml."""
    if 'android:id="@id/nexus_tab_debug"' in xml:
        return xml
    xml, count = MEMORY_TAB_RE.subn(
        lambda m: m.group(0) + DEBUG_TEMPLATE, xml, count=1)
    if count != 1:
        raise PatchError(
            f"service_dialog: memory_tab template found {count}x (expected 1x)")
    xml, count = TABCONTENT_CLOSE_RE.subn(
        lambda m: DEBUG_PANEL + m.group(1) + m.group(2), xml, count=1)
    if count != 1:
        raise PatchError(
            f"service_dialog: tabcontent/status_bar join found {count}x (expected 1x)")
    return xml


# --- MainService.smali anchors --------------------------------------------

DEBUG_N_ANCHOR = '''    const-string v0, "memory"

    const v6, 0x7f0500d3

    invoke-direct {v1, v0, v7, v6}, Landroid/ext/MainService;->N(Ljava/lang/String;II)V'''

DEBUG_N_NEW = DEBUG_N_ANCHOR + '''

    const-string v0, "debug"

    const v6, @@ID:nexus_debug_tab_icon@@

    const v7, @@ID:nexus_panel_debug@@

    invoke-direct {v1, v0, v7, v6}, Landroid/ext/MainService;->N(Ljava/lang/String;II)V'''

CLONE_LOOP_ANCHOR = '''    const/4 v8, 0x3

    if-eq v6, v8, :cond_8

    const/4 v7, 0x0

    const/4 v8, 0x0

    goto :goto_b

    :cond_8
    const v8, 0x7f0500d2

    goto :goto_b'''

CLONE_LOOP_NEW = '''    const/4 v8, 0x3

    if-eq v6, v8, :cond_8

    const/4 v8, 0x4

    if-eq v6, v8, :cond_nexus_debug

    const/4 v7, 0x0

    const/4 v8, 0x0

    goto :goto_b

    :cond_8
    const v8, 0x7f0500d2

    goto :goto_b

    :cond_nexus_debug
    const v8, @@ID:nexus_tab_debug@@

    goto :goto_b'''

DEBUG_DELEGATE_MARK = ".method public nexusDebugTab(I)V"

DEBUG_DELEGATE = '''
.method public nexusDebugTab(I)V
    .registers 4

    iget-object v0, p0, Landroid/ext/MainService;->m:Landroid/widget/TabHost;

    const v1, @@GG:toolbar_row@@

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    const/4 v0, 0x4

    if-eq p1, v0, :nexus_dbg_hide

    const/16 v0, 0x8

    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Landroid/ext/MainService;->m:Landroid/widget/TabHost;

    invoke-static {v0}, Lorg/vekendian/nexus/debug/DebugHost;->onTabShown(Landroid/view/View;)V

    return-void

    :nexus_dbg_hide
    const/4 v0, 0x0

    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    const/4 v0, 0x0

    if-eq p1, v0, :nexus_dbg_settings

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->onTabHidden()V

    return-void

    :nexus_dbg_settings
    iget-object v0, p0, Landroid/ext/MainService;->m:Landroid/widget/TabHost;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->populateSettingsValues(Landroid/view/View;)V

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->onTabHidden()V

    return-void
.end method
'''
# @@GG:toolbar_row@@ is rendered into the const below by _render().


def _render(template: str, ids) -> str:
    template = re.sub(r"@@ID:(\w+)@@", lambda m: ids.hex(m.group(1)), template)
    return re.sub(r"@@GG:(\w+)@@", lambda m: ids.gg(m.group(1)), template)


def transform_main_service(smali: str, ids) -> str:
    """Fifth N() call, clone-loop Debug branch, and the nexusDebugTab delegate."""
    if ids.hex("nexus_panel_debug") not in smali:
        smali = replace_once(smali, DEBUG_N_ANCHOR, _render(DEBUG_N_NEW, ids),
                             "debug tab N() call")
    if ":cond_nexus_debug" not in smali:
        smali = replace_once(smali, CLONE_LOOP_ANCHOR,
                             _render(CLONE_LOOP_NEW, ids), "debug clone-loop branch")
    if DEBUG_DELEGATE_MARK not in smali:
        smali = smali.rstrip("\n") + "\n\n" + _render(DEBUG_DELEGATE, ids)
    return smali


# --- MainService$h.smali ---------------------------------------------------

DEBUG_H_ANCHOR = """    :cond_6
    return-void
.end method"""

DEBUG_H_NEW = """    :cond_6
    iget-object v1, p0, Landroid/ext/MainService$h;->a:Landroid/ext/MainService;

    invoke-direct {v1, v0}, Landroid/ext/MainService;->nexusDebugTab(I)V

    return-void
.end method"""


def transform_main_service_h(smali: str) -> str:
    """Call nexusDebugTab(currentTab) at the tail of onTabChanged.

    At :cond_6, v0 still holds the H() result from method entry and the
    service instance must be re-read from the synthetic field (p1 holds
    the ConfigListAdapter by then)."""
    if "nexusDebugTab" in smali:
        return smali
    return replace_once(smali, DEBUG_H_ANCHOR, DEBUG_H_NEW, "debug $h hook")

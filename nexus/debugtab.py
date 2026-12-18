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
  the TabHost to ``DebugHost``). Also grows the ``z0`` tab-state array
  (``currentTab - 1`` indexed in ``q1()``) from 3 to 4 — without it,
  switching to tab 4 throws ``ArrayIndexOutOfBoundsException`` on
  device (found by the emulator E2E run). The ``D`` toolbar array
  shares the size register ``v3`` in the constructor, so ``v3`` is
  restored to 3 before ``D``'s allocation: ``D`` stays length 3 (its
  ``q1`` loop is length-bounded and simply shows no toolbar for tab 4).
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


CONFIG_TAB_RE = re.compile(
    r'<android\.fix\.FrameLayout\b[^>]*android:id="@id/config_tab"[^>]*>'
    r'(?:(?!</android\.fix\.FrameLayout>).)*'
    r'</android\.fix\.FrameLayout>', re.S)

AGENT_TEMPLATE = (
    '\n                <android.fix.FrameLayout android:layout_gravity="center" '
    'android:id="@id/nexus_tab_agent" android:layout_width="wrap_content" '
    'android:layout_height="wrap_content" android:minHeight="48.0dip">'
    '\n                    <android.fix.ImageView android:layout_gravity="center" '
    'android:id="@id/nexus_agent_tab_icon" android:padding="12.0dip" '
    'android:layout_width="48.0dip" android:layout_height="48.0dip" '
    'android:src="@drawable/nexus_ic_agent" '
    'android:contentDescription="@string/nexus_str_tab_agent" />'
    '\n                </android.fix.FrameLayout>')

AGENT_PANEL = (
    '\n            <android.fix.LinearLayout android:orientation="vertical" '
    'android:id="@id/nexus_panel_agent" android:layout_width="fill_parent" '
    'android:layout_height="fill_parent" />')


def transform_service_dialog(xml: str) -> str:
    """Add the Debug and Agent template tabs and pages to service_dialog.xml."""
    if 'android:id="@id/nexus_tab_debug"' not in xml:
        xml, count = MEMORY_TAB_RE.subn(
            lambda m: m.group(0) + DEBUG_TEMPLATE, xml, count=1)
        if count != 1:
            raise PatchError(
                f"service_dialog: memory_tab template found {count}x (expected 1x)")
    if 'android:id="@id/nexus_tab_agent"' not in xml:
        xml, count = CONFIG_TAB_RE.subn(
            lambda m: m.group(0) + AGENT_TEMPLATE, xml, count=1)
        if count != 1:
            raise PatchError(
                f"service_dialog: config_tab template found {count}x (expected 1x)")
    if 'android:id="@id/nexus_panel_debug"' not in xml:
        xml, count = TABCONTENT_CLOSE_RE.subn(
            lambda m: DEBUG_PANEL + m.group(1) + m.group(2), xml, count=1)
        if count != 1:
            raise PatchError(
                f"service_dialog: tabcontent/status_bar join found {count}x (expected 1x)")
    if 'android:id="@id/nexus_panel_agent"' not in xml:
        if DEBUG_PANEL not in xml:
            raise PatchError("service_dialog: debug panel missing before agent panel")
        xml = xml.replace(DEBUG_PANEL, DEBUG_PANEL + AGENT_PANEL, 1)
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

AGENT_N_ANCHOR = '''    const-string v9, "settings"

    const v10, 0x7f05005b

    invoke-direct {v1, v9, v8, v10}, Landroid/ext/MainService;->N(Ljava/lang/String;II)V'''

AGENT_N_NEW = AGENT_N_ANCHOR + '''

    const-string v8, "agent"

    const v9, @@ID:nexus_agent_tab_icon@@

    const v10, @@ID:nexus_panel_agent@@

    invoke-direct {v1, v8, v10, v9}, Landroid/ext/MainService;->N(Ljava/lang/String;II)V'''

# The stock dispatch head (v2==2 preset above it, v4==1): index 0 ->
# cond_b (settings template), 1 (v4) -> cond_a (search), 2 (v2) ->
# cond_9 (saved), 3 -> cond_8 (memory). With Agent inserted at 1 and
# Debug appended, the mapping becomes 0 settings, 1 agent, 2 search
# (cond_a body), 3 saved (cond_9 body), 4 memory (cond_8 body),
# 5 debug. The template bodies themselves are unchanged stock text.
CLONE_LOOP_ANCHOR = '''    if-eqz v6, :cond_b

    if-eq v6, v4, :cond_a

    if-eq v6, v2, :cond_9

    const/4 v8, 0x3

    if-eq v6, v8, :cond_8

    const/4 v7, 0x0

    const/4 v8, 0x0

    goto :goto_b

    :cond_8
    const v8, 0x7f0500d2

    goto :goto_b'''

CLONE_LOOP_NEW = '''    if-eqz v6, :cond_b

    const/4 v8, 0x1

    if-eq v6, v8, :cond_nexus_agent

    if-eq v6, v2, :cond_a

    const/4 v8, 0x3

    if-eq v6, v8, :cond_9

    const/4 v8, 0x4

    if-eq v6, v8, :cond_8

    const/4 v8, 0x5

    if-eq v6, v8, :cond_nexus_debug

    const/4 v7, 0x0

    const/4 v8, 0x0

    goto :goto_b

    :cond_nexus_agent
    const v8, @@ID:nexus_tab_agent@@

    goto :goto_b

    :cond_nexus_debug
    const v8, @@ID:nexus_tab_debug@@

    goto :goto_b

    :cond_8
    const v8, 0x7f0500d2

    goto :goto_b'''

DEBUG_DELEGATE_MARK = ".method public nexusDebugTab(I)V"

DEBUG_DELEGATE = '''
.method public nexusDebugTab(I)V
    .registers 4

    iget-object v0, p0, Landroid/ext/MainService;->m:Landroid/widget/TabHost;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->tintFloatChrome(Landroid/view/View;)V

    iget-object v0, p0, Landroid/ext/MainService;->m:Landroid/widget/TabHost;

    const v1, @@GG:toolbar_row@@

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    const/4 v0, 0x5

    if-ne p1, v0, :nexus_dbg_agent

    const/16 v0, 0x8

    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Landroid/ext/MainService;->m:Landroid/widget/TabHost;

    invoke-static {v0}, Lorg/vekendian/nexus/debug/DebugHost;->onTabShown(Landroid/view/View;)V

    return-void

    :nexus_dbg_agent
    const/4 v0, 0x1

    if-ne p1, v0, :nexus_dbg_hide

    const/16 v0, 0x8

    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Landroid/ext/MainService;->m:Landroid/widget/TabHost;

    invoke-static {v0}, Lorg/vekendian/nexus/link/AgentHost;->onTabShown(Landroid/view/View;)V

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->onTabHidden()V

    return-void

    :nexus_dbg_hide
    const/4 v0, 0x0

    if-eq p1, v0, :nexus_dbg_settings

    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    invoke-static {}, Lorg/vekendian/nexus/debug/DebugHost;->onTabHidden()V

    return-void

    :nexus_dbg_settings
    const/16 v0, 0x8

    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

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


# --- MainService.smali z0/D constructor sizes ------------------------------
# The constructor allocates `z0` (tab-state ints, indexed by
# currentTab-1 in q1()) with the literal in v3, then reuses v3 for the
# D toolbar array. Grow z0 to 4 (tabs 1..4) and restore v3=3 for D.

Z0_ANCHOR = """    const/4 v3, 0x3

    new-array v4, v3, [I

    iput-object v4, p0, Landroid/ext/MainService;->z0:[I"""

Z0_NEW = """    const/4 v3, 0x5

    new-array v4, v3, [I

    iput-object v4, p0, Landroid/ext/MainService;->z0:[I"""

D_ANCHOR = """    new-array p1, v3, [Landroid/fix/WrapLayout;"""

D_NEW = """    const/4 v3, 0x3

    new-array p1, v3, [Landroid/fix/WrapLayout;"""


C1_SHOW_ANCHOR = """    :cond_0
    new-instance v0, Landroid/ext/i1;"""

C1_SHOW_NEW = """    :cond_0
    iget-object v0, p0, Landroid/ext/MainService;->m:Landroid/widget/TabHost;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->forceSearchTabIfAgent(Landroid/view/View;)V

    new-instance v0, Landroid/ext/i1;"""

Q1_DIDX_ANCHOR = """    invoke-virtual {v8, v0}, Landroid/fix/WrapLayout;->setFill(I)V

    if-ne v6, v3, :cond_9"""

Q1_DIDX_NEW = """    invoke-virtual {v8, v0}, Landroid/fix/WrapLayout;->setFill(I)V

    # nexus_agent_didx: Agent sits at tab 1, so the D toolbar slots
    # (search/saved/memory) are tabs 2/3/4 -> compare against
    # currentTab-2 (v3-1), not currentTab-1.
    add-int/lit8 v9, v3, -0x1

    if-ne v6, v9, :cond_9"""


def transform_main_service(smali: str, ids) -> str:
    """Agent + Debug N() calls, clone-loop branches, delegate, q1 index."""
    if ids.hex("nexus_panel_debug") not in smali:
        smali = replace_once(smali, DEBUG_N_ANCHOR, _render(DEBUG_N_NEW, ids),
                             "debug tab N() call")
    if ids.hex("nexus_panel_agent") not in smali:
        smali = replace_once(smali, AGENT_N_ANCHOR, _render(AGENT_N_NEW, ids),
                             "agent tab N() call")
    if ":cond_nexus_agent" not in smali:
        smali = replace_once(smali, CLONE_LOOP_ANCHOR,
                             _render(CLONE_LOOP_NEW, ids), "agent clone-loop branch")
    if DEBUG_DELEGATE_MARK not in smali:
        smali = smali.rstrip("\n") + "\n\n" + _render(DEBUG_DELEGATE, ids)
    if Z0_NEW not in smali:
        smali = replace_once(smali, Z0_ANCHOR, Z0_NEW, "debug z0 tab-state size")
        smali = replace_once(smali, D_ANCHOR, D_NEW, "debug D toolbar array size")
    if "nexus_agent_didx" not in smali:
        smali = replace_once(smali, Q1_DIDX_ANCHOR, Q1_DIDX_NEW, "q1 toolbar index")
    if "forceSearchTabIfAgent" not in smali:
        smali = replace_once(smali, C1_SHOW_ANCHOR, _render(C1_SHOW_NEW, ids),
                             "panel-show launch tab")
    return smali


# --- MainService$h.smali ---------------------------------------------------

DEBUG_H_ANCHOR = """    :cond_6
    return-void
.end method"""

DEBUG_H_NEW = """    :cond_6
    iget-object v1, p0, Landroid/ext/MainService$h;->a:Landroid/ext/MainService;

    invoke-virtual {v1, v0}, Landroid/ext/MainService;->nexusDebugTab(I)V

    return-void
.end method"""


H_TAB_S_ANCHOR = """    iget-object v1, p1, Landroid/ext/MainService;->s:Landroid/widget/TextView;

    const/4 v5, 0x3

    if-eq v0, v5, :cond_1"""

H_TAB_S_NEW = """    iget-object v1, p1, Landroid/ext/MainService;->s:Landroid/widget/TextView;

    # nexus_tab_shift_h: app_name hides on Memory (tab 4 after Agent).
    const/4 v5, 0x4

    if-eq v0, v5, :cond_1"""

H_TAB_Z_ANCHOR = """    iget-object v1, p1, Landroid/ext/MainService;->z:Landroid/view/View;

    if-ne v0, v4, :cond_2"""

H_TAB_Z_NEW = """    iget-object v1, p1, Landroid/ext/MainService;->z:Landroid/view/View;

    # nexus_tab_shift_h: info_cnt shows on Search (tab 2 after Agent).
    const/4 v5, 0x2

    if-ne v0, v5, :cond_2"""

H_TAB_V_ANCHOR = """    iget-object v1, p1, Landroid/ext/MainService;->v:Landroid/view/View;

    if-ne v0, v5, :cond_3"""

H_TAB_V_NEW = """    iget-object v1, p1, Landroid/ext/MainService;->v:Landroid/view/View;

    # nexus_tab_shift_h: info_mem (filter + Value Format) shows on
    # Memory (tab 4 after Agent) — it was gone there, and the
    # Value Format label instead surfaced on Search/Saved.
    const/4 v5, 0x4

    if-ne v0, v5, :cond_3"""

H_TAB_W_ANCHOR = """    iget-object v1, p1, Landroid/ext/MainService;->w:Landroid/widget/TextView;

    const/4 v5, 0x2"""

H_TAB_W_NEW = """    iget-object v1, p1, Landroid/ext/MainService;->w:Landroid/widget/TextView;

    # nexus_tab_shift_h: saved_format shows on Saved (tab 3), not
    # Search (2) — Search has Filter, not Value Format.
    const/4 v5, 0x3"""


def transform_main_service_h(smali: str) -> str:
    """Call nexusDebugTab(currentTab) at the tail of onTabChanged.

    At :cond_6, v0 still holds the H() result from method entry and the
    service instance must be re-read from the synthetic field (p1 holds
    the ConfigListAdapter by then). Also shifts the stock tab-index
    visibility checks (Search=1, Saved=2, Memory=3) by the Agent tab
    so info_mem/Value Format lands on Memory and saved_format on
    Saved instead of Search."""
    if "nexusDebugTab" not in smali:
        smali = replace_once(smali, DEBUG_H_ANCHOR, DEBUG_H_NEW,
                             "debug $h hook")
    if "nexus_tab_shift_h" not in smali:
        smali = replace_once(smali, H_TAB_S_ANCHOR, H_TAB_S_NEW,
                             "$h app_name tab")
        smali = replace_once(smali, H_TAB_Z_ANCHOR, H_TAB_Z_NEW,
                             "$h info_cnt tab")
        smali = replace_once(smali, H_TAB_V_ANCHOR, H_TAB_V_NEW,
                             "$h info_mem tab")
        smali = replace_once(smali, H_TAB_W_ANCHOR, H_TAB_W_NEW,
                             "$h saved_format tab")
    return smali

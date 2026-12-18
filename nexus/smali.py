"""All Nexus smali templates plus the render() entry points.

The single-file patcher assembled these at *import* time (SWITCH_NEW = ...,
POWER_METHODS_NEW = ...), which made them impossible to unit test and forced
resource ids to be frozen in as hex literals. Here they are functions: ids are
interpolated from the lock file at call time, and GG-owned view ids are
resolved by name from the tree's public.xml.

Register discipline used throughout: p0 is the implicit `this` in a private
instance method, so `.registers N` yields locals v0..v(N-2). Wide operands
(const-wide/16, and the J argument of setDuration) consume two consecutive
registers.
"""

from __future__ import annotations

import re

from .anchors import PatchError, replace_once
from .modules import modules_methods

REGISTERS_ANCHOR = '''\
.method public onClick(Landroid/view/View;)V
    .registers 4'''
REGISTERS_NEW = '''\
.method public onClick(Landroid/view/View;)V
    .registers 12'''

COUNT_ANCHOR = '''\
    const/4 v1, 0x6

    new-array v2, v1, [I'''
COUNT_NEW = '''\
    const/16 v1, 0x12

    new-array v2, v1, [I'''

ARRAY_ANCHOR = '''\
    :array_0
    .array-data 4
        0x7f050016
        0x7f050015
        0x7f050025
        0x7f050097
        0x7f0500c0
        0x7f0500a5
    .end array-data'''
# Order matters: this array is indexed by the y(Z) listener dispatch, so entry
# N must stay paired with handler N. The first six are GameGuardian views
# resolved BY NAME; the rest are Nexus ids from the lock file.
_ARRAY_GG = ("btn_stop_service", "btn_start_usage", "check", "fix_it",
             "language", "help")
_ARRAY_NEXUS = ("nexus_tab_home", "nexus_tab_extensions", "nexus_tab_settings",
                "nexus_shortcut_start", "nexus_shortcut_exit",
                "nexus_row_check",
                "nexus_row_language", "nexus_row_help", "nexus_row_fix",
                "nexus_extensions_add", "nexus_row_accent", "nexus_row_theme")

# onItemClick's switch is separate from x()'s switch. The case body must sit
# before the sparse-switch table and the table entries follow the last stock
# key (0x7f050123). p2 is the clicked View, so its context is the activity that
# owns the settings screen.
CONFIG_PERMISSIONS_CASE_ANCHOR = '''    :sswitch_0
    invoke-direct/range {p0 .. p0}, Landroid/ext/ConfigListAdapter;->u()V

    goto/16 :goto_b'''

CONFIG_PERMISSIONS_CASE_NEW = '''    :sswitch_nexus_permissions
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Landroid/ext/r;->nexusPermissionsOpen(Landroid/content/Context;)V

    goto/16 :goto_b

    ''' + CONFIG_PERMISSIONS_CASE_ANCHOR

CONFIG_ONITEM_METHOD = ".method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V"

# Settings label/value rows: ConfigListAdapter.l() localises each row and
# applies GG's runtime icons (p()) only when the row child itself is a
# TextView. Wrapped rows (LinearLayout[label, value]) would be skipped, so
# the not-a-TextView branch descends into child 0 and runs the same two
# steps on the label. The row id lives on the wrapper (dispatch) and is
# duplicated on the label (p()'s icon switch reads the label's id).
SETTINGS_WRAP_CHECK_ANCHOR = """    instance-of v4, v3, Landroid/widget/TextView;

    if-eqz v4, :cond_2"""

SETTINGS_WRAP_CHECK_NEW = """    instance-of v4, v3, Landroid/widget/TextView;

    if-eqz v4, :cond_nexus_wrap"""

SETTINGS_WRAP_DESCENT_ANCHOR = """    invoke-direct {p0, v4}, Landroid/ext/ConfigListAdapter;->p(Landroid/widget/TextView;)V

    :cond_2
    new-instance v4, Landroid/widget/AbsListView$LayoutParams;"""

SETTINGS_WRAP_DESCENT_NEW = """    invoke-direct {p0, v4}, Landroid/ext/ConfigListAdapter;->p(Landroid/widget/TextView;)V

    goto :cond_2

    :cond_nexus_wrap
    instance-of v4, v3, Landroid/view/ViewGroup;

    if-eqz v4, :cond_2

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    instance-of v5, v4, Landroid/widget/TextView;

    if-eqz v5, :cond_2

    check-cast v4, Landroid/widget/TextView;

    invoke-virtual {v4}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v5

    invoke-interface {v5}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Landroid/ext/b2;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-direct {p0, v4}, Landroid/ext/ConfigListAdapter;->p(Landroid/widget/TextView;)V

    :cond_2
    new-instance v4, Landroid/widget/AbsListView$LayoutParams;"""



def _array_new(ids) -> str:
    values = [ids.gg(n) for n in _ARRAY_GG] + [ids.hex(n) for n in _ARRAY_NEXUS]
    body = "\n".join(f"        {v}" for v in values)
    return ("    :array_0\n"
            "    .array-data 4\n"
            f"{body}\n"
            "    .end array-data")


SWITCH_ANCHOR = '''\
    :goto_1
    return-void

    :sswitch_data_0
    .sparse-switch
        0x7f050015 -> :sswitch_5
        0x7f050016 -> :sswitch_4
        0x7f050025 -> :sswitch_3
        0x7f050097 -> :sswitch_2
        0x7f0500a5 -> :sswitch_1
        0x7f0500c0 -> :sswitch_0
    .end sparse-switch'''
def _nav_find(id_hex: str, dest: str) -> str:
    return f'''\
    const v0, {id_hex}

    invoke-virtual {{p0, v0}}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object {dest}
'''


def _panel_vis(id_hex: str, vis: str, tag: str) -> str:
    insn = "const/4" if vis == "0x0" else "const/16"
    return f'''
    const v0, {id_hex}

    invoke-virtual {{p0, v0}}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_sk_{tag}

    {insn} v1, {vis}

    invoke-virtual {{v0, v1}}, Landroid/view/View;->setVisibility(I)V

    :nexus_sk_{tag}
'''


def _state_on(pill: str, lbl: str, icon: str, tag: str, ids) -> str:
    return (_nav_find(pill, "v3") + _nav_find(lbl, "v4") + _nav_find(icon, "v5")
            + f'''\
    if-eqz v3, :nexus_sk_{tag}0

    const v0, {ids.hex("nexus_bg_pill")}

    invoke-virtual {{v3, v0}}, Landroid/view/View;->setBackgroundResource(I)V

    const/high16 v0, 0x41800000

    mul-float v0, v0, v9

    float-to-int v1, v0

    const/4 v2, 0x0

    invoke-virtual {{v3, v1, v2, v1, v2}}, Landroid/view/View;->setPadding(IIII)V

    const/4 v0, 0x0

    invoke-virtual {{v3, v0}}, Landroid/view/View;->setAlpha(F)V

    invoke-virtual {{v3}}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v6

    const/high16 v0, 0x3f800000

    invoke-virtual {{v6, v0}}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v6

    const/16 v0, 0x96

    invoke-static {{p0, v0}}, Lorg/vekendian/nexus/modules/NexusAnim;->durationMs(Landroid/content/Context;I)J

    move-result-wide v0

    invoke-virtual {{v6, v0, v1}}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v6

    new-instance v7, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {{v7}}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-virtual {{v6, v7}}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    move-result-object v6

    invoke-virtual {{v6}}, Landroid/view/ViewPropertyAnimator;->start()V

    :nexus_sk_{tag}0
    if-eqz v4, :nexus_sk_{tag}1

    const/4 v0, 0x0

    invoke-virtual {{v4, v0}}, Landroid/view/View;->setVisibility(I)V

    :nexus_sk_{tag}1
    if-eqz v5, :nexus_sk_{tag}2

    check-cast v5, Landroid/widget/ImageView;

    const v0, 0xff1a1a1c

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {{v5, v0, v1}}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    :nexus_sk_{tag}2
''')


def _state_off(pill: str, lbl: str, icon: str, tag: str) -> str:
    """Deactivate a navbar tab.

    The pill background is cleared, NOT faded. nexus_pill_* is a LinearLayout
    that CONTAINS nexus_icon_* and nexus_lbl_* as children, and setAlpha() on a
    ViewGroup applies to the entire subtree — animating the pill to alpha 0
    would hide the icon along with the background. Clearing the drawable only
    touches the pill's own background, leaving the icon visible at its inactive
    colour filter.
    """
    return (_nav_find(pill, "v3") + _nav_find(lbl, "v4") + _nav_find(icon, "v5")
            + f'''\
    if-eqz v3, :nexus_sk_{tag}0

    const/4 v0, 0x0

    invoke-virtual {{v3, v0}}, Landroid/view/View;->setBackgroundResource(I)V

    const/high16 v0, 0x41200000

    mul-float v0, v0, v9

    float-to-int v1, v0

    const/4 v2, 0x0

    invoke-virtual {{v3, v1, v2, v1, v2}}, Landroid/view/View;->setPadding(IIII)V

    :nexus_sk_{tag}0
    if-eqz v4, :nexus_sk_{tag}1

    const/16 v0, 0x8

    invoke-virtual {{v4, v0}}, Landroid/view/View;->setVisibility(I)V

    :nexus_sk_{tag}1
    if-eqz v5, :nexus_sk_{tag}2

    check-cast v5, Landroid/widget/ImageView;

    const v0, 0xffa8a8b0

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {{v5, v0, v1}}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    :nexus_sk_{tag}2
''')


DENSITY_BLOCK = '''\
    invoke-virtual {p0}, Landroid/ext/r;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v9, v0, Landroid/util/DisplayMetrics;->density:F
'''

TAB_KEYS = ("home", "extensions", "settings")

# Which navbar pill/label/icon belongs to which tab, by NAME. Ids come from the
# lock file at render time.
_TAB_PILL = {"home": "nexus_pill_home", "extensions": "nexus_pill_extensions",
             "settings": "nexus_pill_settings"}
_TAB_LABEL = {"home": "nexus_lbl_home", "extensions": "nexus_lbl_extensions",
              "settings": "nexus_lbl_settings"}
_TAB_ICON = {"home": "nexus_icon_home", "extensions": "nexus_icon_extensions",
             "settings": "nexus_icon_settings"}
_TAB_PANEL = {"home": "nexus_panel_home", "extensions": "nexus_panel_extensions",
              "settings": "nexus_panel_settings"}
_TAB_INDEX = {"home": "0x0", "extensions": "0x1", "settings": "0x2"}


def tabs_state(ids) -> list:
    return [(k, ids.hex(_TAB_PILL[k]), ids.hex(_TAB_LABEL[k]), ids.hex(_TAB_ICON[k]))
            for k in TAB_KEYS]


def tab_layout(ids) -> list:
    return [(k, ids.hex(_TAB_PANEL[k]),
             [ids.hex(_TAB_PANEL[o]) for o in TAB_KEYS if o != k])
            for k in TAB_KEYS]


def _tab_body(key: str, show: str, hides: list, tail: str, tabs_state: list, ids) -> str:
    """Panel visibility + navbar pill state for one tab.

    Shared by the onClick switch cases and nexusApplyTab() so the highlighted
    pill can never drift from the visible panel after a layout re-inflate.
    """
    lines = [_panel_vis(show, "0x0", f"{key}p").rstrip("\n")]
    for i, h in enumerate(hides):
        lines.append(_panel_vis(h, "0x8", f"{key}h{i}").rstrip("\n"))
    # The add button floats above the navbar and belongs to MODULES alone.
    fab_vis = "0x0" if key == "extensions" else "0x8"
    lines.append(_panel_vis(ids.hex("nexus_extensions_add"), fab_vis, f"{key}fab").rstrip("\n"))
    lines.append(DENSITY_BLOCK.rstrip("\n"))
    for tkey, tp, tl, ti in tabs_state:
        if tkey == key:
            lines.append(_state_on(tp, tl, ti, f"{key}on", ids).rstrip("\n"))
        else:
            lines.append(_state_off(tp, tl, ti, f"{key}x{tkey}").rstrip("\n"))
    lines.append(tail)
    return "\n".join(lines)


def _sparse_switch(ids) -> str:
    """onClick sparse-switch.

    The GG cases mirror SWITCH_ANCHOR exactly (same id -> same handler) so the
    pre-existing click behaviour is preserved; the Nexus cases are appended.
    """
    gg = [("btn_start_usage", "sswitch_5"), ("btn_stop_service", "sswitch_4"),
          ("check", "sswitch_3"), ("fix_it", "sswitch_2"),
          ("help", "sswitch_1"), ("language", "sswitch_0")]
    nexus = [("nexus_tab_home", "sswitch_nexus_tab_home"),
             ("nexus_tab_extensions", "sswitch_nexus_tab_extensions"),
             ("nexus_tab_settings", "sswitch_nexus_tab_settings"),
             ("nexus_shortcut_start", "sswitch_nexus_shortcut_start"),
             ("nexus_shortcut_exit", "sswitch_nexus_shortcut_exit"),
             ("nexus_row_check", "sswitch_3"),
             ("nexus_row_language", "sswitch_0"), ("nexus_row_help", "sswitch_1"),
             ("nexus_row_fix", "sswitch_2"),
             ("nexus_extensions_add", "sswitch_nexus_extensions_add"),
             ("nexus_row_accent", "sswitch_nexus_accent"),
             ("nexus_row_theme", "sswitch_nexus_theme")]
    rows = [f"        {ids.gg(n)} -> :{lbl}" for n, lbl in gg]
    rows += [f"        {ids.hex(n)} -> :{lbl}" for n, lbl in nexus]
    return ("    :sswitch_data_0\n"
            "    .sparse-switch\n" + "\n".join(rows) + "\n"
            "    .end sparse-switch")


def _switch_new(ids) -> str:
    tabs = tab_layout(ids)
    parts = ["    :goto_1\n    return-void"]
    for key, show, hides in tabs:
        # nexusApplyTab() already performs the panel/navbar update. The tap then
        # layers a fade on top of the incoming panel only; the resume path skips
        # that so returning to the app never replays an animation.
        case = [f"    :sswitch_nexus_tab_{key}",
                "    const/4 v0, " + _TAB_INDEX[key] + "\n",
                "    sput v0, Landroid/ext/r;->nexusTab:I\n",
                "    invoke-direct {p0}, Landroid/ext/r;->nexusApplyTab()V\n",
                "    invoke-direct {p0}, Landroid/ext/r;->nexusFadeIn()V",
                "    goto :goto_1"]
        parts.append("\n".join(case))

    # Quick shortcuts. The status card is view-only now, so START/EXIT are the
    # only ways to move the interface. START flips the flag and repaints the
    # card, then falls into GG's own Start case (minimise + show the float);
    # EXIT clears the flag and falls into GG's own Exit case (finish + stop).
    # goto/16, not goto: GG's cases sit earlier in the method than this block.
    parts.append('''\
    :sswitch_nexus_shortcut_start
    const/4 v1, 0x1

    sput-boolean v1, Landroid/ext/r;->nexusPower:Z

    invoke-direct {p0}, Landroid/ext/r;->nexusPowerOn()V

    goto/16 :sswitch_5''')

    parts.append('''\
    :sswitch_nexus_shortcut_exit
    const/4 v1, 0x0

    sput-boolean v1, Landroid/ext/r;->nexusPower:Z

    goto/16 :sswitch_4''')

    # Add button: opens the SAF picker. The result comes back through the
    # onActivityResult hook in modules.py.
    parts.append('''\
    :sswitch_nexus_extensions_add
    invoke-direct {p0}, Landroid/ext/r;->nexusExtensionsPick()V

    goto :goto_1''')

    # Accent colour row: NexusHost.showAccentPicker owns the dialog and
    # the persisted choice (orange vs Material You).
    parts.append('''\
    :sswitch_nexus_accent
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->showAccentPicker(Landroid/content/Context;)V

    goto :goto_1''')

    # Appearance row: light / dark / follow-system for the whole app.
    parts.append('''\
    :sswitch_nexus_theme
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->showThemePicker(Landroid/content/Context;)V

    goto :goto_1''')

    parts.append(_sparse_switch(ids))
    return "\n\n".join(parts)


def _apply_tab_method(ids) -> str:
    """nexusApplyTab(): panel + navbar state for the persisted nexusTab.

    Called from the three tap cases, from onPostResume after y(true) re-inflates
    the layout, and from z(). It deliberately does NOT animate -- see
    _fade_in_method().
    """
    head = [
        ".method private nexusApplyTab()V",
        "    .registers 12",
        "",
        "    sget v0, Landroid/ext/r;->nexusTab:I",
        "",
        "    if-eqz v0, :nexus_apply_home",
        "",
        "    const/4 v1, 0x1",
        "",
        "    if-eq v0, v1, :nexus_apply_extensions",
        "",
        "    const/4 v1, 0x2",
        "",
        "    if-eq v0, v1, :nexus_apply_settings",
        "",
        "    goto :nexus_apply_end",
        "",
    ]
    tabs = tab_layout(ids)
    body = [f"    :nexus_apply_{k}\n" + _tab_body(k, s_, h, "    goto :nexus_apply_end", tabs_state(ids), ids)
            for k, s_, h in tabs]
    tail = [
        "    :nexus_apply_end",
        # Re-apply the accent to the power card whenever tabs settle
        # (covers picker changes made while another tab was showing and
        # layout re-inflation on resume).
        "    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->refreshPowerCardAccent(Landroid/app/Activity;)V",
        "",
        "    return-void",
        ".end method",
    ]
    return "\n\n".join(head + body + tail)


def _fade_in_method(ids) -> str:
    """nexusFadeIn(): alpha 0->1 on the incoming panel.

    Fade-in only, and only on the tap path. Deliberately a separate method
    rather than a parameter on nexusApplyTab(): that method also runs from
    onPostResume and z() right after y(true) re-inflates the layout, and folding
    the fade in there would replay a 150ms fade of the whole panel on every
    return to the app.
    """
    tabs = tab_layout(ids)
    head = [
        ".method private nexusFadeIn()V",
        "    .registers 6",
        "",
        "    sget v0, Landroid/ext/r;->nexusTab:I",
        "",
        "    if-eqz v0, :nexus_fade_home",
        "",
        "    const/4 v1, 0x1",
        "",
        "    if-eq v0, v1, :nexus_fade_extensions",
        "",
        "    const/4 v1, 0x2",
        "",
        "    if-eq v0, v1, :nexus_fade_settings",
        "",
        "    goto :nexus_fade_end",
        "",
        "    :nexus_fade_home",
        "    const v1, " + tabs[0][1],
        "    goto :nexus_fade_run",
        "",
        "    :nexus_fade_extensions",
        "    const v1, " + tabs[1][1],
        "    goto :nexus_fade_run",
        "",
        "    :nexus_fade_settings",
        "    const v1, " + tabs[2][1],
        "",
        "    :nexus_fade_run",
        "    invoke-virtual {p0, v1}, Landroid/ext/r;->findViewById(I)Landroid/view/View;",
        "",
        "    move-result-object v1",
        "",
        "    if-eqz v1, :nexus_fade_end",
        "",
        "    const/4 v2, 0x0",
        "",
        "    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V",
        "",
        "    invoke-virtual {p0}, Landroid/ext/r;->getResources()Landroid/content/res/Resources;",
        "",
        "    move-result-object v2",
        "",
        "    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;",
        "",
        "    move-result-object v2",
        "",
        "    iget v2, v2, Landroid/util/DisplayMetrics;->density:F",
        "",
        "    const/high16 v3, 0x41000000",
        "",
        "    mul-float v2, v3, v2",
        "",
        "    float-to-int v2, v2",
        "",
        "    int-to-float v2, v2",
        "",
        "    invoke-virtual {v1, v2}, Landroid/view/View;->setTranslationY(F)V",
        "",
        "    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;",
        "",
        "    move-result-object v2",
        "",
        "    const/high16 v3, 0x3f800000",
        "",
        "    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;",
        "",
        "    move-result-object v2",
        "",
        "    const/4 v3, 0x0",
        "",
        "    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->translationY(F)Landroid/view/ViewPropertyAnimator;",
        "",
        "    move-result-object v2",
        "",
        "    const/16 v3, 0x96",
        "",
        "    invoke-static {p0, v3}, Lorg/vekendian/nexus/modules/NexusAnim;->durationMs(Landroid/content/Context;I)J",
        "",
        "    move-result-wide v3",
        "",
        "    invoke-virtual {v2, v3, v4}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;",
        "",
        "    move-result-object v2",
        "",
        "    new-instance v3, Landroid/view/animation/DecelerateInterpolator;",
        "",
        "    invoke-direct {v3}, Landroid/view/animation/DecelerateInterpolator;-><init>()V",
        "",
        "    invoke-virtual {v2, v3}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;",
        "",
        "    move-result-object v2",
        "",
        "    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->start()V",
        "",
        "    :nexus_fade_end",
        "    return-void",
        ".end method",
    ]
    return "\n\n".join(head)


POWER_METHODS_ANCHOR = "\n.method protected onSaveInstanceState(Landroid/os/Bundle;)V"

POWER_METHODS_ANCHOR = "\n.method protected onSaveInstanceState(Landroid/os/Bundle;)V"

POWER_METHODS_NEW_RAW = r'''.field public static nexusTab:I
.field public static nexusPower:Z


@@NEXUS_APPLY_TAB@@


@@NEXUS_FADE_IN@@


@@NEXUS_ENV@@


@@NEXUS_MODULES@@


.method private nexusHasPrivPerms()Z
    .registers 5

    invoke-static {}, Landroid/ext/Tools;->B0()Landroid/content/pm/PackageManager;

    move-result-object v0

    if-eqz v0, :nhp_no

    sget-object v1, Landroid/ext/Config;->E:Ljava/lang/String;

    if-eqz v1, :nhp_no

    const/4 v2, 0x0

    const-string v3, "android.permission.UPDATE_APP_OPS_STATS"

    invoke-virtual {v0, v3, v1}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :nhp_yes

    const-string v3, "android.permission.READ_LOGS"

    invoke-virtual {v0, v3, v1}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :nhp_yes

    const-string v3, "android.permission.INTERACT_ACROSS_USERS_FULL"

    invoke-virtual {v0, v3, v1}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :nhp_yes

    const-string v3, "android.permission.ACCESS_SUPERUSER"

    invoke-virtual {v0, v3, v1}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :nhp_yes

    :nhp_no
    const/4 v2, 0x0

    goto :nhp_done

    :nhp_yes
    const/4 v2, 0x1

    :nhp_done
    return v2
.end method


.method private nexusEnv()V
    .registers 6

    const v2, @@ID:nexus_env_device@@

    invoke-virtual {p0, v2}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    if-eqz v2, :ne_device_done

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v4, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, " "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :ne_device_done
    sget-object v0, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    if-eqz v0, :ne_android_done

    const v1, @@ID:nexus_env_android@@

    invoke-virtual {p0, v1}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :ne_android_done

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :ne_android_done
    sget-object v0, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    if-eqz v0, :ne_abi_done

    const/4 v1, 0x0

    aget-object v0, v0, v1

    if-eqz v0, :ne_abi_done

    const v1, @@ID:nexus_env_abi@@

    invoke-virtual {p0, v1}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :ne_abi_done

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :ne_abi_done
    invoke-direct {p0}, Landroid/ext/r;->nexusHasPrivPerms()Z

    move-result v0

    if-eqz v0, :ne_access_vspace

    const v0, @@ID:nexus_str_access_root@@

    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto :ne_root_set

    :ne_access_vspace
    sget-boolean v2, Landroid/ext/Config;->vSpaceReal:Z

    if-eqz v2, :ne_access_none

    const v0, @@ID:nexus_str_access_vspace@@

    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto :ne_root_set

    :ne_access_none
    const v0, @@ID:nexus_str_access_none@@

    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    :ne_root_set
    const v1, @@ID:nexus_env_root@@

    invoke-virtual {p0, v1}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    if-eqz v1, :ne_done

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :ne_done
    return-void
.end method


.method private nexusPowerApply()V
    .registers 4

    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    if-eqz v0, :npa_ui

    iget-object v0, v0, Landroid/ext/MainService;->j:Landroid/ext/HotPoint;

    if-eqz v0, :npa_ui

    sget-boolean v1, Landroid/ext/r;->nexusPower:Z

    if-eqz v1, :npa_hide

    sget-object v1, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    invoke-virtual {v1}, Landroid/ext/MainService;->e1()V

    goto :npa_ui

    :npa_hide
    invoke-virtual {v0}, Landroid/ext/FloatPanel;->e()V

    :npa_ui
    sget-boolean v1, Landroid/ext/r;->nexusPower:Z

    if-eqz v1, :npa_uioff

    invoke-direct {p0}, Landroid/ext/r;->nexusPowerOn()V

    goto :npa_done

    :npa_uioff
    invoke-direct {p0}, Landroid/ext/r;->nexusPowerOff()V

    :npa_done
    return-void
.end method


.method private nexusPowerOn()V
    .registers 6

    const v0, @@ID:nexus_power_title@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_on_title

    check-cast v0, Landroid/widget/TextView;

    const v1, @@ID:nexus_str_iface_running@@

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :nexus_power_on_title
    const v0, @@ID:nexus_power_sub@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_on_sub

    check-cast v0, Landroid/widget/TextView;

    const v1, @@ID:nexus_str_float_active@@

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :nexus_power_on_sub
    const v0, @@ID:nexus_power_card@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_on_card

    const v1, @@ID:nexus_bg_ring_on@@

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->applyPowerCardAccent(Landroid/view/View;Z)V

    :nexus_power_on_card
    const v0, @@ID:nexus_power_icon@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_on_icon

    check-cast v0, Landroid/widget/ImageView;

    const v1, 0xffffe3cc

    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v0, v1, v2}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    :nexus_power_on_icon
    const v0, @@ID:nexus_power_glow@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_on_done

    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const/high16 v1, 0x3f800000

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const-wide/16 v1, 0x12c

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    :nexus_power_on_done
    return-void
.end method


.method private nexusPowerOff()V
    .registers 6

    const v0, @@ID:nexus_power_title@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_off_title

    check-cast v0, Landroid/widget/TextView;

    const v1, @@ID:nexus_str_iface_stopped@@

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :nexus_power_off_title
    const v0, @@ID:nexus_power_sub@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_off_sub

    check-cast v0, Landroid/widget/TextView;

    const v1, @@ID:nexus_str_float_hidden@@

    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :nexus_power_off_sub
    const v0, @@ID:nexus_power_card@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_off_card

    const v1, @@ID:nexus_bg_ring_off@@

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundResource(I)V

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->applyPowerCardAccent(Landroid/view/View;Z)V

    :nexus_power_off_card
    const v0, @@ID:nexus_power_icon@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_off_icon

    check-cast v0, Landroid/widget/ImageView;

    const v1, 0xffa8a8b0

    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v0, v1, v2}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    :nexus_power_off_icon
    const v0, @@ID:nexus_power_glow@@

    invoke-virtual {p0, v0}, Landroid/ext/r;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :nexus_power_off_done

    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    const-wide/16 v1, 0x12c

    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    :nexus_power_off_done
    return-void
.end method'''


Z_ANCHOR = '''    const/4 v0, 0x1

    invoke-direct {p0, v0}, Landroid/ext/r;->y(Z)V

    return-void
.end method'''

Z_NEW = '''    const/4 v0, 0x1

    invoke-direct {p0, v0}, Landroid/ext/r;->y(Z)V

    invoke-direct {p0}, Landroid/ext/r;->nexusApplyTab()V

    invoke-direct {p0}, Landroid/ext/r;->nexusPowerApply()V

    invoke-direct {p0}, Landroid/ext/r;->nexusEnv()V

    invoke-direct {p0}, Landroid/ext/r;->nexusExtensionsRender()V

    return-void
.end method'''

RESUME_ANCHOR = '''    sget-boolean v0, Landroid/ext/m2;->a:Z

    if-eqz v0, :cond_2

    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    invoke-virtual {v0}, Landroid/ext/MainService;->g1()V

    goto :goto_1

    :cond_2
    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    iget-object v0, v0, Landroid/ext/MainService;->n:Landroid/ext/i1;

    if-nez v0, :cond_3

    invoke-static {}, Landroid/ext/r;->S()V

    :cond_3
    :goto_1
    return-void
.end method'''

RESUME_NEW = '''    sget-boolean v0, Landroid/ext/m2;->a:Z

    if-eqz v0, :cond_2

    goto :cond_3

    :cond_2
    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    iget-object v0, v0, Landroid/ext/MainService;->n:Landroid/ext/i1;

    if-nez v0, :cond_3

    invoke-static {}, Landroid/ext/r;->S()V

    :cond_3
    :goto_1
    invoke-static {p0}, Landroid/ext/r;->nexusLinkResume(Landroid/content/Context;)V

    return-void
.end method'''

# onPostResume runs AFTER onResume and calls y(true) again. y(false) detaches
# @id/starter (Tools.O0 removes it from its parent), so the following y(true)
# re-inflates the whole layout from XML — wiping any tab applied in onResume.
# This is where the rebuilt tree is finally stable, so apply here.
POSTRESUME_ANCHOR = '''    invoke-direct {p0, v0}, Landroid/ext/r;->y(Z)V

    invoke-super {p0}, La/a;->onPostResume()V

    return-void
.end method'''

POSTRESUME_NEW = '''    invoke-direct {p0, v0}, Landroid/ext/r;->y(Z)V

    invoke-direct {p0}, Landroid/ext/r;->nexusApplyTab()V

    invoke-direct {p0}, Landroid/ext/r;->nexusPowerApply()V

    invoke-direct {p0}, Landroid/ext/r;->nexusEnv()V

    invoke-direct {p0}, Landroid/ext/r;->nexusExtensionsDrain()V

    invoke-direct {p0}, Landroid/ext/r;->nexusExtensionsRender()V

    invoke-super {p0}, La/a;->onPostResume()V

    return-void
.end method'''

# onPause re-showed the float (e1()) on leaving the app regardless of the power
# card. Now the card is authoritative: only re-show when nexusPower is ON.
# onPause is .registers 3; only v0 is used.
ON_PAUSE_ANCHOR = """    sget-boolean v0, Landroid/ext/m2;->a:Z

    if-eqz v0, :cond_1

    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    invoke-virtual {v0}, Landroid/ext/MainService;->e1()V"""

ON_PAUSE_NEW = """    sget-boolean v0, Landroid/ext/r;->nexusPower:Z

    if-eqz v0, :cond_1

    sget-boolean v0, Landroid/ext/m2;->a:Z

    if-eqz v0, :cond_1

    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    if-eqz v0, :cond_1

    iget-object v0, v0, Landroid/ext/MainService;->j:Landroid/ext/HotPoint;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/ext/FloatPanel;->g()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    invoke-virtual {v0}, Landroid/ext/MainService;->e1()V"""

# Density-bucket icon overrides: family -> {bucket: px}. Every bucket the
# original occupies must be overridden or the old GG icon wins at that density.


# ---------------------------------------------------------------- render ---

def switch_new(ids) -> str:
    """The full onClick sparse-switch block, with ids interpolated."""
    return _switch_new(ids)


def apply_tab_method(ids) -> str:
    return _apply_tab_method(ids)


def fade_in_method(ids) -> str:
    return _fade_in_method(ids)


def power_methods(ids) -> str:
    """Fields + nexusApplyTab/nexusFadeIn/nexusEnv/power methods."""
    out = (POWER_METHODS_NEW_RAW
           .replace("@@NEXUS_APPLY_TAB@@", _apply_tab_method(ids))
           .replace("@@NEXUS_FADE_IN@@", _fade_in_method(ids))
           .replace("@@NEXUS_ENV@@", "")
           .replace("@@NEXUS_MODULES@@", modules_methods(ids)))
    # @@ID:name@@ rather than {ids.hex(...)}: the raw template is full of smali
    # braces ({p0}, {v0, v1}) which str.format would try to interpret.
    out = re.sub(r"@@ID:(\w+)@@", lambda m: ids.hex(m.group(1)), out)
    return out


# onClick(Landroid/view/View;)V is an instance method, so its frame is
# `.registers` (params + locals) or, as apktool's baksmali writes it,
# `.locals` (locals only, params implied). Both encode the same 2-register
# frame, and Nexus's injected switch needs room for v0..v9. Widening the
# frame is therefore +8 whichever spelling the decoder chose.
ONCLICK_METHOD = ".method public onClick(Landroid/view/View;)V"
ONCLICK_METHOD_RE = re.compile(r"^\.method public onClick\(Landroid/view/View;\)V$", re.M)
ONCLICK_REGISTER_GROWTH = 8


def widen_onclick_frame(smali: str) -> str:
    """Give onClick enough registers for the injected tab switch.

    Reads whichever directive the decoder emitted and writes the widened
    count back in the same spelling, so an apktool tree stays `.locals` and
    an MT Manager tree stays `.registers`.
    """
    m = re.search(r"^(" + re.escape(ONCLICK_METHOD) + r")\n(\s*\.(?:registers|locals)\s+\d+)\s*$",
                  smali, re.M)
    if not m:
        raise PatchError("onClick frame: method header or register directive not found")
    head = re.match(r"^(\s*)(\.(?:registers|locals))\s+(\d+)$", m.group(2))
    indent, directive, count = head.group(1), head.group(2), int(head.group(3))
    # `.registers` counts params too, so both spellings widen by the same delta.
    want = count + ONCLICK_REGISTER_GROWTH
    line = f"{indent}{directive} {want}"
    return smali[:m.start()] + m.group(1) + "\n" + line + smali[m.end():]


def render(ids) -> dict:
    """Everything that gets spliced into r.smali, built fresh each call."""
    return {
        "switch": _switch_new(ids),
        "power_methods": power_methods(ids),
    }


def transform_smali(smali: str, ids) -> str:
    parts = render(ids)
    smali = widen_onclick_frame(smali)
    smali = replace_once(smali, COUNT_ANCHOR, COUNT_NEW, "button-count const")
    smali = replace_once(smali, ARRAY_ANCHOR, _array_new(ids), ":array_0 payload")
    smali = replace_once(smali, SWITCH_ANCHOR, parts["switch"], "onClick sparse-switch")
    smali = replace_once(smali, RESUME_ANCHOR, RESUME_NEW, "onResume float-restore + power-refresh")
    smali = replace_once(smali, POWER_METHODS_ANCHOR,
                         parts["power_methods"] + "\n\n.method protected onSaveInstanceState(Landroid/os/Bundle;)V",
                         "power methods + tab restore insert")
    smali = replace_once(smali, ON_PAUSE_ANCHOR, ON_PAUSE_NEW, "onPause float guard")
    smali = replace_once(smali, POSTRESUME_ANCHOR, POSTRESUME_NEW, "onPostResume re-apply")
    smali = replace_once(smali, Z_ANCHOR, Z_NEW, "z() tab + power apply")
    smali = transform_activity_result(smali)
    return smali


# ---------------------------------------------------------------- dialogs ---

# android/ext/f.smali is GameGuardian's obfuscated Alert helper. Method
# c(Context) builds every AlertDialog.Builder, and every one of them ends up in
# t(AlertDialog), which calls show() and then does post-show window fixups.
# Method t() is therefore the single funnel for dialog styling: 46 of 46
# creation sites reach it.
#
# The anchor pins the show() call together with the h() install-mode check that
# follows it, because t() must stay unique and h() is what decides whether the
# remaining fixups run at all (it returns true when MainService is absent, i.e.
# install mode). The surface goes BEFORE show() so the Window has its
# background before the decor is drawn; the button goes AFTER show() because
# getButton() is only non-null once the dialog exists, and crucially BEFORE the
# h() call so it still runs in install mode.
DIALOG_ANCHOR = '''\
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    invoke-static {}, Landroid/ext/f;->h()Z
'''

DIALOG_SURFACE = '''\
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;
    move-result-object v1
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;
    move-result-object v1
    const v2, @@ID:nexus_bg_dialog@@
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;
    move-result-object v1
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;
    move-result-object v2
    invoke-virtual {v2, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V
'''

DIALOG_PRIMARY = '''\
    const/4 v2, 0x0
    invoke-virtual {p0, v2}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;
    move-result-object v1
    if-eqz v1, :nexus_primary_done
    const v2, @@ID:nexus_bg_primary@@
    invoke-virtual {v1, v2}, Landroid/widget/Button;->setBackgroundResource(I)V
    const v2, 0xff1a1a1c
    invoke-virtual {v1, v2}, Landroid/widget/Button;->setTextColor(I)V
    :nexus_primary_done
'''


def _dialog_new(ids) -> str:
    """t() with the surface and primary-button blocks spliced around show().

    After show() the dialog is registered in Script.s1 so Nexus can dismiss
    it when the owning script or module ends (JavaGuiCleanup, on the main
    thread). Dismissing is safe now that f$k.onDismiss is hardened against
    corrupted listener entries. v0 is dead here (only v1/v2 are live), so
    it is reused to load Script.s1; :nexus_reg_done is unique to this
    insertion.
    """
    register = (
        "    sget-object v0, Landroid/ext/Script;->s1:Ljava/util/ArrayList;\n"
        "    if-nez v0, :nexus_reg_done\n"
        "    new-instance v0, Ljava/util/ArrayList;\n"
        "    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V\n"
        "    sput-object v0, Landroid/ext/Script;->s1:Ljava/util/ArrayList;\n"
        "    :nexus_reg_done\n"
        "    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n"
    )
    return (DIALOG_SURFACE
            + "\n    invoke-virtual {p0}, Landroid/app/Dialog;->show()V\n\n"
            + register
            + DIALOG_PRIMARY
            + "\n    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->clampDialogHeight(Landroid/app/Dialog;)V\n"
            + "\n    invoke-static {}, Landroid/ext/f;->h()Z\n")


def dialog_new(ids) -> str:
    return _dialog_new(ids)


def transform_dialogs(smali: str, ids) -> str:
    new = re.sub(r"@@ID:(\w+)@@", lambda m: ids.hex(m.group(1)), _dialog_new(ids))
    return replace_once(smali, DIALOG_ANCHOR, new, "f.t dialog chrome")


def transform_dialog_builder(smali: str) -> str:
    """Replace f.smali's c(Context) dialog builder factory with NexusHost.dialogBuilder."""
    return replace_once(smali, DIALOG_BUILDER_ANCHOR, DIALOG_BUILDER_NEW,
                        "f.c dialog builder delegation")


# --------------------------------------------------------------- f.w show ---
# f.w(AlertDialog) is the second show path next to the f.t funnel: it calls
# Dialog.show() directly, so dialogs shown through it (the daemon-failed
# "Fix it" dialog among them) kept the framework window background and
# stock buttons while every t() dialog wore the Nexus chrome. Mirror t()'s
# surface + primary-button styling here, before the show.

DIALOG_W_ANCHOR = """\
.method public static w(Landroid/app/AlertDialog;)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V"""

DIALOG_W_NEW = """\
.method public static w(Landroid/app/AlertDialog;)V
    .locals 4

    .line 1
    # nexus: same chrome as the f.t funnel (surface + primary button)
    invoke-virtual {p0}, Landroid/app/AlertDialog;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, @@ID:nexus_bg_dialog@@

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {p0}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    const/4 v2, -0x1

    invoke-virtual {p0, v2}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object v1

    if-eqz v1, :nexus_w_pos_done

    const v2, @@ID:nexus_bg_primary@@

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setBackgroundResource(I)V

    const v2, 0xff1a1a1c

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setTextColor(I)V

    :nexus_w_pos_done
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->clampDialogHeight(Landroid/app/Dialog;)V

    :try_start_0
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V"""


def _render_id(template: str, ids) -> str:
    return re.sub(r"@@ID:(\w+)@@", lambda m: ids.hex(m.group(1)), template)


def transform_dialog_w(smali: str, ids) -> str:
    """Give f.w()-shown dialogs the same chrome as the f.t funnel."""
    if "nexus_w_pos_done" in smali:
        return smali
    return replace_once(smali, DIALOG_W_ANCHOR, _render_id(DIALOG_W_NEW, ids),
                        "f.w dialog chrome")


# ----------------------------------------------------------------- f$k.onDismiss ---
# GG's f$k is an AlertDialog OnDismissListener wrapper. Its onDismiss() iterates
# its own listener list (f$k.a) and check-cast's every element to
# OnDismissListener. If that list is corrupted (e.g. an ArrayList element) the
# cast throws ClassCastException on the main looper whenever ANY dialog is
# dismissed -- including during script teardown. Harden it to skip entries that
# are not OnDismissListener instead of crashing.
FK_REL = "smali/android/ext/f$k.smali"

FK_ONDISMISS_ANCHOR = '''\
    move-result-object v1

    check-cast v1, Landroid/content/DialogInterface$OnDismissListener;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    goto :goto_0'''

FK_ONDISMISS_NEW = '''\
    move-result-object v1

    :nexus_cc_try
    check-cast v1, Landroid/content/DialogInterface$OnDismissListener;

    if-nez v1, :cond_0

    goto :goto_0

    :nexus_cc_end
    .catch Ljava/lang/ClassCastException; {:nexus_cc_try .. :nexus_cc_end} :nexus_cc_catch

    :cond_0
    invoke-interface {v1, p1}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    goto :goto_0

    :nexus_cc_catch
    move-exception v1

    goto :goto_0'''


def transform_fk_onDismiss(smali: str) -> str:
    """Wrap f$k.onDismiss's check-cast in a try/catch ClassCastException so a
    corrupted listener list (e.g. an ArrayList element) skips the invalid entry
    instead of throwing ClassCastException on the main looper whenever a dialog
    is dismissed -- including during script teardown."""
    if ":nexus_cc_try" in smali:
        raise PatchError("f$k.smali: onDismiss already hardened (already patched?)")
    smali = replace_once(smali, FK_ONDISMISS_ANCHOR, FK_ONDISMISS_NEW,
                         "f$k.onDismiss check-cast try/catch guard")
    return smali


# ------------------------------------------------------- update check ---
# GG starts a background thread at boot that asks its server for the newest
# official version and, when the answer is newer than this build, shows a
# "Found new version" dialog with a Download button. Nexus is a patched 101.4
# fork: the offer can only replace the patch, and it also sets f1.a, which
# makes every script print "Perhaps this script needs the latest version" and
# suppresses log sending. Disable the check at h(), the only place that starts
# the thread. f1.a must be set explicitly: Script$ScriptThread.run reads it
# unconditionally, and the check thread used to be what initialised it.
UPDATE_CHECK_REL = "smali/android/ext/f1.smali"
UPDATE_CHECK_MARK = "nexus_no_update_check"

UPDATE_CHECK_ANCHOR = '''\
.method private static h()V
    .locals 3

    .line 1
    new-instance v0, Landroid/ext/g0;

    new-instance v1, Landroid/ext/f1$b;

    invoke-direct {v1}, Landroid/ext/f1$b;-><init>()V

    const-string v2, "checkNewVersion"

    invoke-direct {v0, v1, v2}, Landroid/ext/g0;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method'''

UPDATE_CHECK_NEW = '''\
.method private static h()V
    .locals 3

    # nexus_no_update_check: Nexus is a patched build, so a newer official
    # version is not installable without losing the patch. Keep f1.a false for
    # Script$ScriptThread.run, and never start the check thread.
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sput-object v0, Landroid/ext/f1;->a:Ljava/lang/Boolean;

    return-void
.end method'''


def transform_update_check(smali: str) -> str:
    """Stop GG's boot-time official-version check and its update dialog."""
    if UPDATE_CHECK_MARK in smali:
        return smali
    return replace_once(smali, UPDATE_CHECK_ANCHOR, UPDATE_CHECK_NEW,
                        "f1.h new-version check")


# ------------------------------------------------------- float process icon ---
# GameGuardian draws the attached app's icon as a compound drawable on the
# speed readout. Nexus's float is the app's icon in a ring (hot_point_icon),
# so the drawable belongs on that ImageView instead. HotPoint$e is the
# runnable HotPoint.y() posts: it already runs on the main thread and already
# holds the drawable, so rewriting its body moves the icon with no new thread
# hop and no new class. A null drawable -- GG copies with Tools.R1, which
# passes null through -- clears the icon and leaves the ring, which is the
# no-process look.
HOT_POINT_ICON_REL = "smali/android/ext/HotPoint$e.smali"

# The float itself, and the icon size it derives from q. GameGuardian's 48dp
# max is sized for its own badge; Nexus's ring carries an app icon, which needs
# the extra room to stay legible over a game. 56dp is the next icon size up and
# keeps the two-per-step shrink (q 0..12) intact.
HOT_POINT_SIZE_REL = "smali/android/ext/HotPoint.smali"
HOT_POINT_SIZE_MARK = "nexus_float_size"

HOT_POINT_SIZE_ANCHOR = '''\
.method public getSizePx()I
    .locals 1

    iget v0, p0, Landroid/ext/HotPoint;->q:I

    mul-int/lit8 v0, v0, 0x2

    rsub-int/lit8 v0, v0, 0x30

    int-to-float v0, v0

    invoke-static {v0}, Landroid/ext/Tools;->G(F)F

    move-result v0

    float-to-int v0, v0

    return v0
.end method'''

HOT_POINT_SIZE_NEW = '''\
.method public getSizePx()I
    .locals 1

    # nexus_float_size: 56dp at q=0, 2dp off per step.
    iget v0, p0, Landroid/ext/HotPoint;->q:I

    mul-int/lit8 v0, v0, 0x2

    rsub-int/lit8 v0, v0, 0x38

    int-to-float v0, v0

    invoke-static {v0}, Landroid/ext/Tools;->G(F)F

    move-result v0

    float-to-int v0, v0

    return v0
.end method'''


def transform_hot_point_size(smali: str) -> str:
    """Grow the float from 48dp to 56dp at its largest size."""
    if HOT_POINT_SIZE_MARK in smali:
        return smali
    return replace_once(smali, HOT_POINT_SIZE_ANCHOR, HOT_POINT_SIZE_NEW,
                        "HotPoint.getSizePx float size")

HOT_POINT_ICON_ANCHOR = '''\
.method public run()V
    .locals 3

    iget-object v0, p0, Landroid/ext/HotPoint$e;->b:Landroid/ext/HotPoint;

    iget-object v1, v0, Landroid/ext/HotPoint;->y:Landroid/widget/TextView;

    iget-object v2, p0, Landroid/ext/HotPoint$e;->a:Landroid/graphics/drawable/Drawable;

    iget v0, v0, Landroid/ext/HotPoint;->q:I

    rsub-int/lit8 v0, v0, 0x18

    invoke-static {v1, v2, v0}, Landroid/ext/Tools;->c(Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;I)V

    return-void
.end method'''

HOT_POINT_ICON_NEW = '''\
.method public run()V
    .locals 3

    iget-object v0, p0, Landroid/ext/HotPoint$e;->b:Landroid/ext/HotPoint;

    iget-object v1, v0, Landroid/ext/HotPoint;->s:Landroid/widget/ImageView;

    if-eqz v1, :nexus_float_icon_done

    iget-object v2, p0, Landroid/ext/HotPoint$e;->a:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->tintFloatFrame(Landroid/view/View;)V

    :nexus_float_icon_done
    return-void
.end method'''


# ---------------------------------------------------------- display cutout ---

# The floating windows never opted into cutout layout, so on notch devices
# the window (and its background) stops at the cutout instead of drawing
# behind it. i1 (the service dialog) already pads its content for the
# cutout inset — it just never receives one. Setting
# layoutInDisplayCutoutMode=SHORT_EDGES (1) on API 28+ lets the window
# extend behind the cutout while existing inset padding keeps the tab
# buttons below it. HotPoint/FloatPanel get the same flag so the icon
# window can be dragged over the notch area like any other edge.

I1_CUTOUT_ANCHOR = """    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    return-object v0"""

I1_CUTOUT_NEW = """    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->dimAmount:F

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v1, v2, :cond_nexus_cutout

    const/4 v1, 0x1

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->layoutInDisplayCutoutMode:I

    :cond_nexus_cutout
    # nexus_notch_fill: extend the window behind the status bar so the
    # panel scrim paints the notch/status strip instead of leaving it
    # transparent over the wallpaper. i1 already pads its content for
    # the top inset, so the tab bar stays below the camera.
    iget v1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    or-int/lit16 v1, v1, 0x100

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    return-object v0"""


def transform_i1_cutout(smali: str) -> str:
    """Let the service dialog window draw behind the display cutout."""
    if "layoutInDisplayCutoutMode" in smali:
        return smali
    return replace_once(smali, I1_CUTOUT_ANCHOR, I1_CUTOUT_NEW,
                        "i1 cutout mode")


HOTPOINT_CUTOUT_ANCHOR = """    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    return-void"""

HOTPOINT_CUTOUT_NEW = """    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v1, v2, :cond_nexus_cutout

    const/4 v1, 0x1

    iput v1, v0, Landroid/view/WindowManager$LayoutParams;->layoutInDisplayCutoutMode:I

    :cond_nexus_cutout
    return-void"""


def transform_hotpoint_cutout(smali: str) -> str:
    """Let the float icon window enter the cutout area when dragged there."""
    if "layoutInDisplayCutoutMode" in smali:
        return smali
    return replace_once(smali, HOTPOINT_CUTOUT_ANCHOR, HOTPOINT_CUTOUT_NEW,
                        "hotpoint cutout mode")


FLOATPANEL_CUTOUT_ANCHOR = """    iget-object v4, p0, Landroid/ext/FloatPanel;->a:Landroid/view/WindowManager$LayoutParams;

    iput v3, v4, Landroid/view/WindowManager$LayoutParams;->width:I

    iput v3, v4, Landroid/view/WindowManager$LayoutParams;->height:I"""

FLOATPANEL_CUTOUT_NEW = FLOATPANEL_CUTOUT_ANCHOR + """

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1c

    if-lt v3, v5, :cond_nexus_cutout_fp

    const/4 v3, 0x1

    iput v3, v4, Landroid/view/WindowManager$LayoutParams;->layoutInDisplayCutoutMode:I

    :cond_nexus_cutout_fp"""


def transform_floatpanel_cutout(smali: str) -> str:
    """Same cutout opt-in for FloatPanel windows (time-jump panel)."""
    if "layoutInDisplayCutoutMode" in smali:
        return smali
    return replace_once(smali, FLOATPANEL_CUTOUT_ANCHOR, FLOATPANEL_CUTOUT_NEW,
                        "floatpanel cutout mode")


def transform_hot_point_icon(smali: str) -> str:
    """Move GG's process icon from the speed readout to the float icon.

    The icon view's background is the Nexus ring, so setting the drawable
    here shows the app icon inside it and clearing it leaves the outline.
    """
    if ":nexus_float_icon_done" in smali:
        return smali
    return replace_once(smali, HOT_POINT_ICON_ANCHOR, HOT_POINT_ICON_NEW,
                        "HotPoint$e.run process icon")


B3_TINT_ANCHOR = """\
.method a(ZI)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroid/ext/b3;->k:Landroid/view/View;

    if-eqz p1, :cond_0

    const p1, -0x7f8bbd6c

    goto :goto_0

    :cond_0
    iget p1, p0, Landroid/ext/b3;->m:I

    if-ne p1, p2, :cond_1

    const p1, -0x7f6b6bbe"""

# nexus_row_colors: selected (checked) = accent 38%, highlight
# (focused row) = accent 16% — darker selected so the two states read
# apart at a glance. Both follow the accent setting at runtime.
B3_TINT_NEW = """\
.method a(ZI)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroid/ext/b3;->k:Landroid/view/View;

    if-eqz p1, :cond_0

    sget-object v1, Landroid/ext/MainService;->context:Landroid/content/Context;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->rowSelectedColor(Landroid/content/Context;)I

    move-result p1

    goto :goto_0

    :cond_0
    iget p1, p0, Landroid/ext/b3;->m:I

    if-ne p1, p2, :cond_1

    sget-object v1, Landroid/ext/MainService;->context:Landroid/content/Context;

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->rowHighlightColor(Landroid/content/Context;)I

    move-result p1"""

B3_TAIL_ANCHOR = """    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    return-void
.end method"""

B3_TAIL_NEW = """    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->tintRowTexts(Landroid/view/View;)V

    return-void
.end method"""

Y0B_TINT_ANCHOR = """\
.method private e(Landroid/ext/y0$b$e;)V
    .locals 2"""

Y0B_TINT_CONST_ANCHOR = """    const v1, -0x7f8bbd6c"""

Y0B_TINT_CONST_NEW = """    sget-object v2, Landroid/ext/MainService;->context:Landroid/content/Context;

    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->rowSelectedColor(Landroid/content/Context;)I

    move-result v1"""


ADDRESS_ARRAY_TAIL_ANCHOR = """\
    const/4 v10, 0x0

    goto :goto_2

    :goto_3
    return-object p2
.end method"""

ADDRESS_ARRAY_TAIL_NEW = """\
    const/4 v10, 0x0

    goto :goto_2

    :goto_3
    invoke-static {p2}, Lorg/vekendian/nexus/modules/NexusHost;->tintRowTexts(Landroid/view/View;)V

    return-object p2
.end method"""

ARRAY_ADAPTER_TAIL_ANCHOR = """\
    invoke-static {v0, p1, p3}, Landroid/ext/Tools;->c(Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;I)V

    :cond_4
    return-object p2
.end method"""

ARRAY_ADAPTER_TAIL_NEW = """\
    invoke-static {v0, p1, p3}, Landroid/ext/Tools;->c(Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;I)V

    :cond_4
    invoke-static {p2}, Lorg/vekendian/nexus/modules/NexusHost;->tintRowTexts(Landroid/view/View;)V

    return-object p2
.end method"""


def transform_row_tints(smali: str, rel: str) -> str:
    """Row mark colours follow the accent setting, selected darker than
    highlight (b3 selected/highlight, y0$b marked); row texts repaint
    at bind end in the adapters (their own colour sets run after
    b3.a where they set them at all)."""
    if rel.endswith("b3.smali"):
        if "rowSelectedColor" in smali:
            return smali
        smali = replace_once(smali, B3_TINT_ANCHOR, B3_TINT_NEW, "b3 row colours")
        return replace_once(smali, B3_TAIL_ANCHOR, B3_TAIL_NEW, "b3 row texts")
    if rel.endswith("AddressArrayAdapter.smali"):
        if "tintRowTexts" in smali:
            return smali
        return replace_once(smali, ADDRESS_ARRAY_TAIL_ANCHOR,
                            ADDRESS_ARRAY_TAIL_NEW, "address adapter row texts")
    if rel.endswith("ext/ArrayAdapter.smali"):
        if "tintRowTexts" in smali:
            return smali
        return replace_once(smali, ARRAY_ADAPTER_TAIL_ANCHOR,
                            ARRAY_ADAPTER_TAIL_NEW, "array adapter row texts")
    if "rowSelectedColor" in smali:
        return smali
    smali = replace_once(smali, Y0B_TINT_ANCHOR,
                         Y0B_TINT_ANCHOR.replace(".locals 2", ".locals 3"),
                         "y0$b locals")
    return replace_once(smali, Y0B_TINT_CONST_ANCHOR, Y0B_TINT_CONST_NEW,
                        "y0$b marked colour")


SETTINGS_HIGHLIGHT_ACCENT_ANCHOR = """\
    :cond_2
    if-eqz v4, :cond_3

    const v4, 0x33ff7a00

    invoke-virtual {v5, v4}, Landroid/view/View;->setBackgroundColor(I)V"""

SETTINGS_HIGHLIGHT_ACCENT_NEW = """\
    :cond_2
    if-eqz v4, :cond_3

    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v4

    invoke-static {v4}, Lorg/vekendian/nexus/modules/NexusHost;->rowHighlightColor(Landroid/content/Context;)I

    move-result v4

    invoke-virtual {v5, v4}, Landroid/view/View;->setBackgroundColor(I)V"""


def transform_settings_highlight_accent(smali: str) -> str:
    """The settings "this is on" tint follows the accent (highlight tone)."""
    if "rowHighlightColor" in smali:
        return smali
    return replace_once(smali, SETTINGS_HIGHLIGHT_ACCENT_ANCHOR,
                        SETTINGS_HIGHLIGHT_ACCENT_NEW,
                        "settings highlight accent")


J2_REL = "smali/android/ext/j2.smali"

J2_INSTALL_ANCHOR = "    invoke-virtual {p1, v3}, Landroid/ext/Searcher;->G(I)La/e;"

J2_ONCLICK_HEAD_ANCHOR = """    .line 1
    const/4 v0, -0x1"""

J2_ONCLICK_HEAD_NEW = """    .line 1
    invoke-static {p0, p2}, Lorg/vekendian/nexus/modules/NexusHost;->tryRunParallelSearch(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_nexus_stock

    return-void

    :cond_nexus_stock
    const/4 v0, -0x1"""


def transform_j2_search_hooks(smali: str) -> str:
    """Install the parallel-search UI hook + positive-button intercept in j2.

    j2 builds the search dialog (Searcher.G(I) is its last setup call
    before the builder) and owns the dialog button listener: BUTTON_POSITIVE
    arrives at onClick(DialogInterface,I) head, where NexusHost gets first
    refusal only when Parallel mode is on for this dialog instance.
    """
    if "tryRunParallelSearch" not in smali:
        smali = replace_once(smali, J2_ONCLICK_HEAD_ANCHOR, J2_ONCLICK_HEAD_NEW,
                             "j2 parallel intercept")
    if "installSearchParallel" not in smali:
        smali = replace_once(smali, J2_INSTALL_ANCHOR,
                             J2_INSTALL_ANCHOR + "\n\n"
                             "    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->installSearchParallel(Ljava/lang/Object;)V",
                             "j2 parallel install hook")
    return smali


def transform_config_adapter(smali: str, ids) -> str:
    """Route the floating Settings Permissions row to NexusHost.

    Also descends into wrapped settings rows in l() (see
    SETTINGS_WRAP_*): without that, label localisation and GG's runtime
    icons would silently stop applying to every wrapped row.
    """
    if ":cond_nexus_wrap" not in smali:
        smali = replace_once(smali, SETTINGS_WRAP_CHECK_ANCHOR,
                             SETTINGS_WRAP_CHECK_NEW, "settings wrap check")
        smali = replace_once(smali, SETTINGS_WRAP_DESCENT_ANCHOR,
                             SETTINGS_WRAP_DESCENT_NEW, "settings wrap descent")
    start = smali.find(CONFIG_ONITEM_METHOD)
    if start < 0:
        raise PatchError("ConfigListAdapter: onItemClick method not found")
    end = smali.find(".end method", start)
    if end < 0:
        raise PatchError("ConfigListAdapter: onItemClick end not found")
    body = smali[start:end]
    if "sswitch_nexus_permissions" in body:
        return smali
    if body.count(CONFIG_PERMISSIONS_CASE_ANCHOR) != 1:
        raise PatchError("ConfigListAdapter: onItemClick case anchor not found")
    data_start = body.rfind(".sparse-switch")
    data_end = body.find(".end sparse-switch", data_start)
    if data_start < 0 or data_end < 0:
        raise PatchError("ConfigListAdapter: onItemClick sparse-switch not found")
    rows = [
        ("nexus_row_permissions", "sswitch_nexus_permissions"),
    ]
    payload = "".join(
        f"        {ids.hex(name)} -> :{label}\n" for name, label in rows)
    body = body[:data_end] + payload + body[data_end:]
    body = body.replace(CONFIG_PERMISSIONS_CASE_ANCHOR,
                        CONFIG_PERMISSIONS_CASE_NEW, 1)
    return smali[:start] + body + smali[end:]


# ------------------------------------------------- stock row icons off ----
# ConfigListAdapter.p(TextView) applies GG's stock leading icons (async,
# via Tools.c -> Tools.d compound-drawable plumbing). Nexus rows already
# carry their icons from the layout (drawableStart), so p() would layer
# the old stock icon over/under ours — the duplicated-icon bug seen on
# device. p() does nothing else, so it becomes a no-op.

CONFIG_P_NOOP_ANCHOR = """\
.method private p(Landroid/widget/TextView;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I"""

CONFIG_P_NOOP_NEW = """\
.method private p(Landroid/widget/TextView;)V
    .locals 2

    .line 1
    # nexus_no_stock_icons: layout icons win; stock p() icons disabled
    return-void

    invoke-virtual {p1}, Landroid/view/View;->getId()I"""


def transform_config_adapter_p_noop(smali: str) -> str:
    """Disable GG's stock floating-settings row icons (layout icons win)."""
    if "nexus_no_stock_icons" in smali:
        return smali
    return replace_once(smali, CONFIG_P_NOOP_ANCHOR, CONFIG_P_NOOP_NEW,
                        "stock row icon noop")


# ------------------------------------------------- n1: x86_64 format + watch button ---
# n1 owns the search-results adapter and the Value Format dialog data:
# l() builds the 14-entry format label list, v() the short prefixes,
# g() the per-format colours, and getView's renderer turns the format
# bitmask (field j, bit = 1 << format index) into row text. x86_64 is
# format 14 (bit 0x4000), appended at the end so persisted format
# bitmasks keep their meaning. The renderer branch decodes the stored
# value with X86Disasm.disasmLong. Separately, getView's tail tags the
# Nexus watch button (inserted by the layout pass) with the row
# position; NexusHost's listener resolves the address via e(I)J.

N1_REL = "smali/android/ext/n1.smali"

N1_L_SIZE_ANCHOR = """    const/16 v0, 0xe

    new-array v0, v0, [Ljava/lang/CharSequence;"""
N1_L_SIZE_NEW = """    const/16 v0, 0xf

    new-array v0, v0, [Ljava/lang/CharSequence;"""

N1_L_TAIL_ANCHOR = """    const/16 v2, 0xd

    aput-object v1, v0, v2

    return-object v0"""

N1_L_TAIL_NEW = """    const/16 v2, 0xd

    aput-object v1, v0, v2

    # nexus_x64_format: x86_64 opcodes (format 14)
    const v1, 0x7f0900d7

    invoke-static {v1}, Landroid/ext/b2;->f(I)Ljava/lang/String;

    move-result-object v4

    const/4 v3, 0x1

    new-array v5, v3, [Ljava/lang/Object;

    const-string v6, "X86_64"

    const/4 v2, 0x0

    aput-object v6, v5, v2

    invoke-static {v4, v5}, Landroid/ext/Tools;->L1(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    const/16 v2, 0xe

    aput-object v4, v0, v2

    return-object v0"""

N1_V_SIZE_ANCHOR = """    const/16 v0, 0xe

    new-array v1, v0, [Ljava/lang/CharSequence;"""
N1_V_SIZE_NEW = """    const/16 v0, 0xf

    new-array v1, v0, [Ljava/lang/CharSequence;"""

N1_V_TAIL_ANCHOR = """    aput-object v2, v1, v4

    invoke-static {}, Landroid/ext/n1;->g()[I"""
N1_V_TAIL_NEW = """    aput-object v2, v1, v4

    const/16 v4, 0xe

    const-string v2, "X64"

    aput-object v2, v1, v4

    invoke-static {}, Landroid/ext/n1;->g()[I"""

N1_G_SIZE_ANCHOR = """    const/16 v2, 0xe

    new-array v2, v2, [I"""
N1_G_SIZE_NEW = """    const/16 v2, 0xf

    new-array v2, v2, [I"""

N1_G_TAIL_ANCHOR = """    sput-object v2, Landroid/ext/n1;->w:[I"""
N1_G_TAIL_NEW = """    # nexus_x64_color: the Nexus yellow-pink token, resolved by
    # name in NexusHost (no pinned colour id exists for it).
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->x64Color()I

    move-result v0

    const/16 v1, 0xe

    aput v0, v2, v1

    sput-object v2, Landroid/ext/n1;->w:[I"""

N1_RENDER_ANCHOR = """    :cond_a
    iget v0, v11, Landroid/ext/n1;->j:I

    and-int/lit8 v0, v0, 0x40"""

N1_RENDER_NEW = """    :cond_a
    iget v0, v11, Landroid/ext/n1;->j:I

    const/16 v1, 0x4000

    and-int/2addr v0, v1

    if-eqz v0, :cond_nexus_x64_done

    invoke-static {v13, v14, v8, v9}, Lorg/vekendian/nexus/disasm/X86Disasm;->disasmLong(JJ)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_nexus_x64_done

    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_nexus_x64_done
    iget v0, v11, Landroid/ext/n1;->j:I

    and-int/lit8 v0, v0, 0x40"""

N1_TAB_ANCHOR = """    invoke-virtual {v0}, Landroid/ext/MainService;->H()I

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x0"""

N1_TAB_NEW = """    invoke-virtual {v0}, Landroid/ext/MainService;->H()I

    move-result v0

    # nexus_tab_shift: Saved is tab 3 after the Agent insert (was 2);
    # comparing against 2 truncated the format list on the Search tab
    # (now 2) and hid the x86_64 entry there.
    const/4 v1, 0x3

    const/4 v2, 0x0"""

N1_DEFAULT_ANCHOR = """    const/16 v1, -0x3e7f

    iput v1, p0, Landroid/ext/n1;->j:I"""

N1_DEFAULT_NEW = """    # nexus_x64_optin: stock default has bit 14 (now x86_64) set among
    # its unused high bits; clear it so the format is opt-in, not on
    # for every row of a fresh install.
    const/16 v1, -0x7e7f

    iput v1, p0, Landroid/ext/n1;->j:I"""

# n1.c renders both the search-results rows (AddressArrayAdapter mask)
# and the saved rows (SavedListAdapter mask): its third asm slot
# (b3.i, the ARM64 slot) gains the x86_64 branch. v1/v2 = address,
# v3/v4 = value, p5 = format mask, v8 = slot view, v13 = 4 (N kind),
# v5 = previous N result — all live at the anchor.
N1_C_X86_ANCHOR = """    iget-object v8, v0, Landroid/ext/b3;->i:Landroid/widget/TextView;

    if-nez v9, :cond_8"""

N1_C_X86_NEW = """    iget-object v8, v0, Landroid/ext/b3;->i:Landroid/widget/TextView;

    # nexus_x86_saved_slot: decode x86_64 (bit 14) into v15 first
    # (dead here), then let the ARM64 segment run; the two are
    # combined at :goto_8 so x86_64 no longer overrides ARM64
    # when both formats are selected. (23x form: p5 is register
    # 21 here, too wide for the /2addr and lit16 nibbles.)
    const/16 v12, 0x4000

    and-int v12, p5, v12

    if-eqz v12, :nexus_x86_none

    invoke-static {v1, v2, v3, v4}, Lorg/vekendian/nexus/disasm/X86Disasm;->disasmLong(JJ)Ljava/lang/String;

    move-result-object v15

    goto :nexus_x86_have

    :nexus_x86_none
    const/4 v15, 0x0

    :nexus_x86_have
    if-nez v9, :cond_8"""

N1_C_COMBINE_ANCHOR = """    :goto_8
    invoke-static {v8, v1, v5, v13}, Landroid/ext/n1;->N(Landroid/widget/TextView;Ljava/lang/CharSequence;II)I"""

N1_C_COMBINE_NEW = """    :goto_8
    # nexus_x86_combine: ARM64 text (already ';'-terminated) plus a
    # space, then the x86_64 text spanned in the X64 colour — the
    # same colour the Value Format dialog labels it with. With no
    # ARM64 text the x86_64 text takes the slot, also spanned.
    # v13 (the N() kind) must survive; v2/v10/v12/v14 are dead here.
    if-eqz v15, :nexus_x86_done

    if-eqz v1, :nexus_x86_replace

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v10

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/CharSequence;)V

    const/16 v14, 0x20

    invoke-virtual {v12, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v12, Landroid/text/SpannableStringBuilder;

    invoke-direct {v12, v1}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    add-int/lit8 v10, v10, 0x1

    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->x64Color()I

    move-result v1

    new-instance v14, Landroid/text/style/ForegroundColorSpan;

    invoke-direct {v14, v1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    invoke-virtual {v12}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v1

    const/16 v2, 0x21

    invoke-interface {v12, v14, v10, v1, v2}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    move-object v1, v12

    goto :nexus_x86_done

    :nexus_x86_replace
    new-instance v12, Landroid/text/SpannableStringBuilder;

    invoke-direct {v12, v15}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->x64Color()I

    move-result v1

    new-instance v14, Landroid/text/style/ForegroundColorSpan;

    invoke-direct {v14, v1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    const/4 v10, 0x0

    invoke-virtual {v12}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v1

    const/16 v2, 0x21

    invoke-interface {v12, v14, v10, v1, v2}, Landroid/text/Spannable;->setSpan(Ljava/lang/Object;III)V

    move-object v1, v12

    :nexus_x86_done
    invoke-static {v8, v1, v5, v13}, Landroid/ext/n1;->N(Landroid/widget/TextView;Ljava/lang/CharSequence;II)I"""

LA_A_UIMODE_ANCHOR = """\
    invoke-static {p1}, La/b;->i(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p1

    invoke-super {p0, p1}, Landroid/app/Activity;->attachBaseContext(Landroid/content/Context;)V"""

LA_A_UIMODE_NEW = """\
    invoke-static {p1}, La/b;->i(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->wrapUiMode(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p1

    invoke-super {p0, p1}, Landroid/app/Activity;->attachBaseContext(Landroid/content/Context;)V"""


def transform_la_a_uimode(smali: str) -> str:
    """Chain the ui-mode wrap after GG's own base-context wrap in La/a."""
    if "wrapUiMode" in smali:
        return smali
    return replace_once(smali, LA_A_UIMODE_ANCHOR, LA_A_UIMODE_NEW,
                        "La/a ui-mode wrap")


# -------------------------------------------------------- live theme (La/b) ---

# La/b is GG's locale/config wrapper: it keeps a static Configuration d and
# force-applies it to the shared resources on every getResources() call. If a
# component callback feeds g() a fresh config carrying the system theme, d is
# overwritten and the picker's forced ui-mode disappears until restart.
LAB_APPLY_ANCHOR = """\
    :cond_2
    invoke-static {p0}, La/b;->c(Landroid/content/res/Configuration;)Landroid/content/res/Configuration;

    move-result-object p0

    sget-object p1, La/b;->d:Landroid/content/res/Configuration;"""

LAB_APPLY_NEW = """\
    :cond_2
    invoke-static {p0}, La/b;->c(Landroid/content/res/Configuration;)Landroid/content/res/Configuration;

    move-result-object p0

    # nexus_lab_uimode: force the persisted appearance onto every fresh
    # configuration La/b.g stores, so a callback carrying the system theme
    # cannot wipe the picker's choice.
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->applyUiModeToConfig(Landroid/content/res/Configuration;)V

    sget-object p1, La/b;->d:Landroid/content/res/Configuration;"""

LAB_RES_ANCHOR = """\
.method public getResources()Landroid/content/res/Resources;
    .locals 5

    .line 1
    sget-object v0, La/b;->d:Landroid/content/res/Configuration;

    iget-object v1, p0, La/b;->a:Landroid/content/res/Configuration;"""

LAB_RES_NEW = """\
.method public getResources()Landroid/content/res/Resources;
    .locals 5

    .line 1
    sget-object v0, La/b;->d:Landroid/content/res/Configuration;

    # nexus_lab_ensure: d is null until a g() caller or Nexus writes it; make
    # sure the wrapper resolves a forced configuration before reading it.
    if-nez v0, :cond_nexus_lab_ready

    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->ensureLaBConfig()V

    sget-object v0, La/b;->d:Landroid/content/res/Configuration;

    :cond_nexus_lab_ready
    iget-object v1, p0, La/b;->a:Landroid/content/res/Configuration;"""


def transform_la_b_live_theme(smali: str) -> str:
    """Force the persisted appearance into La/b's cached configuration."""
    if "applyUiModeToConfig" not in smali:
        smali = replace_once(smali, LAB_APPLY_ANCHOR, LAB_APPLY_NEW,
                             "La/b.g ui-mode apply")
    if "ensureLaBConfig" not in smali:
        smali = replace_once(smali, LAB_RES_ANCHOR, LAB_RES_NEW,
                             "La/b.getResources config init")
    return smali


# ------------------------------------------------------------- stock toasts ---

TOOLS_B_TOAST_ANCHOR = """\
    iget v2, p0, Landroid/ext/Tools$b;->b:I

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-static {v0}, Landroid/ext/p2;->j(Landroid/widget/Toast;)V"""

TOOLS_B_TOAST_NEW = """\
    iget v2, p0, Landroid/ext/Tools$b;->b:I

    # nexus_toast: draw GG's notification through NexusToast so it follows
    # the chosen appearance instead of the platform's stock toast surface.
    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusToast;->showText(Landroid/content/Context;Ljava/lang/String;I)V"""

N0_G_TOAST_ANCHOR = """\
    :try_start_0
    invoke-static {}, Landroid/os/Looper;->prepare()V

    invoke-static {}, Landroid/ext/p2;->h()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Landroid/ext/n0$g;->a:Ljava/lang/String;

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-static {v0}, Landroid/ext/p2;->j(Landroid/widget/Toast;)V

    invoke-static {}, Landroid/os/Looper;->loop()V"""

N0_G_TOAST_NEW = """\
    :try_start_0
    invoke-static {}, Landroid/ext/p2;->h()Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Landroid/ext/n0$g;->a:Ljava/lang/String;

    const/4 v2, 0x1

    # nexus_toast: the exception notice posts to NexusToast's main-looper
    # window instead of a stock toast that ignores the chosen theme.
    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusToast;->showText(Landroid/content/Context;Ljava/lang/String;I)V"""


def transform_tools_b_toast(smali: str) -> str:
    """Route Tools$b's stock Toast.makeText through NexusToast."""
    if "nexus_toast" in smali:
        return smali
    return replace_once(smali, TOOLS_B_TOAST_ANCHOR, TOOLS_B_TOAST_NEW,
                        "Tools$b stock toast")


def transform_n0_g_toast(smali: str) -> str:
    """Route n0$g's exception stock toast through NexusToast."""
    if "nexus_toast" in smali:
        return smali
    return replace_once(smali, N0_G_TOAST_ANCHOR, N0_G_TOAST_NEW,
                        "n0$g stock toast")


def transform_n1(smali: str, ids) -> str:
    """Add the x86_64 Value Format entry and the row watch button hook."""
    if "nexus_x64_format" not in smali:
        smali = replace_once(smali, N1_L_SIZE_ANCHOR, N1_L_SIZE_NEW,
                             "n1 format list size")
        smali = replace_once(smali, N1_L_TAIL_ANCHOR, N1_L_TAIL_NEW,
                             "n1 x86_64 format entry")
        smali = replace_once(smali, N1_V_SIZE_ANCHOR, N1_V_SIZE_NEW,
                             "n1 prefix list size")
        smali = replace_once(smali, N1_V_TAIL_ANCHOR, N1_V_TAIL_NEW,
                             "n1 x86_64 prefix")
        smali = replace_once(smali, N1_G_SIZE_ANCHOR, N1_G_SIZE_NEW,
                             "n1 colour list size")
        smali = replace_once(smali, N1_G_TAIL_ANCHOR, N1_G_TAIL_NEW,
                             "n1 x86_64 colour")
        smali = replace_once(smali, N1_RENDER_ANCHOR, N1_RENDER_NEW,
                             "n1 x86_64 renderer branch")
    if "nexus_tab_shift" not in smali:
        smali = replace_once(smali, N1_TAB_ANCHOR, N1_TAB_NEW,
                             "n1 saved-tab index")
    if "nexus_x64_optin" not in smali:
        smali = replace_once(smali, N1_DEFAULT_ANCHOR, N1_DEFAULT_NEW,
                             "n1 default format mask")
    if "nexus_x86_saved_slot" not in smali:
        smali = replace_once(smali, N1_C_X86_ANCHOR, N1_C_X86_NEW,
                             "n1.c x86_64 slot")
    if "nexus_x86_combine" not in smali:
        smali = replace_once(smali, N1_C_COMBINE_ANCHOR, N1_C_COMBINE_NEW,
                             "n1.c x86_64 combine")
    if "nexus_x86_saved_list" not in smali:
        smali = replace_once(smali, N1_SAVED_LIST_ANCHOR, N1_SAVED_LIST_NEW,
                             "n1 saved-dialog x86_64 entry")
    if "nexus_span_ink" not in smali:
        smali = replace_once(smali, N1_G_INK_ANCHOR, N1_G_INK_NEW,
                             "n1.g() hex/string entry colours")
    if "nexus_x64_optin_r" not in smali:
        smali = replace_once(smali, N1_R_DEFAULT_ANCHOR, N1_R_DEFAULT_NEW,
                             "n1.R() store default")
    return smali


N1_SAVED_LIST_ANCHOR = """    :cond_3
    new-instance v2, Landroid/ext/n1$b;"""

N1_SAVED_LIST_NEW = """    :cond_3
    # nexus_x86_saved_list: on the Saved tab the truncated dialog
    # gains the x86_64 entry as position 7 (its format bit is 14,
    # remapped in n1$b), so saved rows render it like ARM (x64).
    # v6/v7 still hold the v()/g() lists from the loop above; v4 is
    # the SavedListAdapter.c mask on this branch.
    # The full dialog instead reorders x86_64 to just below
    # ARM (x64): display order [0..6, 14, 7..13] (display only —
    # bits are unchanged; n1$b maps positions back to bits).
    if-eqz v0, :nexus_mem_reorder

    goto :nexus_saved_entry

    :nexus_mem_reorder
    const/16 v6, 0xf

    new-array v6, v6, [Ljava/lang/CharSequence;

    const/16 v7, 0xf

    new-array v7, v7, [Z

    const/4 v8, 0x0

    :nexus_reorder_loop
    const/16 v9, 0xf

    if-ge v8, v9, :nexus_reorder_done

    move v9, v8

    const/4 v10, 0x7

    if-ne v8, v10, :nexus_reorder_src

    const/16 v9, 0xe

    goto :nexus_reorder_copy

    :nexus_reorder_src
    if-lt v9, v10, :nexus_reorder_copy

    add-int/lit8 v9, v9, -0x1

    :nexus_reorder_copy
    aget-object v10, v1, v9

    aput-object v10, v6, v8

    const/4 v10, 0x7

    if-ne v8, v10, :nexus_reorder_chk

    const/16 v10, 0x4000

    and-int/2addr v10, v4

    if-eqz v10, :nexus_reorder_zero

    const/4 v10, 0x1

    goto :nexus_reorder_set

    :nexus_reorder_zero
    const/4 v10, 0x0

    :nexus_reorder_set
    aput-boolean v10, v7, v8

    goto :nexus_reorder_next

    :nexus_reorder_chk
    aget-boolean v10, v5, v9

    aput-boolean v10, v7, v8

    :nexus_reorder_next
    add-int/lit8 v8, v8, 0x1

    goto :nexus_reorder_loop

    :nexus_reorder_done
    move-object v1, v6

    move-object v5, v7

    goto :nexus_saved_x86_done

    :nexus_saved_entry
    if-eqz v0, :nexus_saved_x86_done

    const/16 v2, 0x8

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/CharSequence;

    invoke-static {}, Landroid/ext/n1;->l()[Ljava/lang/CharSequence;

    move-result-object v2

    const/16 v8, 0xe

    aget-object v2, v2, v8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    aget-object v10, v6, v8

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v10, ": "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    aget v10, v7, v8

    invoke-static {v2, v10}, Landroid/ext/Tools;->t(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;

    move-result-object v2

    const/4 v9, 0x7

    aput-object v2, v1, v9

    const/16 v2, 0x8

    invoke-static {v5, v2}, Ljava/util/Arrays;->copyOf([ZI)[Z

    move-result-object v5

    const/16 v2, 0x4000

    and-int/2addr v2, v4

    if-eqz v2, :nexus_saved_x86_unchecked

    const/4 v2, 0x1

    goto :nexus_saved_x86_set

    :nexus_saved_x86_unchecked
    const/4 v2, 0x0

    :nexus_saved_x86_set
    aput-boolean v2, v5, v9

    :nexus_saved_x86_done
    new-instance v2, Landroid/ext/n1$b;"""

N1_R_DEFAULT_ANCHOR = """    const/16 v7, -0x3e7f

    const-string v8, "memory-editor-format\""""

N1_R_DEFAULT_NEW = """    # nexus_x64_optin_r: the store-default must match the new
    # <init> default, or g2 removes the key whenever the mask
    # equals the old stock default (bit 14 set among preload bits).
    const/16 v7, -0x7e7f

    const-string v8, "memory-editor-format\""""

N1_G_INK_ANCHOR = """    const/4 v4, -0x1

    aput v4, v2, v3

    const/4 v3, 0x1

    aput v4, v2, v3"""

N1_G_INK_NEW = """    # nexus_span_ink: entries 0-3 were hardcoded white (-1),
    # invisible on the light dialog surface; process_name
    # (0x7f020012) flips with the palette instead.
    const v4, 0x7f020012

    invoke-static {v4}, Landroid/ext/Tools;->d0(I)I

    move-result v4

    aput v4, v2, v3

    const/4 v3, 0x1

    aput v4, v2, v3"""

N1B_REL = "smali/android/ext/n1$b.smali"

N1B_PRELOAD_ANCHOR = "    const/16 p1, -0x3e7f\n"
N1B_PRELOAD_NEW = ("    # nexus_x64_optin: preload mask without bit 14 (see n1)\n"
                   "    const/16 p1, -0x7e7f\n")


N1B_REMAP_ANCHOR = """    :cond_2
    iget-boolean p2, p0, Landroid/ext/n1$b;->a:Z"""

N1B_REMAP_NEW = """    :cond_2
    # nexus_x86_saved_list: the saved dialog's position 7 is the
    # x86_64 entry (bit 14), not format bit 7 — move it before the
    # mask is stored. Locals are v0-v2; p1 is register 4.
    iget-boolean v0, p0, Landroid/ext/n1$b;->a:Z

    if-eqz v0, :nexus_x86_saved_done

    iget-object v0, p0, Landroid/ext/n1$b;->b:[Z

    array-length v0, v0

    const/16 v1, 0x8

    if-ne v0, v1, :nexus_x86_saved_done

    iget-object v0, p0, Landroid/ext/n1$b;->b:[Z

    const/4 v1, 0x7

    aget-boolean v0, v0, v1

    const/16 v1, 0x4000

    # ~0x80 (clear bit 7 only; ~7 would clear bits 0-2 instead)
    const/16 v2, -0x81

    and-int/2addr p1, v2

    if-eqz v0, :nexus_x86_saved_clear

    or-int/2addr p1, v1

    goto :nexus_x86_saved_done

    :nexus_x86_saved_clear
    not-int v1, v1

    and-int/2addr p1, v1

    :nexus_x86_saved_done
    # nexus_x86_mem_reorder: the full dialog lists x86_64 at
    # position 7 (below ARM (x64)); map positions back to bits
    # (7->14, 8..14->7..13) and keep the preload high bits.
    # p2 (which) is dead here — reloaded from the field below.
    iget-boolean v0, p0, Landroid/ext/n1$b;->a:Z

    if-nez v0, :nexus_mem_remap_done

    iget-object v0, p0, Landroid/ext/n1$b;->b:[Z

    array-length v0, v0

    const/16 v1, 0xf

    if-ne v0, v1, :nexus_mem_remap_done

    const/16 p2, -0x8000

    and-int/2addr p1, p2

    const/4 v0, 0x0

    :nexus_mem_loop
    const/16 v1, 0xf

    if-ge v0, v1, :nexus_mem_remap_done

    iget-object v1, p0, Landroid/ext/n1$b;->b:[Z

    aget-boolean v1, v1, v0

    if-eqz v1, :nexus_mem_next

    move v1, v0

    const/4 v2, 0x7

    if-ne v0, v2, :nexus_mem_src

    const/16 v1, 0xe

    goto :nexus_mem_add

    :nexus_mem_src
    if-lt v1, v2, :nexus_mem_add

    add-int/lit8 v1, v1, -0x1

    :nexus_mem_add
    const/4 v2, 0x1

    shl-int v2, v2, v1

    or-int/2addr p1, v2

    :nexus_mem_next
    add-int/lit8 v0, v0, 0x1

    goto :nexus_mem_loop

    :nexus_mem_remap_done
    iget-boolean p2, p0, Landroid/ext/n1$b;->a:Z"""


def transform_n1_b(smali: str) -> str:
    """n1$b (format-dialog OK): the preload mask must not resurrect
    bit 14 when the truncated saved dialog leaves bits >= 7
    untouched by its per-position loop, and the saved dialog's
    position-7 entry maps to bit 14, not bit 7."""
    if "nexus_x64_optin" not in smali:
        smali = replace_once(smali, N1B_PRELOAD_ANCHOR, N1B_PRELOAD_NEW,
                             "n1$b preload mask")
    if "nexus_x86_saved_list" not in smali:
        smali = replace_once(smali, N1B_REMAP_ANCHOR, N1B_REMAP_NEW,
                             "n1$b saved x86_64 bit remap")
    return smali


# ------------------------------------------------------- tab index shift ---

HEX_CONVERTER_REL = "smali/android/ext/HexConverter.smali"
ITEM_CONTEXT_REL = "smali/android/ext/ItemContextMenu.smali"
EDITOR_LISTENER_B_REL = "smali/android/ext/EditorListener$b.smali"

HEX_TAB_ANCHOR = """    invoke-virtual {v0}, Landroid/ext/MainService;->H()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_14

    sget v0, Landroid/ext/AddressArrayAdapter;->d:I

    goto :goto_f

    :cond_14
    const/4 v1, 0x3

    if-ne v0, v1, :cond_15

    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    iget-object v0, v0, Landroid/ext/MainService;->N:Landroid/ext/n1;

    iget v0, v0, Landroid/ext/n1;->j:I

    goto :goto_f

    :cond_15
    const/4 v1, 0x2

    if-ne v0, v1, :cond_16

    sget v0, Landroid/ext/SavedListAdapter;->c:I"""

HEX_TAB_NEW = """    invoke-virtual {v0}, Landroid/ext/MainService;->H()I

    move-result v0

    # nexus_tab_shift: Search/Saved/Memory are tabs 2/3/4 after Agent.
    const/4 v1, 0x2

    if-ne v0, v1, :cond_14

    sget v0, Landroid/ext/AddressArrayAdapter;->d:I

    goto :goto_f

    :cond_14
    const/4 v1, 0x4

    if-ne v0, v1, :cond_15

    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    iget-object v0, v0, Landroid/ext/MainService;->N:Landroid/ext/n1;

    iget v0, v0, Landroid/ext/n1;->j:I

    goto :goto_f

    :cond_15
    const/4 v1, 0x3

    if-ne v0, v1, :cond_16

    sget v0, Landroid/ext/SavedListAdapter;->c:I"""


def transform_hex_converter_tabs(smali: str) -> str:
    """HexConverter picked the format mask by stock tab index
    (1=Search, 2=Saved, 3=Memory); shift all three by the Agent tab."""
    if "nexus_tab_shift" in smali:
        return smali
    return replace_once(smali, HEX_TAB_ANCHOR, HEX_TAB_NEW,
                        "HexConverter tab mask")


ITEM_TAB_ANCHOR = """    invoke-virtual {v4}, Landroid/ext/MainService;->H()I

    move-result v4

    const/4 v8, 0x1

    if-ne v4, v8, :cond_b

    sget v4, Landroid/ext/AddressArrayAdapter;->d:I

    goto :goto_6

    :cond_b
    const/4 v8, 0x3

    if-ne v4, v8, :cond_c

    sget-object v4, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    iget-object v4, v4, Landroid/ext/MainService;->N:Landroid/ext/n1;

    iget v4, v4, Landroid/ext/n1;->j:I

    goto :goto_6

    :cond_c
    const/4 v8, 0x2

    if-ne v4, v8, :cond_d

    sget v4, Landroid/ext/SavedListAdapter;->c:I"""

ITEM_TAB_NEW = """    invoke-virtual {v4}, Landroid/ext/MainService;->H()I

    move-result v4

    # nexus_tab_shift: Search/Saved/Memory are tabs 2/3/4 after Agent.
    const/4 v8, 0x2

    if-ne v4, v8, :cond_b

    sget v4, Landroid/ext/AddressArrayAdapter;->d:I

    goto :goto_6

    :cond_b
    const/4 v8, 0x4

    if-ne v4, v8, :cond_c

    sget-object v4, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    iget-object v4, v4, Landroid/ext/MainService;->N:Landroid/ext/n1;

    iget v4, v4, Landroid/ext/n1;->j:I

    goto :goto_6

    :cond_c
    const/4 v8, 0x3

    if-ne v4, v8, :cond_d

    sget v4, Landroid/ext/SavedListAdapter;->c:I"""


def transform_item_context_tabs(smali: str) -> str:
    """ItemContextMenu picked the format mask by stock tab index;
    shift Search/Saved/Memory by the Agent tab."""
    if "nexus_tab_shift" in smali:
        return smali
    return replace_once(smali, ITEM_TAB_ANCHOR, ITEM_TAB_NEW,
                        "ItemContextMenu tab mask")


ITEM_X64_BOUND1_ANCHOR = """    if-eqz v4, :cond_1b

    const/4 v2, 0x3

    const/4 v3, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0"""

ITEM_X64_BOUND1_NEW = """    if-eqz v4, :cond_1b

    # nexus_x64_copy: four asm formats (index 3 is X86_64)
    const/4 v2, 0x4

    const/4 v3, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0"""

ITEM_X64_BOUND2_ANCHOR = """    move-wide/from16 v6, v35

    const/4 v2, 0x3

    goto/16 :goto_7"""

ITEM_X64_BOUND2_NEW = """    move-wide/from16 v6, v35

    const/4 v2, 0x4

    goto/16 :goto_7"""

ITEM_X64_GATE_ANCHOR = """    :cond_11
    sget-object v2, Landroid/ext/ItemContextMenu;->f:Ljava/lang/ThreadLocal;"""

ITEM_X64_GATE_NEW = """    :cond_11
    # nexus_x64_copy: index 3 needs bit 14 in the format mask (v4)
    const/4 v2, 0x3

    if-ne v3, v2, :nexus_x64_copy_ok

    const/16 v2, 0x4000

    and-int v2, v4, v2

    if-eqz v2, :cond_10

    :nexus_x64_copy_ok
    sget-object v2, Landroid/ext/ItemContextMenu;->f:Ljava/lang/ThreadLocal;"""

ITEM_X64_COPYBOUND_ANCHOR = """    :cond_25
    const/4 v0, 0x3

    const/4 v1, 0x0"""

ITEM_X64_COPYBOUND_NEW = """    :cond_25
    const/4 v0, 0x4

    const/4 v1, 0x0"""

ITEM_X64_COPYSEL_ANCHOR = """    :cond_28
    if-nez v4, :cond_2a"""

ITEM_X64_COPYSEL_NEW = """    :cond_28
    # nexus_x64_copy: index 3 decodes X86_64 here (address saved
    # in v35/v36, value in v10/v11) so no register crosses loops.
    const/4 v3, 0x3

    if-ne v1, v3, :nexus_x64_copy_sel_done

    move-wide/from16 v6, v35

    invoke-static {v6, v7, v10, v11}, Lorg/vekendian/nexus/disasm/X86Disasm;->disasmLong(JJ)Ljava/lang/String;

    move-result-object v4

    const-string v2, "X86_64"

    :nexus_x64_copy_sel_done
    if-nez v4, :cond_2a"""


def transform_item_context_x86(smali: str) -> str:
    """Add X86_64 as a fourth asm format in ItemContextMenu: decode
    loop bound 4 with a bit-14 gate, and a "Copy X86_64 opcode:
    <text>" entry built by the existing copy loop (bound 4, index
    3 decodes X86_64 in place — no register crosses loops, which
    the verifier rejects for the spare slots)."""
    if "nexus_x64_copy" in smali:
        return smali
    smali = replace_once(smali, ITEM_X64_BOUND1_ANCHOR, ITEM_X64_BOUND1_NEW,
                         "ItemContextMenu asm loop bound")
    smali = replace_once(smali, ITEM_X64_BOUND2_ANCHOR, ITEM_X64_BOUND2_NEW,
                         "ItemContextMenu asm loop bound reload")
    smali = replace_once(smali, ITEM_X64_GATE_ANCHOR, ITEM_X64_GATE_NEW,
                         "ItemContextMenu x86_64 gate")
    smali = replace_once(smali, ITEM_X64_COPYBOUND_ANCHOR,
                         ITEM_X64_COPYBOUND_NEW,
                         "ItemContextMenu copy loop bound")
    smali = replace_once(smali, ITEM_X64_COPYSEL_ANCHOR, ITEM_X64_COPYSEL_NEW,
                         "ItemContextMenu x86_64 copy selection")
    return smali


EDITOR_TAB1_ANCHOR = """    invoke-virtual {v4}, Landroid/ext/MainService;->H()I

    move-result v4

    if-ne v4, v3, :cond_0"""

EDITOR_TAB1_NEW = """    invoke-virtual {v4}, Landroid/ext/MainService;->H()I

    move-result v4

    # nexus_tab_shift: Search is tab 2 after the Agent insert (was 1).
    # v7 is dead here (reloaded as a wide const on the next lines).
    const/4 v7, 0x2

    if-ne v4, v7, :cond_0"""

EDITOR_TAB2_ANCHOR = """    :cond_0
    if-ne v4, v2, :cond_1

    sget-object v4, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    iget-object v4, v4, Landroid/ext/MainService;->t0:Landroid/ext/SavedListAdapter;"""

EDITOR_TAB2_NEW = """    :cond_0
    # nexus_tab_shift: Saved is tab 3 after the Agent insert (was 2).
    const/4 v7, 0x3

    if-ne v4, v7, :cond_1

    sget-object v4, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    iget-object v4, v4, Landroid/ext/MainService;->t0:Landroid/ext/SavedListAdapter;"""


def transform_editor_listener_tabs(smali: str) -> str:
    """EditorListener$b branches on the stock Search/Saved tab
    indices; shift both by the Agent tab. Its compare registers
    (v3=1, v2=2) double as the stored mode values, so the tab
    constants go into the dead v7 instead."""
    if "nexus_tab_shift" in smali:
        return smali
    smali = replace_once(smali, EDITOR_TAB1_ANCHOR, EDITOR_TAB1_NEW,
                         "EditorListener search tab")
    smali = replace_once(smali, EDITOR_TAB2_ANCHOR, EDITOR_TAB2_NEW,
                         "EditorListener saved tab")
    return smali


# ------------------------------------------------------- search dialog x86 ---

Q0B_REL = "smali/android/ext/q0$b.smali"

Q0B_BITS_SIZE_ANCHOR = """    const/4 p1, 0x7

    new-array p1, p1, [I

    fill-array-data p1, :array_0"""

Q0B_BITS_SIZE_NEW = """    # nexus_x86_check_label: 8 format bits (x86_64 appended as bit 14);
    # const/16 because const/4 cannot hold 8.
    const/16 p1, 0x8

    new-array p1, p1, [I

    fill-array-data p1, :array_0"""

Q0B_BITS_ARRAY_ANCHOR = """    :array_0
    .array-data 4
        0x1
        0x2
        0x4
        0x8
        0x10
        0x20
        0x40
    .end array-data"""

Q0B_BITS_ARRAY_NEW = """    :array_0
    .array-data 4
        0x1
        0x2
        0x4
        0x8
        0x10
        0x20
        0x40
        0x4000
    .end array-data"""

Q0B_IDS_SIZE_ANCHOR = """    const/4 v0, 0x7

    new-array v0, v0, [I

    fill-array-data v0, :array_0"""

Q0B_IDS_SIZE_NEW = """    const/16 v0, 0x8

    new-array v0, v0, [I

    fill-array-data v0, :array_0"""

Q0B_IDS_ARRAY_ANCHOR = """    :array_0
    .array-data 4
        0x7f05014e
        0x7f050151
        0x7f050153
        0x7f05014f
        0x7f050147
        0x7f050154
        0x7f050148
    .end array-data"""

Q0B_LOOP_ANCHOR = """    check-cast v6, Landroid/widget/CheckBox;

    aget v9, v3, v5

    invoke-virtual {v6, v9}, Landroid/widget/TextView;->setTextColor(I)V

    aget-object v9, v2, v5

    invoke-virtual {v6, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V"""

Q0B_LOOP_NEW = """    check-cast v6, Landroid/widget/CheckBox;

    # nexus_x86_check_label: position 7 is the appended x86_64 format
    # (bit 14); its label/colour live at index 14 of l()/g(), not 7.
    const/4 v9, 0x7

    if-ne v5, v9, :nexus_x86_labeled

    const/16 v9, 0xe

    aget v9, v3, v9

    invoke-virtual {v6, v9}, Landroid/widget/TextView;->setTextColor(I)V

    const/16 v9, 0xe

    aget-object v9, v2, v9

    invoke-virtual {v6, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :nexus_x86_done

    :nexus_x86_labeled
    aget v9, v3, v5

    invoke-virtual {v6, v9}, Landroid/widget/TextView;->setTextColor(I)V

    aget-object v9, v2, v5

    invoke-virtual {v6, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :nexus_x86_done"""


def transform_q0b_x86(smali: str, ids) -> str:
    """Search dialog (q0$b): grow the format-bit and view-id arrays
    from 7 to 8, appending bit 14 (x86_64) and its checkbox. The
    setup loop's label/colour lookups remap position 7 to the
    l()/g() index 14 where the format entry actually lives."""
    if "nexus_x86_check_label" in smali:
        return smali
    smali = replace_once(smali, Q0B_BITS_SIZE_ANCHOR, Q0B_BITS_SIZE_NEW,
                         "q0$b format bit count")
    smali = replace_once(smali, Q0B_BITS_ARRAY_ANCHOR, Q0B_BITS_ARRAY_NEW,
                         "q0$b format bits")
    smali = replace_once(smali, Q0B_IDS_SIZE_ANCHOR, Q0B_IDS_SIZE_NEW,
                         "q0$b format view count")
    ids_new = Q0B_IDS_ARRAY_ANCHOR.replace(
        "    .end array-data",
        f"        {ids.hex('nexus_x86_check')}\n    .end array-data")
    smali = replace_once(smali, Q0B_IDS_ARRAY_ANCHOR, ids_new,
                         "q0$b format view ids")
    smali = replace_once(smali, Q0B_LOOP_ANCHOR, Q0B_LOOP_NEW,
                         "q0$b format label lookup")
    return smali


# ------------------------------------------------------------ empty views ---

def set_empty_view_pattern(id_hex: str) -> re.Pattern:
    """The four-instruction block that couples GG's lists to their empty state.

    GG wires an AdapterView to an empty-state view with
    AdapterView.setEmptyView; the framework then visibility-toggles that view
    all by itself, so an XML `android:visibility="gone"` cannot keep it hidden
    — the wiring itself must go. The regex is structural on purpose: baksmali
    emits blank lines between instructions and the registers differ per site,
    so the const register is a capture that every later reference must match
    by backreference. A release that changed the shape fails loudly (count
    != 1) instead of silently patching nothing.
    """
    return re.compile(
        rf"    const (v\d+), {id_hex}\n\n"
        rf"    invoke-virtual \{{\w+, \1\}}, "
        rf"Landroid/view/View;->findViewById\(I\)Landroid/view/View;\n\n"
        rf"    move-result-object \1\n\n"
        rf"    (invoke-virtual \{{\w+, \1\}}, "
        rf"Landroid/widget/AdapterView;->setEmptyView\(Landroid/view/View;\)V)"
    )


def transform_empty_views(smali: str, ids) -> str:
    """Blind the two AdapterView.setEmptyView wirings in MainService.

    The search tab shows its empty state (nothing_found_view) whenever the
    results list is empty, and the saved-list tab shows empty_list_view the
    same way — both never again. The views and their text are kept in
    service_dialog.xml: MainService's startup block reads and rewrites their
    text (a missing element would crash), the layout marks them gone instead.
    Each invoke is 3 code units, so the replacement is 3 nops — that also
    keeps the try range the search call sits inside non-empty.
    """
    for name in ("nothing_found_view", "empty_list_view"):
        pat = set_empty_view_pattern(ids.gg(name))
        n = len(pat.findall(smali))
        if n != 1:
            raise PatchError(f"MainService: {name} setEmptyView wiring found "
                             f"{n}x (expected 1x)")
        smali = pat.sub(
            lambda m: m.group(0).replace(
                m.group(2), "    nop\n    nop\n    nop"), smali)
    return smali


# ----------------------------------------------------------------- url ---

def nexus_encode_url(url: str) -> str:
    """Encode a URL the way GameGuardian's obfuscator does.

    Every URL literal in the smali is stored with a uniform Caesar shift of +3.
    They are decoded at runtime by Tools.removeNewLinesChars(), which subtracts 3
    from each character (and additionally drops 0x0A newline chars — hence the
    misleading name). Never hand-write an encoded literal; always compute it.
    """
    return "".join(chr(ord(c) + 3) for c in url)


ROW_TINT_FILES = (
    "smali/android/ext/b3.smali",
    "smali/android/ext/y0$b.smali",
)


# ----------------------------------------------------------------- url ---

DOWNLOAD_URL_OLD_PLAIN = "http://gameguardian.net/download"
DOWNLOAD_URL_NEW_PLAIN = "https://github.com/vekendian/nexus"
DOWNLOAD_URL_OLD = nexus_encode_url(DOWNLOAD_URL_OLD_PLAIN)
DOWNLOAD_URL_NEW = nexus_encode_url(DOWNLOAD_URL_NEW_PLAIN)

# Deliberately NOT rewritten: MainService$m.smali uses the same literal, but as
# `charAt(11) - 0x6a` to derive an array index into the service list, not as a
# URL. Old char 11 is 'j' (106) -> index 0; the new literal's char 11 is 'k'
# (107) -> index 1, which would silently retarget the button. Left untouched.

KBD_LAYOUT_ANCHOR = 'android:background="@drawable/keyboard_background_lxx_dark"'
# The keyboard panel gets no background of its own: the dialog surface behind
# it (installed in code by f.smali t()) becomes its background, so the pad
# reads as tiles floating on the dialog instead of a box inside a box.
KBD_LAYOUT_NEW = 'android:background="@null"'

# The key grid is wrap_content inside a fill_parent keyboard, and the scroll
# container that holds it sets no gravity, so the pad sat in the top-left
# corner of the screen with dead space to the right. One gravity line centers
# it (most visible on wide tablets).
KBD_GRAVITY_ANCHOR = ('<android.fix.HorizontalScrollView android:layout_width='
                      '"wrap_content" android:layout_height="wrap_content">')
KBD_GRAVITY_NEW = ('<android.fix.HorizontalScrollView android:layout_gravity='
                   '"center_horizontal" android:layout_width="wrap_content" '
                   'android:layout_height="wrap_content">')

# NOTE: no <?xml?> declaration here — transform_kbd_selector keeps the original
# one that precedes <selector>, and a second declaration would be invalid XML.
# The ONLY styled state is state_pressed. There is no default item on purpose:
# a selector that matches nothing draws nothing, so a resting key is invisible
# and the dialog surface behind the keyboard becomes the key's background —
# the pad reads as floating glyphs that light up under the finger. Putting a
# colour (even the dialog's own) back on the default state would rebuild the
# packed-tile wall the resting keys used to make. activated/focused must stay
# out as well: InternalKeyboard is focusable="true", so either would leave a
# key stuck in the pressed colour.
KBD_SELECTOR_NEW = '''<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item
        android:state_pressed="true"
        android:drawable="@drawable/nexus_kbd_key_pressed" />
</selector>'''


# ------------------------------------------------------- settings highlight ---

# ConfigListAdapter.x() walks every settings row and, for rows whose Config$p
# reports a truthy value, paints the row with a hardcoded 0x80949442 — a
# half-alpha olive that reads as yellow over Nexus's dark background. In stock
# GG that yellow is the only cue that a game setting is toggled on, so it is
# replaced with an equally visible Nexus tone rather than dropped: the row keeps
# its "this is set" highlight, tinted to the theme.
CONFIG_ADAPTER = "smali/android/ext/ConfigListAdapter.smali"

# 0x80949442 (stock, half-alpha olive) -> 0x33FF7A00 (Nexus orange at 20%
# alpha). Opacity is kept low so the medium-weight row text stays legible on
# top of the tint, and so the tint reads as a highlight rather than a fill.
#
# smali's `const` takes a signed 32-bit int, so the literal's sign depends on
# the value: the stock colour has the high bit set and is written negative
# (-0x7f6b6bbe), whereas 0x33FF7A00 fits in a positive int and must be written
# as 0x33ff7a00. Writing the negated form makes baksmali reject the file with
# "cannot fit into an int".
SETTINGS_HIGHLIGHT_ANCHOR = '''\
    :cond_2
    if-eqz v4, :cond_3

    const v4, -0x7f6b6bbe

    invoke-virtual {v5, v4}, Landroid/view/View;->setBackgroundColor(I)V'''

SETTINGS_HIGHLIGHT_NEW = SETTINGS_HIGHLIGHT_ANCHOR.replace(
    "-0x7f6b6bbe", "0x33ff7a00")   # 0x33FF7A00 = 20% Nexus orange


def transform_settings_highlight(smali: str) -> str:
    """Retint the settings-row highlight from GG yellow to Nexus orange."""
    return replace_once(smali, SETTINGS_HIGHLIGHT_ANCHOR,
                        SETTINGS_HIGHLIGHT_NEW, "settings highlight")


# ===== o0$b.smali: the execute dialog's action row =====

# "Help" opened GG's online help through an r$n URL listener. That job is now
# the "?" icon in the same row, so the button becomes the Normal/SAF mode
# switch. The anchor is the encoded help URL, not the button id: it is the one
# literal in this file that can only belong to that listener. The trailing
# setOnClickListener is part of the anchor because install() wires the listener
# itself, so leaving the stock call behind would overwrite it.
#
# install() also gets the File row's field, the "Select folder" button SAF
# Mode shows in place of that field, and the two text lines under the row.
# They are looked up here rather than inside the host code so the ids stay in
# one place and a release that renumbers one fails the anchor instead of
# silently binding the wrong view. The six views go in contiguous registers
# because invoke-static (35c) only encodes five arguments; the label slot is
# null because that label no longer exists.
EXECUTE_HELP_LISTENER_OLD = '''\
    new-instance v3, Landroid/ext/r$n;

    const-string v8, "kwws=22jdphjxdugldq1qhw2khos2"

    invoke-direct {v3, v8}, Landroid/ext/r$n;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V'''

EXECUTE_HELP_LISTENER_NEW = '''\
# v2 is the mode switch; v4 is the file field, still in v6 from above.
    move-object v4, v6

    # The "File:" label is gone from execute.xml: the mode switch took its
    # slot, so there is no view to pass. A null second argument is what the
    # host code expects for it.
    const/4 v3, 0x0

    const v5, 0x7f050188

    invoke-virtual {p1, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v5

    const v6, 0x7f050189

    invoke-virtual {p1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v6

    const v7, 0x7f05018a

    invoke-virtual {p1, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v7

    invoke-static/range {v2 .. v7}, Lorg/vekendian/nexus/saf/SafMode;->install(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    # v6 is the file field's EditText in the stock code below, ending in
    # f;->n(AlertDialog, EditText). The install call used v6 for the folder
    # text line, so read the field back instead of leaving a View where the
    # verifier requires EditText.
    iget-object v6, p0, Landroid/ext/o0$b;->b:Landroid/widget/EditText;

    # v4, v5 and v7 held constants the rest of this method still reads
    # (setPathType(0), a null debug path and setDataType(4)); the install call
    # borrowed their registers for views, so put the constants back.
    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x4'''

# The Run button's handler. In SAF Mode Run executes the script picked with
# the "..." button, so the guard only validates that the field holds a real
# file; when it does, execution falls through to the normal handler untouched.
# This is the first instruction so the mode is decided before any checkbox or
# text is touched.
EXECUTE_RUN_ANCHOR = '''\
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 4'''

EXECUTE_RUN_NEW = '''\
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 4

    # nexus_saf_mode: SAF Mode runs the script picked with "...".
    invoke-static {}, Lorg/vekendian/nexus/saf/SafMode;->beforeRun()Z

    move-result v0

    if-nez v0, :nexus_saf_normal

    return-void

    :nexus_saf_normal'''

# "Extract the help" is gone from res/layout/execute.xml (transform_execute_saf),
# so its findViewById would return null and setOnClickListener would throw
# NullPointerException on the first dialog open. Drop the wiring with it. The
# trailing const is part of the anchor because v0 is reused immediately after
# it, and that makes the three lines unique in onClick(View).
EXECUTE_EXTRACT_OLD = '''\
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f05006f'''

# No leading indent: replace_once keeps the indentation before the first
# matched token, so adding it here would double it.
EXECUTE_EXTRACT_NEW = "const v0, 0x7f05006f"

# "Download scripts" is gone from res/layout/execute.xml (transform_execute_saf):
# the Nexus build has no script catalogue and the button only opened a dead URL.
# Its r$n listener goes with the view; findViewById would return null and the
# setOnClickListener after it would throw NullPointerException on dialog open.
EXECUTE_DOWNLOAD_OLD = '''\
    const v2, 0x7f050075

    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    new-instance v3, Landroid/ext/r$n;

    const-string v8, "kwws=22jdphjxdugldq1qhw2iruxp2ilohv2fdwhjru|290oxd0vfulswv2"

    invoke-direct {v3, v8}, Landroid/ext/r$n;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V'''

EXECUTE_DOWNLOAD_NEW = "# nexus: download_scripts is gone from execute.xml; no listener to wire."


def transform_execute_dialog(smali: str) -> str:
    """Re-wire the execute dialog: Help -> mode switch, SAF-aware Run button.

    All of it is structural because the layout half removed a view and
    repurposed another. A release that reshuffles either method fails here
    instead of opening a dialog with a dead or missing button, or a Run button
    that ignores the mode.
    """
    smali = replace_once(smali, EXECUTE_DOWNLOAD_OLD, EXECUTE_DOWNLOAD_NEW,
                         "execute dialog download removal")
    smali = replace_once(smali, EXECUTE_HELP_LISTENER_OLD,
                         EXECUTE_HELP_LISTENER_NEW, "execute dialog mode switch")
    smali = replace_once(smali, EXECUTE_RUN_ANCHOR, EXECUTE_RUN_NEW,
                         "execute dialog SAF run guard")
    return replace_once(smali, EXECUTE_EXTRACT_OLD, EXECUTE_EXTRACT_NEW,
                        "execute dialog extract removal")


# ===== PathSelector$c.smali: GameGuardian's own path browser =====

# SAF Mode lends GG's browser the folder the user granted. The browser starts
# at the text of the field its "..." sits beside (SafMode writes the folder
# there), but its up arrow walks to "/" like any file manager. These two hooks
# make the granted folder the floor and clear the clamp when the dialog ends:
#
#   h()            the only upward step (the up arrow and the startup climb)
#   onClick(...)   where the AlertDialog is built, so a dismiss listener can
#                  release the clamp for GG's other path dialogs
#
# The body is replaced rather than edited in place because the stock body is a
# single return path with a "/" fallback; SafBrowse.up() reproduces both and
# adds the clamp, and returns null only when the root has been deleted, which
# the fallback below still turns into "/" instead of looping.
PATH_SELECTOR_UP_OLD = '''\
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
.end method'''

PATH_SELECTOR_UP_NEW = '''\
.method private h()V
    .locals 2

    # nexus_saf_confinement: SafBrowse.up() is File.getParentFile() plus the
    # stock "/" fallback when no folder is being browsed, and refuses to step
    # outside the granted folder while one is.
    iget-object v0, p0, Landroid/ext/PathSelector$c;->e:Ljava/io/File;

    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafBrowse;->up(Ljava/io/File;)Ljava/io/File;

    move-result-object v0

    if-nez v0, :nexus_saf_parent

    new-instance v0, Ljava/io/File;

    const-string v1, "/"

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    :nexus_saf_parent
    iput-object v0, p0, Landroid/ext/PathSelector$c;->e:Ljava/io/File;

    return-void
.end method'''

# The dialog is built once, in the "..." click path; the anchor is the
# constructor call's result being stored, immediately before GG hands the
# dialog to its own theming. A dismiss listener is enough: every run ends
# there, accepted or cancelled.
PATH_SELECTOR_DIALOG_OLD = '''\
    iput-object p1, p0, Landroid/ext/PathSelector$c;->g:Landroid/app/AlertDialog;

    invoke-static {p1}, Landroid/ext/f;->m(Landroid/app/AlertDialog;)Landroid/app/AlertDialog;'''

PATH_SELECTOR_DIALOG_NEW = '''\
    iput-object p1, p0, Landroid/ext/PathSelector$c;->g:Landroid/app/AlertDialog;

    # nexus_saf_confinement: release the clamp when this browser closes, so
    # GG's save/dump/prompt dialogs keep walking the whole filesystem.
    sget-object v0, Lorg/vekendian/nexus/saf/SafBrowse;->DISMISS:Landroid/content/DialogInterface$OnDismissListener;

    invoke-virtual {p1, v0}, Landroid/app/AlertDialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    invoke-static {p1}, Landroid/ext/f;->m(Landroid/app/AlertDialog;)Landroid/app/AlertDialog;'''


def transform_path_selector(smali: str) -> str:
    """Keep GG's path browser inside the folder SAF Mode granted.

    Both halves are required: the clamp without the release would follow the
    user into Save/Dump, and the release without the clamp confines nothing.
    """
    smali = replace_once(smali, PATH_SELECTOR_UP_OLD, PATH_SELECTOR_UP_NEW,
                         "path selector up clamp")
    return replace_once(smali, PATH_SELECTOR_DIALOG_OLD,
                        PATH_SELECTOR_DIALOG_NEW,
                        "path selector clamp release")


# "NX". GG's own startActivityForResult codes are computed from fields rather
# than literals, so a collision cannot be ruled out by reading the tree. This
# code is checked FIRST and any mismatch falls through untouched to GG's own
# installer dispatch, so a collision would surface as a picker that does not
# open rather than as a stolen install result.
SAF_REQUEST = "0x4e58"

# GG's onActivityResult logs, calls super, then dispatches to the installer
# when r.d is set. Our check goes in at the very top and returns early, so it
# can never consume GG's result.
ONACTIVITYRESULT_ANCHOR = '''\
.method protected onActivityResult(IILandroid/content/Intent;)V
    .locals 2'''

ONACTIVITYRESULT_NEW = f'''\
.method protected onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    # Nexus: park our picker's Uri, then return before GG's own dispatch can
    # consume the result. Every other request code falls through to the stock
    # body untouched (installer dispatch included), so this insertion must stay
    # a prelude -- its own text ends before the stock first instruction and
    # carries no super call and no .end method.
    const v0, {SAF_REQUEST}

    if-ne p1, v0, :nexus_aar_gg

    if-eqz p2, :nexus_aar_gg

    invoke-virtual {{p3}}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :nexus_aar_gg

    invoke-static {{p0, v0}}, Lorg/vekendian/nexus/modules/NexusHost;->parkFromActivity(Landroid/app/Activity;Landroid/net/Uri;)V

    return-void

    :nexus_aar_gg
'''

def transform_activity_result(smali: str) -> str:
    """Hook the SAF result ahead of GG's own onActivityResult dispatch."""
    return replace_once(smali, ONACTIVITYRESULT_ANCHOR, ONACTIVITYRESULT_NEW,
                        "onActivityResult SAF hook")

# ===== f.smali: the dialog factory delegates to the engine theme =====

ENGINE = "Lorg/vekendian/nexus/modules/NexusHost;"

# The dialog builder factory method c(Context) in f.smali must delegate to
# NexusHost.dialogBuilder so that all dialogs get the Nexus theme.
DIALOG_BUILDER_ANCHOR = '''\
.method public static c(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;
    .locals 1

    .line 1
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    return-object v0
.end method'''

DIALOG_BUILDER_NEW = f'''\
.method public static c(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;
    .locals 1

    .line 1
    invoke-static {{p0}}, {ENGINE}->dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    return-object v0
.end method'''

"""Nexus Link's patch-side: the band, the row, and the two `r` delegates.

The server itself is Java (`resources/java/host/org/vekendian/nexus/link`), so
this module is small on purpose. It does three things, all of them edits to
GameGuardian's own files:

* a **Nexus Link** band and its **Server** and **Activity** rows in
  `service_config.xml`, inserted under the Permissions row so the two Nexus
  sections sit together above GG's game settings;
* `nexusLinkOpen`, `nexusLinkActivityOpen` and `nexusLinkResume` on
  `android/ext/r`, the same shape as `nexusPermissionsOpen`, so
  `ConfigListAdapter` and `onResume` never reference the host package directly;
* nothing else. The dialog, the socket, the token and the runner are all in
  Java, where the compiler produces the register frames.

The row id is pinned (`nexus_row_link_server`) because `ConfigListAdapter`
dispatches on it; the band carries no id, exactly like the Permissions band.
"""

from __future__ import annotations

import re

from .anchors import PatchError
from .tree import read, write

# Same shape as the Permissions band (see layout.NEXUS_EXTENSIONS_SEPARATOR).
# Duplicated rather than imported: the two bands must be free to diverge, and a
# shared constant would make one edit look like both changed.
LINK_BAND = ('<android.fix.TextView android:textAppearance="@style/Separator" '
             'android:textColor="@color/nexus_on_orange" '
             'android:layout_gravity="center_vertical" '
             'android:background="@color/nexus_orange" '
             'android:focusable="false" '
             'android:focusableInTouchMode="false" '
             'android:layout_width="fill_parent" '
             'android:layout_height="wrap_content" '
             'android:text="@string/nexus_str_link_section" />')

LINK_ROW = ('<android.fix.LinearLayout android:layout_gravity="center_vertical" '
            'android:id="@id/nexus_row_link_server" android:orientation="horizontal" '
            'android:paddingLeft="20.0dip" android:paddingTop="10.0dip" '
            'android:paddingBottom="10.0dip" android:layout_width="fill_parent" '
            'android:layout_height="wrap_content">'
            '\n        <android.fix.TextView android:textAppearance="@style/MediumText" '
            'android:layout_gravity="center_vertical" '
            'android:drawableStart="@drawable/nexus_set_link" '
            'android:drawablePadding="12.0dip" '
            'android:id="@id/nexus_row_link_server" android:layout_width="0.0dip" '
            'android:layout_weight="1.0" android:layout_height="wrap_content" '
            'android:text="@string/nexus_str_link_server" />'
            '\n        <android.fix.TextView android:layout_width="wrap_content" '
            'android:layout_height="wrap_content" android:layout_gravity="center_vertical" '
            'android:layout_marginLeft="12.0dip" android:gravity="end" '
            'android:textColor="@color/nexus_text2" android:textSize="13.0sp" />'
            '\n    </android.fix.LinearLayout>')

LINK_ACTIVITY_ROW = ('<android.fix.LinearLayout android:layout_gravity="center_vertical" '
            'android:id="@id/nexus_row_link_activity" android:orientation="horizontal" '
            'android:paddingLeft="20.0dip" android:paddingTop="10.0dip" '
            'android:paddingBottom="10.0dip" android:layout_width="fill_parent" '
            'android:layout_height="wrap_content">'
            '\n        <android.fix.TextView android:textAppearance="@style/MediumText" '
            'android:layout_gravity="center_vertical" '
            'android:drawableStart="@drawable/nexus_set_activity" '
            'android:drawablePadding="12.0dip" '
            'android:id="@id/nexus_row_link_activity" android:layout_width="0.0dip" '
            'android:layout_weight="1.0" android:layout_height="wrap_content" '
            'android:text="@string/nexus_str_link_activity" />'
            '\n        <android.fix.TextView android:layout_width="wrap_content" '
            'android:layout_height="wrap_content" android:layout_gravity="center_vertical" '
            'android:layout_marginLeft="12.0dip" android:gravity="end" '
            'android:textColor="@color/nexus_text2" android:textSize="13.0sp" />'
            '\n    </android.fix.LinearLayout>')

# The Permissions row is the anchor: the Link band goes directly under it, so
# the order is Permissions, Nexus Link, then GG's own sections.
PERMISSIONS_ROW_RE = re.compile(
    r'^([ \t]*)<android\.fix\.(?:TextView\b[^>]*android:id="@id/nexus_row_permissions"[^>]*/>'
    r'|LinearLayout\b[^>]*android:id="@id/nexus_row_permissions"[^>]*>(?:(?!</android\.fix\.LinearLayout>).)*</android\.fix\.LinearLayout>)'
    r'[ \t]*\r?\n', re.S | re.M)

LINK_ROW_MARK = 'android:id="@id/nexus_row_link_server"'
LINK_ACTIVITY_ROW_MARK = 'android:id="@id/nexus_row_link_activity"'

# Read by name from LinkDialog, which is why they are not const-string ids in
# smali: the host is compiled before the resource table exists. The postflight
# asserts each name appears in the generated LinkDialog.smali, so the audit can
# still tell a read string from a dead one.
LINK_STRINGS = (
    "nexus_str_link_server",
    "nexus_str_link_turn_on",
    "nexus_str_link_turn_off",
    "nexus_str_link_listening",
    "nexus_str_link_not_listening",
    "nexus_str_link_copy",
    "nexus_str_link_address",
    "nexus_str_link_port",
    "nexus_str_link_port_new",
    "nexus_str_link_copied",
    "nexus_str_link_prompt",
    "nexus_str_link_prompt_copied",
    "nexus_str_link_usage_copied",
    "nexus_str_link_usage_prompt",
    "nexus_str_link_address_copied",
    "nexus_str_link_token",
    "nexus_str_link_bind_failed",
    "nexus_str_link_hint",
    "nexus_str_link_on",
    "nexus_str_link_off",
    "nexus_str_link_port_changed",
    "nexus_str_link_activity",
    "nexus_str_link_activity_empty",
    "nexus_str_link_activity_clear",
    "nexus_str_link_activity_input",
    "nexus_str_link_activity_output",
    "nexus_str_link_activity_error",
)

R_REL = "smali/android/ext/r.smali"
LINK_DELEGATES_MARK = "nexusLinkOpen(Landroid/content/Context;)V"
LINK_ACTIVITY_MARK = "nexusLinkActivityOpen(Landroid/content/Context;)V"
LINK_ACTIVITY_DELEGATE = r'''
# Nexus Link - the Activity row's delegate, same shape as nexusLinkOpen.
.method public static nexusLinkActivityOpen(Landroid/content/Context;)V
    .registers 2

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->activity(Landroid/content/Context;)V

    return-void
.end method
'''

LINK_DELEGATES = r'''
# Nexus Link - the two entry points GameGuardian's lifecycle calls. Same shape
# as nexusPermissionsOpen: a public static on r, so ConfigListAdapter and
# onResume never reference the host package by name.
.method public static nexusLinkOpen(Landroid/content/Context;)V
    .registers 2

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->open(Landroid/content/Context;)V

    return-void
.end method

.method public static nexusLinkResume(Landroid/content/Context;)V
    .registers 2

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->resume(Landroid/content/Context;)V

    return-void
.end method
'''


def transform_service_config(xml: str) -> str:
    """Add the Nexus Link band, Server row and Activity row under Permissions."""
    if LINK_ROW_MARK not in xml:
        def insert(match: re.Match) -> str:
            indent = match.group(1)
            return (match.group(0)
                    + f"{indent}{LINK_BAND}\n"
                    + f"{indent}{LINK_ROW}\n"
                    + f"{indent}{LINK_ACTIVITY_ROW}\n")

        xml, count = PERMISSIONS_ROW_RE.subn(insert, xml, count=1)
        if count != 1:
            raise PatchError(
                f"service_config: nexus_row_permissions found {count}x (expected 1x); "
                "the Link band is anchored on it")
        return xml
    if LINK_ACTIVITY_ROW_MARK not in xml:
        # An older output tree: band and Server row are already there, so the
        # Activity row goes directly under the Server row and nothing is
        # duplicated.
        server_line = re.compile(
            r'^([ \t]*)<android\.fix\.TextView\b[^>]*' + re.escape(LINK_ROW_MARK)
            + r'[^>]*/>[ \t]*\r?\n', re.M)

        def insert_activity(match: re.Match) -> str:
            return match.group(0) + f"{match.group(1)}{LINK_ACTIVITY_ROW}\n"

        xml, count = server_line.subn(insert_activity, xml, count=1)
        if count != 1:
            raise PatchError(
                f"service_config: nexus_row_link_server found {count}x (expected 1x); "
                "the Activity row anchors on it")
    return xml


def transform_r(smali: str) -> str:
    """Append the delegates to android/ext/r.

    A tree patched before the Activity row carries the first two delegates;
    only the missing one is appended then, so re-applying never duplicates.
    """
    if LINK_DELEGATES_MARK not in smali:
        if ".method public static nexusLinkResume(Landroid/content/Context;)V" in smali:
            raise PatchError("r.smali already declares nexusLinkResume: refusing a second")
        return smali.rstrip("\n") + "\n\n" + LINK_DELEGATES + LINK_ACTIVITY_DELEGATE
    if LINK_ACTIVITY_MARK not in smali:
        return smali.rstrip("\n") + "\n\n" + LINK_ACTIVITY_DELEGATE
    return smali


def apply(tree, ids, profile=None) -> None:
    """Layout band + row, then the delegates. Idempotent by marker."""
    rel = profile.layout("service_config") if profile is not None else "res/layout/service_config.xml"
    write(tree, rel, transform_service_config(read(tree, rel)))
    write(tree, R_REL, transform_r(read(tree, R_REL)))

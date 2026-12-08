"""Band labels: one naming rule for the whole settings screen.

GG's sections are sentences ("Settings for the game:") and Nexus's own was a
noun phrase in lowercase. Both sit in the same list, one above the other, so
they have to read as the same kind of thing: a name. Nexus's own value is set
in `resources/res/values/nexus_strings.xml`, which is our file to edit; this
module only rewrites the three that are GameGuardian's.

Those three are GameGuardian's, and editing them is only safe
because each is referenced exactly once, by this layout. The rewrite therefore
matches the whole `<string>` element and asserts the count, so a GG release
that renames a key, or starts using one of these elsewhere, fails the patch
instead of quietly changing another screen.

Only the default locale is edited. Translated files keep their own wording,
which is correct for them: title case is an English rule, not a global one.
"""

from __future__ import annotations

import re

from .anchors import PatchError
from .tree import read, write

STRINGS_REL = "res/values/strings.xml"

# (key, current value, new value). The current value is part of the anchor: a
# GG release that reworded the band already fails here, which is the point.
GG_LABELS = (
    ("game_settings", "Settings for the game:", "Game Settings:"),
    ("global_settings", "Global settings:", "Global Settings:"),
    ("ui_settings", "UI settings:", "UI Settings:"),
)


def _element(key: str, value: str) -> str:
    return f'<string name="{key}">{value}</string>'


def rewrite(xml: str, key: str, old: str, new: str, where: str) -> str:
    """Replace one whole element, refusing anything but exactly one match."""
    if _element(key, new) in xml:
        return xml
    anchor = _element(key, old)
    count = xml.count(anchor)
    if count != 1:
        raise PatchError(
            f"{where}: {key} expected as {old!r} exactly once, found {count}x")
    return xml.replace(anchor, _element(key, new), 1)


def apply(tree) -> None:
    xml = read(tree, STRINGS_REL)
    for key, old, new in GG_LABELS:
        xml = rewrite(xml, key, old, new, STRINGS_REL)
    write(tree, STRINGS_REL, xml)

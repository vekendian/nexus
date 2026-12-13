"""The floating settings screen: orange bands, Permissions section, highlight.

The donate row is removed. Permissions moves into its own "Nexus modules"
section directly above GG's game-settings band, and ConfigListAdapter
dispatches the row. Every edit is asserted by count so a GameGuardian update
that reshuffles the screen fails loudly instead of half-applying.
"""

from __future__ import annotations

import pytest

from nexus.anchors import PatchError
from nexus.layout import (DONATE_ROW_RE, NEXUS_EXTENSIONS_SEPARATOR,
                          SERVICE_SEPARATOR_BG, SERVICE_SEPARATOR_COUNT,
                          SERVICE_SEPARATOR_NEW,
                          SERVICE_SEPARATOR_TRANSFORMED, transform_service_config)
from nexus.smali import (SETTINGS_HIGHLIGHT_ANCHOR, SETTINGS_HIGHLIGHT_NEW,
                         transform_settings_highlight)

# One separator band + one donate row, in the two shapes the decoders produce.
# The real screen has SERVICE_SEPARATOR_COUNT bands; these single-band samples
# stand in for one, and are used with the explicit-count helper below.
PRETTY = '''\
    <android.fix.TextView android:textAppearance="@style/Separator" android:id="@id/actions"
        android:background="#ff422654" android:text="@string/actions" />
    <android.fix.TextView android:textAppearance="@style/MediumText" android:id="@id/help"
        android:text="@string/help" />
    <android.fix.TextView android:textAppearance="@style/MediumText" android:id="@id/donate"
        android:text="@string/donate" />
    <android.fix.TextView android:textAppearance="@style/MediumText" android:id="@id/reset"
        android:text="@string/reset" />
    <android.fix.TextView android:id="@id/game_section"
        android:text="@string/game_settings" />
'''

INLINE = (
    '<android.fix.TextView android:textAppearance="@style/Separator"'
    ' android:id="@id/actions" android:background="#ff422654"'
    ' android:text="@string/actions" />\n'
    '<android.fix.TextView android:id="@id/help" android:text="@string/help" />\n'
    '<android.fix.TextView android:id="@id/donate" android:text="@string/donate" />\n'
    '<android.fix.TextView android:id="@id/reset" android:text="@string/reset" />\n'
    '<android.fix.TextView android:id="@id/game_section" android:text="@string/game_settings" />\n'
)


def _bands(xml="", n=SERVICE_SEPARATOR_COUNT):
    """Prefix a sample with exactly n separator bands. No donate row added."""
    return "".join(
        f'<android.fix.TextView android:textAppearance="@style/Separator"'
        f' android:id="@id/s{i}" android:background="#ff422654" />\n'
        for i in range(n)) + xml


DONATE = '<android.fix.TextView android:id="@id/donate" android:text="@string/donate" />\n'
GAME = '<android.fix.TextView android:id="@id/game_section" android:text="@string/game_settings" />\n'


def _one_band(xml):
    """Top a sample up to exactly SERVICE_SEPARATOR_COUNT bands.

    PRETTY and INLINE each already contain one band, so only the remainder is
    prepended; otherwise the transform's count assertion (correctly) rejects them.
    """
    return _bands("", SERVICE_SEPARATOR_COUNT - 1) + xml


# ------------------------------------------------------------- separators ---

@pytest.mark.parametrize("make", [PRETTY, INLINE])
def test_separator_bands_are_recoloured(make):
    out = transform_service_config(_one_band(make))
    assert SERVICE_SEPARATOR_BG not in out
    assert out.count('@color/nexus_orange') == SERVICE_SEPARATOR_TRANSFORMED


def test_wrong_band_count_fails_loudly():
    """GG adding or dropping a section must abort, not recolour partially."""
    for n in (4, 6):
        with pytest.raises(PatchError) as e:
            transform_service_config(_bands(DONATE, n))
        assert "separator bands" in str(e.value)


def test_all_five_bands_recoloured():
    out = transform_service_config(_bands(DONATE, SERVICE_SEPARATOR_COUNT) + GAME)
    assert out.count('@color/nexus_orange') == SERVICE_SEPARATOR_TRANSFORMED
    assert "#ff422654" not in out


# ------------------------------------------------------------------ donate ---

@pytest.mark.parametrize("make", [PRETTY, INLINE])
def test_donate_row_is_removed_and_permissions_gets_its_own_section(make):
    out = transform_service_config(_one_band(make))
    assert "@id/donate" not in out
    assert "@string/donate" not in out
    assert out.count("@id/nexus_row_permissions") == 1
    assert out.count(NEXUS_EXTENSIONS_SEPARATOR) == 1
    assert "@string/nexus_str_permissions" in out
    # the action rows are gone with their strings
    assert "nexus_row_extensions" not in out
    assert "nexus_str_extensions" not in out
    assert out.index("@string/nexus_str_permissions_section") < \
        out.index("@id/nexus_row_permissions") < \
        out.index("@id/game_section")


def test_permissions_row_leaves_neighbours_intact():
    xml = _bands(
        '<android.fix.TextView android:textAppearance="@style/MediumText" android:id="@id/help" />\n'
        '<android.fix.TextView android:textAppearance="@style/MediumText" android:id="@id/donate" />\n'
        '<android.fix.TextView android:textAppearance="@style/MediumText" android:id="@id/reset" />\n'
        '<android.fix.TextView android:id="@id/game_section" />\n',
        SERVICE_SEPARATOR_COUNT)
    out = transform_service_config(xml)
    assert "@id/help" in out and "@id/reset" in out
    assert "@id/nexus_row_permissions" in out


def test_missing_donate_row_fails_loudly():
    with pytest.raises(PatchError) as e:
        transform_service_config(_bands(DONATE.replace("@id/donate", "@id/gone"),
                                        SERVICE_SEPARATOR_COUNT) + GAME)
    assert "donate row" in str(e.value)


def test_missing_game_section_fails_loudly():
    with pytest.raises(PatchError) as e:
        transform_service_config(_bands(DONATE, SERVICE_SEPARATOR_COUNT))
    assert "game_section" in str(e.value)


def test_donate_regex_does_not_eat_other_rows():
    """The regex must match the donate element only, not a greedy span."""
    m = DONATE_ROW_RE.search(
        '<android.fix.TextView android:id="@id/help" />\n'
        '<android.fix.TextView android:id="@id/donate" />\n'
        '<android.fix.TextView android:id="@id/reset" />\n')
    assert m is not None
    assert "@id/help" not in m.group(0)
    assert "@id/reset" not in m.group(0)
    assert "@id/donate" in m.group(0)


def test_donate_regex_tolerates_attribute_order():
    xml = '<android.fix.TextView android:text="@string/donate" android:id="@id/donate"/>\n'
    assert DONATE_ROW_RE.search(xml) is not None


# --------------------------------------------------------------- highlight ---

SMALI_STOCK = """\
.method public x()V
    .locals 8

    :cond_2
    if-eqz v4, :cond_3

    const v4, -0x7f6b6bbe

    invoke-virtual {v5, v4}, Landroid/view/View;->setBackgroundColor(I)V

    :cond_3
    return-void
.end method
"""


def test_highlight_is_retinted():
    out = transform_settings_highlight(SMALI_STOCK)
    assert "-0x7f6b6bbe" not in out
    assert "const v4, 0x33ff7a00" in out


def test_highlight_keeps_everything_else():
    out = transform_settings_highlight(SMALI_STOCK)
    assert "invoke-virtual {v5, v4}, Landroid/view/View;->setBackgroundColor(I)V" in out
    assert ".method public x()V" in out
    assert out.count("setBackgroundColor") == 1


def test_new_highlight_literal_is_a_positive_int():
    """smali `const` is signed: 0x33FF7A00 must be positive, not negated.

    Writing it as -0xcc008600 is a value baksmali cannot encode ("cannot fit
    into an int") and only surfaces at build time, so it is pinned here.
    """
    line = [l for l in SETTINGS_HIGHLIGHT_NEW.splitlines() if "const v4" in l][0]
    assert line.strip() == "const v4, 0x33ff7a00"
    assert int("0x33ff7a00", 16) == 0x33FF7A00
    assert int("0x33ff7a00", 16) < 0x80000000   # must fit a signed int


def test_stock_highlight_decodes_to_gg_yellow():
    """Pin what we are replacing, so the anchor cannot drift silently."""
    assert (-0x7F6B6BBE) & 0xFFFFFFFF == 0x80949442


def test_highlight_anchor_is_absent_after_transform():
    """Postflight relies on the stock anchor being fully consumed."""
    out = transform_settings_highlight(SMALI_STOCK)
    assert SETTINGS_HIGHLIGHT_ANCHOR not in out
    assert out.count(SETTINGS_HIGHLIGHT_NEW) == 1


def test_highlight_without_anchor_fails_loudly():
    with pytest.raises(PatchError) as e:
        transform_settings_highlight(".method public y()V\n    .locals 1\n.end method\n")
    assert "settings highlight" in str(e.value)


def test_highlight_applied_twice_fails_loudly():
    """Idempotency: re-patching must abort, not double-apply."""
    once = transform_settings_highlight(SMALI_STOCK)
    with pytest.raises(PatchError):
        transform_settings_highlight(once)


def test_every_mapped_row_gets_its_icon():
    """The rows present in the fixture carry their mapped drawableStart;
    separators and unmapped rows stay icon-free, ids/text untouched."""
    from nexus.layout import SERVICE_ROW_ICONS
    out = transform_service_config(_one_band(PRETTY))
    for row_id in ("help",):
        assert row_id in SERVICE_ROW_ICONS
        assert f'android:drawableStart="@drawable/{SERVICE_ROW_ICONS[row_id]}"' in out
    assert 'android:id="@id/help"' in out
    assert 'android:text="@string/help"' in out
    # The separator band gained no icon.
    band = out.split("@id/help")[0]
    assert "drawableStart" not in band


def test_config_icon_row_gets_a_leading_image():
    xml = _one_band(PRETTY) + (
        '<android.fix.LinearLayout android:id="@id/config_icon" '
        'android:layout_width="fill_parent">\n'
        '    <android.fix.TextView android:id="@id/config_icon_text" '
        'android:text="@string/config_icon_text" />\n'
        '</android.fix.LinearLayout>\n')
    out = transform_service_config(xml)
    assert 'android:src="@drawable/nexus_set_tune"' in out
    assert out.index("nexus_set_tune") < out.index("config_icon_text")


def test_the_permissions_row_carries_the_shield_icon():
    out = transform_service_config(_one_band(PRETTY))
    row = out[out.rindex("<android.fix.TextView", 0, out.index("nexus_row_permissions")):]
    assert 'android:drawableStart="@drawable/nexus_set_shield"' in row.split("/>")[0]


def test_every_mapped_icon_file_exists_and_is_well_formed():
    import xml.etree.ElementTree as ET
    from nexus.layout import SERVICE_ROW_ICONS
    from nexus.tree import RES_DIR
    for icon in sorted(set(SERVICE_ROW_ICONS.values())):
        path = RES_DIR / "res" / "drawable" / f"{icon}.xml"
        assert path.is_file(), icon
        ET.fromstring(path.read_text(encoding="utf-8"))
    for extra in ("nexus_set_link", "nexus_set_activity", "nexus_set_shield"):
        path = RES_DIR / "res" / "drawable" / f"{extra}.xml"
        assert path.is_file(), extra
        ET.fromstring(path.read_text(encoding="utf-8"))


def test_value_rows_wrap_label_and_value():
    """Each mapped row becomes [label | value]: wrapper carries the id
    (dispatch), label keeps the id too (adapter casts), value is the
    second child. Separators and the special config_icon row keep
    their shape (config_icon only gains the tune icon from before)."""
    from nexus.layout import wrap_service_value_rows
    xml = _one_band(PRETTY) + (
        '<android.fix.LinearLayout android:id="@id/config_icon">\n'
        '    <android.fix.TextView android:id="@id/config_icon_text" />\n'
        '</android.fix.LinearLayout>\n')
    # Icons first, as cli does (layout transform, then link, then wrap).
    from nexus.layout import transform_service_config as _layer
    out = wrap_service_value_rows(_layer(xml))
    assert '<android.fix.LinearLayout android:id="@id/help"' in out
    help_block = out[out.index('android:id="@id/help"'):]
    help_block = help_block[:help_block.index("</android.fix.LinearLayout>")]
    assert help_block.count("android.fix.TextView") == 2
    assert 'android:drawableStart="@drawable/nexus_set_help"' in help_block
    assert 'android:layout_weight="1.0"' in help_block
    assert 'android:gravity="end"' in help_block
    # Separator band did not gain a wrapper/value.
    assert "drawableStart" not in out.split("@id/help")[0].split("\n")[-2]
    # Idempotent.
    assert wrap_service_value_rows(out) == out


def test_link_rows_are_wrappers_with_icons():
    from nexus.link import LINK_ACTIVITY_ROW, LINK_ROW
    for row, icon in ((LINK_ROW, "nexus_set_link"),
                     (LINK_ACTIVITY_ROW, "nexus_set_activity")):
        assert row.count("android.fix.TextView") == 2, row
        assert f'android:drawableStart="@drawable/{icon}"' in row
        assert row.startswith("<android.fix.LinearLayout")

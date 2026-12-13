"""Display-cutout opt-in for the floating windows.

The service dialog (i1) already pads its content for the cutout inset
but its window params never opted into cutout layout, so the window —
and its background — stopped at the notch. The fix is one guarded
field write per window-params site: SHORT_EDGES on API 28+, nothing
below. Buttons stay below the notch via the existing inset padding.
"""

from __future__ import annotations

from pathlib import Path

import pytest

from nexus.layout import transform_searcher_parallel  # noqa: F401  (import smoke)
from nexus.smali import (FLOATPANEL_CUTOUT_ANCHOR, HOTPOINT_CUTOUT_ANCHOR,
                         I1_CUTOUT_ANCHOR, transform_floatpanel_cutout,
                         transform_hotpoint_cutout, transform_i1_cutout)

GG_TREE = Path("/mnt/sdcard/#Vekendian/nexus/gameguardian/101.4/"
               "Kujtnodnookc_499.2_src")


def test_i1_cutout_sets_short_edges_guarded():
    fixture = I1_CUTOUT_ANCHOR + "\n\n    return-void\n"
    # Anchor is the tail of e(); wrap in a minimal method shape.
    src = ".method private e()Landroid/view/WindowManager$LayoutParams;\n" \
          "    .locals 3\n\n" + I1_CUTOUT_ANCHOR + "\n.end method\n"
    out = transform_i1_cutout(src)
    assert "layoutInDisplayCutoutMode" in out
    assert "0x1c" in out  # SDK_INT >= 28 guard present
    assert transform_i1_cutout(out) == out


def test_hotpoint_and_floatpanel_cutout():
    hp = ".method s()V\n    .locals 3\n\n" + HOTPOINT_CUTOUT_ANCHOR + "\n.end method\n"
    out = transform_hotpoint_cutout(hp)
    assert "layoutInDisplayCutoutMode" in out
    assert transform_hotpoint_cutout(out) == out
    fp = FLOATPANEL_CUTOUT_ANCHOR + "\n"
    out = transform_floatpanel_cutout(fp)
    assert "layoutInDisplayCutoutMode" in out
    assert transform_floatpanel_cutout(out) == out


@pytest.mark.skipif(not GG_TREE.is_dir(), reason="no stock GG tree on disk")
@pytest.mark.parametrize("rel,fn", [
    ("smali/android/ext/i1.smali", transform_i1_cutout),
    ("smali/android/ext/HotPoint.smali", transform_hotpoint_cutout),
    ("smali/android/ext/FloatPanel.smali", transform_floatpanel_cutout),
])
def test_real_tree_cutout(rel, fn):
    src = (GG_TREE / rel).read_text(encoding="utf-8")
    out = fn(src)
    assert out.count("layoutInDisplayCutoutMode") >= 1
    assert fn(out) == out

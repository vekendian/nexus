"""GG's boot-time "Found new version" check must not run in Nexus.

The app is a patched 101.4 fork, so the only thing an official update can do
is replace the patch. The check also sets f1.a, which makes scripts print
"Perhaps this script needs the latest version" and suppresses log sending,
so hiding just the dialog would leave the wrong state behind. f1.h() is the
only place that starts the check thread.
"""

from __future__ import annotations

from pathlib import Path

import pytest

from nexus.anchors import PatchError, anchor_count
from nexus.smali import (UPDATE_CHECK_ANCHOR, UPDATE_CHECK_MARK,
                         transform_update_check)

GG_TREE = Path("/mnt/sdcard/#Vekendian/nexus/gameguardian/101.4/"
               "Kujtnodnookc_499.2_src")


def test_the_check_thread_is_not_started():
    patched = transform_update_check(UPDATE_CHECK_ANCHOR)
    assert UPDATE_CHECK_MARK in patched
    assert "Thread;->start" not in patched
    assert "checkNewVersion" not in patched
    assert "f1$b" not in patched
    # Script$ScriptThread.run reads this unconditionally.
    assert "Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;" in patched
    assert "Landroid/ext/f1;->a:Ljava/lang/Boolean;" in patched
    assert "return-void\n.end method" in patched


def test_the_patch_is_idempotent():
    patched = transform_update_check(UPDATE_CHECK_ANCHOR)
    assert transform_update_check(patched) == patched


def test_the_patch_fails_loudly():
    broken = UPDATE_CHECK_ANCHOR.replace("checkNewVersion", "checkOldVersion")
    with pytest.raises(PatchError):
        transform_update_check(broken)


def test_the_real_gg_tree_still_has_the_stock_method():
    f1 = GG_TREE / "smali/android/ext/f1.smali"
    if not f1.is_file():
        pytest.skip("no GG tree on this machine")
    text = f1.read_text(encoding="utf-8")
    assert anchor_count(text, UPDATE_CHECK_ANCHOR) == 1
    assert UPDATE_CHECK_MARK not in text
    transform_update_check(text)

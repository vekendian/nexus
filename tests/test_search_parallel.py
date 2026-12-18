"""Parallel search (§10): fleet packaging, MCP routing is covered in
test_mcp.py; here the fleet provider and the no-new-Lua-API
constraint. The in-dialog Single/Parallel mode was removed at the
user's request (device feedback): cli no longer wires the mode row
or the j2 intercept, and these tests pin that absence.
"""

from __future__ import annotations

import pytest
from pathlib import Path

from nexus.layout import transform_searcher_parallel
from nexus.smali import (J2_INSTALL_ANCHOR, J2_ONCLICK_HEAD_ANCHOR,
                         transform_j2_search_hooks)
from nexus.tree import RES_DIR

ROOT = Path(__file__).resolve().parent.parent
JAVA = RES_DIR / "java/host/org/vekendian/nexus"

FIXTURE = """<android.fix.ScrollView android:layout_width="fill_parent">
    <android.fix.LinearLayout android:orientation="vertical" android:layout_width="fill_parent">
        <android.fix.LinearLayout android:orientation="horizontal" android:id="@id/type_row" android:layout_width="fill_parent">
        </android.fix.LinearLayout>
        <android.fix.LinearLayout android:orientation="horizontal" android:id="@id/mode_hacking_row" android:layout_width="fill_parent">
        </android.fix.LinearLayout>
    </android.fix.LinearLayout>
</android.fix.ScrollView>
"""


def test_parallel_dialog_removed_from_apply():
    """The Single/Parallel search-dialog mode was removed: cli must not
    wire the mode-row layout transform or the j2 hooks any more (the
    transform functions remain as dead code, uncalled)."""
    cli = (ROOT / "nexus/cli.py").read_text()
    assert "transform_searcher_parallel(read" not in cli
    assert "transform_j2_search_hooks(read" not in cli
    # The transforms themselves still work if ever re-enabled.
    out = transform_searcher_parallel(FIXTURE)
    assert out.count('android:id="@id/nexus_search_mode_row"') == 1
    fixture = (J2_INSTALL_ANCHOR + "\n\n"
               + ".method public onClick(Landroid/content/DialogInterface;I)V\n"
               + "    .locals 1\n\n"
               + J2_ONCLICK_HEAD_ANCHOR + "\n")
    hooked = transform_j2_search_hooks(fixture)
    assert "installSearchParallel" in hooked


def test_no_new_lua_or_link_scan_surface():
    """The constraint from the plan: no nexus.scan Lua API, no /v1/scan
    endpoint — parallelism rides gg.* chunks over existing routes."""
    host = (JAVA / "modules/NexusHost.java").read_text()
    bridge = (JAVA / "modules/LuaBridge.java").read_text()
    server = (JAVA / "link/LinkServer.java").read_text()
    for src in (host, bridge, server):
        assert "nexus.scan" not in src
        assert "/v1/scan" not in src
    assert "tryRunParallelSearch" in host
    assert "populateSettingsValues" in host


def test_fleet_provider_and_manifest_wiring():
    src = (JAVA / "fleet/FleetProvider.java").read_text()
    assert 'call(String method' in src and '"info"' in src
    assert "LinkHost.running()" in src and "LinkHost.token(" in src
    from nexus.manifest import transform_manifest_identity
    manifest = ('<manifest package="catch_.me_.if_.you_.can_">'
                '<application android:label="Game">'
                '<activity android:label="Game" android:icon="@mipmap/ic_hw_48dp" />'
                '</application></manifest>')
    # The full identity transform needs the TV block; just check the fleet
    # pieces through a minimal application element via the helper path:
    from nexus.manifest import _add_fleet
    out = _add_fleet(manifest, "org.vekendian.nexusw2")
    assert 'android:name="org.vekendian.nexus.FLEET"' in out
    assert 'android:protectionLevel="signature_2"' in out or \
        'protectionLevel="signature"' in out
    assert 'android:authorities="org.vekendian.nexusw2.fleet"' in out
    assert "FleetProvider" in out


def test_coords_use_only_gg_chunks_over_http():
    host = (JAVA / "modules/NexusHost.java").read_text()
    assert "content://" in host and ".fleet" in host  # provider discovery
    assert "gg.searchNumber(" in host
    assert "gg.loadResults(" in host
    assert "gg.getRangesList()" in host
    assert "/v1/run?timeout_ms=" in host


def test_scan_selftest_finds_planted_patterns(tmp_path):
    """The sidecar scan core, host-built: planted u32s are all found
    across shards (boundaries included), still through the JSON line
    protocol ScanHost consumes."""
    import shutil
    import subprocess
    if shutil.which("cc") is None:
        pytest.skip("no cc on this machine")
    out = tmp_path / "pwatch"
    subprocess.run(["cc", "-O2", "-pthread", "-o", str(out),
                    str(ROOT / "native/pwatch.c")],
                   check=True, capture_output=True)
    run = subprocess.run([str(out), "--scan-selftest"],
                         capture_output=True, text=True, timeout=30)
    hits = [ln for ln in run.stdout.splitlines() if '"type":"hit"' in ln]
    assert run.returncode == 0, run.stderr
    assert len(hits) == 4, run.stdout
    assert '"type":"done","hits":4' in run.stdout


def test_build_native_disasm_mode_is_wired():
    sh = (ROOT / "build-native.sh").read_text()
    assert "--disasm" in sh
    assert "240ebc834c51aae41ca9215d3190cc372fd132b9c5c8aa2d5f19ca0c325e28f9" in sh
    assert "libnexusdis" in sh
    assert 'CS_VERSION="5.0.6"' in sh

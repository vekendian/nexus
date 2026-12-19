"""The release pipeline's checkable parts, with no network and no device.

The GameGuardian download is an HTML two-step; these tests pin the parsing
against the real markup shape, and pin the facts a release must not drift
from: the official APK's hash, the version notes, and the one signing key.
"""

from __future__ import annotations

import re
from pathlib import Path

import pytest

from nexus.manifest import NEW_VERSION_CODE, NEW_VERSION_NAME
from nexus.profile import Profile
from nexus.release import (ReleaseError, extract_confirm_url, extract_start_url,
                           verify_artifact)

ROOT = Path(__file__).resolve().parent.parent
BASE = "https://gameguardian.net/forum/files/file/2-gameguardian/"

# Copied from the live pages (2026-12), including IPS's single-quoted hrefs
# and HTML-escaped ampersands.
CONFIRM_PAGE = f"""
<div class="ipsDialog">
  <a href='{BASE}?do=download&amp;version=9723'
     class='ipsButton ipsButton--text'
     data-action='dialogClose' title='Cancel download'>
  <a href='{BASE}?do=download&amp;confirm=1&amp;version=9723&amp;csrfKey=4b6a4be9829a63577cc22d0199bcd362'
     class='ipsButton ipsButton--primary'
     data-action='selectFile' title='Agree to the terms above and download file'>
</div>
"""

START_PAGE = f"""
<div class="ipsType_center">
  <a href='{BASE}?do=download&amp;r=71069&amp;confirm=1&amp;t=1&amp;version=9723&amp;csrfKey=4b6a4be9829a63577cc22d0199bcd362'
     class='ipsButton ipsButton--primary ipsButton--small'
     data-action="download">Start download</a>
</div>
"""


def test_the_confirm_link_is_found_and_unescaped():
    url = extract_confirm_url(CONFIRM_PAGE)
    assert "confirm=1" in url
    assert "&amp;" not in url
    assert url.startswith("https://gameguardian.net/forum/files/file/2-gameguardian/")


def test_the_one_shot_start_link_is_found_and_unescaped():
    url = extract_start_url(START_PAGE)
    assert re.search(r"[?&]r=\d+", url)
    assert "t=1" in url
    assert "&amp;" not in url


def test_a_challenge_page_says_what_to_do_instead_of_crashing():
    with pytest.raises(ReleaseError, match="--gg-apk"):
        extract_confirm_url("<html><body>Just a moment…</body></html>")
    with pytest.raises(ReleaseError, match="--gg-apk"):
        extract_start_url("<html><body>Not available</body></html>")


def test_verify_artifact_accepts_exactly_the_pinned_file(tmp_path):
    apk = tmp_path / "GameGuardian-101.4.apk"
    apk.write_bytes(b"the official bytes")
    from nexus.release import sha256_of
    verify_artifact(apk, sha256_of(apk), apk.stat().st_size)


def test_verify_artifact_rejects_a_wrong_size_and_a_wrong_hash(tmp_path):
    apk = tmp_path / "GameGuardian-101.4.apk"
    apk.write_bytes(b"something else")
    with pytest.raises(ReleaseError, match="size"):
        verify_artifact(apk, "0" * 64, apk.stat().st_size + 1)
    with pytest.raises(ReleaseError, match="sha256"):
        verify_artifact(apk, "0" * 64, apk.stat().st_size)


def test_the_profile_pins_the_official_apk():
    p = Profile.load(ROOT / "profiles/gg-101.4.json")
    download = p.download_info()
    assert download["version_id"] == 9723
    assert download["size"] == 17175191
    assert download["sha256"] == (
        "774b84ccbdb0a53c9a1b26b4238826d4b647d8d4a14c95a4177926c191e12bd8")
    assert "version=9723" in download["url"]


def test_api_docs_version_example_matches_the_manifest():
    docs = (ROOT / "docs" / "NEXUS-API-DOCS.md").read_text(encoding="utf-8")
    assert f"print(nexus.version)   --> {NEW_VERSION_NAME}" in docs


def test_apply_next_step_names_the_current_version():
    from nexus.cli import _stages
    assert f"nexus-{NEW_VERSION_NAME}.apk" in _stages(ROOT)


def test_release_notes_exist_for_the_current_version():
    notes = ROOT / "docs" / "release-notes" / f"v{NEW_VERSION_NAME}.md"
    assert notes.is_file(), f"missing release notes: {notes}"
    text = notes.read_text(encoding="utf-8")
    # No version heading and no install block: the release title carries the
    # version and the README carries installation. The notes say what differs
    # from the previous release, nothing else.
    assert text.lstrip().startswith("## ")
    assert not text.lstrip().startswith("# Nexus")
    # The Debug tab is unfinished; the notes must not sell it as finished.
    assert "Experimental" in text
    assert "Debug tab" in text


def test_release_signing_key_is_the_v1_0_0_key():
    """The script hard-codes the published key; prose must not drift from it."""
    script = (ROOT / "release.sh").read_text(encoding="utf-8")
    expected = ("A0:A1:AF:66:5F:D6:14:8F:DF:C6:6D:98:69:7F:C7:D5:"
                "16:E1:C2:28:5D:80:E1:ED:42:43:1F:F3:D7:B8:45:25")
    assert expected in script
    assert NEW_VERSION_CODE == "3"


def test_the_build_workflow_is_manual_and_never_publishes():
    """GitHub may do the compute; publishing stays an explicit human action."""
    workflow = (ROOT / ".github" / "workflows" / "release-build.yml").read_text(
        encoding="utf-8")
    assert "workflow_dispatch:" in workflow
    # No automatic trigger: a push or a tag must not start a release build.
    assert not re.search(r"^(push|pull_request|release|create):", workflow, re.M)
    # Compute and upload only: no release creation, no tag, no write scope.
    assert "gh release" not in workflow
    assert "contents: write" not in workflow
    assert "--draft" not in workflow
    assert "actions/upload-artifact" in workflow
    assert "NEXUS_KEYSTORE_B64" in workflow
    assert "release.sh verify" in workflow

    script = (ROOT / "release.sh").read_text(encoding="utf-8")
    # `all` stops at verify: publishing is a separate, explicit command.
    combined = re.search(r"^    all\)(.*)$", script, re.M)
    assert combined is not None
    assert "publish" not in combined.group(1)
    assert "--draft" in script


def test_publish_stages_assets_outside_a_hash_path():
    """gh reads '#' in an attachment path as a label separator.

    A checkout whose path contains '#', handing $WORK/Nexus.apk straight to
    `gh release create`, made it upload the directory before the '#'. The
    publish stage must copy the assets to a neutral directory first.
    """
    script = (ROOT / "release.sh").read_text(encoding="utf-8")
    publish = script.split("stage_publish()", 1)[1].split("\ncase \"$STAGE\"", 1)[0]
    assert "mktemp -d" in publish
    assert 'cp "$apk" "$apk.sha256" "$upload_dir/"' in publish
    # The real upload takes the staged copies, not $WORK.
    assert '"$upload_dir/$(basename "$apk")"' in publish

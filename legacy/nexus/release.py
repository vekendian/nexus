"""The bits of a release that are worth testing without the network.

The official GameGuardian download is a three-step dance: a download URL
renders a terms dialog, that dialog carries a `confirm=1` link, and the
resulting page carries a one-shot `r=...&t=1` link that redirects to the
file. release.sh drives curl through it; this module parses the two pages
and checks the downloaded bytes, so the fragile part has fixtures and tests
instead of living only in shell.

Nothing here touches the network. `python3 -m nexus.release` is the CLI the
shell script calls:

    python3 -m nexus.release confirm <page.html>
    python3 -m nexus.release start   <page.html>
    python3 -m nexus.release verify  <apk> <sha256> <size>
"""

from __future__ import annotations

import hashlib
import html
import re
import sys
from pathlib import Path

RELEASE_URL = ("https://gameguardian.net/forum/files/file/"
               "2-gameguardian/?do=download&version={version_id}")

_CONFIRM_RE = re.compile(r"href='([^']*do=download&amp;confirm=1[^']*)'")
_START_RE = re.compile(r"href='([^']*do=download&amp;r=\d+[^']*)'")


class ReleaseError(Exception):
    """A release step that cannot proceed, said in one line."""


def extract_confirm_url(page: str) -> str:
    """The `confirm=1` link that agrees to the download terms."""
    match = _CONFIRM_RE.search(page)
    if match is None:
        raise ReleaseError(
            "download page has no confirm=1 link — the forum markup changed "
            "or the request was challenged; download the APK in a browser "
            "and pass --gg-apk")
    return html.unescape(match.group(1))


def extract_start_url(page: str) -> str:
    """The one-shot `r=...&t=1` link that leads to the file itself."""
    match = _START_RE.search(page)
    if match is None:
        raise ReleaseError(
            "confirm page has no r=...&t=1 link — the download was refused "
            "(quota?) or the markup changed; download the APK in a browser "
            "and pass --gg-apk")
    return html.unescape(match.group(1))


def sha256_of(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as fh:
        for chunk in iter(lambda: fh.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def verify_artifact(path: Path, sha256: str, size: int) -> None:
    """Refuse a file that is not the pinned official APK."""
    if not path.is_file():
        raise ReleaseError(f"APK not found: {path}")
    actual_size = path.stat().st_size
    if actual_size != size:
        raise ReleaseError(
            f"{path.name}: size {actual_size} != pinned {size} — not the "
            "official APK (or a truncated download)")
    actual = sha256_of(path)
    if actual != sha256.lower():
        raise ReleaseError(
            f"{path.name}: sha256 {actual} != pinned {sha256} — not the "
            "official APK")


def main(argv: list[str] | None = None) -> int:
    args = list(sys.argv[1:] if argv is None else argv)
    if not args or args[0] in ("-h", "--help"):
        print(__doc__.strip())
        return 0 if args else 2
    command, rest = args[0], args[1:]
    try:
        if command == "confirm" and len(rest) == 1:
            print(extract_confirm_url(Path(rest[0]).read_text(encoding="utf-8")))
        elif command == "start" and len(rest) == 1:
            print(extract_start_url(Path(rest[0]).read_text(encoding="utf-8")))
        elif command == "verify" and len(rest) == 3:
            verify_artifact(Path(rest[0]), rest[1], int(rest[2]))
        else:
            print(__doc__.strip(), file=sys.stderr)
            return 2
    except (ReleaseError, OSError) as error:
        print(f"error: {error}", file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":  # pragma: no cover
    raise SystemExit(main())

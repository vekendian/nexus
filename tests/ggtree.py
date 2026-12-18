"""Where a decoded stock GameGuardian 101.4 tree lives, when one is available.

Some tests only mean something against a real decoded tree. Those skip when
it is absent, so the default has to be a guess rather than the truth: a
`gameguardian/` directory next to this repository. Point NEXUS_GG_TREE at the
tree itself to use another layout.
"""

from __future__ import annotations

import os
from pathlib import Path

STOCK_DIR = "101.4/Kujtnodnookc_499.2_src"

_DEFAULT = Path(__file__).resolve().parents[2] / "gameguardian" / STOCK_DIR


def gg_tree() -> Path:
    """The decoded stock tree (whether or not it exists on this machine)."""
    return Path(os.environ.get("NEXUS_GG_TREE") or _DEFAULT)


def gg_root() -> Path:
    """The directory holding the per-release trees, one `*/*_nexus_output` each."""
    return gg_tree().parent.parent

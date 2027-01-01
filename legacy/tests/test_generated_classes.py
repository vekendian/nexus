"""The checked-in generated smali set must be self-consistent.

resources/smali is generated from resources/java but committed, and the normal
build copies it as-is. A half-regenerated tree therefore compiles cleanly and
fails at the first call instead -- v1.1.0 shipped without NexusHost$25 (the
accent picker's listener): the tap threw NoClassDefFoundError inside the
method's catch-all, so the row silently did nothing. The theme picker's
listener ($23) and six more were missing the same way.
"""

from __future__ import annotations

from pathlib import Path

from nexus.checks import audit_generated_classes


def test_every_referenced_generated_class_ships():
    """The real tree is complete: no dangling org.vekendian.nexus reference."""
    assert audit_generated_classes() == []


def test_the_audit_names_a_referenced_but_absent_class(tmp_path):
    smali = tmp_path / "smali/org/vekendian/nexus/Foo.smali"
    smali.parent.mkdir(parents=True)
    smali.write_text(
        ".class public Lorg/vekendian/nexus/Foo;\n"
        "\n"
        ".method public static run()V\n"
        "    .registers 1\n"
        "\n"
        "    new-instance v0, Lorg/vekendian/nexus/Foo$Bar;\n"
        "\n"
        "    invoke-direct {v0}, Lorg/vekendian/nexus/Foo$Bar;-><init>()V\n"
        "\n"
        "    return-void\n"
        ".end method\n",
        encoding="utf-8")

    assert audit_generated_classes(tmp_path) == [
        "generated smali: org.vekendian.nexus.Foo$Bar is referenced but has "
        "no .smali file"]


def test_comments_do_not_count_as_references(tmp_path):
    """Prose in a comment must not be mistaken for a class reference."""
    smali = tmp_path / "smali/org/vekendian/nexus/Foo.smali"
    smali.parent.mkdir(parents=True)
    smali.write_text(
        ".class public Lorg/vekendian/nexus/Foo;\n"
        "\n"
        "# replaced Lorg/vekendian/nexus/Bar; in the 2026 rewrite\n"
        ".method public static run()V\n"
        "    .registers 0\n"
        "\n"
        "    return-void\n"
        ".end method\n",
        encoding="utf-8")

    assert audit_generated_classes(tmp_path) == []

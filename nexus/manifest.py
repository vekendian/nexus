"""Rebrand: package name, launcher label, version.

The tree's declared package -> org.vekendian.nexus, launcher label -> Nexus,
version -> 1.1.0/2. The package is read from the tree because GameGuardian
randomizes it per build.

The application label in GG is an obfuscated literal (e.g. "Kujtnodnookc") that
changes every release, so it is matched by regex on the <application> tag rather
than a fixed string.
"""

from __future__ import annotations

import re
import shutil
from pathlib import Path

from .anchors import PatchError, replace_once
from .tree import detect_package, read, smali_roots, write

PKG_NEW = "org.vekendian.nexus"
PKG_NEW_PATH = PKG_NEW.replace(".", "/")
SMALI_NEW = f"L{PKG_NEW_PATH}/"
# GG also carries the package as a *descriptor literal* -- "L<package>;" -- which
# the slash-form replace below does not match. android/ext/i.smali uses it in the
# <clinit> fallback that rebuilds the package name at runtime:
#     literal.length() - pkg.length()   ->   literal.substring(0, that)
# Leaving it behind is not cosmetic: the old descriptor is shorter than
# "Lorg/vekendian/nexus;", so the fallback computes a negative length and
# String.substring throws instead of recovering.
DESCRIPTOR_NEW = f'"L{PKG_NEW_PATH};"'
APP_NAME_OLD = '<string name="app_name">GameGuardian</string>'
APP_NAME_NEW = '<string name="app_name">Nexus</string>'
NEW_VERSION_NAME = "1.1.0"
NEW_VERSION_CODE = "2"
# Placeholder used in resources that need to announce the version to users
# (the Lua help string, the NexusLua table). Resolved from NEW_VERSION_NAME at
# patch/apply time so there is one source of truth and a bump cannot leave the
# help text claiming an older release.
VERSION_TOKEN = "@@NEXUS_VERSION@@"


def render_version(text: str, version: str | None = None) -> str:
    """Substitute :data:`VERSION_TOKEN` with the current release version."""
    return text.replace(VERSION_TOKEN,
                        NEW_VERSION_NAME if version is None else version)
# The version GG actually displays. The manifest is only part of it: the
# About screen and the float's own status line read
# `<string name="version_number">` (MainService, Script$prompt, the About
# dialog all resolve it at runtime), so rebranding the manifest alone would
# leave the interface still announcing GameGuardian's release number.
VERSION_NUMBER_ELEMENT_RE = re.compile(
    r'(<string name="version_number">)[^<]*(</string>)')


def set_display_version(strings: str) -> str:
    """Rewrite the display version to Nexus's, whatever value it carried.

    The element itself is pinned, never its text: every GameGuardian release
    carries its own number there, and the rewrite must keep working across
    releases exactly like the app-name swap above it.
    """
    new, n = VERSION_NUMBER_ELEMENT_RE.subn(
        rf"\g<1>{NEW_VERSION_NAME}\g<2>", strings)
    if n != 1:
        raise PatchError(f"strings.xml version_number entry found {n}x (expected 1x)")
    return new

def replace_in_smali(tree: Path, old: str, new: str) -> int:
    hits = 0
    for root in smali_roots(tree):
        for f in root.rglob("*.smali"):
            t = f.read_text(encoding="utf-8")
            if old in t:
                f.write_text(t.replace(old, new), encoding="utf-8")
                hits += 1
    return hits


def transform_manifest_identity(manifest: str, old_pkg: str,
                                new_pkg: str = PKG_NEW,
                                label: str = "Nexus") -> str:
    if f'package="{old_pkg}"' not in manifest:
        raise PatchError(
            f'manifest package is not "{old_pkg}" (already rebranded?)')
    # Android 13+ prompts the user with "Allow <app> to access all device
    # logs?" for any app declaring READ_LOGS. Nexus has no reason to read
    # other apps' logs, so the declaration is dropped rather than shipped as
    # a scary system prompt. app-private logs still work without it.
    manifest = re.sub(
        r'\n?[ \t]*<uses-permission android:name="android\.permission\.READ_LOGS"[^>]*/>',
        "", manifest)
    manifest = manifest.replace(old_pkg, new_pkg)
    # Native libraries must extract at install time: GG ships
    # extractNativeLibs="false" because its own natives are raw-resource
    # executables it unpacks itself, but Nexus ships libnexusdis.so in
    # lib/, and a deflated .so under "false" fails installation outright
    # (INSTALL_FAILED_INVALID_APK: Failed to extract native libraries,
    # res=-2) on newer Android. Flipping the flag lets installd extract
    # it like any normal app library; GG's raw-resource flow is untouched.
    if 'android:extractNativeLibs="true"' not in manifest:
        manifest, cnt = re.subn(r'android:extractNativeLibs="false"',
                                'android:extractNativeLibs="true"',
                                manifest, count=1)
        if cnt != 1:
            manifest, cnt = re.subn(
                r'(<application\b)',
                r'\1 android:extractNativeLibs="true"', manifest, count=1)
            if cnt != 1:
                raise PatchError(
                    "manifest application element not found for "
                    "extractNativeLibs")
    manifest, cnt = re.subn(
        r'(<application\b[^>]*?android:label=")[^"]*(")',
        lambda m: m.group(1) + label + m.group(2), manifest, count=1)
    if cnt != 1:
        raise PatchError(f"application android:label matched {cnt}x (expected 1x)")
    manifest, cnt = re.subn(r'android:label="Game"',
                            lambda m: f'android:label="{label}"', manifest)
    if cnt != 2:
        raise PatchError(f'activity android:label="Game" matched {cnt}x (expected 2x)')
    # Drop the TV launcher from the ActivityMain entry so GG ships one icon,
    # not a TV one. The block is located by attribute rather than by
    # indentation: MT Manager pretty-prints attributes one per line while
    # apktool collapses them onto the element's line.
    m = re.search(r'<activity\b[^>]*?android:icon="@mipmap/ic_hw_48dp"[^>]*?>', manifest)
    if not m:
        raise PatchError("ActivityMain launcher block not found (icon changed?)")
    if 'ActivityMain' not in m.group(0):
        raise PatchError("TV launcher activity is not ActivityMain (icon reused?)")
    i = manifest.index('<intent-filter', m.end())
    j = manifest.index('</intent-filter>', i) + len('</intent-filter>')
    # Both filters (MAIN+LAUNCHER and MAIN+LEANBACK_LAUNCHER) go, leaving the
    # phone activity as the app's single launcher entry.
    k = manifest.index('</intent-filter>', j) + len('</intent-filter>')
    block = manifest[i:k]
    if "android.intent.category.LAUNCHER" not in block:
        raise PatchError("ActivityMain LAUNCHER intent-filter not found")
    if "android.intent.category.LEANBACK_LAUNCHER" not in block:
        raise PatchError("ActivityMain LEANBACK_LAUNCHER intent-filter not found")
    manifest = manifest[:i] + manifest[k:]
    if manifest.count('android.intent.category.LAUNCHER') != 1:
        raise PatchError("expected exactly 1 LAUNCHER category after HW removal")
    # MainActivity keeps its own LEANBACK filter; only ActivityMain's pair goes.
    if manifest.count('android.intent.category.LEANBACK_LAUNCHER') != 1:
        raise PatchError("expected exactly 1 LEANBACK_LAUNCHER category after HW removal")
    return _add_fleet(_add_picker_activity(manifest), new_pkg)


# A standard-launch-mode proxy that exists solely to call
# startActivityForResult() on itself -- see resources/smali/org/vekendian/
# nexus/ModulePicker.smali for why the singleInstance host cannot. It must keep
# the DEFAULT launch mode, so android:launchMode is deliberately absent.
#
# The window MUST be opaque. A translucent proxy lets the singleInstance host
# resume while the proxy is still alive, so the host's onPostResume (where the
# parked Uri is drained) ran ~400ms BEFORE the picker returned, saw a null Uri,
# and no further resume ever came. Making the proxy opaque forces the host to
# resume strictly after the proxy has parked the Uri and called finish().
# ScriptPicker is the same proxy for the execute dialog's SAF mode: it opens
# the picker itself and reads the chosen document before it finishes. Same
# launch-mode and opaque-window rules as ModulePicker.
PICKER_ACTIVITY = '''    <activity
        android:name="org.vekendian.nexus.ModulePicker"
        android:excludeFromRecents="true"
        android:exported="false"
        android:theme="@style/FixTheme" />
    <activity
        android:name="org.vekendian.nexus.ScriptPicker"
        android:excludeFromRecents="true"
        android:exported="false"
        android:theme="@style/FixTheme" />
'''


def _add_picker_activity(manifest: str) -> str:
    for name in ("ModulePicker", "ScriptPicker"):
        if name in manifest:
            raise PatchError(f"manifest already declares {name} (already patched?)")
    close = manifest.rindex("</application>")
    return manifest[:close] + PICKER_ACTIVITY + manifest[close:]


# Fleet discovery: every fleet APK (primary + workers, same signing key)
# exports a provider under a signature-level permission so sibling
# instances can find each other's Nexus Link without shared storage.
# The authority is per-package, so each instance answers for itself.
FLEET_PERMISSION = "org.vekendian.nexus.FLEET"


def _add_fleet(manifest: str, new_pkg: str) -> str:
    if "FleetProvider" in manifest:
        raise PatchError("manifest already declares FleetProvider (already patched?)")
    permission = (
        f'<permission android:name="{FLEET_PERMISSION}" '
        'android:protectionLevel="signature" />\n')
    manifest, cnt = re.subn(
        r'<application\b', permission + '<application', manifest, count=1)
    if cnt != 1:
        raise PatchError(f"manifest <application> matched {cnt}x (expected 1x)")
    provider = (
        f'    <provider android:name="org.vekendian.nexus.fleet.FleetProvider" '
        f'android:authorities="{new_pkg}.fleet" android:exported="true" '
        f'android:permission="{FLEET_PERMISSION}" />\n')
    close = manifest.rindex("</application>")
    return manifest[:close] + provider + manifest[close:]


def set_app_name(strings: str, label: str = "Nexus") -> str:
    if APP_NAME_OLD not in strings:
        raise PatchError("strings.xml app_name entry not found")
    from xml.sax.saxutils import escape as _xml_escape
    new = f'<string name="app_name">{_xml_escape(label)}</string>'
    return strings.replace(APP_NAME_OLD, new, 1)


def set_yml_version(yml: str) -> str:
    yml, c1 = re.subn(r"(?m)^  versionCode: .*$",
                      f"  versionCode: '{NEW_VERSION_CODE}'", yml)
    yml, c2 = re.subn(r"(?m)^  versionName: .*$",
                      f"  versionName: {NEW_VERSION_NAME}", yml)
    if c1 != 1 or c2 != 1:
        raise PatchError(f"apktool.yml versionInfo lines not found (code={c1}, name={c2})")
    return yml


def rebrand(tree: Path, package: str = PKG_NEW,
            label: str = "Nexus") -> None:
    """<declared package> -> org.vekendian.nexus, label -> Nexus, version -> 1.1.0/2.

    The source package is read from the tree: GameGuardian randomizes it per
    build, so a literal here would only work on the release it came from.
    """
    old_pkg = detect_package(tree)
    if old_pkg == package:
        raise PatchError(f"tree is already rebranded to {package}")
    new_path = package.replace(".", "/")
    smali_new = f"L{new_path}/"
    descriptor_new = f'"L{new_path};"' 
    old_path = old_pkg.replace(".", "/")
    moved = 0
    for root in smali_roots(tree):
        src = root / old_path
        if not src.is_dir():
            continue
        dst = root / new_path
        if dst.exists():
            raise PatchError(f"{dst} already exists — tree may be rebranded")
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.move(str(src), str(dst))
        moved += 1
        try:
            src.parent.rmdir()  # prune the now-empty parent
        except OSError:
            pass
    if moved == 0:
        raise PatchError(f"smali/{old_path} not found in any smali root")
    if replace_in_smali(tree, f"L{old_path}/", smali_new) == 0:
        raise PatchError(
            f"no smali file contained L{old_path}/ after the move")
    # The descriptor literal is a separate token; see the note at the top.
    # Rewriting it is required for correctness (i.smali's <clinit> length
    # arithmetic) and the count is reported so a GG release that drops the
    # literal is noticed.
    replace_in_smali(tree, f'"L{old_path};"', descriptor_new)
    write(tree, "AndroidManifest.xml",
          transform_manifest_identity(
              read(tree, "AndroidManifest.xml"), old_pkg, package, label))
    strings = tree / "res/values/strings.xml"
    if strings.is_file():
        txt = strings.read_text(encoding="utf-8")
        txt = set_app_name(txt, label)
        txt = set_display_version(txt)
        write(tree, "res/values/strings.xml", txt)
    yml = tree / "apktool.yml"
    if yml.is_file():
        write(tree, "apktool.yml", set_yml_version(yml.read_text(encoding="utf-8")))

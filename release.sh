#!/usr/bin/env bash
# Manual release pipeline: fetch official GG, patch, build, verify, publish.
#
#   bash release.sh fetch     # download + verify + decode + preflight
#   bash release.sh build     # apply + postflight + engine check + tests + APK
#   bash release.sh verify    # artifact gates (cheap, rerun any time)
#   bash release.sh publish   # explicit draft upload to GitHub -- never implicit
#   bash release.sh all       # fetch, build, verify
#
# Options:
#   --gg-apk <path>       use an already-downloaded GG APK (still must match
#                         the pinned sha256 unless --allow-unpinned-gg)
#   --allow-unpinned-gg   accept a different APK (porting to a new GG release)
#   --work <dir>          work dir (default build/release, gitignored)
#   --skip-tests          skip pytest in the build stage
#   --install             adb install -r the verified APK
#   --dry-run             print commands, change nothing
#
# Environment: NEXUS_PYTHON, NEXUS_TEST_PYTHON, NEXUS_AAPT, NEXUS_KEYSTORE,
# NEXUS_KEYALIAS, NEXUS_KEYPASS, NEXUS_APKTOOL, NEXUS_PROFILE, NEXUS_REPO,
# NEXUS_GH.

set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT"

WORK="${NEXUS_RELEASE_WORK:-$ROOT/build/release}"
PY="${NEXUS_PYTHON:-python3}"
if [ -z "${NEXUS_TEST_PYTHON:-}" ] && [ -x /data/data/com.termux/files/usr/bin/python ]; then
    TEST_PY=/data/data/com.termux/files/usr/bin/python
else
    TEST_PY="${NEXUS_TEST_PYTHON:-$PY}"
fi
AAPT="${NEXUS_AAPT:-aapt2}"
APKTOOL="${NEXUS_APKTOOL:-$ROOT/tools/apktool-2.8.1.jar}"
KEYSTORE="${NEXUS_KEYSTORE:-/root/.android/debug.keystore}"
KEYALIAS="${NEXUS_KEYALIAS:-androiddebugkey}"
KEYPASS="${NEXUS_KEYPASS:-android}"
REPO="${NEXUS_REPO:-vekendian/nexus}"
PROFILE="${NEXUS_PROFILE:-}"
if [ -z "${NEXUS_GH:-}" ] && [ -x /data/data/com.termux/files/usr/bin/gh ]; then
    GH=/data/data/com.termux/files/usr/bin/gh
else
    GH="${NEXUS_GH:-gh}"
fi

# The certificate v1.0.0 was published with. Upgrades only keep working while
# this matches; a different key must be a deliberate new release note, not a
# silent accident of which HOME the shell had.
EXPECTED_CERT_SHA256="A0:A1:AF:66:5F:D6:14:8F:DF:C6:6D:98:69:7F:C7:D5:16:E1:C2:28:5D:80:E1:ED:42:43:1F:F3:D7:B8:45:25"

UA="Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Mobile Safari/537.36"

STAGE=""
GG_APK=""
ALLOW_UNPINNED=0
SKIP_TESTS=0
DO_INSTALL=0
DRY_RUN=0

usage() {
    sed -n '2,25p' "$0" | sed 's/^# \{0,1\}//'
    exit "${1:-0}"
}

die() { echo "error: $*" >&2; exit 1; }

run() {
    if [ "$DRY_RUN" = 1 ]; then
        printf '[dry-run]'; printf ' %q' "$@"; echo
        return 0
    fi
    "$@"
}

need() {
    command -v "$1" >/dev/null || die "$1 not found (required for this stage)"
}

while [ $# -gt 0 ]; do
    case "$1" in
        fetch|build|verify|publish|all) STAGE="$1"; shift ;;
        --gg-apk) GG_APK="${2:?--gg-apk needs a value}"; shift 2 ;;
        --allow-unpinned-gg) ALLOW_UNPINNED=1; shift ;;
        --work) WORK="${2:?--work needs a value}"; shift 2 ;;
        --skip-tests) SKIP_TESTS=1; shift ;;
        --install) DO_INSTALL=1; shift ;;
        --dry-run) DRY_RUN=1; shift ;;
        -h|--help) usage 0 ;;
        *) echo "unknown argument: $1" >&2; usage 1 ;;
    esac
done

[ -n "$STAGE" ] || usage 1

resolve_profile() {
    if [ -n "$PROFILE" ]; then
        if [ -f "$PROFILE" ]; then return; fi
        if [ -f "$ROOT/profiles/$PROFILE" ]; then PROFILE="$ROOT/profiles/$PROFILE"; return; fi
        if [ -f "$ROOT/profiles/gg-$PROFILE.json" ]; then PROFILE="$ROOT/profiles/gg-$PROFILE.json"; return; fi
        die "profile not found: $PROFILE"
    fi
    local profiles=("$ROOT"/profiles/gg-*.json)
    [ -e "${profiles[0]}" ] || die "no profiles/gg-*.json in $ROOT"
    PROFILE="$(printf '%s\n' "${profiles[@]}" | sort -V | tail -1)"
}

profile_field() {
    "$PY" -c 'import json,sys; print(json.load(open(sys.argv[1]))[sys.argv[2]])' \
        "$PROFILE" "$1"
}

version_name() {
    "$PY" -c 'from nexus.manifest import NEW_VERSION_NAME; print(NEW_VERSION_NAME)'
}

version_code() {
    "$PY" -c 'from nexus.manifest import NEW_VERSION_CODE; print(NEW_VERSION_CODE)'
}

ARTIFACT_NAME() { echo "Nexus-v$(version_name).apk"; }

download_gg() {
    local url="$1" dest="$2"
    local cookies="$WORK/cookies.txt" page1="$WORK/download.html" page2="$WORK/confirm.html"
    local confirm start
    need curl
    mkdir -p "$WORK"
    if [ "$DRY_RUN" = 1 ]; then
        echo "[dry-run] curl $url -> $dest (3-step CSRF flow)"
        return 0
    fi
    echo "==> downloading the official GG APK (guest quota: 2/day; cached after this)"
    curl -sSL --max-time 120 --fail -A "$UA" \
        -H 'Accept-Language: en-US,en;q=0.9' \
        -c "$cookies" -b "$cookies" "$url" -o "$page1" \
        || die "download page request failed"
    confirm="$("$PY" -m nexus.release confirm "$page1")" \
        || die "could not find the download confirm link"
    curl -sSL --max-time 120 --fail -A "$UA" \
        -H 'Accept-Language: en-US,en;q=0.9' \
        -c "$cookies" -b "$cookies" -e "$url" "$confirm" -o "$page2" \
        || die "confirm request failed"
    start="$("$PY" -m nexus.release start "$page2")" \
        || die "could not find the final download link"
    curl -sSL --max-time 600 --fail -A "$UA" \
        -H 'Accept-Language: en-US,en;q=0.9' \
        -c "$cookies" -b "$cookies" -e "$url" "$start" -o "$dest" \
        || die "APK download failed"
    echo "downloaded: $dest"
}

stage_fetch() {
    resolve_profile
    local gg_release url sha size apk decode
    gg_release="$(profile_field gg_release)"
    read -r url sha size < <("$PY" -c '
import json, sys
d = json.load(open(sys.argv[1])).get("download")
if not d:
    sys.exit(0)
print(d["url"], d["sha256"], d["size"])' "$PROFILE") || true

    apk="$WORK/gg-$gg_release.apk"
    mkdir -p "$WORK"

    if [ -n "$GG_APK" ]; then
        [ -f "$GG_APK" ] || die "no such file: $GG_APK"
        if [ ! -f "$apk" ] || ! cmp -s "$GG_APK" "$apk"; then
            run cp "$GG_APK" "$apk"
        fi
    elif [ ! -f "$apk" ]; then
        [ -n "$url" ] || die "profile $PROFILE has no download block; pass --gg-apk"
        download_gg "$url" "$apk"
    else
        echo "==> using cached $apk"
    fi

    if [ "$ALLOW_UNPINNED" = 1 ]; then
        echo "warning: --allow-unpinned-gg: skipping the pinned sha256/size check"
        [ -s "$apk" ] || die "APK is empty: $apk"
    else
        [ -n "$sha" ] || die "profile $PROFILE has no pinned sha256; pass --allow-unpinned-gg"
        if [ "$DRY_RUN" = 1 ]; then
            run "$PY" -m nexus.release verify "$apk" "$sha" "$size"
        elif ! "$PY" -m nexus.release verify "$apk" "$sha" "$size"; then
            [ -z "$GG_APK" ] || die "--gg-apk does not match the pinned sha256"
            echo "==> cached APK is corrupt or truncated; downloading again"
            rm -f "$apk"
            download_gg "$url" "$apk"
            "$PY" -m nexus.release verify "$apk" "$sha" "$size" \
                || die "the downloaded APK still does not match the pin"
        fi
    fi

    decode="$WORK/gg-$gg_release-src"
    if [ ! -f "$decode/apktool.yml" ]; then
        need java
        rm -rf "$decode"
        run java -jar "$APKTOOL" d -f "$apk" -o "$decode"
    else
        echo "==> using decoded tree $decode"
    fi
    [ "$DRY_RUN" = 1 ] && return 0

    local found
    found="$("$PY" -c 'import sys; from pathlib import Path; from nexus.tree import detect_version; print(detect_version(Path(sys.argv[1])))' "$decode")"
    [ "$found" = "$gg_release" ] || die "tree says GG $found, profile pins $gg_release"
    "$PY" nexus.py check --src "$decode"
}

stage_build() {
    resolve_profile
    local gg_release decode patched version apk
    gg_release="$(profile_field gg_release)"
    decode="$WORK/gg-$gg_release-src"
    patched="$WORK/patched"
    version="$(version_name)"
    apk="$WORK/$(ARTIFACT_NAME)"

    [ "$DRY_RUN" = 1 ] || [ -d "$decode" ] || die "no decoded tree at $decode — run: bash release.sh fetch"
    need java

    # Engine outputs are copied into the patched tree, so settle them BEFORE
    # apply. The committed smali is generated by d8+baksmali and is not
    # byte-identical across toolchains; when it differs from this toolchain's
    # output, regenerate from source rather than shipping unverified smali.
    case "${NEXUS_ENGINE:-auto}" in
        skip)
            echo "warning: NEXUS_ENGINE=skip: engines are used as committed" ;;
        regen)
            run bash build-engine.sh ;;
        check)
            run bash build-engine.sh --check ;;
        auto)
            if [ "$DRY_RUN" = 1 ]; then
                run bash build-engine.sh --check
            elif bash build-engine.sh --check; then
                :
            else
                echo "==> committed engine output differs from this toolchain;"
                echo "    regenerating from resources/java (artifact still built from source)"
                bash build-engine.sh
                git status --short resources/ | sed -n '1,12p'
            fi ;;
        *) die "NEXUS_ENGINE must be auto, check, regen or skip" ;;
    esac

    run "$PY" nexus.py apply --src "$decode" --out "$patched" --force
    run "$PY" nexus.py --src "$patched" check

    if git rev-parse -q --verify "refs/tags/v$version" >/dev/null; then
        die "tag v$version already exists — bump NEW_VERSION_NAME/CODE first"
    fi
    [ -f "$KEYSTORE" ] || die "keystore not found: $KEYSTORE"

    if [ "$SKIP_TESTS" = 0 ]; then
        need "$TEST_PY"
        run "$TEST_PY" -m pytest -q tests
    else
        echo "warning: --skip-tests: the test gate is off"
    fi
    run env NEXUS_APKTOOL="$APKTOOL" NEXUS_AAPT="$AAPT" \
        NEXUS_KEYSTORE="$KEYSTORE" NEXUS_KEYALIAS="$KEYALIAS" \
        NEXUS_KEYPASS="$KEYPASS" \
        bash build.sh --src "$patched" --out "$apk"
}

stage_verify() {
    resolve_profile
    local version code apk cert badging
    version="$(version_name)"
    code="$(version_code)"
    apk="$WORK/$(ARTIFACT_NAME)"
    [ "$DRY_RUN" = 1 ] || [ -f "$apk" ] || die "no APK at $apk — run: bash release.sh build"

    if [ "$DRY_RUN" = 1 ]; then
        echo "[dry-run] apksigner verify --print-certs $apk (expect $EXPECTED_CERT_SHA256)"
        echo "[dry-run] aapt2 dump badging $apk (expect org.vekendian.nexus $version/$code)"
        echo "[dry-run] unzip -l $apk (expect arm64-v8a + x86_64 libnexusdis.so)"
        echo "[dry-run] sha256sum -> $apk.sha256"
        [ "$DO_INSTALL" = 1 ] && echo "[dry-run] adb install -r $apk"
        return 0
    fi

    need apksigner
    "$AAPT" version >/dev/null 2>&1 || die "aapt2 not runnable: $AAPT (set NEXUS_AAPT)"
    need unzip
    need sha256sum

    # Newer build-tools relabel/reformat the --print-certs lines, so parse
    # any SHA-256 digest/fingerprint line instead of one exact label; the
    # comparison against the expected cert below is the real gate.
    cert_output="$(apksigner verify --print-certs "$apk" 2>&1)" \
        || die "apksigner could not verify $apk"
    cert="$(printf '%s\n' "$cert_output" \
        | sed -n '/SHA-256/{s/.*SHA-256[^:]*: *//p}' | head -1 \
        | tr -d ': ' | tr 'a-f' 'A-F')"
    [ -n "$cert" ] || { printf '%s\n' "$cert_output" >&2; die "could not read the signing certificate"; }
    [ "$cert" = "${EXPECTED_CERT_SHA256//:/}" ] || die "APK is signed by $cert, not the v1.0.0 key — upgrades would fail; rebuild with NEXUS_KEYSTORE=$KEYSTORE"
    echo "==> signature: v1.0.0 key ($cert)"

    badging="$("$AAPT" dump badging "$apk")"
    echo "$badging" | grep -q "^package: name='org.vekendian.nexus' versionCode='$code' versionName='$version'" \
        || die "badging is not org.vekendian.nexus $version/$code"
    echo "==> package: org.vekendian.nexus $version ($code)"

    listing="$(unzip -l "$apk")"
    for abi in arm64-v8a x86_64; do
        grep -q "lib/$abi/libnexusdis.so" <<< "$listing" \
            || die "APK is missing lib/$abi/libnexusdis.so"
    done
    echo "==> native: arm64-v8a + x86_64"

    ( cd "$(dirname "$apk")" && sha256sum "$(basename "$apk")" > "$(basename "$apk").sha256" )
    echo "==> sha256: $(cut -d' ' -f1 "$apk.sha256")"

    if [ "$DO_INSTALL" = 1 ]; then
        need adb
        run adb install -r "$apk"
    fi
}

stage_publish() {
    local version apk notes upload_dir rc
    version="$(version_name)"
    apk="$WORK/$(ARTIFACT_NAME)"
    notes="$ROOT/docs/release-notes/v$version.md"

    command -v "$GH" >/dev/null || die "gh not found (set NEXUS_GH)"
    [ "$DRY_RUN" = 1 ] || [ -f "$apk" ] || die "no APK at $apk — run build and verify first"
    [ "$DRY_RUN" = 1 ] || [ -f "$apk.sha256" ] || die "no checksum at $apk.sha256 — run: bash release.sh verify"
    [ "$DRY_RUN" = 1 ] || [ -f "$notes" ] || die "no release notes at $notes"
    if [ "$DRY_RUN" = 0 ]; then
        git diff --quiet && git diff --cached --quiet \
            || echo "warning: working tree is dirty; publishing the built artifact anyway"
        if "$GH" release view "v$version" --repo "$REPO" >/dev/null 2>&1; then
            die "release v$version already exists on $REPO"
        fi
    fi

    if [ "$DRY_RUN" = 1 ]; then
        run "$GH" release create "v$version" --repo "$REPO" \
            --title "Nexus v$version" --notes-file "$notes" --draft \
            "$apk" "$apk.sha256"
        return 0
    fi

    # gh reads '#' in an attachment path as a label separator, and a checkout
    # path may well contain one — uploading "$apk" straight from $WORK then
    # fails with "read <dir before #>: is a directory". Stage the assets in a
    # path without '#' first.
    upload_dir="$(mktemp -d "${TMPDIR:-/tmp}/nexus-publish.XXXXXX")"
    cp "$apk" "$apk.sha256" "$upload_dir/"

    if "$GH" release create "v$version" --repo "$REPO" \
        --title "Nexus v$version" --notes-file "$notes" --draft \
        "$upload_dir/$(basename "$apk")" "$upload_dir/$(basename "$apk").sha256"; then
        rc=0
    else
        rc=$?
    fi
    rm -rf "$upload_dir"
    [ "$rc" = 0 ] || exit "$rc"

    echo
    echo "Draft created. Inspect it, then publish with:"
    echo "  \"$GH\" release edit v$version --repo $REPO --draft=false"
}

case "$STAGE" in
    fetch)   stage_fetch ;;
    build)   stage_build ;;
    verify)  stage_verify ;;
    publish) stage_publish ;;
    all)     stage_fetch; stage_build; stage_verify ;;
esac

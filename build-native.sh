#!/usr/bin/env bash
# Build the Nexus pwatch sidecar (native/pwatch.c): perf-event hardware
# watchpoints streaming JSON lines for WatchHost.
#
#   bash build-native.sh            -> build/native/pwatch-arm64 (+ host copy)
#   bash build-native.sh --check    -> compile only, smoke-test usage exit
#
# Compiler resolution, in order:
#   $NEXUS_NATIVE_CC            explicit compiler command
#   $ANDROID_NDK_HOME/toolchains/llvm/prebuilt/*/bin/aarch64-linux-android34-clang
#   aarch64-linux-android34-clang on PATH
#   cc                          host-arch fallback (smoke builds only —
#                               the output will not run on a phone)
#
# The output is a static-as-possible sidecar executable, NOT a shared
# library: WatchHost launches it as its own process (as root on device).
# Install location on device is filesDir/native/pwatch — see the plan
# §5.2 spikes for the SELinux/exec constraints that gate shipping it.
set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT"
CHECK_ONLY=0
[ "${1:-}" = "--check" ] && CHECK_ONLY=1

# ------------------------------------------------------------- --disasm ---
# Build libnexusdis.so (Capstone-backed x86_64 disassembler for
# X86Disasm). Capstone is fetched once (pinned release + sha256) into the
# gitignored build/ cache; the built library is installed into
# resources/native-lib/arm64-v8a/ where the patcher copies it into the
# patched tree's lib/ folder.
if [ "${1:-}" = "--disasm" ]; then
    CS_VERSION="5.0.6"
    CS_SHA256="240ebc834c51aae41ca9215d3190cc372fd132b9c5c8aa2d5f19ca0c325e28f9"
    CS_DIR="$ROOT/build/capstone-$CS_VERSION"
    if [ ! -d "$CS_DIR" ]; then
        mkdir -p "$ROOT/build"
        curl -fsSL -o "$ROOT/build/capstone-$CS_VERSION.tar.gz" \
            "https://github.com/capstone-engine/capstone/archive/refs/tags/$CS_VERSION.tar.gz" \
            || { echo "capstone download failed" >&2; exit 1; }
        echo "$CS_SHA256  $ROOT/build/capstone-$CS_VERSION.tar.gz" | sha256sum -c - >/dev/null \
            || { echo "capstone sha256 mismatch" >&2; exit 1; }
        tar xzf "$ROOT/build/capstone-$CS_VERSION.tar.gz" -C "$ROOT/build"
    fi
    CS_SOURCES="$CS_DIR/cs.c $CS_DIR/MCInst.c $CS_DIR/MCInstrDesc.c $CS_DIR/MCRegisterInfo.c $CS_DIR/Mapping.c $CS_DIR/SStream.c $CS_DIR/utils.c $CS_DIR/arch/X86/*.c $CS_DIR/arch/AArch64/*.c"
    CS_FLAGS="-O2 -fPIC -shared -DCAPSTONE_HAS_X86 -DCAPSTONE_HAS_ARM64 -DCAPSTONE_USE_SYS_DYN_MEM -I$CS_DIR/include -I$CS_DIR"
    mkdir -p "$ROOT/build/native"
    NDK_CLANG=""
    for cand in "${ANDROID_NDK_HOME:-}"/toolchains/llvm/prebuilt/*/bin/aarch64-linux-android34-clang \
                "$HOME"/Android/Sdk/ndk/*/toolchains/llvm/prebuilt/*/bin/aarch64-linux-android34-clang; do
        [ -x "$cand" ] && NDK_CLANG="$cand" && break
    done
    NDK_BIN="$(dirname "${NDK_CLANG:-}")"
    if [ -n "$NDK_CLANG" ]; then
        for abi_clang in "$NDK_CLANG" "$NDK_BIN/x86_64-linux-android34-clang"; do
            [ -x "$abi_clang" ] || continue
            abi_name="$(basename "$abi_clang" | sed 's/-linux-android34-clang//')"
            case "$abi_name" in
                aarch64) abi_dir="arm64-v8a" ;;
                x86_64)  abi_dir="x86_64" ;;
                *) continue ;;
            esac
            echo "==> $abi_clang ($abi_dir)"
            # shellcheck disable=SC2086
            "$abi_clang" $CS_FLAGS -Wl,-z,max-page-size=16384 -s \
                -o "$ROOT/build/native/libnexusdis-$abi_dir.so" \
                $CS_SOURCES "$ROOT/native/nexusdis_jni.c"
            mkdir -p "$ROOT/resources/native-lib/$abi_dir"
            cp "$ROOT/build/native/libnexusdis-$abi_dir.so" \
               "$ROOT/resources/native-lib/$abi_dir/libnexusdis.so"
            echo "installed: resources/native-lib/$abi_dir/libnexusdis.so"
        done
    else
        echo "==> no NDK clang found; host-arch smoke build only" >&2
        JAVA_HOME_DIRS="$(dirname "$(dirname "$(command -v javac)")")"
        # shellcheck disable=SC2086
        cc $CS_FLAGS -I"$JAVA_HOME_DIRS/include" -I"$JAVA_HOME_DIRS/include/linux" \
            -o "$ROOT/build/native/libnexusdis-host.so" \
            $CS_SOURCES "$ROOT/native/nexusdis_jni.c"
        echo "built (host only, not installed): build/native/libnexusdis-host.so"
    fi
    exit 0
fi

CC="${NEXUS_NATIVE_CC:-}"
TARGET_DESC="host fallback"
if [ -z "$CC" ] && [ -n "${ANDROID_NDK_HOME:-}" ]; then
    for cand in "$ANDROID_NDK_HOME"/toolchains/llvm/prebuilt/*/bin/aarch64-linux-android34-clang \
                "$ANDROID_NDK_HOME"/toolchains/llvm/prebuilt/*/bin/aarch64-linux-android-clang; do
        [ -x "$cand" ] && CC="$cand" && TARGET_DESC="$cand" && break
    done
fi
if [ -z "$CC" ] && command -v aarch64-linux-android34-clang >/dev/null 2>&1; then
    CC="aarch64-linux-android34-clang"; TARGET_DESC="$CC"
fi
if [ -z "$CC" ]; then
    CC="cc"; TARGET_DESC="cc (host arch — smoke build only)"
fi

OUT_DIR="$ROOT/build/native"
mkdir -p "$OUT_DIR"
OUT="$OUT_DIR/pwatch-arm64"
[ "$CHECK_ONLY" = 1 ] && OUT="$OUT_DIR/pwatch-check"

echo "==> $TARGET_DESC"
# shellcheck disable=SC2086
"$CC" -O2 -Wall -Wextra -pthread -static -o "$OUT" native/pwatch.c 2>&1 || \
    "$CC" -O2 -Wall -Wextra -pthread -o "$OUT" native/pwatch.c

if [ "$CHECK_ONLY" = 1 ]; then
    set +e
    "$OUT" >/dev/null 2>&1
    code=$?
    set -e
    if [ "$code" != "2" ]; then
        echo "check FAILED: usage exit $code (expected 2)"; exit 1
    fi
    echo "check ok: compiles, usage exit 2"
    exit 0
fi

echo "built: $OUT"
file "$OUT" 2>/dev/null || true

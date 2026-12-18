package org.vekendian.nexus.disasm;

/**
 * x86-64 disassembly via the bundled Capstone-based sidecar library
 * ({@code libnexusdis.so}, built by {@code build-native.sh --disasm}).
 *
 * <p>GG's own disassembler (android.ext.m / android.ext.n) is ARM and
 * Thumb only; this is the x86_64 counterpart with the same shape:
 * one instruction in (bytes + address), mnemonic text out. Loading is
 * guarded — an ABI with no library (or a failed load) makes every call
 * return null, and callers surface "unavailable" instead of crashing.
 *
 * <p>Two entry forms mirror the Lua surface: {@link #disasmInt} for the
 * classic 32-bit opcode int (first 4 bytes, little-endian — matches the
 * HexConverter/editor values), and {@link #disasmHex} for hex strings of
 * up to 15 bytes (a full x86 instruction never fits in the int form).
 */
public final class X86Disasm {

    private static final boolean AVAILABLE = load();

    private X86Disasm() {
    }

    private static boolean load() {
        try {
            System.loadLibrary("nexusdis");
            return true;
        } catch (Throwable ignored) {
        }
        // Fallback for installs where the linker cannot map the library
        // straight from the APK (extractNativeLibs=false needs stored +
        // page-aligned entries; ours may arrive deflated): unpack our own
        // copy from the APK into filesDir and load it by path, the same
        // pattern ModuleLoader uses for the registry dex asset.
        try {
            if (extractFromApk()) {
                return true;
            }
        } catch (Throwable ignored) {
        }
        // Test/emulator hook: an explicit path (also the fallback if the
        // APK-delivered library cannot be loaded by name on some device).
        try {
            String path = System.getProperty("nexus.disasm.lib");
            if (path != null && path.length() > 0) {
                System.load(path);
                return true;
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    private static boolean extractFromApk() throws Exception {
        android.content.Context context = null;
        try {
            Class<?> activityThread = Class.forName("android.app.ActivityThread");
            Object app = activityThread.getMethod("currentApplication").invoke(null);
            context = (android.content.Context) app;
        } catch (Throwable ignored) {
        }
        if (context == null) {
            return false;
        }
        String abi = android.os.Build.SUPPORTED_ABIS.length > 0
                ? android.os.Build.SUPPORTED_ABIS[0] : null;
        if (abi == null) {
            return false;
        }
        String entry = "lib/" + abi + "/libnexusdis.so";
        java.util.zip.ZipFile zip = new java.util.zip.ZipFile(
                context.getApplicationInfo().sourceDir);
        try {
            java.util.zip.ZipEntry found = zip.getEntry(entry);
            if (found == null) {
                return false;
            }
            java.io.File dir = new java.io.File(context.getFilesDir(), "native");
            dir.mkdirs();
            java.io.File out = new java.io.File(dir, "libnexusdis.so");
            if (out.isFile() && out.length() == found.getSize()) {
                System.load(out.getAbsolutePath());
                return true;
            }
            java.io.InputStream in = zip.getInputStream(found);
            java.io.FileOutputStream fos = new java.io.FileOutputStream(out);
            try {
                byte[] buf = new byte[65536];
                int read;
                while ((read = in.read(buf)) > 0) {
                    fos.write(buf, 0, read);
                }
            } finally {
                fos.close();
                in.close();
            }
            System.load(out.getAbsolutePath());
            return true;
        } finally {
            zip.close();
        }
    }

    public static boolean available() {
        return AVAILABLE;
    }

    /** Disassemble the first instruction in {@code code} at {@code address}. */
    public static String disasm(long address, byte[] code) {
        if (!AVAILABLE || code == null || code.length == 0) {
            return null;
        }
        try {
            String result = nativeDisasm(address, code);
            return result == null || result.length() == 0 ? null
                    : toDisplayCase(result);
        } catch (Throwable t) {
            return null;
        }
    }

    /**
     * GG's ARM disassembly reads uppercase ({@code MOV X0, #1}); match
     * it: uppercase the Capstone text, except the {@code x} of a
     * {@code 0x} hex prefix, which stays lowercase.
     */
    static String toDisplayCase(String text) {
        StringBuilder out = new StringBuilder(text.length());
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == 'x' && i > 0 && text.charAt(i - 1) == '0') {
                out.append(c);
            } else {
                out.append(Character.toUpperCase(c));
            }
        }
        return out.toString();
    }

    /**
     * The Value Format ("x86_64 opcodes") form: a stored 64-bit value is
     * the instruction bytes, little-endian, up to the full 8 bytes (an
     * x86 instruction is at most 15 bytes, and GG values cap at 8).
     */
    public static String disasmLong(long address, long value) {
        byte[] code = new byte[8];
        for (int i = 0; i < 8; i++) {
            code[i] = (byte) (value >>> (8 * i));
        }
        return disasm(address, code);
    }

    /** The gg.disasm integer form: low 4 bytes, little-endian. */
    public static String disasmInt(long address, int opcode) {
        byte[] code = new byte[] {
                (byte) opcode, (byte) (opcode >>> 8),
                (byte) (opcode >>> 16), (byte) (opcode >>> 24)};
        return disasm(address, code);
    }

    /** The hex-string form: 1–15 bytes as hex (spaces ignored). */
    public static String disasmHex(long address, String hex) {
        byte[] code = parseHex(hex);
        return code == null ? null : disasm(address, code);
    }

    static byte[] parseHex(String hex) {
        if (hex == null) {
            return null;
        }
        StringBuilder clean = new StringBuilder(hex.length());
        for (int i = 0; i < hex.length(); i++) {
            char c = hex.charAt(i);
            if (c != ' ' && c != '\t' && c != '\n') {
                clean.append(c);
            }
        }
        String s = clean.toString();
        if (s.length() == 0 || (s.length() & 1) != 0 || s.length() > 30) {
            return null;
        }
        byte[] out = new byte[s.length() / 2];
        for (int i = 0; i < out.length; i++) {
            int hi = Character.digit(s.charAt(i * 2), 16);
            int lo = Character.digit(s.charAt(i * 2 + 1), 16);
            if (hi < 0 || lo < 0) {
                return null;
            }
            out[i] = (byte) ((hi << 4) | lo);
        }
        return out;
    }

    private static native String nativeDisasm(long address, byte[] code);
}

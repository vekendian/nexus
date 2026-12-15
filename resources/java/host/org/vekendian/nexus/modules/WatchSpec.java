package org.vekendian.nexus.modules;

import java.util.Locale;

/**
 * Strict parser and validator for pwatch watchpoint specs.
 *
 * <p>Kept free of Android imports so it can be compiled and driven directly by
 * the unit tests, like {@link PermRules}. The Lua spec ({@code
 * nexus.watch.set}), the {@code /v1/watch} key=value body and
 * {@link WatchHost#create} all validate through this class so a malformed
 * address or option is rejected with a specific message instead of silently
 * becoming address 0.
 */
public final class WatchSpec {

    public static final String DEFAULT_MODE = "sampled";
    private static final String ADDRESS_HINT =
            " (expected 0xHEX or module+0xHEX)";

    /** Parsed and normalized values from one watch spec. */
    public static final class Parsed {
        public final long address;
        public final String module;
        public final long offset;
        public final String type;
        public final int len;
        public final boolean backtrace;
        public final String mode;

        Parsed(long address, String module, long offset, String type,
               int len, boolean backtrace, String mode) {
            this.address = address;
            this.module = module;
            this.offset = offset;
            this.type = type;
            this.len = len;
            this.backtrace = backtrace;
            this.mode = mode;
        }
    }

    private WatchSpec() {
    }

    /**
     * Parse the Lua spec form:
     * {@code "<type><len>:<0xaddr|module+0xoff>[;bt=1][;mode=count|sampled|full]"}.
     */
    public static Parsed parse(String text) {
        String specText = text == null ? "" : text.trim();
        if (specText.length() == 0) {
            throw new IllegalArgumentException("bad watch spec: " + specText);
        }
        String core = specText;
        boolean backtrace = false;
        String mode = DEFAULT_MODE;
        int semi = specText.indexOf(';');
        if (semi >= 0) {
            core = specText.substring(0, semi).trim();
            for (String part : specText.substring(semi + 1).split(";")) {
                String trimmed = part.trim();
                if (trimmed.length() == 0) {
                    continue;
                }
                if (trimmed.startsWith("bt=")) {
                    String value = trimmed.substring(3).trim();
                    if ("1".equals(value) || "true".equals(value)) {
                        backtrace = true;
                    } else if ("0".equals(value) || "false".equals(value)) {
                        backtrace = false;
                    } else {
                        throw new IllegalArgumentException(
                                "bad watch option: " + trimmed);
                    }
                } else if (trimmed.startsWith("mode=")) {
                    mode = trimmed.substring(5).trim();
                } else {
                    throw new IllegalArgumentException(
                            "bad watch option: " + trimmed);
                }
            }
        }
        int colon = core.indexOf(':');
        if (colon <= 0) {
            throw new IllegalArgumentException("bad watch spec: " + specText);
        }
        String typePart = core.substring(0, colon).trim();
        String target = core.substring(colon + 1).trim();
        String type = typePart;
        int len = 4;
        if (typePart.length() > 0) {
            char last = typePart.charAt(typePart.length() - 1);
            if (last >= '0' && last <= '9') {
                len = last - '0';
                type = typePart.substring(0, typePart.length() - 1).trim();
            }
        }
        String normalizedType = validateType(type);
        int effectiveLen = validateLen(len, normalizedType);
        String normalizedMode = validateMode(mode);
        long address = 0L;
        String module = "";
        long offset = 0L;
        int plus = target.lastIndexOf('+');
        if (plus > 0) {
            module = target.substring(0, plus).trim();
            if (module.length() == 0 || module.indexOf('+') >= 0
                    || module.indexOf(':') >= 0) {
                throw badAddress(target);
            }
            offset = parseHexValue(target.substring(plus + 1).trim(), target,
                    true);
        } else {
            address = parseHexValue(target, target, false);
        }
        return new Parsed(address, module, offset, normalizedType,
                effectiveLen, backtrace, normalizedMode);
    }

    /**
     * Parse the key=value field shape used by {@code POST /v1/watch}.
     * Missing address is only acceptable when a module and offset are given.
     */
    public static Parsed parseFields(String addressText, String moduleText,
                                     String offsetText, String typeText,
                                     String lenText, boolean backtrace,
                                     String modeText) {
        String type = validateType(typeText);
        int effectiveLen = parseLen(lenText, type);
        String mode = validateMode(modeText);
        String module = moduleText == null ? "" : moduleText.trim();
        long address = 0L;
        long offset = 0L;
        if (module.length() == 0) {
            address = parseHexValue(addressText == null ? "" : addressText.trim(),
                    addressText == null ? "" : addressText.trim(), false);
        } else {
            if (module.indexOf('+') >= 0 || module.indexOf(':') >= 0) {
                throw badAddress(module + "+"
                        + (offsetText == null ? "" : offsetText.trim()));
            }
            String offsetRaw = offsetText == null ? "" : offsetText.trim();
            offset = parseHexValue(offsetRaw, offsetRaw, true);
            String addressRaw = addressText == null ? "" : addressText.trim();
            if (addressRaw.length() > 0) {
                address = parseHexValue(addressRaw, addressRaw, true);
            }
        }
        return new Parsed(address, module, offset, type, effectiveLen,
                backtrace, mode);
    }

    public static String validateType(String type) {
        String t = type == null ? "" : type.trim().toLowerCase(Locale.US);
        if (!"r".equals(t) && !"w".equals(t) && !"rw".equals(t)
                && !"x".equals(t)) {
            throw new IllegalArgumentException("bad watch type: " + t);
        }
        return t;
    }

    /** Validate the requested length against 1/2/4/8 and return effective len. */
    public static int validateLen(int len, String type) {
        if (len != 1 && len != 2 && len != 4 && len != 8) {
            throw new IllegalArgumentException("bad watch len: " + len);
        }
        return "x".equals(type) ? 8 : len;
    }

    private static int parseLen(String lenText, String type) {
        String raw = lenText == null ? "" : lenText.trim();
        if (raw.length() == 0) {
            throw new IllegalArgumentException("bad watch len: " + raw);
        }
        int len;
        try {
            len = Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("bad watch len: " + raw);
        }
        return validateLen(len, type);
    }

    public static String validateMode(String mode) {
        if (mode == null) {
            return DEFAULT_MODE;
        }
        String m = mode.trim();
        if (m.length() == 0) {
            return DEFAULT_MODE;
        }
        if (!"count".equals(m) && !"sampled".equals(m)
                && !"full".equals(m)) {
            throw new IllegalArgumentException("bad watch mode: " + m);
        }
        return m;
    }

    /** Validate an already-parsed target coming from {@link WatchHost#create}. */
    public static void validateTarget(long address, String module, long offset) {
        String mod = module == null ? "" : module.trim();
        if (mod.length() == 0) {
            if (address <= 0) {
                throw badAddress("0x" + Long.toHexString(address));
            }
            return;
        }
        if (mod.indexOf('+') >= 0 || mod.indexOf(':') >= 0
                || address < 0 || offset < 0) {
            throw badAddress(mod + "+0x" + Long.toHexString(Math.max(offset, 0L)));
        }
    }

    private static long parseHexValue(String value, String original,
                                      boolean allowZero) {
        String s = value == null ? "" : value.trim();
        if (s.length() < 3 || !(s.startsWith("0x") || s.startsWith("0X"))) {
            throw badAddress(original);
        }
        String digits = s.substring(2);
        for (int i = 0; i < digits.length(); i++) {
            char c = digits.charAt(i);
            if (!((c >= '0' && c <= '9') || (c >= 'a' && c <= 'f')
                    || (c >= 'A' && c <= 'F'))) {
                throw badAddress(original);
            }
        }
        long parsed;
        try {
            parsed = Long.parseLong(digits, 16);
        } catch (NumberFormatException e) {
            throw badAddress(original);
        }
        if (parsed < 0 || (!allowZero && parsed == 0)) {
            throw badAddress(original);
        }
        return parsed;
    }

    static IllegalArgumentException badAddress(String text) {
        return new IllegalArgumentException(
                "bad watch address: " + text + ADDRESS_HINT);
    }
}

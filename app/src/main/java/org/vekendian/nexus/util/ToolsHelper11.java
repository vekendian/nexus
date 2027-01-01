package org.vekendian.nexus.util;

import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

/** Number/text formatting helpers: left padding, upper-case hex and a compact base-64 integer encoding. */
public abstract class ToolsHelper11 {

    private static final ThreadLocal PAD_BUFFER = new ToolsHelper12_2();

    private static final char[] BASE64_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '@', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '_', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    public static Appendable getAppendable(Appendable out, int width, char padChar, String text) {
        try {
            int padCount = width - text.length();
            for (int i = 0; i < padCount; i++) {
                out.append(padChar);
            }
            return out.append(text);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getFill(int width, char padChar, String text) {
        int length = text.length();
        if (length >= width) {
            return text;
        }
        char[] chars = (char[]) PAD_BUFFER.get();
        int padCount = width - length;
        Arrays.fill(chars, 0, padCount, padChar);
        text.getChars(0, length, chars, padCount);
        return new String(chars, 0, width);
    }

    public static Appendable getToHexString(Appendable out, int width, int value) {
        return getAppendable(out, width, '0', Integer.toHexString(value).toUpperCase(Locale.US));
    }

    public static Appendable getToHexString2(Appendable out, int width, long value) {
        return getAppendable(out, width, '0', Long.toHexString(value).toUpperCase(Locale.US));
    }

    public static String getToHexString3(int width, long value) {
        return getFill(width, '0', Long.toHexString(value).toUpperCase(Locale.US));
    }

    public static String getF(String format, Object... args) {
        return Tools.getConfigNumberLocale(format, args);
    }

    public static String getG(int number) {
        char[] chars = new char[7];
        boolean negative = number < 0;
        if (!negative) {
            number = -number;
        }
        char[] digits = BASE64_DIGITS;
        int offset = 6;
        while (number <= -64) {
            chars[offset] = digits[-(number % 64)];
            number /= 64;
            offset--;
        }
        chars[offset] = digits[-number];
        if (negative) {
            offset--;
            chars[offset] = '-';
        }
        return new String(chars, offset, 7 - offset);
    }

    public static String getH(long number) {
        char[] chars = new char[12];
        boolean negative = number < 0;
        if (!negative) {
            number = -number;
        }
        char[] digits = BASE64_DIGITS;
        int offset = 11;
        while (number <= -64) {
            chars[offset] = digits[(int) (-(number % 64))];
            number /= 64;
            offset--;
        }
        chars[offset] = digits[(int) (-number)];
        if (negative) {
            offset--;
            chars[offset] = '-';
        }
        return new String(chars, offset, 12 - offset);
    }

    static class ToolsHelper12_2 extends ThreadLocal {
        ToolsHelper12_2() {
        }

        @Override
        protected char[] initialValue() {
            return new char[16];
        }
    }

}

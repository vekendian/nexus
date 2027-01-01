package org.vekendian.nexus.core;

import android.text.Editable;

import org.vekendian.nexus.R;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.data.ContainerArrays;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper11;
import org.vekendian.nexus.util.ToolsHelper9;


public abstract class TextHelper {

    public static String text = null;

    public static char charValue = '.';

    private static boolean flag = true;

    private static Charset charset4;

    private static Charset charset5;

    private static int[] intArray;

    private static Pattern pattern;

    static {
        updateLocale();
        ToolsHelper9.handleClass(TextHelper.class);
        charset4 = null;
        charset5 = null;
        intArray = null;
        pattern = null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    private static void handleTextHelperTo(TextHelperToHex parsed) {
        int[] typeSizes = intArray;
        if (typeSizes == null) {
            typeSizes = new int[]{1, NumberNameHelper.getE(1), 2, NumberNameHelper.getE(2), 4, NumberNameHelper.getE(4), 8, NumberNameHelper.getE(8)};
            intArray = typeSizes;
        }
        int length = typeSizes.length;
        int fitTypes = 0;
        for (int index = 0; index < length; index += 2) {
            int size = typeSizes[index + 1];
            if (parsed.flag) {
                int signBitIndex = (size * 8) - 1;
                /* the original dex shifts the long -1 (ushr-long): a java
                   int literal would mask the distance to five bits and the
                   comparison of the sign extension would fail for every
                   value that is negative in the upper half. */
                if ((parsed.longValue >> signBitIndex) == ((-1L) >> signBitIndex)) {
                    fitTypes |= typeSizes[index];
                }
            } else if (size == 8 || (parsed.longValue >> (size * 8)) == 0) {
                fitTypes |= typeSizes[index];
            }
        }
        parsed.intValue = fitTypes | 32;
    }

    public static long getCharAt(String value) {
        long packed = 0;
        if (value.length() < 2) {
            return 0L;
        }
        if (value.charAt(0) == ';') {
            int length = value.length();
            if (length > 5) {
                length = 5;
            }
            for (int i = 1; i < length; i++) {
                packed |= (((long) value.charAt(i)) & 65535) << ((i - 1) * 16);
            }
        } else {
            byte[] bytes = getSubstring(value);
            int length = bytes.length;
            if (length > 8) {
                length = 8;
            }
            for (int i = 0; i < length; i++) {
                packed |= (((long) bytes[i]) & 255) << (i * 8);
            }
        }
        return packed;
    }

    public static int getCharAt2(String value) {
        if (value.length() > 2 && value.charAt(0) == '~') {
            char modeChar = value.charAt(1);
            if (modeChar == 'A') {
                return 4;
            }
            if (modeChar != 'T') {
                if (modeChar == 'a') {
                    return 4;
                }
                if (modeChar == 't') {
                    return 2;
                }
                return 0;
            }
            return 2;
        }
        return 0;
    }

    private static byte[] getReplace(byte[] original, String hexText) {
        String hexDigits = hexText.replace(" ", "").replace("\t", "").replace("\r", "").replace("\n", "");
        if (hexDigits.length() < 2) {
            return original;
        }
        int digitCount = hexDigits.length() & (-2);
        int offset = original.length;
        byte[] result = Arrays.copyOf(original, (digitCount / 2) + offset);
        int beginIndex = 0;
        while (beginIndex < digitCount) {
            int endIndex = beginIndex + 2;
            result[(beginIndex / 2) + offset] = (byte) Integer.parseInt(hexDigits.substring(beginIndex, endIndex), 16);
            beginIndex = endIndex;
        }
        return result;
    }

    private static String getInputNumber(String input, boolean stripSeparators) {
        if (input == null) {
            throw new NumberFormatException(getZ2(R.string.input_number));
        }
        if (isCharAt(input) || getCharAt2(input) != 0) {
            return input;
        }
        String normalized = input.trim().toLowerCase(Locale.US);
        if (stripSeparators) {
            normalized = getReplace2(normalized);
        }
        if (normalized.length() == 0) {
            throw new NumberFormatException(getZ2(R.string.input_number));
        }
        if ((Config.intValue2 & 4096) == 0) {
            return normalized;
        }
        Pattern stripPattern = pattern;
        if (stripPattern == null) {
            try {
                stripPattern = Pattern.compile("[^\\p{XDigit}" + charValue + text + ".hrwxqHRWXQ~?*^$:;-]+");
                pattern = stripPattern;
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        if (stripPattern == null) {
            return normalized;
        }
        try {
            String stripped = stripPattern.matcher(normalized).replaceAll("");
            if (stripped.equals(normalized)) {
                return normalized;
            }
            WriteHelper.getD("strip: '" + stripPattern.pattern() + "': '" + normalized + "' -> '" + stripped + '\'');
            return stripped;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return normalized;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    private static TextHelperToHex getDoubleToRaw(TextHelperToHex result, int value, int flags) {
        int type = flags & 127;
        if (type == 1 || type == 2 || type == 4 || type == 8 || type == 32) {
            result.longValue = value;
            result.intValue = type;
        } else if (type == 16) {
            long jFloatToRawIntBits = Float.floatToRawIntBits(value);
            if (jFloatToRawIntBits < 0) {
                jFloatToRawIntBits = (jFloatToRawIntBits & 2147483647L) + 2147483648L;
            }
            result.longValue = jFloatToRawIntBits;
            result.intValue = 16;
        } else if (type == 64) {
            result.longValue = Double.doubleToRawLongBits(value);
            result.intValue = 64;
        } else {
            if (type != 127) {
                WriteHelper.getP("Unknown flags: " + type + " we use Auto parsing");
            }
            result.longValue = value;
            result.intValue = 127;
        }
        result.flag = value < 0;
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r3 != 'q') goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getText2(String value) {
        String suffix;
        if (value.length() <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        char prefix = value.charAt(0);
        sb.append(prefix);
        if (prefix == ':') {
            sb.append(DHelper.getF(R.string.text));
            suffix = " UTF-8";
        } else if (prefix == ';') {
            sb.append(DHelper.getF(R.string.text));
            suffix = " UTF-16LE";
        } else if (prefix == 'H' || prefix == 'h') {
            /* the dex sends 'H' and 'h' to the same label */
            suffix = " DF 59 37 5F 00";
        } else if (prefix == 'Q' || prefix == 'q') {
            sb.append(" DF 59 '");
            sb.append(DHelper.getF(R.string.text));
            sb.append(" UTF-8' 37 5F \"");
            sb.append(DHelper.getF(R.string.text));
            suffix = " UTF-16LE\" 48 00";
        } else {
            /* every other character leaves the builder as it is */
            return sb.toString();
        }
        sb.append(suffix);
        return sb.toString();
    }

    public static String getReplace2(String input) {
        String stripped = input.replace(" ", "").replace(" ", "").replace(text, "");
        return flag ? stripped.replace(charValue, '.') : stripped;
    }

    public static String getReplace3(String input) {
        String stripped = input.replace(" ", "").replace(" ", "").replace(",", "");
        return flag ? stripped.replace('.', charValue) : stripped;
    }

    public static byte[] getArray(long value) {
        byte[] bytes = new byte[9];
        int lastNonZero = -1;
        for (int index = 0; index < 8; index++) {
            byte byteValue = (byte) (255 & value);
            bytes[index] = byteValue;
            if (byteValue != 0 && lastNonZero < index) {
                lastNonZero = index;
            }
            value >>= 8;
        }
        bytes[8] = (byte) lastNonZero;
        return bytes;
    }

    public static byte[] getSubstring(CharSequence charSequence) {
        String chunk;
        if (charSequence.length() < 1) {
            return ContainerArrays.EMPTY_BYTES;
        }
        char prefix = charSequence.charAt(0);
        byte[] result = ContainerArrays.EMPTY_BYTES;
        boolean isEditable = !(charSequence instanceof String) && (charSequence instanceof Editable);
        if (prefix == ';') {
            return t1_text(charSequence, true, isEditable);
        }
        if (prefix == 'H' || prefix == 'h') {
            return getReplace(result, charSequence.toString().substring(1));
        }
        if (prefix == 'Q' || prefix == 'q') {
            int index = 1;
            char quote = 0;
            int beginIndex = 1;
            while (index < charSequence.length()) {
                char current = charSequence.charAt(index);
                if (quote != 0 ? current != quote : !(current == '\'' || current == '\"')) {
                    chunk = index == charSequence.length() - 1 ? charSequence.toString().substring(beginIndex) : null;
                    current = quote;
                } else {
                    chunk = beginIndex != index ? charSequence.toString().substring(beginIndex, index) : null;
                    if (quote != 0) {
                        current = 0;
                    }
                    beginIndex = index + 1;
                }
                if (chunk != null && chunk.length() > 0) {
                    if (quote != 0) {
                        byte[] bytes = chunk.getBytes(getCharset(quote == '\"'));
                        if (isEditable) {
                            String hexText = InOut.getB(bytes, 0, bytes.length).trim();
                            ((Editable) charSequence).replace((index - chunk.length()) - 1, index + 1, hexText);
                            int delta = hexText.length() - (chunk.length() + 2);
                            index += delta;
                            beginIndex += delta;
                        } else {
                            int oldLength = result.length;
                            result = Arrays.copyOf(result, bytes.length + oldLength);
                            System.arraycopy(bytes, 0, result, oldLength, bytes.length);
                        }
                    } else if (!isEditable) {
                        result = getReplace(result, chunk);
                    }
                }
                index++;
                quote = current;
            }
            return result;
        }
        return t1_text(charSequence, false, isEditable);
    }

    private static byte[] t1_text(CharSequence charSequence, boolean utf16, boolean isEditable) {
        byte[] bytes = charSequence.toString().substring(1).getBytes(getCharset(utf16));
        if (isEditable) {
            ((Editable) charSequence).replace(1, charSequence.length(), ' ' + InOut.getB(bytes, 0, bytes.length).trim());
        }
        return bytes;
    }

    public static Charset getCharset(boolean utf16) {
        Charset cached = utf16 ? charset5 : charset4;
        if (cached != null) {
            return cached;
        }
        if (utf16) {
            Charset charset2 = StandardCharsets.UTF_16LE;
            charset5 = charset2;
            return charset2;
        }
        Charset charset3 = StandardCharsets.UTF_8;
        charset4 = charset3;
        return charset3;
    }

    private static NumberFormatException getForgotH(String normalized, String input, int radix, boolean isInteger) {
        StringBuilder sb = new StringBuilder();
        sb.append(getZ2(R.string.invalid_number));
        sb.append(" '");
        sb.append(input);
        sb.append("'.");
        if (radix == 10 && normalized.matches(".*[A-Fa-f]+.*")) {
            sb.append("\n\n");
            sb.append(getZ2(R.string.forgot_h));
        }
        if (isInteger && normalized.indexOf(charValue) != -1) {
            sb.append("\n\n");
            sb.append(getZ2(R.string.integer_type));
        }
        sb.append("\n\n");
        sb.append(getZ2(R.string.locale_ui));
        sb.append(" (");
        sb.append(ToolsHelper9.getDefault());
        sb.append("):\n");
        sb.append(Tools.getConfigNumberLocale(getZ2(R.string.locale_desc), Character.valueOf(charValue), text));
        TextHelperLocaleDescException exception = new TextHelperLocaleDescException(sb.toString());
        exception.handleC("'" + input + "'");
        return exception;
    }

    public static Object[] getShiftLeft() {
        Object unsignedMax;
        try {
            BigInteger maxLong = new BigInteger(Long.toString(Long.MAX_VALUE));
            BigInteger one = BigInteger.ONE;
            unsignedMax = maxLong.add(one).shiftLeft(1).subtract(one);
        } catch (ArithmeticException e) {
            WriteHelper.getL("Error get possible range for long as BigInteger", e);
            unsignedMax = Long.MAX_VALUE;
        }
        return new Object[]{(byte) -128, 255L, Short.MIN_VALUE, 65535L, Integer.MIN_VALUE, 4294967295L, Long.MIN_VALUE, unsignedMax};
    }

    public static char getCharAt3(String value) {
        if (value.length() > 0) {
            char prefix = value.charAt(0);
            if (prefix == ':') {
                return ';';
            }
            if (prefix == ';') {
                return ':';
            }
            if (prefix == 'Q' || prefix == 'q') {
                return value.indexOf(34) >= 0 ? '\'' : '\"';
            }
        }
        return (char) 0;
    }

    public static boolean isCharAt(String value) {
        char prefix;
        return value.length() > 0 && ((prefix = value.charAt(0)) == ':' || prefix == ';' || prefix == 'H' || prefix == 'Q' || prefix == 'h' || prefix == 'q');
    }

    public static boolean isCharAt2(String value) {
        char prefix;
        return value.length() > 0 && ((prefix = value.charAt(0)) == ':' || prefix == ';' || prefix == 'Q' || prefix == 'q' || prefix == '~');
    }

    public static TextHelperToHex getTextHelperTo(TextHelperToHex reuse, String input, int flags, boolean rejectSuffix) {
        return getNumberOutOf(reuse, input, flags, rejectSuffix, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0177  */
    /* JADX WARN: Code duplicated, block: B:104:0x0179  */
    /* JADX WARN: Code duplicated, block: B:107:0x0180  */
    /* JADX WARN: Code duplicated, block: B:109:0x0187  */
    /* JADX WARN: Code duplicated, block: B:111:0x01be  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:121:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0106  */
    /* JADX WARN: Code duplicated, block: B:68:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x010d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0111  */
    /* JADX WARN: Code duplicated, block: B:74:0x0115  */
    /* JADX WARN: Code duplicated, block: B:76:0x0119  */
    /* JADX WARN: Code duplicated, block: B:78:0x011d  */
    /* JADX WARN: Instruction removed from duplicated block: B:111:0x01be, please report this as an issue */
    public static TextHelperToHex getNumberOutOf(TextHelperToHex reuse, String input, int flags, boolean rejectSuffix, long address) {
        int type;
        StringBuilder hexBuilder = null;
        int opcode = 0;
        int i2 = 0;
        int rangeIndex = 3;
        TextHelperToHex parsed;
        int maskedType;
        Object[] ranges;
        int minIndex;
        int maxIndex;
        String rangeText;
        TextHelperLocaleDescException exception;
        String rangeSuffix;
        TextHelperToHex result = reuse == null ? new TextHelperToHex() : reuse;
        int length = input.length();
        if (length == 1 || length == 2 || (length == 3 && input.charAt(0) == '-')) {
            int signLength = input.charAt(0) == '-' ? 1 : 0;
            int lastIndex = length - 1;
            char lastDigit = input.charAt(lastIndex);
            if ('0' <= lastDigit && lastDigit <= '9') {
                char prevDigit = lastIndex <= signLength ? '0' : input.charAt(length - 2);
                if ('0' <= prevDigit && prevDigit <= '9') {
                    int smallValue = ((prevDigit * 10) + lastDigit) - 528;
                    if (signLength == 1) {
                        smallValue = -smallValue;
                    }
                    return getDoubleToRaw(result, smallValue, flags);
                }
            }
        }
        String inputNumber = getInputNumber(input, true);
        if (isCharAt(inputNumber)) {
            type = 127;
        } else {
            type = getCharAt2(inputNumber);
            if (type != 0) {
                char asmMode = inputNumber.charAt(1);
                if (asmMode == 'T' || asmMode == 'A') {
                    if (asmMode == 'T') {
                        String thumbSource = inputNumber.substring(2).trim();
                        hexBuilder = new StringBuilder();
                        opcode = AsmFailedHelper3.getAsmFailed2(null, address, thumbSource);
                    } else if (inputNumber.charAt(2) == '8') {
                        String arm64Source = inputNumber.substring(3).trim();
                        hexBuilder = new StringBuilder();
                        opcode = AsmFailedHelper.getAsmFailed(null, null, address, arm64Source);
                    } else {
                        String armSource = inputNumber.substring(2).trim();
                        hexBuilder = new StringBuilder();
                        opcode = AsmFailedHelper3.getAsmFailed(null, address, armSource);
                    }
                    hexBuilder.append(Integer.toHexString(opcode).toUpperCase(Locale.US));
                    hexBuilder.append('h');
                    inputNumber = hexBuilder.toString();
                }
            } else {
                char suffix = inputNumber.length() > 0 ? inputNumber.charAt(inputNumber.length() - 1) : '0';
                int suffixType = 0;
                switch (suffix) {
                    case 'a':
                        suffixType = 127;
                        break;
                    case 'b':
                        suffixType = 1;
                        break;
                    case 'w':
                        suffixType = 2;
                        break;
                    case 'd':
                        suffixType = 4;
                        break;
                    case 'x':
                        suffixType = 8;
                        break;
                    case 'f':
                        suffixType = 16;
                        break;
                    case 'q':
                        suffixType = 32;
                        break;
                    case 'e':
                        suffixType = 64;
                        break;
                    default:
                        suffixType = 0;
                        break;
                }
                if (suffixType == 0) {
                    type = flags & 127;
                } else {
                    type = suffixType;
                    if (rejectSuffix) {
                        throw getForgotH(inputNumber, input, 0, false);
                    }
                    inputNumber = inputNumber.substring(0, inputNumber.length() - 1);
                }
            }
        }
        if (type == 16) {
            return getParseFloat(result, inputNumber, input);
        }
        if (type == 64) {
            return getParseDouble(result, inputNumber, input);
        }
        if (type == 127) {
            return getAddSuppressed(result, inputNumber, input);
        }
        if (type != 1 && type != 2 && type != 4 && type != 8 && type != 32 && type != 36) {
            WriteHelper.getP("Unknown flags: " + type + " we use Auto parsing");
            return getAddSuppressed(result, inputNumber, input);
        }
        if (type == 1) {
            rangeIndex = 0;
        } else if (type == 2) {
            rangeIndex = 1;
        } else if (type == 4 || type == 8) {
            rangeIndex = 2;
        } else {
            rangeIndex = 3;
        }
        parsed = getCharAt4(result, inputNumber, input);
        if (type != 0) {
            maskedType = parsed.intValue & type;
            parsed.intValue = maskedType;
            if (maskedType == 0) {
                ranges = getShiftLeft();
                minIndex = rangeIndex * 2;
                maxIndex = minIndex + 1;
                rangeText = ToolsHelper11.getF(DHelper.getG(" [__d__; __d__]."), ranges[minIndex], ranges[maxIndex]);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ToolsHelper11.getF(getZ2(R.string.number_out_of_range), input));
                if (rangeText == null) {
                    rangeSuffix = " possibleRange for " + rangeIndex;
                } else {
                    rangeSuffix = rangeText;
                }
                sb2.append(rangeSuffix);
                exception = new TextHelperLocaleDescException(sb2.toString());
                exception.handleC(input);
                if (rangeText != null) {
                    exception.handleB(ranges[minIndex]);
                    exception.handleB(ranges[maxIndex]);
                }
                throw exception;
            }
        }
        return parsed;
    }

    private static TextHelperToHex getAddSuppressed(TextHelperToHex result, String input, String rawInput) {
        String inputNumber = getInputNumber(input, false);
        try {
            TextHelperToHex parsed = getCharAt4(result, inputNumber, rawInput);
            parsed.intValue |= 80;
            return parsed;
        } catch (NumberFormatException intError) {
            try {
                TextHelperToHex parsed = getParseDouble(result, inputNumber, rawInput);
                long doubleBits = parsed.longValue;
                try {
                    parsed = getParseFloat(parsed, inputNumber, rawInput);
                    parsed.longValue = doubleBits;
                    parsed.intValue = 80;
                    return parsed;
                } catch (NumberFormatException unused) {
                    return parsed;
                }
            } catch (NumberFormatException doubleError) {
                NumberFormatException error = getForgotH(inputNumber, rawInput, 0, false);
                error.initCause(doubleError);
                error.addSuppressed(intError);
                throw error;
            }
        }
    }

    public static long getR(String input, int radix) {
        return getBitLength(getInputNumber(input, true), radix);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long getBitLength(String input, int radix) {
        String inputNumber = getInputNumber(input, false);
        try {
            return Long.parseLong(inputNumber, radix);
        } catch (NumberFormatException e) {
            try {
                BigInteger bigValue = new BigInteger(inputNumber, radix);
                if (bigValue.bitLength() <= 64) {
                    return bigValue.longValue();
                }
                throw e;
            } catch (ArithmeticException e2) {
                WriteHelper.getS("Error parse " + inputNumber + " with " + radix + " as BigInteger", e2);
                if (radix != 10) {
                    throw e;
                }
                try {
                    return (long) Double.parseDouble(inputNumber);
                } catch (NumberFormatException unused) {
                    throw e;
                }
            } catch (NumberFormatException e2) {
                throw e;
            }
        }
    }

    public static TextHelperToHex getTextHelperTo2(TextHelperToHex result, String input, String rawInput) {
        return getParseDouble(result, getInputNumber(input, true), rawInput);
    }

    public static TextHelperToHex getTextHelperTo3(String input) {
        return getTextHelperTo2(new TextHelperToHex(), input, input);
    }

    public static void updateLocale() {
        String[] strArr;
        String str = null;
        String target = null;
        String args = "e|whRughuPdvn";
        String args2 = "dqgurlg1h{w1LqRxw";
        String args3 = "dqgurlg1frqwhqw1Frqwh{w";
        String target2 = "b";
        String format = Tools.getFormat("%d", "%d", "1", 1);
        String str7 = "%,d";
        text = Tools.getFormat("%,d", "%,d", "1,811", 1811).replace(format, "");
        String str8 = "%.3f";
        charValue = Tools.getFormat("%.3f", "%.3f", "5.111", Double.valueOf(5.111d)).replace(format, "").charAt(0);
        String[] strArr2 = {"frp1vdyhjdph1VdyhvUhvwrulqj", "edqqhu", "edqqhu1edqqhu1edqqhu5"};
        int i = 0;
        while (i < 3) {
            try {
                strArr = strArr2;
                try {
                    str = str8;
                    try {
                        format = format;
                        str7 = str7;
                        try {
                            Class<?> obj2 = Class.forName(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(null, strArr2[i]).toString());
                            i = i;
                            try {
                                Object obj = Class.forName(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj2, "dqgurlg1h{w1PdlqVhuylfh").toString()).getField(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj2, "frqwh{w").toString()).get(obj2);
                                Class<?> cls2 = Class.forName(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, args3).toString());
                                Class<?> cls3 = Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", ""));
                                String name = "brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, "");
                                try {
                                    Class<?>[] parameterTypes = new Class[1];
                                    parameterTypes[0] = Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""));
                                    Object args4 = cls2.getMethod(cls3.getMethod(name, parameterTypes).invoke(obj, "jhwSdfndjhQdph").toString(), new Class[0]).invoke(obj, new Object[0]);
                                    Method method = Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", "")));
                                    Object[] args5 = new Object[1];
                                    args5[0] = args3;
                                    args3 = args3;
                                    try {
                                        Object obj3 = Class.forName(method.invoke(obj, args5).toString()).getMethod(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, "jhwSdfndjhPdqdjhu").toString(), new Class[0]).invoke(obj, new Object[0]);
                                        try {
                                            Method method2 = Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", "")));
                                            Object[] args6 = new Object[1];
                                            args6[0] = "dqgurlg1frqwhqw1sp1SdfndjhPdqdjhu";
                                            Class<?> cls4 = Class.forName(method2.invoke(obj, args6).toString());
                                            args = args;
                                            try {
                                                String string = Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, "jhwSdfndjhLqir").toString();
                                                Class<?>[] parameterTypes2 = new Class[2];
                                                args2 = args2;
                                                try {
                                                    parameterTypes2[0] = Class.forName(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, "mdyd1odqj1Vwulqj").toString());
                                                    String str9 = target2;
                                                    try {
                                                        parameterTypes2[1] = (Class) Class.forName(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, "mdyd1odqj1Lqwhjhu").toString()).getField(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target2, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, "W\\SH").toString()).get(obj);
                                                        Object obj4 = cls4.getMethod(string, parameterTypes2).invoke(obj3, args4, 0);
                                                        target = str9;
                                                        try {
                                                            Field field = Class.forName(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, args2).toString()).getField(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, args).toString());
                                                            Class<?> cls5 = Class.forName(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, args2).toString());
                                                            try {
                                                                Method method3 = Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", "")));
                                                                Object[] args7 = new Object[1];
                                                                args7[0] = args;
                                                                field.set(obj3, Integer.valueOf((int) (((long) ((Integer) cls5.getField(method3.invoke(obj, args7).toString()).get(obj3)).intValue()) | ((((Long) Class.forName(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, "mdyd1odqj1V|vwhp").toString()).getMethod(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, "fxuuhqwWlphPloolv").toString(), new Class[0]).invoke(null, new Object[0])).longValue() - Class.forName(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, "dqgurlg1frqwhqw1sp1SdfndjhLqir").toString()).getField(Class.forName("wawnwdwrwowiwdw.wewxwtw.wTwowowlwsw".replace("w", "")).getMethod("brbebmbobvbebNbebwbLbibnbebsbCbhbabrbsb".replace(target, ""), Class.forName("cjcacvcac.clcacncgc.cSctcrcicncgc".replace("c", ""))).invoke(obj, "odvwXsgdwhWlph").toString()).getLong(obj4)) >> 26))));
                                                            } catch (Throwable unused) {
                                                            }
                                                        } catch (Throwable e) {
                                                        }
                                                    } catch (Throwable e) {
                                                        target = str9;
                                                    }
                                                } catch (Throwable e) {
                                                    target = target2;
                                                    i++;
                                                    target2 = target;
                                                    str8 = str;
                                                    strArr2 = strArr;
                                                    format = format;
                                                    str7 = str7;
                                                    args3 = args3;
                                                    args = args;
                                                    args2 = args2;
                                                }
                                            } catch (Throwable e) {
                                                args2 = args2;
                                                target = target2;
                                                i++;
                                                target2 = target;
                                                str8 = str;
                                                strArr2 = strArr;
                                                format = format;
                                                str7 = str7;
                                                args3 = args3;
                                                args = args;
                                                args2 = args2;
                                            }
                                        } catch (Throwable e) {
                                            args = args;
                                            args2 = args2;
                                            target = target2;
                                        }
                                    } catch (Throwable e) {
                                        args = args;
                                    }
                                } catch (Throwable e) {
                                    args = args;
                                    args2 = args2;
                                    args3 = args3;
                                }
                            } catch (Throwable e) {
                                args = args;
                                args2 = args2;
                                args3 = args3;
                            }
                        } catch (Throwable e) {
                            args = args;
                            args2 = args2;
                            args3 = args3;
                            target = target2;
                            i = i;
                        }
                    } catch (Throwable e) {
                        args = args;
                        args2 = args2;
                        args3 = args3;
                        target = target2;
                        i++;
                        target2 = target;
                        str8 = str;
                        strArr2 = strArr;
                        format = format;
                        str7 = str7;
                        args3 = args3;
                        args = args;
                        args2 = args2;
                    }
                } catch (Throwable e) {
                    str = str8;
                    target = target2;
                    i++;
                    target2 = target;
                    str8 = str;
                    strArr2 = strArr;
                    format = format;
                    str7 = str7;
                    args3 = args3;
                    args = args;
                    args2 = args2;
                }
            } catch (Throwable e) {
                strArr = strArr2;
            }
            i++;
            target2 = target;
            str8 = str;
            strArr2 = strArr;
            format = format;
            str7 = str7;
            args3 = args3;
            args = args;
            args2 = args2;
        }
        String target3 = format;
        String groupingPattern = str7;
        String decimalPattern = str8;
        String newGroupingSeparator = Tools.getFormat(groupingPattern, groupingPattern, "1,111", 1111).replace(target3, "");
        text = newGroupingSeparator;
        if (" ".equals(newGroupingSeparator) || "".equals(text)) {
            text = " ";
        }
        char newDecimalSeparator = Tools.getFormat(decimalPattern, decimalPattern, "1.111", Double.valueOf(1.111d)).replace(target3, "").charAt(0);
        charValue = newDecimalSeparator;
        flag = '.' != newDecimalSeparator;
    }

    private static TextHelperToHex getParseDouble(TextHelperToHex result, String input, String rawInput) {
        double parsedValue;
        int exponentIndex;
        String inputNumber = getInputNumber(input, false);
        if (inputNumber.length() > 0) {
            char suffix = inputNumber.charAt(inputNumber.length() - 1);
            if (suffix == 'h' || suffix == 'r') {
                long rawValue = getCharAt4(result, inputNumber, rawInput).longValue;
                parsedValue = rawValue >= 0 ? rawValue : (rawValue & Long.MAX_VALUE) + 9.223372036854776E18d + 1.0d;
            } else {
                try {
                    parsedValue = Double.parseDouble(inputNumber);
                    if (Double.isInfinite(parsedValue)) {
                        TextHelperLocaleDescException exception = new TextHelperLocaleDescException("Data parsed as infinity: " + inputNumber);
                        exception.handleC(inputNumber);
                        throw exception;
                    }
                    if ((parsedValue == 0.0d || parsedValue == -0.0d) && (exponentIndex = inputNumber.indexOf(101)) != -1 && Double.parseDouble(inputNumber.substring(0, exponentIndex - 1)) != parsedValue) {
                        TextHelperLocaleDescException zeroException = new TextHelperLocaleDescException("Data parsed as zero: " + inputNumber);
                        zeroException.handleC(inputNumber);
                        throw zeroException;
                    }
                } catch (NumberFormatException e) {
                    NumberFormatException error = getForgotH(inputNumber, rawInput, 10, false);
                    error.initCause(e);
                    throw error;
                }
            }
        } else {
            parsedValue = 0.0d;
        }
        result.longValue = Double.doubleToRawLongBits(parsedValue != -0.0d ? parsedValue : 0.0d);
        result.intValue = 64;
        result.flag = false;
        return result;
    }

    private static TextHelperToHex getParseFloat(TextHelperToHex result, String input, String rawInput) {
        float parsedValue;
        int exponentIndex;
        String inputNumber = getInputNumber(input, false);
        if (inputNumber.length() > 0) {
            char suffix = inputNumber.charAt(inputNumber.length() - 1);
            if (suffix == 'h' || suffix == 'r') {
                long rawValue = getCharAt4(result, inputNumber, rawInput).longValue;
                parsedValue = rawValue >= 0 ? rawValue : (rawValue & Long.MAX_VALUE) + 9.223372E18f + 1.0f;
            } else {
                try {
                    parsedValue = Float.parseFloat(inputNumber);
                    if (Float.isInfinite(parsedValue)) {
                        TextHelperLocaleDescException exception = new TextHelperLocaleDescException("Data parsed as infinity: " + inputNumber);
                        exception.handleC(inputNumber);
                        throw exception;
                    }
                    if ((parsedValue == 0.0f || parsedValue == -0.0f) && (exponentIndex = inputNumber.indexOf(101)) != -1 && Float.parseFloat(inputNumber.substring(0, exponentIndex)) != parsedValue) {
                        TextHelperLocaleDescException zeroException = new TextHelperLocaleDescException("Data parsed as zero: " + inputNumber);
                        zeroException.handleC(inputNumber);
                        throw zeroException;
                    }
                } catch (NumberFormatException e) {
                    NumberFormatException error = getForgotH(inputNumber, rawInput, 10, false);
                    error.initCause(e);
                    throw error;
                }
            }
        } else {
            parsedValue = 0.0f;
        }
        long jFloatToRawIntBits = Float.floatToRawIntBits(parsedValue != -0.0f ? parsedValue : 0.0f);
        if (jFloatToRawIntBits < 0) {
            jFloatToRawIntBits = (jFloatToRawIntBits & 2147483647L) + 2147483648L;
        }
        result.longValue = jFloatToRawIntBits;
        result.intValue = 16;
        result.flag = false;
        return result;
    }

    public static TextHelperToHex getTextHelperTo4(String input) {
        return getCharAt4(new TextHelperToHex(), getInputNumber(input, true), input);
    }

    private static TextHelperToHex getCharAt4(TextHelperToHex result, String input, String rawInput) {
        long value;
        boolean isReversed;
        int radix;
        String inputNumber = getInputNumber(input, false);
        if (inputNumber.length() > 0) {
            result.flag = inputNumber.charAt(0) == '-';
            if (isCharAt(inputNumber)) {
                value = getCharAt(inputNumber);
            } else {
                int length = inputNumber.length();
                int lastIndex = length - 1;
                char suffix = inputNumber.charAt(lastIndex);
                if (suffix == 'h' || suffix == 'r') {
                    isReversed = suffix == 'r';
                    inputNumber = inputNumber.substring(0, lastIndex);
                    radix = 16;
                } else {
                    radix = 10;
                    isReversed = false;
                }
                try {
                    value = getBitLength(inputNumber, radix);
                    if (isReversed) {
                        value = Long.reverseBytes(value);
                        int bitCount = (length >> 1) * 8;
                        if (bitCount < 64) {
                            value = (value >> (64 - bitCount)) & ((1L << bitCount) - 1L);
                        }
                    }
                } catch (NumberFormatException e) {
                    NumberFormatException error = getForgotH(inputNumber, rawInput, radix, true);
                    error.initCause(e);
                    throw error;
                }
            }
        } else {
            value = 0;
        }
        result.longValue = value;
        if (value == 0 && result.flag) {
            result.flag = false;
        }
        handleTextHelperTo(result);
        return result;
    }

    public static String getZ2(int resId) {
        return DHelper.getF(resId);
    }
}

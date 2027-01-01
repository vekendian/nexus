package org.vekendian.nexus.lua;

import java.io.ByteArrayInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;

/** Lua string value: an immutable byte slice with a cached hash; short strings are interned in a small cache. */
public class LuaString extends LuaValue {
    public static LuaValue luaValue10;
    /** ASCII characters that may appear in a numeric literal (hex digits, whitespace, sign, '.', 'p', 'x'). */
    private static final boolean[] NUMBER_CHARS = new boolean[128];
    public final byte[] byteArray3;
    public final int intValue25;
    public final int intValue26;
    public final int intValue27;
    /** Lazily computed numeric value of this string (nil when it is not a number). */
    private LuaValue cachedNumber;

    static {
        for (char c = '0'; c <= '9'; c++)
            NUMBER_CHARS[c] = true;
        for (char c = 'A'; c <= 'F'; c++)
            NUMBER_CHARS[c] = true;
        for (char c = 'a'; c <= 'f'; c++)
            NUMBER_CHARS[c] = true;
        NUMBER_CHARS['\r'] = true;
        NUMBER_CHARS['\n'] = true;
        NUMBER_CHARS['\t'] = true;
        NUMBER_CHARS[' '] = true;
        NUMBER_CHARS['+'] = true;
        NUMBER_CHARS['-'] = true;
        NUMBER_CHARS['.'] = true;
        NUMBER_CHARS['P'] = true;
        NUMBER_CHARS['p'] = true;
        NUMBER_CHARS['X'] = true;
        NUMBER_CHARS['x'] = true;
    }

    private LuaString(byte[] bytes, int offset, int length) {
        this.cachedNumber = null;
        this.byteArray3 = bytes;
        this.intValue25 = offset;
        this.intValue26 = length;
        this.intValue27 = getArray2(bytes, offset, length);
    }

    LuaString(byte[] bytes, int offset, int length, LuaStringHelper unused) {
        this(bytes, offset, length);
    }

    public static LuaString getBytes(String javaString) {
        LuaString constant = constantFor(javaString);
        if (constant != null) {
            return constant;
        }
        byte[] bytes = javaString.getBytes();
        return getLuaString6(bytes, 0, bytes.length);
    }

    public static LuaString getLuaString3(byte[] bytes, int offset, int length) {
        LuaString constant = constantFor(bytes, offset, length);
        if (constant != null) {
            return constant;
        }
        if (length > 32) {
            return copyOf(bytes, offset, length);
        }
        int hash = getArray2(bytes, offset, length);
        int slot = hash & 127;
        LuaString[] cache = LuaString2.LUA_STRING_ARRAY;
        LuaString cached = cache[slot];
        if (cached != null && cached.intValue27 == hash && cached.contentEquals(bytes, offset, length)) {
            return cached;
        }
        LuaString created = copyOf(bytes, offset, length);
        cache[slot] = created;
        return created;
    }

    private boolean contentEquals(byte[] bytes, int offset, int length) {
        return this.intValue26 == length && isArray2(this.byteArray3, this.intValue25, bytes, offset, length);
    }

    public static String getV2(byte[] bytes, int offset, int length) {
        return new String(bytes, offset, length);
    }

    public static boolean isLuaString(LuaString left, int leftOffset, LuaString right, int rightOffset, int length) {
        return isArray2(left.byteArray3, left.intValue25 + leftOffset, right.byteArray3, right.intValue25 + rightOffset, length);
    }

    public static boolean isArray2(byte[] left, int leftOffset, byte[] right, int rightOffset, int remaining) {
        if (left.length < leftOffset + remaining || right.length < rightOffset + remaining) {
            return false;
        }
        while (true) {
            remaining--;
            if (remaining < 0) {
                return true;
            }
            int nextLeft = leftOffset + 1;
            int nextRight = rightOffset + 1;
            if (left[leftOffset] != right[rightOffset]) {
                return false;
            }
            leftOffset = nextLeft;
            rightOffset = nextRight;
        }
    }

    private LuaValue numberValue() {
        if (cachedNumber == null)
            cachedNumber = getThis3();
        return cachedNumber;
    }

    private static LuaString constantFor(String javaString) {
        int length = javaString.length();
        if (length == 0) {
            return LuaValue.LUA_STRING59;
        }
        if (length != 1) {
            return null;
        }
        char onlyChar = javaString.charAt(0);
        if (onlyChar == '0') {
            return LuaValue.LUA_STRING60;
        }
        if (onlyChar == '1') {
            return LuaValue.LUA_STRING61;
        }
        return null;
    }

    private static LuaString constantFor(byte[] bytes, int offset, int length) {
        if (length == 0) {
            return LuaValue.LUA_STRING59;
        }
        if (length != 1) {
            return null;
        }
        byte onlyByte = bytes[offset];
        if (onlyByte == '0') {
            return LuaValue.LUA_STRING60;
        }
        if (onlyByte == '1') {
            return LuaValue.LUA_STRING61;
        }
        return null;
    }

    public static int getArray2(byte[] bytes, int offset, int length) {
        int step = (length >> 5) + 1;
        int hash = length;
        while (length >= step) {
            hash ^= ((hash << 5) + (hash >> 2)) + (bytes[(offset + length) - 1] & 255);
            length -= step;
        }
        return (hash >>> 6) | (hash << 26);
    }

    static LuaString getBytes2(String javaString) {
        byte[] bytes = javaString.getBytes();
        return new LuaString(bytes, 0, bytes.length);
    }

    private static LuaString copyOf(byte[] src, int srcPos, int length) {
        byte[] dest = new byte[length];
        System.arraycopy(src, srcPos, dest, 0, length);
        return new LuaString(dest, 0, length);
    }

    public static LuaString getLuaString4(char[] chars, int offset, int length) {
        byte[] bytes = new byte[length];
        for (int index = 0; index < length; index++) {
            bytes[index] = (byte) chars[index + offset];
        }
        return getLuaString6(bytes, 0, length);
    }

    public static LuaString getLuaString5(byte[] bytes) {
        return getLuaString6(bytes, 0, bytes.length);
    }

    public static LuaString getLuaString6(byte[] bytes, int offset, int length) {
        LuaString constant = constantFor(bytes, offset, length);
        if (constant != null) {
            return constant;
        }
        if (bytes.length > 32) {
            return new LuaString(bytes, offset, length);
        }
        int hash = getArray2(bytes, offset, length);
        int slot = hash & 127;
        LuaString[] cache = LuaString2.LUA_STRING_ARRAY;
        LuaString cached = cache[slot];
        if (cached != null && cached.intValue27 == hash && cached.contentEquals(bytes, offset, length)) {
            return cached;
        }
        LuaString created = new LuaString(bytes, offset, length);
        cache[slot] = created;
        return created;
    }

    @Override
    public int getXmA0() {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmA0() : numericValue.getXmA0();
    }

    @Override
    public LuaValue getCall6() {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getCall6() : numericValue.getCall6();
    }

    @Override
    public LuaValue getThis3() {
        byte[] bytes = this.byteArray3;
        int offset = this.intValue25;
        int length = this.intValue26;
        boolean[] numberChars = NUMBER_CHARS;
        for (int i = 0; i < length; i++) {
            byte ch = bytes[offset + i];
            if (ch < 9 || !numberChars[ch]) {
                return LuaValue.LUA_VALUE5;
            }
        }
        try {
            return LuaValue.getLuaValue18(new String(bytes, offset, length), LuaValue.LUA_VALUE5);
        } catch (Throwable unused) {
            return LuaValue.LUA_VALUE5;
        }
    }

    @Override
    public String getXmB0() {
        return getIndexOf4();
    }

    @Override
    public LuaValue getThis4() {
        return this;
    }

    @Override
    public long getXmC0() {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmC0() : numericValue.getXmC0();
    }

    @Override
    public int getIntValue13() {
        return 4;
    }

    @Override
    public String getXmD2() {
        return "string";
    }

    @Override
    public LuaNumber getThis5() {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getThis5() : numericValue.getThis5();
    }

    @Override
    public LuaNumber getLuaNumber3(String message) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getLuaNumber3(message) : numericValue.getLuaNumber3(message);
    }

    @Override
    public double getXmF1(double defaultValue) {
        return getDoubleValue();
    }

    @Override
    public LuaString getThis6() {
        return this;
    }

    @Override
    public int getXmH1(int defaultValue) {
        return getXmA0();
    }

    @Override
    public String getXmI1(String defaultValue) {
        return getIndexOf4();
    }

    @Override
    public long getXmJ1(long defaultValue) {
        return getXmC0();
    }

    @Override
    public LuaValue getLuaValue26(LuaValue suffix) {
        return suffix.getArraycopy3(this);
    }

    @Override
    public LuaString getXmK1(LuaString defaultValue) {
        return this;
    }

    @Override
    public LuaValue getLuaValue27(LuaNumber prefix) {
        return getArraycopy3(prefix.getThis9());
    }

    @Override
    public LuaValue getArraycopy3(LuaString prefix) {
        int prefixLength = prefix.intValue26;
        int totalLength = this.intValue26 + prefixLength;
        byte[] dest = new byte[totalLength];
        System.arraycopy(prefix.byteArray3, prefix.intValue25, dest, 0, prefixLength);
        System.arraycopy(this.byteArray3, this.intValue25, dest, prefix.intValue26, this.intValue26);
        return getLuaString6(dest, 0, totalLength);
    }

    @Override
    public LuaValue getXmO0(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmO0(rhs) : numericValue.getXmO0(rhs);
    }

    @Override
    public boolean isXmP0(LuaValue rhs) {
        return rhs.isLuaString2(this);
    }

    @Override
    public LuaValue getXmQ1(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmQ1(rhs) : numericValue.getXmQ1(rhs);
    }

    @Override
    public boolean isLuaString2(LuaString other) {
        if (this == other) {
            return true;
        }
        if (other.intValue26 != this.intValue26) {
            return false;
        }
        if (other.byteArray3 == this.byteArray3 && other.intValue25 == this.intValue25) {
            return true;
        }
        if (other.hashCode() != hashCode()) {
            return false;
        }
        for (int i = 0; i < this.intValue26; i++) {
            if (other.byteArray3[other.intValue25 + i] != this.byteArray3[this.intValue25 + i]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isXmT1(LuaValue rhs) {
        return rhs.isLuaString2(this);
    }

    public int getT2(int index) {
        if (index < 0 || index >= this.intValue26) {
            throw new IndexOutOfBoundsException();
        }
        return getG3(index);
    }

    public void handleArraycopy2(int srcIndex, byte[] dest, int destPos, int length) {
        System.arraycopy(this.byteArray3, this.intValue25 + srcIndex, dest, destPos, length);
    }

    @Override
    public LuaValue getLuaValue62() {
        return luaValue10;
    }

    @Override
    public int getIntValue26() {
        return this.intValue26;
    }

    @Override
    public boolean isXmX0(LuaValue rhs) {
        if (rhs.isN1()) {
            return rhs.getSubstring(this) < 0;
        }
        return super.isXmX0(rhs);
    }

    @Override
    public boolean isXmY0(LuaValue rhs) {
        if (rhs.isN1()) {
            return rhs.getSubstring(this) <= 0;
        }
        return super.isXmY0(rhs);
    }

    @Override
    public LuaValue getXmZ0(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmZ0(rhs) : numericValue.getXmZ0(rhs);
    }

    public int getC3(byte target, int start) {
        while (start < this.intValue26) {
            if (this.byteArray3[this.intValue25 + start] == target) {
                return start;
            }
            start++;
        }
        return -1;
    }

    public int getLuaString7(LuaString pattern, int start) {
        int patternLength = pattern.getIntValue262();
        int lastStart = this.intValue26 - patternLength;
        while (start <= lastStart) {
            if (isArray2(this.byteArray3, this.intValue25 + start, pattern.byteArray3, pattern.intValue25, patternLength)) {
                return start;
            }
            start++;
        }
        return -1;
    }

    public int getLuaString8(LuaString charset) {
        int pos = this.intValue25;
        int end = this.intValue26 + pos;
        int charsetEnd = charset.intValue25 + charset.intValue26;
        while (pos < end) {
            for (int charsetPos = charset.intValue25; charsetPos < charsetEnd; charsetPos++) {
                if (this.byteArray3[pos] == charset.byteArray3[charsetPos]) {
                    return pos - this.intValue25;
                }
            }
            pos++;
        }
        return -1;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof LuaString) {
            return isLuaString2((LuaString) obj);
        }
        return false;
    }

    public boolean isF3() {
        int i;
        byte[] bytes = this.byteArray3;
        int pos = this.intValue25;
        int end = this.intValue26 + pos;
        while (pos < end) {
            int next = pos + 1;
            byte lead = bytes[pos];
            if (lead < 0) {
                if ((lead & 224) == 192 && next < end) {
                    pos += 2;
                    if ((bytes[next] & 192) == 128) {
                        continue;
                    } else {
                        next = pos;
                    }
                }
                if ((lead & 240) == 224 && (i = next + 1) < end) {
                    if ((bytes[next] & 192) == 128) {
                        next += 2;
                        if ((bytes[i] & 192) == 128) {
                        }
                    } else {
                        next = i;
                    }
                }
                if ((lead & 248) != 240 || next + 2 >= end) {
                    return false;
                }
                int i5 = next + 1;
                if ((bytes[next] & 192) != 128) {
                    return false;
                }
                int i6 = next + 2;
                if ((bytes[i5] & 192) != 128) {
                    return false;
                }
                pos = next + 3;
                if ((bytes[i6] & 192) != 128) {
                    return false;
                }
            }
            pos = next;
        }
        return true;
    }

    @Override
    public String getIndexOf4() {
        return getV2(this.byteArray3, this.intValue25, this.intValue26);
    }

    public int getG3(int index) {
        return this.byteArray3[this.intValue25 + index] & 255;
    }

    @Override
    public boolean isXmH1() {
        return numberValue().isXmH1();
    }

    public LuaString getLuaString9() {
        return new DeprecatedLuaString(this.byteArray3, this.intValue25, this.intValue26);
    }

    public int hashCode() {
        return this.intValue27;
    }

    @Override
    public LuaValue getXmJ0(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmJ0(rhs) : numericValue.getXmJ0(rhs);
    }

    @Override
    public boolean isXmJ1() {
        return numberValue().isXmJ1();
    }

    public LuaString getLuaString10(int start, int end) {
        int offset = this.intValue25 + start;
        int length = end - start;
        return length >= this.intValue26 / 2 ? getLuaString6(this.byteArray3, offset, length) : getLuaString3(this.byteArray3, offset, length);
    }

    @Override
    public boolean isXmK1() {
        return numberValue().isXmK1();
    }

    public InputStream getInputStream2() {
        return new ByteArrayInputStream(this.byteArray3, this.intValue25, this.intValue26);
    }

    /** Parses this string as an integer in {@code base} (whitespace-trimmed, optional sign); nil if invalid or overflowing. */
    public LuaValue getLuaValue16(int base) {
        byte[] bytes = this.byteArray3;
        int pos = this.intValue25;
        int end = this.intValue26 + pos;
        while (pos < end && bytes[pos] <= 32 && bytes[pos] > 0)
            pos++;
        while (pos < end && bytes[end - 1] <= 32 && bytes[end - 1] > 0)
            end--;
        if (pos == end) {
            return LuaValue.LUA_VALUE5;
        }
        byte signChar = bytes[pos];
        if (signChar == '-' || signChar == '+') {
            pos++;
        }
        if (pos == end) {
            return LuaValue.LUA_VALUE5;
        }
        long radix = base;
        long limit = Long.MIN_VALUE / radix;
        // Accumulate negatively so Long.MIN_VALUE can be represented; overflow is detected by sign flips.
        long negativeResult = 0;
        for (; pos < end; pos++) {
            byte digitChar = bytes[pos];
            byte digitBase = '0';
            if (base > 10 && (digitChar < '0' || digitChar > '9'))
                digitBase = (digitChar < 'A' || digitChar > 'Z') ? (byte) 87 : (byte) 55; // 'a' - 10 : 'A' - 10
            int digit = digitChar - digitBase;
            if (digit < 0 || digit >= base)
                return LuaValue.LUA_VALUE5;
            if (limit > negativeResult)
                return LuaValue.LUA_VALUE5;
            long accumulated = (negativeResult * radix) - digit;
            if (accumulated > negativeResult)
                return LuaValue.LUA_VALUE5;
            negativeResult = accumulated;
        }
        if (signChar != '-') {
            negativeResult = -negativeResult;
            if (negativeResult < 0) {
                return LuaValue.LUA_VALUE5;
            }
        }
        return LuaLong.getXmI2(negativeResult);
    }

    @Override
    public boolean isM1() {
        return numberValue().isM1();
    }

    @Override
    public LuaValue getXmM2(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmM2(rhs) : numericValue.getXmM2(rhs);
    }

    @Override
    public boolean isN1() {
        return true;
    }

    @Override
    public LuaValue getXmN2(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmN2(rhs) : numericValue.getXmN2(rhs);
    }

    @Override
    public LuaValue getXmO02(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmO02(rhs) : numericValue.getXmO02(rhs);
    }

    @Override
    public int getSubstring(LuaString rhs) {
        for (int i = 0; i < this.intValue26 && i < rhs.intValue26; i++) {
            byte left = this.byteArray3[this.intValue25 + i];
            byte right = rhs.byteArray3[rhs.intValue25 + i];
            if (left != right)
                return left - right;
        }
        return this.intValue26 - rhs.intValue26;
    }

    @Override
    public LuaValue getCall9() {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getCall9() : numericValue.getCall9();
    }

    @Override
    public LuaString getThis9() {
        return this;
    }

    public void handleWrite6(DataOutputStream dataOutputStream, int index, int len) throws IOException {
        dataOutputStream.write(this.byteArray3, this.intValue25 + index, len);
    }

    @Override
    public LuaValue getXmR0(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmR0(rhs) : numericValue.getXmR0(rhs);
    }

    @Override
    public LuaValue getCall10() {
        return LuaLong.getXmI2(this.intValue26);
    }

    @Override
    public LuaValue getXmR2(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmR2(rhs) : numericValue.getXmR2(rhs);
    }

    @Override
    public int getIntValue262() {
        return this.intValue26;
    }

    @Override
    public LuaValue getXmT0(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmT0(rhs) : numericValue.getXmT0(rhs);
    }

    @Override
    public boolean isXmU1(LuaValue rhs) {
        if (rhs.isN1()) {
            return rhs.getSubstring(this) > 0;
        }
        return super.isXmU1(rhs);
    }

    @Override
    public boolean isXmV1(LuaValue rhs) {
        if (rhs.isN1()) {
            return rhs.getSubstring(this) >= 0;
        }
        return super.isXmV1(rhs);
    }

    @Override
    public double getDoubleValue() {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getDoubleValue() : numericValue.getDoubleValue();
    }

    @Override
    public double getDoubleValue2() {
        return numberValue().getDoubleValue2();
    }

    @Override
    public LuaValue getXmY1(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmY1(rhs) : numericValue.getXmY1(rhs);
    }

    @Override
    public int getXmY22() {
        return numberValue().getXmY22();
    }

    @Override
    public LuaValue getXmZ1(LuaValue rhs) {
        LuaValue numericValue = numberValue();
        return numericValue.isL1() ? super.getXmZ1(rhs) : numericValue.getXmZ1(rhs);
    }

    @Override
    public long getXmZ22() {
        return numberValue().getXmZ22();
    }

    /** A {@link LuaString} copy flagged as deprecated (reported by {@code isD1()}). */
    static class DeprecatedLuaString extends LuaString {
        public DeprecatedLuaString(byte[] bytes, int offset, int length) {
            super(bytes, offset, length, null);
        }

        @Override
        public boolean isD1() {
            return true;
        }
    }

}

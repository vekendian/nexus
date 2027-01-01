package org.vekendian.nexus.lua.lib;

import java.util.Arrays;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;


/** Lua {@code utf8} library plus shared UTF-8 decoding and argument-error helpers. */
public class Utf8Lib extends TwoArgFunction {
    static void handleX2(String functionName, int argIndex, int position, int length) {
        LuaValue.getLuaValue22(argIndex, functionName, "'" + position + "': final position out of string length [" + length + "]");
    }

    /** Result of {@link #getArray} for an invalid sequence: length field 5, low bits = byte index. */
    private static final int INVALID_SEQUENCE = 5 << 28;

    /**
     * Decodes one UTF-8 character at {@code bytes[pos]}. Returns {@code (byteLength << 28) | codepoint},
     * or {@code INVALID_SEQUENCE | pos} for malformed, overlong or out-of-range sequences.
     */
    static int getArray(byte[] bytes, int pos, int limit) {
        int byteLength;
        int codepoint = bytes[pos] & 0xFF;
        int minCodepoint = 0x7F;
        if (codepoint <= 0x7F) {
            minCodepoint = -1;
            byteLength = 1;
        } else {
            if (codepoint < 0xC0) {
                return pos | INVALID_SEQUENCE;
            }
            if (codepoint < 0xE0) {
                codepoint ^= 0xC0;
                byteLength = 2;
            } else if (codepoint < 0xF0) {
                codepoint ^= 0xE0;
                byteLength = 3;
                minCodepoint = 0x7FF;
            } else {
                if (codepoint >= 0xF8) {
                    return pos | INVALID_SEQUENCE;
                }
                codepoint ^= 0xF0;
                byteLength = 4;
                minCodepoint = 0xFFFF;
            }
        }
        for (int index = 1; index < byteLength; index++) {
            if (index >= limit) {
                return pos | INVALID_SEQUENCE;
            }
            int continuation = bytes[pos + index];
            if ((continuation & 0xC0) != 0x80) {
                return pos | INVALID_SEQUENCE;
            }
            codepoint = (codepoint << 6) | (continuation & 0x3F);
        }
        if (codepoint > 0x10FFFF || codepoint <= minCodepoint) {
            return pos | INVALID_SEQUENCE;
        }
        return (byteLength << 28) | codepoint;
    }

    static LuaValueException getLuaValueException(int bytePos) {
        return new LuaValueException("invalid UTF-8 code at " + (bytePos + 1) + " byte");
    }

    static void handleA3(String functionName, int argIndex, int position, int length) {
        LuaValue.getLuaValue22(argIndex, functionName, "'" + position + "': position out of range [1; " + length + "]");
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        LuaTable utf8Table = new LuaTable();
        utf8Table.handleI2("char", new _char());
        utf8Table.handleI2("charpattern", LuaString.getLuaString5(new byte[]{91, 0, 45, 127, -62, 45, -12, 93, 91, -128, 45, -65, 93, 42}));
        utf8Table.handleI2("codes", new Codes());
        utf8Table.handleI2("codepoint", new Codepoint());
        utf8Table.handleI2("len", new Len());
        utf8Table.handleI2("offset", new Offset());
        env.handleI2("utf8", utf8Table);
        if (!env.getLuaValue29("package").isL1()) {
            env.getLuaValue29("package").getLuaValue29("loaded").handleI2("utf8", utf8Table);
        }
        return LuaValue.LUA_VALUE5;
    }

    /** Lua {@code utf8.char(...)}: encodes code points as a UTF-8 string. */
    static final class _char extends VarArgFunction {
        _char() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            int byteLength;
            int leadMask;
            int count = args.getU();
            if (count == 0) {
                return LuaValue.LUA_STRING59;
            }
            int capacity = count * 4;
            byte[] bytes = new byte[capacity];
            int length = 0;
            for (int argIndex = 1; argIndex <= count; argIndex++) {
                int codepoint = args.getD(argIndex);
                if (codepoint < 0 || codepoint > 1114111) {
                    LuaValue.getLuaValue22(argIndex, getT2(), "'" + codepoint + "': value out of range [0; 1114111]");
                }
                if (codepoint <= 127) {
                    byteLength = 1;
                    leadMask = 0;
                } else if (codepoint <= 2047) {
                    byteLength = 2;
                    leadMask = 192;
                } else if (codepoint <= 65535) {
                    byteLength = 3;
                    leadMask = 224;
                } else {
                    byteLength = 4;
                    leadMask = 240;
                }
                for (int index = byteLength - 1; index > 0; index--) {
                    bytes[length + index] = (byte) ((codepoint & 63) | 128);
                    codepoint >>= 6;
                }
                bytes[length] = (byte) (codepoint | leadMask);
                length += byteLength;
            }
            if (length < capacity) {
                bytes = Arrays.copyOf(bytes, length);
            }
            return LuaString.getLuaString6(bytes, 0, length);
        }
    }

    /** Lua {@code utf8.codepoint(s [, i [, j]])}: returns the code points of the characters starting in {@code s[i..j]}. */
    static final class Codepoint extends VarArgFunction {
        Codepoint() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaString text = args.getLuaString13(1);
            int length = text.intValue26;
            int start = StringLib.getC3(args.getY3(2, 1), length);
            int end = StringLib.getC3(args.getY3(3, start), length);
            if (start < 1 || start > length + 1) {
                Utf8Lib.handleA3(getT2(), 2, start, length);
            }
            if (end > length) {
                Utf8Lib.handleX2(getT2(), 3, end, length);
            }
            if (start > end) {
                return LuaValue.LUA_VALUE6;
            }
            int capacity = (end - start) + 1;
            LuaValue[] codepoints = new LuaValue[capacity];
            byte[] bytes = text.byteArray3;
            int offset = text.intValue25;
            int limit = text.intValue26 + offset;
            int pos = start - 1;
            int count = 0;
            while (pos < end) {
                int decoded = Utf8Lib.getArray(bytes, offset + pos, limit);
                int byteLength = decoded >> 28;
                int codepoint = decoded & 0x0FFFFFFF;
                if (byteLength == 5) {
                    throw Utf8Lib.getLuaValueException((codepoint - offset) + 1);
                }
                pos += byteLength;
                codepoints[count] = LuaValue.getLuaLong(codepoint);
                count++;
            }
            if (count == 0) {
                return LuaValue.LUA_VALUE6;
            }
            if (count < capacity) {
                codepoints = Arrays.copyOf(codepoints, count);
            }
            return LuaValue.getVarargs24(codepoints);
        }
    }

    /** Lua {@code utf8.codes(s)}: returns an iterator over the code points of a string. */
    static final class Codes extends VarArgFunction {
        Codes() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            return new CodesAux(args.getLuaString13(1));
        }
    }

    /** Lua {@code utf8.len(s [, i [, j]])}: counts UTF-8 characters, or returns nil plus the position of the first invalid byte. */
    static final class Len extends VarArgFunction {
        Len() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaString text = args.getLuaString13(1);
            int length = text.intValue26;
            int start = StringLib.getC3(args.getY3(2, 1), length);
            int end = StringLib.getC3(args.getY3(3, -1), length);
            if (start < 1 || start > length + 1) {
                Utf8Lib.handleA3(getT2(), 2, start, length);
            }
            if (end > length) {
                Utf8Lib.handleX2(getT2(), 3, end, length);
            }
            if (start > end) {
                return LuaValue.LUA_NUMBER;
            }
            byte[] bytes = text.byteArray3;
            int offset = text.intValue25;
            int limit = text.intValue26 + offset;
            int pos = start - 1;
            int count = 0;
            while (pos < end) {
                int decoded = Utf8Lib.getArray(bytes, offset + pos, limit);
                int byteLength = decoded >> 28;
                if (byteLength == 5) {
                    return LuaValue.getVarargs23(LuaValue.LUA_VALUE5, LuaValue.getLuaLong(((0x0FFFFFFF & decoded) - offset) + 1));
                }
                pos += byteLength;
                count++;
            }
            return LuaValue.getLuaLong(count);
        }
    }

    /** Lua {@code utf8.offset(s, n [, i])}: returns the byte position where the n-th character (relative to {@code i}) starts. */
    static final class Offset extends VarArgFunction {
        Offset() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaString text = args.getLuaString13(1);
            int length = text.intValue26;
            int n = args.getD(2);
            int start = StringLib.getC3(args.getY3(3, n >= 0 ? 1 : length + 1), length);
            if (start < 1 || start > length + 1) {
                Utf8Lib.handleA3(getT2(), 3, start, length);
            }
            byte[] bytes = text.byteArray3;
            int offset = text.intValue25;
            int pos = start - 1;
            if (n == 0) {
                while (pos > 0 && pos < length && (bytes[offset + pos] & 192) == 128) {
                    pos--;
                }
            } else {
                if (pos < length) {
                    int bytePos = offset + pos;
                    if ((bytes[bytePos] & 192) == 128) {
                        throw new LuaValueException("initial position (" + pos + ") is a continuation byte (0x" + Integer.toHexString(bytes[bytePos] & 255) + ")");
                    }
                }
                if (n < 0) {
                    while (n < 0 && pos > 0) {
                        do {
                            pos--;
                            if (pos <= 0 || pos >= length) {
                                break;
                            }
                        } while ((bytes[offset + pos] & 192) == 128);
                        n++;
                    }
                } else {
                    while (true) {
                        n--;
                        if (n <= 0 || pos >= length) {
                            break;
                        }
                        do {
                            pos++;
                            if (pos < 0 || pos >= length) {
                                break;
                            }
                        } while ((bytes[offset + pos] & 192) == 128);
                    }
                }
            }
            return n == 0 ? LuaValue.getLuaLong(pos + 1) : LuaValue.LUA_VALUE5;
        }
    }

    /** Iterator returned by {@code utf8.codes}: yields (byte position, code point) pairs. */
    static class CodesAux extends VarArgFunction {
        private int position = 0;
        private final LuaString source;

        public CodesAux(LuaString text) {
            this.source = text;
        }

        @Override
        public Varargs invoke(Varargs args) {
            int pos = position;
            LuaString text = source;
            int offset = text.intValue25;
            int end = text.intValue26 + offset;
            if (pos >= end) {
                return LuaValue.LUA_VALUE5;
            }
            int decoded = Utf8Lib.getArray(text.byteArray3, offset + pos, end);
            int byteLength = decoded >> 28;
            int codepoint = decoded & 0x0FFFFFFF;
            if (byteLength == 5) {
                // invalid sequence: the low bits hold the absolute byte index
                throw Utf8Lib.getLuaValueException((codepoint - source.intValue25) + 1);
            }
            position = byteLength + pos;
            return LuaValue.getVarargs23(LuaValue.getLuaLong(pos + 1), LuaValue.getLuaLong(codepoint));
        }
    }

}

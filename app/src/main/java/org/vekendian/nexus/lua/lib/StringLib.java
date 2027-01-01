package org.vekendian.nexus.lua.lib;


import java.nio.ByteOrder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;

import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.lua.LuaClosure;
import org.vekendian.nexus.lua.LuaDouble;
import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaLong;
import org.vekendian.nexus.lua.LuaNumber;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.compiler.DumpState;
import org.vekendian.nexus.lua.runtime.LuaBuffer;
import org.vekendian.nexus.util.ToolsHelper11;


/** Lua {@code string} library: registers the string functions and holds shared pattern/pack helpers. */
public class StringLib extends TwoArgFunction {
    /** Characters that make a pattern "special"; patterns without them are searched as plain text by find. */
    private static final LuaString SPECIAL_PATTERN_CHARS = LuaValue.getLuaString11("^$*+?.([%-");
    /**
     * Character-class bits for ASCII codes: 1 alpha, 2 lower, 4 upper, 8 digit, 16 punctuation,
     * 32 space, 64 control, 0x80 hex digit.
     */
    static final byte[] BYTE_ARRAY = new byte[256];

    static {
        for (int code = 0; code < 128; code++) {
            char ch = (char) code;
            byte classes = (byte) (((ch < ' ' || ch == 127) ? 64 : 0) | (Character.isDigit(ch) ? 8 : 0) | (Character.isLowerCase(ch) ? 2 : 0) | (Character.isUpperCase(ch) ? 4 : 0));
            if ((ch >= 'a' && ch <= 'f') || (ch >= 'A' && ch <= 'F') || (ch >= '0' && ch <= '9')) {
                classes = (byte) (classes | (-128));
            }
            if ((ch >= '!' && ch <= '/') || (ch >= ':' && ch <= '@') || (ch >= '[' && ch <= '`') || (ch >= '{' && ch <= '~')) {
                classes = (byte) (classes | 16);
            }
            if ((classes & 6) != 0) {
                classes = (byte) (classes | 1);
            }
            BYTE_ARRAY[code] = classes;
        }
        byte[] table = BYTE_ARRAY;
        table[' '] = 32;
        table['\r'] = (byte) (table['\r'] | 32);
        table['\n'] = (byte) (table['\n'] | 32);
        table['\t'] = (byte) (table['\t'] | 32);
        table[11] = (byte) (table[11] | 32);
        table['\f'] = (byte) (table['\f'] | 32);
    }

    /** Appends {@code text} as a quoted Lua string literal (used by {@code string.format("%q")}). */
    static void handleLuaValueHelper(LuaBuffer builder, LuaString text) {
        builder.appendByte((byte) '"');
        int length = text.getIntValue262();
        for (int index = 0; index < length; index++) {
            int ch = text.getG3(index);
            if (ch == '\n' || ch == '"' || ch == '\\') {
                builder.appendByte((byte) '\\');
            } else if (ch <= 31 || ch == 127) {
                builder.appendByte((byte) '\\');
                int next = index + 1;
                if (next == length || text.getG3(next) < '0' || text.getG3(next) > '9') {
                    builder.appendString(Integer.toString(ch));
                } else {
                    // a digit follows: emit a fixed three-digit escape so it is not absorbed
                    builder.appendByte((byte) '0');
                    builder.appendByte((byte) ((char) ((ch / 10) + '0')));
                    ch = (char) ((ch % 10) + '0');
                }
            }
            builder.appendByte((byte) ch);
        }
        builder.appendByte((byte) '"');
    }

    /**
     * Reads the next pack option and computes the padding needed before it ({@code state.intValue4})
     * given the current offset {@code totalSize}; 'X' takes its alignment from the following option.
     */
    static byte getStringLibMain(StringLibMainService state, int totalSize) {
        byte option = getCharAt5(state);
        int alignment = state.intValue3;
        if (option == 8) {
            if (state.text.length() <= state.intValue2) {
                LuaValue.getLuaValue21(1, "no next option for option 'X' at pos " + state.intValue2);
            }
            if (getCharAt5(state) == 4 || (alignment = state.intValue3) == 0) {
                LuaValue.getLuaValue21(1, ToolsHelper11.getF("invalid next option '%c' for option 'X' at pos %d", Character.valueOf(state.charValue), Integer.valueOf(state.intValue2)));
            }
            state.intValue5 = 0;
        }
        if (alignment <= 1 || option == 4) {
            state.intValue4 = 0;
            return option;
        }
        int maxAlign = state.intValue;
        if (alignment > maxAlign) {
            state.intValue3 = maxAlign;
            alignment = maxAlign;
        }
        int mask = alignment - 1;
        if ((alignment & mask) != 0) {
            LuaValue.getLuaValue21(1, ToolsHelper11.getF("format option '%c' asks for alignment not power of 2 at pos %d", Character.valueOf(state.charValue), Integer.valueOf(state.intValue2)));
        }
        state.intValue4 = (alignment - (totalSize & mask)) & mask;
        return option;
    }

    /**
     * Parses an optional decimal size at the current format position, returning {@code defaultValue}
     * when absent; with {@code checkLimits} the size must be in [1, 8].
     */
    static int getCharAt6(StringLibMainService state, int defaultValue, boolean checkLimits) {
        char ch;
        String format = state.text;
        int formatLength = format.length();
        int pos = state.intValue2;
        if (pos < formatLength && (ch = format.charAt(pos)) <= '9' && ch >= '0') {
            defaultValue = 0;
            do {
                defaultValue = (defaultValue * 10) + (ch - '0');
                pos++;
                if (pos >= formatLength || (ch = format.charAt(pos)) > '9' || ch < '0') {
                    break;
                }
            } while (defaultValue <= 214748363);
            state.intValue2 = pos;
        }
        if (checkLimits && (defaultValue > 8 || defaultValue <= 0)) {
            LuaValue.getLuaValue19(ToolsHelper11.getF("integral size (%d) out of limits [1,%d] at pos %d", Integer.valueOf(defaultValue), 8, Integer.valueOf(state.intValue2)));
        }
        return defaultValue;
    }

    /**
     * Consumes one format option, setting its size ({@code intValue5}) and natural alignment ({@code intValue3}).
     * Returns the option kind: 0 none, 1 signed int, 2 unsigned int, 3 float, 4 fixed string, 5 length-prefixed
     * string, 6 zero-terminated string, 7 padding byte, 8 'X' alignment, 9 double, 10 Lua number.
     */
    static byte getCharAt5(StringLibMainService state) {
        String format = state.text;
        int pos = state.intValue2;
        state.intValue2 = pos + 1;
        char option = format.charAt(pos);
        state.charValue = option;
        try {
            switch (option) {
                case ' ':
                    break;
                case '!':
                    state.intValue = getCharAt6(state, state.byteValue, true);
                    break;
                case '<':
                case '=':
                    state.flag = true;
                    break;
                case '>':
                    state.flag = false;
                    break;
                case 'B':
                    state.intValue5 = 1;
                    state.intValue3 = 1;
                    return (byte) 2;
                case 'H':
                    state.intValue5 = 2;
                    state.intValue3 = 2;
                    return (byte) 2;
                case 'I': {
                    int intSize = getCharAt6(state, 4, true);
                    state.intValue5 = intSize;
                    state.intValue3 = intSize < 8 ? intSize : 4;
                    return (byte) 2;
                }
                case 'J':
                case 'L':
                    state.intValue5 = 8;
                    state.intValue3 = 4;
                    return (byte) 2;
                case 'T': {
                    byte nativeSize = state.byteValue;
                    state.intValue5 = nativeSize;
                    state.intValue3 = nativeSize < 8 ? nativeSize : 4;
                    return (byte) 2;
                }
                case 'X':
                    state.intValue5 = 0;
                    state.intValue3 = 0;
                    return (byte) 8;
                case 'b':
                    state.intValue5 = 1;
                    state.intValue3 = 1;
                    return (byte) 1;
                case 'c': {
                    int charCount = getCharAt6(state, -1, false);
                    if (charCount == -1) {
                        LuaValue.getLuaValue19("missing size for format option 'c' at pos " + state.intValue2);
                    }
                    state.intValue5 = charCount;
                    state.intValue3 = 1;
                    return (byte) 4;
                }
                case 'd':
                    state.intValue5 = 8;
                    state.intValue3 = 4;
                    return (byte) 9;
                case 'f':
                    state.intValue5 = 4;
                    state.intValue3 = 4;
                    return (byte) 3;
                case 'h':
                    state.intValue5 = 2;
                    state.intValue3 = 2;
                    return (byte) 1;
                case 'i': {
                    int intSize = getCharAt6(state, 4, true);
                    state.intValue5 = intSize;
                    state.intValue3 = intSize < 8 ? intSize : 4;
                    return (byte) 1;
                }
                case 'j':
                case 'l':
                    state.intValue5 = 8;
                    state.intValue3 = 4;
                    return (byte) 1;
                case 'n':
                    state.intValue5 = 9;
                    state.intValue3 = 4;
                    return (byte) 10;
                case 's': {
                    int lengthSize = getCharAt6(state, state.byteValue, true);
                    state.intValue5 = lengthSize;
                    state.intValue3 = lengthSize < 8 ? lengthSize : 4;
                    return (byte) 5;
                }
                case 'x':
                    state.intValue5 = 1;
                    state.intValue3 = 1;
                    return (byte) 7;
                case 'z':
                    state.intValue5 = 0;
                    state.intValue3 = 0;
                    return (byte) 6;
                default:
                    LuaValue.getLuaValue19(ToolsHelper11.getF("invalid format option '%c' at pos %d", Character.valueOf(option), Integer.valueOf(state.intValue2)));
                    break;
            }
            state.intValue5 = 0;
            state.intValue3 = 0;
            return (byte) 0;
        } catch (Throwable e) {
            state.intValue5 = 0;
            state.intValue3 = option == 'c' ? 1 : 0;
            throw e;
        }
    }

    /** Appends the low {@code state.intValue5} bytes of {@code value} in the state's byte order. */
    static void handleOrder(StringLibMainService state, LuaBuffer builder, long value) {
        state.byteBuffer.order(state.flag ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN).putLong(0, value);
        builder.appendBytes(state.byteArray, state.flag ? 0 : 8 - state.intValue5, state.intValue5);
    }

    /** Converts a possibly negative (end-relative) 1-based string position into an absolute one. */
    static int getC3(int position, int length) {
        return position >= 0 ? position : length + position + 1;
    }

    /** Shared implementation of {@code string.find} ({@code isFind}) and {@code string.match}. */
    static Varargs getVarargs5(Varargs args, boolean isFind) {
        LuaString source = args.getLuaString13(1);
        LuaString pattern = args.getLuaString13(2);
        int sourceLength = source.getIntValue262();
        int init = getC3(args.getY3(3, 1), sourceLength);
        if (init < 1) {
            init = 1;
        } else if (init > sourceLength + 1) {
            return LuaValue.LUA_VALUE5;
        }
        int start = init - 1;
        if (isFind && (args.getLuaValue37(4).isFlag122() || pattern.getLuaString8(SPECIAL_PATTERN_CHARS) == -1)) {
            int plainPos = source.getLuaString7(pattern, start);
            if (plainPos != -1) {
                return LuaValue.getVarargs23(LuaValue.getLuaLong(plainPos + 1), LuaValue.getLuaLong(plainPos + pattern.getIntValue262()));
            }
            return LuaValue.LUA_VALUE5;
        }
        StringLibLuaString2 matcher = new StringLibLuaString2(args, source, pattern);
        boolean anchored = pattern.getIntValue262() > 0 && pattern.getG3(0) == '^';
        int patternStart = anchored ? 1 : 0;
        while (true) {
            matcher.runXmPRun();
            int matchEnd = matcher.getXmGRun(start, patternStart);
            if (matchEnd != -1) {
                return isFind ? LuaValue.getVarargs22(LuaValue.getLuaLong(start + 1), LuaValue.getLuaLong(matchEnd), matcher.getXmNRun(false, start, matchEnd)) : matcher.getXmNRun(true, start, matchEnd);
            }
            if (start >= sourceLength || anchored) {
                return LuaValue.LUA_VALUE5;
            }
            start++;
        }
    }

    /** Reads a {@code state.intValue5}-byte integer at {@code offset} of {@code data} in the state's byte order. */
    static long getLong(StringLibMainService state, LuaString data, int offset, boolean signed) {
        int size = state.intValue5;
        if (size == 1) {
            long byteValue = data.byteArray3[data.intValue25 + offset];
            return signed ? byteValue : byteValue & 255;
        }
        byte[] buffer = state.byteArray;
        int destOffset = 0;
        if (size < 8) {
            // zero the bytes of the 8-byte buffer that the value does not cover
            if (state.flag) {
                for (int index = size; index < 8; index++) {
                    buffer[index] = 0;
                }
            } else {
                destOffset = 8 - size;
                for (int index = destOffset - 1; index >= 0; index--) {
                    buffer[index] = 0;
                }
            }
        }
        data.handleArraycopy2(offset, buffer, destOffset, size);
        long raw = state.byteBuffer.order(state.flag ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN).getLong(0);
        if (size >= 8 || !signed) {
            return raw;
        }
        long signBit = 1L << ((size * 8) - 1);
        return (raw ^ signBit) - signBit;
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        LuaTable stringTable = new LuaTable();
        stringTable.handleI2("byte", new _byte());
        stringTable.handleI2("char", new _char());
        stringTable.handleI2("dump", new Dump());
        stringTable.handleI2("find", new Find());
        stringTable.handleI2("format", new Format());
        stringTable.handleI2("gmatch", new Gmatch());
        stringTable.handleI2("gsub", new Gsub());
        stringTable.handleI2("len", new Len());
        stringTable.handleI2("lower", new Lower());
        stringTable.handleI2("match", new Match());
        stringTable.handleI2("pack", new Pack());
        stringTable.handleI2("packsize", new Packsize());
        stringTable.handleI2("rep", new Rep());
        stringTable.handleI2("reverse", new Reverse());
        stringTable.handleI2("sub", new Sub());
        stringTable.handleI2("unpack", new Unpack());
        stringTable.handleI2("upper", new Upper());
        env.handleI2("string", stringTable);
        if (!env.getLuaValue29("package").isL1()) {
            env.getLuaValue29("package").getLuaValue29("loaded").handleI2("string", stringTable);
        }
        if (LuaString.luaValue10 == null) {
            LuaString.luaValue10 = LuaValue.getLuaTable8(new LuaValue[]{LuaValue.LUA_STRING33, stringTable});
        }
        return stringTable;
    }

    /** Lua {@code string.byte(s [, i [, j]])}: returns the byte codes of {@code s[i..j]}. */
    static final class _byte extends VarArgFunction {
        _byte() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaString source = args.getLuaString13(1);
            int end = source.intValue26;
            int start = StringLib.getC3(args.getY3(2, 1), end);
            int requestedEnd = StringLib.getC3(args.getY3(3, start), end);
            if (start <= 0) {
                start = 1;
            }
            if (requestedEnd <= end) {
                end = requestedEnd;
            }
            if (start > end) {
                return LuaValue.LUA_VALUE6;
            }
            int count = (end - start) + 1;
            if (start + count <= end) {
                LuaValue.getLuaValue19("string slice too long");
            }
            LuaValue[] codes = new LuaValue[count];
            for (int index = 0; index < count; index++) {
                codes[index] = LuaValue.getLuaLong(source.getG3((start + index) - 1));
            }
            return LuaValue.getVarargs24(codes);
        }
    }

    /** Lua {@code string.char(...)}: builds a string from byte codes in [0, 255]. */
    static final class _char extends VarArgFunction {
        _char() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            int count = args.getU();
            byte[] bytes = new byte[count];
            int index = 0;
            int argIndex = 1;
            while (index < count) {
                int code = args.getD(argIndex);
                if (code < 0 || code >= 256) {
                    LuaValue.getLuaValue21(argIndex, "invalid value for string.char [0; 255]: " + code);
                }
                bytes[index] = (byte) code;
                index++;
                argIndex++;
            }
            return LuaString.getLuaString5(bytes);
        }
    }

    /** Lua {@code string.dump(f [, strip])}: serializes a Lua closure's prototype to a binary chunk. */
    static final class Dump extends VarArgFunction {
        Dump() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaFunction function = args.getLuaFunction2(1);
            if (!(function instanceof LuaClosure)) {
                throw new LuaValueException("unable to dump given function");
            }
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            try {
                if (GgNoop.never) {
                    throw new IOException();
                }
                DumpState.dump(((LuaClosure) function).hVar3, out, args.isV(2, false), args.isV(3, false));
                return LuaString.getLuaString5(out.toByteArray());
            } catch (IOException e) {
                return LuaValue.getLuaValue19(e.getMessage());
            }
        }
    }

    /** Lua {@code string.find(s, pattern [, init [, plain]])}: returns the match bounds plus captures. */
    static final class Find extends VarArgFunction {
        Find() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            return StringLib.getVarargs5(args, true);
        }
    }

    /** Lua {@code string.format(fmt, ...)}: printf-style formatting of Lua values. */
    static final class Format extends VarArgFunction {
        Format() {
        }

        // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
        @Override
        /* ------------------------------------------------------------- *
         *  .method public invoke(Lluaj/Varargs;)Lluaj/Varargs;
         *
         *  Translated from the original dex code into plain java.
         *  Every dalvik instruction becomes one java statement, the
         *  register file lives in the state object below and the
         *  control flow is a switch over the instruction index.
         * ------------------------------------------------------------- */
        public Varargs invoke(Varargs varargs) {
            xm_invokeState st = new xm_invokeState();
            st.v13o = this;
            st.v14o = varargs;
            return xm_invoke_run(st);
        }

        @SuppressWarnings("unchecked")
        private static <T extends Throwable> void xm_invoke_rethrow(Throwable t) throws T {
            throw (T) t;
        }

        private static final class xm_invokeState {
            int intValue;
            int resultI;
            long resultJ;
            double resultD;
            Object resultO;
            int tmpI;
            long tmpJ;
            double tmpD;
            Object tmpO;
            Throwable throwable;
            int v0i;
            long v0j;
            Object v0o;
            double v0d;
            int v1i;
            long v1j;
            Object v1o;
            double v1d;
            int v2i;
            long v2j;
            Object v2o;
            double v2d;
            int v3i;
            long v3j;
            Object v3o;
            double v3d;
            int v4i;
            long v4j;
            Object v4o;
            double v4d;
            int v5i;
            long v5j;
            Object v5o;
            double v5d;
            int v6i;
            long v6j;
            Object v6o;
            double v6d;
            int v7i;
            long v7j;
            Object v7o;
            double v7d;
            int v8i;
            long v8j;
            Object v8o;
            double v8d;
            int v9i;
            long v9j;
            Object v9o;
            double v9d;
            int v10i;
            long v10j;
            Object v10o;
            double v10d;
            int v12i;
            long v12j;
            Object v12o;
            double v12d;
            Object v13o;
            int v14i;
            long v14j;
            Object v14o;
            double v14d;
        }

        private static Varargs xm_invoke_run(xm_invokeState st) {
            int pc = st.intValue;
            Object resultO = st.resultO;
            int tmpI = st.tmpI;
            long tmpJ = st.tmpJ;
            double tmpD = st.tmpD;
            Object tmpO = st.tmpO;
            Throwable throwable = st.throwable;
            int v0i = st.v0i;
            Object v0o = st.v0o;
            Object v1o = st.v1o;
            int v2i = st.v2i;
            Object v3o = st.v3o;
            int v4i = st.v4i;
            Object v4o = st.v4o;
            int v5i = st.v5i;
            Object v5o = st.v5o;
            int v6i = st.v6i;
            int v7i = st.v7i;
            int v8i = st.v8i;
            long v8j = st.v8j;
            Object v8o = st.v8o;
            double v8d = st.v8d;
            int v9i = st.v9i;
            Object v9o = st.v9o;
            int v10i = st.v10i;
            long v10j = st.v10j;
            Object v10o = st.v10o;
            int v12i = st.v12i;
            Object v12o = st.v12o;
            Object v14o = st.v14o;
            while (true) {
                try {
                switch (pc) {
                    default: {
                        v0i = 1;
                        v0o = null;
                        pc = 1;
                        tmpO = ((Varargs) v14o).getLuaString13(v0i);
                        v1o = tmpO;
                        pc = 3;
                        tmpI = ((LuaString) v1o).getIntValue262();
                        v2i = tmpI;
                        pc = 6;
                        v3o = new LuaBuffer(v2i);
                        v4i = 0;
                        v4o = null;
                        v5i = 0;
                        v6i = 1;
                        L10: while (true) {
                            if (v5i >= v2i) {
                                pc = 135;
                                tmpO = ((LuaBuffer) v3o).toLuaString();
                                v14o = tmpO;
                                resultO = v14o;
                                return (Varargs) resultO;
                            } else {
                                v7i = v5i + 1;
                                pc = 12;
                                tmpI = ((LuaString) v1o).getG3(v5i);
                                v8i = tmpI;
                                v8o = null;
                                v9i = 10;
                                v9o = null;
                                M131: {
                                    M117: {
                                        if ((v8i == v9i && v8o == v9o)) {
                                            v5o = "\n";
                                            break M117;
                                        } else {
                                            v9i = 37;
                                            v9o = null;
                                            if ((v8i == v9i && v8o == v9o)) {
                                                if (v7i >= v2i) {
                                                    break M131;
                                                } else {
                                                    pc = 22;
                                                    tmpI = ((LuaString) v1o).getG3(v7i);
                                                    v8i = tmpI;
                                                    v8o = null;
                                                    if ((v8i != v9i || v8o != v9o)) {
                                                        v6i = v6i + 1;
                                                        pc = 30;
                                                        v5o = new StringLibLuaString((Varargs) v14o, (LuaString) v1o, v7i);
                                                        pc = 31;
                                                        v8i = ((StringLibLuaString) v5o).intValue4;
                                                        v7i = v7i + v8i;
                                                        pc = 33;
                                                        v8i = ((StringLibLuaString) v5o).intValue3;
                                                        M128: {
                                                            M124: {
                                                                switch (v8i) {
                                                                    case 65: {
                                                                        break M128;
                                                                    }
                                                                    case 69: {
                                                                        break M128;
                                                                    }
                                                                    case 71: {
                                                                        break M128;
                                                                    }
                                                                    case 88: {
                                                                        break M124;
                                                                    }
                                                                    case 97: {
                                                                        break M128;
                                                                    }
                                                                    case 105: {
                                                                        break M124;
                                                                    }
                                                                    case 111: {
                                                                        break M124;
                                                                    }
                                                                    case 113: {
                                                                        pc = 71;
                                                                        tmpO = ((Varargs) v14o).getLuaValue37(v6i);
                                                                        v5o = tmpO;
                                                                        pc = 73;
                                                                        tmpI = ((LuaValue) v5o).getIntValue13();
                                                                        v8i = tmpI;
                                                                        v8o = null;
                                                                        M121: {
                                                                            if (v8i == 0 && v8o == null) {
                                                                                break M121;
                                                                            } else {
                                                                                if ((v8i == v0i && v8o == v0o)) {
                                                                                    break M121;
                                                                                } else {
                                                                                    v9i = 3;
                                                                                    v9o = null;
                                                                                    if ((v8i == v9i && v8o == v9o)) {
                                                                                        v8i = (v5o instanceof LuaDouble) ? 1 : 0;
                                                                                        v8o = null;
                                                                                        if (v8i == 0 && v8o == null) {
                                                                                            v8i = (v5o instanceof LuaLong) ? 1 : 0;
                                                                                            v8o = null;
                                                                                            M119: {
                                                                                                if (v8i == 0 && v8o == null) {
                                                                                                    break M119;
                                                                                                } else {
                                                                                                    pc = 111;
                                                                                                    tmpJ = ((LuaValue) v5o).getXmZ22();
                                                                                                    v8j = tmpJ;
                                                                                                    v10j = 0x8000000000000000L;
                                                                                                    v12i = Long.compare(v8j, v10j);
                                                                                                    v12o = null;
                                                                                                    if (v12i != 0 || v12o != null) {
                                                                                                        break M119;
                                                                                                    } else {
                                                                                                        v5o = "0x8000000000000000";
                                                                                                        break M117;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            pc = 119;
                                                                                            tmpO = ((LuaBuffer) v3o).appendValue((LuaValue) v5o);
                                                                                            break M131;
                                                                                        } else {
                                                                                            M105: {
                                                                                                if (v4i != 0 || v4o != null) {
                                                                                                    break M105;
                                                                                                } else {
                                                                                                    v8o = "%a";
                                                                                                    pc = 102;
                                                                                                    tmpO = LuaString.getBytes((String) v8o);
                                                                                                    v8o = tmpO;
                                                                                                    pc = 104;
                                                                                                    v4o = new StringLibLuaString((Varargs) v14o, (LuaString) v8o, v0i);
                                                                                                    v4i = 0;
                                                                                                    break M105;
                                                                                                }
                                                                                            }
                                                                                            pc = 105;
                                                                                            tmpD = ((LuaValue) v5o).getDoubleValue();
                                                                                            v8d = tmpD;
                                                                                            pc = 107;
                                                                                            ((StringLibLuaString) v4o).handleXmBRun((LuaBuffer) v3o, v8d);
                                                                                            break M131;
                                                                                        }
                                                                                    } else {
                                                                                        v9i = 4;
                                                                                        v9o = null;
                                                                                        if ((v8i == v9i && v8o == v9o)) {
                                                                                            pc = 93;
                                                                                            tmpO = ((Varargs) v14o).getLuaString13(v6i);
                                                                                            v5o = tmpO;
                                                                                            pc = 95;
                                                                                            StringLib.handleLuaValueHelper((LuaBuffer) v3o, (LuaString) v5o);
                                                                                            break M131;
                                                                                        } else {
                                                                                            pc = 82;
                                                                                            v8o = new StringBuilder();
                                                                                            v9o = "'";
                                                                                            pc = 84;
                                                                                            tmpO = ((StringBuilder) v8o).append((String) v9o);
                                                                                            pc = 85;
                                                                                            tmpO = ((StringBuilder) v8o).append(v5o);
                                                                                            v5o = "': value has no literal form";
                                                                                            pc = 87;
                                                                                            tmpO = ((StringBuilder) v8o).append((String) v5o);
                                                                                            pc = 88;
                                                                                            tmpO = ((StringBuilder) v8o).toString();
                                                                                            v5o = tmpO;
                                                                                            v8o = "string.format";
                                                                                            pc = 91;
                                                                                            tmpO = LuaValue.getLuaValue22(v6i, (String) v8o, (String) v5o);
                                                                                            break M131;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        pc = 121;
                                                                        tmpO = ((LuaValue) v5o).getIndexOf4();
                                                                        v5o = tmpO;
                                                                        break M117;
                                                                    }
                                                                    case 115: {
                                                                        pc = 54;
                                                                        tmpO = ((Varargs) v14o).getLuaValue37(v6i);
                                                                        v8o = tmpO;
                                                                        pc = 56;
                                                                        tmpO = BaseLib.getCall2((LuaValue) v8o);
                                                                        v8o = tmpO;
                                                                        pc = 58;
                                                                        v9i = ((StringLibLuaString) v5o).intValue2;
                                                                        v9o = null;
                                                                        v10i = 0xffffffff;
                                                                        v10o = null;
                                                                        M67: {
                                                                            if ((v9i != v10i || v9o != v10o)) {
                                                                                break M67;
                                                                            } else {
                                                                                pc = 61;
                                                                                tmpI = ((LuaString) v8o).getIntValue262();
                                                                                v9i = tmpI;
                                                                                v10i = 100;
                                                                                if (v9i < v10i) {
                                                                                    break M67;
                                                                                } else {
                                                                                    pc = 65;
                                                                                    tmpO = ((LuaBuffer) v3o).appendLuaString((LuaString) v8o);
                                                                                    break M131;
                                                                                }
                                                                            }
                                                                        }
                                                                        pc = 67;
                                                                        tmpO = ((LuaString) v8o).getThis6();
                                                                        v8o = tmpO;
                                                                        pc = 69;
                                                                        ((StringLibLuaString) v5o).handleXmDRun((LuaBuffer) v3o, (LuaString) v8o);
                                                                        break M131;
                                                                    }
                                                                    case 117: {
                                                                        break M124;
                                                                    }
                                                                    case 120: {
                                                                        break M124;
                                                                    }
                                                                    default: {
                                                                        switch (v8i) {
                                                                            case 99: {
                                                                                pc = 49;
                                                                                tmpI = ((Varargs) v14o).getD(v6i);
                                                                                v8i = tmpI;
                                                                                v8i = (byte) v8i;
                                                                                pc = 52;
                                                                                ((StringLibLuaString) v5o).handleXmARun((LuaBuffer) v3o, (byte) v8i);
                                                                                break M131;
                                                                            }
                                                                            case 100: {
                                                                                break M124;
                                                                            }
                                                                            case 101: {
                                                                                break M128;
                                                                            }
                                                                            case 102: {
                                                                                break M128;
                                                                            }
                                                                            case 103: {
                                                                                break M128;
                                                                            }
                                                                            default: {
                                                                                pc = 37;
                                                                                v8o = new StringBuilder();
                                                                                v9o = "invalid option '%";
                                                                                pc = 39;
                                                                                tmpO = ((StringBuilder) v8o).append((String) v9o);
                                                                                pc = 40;
                                                                                v5i = ((StringLibLuaString) v5o).intValue3;
                                                                                v5i = (char) v5i;
                                                                                pc = 42;
                                                                                tmpO = ((StringBuilder) v8o).append((char) v5i);
                                                                                v5o = "' to 'string.format'";
                                                                                pc = 44;
                                                                                tmpO = ((StringBuilder) v8o).append((String) v5o);
                                                                                pc = 45;
                                                                                tmpO = ((StringBuilder) v8o).toString();
                                                                                v5o = tmpO;
                                                                                pc = 47;
                                                                                tmpO = LuaValue.getLuaValue19((String) v5o);
                                                                                break M131;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            pc = 124;
                                                            tmpJ = ((Varargs) v14o).getF(v6i);
                                                            v8j = tmpJ;
                                                            pc = 126;
                                                            ((StringLibLuaString) v5o).handleXmCRun((LuaBuffer) v3o, v8j);
                                                            break M131;
                                                        }
                                                        pc = 128;
                                                        tmpD = ((Varargs) v14o).getB2(v6i);
                                                        v8d = tmpD;
                                                        pc = 130;
                                                        ((StringLibLuaString) v5o).handleXmBRun((LuaBuffer) v3o, v8d);
                                                        break M131;
                                                    } else {
                                                        v5i = v5i + 2;
                                                        pc = 26;
                                                        tmpO = ((LuaBuffer) v3o).appendByte((byte) v9i);
                                                        continue L10;
                                                    }
                                                }
                                            } else {
                                                v5i = (byte) v8i;
                                                pc = 19;
                                                tmpO = ((LuaBuffer) v3o).appendByte((byte) v5i);
                                                break M131;
                                            }
                                        }
                                    }
                                    pc = 117;
                                    tmpO = ((LuaBuffer) v3o).appendString((String) v5o);
                                    break M131;
                                }
                                v5i = v7i;
                                continue L10;
                            }
                        }
                    }
                }
                } catch (Throwable e) {
                    int h = xm_invoke_handler(pc, e);
                    if (h < 0) {
                        xm_invoke_rethrow(e);
                    }
                    throwable = e;
                    pc = h;
                }
            }
        }



        private static final Class<?>[] xm_invoke_ctypes = {
        };
        private static final int[] xm_invoke_handlers = {
        
        };
        private static int xm_invoke_handler(int pc, Throwable obj) {
            for (int i = 0; i < xm_invoke_handlers.length; i += 4) {
                if (pc < xm_invoke_handlers[i] || pc >= xm_invoke_handlers[i + 1]) {
                    continue;
                }
                int ti = xm_invoke_handlers[i + 3];
                if (ti < 0 || xm_invoke_ctypes[ti].isInstance(obj)) {
                    return xm_invoke_handlers[i + 2];
                }
            }
            return -1;
        }
    }

    /** Lua {@code string.gmatch(s, pattern)}: returns an iterator over successive pattern matches. */
    static final class Gmatch extends VarArgFunction {
        Gmatch() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            return new GMatchAux(args, args.getLuaString13(1), args.getLuaString13(2));
        }
    }

    /** Lua {@code string.gsub(s, pattern, repl [, n])}: replaces pattern matches, returning the result and the replacement count. */
    static final class Gsub extends VarArgFunction {
        Gsub() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaString source = args.getLuaString13(1);
            int sourceLength = source.getIntValue262();
            LuaString pattern = args.getLuaString13(2);
            LuaValue replacement = args.getLuaValue37(3);
            int maxReplacements = args.getY3(4, sourceLength + 1);
            int replacements = 0;
            int anchored = (pattern.getIntValue262() <= 0 || pattern.getT2(0) != 94) ? 0 : 1;
            LuaBuffer builder = new LuaBuffer(sourceLength);
            StringLibLuaString2 matcher = new StringLibLuaString2(args, source, pattern);
            int pos = 0;
            int lastMatch = -1;
            while (replacements < maxReplacements) {
                matcher.runXmPRun();
                int matchEnd = matcher.getXmGRun(pos, anchored);
                if (matchEnd != -1 && matchEnd != lastMatch) {
                    replacements++;
                    matcher.handleXmBRun(builder, pos, matchEnd, replacement);
                    pos = matchEnd;
                    lastMatch = pos;
                } else {
                    if (pos >= sourceLength) {
                        break;
                    }
                    builder.appendByte((byte) source.getG3(pos));
                    pos++;
                }
                if (anchored != 0) {
                    break;
                }
            }
            builder.appendLuaString(source.getLuaString10(pos, sourceLength));
            return LuaValue.getVarargs23(builder.toLuaString(), LuaValue.getLuaLong(replacements));
        }
    }

    /** Lua {@code string.len(s)}: returns the byte length of a string. */
    static final class Len extends OneArgFunction {
        Len() {
        }

        @Override
        public LuaValue call(LuaValue text) {
            return text.getThis6().getCall10();
        }
    }

    /** Lua {@code string.lower(s)}: lower-cases a string (US locale). */
    static final class Lower extends OneArgFunction {
        Lower() {
        }

        @Override
        public LuaValue call(LuaValue text) {
            return LuaValue.getLuaString11(text.getXmB0().toLowerCase(Locale.US));
        }
    }

    /** Lua {@code string.match(s, pattern [, init])}: returns the captures of the first match. */
    static final class Match extends VarArgFunction {
        Match() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            return StringLib.getVarargs5(args, false);
        }
    }

    /** Lua {@code string.pack(fmt, v1, ...)}: serializes values into a binary string according to the pack format. */
    static final class Pack extends VarArgFunction {
        Pack() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            String format = args.getE(1);
            StringLibMainService state = new StringLibMainService(format);
            LuaBuffer builder = new LuaBuffer();
            int formatLength = format.length();
            int totalSize = 0;
            int argIndex = 1;
            while (state.intValue2 < formatLength) {
                byte option = StringLib.getStringLibMain(state, totalSize);
                int padding = state.intValue4;
                int size = state.intValue5;
                int newTotal = totalSize + padding + size;
                if (padding > 0) {
                    builder.appendBytes(new byte[padding], 0, padding);
                }
                int nextArg = argIndex + 1;
                switch (option) {
                    case 0:
                    case 8:
                        // option without data (endianness/alignment/'X'): consumes no argument
                        totalSize = newTotal;
                        break;
                    case 1:
                    case 2: {
                        long integer = args.getF(nextArg);
                        if (size < 8) {
                            int bitCount = size * 8;
                            boolean fits;
                            String overflowMessage;
                            if (option == 1) {
                                long limit = 1L << (bitCount - 1);
                                fits = (-limit) <= integer && integer < limit;
                                overflowMessage = "integer overflow";
                            } else {
                                fits = ((~((1L << bitCount) - 1)) & integer) == 0;
                                overflowMessage = "unsigned overflow";
                            }
                            handleX(fits, nextArg, overflowMessage);
                        }
                        StringLib.handleOrder(state, builder, integer);
                        argIndex = nextArg;
                        totalSize = newTotal;
                        break;
                    }
                    case 3:
                        StringLib.handleOrder(state, builder, Float.floatToRawIntBits((float) args.getB2(nextArg)));
                        argIndex = nextArg;
                        totalSize = newTotal;
                        break;
                    case 4: {
                        LuaString data = args.getLuaString13(nextArg);
                        int dataLength = data.getIntValue262();
                        handleX(dataLength <= size, nextArg, "string longer (" + dataLength + ") than given size (" + size + ")");
                        builder.appendLuaString(data);
                        int fill = size - dataLength;
                        if (fill > 0) {
                            builder.appendBytes(new byte[fill], 0, fill);
                        }
                        argIndex = nextArg;
                        totalSize = newTotal;
                        break;
                    }
                    case 5: {
                        LuaString data = args.getLuaString13(nextArg);
                        int dataLength = data.getIntValue262();
                        handleX(size >= state.byteValue || ((long) dataLength) < (1L << (size * 8)), nextArg, "string length (" + dataLength + ") does not fit in given size (" + size + " bytes)");
                        StringLib.handleOrder(state, builder, (long) dataLength);
                        builder.appendLuaString(data);
                        totalSize = newTotal + dataLength;
                        argIndex = nextArg;
                        break;
                    }
                    case 6: {
                        LuaString data = args.getLuaString13(nextArg);
                        int dataLength = data.getIntValue262();
                        handleX(data.getIndexOf4().indexOf(0) == -1, nextArg, "string contains zeros");
                        builder.appendLuaString(data);
                        builder.appendByte((byte) 0);
                        totalSize = newTotal + dataLength + 1;
                        argIndex = nextArg;
                        break;
                    }
                    case 7:
                        builder.appendByte((byte) 0);
                        totalSize = newTotal;
                        break;
                    case 9:
                        StringLib.handleOrder(state, builder, Double.doubleToRawLongBits(args.getB2(nextArg)));
                        argIndex = nextArg;
                        totalSize = newTotal;
                        break;
                    case 10: {
                        // 'n': 8 bytes of raw value followed by one byte flagging integer (1) or float (0)
                        LuaNumber number = args.getLuaNumber4(nextArg);
                        state.intValue5 = 8;
                        boolean isInteger = number instanceof LuaLong;
                        StringLib.handleOrder(state, builder, isInteger ? number.getXmZ22() : Double.doubleToRawLongBits(number.getDoubleValue2()));
                        state.intValue5 = 1;
                        StringLib.handleOrder(state, builder, isInteger ? 1L : 0L);
                        argIndex = nextArg;
                        totalSize = newTotal;
                        break;
                    }
                    default:
                        argIndex = nextArg;
                        totalSize = newTotal;
                        break;
                }
            }
            return builder.toLuaString();
        }
    }

    /** Lua {@code string.packsize(fmt)}: returns the byte size of a fixed-length pack format. */
    static final class Packsize extends VarArgFunction {
        Packsize() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            String format = args.getE(1);
            StringLibMainService state = new StringLibMainService(format);
            int formatLength = format.length();
            int totalSize = 0;
            while (state.intValue2 < formatLength) {
                byte option = StringLib.getStringLibMain(state, totalSize);
                int itemSize = state.intValue5 + state.intValue4;
                handleX(totalSize <= Integer.MAX_VALUE - itemSize, 1, "format result too large at pos " + state.intValue2);
                totalSize += itemSize;
                if (option == 5 || option == 6) {
                    LuaValue.getLuaValue21(1, ToolsHelper11.getF("variable-length format option '%c' at pos %d", Character.valueOf(state.charValue), Integer.valueOf(state.intValue2)));
                }
            }
            return LuaValue.getLuaLong(totalSize);
        }
    }

    /** Lua {@code string.rep(s, n [, sep])}: concatenates {@code n} copies of {@code s} separated by {@code sep}. */
    static final class Rep extends VarArgFunction {
        Rep() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaString text = args.getLuaString13(1);
            int count = args.getD(2);
            if (count <= 0) {
                return LuaValue.LUA_STRING59;
            }
            LuaString separator = args.getLuaString14(3, LuaValue.LUA_STRING59);
            int textLength = text.getIntValue262();
            int separatorLength = separator.getIntValue262();
            int chunkLength = textLength + separatorLength;
            if (chunkLength < textLength || chunkLength > Integer.MAX_VALUE / count) {
                throw new LuaValueException("resulting string too large");
            }
            byte[] dest = new byte[(chunkLength * (count - 1)) + textLength];
            byte[] textBytes = text.byteArray3;
            int textOffset = text.intValue25;
            byte[] separatorBytes = separator.byteArray3;
            int separatorOffset = separator.intValue25;
            int destPos = 0;
            while (true) {
                System.arraycopy(textBytes, textOffset, dest, destPos, textLength);
                if (count <= 1) {
                    return LuaString.getLuaString5(dest);
                }
                destPos += textLength;
                if (separatorLength > 0) {
                    System.arraycopy(separatorBytes, separatorOffset, dest, destPos, separatorLength);
                    destPos += separatorLength;
                }
                count--;
            }
        }
    }

    /** Lua {@code string.reverse(s)}: returns the bytes of {@code s} in reverse order. */
    static final class Reverse extends OneArgFunction {
        Reverse() {
        }

        @Override
        public LuaValue call(LuaValue text) {
            LuaString source = text.getThis6();
            int length = source.getIntValue262();
            if (length == 0) {
                return LuaValue.LUA_STRING59;
            }
            byte[] reversed = new byte[length];
            byte[] bytes = source.byteArray3;
            int destIndex = length - 1;
            int pos = source.intValue25;
            int end = length + pos;
            while (pos < end) {
                reversed[destIndex] = bytes[pos];
                pos++;
                destIndex--;
            }
            return LuaString.getLuaString5(reversed);
        }
    }

    /** Lua {@code string.sub(s, i [, j])}: returns the substring {@code s[i..j]} (negative indices count from the end). */
    static final class Sub extends VarArgFunction {
        Sub() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaString source = args.getLuaString13(1);
            int end = source.getIntValue262();
            int start = StringLib.getC3(args.getD(2), end);
            int requestedEnd = StringLib.getC3(args.getY3(3, -1), end);
            if (start < 1) {
                start = 1;
            }
            if (requestedEnd <= end) {
                end = requestedEnd;
            }
            return start <= end ? source.getLuaString10(start - 1, end) : LuaValue.LUA_STRING59;
        }
    }

    /** Lua {@code string.unpack(fmt, s [, pos])}: decodes values from a binary string, returning them plus the next position. */
    static final class Unpack extends VarArgFunction {
        Unpack() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            String format = args.getE(1);
            LuaString data = args.getLuaString13(2);
            int dataLength = data.getIntValue262();
            int initialPos = StringLib.getC3(args.getY3(3, 1), dataLength);
            int pos = initialPos - 1;
            handleX(pos >= 0 && pos <= dataLength, 3, "initial position (" + initialPos + ") out of string (length = " + dataLength + ")");
            StringLibMainService state = new StringLibMainService(format);
            int formatLength = format.length();
            ArrayList<LuaValue> results = new ArrayList<>();
            while (state.intValue2 < formatLength) {
                byte option = StringLib.getStringLibMain(state, pos);
                int padding = state.intValue4;
                int size = state.intValue5;
                int dataStart = pos + padding;
                int dataEnd = dataStart + size;
                if (dataEnd > dataLength) {
                    LuaValue.getLuaValue21(2, ToolsHelper11.getF("data string too short (%d) for option '%c' (need %d) at pos %d",
                            Integer.valueOf(dataLength), Character.valueOf(state.charValue), Integer.valueOf(dataEnd), Integer.valueOf(state.intValue2)));
                }
                switch (option) {
                    case 1:
                    case 2:
                        results.add(LuaLong.getXmI2(StringLib.getLong(state, data, dataStart, option == 1)));
                        break;
                    case 3:
                        results.add(LuaDouble.getLuaNumber(Float.intBitsToFloat((int) StringLib.getLong(state, data, dataStart, false))));
                        break;
                    case 4:
                        results.add(data.getLuaString10(dataStart, dataEnd));
                        break;
                    case 5: {
                        int stringLength = (int) StringLib.getLong(state, data, dataStart, false);
                        dataStart += stringLength;
                        int needed = dataStart + size;
                        handleX(needed <= dataLength, 2, "data string too short (" + dataLength + " but need " + needed + ") at pos " + state.intValue2);
                        results.add(data.getLuaString10(dataEnd, stringLength + dataEnd));
                        break;
                    }
                    case 6: {
                        int zeroPos = data.getC3((byte) 0, dataStart);
                        handleX(zeroPos != -1, 2, ToolsHelper11.getF("zero char not found for option '%c' at pos %d",
                                Character.valueOf(state.charValue), Integer.valueOf(state.intValue2)));
                        results.add(data.getLuaString10(dataStart, zeroPos));
                        dataStart = zeroPos + 1;
                        break;
                    }
                    case 9: {
                        long bits = StringLib.getLong(state, data, dataStart, false);
                        results.add(LuaDouble.getLuaNumber(Double.longBitsToDouble(bits)));
                        break;
                    }
                    case 10: {
                        // 'n': 8 raw bytes followed by one byte flagging integer (1) or float (0)
                        state.intValue5 = 8;
                        long bits = StringLib.getLong(state, data, dataStart, false);
                        state.intValue5 = 1;
                        long isIntegerFlag = StringLib.getLong(state, data, dataStart + 8, false);
                        results.add(isIntegerFlag == 1 ? LuaLong.getXmI2(bits) : LuaDouble.getLuaNumber(Double.longBitsToDouble(bits)));
                        break;
                    }
                }
                pos = dataStart + size;
            }
            results.add(LuaValue.getLuaLong(pos + 1));
            return LuaValue.getVarargs24(results.toArray(new LuaValue[results.size()]));
        }
    }

    /** Lua {@code string.upper(s)}: upper-cases a string (US locale). */
    static final class Upper extends OneArgFunction {
        Upper() {
        }

        @Override
        public LuaValue call(LuaValue text) {
            return LuaValue.getLuaString11(text.getXmB0().toUpperCase(Locale.US));
        }
    }

    /** Iterator returned by {@code string.gmatch}: each call yields the captures of the next pattern match. */
    static class GMatchAux extends VarArgFunction {
        private final int sourceLength;
        private final StringLibLuaString2 matcher;
        private int position = 0;
        private int lastMatchEnd = -1;

        public GMatchAux(Varargs args, LuaString source, LuaString pattern) {
            this.sourceLength = source.getIntValue262();
            this.matcher = new StringLibLuaString2(args, source, pattern);
        }

        @Override
        public Varargs invoke(Varargs args) {
            while (position <= sourceLength) {
                matcher.runXmPRun();
                int matchEnd = matcher.getXmGRun(position, 0);
                if (matchEnd >= 0 && matchEnd != lastMatchEnd) {
                    int matchStart = position;
                    position = matchEnd;
                    lastMatchEnd = matchEnd;
                    return matcher.getXmNRun(true, matchStart, matchEnd);
                }
                position++;
            }
            return LuaValue.LUA_VALUE5;
        }
    }

}

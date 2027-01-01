package org.vekendian.nexus.lua.runtime;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaValue;



/**
 * Growable byte buffer used to build Lua strings (string concatenation, string library).
 * It may hold a pending {@link LuaValue} instead of bytes; the value is converted to bytes lazily on first append.
 */
public final class LuaBuffer {

    private static final byte[] EMPTY_BYTES = new byte[0];

    private byte[] bytes;

    private int length;

    private int offset;

    private LuaValue pendingValue;

    public LuaBuffer() {
        this(64);
    }

    public LuaBuffer(int initialCapacity) {
        this.bytes = new byte[initialCapacity];
        this.length = 0;
        this.offset = 0;
        this.pendingValue = null;
    }

    public LuaBuffer(LuaValue value) {
        this.bytes = EMPTY_BYTES;
        this.offset = 0;
        this.length = 0;
        this.pendingValue = value;
    }

    private void reallocate(int newSize, int newOffset) {
        if (newSize == bytes.length) return;
        byte[] newBytes = new byte[newSize];
        System.arraycopy(bytes, offset, newBytes, newOffset, length);
        bytes = newBytes;
        offset = newOffset;
    }

    public final LuaBuffer appendByte(byte value) {
        makeRoom(0, 1);
        bytes[offset + length++] = value;
        return this;
    }

    public final LuaBuffer appendString(String text) {
        byte[] textBytes = text.getBytes();
        return appendBytes(textBytes, 0, textBytes.length);
    }

    public final LuaBuffer appendLuaString(LuaString luaString) {
        int stringLength = luaString.intValue26;
        makeRoom(0, stringLength);
        luaString.handleArraycopy2(0, bytes, offset + length, stringLength);
        length += stringLength;
        return this;
    }

    public final LuaBuffer appendValue(LuaValue value) {
        appendLuaString(value.getThis9());
        return this;
    }

    public final LuaBuffer appendBytes(byte[] src, int srcPos, int count) {
        makeRoom(0, count);
        System.arraycopy(src, srcPos, bytes, offset + length, count);
        length += count;
        return this;
    }

    /** Appends the UTF-8 encoding of a Unicode code point. */
    public final LuaBuffer appendCodePoint(int codePoint) {
        if (codePoint < 0 || codePoint > 1114111) {
            throw new IllegalArgumentException("Code point (" + codePoint + ") out of range [0; 1114111]");
        }
        int byteCount;
        int leadMask;
        if (codePoint <= 127) {
            byteCount = 1;
            leadMask = 0;
        } else if (codePoint <= 2047) {
            byteCount = 2;
            leadMask = 192;
        } else if (codePoint <= 65535) {
            byteCount = 3;
            leadMask = 224;
        } else {
            byteCount = 4;
            leadMask = 240;
        }
        makeRoom(0, byteCount);
        int start = offset + length;
        for (int k = byteCount - 1; k > 0; k--) {
            bytes[start + k] = (byte) ((codePoint & 63) | 128);
            codePoint >>= 6;
        }
        bytes[start] = (byte) (codePoint | leadMask);
        length += byteCount;
        return this;
    }

    /** Replaces the contents with {@code lhs .. this}. */
    public LuaBuffer concatTo(LuaValue lhs) {
        return setValue(lhs.getLuaValue26(getValue()));
    }

    /** Ensures room for {@code bytesBefore} bytes before and {@code bytesAfter} bytes after the current contents. */
    public final void makeRoom(int bytesBefore, int bytesAfter) {
        if (pendingValue != null) {
            LuaString pendingString = pendingValue.getThis9();
            pendingValue = null;
            int stringLength = pendingString.intValue26;
            length = stringLength;
            offset = bytesBefore;
            byte[] newBytes = new byte[bytesBefore + stringLength + bytesAfter];
            bytes = newBytes;
            System.arraycopy(pendingString.byteArray3, pendingString.intValue25, newBytes, bytesBefore, stringLength);
            return;
        }
        if (offset + length + bytesAfter <= bytes.length && offset >= bytesBefore) return;
        int newSize = bytesBefore + length + bytesAfter;
        if (newSize < 32) {
            newSize = 32;
        } else if (newSize < length * 2) {
            newSize = length * 2;
        }
        reallocate(newSize, bytesBefore == 0 ? 0 : (newSize - length) - bytesAfter);
    }

    public LuaBuffer setValue(LuaValue value) {
        bytes = EMPTY_BYTES;
        length = 0;
        offset = 0;
        pendingValue = value;
        return this;
    }

    public String toJavaString() {
        return getValue().getIndexOf4();
    }

    public final LuaString toLuaString() {
        reallocate(length, 0);
        return LuaString.getLuaString3(bytes, offset, length);
    }

    public LuaValue getValue() {
        return pendingValue != null ? pendingValue : toLuaString();
    }

    public String toString() {
        return toJavaString();
    }
}

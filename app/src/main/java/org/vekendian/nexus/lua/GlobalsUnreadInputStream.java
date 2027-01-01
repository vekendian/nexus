package org.vekendian.nexus.lua;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/** Pushback stream used when sniffing chunk headers; can optionally skip a UTF-8 byte-order mark. */
class GlobalsUnreadInputStream extends PushbackInputStream {

    static final int INT_VALUE = 65;

    boolean flag;

    private GlobalsUnreadInputStream(InputStream source) {
        super(source, INT_VALUE);
        flag = false;
    }

    /** Returns {@code source} itself if it already is one of these streams, otherwise wraps it. */
    static GlobalsUnreadInputStream getGlobalsUnreadInput(InputStream source) {
        if (source instanceof GlobalsUnreadInputStream)
            return (GlobalsUnreadInputStream) source;
        return new GlobalsUnreadInputStream(source);
    }

    public GlobalsUnreadInputStream getGlobalsUnreadInput2(boolean skipUtf8Bom) {
        flag = skipUtf8Bom;
        return this;
    }

    @Override
    public int read() throws IOException {
        byte[] buffer = buf;
        if (buffer == null)
            throw new IOException();
        int ch;
        int position = pos;
        if (position < INT_VALUE) {
            pos = position + 1;
            ch = buffer[position] & 255;
        } else {
            ch = in.read();
        }
        // UTF-8 BOM is EF BB BF; skip it whole, otherwise push back what was read.
        if (ch != 239 || !flag)
            return ch;
        int bomByte2 = super.read();
        if (bomByte2 != 187) {
            unread(bomByte2);
            return ch;
        }
        int bomByte3 = super.read();
        if (bomByte3 == 191)
            return read();
        unread(bomByte3);
        unread(bomByte2);
        return ch;
    }
}

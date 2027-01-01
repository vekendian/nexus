package org.vekendian.nexus.core;

import java.io.IOException;
import java.io.InputStream;

/** Decodes the daemon stream where every payload byte travels as two characters 'a'..'p' (low nibble first). */
class InOutInputStream extends InputStream {

    /** Marker for "no character is waiting to be returned". */
    private static final int NO_PENDING = -2017;

    private final InputStream source;

    private int pending = NO_PENDING;

    public InOutInputStream(InputStream inputStream) {
        this.source = inputStream;
    }

    private static boolean isNibbleChar(int ch) {
        return ch >= 'a' && ch <= 'p';
    }

    @Override
    public int read() throws IOException {
        int waiting = pending;
        if (waiting != NO_PENDING) {
            pending = NO_PENDING;
            return waiting;
        }
        InputStream input = source;
        int first = input.read();
        if (!isNibbleChar(first)) {
            if (first != -1) {
                return first;
            }
            throw InOut.getEOFException();
        }
        int lowNibble = first - 'a';
        int second = input.read();
        if (isNibbleChar(second)) {
            return lowNibble + ((second - 'a') * 16);
        }
        if (second == -1) {
            throw InOut.getEOFException();
        }
        pending = second;
        return first;
    }

    /**
     * Bulk read of the hex framed daemon stream.
     *
     * Faithful port of the original {@code InOut$a.read([BII)I} dalvik routine:
     * the stream carries every payload byte as two characters in the range
     * {@code 'a'..'p'} (low nibble first). Characters outside of that range are
     * passed through verbatim, a trailing half byte is kept in the pending
     * field and the pending state survives across calls.
     */
    @Override
    public int read(byte[] b, int off, int len) throws IOException {
        int end = len + off;
        int current = pending;
        InputStream input = source;
        while (off < end) {
            int next = NO_PENDING;
            if (current == NO_PENDING || current == -1) {
                if (current == -1) {
                    current = NO_PENDING;
                }
                int first = input.read();
                if (isNibbleChar(first)) {
                    int lowNibble = first - 'a';
                    int second = input.read();
                    if (isNibbleChar(second)) {
                        next = current;
                        current = lowNibble + ((second - 'a') * 16);
                    } else {
                        if (second == -1) {
                            throw InOut.getEOFException();
                        }
                        next = second;
                        current = first;
                    }
                } else {
                    if (first == -1) {
                        throw InOut.getEOFException();
                    }
                    next = current;
                    current = first;
                }
            }
            b[off] = (byte) current;
            off++;
            current = next;
        }
        pending = current;
        return 0;
    }
}

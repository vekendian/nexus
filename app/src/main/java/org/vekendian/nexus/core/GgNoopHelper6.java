package org.vekendian.nexus.core;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/** Little-endian reader over one message received from the daemon (byte 0 opcode, byte 1 sequence). */
public class GgNoopHelper6 {

    private final ByteBuffer buffer;

    private final byte[] data;

    public GgNoopHelper6(byte[] message) {
        this.data = message;
        this.buffer = ByteBuffer.wrap(message);
        this.buffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    public int getPosition2() {
        return buffer.position();
    }

    /** Reads the sequence byte (offset 1) without moving the read position. */
    public byte getPosition3() {
        byte sequence;
        int savedPosition = buffer.position();
        buffer.position(1);
        try {
            if (GgNoop.never) {
                throw new IOException();
            }
            sequence = getE();
        } catch (IOException e) {
            WriteHelper.getL("getSeq fail", e);
            sequence = -1;
        }
        buffer.position(savedPosition);
        return sequence;
    }

    public void handleArray(byte[] destination) {
        buffer.get(destination);
    }

    public void handleArray2(byte[] destination, int offset, int length) {
        buffer.get(destination, offset, length);
    }

    public byte getE() {
        return buffer.get();
    }

    public int getInt() {
        return buffer.getInt();
    }

    /** Reads a pointer-sized value: 8 bytes on a 64-bit daemon, otherwise 4 unsigned bytes. */
    public long getLong() {
        return InOut.flag ? buffer.getLong() : ((long) getInt()) & 4294967295L;
    }

    public long getLong2() {
        return buffer.getLong();
    }

    /** Reads {@code length} bytes as a string, reusing {@code cached} when it has exactly the same characters. */
    public String getPosition4(int length, String cached) {
        if (length == 0) {
            return "";
        }
        int position = buffer.position();
        if (cached == null || cached.length() != length) {
            cached = null;
        } else {
            for (int index = 0; index < length; index++) {
                if (cached.charAt(index) != data[position + index]) {
                    cached = null;
                    break;
                }
            }
        }
        if (cached == null) {
            cached = new String(data, position, length);
        }
        buffer.position(position + length);
        return cached;
    }

    /** Moves the read position behind the two header bytes (opcode, sequence). */
    public void runPosition() {
        buffer.position(2);
    }

    public int getCapacity() {
        return buffer.capacity();
    }

    public void handlePosition(int count) {
        buffer.position(buffer.position() + count);
    }
}

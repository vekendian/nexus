package org.vekendian.nexus.core;

import java.io.IOException;
import java.io.OutputStream;

/** Encodes bytes for the daemon as two characters 'a'..'p' each (low nibble first); bulk writes become ";;...\n\n" frames. */
class InOutWriteOutputStream extends OutputStream {

    private final OutputStream target;

    public InOutWriteOutputStream(OutputStream outputStream) {
        this.target = outputStream;
    }

    private byte[] encodeFrame(byte[] data, int offset, int length) {
        int encodedLength = length * 2;
        byte[] frame = new byte[encodedLength + 4];
        frame[0] = ';';
        frame[1] = ';';
        for (int index = 0; index < length; index++) {
            byte octet = data[offset + index];
            int pos = index * 2;
            frame[pos + 2] = (byte) encodeNibble(octet & 15);
            frame[pos + 3] = (byte) encodeNibble((octet & 240) >> 4);
        }
        frame[encodedLength + 2] = '\n';
        frame[encodedLength + 3] = '\n';
        return frame;
    }

    private int encodeNibble(int nibble) {
        return (nibble < 0 || nibble > 15) ? nibble : nibble + 'a';
    }

    @Override
    public void flush() throws IOException {
        target.flush();
    }

    @Override
    public void write(int b) throws IOException {
        target.write(encodeNibble(b & 15));
        target.write(encodeNibble((b & 240) >> 4));
    }

    @Override
    public void write(byte[] b) throws IOException {
        target.write(encodeFrame(b, 0, b.length));
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        target.write(encodeFrame(b, off, len));
    }
}

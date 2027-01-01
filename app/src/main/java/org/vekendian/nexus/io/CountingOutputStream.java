package org.vekendian.nexus.io;

import java.io.IOException;
import java.io.OutputStream;

/** Delegating OutputStream that counts written bytes; the latest instance is published for SizeOutputStream. */
class CountingOutputStream extends OutputStream {

    static CountingOutputStream lastInstance;

    private OutputStream target;

    int bytesWritten = 0;

    public CountingOutputStream(OutputStream outputStream) {
        target = outputStream;
        lastInstance = this;
    }

    @Override
    public void close() throws IOException {
        target.close();
    }

    public boolean equals(Object other) {
        return target.equals(other);
    }

    @Override
    public void flush() throws IOException {
        target.flush();
    }

    public int hashCode() {
        return target.hashCode();
    }

    public String toString() {
        return target.toString();
    }

    @Override
    public void write(int b) throws IOException {
        target.write(b);
        bytesWritten++;
    }

    @Override
    public void write(byte[] b) throws IOException {
        target.write(b);
        bytesWritten += b.length;
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        target.write(b, off, len);
        bytesWritten += len;
    }
}

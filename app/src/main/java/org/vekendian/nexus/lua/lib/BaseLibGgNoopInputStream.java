package org.vekendian.nexus.lua.lib;


import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.vekendian.nexus.core.GgNoop;


/** Buffered input stream that tracks how many bytes have been consumed, honouring mark/reset. */
public class BaseLibGgNoopInputStream extends BufferedInputStream {

    private long position;

    private long markedPosition;

    public BaseLibGgNoopInputStream(InputStream source) {
        super(source);
        this.markedPosition = -1L;
    }

    public long getLongValue() {
        return this.position;
    }

    public InputStream getInputStream() {
        return this.in;
    }

    @Override
    public synchronized void mark(int readlimit) {
        super.mark(readlimit);
        this.markedPosition = this.position;
    }

    @Override
    public int read() throws IOException {
        int readByte = super.read();
        if (readByte != -1) {
            this.position++;
        }
        return readByte;
    }

    @Override
    public int read(byte[] b, int off, int len) throws IOException {
        int readCount = super.read(b, off, len);
        if (readCount != -1) {
            this.position += readCount;
        }
        return readCount;
    }

    /** IOExceptions are rethrown unchecked, as in the original bytecode (no throws clause). */
    @Override
    public synchronized void reset() {
        try {
            if (!super.markSupported()) {
                throw new IOException("Mark not supported");
            }
            if (this.markedPosition == -1) {
                throw new IOException("Mark not set");
            }
            super.reset();
            this.position = this.markedPosition;
        } catch (IOException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    @Override
    public long skip(long n) throws IOException {
        long skipped = super.skip(n);
        this.position += skipped;
        return skipped;
    }
}

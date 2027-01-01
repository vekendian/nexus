package org.vekendian.nexus.core;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

class ManualInstallGgNoopInputStream extends InputStream {

    private final RandomAccessFile randomAccessFile2;

    private ManualInstallGgNoopInputStream(RandomAccessFile randomAccessFile) {
        this.randomAccessFile2 = randomAccessFile;
        try {
            randomAccessFile.seek(0L);
        } catch (IOException ggEx) {
            throw new RuntimeException(ggEx);
        }
    }

    ManualInstallGgNoopInputStream(RandomAccessFile randomAccessFile, ManualInstallTask3 syntheticMarker) {
        this(randomAccessFile);
    }

    @Override
    public int available() {
        int length;
        try {
            length = (int) (this.randomAccessFile2.length() - this.randomAccessFile2.getFilePointer());
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
        if (length > 0) {
            return length;
        }
        return 0;
    }

    @Override
    public void close() {
    }

    @Override
    public synchronized void mark(int readlimit) {
    }

    @Override
    public boolean markSupported() {
        return false;
    }

    @Override
    public int read() {
        try {
            return this.randomAccessFile2.read();
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    @Override
    public int read(byte[] b) {
        try {
            return this.randomAccessFile2.read(b);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    @Override
    public int read(byte[] b, int off, int len) {
        try {
            return this.randomAccessFile2.read(b, off, len);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    @Override
    public synchronized void reset() {
    }

    @Override
    public long skip(long n) throws IOException {
        RandomAccessFile randomAccessFile = this.randomAccessFile2;
        randomAccessFile.seek(randomAccessFile.getFilePointer() + n);
        return n;
    }
}


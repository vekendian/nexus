package org.vekendian.nexus.core;

import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

class ManualInstallWriteOutputStream extends OutputStream {

    private final RandomAccessFile randomAccessFile2;

    private ManualInstallWriteOutputStream(RandomAccessFile randomAccessFile) throws IOException {
        this.randomAccessFile2 = randomAccessFile;
        randomAccessFile.seek(0L);
        randomAccessFile.setLength(0L);
    }

    ManualInstallWriteOutputStream(RandomAccessFile randomAccessFile, ManualInstallTask3 syntheticMarker) throws IOException {
        this(randomAccessFile);
    }

    @Override
    public void close() {
    }

    @Override
    public void flush() {
    }

    @Override
    public void write(int b) throws IOException {
        this.randomAccessFile2.write(b);
    }

    @Override
    public void write(byte[] b) throws IOException {
        this.randomAccessFile2.write(b);
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        this.randomAccessFile2.write(b, off, len);
    }
}

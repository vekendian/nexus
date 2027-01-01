package org.vekendian.nexus.lua.lib;

import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;

final class GgLibWriteOutputStream extends OutputStream {

    private final RandomAccessFile file;

    final GgLib$saveVariable ggLib$saveVariable2;

    GgLibWriteOutputStream(GgLib$saveVariable owner, RandomAccessFile file) {
        this.ggLib$saveVariable2 = owner;
        this.file = file;
    }

    @Override
    public void close() throws IOException {
        this.file.close();
    }

    @Override
    public void flush() {
    }

    @Override
    public void write(int b) throws IOException {
        this.ggLib$saveVariable2.globals5.handleM3(1L);
        this.file.write(b);
    }

    @Override
    public void write(byte[] b) throws IOException {
        this.ggLib$saveVariable2.globals5.handleM3(b.length);
        this.file.write(b);
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        this.ggLib$saveVariable2.globals5.handleM3(len);
        this.file.write(b, off, len);
    }
}

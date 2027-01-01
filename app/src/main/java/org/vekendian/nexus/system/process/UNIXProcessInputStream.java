package org.vekendian.nexus.system.process;

import java.io.InputStream;

class UNIXProcessInputStream extends InputStream {

    static final UNIXProcessInputStream UNI_XPROCESS_INPUT_STREAM = new UNIXProcessInputStream();

    private UNIXProcessInputStream() {
    }

    @Override
    public int available() {
        return 0;
    }

    @Override
    public int read() {
        return -1;
    }
}

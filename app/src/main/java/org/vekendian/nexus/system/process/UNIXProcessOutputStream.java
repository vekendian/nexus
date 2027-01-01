package org.vekendian.nexus.system.process;

import java.io.IOException;
import java.io.OutputStream;

class UNIXProcessOutputStream extends OutputStream {

    static final UNIXProcessOutputStream UNI_XPROCESS_OUTPUT_STREAM = new UNIXProcessOutputStream();

    private UNIXProcessOutputStream() {
    }

    @Override
    public void write(int b) throws IOException {
        throw new IOException("Stream closed");
    }
}

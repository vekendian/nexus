package org.vekendian.nexus.io;

import java.io.OutputStream;

/** Dummy sink for FormatOutputStream: every write is overridden there, so reaching this is a bug. */
class UnusedSinkOutputStream extends OutputStream {
    UnusedSinkOutputStream() {
    }

    @Override
    public void write(int b) {
        throw new AssertionError();
    }
}

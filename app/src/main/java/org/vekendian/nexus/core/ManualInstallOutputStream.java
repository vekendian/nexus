package org.vekendian.nexus.core;

import java.io.OutputStream;

class ManualInstallOutputStream extends OutputStream {
    private ManualInstallOutputStream() {
    }

    ManualInstallOutputStream(ManualInstallTask3 syntheticMarker) {
        this();
    }

    @Override
    public void write(int b) {
    }
}

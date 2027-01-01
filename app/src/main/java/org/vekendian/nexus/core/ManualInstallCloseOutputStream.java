package org.vekendian.nexus.core;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

class ManualInstallCloseOutputStream extends ByteArrayOutputStream {

    final int intValue;

    final ManualInstallHelper b1Var2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ManualInstallCloseOutputStream(ManualInstallHelper installer, int size, int cacheIndex) {
        super(size);
        this.b1Var2 = installer;
        this.intValue = cacheIndex;
    }

    @Override
    public void close() throws IOException {
        super.close();
        byte[][] nestedArray = ManualInstallHelper.nestedArray;
        if (nestedArray != null) {
            byte[] byteArray = toByteArray();
            if (byteArray == null) {
                WriteHelper.getThrowable(new RuntimeException("toByteArray return null"));
            }
            nestedArray[this.intValue] = byteArray;
        }
    }
}

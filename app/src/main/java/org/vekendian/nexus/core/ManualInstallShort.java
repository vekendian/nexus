package org.vekendian.nexus.core;

import java.nio.ByteBuffer;

class ManualInstallShort {

    short shortValue;

    short shortValue2;

    int intValue;

    ManualInstallShort(ByteBuffer chunkHeader) {
        chunkHeader.position(0);
        this.shortValue = chunkHeader.getShort();
        this.shortValue2 = chunkHeader.getShort();
        this.intValue = chunkHeader.getInt();
    }
}

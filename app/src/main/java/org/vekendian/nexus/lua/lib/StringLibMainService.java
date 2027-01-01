package org.vekendian.nexus.lua.lib;


import java.nio.ByteBuffer;

import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/** Parsing state for {@code string.pack}/{@code unpack} formats: endianness, alignment, current option and size. */
final class StringLibMainService {

    final byte byteValue;
    final String text;
    final byte[] byteArray;
    final ByteBuffer byteBuffer;

    boolean flag = true;

    int intValue = 1;

    int intValue2 = 0;

    char charValue = 0;

    int intValue3 = 0;
    int intValue4 = 0;
    int intValue5 = 0;

    public StringLibMainService(String format) {
        byte[] buffer = new byte[8];
        this.byteArray = buffer;
        this.byteBuffer = ByteBuffer.wrap(buffer);
        this.text = format;
        // size_t follows the target process: 8 bytes for a 64-bit process, otherwise 4
        ToolsHelperProcessName processInfo = MainService.instance.z1_d3;
        this.byteValue = (processInfo == null || !processInfo.flag4) ? (byte) 4 : (byte) 8;
    }

    @Override
    public String toString() {
        return "PackState [size_t=" + ((int) this.byteValue) + ", islittle=" + this.flag + ", maxalign=" + this.intValue + ", fmt=" + this.text + ", pos=" + this.intValue2 + ", last=" + this.charValue + ", align=" + this.intValue3 + ", ntoalign=" + this.intValue4 + ", size=" + this.intValue5 + "]";
    }
}

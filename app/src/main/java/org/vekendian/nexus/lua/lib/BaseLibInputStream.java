package org.vekendian.nexus.lua.lib;


import java.io.IOException;
import java.io.InputStream;

import org.vekendian.nexus.core.WriteHelper;


class BaseLibInputStream extends InputStream {

    private int recordedByteCount = 0;

    final InputStream inputStream2;

    final BaseLibDebugLoad baseLib$c2;

    final BaseLib baseLib2;

    BaseLibInputStream(BaseLib owner, InputStream source, BaseLibDebugLoad loadLog) {
        this.baseLib2 = owner;
        this.inputStream2 = source;
        this.baseLib$c2 = loadLog;
    }

    @Override
    public int read() throws IOException {
        int readByte = this.inputStream2.read();
        try {
            if (readByte != -1) {
                this.baseLib$c2.outputStream.write(readByte);
                this.recordedByteCount++;
            } else if (this.recordedByteCount > 0) {
                // End of chunk: store its size so the recording can be split later.
                this.baseLib$c2.dataOutputStream.writeInt(this.recordedByteCount);
            }
        } catch (Throwable e) {
            WriteHelper.getS("Failed write log file", e);
        }
        return readByte;
    }
}

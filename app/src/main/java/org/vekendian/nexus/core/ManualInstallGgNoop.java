package org.vekendian.nexus.core;

import java.io.RandomAccessFile;
import java.nio.ByteBuffer;

/** Random-access view of an installer work file, backed either by the in-memory cache or by a RandomAccessFile. */
class ManualInstallGgNoop {

    private RandomAccessFile file;

    private ByteBuffer memory;

    private final boolean inMemory;

    final ManualInstallHelper b1Var2;

    private ManualInstallGgNoop(ManualInstallHelper installer, int fileIndex) {
        byte[] cached;
        this.b1Var2 = installer;
        this.file = null;
        this.memory = null;
        boolean useMemory = ManualInstallHelper.BOOLEAN_ARRAY[fileIndex];
        this.inMemory = useMemory;
        if (!useMemory) {
            this.file = installer.getRethrow4(fileIndex);
            return;
        }
        byte[][] memCache = ManualInstallHelper.nestedArray;
        if (memCache != null && (cached = memCache[fileIndex]) != null) {
            this.memory = ByteBuffer.wrap(cached);
            return;
        }
        throw new ManualInstallException("memCache is null 3: " + fileIndex + ' ' + ManualInstallHelper.nestedArray);
    }

    ManualInstallGgNoop(ManualInstallHelper installer, int fileIndex, ManualInstallTask3 syntheticMarker) {
        this(installer, fileIndex);
    }

    private ManualInstallGgNoop(ManualInstallHelper installer, byte[] data, String name) {
        this.b1Var2 = installer;
        this.file = null;
        this.memory = null;
        if (data == null) {
            throw new ManualInstallException("RandomAccessData: null data for " + name);
        }
        this.inMemory = true;
        this.memory = ByteBuffer.wrap(data);
    }

    ManualInstallGgNoop(ManualInstallHelper installer, byte[] data, String name, ManualInstallTask3 syntheticMarker) {
        this(installer, data, name);
    }

    public void runA() {
    }

    public long getCapacity() {
        try {
            return inMemory ? memory.capacity() : file.length();
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public long getFilePointer() {
        try {
            return inMemory ? memory.position() : file.getFilePointer();
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public int getArray(byte[] buffer) {
        return getRead(buffer, 0, buffer.length);
    }

    public int getRead(byte[] destination, int offset, int length) {
        if (!inMemory) {
            try {
                return file.read(destination, offset, length);
            } catch (Throwable e) {
                throw GgNoop.<RuntimeException>rethrow(e);
            }
        }
        int count = Math.min(length, memory.remaining());
        if (count == 0) {
            return -1;
        }
        memory.get(destination, offset, count);
        return count;
    }

    public void handlePosition(long position) {
        if (inMemory) {
            memory.position((int) position);
            return;
        }
        try {
            file.seek(position);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public void handlePosition2(int count) {
        if (inMemory) {
            memory.position(memory.position() + count);
            return;
        }
        try {
            file.skipBytes(count);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public void handleRethrow(byte[] source) {
        if (inMemory) {
            memory.put(source);
            return;
        }
        try {
            file.write(source);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public void handleRethrow2(byte[] source, int offset, int length) {
        if (inMemory) {
            memory.put(source, offset, length);
            return;
        }
        try {
            file.write(source, offset, length);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }
}

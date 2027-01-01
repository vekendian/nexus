package org.vekendian.nexus.system.process;


import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.Map;

import org.vekendian.nexus.core.GgNoop;


/** Process launching glue (libcore {@code ProcessImpl} equivalent): packs argv/env into C blocks for {@link UNIXProcess}. */
public abstract class GgNoopHelper {

    /** Reads the raw descriptor number out of a {@link FileDescriptor} via reflection. */
    public static int getDeclaredField(FileDescriptor fileDescriptor) {
        try {
            Field descriptorField = FileDescriptor.class.getDeclaredField("descriptor");
            descriptorField.setAccessible(true);
            return ((Integer) descriptorField.get(fileDescriptor)).intValue();
        } catch (Throwable e) {
            throw new RuntimeException("Failed get fd", e);
        }
    }

    /** Forks and execs {@code cmdarray}; arguments after the program are joined into one NUL-separated block. */
    static Process getArraycopy(String[] cmdarray, Map environment, String dir, boolean redirectErrorStream) {
        int argCount = cmdarray.length - 1;
        byte[][] args = new byte[argCount][];
        // One NUL terminator per argument plus the argument bytes.
        int blockSize = argCount;
        for (int i = 0; i < argCount; i++) {
            byte[] bytes = cmdarray[i + 1].getBytes();
            args[i] = bytes;
            blockSize += bytes.length;
        }
        byte[] argBlock = new byte[blockSize];
        int offset = 0;
        for (int i = 0; i < argCount; i++) {
            byte[] arg = args[i];
            System.arraycopy(arg, 0, argBlock, offset, arg.length);
            offset += arg.length + 1;
        }
        int[] envCount = new int[1];
        try {
            return new UNIXProcess(toCString(cmdarray[0]), argBlock, argCount, ProcessEnvironment.getArray3(environment, envCount), envCount[0], toCString(dir), new int[]{-1, -1, -1}, redirectErrorStream);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    /** Returns the platform bytes of {@code s} followed by a NUL terminator, or null for null. */
    private static byte[] toCString(String s) {
        if (s == null) {
            return null;
        }
        byte[] bytes = s.getBytes();
        int length = bytes.length;
        byte[] cString = new byte[length + 1];
        System.arraycopy(bytes, 0, cString, 0, bytes.length);
        cString[length] = 0;
        return cString;
    }
}

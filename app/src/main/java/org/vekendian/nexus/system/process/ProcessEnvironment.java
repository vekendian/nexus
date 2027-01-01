package org.vekendian.nexus.system.process;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/** Copy of {@code java.lang.ProcessEnvironment}: byte-level environment maps and the C environment block. */
abstract class ProcessEnvironment {

    private static final HashMap theEnvironment;

    private static final Map theUnmodifiableEnvironment;

    static {
        // environ() returns alternating name/value byte arrays.
        byte[][] environBlock = environ();
        theEnvironment = new HashMap((environBlock.length / 2) + 3);
        for (int index = environBlock.length - 1; index > 0; index -= 2) {
            theEnvironment.put(ProcessEnvironment4.getProcessEnvironment42(environBlock[index - 1]), ProcessEnvironment3.getProcessEnvironment32(environBlock[index]));
        }
        theUnmodifiableEnvironment = Collections.unmodifiableMap(new ProcessEnvironmentEntrySetMap(theEnvironment));
    }

    private static native byte[][] environ();

    /** Lexicographic signed-byte comparison. */
    static int getArray(byte[] a, byte[] b) {
        int minLength = a.length < b.length ? a.length : b.length;
        for (int i = 0; i < minLength; i++) {
            byte byteA = a[i];
            byte byteB = b[i];
            if (byteA != byteB) {
                return byteA - byteB;
            }
        }
        return a.length - b.length;
    }

    static boolean isArray(byte[] a, byte[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }

    static int getArray2(byte[] bytes) {
        int hash = 0;
        for (byte b : bytes) {
            hash = (hash * 31) + b;
        }
        return hash;
    }

    static Map getMap(int initialCapacity) {
        return new ProcessEnvironmentEntrySetMap(new HashMap(initialCapacity));
    }

    static byte[] getArray3(Map environment, int[] envCount) {
        if (environment == null) {
            return null;
        }
        return ((ProcessEnvironmentEntrySetMap) environment).getArraycopy(envCount);
    }

    static void handleIndexOf(String value) {
        if (value.indexOf(0) == -1) {
            return;
        }
        throw new IllegalArgumentException("Invalid environment variable value: \"" + value + '\"');
    }

    static void handleIndexOf2(String name) {
        if (name.indexOf('=') == -1 && name.indexOf(0) == -1) {
            return;
        }
        throw new IllegalArgumentException("Invalid environment variable name: \"" + name + '\"');
    }
}

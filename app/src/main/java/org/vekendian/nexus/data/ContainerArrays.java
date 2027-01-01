package org.vekendian.nexus.data;

import android.view.View;

/** Shared empty arrays, sorted-array binary search and capacity sizing (Android ArrayUtils/ContainerHelpers style). */
public abstract class ContainerArrays {

    public static final String[] EMPTY_STRINGS = new String[0];

    public static final byte[] EMPTY_BYTES = new byte[0];

    public static final int[] EMPTY_INTS = new int[0];

    public static final long[] EMPTY_LONGS = new long[0];

    public static final Object[] EMPTY_OBJECTS = new Object[0];

    public static final boolean[] EMPTY_BOOLEANS = new boolean[0];

    public static final View[] EMPTY_VIEWS = new View[0];

    /** Binary search in the first {@code size} elements; returns the index or {@code ~insertionPoint}. */
    static int binarySearch(long[] array, int size, long value) {
        int low = 0;
        int high = size - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            long midValue = array[mid];
            if (midValue < value)
                low = mid + 1;
            else if (midValue > value)
                high = mid - 1;
            else
                return mid;
        }
        return ~low;
    }

    /** Smallest allocation-friendly byte size (2^n - 12) that holds {@code need} bytes. */
    public static int idealByteArraySize(int need) {
        for (int shift = 4; shift < 32; shift++) {
            int size = (1 << shift) - 12;
            if (need <= size)
                return size;
        }
        return need;
    }

    /** Element capacity for 8-byte elements, derived from {@link #getB(int)}. */
    public static int idealLongArraySize(int need) {
        return idealByteArraySize(need * 8) / 8;
    }
}

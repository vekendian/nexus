package org.vekendian.nexus.data;

/** Sorted long-to-long sparse map (LongSparseLongArray style) with binary-search lookup. */
public class LongSparseLongMap implements Cloneable {

    private long[] keys;

    private long[] values;

    private int size;

    public LongSparseLongMap(int initialCapacity) {
        if (initialCapacity == 0) {
            keys = ContainerArrays.EMPTY_LONGS;
            values = ContainerArrays.EMPTY_LONGS;
        } else {
            int capacity = ContainerArrays.idealLongArraySize(initialCapacity);
            keys = new long[capacity];
            values = new long[capacity];
        }
        size = 0;
    }

    public LongSparseLongMap clone() {
        try {
            LongSparseLongMap copy = (LongSparseLongMap) super.clone();
            copy.keys = keys.clone();
            copy.values = values.clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public int indexOfKey(long key) {
        return ContainerArrays.binarySearch(keys, size, key);
    }

    public long keyAt(int index) {
        return keys[index];
    }

    /** Puts {@code value} under {@code key}; returns false if the key already held that exact value. */
    public boolean put(long key, long value) {
        int index = ContainerArrays.binarySearch(keys, size, key);
        if (index >= 0) {
            if (values[index] == value)
                return false;
            values[index] = value;
            return true;
        }
        int insertIndex = ~index;
        keys = GrowingArrays.insert(keys, size, insertIndex, key);
        values = GrowingArrays.insert(values, size, insertIndex, value);
        size++;
        return true;
    }

    public int size() {
        return size;
    }

    public void clear() {
        keys = new long[16];
        values = new long[16];
        size = 0;
    }

    public long valueAt(int index) {
        return values[index];
    }

    public String toString() {
        if (size() <= 0)
            return "{}";
        StringBuilder sb = new StringBuilder(size * 28);
        sb.append('{');
        for (int i = 0; i < size; i++) {
            if (i > 0)
                sb.append(", ");
            sb.append(keyAt(i));
            sb.append('=');
            sb.append(valueAt(i));
        }
        sb.append('}');
        return sb.toString();
    }
}

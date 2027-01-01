package org.vekendian.nexus.data;

/** Sorted long-keyed sparse map (LongSparseArray style, lazy deletion) that also keeps a checked flag per entry. */
public class CheckedLongSparseArray implements Cloneable {

    /** Marker stored in {@link #values} for removed entries until {@link #compact()} runs. */
    private static final Object DELETED = new Object();

    private boolean hasDeleted;

    private long[] keys;

    private Object[] values;

    private boolean[] checked;

    private int size;

    public CheckedLongSparseArray() {
        this(16);
    }

    public CheckedLongSparseArray(int initialCapacity) {
        hasDeleted = false;
        if (initialCapacity == 0) {
            keys = ContainerArrays.EMPTY_LONGS;
            values = ContainerArrays.EMPTY_OBJECTS;
            checked = ContainerArrays.EMPTY_BOOLEANS;
        } else {
            int capacity = ContainerArrays.idealLongArraySize(initialCapacity);
            keys = new long[capacity];
            values = new Object[capacity];
            checked = new boolean[capacity];
        }
        size = 0;
    }

    /** Drops the DELETED slots, shifting live entries down. */
    private void compact() {
        int count = size;
        long[] keys = this.keys;
        Object[] values = this.values;
        boolean[] checked = this.checked;
        int kept = 0;
        for (int index = 0; index < count; index++) {
            Object value = values[index];
            if (value == DELETED)
                continue;
            if (index != kept) {
                keys[kept] = keys[index];
                values[kept] = value;
                checked[kept] = checked[index];
                values[index] = null;
            }
            kept++;
        }
        hasDeleted = false;
        size = kept;
    }

    public boolean isCheckedAt(int index) {
        if (hasDeleted)
            compact();
        return checked[index];
    }

    public CheckedLongSparseArray clone() {
        try {
            CheckedLongSparseArray copy = (CheckedLongSparseArray) super.clone();
            copy.keys = keys.clone();
            copy.values = values.clone();
            copy.checked = checked.clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    /** Removes the entry for {@code key}; returns its value or null. */
    public Object remove(long key) {
        int index = ContainerArrays.binarySearch(keys, size, key);
        if (index < 0)
            return null;
        Object value = values[index];
        if (value == DELETED)
            return null;
        values[index] = DELETED;
        hasDeleted = true;
        return value;
    }

    public Object get(long key) {
        return get(key, null);
    }

    public Object get(long key, Object defaultValue) {
        int index = ContainerArrays.binarySearch(keys, size, key);
        if (index < 0)
            return defaultValue;
        Object value = values[index];
        return value == DELETED ? defaultValue : value;
    }

    public int indexOfKey(long key) {
        if (hasDeleted)
            compact();
        return ContainerArrays.binarySearch(keys, size, key);
    }

    public long keyAt(int index) {
        if (hasDeleted)
            compact();
        return keys[index];
    }

    /**
     * Puts {@code value} under {@code key} and returns the previous value (or null).
     * {@code checkedMode}: 0 keeps the existing flag, 1 sets it, anything else clears it.
     */
    public Object put(long key, Object value, byte checkedMode) {
        int index = ContainerArrays.binarySearch(keys, size, key);
        if (index >= 0) {
            Object oldValue = values[index];
            values[index] = value;
            if (checkedMode != 0)
                checked[index] = checkedMode == 1;
            return oldValue;
        }
        int insertIndex = ~index;
        int count = size;
        if (insertIndex < count && values[insertIndex] == DELETED) {
            keys[insertIndex] = key;
            values[insertIndex] = value;
            if (checkedMode != 0)
                checked[insertIndex] = checkedMode == 1;
            return null;
        }
        if (hasDeleted && count >= keys.length) {
            compact();
            insertIndex = ~ContainerArrays.binarySearch(keys, size, key);
        }
        keys = GrowingArrays.insert(keys, size, insertIndex, key);
        values = GrowingArrays.insert(values, size, insertIndex, value);
        checked = GrowingArrays.insert(checked, size, insertIndex, checkedMode == 1);
        size++;
        return null;
    }

    /** Removes the entry at {@code index}; returns its value or null. */
    public Object removeAt(int index) {
        Object value = values[index];
        if (value == DELETED)
            return null;
        values[index] = DELETED;
        hasDeleted = true;
        return value;
    }

    public void setCheckedAt(int index, boolean isChecked) {
        if (hasDeleted)
            compact();
        checked[index] = isChecked;
    }

    public int size() {
        if (hasDeleted)
            compact();
        return size;
    }

    public void clear() {
        keys = new long[16];
        values = new Object[16];
        checked = new boolean[16];
        size = 0;
        hasDeleted = false;
    }

    public Object valueAt(int index) {
        if (hasDeleted)
            compact();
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
            Object value = valueAt(i);
            if (value != this)
                sb.append(value);
            else
                sb.append("(this Map)");
            sb.append(" [");
            sb.append(isCheckedAt(i));
            sb.append("]");
        }
        sb.append('}');
        return sb.toString();
    }
}

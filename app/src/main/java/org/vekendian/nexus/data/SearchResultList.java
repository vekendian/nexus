package org.vekendian.nexus.data;

import org.vekendian.nexus.core.NumberNameHelper;



/** Growable list of search results: (address, value) pairs with a value type and a selection flag per entry. */
public class SearchResultList {

    /** Interleaved address/value: entry i is at [2*i] (address) and [2*i+1] (value). */
    private long[] addressValuePairs;

    private int[] types;

    private boolean[] selected;

    int count;

    public SearchResultList() {
        this(0);
    }

    public SearchResultList(int capacity) {
        resize(ContainerArrays.idealLongArraySize(capacity));
    }

    private void grow() {
        int size = count;
        resize(size + (size < 6 ? 12 : size >> 1));
    }

    private void resize(int capacity) {
        long[] newPairs;
        int[] newTypes;
        boolean[] newSelected;
        if (capacity == 0) {
            newPairs = ContainerArrays.EMPTY_LONGS;
            newTypes = ContainerArrays.EMPTY_INTS;
            newSelected = ContainerArrays.EMPTY_BOOLEANS;
        } else {
            newTypes = new int[capacity];
            newSelected = new boolean[capacity];
            newPairs = new long[capacity * 2];
        }
        int size = count;
        if (size != 0) {
            System.arraycopy(addressValuePairs, 0, newPairs, 0, size * 2);
            System.arraycopy(types, 0, newTypes, 0, size);
            System.arraycopy(selected, 0, newSelected, 0, size);
        }
        addressValuePairs = newPairs;
        types = newTypes;
        selected = newSelected;
    }

    static IndexOutOfBoundsException throwIndexOutOfBounds(int index, int size) {
        throw new IndexOutOfBoundsException("Invalid index " + index + ", size is " + size);
    }

    public void add(long address, long value, int type, boolean checked) {
        int size = count;
        if (size == types.length)
            grow();
        int pairIndex = size * 2;
        addressValuePairs[pairIndex] = address;
        addressValuePairs[pairIndex + 1] = value;
        types[size] = type;
        selected[size] = checked;
        count = size + 1;
    }

    public void setSelected(int index, boolean checked) {
        selected[index] = checked;
    }

    public boolean isSelected(int index) {
        return selected[index];
    }

    public void clear() {
        count = 0;
    }

    public void ensureCapacity(int capacity) {
        if (types.length < capacity)
            resize(capacity);
    }

    public NumberNameHelper get(int index, NumberNameHelper reuse) {
        int size = count;
        if (index >= size)
            throwIndexOutOfBounds(index, size);
        int pairIndex = index * 2;
        if (reuse == null)
            return new NumberNameHelper(addressValuePairs[pairIndex], addressValuePairs[pairIndex + 1], types[index]);
        reuse.longValue = addressValuePairs[pairIndex];
        reuse.longValue2 = addressValuePairs[pairIndex + 1];
        reuse.intValue = types[index];
        return reuse;
    }

    public int size() {
        return count;
    }

    /** Shrinks the backing arrays to the current size. */
    public void trimToSize() {
        int size = count;
        if (size == selected.length)
            return;
        resize(size);
    }
}

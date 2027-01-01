package org.vekendian.nexus.data;

import java.lang.reflect.Array;

/** Static append/insert helpers for primitive and object arrays that grow by doubling (minimum 8). */
/** Static append/insert helpers for primitive and object arrays that grow by doubling (minimum 8). */
public abstract class GrowingArrays {
    public static int[] append(int[] array, int size, int element) {
        if (size + 1 > array.length) {
            int[] dest = new int[growSize(size)];
            System.arraycopy(array, 0, dest, 0, size);
            array = dest;
        }
        array[size] = element;
        return array;
    }

    public static Object[] append(Object[] array, int size, Object element) {
        if (size + 1 > array.length) {
            Object[] dest = (Object[]) Array.newInstance(array.getClass().getComponentType(), growSize(size));
            System.arraycopy(array, 0, dest, 0, size);
            array = dest;
        }
        array[size] = element;
        return array;
    }

    public static int growSize(int currentSize) {
        if (currentSize <= 4)
            return 8;
        return currentSize * 2;
    }

    public static long[] insert(long[] array, int size, int index, long element) {
        if (size + 1 <= array.length) {
            System.arraycopy(array, index, array, index + 1, size - index);
            array[index] = element;
            return array;
        }
        long[] newArray = new long[growSize(size)];
        System.arraycopy(array, 0, newArray, 0, index);
        newArray[index] = element;
        System.arraycopy(array, index, newArray, index + 1, array.length - index);
        return newArray;
    }

    public static Object[] insert(Object[] array, int size, int index, Object element) {
        if (size + 1 <= array.length) {
            System.arraycopy(array, index, array, index + 1, size - index);
            array[index] = element;
            return array;
        }
        Object[] newArray = (Object[]) Array.newInstance(array.getClass().getComponentType(), growSize(size));
        System.arraycopy(array, 0, newArray, 0, index);
        newArray[index] = element;
        System.arraycopy(array, index, newArray, index + 1, array.length - index);
        return newArray;
    }

    public static boolean[] insert(boolean[] array, int size, int index, boolean element) {
        if (size + 1 <= array.length) {
            System.arraycopy(array, index, array, index + 1, size - index);
            array[index] = element;
            return array;
        }
        boolean[] newArray = new boolean[growSize(size)];
        System.arraycopy(array, 0, newArray, 0, index);
        newArray[index] = element;
        System.arraycopy(array, index, newArray, index + 1, array.length - index);
        return newArray;
    }
}

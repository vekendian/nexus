package org.vekendian.nexus.ui.base;

import android.util.SparseArray;


import java.lang.reflect.Field;

import org.vekendian.nexus.core.WriteHelper;


/**
 * SparseArray that survives a corrupted internal state (mSize larger than its arrays, caused by racy access):
 * on ArrayIndexOutOfBoundsException it clamps mSize via reflection and retries the operation once.
 */
public class DeclaredFieldHelper extends SparseArray {

    private void repairSize() {
        try {
            Field keysField = SparseArray.class.getDeclaredField("mKeys");
            keysField.setAccessible(true);
            Field valuesField = SparseArray.class.getDeclaredField("mValues");
            valuesField.setAccessible(true);
            Field sizeField = SparseArray.class.getDeclaredField("mSize");
            sizeField.setAccessible(true);
            int size = sizeField.getInt(this);
            int keysLength = ((int[]) keysField.get(this)).length;
            int valuesLength = ((Object[]) valuesField.get(this)).length;
            if (size > keysLength || size > valuesLength)
                sizeField.setInt(this, Math.min(Math.min(size, keysLength), valuesLength));
        } catch (Throwable e) {
            WriteHelper.getS("Failed fix", e);
        }
    }

    public synchronized Object getB(int key) {
        return get(key);
    }

    public synchronized void handleC(int key, Object value) {
        put(key, value);
    }

    @Override
    public void clear() {
        try {
            super.clear();
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
            repairSize();
            super.clear();
        }
    }

    @Override
    public void delete(int key) {
        try {
            super.delete(key);
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
            repairSize();
            super.delete(key);
        }
    }

    @Override
    public Object get(int key, Object valueIfKeyNotFound) {
        try {
            return super.get(key, valueIfKeyNotFound);
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
            repairSize();
            return super.get(key, valueIfKeyNotFound);
        }
    }

    @Override
    public int indexOfKey(int key) {
        try {
            return super.indexOfKey(key);
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
            repairSize();
            return super.indexOfKey(key);
        }
    }

    @Override
    public void put(int key, Object value) {
        try {
            super.put(key, value);
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
            repairSize();
            super.put(key, value);
        }
    }

    @Override
    public void removeAt(int index) {
        super.removeAt(index);
    }

    @Override
    public int size() {
        try {
            return super.size();
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
            repairSize();
            return super.size();
        }
    }
}

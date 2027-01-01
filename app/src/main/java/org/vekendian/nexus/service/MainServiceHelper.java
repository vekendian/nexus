package org.vekendian.nexus.service;


import java.util.ArrayList;
import java.util.List;

import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.LongSparseLongMap;


public class MainServiceHelper {

    private final LongSparseLongMap[] ggNoopHelper2Array;

    public MainServiceHelper() {
        this(10);
    }

    public MainServiceHelper(int capacity) {
        LongSparseLongMap[] stores = new LongSparseLongMap[7];
        for (int i2 = 0; i2 < 7; i2++) {
            stores[i2] = new LongSparseLongMap(capacity);
        }
        this.ggNoopHelper2Array = stores;
    }

    public void handleNumberOfTrailing(long address, int type, MainServiceHelper2 result) {
        boolean found;
        LongSparseLongMap store;
        int index;
        int typeIndex = Integer.numberOfTrailingZeros(type);
        if (typeIndex >= 7 || (index = (store = this.ggNoopHelper2Array[typeIndex]).indexOfKey(address)) < 0) {
            found = false;
        } else {
            result.longValue = store.valueAt(index);
            found = true;
        }
        result.flag2 = found;
    }

    public List getList() {
        ArrayList items = new ArrayList();
        LongSparseLongMap[] stores = this.ggNoopHelper2Array;
        for (int i = 0; i < 7; i++) {
            LongSparseLongMap store = stores[i];
            int size = store.size();
            if (size > 0) {
                int type = 1 << i;
                for (int j = 0; j < size; j++) {
                    try {
                        NumberNameHelper item = new NumberNameHelper();
                        item.intValue = type;
                        item.longValue = store.keyAt(j);
                        item.longValue2 = store.valueAt(j);
                        items.add(item);
                    } catch (ArrayIndexOutOfBoundsException e) {
                        WriteHelper.getS("Concurent modification for " + i, e);
                    }
                }
            }
        }
        return items;
    }

    public boolean isNumberOfTrailing(long address, int type, long originalValue) {
        int typeIndex = Integer.numberOfTrailingZeros(type);
        if (typeIndex < 7) {
            return this.ggNoopHelper2Array[typeIndex].put(address, originalValue);
        }
        return false;
    }

    public void runD() {
        LongSparseLongMap[] stores = this.ggNoopHelper2Array;
        boolean reverted = false;
        for (int i = 0; i < 7; i++) {
            LongSparseLongMap store = stores[i];
            int size = store.size();
            if (size > 0) {
                if (!reverted) {
                    reverted = true;
                }
                int flags = (1 << i) | 16777216;
                for (int j = 0; j < size; j++) {
                    try {
                        NumberNameHelper item = new NumberNameHelper();
                        item.intValue = flags;
                        item.longValue = store.keyAt(j);
                        item.longValue2 = store.valueAt(j);
                        item.runA();
                    } catch (ArrayIndexOutOfBoundsException e) {
                        WriteHelper.getS("Concurent modification for " + i, e);
                    }
                }
            }
        }
        if (reverted) {
            MainService.instance.runE02();
        }
    }

    public int getE() {
        LongSparseLongMap[] stores = this.ggNoopHelper2Array;
        int total = 0;
        for (int i = 0; i < 7; i++) {
            total += stores[i].size();
        }
        return total;
    }

    public void runF() {
        LongSparseLongMap[] stores = this.ggNoopHelper2Array;
        for (int i = 0; i < 7; i++) {
            stores[i].clear();
        }
    }
}

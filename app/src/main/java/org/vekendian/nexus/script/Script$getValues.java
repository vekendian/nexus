package org.vekendian.nexus.script;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.ToolsHelperProcessName;


final class Script$getValues extends Script$BusyApiFunction {
    final ArrayList arrayList3;
    long[] longArray;
    int[] intArray;
    int intValue3;
    final Script script22;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Script$getValues(Script script) {
        super(script);
        this.script22 = script;
        this.arrayList3 = new ArrayList();
        this.longArray = null;
        this.intArray = null;
    }

    @Override
    protected int getY2() {
        return 1;
    }

    @Override
    protected Varargs getAllocateFail() {
        ArrayList keys = this.arrayList3;
        LuaTable result = new LuaTable();
        result.handleXmR1(this.intValue3);
        ArrayList values = Script.arrayList12;
        int index = 0;
        if (values != null) {
            Script.intValue9++;
            Script.arrayList12 = null;
            Iterator iterator = values.iterator();
            while (iterator.hasNext()) {
                result.handleXmD2((LuaValue) keys.get(index), Script.getLuaTable4(null, (NumberNameHelper) iterator.next()));
                index++;
            }
        } else {
            Script.intValue9 += 100000;
            LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), new RuntimeException("memList is null " + Script.intValue9), false);
        }
        this.intArray = null;
        this.longArray = null;
        keys.clear();
        keys.trimToSize();
        return result;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        LuaTable items = varargs.getLuaTable9(1);
        ArrayList keys = this.arrayList3;
        this.intArray = null;
        this.longArray = null;
        int capacity = items.getXmD3() + items.getXmE32();
        long[] addresses = new long[capacity];
        int[] types = new int[capacity];
        keys.clear();
        keys.ensureCapacity(capacity);
        ToolsHelperProcessName process = MainService.instance.z1_d3;
        boolean is64Bit = process != null ? process.flag4 : false;
        NumberNameHelper item = new NumberNameHelper(0L, 0L, 4);
        int arrayCount = 0;
        int count = 0;
        int overflowCount = 0;
        for (LuaTable2 iterator = items.getXmS3(); iterator.isC(); iterator = iterator) {
            if (iterator.getA() != 0) {
                arrayCount++;
            }
            LuaValue key = iterator.getLuaValue();
            Script.getNumberNameHelper(item, iterator.getLuaValue2().getXmH0(), (byte) 2, is64Bit);
            if (count == addresses.length) {
                overflowCount++;
                int growth = count >> 1;
                if (growth < 10) {
                    growth = 10;
                }
                LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), new RuntimeException("OF " + overflowCount + "; " + addresses.length + "; " + items.getXmD3() + " + " + items.getXmE32() + "; " + key.isXmH1() + ": " + key + "; " + items.getLuaValue62() + "; " + items), false);
                int newCapacity = growth + count;
                long[] grownAddresses = Arrays.copyOf(addresses, newCapacity);
                types = Arrays.copyOf(types, newCapacity);
                addresses = grownAddresses;
            }
            addresses[count] = item.longValue;
            types[count] = item.intValue & 127;
            keys.add(key);
            count++;
            is64Bit = is64Bit;
        }
        this.intValue3 = arrayCount;
        if (types.length != count) {
            types = Arrays.copyOf(types, count);
        }
        this.intArray = types;
        if (addresses.length != count) {
            addresses = Arrays.copyOf(addresses, count);
        }
        this.longArray = addresses;
        if (count != 0) {
            return super.getNumberName(varargs);
        }
        this.intArray = null;
        this.longArray = null;
        return new LuaTable();
    }

    @Override
    public Varargs getConfigRanges(Varargs varargs) {
        MainService.instance.exitHelper.handleR(this.script22.getT3(), this.intArray, this.longArray);
        this.intArray = null;
        this.longArray = null;
        return null;
    }

    @Override
    String getReplace() {
        return "gg.getValues(table values) -> table || string with error";
    }
}

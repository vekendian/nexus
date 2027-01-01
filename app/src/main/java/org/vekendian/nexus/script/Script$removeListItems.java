package org.vekendian.nexus.script;

import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;



final class Script$removeListItems extends Script$ApiFunction {
    final Script script41;

    Script$removeListItems(Script script) {
        this.script41 = script;
    }

    @Override
    protected int getY2() {
        return 1;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        try {
            LuaTable items = varargs.getLuaTable9(1);
            items.getIntValue26();
            long[] addresses = new long[items.getXmD3() + items.getXmE32()];
            int count = 0;
            LuaString addressKey = Script.LUA_STRING_ARRAY[0];
            LuaTable2 iterator = items.getXmS3();
            while (iterator.isC()) {
                LuaValue item = iterator.getLuaValue2();
                addresses[count] = item.isXmO1() ? Script.getLuaTable3((LuaTable) item, addressKey) : item.getXmC0();
                count++;
            }
            Object lock = new Object();
            synchronized (lock) {
                try {
                    LooperHelper.handleRunnable3(new Inner1(this, addresses, count, lock));
                    Script.handleCurrentThread2(lock);
                } catch (Throwable e) {
                    throw e;
                }
            }
            return LuaValue.LUA_BOOLEAN;
        } catch (LuaValueException e) {
            throw e;
        } catch (Throwable e) {
            WriteHelper.getL("Failed remove list items", e);
            return LuaValue.getLuaString11(Script.getV3(e));
        }
    }

    @Override
    String getReplace() {
        return "gg.removeListItems(table items) -> true || string with error";
    }

    static class Inner1 implements Runnable {

        final long[] jArr2;

        final int intValue;

        final Object object;

        final Script$removeListItems script$removeListItems2;

        Inner1(Script$removeListItems script$removeListItems, long[] addresses, int count, Object lock) {
            this.script$removeListItems2 = script$removeListItems;
            this.jArr2 = addresses;
            this.intValue = count;
            this.object = lock;
        }

        @Override
        public void run() {
            try {
                MainService.instance.savedListAdapter5.removeAddresses(this.jArr2, this.intValue);
            } catch (Throwable e) {
                WriteHelper.getL("Failed remove list items", e);
            }
            synchronized (this.object) {
                try {
                    this.object.notifyAll();
                } catch (Throwable e) {
                    throw e;
                }
            }
        }
    }

}

package org.vekendian.nexus.script;

import org.vekendian.nexus.core.ExitHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.listener.BusyDialogFailClickListener;
import org.vekendian.nexus.ui.listener.BusyDialogHelper3;
import org.vekendian.nexus.util.ToolsHelperProcessName;



/** Lua {@code gg.setValues(values)}: writes a table of {address, flags, value} items into target memory. */
final class Script$setValues extends Script$ApiFunction {
    final Script script52;

    Script$setValues(Script script) {
        this.script52 = script;
    }

    @Override
    protected int getY2() {
        return 1;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        LuaTable values = varargs.getLuaTable9(1);
        MainService mainService = MainService.instance;
        ToolsHelperProcessName process = mainService.z1_d3;
        boolean is64Bit = process != null && process.flag4;
        ExitHelper exitHelper = mainService.exitHelper;
        LuaString valueKey = Script.LUA_STRING_ARRAY[1];
        LuaTable2 iterator = values.getXmS3();
        while (iterator.isC()) {
            LuaTable itemTable = iterator.getLuaValue2().getXmH0();
            try {
                NumberNameHelper item = Script.getNumberNameHelper(null, itemTable, (byte) 1, is64Bit);
                int type = item.intValue & 127;
                item.intValue = type;
                if (type != 0) {
                    BusyDialogHelper3 parsedNumber = BusyDialogFailClickListener.getNumberOutOf(Script.getD3(Script.getH3(itemTable, valueKey)), false);
                    exitHelper.handleNumberNameHelper(item, parsedNumber != null ? parsedNumber.intValue : 0);
                }
            } catch (NumberFormatException e) {
                throw Script.getMessage3(iterator.getLuaValue(), itemTable, e);
            }
        }
        mainService.exitHelper.handleC(script52.getT3());
        // Block the script thread until the UI-thread step has run.
        Object lock = new Object();
        synchronized (lock) {
            LooperHelper.handleRunnable3(new Inner1(this, lock));
            Script.handleCurrentThread2(lock);
        }
        return LuaValue.LUA_BOOLEAN;
    }

    @Override
    String getReplace() {
        return "gg.setValues(table values) -> true || string with error";
    }

    /** UI-thread step of {@code gg.setValues}: notifies the service about the change, then wakes the waiting script thread. */
    static class Inner1 implements Runnable {

        final Object object;

        final Script$setValues script$setValues2;

        Inner1(Script$setValues setValues, Object lock) {
            this.script$setValues2 = setValues;
            this.object = lock;
        }

        @Override
        public void run() {
            MainService.instance.handleF0(script$setValues2.script52.getT3());
            synchronized (object) {
                object.notifyAll();
            }
        }
    }

}

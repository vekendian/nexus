package org.vekendian.nexus.script;


import java.util.ArrayList;

import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.adapter.SavedListAdapter;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/** gg.addListItems: parses a table of items and adds them to the saved list. */
final class Script$addListItems extends Script$ApiFunction {
    final ArrayList arrayList2 = new ArrayList();
    LuaValue luaValue = null;
    final Script script2;

    Script$addListItems(Script script) {
        this.script2 = script;
    }

    @Override
    protected int getY2() {
        return 1;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        Varargs result;
        ArrayList items = this.arrayList2;
        try {
            items.clear();
            LuaTable itemsTable = varargs.getLuaTable9(1);
            ToolsHelperProcessName process = MainService.instance.z1_d3;
            boolean is64Bit = process != null && process.flag4;
            LuaTable2 iterator = itemsTable.getXmS3();
            while (iterator.isC()) {
                LuaValue itemValue = iterator.getLuaValue2();
                try {
                    NumberNameHelper4 item = Script.getNumberNameHelper2(itemValue.getXmH0(), is64Bit);
                    if (item != null) {
                        items.add(item);
                    }
                } catch (NumberFormatException | LuaValueException e) {
                    throw Script.getMessage3(iterator.getLuaValue(), itemValue, e);
                }
            }
            this.luaValue = null;
            Object lock = new Object();
            synchronized (lock) {
                LooperHelper.handleRunnable3(new Inner1(this, lock));
                Script.handleCurrentThread2(lock);
            }
            result = this.luaValue;
        } catch (Throwable e) {
            WriteHelper.getL("Failed add list items", e);
            result = LuaValue.getLuaString11(Script.getV3(e));
        }
        try {
            items.clear();
            items.trimToSize();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        this.luaValue = null;
        return result;
    }

    @Override
    String getReplace() {
        return "gg.addListItems(table items) -> true || string with error";
    }

    /** UI-thread part of gg.addListItems: adds the parsed items to the saved list and wakes the script. */
    static class Inner1 implements Runnable {

        final Object object;

        final Script$addListItems script$addListItems2;

        Inner1(Script$addListItems function, Object lock) {
            this.script$addListItems2 = function;
            this.object = lock;
        }

        @Override
        public void run() {
            ArrayList<NumberNameHelper4> items = this.script$addListItems2.arrayList2;
            try {
                SavedListAdapter savedList = MainService.instance.savedListAdapter5;
                for (NumberNameHelper4 item : items) {
                    if (item != null) {
                        savedList.putItem(item, (byte) 0, false);
                    }
                }
                savedList.notifyDataSetChanged();
                savedList.reloadValues();
                this.script$addListItems2.luaValue = LuaValue.LUA_BOOLEAN;
            } catch (Throwable e) {
                WriteHelper.getL("Failed add list items", e);
                this.script$addListItems2.luaValue = LuaValue.getLuaString11(Script.getV3(e));
            }
            synchronized (this.object) {
                this.object.notifyAll();
            }
        }
    }

}

package org.vekendian.nexus.script;


import java.io.Writer;
import java.util.ArrayList;

import org.vekendian.nexus.core.EMaxHelper;
import org.vekendian.nexus.core.EMaxShowHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.SearchResultList;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;


final class Script$getResults extends Script$BusyApiFunction {
    private byte byteValue;
    final Script script18;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Script$getResults(Script script) {
        super(script);
        this.script18 = script;
    }

    private ArrayList getArrayList() {
        ArrayList results = new ArrayList(MainService.instance.arraycopyHelper.size());
        Object lock = new Object();
        synchronized (lock) {
            try {
                LooperHelper.handleRunnable3(new Inner1(this, results, lock));
                Script.handleCurrentThread2(lock);
            } catch (Throwable e) {
                throw e;
            }
        }
        return results;
    }

    @Override
    protected int getY2() {
        return 9;
    }

    @Override
    protected Varargs getAllocateFail() {
        int luaIndex = 1;
        this.script18.flag3 = true;
        Script script = this.script18;
        byte requestId = this.byteValue;
        script.byteValue5 = requestId;
        ArrayList<NumberNameHelper> results = Script.getArrayList2(requestId);
        if (results == null) {
            Script script2 = this.script18;
            if (!script2.flag4) {
                script2.flag4 = true;
                WriteHelper.getP("getResults: no reply capture for seq " + ((int) this.byteValue) + "; using the shared result list");
            }
            results = getArrayList();
        }
        LuaTable table = new LuaTable();
        table.handleXmR1(results.size());
        for (NumberNameHelper item : results) {
            if (item != null) {
                table.handleXmY1(luaIndex, Script.getLuaTable4(null, item));
                luaIndex++;
            }
        }
        return table;
    }

    @Override
    public Varargs getConfigRanges(Varargs varargs) {
        int maxCount = varargs.getD(1);
        int skip = varargs.getY3(2, 0);
        try {
            EMaxHelper filter = EMaxShowHelper.getTrim(varargs.getA0(3, 0L), varargs.getA0(4, -1L), varargs.getZ3(5, null), varargs.getZ3(6, null), varargs.getY3(7, 0), varargs.getZ3(8, null), varargs.getY3(9, 0));
            byte requestId = this.script18.getT3();
            this.byteValue = requestId;
            Script.getArrayList3(requestId);
            Script script = this.script18;
            script.byteValue5 = Script.getJ3(script.byteValue5);
            EMaxShowHelper.handleH(this.byteValue, maxCount, skip, filter);
            return null;
        } catch (LuaValueException e) {
            throw e;
        } catch (Throwable e) {
            return LuaValue.getLuaString11(Script.getV3(e));
        }
    }

    @Override
    protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
        if (argIndex != 7) {
            if (argIndex == 9 && arg.isXmH1()) {
                return Script$ApiFunction.isWriter(writer, this.script18.scriptConsts.scriptConstArray8, arg);
            }
        } else if (arg.isXmH1()) {
            return Script$ApiFunction.isWriter(writer, this.script18.scriptConsts.scriptConstArray2, arg);
        }
        return super.isRethrow(writer, argIndex, arg);
    }

    @Override
    String getReplace() {
        return "gg.getResults(int maxCount [, int skip = 0 [, long addressMin = nil [, long addressMax = nil [, string valueMin = nil [, string valueMax = nil [, int type = nil [, string fractional = nil [, int pointer = nil]]]]]]]]) -> table || string with error";
    }

    static class Inner1 implements Runnable {

        final ArrayList arrayList2;

        final Object object;

        final Script$getResults script$getResults2;

        Inner1(Script$getResults script$getResults, ArrayList arrayList, Object lock) {
            this.script$getResults2 = script$getResults;
            this.arrayList2 = arrayList;
            this.object = lock;
        }

        @Override
        public void run() {
            SearchResultList results = MainService.instance.arraycopyHelper;
            for (int index = 0; index < results.size(); index++) {
                try {
                    NumberNameHelper item = results.get(index, null);
                    if (item != null) {
                        this.arrayList2.add(item);
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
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

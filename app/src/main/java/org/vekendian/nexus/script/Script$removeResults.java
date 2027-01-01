package org.vekendian.nexus.script;

import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;



final class Script$removeResults extends Script$ApiFunction {
    final Script script42;

    Script$removeResults(Script script) {
        this.script42 = script;
    }

    @Override
    protected int getY2() {
        return 1;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        this.script42.runY3();
        MainService.instance.exitHelper.handleI02(this.script42.getT3(), Script.getArrayList4(varargs));
        Object lock = new Object();
        synchronized (lock) {
            try {
                LooperHelper.handleRunnable3(new Inner1(this, lock));
                Script.handleCurrentThread2(lock);
            } catch (Throwable e) {
                throw e;
            }
        }
        return LuaValue.LUA_BOOLEAN;
    }

    @Override
    String getReplace() {
        return "gg.removeResults(table results) -> true || string with error";
    }

    static class Inner1 implements Runnable {

        final Object object;

        final Script$removeResults script$removeResults2;

        Inner1(Script$removeResults script$removeResults, Object lock) {
            this.script$removeResults2 = script$removeResults;
            this.object = lock;
        }

        @Override
        public void run() {
            MainService.instance.handleVisibility(false);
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

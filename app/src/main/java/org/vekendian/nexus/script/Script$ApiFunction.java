package org.vekendian.nexus.script;


import java.io.IOException;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.Globals;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.lib.VarArgFunction;
import org.vekendian.nexus.service.MainService;


/**
 * Base class of every {@code gg.*} script API function: writes the call into the script debug log,
 * and by default runs the work on the UI thread while the script thread waits for the result.
 */
public abstract class Script$ApiFunction extends VarArgFunction {
    static WeakReference weakReference = new WeakReference(null);
    static WeakReference weakReference2 = new WeakReference(null);
    /** Key filters used when logging table arguments (bit i of the mask selects Script.LUA_STRING_ARRAY[i]). */
    private static Map addressFlagsKeyFilter = null;
    private static Map addressValueFlagsKeyFilter = null;
    private static Map addressKeyFilter = null;
    private static Map allKeysKeyFilter = null;
    private String cachedName;
    private final boolean isBusyFunction = this instanceof Script$BusyApiFunction;
    private volatile Varargs uiResult = null;
    private volatile Throwable uiError = null;
    protected volatile Object script4 = new Object();

    private static Map buildKeyFilter(int keyMask) {
        HashMap keyFilter = new HashMap();
        for (int keyIndex = 0; keyIndex < 8; keyIndex++) {
            if (((1 << keyIndex) & keyMask) != 0) {
                keyFilter.put(Script.LUA_STRING_ARRAY[keyIndex], LuaValue.LUA_VALUE5);
            }
        }
        return keyFilter;
    }

    static boolean isWrite(Script$ApiFunction function, Writer writer, int argIndex, LuaValue arg) throws IOException {
        if (arg instanceof LuaString) {
            return Script$Consts.isWrite3(writer, arg.getIndexOf4());
        }
        if (!(arg instanceof LuaTable)) {
            writer.write(arg.getIndexOf4());
            return true;
        }
        Map keyFilter = null;
        if (function != null && argIndex == 1) {
            if ((function instanceof Script$removeResults) || (function instanceof Script$loadResults) || (function instanceof Script$getValues)) {
                if (addressFlagsKeyFilter == null) {
                    addressFlagsKeyFilter = buildKeyFilter(5);
                }
                keyFilter = addressFlagsKeyFilter;
            } else if (function instanceof Script$setValues) {
                if (addressValueFlagsKeyFilter == null) {
                    addressValueFlagsKeyFilter = buildKeyFilter(7);
                }
                keyFilter = addressValueFlagsKeyFilter;
            } else if ((function instanceof Script$getValuesRange) || (function instanceof Script$removeListItems)) {
                if (addressKeyFilter == null) {
                    addressKeyFilter = buildKeyFilter(1);
                }
                keyFilter = addressKeyFilter;
            } else if (function instanceof Script$addListItems) {
                if (allKeysKeyFilter == null) {
                    allKeysKeyFilter = buildKeyFilter(255);
                }
                keyFilter = allKeysKeyFilter;
            }
        }
        ((LuaTable) arg).getXmE3(writer, keyFilter);
        return true;
    }

    private void writeArgs(Writer writer, Varargs varargs) throws IOException {
        int argCount = varargs.getU();
        int maxLoggedArgs = getY2();
        if (maxLoggedArgs >= 0 && argCount > maxLoggedArgs) {
            argCount = maxLoggedArgs;
        }
        for (int argIndex = 1; argIndex <= argCount; argIndex++) {
            if (argIndex != 1) {
                writer.write(", ");
            }
            if (!isRethrow(writer, argIndex, varargs.getLuaValue37(argIndex))) {
                return;
            }
        }
    }

    protected static boolean isWriter(Writer writer, Script$Const[] consts, LuaValue arg) {
        return Script$Consts.isWrite(writer, consts, arg.getXmY22());
    }

    protected static boolean isWriter2(Writer writer, LuaValue arg) {
        return Script$Consts.isWrite2(writer, arg.getXmZ22());
    }

    @Override
    public String getT2() {
        String name = this.cachedName;
        if (name != null) {
            return name;
        }
        name = super.getT2();
        this.cachedName = name;
        return name;
    }

    protected abstract int getY2();

    protected String getZ2() {
        return null;
    }

    protected Varargs getAllocateFail() {
        return LuaValue.LUA_BOOLEAN;
    }

    public Varargs getNumberName(Varargs varargs) {
        this.uiResult = null;
        this.uiError = null;
        Inner1 uiTask = new Inner1(this, varargs);
        synchronized (this.script4) {
            LooperHelper.handleRunnable3(uiTask);
            Script.handleCurrentThread2(this.script4);
        }
        Throwable error = this.uiError;
        this.uiError = null;
        if (error != null) {
            this.uiResult = null;
            if (error instanceof RuntimeException) {
                throw (RuntimeException) error;
            }
            throw new RuntimeException(error);
        }
        Varargs result = this.uiResult;
        this.uiResult = null;
        if (!this.isBusyFunction || result != null) {
            return result;
        }
        // Busy functions finish asynchronously: the script is woken up once the service is done.
        String busyResponse = getZ2();
        return busyResponse == null ? getAllocateFail() : LuaValue.getLuaString11(busyResponse);
    }

    public Varargs getConfigRanges(Varargs varargs) {
        return LuaValue.LUA_VALUE5;
    }

    protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
        try {
            return isWrite(this, writer, argIndex, arg);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    /** Builds a Lua stub ("function (args) end, -- usage") from the usage string. */
    @Override
    public String getIndexOf4() {
        String usage = getReplace();
        String strippedUsage = usage.replace("[", "").replace("]", "").replace(" ,", ",");
        Pattern argListPattern = (Pattern) weakReference.get();
        if (argListPattern == null) {
            argListPattern = Pattern.compile(".*(\\(.*\\)).*");
            weakReference = new WeakReference(argListPattern);
        }
        String paramList = argListPattern.matcher(strippedUsage).replaceAll("$1");
        Pattern paramNamePattern = (Pattern) weakReference2.get();
        if (paramNamePattern == null) {
            paramNamePattern = Pattern.compile("(?<=[\\(,])( ?)\\s*\\S*\\s*(\\S*)(\\s*=\\s*[^,\\)]*)?(?=[,\\)])");
            weakReference2 = new WeakReference(paramNamePattern);
        }
        return "function " + paramNamePattern.matcher(paramList).replaceAll("$1$2") + " end, -- " + usage;
    }

    protected void handleWrite2(Writer writer, Varargs varargs) throws IOException {
        if ((this instanceof Script$isVisible) || (this instanceof Script$internal1) || (this instanceof Script$internal2) || (this instanceof Script$sleep)) {
            return;
        }
        writer.write(getT2());
        writer.write("(");
        writeArgs(writer, varargs);
        writer.write(")\n");
    }

    /** Excludes the time spent writing the debug log from the script run time. */
    private static void addDebugLogTime(Script$DebugLog debugLog, long startNanos) {
        Globals globals = debugLog.globals5;
        globals.intValue15 = (int) (((long) globals.intValue15) + ((System.nanoTime() - startNanos) / 1000000));
    }

    @Override
    public final Varargs invoke(Varargs varargs) {
        ThreadLocal currentFunction = Varargs.THREAD_LOCAL;
        VarArgFunction previousFunction = (VarArgFunction) currentFunction.get();
        currentFunction.set(this);
        try {
            LuaValue firstArg = varargs.getThis14();
            if ((firstArg instanceof LuaString) && firstArg.getIntValue26() > 1000000) {
                varargs = LuaValue.getVarargs23(firstArg.getThis6().getLuaString10(0, 1000000), varargs.getVarargs29(2));
            }
            Script$DebugLog debugLog = Script.scriptDebugLog;
            if (debugLog != null) {
                long startNanos = System.nanoTime();
                try {
                    handleWrite2(debugLog.writer4, varargs);
                } catch (Throwable e) {
                    WriteHelper.getS("Failed write log for " + getT2(), e);
                }
                addDebugLogTime(debugLog, startNanos);
            }
            Varargs result = getNumberName(varargs);
            if (((this instanceof Script$alert) || (this instanceof Script$prompt) || (this instanceof Script$choice) || (this instanceof Script$multiChoice)) && debugLog != null) {
                long startNanos = System.nanoTime();
                try {
                    Writer writer = debugLog.writer4;
                    writer.write("--[[ return: ");
                    writer.write(result == null ? "null" : result.toString());
                    writer.write(" ]]\n");
                } catch (Throwable e) {
                    WriteHelper.getS("Failed log for " + getT2(), e);
                }
                addDebugLogTime(debugLog, startNanos);
            }
            if ((this instanceof Script$getResults) && (result instanceof LuaTable) && debugLog != null) {
                long startNanos = System.nanoTime();
                try {
                    Writer writer = debugLog.writer4;
                    writer.write("--[[ count: ");
                    writer.write(Integer.toString(((LuaTable) result).getIntValue26()));
                    writer.write(" ]]\n");
                } catch (Throwable e) {
                    WriteHelper.getS("Failed log for " + getT2(), e);
                }
                addDebugLogTime(debugLog, startNanos);
            }
            if (result == LuaValue.LUA_BOOLEAN && (((this instanceof Script$searchNumber) || (this instanceof Script$refineNumber) || (this instanceof Script$startFuzzy) || (this instanceof Script$searchFuzzy) || (this instanceof Script$searchAddress) || (this instanceof Script$refineAddress)) && debugLog != null)) {
                long startNanos = System.nanoTime();
                try {
                    Writer writer = debugLog.writer4;
                    writer.write("--[[ found: ");
                    writer.write(Long.toString(MainService.instance.longValue4));
                    writer.write(" ]]\n");
                } catch (Throwable e) {
                    WriteHelper.getS("Failed log for " + getT2(), e);
                }
                addDebugLogTime(debugLog, startNanos);
            }
            return result;
        } finally {
            currentFunction.set(previousFunction);
        }
    }

    /** Runs on the UI thread: computes the result and wakes up the waiting script thread. */
    public void handleNotifyAll(Varargs varargs) {
        Varargs result;
        Throwable error = null;
        try {
            result = getConfigRanges(varargs);
            try {
                this.uiResult = result;
            } catch (Throwable e) {
                error = e;
                this.uiError = error;
            }
        } catch (Throwable e) {
            error = e;
            result = null;
        }
        // A busy function returning null completes later; the service wakes the script instead.
        if (this.isBusyFunction && result == null && error == null) {
            return;
        }
        synchronized (this.script4) {
            this.script4.notifyAll();
        }
    }

    abstract String getReplace();

    /** UI-thread task that executes an API function and notifies the waiting script thread. */
    static class Inner1 implements Runnable {

        final Varargs varargs2;

        final Script$ApiFunction script$ApiFunction2;

        Inner1(Script$ApiFunction function, Varargs varargs) {
            this.script$ApiFunction2 = function;
            this.varargs2 = varargs;
        }

        @Override
        public void run() {
            this.script$ApiFunction2.handleNotifyAll(this.varargs2);
        }
    }

}

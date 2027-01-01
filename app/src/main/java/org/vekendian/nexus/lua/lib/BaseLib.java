package org.vekendian.nexus.lua.lib;

import android.system.Os;
import android.system.OsConstants;


import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.Globals;
import org.vekendian.nexus.lua.LuaClosure;
import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaThread;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;


public class BaseLib extends TwoArgFunction implements CallbackF {
    Globals globals;
    BaseLibDebugLoad baseLibDebugLoad = null;
    byte[] byteArray = null;

    static LuaString getCall2(LuaValue value) {
        LuaValue tostringHandler = value.getLuaValue34(LuaValue.LUA_STRING49);
        if (tostringHandler.isL1()) {
            LuaValue stringValue = value.getThis4();
            return !stringValue.isL1() ? stringValue.getThis6() : LuaValue.getLuaString11(value.getIndexOf4());
        }
        LuaValue converted = tostringHandler.call(value);
        LuaValue convertedString = converted.getThis4();
        if (!convertedString.isL1()) {
            return convertedString.getThis6();
        }
        throw new LuaValueException("'__tostring' must return a string, got '" + converted.getXmD2() + "' ('" + converted + "')");
    }

    InputStream getWrite(LuaString chunk, String filePath, boolean fromFile, InputStream stream) {
        BaseLibDebugLoad loadLog = this.baseLibDebugLoad;
        if (loadLog != null) {
            if (fromFile) {
                if (filePath != null) {
                    try {
                        byte[] buffer = this.byteArray;
                        if (buffer == null) {
                            buffer = new byte[8192];
                            this.byteArray = buffer;
                        }
                        FileDescriptor fd = Os.open(filePath, OsConstants.O_RDONLY, 438);
                        int totalBytes = 0;
                        while (true) {
                            int readCount = Os.read(fd, buffer, 0, buffer.length);
                            if (readCount <= 0) {
                                break;
                            }
                            loadLog.outputStream.write(buffer, 0, readCount);
                            totalBytes += readCount;
                        }
                        Os.close(fd);
                        if (totalBytes > 0) {
                            loadLog.dataOutputStream.writeInt(totalBytes);
                        }
                    } catch (Throwable e) {
                        WriteHelper.getG("Failed write log file from " + filePath, e);
                    }
                }
            } else {
                if (chunk == null) {
                    return new BaseLibInputStream(this, stream, loadLog);
                }
                try {
                    int readCount = chunk.intValue26;
                    if (readCount > 0) {
                        loadLog.outputStream.write(chunk.byteArray3, chunk.intValue25, readCount);
                        loadLog.dataOutputStream.writeInt(readCount);
                    }
                } catch (Throwable e) {
                    WriteHelper.getS("Failed write log file", e);
                }
            }
        }
        return stream;
    }

    public void runZ2() {
        BaseLibDebugLoad loadLog = this.baseLibDebugLoad;
        if (loadLog != null) {
            loadLog.runDebugLoad();
        }
    }

    public Varargs getPrintStackTrace(String fileName, String mode, LuaValue env) {
        InputStream stream = this.globals.callbackF.getInputStream(fileName);
        if (stream == null) {
            return LuaValue.getVarargs23(LuaValue.LUA_VALUE5, LuaValue.getLuaString11("cannot open " + fileName + ": No such file or directory"));
        }
        try {
            String absolutePath = this.globals.getCharAt2(fileName).getAbsolutePath();
            Varargs loaded = getMessage2(stream, '@' + absolutePath, mode, env);
            if (loaded instanceof LuaClosure) {
                ((LuaClosure) loaded).text12 = absolutePath;
            }
            if (this.baseLibDebugLoad != null && (loaded instanceof LuaFunction)) {
                getWrite(null, fileName, true, null);
            }
            try {
                stream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return loaded;
        } catch (Throwable e) {
            try {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getName();
                }
                Varargs failure = LuaValue.getVarargs23(LuaValue.LUA_VALUE5, LuaValue.getLuaString11(message));
                try {
                    stream.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return failure;
            } catch (Throwable e2) {
                try {
                    stream.close();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                throw e2;
            }
        }
    }

    public Varargs getMessage2(InputStream stream, String chunkName, String mode, LuaValue env) {
        try {
            if (stream != null) {
                return this.globals.getLuaValue(stream, chunkName, mode, env);
            }
            return LuaValue.getVarargs23(LuaValue.LUA_VALUE5, LuaValue.getLuaString11("not found: " + chunkName));
        } catch (Exception e) {
            return LuaValue.getVarargs23(LuaValue.LUA_VALUE5, LuaValue.getLuaString11(e.getMessage()));
        }
    }

    public void handleC3(String scriptPath) {
        try {
            this.baseLibDebugLoad = new BaseLibDebugLoad(this, scriptPath);
        } catch (Throwable e) {
            WriteHelper.getG("Failed prepare log loads for " + scriptPath, e);
        }
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        Globals globals = env.getThis12();
        this.globals = globals;
        globals.callbackF = this;
        globals.baseLib = this;
        if (globals.flag5) {
            env.handleI2("_G", env);
            env.handleH2("_VERSION", "Lua 5.3 (with Luaj 3.0.1)");
            env.handleI2("assert", new _assert());
            env.handleI2("assert2", new Assert2());
            env.handleI2("collectgarbage", new Collectgarbage());
            env.handleI2("dofile", new Dofile(this));
            env.handleI2("error", new BaseLiberror());
            env.handleI2("getmetatable", new Getmetatable());
            env.handleI2("load", new Load(this));
            env.handleI2("loadfile", new Loadfile(this));
            env.handleI2("pcall", new Pcall(this));
            env.handleI2("print", new Print(this, this));
        }
        env.handleI2("rawequal", new Rawequal());
        env.handleI2("rawget", new Rawget());
        env.handleI2("rawlen", new Rawlen());
        env.handleI2("rawset", new Rawset());
        env.handleI2("select", new Select());
        if (globals.flag5) {
            env.handleI2("setmetatable", new Setmetatable());
        }
        env.handleI2("tonumber", new Tonumber());
        env.handleI2("tostring", new Tostring());
        env.handleI2("type", new Type());
        if (globals.flag5) {
            env.handleI2("xpcall", new Xpcall(this));
        }
        Next baseLib$next = new Next();
        env.handleI2("next", baseLib$next);
        env.handleI2("pairs", new Pairs(baseLib$next));
        env.handleI2("ipairs", new Ipairs());
        try {
            env.handleI2("import", new BaseLibImport(this));
        } catch (Throwable ignored) {
        }
        return env;
    }

    @Override
    public InputStream getInputStream(String fileName) {
        File file = this.globals.getCharAt2(fileName);
        CallbackE fileOpener = this.globals.callbackE;
        if (fileOpener == null) {
            try {
                return new BaseLibGgNoopInputStream(new FileInputStream(file));
            } catch (IOException unused) {
                return null;
            }
        }
        try {            if (GgNoop.never) {
                        throw new IOException();
                    }

            FileInputStream fileStream = GgNoopHelper.getRethrow(file, fileOpener);
            if (fileStream == null) {
                return null;
            }
            return new BaseLibGgNoopInputStream(fileStream);
        } catch (IOException e) {
            return null;
        }
    }

    static final class _assert extends VarArgFunction {
        _assert() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            if (args.getU() == 0) {
                LuaValue.getLuaValue22(1, "assert", "value expected");
            }
            if (args.isF0(1)) {
                return args;
            }
            if (args.getU() == 1) {
                throw new LuaValueException("assertion failed!");
            }
            throw new LuaValueException(args.getLuaValue37(2));
        }
    }

    static final class Assert2 extends VarArgFunction {
        Assert2() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaValue actual = args.getLuaValue37(1);
            LuaValue expected = args.getLuaValue37(2);
            if (actual.isXmP0(expected)) {
                return args;
            }
            String description;
            if (!actual.getThis4().equals(expected.getThis4())) {
                description = actual + " ~= " + expected;
            } else if (actual.getXmD2().equals(expected.getXmD2())) {
                // Same text and type name: show the Java classes to tell them apart.
                description = actual + " {" + actual.getClass() + "} ~= " + expected + " {" + expected.getClass() + "}";
            } else {
                description = actual + " [" + actual.getXmD2() + "] ~= " + expected + " [" + expected.getXmD2() + "]";
            }
            LuaValue.getLuaValue19(description + ": " + args.getZ3(3, "assertion failed!"));
            return args;
        }
    }

    static final class Collectgarbage extends VarArgFunction {
        Collectgarbage() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            String option = args.getZ3(1, "collect");
            if ("collect".equals(option)) {
                System.gc();
                return LuaValue.LUA_NUMBER;
            }
            if ("count".equals(option)) {
                Runtime runtime = Runtime.getRuntime();
                long usedBytes = runtime.totalMemory() - runtime.freeMemory();
                return LuaValue.getVarargs23(LuaValue.getLuaNumber2(usedBytes / 1024.0d), LuaValue.getLuaLong(usedBytes % 1024));
            }
            if ("step".equals(option)) {
                System.gc();
                return LuaValue.LUA_BOOLEAN;
            }
            LuaValue.getLuaValue22(1, "collectgarbage", "invalid option '" + option + "'");
            return LuaValue.LUA_VALUE5;
        }
    }

    static final class Dofile extends VarArgFunction {
        final BaseLib baseLib2;

        Dofile(BaseLib owner) {
            this.baseLib2 = owner;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaValue fileArg = args.getThis14();
            if (!fileArg.isN1() && !fileArg.isL1()) {
                LuaValue.getLuaValue22(1, "dofile", "string expected, got " + fileArg.getXmD2());
            }
            Varargs loaded = this.baseLib2.getPrintStackTrace(fileArg.getXmB0(), "bt", this.baseLib2.globals);
            return loaded.isQ(1) ? LuaValue.getLuaValue19(loaded.getH0(2)) : loaded.getThis14().invoke();
        }
    }

    static final class BaseLiberror extends TwoArgFunction {
        BaseLiberror() {
        }

        @Override
        public LuaValue call(LuaValue message, LuaValue level) {
            if (message.isL1()) {
                throw new LuaValueException(LuaValue.LUA_VALUE5);
            }
            if (!message.isN1() || level.getXmH1(1) == 0) {
                throw new LuaValueException(message);
            }
            throw new LuaValueException(message.getIndexOf4(), level.getXmH1(1));
        }
    }

    static final class Getmetatable extends LibFunction {
        Getmetatable() {
        }

        @Override
        public LuaValue call() {
            return LuaValue.getLuaValue21(1, "value expected");
        }

        @Override
        public LuaValue call(LuaValue object) {
            LuaValue metatable = object.getLuaValue62();
            return metatable != null ? metatable.getXmV1(LuaValue.LUA_STRING37).getLuaValue28(metatable) : LuaValue.LUA_VALUE5;
        }
    }

    static final class Ipairs extends VarArgFunction {
        Inext baseLibInext = new Inext();

        Ipairs() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            return LuaValue.getVarargs22(this.baseLibInext, args.getLuaTable9(1), LuaValue.LUA_NUMBER);
        }
    }

    static final class Load extends VarArgFunction {
        final BaseLib baseLib3;

        Load(BaseLib owner) {
            this.baseLib3 = owner;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaValue chunk = args.getThis14();
            if (!chunk.isN1() && !chunk.isG1()) {
                LuaValue.getLuaValue22(1, "load", "string or function expected, got " + chunk.getXmD2());
            }
            String chunkName = args.getZ3(2, chunk.isN1() ? chunk.getIndexOf4() : "=(load)");
            String mode = args.getZ3(3, "bt");
            LuaValue env = args.getLuaValue36(4, this.baseLib3.globals);
            LuaString chunkString = chunk.isN1() ? chunk.getThis9() : null;
            InputStream stream = chunkString != null ? chunkString.getInputStream2() : new BaseLibLuaValueInputStream(chunk.getThis11());
            if (this.baseLib3.baseLibDebugLoad != null) {
                stream = this.baseLib3.getWrite(chunkString, null, false, stream);
            }
            return this.baseLib3.getMessage2(stream, chunkName, mode, env);
        }
    }

    static final class Loadfile extends VarArgFunction {
        final BaseLib baseLib4;

        Loadfile(BaseLib owner) {
            this.baseLib4 = owner;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaValue fileArg = args.getThis14();
            if (!fileArg.isN1() && !fileArg.isL1()) {
                LuaValue.getLuaValue22(1, "loadfile", "string expected, got " + fileArg.getXmD2());
            }
            return this.baseLib4.getPrintStackTrace(fileArg.getXmB0(), args.getZ3(2, "bt"), args.getLuaValue36(3, this.baseLib4.globals));
        }
    }

    static final class Pairs extends VarArgFunction {
        final Next baseLib$next2;

        Pairs(Next next) {
            this.baseLib$next2 = next;
        }

        @Override
        public Varargs invoke(Varargs args) {
            return LuaValue.getVarargs22(this.baseLib$next2, args.getLuaTable9(1), LuaValue.LUA_VALUE5);
        }
    }

    static final class Pcall extends VarArgFunction {
        final BaseLib baseLib5;

        Pcall(BaseLib owner) {
            this.baseLib5 = owner;
        }

        @Override
        public Varargs invoke(Varargs args) {
            return LuaClosure.getInvoke(this.baseLib5.globals, this, args.getLuaValue35(1), args.getVarargs29(2));
        }
    }

    static final class Print extends VarArgFunction {
        final BaseLib baseLib22;
        final BaseLib baseLib6;

        Print(BaseLib owner, BaseLib owner2) {
            this.baseLib6 = owner;
            this.baseLib22 = owner2;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaValue tostring = this.baseLib6.globals.getLuaValue29("tostring");
            int count = args.getU();
            for (int index = 1; index <= count; index++) {
                if (index > 1) {
                    this.baseLib6.globals.printStream3.print(" \t");
                }
                LuaValue text = tostring.call(args.getLuaValue37(index));
                if (!text.isN1()) {
                    throw new LuaValueException("'tostring' must return a string to 'print', got " + text.getXmD2());
                }
                this.baseLib6.globals.printStream3.print(text.getThis9().getIndexOf4());
            }
            this.baseLib6.globals.printStream3.println();
            return LuaValue.LUA_VALUE6;
        }
    }

    static final class Rawequal extends LibFunction {
        Rawequal() {
        }

        @Override
        public LuaValue call() {
            return LuaValue.getLuaValue21(1, "value expected");
        }

        @Override
        public LuaValue call(LuaValue left) {
            return LuaValue.getLuaValue21(2, "value expected");
        }

        @Override
        public LuaValue call(LuaValue left, LuaValue right) {
            return LuaValue.getLuaBoolean(left.isXmT1(right));
        }
    }

    static final class Rawget extends TableLibFunction {
        Rawget() {
        }

        @Override
        public LuaValue call(LuaValue table) {
            return LuaValue.getLuaValue21(2, "value expected");
        }

        @Override
        public LuaValue call(LuaValue table, LuaValue key) {
            return table.getXmH0().getXmV1(key);
        }
    }

    static final class Rawlen extends LibFunction {
        Rawlen() {
        }

        @Override
        public LuaValue call(LuaValue object) {
            return LuaValue.getLuaLong(object.getIntValue26());
        }
    }

    static final class Rawset extends TableLibFunction {
        Rawset() {
        }

        @Override
        public LuaValue call(LuaValue table) {
            return LuaValue.getLuaValue21(2, "value expected");
        }

        @Override
        public LuaValue call(LuaValue table, LuaValue key) {
            return LuaValue.getLuaValue21(3, "value expected");
        }

        @Override
        public LuaValue call(LuaValue table, LuaValue key, LuaValue value) {
            LuaTable checkedTable = table.getXmH0();
            if (!key.isNaN()) {
                LuaValue.getLuaValue21(2, "table index is nil");
            }
            checkedTable.handleXmD2(key, value);
            return checkedTable;
        }
    }

    static final class Select extends VarArgFunction {
        Select() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            int count = args.getU() - 1;
            if (args.getThis14().equals(LuaValue.getLuaString11("#"))) {
                return LuaValue.getLuaLong(count);
            }
            int index = args.getD(1);
            if (index == 0 || index < (-count)) {
                LuaValue.getLuaValue21(1, "index out of range");
            }
            return args.getVarargs29(index < 0 ? count + index + 2 : index + 1);
        }
    }

    static final class Setmetatable extends TableLibFunction {
        Setmetatable() {
        }

        @Override
        public LuaValue call(LuaValue table) {
            return LuaValue.getLuaValue21(2, "nil or table expected");
        }

        @Override
        public LuaValue call(LuaValue table, LuaValue metatable) {
            LuaValue oldMetatable = table.getXmH0().getLuaValue62();
            if (oldMetatable != null && !oldMetatable.getXmV1(LuaValue.LUA_STRING37).isL1()) {
                LuaValue.getLuaValue19("cannot change a protected metatable");
            }
            return table.getXmK2(metatable.isL1() ? null : metatable.getXmH0());
        }
    }

    static final class Tonumber extends LibFunction {
        Tonumber() {
        }

        @Override
        public LuaValue call(LuaValue value) {
            return value.getThis3();
        }

        @Override
        public LuaValue call(LuaValue value, LuaValue base) {
            if (base.isL1()) {
                return value.getThis3();
            }
            int radix = base.getXmA0();
            if (radix < 2 || radix > 36) {
                LuaValue.getLuaValue21(2, "base out of range");
            }
            return value.getThis6().getLuaValue16(radix);
        }
    }

    static final class Tostring extends LibFunction {
        Tostring() {
        }

        @Override
        public LuaValue call(LuaValue value) {
            return BaseLib.getCall2(value);
        }
    }

    static final class Type extends LibFunction {
        Type() {
        }

        @Override
        public LuaValue call(LuaValue value) {
            return LuaValue.getLuaString11(value.getXmD2());
        }
    }

    static final class Xpcall extends VarArgFunction {
        final BaseLib baseLib7;

        Xpcall(BaseLib owner) {
            this.baseLib7 = owner;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaThread thread = this.baseLib7.globals.luaThread2;
            LuaValue previousHandler = thread.luaValue15;
            thread.luaValue15 = args.getLuaValue35(2);
            try {
                Varargs result = LuaClosure.getInvoke(this.baseLib7.globals, this, args.getLuaValue35(1), args.getVarargs29(3));
                thread.luaValue15 = previousHandler;
                return result;
            } catch (Throwable e) {
                thread.luaValue15 = previousHandler;
                throw e;
            }
        }
    }

    static final class Inext extends VarArgFunction {
        Inext() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            return args.getLuaTable9(1).getXmP3(args.getLuaValue37(2));
        }
    }

    static final class Next extends VarArgFunction {
        Next() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            return args.getLuaTable9(1).getXmV3(args.getLuaValue37(2));
        }
    }

}

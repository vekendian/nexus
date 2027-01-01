package org.vekendian.nexus.lua.lib;

import org.vekendian.nexus.lua.Globals;
import org.vekendian.nexus.lua.LuaBoolean;
import org.vekendian.nexus.lua.LuaClosure;
import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaNil;
import org.vekendian.nexus.lua.LuaNumber;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaThread;
import org.vekendian.nexus.lua.LuaThreadLuaValueTask;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.LuaValueException2;
import org.vekendian.nexus.lua.LuaValueHelper3;
import org.vekendian.nexus.lua.SubstringHelper;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.runtime.UpvalueDescriptor;



public class DebugLib extends TwoArgFunction {
    public static boolean flag6;
    public static boolean flag7;
    private static final LuaString UNKNOWN_NAME;
    private static final LuaString CALL_EVENT;
    private static final LuaString TAIL_CALL_EVENT;
    private static final LuaString LINE_EVENT;
    private static final LuaString COUNT_EVENT;
    private static final LuaString RETURN_EVENT;
    static final LuaString LUA_STRING7;
    static final LuaString LUA_STRING8;
    static final LuaString LUA_STRING9;
    static final LuaString LUA_STRING10;
    static final LuaString LUA_STRING11;
    static final LuaString LUA_STRING12;
    static final LuaString LUA_STRING13;
    static final LuaString LUA_STRING14;
    static final LuaString LUA_STRING15;
    static final LuaString LUA_STRING16;
    static final LuaString LUA_STRING17;
    static final LuaString LUA_STRING18;
    static final LuaString LUA_STRING19;
    static final LuaString LUA_STRING20;
    static final LuaString LUA_STRING21;
    static final LuaString LUA_STRING22;
    Globals globals4;

    static {
        try {
            flag6 = System.getProperty("CALLS") != null;
        } catch (Exception ignored) {
        }
        try {
            flag7 = System.getProperty("TRACE") != null;
        } catch (Exception ignored) {
        }
        UNKNOWN_NAME = LuaValue.getLuaString11("?");
        CALL_EVENT = LuaValue.getLuaString11("call");
        TAIL_CALL_EVENT = LuaValue.getLuaString11("tail call");
        LINE_EVENT = LuaValue.getLuaString11("line");
        COUNT_EVENT = LuaValue.getLuaString11("count");
        RETURN_EVENT = LuaValue.getLuaString11("return");
        LUA_STRING7 = LuaValue.getLuaString11("func");
        LUA_STRING8 = LuaValue.getLuaString11("istailcall");
        LUA_STRING9 = LuaValue.getLuaString11("isvararg");
        LUA_STRING10 = LuaValue.getLuaString11("nups");
        LUA_STRING11 = LuaValue.getLuaString11("nparams");
        LUA_STRING12 = LuaValue.getLuaString11("name");
        LUA_STRING13 = LuaValue.getLuaString11("namewhat");
        LUA_STRING14 = LuaValue.getLuaString11("what");
        LUA_STRING15 = LuaValue.getLuaString11("source");
        LUA_STRING16 = LuaValue.getLuaString11("short_src");
        LUA_STRING17 = LuaValue.getLuaString11("linedefined");
        LUA_STRING18 = LuaValue.getLuaString11("lastlinedefined");
        LUA_STRING19 = LuaValue.getLuaString11("currentline");
        LUA_STRING20 = LuaValue.getLuaString11("activelines");
        LUA_STRING21 = LuaValue.getLuaString11("(*temporary)");
        LUA_STRING22 = LuaValue.getLuaString11("(*vararg)");
    }

    private static LuaString syntheticUpvalueName(UpvalueDescriptor upvalueDesc, int upvalueIndex) {
        StringBuilder builder = new StringBuilder();
        builder.append("(.upval ");
        if (upvalueDesc != null) {
            builder.append(upvalueDesc.flag ? 'v' : 'u');
            builder.append((int) upvalueDesc.shortValue);
        } else {
            builder.append("???");
        }
        builder.append(" \"(*no name)\"; u");
        builder.append(upvalueIndex);
        builder.append(')');
        return LuaString.getBytes(builder.toString());
    }

    /** Returns the pc of the last instruction before {@code lastPc} that sets {@code register}, or -1. */
    static int getLuaStringHelper2(LuaStringHelper4 prototype, int lastPc, int register) {
        int setterPc = -1;
        int pc = 0;
        while (pc < lastPc) {
            int instruction = prototype.intArray[pc];
            int opcode = SubstringHelper.getI(instruction);
            if (opcode < 47) {
                int a = SubstringHelper.getC(instruction);
                if (opcode == 4) {
                    int b = SubstringHelper.getE(instruction);
                    if (a <= register && register <= a + b) {
                        setterPc = pc;
                    }
                } else if (opcode == 23) {
                    int sbx = SubstringHelper.getH(instruction);
                    int jumpTarget = pc + 1 + sbx;
                    if (pc < jumpTarget && jumpTarget <= lastPc) {
                        pc += sbx;
                    }
                } else if (opcode != 27) {
                    if (opcode != 34) {
                        if (opcode != 36) {
                            if (opcode == 29 || opcode == 30) {
                                if (register >= a) {
                                    setterPc = pc;
                                }
                            } else if (SubstringHelper.isQ(opcode) && register == a) {
                                setterPc = pc;
                            }
                        } else if (((instruction >> 14) & 511) == 0) {
                            pc++;
                        }
                    } else if (register >= a + 2) {
                        setterPc = pc;
                    }
                } else if (register == a) {
                    setterPc = pc;
                }
            }
            pc++;
        }
        return setterPc;
    }

    static LuaString getLuaString2(LuaClosure closure, int upvalueIndex) {
        LuaValueHelper3[] upvalues = closure.luaValueHelper3Array;
        if (upvalues == null || upvalueIndex <= 0 || upvalueIndex > upvalues.length) {
            return null;
        }
        UpvalueDescriptor[] upvalueDescs = closure.hVar3.luaStringHelper2Array;
        if (upvalueDescs == null || upvalueIndex > upvalueDescs.length) {
            return syntheticUpvalueName(null, upvalueIndex);
        }
        UpvalueDescriptor upvalueDesc = upvalueDescs[upvalueIndex - 1];
        LuaString name = upvalueDesc.luaString2;
        return name == null ? syntheticUpvalueName(upvalueDesc, upvalueIndex) : name;
    }

    static Helper getDebugLibHelper(DebugLibLuaValue frame) {
        LuaString event;
        if (!frame.luaClosure2.isF1()) {
            return new Helper(frame.luaClosure2.getClass2(), "Java");
        }
        LuaStringHelper4 prototype = frame.luaClosure2.getThis10().hVar3;
        int pc = frame.intValue;
        int[] code = prototype.intArray;
        if (pc >= code.length) {
            return null;
        }
        int instruction = code[pc];
        switch (SubstringHelper.getI(instruction)) {
            case 6:
            case 7:
            case 12:
                event = LuaValue.LUA_STRING33;
                break;
            case 8:
            case 10:
                event = LuaValue.LUA_STRING34;
                break;
            case 9:
            case 11:
            case 20:
            case 23:
            case 27:
            case 28:
            case 31:
            case 32:
            case 33:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            default:
                return null;
            case 13:
                event = LuaValue.LUA_STRING38;
                break;
            case 14:
                event = LuaValue.LUA_STRING39;
                break;
            case 15:
                event = LuaValue.LUA_STRING41;
                break;
            case 16:
                event = LuaValue.LUA_STRING40;
                break;
            case 17:
                event = LuaValue.LUA_STRING43;
                break;
            case 18:
                event = LuaValue.LUA_STRING42;
                break;
            case 19:
                event = LuaValue.LUA_STRING44;
                break;
            case 21:
                event = LuaValue.LUA_STRING45;
                break;
            case 22:
                event = LuaValue.LUA_STRING50;
                break;
            case 24:
                event = LuaValue.LUA_STRING46;
                break;
            case 25:
                event = LuaValue.LUA_STRING47;
                break;
            case 26:
                event = LuaValue.LUA_STRING48;
                break;
            case 29:
            case 30:
                return getDebugLibHelper2(prototype, pc, SubstringHelper.getC(instruction));
            case 34:
                return new Helper("for iterator", "for iterator");
            case 40:
                event = LuaValue.LUA_STRING51;
                break;
            case 41:
                event = LuaValue.LUA_STRING52;
                break;
            case 42:
                event = LuaValue.LUA_STRING53;
                break;
            case 43:
                event = LuaValue.LUA_STRING54;
                break;
            case 44:
                event = LuaValue.LUA_STRING55;
                break;
            case 45:
                event = LuaValue.LUA_STRING56;
                break;
            case 46:
                event = LuaValue.LUA_STRING57;
                break;
        }
        return new Helper(event.getIndexOf4(), "metamethod");
    }

    public static String getF3(int pc, int register, LuaStringHelper4 prototype) {
        Helper nameWhat = getDebugLibHelper2(prototype, pc, register);
        if (nameWhat == null) {
            return null;
        }
        return nameWhat.toString();
    }

    static Helper getDebugLibHelper2(LuaStringHelper4 prototype, int lastPc, int register) {
        LuaString tableName;
        LuaString localName = prototype.getLuaString(register + 1, lastPc);
        if (localName != null) {
            return new Helper(localName.getIndexOf4(), "local");
        }
        int setterPc = getLuaStringHelper2(prototype, lastPc, register);
        if (setterPc != -1) {
            int instruction = prototype.intArray[setterPc];
            int opcode = SubstringHelper.getI(instruction);
            if (opcode == 0) {
                int a = SubstringHelper.getC(instruction);
                int b = SubstringHelper.getE(instruction);
                if (b < a) {
                    return getDebugLibHelper2(prototype, setterPc, b);
                }
            } else if (opcode == 1 || opcode == 2) {
                int constantIndex = SubstringHelper.getI(instruction) == 1 ? SubstringHelper.getF(instruction) : SubstringHelper.getD(prototype.intArray[setterPc + 1]);
                if (prototype.luaValueArray[constantIndex].isN1()) {
                    return new Helper(prototype.luaValueArray[constantIndex].getThis9().getIndexOf4(), "constant");
                }
            } else {
                if (opcode == 5) {
                    int upvalueIndex = SubstringHelper.getE(instruction);
                    UpvalueDescriptor[] upvalueDescs = prototype.luaStringHelper2Array;
                    LuaString upvalueName = upvalueIndex < upvalueDescs.length ? upvalueDescs[upvalueIndex].luaString2 : UNKNOWN_NAME;
                    if (upvalueName == null) {
                        return null;
                    }
                    return new Helper(upvalueName.getIndexOf4(), "upvalue");
                }
                if (opcode == 6 || opcode == 7) {
                    int keyRk = SubstringHelper.getG(instruction);
                    int tableIndex = SubstringHelper.getE(instruction);
                    if (SubstringHelper.getI(instruction) == 7) {
                        tableName = prototype.getLuaString(tableIndex + 1, setterPc);
                    } else {
                        UpvalueDescriptor[] upvalueDescs2 = prototype.luaStringHelper2Array;
                        tableName = tableIndex < upvalueDescs2.length ? upvalueDescs2[tableIndex].luaString2 : UNKNOWN_NAME;
                    }
                    return new Helper(getH3(prototype, setterPc, keyRk), (tableName == null || !tableName.isXmP0(LuaValue.LUA_STRING32)) ? "field" : "global");
                }
                if (opcode == 12) {
                    return new Helper(getH3(prototype, setterPc, SubstringHelper.getG(instruction)), "method");
                }
            }
        }
        return null;
    }

    static String getH3(LuaStringHelper4 prototype, int pc, int rk) {
        if (SubstringHelper.isK(rk)) {
            LuaValue constant = prototype.luaValueArray[SubstringHelper.getJ(rk)];
            return constant.isN1() ? constant.getIndexOf4() : "?";
        }
        Helper nameWhat = getDebugLibHelper2(prototype, pc, rk);
        return (nameWhat == null || !"constant".equals(nameWhat.text2)) ? "?" : nameWhat.text;
    }

    void handleCall(LuaThreadLuaValueTask threadState, LuaValue event, LuaValue line) {
        LuaFunction hook = threadState.luaFunction2;
        if (threadState.intValue2 != 0 || hook == null) {
            return;
        }
        threadState.intValue2 = 1;
        try {
            try {
                // Java hooks do not push a call frame by themselves, so do it here.
                boolean isJavaHook = !hook.isF1();
                if (isJavaHook) {
                    handleLuaFunction(hook, false);
                }
                try {
                    hook.call(event, line);
                    if (isJavaHook) {
                        runL32();
                    }
                    threadState.intValue2 = 0;
                } catch (Throwable e) {
                    if (isJavaHook) {
                        runL32();
                    }
                    throw e;
                }
            } catch (Throwable e) {
                threadState.intValue2 = 0;
                throw e;
            }
        } catch (LuaValueException e) {
            throw e;
        } catch (RuntimeException e) {
            throw new LuaValueException2(e);
        }
    }

    LuaValue2 getDebugLibLua() {
        return getDebugLibLua2(this.globals4.luaThread2);
    }

    LuaValue2 getDebugLibLua2(LuaThread thread) {
        if (thread.object2 == null) {
            thread.object2 = new LuaValue2();
        }
        return (LuaValue2) thread.object2;
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        Globals globals = env.getThis12();
        this.globals4 = globals;
        globals.debugLib5 = this;
        LuaTable debugTable = new LuaTable();
        debugTable.handleI2("debug", new Debug());
        debugTable.handleI2("gethook", new Gethook(this));
        debugTable.handleI2("getinfo", new Getinfo(this));
        debugTable.handleI2("getlocal", new Getlocal(this));
        debugTable.handleI2("getmetatable", new Getmetatable());
        debugTable.handleI2("getregistry", new Getregistry(this));
        debugTable.handleI2("getupvalue", new Getupvalue());
        debugTable.handleI2("sethook", new Sethook(this));
        debugTable.handleI2("setlocal", new Setlocal(this));
        debugTable.handleI2("setmetatable", new Setmetatable());
        debugTable.handleI2("setupvalue", new Setupvalue());
        debugTable.handleI2("traceback", new Traceback(this));
        debugTable.handleI2("upvalueid", new Upvalueid());
        debugTable.handleI2("upvaluejoin", new Upvaluejoin());
        env.handleI2("debug", debugTable);
        if (!env.getLuaValue29("package").isL1()) {
            env.getLuaValue29("package").getLuaValue29("loaded").handleI2("debug", debugTable);
        }
        return debugTable;
    }

    public DebugLibLuaValue getDebugLibLua3(int level) {
        return getDebugLibLua().getDebugLibLua2(level);
    }

    public void handleLuaClosure(LuaClosure closure, Varargs args, LuaValue[] stack, boolean isTailCall) {
        LuaThreadLuaValueTask threadState = this.globals4.luaThread2.luaThreadLuaValueTask;
        boolean inHook = threadState.intValue2 == 1;
        if (inHook) {
            threadState.intValue2 = 2;
        }
        getDebugLibLua().handleLuaClosure(closure, args, stack, inHook, isTailCall);
        if (threadState.intValue2 != 0) {
            return;
        }
        if (threadState.flag) {
            threadState.intValue3 = 0;
            threadState.intValue4 = 0;
        }
        if (threadState.flag2) {
            handleCall(threadState, isTailCall ? TAIL_CALL_EVENT : CALL_EVENT, LuaValue.LUA_VALUE5);
        }
    }

    public void handleLuaFunction(LuaFunction function, boolean isTailCall) {
        LuaThreadLuaValueTask threadState = this.globals4.luaThread2.luaThreadLuaValueTask;
        boolean inHook = threadState.intValue2 == 1;
        if (inHook) {
            threadState.intValue2 = 2;
        }
        getDebugLibLua().handleLuaFunction(function, inHook, isTailCall);
        if (threadState.intValue2 != 0) {
            return;
        }
        if (threadState.flag) {
            threadState.intValue3 = 0;
            threadState.intValue4 = 0;
        }
        if (threadState.flag2) {
            handleCall(threadState, isTailCall ? TAIL_CALL_EVENT : CALL_EVENT, LuaValue.LUA_VALUE5);
        }
    }

    public void handleK3(int pc, Varargs args, int top) {
        LuaThread thread = this.globals4.luaThread2;
        LuaThreadLuaValueTask threadState = thread.luaThreadLuaValueTask;
        getDebugLibLua2(thread).handleH(pc, args, top);
        if (threadState.intValue2 == 0 && threadState.luaFunction2 != null) {
            int hookCount = threadState.intValue;
            if (hookCount > 0) {
                int instructionCount = threadState.intValue5 + 1;
                threadState.intValue5 = instructionCount;
                if (instructionCount % hookCount == 0) {
                    handleCall(threadState, COUNT_EVENT, LuaValue.LUA_VALUE5);
                }
            }
            if (threadState.flag) {
                int line = getDebugLibLua().getB();
                if (line != threadState.intValue3 || pc <= threadState.intValue4) {
                    threadState.intValue3 = line;
                    handleCall(threadState, LINE_EVENT, LuaValue.getLuaLong(line));
                }
                threadState.intValue4 = pc;
            }
        }
    }

    public void runL32() {
        LuaThreadLuaValueTask threadState = this.globals4.luaThread2.luaThreadLuaValueTask;
        if (threadState.intValue2 == 0 && threadState.flag3) {
            handleCall(threadState, RETURN_EVENT, LuaValue.LUA_VALUE5);
        }
        getDebugLibLua().handleLuaThreadLua(threadState);
    }

    public String getM3(Globals globals, int level) {
        return getDebugLibLua().getM(globals, level);
    }

    static final class Debug extends ZeroArgFunction {
        Debug() {
        }

        @Override
        public LuaValue call() {
            return LuaValue.LUA_VALUE6;
        }
    }

    static final class Gethook extends VarArgFunction {
        final DebugLib debugLib2;

        Gethook(DebugLib library) {
            this.debugLib2 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaThreadLuaValueTask threadState = (args.getU() > 0 ? args.getLuaThread(1) : this.debugLib2.globals4.luaThread2).luaThreadLuaValueTask;
            LuaValue hook = threadState.luaFunction2;
            if (hook == null) {
                hook = LuaValue.LUA_VALUE5;
            }
            StringBuilder mask = new StringBuilder();
            mask.append(threadState.flag2 ? "c" : "");
            mask.append(threadState.flag3 ? "r" : "");
            mask.append(threadState.flag ? "l" : "");
            return LuaValue.getVarargs22(hook, LuaValue.getLuaString11(mask.toString()), LuaValue.getLuaLong(threadState.intValue));
        }
    }

    static final class Getinfo extends VarArgFunction {
        final DebugLib debugLib3;

        Getinfo(DebugLib library) {
            this.debugLib3 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaThread thread;
            int argIndex;
            DebugLibLuaValue frame;
            if (args.isT(1)) {
                thread = args.getLuaThread(1);
                argIndex = 2;
            } else {
                thread = this.debugLib3.globals4.luaThread2;
                argIndex = 1;
            }
            LuaValue target = args.getLuaValue37(argIndex);
            String what = args.getZ3(argIndex + 1, "flnStu");
            LuaValue2 callStack = this.debugLib3.getDebugLibLua2(thread);
            if (target.isM1()) {
                int level = target.getXmY22();
                if (callStack.getDebugLibLua2(1).luaClosure2 == this) {
                    level++;
                }
                frame = callStack.getDebugLibLua2(level);
                if (frame == null) {
                    return LuaValue.LUA_VALUE6;
                }
                target = frame.luaClosure2;
            } else {
                if (!target.isG1()) {
                    return LuaValue.getLuaValue21(argIndex, "function or level");
                }
                frame = callStack.getDebugLibLua(target);
            }
            DebugLibLuaFunction info = callStack.getCharAt(what, (LuaFunction) target, frame);
            LuaTable result = new LuaTable();
            for (int index = 0; index < what.length(); index++) {
                char option = what.charAt(index);
                switch (option) {
                    case 'S':
                        result.handleXmJ2(DebugLib.LUA_STRING14, LuaValue.getLuaString11(info.text3));
                        result.handleXmJ2(DebugLib.LUA_STRING15, LuaValue.getLuaString11(info.text4));
                        result.handleXmJ2(DebugLib.LUA_STRING16, LuaValue.getLuaString11(info.text5));
                        result.handleXmJ2(DebugLib.LUA_STRING17, LuaValue.getLuaLong(info.intValue2));
                        result.handleXmJ2(DebugLib.LUA_STRING18, LuaValue.getLuaLong(info.intValue3));
                        break;
                    case 'l':
                        result.handleXmJ2(DebugLib.LUA_STRING19, LuaValue.getLuaLong(info.intValue));
                        break;
                    case 'u':
                        result.handleXmJ2(DebugLib.LUA_STRING10, LuaValue.getLuaLong(info.shortValue));
                        result.handleXmJ2(DebugLib.LUA_STRING11, LuaValue.getLuaLong(info.shortValue2));
                        result.handleXmJ2(DebugLib.LUA_STRING9, info.flag ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2);
                        break;
                    case 'n': {
                        String name = info.text;
                        result.handleXmJ2(DebugLib.LUA_STRING12, name != null ? LuaValue.getLuaString11(name) : LuaValue.LUA_VALUE5);
                        result.handleXmJ2(DebugLib.LUA_STRING13, LuaValue.getLuaString11(info.text2));
                        break;
                    }
                    case 't':
                        result.handleXmJ2(DebugLib.LUA_STRING8, LuaValue.getLuaBoolean(info.flag2));
                        break;
                    case 'f':
                        if (target != null) {
                            result.handleXmJ2(DebugLib.LUA_STRING7, target);
                        }
                        break;
                    case 'L':
                        if (target.isF1()) {
                            LuaTable activeLines = new LuaTable();
                            result.handleXmJ2(DebugLib.LUA_STRING20, activeLines);
                            for (int line : target.getThis10().hVar3.intArray2) {
                                activeLines.handleXmD2(LuaValue.getLuaLong(line), LuaValue.LUA_BOOLEAN);
                            }
                        }
                        break;
                    default:
                        LuaValue.getLuaValue22(argIndex + 1, "debug.getinfo", "invalid option: '" + option + "' [0x" + Integer.toHexString(option) + "] at index " + (index + 1) + " in '" + what + "'");
                        break;
                }
            }
            return result;
        }
    }

    static final class Getlocal extends VarArgFunction {
        final DebugLib debugLib4;

        Getlocal(DebugLib library) {
            this.debugLib4 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaThread thread;
            int argIndex;
            if (args.isT(1)) {
                thread = args.getLuaThread(1);
                argIndex = 2;
            } else {
                thread = this.debugLib4.globals4.luaThread2;
                argIndex = 1;
            }
            LuaValue target = args.getLuaValue37(argIndex);
            int localIndex = args.getD(argIndex + 1);
            if (target.isG1()) {
                return !target.isF1() ? LuaValue.LUA_VALUE5 : target.getThis10().hVar3.getLuaString(localIndex, 0);
            }
            int level = args.getD(argIndex);
            LuaValue2 callStack = this.debugLib4.getDebugLibLua2(thread);
            int depth = callStack.intValue;
            if (callStack.getDebugLibLua2(1).luaClosure2 == this) {
                level++;
                depth--;
            }
            DebugLibLuaValue frame = callStack.getDebugLibLua2(level);
            if (frame != null) {
                return frame.getVarargs(localIndex);
            }
            return LuaValue.getLuaValue22(argIndex, "debug.getlocal", "level out of range: " + level + " not between 1 and " + depth);
        }
    }

    static final class Getmetatable extends LibFunction {
        Getmetatable() {
        }

        @Override
        public LuaValue call(LuaValue object) {
            LuaValue metatable = object.getLuaValue62();
            return metatable != null ? metatable : LuaValue.LUA_VALUE5;
        }
    }

    static final class Getregistry extends ZeroArgFunction {
        final DebugLib debugLib6;

        Getregistry(DebugLib library) {
            this.debugLib6 = library;
        }

        @Override
        public LuaValue call() {
            return this.debugLib6.globals4;
        }
    }

    static final class Getupvalue extends VarArgFunction {
        Getupvalue() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaFunction function = args.getLuaFunction2(1);
            int upvalueIndex = args.getD(2);
            if (!(function instanceof LuaClosure)) {
                return LuaValue.LUA_VALUE5;
            }
            LuaClosure closure = (LuaClosure) function;
            LuaString name = DebugLib.getLuaString2(closure, upvalueIndex);
            if (name == null) {
                return LuaValue.LUA_VALUE5;
            }
            return LuaValue.getVarargs23(name, closure.luaValueHelper3Array[upvalueIndex - 1].getLuaValue());
        }
    }

    static final class Sethook extends VarArgFunction {
        final DebugLib debugLib7;

        Sethook(DebugLib library) {
            this.debugLib7 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaThread thread;
            int argIndex;
            if (args.isT(1)) {
                thread = args.getLuaThread(1);
                argIndex = 2;
            } else {
                thread = this.debugLib7.globals4.luaThread2;
                argIndex = 1;
            }
            LuaFunction hook = args.getLuaFunction3(argIndex, null);
            String mask = args.getZ3(argIndex + 1, "");
            int count = args.getY3(argIndex + 2, 0);
            boolean onCall = false;
            boolean onLine = false;
            boolean onReturn = false;
            for (int index = 0; index < mask.length(); index++) {
                char option = mask.charAt(index);
                if (option == 'c') {
                    onCall = true;
                } else if (option == 'l') {
                    onLine = true;
                } else if (option == 'r') {
                    onReturn = true;
                }
            }
            LuaThreadLuaValueTask threadState = thread.luaThreadLuaValueTask;
            threadState.luaFunction2 = hook;
            threadState.flag2 = onCall;
            threadState.flag = onLine;
            threadState.intValue = count;
            threadState.flag3 = onReturn;
            this.debugLib7.getDebugLibLua().handleLuaThreadLua2(threadState);
            return LuaValue.LUA_VALUE6;
        }
    }

    static final class Setlocal extends VarArgFunction {
        final DebugLib debugLib8;

        Setlocal(DebugLib library) {
            this.debugLib8 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaThread thread;
            int argIndex;
            if (args.isT(1)) {
                thread = args.getLuaThread(1);
                argIndex = 2;
            } else {
                thread = this.debugLib8.globals4.luaThread2;
                argIndex = 1;
            }
            int level = args.getD(argIndex);
            int localIndex = args.getD(argIndex + 1);
            LuaValue value = args.getLuaValue37(argIndex + 2);
            LuaValue2 callStack = this.debugLib8.getDebugLibLua2(thread);
            int depth = callStack.intValue;
            if (callStack.getDebugLibLua2(1).luaClosure2 == this) {
                level++;
                depth--;
            }
            DebugLibLuaValue frame = callStack.getDebugLibLua2(level);
            if (frame != null) {
                return frame.getVarargs2(localIndex, value);
            }
            return LuaValue.getLuaValue22(argIndex, "debug.setlocal", "level out of range: " + level + " not between 1 and " + depth);
        }
    }

    static final class Setmetatable extends TwoArgFunction {
        Setmetatable() {
        }

        @Override
        public LuaValue call(LuaValue object, LuaValue metatable) {
            LuaTable metatableTable = metatable.getXmL1(null);
            int typeCode = object.getIntValue13();
            if (typeCode == 0) {
                LuaNil.luaValue8 = metatableTable;
            } else if (typeCode == 1) {
                LuaBoolean.luaValue6 = metatableTable;
            } else if (typeCode == 3) {
                LuaNumber.luaValue9 = metatableTable;
            } else if (typeCode == 4) {
                LuaString.luaValue10 = metatableTable;
            } else if (typeCode == 6) {
                LuaFunction.luaValue7 = metatableTable;
            } else if (typeCode != 8) {
                object.getXmK2(metatableTable);
            } else {
                LuaThread.luaValue14 = metatableTable;
            }
            return object;
        }
    }

    static final class Setupvalue extends VarArgFunction {
        Setupvalue() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaFunction function = args.getLuaFunction2(1);
            int upvalueIndex = args.getD(2);
            LuaValue value = args.getLuaValue37(3);
            if (!(function instanceof LuaClosure)) {
                return LuaValue.LUA_VALUE5;
            }
            LuaClosure closure = (LuaClosure) function;
            LuaString name = DebugLib.getLuaString2(closure, upvalueIndex);
            if (name == null) {
                return LuaValue.LUA_VALUE5;
            }
            closure.luaValueHelper3Array[upvalueIndex - 1].handleLuaValue(value);
            return name;
        }
    }

    static final class Traceback extends VarArgFunction {
        final DebugLib debugLib9;

        Traceback(DebugLib library) {
            this.debugLib9 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaThread thread;
            int argIndex;
            if (args.isT(1)) {
                thread = args.getLuaThread(1);
                argIndex = 2;
            } else {
                thread = this.debugLib9.globals4.luaThread2;
                argIndex = 1;
            }
            int levelArg = argIndex + 1;
            LuaValue message = args.getLuaValue37(argIndex);
            if (!message.isN1() && !message.isL1()) {
                return message;
            }
            int level = args.getY3(levelArg, 1);
            LuaValue2 callStack = this.debugLib9.getDebugLibLua2(thread);
            if (callStack.getDebugLibLua2(1).luaClosure2 == this) {
                level++;
            }
            String traceback = callStack.getM(this.debugLib9.globals4, level);
            if (message.isN1()) {
                traceback = message.getIndexOf4() + '\n' + traceback;
            }
            return LuaValue.getLuaString11(traceback);
        }
    }

    static final class Upvalueid extends VarArgFunction {
        Upvalueid() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaFunction function = args.getLuaFunction2(1);
            int upvalueIndex = args.getD(2);
            if (function instanceof LuaClosure) {
                LuaValueHelper3[] upvalues = ((LuaClosure) function).luaValueHelper3Array;
                if (upvalues != null && upvalueIndex > 0 && upvalueIndex <= upvalues.length) {
                    return LuaValue.getLuaLong(upvalues[upvalueIndex - 1].hashCode());
                }
            }
            return LuaValue.getLuaValue22(2, "debug.upvalueid", "invalid upvalue index " + upvalueIndex);
        }
    }

    static final class Upvaluejoin extends VarArgFunction {
        Upvaluejoin() {
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaClosure closure1 = args.getLuaClosure(1);
            int upvalueIndex1 = args.getD(2);
            LuaClosure closure2 = args.getLuaClosure(3);
            int upvalueIndex2 = args.getD(4);
            if (upvalueIndex1 < 1 || upvalueIndex1 > closure1.luaValueHelper3Array.length) {
                getLuaValue32("index out of range");
            }
            if (upvalueIndex2 < 1 || upvalueIndex2 > closure2.luaValueHelper3Array.length) {
                getLuaValue32("index out of range");
            }
            closure1.luaValueHelper3Array[upvalueIndex1 - 1] = closure2.luaValueHelper3Array[upvalueIndex2 - 1];
            return LuaValue.LUA_VALUE6;
        }
    }

    public static class LuaValue2 {

        static final DebugLibLuaValue[] DEBUG_LIB_LUA_VALUE_ARRAY = new DebugLibLuaValue[0];

        DebugLibLuaValue[] debugLibLuaValueArray = DEBUG_LIB_LUA_VALUE_ARRAY;

        int intValue = 0;

        LuaValue2() {
        }

        /**
         * Looks for the function {@code luaValue} in the table (and, up to the given depth, in its sub tables) and
         * appends "function 'name'" to the buffer. At depth 2 it reports the name, otherwise it returns the key.
         */
        private static LuaValue getLuaValue(StringBuffer out, LuaTable table, LuaValue function, int depth) {
            if (table == null) {
                return null;
            }
            LuaTable2 iterator = table.getXmS3();
            while (iterator.isC()) {
                if (iterator.getA() != 0) {
                    continue;
                }
                LuaValue key = iterator.getLuaValue();
                if (!(key instanceof LuaString)) {
                    continue;
                }
                LuaValue value = iterator.getLuaValue2();
                String name;
                if (value == function) {
                    if (depth != 2) {
                        return key;
                    }
                    out.append("function '");
                    name = key.getIndexOf4();
                } else if (depth > 1 && value.isXmO1()) {
                    LuaValue found = getLuaValue(out, value.getXmH0(), function, depth - 1);
                    if (found == null) {
                        continue;
                    }
                    String prefix = key.getIndexOf4();
                    out.append("function '");
                    if (!prefix.equals("_G")) {
                        out.append(prefix);
                        out.append('.');
                    }
                    name = found.getIndexOf4();
                } else {
                    continue;
                }
                out.append(name);
                out.append('\'');
                return LuaValue.LUA_VALUE5;
            }
            return null;
        }

        private synchronized DebugLibLuaValue getArraycopy(boolean reuseTop) {
            try {
                if (reuseTop) {
                    return this.debugLibLuaValueArray[this.intValue - 1];
                }
                int depth = this.intValue;
                DebugLibLuaValue[] frames = this.debugLibLuaValueArray;
                if (depth >= frames.length) {
                    int newCapacity = Math.max(4, (frames.length * 3) / 2);
                    DebugLibLuaValue[] grown = new DebugLibLuaValue[newCapacity];
                    DebugLibLuaValue[] oldFrames = this.debugLibLuaValueArray;
                    System.arraycopy(oldFrames, 0, grown, 0, oldFrames.length);
                    for (int index = this.debugLibLuaValueArray.length; index < newCapacity; index++) {
                        grown[index] = new DebugLibLuaValue();
                    }
                    this.debugLibLuaValueArray = grown;
                    for (int frameIndex = 1; frameIndex < newCapacity; frameIndex++) {
                        grown[frameIndex].debugLibLuaValue = grown[frameIndex - 1];
                    }
                }
                DebugLibLuaValue[] oldFrames = this.debugLibLuaValueArray;
                int top = this.intValue;
                this.intValue = top + 1;
                return oldFrames[top];
            } catch (Throwable e) {
                throw e;
            }
        }

        private static void handleCharAt(StringBuffer out, Globals globals, DebugLibLuaFunction info) {
            char closing;
            if (getLuaValue(out, globals, info.debugLibLuaValue.luaClosure2, 2) != null) {
                return;
            }
            if (info.text2.length() > 0) {
                out.append(info.text2);
                out.append(" '");
                out.append(info.text);
                closing = '\'';
            } else if (info.text3.charAt(0) == 'm') {
                out.append("main chunk");
                return;
            } else if (info.text3.charAt(0) != 'J') {
                out.append("function <");
                out.append(info.text5);
                out.append(':');
                out.append(info.intValue2);
                closing = '>';
            } else {
                closing = '?';
            }
            out.append(closing);
        }

        synchronized DebugLibLuaFunction getCharAt(String what, LuaFunction function, DebugLibLuaValue frame) {
            DebugLibLuaFunction info;
            Helper nameWhat;
            try {
                info = new DebugLibLuaFunction();
                int whatLength = what.length();
                for (int index = 0; index < whatLength; index++) {
                    char option = what.charAt(index);
                    if (option == 'S') {
                        info.handleLuaFunction(function);
                    } else if (option == 'l') {
                        info.intValue = (frame == null || !frame.luaClosure2.isF1()) ? -1 : frame.getA();
                    } else if (option != 'n') {
                        boolean flagValue = true;
                        if (option == 't') {
                            if (frame == null || !frame.flag2) {
                                flagValue = false;
                            }
                            info.flag2 = flagValue;
                        } else if (option == 'u') {
                            if (function == null || !function.isF1()) {
                                info.shortValue = (short) 0;
                                info.flag = true;
                                info.shortValue2 = (short) 0;
                            } else {
                                LuaStringHelper4 prototype = function.getThis10().hVar3;
                                info.shortValue = (short) prototype.luaStringHelper2Array.length;
                                info.shortValue2 = (short) prototype.intValue12;
                                if (prototype.intValue13 == 0) {
                                    flagValue = false;
                                }
                                info.flag = flagValue;
                            }
                        }
                    } else {
                        if (frame != null && !frame.flag2) {
                            if (frame.flag) {
                                info.text2 = "hook";
                                info.text = "?";
                            } else {
                                DebugLibLuaValue previousFrame = frame.debugLibLuaValue;
                                if (previousFrame != null && previousFrame.luaClosure2.isF1() && (nameWhat = DebugLib.getDebugLibHelper(frame.debugLibLuaValue)) != null) {
                                    info.text = nameWhat.text;
                                    info.text2 = nameWhat.text2;
                                }
                            }
                        }
                        if (info.text2 == null) {
                            info.text2 = "";
                            info.text = null;
                        }
                    }
                }
            } catch (Throwable e) {
                throw e;
            }
            return info;
        }

        synchronized int getB() {
            int depth;
            try {
                depth = this.intValue;
            } catch (Throwable e) {
                throw e;
            }
            return depth > 0 ? this.debugLibLuaValueArray[depth - 1].getA() : -1;
        }

        synchronized DebugLibLuaValue getDebugLibLua(LuaValue function) {
            int level = 1;
            while (true) {
                try {
                    int depth = this.intValue;
                    if (level > depth) {
                        return null;
                    }
                    DebugLibLuaValue[] frames = this.debugLibLuaValueArray;
                    if (frames[depth - level].luaClosure2 == function) {
                        return frames[level];
                    }
                    level++;
                } catch (Throwable e) {
                    throw e;
                }
            }
        }

        synchronized DebugLibLuaValue getDebugLibLua2(int level) {
            if (level >= 1) {
                try {
                    int depth = this.intValue;
                    if (level <= depth) {
                        return this.debugLibLuaValueArray[depth - level];
                    }
                } catch (Throwable e) {
                    throw e;
                }
            }
            return null;
        }

        final synchronized void handleLuaClosure(LuaClosure closure, Varargs args, LuaValue[] stack, boolean inHook, boolean isTailCall) {
            try {
                getArraycopy(isTailCall).handleLuaClosure(closure, args, stack, inHook, isTailCall);
            } catch (Throwable e) {
                throw e;
            }
        }

        final synchronized void handleLuaFunction(LuaFunction function, boolean inHook, boolean isTailCall) {
            try {
                getArraycopy(isTailCall).handleLuaFunction(function, inHook, isTailCall);
            } catch (Throwable e) {
                throw e;
            }
        }

        final synchronized void handleH(int pc, Varargs args, int top) {
            try {
                int depth = this.intValue;
                if (depth > 0) {
                    this.debugLibLuaValueArray[depth - 1].handleD(pc, args, top);
                }
            } catch (Throwable e) {
                throw e;
            }
        }

        final synchronized void handleLuaThreadLua(LuaThreadLuaValueTask threadState) {
            try {
                int depth = this.intValue;
                if (depth > 0) {
                    DebugLibLuaValue[] frames = this.debugLibLuaValueArray;
                    int newDepth = depth - 1;
                    this.intValue = newDepth;
                    frames[newDepth].runE();
                }
                handleLuaThreadLua2(threadState);
            } catch (Throwable e) {
                throw e;
            }
        }

        synchronized void handleLuaThreadLua2(LuaThreadLuaValueTask threadState) {
            int depth;
            try {
                if (threadState.flag && (depth = this.intValue) > 0) {
                    DebugLibLuaValue frame = this.debugLibLuaValueArray[depth - 1];
                    threadState.intValue3 = frame.getA();
                    threadState.intValue4 = frame.intValue;
                }
            } catch (Throwable e) {
                throw e;
            }
        }

        synchronized String getM(Globals globals, int level) {
            StringBuffer out;
            try {
                out = new StringBuffer();
                out.append("stack traceback:");
                while (true) {
                    int nextLevel = level + 1;
                    DebugLibLuaValue frame = getDebugLibLua2(level);
                    if (frame != null) {
                        DebugLibLuaFunction info = getCharAt("Slnt", frame.luaClosure2, frame);
                        info.debugLibLuaValue = frame;
                        out.append("\n\t");
                        out.append(info.text5);
                        out.append(':');
                        int line = info.intValue;
                        if (line > 0) {
                            out.append(line);
                        }
                        out.append(" in ");
                        handleCharAt(out, globals, info);
                        if (info.flag2) {
                            out.append("\n\t(...tail calls...)");
                        }
                        level = nextLevel;
                    } else {
                        out.append("\n\t[Java]: in ?");
                        return out.toString();
                    }
                }
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    static class Helper {

        final String text;

        final String text2;

        Helper(String name, String nameWhat) {
            this.text = name;
            this.text2 = nameWhat;
        }

        public String toString() {
            return this.text2 + " '" + this.text + "'";
        }
    }

}

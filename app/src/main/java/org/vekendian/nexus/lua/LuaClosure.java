package org.vekendian.nexus.lua;


import java.lang.reflect.Array;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.lib.DebugLib;
import org.vekendian.nexus.lua.lib.DebugLibLuaValue;
import org.vekendian.nexus.lua.runtime.LuaBuffer;
import org.vekendian.nexus.lua.runtime.UpvalueDescriptor;
import org.vekendian.nexus.script.Script$DebugFunction;


public class LuaClosure extends LuaFunction {
    private static final LuaValueHelper3[] LUA_VALUE_HELPER3_ARRAY = new LuaValueHelper3[0];
    private static int intValue23;
    public final LuaStringHelper4 hVar3;
    public LuaValueHelper3[] luaValueHelper3Array;
    final Globals globals9;
    public String text12 = null;
    private Varargs varargs6 = LuaValue.LUA_VALUE6;
    public volatile int intValue24;

    public LuaClosure(LuaStringHelper4 prototype, LuaValue env, boolean initEnv) {
        this.hVar3 = prototype;
        UpvalueDescriptor[] upvalueDescs = prototype.luaStringHelper2Array;
        if (upvalueDescs == null || upvalueDescs.length == 0) {
            this.luaValueHelper3Array = LUA_VALUE_HELPER3_ARRAY;
        } else {
            int upvalueCount = upvalueDescs.length;
            LuaValueHelper3[] upvalues = new LuaValueHelper3[upvalueCount];
            if (initEnv) {
                LuaValue[] upvalueStack = new LuaValue[upvalueCount];
                upvalueStack[0] = env;
                upvalues[0] = new LuaValueHelper3(upvalueStack, 0);
                for (int i = 1; i < upvalueCount; i++) {
                    upvalueStack[i] = LuaValue.LUA_VALUE5;
                    upvalues[i] = new LuaValueHelper3(upvalueStack, i);
                }
            }
            this.luaValueHelper3Array = upvalues;
        }
        this.globals9 = env instanceof Globals ? (Globals) env : null;
    }

    private LuaValue getLuaValue13(LuaValue result) {
        if (result != null) {
            return result;
        }
        throw new NullPointerException("return null as LuaValue");
    }

    private Varargs getVarargs21(Varargs result) {
        if (result != null) {
            return result;
        }
        throw new NullPointerException("return null as Varargs");
    }

    private static void handleCall(Globals globals, LuaValueException error, StringBuilder message) {
        if (globals != null) {
            LuaThread thread = globals.luaThread2;
            if (thread.luaValue15 != null) {
                String messageText = message.toString();
                error.text5 = messageText;
                try {
                    LuaValue errorHandler = thread.luaValue15;
                    LuaValue errorValue = error.luaValue4;
                    if (errorValue == null) {
                        errorValue = LuaValue.getLuaString11(messageText);
                    }
                    error.luaValue4 = errorHandler.call(errorValue);
                    return;
                } catch (Throwable unused) {
                    error.luaValue4 = LuaValue.getLuaString11("error in error handling");
                    return;
                }
            }
            if (globals.debugLib5 != null) {
                message.append('\n');
                message.append(globals.debugLib5.getM3(globals, error.intValue3));
            }
        }
        error.text5 = message.toString();
    }

    private LuaValueHelper3 getLuaValueHelper(LuaValue[] stack, short register, LuaValueHelper3[] openUpvalues) {
        int capacity = openUpvalues.length;
        int freeSlot = -1;
        for (int index = 0; index < capacity; index++) {
            LuaValueHelper3 upvalue = openUpvalues[index];
            if (upvalue != null) {
                if (upvalue.intValue == register) {
                    return upvalue;
                }
            } else if (freeSlot < 0) {
                freeSlot = index;
            }
        }
        if (freeSlot >= 0) {
            LuaValueHelper3 created = new LuaValueHelper3(stack, register);
            openUpvalues[freeSlot] = created;
            return created;
        }
        LuaValue.getLuaValue19("No space for upvalue " + capacity);
        return null;
    }

    private LuaValue[] getArraycopy() {
        int maxStackSize = this.hVar3.intValue14;
        LuaValue[] stack = new LuaValue[maxStackSize];
        System.arraycopy(LuaValue.LUA_VALUE_ARRAY2, 0, stack, 0, maxStackSize);
        return stack;
    }

    private static void handleMessage(Globals globals, LuaValueException error, LuaStringHelper4 prototype, int pc, String detail) {
        DebugLibLuaValue callFrame;
        DebugLib debugLib;
        if (error.text5 != null) {
            return;
        }
        if (prototype != null) {
            if (globals == null || (debugLib = globals.debugLib5) == null) {
                callFrame = null;
            } else {
                callFrame = debugLib.getDebugLibLua3(error.intValue3);
                if (callFrame != null) {
                    String sourceName = callFrame.getI();
                    if (sourceName == null) {
                        sourceName = "?";
                    }
                    error.text4 = sourceName;
                    error.intValue4 = callFrame.getA();
                }
            }
            if (callFrame == null) {
                LuaString source = prototype.luaString2;
                error.text4 = source != null ? source.getIndexOf4() : "?";
                int[] lineInfo = prototype.intArray2;
                error.intValue4 = (lineInfo == null || pc < 0 || pc >= lineInfo.length) ? -1 : lineInfo[pc];
            }
            error.runD();
        }
        StringBuilder message = new StringBuilder();
        message.append(error.getMessage());
        if (detail != null) {
            message.append(" (");
            message.append(detail);
            message.append(")");
        }
        message.append("\nlevel = ");
        message.append(error.intValue3);
        if (prototype != null) {
            message.append(", const = ");
            message.append(prototype.luaValueArray.length);
            message.append(", proto = ");
            message.append(prototype.luaStringHelper4Array.length);
            message.append(", upval = ");
            message.append(prototype.luaStringHelper2Array.length);
            message.append(", vars = ");
            message.append(prototype.intValue14);
            message.append(", code = ");
            message.append(prototype.intArray.length);
            message.append('\n');
            if (pc < 0 || pc >= prototype.intArray.length) {
                message.append("PC ");
                message.append(pc);
            } else {
                LuaStringHelper2.getXmFRun(message, prototype, pc, null);
                message.append('\n');
                LuaStringHelper2.handleXmVRun(message, pc, prototype.intArray[pc]);
            }
        }
        handleCall(globals, error, message);
    }

    public static Varargs getInvoke(Globals globals, LuaFunction function, LuaValue callee, Varargs args) {
        DebugLib debugLib;
        DebugLib debugLib2;
        DebugLib debugLib3;
        DebugLib debugLib4;
        if (globals != null && (debugLib4 = globals.debugLib5) != null) {
            debugLib4.handleLuaFunction(function, false);
        }
        int savedCallDepth = intValue23;
        intValue23 = 0;
        try {
            Varargs success = LuaValue.getVarargs23(LuaValue.LUA_BOOLEAN, callee.invoke(args));
            intValue23 = savedCallDepth;
            if (globals != null && (debugLib3 = globals.debugLib5) != null) {
                debugLib3.runL32();
            }
            return success;
        } catch (Throwable e) {
            try {
                LuaValueException error = e instanceof LuaValueException ? (LuaValueException) e : new LuaValueException2(e);
                if (error.text5 == null) {
                    handleMessage(globals, error, null, 0, null);
                }
                LuaValue errorValue = error.getMessage2();
                LuaBoolean falseValue = LuaValue.LUA_BOOLEAN2;
                if (errorValue == null) {
                    errorValue = LuaValue.LUA_VALUE5;
                }
                Varargs failure = LuaValue.getVarargs23(falseValue, errorValue);
                intValue23 = savedCallDepth;
                if (globals != null && (debugLib2 = globals.debugLib5) != null) {
                    debugLib2.runL32();
                }
                return failure;
            } catch (Throwable e2) {
                intValue23 = savedCallDepth;
                if (globals != null && (debugLib = globals.debugLib5) != null) {
                    debugLib.runL32();
                }
                throw e2;
            }
        }
    }

    private void handleLuaValue3(LuaValue function) {
        if (function instanceof Script$DebugFunction) {
            ((Script$DebugFunction) function).setLuaClosure3(this);
        }
    }

    private static LuaValueException getLuaValueException2(int damageCode, int upvalueIndex, int upvalueCount) {
        return new LuaValueException("Damaged script " + damageCode + ": an attempt to get an upvalue with index " + upvalueIndex + " when there are " + upvalueCount + " in total.");
    }

    @Override
    public final Varargs getInvoke2(Varargs args, boolean z) {
        LuaStringHelper4 proto;
        int numParams;
        LuaValue[] stack = getArraycopy();
        LuaStringHelper4 prototype = this.hVar3;
        if (prototype.intValue14 < prototype.intValue12) {
            throw new LuaValueException("Damaged script: .maxstacksize (" + this.hVar3.intValue14 + ") < .numparams (" + this.hVar3.intValue12 + ")");
        }
        int paramIndex = 0;
        while (true) {
            proto = this.hVar3;
            numParams = proto.intValue12;
            if (paramIndex >= numParams) {
                break;
            }
            int argIndex = paramIndex + 1;
            stack[paramIndex] = args.getLuaValue37(argIndex);
            paramIndex = argIndex;
        }
        return getLcY2(stack, proto.intValue13 == 0 ? LuaValue.LUA_VALUE6 : args.getVarargs29(numParams + 1), z);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 48941. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* ------------------------------------------------------------- *
     *  .method protected Y2([Lluaj/LuaValue;Lluaj/Varargs;Z)Lluaj/Varargs;
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    protected Varargs getLcY2(LuaValue[] v40o, Varargs v41o, boolean r42) {
        lcY2State st = new lcY2State();
        st.v39o = this;
        st.v40o = v40o;
        st.v41o = v41o;
        st.v42i = (r42 ? 1 : 0);
        return lcY2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void lcY2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class lcY2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
        int v10i;
        long v10j;
        Object v10o;
        double v10d;
        int v11i;
        long v11j;
        Object v11o;
        double v11d;
        int v12i;
        long v12j;
        Object v12o;
        double v12d;
        int v13i;
        long v13j;
        Object v13o;
        double v13d;
        int v14i;
        long v14j;
        Object v14o;
        double v14d;
        int v15i;
        long v15j;
        Object v15o;
        double v15d;
        int v16i;
        long v16j;
        Object v16o;
        double v16d;
        int v17i;
        long v17j;
        Object v17o;
        double v17d;
        int v18i;
        long v18j;
        Object v18o;
        double v18d;
        int v19i;
        long v19j;
        Object v19o;
        double v19d;
        int v20i;
        long v20j;
        Object v20o;
        double v20d;
        int v21i;
        long v21j;
        Object v21o;
        double v21d;
        int v22i;
        long v22j;
        Object v22o;
        double v22d;
        int v23i;
        long v23j;
        Object v23o;
        double v23d;
        int v24i;
        long v24j;
        Object v24o;
        double v24d;
        int v25i;
        long v25j;
        Object v25o;
        double v25d;
        int v26i;
        long v26j;
        Object v26o;
        double v26d;
        int v27i;
        long v27j;
        Object v27o;
        double v27d;
        int v28i;
        long v28j;
        Object v28o;
        double v28d;
        int v29i;
        long v29j;
        Object v29o;
        double v29d;
        int v30i;
        long v30j;
        Object v30o;
        double v30d;
        int v31i;
        long v31j;
        Object v31o;
        double v31d;
        int v32i;
        long v32j;
        Object v32o;
        double v32d;
        int v33i;
        long v33j;
        Object v33o;
        double v33d;
        int v34i;
        long v34j;
        Object v34o;
        double v34d;
        int v35i;
        long v35j;
        Object v35o;
        double v35d;
        int v36i;
        long v36j;
        Object v36o;
        double v36d;
        int v37i;
        long v37j;
        Object v37o;
        double v37d;
        int v38i;
        long v38j;
        Object v38o;
        double v38d;
        Object v39o;
        Object v40o;
        Object v41o;
        int v42i;
    }

    private static Varargs lcY2_run(lcY2State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 78) {
                done = lcY2_c0_0(st);
            }
            else if (pc < 149) {
                done = lcY2_c0_1(st);
            }
            else if (pc < 229) {
                done = lcY2_c0_2(st);
            }
            else if (pc < 309) {
                done = lcY2_c0_3(st);
            }
            else if (pc < 390) {
                done = lcY2_c0_4(st);
            }
            else if (pc < 470) {
                done = lcY2_c0_5(st);
            }
            else if (pc < 552) {
                done = lcY2_c0_6(st);
            }
            else if (pc < 631) {
                done = lcY2_c0_7(st);
            }
            else if (pc < 712) {
                done = lcY2_c0_8(st);
            }
            else if (pc < 790) {
                done = lcY2_c0_9(st);
            }
            else if (pc < 869) {
                done = lcY2_c0_10(st);
            }
            else if (pc < 949) {
                done = lcY2_c0_11(st);
            }
            else if (pc < 1028) {
                done = lcY2_c0_12(st);
            }
            else if (pc < 1108) {
                done = lcY2_c0_13(st);
            }
            else if (pc < 1188) {
                done = lcY2_c0_14(st);
            }
            else if (pc < 1200) {
                done = lcY2_c0_15(st);
            }
            else if (pc < 1279) {
                done = lcY2_c1_0(st);
            }
            else if (pc < 1359) {
                done = lcY2_c1_1(st);
            }
            else if (pc < 1439) {
                done = lcY2_c1_2(st);
            }
            else if (pc < 1519) {
                done = lcY2_c1_3(st);
            }
            else if (pc < 1600) {
                done = lcY2_c1_4(st);
            }
            else if (pc < 1680) {
                done = lcY2_c1_5(st);
            }
            else if (pc < 1759) {
                done = lcY2_c1_6(st);
            }
            else if (pc < 1840) {
                done = lcY2_c1_7(st);
            }
            else if (pc < 1920) {
                done = lcY2_c1_8(st);
            }
            else if (pc < 2001) {
                done = lcY2_c1_9(st);
            }
            else if (pc < 2082) {
                done = lcY2_c1_10(st);
            }
            else if (pc < 2162) {
                done = lcY2_c1_11(st);
            }
            else if (pc < 2243) {
                done = lcY2_c1_12(st);
            }
            else if (pc < 2324) {
                done = lcY2_c1_13(st);
            }
            else if (pc < 2393) {
                done = lcY2_c1_14(st);
            }
            else if (pc < 2400) {
                done = lcY2_c1_15(st);
            }
            else if (pc < 2477) {
                done = lcY2_c2_0(st);
            }
            else {
                done = lcY2_c2_1(st);
            }
            if (done) {
                return (Varargs) st.resultO;
            }
        }
    }

    private static boolean lcY2_c0_0(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.v1o = st.v39o;
                        st.v1i = 0;
                        st.v1j = 0L;
                        st.v1d = 0.0;
                    case 1:
                        st.v2o = st.v40o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2:
                        st.v3o = st.v41o;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 3:
                        st.v4i = st.v42i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 4:
                        st.v5o = ")";
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.v6o = LuaValue.LUA_VALUE6;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 6:
                        st.intValue = 6;
                        st.v7o = ((LuaClosure) st.v1o).hVar3;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 7:
                        st.intValue = 7;
                        st.v8o = ((LuaStringHelper4) st.v7o).intArray;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 8:
                        st.intValue = 8;
                        st.v9o = ((LuaStringHelper4) st.v7o).luaValueArray;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 9:
                        st.intValue = 9;
                        st.v10o = ((LuaClosure) st.v1o).luaValueHelper3Array;
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 10:
                        st.intValue = 10;
                        ((LuaClosure) st.v1o).varargs6 = (Varargs) st.v3o;
                    case 11:
                        st.intValue = 11;
                        st.v11i = Array.getLength(st.v2o);
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 12:
                        st.intValue = 12;
                        st.v7o = ((LuaStringHelper4) st.v7o).luaStringHelper4Array;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 13:
                        st.intValue = 13;
                        st.v7i = Array.getLength(st.v7o);
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 14:
                        st.intValue = 14;
                        if (st.v7i <= 0) {
                            st.intValue = 17;
                            continue;
                        }
                    case 15:
                        st.intValue = 15;
                        st.v7o = new LuaValueHelper3[st.v11i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 16:
                        st.intValue = 16;
                        st.intValue = 18;
                        continue;
                    case 17:
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 18:
                        st.intValue = 18;
                        st.v13o = ((LuaClosure) st.v1o).globals9;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 19:
                        st.intValue = 19;
                        if ((st.v13o == null && st.v13i == 0)) {
                            st.intValue = 22;
                            continue;
                        }
                    case 20:
                        st.intValue = 20;
                        st.v14o = ((Globals) st.v13o).debugLib5;
                        st.v14i = 0;
                        st.v14j = 0L;
                        st.v14d = 0.0;
                    case 21:
                        st.intValue = 21;
                        st.intValue = 23;
                        continue;
                    case 22:
                        st.v14i = 0;
                        st.v14j = 0L;
                        st.v14o = null;
                        st.v14d = 0.0;
                    case 23:
                        st.intValue = 23;
                        if ((st.v14o == null && st.v14i == 0)) {
                            st.intValue = 25;
                            continue;
                        }
                    case 24:
                        st.intValue = 24;
                        ((DebugLib) st.v14o).handleLuaClosure((LuaClosure) st.v1o, (Varargs) st.v3o, (LuaValue[]) st.v2o, (st.v4i != 0));
                    case 25:
                        st.v15i = 1;
                        st.v15j = 0L;
                        st.v15o = null;
                        st.v15d = 0.0;
                    case 26:
                        st.intValue = 26;
                        st.v16i = LuaClosure.intValue23;
                        st.v16j = 0L;
                        st.v16o = null;
                        st.v16d = 0.0;
                    case 27:
                        st.v16i = st.v16i + 1;
                        st.v16j = 0L;
                        st.v16o = null;
                        st.v16d = 0.0;
                    case 28:
                        st.intValue = 28;
                        LuaClosure.intValue23 = st.v16i;
                    case 29:
                        st.intValue = 29;
                        st.v16o = LuaValue.LUA_VALUE5;
                        st.v16i = 0;
                        st.v16j = 0L;
                        st.v16d = 0.0;
                    case 30:
                        st.intValue = 30;
                        st.v17o = LuaValue.LUA_BOOLEAN;
                        st.v17i = 0;
                        st.v17j = 0L;
                        st.v17d = 0.0;
                    case 31:
                        st.intValue = 31;
                        st.v18o = LuaValue.LUA_BOOLEAN2;
                        st.v18i = 0;
                        st.v18j = 0L;
                        st.v18d = 0.0;
                    case 32:
                        st.intValue = 32;
                        st.v3o = LuaValue.LUA_NUMBER;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 33:
                        st.intValue = 33;
                        st.v15o = ((LuaClosure) st.v1o).text12;
                        st.v15i = 0;
                        st.v15j = 0L;
                        st.v15d = 0.0;
                    case 34:
                        st.intValue = 34;
                        st.v12o = ((LuaClosure) st.v1o).hVar3;
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12d = 0.0;
                    case 35:
                        st.intValue = 35;
                        st.v12o = ((LuaStringHelper4) st.v12o).luaStringHelper4Array;
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12d = 0.0;
                    case 36:
                        st.intValue = 36;
                        st.tmpO = Thread.currentThread();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 37:
                        st.v21o = st.tmpO;
                        st.v21i = 0;
                        st.v21j = 0L;
                        st.v21d = 0.0;
                    case 38:
                        st.v25o = st.v6o;
                        st.v25i = 0;
                        st.v25j = 0L;
                        st.v25d = 0.0;
                    case 39:
                        st.v24i = st.v11i;
                        st.v24j = 0L;
                        st.v24o = null;
                        st.v24d = 0.0;
                    case 40:
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 41:
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 42:
                        st.v22i = 0;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 43:
                        st.v23i = 0;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 44:
                        st.v26i = 0;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 45:
                        st.v27i = 0;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 46:
                        st.intValue = 46;
                        st.tmpI = (((Thread) st.v21o).isInterrupted()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 47:
                        st.v28i = st.tmpI;
                        st.v28j = 0L;
                        st.v28o = null;
                        st.v28d = 0.0;
                    case 48:
                        st.intValue = 48;
                        if (st.v28i != 0 || st.v28o != null) {
                            st.intValue = 2271;
                            continue;
                        }
                    case 49:
                        st.intValue = 49;
                        if ((st.v14o == null && st.v14i == 0)) {
                            st.intValue = 79;
                            continue;
                        }
                    case 50:
                        st.intValue = 50;
                        ((DebugLib) st.v14o).handleK3(st.v11i, (Varargs) st.v6o, st.v4i);
                    case 51:
                        st.intValue = 51;
                        st.intValue = 79;
                        continue;
                    case 52:
                        st.intValue = 52;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 53:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 54:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 55:
                        st.v3i = st.v11i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 56:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 57:
                        st.intValue = 57;
                        st.intValue = 2308;
                        continue;
                    case 58:
                        st.intValue = 58;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 59:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 60:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 61:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 62:
                        st.intValue = 62;
                        st.intValue = 2318;
                        continue;
                    case 63:
                        st.intValue = 63;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 64:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 65:
                        st.v4o = st.v5o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 66:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 67:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 68:
                        st.intValue = 68;
                        st.intValue = 2323;
                        continue;
                    case 69:
                        st.intValue = 69;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 70:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 71:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 72:
                        st.v4i = st.v11i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 73:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 74:
                        st.v3i = st.v22i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 75:
                        st.v22i = st.v23i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 76:
                        st.v6i = st.v26i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 77:
                        st.v11i = st.v27i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                        if (true) { st.intValue = 78; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_1(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 78:
                        st.intValue = 78;
                        st.intValue = 2339;
                        continue;
                    case 79:
                        st.intValue = 79;
                        ((LuaClosure) st.v1o).intValue24 = st.v11i;
                    case 80:
                        st.v28o = st.v14o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 81:
                        st.intValue = 81;
                        st.v14i = ((int[]) st.v8o)[st.v11i];
                        st.v14j = 0L;
                        st.v14o = null;
                        st.v14d = 0.0;
                    case 82:
                        st.v29o = st.v3o;
                        st.v29i = 0;
                        st.v29j = 0L;
                        st.v29d = 0.0;
                    case 83:
                        st.v3i = st.v14i >> 6;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 84:
                        st.v30o = st.v5o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 85:
                        st.v5i = 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 86:
                        st.v3i = st.v3i & st.v5i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 87:
                        st.v5i = st.v14i & 63;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 88:
                        st.v31o = st.v6o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 89:
                        st.v6o = " (";
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 90:
                        st.v22o = st.v6o;
                        st.v22i = 0;
                        st.v22j = 0L;
                        st.v22d = 0.0;
                    case 91:
                        st.v6o = "Null from ";
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 92:
                        st.v23i = 8372224;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 93:
                        st.v32i = 131071;
                        st.v32j = 0L;
                        st.v32o = null;
                        st.v32d = 0.0;
                    case 94:
                        st.v33o = st.v6o;
                        st.v33i = 0;
                        st.v33j = 0L;
                        st.v33d = 0.0;
                    case 95:
                        st.v6i = 2;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 96:
                        switch (st.v5i) {
                            case 0: st.intValue = 2208; continue;
                            case 1: st.intValue = 2191; continue;
                            case 2: st.intValue = 2132; continue;
                            case 3: st.intValue = 2107; continue;
                            case 4: st.intValue = 2075; continue;
                            case 5: st.intValue = 2050; continue;
                            case 6: st.intValue = 2016; continue;
                            case 7: st.intValue = 1986; continue;
                            case 8: st.intValue = 1928; continue;
                            case 9: st.intValue = 1903; continue;
                            case 10: st.intValue = 1857; continue;
                            case 11: st.intValue = 1837; continue;
                            case 12: st.intValue = 1798; continue;
                            case 13: st.intValue = 1766; continue;
                            case 14: st.intValue = 1734; continue;
                            case 15: st.intValue = 1702; continue;
                            case 16: st.intValue = 1670; continue;
                            case 17: st.intValue = 1638; continue;
                            case 18: st.intValue = 1606; continue;
                            case 19: st.intValue = 1587; continue;
                            case 20: st.intValue = 1568; continue;
                            case 21: st.intValue = 1549; continue;
                            case 22: st.intValue = 1502; continue;
                            case 23: st.intValue = 1458; continue;
                            case 24: st.intValue = 1422; continue;
                            case 25: st.intValue = 1386; continue;
                            case 26: st.intValue = 1328; continue;
                            case 27: st.intValue = 1305; continue;
                            case 28: st.intValue = 1273; continue;
                            case 29: st.intValue = 864; continue;
                            case 30: st.intValue = 787; continue;
                            case 31: st.intValue = 707; continue;
                            case 32: st.intValue = 673; continue;
                            case 33: st.intValue = 628; continue;
                            case 34: st.intValue = 551; continue;
                            case 35: st.intValue = 527; continue;
                            case 36: st.intValue = 429; continue;
                            case 37: st.intValue = 395; continue;
                            case 38: st.intValue = 362; continue;
                            case 39: st.intValue = 358; continue;
                            case 40: st.intValue = 336; continue;
                            case 41: st.intValue = 317; continue;
                            case 42: st.intValue = 295; continue;
                            case 43: st.intValue = 273; continue;
                            case 44: st.intValue = 251; continue;
                            case 45: st.intValue = 208; continue;
                            case 46: st.intValue = 140; continue;
                            default: st.intValue = 97; continue;
                        }
                    case 97:
                        st.v4i = 63;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 98:
                        st.intValue = 98;
                        if ((st.v5i != st.v4i || st.v5o != st.v4o)) {
                            st.intValue = 130;
                            continue;
                        }
                    case 99:
                        st.intValue = 99;
                        st.v4o = null;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 100:
                        st.v5o = "Damaged script: 5";
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 101:
                        st.intValue = 101;
                        st.v4o = new LuaValueException((String) st.v5o);
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 102:
                        st.intValue = 102;
                        throw (Throwable) st.v4o;
                    case 103:
                        st.intValue = 103;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 104:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 105:
                        st.v3i = st.v11i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 106:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 107:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 108:
                        st.intValue = 108;
                        st.intValue = 2308;
                        continue;
                    case 109:
                        st.intValue = 109;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 110:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 111:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 112:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 113:
                        st.intValue = 113;
                        st.intValue = 2318;
                        continue;
                    case 114:
                        st.intValue = 114;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 115:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 116:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 117:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 118:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 119:
                        st.intValue = 119;
                        st.intValue = 2323;
                        continue;
                    case 120:
                        st.intValue = 120;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 121:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 122:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 123:
                        st.v4i = st.v11i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 124:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 125:
                        st.v6i = st.v26i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 126:
                        st.v11i = st.v27i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 127:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 128:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 129:
                        st.intValue = 129;
                        st.intValue = 2339;
                        continue;
                    case 130:
                        st.intValue = 130;
                        st.v4o = null;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 131:
                        st.intValue = 131;
                        st.v6o = null;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 132:
                        st.intValue = 132;
                        st.v6o = new StringBuilder();
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 133:
                        st.v8o = "Illegal opcode: ";
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 134:
                        st.intValue = 134;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v8o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 135:
                        st.intValue = 135;
                        st.tmpO = ((StringBuilder) st.v6o).append(st.v5i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 136:
                        st.intValue = 136;
                        st.tmpO = ((StringBuilder) st.v6o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 137:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 138:
                        st.intValue = 138;
                        st.v4o = new IllegalArgumentException((String) st.v5o);
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 139:
                        st.intValue = 139;
                        throw (Throwable) st.v4o;
                    case 140:
                        st.v5i = st.v14i >>> 23;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 141:
                        st.v6i = 255;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 142:
                        st.intValue = 142;
                        if (st.v5i <= st.v6i) {
                            st.intValue = 155;
                            continue;
                        }
                    case 143:
                        st.v6i = st.v5i & 255;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 144:
                        st.intValue = 144;
                        st.v6o = ((Object[]) st.v9o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 145:
                        st.intValue = 145;
                        st.intValue = 156;
                        continue;
                    case 146:
                        st.intValue = 146;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 147:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 148:
                        st.v6i = st.v5i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                        if (true) { st.intValue = 149; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_2(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 149:
                        st.v4i = st.v11i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 150:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 151:
                        st.v11i = st.v27i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 152:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 153:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 154:
                        st.intValue = 154;
                        st.intValue = 128;
                        continue;
                    case 155:
                        st.intValue = 155;
                        st.v6o = ((Object[]) st.v2o)[st.v5i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 156:
                        st.v22i = st.v5i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 157:
                        st.v5i = st.v14i >> 14;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 158:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 159:
                        st.v4i = st.v5i & 511;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 160:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 161:
                        st.v8i = 255;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 162:
                        st.intValue = 162;
                        if (st.v4i <= st.v8i) {
                            st.intValue = 177;
                            continue;
                        }
                    case 163:
                        st.v5i = st.v5i & 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 164:
                        st.intValue = 164;
                        st.v5o = ((Object[]) st.v9o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 165:
                        st.intValue = 165;
                        st.intValue = 178;
                        continue;
                    case 166:
                        st.intValue = 166;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 167:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 168:
                        st.v6i = st.v22i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 169:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 170:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 171:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 172:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 173:
                        st.v38i = st.v11i;
                        st.v38j = 0L;
                        st.v38o = null;
                        st.v38d = 0.0;
                    case 174:
                        st.v11i = st.v4i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 175:
                        st.v4i = st.v38i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 176:
                        st.intValue = 176;
                        st.intValue = 2339;
                        continue;
                    case 177:
                        st.intValue = 177;
                        st.v5o = ((Object[]) st.v2o)[st.v4i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 178:
                        st.intValue = 178;
                        st.tmpO = ((LuaValue) st.v6o).getXmN2((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 179:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 180:
                        st.intValue = 180;
                        ((Object[]) st.v2o)[st.v3i] = st.v5o;
                    case 181:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 182:
                        st.v27i = st.v4i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 183:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 184:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 185:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 186:
                        st.v26i = st.v22i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 187:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 188:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 189:
                        st.v6o = st.v31o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 190:
                        st.v5i = st.v34i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 191:
                        st.v3i = 1;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 192:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 193:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 194:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 195:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 196:
                        st.intValue = 196;
                        st.intValue = 2225;
                        continue;
                    case 197:
                        st.intValue = 197;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 198:
                        st.v22i = st.v5i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 199:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 200:
                        st.v4i = st.v11i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 201:
                        st.v6i = st.v22i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 202:
                        st.v11i = st.v27i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 203:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 204:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 205:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 206:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 207:
                        st.intValue = 207;
                        st.intValue = 2339;
                        continue;
                    case 208:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 209:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 210:
                        st.v4i = st.v14i >>> 23;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 211:
                        st.v5i = 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 212:
                        st.intValue = 212;
                        if (st.v4i <= st.v5i) {
                            st.intValue = 223;
                            continue;
                        }
                    case 213:
                        st.v5i = st.v4i & 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 214:
                        st.intValue = 214;
                        st.v5o = ((Object[]) st.v9o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 215:
                        st.intValue = 215;
                        st.intValue = 224;
                        continue;
                    case 216:
                        st.intValue = 216;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 217:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 218:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 219:
                        st.v6i = st.v4i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 220:
                        st.v4i = st.v11i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 221:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 222:
                        st.intValue = 222;
                        st.intValue = 126;
                        continue;
                    case 223:
                        st.intValue = 223;
                        st.v5o = ((Object[]) st.v2o)[st.v4i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 224:
                        st.v6i = st.v14i >> 14;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 225:
                        st.v8i = st.v6i & 511;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 226:
                        st.v22i = st.v4i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 227:
                        st.v4i = 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 228:
                        st.intValue = 228;
                        if (st.v8i <= st.v4i) {
                            st.intValue = 241;
                            continue;
                        }
                        if (true) { st.intValue = 229; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_3(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 229:
                        st.v4i = st.v6i & 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 230:
                        st.intValue = 230;
                        st.v4o = ((Object[]) st.v9o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 231:
                        st.intValue = 231;
                        st.intValue = 242;
                        continue;
                    case 232:
                        st.intValue = 232;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 233:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 234:
                        st.v4i = st.v11i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 235:
                        st.v6i = st.v22i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 236:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 237:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 238:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 239:
                        st.v11i = st.v8i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 240:
                        st.intValue = 240;
                        st.intValue = 206;
                        continue;
                    case 241:
                        st.intValue = 241;
                        st.v4o = ((Object[]) st.v2o)[st.v8i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 242:
                        st.intValue = 242;
                        st.tmpO = ((LuaValue) st.v5o).getXmM2((LuaValue) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 243:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 244:
                        st.intValue = 244;
                        ((Object[]) st.v2o)[st.v3i] = st.v4o;
                    case 245:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 246:
                        st.v27i = st.v8i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 247:
                        st.intValue = 247;
                        st.intValue = 183;
                        continue;
                    case 248:
                        st.intValue = 248;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 249:
                        st.v22i = st.v4i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 250:
                        st.intValue = 250;
                        st.intValue = 199;
                        continue;
                    case 251:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 252:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 253:
                        st.v4i = st.v14i >>> 23;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 254:
                        st.v5i = 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 255:
                        st.intValue = 255;
                        if (st.v4i <= st.v5i) {
                            st.intValue = 259;
                            continue;
                        }
                    case 256:
                        st.v5i = st.v4i & 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 257:
                        st.intValue = 257;
                        st.v5o = ((Object[]) st.v9o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 258:
                        st.intValue = 258;
                        st.intValue = 260;
                        continue;
                    case 259:
                        st.intValue = 259;
                        st.v5o = ((Object[]) st.v2o)[st.v4i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 260:
                        st.v6i = st.v14i >> 14;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 261:
                        st.v8i = st.v6i & 511;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 262:
                        st.v22i = st.v4i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 263:
                        st.v4i = 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 264:
                        st.intValue = 264;
                        if (st.v8i <= st.v4i) {
                            st.intValue = 268;
                            continue;
                        }
                    case 265:
                        st.v4i = st.v6i & 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 266:
                        st.intValue = 266;
                        st.v4o = ((Object[]) st.v9o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 267:
                        st.intValue = 267;
                        st.intValue = 269;
                        continue;
                    case 268:
                        st.intValue = 268;
                        st.v4o = ((Object[]) st.v2o)[st.v8i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 269:
                        st.intValue = 269;
                        st.tmpO = ((LuaValue) st.v5o).getXmT0((LuaValue) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 270:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 271:
                        st.intValue = 271;
                        ((Object[]) st.v2o)[st.v3i] = st.v4o;
                    case 272:
                        st.intValue = 272;
                        st.intValue = 245;
                        continue;
                    case 273:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 274:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 275:
                        st.v4i = st.v14i >>> 23;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 276:
                        st.v5i = 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 277:
                        st.intValue = 277;
                        if (st.v4i <= st.v5i) {
                            st.intValue = 281;
                            continue;
                        }
                    case 278:
                        st.v5i = st.v4i & 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 279:
                        st.intValue = 279;
                        st.v5o = ((Object[]) st.v9o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 280:
                        st.intValue = 280;
                        st.intValue = 282;
                        continue;
                    case 281:
                        st.intValue = 281;
                        st.v5o = ((Object[]) st.v2o)[st.v4i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 282:
                        st.v6i = st.v14i >> 14;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 283:
                        st.v8i = st.v6i & 511;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 284:
                        st.v22i = st.v4i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 285:
                        st.v4i = 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 286:
                        st.intValue = 286;
                        if (st.v8i <= st.v4i) {
                            st.intValue = 290;
                            continue;
                        }
                    case 287:
                        st.v4i = st.v6i & 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 288:
                        st.intValue = 288;
                        st.v4o = ((Object[]) st.v9o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 289:
                        st.intValue = 289;
                        st.intValue = 291;
                        continue;
                    case 290:
                        st.intValue = 290;
                        st.v4o = ((Object[]) st.v2o)[st.v8i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 291:
                        st.intValue = 291;
                        st.tmpO = ((LuaValue) st.v5o).getXmR0((LuaValue) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 292:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 293:
                        st.intValue = 293;
                        ((Object[]) st.v2o)[st.v3i] = st.v4o;
                    case 294:
                        st.intValue = 294;
                        st.intValue = 245;
                        continue;
                    case 295:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 296:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 297:
                        st.v4i = st.v14i >>> 23;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 298:
                        st.v5i = 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 299:
                        st.intValue = 299;
                        if (st.v4i <= st.v5i) {
                            st.intValue = 303;
                            continue;
                        }
                    case 300:
                        st.v5i = st.v4i & 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 301:
                        st.intValue = 301;
                        st.v5o = ((Object[]) st.v9o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 302:
                        st.intValue = 302;
                        st.intValue = 304;
                        continue;
                    case 303:
                        st.intValue = 303;
                        st.v5o = ((Object[]) st.v2o)[st.v4i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 304:
                        st.v6i = st.v14i >> 14;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 305:
                        st.v8i = st.v6i & 511;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 306:
                        st.v22i = st.v4i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 307:
                        st.v4i = 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 308:
                        st.intValue = 308;
                        if (st.v8i <= st.v4i) {
                            st.intValue = 312;
                            continue;
                        }
                        if (true) { st.intValue = 309; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_4(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 309:
                        st.v4i = st.v6i & 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 310:
                        st.intValue = 310;
                        st.v4o = ((Object[]) st.v9o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 311:
                        st.intValue = 311;
                        st.intValue = 313;
                        continue;
                    case 312:
                        st.intValue = 312;
                        st.v4o = ((Object[]) st.v2o)[st.v8i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 313:
                        st.intValue = 313;
                        st.tmpO = ((LuaValue) st.v5o).getXmO02((LuaValue) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 314:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 315:
                        st.intValue = 315;
                        ((Object[]) st.v2o)[st.v3i] = st.v4o;
                    case 316:
                        st.intValue = 316;
                        st.intValue = 245;
                        continue;
                    case 317:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 318:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 319:
                        st.v4i = st.v14i >>> 23;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 320:
                        st.intValue = 320;
                        st.v4o = ((Object[]) st.v2o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 321:
                        st.intValue = 321;
                        st.tmpO = ((LuaValue) st.v4o).getCall9();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 322:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 323:
                        st.intValue = 323;
                        ((Object[]) st.v2o)[st.v3i] = st.v4o;
                    case 324:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 325:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 326:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 327:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 328:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 329:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 330:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 331:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 332:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 333:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 334:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 335:
                        st.intValue = 335;
                        st.intValue = 2104;
                        continue;
                    case 336:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 337:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 338:
                        st.v4i = st.v14i >>> 23;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 339:
                        st.v5i = 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 340:
                        st.intValue = 340;
                        if (st.v4i <= st.v5i) {
                            st.intValue = 344;
                            continue;
                        }
                    case 341:
                        st.v5i = st.v4i & 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 342:
                        st.intValue = 342;
                        st.v5o = ((Object[]) st.v9o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 343:
                        st.intValue = 343;
                        st.intValue = 345;
                        continue;
                    case 344:
                        st.intValue = 344;
                        st.v5o = ((Object[]) st.v2o)[st.v4i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 345:
                        st.v6i = st.v14i >> 14;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 346:
                        st.v8i = st.v6i & 511;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 347:
                        st.v22i = st.v4i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 348:
                        st.v4i = 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 349:
                        st.intValue = 349;
                        if (st.v8i <= st.v4i) {
                            st.intValue = 353;
                            continue;
                        }
                    case 350:
                        st.v4i = st.v6i & 255;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 351:
                        st.intValue = 351;
                        st.v4o = ((Object[]) st.v9o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 352:
                        st.intValue = 352;
                        st.intValue = 354;
                        continue;
                    case 353:
                        st.intValue = 353;
                        st.v4o = ((Object[]) st.v2o)[st.v8i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 354:
                        st.intValue = 354;
                        st.tmpO = ((LuaValue) st.v5o).getXmZ0((LuaValue) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 355:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 356:
                        st.intValue = 356;
                        ((Object[]) st.v2o)[st.v3i] = st.v4o;
                    case 357:
                        st.intValue = 357;
                        st.intValue = 245;
                        continue;
                    case 358:
                        st.intValue = 358;
                        st.v4o = null;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 359:
                        st.v5o = "Uexecutable opcode: EXTRAARG";
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 360:
                        st.intValue = 360;
                        st.v4o = new IllegalArgumentException((String) st.v5o);
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 361:
                        st.intValue = 361;
                        throw (Throwable) st.v4o;
                    case 362:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 363:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 364:
                        st.v4i = st.v14i >>> 23;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 365:
                        st.intValue = 365;
                        if (st.v4i != 0 || st.v4o != null) {
                            st.intValue = 378;
                            continue;
                        }
                    case 366:
                        st.intValue = 366;
                        st.v6o = ((LuaClosure) st.v1o).varargs6;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 367:
                        st.intValue = 367;
                        st.tmpI = ((Varargs) st.v6o).getU();
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 368:
                        st.v26i = st.tmpI;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 369:
                        st.v4i = st.v3i + st.v26i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 370:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 371:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 372:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 373:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 374:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 375:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 376:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 377:
                        st.intValue = 377;
                        st.intValue = 191;
                        continue;
                    case 378:
                        st.intValue = 378;
                        st.v5o = ((LuaClosure) st.v1o).varargs6;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 379:
                        st.v6i = 1;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 380:
                        st.intValue = 380;
                        if (st.v6i >= st.v4i) {
                            st.intValue = 389;
                            continue;
                        }
                    case 381:
                        st.v8i = st.v3i + st.v6i;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 382:
                        st.v20i = 1;
                        st.v20j = 0L;
                        st.v20o = null;
                        st.v20d = 0.0;
                    case 383:
                        st.v8i = st.v8i + 0xffffffff;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 384:
                        st.intValue = 384;
                        st.tmpO = ((Varargs) st.v5o).getLuaValue37(st.v6i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 385:
                        st.v22o = st.tmpO;
                        st.v22i = 0;
                        st.v22j = 0L;
                        st.v22d = 0.0;
                    case 386:
                        st.intValue = 386;
                        ((Object[]) st.v2o)[st.v8i] = st.v22o;
                    case 387:
                        st.v6i = st.v6i + 1;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 388:
                        st.intValue = 388;
                        st.intValue = 380;
                        continue;
                    case 389:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                        if (true) { st.intValue = 390; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_5(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 390:
                        st.v26i = st.v4i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 391:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 392:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 393:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 394:
                        st.intValue = 394;
                        st.intValue = 187;
                        continue;
                    case 395:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 396:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 397:
                        st.v4i = st.v14i >>> 14;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 398:
                        st.intValue = 398;
                        st.v4o = ((Object[]) st.v12o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 399:
                        st.intValue = 399;
                        st.v5o = null;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 400:
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 401:
                        st.intValue = 401;
                        st.v5o = new LuaClosure((LuaStringHelper4) st.v4o, (LuaValue) st.v13o, (st.v6i != 0));
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 402:
                        st.intValue = 402;
                        ((LuaClosure) st.v5o).text12 = (String) st.v15o;
                    case 403:
                        st.intValue = 403;
                        st.v4o = ((LuaStringHelper4) st.v4o).luaStringHelper2Array;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 404:
                        st.intValue = 404;
                        st.v6i = Array.getLength(st.v4o);
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 405:
                        st.intValue = 405;
                        st.v8o = ((LuaClosure) st.v5o).luaValueHelper3Array;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 406:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 407:
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 408:
                        st.intValue = 408;
                        if (st.v12i >= st.v6i) {
                            st.intValue = 426;
                            continue;
                        }
                    case 409:
                        st.v22i = st.v6i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 410:
                        st.intValue = 410;
                        st.v6o = ((Object[]) st.v4o)[st.v12i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 411:
                        st.v23o = st.v4o;
                        st.v23i = 0;
                        st.v23j = 0L;
                        st.v23d = 0.0;
                    case 412:
                        st.intValue = 412;
                        st.v4i = (((UpvalueDescriptor) st.v6o).flag ? 1 : 0);
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 413:
                        st.intValue = 413;
                        if (st.v4i == 0 && st.v4o == null) {
                            st.intValue = 419;
                            continue;
                        }
                    case 414:
                        st.intValue = 414;
                        st.v4i = ((UpvalueDescriptor) st.v6o).shortValue;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 415:
                        st.intValue = 415;
                        st.tmpO = ((LuaClosure) st.v1o).getLuaValueHelper((LuaValue[]) st.v2o, (short) st.v4i, (LuaValueHelper3[]) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 416:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 417:
                        st.intValue = 417;
                        ((Object[]) st.v8o)[st.v12i] = st.v4o;
                    case 418:
                        st.intValue = 418;
                        st.intValue = 422;
                        continue;
                    case 419:
                        st.intValue = 419;
                        st.v4i = ((UpvalueDescriptor) st.v6o).shortValue;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 420:
                        st.intValue = 420;
                        st.v4o = ((Object[]) st.v10o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 421:
                        st.intValue = 421;
                        ((Object[]) st.v8o)[st.v12i] = st.v4o;
                    case 422:
                        st.v12i = st.v12i + 1;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 423:
                        st.v6i = st.v22i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 424:
                        st.v4o = st.v23o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 425:
                        st.intValue = 425;
                        st.intValue = 408;
                        continue;
                    case 426:
                        st.intValue = 426;
                        ((Object[]) st.v2o)[st.v3i] = st.v5o;
                    case 427:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 428:
                        st.intValue = 428;
                        st.intValue = 326;
                        continue;
                    case 429:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 430:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 431:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 432:
                        st.v4i = st.v14i >> 14;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 433:
                        st.v4i = st.v4i & 511;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 434:
                        st.intValue = 434;
                        if (st.v4i != 0 || st.v4o != null) {
                            st.intValue = 437;
                            continue;
                        }
                    case 435:
                        st.v11i = st.v11i + 1;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 436:
                        st.intValue = 436;
                        st.v4i = ((int[]) st.v35o)[st.v11i];
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 437:
                        st.v27i = st.v4i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 438:
                        st.intValue = 438;
                        st.intValue = 447;
                        continue;
                    case 439:
                        st.intValue = 439;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 440:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 441:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 442:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 443:
                        st.v6i = st.v26i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 444:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 445:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 446:
                        st.intValue = 446;
                        st.intValue = 173;
                        continue;
                    case 447:
                        st.v4i = st.v27i + 0xffffffff;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 448:
                        st.v4i = st.v4i * 50;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 449:
                        st.intValue = 449;
                        st.v5o = ((Object[]) st.v2o)[st.v3i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 450:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 451:
                        st.intValue = 451;
                        if (st.v6i != 0 || st.v6o != null) {
                            st.intValue = 501;
                            continue;
                        }
                    case 452:
                        st.v6i = st.v34i - st.v3i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 453:
                        st.v8i = 1;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 454:
                        st.v6i = st.v6i - st.v8i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 455:
                        st.intValue = 455;
                        st.tmpI = ((Varargs) st.v31o).getU();
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 456:
                        st.v8i = st.tmpI;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 457:
                        st.v8i = st.v6i - st.v8i;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 458:
                        st.v12i = 1;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 459:
                        st.intValue = 459;
                        if (st.v12i > st.v8i) {
                            st.intValue = 478;
                            continue;
                        }
                    case 460:
                        st.v22i = st.v11i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 461:
                        st.v11i = st.v4i + st.v12i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 462:
                        st.v23i = st.v3i + st.v12i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 463:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 464:
                        st.intValue = 464;
                        st.v15o = ((Object[]) st.v2o)[st.v23i];
                        st.v15i = 0;
                        st.v15j = 0L;
                        st.v15d = 0.0;
                    case 465:
                        st.intValue = 465;
                        ((LuaValue) st.v5o).handleXmE2(st.v11i, (LuaValue) st.v15o);
                    case 466:
                        st.v12i = st.v12i + 1;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 467:
                        st.v11i = st.v22i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 468:
                        st.v15o = st.v37o;
                        st.v15i = 0;
                        st.v15j = 0L;
                        st.v15d = 0.0;
                    case 469:
                        st.intValue = 469;
                        st.intValue = 459;
                        continue;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_6(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 470:
                        st.intValue = 470;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 471:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 472:
                        st.v3i = st.v22i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 473:
                        st.intValue = 473;
                        st.intValue = 106;
                        continue;
                    case 474:
                        st.intValue = 474;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 475:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 476:
                        st.v4i = st.v22i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 477:
                        st.intValue = 477;
                        st.intValue = 202;
                        continue;
                    case 478:
                        st.v22i = st.v11i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 479:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 480:
                        st.intValue = 480;
                        if (st.v12i > st.v6i) {
                            st.intValue = 492;
                            continue;
                        }
                    case 481:
                        st.v11i = st.v4i + st.v12i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 482:
                        st.v15i = st.v12i - st.v8i;
                        st.v15j = 0L;
                        st.v15o = null;
                        st.v15d = 0.0;
                    case 483:
                        st.v23i = st.v8i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 484:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 485:
                        st.intValue = 485;
                        st.tmpO = ((Varargs) st.v8o).getLuaValue37(st.v15i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 486:
                        st.v15o = st.tmpO;
                        st.v15i = 0;
                        st.v15j = 0L;
                        st.v15d = 0.0;
                    case 487:
                        st.intValue = 487;
                        ((LuaValue) st.v5o).handleXmE2(st.v11i, (LuaValue) st.v15o);
                    case 488:
                        st.v12i = st.v12i + 1;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 489:
                        st.v31o = st.v8o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 490:
                        st.v8i = st.v23i;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 491:
                        st.intValue = 491;
                        st.intValue = 480;
                        continue;
                    case 492:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 493:
                        st.v26i = st.v6i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 494:
                        st.intValue = 494;
                        st.intValue = 514;
                        continue;
                    case 495:
                        st.intValue = 495;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 496:
                        st.v22i = st.v11i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 497:
                        st.intValue = 497;
                        st.intValue = 471;
                        continue;
                    case 498:
                        st.intValue = 498;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 499:
                        st.v22i = st.v11i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 500:
                        st.intValue = 500;
                        st.intValue = 475;
                        continue;
                    case 501:
                        st.v22i = st.v11i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 502:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 503:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 504:
                        st.v11i = st.v4i + st.v6i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 505:
                        st.intValue = 505;
                        ((LuaValue) st.v5o).handleXmR1(st.v11i);
                    case 506:
                        st.v11i = 1;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 507:
                        st.intValue = 507;
                        if (st.v11i > st.v6i) {
                            st.intValue = 493;
                            continue;
                        }
                    case 508:
                        st.v12i = st.v4i + st.v11i;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 509:
                        st.v15i = st.v3i + st.v11i;
                        st.v15j = 0L;
                        st.v15o = null;
                        st.v15d = 0.0;
                    case 510:
                        st.intValue = 510;
                        st.v15o = ((Object[]) st.v2o)[st.v15i];
                        st.v15i = 0;
                        st.v15j = 0L;
                        st.v15d = 0.0;
                    case 511:
                        st.intValue = 511;
                        ((LuaValue) st.v5o).handleXmE2(st.v12i, (LuaValue) st.v15o);
                    case 512:
                        st.v11i = st.v11i + 1;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 513:
                        st.intValue = 513;
                        st.intValue = 507;
                        continue;
                    case 514:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 515:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 516:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 517:
                        st.v11i = st.v22i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 518:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 519:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 520:
                        st.intValue = 520;
                        st.intValue = 190;
                        continue;
                    case 521:
                        st.intValue = 521;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 522:
                        st.v22i = st.v11i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 523:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 524:
                        st.v4i = st.v22i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 525:
                        st.v6i = st.v26i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 526:
                        st.intValue = 526;
                        st.intValue = 202;
                        continue;
                    case 527:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 528:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 529:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 530:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 531:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 532:
                        st.v4i = st.v3i + 1;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 533:
                        st.intValue = 533;
                        st.v5o = ((Object[]) st.v2o)[st.v4i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 534:
                        st.intValue = 534;
                        st.tmpI = (((LuaValue) st.v5o).isL1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 535:
                        st.v5i = st.tmpI;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 536:
                        st.intValue = 536;
                        if (st.v5i != 0 || st.v5o != null) {
                            st.intValue = 546;
                            continue;
                        }
                    case 537:
                        st.intValue = 537;
                        st.v4o = ((Object[]) st.v2o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 538:
                        st.intValue = 538;
                        ((Object[]) st.v2o)[st.v3i] = st.v4o;
                    case 539:
                        st.v4i = st.v14i >>> 14;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 540:
                        st.v4i = st.v4i - st.v32i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 541:
                        st.v11i = st.v11i + st.v4i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 542:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 543:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 544:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 545:
                        st.intValue = 545;
                        st.intValue = 518;
                        continue;
                    case 546:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 547:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 548:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 549:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 550:
                        st.intValue = 550;
                        st.intValue = 331;
                        continue;
                    case 551:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                        if (true) { st.intValue = 552; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_7(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 552:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 553:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 554:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 555:
                        st.intValue = 555;
                        st.v4o = ((Object[]) st.v2o)[st.v3i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 556:
                        st.intValue = 556;
                        ((LuaClosure) st.v1o).handleLuaValue3((LuaValue) st.v4o);
                    case 557:
                        st.intValue = 557;
                        st.v4o = ((Object[]) st.v2o)[st.v3i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 558:
                        st.v5i = st.v3i + 1;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 559:
                        st.intValue = 559;
                        st.v5o = ((Object[]) st.v2o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 560:
                        st.v6i = st.v3i + 2;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 561:
                        st.intValue = 561;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 562:
                        st.intValue = 562;
                        st.tmpO = LuaValue.getVarargs23((LuaValue) st.v5o, (Varargs) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 563:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 564:
                        st.intValue = 564;
                        st.tmpO = ((LuaValue) st.v4o).invoke((Varargs) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 565:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 566:
                        st.intValue = 566;
                        st.tmpO = ((LuaClosure) st.v1o).getVarargs21((Varargs) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 567:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 568:
                        st.v5i = st.v14i >> 14;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 569:
                        st.v5i = st.v5i & 511;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 570:
                        st.v27i = st.v5i + 0xffffffff;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 571:
                        st.intValue = 571;
                        if (st.v27i < 0) {
                            st.intValue = 579;
                            continue;
                        }
                    case 572:
                        st.v6i = st.v3i + 3;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 573:
                        st.v6i = st.v6i + st.v27i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 574:
                        st.intValue = 574;
                        st.tmpO = ((Varargs) st.v4o).getLuaValue37(st.v5i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 575:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 576:
                        st.intValue = 576;
                        ((Object[]) st.v2o)[st.v6i] = st.v5o;
                    case 577:
                        st.v5i = st.v27i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 578:
                        st.intValue = 578;
                        st.intValue = 570;
                        continue;
                    case 579:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 580:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 581:
                        st.v6o = st.v25o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 582:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 583:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 584:
                        st.v5i = st.v34i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 585:
                        st.v3i = 1;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 586:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 587:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 588:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 589:
                        st.v9o = st.v6o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 590:
                        st.intValue = 590;
                        st.intValue = 2225;
                        continue;
                    case 591:
                        st.intValue = 591;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 592:
                        st.v4o = st.v0o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 593:
                        st.intValue = 593;
                        st.v5o = null;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 594:
                        st.intValue = 594;
                        st.v6o = null;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 595:
                        st.intValue = 595;
                        st.v6o = new StringBuilder();
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 596:
                        st.v12o = st.v33o;
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12d = 0.0;
                    case 597:
                        st.intValue = 597;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v12o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 598:
                        st.intValue = 598;
                        st.v8o = ((Object[]) st.v2o)[st.v3i];
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 599:
                        st.intValue = 599;
                        st.tmpO = ((Object) st.v8o).getClass();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 600:
                        st.v8o = st.tmpO;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 601:
                        st.intValue = 601;
                        st.tmpO = ((Class) st.v8o).getName();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 602:
                        st.v8o = st.tmpO;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 603:
                        st.intValue = 603;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v8o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 604:
                        st.v15o = st.v22o;
                        st.v15i = 0;
                        st.v15j = 0L;
                        st.v15d = 0.0;
                    case 605:
                        st.intValue = 605;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v15o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 606:
                        st.v8i = st.v3i + 1;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 607:
                        st.intValue = 607;
                        st.v8o = ((Object[]) st.v2o)[st.v8i];
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 608:
                        st.v9i = st.v3i + 2;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 609:
                        st.intValue = 609;
                        st.v9o = ((Object[]) st.v2o)[st.v9i];
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 610:
                        st.intValue = 610;
                        st.tmpO = LuaValue.getVarargs23((LuaValue) st.v8o, (Varargs) st.v9o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 611:
                        st.v8o = st.tmpO;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 612:
                        st.intValue = 612;
                        st.tmpO = ((StringBuilder) st.v6o).append(st.v8o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 613:
                        st.v12o = st.v30o;
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12d = 0.0;
                    case 614:
                        st.intValue = 614;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v12o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 615:
                        st.intValue = 615;
                        st.tmpO = ((StringBuilder) st.v6o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 616:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 617:
                        st.intValue = 617;
                        st.v5o = new NullPointerException((String) st.v6o);
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 618:
                        st.intValue = 618;
                        st.tmpO = ((Throwable) st.v5o).initCause((Throwable) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 619:
                        st.intValue = 619;
                        throw (Throwable) st.v5o;
                    case 620:
                        st.intValue = 620;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 621:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 622:
                        st.v4o = st.v12o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 623:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 624:
                        st.intValue = 624;
                        st.intValue = 118;
                        continue;
                    case 625:
                        st.intValue = 625;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 626:
                        st.v12o = st.v30o;
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12d = 0.0;
                    case 627:
                        st.intValue = 627;
                        st.intValue = 621;
                        continue;
                    case 628:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 629:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 630:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                        if (true) { st.intValue = 631; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_8(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 631:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 632:
                        st.v12o = st.v30o;
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12d = 0.0;
                    case 633:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 634:
                        st.intValue = 634;
                        st.v4o = ((Object[]) st.v2o)[st.v3i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 635:
                        st.v5o = "'for' initial value must be a number";
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 636:
                        st.intValue = 636;
                        st.tmpO = ((LuaValue) st.v4o).getLuaNumber3((String) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 637:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 638:
                        st.v5i = st.v3i + 1;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 639:
                        st.intValue = 639;
                        st.v6o = ((Object[]) st.v2o)[st.v5i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 640:
                        st.v15o = "'for' limit must be a number";
                        st.v15i = 0;
                        st.v15j = 0L;
                        st.v15d = 0.0;
                    case 641:
                        st.intValue = 641;
                        st.tmpO = ((LuaValue) st.v6o).getLuaNumber3((String) st.v15o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 642:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 643:
                        st.v15i = st.v3i + 2;
                        st.v15j = 0L;
                        st.v15o = null;
                        st.v15d = 0.0;
                    case 644:
                        st.v30o = st.v12o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 645:
                        st.intValue = 645;
                        st.v12o = ((Object[]) st.v2o)[st.v15i];
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12d = 0.0;
                    case 646:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 647:
                        st.v10o = "'for' step must be a number";
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 648:
                        st.intValue = 648;
                        st.tmpO = ((LuaValue) st.v12o).getLuaNumber3((String) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 649:
                        st.v10o = st.tmpO;
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 650:
                        st.intValue = 650;
                        st.tmpO = ((LuaValue) st.v4o).getXmR2((LuaValue) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 651:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 652:
                        st.intValue = 652;
                        ((Object[]) st.v2o)[st.v3i] = st.v4o;
                    case 653:
                        st.intValue = 653;
                        ((Object[]) st.v2o)[st.v5i] = st.v6o;
                    case 654:
                        st.intValue = 654;
                        ((Object[]) st.v2o)[st.v15i] = st.v10o;
                    case 655:
                        st.v4i = st.v14i >>> 14;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 656:
                        st.v4i = st.v4i - st.v32i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 657:
                        st.v11i = st.v11i + st.v4i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 658:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 659:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 660:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 661:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 662:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 663:
                        st.v5i = st.v34i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 664:
                        st.v3i = 1;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 665:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 666:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 667:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 668:
                        st.v7o = st.v31o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 669:
                        st.intValue = 669;
                        st.intValue = 2225;
                        continue;
                    case 670:
                        st.intValue = 670;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 671:
                        st.v30o = st.v12o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 672:
                        st.intValue = 672;
                        st.intValue = 115;
                        continue;
                    case 673:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 674:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 675:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 676:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 677:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 678:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 679:
                        st.v4i = st.v3i + 1;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 680:
                        st.intValue = 680;
                        st.v4o = ((Object[]) st.v2o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 681:
                        st.v5i = st.v3i + 2;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 682:
                        st.intValue = 682;
                        st.v5o = ((Object[]) st.v2o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 683:
                        st.intValue = 683;
                        st.v6o = ((Object[]) st.v2o)[st.v3i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 684:
                        st.intValue = 684;
                        st.tmpO = ((LuaValue) st.v6o).getXmJ0((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 685:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 686:
                        st.v10o = st.v29o;
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 687:
                        st.intValue = 687;
                        st.tmpI = (((LuaValue) st.v5o).isXmX0((LuaValue) st.v10o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 688:
                        st.v5i = st.tmpI;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 689:
                        st.intValue = 689;
                        if (st.v5i == 0 && st.v5o == null) {
                            st.intValue = 694;
                            continue;
                        }
                    case 690:
                        st.intValue = 690;
                        st.tmpI = (((LuaValue) st.v6o).isXmV1((LuaValue) st.v4o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 691:
                        st.v4i = st.tmpI;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 692:
                        st.intValue = 692;
                        if (st.v4i == 0 && st.v4o == null) {
                            st.intValue = 703;
                            continue;
                        }
                    case 693:
                        st.intValue = 693;
                        st.intValue = 697;
                        continue;
                    case 694:
                        st.intValue = 694;
                        st.tmpI = (((LuaValue) st.v6o).isXmY0((LuaValue) st.v4o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 695:
                        st.v4i = st.tmpI;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 696:
                        st.intValue = 696;
                        if (st.v4i == 0 && st.v4o == null) {
                            st.intValue = 703;
                            continue;
                        }
                    case 697:
                        st.intValue = 697;
                        ((Object[]) st.v2o)[st.v3i] = st.v6o;
                    case 698:
                        st.v4i = st.v3i + 3;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 699:
                        st.intValue = 699;
                        ((Object[]) st.v2o)[st.v4i] = st.v6o;
                    case 700:
                        st.v4i = st.v14i >>> 14;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 701:
                        st.v4i = st.v4i - st.v32i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 702:
                        st.v11i = st.v11i + st.v4i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 703:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 704:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 705:
                        st.v29o = st.v10o;
                        st.v29i = 0;
                        st.v29j = 0L;
                        st.v29d = 0.0;
                    case 706:
                        st.intValue = 706;
                        st.intValue = 660;
                        continue;
                    case 707:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 708:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 709:
                        st.v4i = st.v14i >>> 23;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 710:
                        st.intValue = 710;
                        if (st.v4i == 0 && st.v4o == null) {
                            st.intValue = 768;
                            continue;
                        }
                    case 711:
                        st.v5i = 1;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                        if (true) { st.intValue = 712; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_9(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 712:
                        st.intValue = 712;
                        if ((st.v4i == st.v5i && st.v4o == st.v5o)) {
                            st.intValue = 749;
                            continue;
                        }
                    case 713:
                        st.intValue = 713;
                        if ((st.v4i == st.v6i && st.v4o == st.v6o)) {
                            st.intValue = 736;
                            continue;
                        }
                    case 714:
                        st.v5i = st.v4i + 0xffffffff;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 715:
                        st.intValue = 715;
                        st.tmpO = LuaValue.getVarargs25((LuaValue[]) st.v2o, st.v3i, st.v5i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 716:
                        st.v2o = st.tmpO;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 717:
                        st.intValue = 717;
                        if (st.v7i == 0 && st.v7o == null) {
                            st.intValue = 726;
                            continue;
                        }
                    case 718:
                        st.v11i = st.v24i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 719:
                        st.v3i = 0xffffffff;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 720:
                        st.v11i = st.v11i + st.v3i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 721:
                        st.intValue = 721;
                        if (st.v11i < 0) {
                            st.intValue = 726;
                            continue;
                        }
                    case 722:
                        st.intValue = 722;
                        st.v3o = ((Object[]) st.v7o)[st.v11i];
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 723:
                        st.intValue = 723;
                        if ((st.v3o == null && st.v3i == 0)) {
                            st.intValue = 719;
                            continue;
                        }
                    case 724:
                        st.intValue = 724;
                        ((LuaValueHelper3) st.v3o).runA();
                    case 725:
                        st.intValue = 725;
                        st.intValue = 719;
                        continue;
                    case 726:
                        st.intValue = 726;
                        if (st.v28i == 0 && st.v28o == null) {
                            st.intValue = 729;
                            continue;
                        }
                    case 727:
                        st.intValue = 727;
                        if (st.v42i != 0) {
                            st.intValue = 729;
                            continue;
                        }
                    case 728:
                        st.intValue = 728;
                        ((DebugLib) st.v28o).runL32();
                    case 729:
                        st.intValue = 729;
                        st.v3o = LuaValue.LUA_VALUE6;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 730:
                        st.intValue = 730;
                        ((LuaClosure) st.v1o).varargs6 = (Varargs) st.v3o;
                    case 731:
                        st.intValue = 731;
                        st.v3i = LuaClosure.intValue23;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 732:
                        st.v4i = 1;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 733:
                        st.v3i = st.v3i - st.v4i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 734:
                        st.intValue = 734;
                        LuaClosure.intValue23 = st.v3i;
                    case 735:
                        st.intValue = 735;
                        st.resultO = st.v2o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    case 736:
                        st.intValue = 736;
                        st.v2o = ((Object[]) st.v2o)[st.v3i];
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 737:
                        st.intValue = 737;
                        if (st.v7i == 0 && st.v7o == null) {
                            st.intValue = 746;
                            continue;
                        }
                    case 738:
                        st.v11i = st.v24i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 739:
                        st.v3i = 0xffffffff;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 740:
                        st.v11i = st.v11i + st.v3i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 741:
                        st.intValue = 741;
                        if (st.v11i < 0) {
                            st.intValue = 746;
                            continue;
                        }
                    case 742:
                        st.intValue = 742;
                        st.v3o = ((Object[]) st.v7o)[st.v11i];
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 743:
                        st.intValue = 743;
                        if ((st.v3o == null && st.v3i == 0)) {
                            st.intValue = 739;
                            continue;
                        }
                    case 744:
                        st.intValue = 744;
                        ((LuaValueHelper3) st.v3o).runA();
                    case 745:
                        st.intValue = 745;
                        st.intValue = 739;
                        continue;
                    case 746:
                        st.intValue = 746;
                        if (st.v28i == 0 && st.v28o == null) {
                            st.intValue = 729;
                            continue;
                        }
                    case 747:
                        st.intValue = 747;
                        if (st.v42i != 0) {
                            st.intValue = 729;
                            continue;
                        }
                    case 748:
                        st.intValue = 748;
                        st.intValue = 728;
                        continue;
                    case 749:
                        st.intValue = 749;
                        if (st.v7i == 0 && st.v7o == null) {
                            st.intValue = 758;
                            continue;
                        }
                    case 750:
                        st.v11i = st.v24i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 751:
                        st.v2i = 0xffffffff;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 752:
                        st.v11i = st.v11i + st.v2i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 753:
                        st.intValue = 753;
                        if (st.v11i < 0) {
                            st.intValue = 758;
                            continue;
                        }
                    case 754:
                        st.intValue = 754;
                        st.v2o = ((Object[]) st.v7o)[st.v11i];
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 755:
                        st.intValue = 755;
                        if ((st.v2o == null && st.v2i == 0)) {
                            st.intValue = 751;
                            continue;
                        }
                    case 756:
                        st.intValue = 756;
                        ((LuaValueHelper3) st.v2o).runA();
                    case 757:
                        st.intValue = 757;
                        st.intValue = 751;
                        continue;
                    case 758:
                        st.intValue = 758;
                        if (st.v28i == 0 && st.v28o == null) {
                            st.intValue = 761;
                            continue;
                        }
                    case 759:
                        st.intValue = 759;
                        if (st.v42i != 0) {
                            st.intValue = 761;
                            continue;
                        }
                    case 760:
                        st.intValue = 760;
                        ((DebugLib) st.v28o).runL32();
                    case 761:
                        st.intValue = 761;
                        st.v2o = LuaValue.LUA_VALUE6;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 762:
                        st.intValue = 762;
                        ((LuaClosure) st.v1o).varargs6 = (Varargs) st.v2o;
                    case 763:
                        st.intValue = 763;
                        st.v2i = LuaClosure.intValue23;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 764:
                        st.v3i = 1;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 765:
                        st.v2i = st.v2i - st.v3i;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 766:
                        st.intValue = 766;
                        LuaClosure.intValue23 = st.v2i;
                    case 767:
                        st.intValue = 767;
                        st.resultO = st.v25o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    case 768:
                        st.v5i = st.v34i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 769:
                        st.intValue = 769;
                        st.tmpI = ((Varargs) st.v8o).getU();
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 770:
                        st.v6i = st.tmpI;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 771:
                        st.v5i = st.v5i - st.v6i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 772:
                        st.v5i = st.v5i - st.v3i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 773:
                        st.intValue = 773;
                        st.tmpO = LuaValue.getVarargs26((LuaValue[]) st.v2o, st.v3i, st.v5i, (Varargs) st.v8o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 774:
                        st.v2o = st.tmpO;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 775:
                        st.intValue = 775;
                        if (st.v7i == 0 && st.v7o == null) {
                            st.intValue = 784;
                            continue;
                        }
                    case 776:
                        st.v11i = st.v24i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 777:
                        st.v3i = 0xffffffff;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 778:
                        st.v11i = st.v11i + st.v3i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 779:
                        st.intValue = 779;
                        if (st.v11i < 0) {
                            st.intValue = 784;
                            continue;
                        }
                    case 780:
                        st.intValue = 780;
                        st.v3o = ((Object[]) st.v7o)[st.v11i];
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 781:
                        st.intValue = 781;
                        if ((st.v3o == null && st.v3i == 0)) {
                            st.intValue = 777;
                            continue;
                        }
                    case 782:
                        st.intValue = 782;
                        ((LuaValueHelper3) st.v3o).runA();
                    case 783:
                        st.intValue = 783;
                        st.intValue = 777;
                        continue;
                    case 784:
                        st.intValue = 784;
                        if (st.v28i == 0 && st.v28o == null) {
                            st.intValue = 729;
                            continue;
                        }
                    case 785:
                        st.intValue = 785;
                        if (st.v42i != 0) {
                            st.intValue = 729;
                            continue;
                        }
                    case 786:
                        st.intValue = 786;
                        st.intValue = 728;
                        continue;
                    case 787:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 788:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 789:
                        st.intValue = 789;
                        st.v4o = ((Object[]) st.v2o)[st.v3i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                        if (true) { st.intValue = 790; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_10(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 790:
                        st.intValue = 790;
                        ((LuaClosure) st.v1o).handleLuaValue3((LuaValue) st.v4o);
                    case 791:
                        st.v4i = 0xff800000;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 792:
                        st.v4i = st.v4i & st.v14i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 793:
                        st.v6i = 8388608;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 794:
                        st.intValue = 794;
                        if ((st.v4i == st.v6i && st.v4o == st.v6o)) {
                            st.intValue = 838;
                            continue;
                        }
                    case 795:
                        st.v6i = 16777216;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 796:
                        st.intValue = 796;
                        if ((st.v4i == st.v6i && st.v4o == st.v6o)) {
                            st.intValue = 835;
                            continue;
                        }
                    case 797:
                        st.v6i = 25165824;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 798:
                        st.intValue = 798;
                        if ((st.v4i == st.v6i && st.v4o == st.v6o)) {
                            st.intValue = 828;
                            continue;
                        }
                    case 799:
                        st.v6i = 33554432;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 800:
                        st.intValue = 800;
                        if ((st.v4i == st.v6i && st.v4o == st.v6o)) {
                            st.intValue = 819;
                            continue;
                        }
                    case 801:
                        st.v4i = st.v14i >>> 23;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 802:
                        st.intValue = 802;
                        if (st.v4i <= 0) {
                            st.intValue = 809;
                            continue;
                        }
                    case 803:
                        st.v5i = st.v3i + 1;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 804:
                        st.v6i = st.v4i + 0xffffffff;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 805:
                        st.intValue = 805;
                        st.tmpO = LuaValue.getVarargs25((LuaValue[]) st.v2o, st.v5i, st.v6i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 806:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 807:
                        st.v6o = st.v5o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 808:
                        st.intValue = 808;
                        st.intValue = 817;
                        continue;
                    case 809:
                        st.v6i = st.v3i + 1;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 810:
                        st.intValue = 810;
                        st.tmpI = ((Varargs) st.v8o).getU();
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 811:
                        st.v9i = st.tmpI;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 812:
                        st.v5i = st.v5i - st.v9i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 813:
                        st.v5i = st.v5i - st.v6i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 814:
                        st.intValue = 814;
                        st.tmpO = LuaValue.getVarargs26((LuaValue[]) st.v2o, st.v6i, st.v5i, (Varargs) st.v8o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 815:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 816:
                        st.intValue = 816;
                        st.intValue = 807;
                        continue;
                    case 817:
                        st.v26i = st.v4i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 818:
                        st.intValue = 818;
                        st.intValue = 839;
                        continue;
                    case 819:
                        st.v4i = st.v3i + 1;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 820:
                        st.intValue = 820;
                        st.v4o = ((Object[]) st.v2o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 821:
                        st.v5i = st.v3i + 2;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 822:
                        st.intValue = 822;
                        st.v5o = ((Object[]) st.v2o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 823:
                        st.v6i = st.v3i + 3;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 824:
                        st.intValue = 824;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 825:
                        st.intValue = 825;
                        st.tmpO = LuaValue.getVarargs22((LuaValue) st.v4o, (LuaValue) st.v5o, (Varargs) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 826:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 827:
                        st.intValue = 827;
                        st.intValue = 839;
                        continue;
                    case 828:
                        st.v4i = st.v3i + 1;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 829:
                        st.intValue = 829;
                        st.v4o = ((Object[]) st.v2o)[st.v4i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 830:
                        st.v5i = st.v3i + 2;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 831:
                        st.intValue = 831;
                        st.v5o = ((Object[]) st.v2o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 832:
                        st.intValue = 832;
                        st.tmpO = LuaValue.getVarargs23((LuaValue) st.v4o, (Varargs) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 833:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 834:
                        st.intValue = 834;
                        st.intValue = 839;
                        continue;
                    case 835:
                        st.v4i = st.v3i + 1;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 836:
                        st.intValue = 836;
                        st.v6o = ((Object[]) st.v2o)[st.v4i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 837:
                        st.intValue = 837;
                        st.intValue = 839;
                        continue;
                    case 838:
                        st.v6o = st.v25o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 839:
                        st.intValue = 839;
                        st.v4o = null;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 840:
                        st.intValue = 840;
                        st.v5o = ((Object[]) st.v2o)[st.v3i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 841:
                        st.intValue = 841;
                        st.v4o = new TailcallVarargs((Globals) st.v13o, (LuaValue) st.v5o, (Varargs) st.v6o);
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 842:
                        st.intValue = 842;
                        if (st.v42i != 0) {
                            st.intValue = 845;
                            continue;
                        }
                    case 843:
                        st.intValue = 843;
                        st.tmpO = ((Varargs) st.v4o).getThis13();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 844:
                        st.v4o = st.tmpO;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 845:
                        st.intValue = 845;
                        if (st.v7i == 0 && st.v7o == null) {
                            st.intValue = 854;
                            continue;
                        }
                    case 846:
                        st.v11i = st.v24i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 847:
                        st.v2i = 0xffffffff;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 848:
                        st.v11i = st.v11i + st.v2i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 849:
                        st.intValue = 849;
                        if (st.v11i < 0) {
                            st.intValue = 854;
                            continue;
                        }
                    case 850:
                        st.intValue = 850;
                        st.v2o = ((Object[]) st.v7o)[st.v11i];
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 851:
                        st.intValue = 851;
                        if ((st.v2o == null && st.v2i == 0)) {
                            st.intValue = 847;
                            continue;
                        }
                    case 852:
                        st.intValue = 852;
                        ((LuaValueHelper3) st.v2o).runA();
                    case 853:
                        st.intValue = 853;
                        st.intValue = 847;
                        continue;
                    case 854:
                        st.intValue = 854;
                        if (st.v28i == 0 && st.v28o == null) {
                            st.intValue = 857;
                            continue;
                        }
                    case 855:
                        st.intValue = 855;
                        if (st.v42i != 0) {
                            st.intValue = 857;
                            continue;
                        }
                    case 856:
                        st.intValue = 856;
                        ((DebugLib) st.v28o).runL32();
                    case 857:
                        st.intValue = 857;
                        st.v2o = LuaValue.LUA_VALUE6;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 858:
                        st.intValue = 858;
                        ((LuaClosure) st.v1o).varargs6 = (Varargs) st.v2o;
                    case 859:
                        st.intValue = 859;
                        st.v2i = LuaClosure.intValue23;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 860:
                        st.v3i = 1;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 861:
                        st.v2i = st.v2i - st.v3i;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 862:
                        st.intValue = 862;
                        LuaClosure.intValue23 = st.v2i;
                    case 863:
                        st.intValue = 863;
                        st.resultO = st.v4o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    case 864:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 865:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 866:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 867:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 868:
                        st.v15o = st.v22o;
                        st.v15i = 0;
                        st.v15j = 0L;
                        st.v15d = 0.0;
                        if (true) { st.intValue = 869; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_11(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 869:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 870:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 871:
                        st.v12o = st.v33o;
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12d = 0.0;
                    case 872:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 873:
                        st.v10o = st.v29o;
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 874:
                        st.intValue = 874;
                        st.v6o = ((Object[]) st.v2o)[st.v3i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 875:
                        st.intValue = 875;
                        ((LuaClosure) st.v1o).handleLuaValue3((LuaValue) st.v6o);
                    case 876:
                        st.intValue = 876;
                        if (st.v28i == 0 && st.v28o == null) {
                            st.intValue = 894;
                            continue;
                        }
                    case 877:
                        st.intValue = 877;
                        st.v6o = ((Object[]) st.v2o)[st.v3i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 878:
                        st.intValue = 878;
                        st.tmpI = (((LuaValue) st.v6o).isF1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 879:
                        st.v6i = st.tmpI;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 880:
                        st.intValue = 880;
                        if (st.v6i != 0 || st.v6o != null) {
                            st.intValue = 894;
                            continue;
                        }
                    case 881:
                        st.v6i = 1;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 882:
                        st.intValue = 882;
                        st.intValue = 895;
                        continue;
                    case 883:
                        st.intValue = 883;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 884:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 885:
                        st.intValue = 885;
                        st.intValue = 623;
                        continue;
                    case 886:
                        st.intValue = 886;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 887:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 888:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 889:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 890:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 891:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 892:
                        st.v7o = st.v0o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 893:
                        st.intValue = 893;
                        st.intValue = 1184;
                        continue;
                    case 894:
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 895:
                        st.intValue = 895;
                        if (st.v6i == 0 && st.v6o == null) {
                            st.intValue = 955;
                            continue;
                        }
                    case 896:
                        st.intValue = 896;
                        st.v22o = ((Object[]) st.v2o)[st.v3i];
                        st.v22i = 0;
                        st.v22j = 0L;
                        st.v22d = 0.0;
                    case 897:
                        st.intValue = 897;
                        st.tmpI = (((LuaValue) st.v22o).isG1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 898:
                        st.v22i = st.tmpI;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 899:
                        st.intValue = 899;
                        if (st.v22i == 0 && st.v22o == null) {
                            st.intValue = 949;
                            continue;
                        }
                    case 900:
                        st.intValue = 900;
                        st.v22o = ((Object[]) st.v2o)[st.v3i];
                        st.v22i = 0;
                        st.v22j = 0L;
                        st.v22d = 0.0;
                    case 901:
                        st.v23i = st.v6i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 902:
                        st.intValue = 902;
                        st.tmpO = ((LuaValue) st.v22o).getThis11();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 903:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 904:
                        st.v29o = st.v10o;
                        st.v29i = 0;
                        st.v29j = 0L;
                        st.v29d = 0.0;
                    case 905:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 906:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 907:
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 908:
                        st.intValue = 908;
                        ((DebugLib) st.v13o).handleLuaFunction((LuaFunction) st.v6o, (st.v10i != 0));
                    case 909:
                        st.intValue = 909;
                        st.intValue = 960;
                        continue;
                    case 910:
                        st.intValue = 910;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 911:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 912:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 913:
                        st.v3i = st.v11i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 914:
                        st.intValue = 914;
                        st.intValue = 2308;
                        continue;
                    case 915:
                        st.intValue = 915;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 916:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 917:
                        st.intValue = 917;
                        st.intValue = 112;
                        continue;
                    case 918:
                        st.intValue = 918;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 919:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 920:
                        st.intValue = 920;
                        st.intValue = 118;
                        continue;
                    case 921:
                        st.intValue = 921;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 922:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 923:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 924:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 925:
                        st.v4i = st.v11i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 926:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 927:
                        st.intValue = 927;
                        st.intValue = 76;
                        continue;
                    case 928:
                        st.intValue = 928;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 929:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 930:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 931:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 932:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 933:
                        st.intValue = 933;
                        st.intValue = 892;
                        continue;
                    case 934:
                        st.intValue = 934;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 935:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 936:
                        st.intValue = 936;
                        st.intValue = 911;
                        continue;
                    case 937:
                        st.intValue = 937;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 938:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 939:
                        st.intValue = 939;
                        st.intValue = 916;
                        continue;
                    case 940:
                        st.intValue = 940;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 941:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 942:
                        st.intValue = 942;
                        st.intValue = 919;
                        continue;
                    case 943:
                        st.intValue = 943;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 944:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 945:
                        st.intValue = 945;
                        st.intValue = 922;
                        continue;
                    case 946:
                        st.intValue = 946;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 947:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 948:
                        st.intValue = 948;
                        st.intValue = 929;
                        continue;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_12(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 949:
                        st.v29o = st.v10o;
                        st.v29i = 0;
                        st.v29j = 0L;
                        st.v29d = 0.0;
                    case 950:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 951:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 952:
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 953:
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 954:
                        st.intValue = 954;
                        st.intValue = 961;
                        continue;
                    case 955:
                        st.v23i = st.v6i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 956:
                        st.v29o = st.v10o;
                        st.v29i = 0;
                        st.v29j = 0L;
                        st.v29d = 0.0;
                    case 957:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 958:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 959:
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 960:
                        st.v6i = st.v23i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 961:
                        st.v10i = st.v14i & 0xffffc000;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 962:
                        switch (st.v10i) {
                            case 8388608: st.intValue = 1127; continue;
                            case 8404992: st.intValue = 1120; continue;
                            case 8421376: st.intValue = 1110; continue;
                            case 16777216: st.intValue = 1093; continue;
                            case 16793600: st.intValue = 1085; continue;
                            case 16809984: st.intValue = 1073; continue;
                            case 25182208: st.intValue = 1063; continue;
                            case 25198592: st.intValue = 1049; continue;
                            case 33570816: st.intValue = 1037; continue;
                            case 33587200: st.intValue = 1018; continue;
                            default: st.intValue = 963; continue;
                        }
                    case 963:
                        st.v26i = st.v14i >>> 23;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 964:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 965:
                        st.v10i = st.v10i & 511;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 966:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 967:
                        st.intValue = 967;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 968:
                        st.intValue = 968;
                        if (st.v26i <= 0) {
                            st.intValue = 981;
                            continue;
                        }
                    case 969:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 970:
                        st.v9i = st.v3i + 1;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 971:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 972:
                        st.v11i = st.v26i + 0xffffffff;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 973:
                        st.intValue = 973;
                        st.tmpO = LuaValue.getVarargs25((LuaValue[]) st.v2o, st.v9i, st.v11i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 974:
                        st.v9o = st.tmpO;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 975:
                        st.intValue = 975;
                        st.intValue = 990;
                        continue;
                    case 976:
                        st.intValue = 976;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 977:
                        st.v7o = st.v0o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 978:
                        st.v27i = st.v10i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 979:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 980:
                        st.intValue = 980;
                        st.intValue = 1176;
                        continue;
                    case 981:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 982:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 983:
                        st.v9i = st.v3i + 1;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 984:
                        st.intValue = 984;
                        st.tmpI = ((Varargs) st.v8o).getU();
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 985:
                        st.v11i = st.tmpI;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 986:
                        st.v11i = st.v5i - st.v11i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 987:
                        st.v11i = st.v11i - st.v9i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 988:
                        st.intValue = 988;
                        st.tmpO = LuaValue.getVarargs26((LuaValue[]) st.v2o, st.v9i, st.v11i, (Varargs) st.v8o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 989:
                        st.v9o = st.tmpO;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 990:
                        st.intValue = 990;
                        st.tmpO = ((LuaValue) st.v7o).invoke((Varargs) st.v9o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 991:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 992:
                        st.intValue = 992;
                        st.tmpO = ((LuaClosure) st.v1o).getVarargs21((Varargs) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 993:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 994:
                        st.intValue = 994;
                        if (st.v10i <= 0) {
                            st.intValue = 1007;
                            continue;
                        }
                    case 995:
                        st.v8i = st.v10i + 0xffffffff;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 996:
                        st.intValue = 996;
                        ((Varargs) st.v7o).handleArraycopy3((LuaValue[]) st.v2o, st.v3i, st.v8i);
                    case 997:
                        st.v27i = st.v10i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 998:
                        st.v7o = st.v25o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 999:
                        st.v9o = st.v7o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1000:
                        st.intValue = 1000;
                        st.intValue = 1139;
                        continue;
                    case 1001:
                        st.intValue = 1001;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1002:
                        st.v8o = st.v7o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1003:
                        st.v27i = st.v10i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 1004:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1005:
                        st.v7o = st.v0o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1006:
                        st.intValue = 1006;
                        st.intValue = 1176;
                        continue;
                    case 1007:
                        st.intValue = 1007;
                        st.tmpI = ((Varargs) st.v7o).getU();
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1008:
                        st.v5i = st.tmpI;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1009:
                        st.v5i = st.v5i + st.v3i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1010:
                        st.intValue = 1010;
                        st.tmpO = ((Varargs) st.v7o).getVarargs28();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1011:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1012:
                        st.v27i = st.v10i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 1013:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1014:
                        st.intValue = 1014;
                        st.intValue = 1139;
                        continue;
                    case 1015:
                        st.intValue = 1015;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1016:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1017:
                        st.intValue = 1017;
                        st.intValue = 977;
                        continue;
                    case 1018:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1019:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1020:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1021:
                        st.intValue = 1021;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1022:
                        st.v9i = st.v3i + 1;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 1023:
                        st.intValue = 1023;
                        st.v9o = ((Object[]) st.v2o)[st.v9i];
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1024:
                        st.v10i = st.v3i + 2;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1025:
                        st.intValue = 1025;
                        st.v10o = ((Object[]) st.v2o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1026:
                        st.v11i = st.v3i + 3;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1027:
                        st.intValue = 1027;
                        st.v11o = ((Object[]) st.v2o)[st.v11i];
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11d = 0.0;
                        if (true) { st.intValue = 1028; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_13(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1028:
                        st.intValue = 1028;
                        st.tmpO = ((LuaValue) st.v7o).call((LuaValue) st.v9o, (LuaValue) st.v10o, (LuaValue) st.v11o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1029:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1030:
                        st.intValue = 1030;
                        st.tmpO = ((LuaClosure) st.v1o).getLuaValue13((LuaValue) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1031:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1032:
                        st.intValue = 1032;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1033:
                        st.intValue = 1033;
                        st.intValue = 1125;
                        continue;
                    case 1034:
                        st.intValue = 1034;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1035:
                        st.v7o = st.v0o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1036:
                        st.intValue = 1036;
                        st.intValue = 979;
                        continue;
                    case 1037:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1038:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1039:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1040:
                        st.intValue = 1040;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1041:
                        st.v9i = st.v3i + 1;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 1042:
                        st.intValue = 1042;
                        st.v9o = ((Object[]) st.v2o)[st.v9i];
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1043:
                        st.v10i = st.v3i + 2;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1044:
                        st.intValue = 1044;
                        st.v10o = ((Object[]) st.v2o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1045:
                        st.v11i = st.v3i + 3;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1046:
                        st.intValue = 1046;
                        st.v11o = ((Object[]) st.v2o)[st.v11i];
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11d = 0.0;
                    case 1047:
                        st.intValue = 1047;
                        st.tmpO = ((LuaValue) st.v7o).call((LuaValue) st.v9o, (LuaValue) st.v10o, (LuaValue) st.v11o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1048:
                        st.intValue = 1048;
                        st.intValue = 1125;
                        continue;
                    case 1049:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1050:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1051:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1052:
                        st.intValue = 1052;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1053:
                        st.v9i = st.v3i + 1;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 1054:
                        st.intValue = 1054;
                        st.v9o = ((Object[]) st.v2o)[st.v9i];
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1055:
                        st.v10i = st.v3i + 2;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1056:
                        st.intValue = 1056;
                        st.v10o = ((Object[]) st.v2o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1057:
                        st.intValue = 1057;
                        st.tmpO = ((LuaValue) st.v7o).call((LuaValue) st.v9o, (LuaValue) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1058:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1059:
                        st.intValue = 1059;
                        st.tmpO = ((LuaClosure) st.v1o).getLuaValue13((LuaValue) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1060:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1061:
                        st.intValue = 1061;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1062:
                        st.intValue = 1062;
                        st.intValue = 1125;
                        continue;
                    case 1063:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1064:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1065:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1066:
                        st.intValue = 1066;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1067:
                        st.v9i = st.v3i + 1;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 1068:
                        st.intValue = 1068;
                        st.v9o = ((Object[]) st.v2o)[st.v9i];
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1069:
                        st.v10i = st.v3i + 2;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1070:
                        st.intValue = 1070;
                        st.v10o = ((Object[]) st.v2o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1071:
                        st.intValue = 1071;
                        st.tmpO = ((LuaValue) st.v7o).call((LuaValue) st.v9o, (LuaValue) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1072:
                        st.intValue = 1072;
                        st.intValue = 1125;
                        continue;
                    case 1073:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1074:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1075:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1076:
                        st.intValue = 1076;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1077:
                        st.v9i = st.v3i + 1;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 1078:
                        st.intValue = 1078;
                        st.v9o = ((Object[]) st.v2o)[st.v9i];
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1079:
                        st.intValue = 1079;
                        st.tmpO = ((LuaValue) st.v7o).call((LuaValue) st.v9o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1080:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1081:
                        st.intValue = 1081;
                        st.tmpO = ((LuaClosure) st.v1o).getLuaValue13((LuaValue) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1082:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1083:
                        st.intValue = 1083;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1084:
                        st.intValue = 1084;
                        st.intValue = 1125;
                        continue;
                    case 1085:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1086:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1087:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1088:
                        st.intValue = 1088;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1089:
                        st.v9i = st.v3i + 1;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 1090:
                        st.intValue = 1090;
                        st.v9o = ((Object[]) st.v2o)[st.v9i];
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1091:
                        st.intValue = 1091;
                        st.tmpO = ((LuaValue) st.v7o).call((LuaValue) st.v9o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1092:
                        st.intValue = 1092;
                        st.intValue = 1125;
                        continue;
                    case 1093:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1094:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1095:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1096:
                        st.intValue = 1096;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1097:
                        st.v9i = st.v3i + 1;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 1098:
                        st.intValue = 1098;
                        st.v9o = ((Object[]) st.v2o)[st.v9i];
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1099:
                        st.intValue = 1099;
                        st.tmpO = ((LuaValue) st.v7o).invoke((Varargs) st.v9o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1100:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1101:
                        st.intValue = 1101;
                        st.tmpO = ((LuaClosure) st.v1o).getVarargs21((Varargs) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1102:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1103:
                        st.intValue = 1103;
                        st.tmpI = ((Varargs) st.v7o).getU();
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1104:
                        st.v5i = st.tmpI;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1105:
                        st.v5i = st.v5i + st.v3i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1106:
                        st.intValue = 1106;
                        st.intValue = 1013;
                        continue;
                    case 1107:
                        st.intValue = 1107;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                        if (true) { st.intValue = 1108; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_14(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1108:
                        st.v8o = st.v7o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1109:
                        st.intValue = 1109;
                        st.intValue = 1004;
                        continue;
                    case 1110:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1111:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1112:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1113:
                        st.intValue = 1113;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1114:
                        st.intValue = 1114;
                        st.tmpO = ((LuaValue) st.v7o).call();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1115:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1116:
                        st.intValue = 1116;
                        st.tmpO = ((LuaClosure) st.v1o).getLuaValue13((LuaValue) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1117:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1118:
                        st.intValue = 1118;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1119:
                        st.intValue = 1119;
                        st.intValue = 1125;
                        continue;
                    case 1120:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1121:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1122:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1123:
                        st.intValue = 1123;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1124:
                        st.intValue = 1124;
                        st.tmpO = ((LuaValue) st.v7o).call();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1125:
                        st.v7o = st.v8o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1126:
                        st.intValue = 1126;
                        st.intValue = 1013;
                        continue;
                    case 1127:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1128:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1129:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1130:
                        st.intValue = 1130;
                        st.v7o = ((Object[]) st.v2o)[st.v3i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1131:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1132:
                        st.intValue = 1132;
                        st.tmpO = ((LuaValue) st.v7o).invoke((Varargs) st.v9o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1133:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1134:
                        st.intValue = 1134;
                        st.tmpO = ((LuaClosure) st.v1o).getVarargs21((Varargs) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1135:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1136:
                        st.intValue = 1136;
                        st.tmpI = ((Varargs) st.v7o).getU();
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1137:
                        st.v5i = st.tmpI;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1138:
                        st.v5i = st.v5i + st.v3i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1139:
                        st.intValue = 1139;
                        if (st.v6i == 0 && st.v6o == null) {
                            st.intValue = 1163;
                            continue;
                        }
                    case 1140:
                        st.intValue = 1140;
                        ((DebugLib) st.v13o).runL32();
                    case 1141:
                        st.intValue = 1141;
                        st.intValue = 1163;
                        continue;
                    case 1142:
                        st.intValue = 1142;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1143:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 1144:
                        st.v3i = st.v33i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1145:
                        st.intValue = 1145;
                        st.intValue = 2308;
                        continue;
                    case 1146:
                        st.intValue = 1146;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1147:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 1148:
                        st.intValue = 1148;
                        st.intValue = 2318;
                        continue;
                    case 1149:
                        st.intValue = 1149;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1150:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 1151:
                        st.intValue = 1151;
                        st.intValue = 2323;
                        continue;
                    case 1152:
                        st.intValue = 1152;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1153:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1154:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1155:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1156:
                        st.v6i = st.v26i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1157:
                        st.v11i = st.v27i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1158:
                        st.v4i = st.v33i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 1159:
                        st.intValue = 1159;
                        st.intValue = 2339;
                        continue;
                    case 1160:
                        st.intValue = 1160;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1161:
                        st.v6o = st.v7o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1162:
                        st.intValue = 1162;
                        st.intValue = 892;
                        continue;
                    case 1163:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 1164:
                        st.v6o = st.v7o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1165:
                        st.v7o = st.v31o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1166:
                        st.v11i = st.v33i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1167:
                        st.v3i = 1;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1168:
                        st.intValue = 1168;
                        st.intValue = 2225;
                        continue;
                    case 1169:
                        st.intValue = 1169;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1170:
                        st.v8o = st.v7o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1171:
                        st.intValue = 1171;
                        st.intValue = 1005;
                        continue;
                    case 1172:
                        st.intValue = 1172;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1173:
                        st.intValue = 1173;
                        st.intValue = 1005;
                        continue;
                    case 1174:
                        st.intValue = 1174;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1175:
                        st.intValue = 1175;
                        st.intValue = 1004;
                        continue;
                    case 1176:
                        st.intValue = 1176;
                        if (st.v6i == 0 && st.v6o == null) {
                            st.intValue = 1183;
                            continue;
                        }
                    case 1177:
                        st.intValue = 1177;
                        ((DebugLib) st.v13o).runL32();
                    case 1178:
                        st.intValue = 1178;
                        st.intValue = 1183;
                        continue;
                    case 1179:
                        st.intValue = 1179;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1180:
                        st.v7o = st.v0o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1181:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1182:
                        st.intValue = 1182;
                        st.intValue = 1184;
                        continue;
                    case 1183:
                        st.intValue = 1183;
                        throw (Throwable) st.v7o;
                    case 1184:
                        st.v8o = "";
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1185:
                        st.v10i = st.v14i & 0xffffc000;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1186:
                        st.v11o = ", ";
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11d = 0.0;
                    case 1187:
                        switch (st.v10i) {
                            case 8388608: st.intValue = 1235; continue;
                            case 8404992: st.intValue = 1237; continue;
                            case 8421376: st.intValue = 1237; continue;
                            case 16777216: st.intValue = 1230; continue;
                            case 16793600: st.intValue = 1230; continue;
                            case 16809984: st.intValue = 1230; continue;
                            case 25182208: st.intValue = 1220; continue;
                            case 25198592: st.intValue = 1220; continue;
                            case 33570816: st.intValue = 1204; continue;
                            case 33587200: st.intValue = 1204; continue;
                            default: st.intValue = 1188; continue;
                        }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c0_15(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1188:
                        st.intValue = 1188;
                        if (st.v26i <= 0) {
                            st.intValue = 1194;
                            continue;
                        }
                    case 1189:
                        st.v5i = st.v3i + 1;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1190:
                        st.v6i = st.v26i + 0xffffffff;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1191:
                        st.intValue = 1191;
                        st.tmpO = LuaValue.getVarargs25((LuaValue[]) st.v2o, st.v5i, st.v6i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1192:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1193:
                        st.intValue = 1193;
                        st.intValue = 1201;
                        continue;
                    case 1194:
                        st.v8i = st.v3i + 1;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 1195:
                        st.intValue = 1195;
                        st.tmpI = ((Varargs) st.v6o).getU();
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1196:
                        st.v9i = st.tmpI;
                        st.v9j = 0L;
                        st.v9o = null;
                        st.v9d = 0.0;
                    case 1197:
                        st.v5i = st.v5i - st.v9i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1198:
                        st.v5i = st.v5i - st.v8i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1199:
                        st.intValue = 1199;
                        st.tmpO = LuaValue.getVarargs26((LuaValue[]) st.v2o, st.v8i, st.v5i, (Varargs) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.intValue = 1200;
                        return false;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static boolean lcY2_c1_0(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1200:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1201:
                        st.intValue = 1201;
                        st.tmpO = ((Varargs) st.v5o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1202:
                        st.v8o = st.tmpO;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1203:
                        st.intValue = 1203;
                        st.intValue = 1237;
                        continue;
                    case 1204:
                        st.intValue = 1204;
                        st.v5o = null;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1205:
                        st.intValue = 1205;
                        st.v5o = new StringBuilder();
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1206:
                        st.v6i = st.v3i + 1;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1207:
                        st.intValue = 1207;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1208:
                        st.intValue = 1208;
                        st.tmpO = ((StringBuilder) st.v5o).append(st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1209:
                        st.intValue = 1209;
                        st.tmpO = ((StringBuilder) st.v5o).append((String) st.v11o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1210:
                        st.v6i = st.v3i + 2;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1211:
                        st.intValue = 1211;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1212:
                        st.intValue = 1212;
                        st.tmpO = ((StringBuilder) st.v5o).append(st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1213:
                        st.intValue = 1213;
                        st.tmpO = ((StringBuilder) st.v5o).append((String) st.v11o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1214:
                        st.v6i = st.v3i + 3;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1215:
                        st.intValue = 1215;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1216:
                        st.intValue = 1216;
                        st.tmpO = ((StringBuilder) st.v5o).append(st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1217:
                        st.intValue = 1217;
                        st.tmpO = ((StringBuilder) st.v5o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1218:
                        st.v8o = st.tmpO;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1219:
                        st.intValue = 1219;
                        st.intValue = 1237;
                        continue;
                    case 1220:
                        st.intValue = 1220;
                        st.v5o = null;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1221:
                        st.intValue = 1221;
                        st.v5o = new StringBuilder();
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1222:
                        st.v6i = st.v3i + 1;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1223:
                        st.intValue = 1223;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1224:
                        st.intValue = 1224;
                        st.tmpO = ((StringBuilder) st.v5o).append(st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1225:
                        st.intValue = 1225;
                        st.tmpO = ((StringBuilder) st.v5o).append((String) st.v11o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1226:
                        st.v6i = st.v3i + 2;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1227:
                        st.intValue = 1227;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1228:
                        st.intValue = 1228;
                        st.tmpO = ((StringBuilder) st.v5o).append(st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1229:
                        st.intValue = 1229;
                        st.intValue = 1217;
                        continue;
                    case 1230:
                        st.v5i = st.v3i + 1;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1231:
                        st.intValue = 1231;
                        st.v5o = ((Object[]) st.v2o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1232:
                        st.intValue = 1232;
                        st.tmpO = ((LuaValue) st.v5o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1233:
                        st.v8o = st.tmpO;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1234:
                        st.intValue = 1234;
                        st.intValue = 1237;
                        continue;
                    case 1235:
                        st.intValue = 1235;
                        st.tmpO = ((LuaValue) st.v9o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1236:
                        st.v8o = st.tmpO;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1237:
                        st.intValue = 1237;
                        st.v5o = null;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1238:
                        st.intValue = 1238;
                        st.v6o = null;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1239:
                        st.intValue = 1239;
                        st.v6o = new StringBuilder();
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1240:
                        st.intValue = 1240;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v12o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1241:
                        st.intValue = 1241;
                        st.v9o = ((Object[]) st.v2o)[st.v3i];
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1242:
                        st.intValue = 1242;
                        st.tmpO = ((Object) st.v9o).getClass();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1243:
                        st.v9o = st.tmpO;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1244:
                        st.intValue = 1244;
                        st.tmpO = ((Class) st.v9o).getName();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1245:
                        st.v9o = st.tmpO;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1246:
                        st.intValue = 1246;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v9o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1247:
                        st.intValue = 1247;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v15o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1248:
                        st.intValue = 1248;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v8o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1249:
                        st.intValue = 1249;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1250:
                        st.intValue = 1250;
                        st.tmpO = ((StringBuilder) st.v6o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1251:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1252:
                        st.intValue = 1252;
                        st.v5o = new NullPointerException((String) st.v6o);
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1253:
                        st.intValue = 1253;
                        st.tmpO = ((Throwable) st.v5o).initCause((Throwable) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1254:
                        st.intValue = 1254;
                        throw (Throwable) st.v5o;
                    case 1255:
                        st.intValue = 1255;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1256:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1257:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1258:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1259:
                        st.intValue = 1259;
                        st.intValue = 1143;
                        continue;
                    case 1260:
                        st.intValue = 1260;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1261:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1262:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1263:
                        st.intValue = 1263;
                        st.intValue = 1147;
                        continue;
                    case 1264:
                        st.intValue = 1264;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1265:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1266:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1267:
                        st.intValue = 1267;
                        st.intValue = 1150;
                        continue;
                    case 1268:
                        st.intValue = 1268;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1269:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1270:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1271:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1272:
                        st.intValue = 1272;
                        st.intValue = 1153;
                        continue;
                    case 1273:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1274:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1275:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1276:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1277:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1278:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                        if (true) { st.intValue = 1279; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_1(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1279:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1280:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1281:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1282:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1283:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1284:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1285:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1286:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1287:
                        st.intValue = 1287;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1288:
                        st.intValue = 1288;
                        st.tmpI = (((LuaValue) st.v6o).isFlag122()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1289:
                        st.v7i = st.tmpI;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1290:
                        st.v10i = st.v14i & st.v23i;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1291:
                        st.intValue = 1291;
                        if (st.v10i == 0 && st.v10o == null) {
                            st.intValue = 1294;
                            continue;
                        }
                    case 1292:
                        st.v10i = 1;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1293:
                        st.intValue = 1293;
                        st.intValue = 1295;
                        continue;
                    case 1294:
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1295:
                        st.intValue = 1295;
                        if ((st.v7i == st.v10i && st.v7o == st.v10o)) {
                            st.intValue = 1301;
                            continue;
                        }
                    case 1296:
                        st.v11i = st.v33i + 1;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1297:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 1298:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1299:
                        st.v7o = st.v31o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1300:
                        st.intValue = 1300;
                        st.intValue = 1167;
                        continue;
                    case 1301:
                        st.intValue = 1301;
                        ((Object[]) st.v2o)[st.v3i] = st.v6o;
                    case 1302:
                        st.v34i = st.v5i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 1303:
                        st.v7o = st.v31o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1304:
                        st.intValue = 1304;
                        st.intValue = 2104;
                        continue;
                    case 1305:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1306:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1307:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1308:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1309:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1310:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1311:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1312:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1313:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1314:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1315:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1316:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1317:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1318:
                        st.intValue = 1318;
                        st.v6o = ((Object[]) st.v2o)[st.v3i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1319:
                        st.intValue = 1319;
                        st.tmpI = (((LuaValue) st.v6o).isFlag122()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1320:
                        st.v6i = st.tmpI;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1321:
                        st.v7i = st.v14i & st.v23i;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1322:
                        st.intValue = 1322;
                        if (st.v7i == 0 && st.v7o == null) {
                            st.intValue = 1325;
                            continue;
                        }
                    case 1323:
                        st.v7i = 1;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1324:
                        st.intValue = 1324;
                        st.intValue = 1326;
                        continue;
                    case 1325:
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1326:
                        st.intValue = 1326;
                        if ((st.v6i == st.v7i && st.v6o == st.v7o)) {
                            st.intValue = 1302;
                            continue;
                        }
                    case 1327:
                        st.intValue = 1327;
                        st.intValue = 1296;
                        continue;
                    case 1328:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1329:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1330:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1331:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1332:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1333:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1334:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1335:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1336:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1337:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1338:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1339:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1340:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1341:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1342:
                        st.v7i = 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1343:
                        st.intValue = 1343;
                        if (st.v6i <= st.v7i) {
                            st.intValue = 1352;
                            continue;
                        }
                    case 1344:
                        st.v7i = st.v6i & 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1345:
                        st.intValue = 1345;
                        st.v7o = ((Object[]) st.v30o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1346:
                        st.intValue = 1346;
                        st.intValue = 1353;
                        continue;
                    case 1347:
                        st.intValue = 1347;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1348:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1349:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1350:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1351:
                        st.intValue = 1351;
                        st.intValue = 1157;
                        continue;
                    case 1352:
                        st.intValue = 1352;
                        st.v7o = ((Object[]) st.v2o)[st.v6i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1353:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1354:
                        st.v11i = st.v10i & 511;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1355:
                        st.v12i = 255;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1356:
                        st.intValue = 1356;
                        if (st.v11i <= st.v12i) {
                            st.intValue = 1365;
                            continue;
                        }
                    case 1357:
                        st.v10i = st.v10i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1358:
                        st.intValue = 1358;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                        if (true) { st.intValue = 1359; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_2(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1359:
                        st.intValue = 1359;
                        st.intValue = 1366;
                        continue;
                    case 1360:
                        st.intValue = 1360;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1361:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1362:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1363:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1364:
                        st.intValue = 1364;
                        st.intValue = 1158;
                        continue;
                    case 1365:
                        st.intValue = 1365;
                        st.v10o = ((Object[]) st.v2o)[st.v11i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1366:
                        st.intValue = 1366;
                        st.tmpI = (((LuaValue) st.v7o).isXmV1((LuaValue) st.v10o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1367:
                        st.v7i = st.tmpI;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1368:
                        st.intValue = 1368;
                        if (st.v3i == 0 && st.v3o == null) {
                            st.intValue = 1371;
                            continue;
                        }
                    case 1369:
                        st.v10i = 1;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1370:
                        st.intValue = 1370;
                        st.intValue = 1372;
                        continue;
                    case 1371:
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1372:
                        st.intValue = 1372;
                        if ((st.v7i == st.v10i && st.v7o == st.v10o)) {
                            st.intValue = 1381;
                            continue;
                        }
                    case 1373:
                        st.v7i = st.v33i + 1;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1374:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 1375:
                        st.v26i = st.v6i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 1376:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1377:
                        st.v27i = st.v11i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 1378:
                        st.v3i = 1;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1379:
                        st.v11i = st.v7i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1380:
                        st.intValue = 1380;
                        st.intValue = 668;
                        continue;
                    case 1381:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 1382:
                        st.v26i = st.v6i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 1383:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1384:
                        st.v27i = st.v11i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 1385:
                        st.intValue = 1385;
                        st.intValue = 1165;
                        continue;
                    case 1386:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1387:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1388:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1389:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1390:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1391:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1392:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1393:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1394:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1395:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1396:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1397:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1398:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1399:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1400:
                        st.v7i = 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1401:
                        st.intValue = 1401;
                        if (st.v6i <= st.v7i) {
                            st.intValue = 1405;
                            continue;
                        }
                    case 1402:
                        st.v7i = st.v6i & 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1403:
                        st.intValue = 1403;
                        st.v7o = ((Object[]) st.v30o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1404:
                        st.intValue = 1404;
                        st.intValue = 1406;
                        continue;
                    case 1405:
                        st.intValue = 1405;
                        st.v7o = ((Object[]) st.v2o)[st.v6i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1406:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1407:
                        st.v11i = st.v10i & 511;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1408:
                        st.v12i = 255;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1409:
                        st.intValue = 1409;
                        if (st.v11i <= st.v12i) {
                            st.intValue = 1413;
                            continue;
                        }
                    case 1410:
                        st.v10i = st.v10i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1411:
                        st.intValue = 1411;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1412:
                        st.intValue = 1412;
                        st.intValue = 1414;
                        continue;
                    case 1413:
                        st.intValue = 1413;
                        st.v10o = ((Object[]) st.v2o)[st.v11i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1414:
                        st.intValue = 1414;
                        st.tmpI = (((LuaValue) st.v7o).isXmU1((LuaValue) st.v10o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1415:
                        st.v7i = st.tmpI;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1416:
                        st.intValue = 1416;
                        if (st.v3i == 0 && st.v3o == null) {
                            st.intValue = 1419;
                            continue;
                        }
                    case 1417:
                        st.v10i = 1;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1418:
                        st.intValue = 1418;
                        st.intValue = 1420;
                        continue;
                    case 1419:
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1420:
                        st.intValue = 1420;
                        if ((st.v7i == st.v10i && st.v7o == st.v10o)) {
                            st.intValue = 1381;
                            continue;
                        }
                    case 1421:
                        st.intValue = 1421;
                        st.intValue = 1373;
                        continue;
                    case 1422:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1423:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1424:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1425:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1426:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1427:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1428:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1429:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1430:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1431:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1432:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1433:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1434:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1435:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1436:
                        st.v7i = 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1437:
                        st.intValue = 1437;
                        if (st.v6i <= st.v7i) {
                            st.intValue = 1441;
                            continue;
                        }
                    case 1438:
                        st.v7i = st.v6i & 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                        if (true) { st.intValue = 1439; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_3(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1439:
                        st.intValue = 1439;
                        st.v7o = ((Object[]) st.v30o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1440:
                        st.intValue = 1440;
                        st.intValue = 1442;
                        continue;
                    case 1441:
                        st.intValue = 1441;
                        st.v7o = ((Object[]) st.v2o)[st.v6i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1442:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1443:
                        st.v11i = st.v10i & 511;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1444:
                        st.v12i = 255;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1445:
                        st.intValue = 1445;
                        if (st.v11i <= st.v12i) {
                            st.intValue = 1449;
                            continue;
                        }
                    case 1446:
                        st.v10i = st.v10i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1447:
                        st.intValue = 1447;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1448:
                        st.intValue = 1448;
                        st.intValue = 1450;
                        continue;
                    case 1449:
                        st.intValue = 1449;
                        st.v10o = ((Object[]) st.v2o)[st.v11i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1450:
                        st.intValue = 1450;
                        st.tmpI = (((LuaValue) st.v7o).isXmP0((LuaValue) st.v10o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1451:
                        st.v7i = st.tmpI;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1452:
                        st.intValue = 1452;
                        if (st.v3i == 0 && st.v3o == null) {
                            st.intValue = 1455;
                            continue;
                        }
                    case 1453:
                        st.v10i = 1;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1454:
                        st.intValue = 1454;
                        st.intValue = 1456;
                        continue;
                    case 1455:
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1456:
                        st.intValue = 1456;
                        if ((st.v7i == st.v10i && st.v7o == st.v10o)) {
                            st.intValue = 1381;
                            continue;
                        }
                    case 1457:
                        st.intValue = 1457;
                        st.intValue = 1373;
                        continue;
                    case 1458:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1459:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1460:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1461:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1462:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1463:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1464:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1465:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1466:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1467:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1468:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1469:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1470:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1471:
                        st.v6i = st.v14i >>> 14;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1472:
                        st.v6i = st.v6i - st.v32i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1473:
                        st.v11i = st.v33i + st.v6i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1474:
                        st.intValue = 1474;
                        if (st.v3i <= 0) {
                            st.intValue = 1297;
                            continue;
                        }
                    case 1475:
                        st.v3i = st.v3i + 0xffffffff;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1476:
                        st.intValue = 1476;
                        if ((st.v28o == null && st.v28i == 0)) {
                            st.intValue = 1297;
                            continue;
                        }
                    case 1477:
                        st.v7i = st.v24i;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1478:
                        st.v6i = 0xffffffff;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1479:
                        st.v7i = st.v7i + st.v6i;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1480:
                        st.intValue = 1480;
                        if (st.v7i < 0) {
                            st.intValue = 1499;
                            continue;
                        }
                    case 1481:
                        st.intValue = 1481;
                        st.v6o = ((Object[]) st.v28o)[st.v7i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1482:
                        st.intValue = 1482;
                        if ((st.v6o == null && st.v6i == 0)) {
                            st.intValue = 1478;
                            continue;
                        }
                    case 1483:
                        st.intValue = 1483;
                        st.v10i = ((LuaValueHelper3) st.v6o).intValue;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1484:
                        st.intValue = 1484;
                        if (st.v10i < st.v3i) {
                            st.intValue = 1478;
                            continue;
                        }
                    case 1485:
                        st.intValue = 1485;
                        ((LuaValueHelper3) st.v6o).runA();
                    case 1486:
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1487:
                        st.intValue = 1487;
                        ((Object[]) st.v28o)[st.v7i] = st.v6o;
                    case 1488:
                        st.intValue = 1488;
                        st.intValue = 1478;
                        continue;
                    case 1489:
                        st.intValue = 1489;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1490:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 1491:
                        st.intValue = 1491;
                        st.intValue = 913;
                        continue;
                    case 1492:
                        st.intValue = 1492;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1493:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1494:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1495:
                        st.v6i = st.v7i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1496:
                        st.v4i = st.v11i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 1497:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1498:
                        st.intValue = 1498;
                        st.intValue = 77;
                        continue;
                    case 1499:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 1500:
                        st.v26i = st.v7i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 1501:
                        st.intValue = 1501;
                        st.intValue = 1298;
                        continue;
                    case 1502:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1503:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1504:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1505:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1506:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1507:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1508:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1509:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1510:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1511:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1512:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1513:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1514:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1515:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1516:
                        st.v7i = st.v14i >> 14;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1517:
                        st.v7i = st.v7i & 511;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1518:
                        st.v10i = st.v6i + 1;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                        if (true) { st.intValue = 1519; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_4(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1519:
                        st.intValue = 1519;
                        if (st.v7i <= st.v10i) {
                            st.intValue = 1542;
                            continue;
                        }
                    case 1520:
                        st.intValue = 1520;
                        st.v10o = ((Object[]) st.v2o)[st.v7i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1521:
                        st.intValue = 1521;
                        st.tmpO = ((LuaValue) st.v10o).getLuaValueHelper2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1522:
                        st.v10o = st.tmpO;
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1523:
                        st.v11i = 0xffffffff;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1524:
                        st.v7i = st.v7i + st.v11i;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1525:
                        st.intValue = 1525;
                        if (st.v7i < st.v6i) {
                            st.intValue = 1534;
                            continue;
                        }
                    case 1526:
                        st.intValue = 1526;
                        st.v11o = ((Object[]) st.v2o)[st.v7i];
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11d = 0.0;
                    case 1527:
                        st.intValue = 1527;
                        st.tmpO = ((LuaBuffer) st.v10o).concatTo((LuaValue) st.v11o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1528:
                        st.intValue = 1528;
                        st.intValue = 1523;
                        continue;
                    case 1529:
                        st.intValue = 1529;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1530:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1531:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1532:
                        st.v11i = st.v7i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1533:
                        st.intValue = 1533;
                        st.intValue = 1363;
                        continue;
                    case 1534:
                        st.intValue = 1534;
                        st.tmpO = ((LuaBuffer) st.v10o).getValue();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1535:
                        st.v10o = st.tmpO;
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1536:
                        st.intValue = 1536;
                        ((Object[]) st.v2o)[st.v3i] = st.v10o;
                    case 1537:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 1538:
                        st.v26i = st.v6i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 1539:
                        st.v27i = st.v7i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 1540:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1541:
                        st.intValue = 1541;
                        st.intValue = 1165;
                        continue;
                    case 1542:
                        st.v10i = st.v7i + 0xffffffff;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1543:
                        st.intValue = 1543;
                        st.v10o = ((Object[]) st.v2o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1544:
                        st.intValue = 1544;
                        st.v11o = ((Object[]) st.v2o)[st.v7i];
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11d = 0.0;
                    case 1545:
                        st.intValue = 1545;
                        st.tmpO = ((LuaValue) st.v10o).getLuaValue26((LuaValue) st.v11o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1546:
                        st.v10o = st.tmpO;
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1547:
                        st.intValue = 1547;
                        ((Object[]) st.v2o)[st.v3i] = st.v10o;
                    case 1548:
                        st.intValue = 1548;
                        st.intValue = 1537;
                        continue;
                    case 1549:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1550:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1551:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1552:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1553:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1554:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1555:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1556:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1557:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1558:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1559:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1560:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1561:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1562:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1563:
                        st.intValue = 1563;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1564:
                        st.intValue = 1564;
                        st.tmpO = ((LuaValue) st.v6o).getCall10();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1565:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1566:
                        st.intValue = 1566;
                        ((Object[]) st.v2o)[st.v3i] = st.v6o;
                    case 1567:
                        st.intValue = 1567;
                        st.intValue = 1302;
                        continue;
                    case 1568:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1569:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1570:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1571:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1572:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1573:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1574:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1575:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1576:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1577:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1578:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1579:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1580:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1581:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1582:
                        st.intValue = 1582;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1583:
                        st.intValue = 1583;
                        st.tmpO = ((LuaValue) st.v6o).getLuaBoolean2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1584:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1585:
                        st.intValue = 1585;
                        ((Object[]) st.v2o)[st.v3i] = st.v6o;
                    case 1586:
                        st.intValue = 1586;
                        st.intValue = 1302;
                        continue;
                    case 1587:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1588:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1589:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1590:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1591:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1592:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1593:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1594:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1595:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1596:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1597:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1598:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1599:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                        if (true) { st.intValue = 1600; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_5(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1600:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1601:
                        st.intValue = 1601;
                        st.v6o = ((Object[]) st.v2o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1602:
                        st.intValue = 1602;
                        st.tmpO = ((LuaValue) st.v6o).getCall6();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1603:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1604:
                        st.intValue = 1604;
                        ((Object[]) st.v2o)[st.v3i] = st.v6o;
                    case 1605:
                        st.intValue = 1605;
                        st.intValue = 1302;
                        continue;
                    case 1606:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1607:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1608:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1609:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1610:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1611:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1612:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1613:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1614:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1615:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1616:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1617:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1618:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1619:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1620:
                        st.v7i = 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1621:
                        st.intValue = 1621;
                        if (st.v6i <= st.v7i) {
                            st.intValue = 1625;
                            continue;
                        }
                    case 1622:
                        st.v7i = st.v6i & 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1623:
                        st.intValue = 1623;
                        st.v7o = ((Object[]) st.v30o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1624:
                        st.intValue = 1624;
                        st.intValue = 1626;
                        continue;
                    case 1625:
                        st.intValue = 1625;
                        st.v7o = ((Object[]) st.v2o)[st.v6i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1626:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1627:
                        st.v11i = st.v10i & 511;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1628:
                        st.v12i = 255;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1629:
                        st.intValue = 1629;
                        if (st.v11i <= st.v12i) {
                            st.intValue = 1633;
                            continue;
                        }
                    case 1630:
                        st.v10i = st.v10i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1631:
                        st.intValue = 1631;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1632:
                        st.intValue = 1632;
                        st.intValue = 1634;
                        continue;
                    case 1633:
                        st.intValue = 1633;
                        st.v10o = ((Object[]) st.v2o)[st.v11i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1634:
                        st.intValue = 1634;
                        st.tmpO = ((LuaValue) st.v7o).getXmQ1((LuaValue) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1635:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1636:
                        st.intValue = 1636;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1637:
                        st.intValue = 1637;
                        st.intValue = 1381;
                        continue;
                    case 1638:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1639:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1640:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1641:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1642:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1643:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1644:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1645:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1646:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1647:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1648:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1649:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1650:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1651:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1652:
                        st.v7i = 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1653:
                        st.intValue = 1653;
                        if (st.v6i <= st.v7i) {
                            st.intValue = 1657;
                            continue;
                        }
                    case 1654:
                        st.v7i = st.v6i & 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1655:
                        st.intValue = 1655;
                        st.v7o = ((Object[]) st.v30o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1656:
                        st.intValue = 1656;
                        st.intValue = 1658;
                        continue;
                    case 1657:
                        st.intValue = 1657;
                        st.v7o = ((Object[]) st.v2o)[st.v6i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1658:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1659:
                        st.v11i = st.v10i & 511;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1660:
                        st.v12i = 255;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1661:
                        st.intValue = 1661;
                        if (st.v11i <= st.v12i) {
                            st.intValue = 1665;
                            continue;
                        }
                    case 1662:
                        st.v10i = st.v10i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1663:
                        st.intValue = 1663;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1664:
                        st.intValue = 1664;
                        st.intValue = 1666;
                        continue;
                    case 1665:
                        st.intValue = 1665;
                        st.v10o = ((Object[]) st.v2o)[st.v11i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1666:
                        st.intValue = 1666;
                        st.tmpO = ((LuaValue) st.v7o).getXmY1((LuaValue) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1667:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1668:
                        st.intValue = 1668;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1669:
                        st.intValue = 1669;
                        st.intValue = 1381;
                        continue;
                    case 1670:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1671:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1672:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1673:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1674:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1675:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1676:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1677:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1678:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1679:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                        if (true) { st.intValue = 1680; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_6(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1680:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1681:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1682:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1683:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1684:
                        st.v7i = 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1685:
                        st.intValue = 1685;
                        if (st.v6i <= st.v7i) {
                            st.intValue = 1689;
                            continue;
                        }
                    case 1686:
                        st.v7i = st.v6i & 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1687:
                        st.intValue = 1687;
                        st.v7o = ((Object[]) st.v30o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1688:
                        st.intValue = 1688;
                        st.intValue = 1690;
                        continue;
                    case 1689:
                        st.intValue = 1689;
                        st.v7o = ((Object[]) st.v2o)[st.v6i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1690:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1691:
                        st.v11i = st.v10i & 511;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1692:
                        st.v12i = 255;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1693:
                        st.intValue = 1693;
                        if (st.v11i <= st.v12i) {
                            st.intValue = 1697;
                            continue;
                        }
                    case 1694:
                        st.v10i = st.v10i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1695:
                        st.intValue = 1695;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1696:
                        st.intValue = 1696;
                        st.intValue = 1698;
                        continue;
                    case 1697:
                        st.intValue = 1697;
                        st.v10o = ((Object[]) st.v2o)[st.v11i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1698:
                        st.intValue = 1698;
                        st.tmpO = ((LuaValue) st.v7o).getXmO0((LuaValue) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1699:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1700:
                        st.intValue = 1700;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1701:
                        st.intValue = 1701;
                        st.intValue = 1381;
                        continue;
                    case 1702:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1703:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1704:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1705:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1706:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1707:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1708:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1709:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1710:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1711:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1712:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1713:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1714:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1715:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1716:
                        st.v7i = 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1717:
                        st.intValue = 1717;
                        if (st.v6i <= st.v7i) {
                            st.intValue = 1721;
                            continue;
                        }
                    case 1718:
                        st.v7i = st.v6i & 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1719:
                        st.intValue = 1719;
                        st.v7o = ((Object[]) st.v30o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1720:
                        st.intValue = 1720;
                        st.intValue = 1722;
                        continue;
                    case 1721:
                        st.intValue = 1721;
                        st.v7o = ((Object[]) st.v2o)[st.v6i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1722:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1723:
                        st.v11i = st.v10i & 511;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1724:
                        st.v12i = 255;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1725:
                        st.intValue = 1725;
                        if (st.v11i <= st.v12i) {
                            st.intValue = 1729;
                            continue;
                        }
                    case 1726:
                        st.v10i = st.v10i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1727:
                        st.intValue = 1727;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1728:
                        st.intValue = 1728;
                        st.intValue = 1730;
                        continue;
                    case 1729:
                        st.intValue = 1729;
                        st.v10o = ((Object[]) st.v2o)[st.v11i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1730:
                        st.intValue = 1730;
                        st.tmpO = ((LuaValue) st.v7o).getXmZ1((LuaValue) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1731:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1732:
                        st.intValue = 1732;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1733:
                        st.intValue = 1733;
                        st.intValue = 1381;
                        continue;
                    case 1734:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1735:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1736:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1737:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1738:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1739:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1740:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1741:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1742:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1743:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1744:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1745:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1746:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1747:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1748:
                        st.v7i = 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1749:
                        st.intValue = 1749;
                        if (st.v6i <= st.v7i) {
                            st.intValue = 1753;
                            continue;
                        }
                    case 1750:
                        st.v7i = st.v6i & 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1751:
                        st.intValue = 1751;
                        st.v7o = ((Object[]) st.v30o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1752:
                        st.intValue = 1752;
                        st.intValue = 1754;
                        continue;
                    case 1753:
                        st.intValue = 1753;
                        st.v7o = ((Object[]) st.v2o)[st.v6i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1754:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1755:
                        st.v11i = st.v10i & 511;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1756:
                        st.v12i = 255;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1757:
                        st.intValue = 1757;
                        if (st.v11i <= st.v12i) {
                            st.intValue = 1761;
                            continue;
                        }
                    case 1758:
                        st.v10i = st.v10i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                        if (true) { st.intValue = 1759; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_7(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1759:
                        st.intValue = 1759;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1760:
                        st.intValue = 1760;
                        st.intValue = 1762;
                        continue;
                    case 1761:
                        st.intValue = 1761;
                        st.v10o = ((Object[]) st.v2o)[st.v11i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1762:
                        st.intValue = 1762;
                        st.tmpO = ((LuaValue) st.v7o).getXmR2((LuaValue) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1763:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1764:
                        st.intValue = 1764;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1765:
                        st.intValue = 1765;
                        st.intValue = 1381;
                        continue;
                    case 1766:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1767:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1768:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1769:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1770:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1771:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1772:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1773:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1774:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1775:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1776:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1777:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1778:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1779:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1780:
                        st.v7i = 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1781:
                        st.intValue = 1781;
                        if (st.v6i <= st.v7i) {
                            st.intValue = 1785;
                            continue;
                        }
                    case 1782:
                        st.v7i = st.v6i & 255;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1783:
                        st.intValue = 1783;
                        st.v7o = ((Object[]) st.v30o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1784:
                        st.intValue = 1784;
                        st.intValue = 1786;
                        continue;
                    case 1785:
                        st.intValue = 1785;
                        st.v7o = ((Object[]) st.v2o)[st.v6i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1786:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1787:
                        st.v11i = st.v10i & 511;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1788:
                        st.v12i = 255;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1789:
                        st.intValue = 1789;
                        if (st.v11i <= st.v12i) {
                            st.intValue = 1793;
                            continue;
                        }
                    case 1790:
                        st.v10i = st.v10i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1791:
                        st.intValue = 1791;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1792:
                        st.intValue = 1792;
                        st.intValue = 1794;
                        continue;
                    case 1793:
                        st.intValue = 1793;
                        st.v10o = ((Object[]) st.v2o)[st.v11i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1794:
                        st.intValue = 1794;
                        st.tmpO = ((LuaValue) st.v7o).getXmJ0((LuaValue) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1795:
                        st.v7o = st.tmpO;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1796:
                        st.intValue = 1796;
                        ((Object[]) st.v2o)[st.v3i] = st.v7o;
                    case 1797:
                        st.intValue = 1797;
                        st.intValue = 1381;
                        continue;
                    case 1798:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1799:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1800:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1801:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1802:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1803:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1804:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1805:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1806:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1807:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1808:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1809:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1810:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1811:
                        st.v6i = st.v3i + 1;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1812:
                        st.v7i = st.v14i >>> 23;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1813:
                        st.intValue = 1813;
                        st.v7o = ((Object[]) st.v2o)[st.v7i];
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1814:
                        st.intValue = 1814;
                        ((Object[]) st.v2o)[st.v6i] = st.v7o;
                    case 1815:
                        st.v6i = st.v14i >> 14;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1816:
                        st.v10i = st.v6i & 511;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1817:
                        st.v11i = 255;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1818:
                        st.intValue = 1818;
                        if (st.v10i <= st.v11i) {
                            st.intValue = 1829;
                            continue;
                        }
                    case 1819:
                        st.v6i = st.v6i & 255;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1820:
                        st.intValue = 1820;
                        st.v6o = ((Object[]) st.v30o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1821:
                        st.intValue = 1821;
                        st.intValue = 1830;
                        continue;
                    case 1822:
                        st.intValue = 1822;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1823:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1824:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1825:
                        st.v11i = st.v10i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1826:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1827:
                        st.v6i = st.v26i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1828:
                        st.intValue = 1828;
                        st.intValue = 1158;
                        continue;
                    case 1829:
                        st.intValue = 1829;
                        st.v6o = ((Object[]) st.v2o)[st.v10i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1830:
                        st.intValue = 1830;
                        st.tmpO = ((LuaValue) st.v7o).getXmU0((LuaValue) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1831:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1832:
                        st.intValue = 1832;
                        ((Object[]) st.v2o)[st.v3i] = st.v6o;
                    case 1833:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 1834:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1835:
                        st.v27i = st.v10i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 1836:
                        st.intValue = 1836;
                        st.intValue = 1165;
                        continue;
                    case 1837:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1838:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1839:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                        if (true) { st.intValue = 1840; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_8(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1840:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1841:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1842:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1843:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1844:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1845:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1846:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1847:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1848:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1849:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1850:
                        st.intValue = 1850;
                        st.v6o = null;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1851:
                        st.v7i = st.v14i >>> 23;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1852:
                        st.v10i = st.v14i >> 14;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1853:
                        st.v10i = st.v10i & 511;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1854:
                        st.intValue = 1854;
                        st.v6o = new LuaTable(st.v7i, st.v10i);
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1855:
                        st.intValue = 1855;
                        ((Object[]) st.v2o)[st.v3i] = st.v6o;
                    case 1856:
                        st.intValue = 1856;
                        st.intValue = 1302;
                        continue;
                    case 1857:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1858:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1859:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1860:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1861:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1862:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1863:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1864:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1865:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1866:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1867:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1868:
                        st.v31o = st.v10o;
                        st.v31i = 0;
                        st.v31j = 0L;
                        st.v31d = 0.0;
                    case 1869:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1870:
                        st.intValue = 1870;
                        st.v6o = ((Object[]) st.v2o)[st.v3i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1871:
                        st.v7i = st.v14i >>> 23;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 1872:
                        st.v10i = 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1873:
                        st.intValue = 1873;
                        if (st.v7i <= st.v10i) {
                            st.intValue = 1882;
                            continue;
                        }
                    case 1874:
                        st.v10i = st.v7i & 255;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1875:
                        st.intValue = 1875;
                        st.v10o = ((Object[]) st.v30o)[st.v10i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1876:
                        st.intValue = 1876;
                        st.intValue = 1883;
                        continue;
                    case 1877:
                        st.intValue = 1877;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1878:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1879:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1880:
                        st.v6i = st.v7i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1881:
                        st.intValue = 1881;
                        st.intValue = 1350;
                        continue;
                    case 1882:
                        st.intValue = 1882;
                        st.v10o = ((Object[]) st.v2o)[st.v7i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1883:
                        st.v11i = st.v14i >> 14;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1884:
                        st.v12i = st.v11i & 511;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1885:
                        st.v15i = 255;
                        st.v15j = 0L;
                        st.v15o = null;
                        st.v15d = 0.0;
                    case 1886:
                        st.intValue = 1886;
                        if (st.v12i <= st.v15i) {
                            st.intValue = 1896;
                            continue;
                        }
                    case 1887:
                        st.v11i = st.v11i & 255;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1888:
                        st.intValue = 1888;
                        st.v11o = ((Object[]) st.v30o)[st.v11i];
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11d = 0.0;
                    case 1889:
                        st.intValue = 1889;
                        st.intValue = 1897;
                        continue;
                    case 1890:
                        st.intValue = 1890;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1891:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1892:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1893:
                        st.v6i = st.v7i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1894:
                        st.v11i = st.v12i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1895:
                        st.intValue = 1895;
                        st.intValue = 1363;
                        continue;
                    case 1896:
                        st.intValue = 1896;
                        st.v11o = ((Object[]) st.v2o)[st.v12i];
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11d = 0.0;
                    case 1897:
                        st.intValue = 1897;
                        ((LuaValue) st.v6o).handleXmJ2((LuaValue) st.v10o, (LuaValue) st.v11o);
                    case 1898:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 1899:
                        st.v26i = st.v7i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 1900:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1901:
                        st.v27i = st.v12i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 1902:
                        st.intValue = 1902;
                        st.intValue = 1165;
                        continue;
                    case 1903:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1904:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1905:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1906:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1907:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1908:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1909:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1910:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1911:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1912:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1913:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1914:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1915:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1916:
                        st.intValue = 1916;
                        st.v6i = Array.getLength(st.v7o);
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1917:
                        st.v10i = st.v14i >>> 23;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1918:
                        st.intValue = 1918;
                        if (st.v10i >= st.v6i) {
                            st.intValue = 1924;
                            continue;
                        }
                    case 1919:
                        st.intValue = 1919;
                        st.v6o = ((Object[]) st.v7o)[st.v10i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                        if (true) { st.intValue = 1920; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_9(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 1920:
                        st.intValue = 1920;
                        st.v10o = ((Object[]) st.v2o)[st.v3i];
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 1921:
                        st.intValue = 1921;
                        ((LuaValueHelper3) st.v6o).handleLuaValue((LuaValue) st.v10o);
                    case 1922:
                        st.v34i = st.v5i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 1923:
                        st.intValue = 1923;
                        st.intValue = 2104;
                        continue;
                    case 1924:
                        st.v5i = 4;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1925:
                        st.intValue = 1925;
                        st.tmpO = LuaClosure.getLuaValueException2(st.v5i, st.v10i, st.v6i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1926:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1927:
                        st.intValue = 1927;
                        throw (Throwable) st.v5o;
                    case 1928:
                        st.v5i = st.v4i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1929:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1930:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1931:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1932:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1933:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1934:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1935:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1936:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1937:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1938:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1939:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1940:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1941:
                        st.intValue = 1941;
                        st.v6i = Array.getLength(st.v7o);
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1942:
                        st.intValue = 1942;
                        if (st.v3i >= st.v6i) {
                            st.intValue = 1982;
                            continue;
                        }
                    case 1943:
                        st.intValue = 1943;
                        st.v6o = ((Object[]) st.v7o)[st.v3i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1944:
                        st.intValue = 1944;
                        st.tmpO = ((LuaValueHelper3) st.v6o).getLuaValue();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1945:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1946:
                        st.v10i = st.v14i >>> 23;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 1947:
                        st.v11i = 255;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1948:
                        st.intValue = 1948;
                        if (st.v10i <= st.v11i) {
                            st.intValue = 1957;
                            continue;
                        }
                    case 1949:
                        st.v11i = st.v10i & 255;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1950:
                        st.intValue = 1950;
                        st.v11o = ((Object[]) st.v30o)[st.v11i];
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11d = 0.0;
                    case 1951:
                        st.intValue = 1951;
                        st.intValue = 1958;
                        continue;
                    case 1952:
                        st.intValue = 1952;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1953:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1954:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1955:
                        st.v6i = st.v10i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1956:
                        st.intValue = 1956;
                        st.intValue = 1350;
                        continue;
                    case 1957:
                        st.intValue = 1957;
                        st.v11o = ((Object[]) st.v2o)[st.v10i];
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11d = 0.0;
                    case 1958:
                        st.v12i = st.v14i >> 14;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 1959:
                        st.v15i = st.v12i & 511;
                        st.v15j = 0L;
                        st.v15o = null;
                        st.v15d = 0.0;
                    case 1960:
                        st.v34i = st.v5i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 1961:
                        st.v5i = 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1962:
                        st.intValue = 1962;
                        if (st.v15i <= st.v5i) {
                            st.intValue = 1973;
                            continue;
                        }
                    case 1963:
                        st.v5i = st.v12i & 255;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1964:
                        st.intValue = 1964;
                        st.v5o = ((Object[]) st.v30o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1965:
                        st.intValue = 1965;
                        st.intValue = 1974;
                        continue;
                    case 1966:
                        st.intValue = 1966;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 1967:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1968:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 1969:
                        st.v6i = st.v10i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 1970:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 1971:
                        st.v11i = st.v15i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1972:
                        st.intValue = 1972;
                        st.intValue = 1158;
                        continue;
                    case 1973:
                        st.intValue = 1973;
                        st.v5o = ((Object[]) st.v2o)[st.v15i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1974:
                        st.intValue = 1974;
                        ((LuaValue) st.v6o).handleXmJ2((LuaValue) st.v11o, (LuaValue) st.v5o);
                    case 1975:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 1976:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 1977:
                        st.v26i = st.v10i;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 1978:
                        st.v27i = st.v15i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 1979:
                        st.v11i = st.v33i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 1980:
                        st.v5i = st.v34i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1981:
                        st.intValue = 1981;
                        st.intValue = 1167;
                        continue;
                    case 1982:
                        st.v5i = 3;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 1983:
                        st.intValue = 1983;
                        st.tmpO = LuaClosure.getLuaValueException2(st.v5i, st.v3i, st.v6i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 1984:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 1985:
                        st.intValue = 1985;
                        throw (Throwable) st.v5o;
                    case 1986:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 1987:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 1988:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 1989:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 1990:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 1991:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 1992:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 1993:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 1994:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 1995:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 1996:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 1997:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 1998:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 1999:
                        st.v5i = st.v14i >>> 23;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2000:
                        st.intValue = 2000;
                        st.v5o = ((Object[]) st.v2o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                        if (true) { st.intValue = 2001; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_10(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 2001:
                        st.v6i = st.v14i >> 14;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2002:
                        st.v10i = st.v6i & 511;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 2003:
                        st.v11i = 255;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2004:
                        st.intValue = 2004;
                        if (st.v10i <= st.v11i) {
                            st.intValue = 2008;
                            continue;
                        }
                    case 2005:
                        st.v6i = st.v6i & 255;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2006:
                        st.intValue = 2006;
                        st.v6o = ((Object[]) st.v30o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2007:
                        st.intValue = 2007;
                        st.intValue = 2009;
                        continue;
                    case 2008:
                        st.intValue = 2008;
                        st.v6o = ((Object[]) st.v2o)[st.v10i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2009:
                        st.intValue = 2009;
                        st.tmpO = ((LuaValue) st.v5o).getXmU0((LuaValue) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2010:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2011:
                        st.intValue = 2011;
                        ((Object[]) st.v2o)[st.v3i] = st.v5o;
                    case 2012:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 2013:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2014:
                        st.v27i = st.v10i;
                        st.v27j = 0L;
                        st.v27o = null;
                        st.v27d = 0.0;
                    case 2015:
                        st.intValue = 2015;
                        st.intValue = 1979;
                        continue;
                    case 2016:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 2017:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 2018:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2019:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 2020:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 2021:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 2022:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2023:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2024:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2025:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2026:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 2027:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2028:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2029:
                        st.intValue = 2029;
                        st.v5i = Array.getLength(st.v7o);
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2030:
                        st.v10i = st.v14i >>> 23;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 2031:
                        st.intValue = 2031;
                        if (st.v10i >= st.v5i) {
                            st.intValue = 2047;
                            continue;
                        }
                    case 2032:
                        st.intValue = 2032;
                        st.v5o = ((Object[]) st.v7o)[st.v10i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2033:
                        st.intValue = 2033;
                        st.tmpO = ((LuaValueHelper3) st.v5o).getLuaValue();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2034:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2035:
                        st.v6i = st.v14i >> 14;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2036:
                        st.v10i = st.v6i & 511;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 2037:
                        st.v11i = 255;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2038:
                        st.intValue = 2038;
                        if (st.v10i <= st.v11i) {
                            st.intValue = 2042;
                            continue;
                        }
                    case 2039:
                        st.v6i = st.v6i & 255;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2040:
                        st.intValue = 2040;
                        st.v6o = ((Object[]) st.v30o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2041:
                        st.intValue = 2041;
                        st.intValue = 2043;
                        continue;
                    case 2042:
                        st.intValue = 2042;
                        st.v6o = ((Object[]) st.v2o)[st.v10i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2043:
                        st.intValue = 2043;
                        st.tmpO = ((LuaValue) st.v5o).getXmU0((LuaValue) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2044:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2045:
                        st.intValue = 2045;
                        ((Object[]) st.v2o)[st.v3i] = st.v5o;
                    case 2046:
                        st.intValue = 2046;
                        st.intValue = 2012;
                        continue;
                    case 2047:
                        st.intValue = 2047;
                        st.tmpO = LuaClosure.getLuaValueException2(st.v6i, st.v10i, st.v5i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2048:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2049:
                        st.intValue = 2049;
                        throw (Throwable) st.v5o;
                    case 2050:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 2051:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 2052:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2053:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 2054:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 2055:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 2056:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2057:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2058:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2059:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2060:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 2061:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2062:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2063:
                        st.intValue = 2063;
                        st.v5i = Array.getLength(st.v7o);
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2064:
                        st.v6i = st.v14i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2065:
                        st.intValue = 2065;
                        if (st.v6i >= st.v5i) {
                            st.intValue = 2071;
                            continue;
                        }
                    case 2066:
                        st.intValue = 2066;
                        st.v5o = ((Object[]) st.v7o)[st.v6i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2067:
                        st.intValue = 2067;
                        st.tmpO = ((LuaValueHelper3) st.v5o).getLuaValue();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2068:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2069:
                        st.intValue = 2069;
                        ((Object[]) st.v2o)[st.v3i] = st.v5o;
                    case 2070:
                        st.intValue = 2070;
                        st.intValue = 2104;
                        continue;
                    case 2071:
                        st.v7i = 1;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 2072:
                        st.intValue = 2072;
                        st.tmpO = LuaClosure.getLuaValueException2(st.v7i, st.v6i, st.v5i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2073:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2074:
                        st.intValue = 2074;
                        throw (Throwable) st.v5o;
                    case 2075:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 2076:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 2077:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2078:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 2079:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 2080:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 2081:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                        if (true) { st.intValue = 2082; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_11(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 2082:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2083:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2084:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2085:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 2086:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2087:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2088:
                        st.v5i = st.v14i >>> 23;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2089:
                        st.v26i = st.v5i + 0xffffffff;
                        st.v26j = 0L;
                        st.v26o = null;
                        st.v26d = 0.0;
                    case 2090:
                        st.intValue = 2090;
                        if (st.v5i < 0) {
                            st.intValue = 2104;
                            continue;
                        }
                    case 2091:
                        st.v5i = st.v3i + 1;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2092:
                        st.intValue = 2092;
                        ((Object[]) st.v2o)[st.v3i] = st.v16o;
                    case 2093:
                        st.v3i = st.v5i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2094:
                        st.v5i = st.v26i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2095:
                        st.intValue = 2095;
                        st.intValue = 2089;
                        continue;
                    case 2096:
                        st.intValue = 2096;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2097:
                        st.v22i = st.v5i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 2098:
                        st.v3i = st.v14i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2099:
                        st.v6i = st.v26i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2100:
                        st.v11i = st.v27i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2101:
                        st.v4i = st.v33i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 2102:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2103:
                        st.intValue = 2103;
                        st.intValue = 2339;
                        continue;
                    case 2104:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 2105:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2106:
                        st.intValue = 2106;
                        st.intValue = 1979;
                        continue;
                    case 2107:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 2108:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 2109:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2110:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 2111:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 2112:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 2113:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2114:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2115:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2116:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2117:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 2118:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2119:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2120:
                        st.v5i = st.v14i >>> 23;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2121:
                        st.intValue = 2121;
                        if (st.v5i == 0 && st.v5o == null) {
                            st.intValue = 2124;
                            continue;
                        }
                    case 2122:
                        st.v5o = st.v17o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2123:
                        st.intValue = 2123;
                        st.intValue = 2125;
                        continue;
                    case 2124:
                        st.v5o = st.v18o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2125:
                        st.intValue = 2125;
                        ((Object[]) st.v2o)[st.v3i] = st.v5o;
                    case 2126:
                        st.v5i = st.v14i & st.v23i;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2127:
                        st.intValue = 2127;
                        if (st.v5i == 0 && st.v5o == null) {
                            st.intValue = 2104;
                            continue;
                        }
                    case 2128:
                        st.v11i = st.v33i + 1;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2129:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 2130:
                        st.v6o = st.v8o;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2131:
                        st.intValue = 2131;
                        st.intValue = 1980;
                        continue;
                    case 2132:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 2133:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 2134:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2135:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 2136:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 2137:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 2138:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2139:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2140:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2141:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2142:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 2143:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2144:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2145:
                        st.v11i = st.v33i + 1;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2146:
                        st.intValue = 2146;
                        st.v5i = ((int[]) st.v35o)[st.v11i];
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2147:
                        st.v6i = st.v5i & 63;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2148:
                        st.v10i = 39;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 2149:
                        st.intValue = 2149;
                        if ((st.v6i == st.v10i && st.v6o == st.v10o)) {
                            st.intValue = 2181;
                            continue;
                        }
                    case 2150:
                        st.intValue = 2150;
                        st.v7o = null;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2151:
                        st.intValue = 2151;
                        st.v8o = null;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2152:
                        st.intValue = 2152;
                        st.v8o = new StringBuilder();
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2153:
                        st.v9o = "EXTRAARG expected after LOADKX, got ";
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2154:
                        st.intValue = 2154;
                        st.tmpO = ((StringBuilder) st.v8o).append((String) st.v9o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2155:
                        st.intValue = 2155;
                        st.v9o = LuaStringHelper2.STRING_ARRAY3;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2156:
                        st.intValue = 2156;
                        st.v10i = Array.getLength(st.v9o);
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 2157:
                        st.v12i = 1;
                        st.v12j = 0L;
                        st.v12o = null;
                        st.v12d = 0.0;
                    case 2158:
                        st.v10i = st.v10i - st.v12i;
                        st.v10j = 0L;
                        st.v10o = null;
                        st.v10d = 0.0;
                    case 2159:
                        st.intValue = 2159;
                        if (st.v6i >= st.v10i) {
                            st.intValue = 2169;
                            continue;
                        }
                    case 2160:
                        st.intValue = 2160;
                        st.v6o = ((Object[]) st.v9o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2161:
                        st.intValue = 2161;
                        st.intValue = 2176;
                        continue;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_12(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 2162:
                        st.intValue = 2162;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2163:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 2164:
                        st.v3i = st.v5i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2165:
                        st.v4i = st.v11i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 2166:
                        st.v6i = st.v26i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2167:
                        st.v11i = st.v27i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2168:
                        st.intValue = 2168;
                        st.intValue = 2102;
                        continue;
                    case 2169:
                        st.intValue = 2169;
                        st.v9o = null;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2170:
                        st.intValue = 2170;
                        st.v9o = new StringBuilder();
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2171:
                        st.v10o = "UNKNOWN_OP_";
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 2172:
                        st.intValue = 2172;
                        st.tmpO = ((StringBuilder) st.v9o).append((String) st.v10o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2173:
                        st.intValue = 2173;
                        st.tmpO = ((StringBuilder) st.v9o).append(st.v6i);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2174:
                        st.intValue = 2174;
                        st.tmpO = ((StringBuilder) st.v9o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2175:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2176:
                        st.intValue = 2176;
                        st.tmpO = ((StringBuilder) st.v8o).append((String) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2177:
                        st.intValue = 2177;
                        st.tmpO = ((StringBuilder) st.v8o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2178:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2179:
                        st.intValue = 2179;
                        st.v7o = new LuaValueException((String) st.v6o);
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2180:
                        st.intValue = 2180;
                        throw (Throwable) st.v7o;
                    case 2181:
                        st.v6i = st.v5i >>> 6;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2182:
                        st.intValue = 2182;
                        st.v6o = ((Object[]) st.v30o)[st.v6i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2183:
                        st.intValue = 2183;
                        ((Object[]) st.v2o)[st.v3i] = st.v6o;
                    case 2184:
                        st.v23i = st.v3i;
                        st.v23j = 0L;
                        st.v23o = null;
                        st.v23d = 0.0;
                    case 2185:
                        st.v14i = st.v5i;
                        st.v14j = 0L;
                        st.v14o = null;
                        st.v14d = 0.0;
                    case 2186:
                        st.intValue = 2186;
                        st.intValue = 2130;
                        continue;
                    case 2187:
                        st.intValue = 2187;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2188:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2189:
                        st.v22i = st.v3i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 2190:
                        st.intValue = 2190;
                        st.intValue = 925;
                        continue;
                    case 2191:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 2192:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 2193:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2194:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 2195:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 2196:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 2197:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2198:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2199:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2200:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2201:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 2202:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2203:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2204:
                        st.v5i = st.v14i >>> 14;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2205:
                        st.intValue = 2205;
                        st.v5o = ((Object[]) st.v30o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2206:
                        st.intValue = 2206;
                        ((Object[]) st.v2o)[st.v3i] = st.v5o;
                    case 2207:
                        st.intValue = 2207;
                        st.intValue = 2104;
                        continue;
                    case 2208:
                        st.v34i = st.v4i;
                        st.v34j = 0L;
                        st.v34o = null;
                        st.v34d = 0.0;
                    case 2209:
                        st.v35o = st.v8o;
                        st.v35i = 0;
                        st.v35j = 0L;
                        st.v35d = 0.0;
                    case 2210:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2211:
                        st.v36o = st.v12o;
                        st.v36i = 0;
                        st.v36j = 0L;
                        st.v36d = 0.0;
                    case 2212:
                        st.v19o = st.v13o;
                        st.v19i = 0;
                        st.v19j = 0L;
                        st.v19d = 0.0;
                    case 2213:
                        st.v37o = st.v15o;
                        st.v37i = 0;
                        st.v37j = 0L;
                        st.v37d = 0.0;
                    case 2214:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2215:
                        st.v4o = st.v30o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2216:
                        st.v8o = st.v31o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2217:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2218:
                        st.v30o = st.v9o;
                        st.v30i = 0;
                        st.v30j = 0L;
                        st.v30d = 0.0;
                    case 2219:
                        st.v7o = st.v10o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2220:
                        st.v9o = st.v25o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2221:
                        st.v5i = st.v14i >>> 23;
                        st.v5j = 0L;
                        st.v5o = null;
                        st.v5d = 0.0;
                    case 2222:
                        st.intValue = 2222;
                        st.v5o = ((Object[]) st.v2o)[st.v5i];
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2223:
                        st.intValue = 2223;
                        ((Object[]) st.v2o)[st.v3i] = st.v5o;
                    case 2224:
                        st.intValue = 2224;
                        st.intValue = 2104;
                        continue;
                    case 2225:
                        st.v11i = st.v11i + st.v3i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2226:
                        st.v10o = st.v7o;
                        st.v10i = 0;
                        st.v10j = 0L;
                        st.v10d = 0.0;
                    case 2227:
                        st.v25o = st.v9o;
                        st.v25i = 0;
                        st.v25j = 0L;
                        st.v25d = 0.0;
                    case 2228:
                        st.v22i = st.v14i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 2229:
                        st.v7o = st.v28o;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2230:
                        st.v3o = st.v29o;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2231:
                        st.v9o = st.v30o;
                        st.v9i = 0;
                        st.v9j = 0L;
                        st.v9d = 0.0;
                    case 2232:
                        st.v8o = st.v35o;
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8d = 0.0;
                    case 2233:
                        st.v12o = st.v36o;
                        st.v12i = 0;
                        st.v12j = 0L;
                        st.v12d = 0.0;
                    case 2234:
                        st.v15o = st.v37o;
                        st.v15i = 0;
                        st.v15j = 0L;
                        st.v15d = 0.0;
                    case 2235:
                        st.v14o = st.v13o;
                        st.v14i = 0;
                        st.v14j = 0L;
                        st.v14d = 0.0;
                    case 2236:
                        st.v13o = st.v19o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2237:
                        st.v38i = st.v5i;
                        st.v38j = 0L;
                        st.v38o = null;
                        st.v38d = 0.0;
                    case 2238:
                        st.v5o = st.v4o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2239:
                        st.v4i = st.v38i;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 2240:
                        st.intValue = 2240;
                        st.intValue = 46;
                        continue;
                    case 2241:
                        st.intValue = 2241;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2242:
                        st.v4o = st.v5o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                        if (true) { st.intValue = 2243; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_13(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 2243:
                        st.intValue = 2243;
                        st.intValue = 1265;
                        continue;
                    case 2244:
                        st.intValue = 2244;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2245:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2246:
                        st.v13o = st.v28o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2247:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2248:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2249:
                        st.v3i = st.v22i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2250:
                        st.v22i = st.v23i;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 2251:
                        st.intValue = 2251;
                        st.intValue = 1156;
                        continue;
                    case 2252:
                        st.intValue = 2252;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2253:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2254:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2255:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2256:
                        st.intValue = 2256;
                        st.intValue = 1143;
                        continue;
                    case 2257:
                        st.intValue = 2257;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2258:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2259:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2260:
                        st.intValue = 2260;
                        st.intValue = 1147;
                        continue;
                    case 2261:
                        st.intValue = 2261;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2262:
                        st.v4o = st.v5o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2263:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2264:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2265:
                        st.intValue = 2265;
                        st.intValue = 1150;
                        continue;
                    case 2266:
                        st.intValue = 2266;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2267:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2268:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2269:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2270:
                        st.intValue = 2270;
                        st.intValue = 2248;
                        continue;
                    case 2271:
                        st.v4o = st.v5o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2272:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2273:
                        st.v33i = st.v11i;
                        st.v33j = 0L;
                        st.v33o = null;
                        st.v33d = 0.0;
                    case 2274:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2275:
                        st.intValue = 2275;
                        st.v3o = null;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2276:
                        st.v5o = "Script thread interrupted";
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2277:
                        st.intValue = 2277;
                        st.v3o = new InterruptedException((String) st.v5o);
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2278:
                        st.intValue = 2278;
                        throw (Throwable) st.v3o;
                    case 2279:
                        st.intValue = 2279;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2280:
                        st.intValue = 2280;
                        st.intValue = 2248;
                        continue;
                    case 2281:
                        st.intValue = 2281;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2282:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2283:
                        st.v24i = st.v11i;
                        st.v24j = 0L;
                        st.v24o = null;
                        st.v24d = 0.0;
                    case 2284:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2285:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2286:
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2287:
                        st.intValue = 2287;
                        st.intValue = 2308;
                        continue;
                    case 2288:
                        st.intValue = 2288;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2289:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2290:
                        st.v24i = st.v11i;
                        st.v24j = 0L;
                        st.v24o = null;
                        st.v24d = 0.0;
                    case 2291:
                        st.intValue = 2291;
                        st.intValue = 2259;
                        continue;
                    case 2292:
                        st.intValue = 2292;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2293:
                        st.v4o = st.v5o;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2294:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2295:
                        st.v24i = st.v11i;
                        st.v24j = 0L;
                        st.v24o = null;
                        st.v24d = 0.0;
                    case 2296:
                        st.intValue = 2296;
                        st.intValue = 2264;
                        continue;
                    case 2297:
                        st.intValue = 2297;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2298:
                        st.v28o = st.v7o;
                        st.v28i = 0;
                        st.v28j = 0L;
                        st.v28d = 0.0;
                    case 2299:
                        st.v24i = st.v11i;
                        st.v24j = 0L;
                        st.v24o = null;
                        st.v24d = 0.0;
                    case 2300:
                        st.v13o = st.v14o;
                        st.v13i = 0;
                        st.v13j = 0L;
                        st.v13d = 0.0;
                    case 2301:
                        st.v5o = st.v0o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2302:
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2303:
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 2304:
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2305:
                        st.v11i = 0;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2306:
                        st.v22i = 0;
                        st.v22j = 0L;
                        st.v22o = null;
                        st.v22d = 0.0;
                    case 2307:
                        st.intValue = 2307;
                        st.intValue = 2339;
                        continue;
                    case 2308:
                        st.intValue = 2308;
                        st.v4o = null;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2309:
                        st.intValue = 2309;
                        st.v4o = new LuaValueException2((Throwable) st.v2o);
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2310:
                        st.intValue = 2310;
                        st.v2o = ((LuaClosure) st.v1o).globals9;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2311:
                        st.intValue = 2311;
                        st.v5o = ((LuaClosure) st.v1o).hVar3;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2312:
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2313:
                        st.intValue = 2313;
                        LuaClosure.handleMessage((Globals) st.v2o, (LuaValueException) st.v4o, (LuaStringHelper4) st.v5o, st.v3i, (String) st.v6o);
                    case 2314:
                        st.intValue = 2314;
                        throw (Throwable) st.v4o;
                    case 2315:
                        st.intValue = 2315;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2316:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2317:
                        st.intValue = 2317;
                        st.intValue = 2500;
                        continue;
                    case 2318:
                        st.v3o = "Interrupted closure";
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2319:
                        st.intValue = 2319;
                        st.tmpI = WriteHelper.getS((String) st.v3o, (Throwable) st.v2o);
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2320:
                        st.intValue = 2320;
                        st.v3o = null;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2321:
                        st.intValue = 2321;
                        st.v3o = new LuaValueException((Throwable) st.v2o);
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2322:
                        st.intValue = 2322;
                        throw (Throwable) st.v3o;
                    case 2323:
                        st.intValue = 2323;
                        st.tmpO = ((Throwable) st.v2o).getMessage();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        if (true) { st.intValue = 2324; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_14(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 2324:
                        st.v3o = st.tmpO;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2325:
                        st.intValue = 2325;
                        st.v5o = null;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2326:
                        st.intValue = 2326;
                        if ((st.v3o != null || st.v3i != 0)) {
                            st.intValue = 2329;
                            continue;
                        }
                    case 2327:
                        st.v3o = "stack overflow";
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2328:
                        st.intValue = 2328;
                        st.intValue = 2337;
                        continue;
                    case 2329:
                        st.intValue = 2329;
                        st.v6o = null;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2330:
                        st.intValue = 2330;
                        st.v6o = new StringBuilder();
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2331:
                        st.v7o = "stack overflow (";
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2332:
                        st.intValue = 2332;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v7o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2333:
                        st.intValue = 2333;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v3o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2334:
                        st.intValue = 2334;
                        st.tmpO = ((StringBuilder) st.v6o).append((String) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2335:
                        st.intValue = 2335;
                        st.tmpO = ((StringBuilder) st.v6o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2336:
                        st.v3o = st.tmpO;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2337:
                        st.intValue = 2337;
                        st.v5o = new LuaValueException3_2((String) st.v3o, (Throwable) st.v2o);
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2338:
                        st.intValue = 2338;
                        throw (Throwable) st.v5o;
                    case 2339:
                        st.intValue = 2339;
                        st.v7o = ((LuaValueException) st.v5o).text5;
                        st.v7i = 0;
                        st.v7j = 0L;
                        st.v7d = 0.0;
                    case 2340:
                        st.intValue = 2340;
                        if ((st.v7o != null || st.v7i != 0)) {
                            st.intValue = 2463;
                            continue;
                        }
                    case 2341:
                        st.v7i = st.v3i & 63;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 2342:
                        switch (st.v7i) {
                            case 5: st.intValue = 2425; continue;
                            case 6: st.intValue = 2425; continue;
                            case 7: st.intValue = 2423; continue;
                            case 8: st.intValue = 2421; continue;
                            case 9: st.intValue = 2425; continue;
                            case 10: st.intValue = 2419; continue;
                            case 11: st.intValue = 2343; continue;
                            case 12: st.intValue = 2423; continue;
                            case 13: st.intValue = 2401; continue;
                            case 14: st.intValue = 2401; continue;
                            case 15: st.intValue = 2401; continue;
                            case 16: st.intValue = 2401; continue;
                            case 17: st.intValue = 2401; continue;
                            case 18: st.intValue = 2401; continue;
                            case 19: st.intValue = 2423; continue;
                            case 20: st.intValue = 2423; continue;
                            case 21: st.intValue = 2423; continue;
                            case 22: st.intValue = 2372; continue;
                            case 23: st.intValue = 2343; continue;
                            case 24: st.intValue = 2343; continue;
                            case 25: st.intValue = 2358; continue;
                            case 26: st.intValue = 2358; continue;
                            case 27: st.intValue = 2419; continue;
                            case 28: st.intValue = 2423; continue;
                            case 29: st.intValue = 2419; continue;
                            case 30: st.intValue = 2419; continue;
                            case 31: st.intValue = 2343; continue;
                            case 32: st.intValue = 2343; continue;
                            case 33: st.intValue = 2343; continue;
                            case 34: st.intValue = 2419; continue;
                            case 35: st.intValue = 2343; continue;
                            case 36: st.intValue = 2419; continue;
                            case 37: st.intValue = 2343; continue;
                            case 38: st.intValue = 2343; continue;
                            case 39: st.intValue = 2343; continue;
                            case 40: st.intValue = 2401; continue;
                            case 41: st.intValue = 2423; continue;
                            case 42: st.intValue = 2344; continue;
                            case 43: st.intValue = 2344; continue;
                            case 44: st.intValue = 2344; continue;
                            case 45: st.intValue = 2344; continue;
                            case 46: st.intValue = 2344; continue;
                            default: st.intValue = 2343; continue;
                        }
                    case 2343:
                        st.intValue = 2343;
                        st.intValue = 2416;
                        continue;
                    case 2344:
                        st.v3i = 255;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2345:
                        st.intValue = 2345;
                        if (st.v6i > st.v3i) {
                            st.intValue = 2352;
                            continue;
                        }
                    case 2346:
                        st.intValue = 2346;
                        st.v3o = ((Object[]) st.v2o)[st.v6i];
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2347:
                        st.intValue = 2347;
                        st.tmpI = (((LuaValue) st.v3o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2348:
                        st.v3i = st.tmpI;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2349:
                        st.intValue = 2349;
                        if (st.v3i != 0 || st.v3o != null) {
                            st.intValue = 2351;
                            continue;
                        }
                    case 2350:
                        st.intValue = 2350;
                        st.intValue = 2407;
                        continue;
                    case 2351:
                        st.v3i = 255;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2352:
                        st.intValue = 2352;
                        if (st.v11i > st.v3i) {
                            st.intValue = 2416;
                            continue;
                        }
                    case 2353:
                        st.intValue = 2353;
                        st.v2o = ((Object[]) st.v2o)[st.v11i];
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2354:
                        st.intValue = 2354;
                        st.tmpI = (((LuaValue) st.v2o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2355:
                        st.v2i = st.tmpI;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 2356:
                        st.intValue = 2356;
                        if (st.v2i != 0 || st.v2o != null) {
                            st.intValue = 2416;
                            continue;
                        }
                    case 2357:
                        st.intValue = 2357;
                        st.intValue = 2414;
                        continue;
                    case 2358:
                        st.v3i = 255;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2359:
                        st.intValue = 2359;
                        if (st.v6i > st.v3i) {
                            st.intValue = 2366;
                            continue;
                        }
                    case 2360:
                        st.intValue = 2360;
                        st.v3o = ((Object[]) st.v2o)[st.v6i];
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2361:
                        st.intValue = 2361;
                        st.tmpI = (((LuaValue) st.v3o).isN1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2362:
                        st.v3i = st.tmpI;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2363:
                        st.intValue = 2363;
                        if (st.v3i != 0 || st.v3o != null) {
                            st.intValue = 2365;
                            continue;
                        }
                    case 2364:
                        st.intValue = 2364;
                        st.intValue = 2407;
                        continue;
                    case 2365:
                        st.v3i = 255;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2366:
                        st.intValue = 2366;
                        if (st.v11i > st.v3i) {
                            st.intValue = 2416;
                            continue;
                        }
                    case 2367:
                        st.intValue = 2367;
                        st.v2o = ((Object[]) st.v2o)[st.v11i];
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2368:
                        st.intValue = 2368;
                        st.tmpI = (((LuaValue) st.v2o).isN1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2369:
                        st.v2i = st.tmpI;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 2370:
                        st.intValue = 2370;
                        if (st.v2i != 0 || st.v2o != null) {
                            st.intValue = 2416;
                            continue;
                        }
                    case 2371:
                        st.intValue = 2371;
                        st.intValue = 2414;
                        continue;
                    case 2372:
                        st.v6i = st.v3i >>> 23;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2373:
                        st.v3i = st.v3i >> 14;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2374:
                        st.v3i = st.v3i & 511;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2375:
                        st.v7i = 1;
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 2376:
                        st.v6i = st.v6i + st.v7i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2377:
                        st.intValue = 2377;
                        if (st.v3i <= st.v6i) {
                            st.intValue = 2390;
                            continue;
                        }
                    case 2378:
                        st.intValue = 2378;
                        st.v6o = ((Object[]) st.v2o)[st.v11i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2379:
                        st.intValue = 2379;
                        st.tmpI = (((LuaValue) st.v6o).isN1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2380:
                        st.v6i = st.tmpI;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2381:
                        st.intValue = 2381;
                        if (st.v6i != 0 || st.v6o != null) {
                            st.intValue = 2383;
                            continue;
                        }
                    case 2382:
                        st.intValue = 2382;
                        st.intValue = 2414;
                        continue;
                    case 2383:
                        st.intValue = 2383;
                        st.v2o = ((Object[]) st.v2o)[st.v3i];
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2384:
                        st.intValue = 2384;
                        st.tmpI = (((LuaValue) st.v2o).isN1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2385:
                        st.v2i = st.tmpI;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 2386:
                        st.intValue = 2386;
                        if (st.v2i != 0 || st.v2o != null) {
                            st.intValue = 2416;
                            continue;
                        }
                    case 2387:
                        st.v6i = st.v3i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2388:
                        st.v3i = 0xffffffff;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2389:
                        st.intValue = 2389;
                        st.intValue = 2427;
                        continue;
                    case 2390:
                        st.v3i = st.v11i + 0xffffffff;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2391:
                        st.intValue = 2391;
                        st.v6o = ((Object[]) st.v2o)[st.v3i];
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2392:
                        st.intValue = 2392;
                        st.tmpI = (((LuaValue) st.v6o).isN1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                        if (true) { st.intValue = 2393; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c1_15(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 2393:
                        st.v6i = st.tmpI;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2394:
                        st.intValue = 2394;
                        if (st.v6i != 0 || st.v6o != null) {
                            st.intValue = 2396;
                            continue;
                        }
                    case 2395:
                        st.intValue = 2395;
                        st.intValue = 2387;
                        continue;
                    case 2396:
                        st.intValue = 2396;
                        st.v2o = ((Object[]) st.v2o)[st.v11i];
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2397:
                        st.intValue = 2397;
                        st.tmpI = (((LuaValue) st.v2o).isN1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2398:
                        st.v2i = st.tmpI;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 2399:
                        st.intValue = 2399;
                        if (st.v2i != 0 || st.v2o != null) {
                            st.intValue = 2416;
                            continue;
                        }
                        st.intValue = 2400;
                        return false;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static boolean lcY2_c2_0(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 2400:
                        st.intValue = 2400;
                        st.intValue = 2414;
                        continue;
                    case 2401:
                        st.v3i = 255;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2402:
                        st.intValue = 2402;
                        if (st.v6i > st.v3i) {
                            st.intValue = 2409;
                            continue;
                        }
                    case 2403:
                        st.intValue = 2403;
                        st.v3o = ((Object[]) st.v2o)[st.v6i];
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2404:
                        st.intValue = 2404;
                        st.tmpI = (((LuaValue) st.v3o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2405:
                        st.v3i = st.tmpI;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2406:
                        st.intValue = 2406;
                        if (st.v3i != 0 || st.v3o != null) {
                            st.intValue = 2408;
                            continue;
                        }
                    case 2407:
                        st.intValue = 2407;
                        st.intValue = 2388;
                        continue;
                    case 2408:
                        st.v3i = 255;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2409:
                        st.intValue = 2409;
                        if (st.v11i > st.v3i) {
                            st.intValue = 2416;
                            continue;
                        }
                    case 2410:
                        st.intValue = 2410;
                        st.v2o = ((Object[]) st.v2o)[st.v11i];
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2411:
                        st.intValue = 2411;
                        st.tmpI = (((LuaValue) st.v2o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2412:
                        st.v2i = st.tmpI;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 2413:
                        st.intValue = 2413;
                        if (st.v2i != 0 || st.v2o != null) {
                            st.intValue = 2416;
                            continue;
                        }
                    case 2414:
                        st.v6i = st.v11i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2415:
                        st.intValue = 2415;
                        st.intValue = 2388;
                        continue;
                    case 2416:
                        st.v3i = 0xffffffff;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2417:
                        st.v6i = 0xffffffff;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2418:
                        st.intValue = 2418;
                        st.intValue = 2427;
                        continue;
                    case 2419:
                        st.v6i = st.v22i;
                        st.v6j = 0L;
                        st.v6o = null;
                        st.v6d = 0.0;
                    case 2420:
                        st.intValue = 2420;
                        st.intValue = 2388;
                        continue;
                    case 2421:
                        st.v3i = st.v22i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2422:
                        st.intValue = 2422;
                        st.intValue = 2417;
                        continue;
                    case 2423:
                        st.v3i = st.v3i >>> 23;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2424:
                        st.intValue = 2424;
                        st.intValue = 2387;
                        continue;
                    case 2425:
                        st.v3i = st.v3i >>> 23;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2426:
                        st.intValue = 2426;
                        st.intValue = 2417;
                        continue;
                    case 2427:
                        st.intValue = 2427;
                        if (st.v3i < 0) {
                            st.intValue = 2446;
                            continue;
                        }
                    case 2428:
                        st.intValue = 2428;
                        st.v2o = null;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2429:
                        st.intValue = 2429;
                        st.v2o = new StringBuilder();
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2430:
                        st.v6o = "upvalue '";
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2431:
                        st.intValue = 2431;
                        st.tmpO = ((StringBuilder) st.v2o).append((String) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2432:
                        st.intValue = 2432;
                        st.v6o = ((LuaClosure) st.v1o).hVar3;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2433:
                        st.intValue = 2433;
                        st.v6o = ((LuaStringHelper4) st.v6o).luaStringHelper2Array;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2434:
                        st.intValue = 2434;
                        st.v7i = Array.getLength(st.v6o);
                        st.v7j = 0L;
                        st.v7o = null;
                        st.v7d = 0.0;
                    case 2435:
                        st.intValue = 2435;
                        if (st.v3i >= st.v7i) {
                            st.intValue = 2439;
                            continue;
                        }
                    case 2436:
                        st.intValue = 2436;
                        st.v3o = ((Object[]) st.v6o)[st.v3i];
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2437:
                        st.intValue = 2437;
                        st.v3o = ((UpvalueDescriptor) st.v3o).luaString2;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2438:
                        st.intValue = 2438;
                        st.intValue = 2440;
                        continue;
                    case 2439:
                        st.v3o = "?";
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2440:
                        st.intValue = 2440;
                        st.tmpO = ((StringBuilder) st.v2o).append(st.v3o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2441:
                        st.v3o = "'";
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2442:
                        st.intValue = 2442;
                        st.tmpO = ((StringBuilder) st.v2o).append((String) st.v3o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2443:
                        st.intValue = 2443;
                        st.tmpO = ((StringBuilder) st.v2o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2444:
                        st.v2o = st.tmpO;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2445:
                        st.intValue = 2445;
                        st.intValue = 2449;
                        continue;
                    case 2446:
                        st.intValue = 2446;
                        st.v2o = ((LuaClosure) st.v1o).hVar3;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2447:
                        st.intValue = 2447;
                        st.tmpO = DebugLib.getF3(st.v4i, st.v6i, (LuaStringHelper4) st.v2o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2448:
                        st.v2o = st.tmpO;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2449:
                        st.intValue = 2449;
                        if ((st.v2o == null && st.v2i == 0)) {
                            st.intValue = 2460;
                            continue;
                        }
                    case 2450:
                        st.v3o = "method ";
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2451:
                        st.intValue = 2451;
                        st.tmpI = (((String) st.v2o).startsWith((String) st.v3o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2452:
                        st.v3i = st.tmpI;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2453:
                        st.intValue = 2453;
                        if (st.v3i == 0 && st.v3o == null) {
                            st.intValue = 2460;
                            continue;
                        }
                    case 2454:
                        st.v3i = (st.v5o instanceof LuaFunctionException) ? 1 : 0;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2455:
                        st.intValue = 2455;
                        if (st.v3i == 0 && st.v3o == null) {
                            st.intValue = 2460;
                            continue;
                        }
                    case 2456:
                        st.intValue = 2456;
                        st.v3o = null;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2457:
                        st.intValue = 2457;
                        st.v5o = (LuaFunctionException) st.v5o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2458:
                        st.intValue = 2458;
                        st.v3o = new LuaFunctionException((LuaFunctionException) st.v5o);
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2459:
                        st.v5o = st.v3o;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 2460:
                        st.intValue = 2460;
                        st.v3o = ((LuaClosure) st.v1o).globals9;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2461:
                        st.intValue = 2461;
                        st.v6o = ((LuaClosure) st.v1o).hVar3;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2462:
                        st.intValue = 2462;
                        LuaClosure.handleMessage((Globals) st.v3o, (LuaValueException) st.v5o, (LuaStringHelper4) st.v6o, st.v4i, (String) st.v2o);
                    case 2463:
                        st.v2i = (st.v5o instanceof LuaValueException3_2) ? 1 : 0;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 2464:
                        st.intValue = 2464;
                        if (st.v2i == 0 && st.v2o == null) {
                            st.intValue = 2499;
                            continue;
                        }
                    case 2465:
                        st.intValue = 2465;
                        st.v2i = LuaClosure.intValue23;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 2466:
                        st.v3i = 1;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2467:
                        st.intValue = 2467;
                        if ((st.v2i != st.v3i || st.v2o != st.v3o)) {
                            st.intValue = 2499;
                            continue;
                        }
                    case 2468:
                        st.intValue = 2468;
                        st.tmpO = ((LuaValueException) st.v5o).getCause();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2469:
                        st.v2o = st.tmpO;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2470:
                        st.intValue = 2470;
                        if ((st.v2o == null && st.v2i == 0)) {
                            st.intValue = 2499;
                            continue;
                        }
                    case 2471:
                        st.intValue = 2471;
                        st.tmpO = ((Throwable) st.v2o).getMessage();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2472:
                        st.v3o = st.tmpO;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2473:
                        st.intValue = 2473;
                        st.v4o = null;
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2474:
                        st.intValue = 2474;
                        st.v4o = new StringBuilder();
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2475:
                        st.v6o = "Stack overflow 1: ";
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 2476:
                        st.intValue = 2476;
                        st.tmpO = ((StringBuilder) st.v4o).append((String) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        if (true) { st.intValue = 2477; return false; }
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }
    private static boolean lcY2_c2_1(lcY2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 2477:
                        st.intValue = 2477;
                        st.tmpO = ((StringBuilder) st.v4o).append((String) st.v3o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2478:
                        st.intValue = 2478;
                        st.tmpO = ((StringBuilder) st.v4o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2479:
                        st.v3o = st.tmpO;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2480:
                        st.intValue = 2480;
                        st.tmpI = WriteHelper.getP((String) st.v3o);
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2481:
                        st.v3o = "Stack overflow 2";
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2482:
                        st.intValue = 2482;
                        st.tmpI = WriteHelper.getS((String) st.v3o, (Throwable) st.v2o);
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2483:
                        st.intValue = 2483;
                        st.intValue = 2499;
                        continue;
                    case 2484:
                        st.intValue = 2484;
                        st.v0o = st.throwable;
                        st.v0i = 0;
                        st.v0j = 0L;
                        st.v0d = 0.0;
                    case 2485:
                        st.v2o = st.v0o;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2486:
                        st.v3o = "Stack overflow 3";
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2487:
                        st.intValue = 2487;
                        st.tmpI = WriteHelper.getS((String) st.v3o, (Throwable) st.v2o);
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2488:
                        st.intValue = 2488;
                        st.intValue = 2499;
                        continue;
                    case 2489:
                        st.intValue = 2489;
                        st.v3o = null;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2490:
                        st.intValue = 2490;
                        st.v3o = new StringBuilder();
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2491:
                        st.v4o = "Stack overflow 4: ";
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2492:
                        st.intValue = 2492;
                        st.tmpO = ((StringBuilder) st.v3o).append((String) st.v4o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2493:
                        st.intValue = 2493;
                        st.tmpO = ((Throwable) st.v2o).getMessage();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2494:
                        st.v2o = st.tmpO;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2495:
                        st.intValue = 2495;
                        st.tmpO = ((StringBuilder) st.v3o).append((String) st.v2o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2496:
                        st.intValue = 2496;
                        st.tmpO = ((StringBuilder) st.v3o).toString();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 2497:
                        st.v2o = st.tmpO;
                        st.v2i = 0;
                        st.v2j = 0L;
                        st.v2d = 0.0;
                    case 2498:
                        st.intValue = 2498;
                        st.tmpI = WriteHelper.getP((String) st.v2o);
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 2499:
                        st.intValue = 2499;
                        throw (Throwable) st.v5o;
                    case 2500:
                        st.intValue = 2500;
                        if ((st.v28o == null && st.v28i == 0)) {
                            st.intValue = 2509;
                            continue;
                        }
                    case 2501:
                        st.v11i = st.v24i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2502:
                        st.v3i = 0xffffffff;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2503:
                        st.v11i = st.v11i + st.v3i;
                        st.v11j = 0L;
                        st.v11o = null;
                        st.v11d = 0.0;
                    case 2504:
                        st.intValue = 2504;
                        if (st.v11i < 0) {
                            st.intValue = 2509;
                            continue;
                        }
                    case 2505:
                        st.intValue = 2505;
                        st.v4o = ((Object[]) st.v28o)[st.v11i];
                        st.v4i = 0;
                        st.v4j = 0L;
                        st.v4d = 0.0;
                    case 2506:
                        st.intValue = 2506;
                        if ((st.v4o == null && st.v4i == 0)) {
                            st.intValue = 2503;
                            continue;
                        }
                    case 2507:
                        st.intValue = 2507;
                        ((LuaValueHelper3) st.v4o).runA();
                    case 2508:
                        st.intValue = 2508;
                        st.intValue = 2503;
                        continue;
                    case 2509:
                        st.intValue = 2509;
                        if ((st.v13o == null && st.v13i == 0)) {
                            st.intValue = 2512;
                            continue;
                        }
                    case 2510:
                        st.intValue = 2510;
                        if (st.v42i != 0) {
                            st.intValue = 2512;
                            continue;
                        }
                    case 2511:
                        st.intValue = 2511;
                        ((DebugLib) st.v13o).runL32();
                    case 2512:
                        st.intValue = 2512;
                        st.v3o = LuaValue.LUA_VALUE6;
                        st.v3i = 0;
                        st.v3j = 0L;
                        st.v3d = 0.0;
                    case 2513:
                        st.intValue = 2513;
                        ((LuaClosure) st.v1o).varargs6 = (Varargs) st.v3o;
                    case 2514:
                        st.intValue = 2514;
                        st.v3i = LuaClosure.intValue23;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2515:
                        st.v4i = 1;
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 2516:
                        st.v3i = st.v3i - st.v4i;
                        st.v3j = 0L;
                        st.v3o = null;
                        st.v3d = 0.0;
                    case 2517:
                        st.intValue = 2517;
                        LuaClosure.intValue23 = st.v3i;
                    case 2518:
                        st.intValue = 2518;
                        throw (Throwable) st.v2o;
                    case 2519:
                        st.intValue = 2519;
                        st.intValue = 2520;
                        return false;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = lcY2_handler(st.intValue, e);
            if (h < 0) {
                lcY2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] lcY2_ctypes = {
        LuaValueException.class, StackOverflowError.class, InterruptedException.class, NullPointerException.class
    };
    private static final int[] lcY2_handlers = {
        26, 38, 2297, 0, 26, 38, 2292, 1, 26, 38, 2288, 2, 26, 38, 2281, -1, 46, 48, 2266, 0, 46, 48, 2261, 1, 46, 48, 2257, 2, 46, 48, 2252, -1, 50, 51, 69, 0, 50, 51, 63, 1, 50, 51, 58, 2, 50, 51, 52, -1, 79, 80, 2266, 0, 79, 80, 2261, 1, 79, 80, 2257, 2, 79, 80, 2252, -1, 81, 82, 2244, 0, 81, 82, 2241, 1, 81, 82, 1260, 2, 81, 82, 1255, -1, 99, 140, 120, 0, 99, 140, 114, 1, 99, 140, 109, 2, 99, 140, 103, -1, 144, 145, 146, 0, 144, 145, 114, 1, 144, 145, 109, 2, 144, 145, 103, -1, 155, 156, 197, 0, 155, 156, 114, 1, 155, 156, 109, 2, 155, 156, 103, -1, 164, 181, 166, 0, 164, 181, 114, 1, 164, 181, 109, 2, 164, 181, 103, -1, 214, 215, 216, 0, 214, 215, 114, 1, 214, 215, 109, 2, 214, 215, 103, -1, 223, 224, 248, 0, 223, 224, 114, 1, 223, 224, 109, 2, 223, 224, 103, -1, 230, 245, 232, 0, 230, 245, 114, 1, 230, 245, 109, 2, 230, 245, 103, -1, 257, 258, 216, 0, 257, 258, 114, 1, 257, 258, 109, 2, 257, 258, 103, -1, 259, 260, 248, 0, 259, 260, 114, 1, 259, 260, 109, 2, 259, 260, 103, -1, 266, 272, 232, 0, 266, 272, 114, 1, 266, 272, 109, 2, 266, 272, 103, -1, 279, 280, 216, 0, 279, 280, 114, 1, 279, 280, 109, 2, 279, 280, 103, -1, 281, 282, 248, 0, 281, 282, 114, 1, 281, 282, 109, 2, 281, 282, 103, -1, 288, 294, 232, 0, 288, 294, 114, 1, 288, 294, 109, 2, 288, 294, 103, -1, 301, 302, 216, 0, 301, 302, 114, 1, 301, 302, 109, 2, 301, 302, 103, -1, 303, 304, 248, 0, 303, 304, 114, 1, 303, 304, 109, 2, 303, 304, 103, -1, 310, 316, 232, 0, 310, 316, 114, 1, 310, 316, 109, 2, 310, 316, 103, -1, 320, 324, 120, 0, 320, 324, 114, 1, 320, 324, 109, 2, 320, 324, 103, -1, 342, 343, 216, 0, 342, 343, 114, 1, 342, 343, 109, 2, 342, 343, 103, -1, 344, 345, 248, 0, 344, 345, 114, 1, 344, 345, 109, 2, 344, 345, 103, -1, 351, 357, 232, 0, 351, 357, 114, 1, 351, 357, 109, 2, 351, 357, 103, -1, 358, 362, 120, 0, 358, 362, 114, 1, 358, 362, 109, 2, 358, 362, 103, -1, 366, 387, 216, 0, 366, 387, 114, 1, 366, 387, 109, 2, 366, 387, 103, -1, 398, 427, 120, 0, 398, 427, 114, 1, 398, 427, 109, 2, 398, 427, 103, -1, 436, 437, 439, 0, 436, 437, 114, 1, 436, 437, 109, 2, 436, 437, 103, -1, 449, 450, 521, 0, 449, 450, 114, 1, 449, 450, 109, 2, 449, 450, 495, -1, 455, 457, 498, 0, 455, 457, 114, 1, 455, 457, 109, 2, 455, 457, 495, -1, 464, 512, 474, 0, 464, 512, 114, 1, 464, 512, 109, 2, 464, 512, 470, -1, 533, 539, 120, 0, 533, 539, 114, 1, 533, 539, 109, 2, 533, 539, 103, -1, 555, 557, 120, 0, 555, 557, 625, 1, 555, 557, 109, 2, 555, 557, 103, -1, 557, 568, 591, 3, 557, 568, 120, 0, 557, 568, 114, 1, 557, 568, 109, 2, 557, 568, 103, -1, 574, 577, 120, 0, 574, 577, 114, 1, 574, 577, 109, 2, 574, 577, 103, -1, 593, 613, 120, 0, 593, 613, 625, 1, 593, 613, 109, 2, 593, 613, 103, -1, 614, 620, 120, 0, 614, 620, 620, 1, 614, 620, 109, 2, 614, 620, 103, -1, 634, 643, 120, 0, 634, 643, 670, 1, 634, 643, 109, 2, 634, 643, 103, -1, 645, 700, 120, 0, 645, 700, 114, 1, 645, 700, 109, 2, 645, 700, 103, -1, 715, 717, 216, 0, 715, 717, 114, 1, 715, 717, 109, 2, 715, 717, 103, -1, 736, 737, 216, 0, 736, 737, 114, 1, 736, 737, 109, 2, 736, 737, 103, -1, 769, 775, 216, 0, 769, 775, 114, 1, 769, 775, 109, 2, 769, 775, 103, -1, 789, 791, 120, 0, 789, 791, 114, 1, 789, 791, 109, 2, 789, 791, 103, -1, 805, 816, 216, 0, 805, 816, 114, 1, 805, 816, 109, 2, 805, 816, 103, -1, 820, 845, 120, 0, 820, 845, 114, 1, 820, 845, 109, 2, 820, 845, 103, -1, 874, 876, 1268, 0, 874, 876, 1264, 1, 874, 876, 1260, 2, 874, 876, 1255, -1, 877, 880, 886, 3, 877, 880, 120, 0, 877, 880, 883, 1, 877, 880, 109, 2, 877, 880, 103, -1, 896, 904, 946, 3, 896, 904, 943, 0, 896, 904, 940, 1, 896, 904, 937, 2, 896, 904, 934, -1, 908, 909, 928, 3, 908, 909, 921, 0, 908, 909, 918, 1, 908, 909, 915, 2, 908, 909, 910, -1, 967, 968, 1015, -1, 973, 994, 976, -1, 996, 1012, 1001, -1, 1021, 1103, 1034, -1, 1103, 1105, 1107, -1, 1113, 1125, 1034, -1, 1130, 1131, 1174, -1, 1132, 1136, 1172, -1, 1136, 1138, 1169, -1, 1140, 1141, 1160, 3, 1140, 1141, 1152, 0, 1140, 1141, 1149, 1, 1140, 1141, 1146, 2, 1140, 1141, 1142, -1, 1177, 1184, 1179, 3, 1177, 1184, 1152, 0, 1177, 1184, 1149, 1, 1177, 1184, 1146, 2, 1177, 1184, 1142, -1, 1184, 1185, 1152, 0, 1184, 1185, 1149, 1, 1184, 1185, 1146, 2, 1184, 1185, 1142, -1, 1191, 1321, 1152, 0, 1191, 1321, 1149, 1, 1191, 1321, 1146, 2, 1191, 1321, 1142, -1, 1345, 1353, 1347, 0, 1345, 1353, 1149, 1, 1345, 1353, 1146, 2, 1345, 1353, 1142, -1, 1358, 1368, 1360, 0, 1358, 1368, 1149, 1, 1358, 1368, 1146, 2, 1358, 1368, 1142, -1, 1403, 1406, 1347, 0, 1403, 1406, 1149, 1, 1403, 1406, 1146, 2, 1403, 1406, 1142, -1, 1411, 1416, 1360, 0, 1411, 1416, 1149, 1, 1411, 1416, 1146, 2, 1411, 1416, 1142, -1, 1439, 1442, 1347, 0, 1439, 1442, 1149, 1, 1439, 1442, 1146, 2, 1439, 1442, 1142, -1, 1447, 1452, 1360, 0, 1447, 1452, 1149, 1, 1447, 1452, 1146, 2, 1447, 1452, 1142, -1, 1481, 1488, 1492, 0, 1481, 1488, 1149, 1, 1481, 1488, 1146, 2, 1481, 1488, 1489, -1, 1520, 1548, 1529, 0, 1520, 1548, 1149, 1, 1520, 1548, 1146, 2, 1520, 1548, 1142, -1, 1563, 1605, 1152, 0, 1563, 1605, 1149, 1, 1563, 1605, 1146, 2, 1563, 1605, 1142, -1, 1623, 1626, 1347, 0, 1623, 1626, 1149, 1, 1623, 1626, 1146, 2, 1623, 1626, 1142, -1, 1631, 1637, 1360, 0, 1631, 1637, 1149, 1, 1631, 1637, 1146, 2, 1631, 1637, 1142, -1, 1655, 1658, 1347, 0, 1655, 1658, 1149, 1, 1655, 1658, 1146, 2, 1655, 1658, 1142, -1, 1663, 1669, 1360, 0, 1663, 1669, 1149, 1, 1663, 1669, 1146, 2, 1663, 1669, 1142, -1, 1687, 1690, 1347, 0, 1687, 1690, 1149, 1, 1687, 1690, 1146, 2, 1687, 1690, 1142, -1, 1695, 1701, 1360, 0, 1695, 1701, 1149, 1, 1695, 1701, 1146, 2, 1695, 1701, 1142, -1, 1719, 1722, 1347, 0, 1719, 1722, 1149, 1, 1719, 1722, 1146, 2, 1719, 1722, 1142, -1, 1727, 1733, 1360, 0, 1727, 1733, 1149, 1, 1727, 1733, 1146, 2, 1727, 1733, 1142, -1, 1751, 1754, 1347, 0, 1751, 1754, 1149, 1, 1751, 1754, 1146, 2, 1751, 1754, 1142, -1, 1759, 1765, 1360, 0, 1759, 1765, 1149, 1, 1759, 1765, 1146, 2, 1759, 1765, 1142, -1, 1783, 1786, 1347, 0, 1783, 1786, 1149, 1, 1783, 1786, 1146, 2, 1783, 1786, 1142, -1, 1791, 1797, 1360, 0, 1791, 1797, 1149, 1, 1791, 1797, 1146, 2, 1791, 1797, 1142, -1, 1813, 1815, 1152, 0, 1813, 1815, 1149, 1, 1813, 1815, 1146, 2, 1813, 1815, 1142, -1, 1820, 1833, 1822, 0, 1820, 1833, 1149, 1, 1820, 1833, 1146, 2, 1820, 1833, 1142, -1, 1850, 1871, 1152, 0, 1850, 1871, 1149, 1, 1850, 1871, 1146, 2, 1850, 1871, 1142, -1, 1875, 1883, 1877, 0, 1875, 1883, 1149, 1, 1875, 1883, 1146, 2, 1875, 1883, 1142, -1, 1888, 1898, 1890, 0, 1888, 1898, 1149, 1, 1888, 1898, 1146, 2, 1888, 1898, 1142, -1, 1916, 1946, 1152, 0, 1916, 1946, 1149, 1, 1916, 1946, 1146, 2, 1916, 1946, 1142, -1, 1950, 1958, 1952, 0, 1950, 1958, 1149, 1, 1950, 1958, 1146, 2, 1950, 1958, 1142, -1, 1964, 1975, 1966, 0, 1964, 1975, 1149, 1, 1964, 1975, 1146, 2, 1964, 1975, 1142, -1, 1983, 2001, 1152, 0, 1983, 2001, 1149, 1, 1983, 2001, 1146, 2, 1983, 2001, 1142, -1, 2006, 2012, 1822, 0, 2006, 2012, 1149, 1, 2006, 2012, 1146, 2, 2006, 2012, 1142, -1, 2029, 2035, 1152, 0, 2029, 2035, 1149, 1, 2029, 2035, 1146, 2, 2029, 2035, 1142, -1, 2040, 2046, 1822, 0, 2040, 2046, 1149, 1, 2040, 2046, 1146, 2, 2040, 2046, 1142, -1, 2047, 2075, 1152, 0, 2047, 2075, 1149, 1, 2047, 2075, 1146, 2, 2047, 2075, 1142, -1, 2092, 2093, 2096, 0, 2092, 2093, 1149, 1, 2092, 2093, 1146, 2, 2092, 2093, 1142, -1, 2125, 2126, 1152, 0, 2125, 2126, 1149, 1, 2125, 2126, 1146, 2, 2125, 2126, 1142, -1, 2146, 2147, 2187, 0, 2146, 2147, 1149, 1, 2146, 2147, 1146, 2, 2146, 2147, 1489, -1, 2150, 2184, 2162, 0, 2150, 2184, 1149, 1, 2150, 2184, 1146, 2, 2150, 2184, 1489, -1, 2205, 2224, 1152, 0, 2205, 2224, 1149, 1, 2205, 2224, 1146, 2, 2205, 2224, 1142, -1, 2275, 2279, 2279, 0, 2275, 2279, 1149, 1, 2275, 2279, 1146, 2, 2275, 2279, 1142, -1, 2308, 2481, 2315, -1, 2481, 2483, 2484, -1, 2486, 2488, 2489, -1, 2489, 2500, 2315, -1
    };
    private static int lcY2_handler(int pc, Throwable obj) {
        for (int i = 0; i < lcY2_handlers.length; i += 4) {
            if (pc < lcY2_handlers[i] || pc >= lcY2_handlers[i + 1]) {
                continue;
            }
            int ti = lcY2_handlers[i + 3];
            if (ti < 0 || lcY2_ctypes[ti].isInstance(obj)) {
                return lcY2_handlers[i + 2];
            }
        }
        return -1;
    }

    public Varargs getVarargs62() {
        return this.varargs6;
    }

    @Override
    public final LuaValue call() {
        return getLcY2(getArraycopy(), LuaValue.LUA_VALUE6, false).getThis14();
    }

    @Override
    public final LuaValue call(LuaValue arg) {
        LuaValue[] stack = getArraycopy();
        LuaStringHelper4 prototype = this.hVar3;
        if (prototype.intValue12 == 0) {
            if (prototype.intValue13 == 0) {
                arg = LuaValue.LUA_VALUE6;
            }
            return getLcY2(stack, arg, false).getThis14();
        }
        stack[0] = arg;
        arg = LuaValue.LUA_VALUE6;
        return getLcY2(stack, arg, false).getThis14();
    }

    @Override
    public final LuaValue call(LuaValue arg1, LuaValue arg2) {
        Varargs varargs = null;
        LuaValue[] stack = getArraycopy();
        LuaStringHelper4 prototype = this.hVar3;
        int numParams = prototype.intValue12;
        if (numParams == 0) {
            if (prototype.intValue13 != 0) {
                varargs = LuaValue.getVarargs23(arg1, arg2);
            } else {
                varargs = LuaValue.LUA_VALUE6;
            }
            return getLcY2(stack, varargs, false).getThis14();
        }
        if (numParams != 1) {
            stack[0] = arg1;
            stack[1] = arg2;
            return getLcY2(stack, LuaValue.LUA_VALUE6, false).getThis14();
        }
        stack[0] = arg1;
        if (prototype.intValue13 == 0) {
            arg2 = LuaValue.LUA_VALUE6;
        }
        return getLcY2(stack, arg2, false).getThis14();
    }

    @Override
    public final LuaValue call(LuaValue arg1, LuaValue arg2, LuaValue arg3) {
        Varargs varargs;
        LuaValue[] stack = getArraycopy();
        LuaStringHelper4 prototype = this.hVar3;
        int numParams = prototype.intValue12;
        if (numParams == 0) {
            varargs = prototype.intValue13 == 0 ? LuaValue.LUA_VALUE6 : LuaValue.getVarargs22(arg1, arg2, arg3);
            return getLcY2(stack, varargs, false).getThis14();
        }
        if (numParams == 1) {
            stack[0] = arg1;
            if (prototype.intValue13 == 0) {
                return getLcY2(stack, LuaValue.LUA_VALUE6, false).getThis14();
            }
            return getLcY2(stack, LuaValue.getVarargs23(arg2, arg3), false).getThis14();
        }
        if (numParams == 2) {
            stack[0] = arg1;
            stack[1] = arg2;
            if (prototype.intValue13 == 0) {
                arg3 = LuaValue.LUA_VALUE6;
            }
            return getLcY2(stack, arg3, false).getThis14();
        }
        stack[0] = arg1;
        stack[1] = arg2;
        stack[2] = arg3;
        return getLcY2(stack, LuaValue.LUA_VALUE6, false).getThis14();
    }

    @Override
    public boolean isF1() {
        return true;
    }

    public void setVarargs6(Varargs values) {
        this.varargs6 = values;
    }

    @Override
    public String getIndexOf4() {
        return "function: " + this.hVar3.toString();
    }

    @Override
    public final Varargs invoke(Varargs args) {
        return getInvoke2(args, false).getThis13();
    }

    @Override
    public LuaClosure getThis10() {
        return this;
    }

    /** Lua error carrying both a message and the Java throwable that caused it. */
    public static class LuaValueException3_2 extends LuaValueException {
        public LuaValueException3_2(String message, Throwable cause) {
            super(message, cause);
        }
    }

    /** Deferred Lua tail call: holds a function and its arguments and evaluates them (looping through chained tail calls) on first access. */
    public static class TailcallVarargs extends Varargs {

        private LuaValue function;

        private Varargs args;

        private Varargs result;

        private final Globals globals;

        public TailcallVarargs(Globals globals, LuaValue function, Varargs args) {
            this.globals = globals;
            this.function = function;
            this.args = args;
        }

        @Override
        public Varargs getThis13() {
            Varargs evaluated = result;
            if (evaluated != null) return evaluated;
            DebugLib debugLib = globals != null ? globals.debugLib5 : null;
            LuaValue currentFunction = function;
            Varargs currentArgs = args;
            while (evaluated == null) {
                if (debugLib != null && !currentFunction.isF1() && currentFunction.isG1()) {
                    debugLib.handleLuaFunction(currentFunction.getThis11(), true);
                }
                Varargs callResult = currentFunction.getInvoke2(currentArgs, true);
                if (callResult.isO()) {
                    TailcallVarargs tailcall = (TailcallVarargs) callResult;
                    currentFunction = tailcall.function;
                    function = currentFunction;
                    currentArgs = tailcall.args;
                    args = currentArgs;
                } else {
                    result = callResult;
                    function = null;
                    args = null;
                    evaluated = callResult;
                }
            }
            return evaluated;
        }

        @Override
        public boolean isO() {
            return true;
        }

        @Override
        public int getU() {
            if (result == null) getThis13();
            return result.getU();
        }

        @Override
        public Varargs getVarargs29(int start) {
            if (result == null) getThis13();
            return result.getVarargs29(start);
        }

        @Override
        public LuaValue getLuaValue37(int index) {
            if (result == null) getThis13();
            return result.getLuaValue37(index);
        }

        @Override
        public LuaValue getThis14() {
            if (result == null) getThis13();
            return result.getThis14();
        }
    }

}

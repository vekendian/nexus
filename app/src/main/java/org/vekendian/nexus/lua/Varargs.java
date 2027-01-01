package org.vekendian.nexus.lua;

import org.vekendian.nexus.lua.lib.VarArgFunction;
import org.vekendian.nexus.lua.runtime.LuaBuffer;



/** An ordered list of Lua values (call arguments / results), indexed from 1; base of {@link LuaValue}. */
public abstract class Varargs {

    /** The library function currently being called on this thread, used to name it in argument errors. */
    public static final ThreadLocal THREAD_LOCAL = new ThreadLocal();

    /** Converts a type-check failure on argument {@code argIndex} into a "bad argument #n to 'f'" error. */
    private LuaValueException argumentError(int argIndex, LuaValueException error) {
        String message = error.getMessage();
        if (message.startsWith("bad argument: "))
            message = message.substring(14);
        String argumentType = argIndex <= getU() ? getLuaValue37(argIndex).getXmD2() : "no value";
        String detail = argumentType + ": " + message;
        VarArgFunction function = (VarArgFunction) THREAD_LOCAL.get();
        return new LuaFunctionException(argIndex, function == null ? null : function.getT2(), detail);
    }

    public LuaClosure getLuaClosure(int argIndex) {
        try {
            return getLuaValue37(argIndex).getThis10();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public double getB2(int argIndex) {
        try {
            return getLuaValue37(argIndex).getDoubleValue();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaFunction getLuaFunction2(int argIndex) {
        try {
            return getLuaValue37(argIndex).getThis11();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public int getD(int argIndex) {
        try {
            return getLuaValue37(argIndex).getXmA0();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public String getE(int argIndex) {
        try {
            return getLuaValue37(argIndex).getXmB0();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public long getF(int argIndex) {
        try {
            return getLuaValue37(argIndex).getXmC0();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaNumber getLuaNumber4(int argIndex) {
        try {
            return getLuaValue37(argIndex).getThis5();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaString getLuaString13(int argIndex) {
        try {
            return getLuaValue37(argIndex).getThis6();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaTable getLuaTable9(int argIndex) {
        try {
            return getLuaValue37(argIndex).getXmH0();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaThread getLuaThread(int argIndex) {
        try {
            return getLuaValue37(argIndex).getThis7();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaValue getLuaValue35(int argIndex) {
        return argIndex <= getU() ? getLuaValue37(argIndex) : LuaValue.getLuaValue21(argIndex, "value expected");
    }

    void handleArraycopy3(LuaValue[] dest, int destOffset, int count) {
        for (int i = 0; i < count; i++)
            dest[destOffset + i] = getLuaValue37(i + 1);
    }

    public Varargs getVarargs28() {
        int count = getU();
        if (count == 0) {
            return LuaValue.LUA_VALUE6;
        }
        if (count == 1) {
            return getThis14();
        }
        if (count == 2) {
            return new VarargsLuaValue3(getThis14(), getLuaValue37(2));
        }
        LuaValue[] values = new LuaValue[count];
        handleArraycopy3(values, 0, count);
        return new VarargsLuaValue2(values, LuaValue.LUA_VALUE6);
    }

    public Varargs getThis13() {
        return this;
    }

    public boolean isO() {
        return false;
    }

    public boolean isP(int argIndex) {
        return getLuaValue37(argIndex).isG1();
    }

    public boolean isQ(int argIndex) {
        return getLuaValue37(argIndex).isL1();
    }

    public boolean isR(int argIndex) {
        return getLuaValue37(argIndex).isM1();
    }

    public boolean isS(int argIndex) {
        return getLuaValue37(argIndex).isN1();
    }

    public boolean isT(int argIndex) {
        return getLuaValue37(argIndex).isP1();
    }

    public abstract int getU();

    public boolean isV(int argIndex, boolean defaultValue) {
        try {
            return getLuaValue37(argIndex).isE1(defaultValue);
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public double getW(int argIndex, double defaultValue) {
        try {
            return getLuaValue37(argIndex).getXmF1(defaultValue);
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaFunction getLuaFunction3(int argIndex, LuaFunction defaultValue) {
        try {
            return getLuaValue37(argIndex).getLuaFunction(defaultValue);
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public int getY3(int argIndex, int defaultValue) {
        try {
            return getLuaValue37(argIndex).getXmH1(defaultValue);
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public String getZ3(int argIndex, String defaultValue) {
        try {
            return getLuaValue37(argIndex).getXmI1(defaultValue);
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public long getA0(int argIndex, long defaultValue) {
        try {
            return getLuaValue37(argIndex).getXmJ1(defaultValue);
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaString getLuaString14(int argIndex, LuaString defaultValue) {
        try {
            return getLuaValue37(argIndex).getXmK1(defaultValue);
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaTable getLuaTable10(int argIndex, LuaTable defaultValue) {
        try {
            return getLuaValue37(argIndex).getXmL1(defaultValue);
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }

    public LuaValue getLuaValue36(int argIndex, LuaValue defaultValue) {
        return (argIndex <= 0 || argIndex > getU()) ? defaultValue : getLuaValue37(argIndex);
    }

    public abstract Varargs getVarargs29(int start);

    public boolean isF0(int argIndex) {
        return getLuaValue37(argIndex).isFlag122();
    }

    public String getIndexOf4() {
        LuaBuffer builder = new LuaBuffer();
        builder.appendString("(");
        int count = getU();
        for (int i = 1; i <= count; i++) {
            if (i > 1) {
                builder.appendString(",");
            }
            builder.appendString(getLuaValue37(i).getIndexOf4());
        }
        builder.appendString(")");
        return builder.toJavaString();
    }

    public String getH0(int argIndex) {
        return getLuaValue37(argIndex).getIndexOf4();
    }

    public long getI0(int argIndex) {
        return getLuaValue37(argIndex).getXmZ22();
    }

    public String toString() {
        return getIndexOf4();
    }

    public abstract LuaValue getLuaValue37(int index);

    public abstract LuaValue getThis14();

    public void handleX(boolean condition, int argIndex, String message) {
        if (!condition)
            LuaValue.getLuaValue21(argIndex, message);
    }

    public boolean isZ(int argIndex) {
        try {
            return getLuaValue37(argIndex).isFlag12();
        } catch (LuaValueException e) {
            throw argumentError(argIndex, e);
        }
    }
}

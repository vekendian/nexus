package org.vekendian.nexus.lua;

/** Varargs backed by a whole array, followed by further varargs. */
final class VarargsLuaValue2 extends Varargs {

    private final LuaValue[] values;

    private final Varargs rest;

    VarargsLuaValue2(LuaValue[] values, Varargs rest) {
        this.values = values;
        this.rest = rest;
    }

    @Override
    void handleArraycopy3(LuaValue[] dest, int destPos, int count) {
        int copied = Math.min(values.length, count);
        System.arraycopy(values, 0, dest, destPos, copied);
        rest.handleArraycopy3(dest, destPos + copied, count - copied);
    }

    @Override
    public int getU() {
        return values.length + rest.getU();
    }

    @Override
    public Varargs getVarargs29(int start) {
        if (start <= 0)
            LuaValue.getLuaValue21(1, "start must be > 0");
        if (start == 1)
            return this;
        if (start > values.length)
            return rest.getVarargs29(start - values.length);
        int offset = start - 1;
        return LuaValue.getVarargs26(values, offset, values.length - offset, rest);
    }

    @Override
    public LuaValue getLuaValue37(int index) {
        if (index < 1)
            return LuaValue.LUA_VALUE5;
        return index <= values.length ? values[index - 1] : rest.getLuaValue37(index - values.length);
    }

    @Override
    public LuaValue getThis14() {
        return values.length > 0 ? values[0] : rest.getThis14();
    }
}

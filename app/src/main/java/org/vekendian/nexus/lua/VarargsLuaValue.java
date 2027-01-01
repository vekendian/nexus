package org.vekendian.nexus.lua;

/** Varargs backed by a slice of an array, followed by further varargs. */
final class VarargsLuaValue extends Varargs {

    private final int offset;

    private final LuaValue[] values;

    private final int count;

    private final Varargs rest;

    public VarargsLuaValue(LuaValue[] values, int offset, int count, Varargs rest) {
        this.values = values;
        this.offset = offset;
        this.count = count;
        this.rest = rest;
    }

    @Override
    void handleArraycopy3(LuaValue[] dest, int destPos, int destCount) {
        int copied = Math.min(count, destCount);
        System.arraycopy(values, offset, dest, destPos, copied);
        rest.handleArraycopy3(dest, destPos + copied, destCount - copied);
    }

    @Override
    public int getU() {
        return count + rest.getU();
    }

    @Override
    public Varargs getVarargs29(int start) {
        if (start <= 0)
            LuaValue.getLuaValue21(1, "start must be > 0");
        if (start == 1)
            return this;
        if (start > count)
            return rest.getVarargs29(start - count);
        return LuaValue.getVarargs26(values, (offset + start) - 1, count - (start - 1), rest);
    }

    @Override
    public LuaValue getLuaValue37(int index) {
        if (index < 1)
            return LuaValue.LUA_VALUE5;
        return index <= count ? values[(offset + index) - 1] : rest.getLuaValue37(index - count);
    }

    @Override
    public LuaValue getThis14() {
        return count > 0 ? values[offset] : rest.getThis14();
    }
}

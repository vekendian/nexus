package org.vekendian.nexus.lua;

/** Varargs made of one value followed by further varargs. */
final class VarargsLuaValue3 extends Varargs {

    private final LuaValue first;

    private final Varargs rest;

    VarargsLuaValue3(LuaValue first, Varargs rest) {
        this.first = first;
        this.rest = rest;
    }

    @Override
    public int getU() {
        return rest.getU() + 1;
    }

    @Override
    public Varargs getVarargs29(int start) {
        if (start == 1)
            return this;
        if (start == 2)
            return rest;
        return start > 2 ? rest.getVarargs29(start - 1) : LuaValue.getLuaValue21(1, "start must be > 0");
    }

    @Override
    public LuaValue getLuaValue37(int index) {
        return index == 1 ? first : rest.getLuaValue37(index - 1);
    }

    @Override
    public LuaValue getThis14() {
        return first;
    }
}

package org.vekendian.nexus.lua;

/** Base of Lua number values (integer {@code LuaLong} and float {@link LuaDouble}). */
public abstract class LuaNumber extends LuaValue {
    public static LuaValue luaValue9;

    @Override
    public LuaValue getThis3() {
        return this;
    }

    @Override
    public int getIntValue13() {
        return 3;
    }

    @Override
    public String getXmD2() {
        return "number";
    }

    @Override
    public LuaNumber getThis5() {
        return this;
    }

    @Override
    public LuaNumber getLuaNumber3(String message) {
        return this;
    }

    @Override
    public LuaValue getLuaValue26(LuaValue suffix) {
        return suffix.getLuaValue27(this);
    }

    @Override
    public LuaValue getLuaValue27(LuaNumber prefix) {
        return getThis9().getArraycopy3(prefix.getThis9());
    }

    @Override
    public LuaValue getArraycopy3(LuaString prefix) {
        return getThis9().getArraycopy3(prefix);
    }

    @Override
    public LuaValue getLuaValue62() {
        return luaValue9;
    }

    @Override
    public boolean isM1() {
        return true;
    }

    @Override
    public boolean isN1() {
        return true;
    }

    @Override
    public int getSubstring(LuaString rhs) {
        String shown = rhs.toString();
        if (shown.length() > 50) {
            shown = shown.substring(0, 50) + "...";
        }
        throw new LuaValueException("attempt to compare number with string (" + this + " with '" + shown + "')");
    }
}

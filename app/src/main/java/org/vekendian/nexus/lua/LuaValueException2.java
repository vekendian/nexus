package org.vekendian.nexus.lua;

/** Lua error wrapping an unexpected Java throwable raised inside the VM ("vm error: ..."). */
public class LuaValueException2 extends LuaValueException {
    public LuaValueException2(Throwable cause) {
        super(cause);
    }
}

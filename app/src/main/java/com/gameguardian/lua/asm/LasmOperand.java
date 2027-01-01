package com.gameguardian.lua.asm;

import com.gameguardian.lua.LuaValue;
import com.gameguardian.lua.support.LasmToken;



/** Base LASM operand: the source token plus the parsed register/upvalue/constant index. */
class LasmOperand extends LuaValue {
    int intValue13;
    LasmToken fVar13;

    LasmOperand(LasmToken token, int index) {
        this.fVar13 = token;
        this.intValue13 = index;
    }

    @Override
    public int getIntValue13() {
        return this.intValue13;
    }

    @Override
    public String getXmD2() {
        return null;
    }
}

package org.vekendian.nexus.lua.asm;

import org.vekendian.nexus.lua.support.LasmToken;



/** LASM register operand (written like v12). */
class LasmRegisterOperand extends LasmOperand {
    LasmRegisterOperand(LasmToken token) {
        super(token, LasmBase.parseIntFrom(token, 1));
    }
}

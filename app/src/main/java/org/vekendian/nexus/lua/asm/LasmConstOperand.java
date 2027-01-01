package org.vekendian.nexus.lua.asm;

import org.vekendian.nexus.lua.support.LasmToken;



/** LASM constant-table operand written like CONST[5]. */
class LasmConstOperand extends LasmOperand {
    LasmConstOperand(LasmToken token) {
        super(token, LasmBase.parseInt(token));
    }
}

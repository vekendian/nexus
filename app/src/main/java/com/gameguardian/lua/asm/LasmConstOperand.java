package com.gameguardian.lua.asm;

import com.gameguardian.lua.support.LasmToken;



/** LASM constant-table operand written like CONST[5]. */
class LasmConstOperand extends LasmOperand {
    LasmConstOperand(LasmToken token) {
        super(token, LasmBase.parseInt(token));
    }
}

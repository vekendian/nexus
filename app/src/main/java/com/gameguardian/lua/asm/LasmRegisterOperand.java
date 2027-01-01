package com.gameguardian.lua.asm;

import com.gameguardian.lua.support.LasmToken;



/** LASM register operand (written like v12). */
class LasmRegisterOperand extends LasmOperand {
    LasmRegisterOperand(LasmToken token) {
        super(token, LasmBase.parseIntFrom(token, 1));
    }
}

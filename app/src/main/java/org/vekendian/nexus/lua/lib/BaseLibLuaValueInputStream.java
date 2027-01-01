package org.vekendian.nexus.lua.lib;


import java.io.InputStream;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaValue;


class BaseLibLuaValueInputStream extends InputStream {

    final LuaValue luaValue2;

    byte[] byteArray;

    int intValue;

    int intValue2 = 0;

    BaseLibLuaValueInputStream(LuaValue readerFunction) {
        this.luaValue2 = readerFunction;
    }

    @Override
    public int read() {
        if (this.intValue2 < 0) {
            return -1;
        }
        if (this.intValue2 == 0) {
            LuaValue piece = this.luaValue2.call();
            if (piece.isL1()) {
                this.intValue2 = -1;
                return -1;
            }
            LuaString pieceString = piece.getThis9();
            this.byteArray = pieceString.byteArray3;
            this.intValue = pieceString.intValue25;
            this.intValue2 = pieceString.intValue26;
            if (this.intValue2 <= 0) {
                return -1;
            }
        }
        this.intValue2--;
        return this.byteArray[this.intValue++] & 255;
    }
}

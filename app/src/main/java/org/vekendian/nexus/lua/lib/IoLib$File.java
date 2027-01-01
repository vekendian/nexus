package org.vekendian.nexus.lua.lib;


import java.io.EOFException;
import java.io.IOException;

import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaValue;


public abstract class IoLib$File extends LuaValue {
    final IoLib ioLib2;

    protected IoLib$File(IoLib library) {
        this.ioLib2 = library;
    }

    @Override
    public int getIntValue13() {
        return 7;
    }

    @Override
    public String getXmD2() {
        return "userdata";
    }

    public abstract void runS2() throws IOException;

    /** True at end of file (peek returns -1 or throws EOFException). */
    public boolean isRethrow2() {
        try {
            return getFilePointer() < 0;
        } catch (EOFException e) {
            return true;
        } catch (IOException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    @Override
    public LuaValue getXmU0(LuaValue key) {
        return this.ioLib2.luaTable3.getXmU0(key);
    }

    public abstract void runFlush() throws IOException;

    @Override
    public LuaValue getLuaValue62() {
        return this.ioLib2.luaTable3;
    }

    public abstract boolean isFlag8();

    public abstract boolean isW2();

    public abstract int getFilePointer() throws IOException;

    public abstract int getRead() throws IOException;

    public abstract int getRead2(byte[] bytes, int offset, int length) throws IOException;

    public abstract int getFilePointer2() throws IOException;

    public abstract int getFilePointer3(String whence, int offset) throws IOException;

    public abstract void handleC3(String mode, int size) throws IOException;

    public abstract void handleWrite5(LuaString data) throws IOException;

    public void finalize() {
        if (isFlag8()) {
            return;
        }
        try {
            runS2();
        } catch (IOException ignored) {
        }
    }
}

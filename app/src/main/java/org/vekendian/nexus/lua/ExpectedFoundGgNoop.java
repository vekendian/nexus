package org.vekendian.nexus.lua;


import java.io.InputStream;

import org.vekendian.nexus.core.GgNoop;


/** Default bytecode undumper: delegates to {@link ExpectedFoundHelper}, rethrowing I/O errors unchecked. */
final class ExpectedFoundGgNoop implements GlobalsCallback2 {
    private ExpectedFoundGgNoop() {
    }

    ExpectedFoundGgNoop(ExpectedFoundNoTask unused) {
        this();
    }

    @Override
    public LuaStringHelper4 getRethrow(InputStream bytecode, String chunkName) {
        try {
            return ExpectedFoundHelper.getLuaStringHelper2(bytecode, chunkName);
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }
}

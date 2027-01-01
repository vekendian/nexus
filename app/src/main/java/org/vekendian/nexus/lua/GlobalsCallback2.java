package org.vekendian.nexus.lua;

import java.io.InputStream;

/** Reads precompiled (luac) bytecode from a stream into a function prototype. */
public interface GlobalsCallback2 {
    LuaStringHelper4 getRethrow(InputStream bytecode, String chunkName);
}

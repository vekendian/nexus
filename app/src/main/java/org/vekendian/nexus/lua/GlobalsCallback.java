package org.vekendian.nexus.lua;

import java.io.InputStream;

/** Compiles Lua source text from a stream into a function prototype. */
public interface GlobalsCallback {
    LuaStringHelper4 compile(InputStream source, String chunkName);
}

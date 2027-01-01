package org.vekendian.nexus.lua;


import java.util.Locale;

import org.vekendian.nexus.script.Script;


/** Base of callable Lua function values; derives a Lua-style name ("gg.x", "string.y") from the Java class. */
public abstract class LuaFunction extends LuaValue {
    public static LuaValue luaValue7;
    private static final String SCRIPT_CLASS_NAME = Script.class.getName();

    /** Maps a library function class name (e.g. {@code StringLib$format}) to its Lua name ({@code string.format}). */
    public static String getContains(String className) {
        int lastDollar = className.lastIndexOf('$');
        int lastDot = className.lastIndexOf('.');
        int separator = Math.max(lastDot, lastDollar);
        int nameStart = separator + 1;
        if (className.charAt(nameStart) == '_')
            nameStart = separator + 2;
        String functionName = className.substring(nameStart);
        String libraryPrefix;
        if (className.startsWith(SCRIPT_CLASS_NAME)) {
            libraryPrefix = "gg.";
        } else if (lastDollar <= lastDot || !className.contains("Lib$") || className.contains("BaseLib$")) {
            libraryPrefix = null;
        } else {
            // "...StringLib$x" -> "string."
            libraryPrefix = className.substring(lastDot + 1, lastDollar - 3).toLowerCase(Locale.ENGLISH) + '.';
        }
        if (libraryPrefix == null)
            return functionName;
        return libraryPrefix + functionName;
    }

    @Override
    public int getIntValue13() {
        return 6;
    }

    @Override
    public String getXmD2() {
        return "function";
    }

    @Override
    public LuaFunction getLuaFunction(LuaFunction defaultValue) {
        return this;
    }

    public String getClass2() {
        return getContains(getClass().getName());
    }

    public String getT2() {
        return getClass2();
    }

    @Override
    public LuaValue getLuaValue62() {
        return luaValue7;
    }

    @Override
    public String getIndexOf4() {
        return "function: " + getClass2();
    }

    @Override
    public boolean isG1() {
        return true;
    }

    @Override
    public LuaString getThis9() {
        return LuaValue.getLuaString11(getIndexOf4());
    }

    @Override
    public LuaFunction getThis11() {
        return this;
    }
}

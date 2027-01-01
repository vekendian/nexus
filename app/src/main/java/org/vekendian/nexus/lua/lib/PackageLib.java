package org.vekendian.nexus.lua.lib;

import java.io.IOException;
import java.io.InputStream;

import org.vekendian.nexus.lua.Globals;
import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;


/** Lua {@code package} library: installs {@code require} and the {@code package} table (loaded, preload, path, searchers...). */
public class PackageLib extends TwoArgFunction {
    public static final String TEXT;
    static final LuaString LUA_STRING23;
    private static final LuaString LOADLIB_KEY;
    static final LuaString LUA_STRING25;
    static final LuaString LUA_STRING26;
    static final LuaString LUA_STRING27;
    static final LuaString LUA_STRING28;
    static final LuaString LUA_STRING29;
    static final String TEXT2;
    Globals globals8;
    LuaTable luaTable4;
    public Preload_searcher packageLibPreload_searcher;
    public Lua_searcher packageLibLua_searcher;
    public Java_searcher packageLibJava_searcher;
    /** Java classes {@code require} may load directly; never populated, so the Java searcher accepts nothing. */
    private volatile String[] allowedJavaClasses = new String[0];

    static {
        String path;
        try {
            path = System.getProperty("luaj.package.path");
        } catch (Exception e) {
            System.out.println(e.toString());
            path = null;
        }
        if (path == null) {
            path = "?.lua";
        }
        TEXT = path;
        LUA_STRING23 = LuaValue.getLuaString11("loaded");
        LOADLIB_KEY = LuaValue.getLuaString11("loadlib");
        LUA_STRING25 = LuaValue.getLuaString11("preload");
        LUA_STRING26 = LuaValue.getLuaString11("path");
        LUA_STRING27 = LuaValue.getLuaString11("searchpath");
        LUA_STRING28 = LuaValue.getLuaString11("searchers");
        LUA_STRING29 = LuaValue.getLuaString11("\u0001");
        TEXT2 = System.getProperty("file.separator");
    }

    private static final boolean isClassNameChar(char ch) {
        return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9') || ch == '$' || ch == '.' || ch == '_';
    }

    boolean isZ2(String className) {
        for (String allowed : allowedJavaClasses) {
            if (className.equals(allowed)) {
                return true;
            }
        }
        return false;
    }

    /** Converts a module file name to a Java class name: strips ".lua", maps path separators to '.' and other invalid chars to '_'. */
    public static final String getCharAt5(String fileName) {
        int nameLength = fileName.length();
        int baseLength = fileName.endsWith(".lua") ? nameLength - 4 : nameLength;
        for (int index = 0; index < baseLength; index++) {
            char ch = fileName.charAt(index);
            if (!isClassNameChar(ch) || ch == '/' || ch == '\\') {
                StringBuffer builder = new StringBuffer(baseLength);
                for (int pos = 0; pos < baseLength; pos++) {
                    char mapped = fileName.charAt(pos);
                    if (!isClassNameChar(mapped)) {
                        mapped = (mapped == '/' || mapped == '\\') ? '.' : '_';
                    }
                    builder.append(mapped);
                }
                return builder.toString();
            }
        }
        return nameLength == baseLength ? fileName : fileName.substring(0, baseLength);
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        Globals globals = env.getThis12();
        globals8 = globals;
        globals.handleI2("require", new Require(this));
        LuaTable packageTable = new LuaTable();
        luaTable4 = packageTable;
        LuaString loadedKey = LUA_STRING23;
        packageTable.handleXmJ2(loadedKey, new LuaTable());
        luaTable4.handleXmJ2(LUA_STRING25, new LuaTable());
        luaTable4.handleXmJ2(LUA_STRING26, LuaValue.getLuaString11(TEXT));
        luaTable4.handleXmJ2(LOADLIB_KEY, new Loadlib());
        luaTable4.handleXmJ2(LUA_STRING27, new Searchpath(this));
        LuaValue searchers = new LuaTable();
        Preload_searcher preloadSearcher = new Preload_searcher(this);
        packageLibPreload_searcher = preloadSearcher;
        searchers.handleXmE2(1, preloadSearcher);
        Lua_searcher luaSearcher = new Lua_searcher(this);
        packageLibLua_searcher = luaSearcher;
        searchers.handleXmE2(2, luaSearcher);
        Java_searcher javaSearcher = new Java_searcher(this);
        packageLibJava_searcher = javaSearcher;
        searchers.handleXmE2(3, javaSearcher);
        luaTable4.handleXmJ2(LUA_STRING28, searchers);
        luaTable4.handleH2("config", TEXT2 + "\n;\n?\n!\n-\n");
        luaTable4.getXmU0(loadedKey).handleI2("package", luaTable4);
        env.handleI2("package", luaTable4);
        globals8.packageLib = this;
        return env;
    }

    @Override
    public String getIndexOf4() {
        return "package";
    }

    public static class Java_searcher extends VarArgFunction {
        final PackageLib packageLib2;

        public Java_searcher(PackageLib library) {
            this.packageLib2 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            String message;
            StringBuilder builder = null;
            String className = PackageLib.getCharAt5(args.getE(1));
            if (this.packageLib2.isZ2(className)) {
                try {
                    LuaValue loaded = (LuaValue) Class.forName(className, false, PackageLib.class.getClassLoader()).asSubclass(LuaValue.class).newInstance();
                    if (loaded.isG1()) {
                        ((LuaFunction) loaded).handleLuaValue4(this.packageLib2.globals8);
                    }
                    return LuaValue.getVarargs23(loaded, this.packageLib2.globals8);
                } catch (ClassNotFoundException unused) {
                    builder = new StringBuilder();
                    builder.append("\n\tno class '");
                    builder.append(className);
                    builder.append('\'');
                } catch (Exception e) {
                    message = "\n\tjava load failed on '" + className + "', " + e;
                }
            } else {
                builder = new StringBuilder();
                builder.append("\n\tjava class '");
                builder.append(className);
                builder.append("' not allowed");
            }
            message = builder.toString();
            return LuaValue.getLuaString11(message);
        }
    }

    public static class Loadlib extends VarArgFunction {
        @Override
        public Varargs invoke(Varargs args) {
            args.getLuaString13(1);
            return LuaValue.getVarargs22(LuaValue.LUA_VALUE5, LuaValue.getLuaString11("dynamic libraries not enabled"), LuaValue.getLuaString11("absent"));
        }
    }

    public static class Lua_searcher extends VarArgFunction {
        final PackageLib packageLib3;

        public Lua_searcher(PackageLib library) {
            this.packageLib3 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaString moduleName = args.getLuaString13(1);
            LuaValue path = this.packageLib3.luaTable4.getXmU0(PackageLib.LUA_STRING26);
            if (!path.isN1()) {
                return LuaValue.getLuaString11("\n\tpackage.path is not a string");
            }
            Varargs searchResult = this.packageLib3.luaTable4.getXmU0(PackageLib.LUA_STRING27).invoke(LuaValue.getVarargs23(moduleName, path));
            if (!searchResult.isS(1)) {
                return searchResult.getLuaValue37(2).getThis4();
            }
            LuaString fileName = searchResult.getThis14().getThis9();
            String filePath = fileName.getIndexOf4();
            this.packageLib3.globals8.baseLib.getWrite(null, filePath, true, null);
            LuaValue loaded = this.packageLib3.globals8.getAbsolutePath2(filePath);
            if (loaded.getThis14().isG1()) {
                return LuaValue.getVarargs23(loaded.getThis14(), fileName);
            }
            return LuaValue.getVarargs23(LuaValue.LUA_VALUE5, LuaValue.getLuaString11("'" + fileName + "': " + loaded.getLuaValue37(2).getIndexOf4()));
        }
    }

    public static class Preload_searcher extends VarArgFunction {
        final PackageLib packageLib4;

        public Preload_searcher(PackageLib library) {
            this.packageLib4 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            LuaString moduleName = args.getLuaString13(1);
            LuaValue loader = this.packageLib4.luaTable4.getXmU0(PackageLib.LUA_STRING25).getXmU0(moduleName);
            if (!loader.isL1()) {
                return loader;
            }
            return LuaValue.getLuaString11("\n\tno field package.preload['" + moduleName + "']");
        }
    }

    public static class Require extends OneArgFunction {
        final PackageLib packageLib5;

        public Require(PackageLib library) {
            this.packageLib5 = library;
        }

        @Override
        public LuaValue call(LuaValue moduleArg) {
            LuaValue loaderData;
            String fromFile;
            Varargs searchResult;
            LuaString moduleName = moduleArg.getThis6();
            LuaValue loadedTable = this.packageLib5.luaTable4.getXmU0(PackageLib.LUA_STRING23);
            LuaValue loaded = loadedTable.getXmU0(moduleName);
            if (loaded.isFlag122()) {
                if (loaded == PackageLib.LUA_STRING29) {
                    LuaValue.getLuaValue19("loop or previous error loading module '" + moduleName + '\'');
                }
                return loaded;
            }
            LuaValue searchers = this.packageLib5.luaTable4.getXmU0(PackageLib.LUA_STRING28);
            if (!searchers.isXmO1()) {
                LuaValue.getLuaValue19("'package.searchers' must be a table");
            }
            LuaTable searchersTable = searchers.getXmH0();
            StringBuffer errors = new StringBuffer();
            int index = 1;
            while (true) {
                loaderData = null;
                try {
                    LuaValue searcher = searchersTable.getXmC32(index);
                    if (searcher.isL1()) {
                        LuaValue.getLuaValue19("module '" + moduleName + "' not found: " + moduleName + ((Object) errors));
                    }
                    searchResult = searcher.invoke(moduleName);
                    if (searchResult.isP(1)) {
                        break;
                    }
                    if (searchResult.isS(1)) {
                        errors.append(searchResult.getH0(1));
                    }
                    index++;
                } catch (Exception e) {
                    if (e instanceof LuaValueException) {
                        LuaValueException error = (LuaValueException) e;
                        StringBuilder prefix = new StringBuilder();
                        prefix.append("error loading module '");
                        prefix.append(moduleName);
                        prefix.append("'");
                        if (loaderData == null) {
                            fromFile = "";
                        } else {
                            fromFile = " from file '" + loaderData + "'";
                        }
                        prefix.append(fromFile);
                        prefix.append(":\n");
                        error.text7 = prefix.toString();
                    }
                    throw e;
                }
            }
            LuaString sentinel = PackageLib.LUA_STRING29;
            loadedTable.handleXmJ2(moduleName, sentinel);
            loaderData = searchResult.getLuaValue37(2);
            LuaValue result = searchResult.getThis14().call(moduleName, loaderData);
            if (result.isL1()) {
                result = loadedTable.getXmU0(moduleName);
                if (result == sentinel) {
                    result = LuaValue.LUA_BOOLEAN;
                    loadedTable.handleXmJ2(moduleName, result);
                }
            } else {
                loadedTable.handleXmJ2(moduleName, result);
            }
            return result;
        }
    }

    /** Lua {@code package.searchpath(name, path [, sep [, rep]])}: returns the first openable file from the ';'-separated path templates. */
    public static class Searchpath extends VarArgFunction {
        final PackageLib packageLib6;

        public Searchpath(PackageLib library) {
            this.packageLib6 = library;
        }

        @Override
        public Varargs invoke(Varargs args) {
            String moduleName = args.getE(1);
            String searchPath = args.getE(2);
            String separator = args.getZ3(3, ".");
            String replacement = args.getZ3(4, PackageLib.TEXT2);
            int pathLength = searchPath.length();
            int templateEnd = -1;
            StringBuffer tried = null;
            if (separator.length() > 0) {
                moduleName = moduleName.replace(separator, replacement);
            }
            while (templateEnd < pathLength) {
                int templateStart = templateEnd + 1;
                int nextSeparator = searchPath.indexOf(';', templateStart);
                if (nextSeparator < 0) {
                    nextSeparator = searchPath.length();
                }
                String candidate = searchPath.substring(templateStart, nextSeparator).replace("?", moduleName);
                InputStream stream = packageLib6.globals8.callbackF.getInputStream(candidate);
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (IOException ignored) {
                    }
                    return LuaValue.getLuaString11(candidate);
                }
                if (tried == null) {
                    tried = new StringBuffer();
                }
                tried.append("\n\t" + candidate);
                templateEnd = nextSeparator;
            }
            return LuaValue.getVarargs23(LuaValue.LUA_VALUE5, LuaValue.getLuaString11(tried.toString()));
        }
    }

}

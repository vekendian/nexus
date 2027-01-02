package org.vekendian.nexus.script;

import android.content.Context;
import android.os.Build;

import org.vekendian.nexus.R;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.regex.Pattern;
import android.app.AlertDialog;
import android.content.DialogInterface;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.ConfigTimeJumpClickListener;
import org.vekendian.nexus.core.AsmFailedHelper;
import org.vekendian.nexus.core.AsmFailedHelper3;
import org.vekendian.nexus.core.CollectDataToHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.GgNoopHelper6;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.core.ServiceDialogHelper;
import org.vekendian.nexus.core.SkipHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.TextHelperLocaleDescException;
import org.vekendian.nexus.core.TextHelperToHex;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.CheckedLongSparseArray;
import org.vekendian.nexus.data.SearchResultList;
import org.vekendian.nexus.io.LineSplittingPrintStream;
import org.vekendian.nexus.lua.ExpectedFoundHelper;
import org.vekendian.nexus.lua.Globals;
import org.vekendian.nexus.lua.LuaBoolean;
import org.vekendian.nexus.lua.LuaClosure;
import org.vekendian.nexus.lua.LuaDouble;
import org.vekendian.nexus.lua.LuaFunction;
import org.vekendian.nexus.lua.LuaLong;
import org.vekendian.nexus.lua.LuaNil;
import org.vekendian.nexus.lua.LuaNumber;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaStringHelper2;
import org.vekendian.nexus.lua.LuaStringHelper4;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaThread;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.LuaValueException2;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.asm.LasmBase;
import org.vekendian.nexus.lua.asm.LasmFunction;
import org.vekendian.nexus.lua.compiler.DumpState;
import org.vekendian.nexus.lua.compiler.LuaCompiler;
import org.vekendian.nexus.lua.lib.BaseLib;
import org.vekendian.nexus.lua.lib.BaseLibGgNoopInputStream;
import org.vekendian.nexus.lua.lib.Bit32Lib;
import org.vekendian.nexus.lua.lib.CallbackE;
import org.vekendian.nexus.lua.lib.DebugLib;
import org.vekendian.nexus.lua.lib.GgNoopHelper;
import org.vekendian.nexus.lua.lib.MathLib;
import org.vekendian.nexus.lua.lib.OsLib;
import org.vekendian.nexus.lua.lib.PackageLib;
import org.vekendian.nexus.lua.lib.StringLib;
import org.vekendian.nexus.lua.lib.TableLib;
import org.vekendian.nexus.lua.lib.TwoArgFunction;
import org.vekendian.nexus.lua.lib.Utf8Lib;
import org.vekendian.nexus.lua.lib.VarArgFunction;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.adapter.MemoryEditorAdapter;
import org.vekendian.nexus.ui.adapter.SavedListAdapter;
import org.vekendian.nexus.ui.listener.BusyDialogFailClickListener;
import org.vekendian.nexus.ui.listener.BusyDialogHelper3;
import org.vekendian.nexus.ui.listener.SaveClickListener;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.ui.view.RegionListPointerUnknown;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper11;
import org.vekendian.nexus.util.ToolsHelper8;
import org.vekendian.nexus.util.ToolsHelperProcessName;


public class Script extends TwoArgFunction implements CallbackE {
    public static java.util.ArrayList s1;
    public static java.util.ArrayList s2;

    private static volatile int intValue8;
    private static WeakReference weakReference3 = new WeakReference(null);
    static volatile ArrayList arrayList12 = null;
    static volatile int intValue9 = 0;
    static final Map MAP = new HashMap();
    static volatile long longValue3 = 0;
    static final LuaString[] LUA_STRING_ARRAY = {LuaString.getBytes("address"), LuaString.getBytes("value"), LuaString.getBytes("flags"), LuaString.getBytes("name"), LuaString.getBytes("freeze"), LuaString.getBytes("freezeType"), LuaString.getBytes("freezeFrom"), LuaString.getBytes("freezeTo")};
    static final int[] INT_ARRAY = new int[3];
    static final int[] INT_ARRAY2 = new int[8];
    static Script$DebugLog scriptDebugLog;
    public final Object file3;
    final int intValue10;
    final String text4;
    private final byte byteValue3;
    Script$Consts scriptConsts;
    private String text5;
    private String text6;
    private String text7;
    private String text8;
    volatile String text9;
    volatile Script$SavedState scriptSavedState;
    private volatile int intValue11 = 0;
    private volatile byte byteValue4 = -1;
    volatile boolean flag3 = true;
    byte byteValue5 = 0;
    boolean flag4 = false;
    volatile int intValue12 = 0;
    final Globals globals2 = new Globals();
    final Thread thread = new ScriptThread(this);
    final Logger scriptLogger = new Logger();

    static {
        int fullKeyIndex = 0;
        int keyIndex = 0;
        while (true) {
            int[] keySlots = INT_ARRAY;
            if (keyIndex >= keySlots.length) {
                break;
            }
            keySlots[keyIndex] = LuaTable.getXmJ3(LUA_STRING_ARRAY[keyIndex], 3);
            keyIndex++;
        }
        while (true) {
            int[] fullKeySlots = INT_ARRAY2;
            if (fullKeyIndex >= fullKeySlots.length) {
                break;
            }
            fullKeySlots[fullKeyIndex] = LuaTable.getXmJ3(LUA_STRING_ARRAY[fullKeyIndex], 7);
            fullKeyIndex++;
        }
        scriptDebugLog = null;
    }

    public Script(File file, int debugFlags, String debugDir) {
        int instanceCount = intValue8;
        intValue8 = instanceCount + 1;
        this.byteValue3 = (byte) (instanceCount % 5);
        this.scriptConsts = null;
        this.text5 = null;
        this.text6 = null;
        this.text7 = null;
        this.text8 = null;
        this.text9 = null;
        this.scriptSavedState = null;
        ExpectedFoundHelper.flag = false;
        this.file3 = file;
        this.intValue10 = debugFlags;
        this.text4 = debugDir;
        runU3();
    }

    public Script(String source, int debugFlags, String debugDir) {
        int instanceCount = intValue8;
        intValue8 = instanceCount + 1;
        this.byteValue3 = (byte) (instanceCount % 5);
        this.scriptConsts = null;
        this.text5 = null;
        this.text6 = null;
        this.text7 = null;
        this.text8 = null;
        this.text9 = null;
        this.scriptSavedState = null;
        this.file3 = source;
        this.intValue10 = debugFlags;
        this.text4 = debugDir;
        runU3();
    }

    static boolean isCharAt(String path, String dirPath) {
        String normalizedPath = GgNoopHelper.getStartsWith(path);
        String normalizedDir = GgNoopHelper.getStartsWith(dirPath);
        return normalizedPath.startsWith(normalizedDir) && (normalizedPath.length() == normalizedDir.length() || normalizedPath.charAt(normalizedDir.length()) == '/');
    }

    static void handleLuaTable(LuaTable ggTable, ArrayList constList) {
        handleArrayList(constList, ggTable, "TYPE_AUTO", 127);
        handleArrayList(constList, ggTable, "TYPE_BYTE", 1);
        handleArrayList(constList, ggTable, "TYPE_WORD", 2);
        handleArrayList(constList, ggTable, "TYPE_DWORD", 4);
        handleArrayList(constList, ggTable, "TYPE_XOR", 8);
        handleArrayList(constList, ggTable, "TYPE_FLOAT", 16);
        handleArrayList(constList, ggTable, "TYPE_QWORD", 32);
        handleArrayList(constList, ggTable, "TYPE_DOUBLE", 64);
        handleArrayList(constList, ggTable, "SIGN_EQUAL", 536870912);
        handleArrayList(constList, ggTable, "SIGN_NOT_EQUAL", 268435456);
        handleArrayList(constList, ggTable, "SIGN_LESS_OR_EQUAL", 134217728);
        handleArrayList(constList, ggTable, "SIGN_GREATER_OR_EQUAL", 67108864);
        handleArrayList(constList, ggTable, "SIGN_FUZZY_EQUAL", 536870912);
        handleArrayList(constList, ggTable, "SIGN_FUZZY_NOT_EQUAL", 268435456);
        handleArrayList(constList, ggTable, "SIGN_FUZZY_LESS", 134217728);
        handleArrayList(constList, ggTable, "SIGN_FUZZY_GREATER", 67108864);
        handleArrayList(constList, ggTable, "REGION_JAVA_HEAP", 2);
        handleArrayList(constList, ggTable, "REGION_C_HEAP", 1);
        handleArrayList(constList, ggTable, "REGION_C_ALLOC", 4);
        handleArrayList(constList, ggTable, "REGION_C_DATA", 8);
        handleArrayList(constList, ggTable, "REGION_C_BSS", 16);
        handleArrayList(constList, ggTable, "REGION_PPSSPP", 262144);
        handleArrayList(constList, ggTable, "REGION_ANONYMOUS", 32);
        handleArrayList(constList, ggTable, "REGION_JAVA", 65536);
        handleArrayList(constList, ggTable, "REGION_STACK", 64);
        handleArrayList(constList, ggTable, "REGION_ASHMEM", 524288);
        handleArrayList(constList, ggTable, "REGION_VIDEO", 1048576);
        handleArrayList(constList, ggTable, "REGION_OTHER", -2080896);
        handleArrayList(constList, ggTable, "REGION_BAD", 131072);
        handleArrayList(constList, ggTable, "REGION_CODE_APP", 16384);
        handleArrayList(constList, ggTable, "REGION_CODE_SYS", 32768);
        handleArrayList(constList, ggTable, "LOAD_VALUES_FREEZE", 3);
        handleArrayList(constList, ggTable, "LOAD_VALUES", 2);
        handleArrayList(constList, ggTable, "LOAD_APPEND", 8);
        handleArrayList(constList, ggTable, "SAVE_AS_TEXT", 1);
        ggTable.handleA2("FREEZE_NORMAL", 0);
        ggTable.handleA2("FREEZE_MAY_INCREASE", 1);
        ggTable.handleA2("FREEZE_MAY_DECREASE", 2);
        ggTable.handleA2("FREEZE_IN_RANGE", 3);
        ggTable.handleA2("PROT_NONE", 0);
        handleArrayList(constList, ggTable, "PROT_READ", 2);
        handleArrayList(constList, ggTable, "PROT_WRITE", 1);
        handleArrayList(constList, ggTable, "PROT_EXEC", 4);
        handleArrayList(constList, ggTable, "POINTER_NO", 4);
        handleArrayList(constList, ggTable, "POINTER_READ_ONLY", 8);
        handleArrayList(constList, ggTable, "POINTER_WRITABLE", 16);
        handleArrayList(constList, ggTable, "POINTER_EXECUTABLE", 2);
        handleArrayList(constList, ggTable, "POINTER_EXECUTABLE_WRITABLE", 1);
        handleArrayList(constList, ggTable, "DUMP_SKIP_SYSTEM_LIBS", 1);
        handleArrayList(constList, ggTable, "TAB_SETTINGS", 0);
        handleArrayList(constList, ggTable, "TAB_SEARCH", 1);
        handleArrayList(constList, ggTable, "TAB_SAVED_LIST", 2);
        handleArrayList(constList, ggTable, "TAB_MEMORY_EDITOR", 3);
        handleArrayList(constList, ggTable, "ASM_ARM", 4);
        handleArrayList(constList, ggTable, "ASM_THUMB", 5);
        handleArrayList(constList, ggTable, "ASM_ARM64", 6);
        handleArrayList(constList, ggTable, "ASM_X86_64", 7);
    }

    public static void handleCurrentThread(GgNoopHelper6 reader) {
        reader.runPosition();
        ArrayList items = new ArrayList();
        while (true) {try {

            try {                if (GgNoop.never) {
                        throw new IOException();
                    }

                int flags = reader.getInt();
                if (flags == 0) {
                    break;
                } else {
                    items.add(new NumberNameHelper(reader.getLong(), reader.getLong2(), flags));
                }
            } catch (IOException e) {
                WriteHelper.getL("???", e);
                LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
            };
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        }
        arrayList12 = items;
        intValue9 += 100;
    }

    static String getD3(String str) {
        return (TextHelper.isCharAt(str) || TextHelper.getCharAt2(str) != 0) ? str : TextHelper.getReplace3(str);
    }

    public static String getE3(String str) {
        return TextHelper.getReplace2(str);
    }

    public static String getCall(String code) {
        Globals globals = new Globals();
        globals.flag5 = false;
        LuaCompiler.install(globals);
        globals.getCall11(new BaseLib());
        globals.getCall11(new Bit32Lib());
        globals.getCall11(new TableLib());
        globals.getCall11(new StringLib());
        globals.getCall11(new Utf8Lib());
        globals.getCall11(new MathLib());
        globals.getCall11(new OsLib());
        return globals.getLuaValue(new ByteArrayInputStream(code.getBytes()), code, "t", globals).call().getIndexOf4();
    }

    static boolean isLuaTable(LuaTable table, LuaValue key, boolean defaultValue) {
        try {
            return table.getXmU0(key).isE1(defaultValue);
        } catch (LuaValueException e) {
            throw getMessage2(key, e);
        }
    }

    static int getLuaTable(LuaTable table, LuaValue key, int defaultValue) {
        try {
            return table.getXmU0(key).getXmH1(defaultValue);
        } catch (LuaValueException e) {
            throw getMessage2(key, e);
        }
    }

    static String getI3(LuaTable table, LuaValue key, String defaultValue) {
        try {
            return table.getXmU0(key).getXmI1(defaultValue);
        } catch (LuaValueException e) {
            throw getMessage2(key, e);
        }
    }

    static byte getJ3(byte requestId) {
        getArrayList3(requestId);
        return (byte) 0;
    }

    public static void handleGlobals(Globals globals) {
        LuaNil.luaValue8 = null;
        LuaNumber.luaValue9 = null;
        LuaBoolean.luaValue6 = null;
        LuaValue stringLib = globals == null ? null : globals.getLuaValue29("string");
        LuaString.luaValue10 = (stringLib == null || stringLib.isL1()) ? null : LuaValue.getLuaTable8(new LuaValue[]{LuaValue.LUA_STRING33, stringLib});
        LuaFunction.luaValue7 = null;
        LuaThread.luaValue14 = null;
    }

    static int getO3(byte requestId) {
        return ((byte) (requestId - 20)) / 20;
    }

    private static void handleArrayList(ArrayList constList, LuaTable ggTable, String name, int value) {
        ggTable.handleA2(name, value);
        if (constList != null) {
            constList.add(new Script$Const("gg." + name, value));
        }
    }

    private static void handleIntBitsTo(int slot, LuaTable table, LuaString key, long address, long bits, int type) {
        if (type == 8) {
            bits ^= address;
        }
        if (type == 16) {
            table.handleXmH32(slot, key, Float.intBitsToFloat((int) bits));
        } else if (type == 64) {
            table.handleXmG3(slot, key, Double.longBitsToDouble(bits));
        } else {
            table.handleXmJ3(slot, key, ToolsHelper8.getB(bits, NumberNameHelper.getY2(type), false));
        }
    }

    static ArrayList getArrayList2(byte requestId) {
        ArrayList result;
        Map map = MAP;
        synchronized (map) {
            try {
                result = (ArrayList) map.get(Byte.valueOf(requestId));
            } catch (Throwable e) {
                throw e;
            }
        }
        return result;
    }

    static NumberNameHelper getNumberNameHelper(NumberNameHelper target, LuaTable table, byte mode, boolean is64Bit) {
        long parsedValue;
        LuaString[] keys = LUA_STRING_ARRAY;
        long address = getLuaTable3(table, keys[0]);
        if (!is64Bit) {
            address &= 4294967295L;
        }
        int flags = getF3(getLuaTable2(table, keys[2]));
        if (mode != 2) {
            LuaString valueKey = keys[1];
            parsedValue = getDoubleToRaw(address, valueKey, table.getXmU0(valueKey), flags, mode == 0);
        } else {
            parsedValue = 0;
        }
        long value = parsedValue;
        if (target == null) {
            return new NumberNameHelper(address, value, flags);
        }
        target.longValue = address;
        target.longValue2 = value;
        target.intValue = flags;
        return target;
    }

    static NumberNameHelper4 getNumberNameHelper2(LuaTable table, boolean is64Bit) {
        LuaString[] keys = LUA_STRING_ARRAY;
        NumberNameHelper4 item = new NumberNameHelper4();
        getNumberNameHelper(item, table, (byte) 0, is64Bit);
        item.text = getI3(table, keys[3], null);
        item.flag = isLuaTable(table, keys[4], false);
        item.handleD0(getLuaTable(table, keys[5], 0));
        long address = item.longValue;
        int flags = item.intValue;
        LuaString freezeFromKey = keys[6];
        item.longValue3 = getDoubleToRaw(address, freezeFromKey, table.getXmU0(freezeFromKey), flags, true);
        LuaString freezeToKey = keys[7];
        item.longValue4 = getDoubleToRaw(address, freezeToKey, table.getXmU0(freezeToKey), flags, true);
        return item;
    }

    static String getV3(Throwable th) {
        if (th instanceof TextHelperLocaleDescException) {
            ((TextHelperLocaleDescException) th).runLocaleDesc();
        }
        return th.toString();
    }

    static void handleCurrentThread2(Object monitor) {
        try {
            monitor.wait();
        } catch (InterruptedException e) {
            WriteHelper.getS("Interrupted wait", e);
            Thread.currentThread().interrupt();
            throw new LuaValueException(e);
        }
    }

    public static void setLongValue3(long j) {
        longValue3 = j;
    }

    private static LuaValueException getMessage2(LuaValue key, LuaValueException error) {
        String message = error.getMessage();
        if (message.indexOf("bad argument:") != 0) {
            return error;
        }
        return new LuaValueException("bad argument for key '" + key.getIndexOf4() + "':" + message.substring(13));
    }

    public static void handleD3(byte requestId, ArrayList result) {
        Map map = MAP;
        synchronized (map) {
            try {
                map.put(Byte.valueOf(requestId), result);
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    static int getE32(int sign) {
        if (sign == 67108864 || sign == 134217728 || sign == 268435456 || sign == 536870912) {
            return sign;
        }
        throw new LuaValueException("Unknown sign: " + sign + ". The sign must be one of the constants gg.SIGN_*.");
    }

    static int getF3(int type) {
        if (type != 0 && (type & (-128)) == 0) {
            return type;
        }
        throw new LuaValueException("Unknown type: " + type + ". The type must be one of the constants gg.TYPE_*.");
    }

    static int getLuaTable2(LuaTable table, LuaValue key) {
        try {
            return table.getXmU0(key).getXmA0();
        } catch (LuaValueException e) {
            throw getMessage2(key, e);
        }
    }

    static String getH3(LuaTable table, LuaValue key) {
        try {
            return table.getXmU0(key).getXmB0();
        } catch (LuaValueException e) {
            throw getMessage2(key, e);
        }
    }

    static long getLuaTable3(LuaTable table, LuaValue key) {
        try {
            return table.getXmG3(key);
        } catch (LuaValueException e) {
            throw getMessage2(key, e);
        }
    }

    static ArrayList getArrayList3(byte requestId) {
        ArrayList result;
        Map map = MAP;
        synchronized (map) {
            try {
                result = (ArrayList) map.remove(Byte.valueOf(requestId));
            } catch (Throwable e) {
                throw e;
            }
        }
        return result;
    }

    static void handleByteValue(int scriptId) {
        Map map = MAP;
        synchronized (map) {
            try {
                Iterator iterator = map.keySet().iterator();
                while (iterator.hasNext()) {
                    if (getO3(((Byte) iterator.next()).byteValue()) == scriptId) {
                        iterator.remove();
                    }
                }
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    static LuaValueException getMessage3(LuaValue key, LuaValue item, Throwable cause) {
        return new LuaValueException("Failed parse item " + item.getIndexOf4() + " on key '" + key.getIndexOf4() + "': " + cause.getMessage(), cause);
    }

    static LuaTable getLuaTable4(int[] slots, NumberNameHelper item) {
        if (slots == null) {
            slots = INT_ARRAY;
        }
        int length = slots.length;
        LuaString[] keys = LUA_STRING_ARRAY;
        LuaTable table = new LuaTable(0, length);
        long address = item.longValue;
        int flags = item.intValue;
        table.handleXmJ3(slots[0], keys[0], address);
        handleIntBitsTo(slots[1], table, keys[1], address, item.longValue2, flags);
        table.handleXmI3(slots[2], keys[2], flags);
        return table;
    }

    static LuaTable getLuaTable5(NumberNameHelper4 item) {
        LuaString[] keys = LUA_STRING_ARRAY;
        int[] slots = INT_ARRAY2;
        LuaTable table = getLuaTable4(slots, item);
        String name = item.text;
        if (name != null) {
            table.handleXmM3(keys[3], LuaValue.getLuaString11(name));
        }
        table.handleXmK32(slots[4], keys[4], item.flag);
        table.handleXmI3(slots[5], keys[5], item.byteValue);
        long address = item.longValue;
        int flags = item.intValue;
        long freezeFrom = item.longValue3;
        if (freezeFrom != 0 || item.longValue4 != 0) {
            handleIntBitsTo(slots[6], table, keys[6], address, freezeFrom, flags);
            handleIntBitsTo(slots[7], table, keys[7], address, item.longValue4, flags);
        }
        return table;
    }

    public static Script$Consts getStartsWith(ArrayList constList) {
        Script$Consts cached = (Script$Consts) weakReference3.get();
        if (cached != null) {
            return cached;
        }
        if (constList == null) {
            constList = new ArrayList();
            handleLuaTable(new LuaTable(0, 64), constList);
        }
        ArrayList regions = new ArrayList();
        ArrayList types = new ArrayList();
        ArrayList fuzzySigns = new ArrayList();
        ArrayList signs = new ArrayList();
        ArrayList loadFlags = new ArrayList();
        ArrayList saveFlags = new ArrayList();
        ArrayList protections = new ArrayList();
        ArrayList pointerFlags = new ArrayList();
        ArrayList dumpFlags = new ArrayList();
        ArrayList asmTypes = new ArrayList();
        for (Script$Const constant : (Collection<Script$Const>) constList) {
            String name = constant.text;
            if (name.startsWith("gg.REGION_")) {
                regions.add(constant);
            } else if (name.startsWith("gg.TYPE_")) {
                types.add(constant);
            } else if (name.startsWith("gg.SIGN_FUZZY_")) {
                fuzzySigns.add(constant);
            } else if (name.startsWith("gg.SIGN_")) {
                signs.add(constant);
            } else if (name.startsWith("gg.LOAD_")) {
                loadFlags.add(constant);
            } else if (name.startsWith("gg.SAVE_")) {
                saveFlags.add(constant);
            } else if (name.startsWith("gg.PROT_")) {
                protections.add(constant);
            } else if (name.startsWith("gg.POINTER_")) {
                pointerFlags.add(constant);
            } else if (name.startsWith("gg.DUMP_")) {
                dumpFlags.add(constant);
            } else if (name.startsWith("gg.ASM_")) {
                asmTypes.add(constant);
            }
        }
        Script$Consts consts = new Script$Consts();
        consts.scriptConstArray = (Script$Const[]) regions.toArray(new Script$Const[regions.size()]);
        consts.scriptConstArray2 = (Script$Const[]) types.toArray(new Script$Const[types.size()]);
        consts.scriptConstArray3 = (Script$Const[]) fuzzySigns.toArray(new Script$Const[fuzzySigns.size()]);
        consts.scriptConstArray4 = (Script$Const[]) signs.toArray(new Script$Const[signs.size()]);
        consts.scriptConstArray5 = (Script$Const[]) loadFlags.toArray(new Script$Const[loadFlags.size()]);
        consts.scriptConstArray6 = (Script$Const[]) saveFlags.toArray(new Script$Const[saveFlags.size()]);
        consts.scriptConstArray7 = (Script$Const[]) protections.toArray(new Script$Const[protections.size()]);
        consts.scriptConstArray8 = (Script$Const[]) pointerFlags.toArray(new Script$Const[pointerFlags.size()]);
        consts.scriptConstArray9 = (Script$Const[]) dumpFlags.toArray(new Script$Const[dumpFlags.size()]);
        consts.scriptConstArray10 = (Script$Const[]) asmTypes.toArray(new Script$Const[asmTypes.size()]);
        weakReference3 = new WeakReference(consts);
        return consts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [luaj.LuaValue] */
    /* JADX WARN: Type inference failed for: r6v1, types: [luaj.LuaValue] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    private static long getDoubleToRaw(long address, LuaValue key, LuaValue fieldValue, int type, boolean optional) {
        long rawBits;
        if (fieldValue instanceof LuaLong) {
            long value = fieldValue.getXmZ22();
            if (type == 16) {
                value = Float.floatToRawIntBits(value);
            } else if (type == 64) {
                value = Double.doubleToRawLongBits(value);
            }
            return type == 8 ? value ^ address : value;
        }
        if (fieldValue instanceof LuaDouble) {
            double value = fieldValue.getDoubleValue2();
            if (type == 16) {
                rawBits = Float.floatToRawIntBits((float) value);
            } else {
                rawBits = type == 64 ? Double.doubleToRawLongBits(value) : (long) value;
            }
            return type == 8 ? address ^ rawBits : rawBits;
        }
        try {
            String text = optional ? fieldValue.getXmI1(null) : fieldValue.getXmB0();
            if (text == null) {
                return 0L;
            }
            String numberText = getD3(text);
            BusyDialogHelper3 numberOutOf = BusyDialogFailClickListener.getNumberOutOf(numberText, false);
            if (numberOutOf != null) {
                numberText = numberOutOf.text;
            }
            return NumberNameHelper.getNumberName2(address, numberText, type);
        } catch (LuaValueException e) {
            throw getMessage2(key, e);
        }
    }

    static ArrayList getArrayList4(Varargs varargs) {
        LuaTable itemsTable = varargs.getLuaTable9(1);
        ArrayList items = new ArrayList();
        ToolsHelperProcessName process = MainService.instance.z1_d3;
        boolean is64Bit = process != null ? process.flag4 : false;
        LuaTable2 iterator = itemsTable.getXmS3();
        while (iterator.isC()) {
            NumberNameHelper item = getNumberNameHelper(null, iterator.getLuaValue2().getXmH0(), (byte) 2, is64Bit);
            item.intValue &= 127;
            items.add(item);
        }
        return items;
    }

    static String getAbsolutePath(File file) {
        try {
            return file.getCanonicalPath();
        } catch (IOException unused) {
            return file.getAbsolutePath();
        }
    }

    private void runU3() {
        Globals globals = this.globals2;
        try {
            org.vekendian.nexus.modules.JavaGuiCleanup.begin(this);
        } catch (Throwable ignored) {
        }
        globals.callbackE = this;
        ExpectedFoundHelper.handleGlobals(globals);
        LuaCompiler.install(globals);
        globals.getCall11(new BaseLib());
        globals.getCall11(new PackageLib());
        globals.getCall11(new Bit32Lib());
        globals.getCall11(new TableLib());
        globals.getCall11(new StringLib());
        globals.getCall11(new Utf8Lib());
        globals.getCall11(new MathLib());
        globals.getCall11(new Script$IoLibSafe(this));
        globals.getCall11(new OsLibSafe(this));
        globals.getCall11(new DebugLib());
        try {
            org.vekendian.nexus.lua.JavaBridge.G = globals;
            globals.getCall11(new org.vekendian.nexus.lua.lib.jse.LuajavaLib());
        } catch (Throwable ignored) {
        }
        runV3();
    }

    private void runV3() {
        Globals globals = this.globals2;
        globals.printStream3 = new ScriptPrintStream(this, false);
        globals.printStream4 = new ScriptPrintStream(this, true);
        globals.getCall11(this);
    }

    void runL3() {
        Script$SavedState scriptSavedState = this.scriptSavedState;
        if (scriptSavedState == null) {
            return;
        }
        LooperHelper.handleRunnable3(new Script$1(this, scriptSavedState));
    }

    void runAssembled() throws IOException {
        LuaValue chunk;
        String chunkName;
        BufferedWriter logWriter;
        Object source = this.file3;
        if (source instanceof File) {
            File file = (File) source;
            if (!file.exists()) {
                throw new FileNotFoundException("File not found: " + file);
            }
            this.globals2.setText10(file.getParentFile().getAbsolutePath());
            String absolutePath = file.getAbsolutePath();
            BaseLibGgNoopInputStream input = new BaseLibGgNoopInputStream(new FileInputStream(file));
            try {
                try {
                    chunk = this.globals2.getLuaValue(input, '@' + absolutePath, "bt", this.globals2);
                    if (chunk instanceof LuaClosure) {
                        ((LuaClosure) chunk).text12 = absolutePath;
                    }
                    input.close();
                    if ((chunk instanceof LuaClosure) && (((LuaClosure) chunk).hVar3 instanceof LasmFunction)) {
                        String assembledPath = file.getAbsolutePath() + '.' + ToolsHelper11.getH(System.currentTimeMillis() - 1546300800000L) + ".lua";
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(assembledPath), 65536);
                        try {
                            DumpState.dump(((LuaClosure) chunk).hVar3, bufferedOutputStream, false, false);
                            File tailFile = new File(file.getAbsolutePath() + ".tail");
                            if (tailFile.exists()) {
                                FileInputStream fileInputStream = new FileInputStream(tailFile);
                                byte[] buffer = new byte[65536];
                                while (true) {
                                    int len = fileInputStream.read(buffer);
                                    if (len <= 0) {
                                        break;
                                    } else {
                                        bufferedOutputStream.write(buffer, 0, len);
                                    }
                                }
                                fileInputStream.close();
                            }
                            bufferedOutputStream.close();
                            handleZ2(Tools.getN1(R.string.assembled) + ":\n" + assembledPath);
                            return;
                        } catch (Throwable e) {
                            bufferedOutputStream.close();
                            throw e;
                        }
                    }
                    chunkName = file.getName();
                } catch (Exception e) {
                    throw new LuaValueException("load " + absolutePath + ": " + e, e);
                }
            } catch (Throwable e) {
                input.close();
                throw e;
            }
        } else {
            String code = source.toString();
            chunk = this.globals2.getLuaValue(new ByteArrayInputStream(code.getBytes()), code, "t", this.globals2);
            chunkName = "string";
        }
        String baseName = chunkName + '_' + ToolsHelper11.getH(System.currentTimeMillis() - 1546300800000L) + '_' + ToolsHelper11.getG(Tools.RANDOM.nextInt());
        if ((this.intValue10 & 1) != 0) {
            LuaClosure closure = chunk.getThis10();
            String lasmPath = this.text4 + '/' + baseName + ".lasm";
            PrintStream savedOut = LuaStringHelper2.printStream3;
            try {
                LuaStringHelper2.printStream3 = new PrintStream(lasmPath);
                LuaStringHelper2.handleXmARun(closure.hVar3);
                LuaStringHelper2.printStream3.close();
                LuaStringHelper2.handleXmMRun(closure, lasmPath + ".tail");
            } catch (Throwable e) {
                WriteHelper.getL("Failed disassemble " + closure + " into '" + lasmPath + '\'', e);
            }
            LuaStringHelper2.printStream3 = savedOut;
        }
        if ((this.intValue10 & 2) != 0) {
            this.globals2.baseLib.handleC3(this.text4 + '/' + baseName);
        }
        if ((this.intValue10 & 4) != 0) {
            try {
                logWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.text4 + '/' + baseName + ".log.txt")), 65536);
            } catch (Throwable e) {
                WriteHelper.getS("Failed open log file", e);
                logWriter = null;
            }
        } else {
            logWriter = null;
        }
        scriptDebugLog = logWriter == null ? null : new Script$DebugLog(logWriter, this.globals2);
        PrintStream previousOut = LuaStringHelper2.printStream3;
        try {
            Globals globals = this.globals2;
            LuaStringHelper2.printStream3 = globals.printStream3;
            handleGlobals(globals);
            this.nexusResult = chunk.call();
            LuaStringHelper2.printStream3 = previousOut;
            if (logWriter != null) {
                scriptDebugLog = null;
                try {
                    logWriter.close();
                } catch (Throwable e) {
                    WriteHelper.getS("Failed close log", e);
                }
            }
            if ((this.intValue10 & 2) != 0) {
                this.globals2.baseLib.runZ2();
            }
            handleGlobals(null);
        } catch (Throwable e) {
            LuaStringHelper2.printStream3 = previousOut;
            if (logWriter != null) {
                scriptDebugLog = null;
                try {
                    logWriter.close();
                } catch (Throwable e2) {
                    WriteHelper.getS("Failed close log", e2);
                }
            }
            if ((this.intValue10 & 2) != 0) {
                this.globals2.baseLib.runZ2();
            }
            handleGlobals(null);
            throw e;
        }
    }

    void runN3() {
        Script$SavedState scriptSavedState = new Script$SavedState(null);
        scriptSavedState.intValue = Config.searchRanges;
        this.scriptSavedState = scriptSavedState;
    }

    public Script getStart() {
        this.thread.start();
        return this;
    }

    // ------------------------------------------------------------ Nexus ---

    /** Last chunk return value; read by luaExec() once the script thread ends. */
    volatile org.vekendian.nexus.lua.LuaValue nexusResult;

    /** Runs one agent chunk in a fresh Script and returns its captured result. */
    public static String lua(String source) {
        Script script = new Script(source, 0, "agent");
        Globals globals = script.globals2;
        try {
            byte[] bytes = source.getBytes("UTF-8");
            globals.getLuaValue(new ByteArrayInputStream(bytes), "@nexus-link", "t", globals);
        } catch (Throwable e) {
            throw new RuntimeException(e.getMessage() == null ? e.toString() : e.getMessage(), e);
        }
        return luaExec(script);
    }

    /** Runs a script file from the device the way the execute dialog does. */
    public static String luaFile(String path) {
        File file = new File(path);
        if (!file.isFile()) {
            throw new RuntimeException("no such file: " + path);
        }
        return luaExec(new Script(file, 0, "agent"));
    }

    private static String luaExec(Script script) {
        script.nexusResult = null;
        MainService service = MainService.instance;
        if (service != null && service.script2 != null) {
            Script busy = service.script2;
            if (busy.thread != null && busy.thread.isAlive()) {
                throw new RuntimeException("another script is already running: "
                        + luaBusyLabel());
            }
        }
        if (service != null) {
            service.script2 = script;
        }
        script.getStart();
        Thread thread = script.thread;
        while (thread.isAlive()) {
            try {
                thread.join(50L);
            } catch (InterruptedException e) {
                thread.interrupt();
                throw new RuntimeException("agent run interrupted");
            }
        }
        if (MainService.instance != null && MainService.instance.script2 == script) {
            MainService.instance.script2 = null;
        }
        org.vekendian.nexus.lua.LuaValue result = script.nexusResult;
        if (result != null) {
            return result.toString();
        }
        String log = script.scriptLogger.toString().trim();
        if (log.length() == 0) {
            log = "agent script ended without a result";
        }
        throw new RuntimeException(log);
    }

    /** Label of the script the user is running, or null when free. */
    public static String luaBusyLabel() {
        MainService service = MainService.instance;
        if (service == null) {
            return null;
        }
        Script script = service.script2;
        if (script == null) {
            return null;
        }
        Thread thread = script.thread;
        if (thread == null || !thread.isAlive()) {
            return null;
        }
        Object src = script.file3;
        String name = src instanceof File ? ((File) src).getName()
                : (script.text4 != null && !"agent".equals(script.text4) ? script.text4 : "script");
        return name == null ? "" : name;
    }

    void handleZ2(String message) {
        this.scriptLogger.handleBytes("\n");
        this.scriptLogger.handleBytes(message);
        this.scriptLogger.handleBytes("\n");
    }

    void handleA3(boolean isError, String message) {
        if (isError) {
            this.scriptLogger.handleBytes("err: ");
        }
        this.scriptLogger.handleBytes(message);
        this.scriptLogger.handleBytes("\n");
    }

    public void handleNotifyAll2(byte requestId, String response) {
        String mismatchMessage;
        byte offset = (byte) (requestId - 20);
        byte scriptId = (byte) (offset / 20);
        byte seq = (byte) (offset % 20);
        if (this.byteValue3 != scriptId) {
            mismatchMessage = "callNotify id mismatch: " + ((int) this.byteValue3) + " != " + ((int) scriptId) + "; " + ((int) seq) + "; " + ((int) requestId) + "; " + response;
        } else {
            byte currentSeq = this.byteValue4;
            if (currentSeq == seq) {
                synchronized (this) {
                    try {
                        currentSeq = this.byteValue4;
                        if (currentSeq == seq) {
                            this.text9 = response;
                            notifyAll();
                            return;
                        }
                    } catch (Throwable e) {
                        throw e;
                    }
                }
            }
            mismatchMessage = "callNotify seq mismatch: " + ((int) currentSeq) + " != " + ((int) seq) + "; " + ((int) scriptId) + "; " + ((int) requestId) + "; " + response;
        }
        WriteHelper.getD(mismatchMessage);
    }

    @Override
    public LuaValue call(LuaValue modname, LuaValue env) {
        Context context = Tools.getContext2();
        ArrayList constList = (this.intValue10 & 4) != 0 ? new ArrayList() : null;
        LuaTable gg = new LuaTable(0, 128);
        StringBuilder sb = new StringBuilder();
        sb.append("");
        float f2 = 1;
        sb.append((108.3f * f2) - 6.9f);
        gg.handleB2("VERSION", sb.toString());
        gg.handleA2("VERSION_INT", CollectDataToHelper.getD());
        gg.handleA2("BUILD", (int) (((f2 * 16409.7f) - 254.7f) + 0.5f));
        gg.handleB2("PACKAGE", Tools.getC0());
        gg.handleA2("ANDROID_SDK_INT", Build.VERSION.SDK_INT);
        gg.handleB2("FILES_DIR", Tools.getFile2().getAbsolutePath());
        gg.handleB2("CACHE_DIR", Tools.getFile().getAbsolutePath());
        try {
            gg.handleB2("EXT_FILES_DIR", context.getExternalFilesDir(null).getAbsolutePath());
        } catch (Throwable e) {
            WriteHelper.getL("Failed set EXT_FILES_DIR for script", e);
            gg.handleB2("EXT_FILES_DIR", Tools.getFile2().getAbsolutePath());
        }
        try {
            gg.handleB2("EXT_CACHE_DIR", context.getExternalCacheDir().getAbsolutePath());
        } catch (Throwable e) {
            WriteHelper.getL("Failed set EXT_CACHE_DIR for script", e);
            gg.handleB2("EXT_CACHE_DIR", Tools.getFile().getAbsolutePath());
        }
        gg.handleB2("EXT_STORAGE", Tools.getSubstring());
        handleLuaTable(gg, constList);
        gg.handleC2("require", new Require(this));
        gg.handleC2("toast", new Toast());
        gg.handleC2("alert", new Script$alert());
        gg.handleC2("prompt", new Script$prompt(this));
        gg.handleC2("choice", new Script$choice());
        gg.handleC2("multiChoice", new Script$multiChoice());
        gg.handleC2("isVisible", new Script$isVisible());
        gg.handleC2("setVisible", new SetVisible(this));
        gg.handleC2("getActiveTab", new GetActiveTab());
        gg.handleC2("showUiButton", new ShowUiButton(this));
        gg.handleC2("hideUiButton", new HideUiButton(this));
        gg.handleC2("isClickedUiButton", new IsClickedUiButton());
        GetTargetPackage script$getTargetPackage = new GetTargetPackage();
        gg.handleC2("getTargetPackage", script$getTargetPackage);
        gg.handleC2("getTargetInfo", new GetTargetInfo());
        gg.handleC2("isPackageInstalled", new IsPackageInstalled());
        gg.handleC2("processKill", new ProcessKill(this));
        gg.handleC2("saveVariable", new Script$saveVariable(this));
        gg.handleC2("makeRequest", new MakeRequest(this));
        GetResultsCount script$getResultsCount = new GetResultsCount();
        gg.handleC2("getResultsCount", script$getResultsCount);
        gg.handleC2("getResults", new Script$getResults(this));
        gg.handleC2("editAll", new EditAll(this));
        gg.handleC2("clearResults", new ClearResults(this));
        gg.handleC2("removeResults", new Script$removeResults(this));
        gg.handleC2("loadResults", new Script$loadResults(this));
        gg.handleC2("getSelectedResults", new GetSelectedResults(this));
        gg.handleC2("setValues", new Script$setValues(this));
        gg.handleC2("getValues", new Script$getValues(this));
        gg.handleC2("getValuesRange", new Script$getValuesRange(this));
        gg.handleC2("processPause", new ProcessPause(this));
        gg.handleC2("processResume", new ProcessResume(this));
        gg.handleC2("processToggle", new ProcessToggle(this));
        gg.handleC2("isProcessPaused", new IsProcessPaused());
        gg.handleC2("timeJump", new TimeJump(this));
        gg.handleC2("setSpeed", new SetSpeed(this));
        gg.handleC2("getSpeed", new GetSpeed());
        gg.handleC2("unrandomizer", new Unrandomizer(this));
        gg.handleC2("gotoAddress", new GotoAddress());
        gg.handleC2("getSelectedElements", new GetSelectedElements(this));
        gg.handleC2("getRanges", new GetRanges());
        gg.handleC2("setRanges", new SetRanges(this));
        gg.handleC2("copyMemory", new CopyMemory(this));
        gg.handleC2("dumpMemory", new DumpMemory(this));
        gg.handleC2("loadList", new LoadList(this));
        gg.handleC2("saveList", new SaveList(this));
        gg.handleC2("clearList", new ClearList(this));
        gg.handleC2("addListItems", new Script$addListItems(this));
        gg.handleC2("getListItems", new GetListItems(this));
        gg.handleC2("removeListItems", new Script$removeListItems(this));
        gg.handleC2("getSelectedListItems", new GetSelectedListItems(this));
        gg.handleC2("searchNumber", new Script$searchNumber(this));
        gg.handleC2("refineNumber", new Script$refineNumber(this));
        gg.handleC2("searchAddress", new Script$searchAddress(this));
        gg.handleC2("refineAddress", new Script$refineAddress(this));
        gg.handleC2("startFuzzy", new Script$startFuzzy(this));
        gg.handleC2("searchFuzzy", new Script$searchFuzzy(this));
        SearchPointer script$searchPointer = new SearchPointer(this);
        gg.handleC2("searchPointer", script$searchPointer);
        gg.handleC2("sleep", new Script$sleep());
        gg.handleC2("copyText", new CopyText());
        gg.handleC2("disasm", new Disasm(this));
        gg.handleC2("getLine", new GetLine(this));
        gg.handleC2("getFile", new GetFile(this));
        gg.handleC2("bytes", new Bytes(this));
        gg.handleC2("skipRestoreState", new SkipRestoreState(this));
        gg.handleC2("getRangesList", new GetRangesList(this));
        gg.handleC2("allocatePage", new AllocatePage(this));
        gg.handleC2("getLocale", new GetLocale(this));
        gg.handleC2("numberToLocale", new NumberToLocale(this));
        gg.handleC2("numberFromLocale", new NumberFromLocale(this));
        gg.handleXmD2(LuaValue.getLuaString11("SIGN_INEQUAL").getLuaString9(), LuaValue.getLuaLong(268435456L));
        gg.handleXmD2(LuaValue.getLuaString11("SIGN_SMALLER").getLuaString9(), LuaValue.getLuaLong(134217728L));
        gg.handleXmD2(LuaValue.getLuaString11("SIGN_LARGER").getLuaString9(), LuaValue.getLuaLong(67108864L));
        gg.handleXmD2(LuaValue.getLuaString11("getSelectedPackage").getLuaString9(), script$getTargetPackage);
        gg.handleXmD2(LuaValue.getLuaString11("getResultCount").getLuaString9(), script$getResultsCount);
        gg.handleXmD2(LuaValue.getLuaString11("internal1").getLuaString9(), new Script$internal1(this));
        gg.handleXmD2(LuaValue.getLuaString11("internal2").getLuaString9(), new Script$internal2(this));
        gg.handleXmD2(LuaValue.getLuaString11("internal3").getLuaString9(), script$searchPointer);
        // The script API table is Nexus's: bind it as `nexus` and keep `gg`
        // as a mirror of the same table so existing GameGuardian scripts keep
        // working unchanged.
        env.handleI2("nexus", gg);
        env.getLuaValue29("package").getLuaValue29("loaded").handleI2("nexus", gg);
        env.handleI2("gg", gg);
        env.getLuaValue29("package").getLuaValue29("loaded").handleI2("gg", gg);
        String principal;
        if ("agent".equals(this.text4)) {
            principal = "agent";
        } else if (this.file3 instanceof File) {
            principal = ((File) this.file3).getAbsolutePath();
        } else {
            Object src = this.file3;
            principal = "script:" + Integer.toHexString(src == null ? 0 : src.toString().hashCode());
        }
        org.vekendian.nexus.lua.NexusLua.install(principal, env);
        LuaValue osLib = env.getLuaValue29("os");
        osLib.handleI2("exit", new Exit());
        osLib.handleI2("remove", new Wrap(this, "os.remove", osLib.getLuaValue29("remove"), 1));
        osLib.handleI2("rename", new Wrap(this, "os.rename", osLib.getLuaValue29("rename"), 2));
        osLib.handleI2("tmpname", new Wrap(this, "os.tmpname", osLib.getLuaValue29("tmpname"), 0));
        LuaValue stringLib = env.getLuaValue29("string");
        stringLib.handleI2("format", new Format(stringLib.getLuaValue29("format")));
        stringLib.handleI2("dump", new Wrap(this, "string.dump", stringLib.getLuaValue29("dump"), 1));
        LuaValue ioLib = env.getLuaValue29("io");
        ioLib.handleI2("open", new Wrap(this, "io.open", ioLib.getLuaValue29("open"), 2));
        ioLib.handleI2("input", new Wrap(this, "io.input", ioLib.getLuaValue29("input"), 1));
        ioLib.handleI2("output", new Wrap(this, "io.output", ioLib.getLuaValue29("output"), 1));
        ioLib.handleI2("tmpfile", new Wrap(this, "io.tmpfile", ioLib.getLuaValue29("tmpfile"), 0));
        ioLib.handleI2("lines", new Wrap(this, "io.lines", ioLib.getLuaValue29("lines"), 1));
        LuaValue debugLib = env.getLuaValue29("debug");
        debugLib.handleI2("debug", new Wrap(this, "debug.debug", debugLib.getLuaValue29("debug"), 0));
        debugLib.handleI2("gethook", new Wrap(this, "debug.gethook", debugLib.getLuaValue29("gethook"), 1));
        debugLib.handleI2("getinfo", new Wrap(this, "debug.getinfo", debugLib.getLuaValue29("getinfo"), 3));
        debugLib.handleI2("getlocal", new Wrap(this, "debug.getlocal", debugLib.getLuaValue29("getlocal"), 3));
        debugLib.handleI2("getmetatable", new Wrap(this, "debug.getmetatable", debugLib.getLuaValue29("getmetatable"), 1));
        debugLib.handleI2("getregistry", new Wrap(this, "debug.getregistry", debugLib.getLuaValue29("getregistry"), 0));
        debugLib.handleI2("getupvalue", new Wrap(this, "debug.getupvalue", debugLib.getLuaValue29("getupvalue"), 2));
        debugLib.handleI2("getuservalue", new Wrap(this, "debug.getuservalue", debugLib.getLuaValue29("getuservalue"), 1));
        debugLib.handleI2("sethook", new Wrap(this, "debug.sethook", debugLib.getLuaValue29("sethook"), 4));
        debugLib.handleI2("setlocal", new Wrap(this, "debug.setlocal", debugLib.getLuaValue29("setlocal"), 4));
        debugLib.handleI2("setmetatable", new Wrap(this, "debug.setmetatable", debugLib.getLuaValue29("setmetatable"), 2));
        debugLib.handleI2("setupvalue", new Wrap(this, "debug.setupvalue", debugLib.getLuaValue29("setupvalue"), 3));
        debugLib.handleI2("setuservalue", new Wrap(this, "debug.setuservalue", debugLib.getLuaValue29("setuservalue"), 2));
        debugLib.handleI2("traceback", new Wrap(this, "debug.traceback", debugLib.getLuaValue29("traceback"), 3));
        debugLib.handleI2("upvalueid", new Wrap(this, "debug.upvalueid", debugLib.getLuaValue29("upvalueid"), 2));
        debugLib.handleI2("upvaluejoin", new Wrap(this, "debug.upvaluejoin", debugLib.getLuaValue29("upvaluejoin"), 4));
        this.scriptConsts = constList != null ? getStartsWith(constList) : new Script$Consts();
        return gg;
    }

    void runK3() {
        handleByteValue(this.byteValue3);
    }

    @Override
    public boolean isM(String pathname, boolean readOnly) {
        String absolutePath = getAbsolutePath(new File(pathname));
        String filesDirPath = this.text6;
        if (filesDirPath == null) {
            filesDirPath = getAbsolutePath(Tools.getMkdirs2());
            this.text6 = filesDirPath;
        }
        if (isCharAt(absolutePath, filesDirPath)) {
            return true;
        }
        String cacheDirPath = this.text7;
        if (cacheDirPath == null) {
            cacheDirPath = getAbsolutePath(Tools.getMkdirs());
            this.text7 = cacheDirPath;
        }
        if (isCharAt(absolutePath, cacheDirPath)) {
            return true;
        }
        String appPath = this.text8;
        if (appPath == null) {
            appPath = getAbsolutePath(SkipHelper.getClass2(MainService.TEXT));
            this.text8 = appPath;
        }
        if (isCharAt(appPath, absolutePath)) {
            return true;
        }
        if (readOnly) {
            return false;
        }
        Object source = this.file3;
        if (!(source instanceof File)) {
            return false;
        }
        String scriptPath = this.text5;
        if (scriptPath == null) {
            scriptPath = getAbsolutePath((File) source);
            this.text5 = scriptPath;
        }
        return isCharAt(scriptPath, absolutePath);
    }

    byte getT3() {
        int counter = this.intValue11;
        this.intValue11 = counter + 1;
        byte seq = (byte) (counter % 20);
        this.byteValue4 = seq;
        return (byte) (seq + (this.byteValue3 * 20) + 20);
    }

    public Script getScript() {
        return getInterrupt(1);
    }

    public Script getInterrupt(int i) {
        this.intValue12 = i;
        this.thread.interrupt();
        return this;
    }

    void runY3() {
        this.flag3 = false;
        this.byteValue5 = getJ3(this.byteValue5);
    }

    boolean isExists(File file) {
        if (!file.exists()) {
            return false;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            int validLines = 0;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                String trimmed = line.trim();
                if (trimmed.length() != 0) {
                    if (validLines == 0) {
                        try {
                            Integer.parseInt(trimmed);
                            validLines = 1;
                        } catch (Throwable unused) {
                        }
                    } else {
                        if (trimmed.split("\\|").length < 10) {
                            validLines = -validLines;
                            break;
                        }
                        validLines++;
                    }
                }
            }
            bufferedReader.close();
            return validLines > 1;
        } catch (IOException e) {
            WriteHelper.getG("Failed detect", e);
            return false;
        }
    }

    /**
     * Collects the script output in an unlinked temporary file (falling back to memory) and returns
     * its last 256 KiB once, when the script ends.
     */
    public static class Logger {

        OutputStream outputStream;

        FileInputStream fileInputStream2;

        StringBuilder stringBuilder;

        int intValue;

        Logger() {
            BufferedOutputStream tempOut;
            FileInputStream tempIn = null;
            StringBuilder memoryBuffer = null;
            try {
                File tempFile = new File(Tools.getFile2(), System.currentTimeMillis() + ".tmp");
                tempFile.createNewFile();
                tempOut = new BufferedOutputStream(new FileOutputStream(tempFile));
                try {
                    tempIn = new FileInputStream(tempFile);
                    try {
                        tempFile.delete();
                    } catch (Throwable e) {
                        WriteHelper.getThrowable(e);
                        memoryBuffer = new StringBuilder();
                    }
                } catch (Throwable e) {
                    tempIn = null;
                    WriteHelper.getThrowable(e);
                    memoryBuffer = new StringBuilder();
                }
            } catch (Throwable e) {
                tempOut = null;
                tempIn = null;
            }
            this.stringBuilder = memoryBuffer;
            this.outputStream = tempOut;
            this.fileInputStream2 = tempIn;
            this.intValue = 0;
        }

        public void handleBytes(String text) {
            StringBuilder buffer = this.stringBuilder;
            if (buffer != null) {
                buffer.append(text);
                return;
            }
            try {
                byte[] bytes = text.getBytes();
                this.outputStream.write(bytes);
                this.intValue += bytes.length;
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }

        public String toString() {
            int totalSize = this.intValue;
            if (totalSize < 0) {
                return "must be called only once";
            }
            StringBuilder buffer = this.stringBuilder;
            if (buffer != null) {
                return buffer.toString();
            }
            try {
                this.intValue = -1;
                this.outputStream.close();
                int readSize = 262144;
                if (totalSize > 262144) {
                    this.fileInputStream2.skip(totalSize - 262144);
                } else {
                    readSize = totalSize;
                }
                byte[] bytes = new byte[readSize];
                int bytesRead = this.fileInputStream2.read(bytes);
                this.fileInputStream2.close();
                WriteHelper.getD("Log script size: read = " + bytesRead + "; used = " + readSize + "; full = " + totalSize);
                return bytesRead > 0 ? new String(bytes, 0, bytesRead) : "";
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                return "";
            }
        }
    }

    /** {@code os} library that silently ignores remove/rename of files the script is not allowed to touch. */
    static final class OsLibSafe extends OsLib {
        final Script script33;

        OsLibSafe(Script script) {
            this.script33 = script;
        }

        @Override
        protected void handleXmR3(String path) throws IOException {
            if (this.script33.isM(path, false)) {
                return;
            }
            super.handleXmR3(path);
        }

        @Override
        protected void handleXmS3(String oldPath, String newPath) throws IOException {
            if (this.script33.isM(oldPath, false) || this.script33.isM(newPath, false)) {
                return;
            }
            super.handleXmS3(oldPath, newPath);
        }
    }

    /** Script stdout/stderr: forwards each line to the script output and to the app log. */
    static class ScriptPrintStream extends LineSplittingPrintStream {

        final boolean flag;

        final Script script2;

        public ScriptPrintStream(Script script, boolean isError) {
            this.script2 = script;
            this.flag = isError;
        }

        @Override
        protected void onLine(String text) {
            this.script2.handleA3(this.flag, text);
            String logLine = "script: " + text;
            if (this.flag) {
                WriteHelper.getI(logLine);
            } else {
                WriteHelper.getD(logLine);
            }
        }
    }

    static final class AllocatePage extends Script$BusyApiFunction {
        final Script script3;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AllocatePage(Script script) {
            super(script);
            this.script3 = script;
        }

        @Override
        protected int getY2() {
            return 2;
        }

        @Override
        protected Varargs getAllocateFail() {
            long result = Script.longValue3;
            if (-1024 >= result || result > 0) {
                return LuaValue.getLuaLong(Script.longValue3);
            }
            return LuaValue.getLuaString11(DHelper.getF(R.string.allocate_fail) + ' ' + (-result));
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            int mode = varargs.getY3(1, 6);
            long address = varargs.getA0(2, 0L);
            Script.longValue3 = 0L;
            MainService.instance.exitHelper.handleF(this.script3.getT3(), address, mode);
            return null;
        }

        @Override
        protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
            if (argIndex != 1) {
                if (argIndex == 2 && arg.isXmJ1()) {
                    return Script$ApiFunction.isWriter2(writer, arg);
                }
            } else if (arg.isXmH1()) {
                return Script$ApiFunction.isWriter(writer, this.script3.scriptConsts.scriptConstArray7, arg);
            }
            return super.isRethrow(writer, argIndex, arg);
        }

        @Override
        String getReplace() {
            return "gg.allocatePage([int mode = gg.PROT_READ | gg.PROT_EXEC [, long address = 0]) -> long || string with error";
        }
    }

    static final class Bytes extends Script$ApiFunction {
        final Script script6;

        Bytes(Script script) {
            this.script6 = script;
        }

        @Override
        protected int getY2() {
            return 2;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            try {
                byte[] bytes = varargs.getE(1).getBytes(varargs.getZ3(2, "UTF-8"));
                LuaTable result = new LuaTable();
                int length = bytes.length;
                result.handleXmR1(length);
                int index = 0;
                while (index < length) {
                    int luaIndex = index + 1;
                    result.handleXmY1(luaIndex, LuaValue.getLuaLong(bytes[index] & 255));
                    index = luaIndex;
                }
                return result;
            } catch (UnsupportedEncodingException e) {
                throw new LuaValueException(e);
            }
        }

        @Override
        String getReplace() {
            return "gg.bytes(string text [, string encoding = 'UTF-8']) -> table";
        }
    }

    static final class ClearList extends Script$ApiFunction {
        final Script script7;

        ClearList(Script script) {
            this.script7 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            try {
                MainService.instance.savedListAdapter5.clearAll();
                return LuaValue.LUA_BOOLEAN;
            } catch (Throwable e) {
                WriteHelper.getL("Failed clear list", e);
                return LuaValue.getLuaString11(Script.getV3(e));
            }
        }

        @Override
        String getReplace() {
            return "gg.clearList() -> true || string with error";
        }
    }

    static final class ClearResults extends Script$ApiFunction {
        final Script script8;

        ClearResults(Script script) {
            this.script8 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            Script script = this.script8;
            script.byteValue5 = Script.getJ3(script.byteValue5);
            MainService.instance.handleN(this.script8.getT3());
            return LuaValue.LUA_VALUE5;
        }

        @Override
        String getReplace() {
            return "gg.clearResults() -> nil";
        }
    }

    static final class CopyMemory extends Script$BusyApiFunction {
        final Script script9;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        CopyMemory(Script script) {
            super(script);
            this.script9 = script;
        }

        @Override
        protected int getY2() {
            return 3;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            MainService.instance.exitHelper.handleP(this.script9.getT3(), varargs.getF(1), varargs.getF(2), varargs.getD(3));
            return null;
        }

        @Override
        protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
            return ((argIndex == 1 || argIndex == 2) && arg.isXmJ1()) ? Script$ApiFunction.isWriter2(writer, arg) : super.isRethrow(writer, argIndex, arg);
        }

        @Override
        String getReplace() {
            return "gg.copyMemory(long from, long to, int bytes) -> true || string with error";
        }
    }

    static final class CopyText extends Script$ApiFunction {
        CopyText() {
        }

        @Override
        protected int getY2() {
            return 2;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            String text = varargs.getE(1);
            if (varargs.isV(2, true)) {
                text = Script.getD3(text);
            }
            Tools.handleZ(DHelper.getG(text));
            return LuaValue.LUA_VALUE5;
        }

        @Override
        String getReplace() {
            return "gg.copyText(string text [, bool fixLocale = true]) -> nil";
        }
    }

    static final class Disasm extends Script$ApiFunction {
        final Script script10;

        Disasm(Script script) {
            this.script10 = script;
        }

        @Override
        protected int getY2() {
            return 3;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            long address = varargs.getF(2);
            int asmType = varargs.getD(1);
            if (asmType == 7) {
                LuaValue arg = varargs.getLuaValue37(3);
                String text;
                if (arg instanceof LuaString) {
                    text = org.vekendian.nexus.disasm.X86Disasm.disasmHex(address, arg.getIndexOf4());
                } else {
                    text = org.vekendian.nexus.disasm.X86Disasm.disasmInt(address, varargs.getD(3));
                }
                if (text != null) {
                    return LuaString.getBytes(text);
                }
                return LuaValue.getLuaValue22(1, "gg.disasm", "x86_64 disassembler unavailable");
            }
            int opcode = varargs.getD(3);
            if (asmType == 4) {
                return LuaString.getBytes(AsmFailedHelper3.getReplace(new AsmFailedHelper3(), address, opcode));
            }
            if (asmType == 5) {
                return LuaString.getBytes(AsmFailedHelper3.getReplace2(new AsmFailedHelper3(), address, opcode));
            }
            if (asmType == 6) {
                StringBuilder sb = new StringBuilder();
                AsmFailedHelper.getGgPart1(AsmFailedHelper.getArray(), address, opcode, sb);
                return LuaString.getBytes(sb.toString());
            }
            return LuaValue.getLuaValue22(1, "gg.disasm", "unknown type: " + varargs.getD(1));
        }

        @Override
        protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
            if (argIndex != 1) {
                if ((argIndex == 2 || argIndex == 3) && arg.isXmJ1()) {
                    return Script$ApiFunction.isWriter2(writer, arg);
                }
            } else if (arg.isXmH1()) {
                return Script$ApiFunction.isWriter(writer, this.script10.scriptConsts.scriptConstArray10, arg);
            }
            return super.isRethrow(writer, argIndex, arg);
        }

        @Override
        String getReplace() {
            return "gg.disasm(int type, long address, int opcode) -> string";
        }
    }

    static final class DumpMemory extends Script$BusyApiFunction {
        final Script script11;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        DumpMemory(Script script) {
            super(script);
            this.script11 = script;
        }

        @Override
        protected int getY2() {
            return 4;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            MainService mainService = MainService.instance;
            ToolsHelperProcessName process = mainService.z1_d3;
            String packageName = process == null ? "unknown" : process.text3;
            if (!mainService.isA1()) {
                return LuaValue.getLuaString11(DHelper.getF(R.string.busy_dialog_fail));
            }
            mainService.exitHelper.handleBytes2(this.script11.getT3(), varargs.getF(1), varargs.getF(2), varargs.getY3(4, 0), varargs.getE(3), packageName);
            return null;
        }

        @Override
        protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
            if (argIndex == 1 || argIndex == 2) {
                if (arg.isXmJ1()) {
                    return Script$ApiFunction.isWriter2(writer, arg);
                }
            } else if (argIndex == 4 && arg.isXmH1()) {
                return Script$ApiFunction.isWriter(writer, this.script11.scriptConsts.scriptConstArray9, arg);
            }
            return super.isRethrow(writer, argIndex, arg);
        }

        @Override
        String getReplace() {
            return "gg.dumpMemory(long from, long to, string dir [, int flags = nil]) -> true || string with error";
        }
    }

    static final class Exit extends VarArgFunction {
        Exit() {
        }

        @Override
        public Varargs invoke(Varargs varargs) {
            throw new OsExit(varargs.getY3(1, 0));
        }
    }

    static final class Format extends VarArgFunction {
        final LuaValue luaValue2;

        public Format(LuaValue luaValue) {
            this.luaValue2 = luaValue;
        }

        @Override
        public Varargs invoke(Varargs varargs) {
            return this.luaValue2.invoke(LuaValue.getVarargs23(LuaValue.getLuaString11(DHelper.getG(varargs.getE(1)).replace("%,d", "%d")), varargs.getVarargs29(2)));
        }
    }

    static final class GetActiveTab extends Script$ApiFunction {
        GetActiveTab() {
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            return LuaValue.getLuaLong(MainService.instance.getCurrentTab2());
        }

        @Override
        String getReplace() {
            return "gg.getActiveTab() -> int";
        }
    }

    static final class GetFile extends Script$DebugFunction {
        final Script script13;

        GetFile(Script script) {
            this.script13 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            String fileName;
            LuaClosure luaClosure = this.luaClosure3;
            if (luaClosure == null) {
                fileName = "?";
            } else {
                String sourcePath = luaClosure.text12;
                if (sourcePath != null) {
                    fileName = sourcePath;
                } else {
                    LuaStringHelper4 prototype = luaClosure.hVar3;
                    if (prototype != null) {
                        LuaString source = prototype.luaString2;
                        fileName = source != null ? source.getIndexOf4() : "??";
                    } else {
                        fileName = "???";
                    }
                }
            }
            if (fileName.startsWith("@")) {
                fileName = fileName.substring(1);
            }
            return LuaValue.getLuaString11(fileName);
        }

        @Override
        String getReplace() {
            return "gg.getFile() -> string";
        }
    }

    static final class GetLine extends Script$DebugFunction {
        final Script script14;

        GetLine(Script script) {
            this.script14 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            LuaStringHelper4 prototype;
            LuaClosure luaClosure = this.luaClosure3;
            int line = -1;
            if (luaClosure != null && (prototype = luaClosure.hVar3) != null && prototype.intArray2 != null && luaClosure.intValue24 >= 0) {
                int pc = this.luaClosure3.intValue24;
                LuaClosure luaClosure2 = this.luaClosure3;
                int[] lineInfo = luaClosure2.hVar3.intArray2;
                if (pc < lineInfo.length) {
                    line = lineInfo[luaClosure2.intValue24];
                }
            }
            return LuaValue.getLuaLong(line);
        }

        @Override
        String getReplace() {
            return "gg.getLine() -> int";
        }
    }

    static final class GetLocale extends Script$ApiFunction {
        final Script script16;

        GetLocale(Script script) {
            this.script16 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            return LuaValue.getLuaString11(DHelper.getF(R.string.lang_code).replace("~", ""));
        }

        @Override
        String getReplace() {
            return "gg.getLocale() -> string";
        }
    }

    static final class GetRanges extends Script$ApiFunction {
        GetRanges() {
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            return LuaValue.getLuaLong(Config.searchRanges);
        }

        @Override
        String getReplace() {
            return "gg.getRanges() -> int";
        }
    }

    static final class GetRangesList extends Script$ApiFunction {
        final Script script17;

        GetRangesList(Script script) {
            this.script17 = script;
        }

        @Override
        protected int getY2() {
            return 1;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            Pattern filterPattern;
            int luaIndex = 1;
            String regex = varargs.getZ3(1, "");
            if (regex.length() > 0) {
                regex = Tools.getReplace2(regex);
            }
            LuaTable result = new LuaTable();
            if (regex.length() > 0) {
                try {
                    filterPattern = Pattern.compile(regex);
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                    filterPattern = null;
                }
            } else {
                filterPattern = null;
            }
            LuaString stateKey = LuaString.getBytes("state");
            LuaString startKey = LuaString.getBytes("start");
            LuaString endKey = LuaString.getBytes("end");
            LuaString typeKey = LuaString.getBytes("type");
            LuaString nameKey = LuaString.getBytes("name");
            LuaString internalNameKey = LuaString.getBytes("internalName");
            for (RegionListPointerUnknown region : RegionList.getList()) {
                String internalName = region.getA();
                if (filterPattern == null || filterPattern.matcher(internalName).find()) {
                    LuaTable entry = new LuaTable(0, 6);
                    entry.handleXmD2(stateKey, LuaValue.getLuaString11(region.getCharSequence().toString()));
                    entry.handleXmD2(startKey, LuaValue.getLuaLong(region.longValue));
                    entry.handleXmD2(endKey, LuaValue.getLuaLong(region.longValue2));
                    entry.handleXmD2(typeKey, LuaValue.getLuaString11(region.getF()));
                    entry.handleXmD2(nameKey, LuaValue.getLuaString11(region.getText2()));
                    entry.handleXmD2(internalNameKey, LuaValue.getLuaString11(internalName));
                    result.handleXmE2(luaIndex, entry);
                    luaIndex++;
                }
            }
            return result;
        }

        @Override
        String getReplace() {
            return "gg.getRangesList([string filter = '']) -> table";
        }
    }

    static final class GetResultsCount extends Script$ApiFunction {
        GetResultsCount() {
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            return LuaValue.getLuaLong(MainService.instance.longValue4);
        }

        @Override
        String getReplace() {
            return "gg.getResultsCount() -> long";
        }
    }

    static final class GetSelectedElements extends Script$ApiFunction {
        final Script script19;

        GetSelectedElements(Script script) {
            this.script19 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            MemoryEditorAdapter memoryAdapter = MainService.instance.serviceMemoryItemAdapter;
            boolean[] selected = memoryAdapter.getCheckedPositions();
            LuaTable result = new LuaTable();
            int luaIndex = 1;
            for (int index = 0; index < selected.length; index++) {
                try {
                    if (selected[index]) {
                        int nextLuaIndex = luaIndex + 1;
                        try {
                            result.handleXmY1(luaIndex, LuaLong.getXmI2(memoryAdapter.getAddressAt(index)));
                        } catch (IndexOutOfBoundsException unused) {
                        }
                        luaIndex = nextLuaIndex;
                    }
                } catch (IndexOutOfBoundsException e) {
                }
            }
            return result;
        }

        @Override
        String getReplace() {
            return "gg.getSelectedElements() -> table || string with error";
        }
    }

    static final class GetSelectedListItems extends Script$ApiFunction {
        final Script script20;

        GetSelectedListItems(Script script) {
            this.script20 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            NumberNameHelper4 item;
            CheckedLongSparseArray listItems = MainService.instance.savedListAdapter5.getSavedItems();
            LuaTable result = new LuaTable();
            int luaIndex = 1;
            for (int index = 0; index < listItems.size(); index++) {
                try {
                    if (listItems.isCheckedAt(index) && (item = (NumberNameHelper4) listItems.valueAt(index)) != null) {
                        int nextLuaIndex = luaIndex + 1;
                        try {
                            result.handleXmY1(luaIndex, Script.getLuaTable5(item));
                        } catch (IndexOutOfBoundsException unused) {
                        }
                        luaIndex = nextLuaIndex;
                    }
                } catch (IndexOutOfBoundsException e) {
                }
            }
            return result;
        }

        @Override
        String getReplace() {
            return "gg.getSelectedListItems() -> table || string with error";
        }
    }

    static final class GetSelectedResults extends Script$ApiFunction {
        final Script script21;

        GetSelectedResults(Script script) {
            this.script21 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            NumberNameHelper item;
            SearchResultList results = MainService.instance.arraycopyHelper;
            LuaTable result = new LuaTable();
            int luaIndex = 1;
            for (int index = 0; index < results.size(); index++) {
                try {
                    if (results.isSelected(index) && (item = results.get(index, null)) != null) {
                        int nextLuaIndex = luaIndex + 1;
                        try {
                            result.handleXmY1(luaIndex, Script.getLuaTable4(null, item));
                        } catch (IndexOutOfBoundsException unused) {
                        }
                        luaIndex = nextLuaIndex;
                    }
                } catch (IndexOutOfBoundsException e) {
                }
            }
            return result;
        }

        @Override
        String getReplace() {
            return "gg.getSelectedResults() -> table || string with error";
        }
    }

    static final class GetSpeed extends Script$ApiFunction {
        GetSpeed() {
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            return LuaValue.getLuaNumber2(MainService.instance.getG());
        }

        @Override
        String getReplace() {
            return "gg.getSpeed() -> double";
        }
    }

    static final class GetTargetInfo extends Script$ApiFunction {
        GetTargetInfo() {
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
    Throwable e = null;
    Throwable th = null;
            LuaValue result;
            ActivityInfo[] activityInfoArr;
            LuaValue nilResult = LuaValue.LUA_VALUE5;
            ToolsHelperProcessName process = MainService.instance.z1_d3;
            if (process != null) {
                String packageName = process.text3;
                try {
                    PackageInfo packageInfo = Tools.getToolsA0(packageName, 1);
                    if (packageInfo == null) {
                        return nilResult;
                    }
                    LuaTable info = new LuaTable();
                    info.handleB2("packageName", process.text3);
                    info.handleB2("cmdLine", process.text);
                    info.handleB2("name", process.text2);
                    info.handleB2("nativeLibraryDir", process.text4);
                    info.handleA2("pid", process.intValue);
                    info.handleA2("uid", process.intValue2);
                    info.handleC2("x64", process.flag4 ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2);
                    info.handleA2("RSS", process.intValue5);
                    info.handleZ1("firstInstallTime", packageInfo.firstInstallTime);
                    info.handleZ1("lastUpdateTime", packageInfo.lastUpdateTime);
                    String packageName2 = packageInfo.packageName;
                    if (packageName2 != null) {
                        info.handleB2("packageName", packageName2);
                    }
                    String sharedUserId = packageInfo.sharedUserId;
                    if (sharedUserId != null) {
                        info.handleB2("sharedUserId", sharedUserId);
                    }
                    info.handleA2("sharedUserLabel", packageInfo.sharedUserLabel);
                    info.handleA2("versionCode", packageInfo.versionCode);
                    String versionName = packageInfo.versionName;
                    if (versionName != null) {
                        info.handleB2("versionName", versionName);
                    }
                    PackageManager pm = Tools.getPackageManager2();
                    if (packageInfo.activities == null || pm == null) {
                        result = nilResult;
                    } else {
                        LuaTable activityList = new LuaTable();
                        ActivityInfo[] activities = packageInfo.activities;
                        int length = activities.length;
                        int activityIndex = 0;
                        int luaIndex = 1;
                        while (activityIndex < length) {
                            ActivityInfo activityInfo = activities[activityIndex];
                            if (activityInfo == null) {
                                result = nilResult;
                                activityInfoArr = activities;
                            } else {
                                result = nilResult;
                                try {
                                    LuaTable activityEntry = new LuaTable();
                                    activityInfoArr = activities;
                                    try {
                                        String name = activityInfo.name;
                                        if (name != null) {
                                            activityEntry.handleH2("name", name);
                                        }
                                        activityEntry.handleH2("label", activityInfo.loadLabel(pm).toString());
                                        int nextLuaIndex = luaIndex + 1;
                                        try {
                                            activityList.handleXmE2(luaIndex, activityEntry);
                                            luaIndex = nextLuaIndex;
                                        } catch (Throwable e4) {
                                            th = e4;
                                            luaIndex = nextLuaIndex;
                                            WriteHelper.getS("Failed get activity info", e4);
                                        }
                                    } catch (Throwable e4) {
                                        th = e4;
                                    }
                                } catch (Throwable e4) {
                                    th = e4;
                                    activityInfoArr = activities;
                                }
                            }try {

                            try {                            if (GgNoop.never) {
                            throw new PackageManager.NameNotFoundException();
                        }

                                activityIndex++;
                                nilResult = result;
                                activities = activityInfoArr;
                            } catch (PackageManager.NameNotFoundException e2) {
                                e = e2;
                            };
    } catch (Throwable e2) {
        throw GgNoop.<RuntimeException>rethrow(e2);
    }
                        }
                        result = nilResult;
                        info.handleC2("activities", activityList);
                    }
                    if (pm != null) {
                        try {
                            info.handleB2("installer", pm.getInstallerPackageName(packageName));
                        } catch (Throwable e2) {
                            WriteHelper.getS("Failed get installer", e2);
                        }
                        try {
                            info.handleA2("enabledSetting", pm.getApplicationEnabledSetting(packageName));
                        } catch (Throwable e2) {
                            WriteHelper.getS("Failed get enabledSetting", e2);
                        }
                    }
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    if (applicationInfo != null) {
                        String backupAgentName = applicationInfo.backupAgentName;
                        if (backupAgentName != null) {
                            info.handleB2("backupAgentName", backupAgentName);
                        }
                        String className = applicationInfo.className;
                        if (className != null) {
                            info.handleB2("className", className);
                        }
                        String dataDir = applicationInfo.dataDir;
                        if (dataDir != null) {
                            info.handleB2("dataDir", dataDir);
                        }
                        info.handleA2("descriptionRes", applicationInfo.descriptionRes);
                        info.handleA2("flags", applicationInfo.flags);
                        info.handleA2("icon", applicationInfo.icon);
                        info.handleA2("labelRes", applicationInfo.labelRes);
                        info.handleA2("logo", applicationInfo.logo);
                        String manageSpaceActivityName = applicationInfo.manageSpaceActivityName;
                        if (manageSpaceActivityName != null) {
                            info.handleB2("manageSpaceActivityName", manageSpaceActivityName);
                        }
                        String name = applicationInfo.name;
                        if (name != null) {
                            info.handleB2("name", name);
                        }
                        String nativeLibraryDir = applicationInfo.nativeLibraryDir;
                        if (nativeLibraryDir != null) {
                            info.handleB2("nativeLibraryDir", nativeLibraryDir);
                        }
                        String packageName3 = applicationInfo.packageName;
                        if (packageName3 != null) {
                            info.handleB2("packageName", packageName3);
                        }
                        String permission = applicationInfo.permission;
                        if (permission != null) {
                            info.handleB2("permission", permission);
                        }
                        String processName = applicationInfo.processName;
                        if (processName != null) {
                            info.handleB2("processName", processName);
                        }
                        String publicSourceDir = applicationInfo.publicSourceDir;
                        if (publicSourceDir != null) {
                            info.handleB2("publicSourceDir", publicSourceDir);
                        }
                        String sourceDir = applicationInfo.sourceDir;
                        if (sourceDir != null) {
                            info.handleB2("sourceDir", sourceDir);
                        }
                        info.handleA2("targetSdkVersion", applicationInfo.targetSdkVersion);
                        String taskAffinity = applicationInfo.taskAffinity;
                        if (taskAffinity != null) {
                            info.handleB2("taskAffinity", taskAffinity);
                        }
                        info.handleA2("theme", applicationInfo.theme);
                        info.handleA2("uid", applicationInfo.uid);
                        String applicationLabel = Tools.getApplicationLabel(applicationInfo);
                        if (applicationLabel != null) {
                            info.handleB2("label", applicationLabel);
                        }
                    }
                    return info;
                } catch (PackageManager.NameNotFoundException e2) {
                    e = e2;
                    result = nilResult;
                }
                WriteHelper.getS("Pkg not found: " + packageName, e);
            } else {
                result = nilResult;
            }
            return result;
        }

        @Override
        String getReplace() {
            return "gg.getTargetInfo() -> table || nil";
        }
    }

    static final class GetTargetPackage extends Script$ApiFunction {
        GetTargetPackage() {
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            ToolsHelperProcessName process = MainService.instance.z1_d3;
            String packageName = process != null ? process.text3 : null;
            return packageName == null ? LuaValue.LUA_VALUE5 : LuaValue.getLuaString11(packageName);
        }

        @Override
        String getReplace() {
            return "gg.getTargetPackage() -> string || nil";
        }
    }

    static final class GotoAddress extends Script$ApiFunction {
        GotoAddress() {
        }

        @Override
        protected int getY2() {
            return 1;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            MainService.instance.handleJ(varargs.getF(1));
            return LuaValue.LUA_VALUE5;
        }

        @Override
        String getReplace() {
            return "gg.gotoAddress(long address) -> nil";
        }
    }

    static final class HideUiButton extends Script$ApiFunction {
        final Script script24;

        HideUiButton(Script script) {
            this.script24 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            MainService.instance.handleR0(false);
            return LuaValue.LUA_VALUE5;
        }

        @Override
        String getReplace() {
            return "gg.hideUiButton() -> nil";
        }
    }

    static final class IsClickedUiButton extends Script$ApiFunction {
        IsClickedUiButton() {
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            MainService mainService = MainService.instance;
            LuaValue luaValue = LuaValue.LUA_VALUE5;
            if (mainService.view9 == null) {
                return luaValue;
            }
            if (!mainService.flag12) {
                return LuaValue.LUA_BOOLEAN2;
            }
            mainService.flag12 = false;
            return LuaValue.LUA_BOOLEAN;
        }

        @Override
        String getReplace() {
            return "gg.isClickedUiButton() -> bool || nil";
        }
    }

    static final class IsPackageInstalled extends Script$ApiFunction {
        IsPackageInstalled() {
        }

        @Override
        protected int getY2() {
            return 1;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            return LuaValue.getLuaBoolean(Tools.isE1(varargs.getE(1)));
        }

        @Override
        String getReplace() {
            return "gg.isPackageInstalled(string pkg) -> bool";
        }
    }

    static final class IsProcessPaused extends Script$ApiFunction {
        IsProcessPaused() {
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            return LuaValue.getLuaBoolean(MainService.instance.flag8);
        }

        @Override
        String getReplace() {
            return "gg.isProcessPaused() -> bool";
        }
    }

    static final class LoadList extends Script$ApiFunction {
        final Script script28;

        LoadList(Script script) {
            this.script28 = script;
        }

        @Override
        protected int getY2() {
            return 2;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            StringBuilder sb;
            String error = null;
            String suffix;
            File file = new File(varargs.getE(1));
            if (file.exists()) {
                if (!file.isFile()) {
                    sb = new StringBuilder();
                    sb.append("Path '");
                    sb.append(file.getAbsolutePath());
                    suffix = "' is not a file";
                } else if (!file.canRead() || this.script28.isM(Script.getAbsolutePath(file), true)) {
                    sb = new StringBuilder();
                    sb.append("File '");
                    sb.append(file.getAbsolutePath());
                    sb.append("' can not be read");
                    error = sb.toString();
                } else {
                    int flags = varargs.getY3(2, 0);
                    try {
                        FileInputStream input = GgNoopHelper.getRethrow(file, this.script28);
                        if (input == null) {
                            return LuaValue.getLuaString11("File '" + file.getAbsolutePath() + "' can not be read");
                        }
                        try {
                            SaveClickListener.handleLoadList(new BufferedReader(new InputStreamReader(input)), MainService.instance.z1_d3.intValue, flags | 4);
                            input.close();
                            return LuaValue.LUA_BOOLEAN;
                        } catch (Throwable e) {
                            input.close();
                            throw e;
                        }
                    } catch (Throwable e) {
                        WriteHelper.getL("Failed load list: " + file.getAbsolutePath() + "; " + flags, e);
                        error = Script.getV3(e);
                    }
                }
                return LuaValue.getLuaString11(error);
            }
            sb = new StringBuilder();
            sb.append("File '");
            sb.append(file.getAbsolutePath());
            suffix = "' not found";
            sb.append(suffix);
            error = sb.toString();
            return LuaValue.getLuaString11(error);
        }

        @Override
        protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
            return (argIndex == 2 && arg.isXmH1()) ? Script$ApiFunction.isWriter(writer, this.script28.scriptConsts.scriptConstArray5, arg) : super.isRethrow(writer, argIndex, arg);
        }

        @Override
        String getReplace() {
            return "gg.loadList(string file [, int flags = 0]) -> true || string with error";
        }
    }

    static final class NumberFromLocale extends Script$ApiFunction {
        final Script script31;

        NumberFromLocale(Script script) {
            this.script31 = script;
        }

        @Override
        protected int getY2() {
            return 1;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            return LuaValue.getLuaString11(Script.getE3(varargs.getH0(1)));
        }

        @Override
        String getReplace() {
            return "gg.numberFromLocale(string num) -> string";
        }
    }

    static final class NumberToLocale extends Script$ApiFunction {
        final Script script32;

        NumberToLocale(Script script) {
            this.script32 = script;
        }

        @Override
        protected int getY2() {
            return 1;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            return LuaValue.getLuaString11(Script.getD3(varargs.getH0(1)));
        }

        @Override
        String getReplace() {
            return "gg.numberToLocale(string num) -> string";
        }
    }

    static final class ProcessKill extends Script$ApiFunction {
        private int intValue4 = 0;
        private long longValue = 0;
        final Script script34;

        ProcessKill(Script script) {
            this.script34 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            long currentMinute = System.nanoTime() / 60000000000L;
            if (currentMinute != this.longValue) {
                this.longValue = currentMinute;
                this.intValue4 = 0;
            }
            int callsThisMinute = this.intValue4 + 1;
            this.intValue4 = callsThisMinute;
            if (callsThisMinute > 4) {
                this.script34.getInterrupt(3);
            }
            return LuaValue.getLuaBoolean(MainService.instance.isNoApplication(this.script34.getT3()));
        }

        @Override
        String getReplace() {
            return "gg.processKill() -> bool";
        }
    }

    static final class ProcessPause extends Script$ApiFunction {
        final Script script35;

        ProcessPause(Script script) {
            this.script35 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            return LuaValue.getLuaBoolean(MainService.instance.isX0(this.script35.getT3(), true));
        }

        @Override
        String getReplace() {
            return "gg.processPause() -> bool";
        }
    }

    static final class ProcessResume extends Script$ApiFunction {
        final Script script36;

        ProcessResume(Script script) {
            this.script36 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            return LuaValue.getLuaBoolean(MainService.instance.isA0(this.script36.getT3()));
        }

        @Override
        String getReplace() {
            return "gg.processResume() -> bool";
        }
    }

    static final class ProcessToggle extends Script$ApiFunction {
        final Script script37;

        ProcessToggle(Script script) {
            this.script37 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            return LuaValue.getLuaBoolean(MainService.instance.isB0(this.script37.getT3(), true));
        }

        @Override
        String getReplace() {
            return "gg.processToggle() -> bool";
        }
    }

    static final class Require extends Script$ApiFunction {
        final Script script43;

        Require(Script script) {
            this.script43 = script;
        }

        @Override
        protected int getY2() {
            return 2;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            String requiredVersion = varargs.getZ3(1, "0");
            int requiredBuild = varargs.getY3(2, 0);
            int requiredVersionCode = CollectDataToHelper.getParseInt(requiredVersion);
            if (requiredVersionCode > 80000) {
                requiredVersionCode -= 80000;
            }
            if (CollectDataToHelper.getD() >= requiredVersionCode && ((int) (((1 * 17671.8f) - 1516.8f) + 0.5f)) >= requiredBuild) {
                return LuaValue.LUA_VALUE5;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("");
            float f2 = 1;
            sb.append((116.200005f * f2) - 14.8f);
            String currentVersion = sb.toString();
            if (requiredBuild > 0) {
                currentVersion = currentVersion + " (" + ((int) (((f2 * 19632.9f) - 3477.9f) + 0.5f)) + ')';
                requiredVersion = requiredVersion + " (" + requiredBuild + ')';
            }
            this.script43.globals2.printStream3.println(Tools.getConfigNumberLocale(DHelper.getF(R.string.need_update_to), requiredVersion, currentVersion));
            throw new OsExit(0);
        }

        @Override
        String getReplace() {
            return "gg.require([string version = nil [, int build = 0]]) -> nil";
        }
    }

    /** Lua {@code gg.searchPointer(maxOffset, ...)}: searches for pointers to the current results. */
    static final class SearchPointer extends Script$BusyApiFunction {
        final Script script49;

        SearchPointer(Script script) {
            super(script);
            this.script49 = script;
        }

        @Override
        protected int getY2() {
            return 4;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            script49.runY3();
            try {
                boolean started = BusyDialogFailClickListener.isBusyDialogFail4(
                        script49.getT3(),
                        (short) varargs.getD(1),
                        varargs.getA0(2, 0L),
                        varargs.getA0(3, -1L),
                        varargs.getA0(4, 0L));
                return started ? LuaValue.LUA_BOOLEAN : null;
            } catch (NumberFormatException e) {
                return LuaValue.getLuaString11(Script.getV3(e));
            }
        }

        @Override
        String getReplace() {
            return "gg.searchPointer(int maxOffset [, long memoryFrom = 0 [, long memoryTo = -1 [, long limit = 0]]]) -> true || string with error";
        }
    }

    /** Lua {@code gg.setRanges(ranges)}: stores the memory-region mask in the config and commits it. */
    static final class SetRanges extends Script$ApiFunction {
        final Script script50;

        SetRanges(Script script) {
            this.script50 = script;
        }

        @Override
        protected int getY2() {
            return 1;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            Config.getOption(R.id.config_ranges).intValue6 = varargs.getD(1);
            Config.save();
            return LuaValue.LUA_VALUE5;
        }

        @Override
        protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
            if (argIndex == 1 && arg.isXmH1()) {
                return Script$ApiFunction.isWriter(writer, script50.scriptConsts.scriptConstArray, arg);
            }
            return super.isRethrow(writer, argIndex, arg);
        }

        @Override
        String getReplace() {
            return "gg.setRanges(int ranges) -> nil";
        }
    }

    /** Lua {@code gg.setSpeed(speed)}: sets the speedhack multiplier (1e-9 .. 1e9). */
    static final class SetSpeed extends Script$BusyApiFunction {
        final Script script51;

        SetSpeed(Script script) {
            super(script);
            this.script51 = script;
        }

        @Override
        protected int getY2() {
            return 1;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            double speed = varargs.getB2(1);
            // Written as a negated range check so NaN is rejected too.
            if (!(speed >= 1.0E-9d && speed <= 1.0E9d)) {
                return LuaValue.getLuaString11("Speed outside range: " + speed + " (1.0E-9; 1.0E9)");
            }
            MainService.instance.handleS0(script51.getT3(), speed);
            return null;
        }

        @Override
        String getReplace() {
            return "gg.setSpeed(double speed) -> true || string with error";
        }
    }

    /** Lua {@code gg.setVisible(visible)}: shows or hides the GG UI; a script toggling it over 30 times a minute is interrupted. */
    static final class SetVisible extends Script$ApiFunction {
        private int togglesThisMinute = 0;
        private long toggleMinute = 0;
        final Script script53;

        SetVisible(Script script) {
            this.script53 = script;
        }

        @Override
        protected int getY2() {
            return 1;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            MainService mainService = MainService.instance;
            boolean visible = varargs.isZ(1);
            if (!visible) {
                boolean wasVisible = mainService.exitDialog != null;
                if (wasVisible) {
                    mainService.handleByOption(false);
                }
                mainService.showApp.runG();
                if (wasVisible) {
                    countToggle();
                }
            } else if (mainService.exitDialog == null) {
                mainService.runC0();
                countToggle();
            }
            return LuaValue.LUA_VALUE5;
        }

        private void countToggle() {
            long currentMinute = System.nanoTime() / 60000000000L;
            if (currentMinute != toggleMinute) {
                toggleMinute = currentMinute;
                togglesThisMinute = 0;
            }
            togglesThisMinute++;
            if (togglesThisMinute > 30) {
                script53.getInterrupt(2);
            }
        }

        @Override
        String getReplace() {
            return "gg.setVisible(bool visible) -> nil";
        }
    }

    /** Lua {@code gg.showUiButton()}: shows the floating script UI button. */
    static final class ShowUiButton extends Script$ApiFunction {
        final Script script54;

        ShowUiButton(Script script) {
            this.script54 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            MainService.instance.handleR0(true);
            return LuaValue.LUA_VALUE5;
        }

        @Override
        String getReplace() {
            return "gg.showUiButton() -> nil";
        }
    }

    /** Lua {@code gg.skipRestoreState()}: drops the saved state so it is not restored when the script ends. */
    static final class SkipRestoreState extends Script$ApiFunction {
        final Script script55;

        SkipRestoreState(Script script) {
            this.script55 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            script55.scriptSavedState = null;
            return LuaValue.LUA_VALUE5;
        }

        @Override
        String getReplace() {
            return "gg.skipRestoreState() -> nil";
        }
    }

    /** Lua {@code gg.timeJump(time)}: jumps the target process clock forward by the given time. */
    static final class TimeJump extends Script$BusyApiFunction {
        final Script script57;

        TimeJump(Script script) {
            super(script);
            this.script57 = script;
        }

        @Override
        protected int getY2() {
            return 1;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            try {
                MainService.instance.exitHelper.handleD(script57.getT3(), ConfigTimeJumpClickListener.getNumberGreater(Script.getD3(varargs.getE(1))));
                return null;
            } catch (NumberFormatException e) {
                return LuaValue.getLuaString11(Script.getV3(e));
            }
        }

        @Override
        String getReplace() {
            return "gg.timeJump(string time) -> true || string with error";
        }
    }

    /** Lua {@code gg.unrandomizer(...)}: forces the target random generators to fixed qword/double sequences. */
    static final class Unrandomizer extends Script$BusyApiFunction {
        final Script script58;

        Unrandomizer(Script script) {
            super(script);
            this.script58 = script;
        }

        @Override
        protected int getY2() {
            return 4;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            int flags = (varargs.isQ(1) && varargs.isQ(2)) ? 0 : 2;
            if (!varargs.isQ(2) || !varargs.isQ(3)) {
                flags |= 4;
            }
            MainService.instance.exitHelper.handleU0(script58.getT3(), flags, varargs.getA0(1, 0L), varargs.getA0(2, 0L), varargs.getW(3, 0.0d), varargs.getW(4, 0.0d));
            return null;
        }

        @Override
        String getReplace() {
            return "gg.unrandomizer([long qword = nil [, long qincr = nil [, double double_ = nil [, double dincr = nil]]]]) -> true || string with error";
        }
    }

    /** Wraps a standard-library Lua function so each call is written to the script debug log before delegating. */
    static final class Wrap extends VarArgFunction {
        final LuaValue luaValue3;
        final String text3;
        final int intValue7;
        final Script script59;

        Wrap(Script script, String name, LuaValue original, int maxLoggedArgs) {
            this.script59 = script;
            this.luaValue3 = original;
            this.text3 = name;
            this.intValue7 = maxLoggedArgs;
        }

        @Override
        public String getIndexOf4() {
            return luaValue3.getIndexOf4();
        }

        @Override
        public Varargs invoke(Varargs varargs) {
            Script$DebugLog debugLog = Script.scriptDebugLog;
            Writer writer = debugLog == null ? null : debugLog.writer4;
            if (writer != null) {
                long startNanos = System.nanoTime();
                try {
                    writer.write(text3);
                    writer.write("(");
                    int argCount = varargs.getU();
                    int maxArgs = intValue7;
                    if (maxArgs >= 0 && argCount > maxArgs) {
                        argCount = maxArgs;
                    }
                    for (int argIndex = 1; argIndex <= argCount; argIndex++) {
                        if (argIndex != 1) {
                            writer.write(", ");
                        }
                        Script$ApiFunction.isWrite(null, writer, argIndex, varargs.getLuaValue37(argIndex));
                    }
                    writer.write(")\n");
                } catch (Throwable e) {
                    WriteHelper.getS("Failed write log for " + text3, e);
                }
                // Exclude logging time from the script's accounted run time.
                Globals globals = debugLog.globals5;
                globals.intValue15 = (int) (((long) globals.intValue15) + ((System.nanoTime() - startNanos) / 1000000));
            }
            return luaValue3.invoke(varargs);
        }
    }

    static class ScriptThread extends Thread {

        final Script script6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScriptThread(Script script) {
            super("Script thread");
            this.script6 = script;
            LastRunFailedHelper.handleDefaultUncaughtException(this);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00d1  */
        /* JADX WARN: Code duplicated, block: B:34:0x00e2 A[Catch: all -> 0x0073, OutOfMemoryError -> 0x00fb, TryCatch #2 {all -> 0x0073, blocks: (B:3:0x0004, B:32:0x00d3, B:34:0x00e2, B:36:0x00e8, B:39:0x00fe, B:42:0x0104, B:44:0x010c, B:48:0x0119, B:50:0x0121, B:54:0x012e, B:55:0x0146, B:57:0x014e, B:59:0x015a, B:61:0x0160, B:65:0x0185, B:67:0x018d, B:70:0x019c, B:76:0x01e2, B:78:0x01ea, B:81:0x021f, B:83:0x022c, B:85:0x023d, B:80:0x01f2, B:74:0x01be, B:63:0x0171, B:13:0x0023, B:15:0x002b, B:17:0x0031, B:20:0x0076, B:22:0x007a, B:23:0x0082, B:27:0x00c3, B:26:0x00b2, B:5:0x0015), top: B:96:0x0004, inners: #8, #7 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0102  */
        /* JADX WARN: Code duplicated, block: B:42:0x0104 A[Catch: all -> 0x0073, OutOfMemoryError -> 0x00fb, TryCatch #2 {all -> 0x0073, blocks: (B:3:0x0004, B:32:0x00d3, B:34:0x00e2, B:36:0x00e8, B:39:0x00fe, B:42:0x0104, B:44:0x010c, B:48:0x0119, B:50:0x0121, B:54:0x012e, B:55:0x0146, B:57:0x014e, B:59:0x015a, B:61:0x0160, B:65:0x0185, B:67:0x018d, B:70:0x019c, B:76:0x01e2, B:78:0x01ea, B:81:0x021f, B:83:0x022c, B:85:0x023d, B:80:0x01f2, B:74:0x01be, B:63:0x0171, B:13:0x0023, B:15:0x002b, B:17:0x0031, B:20:0x0076, B:22:0x007a, B:23:0x0082, B:27:0x00c3, B:26:0x00b2, B:5:0x0015), top: B:96:0x0004, inners: #8, #7 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0118  */
        /* JADX WARN: Code duplicated, block: B:50:0x0121 A[Catch: all -> 0x0073, OutOfMemoryError -> 0x00fb, TryCatch #2 {all -> 0x0073, blocks: (B:3:0x0004, B:32:0x00d3, B:34:0x00e2, B:36:0x00e8, B:39:0x00fe, B:42:0x0104, B:44:0x010c, B:48:0x0119, B:50:0x0121, B:54:0x012e, B:55:0x0146, B:57:0x014e, B:59:0x015a, B:61:0x0160, B:65:0x0185, B:67:0x018d, B:70:0x019c, B:76:0x01e2, B:78:0x01ea, B:81:0x021f, B:83:0x022c, B:85:0x023d, B:80:0x01f2, B:74:0x01be, B:63:0x0171, B:13:0x0023, B:15:0x002b, B:17:0x0031, B:20:0x0076, B:22:0x007a, B:23:0x0082, B:27:0x00c3, B:26:0x00b2, B:5:0x0015), top: B:96:0x0004, inners: #8, #7 }] */
        /* JADX WARN: Code duplicated, block: B:54:0x012e A[Catch: all -> 0x0073, OutOfMemoryError -> 0x00fb, TryCatch #2 {all -> 0x0073, blocks: (B:3:0x0004, B:32:0x00d3, B:34:0x00e2, B:36:0x00e8, B:39:0x00fe, B:42:0x0104, B:44:0x010c, B:48:0x0119, B:50:0x0121, B:54:0x012e, B:55:0x0146, B:57:0x014e, B:59:0x015a, B:61:0x0160, B:65:0x0185, B:67:0x018d, B:70:0x019c, B:76:0x01e2, B:78:0x01ea, B:81:0x021f, B:83:0x022c, B:85:0x023d, B:80:0x01f2, B:74:0x01be, B:63:0x0171, B:13:0x0023, B:15:0x002b, B:17:0x0031, B:20:0x0076, B:22:0x007a, B:23:0x0082, B:27:0x00c3, B:26:0x00b2, B:5:0x0015), top: B:96:0x0004, inners: #8, #7 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x014e A[Catch: all -> 0x0073, OutOfMemoryError -> 0x00fb, TryCatch #2 {all -> 0x0073, blocks: (B:3:0x0004, B:32:0x00d3, B:34:0x00e2, B:36:0x00e8, B:39:0x00fe, B:42:0x0104, B:44:0x010c, B:48:0x0119, B:50:0x0121, B:54:0x012e, B:55:0x0146, B:57:0x014e, B:59:0x015a, B:61:0x0160, B:65:0x0185, B:67:0x018d, B:70:0x019c, B:76:0x01e2, B:78:0x01ea, B:81:0x021f, B:83:0x022c, B:85:0x023d, B:80:0x01f2, B:74:0x01be, B:63:0x0171, B:13:0x0023, B:15:0x002b, B:17:0x0031, B:20:0x0076, B:22:0x007a, B:23:0x0082, B:27:0x00c3, B:26:0x00b2, B:5:0x0015), top: B:96:0x0004, inners: #8, #7 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x0184 A[PHI: r7
          0x0184: PHI (r7v12 java.lang.String) = (r7v11 java.lang.String), (r7v18 java.lang.String), (r7v18 java.lang.String), (r7v18 java.lang.String) binds: [B:63:0x0171, B:56:0x014c, B:58:0x0158, B:60:0x015e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:67:0x018d A[Catch: all -> 0x0073, OutOfMemoryError -> 0x019a, TryCatch #2 {all -> 0x0073, blocks: (B:3:0x0004, B:32:0x00d3, B:34:0x00e2, B:36:0x00e8, B:39:0x00fe, B:42:0x0104, B:44:0x010c, B:48:0x0119, B:50:0x0121, B:54:0x012e, B:55:0x0146, B:57:0x014e, B:59:0x015a, B:61:0x0160, B:65:0x0185, B:67:0x018d, B:70:0x019c, B:76:0x01e2, B:78:0x01ea, B:81:0x021f, B:83:0x022c, B:85:0x023d, B:80:0x01f2, B:74:0x01be, B:63:0x0171, B:13:0x0023, B:15:0x002b, B:17:0x0031, B:20:0x0076, B:22:0x007a, B:23:0x0082, B:27:0x00c3, B:26:0x00b2, B:5:0x0015), top: B:96:0x0004, inners: #8, #7 }] */
        /* JADX WARN: Code duplicated, block: B:75:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:78:0x01ea A[Catch: all -> 0x0073, TryCatch #2 {all -> 0x0073, blocks: (B:3:0x0004, B:32:0x00d3, B:34:0x00e2, B:36:0x00e8, B:39:0x00fe, B:42:0x0104, B:44:0x010c, B:48:0x0119, B:50:0x0121, B:54:0x012e, B:55:0x0146, B:57:0x014e, B:59:0x015a, B:61:0x0160, B:65:0x0185, B:67:0x018d, B:70:0x019c, B:76:0x01e2, B:78:0x01ea, B:81:0x021f, B:83:0x022c, B:85:0x023d, B:80:0x01f2, B:74:0x01be, B:63:0x0171, B:13:0x0023, B:15:0x002b, B:17:0x0031, B:20:0x0076, B:22:0x007a, B:23:0x0082, B:27:0x00c3, B:26:0x00b2, B:5:0x0015), top: B:96:0x0004, inners: #8, #7 }] */
        /* JADX WARN: Code duplicated, block: B:80:0x01f2 A[Catch: all -> 0x0073, TryCatch #2 {all -> 0x0073, blocks: (B:3:0x0004, B:32:0x00d3, B:34:0x00e2, B:36:0x00e8, B:39:0x00fe, B:42:0x0104, B:44:0x010c, B:48:0x0119, B:50:0x0121, B:54:0x012e, B:55:0x0146, B:57:0x014e, B:59:0x015a, B:61:0x0160, B:65:0x0185, B:67:0x018d, B:70:0x019c, B:76:0x01e2, B:78:0x01ea, B:81:0x021f, B:83:0x022c, B:85:0x023d, B:80:0x01f2, B:74:0x01be, B:63:0x0171, B:13:0x0023, B:15:0x002b, B:17:0x0031, B:20:0x0076, B:22:0x007a, B:23:0x0082, B:27:0x00c3, B:26:0x00b2, B:5:0x0015), top: B:96:0x0004, inners: #8, #7 }] */
        /* JADX WARN: Code duplicated, block: B:83:0x022c A[Catch: all -> 0x0073, TryCatch #2 {all -> 0x0073, blocks: (B:3:0x0004, B:32:0x00d3, B:34:0x00e2, B:36:0x00e8, B:39:0x00fe, B:42:0x0104, B:44:0x010c, B:48:0x0119, B:50:0x0121, B:54:0x012e, B:55:0x0146, B:57:0x014e, B:59:0x015a, B:61:0x0160, B:65:0x0185, B:67:0x018d, B:70:0x019c, B:76:0x01e2, B:78:0x01ea, B:81:0x021f, B:83:0x022c, B:85:0x023d, B:80:0x01f2, B:74:0x01be, B:63:0x0171, B:13:0x0023, B:15:0x002b, B:17:0x0031, B:20:0x0076, B:22:0x007a, B:23:0x0082, B:27:0x00c3, B:26:0x00b2, B:5:0x0015), top: B:96:0x0004, inners: #8, #7 }] */
        /* JADX WARN: Code duplicated, block: B:84:0x023b  */
        @Override
        public void run() {
    /* gg-shared-throwable */ Throwable e = null;
            String exitSuffix;
            int dialogFlags;
            Script script;
            Globals globals;
            String restartText;
            Inner1 restartListener;
            int errorFlags = 0;
            String errorText = null;
            String message = null;
            Object source;
            String lasmHint;
            int hintRes;
            Object hintSource;
            MainService mainService = MainService.instance;
            try {
                mainService.handleScript2(this.script6);
                ServiceDialogHelper.boolean2.booleanValue();
                this.script6.runN3();
                try {
                    this.script6.runAssembled();
                } catch (OsExit e2) {
                    WriteHelper.getI("Script interrupted by self: " + e2.getMessage());
                    Script script2 = this.script6;
                    StringBuilder sb = new StringBuilder();
                    sb.append(DHelper.getF(R.string.script_exit));
                    if (e2.intValue == 0) {
                        exitSuffix = ".";
                    } else {
                        exitSuffix = ": " + e2.intValue;
                    }
                    sb.append(exitSuffix);
                    script2.handleZ2(sb.toString());
                } catch (LuaValueException e2) {
                    e = e2;
                    Throwable cause = e.getCause();
                    if ((cause instanceof InterruptedException) && this.script6.intValue12 != 0) {
                        WriteHelper.getL("Script thread interrupted: " + this.script6.intValue12, cause);
                        this.script6.handleZ2(DHelper.getF(R.string.script_interrupted) + " [" + this.script6.intValue12 + "]");
                    } else if (e instanceof LuaValueException2) {
                        LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), e, false);
                    }
                    if (e != null) {
                        try {
                            WriteHelper.getL("Script error", e);
                            errorText = WriteHelper.getWrite(e);
                            message = e.getMessage();
                            if (message != null) {
                                errorText = message + '\n' + errorText;
                            }
                            if (e instanceof LuaValueException) {
                                if (message == null) {
                                    hintRes = 0;
                                } else {
                                    hintRes = 0;
                                }
                                Script script3 = this.script6;
                                hintSource = script3.file3;
                                if (hintSource instanceof File) {
                                    hintRes = R.string.script_saved_list;
                                }
                                if (hintRes != 0) {
                                    this.script6.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_possible), DHelper.getF(hintRes)));
                                }
                            }
                            source = this.script6.file3;
                            if (source instanceof File) {
                                errorFlags = 0;
                            } else {
                                errorFlags = 0;
                            }
                        } catch (OutOfMemoryError e3) {
                            try {
                                errorText = e3.toString() + '\n';
                            } catch (OutOfMemoryError e4) {
                                e = e4;
                                errorFlags = 0;
                                this.script6.handleZ2(Tools.getN1(R.string.script_oom) + ": " + e.toString());
                                dialogFlags = errorFlags;
                                script = this.script6;
                                globals = script.globals2;
                                if (globals.intValue14 == 0) {
                                    script.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_wrote), Tools.getFormatFileSize(Tools.getContext2(), this.script6.globals2.longValue4), Integer.valueOf(this.script6.globals2.intValue14)));
                                } else {
                                    script.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_wrote), Tools.getFormatFileSize(Tools.getContext2(), this.script6.globals2.longValue4), Integer.valueOf(this.script6.globals2.intValue14)));
                                }
                                this.script6.runL3();
                                if (this.script6.file3 instanceof File) {
                                    restartText = DHelper.getF(R.string.restart);
                                    restartListener = new Inner1(this);
                                } else {
                                    restartText = null;
                                    restartListener = null;
                                }
                                mainService.handleRunnable(new Inner2(this, Tools.getN1(R.string.script_ended) + ":\n" + this.script6.scriptLogger.toString().trim(), dialogFlags, restartText, restartListener));
                                this.script6.runK3();
                                mainService.handleScript(this.script6);
                            }
                        }
                        try {
                            if (ServiceDialogHelper.boolean2.booleanValue()) {
                                this.script6.handleZ2(DHelper.getF(R.string.try_latest));
                            }
                            this.script6.handleZ2(Tools.getN1(R.string.script_error) + ": " + errorText);
                        } catch (OutOfMemoryError e3) {
                            e = e3;
                            this.script6.handleZ2(Tools.getN1(R.string.script_oom) + ": " + e.toString());
                        }
                        dialogFlags = errorFlags;
                    } else {
                        dialogFlags = 0;
                    }
                    script = this.script6;
                    globals = script.globals2;
                    if (globals.intValue14 == 0) {
                        script.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_wrote), Tools.getFormatFileSize(Tools.getContext2(), this.script6.globals2.longValue4), Integer.valueOf(this.script6.globals2.intValue14)));
                    } else {
                        script.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_wrote), Tools.getFormatFileSize(Tools.getContext2(), this.script6.globals2.longValue4), Integer.valueOf(this.script6.globals2.intValue14)));
                    }
                    this.script6.runL3();
                    if (this.script6.file3 instanceof File) {
                        restartText = DHelper.getF(R.string.restart);
                        restartListener = new Inner1(this);
                    } else {
                        restartText = null;
                        restartListener = null;
                    }
                    mainService.handleRunnable(new Inner2(this, Tools.getN1(R.string.script_ended) + ":\n" + this.script6.scriptLogger.toString().trim(), dialogFlags, restartText, restartListener));
                    this.script6.runK3();
                    mainService.handleScript(this.script6);
                } catch (Throwable e2) {
                    e = e2;
                    if (e != null) {
                        WriteHelper.getL("Script error", e);
                        errorText = WriteHelper.getWrite(e);
                        message = e.getMessage();
                        if (message != null) {
                            errorText = message + '\n' + errorText;
                        }
                        if (e instanceof LuaValueException) {
                            if (message == null) {
                                hintRes = 0;
                            } else {
                                hintRes = 0;
                            }
                            Script script4 = this.script6;
                            hintSource = script4.file3;
                            if (hintSource instanceof File) {
                                hintRes = R.string.script_saved_list;
                            }
                            if (hintRes != 0) {
                                this.script6.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_possible), DHelper.getF(hintRes)));
                            }
                        }
                        source = this.script6.file3;
                        if (source instanceof File) {
                            errorFlags = 0;
                        } else {
                            errorFlags = 0;
                        }
                        if (ServiceDialogHelper.boolean2.booleanValue()) {
                            this.script6.handleZ2(DHelper.getF(R.string.try_latest));
                        }
                        this.script6.handleZ2(Tools.getN1(R.string.script_error) + ": " + errorText);
                        dialogFlags = errorFlags;
                    } else {
                        dialogFlags = 0;
                    }
                    script = this.script6;
                    globals = script.globals2;
                    if (globals.intValue14 == 0) {
                        script.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_wrote), Tools.getFormatFileSize(Tools.getContext2(), this.script6.globals2.longValue4), Integer.valueOf(this.script6.globals2.intValue14)));
                    } else {
                        script.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_wrote), Tools.getFormatFileSize(Tools.getContext2(), this.script6.globals2.longValue4), Integer.valueOf(this.script6.globals2.intValue14)));
                    }
                    this.script6.runL3();
                    if (this.script6.file3 instanceof File) {
                        restartText = DHelper.getF(R.string.restart);
                        restartListener = new Inner1(this);
                    } else {
                        restartText = null;
                        restartListener = null;
                    }
                    mainService.handleRunnable(new Inner2(this, Tools.getN1(R.string.script_ended) + ":\n" + this.script6.scriptLogger.toString().trim(), dialogFlags, restartText, restartListener));
                    this.script6.runK3();
                    mainService.handleScript(this.script6);
                }
                e = null;
                if (e != null) {
                    WriteHelper.getL("Script error", e);
                    errorText = WriteHelper.getWrite(e);
                    message = e.getMessage();
                    if (message != null && !errorText.contains(message)) {
                        errorText = message + '\n' + errorText;
                    }
                    if (e instanceof LuaValueException) {
                        if (message == null && (message.contains("<!DOCTYPE") || message.contains("<html"))) {
                            hintRes = R.string.script_web;
                        } else {
                            hintRes = 0;
                        }
                        Script script5 = this.script6;
                        hintSource = script5.file3;
                        if ((hintSource instanceof File) && script5.isExists((File) hintSource)) {
                            hintRes = R.string.script_saved_list;
                        }
                        if (hintRes != 0) {
                            this.script6.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_possible), DHelper.getF(hintRes)));
                        }
                    }
                    source = this.script6.file3;
                    if ((source instanceof File) || (lasmHint = LasmBase.getErrorLineHint(e, ((File) source).getAbsolutePath(), true)) == null || lasmHint.length() <= 0) {
                        errorFlags = 0;
                    } else {
                        errorText = lasmHint + errorText;
                        errorFlags = 4;
                    }
                    if (ServiceDialogHelper.boolean2.booleanValue()) {
                        this.script6.handleZ2(DHelper.getF(R.string.try_latest));
                    }
                    this.script6.handleZ2(Tools.getN1(R.string.script_error) + ": " + errorText);
                    dialogFlags = errorFlags;
                } else {
                    dialogFlags = 0;
                }
                script = this.script6;
                globals = script.globals2;
                if (globals.intValue14 == 0 || globals.longValue4 != 0) {
                    script.handleZ2(Tools.getConfigNumberLocale(DHelper.getF(R.string.script_wrote), Tools.getFormatFileSize(Tools.getContext2(), this.script6.globals2.longValue4), Integer.valueOf(this.script6.globals2.intValue14)));
                }
                this.script6.runL3();
                if (this.script6.file3 instanceof File) {
                    restartText = DHelper.getF(R.string.restart);
                    restartListener = new Inner1(this);
                } else {
                    restartText = null;
                    restartListener = null;
                }
                mainService.handleRunnable(new Inner2(this, Tools.getN1(R.string.script_ended) + ":\n" + this.script6.scriptLogger.toString().trim(), dialogFlags, restartText, restartListener));
            } catch (Throwable e2) {
                try {
                    WriteHelper.getL("Script run exception", e2);
                } catch (Throwable e3) {
                    this.script6.runK3();
                    throw e3;
                }
            }
            this.script6.runK3();
            mainService.handleScript(this.script6);
        
            try {
                org.vekendian.nexus.modules.JavaGuiCleanup.cleanupForScript(
                        this.script6, this);
            } catch (Throwable ignored) {
            }
            try {
                if (org.vekendian.nexus.lua.JavaBridge.G == this.script6.globals2) {
                    org.vekendian.nexus.lua.JavaBridge.G = null;
                }
            } catch (Throwable ignored) {
            }
        }

        /** "Restart" button of the script-ended dialog: runs the same script file again. */
        static class Inner1 implements DialogInterface.OnClickListener {

            final ScriptThread script$ScriptThread2;

            Inner1(ScriptThread scriptThread) {
                this.script$ScriptThread2 = scriptThread;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                File scriptFile = (File) this.script$ScriptThread2.script6.file3;
                try {
                    if (Tools.isError(scriptFile)) {
                        Script script = this.script$ScriptThread2.script6;
                        MainService.instance.handleX2(scriptFile.getAbsolutePath(), script.intValue10, script.text4);
                    }
                } catch (Throwable e) {
                    throw GgNoop.<RuntimeException>rethrow(e);
                }
            }
        }

        /** Shows the script-ended dialog with the script output (posted to the UI thread). */
        static class Inner2 implements Runnable {

            final String text;

            final int intValue;

            final String text2;

            final DialogInterface.OnClickListener dialogInterface$OnClickListener2;

            final ScriptThread script$ScriptThread2;

            Inner2(ScriptThread scriptThread, String text, int flags, String neutralButtonText, DialogInterface.OnClickListener neutralButtonListener) {
                this.script$ScriptThread2 = scriptThread;
                this.text = text;
                this.intValue = flags;
                this.text2 = neutralButtonText;
                this.dialogInterface$OnClickListener2 = neutralButtonListener;
            }

            @Override
            public void run() {
                Tools.handleI(this.text, this.intValue, this.text2, this.dialogInterface$OnClickListener2);
            }
        }

    }

    static final class EditAll extends Script$ApiFunction {
        final Script script12;

        EditAll(Script script) {
            this.script12 = script;
        }

        @Override
        protected int getY2() {
            return 2;
        }

        /* JADX WARN: Code duplicated, block: B:131:0x023d A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
        @Override
        public Varargs getNumberName(Varargs varargs) {
    /* gg-shared-throwable */ Throwable e = null;
            char[] textChars;
            byte[] textBytes;
            String[] values;
            MainService mainService;
            Object lock;
            MainService mainService2;
            int i;
            byte[] bArr;
            String str;
            int i2;
            long lowChar;
            int nextCharIndex;
            long highChar;
            long byteValue;
            if (!this.script12.flag3) {
                throw new LuaValueException("You must call gg.getResults before calling gg.editAll.");
            }
            try {
                String valueText = Script.getD3(varargs.getE(1));
                int type = Script.getF3(varargs.getD(2));
                int index = 0;
                BusyDialogHelper3 numberOutOf = BusyDialogFailClickListener.getNumberOutOf(valueText, false);
                int i5 = numberOutOf != null ? numberOutOf.intValue : 0;
                if (numberOutOf != null) {
                    valueText = numberOutOf.text;
                }
                MainService service = MainService.instance;
                ArrayList capturedResults = Script.getArrayList2(this.script12.byteValue5);
                if (capturedResults == null) {
                    Script script = this.script12;
                    if (!script.flag4) {
                        script.flag4 = true;
                        WriteHelper.getP("editAll: no reply capture for seq " + ((int) this.script12.byteValue5) + "; using the shared result list");
                    }
                }
                TextHelperToHex parsedValue = null;
                SearchResultList results = capturedResults == null ? service.arraycopyHelper : null;
                int count = capturedResults == null ? results.size() : capturedResults.size();
                if (type == 1 && TextHelper.isCharAt(valueText)) {
                    textChars = null;
                    values = null;
                    textBytes = TextHelper.getSubstring(valueText);
                } else if ((type & 6) != 0 && TextHelper.isCharAt(valueText) && valueText.charAt(0) == ';') {
                    textBytes = null;
                    values = null;
                    textChars = valueText.substring(1).toCharArray();
                } else if (valueText.indexOf(59) != -1) {
                    String[] parts = valueText.split(";");
                    if (parts.length == 0) {
                        textChars = null;
                        textBytes = null;
                        values = null;
                    } else {
                        textChars = null;
                        textBytes = null;
                        values = parts;
                    }
                } else {
                    textChars = null;
                    textBytes = null;
                    values = null;
                }
                NumberNameHelper item = new NumberNameHelper();
                TextHelperToHex[] parsedValues = values == null ? null : new TextHelperToHex[values.length];
                long lastAddress = 0;
                int textPos = 0;
                int changedCount = 0;
                while (index < count) {
                    if (capturedResults != null) {
                        try {
                            NumberNameHelper captured = (NumberNameHelper) capturedResults.get(index);
                            if (captured == null) {
                                mainService2 = service;
                                capturedResults = capturedResults;
                            } else {
                                mainService2 = service;
                                try {
                                    item.longValue = captured.longValue;
                                    item.intValue = captured.intValue;
                                } catch (IndexOutOfBoundsException e2) {
                                    e = e2;
                                    WriteHelper.getS("List changed", e);
                                    mainService = mainService2;
                                    mainService.exitHelper.handleC(this.script12.getT3());
                                    lock = new Object();
                                    synchronized (lock) {
                                        try {
                                            LooperHelper.handleRunnable3(new Inner1(this, lock));
                                            Script.handleCurrentThread2(lock);
                                            return LuaValue.getLuaLong(changedCount);
                                        } catch (Throwable e5) {
                                            throw e5;
                                        }
                                    }
                                }
                            }
                            str = valueText;
                            textChars = textChars;
                            bArr = textBytes;
                            i = count;
                            values = values;
                            index++;
                            values = values;
                            valueText = str;
                            service = mainService2;
                            capturedResults = capturedResults;
                            textChars = textChars;
                            textBytes = bArr;
                            count = i;
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                            mainService2 = service;
                        }
                    } else {
                        mainService2 = service;
                        results.get(index, item);
                    }
                    int itemType = item.intValue;
                    if (itemType != type) {
                        str = valueText;
                        textChars = textChars;
                        bArr = textBytes;
                        i = count;
                        values = values;
                    } else {
                        if (textBytes != null) {
                            long expectedAddress = lastAddress + 1;
                            long itemAddress = item.longValue;
                            int i10 = count;
                            int byteIndex = expectedAddress != itemAddress ? 0 : textPos;
                            if (byteIndex < textBytes.length) {
                                byteValue = ((long) textBytes[byteIndex]) & 255;
                                byteIndex++;
                            } else {
                                byteValue = 0;
                            }
                            item.longValue2 = byteValue;
                            textPos = byteIndex;
                            item = item;
                            textChars = textChars;
                            lastAddress = itemAddress;
                            i = i10;
                            bArr = textBytes;
                            str = valueText;
                            values = values;
                        } else {
                            bArr = textBytes;
                            i = count;
                            if (textChars != null) {
                                boolean isWord = itemType == 2;
                                long expectedCharAddress = lastAddress + ((long) (isWord ? 2 : 4));
                                long charItemAddress = item.longValue;
                                int charIndex = expectedCharAddress != charItemAddress ? 0 : textPos;
                                if (charIndex < textChars.length) {
                                    lowChar = ((long) textChars[charIndex]) & 65535;
                                    charIndex++;
                                } else {
                                    lowChar = 0;
                                }
                                item.longValue2 = lowChar;
                                if (!isWord) {
                                    if (charIndex < textChars.length) {
                                        nextCharIndex = charIndex + 1;
                                        highChar = (((long) textChars[charIndex]) & 65535) << 16;
                                    } else {
                                        nextCharIndex = charIndex;
                                        highChar = 0;
                                    }
                                    item.longValue2 = lowChar | highChar;
                                    charIndex = nextCharIndex;
                                }
                                str = valueText;
                                item = item;
                                textChars = textChars;
                                values = values;
                                textPos = charIndex;
                                i = i;
                                bArr = bArr;
                                lastAddress = charItemAddress;
                            } else {
                                if (values == null) {
                                    if (parsedValue == null) {
                                        parsedValue = NumberNameHelper.getMessage2(null, valueText, type, R.string.number_name, item.longValue);
                                    }
                                    i2 = textPos;
                                    str = valueText;
                                } else {
                                    item = item;
                                    textChars = textChars;
                                    values = values;
                                    i = i;
                                    bArr = bArr;
                                    int valueIndex = index % values.length;
                                    str = values[valueIndex];
                                    parsedValue = parsedValues[valueIndex];
                                    if (parsedValue == null) {
                                        parsedValue = NumberNameHelper.getMessage2(null, str, type, R.string.number_name, item.longValue);
                                        parsedValues[valueIndex] = parsedValue;
                                    }
                                    i2 = valueIndex;
                                }
                                item.getNumberName3(null, parsedValue, str, item.longValue, "0", 0);
                                textPos = i2;
                            }
                        }
                        item.handleB(i5);
                        changedCount++;
                        item = new NumberNameHelper();
                    }
                    index++;
                    values = values;
                    valueText = str;
                    service = mainService2;
                    capturedResults = capturedResults;
                    textChars = textChars;
                    textBytes = bArr;
                    count = i;
                }
                mainService = service;
                mainService.exitHelper.handleC(this.script12.getT3());
                lock = new Object();
                synchronized (lock) {
                    LooperHelper.handleRunnable3(new Inner1(this, lock));
                    Script.handleCurrentThread2(lock);
                }
                return LuaValue.getLuaLong(changedCount);
            } catch (NumberFormatException e2) {
                return LuaValue.getLuaString11(Script.getV3(e2));
            }
        }

        @Override
        protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
            return (argIndex == 2 && arg.isXmH1()) ? Script$ApiFunction.isWriter(writer, this.script12.scriptConsts.scriptConstArray2, arg) : super.isRethrow(writer, argIndex, arg);
        }

        @Override
        String getReplace() {
            return "gg.editAll(string value, int type) -> count of changed || string with error";
        }

        static class Inner1 implements Runnable {

            final Object object;

            final EditAll script$editAll2;

            Inner1(EditAll script$editAll, Object lock) {
                this.script$editAll2 = script$editAll;
                this.object = lock;
            }

            @Override
            public void run() {
                MainService.instance.handleF0(this.script$editAll2.script12.getT3());
                synchronized (this.object) {
                    try {
                        this.object.notifyAll();
                    } catch (Throwable e) {
                        throw e;
                    }
                }
            }
        }

    }

    static final class GetListItems extends Script$ApiFunction {
        final Script script15;

        GetListItems(Script script) {
            this.script15 = script;
        }

        @Override
        protected int getY2() {
            return 0;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            try {
                ArrayList<NumberNameHelper4> items = new ArrayList(MainService.instance.savedListAdapter5.getCount());
                Object lock = new Object();
                synchronized (lock) {
                    try {
                        LooperHelper.handleRunnable3(new Inner1(this, items, lock));
                        Script.handleCurrentThread2(lock);
                    } catch (Throwable e) {
                        throw e;
                    }
                }
                LuaTable result = new LuaTable();
                result.handleXmR1(items.size());
                int luaIndex = 1;
                for (NumberNameHelper4 item : items) {
                    if (item != null) {
                        int nextLuaIndex = luaIndex + 1;
                        result.handleXmY1(luaIndex, Script.getLuaTable5(item));
                        luaIndex = nextLuaIndex;
                    }
                }
                return result;
            } catch (LuaValueException e) {
                throw e;
            } catch (Throwable e) {
                WriteHelper.getL("Failed get list items", e);
                return LuaValue.getLuaString11(Script.getV3(e));
            }
        }

        @Override
        String getReplace() {
            return "gg.getListItems() -> table || string with error";
        }

        static class Inner1 implements Runnable {

            final ArrayList arrayList2;

            final Object object;

            final GetListItems script$getListItems2;

            Inner1(GetListItems script$getListItems, ArrayList arrayList, Object lock) {
                this.script$getListItems2 = script$getListItems;
                this.arrayList2 = arrayList;
                this.object = lock;
            }

            @Override
            public void run() {
                SavedListAdapter savedListAdapter = MainService.instance.savedListAdapter5;
                try {
                    int count = savedListAdapter.getCount();
                    for (int index = 0; index < count; index++) {
                        NumberNameHelper4 item = savedListAdapter.getItem(index);
                        if (item != null) {
                            this.arrayList2.add(item);
                        }
                    }
                } catch (Throwable e) {
                    WriteHelper.getL("Failed get list items", e);
                }
                synchronized (this.object) {
                    try {
                        this.object.notifyAll();
                    } catch (Throwable e) {
                        throw e;
                    }
                }
            }
        }

    }

    static final class MakeRequest extends Script$ApiFunction implements DialogInterface.OnDismissListener, DialogInterface.OnClickListener {
        private volatile byte byteValue2 = 0;
        final Script script30;

        MakeRequest(Script script) {
            this.script30 = script;
        }

        private void handleAddRequestProperty(String key, LuaTable values, HttpURLConnection connection) {
            LuaTable2 iterator = values.getXmS3();
            while (iterator.isC()) {
                connection.addRequestProperty(key, iterator.getLuaValue2().getXmB0());
            }
        }

        private long getCharAt(HttpURLConnection connection) {
            String contentLength = connection.getHeaderField("Content-Length");
            if (contentLength == null) {
                return -1L;
            }
            String trimmed = contentLength.trim();
            if (trimmed.isEmpty()) {
                return -1L;
            }
            long length = 0;
            for (int index = 0; index < trimmed.length(); index++) {
                char ch = trimmed.charAt(index);
                int digit = ch - '0';
                if (ch < '0' || ch > '9') {
                    return -1L;
                }
                long digitValue = digit;
                if (length > (16777216 - digitValue) / 10) {
                    return 16777217L;
                }
                Long.signum(length);
                length = (length * 10) + digitValue;
            }
            return length;
        }

        private LuaTable getEntrySet(HttpURLConnection connection) {
            LuaTable headers = new LuaTable();
            for (Map.Entry<String, List<String>> entry : connection.getHeaderFields().entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    key = "null";
                }
                List<String> values = entry.getValue();
                LuaTable valueList = new LuaTable();
                valueList.handleXmR1(values.size());
                Iterator<String> iterator = values.iterator();
                int luaIndex = 1;
                while (iterator.hasNext()) {
                    valueList.handleX1(luaIndex, iterator.next());
                    luaIndex++;
                }
                headers.handleC2(key, valueList);
            }
            return headers;
        }

        @Override
        protected int getY2() {
            return 3;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            String url = varargs.getE(1);
            LuaTable headers = varargs.getLuaTable10(2, null);
            if (headers == null) {
                headers = new LuaTable();
            }
            LuaString postData = varargs.getLuaString14(3, null);
            if (this.byteValue2 == 0) {
                synchronized (this) {
                    try {
                        LooperHelper.handleRunnable3(new Inner1(this));
                        Script.handleCurrentThread2(this);
                    } catch (Throwable e) {
                        throw e;
                    }
                }
            }
            return this.byteValue2 != 1 ? LuaValue.getLuaString11("The user did not allow access to the Internet.") : getRethrow(url, headers, postData);
        }

        @Override
        String getReplace() {
            return "gg.makeRequest(string url [, table headers = {} [, string data = nil]]) -> table || string";
        }

        public Varargs getRethrow(String url, LuaTable headers, LuaString postData) {try {

            return getDisconnect(url, headers, postData, 30000, 30000, 30000);
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.byteValue2 = (byte) 1;
        }

        @Override
        public void onDismiss(DialogInterface dialog) {
            synchronized (this) {
                try {
                    if (this.byteValue2 == 0) {
                        this.byteValue2 = (byte) 2;
                    }
                    notify();
                } catch (Throwable e) {
                    throw e;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:97:0x01cb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        Varargs getDisconnect(String spec, LuaTable headers, LuaString postData, int connectTimeout, int readTimeout, int writeTimeout) throws IOException {
    /* gg-shared-throwable */ Throwable th = null;
            HttpURLConnection failedConnection = null;
            InputStream responseStream = null;
            try {
                LuaTable response = new LuaTable();
                HttpURLConnection connection = (HttpURLConnection) new URL(spec).openConnection();
                try {
                    connection.setConnectTimeout(connectTimeout);
                    connection.setReadTimeout(readTimeout);
                    LuaTable2 iterator = headers.getXmS3();
                    while (iterator.isC()) {
                        LuaValue headerName = iterator.getLuaValue();
                        LuaValue headerValue = iterator.getLuaValue2();
                        if (headerValue instanceof LuaTable) {
                            handleAddRequestProperty(headerName.getXmB0(), headerValue.getXmH0(), connection);
                        } else {
                            connection.addRequestProperty(headerName.getXmB0(), headerValue.getXmB0());
                        }
                    }
                    if (postData != null) {
                        connection.setDoOutput(true);
                        connection.setRequestMethod("POST");
                        int contentLength = postData.intValue26;
                        if (connection.getRequestProperty("Content-Length") == null) {
                            connection.addRequestProperty("Content-Length", Integer.toString(contentLength));
                        }
                        if (connection.getRequestProperty("Content-Type") == null) {
                            connection.addRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                        }
                        connection.setFixedLengthStreamingMode(contentLength);
                        connection.connect();
                        ScriptPostWriteWorker postWriter = new ScriptPostWriteWorker(connection.getOutputStream(), postData.byteArray3, postData.intValue25, contentLength);
                        postWriter.start();
                        try {
                            try {
                                postWriter.join(writeTimeout);
                                if (postWriter.isAlive()) {
                                    throw new InterruptedIOException("POST body write timed out");
                                }
                                boolean timedOut = postWriter.isAlive();
                                if (timedOut) {
                                    connection.disconnect();
                                }
                                postWriter.handleCurrentThread(timedOut);
                            } catch (Throwable e) {
                                boolean stillWriting = postWriter.isAlive();
                                if (stillWriting) {
                                    connection.disconnect();
                                }
                                postWriter.handleCurrentThread(stillWriting);
                                throw e;
                            }
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            throw e;
                        }
                    } else {
                        connection.connect();
                    }
                    response.handleB2("url", spec);
                    response.handleB2("requestMethod", connection.getRequestMethod());
                    response.handleA2("code", connection.getResponseCode());
                    response.handleB2("message", connection.getResponseMessage());
                    response.handleC2("headers", getEntrySet(connection));
                    response.handleB2("contentEncoding", connection.getContentEncoding());
                    response.handleA2("contentLength", connection.getContentLength());
                    response.handleB2("contentType", connection.getContentType());
                    response.handleZ1("date", connection.getDate());
                    response.handleZ1("expiration", connection.getExpiration());
                    response.handleZ1("lastModified", connection.getLastModified());
                    response.handleC2("usingProxy", connection.usingProxy() ? LuaValue.LUA_BOOLEAN : LuaValue.LUA_BOOLEAN2);
                    if (connection instanceof HttpsURLConnection) {
                        response.handleB2("cipherSuite", ((HttpsURLConnection) connection).getCipherSuite());
                    }
                    try {
                        try {
                            responseStream = connection.getInputStream();
                        } catch (IOException unused) {
                            responseStream = connection.getErrorStream();
                            response.handleC2("error", LuaValue.LUA_BOOLEAN);
                        }
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(responseStream);
                        try {
                            long declaredLength = getCharAt(connection);
                            if (declaredLength > 16777216) {
                                throw new IOException("response body of " + declaredLength + " bytes exceeds the 16777216 byte limit");
                            }
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] buffer = new byte[8192];
                            long totalRead = 0;
                            while (true) {
                                int len = bufferedInputStream.read(buffer);
                                if (len == -1) {
                                    response.handleI2("content", LuaString.getLuaString5(byteArrayOutputStream.toByteArray()));
                                    try {
                                        bufferedInputStream.close();
                                    } catch (IOException e) {
                                    }
                                    connection.disconnect();
                                    return response;
                                }
                                totalRead += (long) len;
                                if (totalRead > 16777216) {
                                    throw new IOException("response body exceeds the 16777216 byte limit");
                                }
                                byteArrayOutputStream.write(buffer, 0, len);
                            }
                        } catch (Throwable e) {
                            responseStream = bufferedInputStream;
                            th = e;
                            if (responseStream != null) {
                                try {
                                    responseStream.close();
                                } catch (IOException e2) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable e) {
                        th = e;
                        if (responseStream != null) {
                            responseStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable e) {
                    th = e;
                    failedConnection = connection;
                    try {
                        WriteHelper.getP("makeRequest failed: " + th.getClass().getName());
                        LuaString errorMessage = LuaValue.getLuaString11(Script.getV3(th));
                        if (failedConnection != null) {
                            failedConnection.disconnect();
                        }
                        return errorMessage;
                    } catch (Throwable e2) {
                        if (failedConnection != null) {
                            failedConnection.disconnect();
                        }
                        throw e2;
                    }
                }
            } catch (Throwable e) {
                th = e;
            }
            return null;
        }

        /** Background thread that writes a POST request body, so the caller can enforce a write timeout. */
        static final class ScriptPostWriteWorker extends Thread {

            private final OutputStream output;

            private final byte[] data;

            private final int offset;

            private final int length;

            private Throwable writeError;

            ScriptPostWriteWorker(OutputStream output, byte[] data, int offset, int length) {
                this.output = output;
                this.data = data;
                this.offset = offset;
                this.length = length;
            }

            /** Closes the stream, waits up to 5 s for the thread and rethrows its write error unless ignored. */
            void handleCurrentThread(boolean ignoreError) throws IOException {
                try {
                    this.output.close();
                } catch (Throwable ignored) {
                }
                try {
                    join(5000L);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                Throwable error = this.writeError;
                if (ignoreError || error == null) {
                    return;
                }
                if (error instanceof RuntimeException) {
                    throw (RuntimeException) error;
                }
                throw new IOException(error);
            }

            @Override
            public void run() {
                try {
                    this.output.write(this.data, this.offset, this.length);
                    this.output.flush();
                } catch (Throwable e) {
                    this.writeError = e;
                }
            }
        }

        static class Inner1 implements Runnable {

            final MakeRequest script$makeRequest2;

            Inner1(MakeRequest script$makeRequest) {
                this.script$makeRequest2 = script$makeRequest;
            }

            @Override
            public void run() {
                AlertDialog dialog = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(Tools.getN1(R.string.script))).setMessage(DHelper.getF(R.string.script_prompt_internet)).setPositiveButton(DHelper.getF(R.string.yes), this.script$makeRequest2).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null).create();
                KeyboardHelper.handleOnDismissListener(dialog, this.script$makeRequest2);
                KeyboardHelper.getAlertDialog(dialog);
            }
        }

    }

    /** Lua {@code gg.saveList(file [, flags])}: writes every saved-list item to a file. */
    static final class SaveList extends Script$ApiFunction {
        final Script script44;

        SaveList(Script script) {
            this.script44 = script;
        }

        @Override
        protected int getY2() {
            return 2;
        }

        @Override
        public Varargs getConfigRanges(Varargs varargs) {
            File file = new File(varargs.getE(1));
            if (file.isDirectory()) {
                return LuaValue.getLuaString11("Path '" + file.getAbsolutePath() + "' is a directory");
            }
            if (script44.isM(Script.getAbsolutePath(file), false)) {
                // The original builds "File '...' can not be written" here but returns a null message.
                return LuaValue.getLuaString11((String) null);
            }
            int flags = varargs.getY3(2, 0);
            MainService mainService = MainService.instance;
            try {
                SavedListAdapter savedListAdapter = mainService.savedListAdapter5;
                int count = savedListAdapter.getCount();
                NumberNameHelper4[] items = new NumberNameHelper4[count];
                for (int index = 0; index < count; index++) {
                    items[index] = savedListAdapter.getItem(index);
                }
                RandomAccessFile output = GgNoopHelper.applyLength(file, script44);
                if (output == null) {
                    return LuaValue.getLuaString11("File '" + file.getAbsolutePath() + "' can not be written");
                }
                try {
                    Writer writer = new BufferedWriter(new OutputStreamWriter(new Inner1(this, output)), 65536);
                    SaveClickListener.handleToHexString(writer, mainService.z1_d3.intValue, items, flags);
                    return LuaValue.LUA_BOOLEAN;
                } finally {
                    try {
                        output.close();
                    } catch (IOException ignored) {
                    }
                }
            } catch (Throwable e) {
                WriteHelper.getL("Failed saved list: " + file.getAbsolutePath() + "; " + flags, e);
                return LuaValue.getLuaString11(Script.getV3(e));
            }
        }

        @Override
        protected boolean isRethrow(Writer writer, int argIndex, LuaValue arg) {
            if (argIndex == 2 && arg.isXmH1()) {
                return Script$ApiFunction.isWriter(writer, script44.scriptConsts.scriptConstArray6, arg);
            }
            return super.isRethrow(writer, argIndex, arg);
        }

        @Override
        String getReplace() {
            return "gg.saveList(string file [, int flags = 0]) -> true || string with error";
        }

        static class Inner1 extends OutputStream {

            final RandomAccessFile randomAccessFile2;

            final SaveList script$saveList2;

            Inner1(SaveList script$saveList, RandomAccessFile file) {
                this.script$saveList2 = script$saveList;
                this.randomAccessFile2 = file;
            }

            @Override
            public void close() throws IOException {
                this.randomAccessFile2.close();
            }

            @Override
            public void write(int b) throws IOException {
                this.randomAccessFile2.write(b);
            }

            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                this.randomAccessFile2.write(b, off, len);
            }
        }

    }

    /** Lua {@code gg.toast(text [, fast])}: shows a toast prefixed with "Script:". */
    static final class Toast extends Script$ApiFunction {
        Toast() {
        }

        @Override
        protected int getY2() {
            return 2;
        }

        @Override
        public Varargs getNumberName(Varargs varargs) {
            String message = Tools.getN1(R.string.script) + ": " + varargs.getE(1);
            boolean fast = varargs.isV(2, false);
            LooperHelper.handleRunnable3(new Inner1(this, message, fast));
            return LuaValue.LUA_VALUE5;
        }

        @Override
        String getReplace() {
            return "gg.toast(string text [, bool fast = false]) -> nil";
        }

        /** UI-thread step of {@code gg.toast}: shows the message as a short ({@code fast}) or long toast. */
        static class Inner1 implements Runnable {

            final String text;

            final boolean flag;

            final Toast script$toast2;

            Inner1(Toast toast, String message, boolean fast) {
                this.script$toast2 = toast;
                this.text = message;
                this.flag = fast;
            }

            @Override
            public void run() {
                Tools.handleK1(DHelper.getG(text), flag ? 0 : 1);
            }
        }

    }

    /** Thrown by {@code os.exit} to stop the script with an exit code. */
    public static final class OsExit extends LuaValueException {
        final int intValue;

        public OsExit(int exitCode) {
            super("called os.exit(" + exitCode + ')');
            this.intValue = exitCode;
        }
    }

}

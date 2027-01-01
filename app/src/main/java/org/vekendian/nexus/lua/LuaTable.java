package org.vekendian.nexus.lua;


import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.runtime.LuaBuffer;
import org.vekendian.nexus.script.Script$ApiFunction;
import org.vekendian.nexus.util.ToolsHelper11;


public class LuaTable extends LuaValue implements LuaValueCallback {
    private static final LuaString LUA_STRING31 = LuaValue.getLuaString11("n");
    private static final LuaTableLuaValueCallback[] LUA_TABLE_LUA_VALUE_CALLBACK_ARRAY = new LuaTableLuaValueCallback[0];
    private static volatile Set set = null;
    private static volatile int intValue30 = 0;
    LuaValue[] luaValueArray;
    LuaTableLuaValueCallback[] luaTableLuaValueCallbackArray;
    protected int intValue31;
    protected LuaValueCallback luaValueCallback;

    public LuaTable() {
        this.luaValueArray = LuaValue.LUA_VALUE_ARRAY;
        this.luaTableLuaValueCallbackArray = LUA_TABLE_LUA_VALUE_CALLBACK_ARRAY;
    }

    public LuaTable(int arraySize, int hashSize) {
        handleXmW3(arraySize, hashSize);
    }

    public LuaTable(Varargs values, int firstIndex) {
        int skipped = firstIndex - 1;
        int count = Math.max(values.getU() - skipped, 0);
        handleXmW3(count, 1);
        handleXmJ2(LUA_STRING31, LuaValue.getLuaLong(count));
        for (int index = 1; index <= count; index++) {
            handleXmE2(index, values.getLuaValue37(index + skipped));
        }
    }

    public LuaTable(LuaValue[] namedValues, LuaValue[] unnamedValues, Varargs lastArgs) {
        int namedLength = namedValues != null ? namedValues.length : 0;
        int unnamedCount = unnamedValues != null ? unnamedValues.length : 0;
        handleXmW3((lastArgs != null ? lastArgs.getU() : 0) + unnamedCount, namedLength >> 1);
        int index = 0;
        while (index < unnamedCount) {
            int key = index + 1;
            handleXmY1(key, unnamedValues[index]);
            index = key;
        }
        if (lastArgs != null) {
            int lastCount = lastArgs.getU();
            for (int key = 1; key <= lastCount; key++) {
                handleXmY1(unnamedCount + key, lastArgs.getLuaValue37(key));
            }
        }
        for (int key = 0; key < namedLength; key += 2) {
            int valueIndex = key + 1;
            if (!namedValues[valueIndex].isL1()) {
                handleXmD2(namedValues[key], namedValues[valueIndex]);
            }
        }
    }

    private static LuaValue[] getXmA3(LuaValue[] luaValueArr, int v3i) {
        xm_A3State st = new xm_A3State();
        st.v2o = luaValueArr;
        st.v3i = v3i;
        return xm_A3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_A3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_A3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static LuaValue[] xm_A3_run(xm_A3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v3o = new LuaValue[v3i];
                    pc = 1;
                    v0i = Array.getLength(v2o);
                    v1i = 0;
                    pc = 3;
                    System.arraycopy(v2o, v1i, v3o, v1i, v0i);
                    resultO = v3o;
                    return (LuaValue[]) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_A3_handler(pc, e);
                if (h < 0) {
                    xm_A3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_A3_ctypes = {
    };
    private static final int[] xm_A3_handlers = {
        
    };
    private static int xm_A3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_A3_handlers.length; i += 4) {
            if (pc < xm_A3_handlers[i] || pc >= xm_A3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_A3_handlers[i + 3];
            if (ti < 0 || xm_A3_ctypes[ti].isInstance(obj)) {
                return xm_A3_handlers[i + 2];
            }
        }
        return -1;
    }

    private void handleXmB3(int v4i, int v5i, LuaValue luaValue) {
        xm_B3State st = new xm_B3State();
        st.v3o = this;
        st.v4i = v4i;
        st.v5i = v5i;
        st.v6o = luaValue;
        xm_B3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_B3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_B3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        Object v6o;
    }

    private static void xm_B3_run(xm_B3State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    L0: while (true) {
                        v0i = v4i * 2;
                        M19: {
                            if (v0i > v5i) {
                                break M19;
                            } else {
                                M8: {
                                    if (v0i >= v5i) {
                                        break M8;
                                    } else {
                                        v1i = v0i + 1;
                                        pc = 4;
                                        tmpI = (((LuaTable) v3o).isXmV2(v0i, v1i, (LuaValue) v6o)) ? 1 : 0;
                                        v2i = tmpI;
                                        v2o = null;
                                        if (v2i == 0 && v2o == null) {
                                            break M8;
                                        } else {
                                            v0i = v1i;
                                            break M8;
                                        }
                                    }
                                }
                                pc = 8;
                                tmpI = (((LuaTable) v3o).isXmV2(v4i, v0i, (LuaValue) v6o)) ? 1 : 0;
                                v1i = tmpI;
                                v1o = null;
                                if (v1i == 0 && v1o == null) {
                                    break M19;
                                } else {
                                    pc = 11;
                                    tmpO = ((LuaTable) v3o).getXmC32(v4i);
                                    v1o = tmpO;
                                    pc = 13;
                                    tmpO = ((LuaTable) v3o).getXmC32(v0i);
                                    v2o = tmpO;
                                    pc = 15;
                                    ((LuaTable) v3o).handleXmE2(v4i, (LuaValue) v2o);
                                    pc = 16;
                                    ((LuaTable) v3o).handleXmE2(v0i, (LuaValue) v1o);
                                    v4i = v0i;
                                    continue L0;
                                }
                            }
                        }
                        return;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_B3_handler(pc, e);
                if (h < 0) {
                    xm_B3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_B3_ctypes = {
    };
    private static final int[] xm_B3_handlers = {
        
    };
    private static int xm_B3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_B3_handlers.length; i += 4) {
            if (pc < xm_B3_handlers[i] || pc >= xm_B3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_B3_handlers[i + 3];
            if (ti < 0 || xm_B3_ctypes[ti].isInstance(obj)) {
                return xm_B3_handlers[i + 2];
            }
        }
        return -1;
    }

    private LuaTableLuaValueCallback2 getXmC3(LuaValue luaValue) {
        xm_C3State st = new xm_C3State();
        st.v2o = this;
        st.v3o = luaValue;
        return xm_C3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_C3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_C3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static LuaTableLuaValueCallback2 xm_C3_run(xm_C3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaTable) v2o).intValue31;
                    M14: {
                        if (v0i <= 0) {
                            break M14;
                        } else {
                            pc = 2;
                            v0o = ((LuaTable) v2o).luaTableLuaValueCallbackArray;
                            pc = 3;
                            tmpI = ((LuaTable) v2o).getXmI3((LuaValue) v3o);
                            v1i = tmpI;
                            pc = 5;
                            v0o = ((Object[]) v0o)[v1i];
                            v0i = 0;
                            L6: while (true) {
                                if ((v0o == null && v0i == 0)) {
                                    break M14;
                                } else {
                                    pc = 7;
                                    tmpO = ((LuaTableLuaValueCallback) v0o).getLuaTableLua4((LuaValue) v3o);
                                    v1o = tmpO;
                                    v1i = 0;
                                    if ((v1o == null && v1i == 0)) {
                                        pc = 11;
                                        tmpO = ((LuaTableLuaValueCallback) v0o).getLuaTableM3();
                                        v0o = tmpO;
                                        v0i = 0;
                                        continue L6;
                                    } else {
                                        resultO = v1o;
                                        return (LuaTableLuaValueCallback2) resultO;
                                    }
                                }
                            }
                        }
                    }
                    v3o = null;
                    resultO = v3o;
                    return (LuaTableLuaValueCallback2) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_C3_handler(pc, e);
                if (h < 0) {
                    xm_C3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_C3_ctypes = {
    };
    private static final int[] xm_C3_handlers = {
        
    };
    private static int xm_C3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_C3_handlers.length; i += 4) {
            if (pc < xm_C3_handlers[i] || pc >= xm_C3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_C3_handlers[i + 3];
            if (ti < 0 || xm_C3_ctypes[ti].isInstance(obj)) {
                return xm_C3_handlers[i + 2];
            }
        }
        return -1;
    }

    private boolean isXmU2(int v4i, LuaValue luaValue) {
        xm_U2State st = new xm_U2State();
        st.v3o = this;
        st.v4i = v4i;
        st.v5o = luaValue;
        return xm_U2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_U2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_U2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static boolean xm_U2_run(xm_U2State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M17: {
                        if (v4i <= 0) {
                            break M17;
                        } else {
                            pc = 1;
                            v0o = ((LuaTable) v3o).luaValueArray;
                            pc = 2;
                            v1i = Array.getLength(v0o);
                            if (v4i > v1i) {
                                break M17;
                            } else {
                                v1i = 1;
                                v4i = v4i - v1i;
                                pc = 6;
                                tmpI = (((LuaValue) v5o).isL1()) ? 1 : 0;
                                v2i = tmpI;
                                v2o = null;
                                M15: {
                                    if (v2i == 0 && v2o == null) {
                                        pc = 11;
                                        v2o = ((LuaTable) v3o).luaValueCallback;
                                        v2i = 0;
                                        if ((v2o == null && v2i == 0)) {
                                            break M15;
                                        } else {
                                            pc = 13;
                                            tmpO = ((LuaValueCallback) v2o).getXmGRun((LuaValue) v5o);
                                            v5o = tmpO;
                                            break M15;
                                        }
                                    } else {
                                        v5o = null;
                                        break M15;
                                    }
                                }
                                pc = 15;
                                ((Object[]) v0o)[v4i] = v5o;
                                resultI = v1i;
                                return resultI != 0;
                            }
                        }
                    }
                    v4i = 0;
                    resultI = v4i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_U2_handler(pc, e);
                if (h < 0) {
                    xm_U2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_U2_ctypes = {
    };
    private static final int[] xm_U2_handlers = {
        
    };
    private static int xm_U2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_U2_handlers.length; i += 4) {
            if (pc < xm_U2_handlers[i] || pc >= xm_U2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_U2_handlers[i + 3];
            if (ti < 0 || xm_U2_ctypes[ti].isInstance(obj)) {
                return xm_U2_handlers[i + 2];
            }
        }
        return -1;
    }

    private boolean isXmV2(int v1i, int v2i, LuaValue luaValue) {
        xm_V2State st = new xm_V2State();
        st.v0o = this;
        st.v1i = v1i;
        st.v2i = v2i;
        st.v3o = luaValue;
        return xm_V2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_V2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_V2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v3i;
    }

    private static boolean xm_V2_run(xm_V2State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaTable) v0o).getXmC32(v1i);
                    v1o = tmpO;
                    v1i = 0;
                    pc = 2;
                    tmpO = ((LuaTable) v0o).getXmC32(v2i);
                    v2o = tmpO;
                    v2i = 0;
                    M16: {
                        if ((v1o == null && v1i == 0)) {
                            break M16;
                        } else {
                            if ((v2o != null || v2i != 0)) {
                                if ((v3o == null && v3i == 0)) {
                                    pc = 13;
                                    tmpI = (((LuaValue) v1o).isXmU1((LuaValue) v2o)) ? 1 : 0;
                                    v1i = tmpI;
                                    resultI = v1i;
                                    return resultI != 0;
                                } else {
                                    pc = 8;
                                    tmpO = ((LuaValue) v3o).call((LuaValue) v1o, (LuaValue) v2o);
                                    v1o = tmpO;
                                    pc = 10;
                                    tmpI = (((LuaValue) v1o).isFlag122()) ? 1 : 0;
                                    v1i = tmpI;
                                    resultI = v1i;
                                    return resultI != 0;
                                }
                            } else {
                                break M16;
                            }
                        }
                    }
                    v1i = 0;
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_V2_handler(pc, e);
                if (h < 0) {
                    xm_V2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_V2_ctypes = {
    };
    private static final int[] xm_V2_handlers = {
        
    };
    private static int xm_V2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_V2_handlers.length; i += 4) {
            if (pc < xm_V2_handlers[i] || pc >= xm_V2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_V2_handlers[i + 3];
            if (ti < 0 || xm_V2_ctypes[ti].isInstance(obj)) {
                return xm_V2_handlers[i + 2];
            }
        }
        return -1;
    }

    private int getXmX2() {
        xm_X2State st = new xm_X2State();
        st.v4o = this;
        return xm_X2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_X2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_X2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
    }

    private static int xm_X2_run(xm_X2State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    v1i = 0;
                    L2: while (true) {
                        pc = 2;
                        v2o = ((LuaTable) v4o).luaTableLuaValueCallbackArray;
                        pc = 3;
                        v3i = Array.getLength(v2o);
                        if (v0i >= v3i) {
                            resultI = v1i;
                            return resultI;
                        } else {
                            pc = 5;
                            v2o = ((Object[]) v2o)[v0i];
                            v2i = 0;
                            L6: while (true) {
                                if ((v2o == null && v2i == 0)) {
                                    v0i = v0i + 1;
                                    continue L2;
                                } else {
                                    pc = 7;
                                    tmpO = ((LuaTableLuaValueCallback) v2o).getThis();
                                    v3o = tmpO;
                                    v3i = 0;
                                    M11: {
                                        if ((v3o == null && v3i == 0)) {
                                            break M11;
                                        } else {
                                            v1i = v1i + 1;
                                            break M11;
                                        }
                                    }
                                    pc = 11;
                                    tmpO = ((LuaTableLuaValueCallback) v2o).getLuaTableM3();
                                    v2o = tmpO;
                                    v2i = 0;
                                    continue L6;
                                }
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_X2_handler(pc, e);
                if (h < 0) {
                    xm_X2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_X2_ctypes = {
    };
    private static final int[] xm_X2_handlers = {
        
    };
    private static int xm_X2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_X2_handlers.length; i += 4) {
            if (pc < xm_X2_handlers[i] || pc >= xm_X2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_X2_handlers[i + 3];
            if (ti < 0 || xm_X2_ctypes[ti].isInstance(obj)) {
                return xm_X2_handlers[i + 2];
            }
        }
        return -1;
    }

    private int getXmY2(int[] v10o) {
        xm_Y2State st = new xm_Y2State();
        st.v9o = this;
        st.v10o = v10o;
        return xm_Y2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Y2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Y2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        Object v9o;
        Object v10o;
    }

    private static int xm_Y2_run(xm_Y2State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v9o = st.v9o;
        Object v10o = st.v10o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    v1i = 1;
                    v2i = 0;
                    v3i = 1;
                    v4i = 0;
                    L5: while (true) {
                        v5i = 31;
                        M29: {
                            if (v2i >= v5i) {
                                break M29;
                            } else {
                                pc = 7;
                                v5o = ((LuaTable) v9o).luaValueArray;
                                pc = 8;
                                v6i = Array.getLength(v5o);
                                if (v3i <= v6i) {
                                    pc = 11;
                                    v5i = Array.getLength(v5o);
                                    v6i = v1i << v2i;
                                    pc = 13;
                                    tmpI = Math.min(v5i, v6i);
                                    v5i = tmpI;
                                    v6i = 0;
                                    L16: while (true) {
                                        if (v3i > v5i) {
                                            pc = 25;
                                            ((int[]) v10o)[v2i] = v6i;
                                            v4i = v4i + v6i;
                                            v2i = v2i + 1;
                                            continue L5;
                                        } else {
                                            pc = 17;
                                            v7o = ((LuaTable) v9o).luaValueArray;
                                            v8i = v3i + 1;
                                            v3i = v3i + 0xffffffff;
                                            pc = 20;
                                            v3o = ((Object[]) v7o)[v3i];
                                            v3i = 0;
                                            M23: {
                                                if ((v3o == null && v3i == 0)) {
                                                    break M23;
                                                } else {
                                                    v6i = v6i + 1;
                                                    break M23;
                                                }
                                            }
                                            v3i = v8i;
                                            continue L16;
                                        }
                                    }
                                } else {
                                    break M29;
                                }
                            }
                        }
                        L29: while (true) {
                            pc = 29;
                            v2o = ((LuaTable) v9o).luaTableLuaValueCallbackArray;
                            pc = 30;
                            v3i = Array.getLength(v2o);
                            if (v0i >= v3i) {
                                resultI = v4i;
                                return resultI;
                            } else {
                                pc = 32;
                                v2o = ((Object[]) v2o)[v0i];
                                v2i = 0;
                                L33: while (true) {
                                    if ((v2o == null && v2i == 0)) {
                                        v0i = v0i + 1;
                                        continue L29;
                                    } else {
                                        v3i = 2147483647;
                                        pc = 35;
                                        tmpI = ((LuaTableLuaValueCallback) v2o).getR(v3i);
                                        v3i = tmpI;
                                        M44: {
                                            if (v3i <= 0) {
                                                break M44;
                                            } else {
                                                pc = 38;
                                                tmpI = LuaTable.getXmU3(v3i);
                                                v3i = tmpI;
                                                pc = 40;
                                                v5i = ((int[]) v10o)[v3i];
                                                v5i = v5i + v1i;
                                                pc = 42;
                                                ((int[]) v10o)[v3i] = v5i;
                                                v4i = v4i + 1;
                                                break M44;
                                            }
                                        }
                                        pc = 44;
                                        tmpO = ((LuaTableLuaValueCallback) v2o).getLuaTableM3();
                                        v2o = tmpO;
                                        v2i = 0;
                                        continue L33;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_Y2_handler(pc, e);
                if (h < 0) {
                    xm_Y2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Y2_ctypes = {
    };
    private static final int[] xm_Y2_handlers = {
        
    };
    private static int xm_Y2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Y2_handlers.length; i += 4) {
            if (pc < xm_Y2_handlers[i] || pc >= xm_Y2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Y2_handlers[i + 3];
            if (ti < 0 || xm_Y2_ctypes[ti].isInstance(obj)) {
                return xm_Y2_handlers[i + 2];
            }
        }
        return -1;
    }

    protected static LuaTableLuaValue4 getXmZ2(LuaValue luaValue, LuaValue v6o) {
        xm_Z2State st = new xm_Z2State();
        st.v5o = luaValue;
        st.v6o = v6o;
        return xm_Z2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Z2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Z2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static LuaTableLuaValue4 xm_Z2_run(xm_Z2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        long tmpJ = st.tmpJ;
        double tmpD = st.tmpD;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        double v0d = st.v0d;
        long v2j = st.v2j;
        double v2d = st.v2d;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        double v6d = st.v6d;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (((LuaValue) v5o).isXmI1()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    if (v0i == 0 && v0o == null) {
                        v0i = (v6o instanceof LuaBoolean) ? 1 : 0;
                        v0o = null;
                        if (v0i == 0 && v0o == null) {
                            v0i = (v6o instanceof LuaLong) ? 1 : 0;
                            v0o = null;
                            if (v0i == 0 && v0o == null) {
                                v0i = (v6o instanceof LuaDouble) ? 1 : 0;
                                v0o = null;
                                if (v0i == 0 && v0o == null) {
                                    pc = 44;
                                    v0o = new LuaTableLuaValue10((LuaValue) v5o, (LuaValue) v6o);
                                    resultO = v0o;
                                    return (LuaTableLuaValue4) resultO;
                                } else {
                                    pc = 31;
                                    tmpD = ((LuaValue) v6o).getDoubleValue2();
                                    v0d = tmpD;
                                    v6d = (float) v0d;
                                    v2d = v6d;
                                    pc = 35;
                                    v4i = (Double.isNaN(v2d) || Double.isNaN(v0d) ? -1 : (v2d < v0d ? -1 : (v2d == v0d ? 0 : 1)));
                                    v4o = null;
                                    if (v4i != 0 || v4o != null) {
                                        pc = 41;
                                        v6o = new LuaTableLuaValue3((LuaValue) v5o, v0d);
                                        resultO = v6o;
                                        return (LuaTableLuaValue4) resultO;
                                    } else {
                                        pc = 38;
                                        v0o = new LuaTableLuaValue5((LuaValue) v5o, (float) v6d);
                                        resultO = v0o;
                                        return (LuaTableLuaValue4) resultO;
                                    }
                                }
                            } else {
                                pc = 17;
                                tmpJ = ((LuaValue) v6o).getXmZ22();
                                v0j = tmpJ;
                                v6i = (int) v0j;
                                v2j = v6i;
                                v4i = Long.compare(v2j, v0j);
                                v4o = null;
                                if (v4i != 0 || v4o != null) {
                                    pc = 27;
                                    v6o = new LuaTableLuaValue9((LuaValue) v5o, v0j);
                                    resultO = v6o;
                                    return (LuaTableLuaValue4) resultO;
                                } else {
                                    pc = 24;
                                    v0o = new LuaTableLuaValue7((LuaValue) v5o, v6i);
                                    resultO = v0o;
                                    return (LuaTableLuaValue4) resultO;
                                }
                            }
                        } else {
                            pc = 11;
                            tmpI = (((LuaValue) v6o).isFlag122()) ? 1 : 0;
                            v6i = tmpI;
                            pc = 13;
                            v0o = new LuaTableLuaValue((LuaValue) v5o, (v6i != 0));
                            resultO = v0o;
                            return (LuaTableLuaValue4) resultO;
                        }
                    } else {
                        pc = 4;
                        tmpI = ((LuaValue) v5o).getXmY22();
                        v5i = tmpI;
                        pc = 6;
                        v0o = new LuaValue6(v5i, (LuaValue) v6o);
                        resultO = v0o;
                        return (LuaTableLuaValue4) resultO;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_Z2_handler(pc, e);
                if (h < 0) {
                    xm_Z2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Z2_ctypes = {
    };
    private static final int[] xm_Z2_handlers = {
        
    };
    private static int xm_Z2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Z2_handlers.length; i += 4) {
            if (pc < xm_Z2_handlers[i] || pc >= xm_Z2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Z2_handlers[i + 3];
            if (ti < 0 || xm_Z2_ctypes[ti].isInstance(obj)) {
                return xm_Z2_handlers[i + 2];
            }
        }
        return -1;
    }

    private void runXmA3() {
        xm_a3StateLc st = new xm_a3StateLc();
        st.v3o = this;
        xm_a3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_a3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_a3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
    }

    private static void xm_a3_run(xm_a3StateLc st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    L1: while (true) {
                        pc = 1;
                        v1o = ((LuaTable) v3o).luaValueArray;
                        pc = 2;
                        v2i = Array.getLength(v1o);
                        if (v0i >= v2i) {
                            return;
                        } else {
                            pc = 4;
                            v2o = ((LuaTable) v3o).luaValueCallback;
                            pc = 5;
                            tmpO = ((LuaValueCallback) v2o).getXmORun((LuaValue[]) v1o, v0i);
                            v0i = v0i + 1;
                            continue L1;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_a3_handler(pc, e);
                if (h < 0) {
                    xm_a3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_a3_ctypes = {
    };
    private static final int[] xm_a3_handlers = {
        
    };
    private static int xm_a3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_a3_handlers.length; i += 4) {
            if (pc < xm_a3_handlers[i] || pc >= xm_a3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_a3_handlers[i + 3];
            if (ti < 0 || xm_a3_ctypes[ti].isInstance(obj)) {
                return xm_a3_handlers[i + 2];
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:113:0x0217  */
    /* JADX WARN: Code duplicated, block: B:114:0x021a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0223  */
    /* JADX WARN: Code duplicated, block: B:118:0x022c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0233 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x0235  */
    /* JADX WARN: Code duplicated, block: B:123:0x0238  */
    /* JADX WARN: Code duplicated, block: B:125:0x023c  */
    /* JADX WARN: Code duplicated, block: B:127:0x0240  */
    /* JADX WARN: Code duplicated, block: B:129:0x0244  */
    /* JADX WARN: Code duplicated, block: B:131:0x0248  */
    /* JADX WARN: Code duplicated, block: B:132:0x024a  */
    /* JADX WARN: Code duplicated, block: B:133:0x024d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0250  */
    /* JADX WARN: Code duplicated, block: B:135:0x0253  */
    /* JADX WARN: Code duplicated, block: B:136:0x0256  */
    /* JADX WARN: Code duplicated, block: B:137:0x0259  */
    /* JADX WARN: Code duplicated, block: B:138:0x025c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0260  */
    /* JADX WARN: Code duplicated, block: B:142:0x0268  */
    /* JADX WARN: Code duplicated, block: B:144:0x026f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x0271 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:146:0x0273  */
    /* JADX WARN: Code duplicated, block: B:149:0x0277  */
    /* JADX WARN: Code duplicated, block: B:150:0x027a  */
    /* JADX WARN: Code duplicated, block: B:151:0x027d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0280  */
    /* JADX WARN: Code duplicated, block: B:155:0x0288  */
    /* JADX WARN: Code duplicated, block: B:157:0x0294  */
    /* JADX WARN: Code duplicated, block: B:160:0x029a  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:164:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:166:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:168:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:169:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:171:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:81:0x017f  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d2  */
    private Appendable getXmB3(String v28o, Appendable appendable, Map map) {
        xm_b3StateLc st = new xm_b3StateLc();
        st.v27o = this;
        st.v28o = v28o;
        st.v29o = appendable;
        st.v30o = map;
        return xm_b3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_b3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_b3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
        int v10i;
        long v10j;
        Object v10o;
        double v10d;
        int v11i;
        long v11j;
        Object v11o;
        double v11d;
        int v12i;
        long v12j;
        Object v12o;
        double v12d;
        int v13i;
        long v13j;
        Object v13o;
        double v13d;
        int v14i;
        long v14j;
        Object v14o;
        double v14d;
        int v15i;
        long v15j;
        Object v15o;
        double v15d;
        int v16i;
        long v16j;
        Object v16o;
        double v16d;
        int v17i;
        long v17j;
        Object v17o;
        double v17d;
        int v18i;
        long v18j;
        Object v18o;
        double v18d;
        int v19i;
        long v19j;
        Object v19o;
        double v19d;
        int v20i;
        long v20j;
        Object v20o;
        double v20d;
        int v21i;
        long v21j;
        Object v21o;
        double v21d;
        int v22i;
        long v22j;
        Object v22o;
        double v22d;
        int v23i;
        long v23j;
        Object v23o;
        double v23d;
        int v24i;
        long v24j;
        Object v24o;
        double v24d;
        int v25i;
        long v25j;
        Object v25o;
        double v25d;
        int v26i;
        long v26j;
        Object v26o;
        double v26d;
        Object v27o;
        Object v28o;
        Object v29o;
        Object v30o;
    }

    private static Appendable xm_b3_run(xm_b3StateLc st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        long tmpJ = st.tmpJ;
        double tmpD = st.tmpD;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        long v8j = st.v8j;
        Object v8o = st.v8o;
        int v9i = st.v9i;
        Object v9o = st.v9o;
        double v9d = st.v9d;
        Object v10o = st.v10o;
        int v11i = st.v11i;
        long v11j = st.v11j;
        Object v11o = st.v11o;
        double v11d = st.v11d;
        int v12i = st.v12i;
        Object v12o = st.v12o;
        int v13i = st.v13i;
        long v13j = st.v13j;
        Object v13o = st.v13o;
        int v14i = st.v14i;
        Object v14o = st.v14o;
        int v15i = st.v15i;
        Object v15o = st.v15o;
        int v16i = st.v16i;
        Object v16o = st.v16o;
        int v17i = st.v17i;
        Object v17o = st.v17o;
        int v18i = st.v18i;
        Object v18o = st.v18o;
        int v19i = st.v19i;
        Object v19o = st.v19o;
        int v20i = st.v20i;
        Object v20o = st.v20o;
        Object v21o = st.v21o;
        int v22i = st.v22i;
        int v23i = st.v23i;
        int v24i = st.v24i;
        int v25i = st.v25i;
        Object v25o = st.v25o;
        int v26i = st.v26i;
        Object v27o = st.v27o;
        Object v28o = st.v28o;
        Object v29o = st.v29o;
        Object v30o = st.v30o;
        while (true) {
            try {
            M392: {
                M381: {
                    switch (pc) {
                        case 378: {
                            v0o = throwable;
                            v2o = v0o;
                            pc = 380;
                            tmpI = WriteHelper.getThrowable((Throwable) v2o);
                            break M381;
                        }
                        default: {
                            v1o = v28o;
                            v2o = v29o;
                            v0o = v30o;
                            v0i = 0;
                            pc = 3;
                            v3o = LuaTable.set;
                            v3i = 0;
                            v4o = v27o;
                            M7: {
                                if ((v3o == null && v3i == 0)) {
                                    break M7;
                                } else {
                                    pc = 6;
                                    tmpI = (((Set) v3o).add(v4o)) ? 1 : 0;
                                    break M7;
                                }
                            }
                            v5o = "{ -- ";
                            pc = 8;
                            tmpO = ((Appendable) v2o).append((CharSequence) v5o);
                            pc = 9;
                            tmpO = ((LuaValue) v27o).getE2();
                            v5o = tmpO;
                            pc = 11;
                            tmpO = ((Appendable) v2o).append((CharSequence) v5o);
                            v5o = "(";
                            pc = 13;
                            tmpO = ((Appendable) v2o).append((CharSequence) v5o);
                            pc = 14;
                            tmpI = ((Object) v27o).hashCode();
                            v5i = tmpI;
                            pc = 16;
                            tmpO = Integer.toHexString(v5i);
                            v5o = tmpO;
                            pc = 18;
                            tmpO = ((Appendable) v2o).append((CharSequence) v5o);
                            v5o = ")\n";
                            pc = 20;
                            tmpO = ((Appendable) v2o).append((CharSequence) v5o);
                            pc = 21;
                            tmpI = ((LuaTable) v27o).getIntValue262();
                            v6i = tmpI;
                            v6o = null;
                            pc = 23;
                            v7i = LuaTable.intValue30;
                            v7i = v7i + v6i;
                            pc = 25;
                            LuaTable.intValue30 = v7i;
                            v8i = 1;
                            v8o = null;
                            M43: {
                                if (v6i != 0 || v6o != null) {
                                    pc = 30;
                                    tmpI = Math.abs(v6i);
                                    v9i = tmpI;
                                    v9d = (double) v9i;
                                    pc = 33;
                                    tmpD = Math.log10(v9d);
                                    v9d = tmpD;
                                    v11j = 4607182418800017408L;
                                    v11d = Double.longBitsToDouble(v11j);
                                    v9d = v9d + v11d;
                                    v13j = 4621819117588971520L;
                                    pc = 38;
                                    tmpD = Math.min(Double.longBitsToDouble(v13j), v9d);
                                    v9d = tmpD;
                                    pc = 40;
                                    tmpD = Math.max(Double.longBitsToDouble(v11j), v9d);
                                    v9d = tmpD;
                                    v9i = (int) v9d;
                                    break M43;
                                } else {
                                    v9i = 1;
                                    break M43;
                                }
                            }
                            pc = 43;
                            tmpO = ((LuaTable) v27o).getXmS3();
                            v10o = tmpO;
                            pc = 45;
                            tmpI = ((String) v28o).length();
                            v11i = tmpI;
                            M51: {
                                if (v11i <= 0) {
                                    v11i = 0;
                                    v11o = null;
                                    break M51;
                                } else {
                                    v11i = 1;
                                    v11o = null;
                                    break M51;
                                }
                            }
                            pc = 51;
                            tmpI = ((String) v28o).length();
                            v13i = tmpI;
                            v13o = null;
                            M57: {
                                if ((v13i != v8i || v13o != v8o)) {
                                    v13i = 0;
                                    v13o = null;
                                    break M57;
                                } else {
                                    v13i = 1;
                                    v13o = null;
                                    break M57;
                                }
                            }
                            v14i = 10000;
                            M62: {
                                if (v7i >= v14i) {
                                    v7i = 0;
                                    v7o = null;
                                    break M62;
                                } else {
                                    v7i = 1;
                                    v7o = null;
                                    break M62;
                                }
                            }
                            v12i = 1;
                            v12o = null;
                            v15o = null;
                            v16i = 1;
                            v16o = null;
                            v17i = 0;
                            v17o = null;
                            L66: while (true) {
                                pc = 66;
                                tmpI = (((LuaTable2) v10o).isC()) ? 1 : 0;
                                v18i = tmpI;
                                v18o = null;
                                if (v18i == 0 && v18o == null) {
                                    v25o = v15o;
                                    v25i = 0;
                                    if ((v25o == null && v25i == 0)) {
                                        break M392;
                                    } else {
                                        pc = 376;
                                        Collections.sort((List) v25o);
                                        break M381;
                                    }
                                } else {
                                    pc = 69;
                                    tmpO = ((LuaTable2) v10o).getLuaValue();
                                    v14o = tmpO;
                                    M77: {
                                        if (v13i == 0 && v13o == null) {
                                            break M77;
                                        } else {
                                            if ((v0o == null && v0i == 0)) {
                                                break M77;
                                            } else {
                                                pc = 73;
                                                tmpO = ((Map) v0o).get(v14o);
                                                v19o = tmpO;
                                                v19i = 0;
                                                if ((v19o != null || v19i != 0)) {
                                                    break M77;
                                                } else {
                                                    continue L66;
                                                }
                                            }
                                        }
                                    }
                                    M91: {
                                        if (v7i == 0 && v7o == null) {
                                            break M91;
                                        } else {
                                            if (v16i == 0 && v16o == null) {
                                                break M91;
                                            } else {
                                                pc = 79;
                                                tmpI = (((LuaValue) v14o).isXmI1()) ? 1 : 0;
                                                v19i = tmpI;
                                                v19o = null;
                                                M90: {
                                                    if (v19i == 0 && v19o == null) {
                                                        break M90;
                                                    } else {
                                                        pc = 82;
                                                        tmpI = ((LuaValue) v14o).getXmY22();
                                                        v8i = tmpI;
                                                        v8o = null;
                                                        v20i = v12i + 1;
                                                        if ((v8i == v12i && v8o == v12o)) {
                                                            v12i = v20i;
                                                            v12o = null;
                                                            break M91;
                                                        } else {
                                                            v12i = v20i;
                                                            v12o = null;
                                                            break M90;
                                                        }
                                                    }
                                                }
                                                v16i = 0;
                                                v16o = null;
                                                break M91;
                                            }
                                        }
                                    }
                                    pc = 91;
                                    tmpI = (((LuaValue) v14o).isD1()) ? 1 : 0;
                                    v8i = tmpI;
                                    v8o = null;
                                    M100: {
                                        if (v8i == 0 && v8o == null) {
                                            pc = 95;
                                            tmpO = ((LuaTable2) v10o).getLuaValue2();
                                            v8o = tmpO;
                                            pc = 97;
                                            tmpI = (((LuaValue) v8o).isD1()) ? 1 : 0;
                                            v20i = tmpI;
                                            v20o = null;
                                            if (v20i == 0 && v20o == null) {
                                                M108: {
                                                    if (v16i == 0 && v16o == null) {
                                                        pc = 106;
                                                        v20o = new StringBuilder();
                                                        v4o = v20o;
                                                        break M108;
                                                    } else {
                                                        v4o = v2o;
                                                        break M108;
                                                    }
                                                }
                                                M110: {
                                                    if (v11i == 0 && v11o == null) {
                                                        break M110;
                                                    } else {
                                                        pc = 109;
                                                        tmpO = ((Appendable) v4o).append((CharSequence) v1o);
                                                        break M110;
                                                    }
                                                }
                                                v20i = v7i;
                                                v7o = "\t[";
                                                pc = 112;
                                                tmpO = ((Appendable) v4o).append((CharSequence) v7o);
                                                pc = 113;
                                                tmpI = (((LuaValue) v14o).isXmI1()) ? 1 : 0;
                                                v7i = tmpI;
                                                v7o = null;
                                                v21o = v10o;
                                                v10o = "\\'";
                                                v22i = v13i;
                                                v13o = "'";
                                                v2o = "\t}";
                                                v23i = v6i;
                                                v6o = "\t\t-- *** RECURSION ***\n";
                                                v24i = v12i;
                                                v12o = "{ -- table(";
                                                v25o = v15o;
                                                v25i = 0;
                                                M192: {
                                                    M171: {
                                                        M154: {
                                                            if (v7i == 0 && v7o == null) {
                                                                M173: {
                                                                    if ((v3o == null && v3i == 0)) {
                                                                        break M173;
                                                                    } else {
                                                                        v7i = (v14o instanceof LuaTable) ? 1 : 0;
                                                                        v7o = null;
                                                                        if (v7i == 0 && v7o == null) {
                                                                            break M173;
                                                                        } else {
                                                                            v7o = v14o;
                                                                            v7o = (LuaTable) v7o;
                                                                            pc = 138;
                                                                            tmpI = (((Set) v3o).contains(v7o)) ? 1 : 0;
                                                                            v15i = tmpI;
                                                                            v15o = null;
                                                                            if (v15i == 0 && v15o == null) {
                                                                                M165: {
                                                                                    if ((v17o != null || v17i != 0)) {
                                                                                        v26i = v9i;
                                                                                        break M165;
                                                                                    } else {
                                                                                        pc = 158;
                                                                                        v15o = new StringBuilder();
                                                                                        pc = 159;
                                                                                        tmpO = ((StringBuilder) v15o).append((String) v1o);
                                                                                        v26i = v9i;
                                                                                        v9i = 9;
                                                                                        pc = 162;
                                                                                        tmpO = ((StringBuilder) v15o).append((char) v9i);
                                                                                        pc = 163;
                                                                                        tmpO = ((StringBuilder) v15o).toString();
                                                                                        v17o = tmpO;
                                                                                        break M165;
                                                                                    }
                                                                                }
                                                                                v9o = v17o;
                                                                                pc = 169;
                                                                                tmpO = ((LuaTable) v7o).getXmB3((String) v9o, (Appendable) v4o, (Map) v0o);
                                                                                v17o = v9o;
                                                                                v17i = 0;
                                                                                break M171;
                                                                            } else {
                                                                                pc = 141;
                                                                                tmpO = ((Appendable) v4o).append((CharSequence) v12o);
                                                                                pc = 142;
                                                                                tmpI = ((Object) v7o).hashCode();
                                                                                v7i = tmpI;
                                                                                pc = 144;
                                                                                tmpO = Integer.toHexString(v7i);
                                                                                v7o = tmpO;
                                                                                pc = 146;
                                                                                tmpO = ((Appendable) v4o).append((CharSequence) v7o);
                                                                                pc = 147;
                                                                                tmpO = ((Appendable) v4o).append((CharSequence) v5o);
                                                                                M150: {
                                                                                    if (v11i == 0 && v11o == null) {
                                                                                        break M150;
                                                                                    } else {
                                                                                        pc = 149;
                                                                                        tmpO = ((Appendable) v4o).append((CharSequence) v1o);
                                                                                        break M150;
                                                                                    }
                                                                                }
                                                                                pc = 150;
                                                                                tmpO = ((Appendable) v4o).append((CharSequence) v6o);
                                                                                M153: {
                                                                                    if (v11i == 0 && v11o == null) {
                                                                                        break M153;
                                                                                    } else {
                                                                                        pc = 152;
                                                                                        tmpO = ((Appendable) v4o).append((CharSequence) v1o);
                                                                                        break M153;
                                                                                    }
                                                                                }
                                                                                pc = 153;
                                                                                tmpO = ((Appendable) v4o).append((CharSequence) v2o);
                                                                                break M154;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                v26i = v9i;
                                                                v7i = (v14o instanceof LuaString) ? 1 : 0;
                                                                v7o = null;
                                                                if (v7i == 0 && v7o == null) {
                                                                    pc = 188;
                                                                    tmpO = ((LuaValue) v14o).getIndexOf4();
                                                                    v7o = tmpO;
                                                                    pc = 190;
                                                                    tmpO = ((Appendable) v4o).append((CharSequence) v7o);
                                                                    break M171;
                                                                } else {
                                                                    v7i = 39;
                                                                    pc = 177;
                                                                    tmpO = ((Appendable) v4o).append((char) v7i);
                                                                    pc = 178;
                                                                    tmpO = ((LuaValue) v14o).getIndexOf4();
                                                                    v9o = tmpO;
                                                                    v9i = 0;
                                                                    pc = 180;
                                                                    tmpI = ((String) v9o).indexOf(v7i);
                                                                    v15i = tmpI;
                                                                    M185: {
                                                                        if (v15i < 0) {
                                                                            break M185;
                                                                        } else {
                                                                            pc = 183;
                                                                            tmpO = ((String) v9o).replace((CharSequence) v13o, (CharSequence) v10o);
                                                                            v9o = tmpO;
                                                                            v9i = 0;
                                                                            break M185;
                                                                        }
                                                                    }
                                                                    pc = 185;
                                                                    tmpO = ((Appendable) v4o).append((CharSequence) v9o);
                                                                    pc = 186;
                                                                    tmpO = ((Appendable) v4o).append((char) v7i);
                                                                    break M192;
                                                                }
                                                            } else {
                                                                pc = 126;
                                                                tmpI = ((LuaValue) v14o).getXmY22();
                                                                v7i = tmpI;
                                                                pc = 128;
                                                                tmpO = Integer.toString(v7i);
                                                                v7o = tmpO;
                                                                v15i = 32;
                                                                pc = 131;
                                                                tmpO = ToolsHelper11.getAppendable((Appendable) v4o, v9i, (char) v15i, (String) v7o);
                                                                break M154;
                                                            }
                                                        }
                                                        v26i = v9i;
                                                        break M171;
                                                    }
                                                    v9i = 0;
                                                    v9o = null;
                                                    break M192;
                                                }
                                                v7o = "] = ";
                                                pc = 193;
                                                tmpO = ((Appendable) v4o).append((CharSequence) v7o);
                                                v7i = 44;
                                                M342: {
                                                    M231: {
                                                        if ((v3o == null && v3i == 0)) {
                                                            break M231;
                                                        } else {
                                                            v15i = (v8o instanceof LuaTable) ? 1 : 0;
                                                            v15o = null;
                                                            if (v15i == 0 && v15o == null) {
                                                                break M231;
                                                            } else {
                                                                v8o = (LuaTable) v8o;
                                                                pc = 199;
                                                                tmpI = (((Set) v3o).contains(v8o)) ? 1 : 0;
                                                                v9i = tmpI;
                                                                v9o = null;
                                                                M227: {
                                                                    if (v9i == 0 && v9o == null) {
                                                                        M224: {
                                                                            if ((v17o != null || v17i != 0)) {
                                                                                break M224;
                                                                            } else {
                                                                                pc = 218;
                                                                                v2o = new StringBuilder();
                                                                                pc = 219;
                                                                                tmpO = ((StringBuilder) v2o).append((String) v1o);
                                                                                v6i = 9;
                                                                                pc = 221;
                                                                                tmpO = ((StringBuilder) v2o).append((char) v6i);
                                                                                pc = 222;
                                                                                tmpO = ((StringBuilder) v2o).toString();
                                                                                v17o = tmpO;
                                                                                break M224;
                                                                            }
                                                                        }
                                                                        v2o = v17o;
                                                                        pc = 225;
                                                                        tmpO = ((LuaTable) v8o).getXmB3((String) v2o, (Appendable) v4o, (Map) v0o);
                                                                        v17o = v2o;
                                                                        v17i = 0;
                                                                        break M227;
                                                                    } else {
                                                                        pc = 202;
                                                                        tmpO = ((Appendable) v4o).append((CharSequence) v12o);
                                                                        pc = 203;
                                                                        tmpI = ((Object) v8o).hashCode();
                                                                        v8i = tmpI;
                                                                        pc = 205;
                                                                        tmpO = Integer.toHexString(v8i);
                                                                        v8o = tmpO;
                                                                        pc = 207;
                                                                        tmpO = ((Appendable) v4o).append((CharSequence) v8o);
                                                                        pc = 208;
                                                                        tmpO = ((Appendable) v4o).append((CharSequence) v5o);
                                                                        M211: {
                                                                            if (v11i == 0 && v11o == null) {
                                                                                break M211;
                                                                            } else {
                                                                                pc = 210;
                                                                                tmpO = ((Appendable) v4o).append((CharSequence) v1o);
                                                                                break M211;
                                                                            }
                                                                        }
                                                                        pc = 211;
                                                                        tmpO = ((Appendable) v4o).append((CharSequence) v6o);
                                                                        M214: {
                                                                            if (v11i == 0 && v11o == null) {
                                                                                break M214;
                                                                            } else {
                                                                                pc = 213;
                                                                                tmpO = ((Appendable) v4o).append((CharSequence) v1o);
                                                                                break M214;
                                                                            }
                                                                        }
                                                                        pc = 214;
                                                                        tmpO = ((Appendable) v4o).append((CharSequence) v2o);
                                                                        break M227;
                                                                    }
                                                                }
                                                                pc = 227;
                                                                tmpO = ((Appendable) v4o).append((char) v7i);
                                                                v2i = 0;
                                                                v2o = null;
                                                                break M342;
                                                            }
                                                        }
                                                    }
                                                    v2i = (v8o instanceof LuaString) ? 1 : 0;
                                                    v2o = null;
                                                    M341: {
                                                        if (v2i == 0 && v2o == null) {
                                                            v2i = (v8o instanceof LuaLong) ? 1 : 0;
                                                            v2o = null;
                                                            if (v2i == 0 && v2o == null) {
                                                                pc = 335;
                                                                tmpO = ((LuaValue) v8o).getIndexOf4();
                                                                v2o = tmpO;
                                                                pc = 337;
                                                                tmpO = ((Appendable) v4o).append((CharSequence) v2o);
                                                                v2i = (v8o instanceof Script$ApiFunction) ? 1 : 0;
                                                                v2o = null;
                                                                if (v2i != 0 || v2o != null) {
                                                                    break M341;
                                                                } else {
                                                                    pc = 340;
                                                                    tmpO = ((Appendable) v4o).append((char) v7i);
                                                                    break M341;
                                                                }
                                                            } else {
                                                                M255: {
                                                                    M254: {
                                                                        if ((v9o == null && v9i == 0)) {
                                                                            break M254;
                                                                        } else {
                                                                            v2i = (v14o instanceof LuaString) ? 1 : 0;
                                                                            v2o = null;
                                                                            if (v2i == 0 && v2o == null) {
                                                                                break M254;
                                                                            } else {
                                                                                v2i = 1;
                                                                                v2o = null;
                                                                                break M255;
                                                                            }
                                                                        }
                                                                    }
                                                                    v2i = 0;
                                                                    v2o = null;
                                                                    break M255;
                                                                }
                                                                M332: {
                                                                    M331: {
                                                                        M267: {
                                                                            M269: {
                                                                                if (v2i == 0 && v2o == null) {
                                                                                    break M269;
                                                                                } else {
                                                                                    v6o = "address";
                                                                                    pc = 257;
                                                                                    tmpI = (((String) v9o).equals(v6o)) ? 1 : 0;
                                                                                    v6i = tmpI;
                                                                                    v6o = null;
                                                                                    if (v6i == 0 && v6o == null) {
                                                                                        break M269;
                                                                                    } else {
                                                                                        v2o = "0x";
                                                                                        pc = 261;
                                                                                        tmpO = ((Appendable) v4o).append((CharSequence) v2o);
                                                                                        pc = 262;
                                                                                        tmpJ = ((LuaValue) v8o).getXmZ22();
                                                                                        v8j = tmpJ;
                                                                                        pc = 264;
                                                                                        tmpO = Long.toHexString(v8j);
                                                                                        v2o = tmpO;
                                                                                        pc = 266;
                                                                                        tmpO = ((Appendable) v4o).append((CharSequence) v2o);
                                                                                        break M267;
                                                                                    }
                                                                                }
                                                                            }
                                                                            pc = 269;
                                                                            tmpO = ((LuaValue) v8o).getIndexOf4();
                                                                            v6o = tmpO;
                                                                            pc = 271;
                                                                            tmpO = ((Appendable) v4o).append((CharSequence) v6o);
                                                                            if (v2i == 0 && v2o == null) {
                                                                                break M267;
                                                                            } else {
                                                                                v2o = "flags";
                                                                                pc = 274;
                                                                                tmpI = (((String) v9o).equals(v2o)) ? 1 : 0;
                                                                                v2i = tmpI;
                                                                                v2o = null;
                                                                                v6i = 2;
                                                                                v6o = null;
                                                                                if (v2i == 0 && v2o == null) {
                                                                                    v2o = "freezeType";
                                                                                    pc = 311;
                                                                                    tmpI = (((String) v9o).equals(v2o)) ? 1 : 0;
                                                                                    v2i = tmpI;
                                                                                    v2o = null;
                                                                                    if (v2i == 0 && v2o == null) {
                                                                                        break M267;
                                                                                    } else {
                                                                                        pc = 314;
                                                                                        tmpI = ((LuaValue) v8o).getXmY22();
                                                                                        v2i = tmpI;
                                                                                        v2o = null;
                                                                                        v9i = 1;
                                                                                        v9o = null;
                                                                                        if (v2i == 0 && v2o == null) {
                                                                                            v2o = "gg.FREEZE_NORMAL";
                                                                                            v2i = 0;
                                                                                            break M332;
                                                                                        } else {
                                                                                            if ((v2i == v9i && v2o == v9o)) {
                                                                                                v2o = "gg.FREEZE_MAY_INCREASE";
                                                                                                v2i = 0;
                                                                                                break M332;
                                                                                            } else {
                                                                                                if ((v2i == v6i && v2o == v6o)) {
                                                                                                    v2o = "gg.FREEZE_MAY_DECREASE";
                                                                                                    v2i = 0;
                                                                                                    break M332;
                                                                                                } else {
                                                                                                    v6i = 3;
                                                                                                    v6o = null;
                                                                                                    if ((v2i == v6i && v2o == v6o)) {
                                                                                                        v2o = "gg.FREEZE_IN_RANGE";
                                                                                                        v2i = 0;
                                                                                                        break M332;
                                                                                                    } else {
                                                                                                        break M331;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    pc = 278;
                                                                                    tmpI = ((LuaValue) v8o).getXmY22();
                                                                                    v2i = tmpI;
                                                                                    v2o = null;
                                                                                    v8i = 1;
                                                                                    v8o = null;
                                                                                    M308: {
                                                                                        if ((v2i == v8i && v2o == v8o)) {
                                                                                            v2o = "gg.TYPE_BYTE";
                                                                                            v2i = 0;
                                                                                            break M308;
                                                                                        } else {
                                                                                            if ((v2i == v6i && v2o == v6o)) {
                                                                                                v2o = "gg.TYPE_WORD";
                                                                                                v2i = 0;
                                                                                                break M308;
                                                                                            } else {
                                                                                                v6i = 4;
                                                                                                v6o = null;
                                                                                                if ((v2i == v6i && v2o == v6o)) {
                                                                                                    v2o = "gg.TYPE_DWORD";
                                                                                                    v2i = 0;
                                                                                                    break M308;
                                                                                                } else {
                                                                                                    v6i = 8;
                                                                                                    v6o = null;
                                                                                                    if ((v2i == v6i && v2o == v6o)) {
                                                                                                        v2o = "gg.TYPE_XOR";
                                                                                                        v2i = 0;
                                                                                                        break M308;
                                                                                                    } else {
                                                                                                        v6i = 16;
                                                                                                        v6o = null;
                                                                                                        if ((v2i == v6i && v2o == v6o)) {
                                                                                                            v2o = "gg.TYPE_FLOAT";
                                                                                                            v2i = 0;
                                                                                                            break M308;
                                                                                                        } else {
                                                                                                            v6i = 32;
                                                                                                            v6o = null;
                                                                                                            if ((v2i == v6i && v2o == v6o)) {
                                                                                                                v2o = "gg.TYPE_QWORD";
                                                                                                                v2i = 0;
                                                                                                                break M308;
                                                                                                            } else {
                                                                                                                v6i = 64;
                                                                                                                v6o = null;
                                                                                                                if ((v2i == v6i && v2o == v6o)) {
                                                                                                                    v2o = "gg.TYPE_DOUBLE";
                                                                                                                    v2i = 0;
                                                                                                                    break M308;
                                                                                                                } else {
                                                                                                                    v2i = 0;
                                                                                                                    v2o = null;
                                                                                                                    break M308;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    break M332;
                                                                                }
                                                                            }
                                                                        }
                                                                        break M331;
                                                                    }
                                                                    v2i = 0;
                                                                    v2o = null;
                                                                    break M332;
                                                                }
                                                                pc = 332;
                                                                tmpO = ((Appendable) v4o).append((char) v7i);
                                                                break M342;
                                                            }
                                                        } else {
                                                            v2i = 39;
                                                            pc = 234;
                                                            tmpO = ((Appendable) v4o).append((char) v2i);
                                                            pc = 235;
                                                            tmpO = ((LuaValue) v8o).getIndexOf4();
                                                            v6o = tmpO;
                                                            pc = 237;
                                                            tmpI = ((String) v6o).indexOf(v2i);
                                                            v2i = tmpI;
                                                            M242: {
                                                                if (v2i < 0) {
                                                                    break M242;
                                                                } else {
                                                                    pc = 240;
                                                                    tmpO = ((String) v6o).replace((CharSequence) v13o, (CharSequence) v10o);
                                                                    v6o = tmpO;
                                                                    break M242;
                                                                }
                                                            }
                                                            pc = 242;
                                                            tmpO = ((Appendable) v4o).append((CharSequence) v6o);
                                                            v2o = "',";
                                                            pc = 244;
                                                            tmpO = ((Appendable) v4o).append((CharSequence) v2o);
                                                            break M341;
                                                        }
                                                    }
                                                    v2i = 0;
                                                    v2o = null;
                                                    break M342;
                                                }
                                                M346: {
                                                    if ((v2o == null && v2i == 0)) {
                                                        break M346;
                                                    } else {
                                                        v6o = " -- ";
                                                        pc = 344;
                                                        tmpO = ((Appendable) v4o).append((CharSequence) v6o);
                                                        pc = 345;
                                                        tmpO = ((Appendable) v4o).append((CharSequence) v2o);
                                                        break M346;
                                                    }
                                                }
                                                v2i = 10;
                                                pc = 347;
                                                tmpO = ((Appendable) v4o).append((char) v2i);
                                                M365: {
                                                    if (v16i != 0 || v16o != null) {
                                                        v15o = v25o;
                                                        break M365;
                                                    } else {
                                                        M360: {
                                                            if ((v25o != null || v25i != 0)) {
                                                                v15o = v25o;
                                                                break M360;
                                                            } else {
                                                                v12i = v24i + 0xffffffff;
                                                                v6i = v23i - v12i;
                                                                M355: {
                                                                    if (v6i >= 0) {
                                                                        pc = 357;
                                                                        v2o = new ArrayList(v6i);
                                                                        break M355;
                                                                    } else {
                                                                        pc = 354;
                                                                        v2o = new ArrayList();
                                                                        break M355;
                                                                    }
                                                                }
                                                                v15o = v2o;
                                                                break M360;
                                                            }
                                                        }
                                                        pc = 360;
                                                        tmpO = ((Object) v4o).toString();
                                                        v2o = tmpO;
                                                        pc = 362;
                                                        tmpI = (((List) v15o).add(v2o)) ? 1 : 0;
                                                        break M365;
                                                    }
                                                }
                                                v2o = v29o;
                                                v7i = v20i;
                                                v7o = null;
                                                v10o = v21o;
                                                v13i = v22i;
                                                v13o = null;
                                                v6i = v23i;
                                                v12i = v24i;
                                                v12o = null;
                                                v9i = v26i;
                                                break M100;
                                            } else {
                                                break M100;
                                            }
                                        } else {
                                            break M100;
                                        }
                                    }
                                    continue L66;
                                }
                            }
                        }
                    }
                }
                pc = 381;
                tmpO = ((List) v25o).iterator();
                v0o = tmpO;
                L383: while (true) {
                    pc = 383;
                    tmpI = (((Iterator) v0o).hasNext()) ? 1 : 0;
                    v2i = tmpI;
                    v2o = null;
                    if (v2i == 0 && v2o == null) {
                        break M392;
                    } else {
                        pc = 386;
                        tmpO = ((Iterator) v0o).next();
                        v2o = tmpO;
                        pc = 388;
                        v2o = (String) v2o;
                        v3o = v29o;
                        pc = 390;
                        tmpO = ((Appendable) v3o).append((CharSequence) v2o);
                        continue L383;
                    }
                }
            }
            v3o = v29o;
            M395: {
                if (v11i == 0 && v11o == null) {
                    break M395;
                } else {
                    pc = 394;
                    tmpO = ((Appendable) v3o).append((CharSequence) v1o);
                    break M395;
                }
            }
            v0i = 125;
            pc = 396;
            tmpO = ((Appendable) v3o).append((char) v0i);
            resultO = v3o;
            return (Appendable) resultO;
            } catch (Throwable e) {
                int h = xm_b3_handler(pc, e);
                if (h < 0) {
                    xm_b3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_b3_ctypes = {
    };
    private static final int[] xm_b3_handlers = {
        376, 377, 378, -1
    };
    private static int xm_b3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_b3_handlers.length; i += 4) {
            if (pc < xm_b3_handlers[i] || pc >= xm_b3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_b3_handlers[i + 3];
            if (ti < 0 || xm_b3_ctypes[ti].isInstance(obj)) {
                return xm_b3_handlers[i + 2];
            }
        }
        return -1;
    }

    private void handleXmH3(LuaValue luaValue) {
        xm_h3StateLc st = new xm_h3StateLc();
        st.v3o = this;
        st.v4o = luaValue;
        xm_h3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_h3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_h3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_h3_run(xm_h3StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v3o).luaTableLuaValueCallbackArray;
                    pc = 1;
                    v0i = Array.getLength(v0o);
                    M23: {
                        if (v0i <= 0) {
                            break M23;
                        } else {
                            pc = 3;
                            tmpI = ((LuaTable) v3o).getXmI3((LuaValue) v4o);
                            v0i = tmpI;
                            pc = 5;
                            v1o = ((LuaTable) v3o).luaTableLuaValueCallbackArray;
                            pc = 6;
                            v1o = ((Object[]) v1o)[v0i];
                            v1i = 0;
                            L7: while (true) {
                                if ((v1o == null && v1i == 0)) {
                                    break M23;
                                } else {
                                    pc = 8;
                                    tmpO = ((LuaTableLuaValueCallback) v1o).getLuaTableLua4((LuaValue) v4o);
                                    v2o = tmpO;
                                    v2i = 0;
                                    if ((v2o == null && v2i == 0)) {
                                        pc = 20;
                                        tmpO = ((LuaTableLuaValueCallback) v1o).getLuaTableM3();
                                        v1o = tmpO;
                                        v1i = 0;
                                        continue L7;
                                    } else {
                                        pc = 11;
                                        v4o = ((LuaTable) v3o).luaTableLuaValueCallbackArray;
                                        pc = 12;
                                        v1o = ((Object[]) v4o)[v0i];
                                        pc = 13;
                                        tmpO = ((LuaTableLuaValueCallback) v1o).getLuaTableLua5((LuaTableLuaValueCallback2) v2o);
                                        v1o = tmpO;
                                        pc = 15;
                                        ((Object[]) v4o)[v0i] = v1o;
                                        pc = 16;
                                        v4i = ((LuaTable) v3o).intValue31;
                                        v4i = v4i + 0xffffffff;
                                        pc = 18;
                                        ((LuaTable) v3o).intValue31 = v4i;
                                        return;
                                    }
                                }
                            }
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_h3_handler(pc, e);
                if (h < 0) {
                    xm_h3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_h3_ctypes = {
    };
    private static final int[] xm_h3_handlers = {
        
    };
    private static int xm_h3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_h3_handlers.length; i += 4) {
            if (pc < xm_h3_handlers[i] || pc >= xm_h3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_h3_handlers[i + 3];
            if (ti < 0 || xm_h3_ctypes[ti].isInstance(obj)) {
                return xm_h3_handlers[i + 2];
            }
        }
        return -1;
    }

    private int getXmI3(LuaValue luaValue) {
        xm_i3StateLc st = new xm_i3StateLc();
        st.v1o = this;
        st.v2o = luaValue;
        return xm_i3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_i3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_i3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static int xm_i3_run(xm_i3StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((Object) v2o).hashCode();
                    v2i = tmpI;
                    pc = 2;
                    v0o = ((LuaTable) v1o).luaTableLuaValueCallbackArray;
                    pc = 3;
                    v0i = Array.getLength(v0o);
                    v0i = v0i + 0xffffffff;
                    v2i = v2i & v0i;
                    resultI = v2i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_i3_handler(pc, e);
                if (h < 0) {
                    xm_i3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_i3_ctypes = {
    };
    private static final int[] xm_i3_handlers = {
        
    };
    private static int xm_i3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_i3_handlers.length; i += 4) {
            if (pc < xm_i3_handlers[i] || pc >= xm_i3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_i3_handlers[i + 3];
            if (ti < 0 || xm_i3_ctypes[ti].isInstance(obj)) {
                return xm_i3_handlers[i + 2];
            }
        }
        return -1;
    }

    public static int getXmJ3(LuaValue luaValue, int v1i) {
        xm_j3StateLc st = new xm_j3StateLc();
        st.v0o = luaValue;
        st.v1i = v1i;
        return xm_j3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_j3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
    }

    private static int xm_j3_run(xm_j3StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((Object) v0o).hashCode();
                    v0i = tmpI;
                    v0i = v0i & v1i;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_j3_handler(pc, e);
                if (h < 0) {
                    xm_j3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_j3_ctypes = {
    };
    private static final int[] xm_j3_handlers = {
        
    };
    private static int xm_j3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_j3_handlers.length; i += 4) {
            if (pc < xm_j3_handlers[i] || pc >= xm_j3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_j3_handlers[i + 3];
            if (ti < 0 || xm_j3_ctypes[ti].isInstance(obj)) {
                return xm_j3_handlers[i + 2];
            }
        }
        return -1;
    }

    public static int getXmL3(int v0i, int v1i) {
        xm_l3State st = new xm_l3State();
        st.v0i = v0i;
        st.v1i = v1i;
        return xm_l3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_l3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_l3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
    }

    private static int xm_l3_run(xm_l3State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = v0i & v1i;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_l3_handler(pc, e);
                if (h < 0) {
                    xm_l3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_l3_ctypes = {
    };
    private static final int[] xm_l3_handlers = {
        
    };
    private static int xm_l3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_l3_handlers.length; i += 4) {
            if (pc < xm_l3_handlers[i] || pc >= xm_l3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_l3_handlers[i + 3];
            if (ti < 0 || xm_l3_ctypes[ti].isInstance(obj)) {
                return xm_l3_handlers[i + 2];
            }
        }
        return -1;
    }

    private void handleXmN3(int v4i, LuaValue luaValue) {
        xm_n3State st = new xm_n3State();
        st.v3o = this;
        st.v4i = v4i;
        st.v5o = luaValue;
        xm_n3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_n3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_n3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
    }

    private static void xm_n3_run(xm_n3State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((LuaTable) v3o).handleXmO3(v4i, (LuaValue) v5o);
                    L1: while (true) {
                        v0i = 1;
                        if (v4i <= v0i) {
                            return;
                        } else {
                            pc = 3;
                            tmpO = ((LuaTable) v3o).getXmC32(v4i);
                            v1o = tmpO;
                            pc = 5;
                            tmpO = ((LuaTable) v3o).getXmC32(v0i);
                            v2o = tmpO;
                            pc = 7;
                            ((LuaTable) v3o).handleXmE2(v4i, (LuaValue) v2o);
                            pc = 8;
                            ((LuaTable) v3o).handleXmE2(v0i, (LuaValue) v1o);
                            v4i = v4i + 0xffffffff;
                            pc = 10;
                            ((LuaTable) v3o).handleXmB3(v0i, v4i, (LuaValue) v5o);
                            continue L1;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_n3_handler(pc, e);
                if (h < 0) {
                    xm_n3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_n3_ctypes = {
    };
    private static final int[] xm_n3_handlers = {
        
    };
    private static int xm_n3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_n3_handlers.length; i += 4) {
            if (pc < xm_n3_handlers[i] || pc >= xm_n3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_n3_handlers[i + 3];
            if (ti < 0 || xm_n3_ctypes[ti].isInstance(obj)) {
                return xm_n3_handlers[i + 2];
            }
        }
        return -1;
    }

    private void handleXmO3(int v2i, LuaValue luaValue) {
        xm_o3State st = new xm_o3State();
        st.v1o = this;
        st.v2i = v2i;
        st.v3o = luaValue;
        xm_o3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_o3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_o3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        Object v3o;
    }

    private static void xm_o3_run(xm_o3State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = v2i / 2;
                    L1: while (true) {
                        if (v0i <= 0) {
                            return;
                        } else {
                            pc = 2;
                            ((LuaTable) v1o).handleXmB3(v0i, v2i, (LuaValue) v3o);
                            v0i = v0i + 0xffffffff;
                            continue L1;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_o3_handler(pc, e);
                if (h < 0) {
                    xm_o3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_o3_ctypes = {
    };
    private static final int[] xm_o3_handlers = {
        
    };
    private static int xm_o3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_o3_handlers.length; i += 4) {
            if (pc < xm_o3_handlers[i] || pc >= xm_o3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_o3_handlers[i + 3];
            if (ti < 0 || xm_o3_ctypes[ti].isInstance(obj)) {
                return xm_o3_handlers[i + 2];
            }
        }
        return -1;
    }

    protected static boolean isXmR3(LuaValue luaValue) {
        xm_r3State st = new xm_r3State();
        st.v4o = luaValue;
        return xm_r3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_r3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_r3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static boolean xm_r3_run(xm_r3State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaValue) v4o).getIntValue13();
                    v0i = tmpI;
                    v0o = null;
                    v1i = 0;
                    v2i = 1;
                    v2o = null;
                    M15: {
                        if ((v0i == v2i && v0o == v2o)) {
                            break M15;
                        } else {
                            v3i = 3;
                            v3o = null;
                            if ((v0i == v3i && v0o == v3o)) {
                                break M15;
                            } else {
                                v3i = 4;
                                v3o = null;
                                if ((v0i == v3i && v0o == v3o)) {
                                    pc = 10;
                                    tmpI = ((LuaValue) v4o).getIntValue26();
                                    v4i = tmpI;
                                    v0i = 32;
                                    if (v4i <= v0i) {
                                        break M15;
                                    } else {
                                        v1i = 1;
                                        break M15;
                                    }
                                } else {
                                    resultI = v2i;
                                    return resultI != 0;
                                }
                            }
                        }
                    }
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_r3_handler(pc, e);
                if (h < 0) {
                    xm_r3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_r3_ctypes = {
    };
    private static final int[] xm_r3_handlers = {
        
    };
    private static int xm_r3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_r3_handlers.length; i += 4) {
            if (pc < xm_r3_handlers[i] || pc >= xm_r3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_r3_handlers[i + 3];
            if (ti < 0 || xm_r3_ctypes[ti].isInstance(obj)) {
                return xm_r3_handlers[i + 2];
            }
        }
        return -1;
    }

    static int getXmU3(int v3i) {
        xm_u3State st = new xm_u3State();
        st.v3i = v3i;
        return xm_u3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_u3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_u3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static int xm_u3_run(xm_u3State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v3i = v3i + 0xffffffff;
                    if (v3i >= 0) {
                        v0i = 0xffff0000;
                        v0i = v0i & v3i;
                        v0o = null;
                        v1i = 0;
                        M12: {
                            if (v0i == 0 && v0o == null) {
                                v0i = 0;
                                break M12;
                            } else {
                                v3i = v3i >>> 16;
                                v0i = 16;
                                break M12;
                            }
                        }
                        v2i = 65280;
                        v2i = v2i & v3i;
                        v2o = null;
                        M17: {
                            if (v2i == 0 && v2o == null) {
                                break M17;
                            } else {
                                v0i = v0i + 8;
                                v3i = v3i >>> 8;
                                break M17;
                            }
                        }
                        v2i = v3i & 240;
                        v2o = null;
                        M21: {
                            if (v2i == 0 && v2o == null) {
                                break M21;
                            } else {
                                v0i = v0i + 4;
                                v3i = v3i >>> 4;
                                break M21;
                            }
                        }
                        M30: {
                            switch (v3i) {
                                case 0: {
                                    resultI = v1i;
                                    return resultI;
                                }
                                case 1: {
                                    v0i = v0i + 1;
                                    break M30;
                                }
                                case 2: {
                                    v0i = v0i + 2;
                                    break M30;
                                }
                                case 3: {
                                    v0i = v0i + 2;
                                    break M30;
                                }
                                case 4: {
                                    v0i = v0i + 3;
                                    break M30;
                                }
                                case 5: {
                                    v0i = v0i + 3;
                                    break M30;
                                }
                                case 6: {
                                    v0i = v0i + 3;
                                    break M30;
                                }
                                case 7: {
                                    v0i = v0i + 3;
                                    break M30;
                                }
                                case 8: {
                                    v0i = v0i + 4;
                                    break M30;
                                }
                                case 9: {
                                    v0i = v0i + 4;
                                    break M30;
                                }
                                case 10: {
                                    v0i = v0i + 4;
                                    break M30;
                                }
                                case 11: {
                                    v0i = v0i + 4;
                                    break M30;
                                }
                                case 12: {
                                    v0i = v0i + 4;
                                    break M30;
                                }
                                case 13: {
                                    v0i = v0i + 4;
                                    break M30;
                                }
                                case 14: {
                                    v0i = v0i + 4;
                                    break M30;
                                }
                                case 15: {
                                    v0i = v0i + 4;
                                    break M30;
                                }
                                default: {
                                    break M30;
                                }
                            }
                        }
                        resultI = v0i;
                        return resultI;
                    } else {
                        v3i = 0x80000000;
                        resultI = v3i;
                        return resultI;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_u3_handler(pc, e);
                if (h < 0) {
                    xm_u3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_u3_ctypes = {
    };
    private static final int[] xm_u3_handlers = {
        
    };
    private static int xm_u3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_u3_handlers.length; i += 4) {
            if (pc < xm_u3_handlers[i] || pc >= xm_u3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_u3_handlers[i + 3];
            if (ti < 0 || xm_u3_ctypes[ti].isInstance(obj)) {
                return xm_u3_handlers[i + 2];
            }
        }
        return -1;
    }

    private void handleXmY3(int v13i) {
        xm_y3State st = new xm_y3State();
        st.v12o = this;
        st.v13i = v13i;
        xm_y3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_y3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_y3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
        int v10i;
        long v10j;
        Object v10o;
        double v10d;
        int v11i;
        long v11j;
        Object v11o;
        double v11d;
        Object v12o;
        int v13i;
        long v13j;
        Object v13o;
        double v13d;
    }

    private static void xm_y3_run(xm_y3State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        long v7j = st.v7j;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        int v9i = st.v9i;
        Object v9o = st.v9o;
        int v10i = st.v10i;
        Object v10o = st.v10o;
        int v11i = st.v11i;
        Object v12o = st.v12o;
        int v13i = st.v13i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v12o).luaValueCallback;
                    v0i = 0;
                    M17: {
                        if ((v0o == null && v0i == 0)) {
                            break M17;
                        } else {
                            pc = 2;
                            tmpI = (((LuaValueCallback) v0o).isFlag14()) ? 1 : 0;
                            v0i = tmpI;
                            v0o = null;
                            M9: {
                                if (v0i != 0 || v0o != null) {
                                    break M9;
                                } else {
                                    pc = 5;
                                    v0o = ((LuaTable) v12o).luaValueCallback;
                                    pc = 6;
                                    tmpI = (((LuaValueCallback) v0o).isFlag15()) ? 1 : 0;
                                    v0i = tmpI;
                                    v0o = null;
                                    if (v0i == 0 && v0o == null) {
                                        break M17;
                                    } else {
                                        break M9;
                                    }
                                }
                            }
                            pc = 9;
                            tmpI = ((LuaTable) v12o).getXmX2();
                            v0i = tmpI;
                            pc = 11;
                            ((LuaTable) v12o).intValue31 = v0i;
                            pc = 12;
                            v0o = ((LuaTable) v12o).luaValueCallback;
                            pc = 13;
                            tmpI = (((LuaValueCallback) v0o).isFlag15()) ? 1 : 0;
                            v0i = tmpI;
                            v0o = null;
                            if (v0i == 0 && v0o == null) {
                                break M17;
                            } else {
                                pc = 16;
                                ((LuaTable) v12o).runXmA3();
                                break M17;
                            }
                        }
                    }
                    v0i = 32;
                    pc = 18;
                    v1o = new int[v0i];
                    pc = 19;
                    tmpI = ((LuaTable) v12o).getXmY2((int[]) v1o);
                    v2i = tmpI;
                    v3i = 1;
                    M29: {
                        if (v13i <= 0) {
                            break M29;
                        } else {
                            v2i = v2i + 1;
                            pc = 24;
                            tmpI = LuaTable.getXmU3(v13i);
                            v4i = tmpI;
                            pc = 26;
                            v5i = ((int[]) v1o)[v4i];
                            v5i = v5i + v3i;
                            pc = 28;
                            ((int[]) v1o)[v4i] = v5i;
                            break M29;
                        }
                    }
                    v4i = 0;
                    pc = 30;
                    v5i = ((int[]) v1o)[v4i];
                    v6i = 1;
                    v7i = 0;
                    v7o = null;
                    L33: while (true) {
                        v8i = 2;
                        M47: {
                            if (v6i >= v0i) {
                                break M47;
                            } else {
                                pc = 35;
                                v9i = ((int[]) v1o)[v6i];
                                v5i = v5i + v9i;
                                v9i = v2i * 2;
                                v10i = v3i << v6i;
                                if (v9i >= v10i) {
                                    v8i = v6i + 0xffffffff;
                                    v8i = v3i << v8i;
                                    M45: {
                                        if (v5i < v8i) {
                                            break M45;
                                        } else {
                                            v7i = v10i;
                                            v7o = null;
                                            break M45;
                                        }
                                    }
                                    v6i = v6i + 1;
                                    continue L33;
                                } else {
                                    break M47;
                                }
                            }
                        }
                        pc = 47;
                        v0o = ((LuaTable) v12o).luaValueArray;
                        pc = 48;
                        v2o = ((LuaTable) v12o).luaTableLuaValueCallbackArray;
                        M54: {
                            M53: {
                                if (v13i <= 0) {
                                    break M53;
                                } else {
                                    if (v13i > v7i) {
                                        break M53;
                                    } else {
                                        v5i = 0xffffffff;
                                        break M54;
                                    }
                                }
                            }
                            v5i = 0;
                            break M54;
                        }
                        pc = 54;
                        v6i = Array.getLength(v0o);
                        v6o = null;
                        M91: {
                            if ((v7i == v6i && v7o == v6o)) {
                                v6o = v0o;
                                break M91;
                            } else {
                                pc = 56;
                                v6o = new LuaValue[v7i];
                                pc = 57;
                                v9i = Array.getLength(v0o);
                                M85: {
                                    if (v7i <= v9i) {
                                        pc = 71;
                                        v9i = Array.getLength(v0o);
                                        if (v9i <= v7i) {
                                            break M85;
                                        } else {
                                            v9i = v7i + 1;
                                            pc = 74;
                                            tmpI = LuaTable.getXmU3(v9i);
                                            v9i = tmpI;
                                            pc = 76;
                                            v10i = Array.getLength(v0o);
                                            pc = 77;
                                            tmpI = LuaTable.getXmU3(v10i);
                                            v10i = tmpI;
                                            v10i = v10i + v3i;
                                            L80: while (true) {
                                                if (v9i >= v10i) {
                                                    break M85;
                                                } else {
                                                    pc = 81;
                                                    v11i = ((int[]) v1o)[v9i];
                                                    v5i = v5i - v11i;
                                                    v9i = v9i + 1;
                                                    continue L80;
                                                }
                                            }
                                        }
                                    } else {
                                        pc = 59;
                                        v9i = Array.getLength(v0o);
                                        v9i = v9i + v3i;
                                        pc = 61;
                                        tmpI = LuaTable.getXmU3(v9i);
                                        v9i = tmpI;
                                        pc = 63;
                                        tmpI = LuaTable.getXmU3(v7i);
                                        v10i = tmpI;
                                        v10i = v10i + v3i;
                                        L66: while (true) {
                                            if (v9i >= v10i) {
                                                break M85;
                                            } else {
                                                pc = 67;
                                                v11i = ((int[]) v1o)[v9i];
                                                v5i = v5i + v11i;
                                                v9i = v9i + 1;
                                                continue L66;
                                            }
                                        }
                                    }
                                }
                                pc = 85;
                                v1i = Array.getLength(v0o);
                                pc = 86;
                                tmpI = Math.min(v1i, v7i);
                                v1i = tmpI;
                                pc = 88;
                                System.arraycopy(v0o, v4i, v6o, v4i, v1i);
                                break M91;
                            }
                        }
                        pc = 91;
                        v1i = ((LuaTable) v12o).intValue31;
                        v1i = v1i - v5i;
                        M99: {
                            M98: {
                                if (v13i < 0) {
                                    break M98;
                                } else {
                                    if (v13i <= v7i) {
                                        v13i = 0;
                                        break M99;
                                    } else {
                                        break M98;
                                    }
                                }
                            }
                            v13i = 1;
                            break M99;
                        }
                        v1i = v1i + v13i;
                        pc = 100;
                        v13i = Array.getLength(v2o);
                        M112: {
                            if (v1i <= 0) {
                                pc = 110;
                                v3o = LuaTable.LUA_TABLE_LUA_VALUE_CALLBACK_ARRAY;
                                v1i = 0;
                                break M112;
                            } else {
                                M107: {
                                    if (v1i >= v8i) {
                                        pc = 104;
                                        tmpI = LuaTable.getXmU3(v1i);
                                        v1i = tmpI;
                                        v8i = v3i << v1i;
                                        break M107;
                                    } else {
                                        break M107;
                                    }
                                }
                                v1i = v8i + 0xffffffff;
                                pc = 108;
                                v3o = new LuaTableLuaValueCallback[v8i];
                                break M112;
                            }
                        }
                        L112: while (true) {
                            if (v4i >= v13i) {
                                L139: while (true) {
                                    pc = 139;
                                    v13i = Array.getLength(v0o);
                                    if (v7i >= v13i) {
                                        pc = 166;
                                        ((LuaTable) v12o).luaTableLuaValueCallbackArray = (LuaTableLuaValueCallback[]) v3o;
                                        pc = 167;
                                        ((LuaTable) v12o).luaValueArray = (LuaValue[]) v6o;
                                        pc = 168;
                                        v13i = ((LuaTable) v12o).intValue31;
                                        v13i = v13i - v5i;
                                        pc = 170;
                                        ((LuaTable) v12o).intValue31 = v13i;
                                        return;
                                    } else {
                                        v13i = v7i + 1;
                                        pc = 142;
                                        v2o = ((Object[]) v0o)[v7i];
                                        v2i = 0;
                                        M164: {
                                            if ((v2o == null && v2i == 0)) {
                                                break M164;
                                            } else {
                                                v7j = v13i;
                                                pc = 145;
                                                tmpI = LuaLong.getXmV2(v7j);
                                                v4i = tmpI;
                                                pc = 147;
                                                tmpI = LuaTable.getXmL3(v4i, v1i);
                                                v4i = tmpI;
                                                pc = 149;
                                                v9o = ((LuaTable) v12o).luaValueCallback;
                                                v9i = 0;
                                                pc = 150;
                                                tmpO = LuaValue.getLuaLong(v7j);
                                                v7o = tmpO;
                                                M159: {
                                                    if ((v9o == null && v9i == 0)) {
                                                        pc = 157;
                                                        tmpO = LuaTable.getXmZ2((LuaValue) v7o, (LuaValue) v2o);
                                                        v2o = tmpO;
                                                        break M159;
                                                    } else {
                                                        pc = 153;
                                                        tmpO = ((LuaValueCallback) v9o).getXmKRun((LuaValue) v7o, (LuaValue) v2o);
                                                        v2o = tmpO;
                                                        v2i = 0;
                                                        if ((v2o != null || v2i != 0)) {
                                                            break M159;
                                                        } else {
                                                            break M164;
                                                        }
                                                    }
                                                }
                                                pc = 159;
                                                v7o = ((Object[]) v3o)[v4i];
                                                v7i = 0;
                                                M163: {
                                                    if ((v7o == null && v7i == 0)) {
                                                        break M163;
                                                    } else {
                                                        pc = 161;
                                                        tmpO = ((LuaTableLuaValueCallback) v7o).getLuaTableLua3((LuaTableLuaValueCallback) v2o);
                                                        v2o = tmpO;
                                                        break M163;
                                                    }
                                                }
                                                pc = 163;
                                                ((Object[]) v3o)[v4i] = v2o;
                                                break M164;
                                            }
                                        }
                                        v7i = v13i;
                                        continue L139;
                                    }
                                }
                            } else {
                                pc = 113;
                                v8o = ((Object[]) v2o)[v4i];
                                v8i = 0;
                                L114: while (true) {
                                    if ((v8o == null && v8i == 0)) {
                                        v4i = v4i + 1;
                                        continue L112;
                                    } else {
                                        pc = 115;
                                        tmpI = ((LuaTableLuaValueCallback) v8o).getR(v7i);
                                        v9i = tmpI;
                                        M134: {
                                            if (v9i <= 0) {
                                                v9i = (v8o instanceof LuaTableLuaValue2) ? 1 : 0;
                                                v9o = null;
                                                if (v9i != 0 || v9o != null) {
                                                    break M134;
                                                } else {
                                                    pc = 128;
                                                    tmpI = ((LuaTableLuaValueCallback) v8o).getB(v1i);
                                                    v9i = tmpI;
                                                    pc = 130;
                                                    v10o = ((Object[]) v3o)[v9i];
                                                    pc = 131;
                                                    tmpO = ((LuaTableLuaValueCallback) v8o).getLuaTableLua7((LuaTableLuaValueCallback) v10o);
                                                    v10o = tmpO;
                                                    pc = 133;
                                                    ((Object[]) v3o)[v9i] = v10o;
                                                    break M134;
                                                }
                                            } else {
                                                pc = 118;
                                                tmpO = ((LuaTableLuaValueCallback) v8o).getThis();
                                                v10o = tmpO;
                                                v10i = 0;
                                                if ((v10o == null && v10i == 0)) {
                                                    break M134;
                                                } else {
                                                    v9i = v9i + 0xffffffff;
                                                    pc = 122;
                                                    tmpO = ((LuaTableLuaValueCallback2) v10o).getLuaValue122();
                                                    v10o = tmpO;
                                                    pc = 124;
                                                    ((Object[]) v6o)[v9i] = v10o;
                                                    break M134;
                                                }
                                            }
                                        }
                                        pc = 134;
                                        tmpO = ((LuaTableLuaValueCallback) v8o).getLuaTableM3();
                                        v8o = tmpO;
                                        v8i = 0;
                                        continue L114;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_y3_handler(pc, e);
                if (h < 0) {
                    xm_y3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_y3_ctypes = {
    };
    private static final int[] xm_y3_handlers = {
        
    };
    private static int xm_y3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_y3_handlers.length; i += 4) {
            if (pc < xm_y3_handlers[i] || pc >= xm_y3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_y3_handlers[i + 3];
            if (ti < 0 || xm_y3_ctypes[ti].isInstance(obj)) {
                return xm_y3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public int getIntValue13() {
        xm_C2State st = new xm_C2State();
        st.v1o = this;
        return xm_C2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_C2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_C2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static int xm_C2_run(xm_C2State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 5;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_C2_handler(pc, e);
                if (h < 0) {
                    xm_C2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_C2_ctypes = {
    };
    private static final int[] xm_C2_handlers = {
        
    };
    private static int xm_C2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_C2_handlers.length; i += 4) {
            if (pc < xm_C2_handlers[i] || pc >= xm_C2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_C2_handlers[i + 3];
            if (ti < 0 || xm_C2_ctypes[ti].isInstance(obj)) {
                return xm_C2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public String getXmD2() {
        xm_D2State st = new xm_D2State();
        st.v1o = this;
        return xm_D2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_D2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_D2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static String xm_D2_run(xm_D2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0o = "table";
                    resultO = v0o;
                    return (String) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_D2_handler(pc, e);
                if (h < 0) {
                    xm_D2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_D2_ctypes = {
    };
    private static final int[] xm_D2_handlers = {
        
    };
    private static int xm_D2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_D2_handlers.length; i += 4) {
            if (pc < xm_D2_handlers[i] || pc >= xm_D2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_D2_handlers[i + 3];
            if (ti < 0 || xm_D2_ctypes[ti].isInstance(obj)) {
                return xm_D2_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmD3(LuaValue luaValue) {
        xm_D3State st = new xm_D3State();
        st.v4o = this;
        st.v5o = luaValue;
        xm_D3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_D3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_D3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static void xm_D3_run(xm_D3State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaTable) v4o).getIntValue262();
                    v0i = tmpI;
                    v1i = 16777215;
                    if (v0i >= v1i) {
                        pc = 20;
                        v2o = new StringBuilder();
                        v3o = "array too big: ";
                        pc = 22;
                        tmpO = ((StringBuilder) v2o).append((String) v3o);
                        pc = 23;
                        tmpO = ((StringBuilder) v2o).append(v0i);
                        v0o = " >= ";
                        pc = 25;
                        tmpO = ((StringBuilder) v2o).append((String) v0o);
                        pc = 26;
                        tmpO = ((StringBuilder) v2o).append(v1i);
                        pc = 27;
                        tmpO = ((StringBuilder) v2o).toString();
                        v0o = tmpO;
                        pc = 29;
                        v5o = new LuaValueException((String) v0o);
                        pc = 30;
                        throw (Throwable) v5o;
                    } else {
                        pc = 4;
                        v1o = ((LuaTable) v4o).luaValueCallback;
                        v1i = 0;
                        M10: {
                            if ((v1o == null && v1i == 0)) {
                                break M10;
                            } else {
                                pc = 6;
                                tmpI = (((LuaValueCallback) v1o).isFlag15()) ? 1 : 0;
                                v1i = tmpI;
                                v1o = null;
                                if (v1i == 0 && v1o == null) {
                                    break M10;
                                } else {
                                    pc = 9;
                                    ((LuaTable) v4o).runXmA3();
                                    break M10;
                                }
                            }
                        }
                        v1i = 1;
                        M17: {
                            if (v0i <= v1i) {
                                break M17;
                            } else {
                                pc = 12;
                                tmpI = (((LuaValue) v5o).isL1()) ? 1 : 0;
                                v1i = tmpI;
                                v1o = null;
                                M16: {
                                    if (v1i == 0 && v1o == null) {
                                        break M16;
                                    } else {
                                        v5o = null;
                                        break M16;
                                    }
                                }
                                pc = 16;
                                ((LuaTable) v4o).handleXmN3(v0i, (LuaValue) v5o);
                                break M17;
                            }
                        }
                        return;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_D3_handler(pc, e);
                if (h < 0) {
                    xm_D3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_D3_ctypes = {
    };
    private static final int[] xm_D3_handlers = {
        
    };
    private static int xm_D3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_D3_handlers.length; i += 4) {
            if (pc < xm_D3_handlers[i] || pc >= xm_D3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_D3_handlers[i + 3];
            if (ti < 0 || xm_D3_ctypes[ti].isInstance(obj)) {
                return xm_D3_handlers[i + 2];
            }
        }
        return -1;
    }

    public String getXmE3(Appendable appendable, Map map) {
        xm_E3State st = new xm_E3State();
        st.v2o = this;
        st.v3o = appendable;
        st.v4o = map;
        return xm_E3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_E3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_E3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static String xm_E3_run(xm_E3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = LuaTable.set;
                    v0i = 0;
                    v1o = "";
                    if ((v0o != null || v0i != 0)) {
                        pc = 16;
                        tmpO = ((LuaTable) v2o).getXmB3((String) v1o, (Appendable) v3o, (Map) v4o);
                        v3o = tmpO;
                        pc = 18;
                        tmpO = ((Object) v3o).toString();
                        v3o = tmpO;
                        resultO = v3o;
                        return (String) resultO;
                    } else {
                        pc = 4;
                        v0o = new HashSet();
                        pc = 5;
                        LuaTable.set = (Set) v0o;
                        v0i = 0;
                        pc = 7;
                        LuaTable.intValue30 = v0i;
                        pc = 8;
                        tmpO = ((LuaTable) v2o).getXmB3((String) v1o, (Appendable) v3o, (Map) v4o);
                        v3o = tmpO;
                        pc = 10;
                        tmpO = ((Object) v3o).toString();
                        v3o = tmpO;
                        pc = 12;
                        LuaTable.intValue30 = v0i;
                        v4o = null;
                        pc = 14;
                        LuaTable.set = (Set) v4o;
                        resultO = v3o;
                        return (String) resultO;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_E3_handler(pc, e);
                if (h < 0) {
                    xm_E3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_E3_ctypes = {
    };
    private static final int[] xm_E3_handlers = {
        
    };
    private static int xm_E3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_E3_handlers.length; i += 4) {
            if (pc < xm_E3_handlers[i] || pc >= xm_E3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_E3_handlers[i + 3];
            if (ti < 0 || xm_E3_ctypes[ti].isInstance(obj)) {
                return xm_E3_handlers[i + 2];
            }
        }
        return -1;
    }

    public Varargs getXmF32(long v11j, long v13j) {
        xm_F3State st = new xm_F3State();
        st.v10o = this;
        st.v11j = v11j;
        st.v13j = v13j;
        return xm_F3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_F3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_F3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        Object v10o;
        int v11i;
        long v11j;
        Object v11o;
        double v11d;
        int v12i;
        long v12j;
        Object v12o;
        double v12d;
        int v13i;
        long v13j;
        Object v13o;
        double v13d;
        int v14i;
        long v14j;
        Object v14o;
        double v14d;
    }

    private static Varargs xm_F3_run(xm_F3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        long v2j = st.v2j;
        int v4i = st.v4i;
        long v4j = st.v4j;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        Object v10o = st.v10o;
        long v11j = st.v11j;
        Object v11o = st.v11o;
        int v12i = st.v12i;
        Object v12o = st.v12o;
        int v13i = st.v13i;
        long v13j = st.v13j;
        Object v13o = st.v13o;
        int v14i = st.v14i;
        Object v14o = st.v14o;
        while (true) {
            try {
            switch (pc) {
                case 72: {
                    v11o = throwable;
                    pc = 84;
                    v12o = new StringBuilder();
                    v13o = "OOM on unpack: ";
                    pc = 86;
                    tmpO = ((StringBuilder) v12o).append((String) v13o);
                    pc = 87;
                    tmpO = ((StringBuilder) v12o).append(v1i);
                    pc = 88;
                    tmpO = ((StringBuilder) v12o).toString();
                    v12o = tmpO;
                    pc = 90;
                    tmpI = WriteHelper.getL((String) v12o, (Throwable) v11o);
                    pc = 93;
                    v12o = new StringBuilder();
                    v13o = "too many results to unpack [out of memory]: ";
                    pc = 95;
                    tmpO = ((StringBuilder) v12o).append((String) v13o);
                    pc = 96;
                    tmpO = ((StringBuilder) v12o).append(v1i);
                    pc = 97;
                    tmpO = ((StringBuilder) v12o).toString();
                    v12o = tmpO;
                    pc = 99;
                    v11o = new LuaValueException((String) v12o);
                    pc = 100;
                    throw (Throwable) v11o;
                }
                default: {
                    v0i = Long.compare(v13j, v11j);
                    if (v0i >= 0) {
                        v0j = v13j - v11j;
                        v2j = 0L;
                        v4i = Long.compare(v0j, v2j);
                        if (v4i < 0) {
                            v12o = "too many results to unpack: greater 9223372036854775807";
                            pc = 118;
                            v11o = new LuaValueException((String) v12o);
                            pc = 119;
                            throw (Throwable) v11o;
                        } else {
                            v2j = 16777215L;
                            v4i = Long.compare(v0j, v2j);
                            if (v4i >= 0) {
                                pc = 103;
                                v12o = new StringBuilder();
                                v13o = "too many results to unpack: ";
                                pc = 105;
                                tmpO = ((StringBuilder) v12o).append((String) v13o);
                                pc = 106;
                                tmpO = ((StringBuilder) v12o).append(v0j);
                                v13o = " (max is ";
                                pc = 108;
                                tmpO = ((StringBuilder) v12o).append((String) v13o);
                                pc = 109;
                                tmpO = ((StringBuilder) v12o).append(v2j);
                                v13i = 41;
                                pc = 111;
                                tmpO = ((StringBuilder) v12o).append((char) v13i);
                                pc = 112;
                                tmpO = ((StringBuilder) v12o).toString();
                                v12o = tmpO;
                                pc = 114;
                                v11o = new LuaValueException((String) v12o);
                                pc = 115;
                                throw (Throwable) v11o;
                            } else {
                                v2j = 1L;
                                v0j = v0j + v2j;
                                v1i = (int) v0j;
                                v1o = null;
                                v0i = (int) v11j;
                                v4j = v0i;
                                v6i = 1;
                                v6o = null;
                                v7i = Long.compare(v4j, v11j);
                                v7o = null;
                                M26: {
                                    M25: {
                                        if (v7i != 0 || v7o != null) {
                                            break M25;
                                        } else {
                                            v4i = (int) v13j;
                                            v4j = v4i;
                                            v7i = Long.compare(v4j, v13j);
                                            v7o = null;
                                            if (v7i != 0 || v7o != null) {
                                                break M25;
                                            } else {
                                                v13i = 1;
                                                v13o = null;
                                                break M26;
                                            }
                                        }
                                    }
                                    v13i = 0;
                                    v13o = null;
                                    break M26;
                                }
                                if (v1i > 0) {
                                    if ((v1i != v6i || v1o != v6o)) {
                                        v14i = 2;
                                        v14o = null;
                                        if ((v1i != v14i || v1o != v14o)) {
                                            pc = 62;
                                            v14o = new LuaValue[v1i];
                                            L63: while (true) {
                                                v1i = v1i + 0xffffffff;
                                                if (v1i < 0) {
                                                    pc = 80;
                                                    tmpO = LuaValue.getVarargs24((LuaValue[]) v14o);
                                                    v11o = tmpO;
                                                    resultO = v11o;
                                                    return (Varargs) resultO;
                                                } else {
                                                    v2j = v1i;
                                                    v2j = v2j + v11j;
                                                    M78: {
                                                        if (v13i == 0 && v13o == null) {
                                                            pc = 74;
                                                            tmpO = LuaLong.getXmI2(v2j);
                                                            v0o = tmpO;
                                                            pc = 76;
                                                            tmpO = ((LuaTable) v10o).getXmU0((LuaValue) v0o);
                                                            v0o = tmpO;
                                                            break M78;
                                                        } else {
                                                            v0i = (int) v2j;
                                                            pc = 69;
                                                            tmpO = ((LuaTable) v10o).getXmC32(v0i);
                                                            v0o = tmpO;
                                                            break M78;
                                                        }
                                                    }
                                                    pc = 78;
                                                    ((Object[]) v14o)[v1i] = v0o;
                                                    continue L63;
                                                }
                                            }
                                        } else {
                                            M49: {
                                                if (v13i == 0 && v13o == null) {
                                                    pc = 45;
                                                    tmpO = LuaLong.getXmI2(v11j);
                                                    v14o = tmpO;
                                                    pc = 47;
                                                    tmpO = ((LuaTable) v10o).getXmU0((LuaValue) v14o);
                                                    v14o = tmpO;
                                                    break M49;
                                                } else {
                                                    pc = 42;
                                                    tmpO = ((LuaTable) v10o).getXmC32(v0i);
                                                    v14o = tmpO;
                                                    break M49;
                                                }
                                            }
                                            v11j = v11j + v2j;
                                            M59: {
                                                if (v13i == 0 && v13o == null) {
                                                    pc = 55;
                                                    tmpO = LuaLong.getXmI2(v11j);
                                                    v11o = tmpO;
                                                    pc = 57;
                                                    tmpO = ((LuaTable) v10o).getXmU0((LuaValue) v11o);
                                                    v11o = tmpO;
                                                    break M59;
                                                } else {
                                                    v12i = (int) v11j;
                                                    pc = 52;
                                                    tmpO = ((LuaTable) v10o).getXmC32(v12i);
                                                    v11o = tmpO;
                                                    break M59;
                                                }
                                            }
                                            pc = 59;
                                            tmpO = LuaValue.getVarargs23((LuaValue) v14o, (Varargs) v11o);
                                            v11o = tmpO;
                                            resultO = v11o;
                                            return (Varargs) resultO;
                                        }
                                    } else {
                                        M38: {
                                            if (v13i == 0 && v13o == null) {
                                                pc = 34;
                                                tmpO = LuaLong.getXmI2(v11j);
                                                v11o = tmpO;
                                                pc = 36;
                                                tmpO = ((LuaTable) v10o).getXmU0((LuaValue) v11o);
                                                v11o = tmpO;
                                                break M38;
                                            } else {
                                                pc = 31;
                                                tmpO = ((LuaTable) v10o).getXmC32(v0i);
                                                v11o = tmpO;
                                                break M38;
                                            }
                                        }
                                        resultO = v11o;
                                        return (Varargs) resultO;
                                    }
                                } else {
                                    pc = 27;
                                    v11o = LuaValue.LUA_VALUE6;
                                    resultO = v11o;
                                    return (Varargs) resultO;
                                }
                            }
                        }
                    } else {
                        pc = 2;
                        v11o = LuaValue.LUA_VALUE6;
                        resultO = v11o;
                        return (Varargs) resultO;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_F3_handler(pc, e);
                if (h < 0) {
                    xm_F3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_F3_ctypes = {
        OutOfMemoryError.class
    };
    private static final int[] xm_F3_handlers = {
        62, 82, 72, 0
    };
    private static int xm_F3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_F3_handlers.length; i += 4) {
            if (pc < xm_F3_handlers[i] || pc >= xm_F3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_F3_handlers[i + 3];
            if (ti < 0 || xm_F3_ctypes[ti].isInstance(obj)) {
                return xm_F3_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmG3(int v7i, LuaString luaString, double v9d) {
        xm_G3State st = new xm_G3State();
        st.v6o = this;
        st.v7i = v7i;
        st.v8o = luaString;
        st.v9d = v9d;
        xm_G3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_G3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_G3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v6o;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
    }

    private static void xm_G3_run(xm_G3State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        double v1d = st.v1d;
        double v2d = st.v2d;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        Object v9o = st.v9o;
        double v9d = st.v9d;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v6o).luaTableLuaValueCallbackArray;
                    v1d = (float) v9d;
                    v2d = v1d;
                    pc = 3;
                    v4i = (Double.isNaN(v2d) || Double.isNaN(v9d) ? -1 : (v2d < v9d ? -1 : (v2d == v9d ? 0 : 1)));
                    v4o = null;
                    M11: {
                        if (v4i != 0 || v4o != null) {
                            pc = 9;
                            v1o = new LuaTableLuaValue3((LuaValue) v8o, v9d);
                            v9o = v1o;
                            break M11;
                        } else {
                            pc = 6;
                            v9o = new LuaTableLuaValue5((LuaValue) v8o, (float) v1d);
                            break M11;
                        }
                    }
                    pc = 11;
                    v8o = ((Object[]) v0o)[v7i];
                    v8i = 0;
                    M15: {
                        if ((v8o == null && v8i == 0)) {
                            break M15;
                        } else {
                            pc = 13;
                            tmpO = ((LuaTableLuaValueCallback) v8o).getLuaTableLua3((LuaTableLuaValueCallback) v9o);
                            v9o = tmpO;
                            break M15;
                        }
                    }
                    pc = 15;
                    ((Object[]) v0o)[v7i] = v9o;
                    pc = 16;
                    v7i = ((LuaTable) v6o).intValue31;
                    v7i = v7i + 1;
                    pc = 18;
                    ((LuaTable) v6o).intValue31 = v7i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_G3_handler(pc, e);
                if (h < 0) {
                    xm_G3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_G3_ctypes = {
    };
    private static final int[] xm_G3_handlers = {
        
    };
    private static int xm_G3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_G3_handlers.length; i += 4) {
            if (pc < xm_G3_handlers[i] || pc >= xm_G3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_G3_handlers[i + 3];
            if (ti < 0 || xm_G3_ctypes[ti].isInstance(obj)) {
                return xm_G3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaTable getXmH0() {
        xm_H0State st = new xm_H0State();
        st.v0o = this;
        return xm_H0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_H0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_H0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
    }

    private static LuaTable xm_H0_run(xm_H0State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    resultO = v0o;
                    return (LuaTable) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_H0_handler(pc, e);
                if (h < 0) {
                    xm_H0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_H0_ctypes = {
    };
    private static final int[] xm_H0_handlers = {
        
    };
    private static int xm_H0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_H0_handlers.length; i += 4) {
            if (pc < xm_H0_handlers[i] || pc >= xm_H0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_H0_handlers[i + 3];
            if (ti < 0 || xm_H0_ctypes[ti].isInstance(obj)) {
                return xm_H0_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmH32(int v3i, LuaString luaString, float v5d) {
        xm_H3State st = new xm_H3State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4o = luaString;
        st.v5d = v5d;
        xm_H3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_H3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_H3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        double v5d;
    }

    private static void xm_H3_run(xm_H3State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        double v5d = st.v5d;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v2o).luaTableLuaValueCallbackArray;
                    pc = 2;
                    v1o = new LuaTableLuaValue5((LuaValue) v4o, (float) v5d);
                    pc = 3;
                    v4o = ((Object[]) v0o)[v3i];
                    v4i = 0;
                    M7: {
                        if ((v4o == null && v4i == 0)) {
                            break M7;
                        } else {
                            pc = 5;
                            tmpO = ((LuaTableLuaValueCallback) v4o).getLuaTableLua3((LuaTableLuaValueCallback) v1o);
                            v1o = tmpO;
                            break M7;
                        }
                    }
                    pc = 7;
                    ((Object[]) v0o)[v3i] = v1o;
                    pc = 8;
                    v3i = ((LuaTable) v2o).intValue31;
                    v3i = v3i + 1;
                    pc = 10;
                    ((LuaTable) v2o).intValue31 = v3i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_H3_handler(pc, e);
                if (h < 0) {
                    xm_H3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_H3_ctypes = {
    };
    private static final int[] xm_H3_handlers = {
        
    };
    private static int xm_H3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_H3_handlers.length; i += 4) {
            if (pc < xm_H3_handlers[i] || pc >= xm_H3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_H3_handlers[i + 3];
            if (ti < 0 || xm_H3_ctypes[ti].isInstance(obj)) {
                return xm_H3_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmI3(int v3i, LuaString luaString, int v5i) {
        xm_I3State st = new xm_I3State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4o = luaString;
        st.v5i = v5i;
        xm_I3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_I3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_I3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
    }

    private static void xm_I3_run(xm_I3State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v2o).luaTableLuaValueCallbackArray;
                    pc = 2;
                    v1o = new LuaTableLuaValue7((LuaValue) v4o, v5i);
                    pc = 3;
                    v4o = ((Object[]) v0o)[v3i];
                    v4i = 0;
                    M7: {
                        if ((v4o == null && v4i == 0)) {
                            break M7;
                        } else {
                            pc = 5;
                            tmpO = ((LuaTableLuaValueCallback) v4o).getLuaTableLua3((LuaTableLuaValueCallback) v1o);
                            v1o = tmpO;
                            break M7;
                        }
                    }
                    pc = 7;
                    ((Object[]) v0o)[v3i] = v1o;
                    pc = 8;
                    v3i = ((LuaTable) v2o).intValue31;
                    v3i = v3i + 1;
                    pc = 10;
                    ((LuaTable) v2o).intValue31 = v3i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_I3_handler(pc, e);
                if (h < 0) {
                    xm_I3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_I3_ctypes = {
    };
    private static final int[] xm_I3_handlers = {
        
    };
    private static int xm_I3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_I3_handlers.length; i += 4) {
            if (pc < xm_I3_handlers[i] || pc >= xm_I3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_I3_handlers[i + 3];
            if (ti < 0 || xm_I3_ctypes[ti].isInstance(obj)) {
                return xm_I3_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmJ3(int v7i, LuaString luaString, long v9j) {
        xm_J3State st = new xm_J3State();
        st.v6o = this;
        st.v7i = v7i;
        st.v8o = luaString;
        st.v9j = v9j;
        xm_J3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_J3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_J3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v6o;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
    }

    private static void xm_J3_run(xm_J3State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        long v2j = st.v2j;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        long v9j = st.v9j;
        Object v9o = st.v9o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v6o).luaTableLuaValueCallbackArray;
                    v1i = (int) v9j;
                    v2j = v1i;
                    v4i = Long.compare(v2j, v9j);
                    v4o = null;
                    M11: {
                        if (v4i != 0 || v4o != null) {
                            pc = 9;
                            v1o = new LuaTableLuaValue9((LuaValue) v8o, v9j);
                            v9o = v1o;
                            break M11;
                        } else {
                            pc = 6;
                            v9o = new LuaTableLuaValue7((LuaValue) v8o, v1i);
                            break M11;
                        }
                    }
                    pc = 11;
                    v8o = ((Object[]) v0o)[v7i];
                    v8i = 0;
                    M15: {
                        if ((v8o == null && v8i == 0)) {
                            break M15;
                        } else {
                            pc = 13;
                            tmpO = ((LuaTableLuaValueCallback) v8o).getLuaTableLua3((LuaTableLuaValueCallback) v9o);
                            v9o = tmpO;
                            break M15;
                        }
                    }
                    pc = 15;
                    ((Object[]) v0o)[v7i] = v9o;
                    pc = 16;
                    v7i = ((LuaTable) v6o).intValue31;
                    v7i = v7i + 1;
                    pc = 18;
                    ((LuaTable) v6o).intValue31 = v7i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_J3_handler(pc, e);
                if (h < 0) {
                    xm_J3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_J3_ctypes = {
    };
    private static final int[] xm_J3_handlers = {
        
    };
    private static int xm_J3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_J3_handlers.length; i += 4) {
            if (pc < xm_J3_handlers[i] || pc >= xm_J3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_J3_handlers[i + 3];
            if (ti < 0 || xm_J3_ctypes[ti].isInstance(obj)) {
                return xm_J3_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmK32(int v3i, LuaString luaString, boolean z) {
        xm_K3State st = new xm_K3State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4o = luaString;
        st.v5i = (z ? 1 : 0);
        xm_K3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_K3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_K3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
    }

    private static void xm_K3_run(xm_K3State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v2o).luaTableLuaValueCallbackArray;
                    pc = 2;
                    v1o = new LuaTableLuaValue((LuaValue) v4o, (v5i != 0));
                    pc = 3;
                    v4o = ((Object[]) v0o)[v3i];
                    v4i = 0;
                    M7: {
                        if ((v4o == null && v4i == 0)) {
                            break M7;
                        } else {
                            pc = 5;
                            tmpO = ((LuaTableLuaValueCallback) v4o).getLuaTableLua3((LuaTableLuaValueCallback) v1o);
                            v1o = tmpO;
                            break M7;
                        }
                    }
                    pc = 7;
                    ((Object[]) v0o)[v3i] = v1o;
                    pc = 8;
                    v3i = ((LuaTable) v2o).intValue31;
                    v3i = v3i + 1;
                    pc = 10;
                    ((LuaTable) v2o).intValue31 = v3i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_K3_handler(pc, e);
                if (h < 0) {
                    xm_K3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_K3_ctypes = {
    };
    private static final int[] xm_K3_handlers = {
        
    };
    private static int xm_K3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_K3_handlers.length; i += 4) {
            if (pc < xm_K3_handlers[i] || pc >= xm_K3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_K3_handlers[i + 3];
            if (ti < 0 || xm_K3_ctypes[ti].isInstance(obj)) {
                return xm_K3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaTable getXmL1(LuaTable luaTable) {
        xm_L1State st = new xm_L1State();
        st.v0o = this;
        st.v1o = luaTable;
        return xm_L1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_L1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_L1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
        Object v1o;
    }

    private static LuaTable xm_L1_run(xm_L1State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    resultO = v0o;
                    return (LuaTable) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_L1_handler(pc, e);
                if (h < 0) {
                    xm_L1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_L1_ctypes = {
    };
    private static final int[] xm_L1_handlers = {
        
    };
    private static int xm_L1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_L1_handlers.length; i += 4) {
            if (pc < xm_L1_handlers[i] || pc >= xm_L1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_L1_handlers[i + 3];
            if (ti < 0 || xm_L1_ctypes[ti].isInstance(obj)) {
                return xm_L1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmP0(LuaValue luaValue) {
        xm_P0State st = new xm_P0State();
        st.v1o = this;
        st.v2o = luaValue;
        return xm_P0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_P0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_P0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v1i;
    }

    private static boolean xm_P0_run(xm_P0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v1i = st.v1i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    if ((v1o != v2o || v1i != v2i)) {
                        pc = 3;
                        tmpI = (((LuaValue) v2o).isXmO1()) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        if (v0i != 0 || v0o != null) {
                            pc = 8;
                            tmpI = (LuaValue.isCall((LuaValue) v1o, (LuaValue) v2o)) ? 1 : 0;
                            v2i = tmpI;
                            resultI = v2i;
                            return resultI != 0;
                        } else {
                            v2i = 0;
                            resultI = v2i;
                            return resultI != 0;
                        }
                    } else {
                        v2i = 1;
                        resultI = v2i;
                        return resultI != 0;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_P0_handler(pc, e);
                if (h < 0) {
                    xm_P0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_P0_ctypes = {
    };
    private static final int[] xm_P0_handlers = {
        
    };
    private static int xm_P0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_P0_handlers.length; i += 4) {
            if (pc < xm_P0_handlers[i] || pc >= xm_P0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_P0_handlers[i + 3];
            if (ti < 0 || xm_P0_ctypes[ti].isInstance(obj)) {
                return xm_P0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public void handleXmR1(int v3i) {
        xm_R1State st = new xm_R1State();
        st.v2o = this;
        st.v3i = v3i;
        xm_R1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_R1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_R1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static void xm_R1_run(xm_R1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v2o).luaValueArray;
                    pc = 1;
                    v1i = Array.getLength(v0o);
                    M10: {
                        if (v3i <= v1i) {
                            break M10;
                        } else {
                            v1i = 1;
                            pc = 4;
                            tmpI = LuaTable.getXmU3(v3i);
                            v3i = tmpI;
                            v3i = v1i << v3i;
                            pc = 7;
                            tmpO = LuaTable.getXmA3((LuaValue[]) v0o, v3i);
                            v3o = tmpO;
                            pc = 9;
                            ((LuaTable) v2o).luaValueArray = (LuaValue[]) v3o;
                            break M10;
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_R1_handler(pc, e);
                if (h < 0) {
                    xm_R1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_R1_ctypes = {
    };
    private static final int[] xm_R1_handlers = {
        
    };
    private static int xm_R1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_R1_handlers.length; i += 4) {
            if (pc < xm_R1_handlers[i] || pc >= xm_R1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_R1_handlers[i + 3];
            if (ti < 0 || xm_R1_ctypes[ti].isInstance(obj)) {
                return xm_R1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmU0(LuaValue luaValue) {
        xm_U0State st = new xm_U0State();
        st.v2o = this;
        st.v3o = luaValue;
        return xm_U0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_U0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_U0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        Object v3o;
    }

    private static LuaValue xm_U0_run(xm_U0State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaTable) v2o).getXmV1((LuaValue) v3o);
                    v0o = tmpO;
                    pc = 2;
                    tmpI = (((LuaValue) v0o).isL1()) ? 1 : 0;
                    v1i = tmpI;
                    v1o = null;
                    M9: {
                        if (v1i == 0 && v1o == null) {
                            break M9;
                        } else {
                            pc = 5;
                            v1o = ((LuaTable) v2o).luaValueCallback;
                            v1i = 0;
                            if ((v1o == null && v1i == 0)) {
                                break M9;
                            } else {
                                pc = 7;
                                tmpO = LuaValue.getCall3((LuaValue) v2o, (LuaValue) v3o);
                                v0o = tmpO;
                                break M9;
                            }
                        }
                    }
                    resultO = v0o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_U0_handler(pc, e);
                if (h < 0) {
                    xm_U0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_U0_ctypes = {
    };
    private static final int[] xm_U0_handlers = {
        
    };
    private static int xm_U0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_U0_handlers.length; i += 4) {
            if (pc < xm_U0_handlers[i] || pc >= xm_U0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_U0_handlers[i + 3];
            if (ti < 0 || xm_U0_ctypes[ti].isInstance(obj)) {
                return xm_U0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getLuaValue62() {
        xm_V0State st = new xm_V0State();
        st.v1o = this;
        return xm_V0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_V0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_V0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static LuaValue xm_V0_run(xm_V0State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v1o).luaValueCallback;
                    v0i = 0;
                    M6: {
                        if ((v0o == null && v0i == 0)) {
                            v0o = null;
                            break M6;
                        } else {
                            pc = 2;
                            tmpO = ((LuaValueCallback) v0o).getLuaValue5();
                            v0o = tmpO;
                            break M6;
                        }
                    }
                    resultO = v0o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_V0_handler(pc, e);
                if (h < 0) {
                    xm_V0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_V0_ctypes = {
    };
    private static final int[] xm_V0_handlers = {
        
    };
    private static int xm_V0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_V0_handlers.length; i += 4) {
            if (pc < xm_V0_handlers[i] || pc >= xm_V0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_V0_handlers[i + 3];
            if (ti < 0 || xm_V0_ctypes[ti].isInstance(obj)) {
                return xm_V0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmV1(LuaValue luaValue) {
        xm_V1State st = new xm_V1State();
        st.v3o = this;
        st.v4o = luaValue;
        return xm_V1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_V1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_V1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static LuaValue xm_V1_run(xm_V1State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (((LuaValue) v4o).isXmI1()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    M20: {
                        if (v0i == 0 && v0o == null) {
                            break M20;
                        } else {
                            pc = 3;
                            tmpI = ((LuaValue) v4o).getXmY22();
                            v0i = tmpI;
                            if (v0i <= 0) {
                                break M20;
                            } else {
                                pc = 6;
                                v1o = ((LuaTable) v3o).luaValueArray;
                                pc = 7;
                                v2i = Array.getLength(v1o);
                                if (v0i > v2i) {
                                    break M20;
                                } else {
                                    pc = 9;
                                    v4o = ((LuaTable) v3o).luaValueCallback;
                                    v4i = 0;
                                    v0i = v0i + 0xffffffff;
                                    M16: {
                                        if ((v4o != null || v4i != 0)) {
                                            pc = 14;
                                            tmpO = ((LuaValueCallback) v4o).getXmORun((LuaValue[]) v1o, v0i);
                                            v4o = tmpO;
                                            v4i = 0;
                                            break M16;
                                        } else {
                                            pc = 12;
                                            v4o = ((Object[]) v1o)[v0i];
                                            v4i = 0;
                                            break M16;
                                        }
                                    }
                                    M19: {
                                        if ((v4o == null && v4i == 0)) {
                                            pc = 18;
                                            v4o = LuaValue.LUA_VALUE5;
                                            break M19;
                                        } else {
                                            break M19;
                                        }
                                    }
                                    resultO = v4o;
                                    return (LuaValue) resultO;
                                }
                            }
                        }
                    }
                    pc = 20;
                    tmpO = ((LuaTable) v3o).getXmK3((LuaValue) v4o);
                    v4o = tmpO;
                    resultO = v4o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_V1_handler(pc, e);
                if (h < 0) {
                    xm_V1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_V1_ctypes = {
    };
    private static final int[] xm_V1_handlers = {
        
    };
    private static int xm_V1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_V1_handlers.length; i += 4) {
            if (pc < xm_V1_handlers[i] || pc >= xm_V1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_V1_handlers[i + 3];
            if (ti < 0 || xm_V1_ctypes[ti].isInstance(obj)) {
                return xm_V1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public int getIntValue26() {
        xm_W1State st = new xm_W1State();
        st.v5o = this;
        return xm_W1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_W1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_W1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
    }

    private static int xm_W1_run(xm_W1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v5o = st.v5o;
        while (true) {
            try {
                while (true) {
                    switch (pc) {
                    case 0:
                        pc = 0;
                        tmpI = ((LuaTable) v5o).getXmD3();
                        v0i = tmpI;
                        v0o = null;
                        pc = 2;
                        if (v0i == 0 && v0o == null) {
                        pc = 11;
                        continue;
                        }
                        pc = 3;
                        tmpO = ((LuaTable) v5o).getXmX3(v0i);
                        v1o = tmpO;
                        pc = 5;
                        tmpI = (((LuaValue) v1o).isL1()) ? 1 : 0;
                        v1i = tmpI;
                        v1o = null;
                        pc = 7;
                        if (v1i != 0 || v1o != null) {
                        pc = 9;
                        continue;
                        }
                        pc = 11;
                        continue;
                    case 9:
                        v1i = 0;
                        pc = 29;
                        continue;
                    case 11:
                        v1i = v0i + 1;
                        v2i = v0i;
                    case 13:
                        pc = 13;
                        tmpO = ((LuaTable) v5o).getXmX3(v1i);
                        v3o = tmpO;
                        pc = 15;
                        tmpI = (((LuaValue) v3o).isL1()) ? 1 : 0;
                        v3i = tmpI;
                        v3o = null;
                        pc = 17;
                        if (v3i != 0 || v3o != null) {
                        pc = 27;
                        continue;
                        }
                        pc = 18;
                        tmpI = ((LuaTable) v5o).getXmF3();
                        v2i = tmpI;
                        v2i = v2i + v0i;
                        v2i = v2i + 1;
                        v2i = v2i + v1i;
                        v4i = v2i;
                        v2i = v1i;
                        v1i = v4i;
                        pc = 13;
                        continue;
                    case 27:
                        v0i = v1i;
                    case 28:
                        v1i = v2i;
                    case 29:
                        v2i = v1i + 1;
                        pc = 30;
                        if (v0i <= v2i) {
                        pc = 40;
                        continue;
                        }
                        v2i = v1i + v0i;
                        pc = 32;
                        v2i = v2i / 2;
                        pc = 33;
                        tmpO = ((LuaTable) v5o).getXmX3(v2i);
                        v3o = tmpO;
                        pc = 35;
                        tmpI = (((LuaValue) v3o).isL1()) ? 1 : 0;
                        v3i = tmpI;
                        v3o = null;
                        pc = 37;
                        if (v3i == 0 && v3o == null) {
                        pc = 28;
                        continue;
                        }
                        v0i = v2i;
                        pc = 29;
                        continue;
                    case 40:
                        pc = 40;
                        resultI = v1i;
                        return resultI;
                    default:
                        throw new IllegalStateException("bad pc " + pc);
                    }
                }
            } catch (Throwable e) {
                int h = xm_W1_handler(pc, e);
                if (h < 0) {
                    xm_W1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_W1_ctypes = {
    };
    private static final int[] xm_W1_handlers = {
        
    };
    private static int xm_W1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_W1_handlers.length; i += 4) {
            if (pc < xm_W1_handlers[i] || pc >= xm_W1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_W1_handlers[i + 3];
            if (ti < 0 || xm_W1_ctypes[ti].isInstance(obj)) {
                return xm_W1_handlers[i + 2];
            }
        }
        return -1;
    }

    public LuaValue getXmW2(LuaString luaString, int v4i, int v5i) {
        xm_W2State st = new xm_W2State();
        st.v2o = this;
        st.v3o = luaString;
        st.v4i = v4i;
        st.v5i = v5i;
        return xm_W2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_W2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_W2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
    }

    private static LuaValue xm_W2_run(xm_W2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new LuaBuffer();
                    M14: {
                        if (v4i > v5i) {
                            break M14;
                        } else {
                            L3: while (true) {
                                pc = 3;
                                tmpO = ((LuaTable) v2o).getXmC32(v4i);
                                v1o = tmpO;
                                pc = 5;
                                tmpO = ((LuaValue) v1o).getThis6();
                                v1o = tmpO;
                                pc = 7;
                                tmpO = ((LuaBuffer) v0o).appendLuaString((LuaString) v1o);
                                v1i = 2147483647;
                                if (v4i >= v1i) {
                                    break M14;
                                } else {
                                    v4i = v4i + 1;
                                    if (v4i > v5i) {
                                        break M14;
                                    } else {
                                        pc = 12;
                                        tmpO = ((LuaBuffer) v0o).appendLuaString((LuaString) v3o);
                                        continue L3;
                                    }
                                }
                            }
                        }
                    }
                    pc = 14;
                    tmpO = ((LuaBuffer) v0o).toLuaString();
                    v3o = tmpO;
                    resultO = v3o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_W2_handler(pc, e);
                if (h < 0) {
                    xm_W2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_W2_ctypes = {
    };
    private static final int[] xm_W2_handlers = {
        
    };
    private static int xm_W2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_W2_handlers.length; i += 4) {
            if (pc < xm_W2_handlers[i] || pc >= xm_W2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_W2_handlers[i + 3];
            if (ti < 0 || xm_W2_ctypes[ti].isInstance(obj)) {
                return xm_W2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public void handleXmY1(int v3i, LuaValue luaValue) {
        xm_Y1State st = new xm_Y1State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4o = luaValue;
        xm_Y1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Y1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Y1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        int v4i;
    }

    private static void xm_Y1_run(xm_Y1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    if ((v4o != null || v4i != 0)) {
                        pc = 2;
                        tmpI = (((LuaTable) v2o).isXmU2(v3i, (LuaValue) v4o)) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        M9: {
                            if (v0i != 0 || v0o != null) {
                                break M9;
                            } else {
                                v0j = v3i;
                                pc = 6;
                                tmpO = LuaLong.getXmI2(v0j);
                                v3o = tmpO;
                                pc = 8;
                                ((LuaTable) v2o).handleXmM3((LuaValue) v3o, (LuaValue) v4o);
                                break M9;
                            }
                        }
                        return;
                    } else {
                        return;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_Y1_handler(pc, e);
                if (h < 0) {
                    xm_Y1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_Y1_ctypes = {
    };
    private static final int[] xm_Y1_handlers = {
        
    };
    private static int xm_Y1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Y1_handlers.length; i += 4) {
            if (pc < xm_Y1_handlers[i] || pc >= xm_Y1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Y1_handlers[i + 3];
            if (ti < 0 || xm_Y1_ctypes[ti].isInstance(obj)) {
                return xm_Y1_handlers[i + 2];
            }
        }
        return -1;
    }

    public LuaValue getXmC32(int v3i) {
        xm_c3StateLc st = new xm_c3StateLc();
        st.v2o = this;
        st.v3i = v3i;
        return xm_c3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_c3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_c3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static LuaValue xm_c3_run(xm_c3StateLc st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaTable) v2o).getXmX3(v3i);
                    v0o = tmpO;
                    pc = 2;
                    tmpI = (((LuaValue) v0o).isL1()) ? 1 : 0;
                    v1i = tmpI;
                    v1o = null;
                    M12: {
                        if (v1i == 0 && v1o == null) {
                            break M12;
                        } else {
                            pc = 5;
                            v1o = ((LuaTable) v2o).luaValueCallback;
                            v1i = 0;
                            if ((v1o == null && v1i == 0)) {
                                break M12;
                            } else {
                                v0j = v3i;
                                pc = 8;
                                tmpO = LuaValue.getLuaLong(v0j);
                                v3o = tmpO;
                                pc = 10;
                                tmpO = LuaValue.getCall3((LuaValue) v2o, (LuaValue) v3o);
                                v0o = tmpO;
                                break M12;
                            }
                        }
                    }
                    resultO = v0o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_c3_handler(pc, e);
                if (h < 0) {
                    xm_c3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_c3_ctypes = {
    };
    private static final int[] xm_c3_handlers = {
        
    };
    private static int xm_c3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_c3_handlers.length; i += 4) {
            if (pc < xm_c3_handlers[i] || pc >= xm_c3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_c3_handlers[i + 3];
            if (ti < 0 || xm_c3_ctypes[ti].isInstance(obj)) {
                return xm_c3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public void handleXmD2(LuaValue luaValue, LuaValue v3o) {
        xm_d2StateLc st = new xm_d2StateLc();
        st.v1o = this;
        st.v2o = luaValue;
        st.v3o = v3o;
        xm_d2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_d2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_d2StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        Object v2o;
        Object v3o;
        int v2i;
        int v3i;
    }

    private static void xm_d2_run(xm_d2StateLc st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M12: {
                        if ((v2o == null && v2i == 0)) {
                            break M12;
                        } else {
                            if ((v3o != null || v3i != 0)) {
                                pc = 3;
                                tmpI = (((LuaValue) v2o).isXmI1()) ? 1 : 0;
                                v0i = tmpI;
                                v0o = null;
                                M11: {
                                    if (v0i == 0 && v0o == null) {
                                        break M11;
                                    } else {
                                        pc = 6;
                                        tmpI = ((LuaValue) v2o).getXmY22();
                                        v0i = tmpI;
                                        pc = 8;
                                        tmpI = (((LuaTable) v1o).isXmU2(v0i, (LuaValue) v3o)) ? 1 : 0;
                                        v0i = tmpI;
                                        v0o = null;
                                        if (v0i != 0 || v0o != null) {
                                            break M12;
                                        } else {
                                            break M11;
                                        }
                                    }
                                }
                                pc = 11;
                                ((LuaTable) v1o).handleXmM3((LuaValue) v2o, (LuaValue) v3o);
                                break M12;
                            } else {
                                break M12;
                            }
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_d2_handler(pc, e);
                if (h < 0) {
                    xm_d2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_d2_ctypes = {
    };
    private static final int[] xm_d2_handlers = {
        
    };
    private static int xm_d2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_d2_handlers.length; i += 4) {
            if (pc < xm_d2_handlers[i] || pc >= xm_d2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_d2_handlers[i + 3];
            if (ti < 0 || xm_d2_ctypes[ti].isInstance(obj)) {
                return xm_d2_handlers[i + 2];
            }
        }
        return -1;
    }

    public int getXmD3() {
        xm_d3StateLc st = new xm_d3StateLc();
        st.v1o = this;
        return xm_d3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_d3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_d3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static int xm_d3_run(xm_d3StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v1o).luaValueArray;
                    pc = 1;
                    v0i = Array.getLength(v0o);
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_d3_handler(pc, e);
                if (h < 0) {
                    xm_d3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_d3_ctypes = {
    };
    private static final int[] xm_d3_handlers = {
        
    };
    private static int xm_d3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_d3_handlers.length; i += 4) {
            if (pc < xm_d3_handlers[i] || pc >= xm_d3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_d3_handlers[i + 3];
            if (ti < 0 || xm_d3_ctypes[ti].isInstance(obj)) {
                return xm_d3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getLuaValue5() {
        xm_eState st = new xm_eState();
        st.v0o = this;
        return xm_e_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_e_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_eState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
    }

    private static LuaValue xm_e_run(xm_eState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    resultO = v0o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_e_handler(pc, e);
                if (h < 0) {
                    xm_e_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_e_ctypes = {
    };
    private static final int[] xm_e_handlers = {
        
    };
    private static int xm_e_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_e_handlers.length; i += 4) {
            if (pc < xm_e_handlers[i] || pc >= xm_e_handlers[i + 1]) {
                continue;
            }
            int ti = xm_e_handlers[i + 3];
            if (ti < 0 || xm_e_ctypes[ti].isInstance(obj)) {
                return xm_e_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public void handleXmE2(int v3i, LuaValue luaValue) {
        xm_e2State st = new xm_e2State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4o = luaValue;
        xm_e2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_e2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_e2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v2o;
        int v3i;
        Object v4o;
    }

    private static void xm_e2_run(xm_e2State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v2o).luaValueCallback;
                    v0i = 0;
                    M14: {
                        M13: {
                            if ((v0o == null && v0i == 0)) {
                                break M13;
                            } else {
                                pc = 2;
                                tmpO = ((LuaTable) v2o).getXmX3(v3i);
                                v0o = tmpO;
                                pc = 4;
                                tmpI = (((LuaValue) v0o).isL1()) ? 1 : 0;
                                v0i = tmpI;
                                v0o = null;
                                if (v0i == 0 && v0o == null) {
                                    break M13;
                                } else {
                                    v0j = v3i;
                                    pc = 8;
                                    tmpO = LuaLong.getXmI2(v0j);
                                    v0o = tmpO;
                                    pc = 10;
                                    tmpI = (LuaValue.isCall2((LuaValue) v2o, (LuaValue) v0o, (LuaValue) v4o)) ? 1 : 0;
                                    v0i = tmpI;
                                    v0o = null;
                                    if (v0i != 0 || v0o != null) {
                                        break M14;
                                    } else {
                                        break M13;
                                    }
                                }
                            }
                        }
                        pc = 13;
                        ((LuaTable) v2o).handleXmY1(v3i, (LuaValue) v4o);
                        break M14;
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_e2_handler(pc, e);
                if (h < 0) {
                    xm_e2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_e2_ctypes = {
    };
    private static final int[] xm_e2_handlers = {
        
    };
    private static int xm_e2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_e2_handlers.length; i += 4) {
            if (pc < xm_e2_handlers[i] || pc >= xm_e2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_e2_handlers[i + 3];
            if (ti < 0 || xm_e2_ctypes[ti].isInstance(obj)) {
                return xm_e2_handlers[i + 2];
            }
        }
        return -1;
    }

    public int getXmE32() {
        xm_e3StateLc st = new xm_e3StateLc();
        st.v1o = this;
        return xm_e3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_e3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_e3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static int xm_e3_run(xm_e3StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((LuaTable) v1o).intValue31;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_e3_handler(pc, e);
                if (h < 0) {
                    xm_e3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_e3_ctypes = {
    };
    private static final int[] xm_e3_handlers = {
        
    };
    private static int xm_e3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_e3_handlers.length; i += 4) {
            if (pc < xm_e3_handlers[i] || pc >= xm_e3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_e3_handlers[i + 3];
            if (ti < 0 || xm_e3_ctypes[ti].isInstance(obj)) {
                return xm_e3_handlers[i + 2];
            }
        }
        return -1;
    }

    public int getXmF3() {
        xm_f3StateLc st = new xm_f3StateLc();
        st.v1o = this;
        return xm_f3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_f3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_f3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static int xm_f3_run(xm_f3StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v1o).luaTableLuaValueCallbackArray;
                    pc = 1;
                    v0i = Array.getLength(v0o);
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_f3_handler(pc, e);
                if (h < 0) {
                    xm_f3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_f3_ctypes = {
    };
    private static final int[] xm_f3_handlers = {
        
    };
    private static int xm_f3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_f3_handlers.length; i += 4) {
            if (pc < xm_f3_handlers[i] || pc >= xm_f3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_f3_handlers[i + 3];
            if (ti < 0 || xm_f3_ctypes[ti].isInstance(obj)) {
                return xm_f3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmGRun(LuaValue luaValue) {
        xm_gState st = new xm_gState();
        st.v0o = this;
        st.v1o = luaValue;
        return xm_g_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_g_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_gState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
        Object v1o;
    }

    private static LuaValue xm_g_run(xm_gState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    resultO = v1o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_g_handler(pc, e);
                if (h < 0) {
                    xm_g_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_g_ctypes = {
    };
    private static final int[] xm_g_handlers = {
        
    };
    private static int xm_g_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_g_handlers.length; i += 4) {
            if (pc < xm_g_handlers[i] || pc >= xm_g_handlers[i + 1]) {
                continue;
            }
            int ti = xm_g_handlers[i + 3];
            if (ti < 0 || xm_g_ctypes[ti].isInstance(obj)) {
                return xm_g_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public String getIndexOf4() {
        xm_g0State st = new xm_g0State();
        st.v2o = this;
        return xm_g0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_g0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_g0State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static String xm_g0_run(xm_g0State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                case 6: {
                    v0o = throwable;
                    pc = 8;
                    v1o = new RuntimeException((Throwable) v0o);
                    pc = 9;
                    throw (Throwable) v1o;
                }
                default: {
                    pc = 1;
                    v0o = new StringBuilder();
                    v1o = null;
                    pc = 3;
                    tmpO = ((LuaTable) v2o).getXmE3((Appendable) v0o, (Map) v1o);
                    v0o = tmpO;
                    resultO = v0o;
                    return (String) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_g0_handler(pc, e);
                if (h < 0) {
                    xm_g0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_g0_ctypes = {
        IOException.class
    };
    private static final int[] xm_g0_handlers = {
        0, 5, 6, 0
    };
    private static int xm_g0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_g0_handlers.length; i += 4) {
            if (pc < xm_g0_handlers[i] || pc >= xm_g0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_g0_handlers[i + 3];
            if (ti < 0 || xm_g0_ctypes[ti].isInstance(obj)) {
                return xm_g0_handlers[i + 2];
            }
        }
        return -1;
    }

    public long getXmG3(LuaValue luaValue) {
        xm_g3StateLc st = new xm_g3StateLc();
        st.v2o = this;
        st.v3o = luaValue;
        return xm_g3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_g3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_g3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static long xm_g3_run(xm_g3StateLc st) {
        int pc = st.intValue;
        long resultJ = st.resultJ;
        int tmpI = st.tmpI;
        long tmpJ = st.tmpJ;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaTable) v2o).getXmC3((LuaValue) v3o);
                    v0o = tmpO;
                    v0i = 0;
                    if ((v0o != null || v0i != 0)) {
                        v3i = (v0o instanceof LuaTableLuaValue7) ? 1 : 0;
                        v3o = null;
                        if (v3i == 0 && v3o == null) {
                            v3i = (v0o instanceof LuaTableLuaValue9) ? 1 : 0;
                            v3o = null;
                            if (v3i == 0 && v3o == null) {
                                pc = 25;
                                tmpO = ((LuaTableLuaValueCallback2) v0o).getLuaValue122();
                                v3o = tmpO;
                                pc = 27;
                                tmpJ = ((LuaValue) v3o).getXmC0();
                                v0j = tmpJ;
                                resultJ = v0j;
                                return resultJ;
                            } else {
                                v0o = (LuaTableLuaValue9) v0o;
                                pc = 22;
                                tmpJ = ((LuaTableLuaValue9) v0o).getLongValue7();
                                v0j = tmpJ;
                                resultJ = v0j;
                                return resultJ;
                            }
                        } else {
                            v0o = (LuaTableLuaValue7) v0o;
                            pc = 15;
                            tmpI = ((LuaTableLuaValue7) v0o).getIntValue29();
                            v3i = tmpI;
                            v0j = v3i;
                            resultJ = v0j;
                            return resultJ;
                        }
                    } else {
                        pc = 3;
                        v0o = ((LuaTable) v2o).luaValueCallback;
                        v0i = 0;
                        M9: {
                            if ((v0o == null && v0i == 0)) {
                                pc = 8;
                                v3o = LuaValue.LUA_VALUE5;
                                break M9;
                            } else {
                                pc = 5;
                                tmpO = LuaValue.getCall3((LuaValue) v2o, (LuaValue) v3o);
                                v3o = tmpO;
                                break M9;
                            }
                        }
                        pc = 9;
                        tmpJ = ((LuaValue) v3o).getXmC0();
                        v0j = tmpJ;
                        resultJ = v0j;
                        return resultJ;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_g3_handler(pc, e);
                if (h < 0) {
                    xm_g3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_g3_ctypes = {
    };
    private static final int[] xm_g3_handlers = {
        
    };
    private static int xm_g3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_g3_handlers.length; i += 4) {
            if (pc < xm_g3_handlers[i] || pc >= xm_g3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_g3_handlers[i + 3];
            if (ti < 0 || xm_g3_ctypes[ti].isInstance(obj)) {
                return xm_g3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public void handleXmJ2(LuaValue luaValue, LuaValue v4o) {
        xm_j2State st = new xm_j2State();
        st.v2o = this;
        st.v3o = luaValue;
        st.v4o = v4o;
        xm_j2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_j2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_j2_run(xm_j2State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M22: {
                        if ((v3o == null && v3i == 0)) {
                            break M22;
                        } else {
                            pc = 1;
                            tmpI = (((LuaValue) v3o).isNaN()) ? 1 : 0;
                            v0i = tmpI;
                            v0o = null;
                            M10: {
                                if (v0i != 0 || v0o != null) {
                                    break M10;
                                } else {
                                    pc = 4;
                                    v0o = LuaValue.LUA_STRING34;
                                    pc = 5;
                                    tmpO = ((LuaValue) v2o).getLuaValue34((LuaValue) v0o);
                                    v0o = tmpO;
                                    pc = 7;
                                    tmpI = (((LuaValue) v0o).isG1()) ? 1 : 0;
                                    v0i = tmpI;
                                    v0o = null;
                                    if (v0i == 0 && v0o == null) {
                                        break M22;
                                    } else {
                                        break M10;
                                    }
                                }
                            }
                            pc = 10;
                            v0o = ((LuaTable) v2o).luaValueCallback;
                            v0i = 0;
                            M21: {
                                M20: {
                                    if ((v0o == null && v0i == 0)) {
                                        break M20;
                                    } else {
                                        pc = 12;
                                        tmpO = ((LuaTable) v2o).getXmV1((LuaValue) v3o);
                                        v0o = tmpO;
                                        pc = 14;
                                        tmpI = (((LuaValue) v0o).isL1()) ? 1 : 0;
                                        v0i = tmpI;
                                        v0o = null;
                                        if (v0i == 0 && v0o == null) {
                                            break M20;
                                        } else {
                                            pc = 17;
                                            tmpI = (LuaValue.isCall2((LuaValue) v2o, (LuaValue) v3o, (LuaValue) v4o)) ? 1 : 0;
                                            v0i = tmpI;
                                            v0o = null;
                                            if (v0i != 0 || v0o != null) {
                                                break M21;
                                            } else {
                                                break M20;
                                            }
                                        }
                                    }
                                }
                                pc = 20;
                                ((LuaTable) v2o).handleXmD2((LuaValue) v3o, (LuaValue) v4o);
                                break M21;
                            }
                            return;
                        }
                    }
                    pc = 24;
                    v0o = new StringBuilder();
                    v1o = "value ('";
                    pc = 26;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 27;
                    tmpO = ((StringBuilder) v0o).append(v3o);
                    v3o = "') can not be used as a table index";
                    pc = 29;
                    tmpO = ((StringBuilder) v0o).append((String) v3o);
                    pc = 30;
                    tmpO = ((StringBuilder) v0o).toString();
                    v3o = tmpO;
                    pc = 32;
                    v4o = new LuaValueException((String) v3o);
                    pc = 33;
                    throw (Throwable) v4o;
                }
            }
            } catch (Throwable e) {
                int h = xm_j2_handler(pc, e);
                if (h < 0) {
                    xm_j2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_j2_ctypes = {
    };
    private static final int[] xm_j2_handlers = {
        
    };
    private static int xm_j2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_j2_handlers.length; i += 4) {
            if (pc < xm_j2_handlers[i] || pc >= xm_j2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_j2_handlers[i + 3];
            if (ti < 0 || xm_j2_ctypes[ti].isInstance(obj)) {
                return xm_j2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaTableLuaValueCallback getXmKRun(LuaValue luaValue, LuaValue v2o) {
        xm_kState st = new xm_kState();
        st.v0o = this;
        st.v1o = luaValue;
        st.v2o = v2o;
        return xm_k_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_k_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_kState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static LuaTableLuaValueCallback xm_k_run(xm_kState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = LuaTable.getXmZ2((LuaValue) v1o, (LuaValue) v2o);
                    v1o = tmpO;
                    resultO = v1o;
                    return (LuaTableLuaValueCallback) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_k_handler(pc, e);
                if (h < 0) {
                    xm_k_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_k_ctypes = {
    };
    private static final int[] xm_k_handlers = {
        
    };
    private static int xm_k_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_k_handlers.length; i += 4) {
            if (pc < xm_k_handlers[i] || pc >= xm_k_handlers[i + 1]) {
                continue;
            }
            int ti = xm_k_handlers[i + 3];
            if (ti < 0 || xm_k_ctypes[ti].isInstance(obj)) {
                return xm_k_handlers[i + 2];
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x003d  */
    @Override
    public LuaValue getXmK2(LuaValue luaValue) {
        xm_k2State st = new xm_k2State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_k2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_k2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_k2State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static LuaValue xm_k2_run(xm_k2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v4o).luaValueCallback;
                    v0i = 0;
                    v1i = 1;
                    v1o = null;
                    v2i = 0;
                    M10: {
                        M9: {
                            if ((v0o == null && v0i == 0)) {
                                break M9;
                            } else {
                                pc = 4;
                                tmpI = (((LuaValueCallback) v0o).isFlag14()) ? 1 : 0;
                                v0i = tmpI;
                                v0o = null;
                                if (v0i == 0 && v0o == null) {
                                    break M9;
                                } else {
                                    v0i = 1;
                                    v0o = null;
                                    break M10;
                                }
                            }
                        }
                        v0i = 0;
                        v0o = null;
                        break M10;
                    }
                    pc = 10;
                    v3o = ((LuaTable) v4o).luaValueCallback;
                    v3i = 0;
                    M18: {
                        M17: {
                            if ((v3o == null && v3i == 0)) {
                                break M17;
                            } else {
                                pc = 12;
                                tmpI = (((LuaValueCallback) v3o).isFlag15()) ? 1 : 0;
                                v3i = tmpI;
                                v3o = null;
                                if (v3i == 0 && v3o == null) {
                                    break M17;
                                } else {
                                    v3i = 1;
                                    v3o = null;
                                    break M18;
                                }
                            }
                        }
                        v3i = 0;
                        v3o = null;
                        break M18;
                    }
                    pc = 18;
                    tmpO = LuaValue.getIndexOf3((LuaValue) v5o);
                    v5o = tmpO;
                    v5i = 0;
                    pc = 20;
                    ((LuaTable) v4o).luaValueCallback = (LuaValueCallback) v5o;
                    M28: {
                        M27: {
                            if ((v5o == null && v5i == 0)) {
                                break M27;
                            } else {
                                pc = 22;
                                tmpI = (((LuaValueCallback) v5o).isFlag14()) ? 1 : 0;
                                v5i = tmpI;
                                v5o = null;
                                if (v5i == 0 && v5o == null) {
                                    break M27;
                                } else {
                                    v5i = 1;
                                    v5o = null;
                                    break M28;
                                }
                            }
                        }
                        v5i = 0;
                        v5o = null;
                        break M28;
                    }
                    M38: {
                        M37: {
                            if ((v0i != v5i || v0o != v5o)) {
                                break M37;
                            } else {
                                pc = 29;
                                v5o = ((LuaTable) v4o).luaValueCallback;
                                v5i = 0;
                                M36: {
                                    M35: {
                                        if ((v5o == null && v5i == 0)) {
                                            break M35;
                                        } else {
                                            pc = 31;
                                            tmpI = (((LuaValueCallback) v5o).isFlag15()) ? 1 : 0;
                                            v5i = tmpI;
                                            v5o = null;
                                            if (v5i == 0 && v5o == null) {
                                                break M35;
                                            } else {
                                                break M36;
                                            }
                                        }
                                    }
                                    v1i = 0;
                                    v1o = null;
                                    break M36;
                                }
                                if ((v3i == v1i && v3o == v1o)) {
                                    break M38;
                                } else {
                                    break M37;
                                }
                            }
                        }
                        pc = 37;
                        ((LuaTable) v4o).handleXmY3(v2i);
                        break M38;
                    }
                    resultO = v4o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_k2_handler(pc, e);
                if (h < 0) {
                    xm_k2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_k2_ctypes = {
    };
    private static final int[] xm_k2_handlers = {
        
    };
    private static int xm_k2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_k2_handlers.length; i += 4) {
            if (pc < xm_k2_handlers[i] || pc >= xm_k2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_k2_handlers[i + 3];
            if (ti < 0 || xm_k2_ctypes[ti].isInstance(obj)) {
                return xm_k2_handlers[i + 2];
            }
        }
        return -1;
    }

    protected LuaValue getXmK3(LuaValue luaValue) {
        xm_k3StateLc st = new xm_k3StateLc();
        st.v0o = this;
        st.v1o = luaValue;
        return xm_k3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_k3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_k3StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    private static LuaValue xm_k3_run(xm_k3StateLc st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaTable) v0o).getXmC3((LuaValue) v1o);
                    v1o = tmpO;
                    v1i = 0;
                    M7: {
                        if ((v1o != null || v1i != 0)) {
                            pc = 5;
                            tmpO = ((LuaTableLuaValueCallback2) v1o).getLuaValue122();
                            v1o = tmpO;
                            break M7;
                        } else {
                            pc = 3;
                            v1o = LuaValue.LUA_VALUE5;
                            break M7;
                        }
                    }
                    resultO = v1o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_k3_handler(pc, e);
                if (h < 0) {
                    xm_k3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_k3_ctypes = {
    };
    private static final int[] xm_k3_handlers = {
        
    };
    private static int xm_k3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_k3_handlers.length; i += 4) {
            if (pc < xm_k3_handlers[i] || pc >= xm_k3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_k3_handlers[i + 3];
            if (ti < 0 || xm_k3_ctypes[ti].isInstance(obj)) {
                return xm_k3_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmM3(LuaValue luaValue, LuaValue v5o) {
        xm_m3State st = new xm_m3State();
        st.v3o = this;
        st.v4o = luaValue;
        st.v5o = v5o;
        xm_m3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_m3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_m3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static void xm_m3_run(xm_m3State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (((LuaValue) v5o).isL1()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    M70: {
                        if (v0i == 0 && v0o == null) {
                            pc = 5;
                            v0o = ((LuaTable) v3o).luaTableLuaValueCallbackArray;
                            pc = 6;
                            v0i = Array.getLength(v0o);
                            M26: {
                                if (v0i <= 0) {
                                    v0i = 0;
                                    break M26;
                                } else {
                                    pc = 8;
                                    tmpI = ((LuaTable) v3o).getXmI3((LuaValue) v4o);
                                    v0i = tmpI;
                                    pc = 10;
                                    v1o = ((LuaTable) v3o).luaTableLuaValueCallbackArray;
                                    pc = 11;
                                    v1o = ((Object[]) v1o)[v0i];
                                    v1i = 0;
                                    L12: while (true) {
                                        if ((v1o == null && v1i == 0)) {
                                            break M26;
                                        } else {
                                            pc = 13;
                                            tmpO = ((LuaTableLuaValueCallback) v1o).getLuaTableLua4((LuaValue) v4o);
                                            v2o = tmpO;
                                            v2i = 0;
                                            if ((v2o == null && v2i == 0)) {
                                                pc = 22;
                                                tmpO = ((LuaTableLuaValueCallback) v1o).getLuaTableM3();
                                                v1o = tmpO;
                                                v1i = 0;
                                                continue L12;
                                            } else {
                                                pc = 16;
                                                v4o = ((LuaTable) v3o).luaTableLuaValueCallbackArray;
                                                pc = 17;
                                                v1o = ((Object[]) v4o)[v0i];
                                                pc = 18;
                                                tmpO = ((LuaTableLuaValueCallback) v1o).getLuaTableLua6((LuaTableLuaValueCallback2) v2o, (LuaValue) v5o);
                                                v5o = tmpO;
                                                pc = 20;
                                                ((Object[]) v4o)[v0i] = v5o;
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            pc = 26;
                            v1i = ((LuaTable) v3o).intValue31;
                            pc = 27;
                            v2o = ((LuaTable) v3o).luaTableLuaValueCallbackArray;
                            pc = 28;
                            v2i = Array.getLength(v2o);
                            M54: {
                                if (v1i < v2i) {
                                    break M54;
                                } else {
                                    pc = 30;
                                    v0o = ((LuaTable) v3o).luaValueCallback;
                                    v0i = 0;
                                    M52: {
                                        M50: {
                                            M35: {
                                                if ((v0o == null && v0i == 0)) {
                                                    break M35;
                                                } else {
                                                    pc = 32;
                                                    tmpI = (((LuaValueCallback) v0o).isFlag15()) ? 1 : 0;
                                                    v0i = tmpI;
                                                    v0o = null;
                                                    if (v0i != 0 || v0o != null) {
                                                        break M50;
                                                    } else {
                                                        break M35;
                                                    }
                                                }
                                            }
                                            pc = 35;
                                            tmpI = (((LuaValue) v4o).isXmI1()) ? 1 : 0;
                                            v0i = tmpI;
                                            v0o = null;
                                            if (v0i == 0 && v0o == null) {
                                                break M50;
                                            } else {
                                                pc = 38;
                                                tmpI = ((LuaValue) v4o).getXmY22();
                                                v0i = tmpI;
                                                if (v0i <= 0) {
                                                    break M50;
                                                } else {
                                                    pc = 41;
                                                    tmpI = ((LuaValue) v4o).getXmY22();
                                                    v0i = tmpI;
                                                    pc = 43;
                                                    ((LuaTable) v3o).handleXmY3(v0i);
                                                    pc = 44;
                                                    tmpI = ((LuaValue) v4o).getXmY22();
                                                    v0i = tmpI;
                                                    pc = 46;
                                                    tmpI = (((LuaTable) v3o).isXmU2(v0i, (LuaValue) v5o)) ? 1 : 0;
                                                    v0i = tmpI;
                                                    v0o = null;
                                                    if (v0i == 0 && v0o == null) {
                                                        break M52;
                                                    } else {
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                        v0i = 0xffffffff;
                                        pc = 51;
                                        ((LuaTable) v3o).handleXmY3(v0i);
                                        break M52;
                                    }
                                    pc = 52;
                                    tmpI = ((LuaTable) v3o).getXmI3((LuaValue) v4o);
                                    v0i = tmpI;
                                    break M54;
                                }
                            }
                            pc = 54;
                            v1o = ((LuaTable) v3o).luaValueCallback;
                            v1i = 0;
                            M61: {
                                if ((v1o == null && v1i == 0)) {
                                    pc = 59;
                                    tmpO = LuaTable.getXmZ2((LuaValue) v4o, (LuaValue) v5o);
                                    v4o = tmpO;
                                    break M61;
                                } else {
                                    pc = 56;
                                    tmpO = ((LuaValueCallback) v1o).getXmKRun((LuaValue) v4o, (LuaValue) v5o);
                                    v4o = tmpO;
                                    break M61;
                                }
                            }
                            pc = 61;
                            v5o = ((LuaTable) v3o).luaTableLuaValueCallbackArray;
                            pc = 62;
                            v1o = ((Object[]) v5o)[v0i];
                            v1i = 0;
                            M66: {
                                if ((v1o == null && v1i == 0)) {
                                    break M66;
                                } else {
                                    pc = 64;
                                    tmpO = ((LuaTableLuaValueCallback) v1o).getLuaTableLua3((LuaTableLuaValueCallback) v4o);
                                    v4o = tmpO;
                                    break M66;
                                }
                            }
                            pc = 66;
                            ((Object[]) v5o)[v0i] = v4o;
                            pc = 67;
                            v4i = ((LuaTable) v3o).intValue31;
                            v4i = v4i + 1;
                            pc = 69;
                            ((LuaTable) v3o).intValue31 = v4i;
                            break M70;
                        } else {
                            pc = 3;
                            ((LuaTable) v3o).handleXmH3((LuaValue) v4o);
                            break M70;
                        }
                    }
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_m3_handler(pc, e);
                if (h < 0) {
                    xm_m3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_m3_ctypes = {
    };
    private static final int[] xm_m3_handlers = {
        
    };
    private static int xm_m3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_m3_handlers.length; i += 4) {
            if (pc < xm_m3_handlers[i] || pc >= xm_m3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_m3_handlers[i + 3];
            if (ti < 0 || xm_m3_ctypes[ti].isInstance(obj)) {
                return xm_m3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmORun(LuaValue[] luaValueArr, int v2i) {
        xm_oState st = new xm_oState();
        st.v0o = this;
        st.v1o = luaValueArr;
        st.v2i = v2i;
        return xm_o_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_o_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_oState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
    }

    private static LuaValue xm_o_run(xm_oState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v1o = ((Object[]) v1o)[v2i];
                    resultO = v1o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_o_handler(pc, e);
                if (h < 0) {
                    xm_o_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_o_ctypes = {
    };
    private static final int[] xm_o_handlers = {
        
    };
    private static int xm_o_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_o_handlers.length; i += 4) {
            if (pc < xm_o_handlers[i] || pc >= xm_o_handlers[i + 1]) {
                continue;
            }
            int ti = xm_o_handlers[i + 3];
            if (ti < 0 || xm_o_ctypes[ti].isInstance(obj)) {
                return xm_o_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmO1() {
        xm_o1State st = new xm_o1State();
        st.v1o = this;
        return xm_o1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_o1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_o1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static boolean xm_o1_run(xm_o1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 1;
                    resultI = v0i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_o1_handler(pc, e);
                if (h < 0) {
                    xm_o1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_o1_ctypes = {
    };
    private static final int[] xm_o1_handlers = {
        
    };
    private static int xm_o1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_o1_handlers.length; i += 4) {
            if (pc < xm_o1_handlers[i] || pc >= xm_o1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_o1_handlers[i + 3];
            if (ti < 0 || xm_o1_ctypes[ti].isInstance(obj)) {
                return xm_o1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isFlag15() {
        xm_pState st = new xm_pState();
        st.v1o = this;
        return xm_p_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_p_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_pState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static boolean xm_p_run(xm_pState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    resultI = v0i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_p_handler(pc, e);
                if (h < 0) {
                    xm_p_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_p_ctypes = {
    };
    private static final int[] xm_p_handlers = {
        
    };
    private static int xm_p_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_p_handlers.length; i += 4) {
            if (pc < xm_p_handlers[i] || pc >= xm_p_handlers[i + 1]) {
                continue;
            }
            int ti = xm_p_handlers[i + 3];
            if (ti < 0 || xm_p_ctypes[ti].isInstance(obj)) {
                return xm_p_handlers[i + 2];
            }
        }
        return -1;
    }

    public Varargs getXmP3(LuaValue luaValue) {
        xm_p3State st = new xm_p3State();
        st.v3o = this;
        st.v4o = luaValue;
        return xm_p3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_p3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_p3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v3o;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static Varargs xm_p3_run(xm_p3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        long v1j = st.v1j;
        Object v1o = st.v1o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaValue) v4o).getXmA0();
                    v4i = tmpI;
                    v4i = v4i + 1;
                    pc = 3;
                    tmpO = ((LuaTable) v3o).getXmC32(v4i);
                    v0o = tmpO;
                    pc = 5;
                    tmpI = (((LuaValue) v0o).isL1()) ? 1 : 0;
                    v1i = tmpI;
                    v1o = null;
                    M15: {
                        if (v1i == 0 && v1o == null) {
                            v1j = v4i;
                            pc = 11;
                            tmpO = LuaLong.getXmI2(v1j);
                            v4o = tmpO;
                            pc = 13;
                            tmpO = LuaValue.getVarargs23((LuaValue) v4o, (Varargs) v0o);
                            v4o = tmpO;
                            break M15;
                        } else {
                            pc = 8;
                            v4o = LuaValue.LUA_VALUE6;
                            break M15;
                        }
                    }
                    resultO = v4o;
                    return (Varargs) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_p3_handler(pc, e);
                if (h < 0) {
                    xm_p3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_p3_ctypes = {
    };
    private static final int[] xm_p3_handlers = {
        
    };
    private static int xm_p3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_p3_handlers.length; i += 4) {
            if (pc < xm_p3_handlers[i] || pc >= xm_p3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_p3_handlers[i + 3];
            if (ti < 0 || xm_p3_ctypes[ti].isInstance(obj)) {
                return xm_p3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isFlag14() {
        xm_qState st = new xm_qState();
        st.v1o = this;
        return xm_q_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_q_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_qState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static boolean xm_q_run(xm_qState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    resultI = v0i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_q_handler(pc, e);
                if (h < 0) {
                    xm_q_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_q_ctypes = {
    };
    private static final int[] xm_q_handlers = {
        
    };
    private static int xm_q_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_q_handlers.length; i += 4) {
            if (pc < xm_q_handlers[i] || pc >= xm_q_handlers[i + 1]) {
                continue;
            }
            int ti = xm_q_handlers[i + 3];
            if (ti < 0 || xm_q_ctypes[ti].isInstance(obj)) {
                return xm_q_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmQ3(int v3i, LuaValue luaValue) {
        xm_q3State st = new xm_q3State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4o = luaValue;
        xm_q3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_q3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_q3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static void xm_q3_run(xm_q3State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    L0: while (true) {
                        pc = 0;
                        tmpI = (((LuaValue) v4o).isL1()) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        if (v0i != 0 || v0o != null) {
                            return;
                        } else {
                            pc = 3;
                            tmpO = ((LuaTable) v2o).getXmC32(v3i);
                            v0o = tmpO;
                            v1i = v3i + 1;
                            pc = 6;
                            ((LuaTable) v2o).handleXmE2(v3i, (LuaValue) v4o);
                            v4o = v0o;
                            v3i = v1i;
                            continue L0;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_q3_handler(pc, e);
                if (h < 0) {
                    xm_q3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_q3_ctypes = {
    };
    private static final int[] xm_q3_handlers = {
        
    };
    private static int xm_q3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_q3_handlers.length; i += 4) {
            if (pc < xm_q3_handlers[i] || pc >= xm_q3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_q3_handlers[i + 3];
            if (ti < 0 || xm_q3_ctypes[ti].isInstance(obj)) {
                return xm_q3_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getCall10() {
        xm_r1StateLc st = new xm_r1StateLc();
        st.v2o = this;
        return xm_r1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_r1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_r1StateLc {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static LuaValue xm_r1_run(xm_r1StateLc st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = LuaValue.LUA_STRING45;
                    pc = 1;
                    tmpO = ((LuaValue) v2o).getLuaValue34((LuaValue) v0o);
                    v0o = tmpO;
                    pc = 3;
                    tmpI = (((LuaValue) v0o).isFlag122()) ? 1 : 0;
                    v1i = tmpI;
                    v1o = null;
                    if (v1i == 0 && v1o == null) {
                        pc = 9;
                        tmpI = ((LuaTable) v2o).getIntValue26();
                        v0i = tmpI;
                        v0j = v0i;
                        pc = 12;
                        tmpO = LuaLong.getXmI2(v0j);
                        v0o = tmpO;
                        resultO = v0o;
                        return (LuaValue) resultO;
                    } else {
                        pc = 6;
                        tmpO = ((LuaValue) v0o).call((LuaValue) v2o);
                        v0o = tmpO;
                        resultO = v0o;
                        return (LuaValue) resultO;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_r1_handler(pc, e);
                if (h < 0) {
                    xm_r1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_r1_ctypes = {
    };
    private static final int[] xm_r1_handlers = {
        
    };
    private static int xm_r1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_r1_handlers.length; i += 4) {
            if (pc < xm_r1_handlers[i] || pc >= xm_r1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_r1_handlers[i + 3];
            if (ti < 0 || xm_r1_ctypes[ti].isInstance(obj)) {
                return xm_r1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public int getIntValue262() {
        xm_s1State st = new xm_s1State();
        st.v4o = this;
        return xm_s1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_s1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_s1State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        Object v4o;
    }

    private static int xm_s1_run(xm_s1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((LuaTable) v4o).luaValueCallback;
                    v0i = 0;
                    if ((v0o == null && v0i == 0)) {
                        pc = 20;
                        tmpI = ((LuaTable) v4o).getIntValue26();
                        v0i = tmpI;
                        resultI = v0i;
                        return resultI;
                    } else {
                        pc = 2;
                        tmpO = ((LuaTable) v4o).getCall10();
                        v0o = tmpO;
                        pc = 4;
                        tmpI = (((LuaValue) v0o).isXmI1()) ? 1 : 0;
                        v1i = tmpI;
                        v1o = null;
                        if (v1i == 0 && v1o == null) {
                            pc = 12;
                            v2o = new StringBuilder();
                            v3o = "table length is not an integer: ";
                            pc = 14;
                            tmpO = ((StringBuilder) v2o).append((String) v3o);
                            pc = 15;
                            tmpO = ((StringBuilder) v2o).append(v0o);
                            pc = 16;
                            tmpO = ((StringBuilder) v2o).toString();
                            v0o = tmpO;
                            pc = 18;
                            v1o = new LuaValueException((String) v0o);
                            pc = 19;
                            throw (Throwable) v1o;
                        } else {
                            pc = 7;
                            tmpI = ((LuaValue) v0o).getXmY22();
                            v0i = tmpI;
                            resultI = v0i;
                            return resultI;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_s1_handler(pc, e);
                if (h < 0) {
                    xm_s1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_s1_ctypes = {
    };
    private static final int[] xm_s1_handlers = {
        
    };
    private static int xm_s1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_s1_handlers.length; i += 4) {
            if (pc < xm_s1_handlers[i] || pc >= xm_s1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_s1_handlers[i + 3];
            if (ti < 0 || xm_s1_ctypes[ti].isInstance(obj)) {
                return xm_s1_handlers[i + 2];
            }
        }
        return -1;
    }

    public LuaTable2 getXmS3() {
        xm_s3State st = new xm_s3State();
        st.v1o = this;
        return xm_s3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_s3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_s3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
    }

    private static LuaTable2 xm_s3_run(xm_s3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new LuaTable2((LuaTable) v1o);
                    resultO = v0o;
                    return (LuaTable2) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_s3_handler(pc, e);
                if (h < 0) {
                    xm_s3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_s3_ctypes = {
    };
    private static final int[] xm_s3_handlers = {
        
    };
    private static int xm_s3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_s3_handlers.length; i += 4) {
            if (pc < xm_s3_handlers[i] || pc >= xm_s3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_s3_handlers[i + 3];
            if (ti < 0 || xm_s3_ctypes[ti].isInstance(obj)) {
                return xm_s3_handlers[i + 2];
            }
        }
        return -1;
    }

    public LuaValue[] getXmT3() {
        xm_t3State st = new xm_t3State();
        st.v3o = this;
        return xm_t3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_t3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_t3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
    }

    private static LuaValue[] xm_t3_run(xm_t3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new ArrayList();
                    pc = 2;
                    tmpO = ((LuaTable) v3o).getXmS3();
                    v1o = tmpO;
                    L4: while (true) {
                        pc = 4;
                        tmpI = (((LuaTable2) v1o).isC()) ? 1 : 0;
                        v2i = tmpI;
                        v2o = null;
                        if (v2i == 0 && v2o == null) {
                            pc = 11;
                            tmpI = ((ArrayList) v0o).size();
                            v1i = tmpI;
                            pc = 13;
                            v1o = new LuaValue[v1i];
                            pc = 14;
                            tmpO = ((ArrayList) v0o).toArray((Object[]) v1o);
                            resultO = v1o;
                            return (LuaValue[]) resultO;
                        } else {
                            pc = 7;
                            tmpO = ((LuaTable2) v1o).getLuaValue();
                            v2o = tmpO;
                            pc = 9;
                            tmpI = (((ArrayList) v0o).add(v2o)) ? 1 : 0;
                            continue L4;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_t3_handler(pc, e);
                if (h < 0) {
                    xm_t3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_t3_ctypes = {
    };
    private static final int[] xm_t3_handlers = {
        
    };
    private static int xm_t3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_t3_handlers.length; i += 4) {
            if (pc < xm_t3_handlers[i] || pc >= xm_t3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_t3_handlers[i + 3];
            if (ti < 0 || xm_t3_ctypes[ti].isInstance(obj)) {
                return xm_t3_handlers[i + 2];
            }
        }
        return -1;
    }

    public Varargs getXmV3(LuaValue luaValue) {
        xm_v3State st = new xm_v3State();
        st.v5o = this;
        st.v6o = luaValue;
        return xm_v3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_v3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_v3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static Varargs xm_v3_run(xm_v3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        long v1j = st.v1j;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (((LuaValue) v6o).isL1()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    v1i = 1;
                    v2i = 0;
                    v2o = null;
                    M59: {
                        if (v0i != 0 || v0o != null) {
                            break M59;
                        } else {
                            pc = 5;
                            tmpI = (((LuaValue) v6o).isXmI1()) ? 1 : 0;
                            v0i = tmpI;
                            v0o = null;
                            M16: {
                                if (v0i == 0 && v0o == null) {
                                    break M16;
                                } else {
                                    pc = 8;
                                    tmpI = ((LuaValue) v6o).getXmY22();
                                    v0i = tmpI;
                                    if (v0i <= 0) {
                                        break M16;
                                    } else {
                                        pc = 11;
                                        v3o = ((LuaTable) v5o).luaValueArray;
                                        pc = 12;
                                        v3i = Array.getLength(v3o);
                                        if (v0i > v3i) {
                                            break M16;
                                        } else {
                                            v2i = v0i;
                                            break M59;
                                        }
                                    }
                                }
                            }
                            pc = 16;
                            v0o = ((LuaTable) v5o).luaTableLuaValueCallbackArray;
                            pc = 17;
                            v0i = Array.getLength(v0o);
                            v0o = null;
                            M27: {
                                if (v0i != 0 || v0o != null) {
                                    break M27;
                                } else {
                                    pc = 20;
                                    v0o = new StringBuilder();
                                    v3o = "invalid key to 'next' 1: ";
                                    pc = 22;
                                    tmpO = ((StringBuilder) v0o).append((String) v3o);
                                    pc = 23;
                                    tmpO = ((StringBuilder) v0o).append(v6o);
                                    pc = 24;
                                    tmpO = ((StringBuilder) v0o).toString();
                                    v0o = tmpO;
                                    pc = 26;
                                    tmpO = LuaValue.getLuaValue19((String) v0o);
                                    break M27;
                                }
                            }
                            pc = 27;
                            tmpI = ((LuaTable) v5o).getXmI3((LuaValue) v6o);
                            v0i = tmpI;
                            pc = 29;
                            v3o = ((LuaTable) v5o).luaTableLuaValueCallbackArray;
                            pc = 30;
                            v3o = ((Object[]) v3o)[v0i];
                            v3i = 0;
                            L31: while (true) {
                                if ((v3o == null && v3i == 0)) {
                                    M55: {
                                        if (v2i != 0 || v2o != null) {
                                            break M55;
                                        } else {
                                            pc = 48;
                                            v2o = new StringBuilder();
                                            v3o = "invalid key to 'next' 2: ";
                                            pc = 50;
                                            tmpO = ((StringBuilder) v2o).append((String) v3o);
                                            pc = 51;
                                            tmpO = ((StringBuilder) v2o).append(v6o);
                                            pc = 52;
                                            tmpO = ((StringBuilder) v2o).toString();
                                            v6o = tmpO;
                                            pc = 54;
                                            tmpO = LuaValue.getLuaValue19((String) v6o);
                                            break M55;
                                        }
                                    }
                                    pc = 55;
                                    v6o = ((LuaTable) v5o).luaValueArray;
                                    pc = 56;
                                    v6i = Array.getLength(v6o);
                                    v6i = v6i + v1i;
                                    v2i = v0i + v6i;
                                    break M59;
                                } else {
                                    M43: {
                                        if (v2i == 0 && v2o == null) {
                                            pc = 39;
                                            tmpI = (((LuaTableLuaValueCallback) v3o).isLuaValue((LuaValue) v6o)) ? 1 : 0;
                                            v4i = tmpI;
                                            v4o = null;
                                            if (v4i == 0 && v4o == null) {
                                                break M43;
                                            } else {
                                                v2i = 1;
                                                v2o = null;
                                                break M43;
                                            }
                                        } else {
                                            pc = 33;
                                            tmpO = ((LuaTableLuaValueCallback) v3o).getThis();
                                            v4o = tmpO;
                                            v4i = 0;
                                            if ((v4o == null && v4i == 0)) {
                                                break M43;
                                            } else {
                                                pc = 36;
                                                tmpO = ((LuaTableLuaValueCallback2) v4o).getThis2();
                                                v6o = tmpO;
                                                resultO = v6o;
                                                return (Varargs) resultO;
                                            }
                                        }
                                    }
                                    pc = 43;
                                    tmpO = ((LuaTableLuaValueCallback) v3o).getLuaTableM3();
                                    v3o = tmpO;
                                    v3i = 0;
                                    continue L31;
                                }
                            }
                        }
                    }
                    L59: while (true) {
                        pc = 59;
                        v6o = ((LuaTable) v5o).luaValueArray;
                        pc = 60;
                        v0i = Array.getLength(v6o);
                        if (v2i >= v0i) {
                            pc = 79;
                            v6i = Array.getLength(v6o);
                            v2i = v2i - v6i;
                            L81: while (true) {
                                pc = 81;
                                v6o = ((LuaTable) v5o).luaTableLuaValueCallbackArray;
                                pc = 82;
                                v0i = Array.getLength(v6o);
                                if (v2i >= v0i) {
                                    pc = 97;
                                    v6o = LuaValue.LUA_VALUE5;
                                    resultO = v6o;
                                    return (Varargs) resultO;
                                } else {
                                    pc = 84;
                                    v6o = ((Object[]) v6o)[v2i];
                                    v6i = 0;
                                    L85: while (true) {
                                        if ((v6o == null && v6i == 0)) {
                                            v2i = v2i + 1;
                                            continue L81;
                                        } else {
                                            pc = 86;
                                            tmpO = ((LuaTableLuaValueCallback) v6o).getThis();
                                            v0o = tmpO;
                                            v0i = 0;
                                            if ((v0o == null && v0i == 0)) {
                                                pc = 92;
                                                tmpO = ((LuaTableLuaValueCallback) v6o).getLuaTableM3();
                                                v6o = tmpO;
                                                v6i = 0;
                                                continue L85;
                                            } else {
                                                pc = 89;
                                                tmpO = ((LuaTableLuaValueCallback2) v0o).getThis2();
                                                v6o = tmpO;
                                                resultO = v6o;
                                                return (Varargs) resultO;
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            pc = 62;
                            v0o = ((Object[]) v6o)[v2i];
                            v0i = 0;
                            M77: {
                                if ((v0o == null && v0i == 0)) {
                                    break M77;
                                } else {
                                    pc = 64;
                                    v3o = ((LuaTable) v5o).luaValueCallback;
                                    v3i = 0;
                                    M69: {
                                        if ((v3o != null || v3i != 0)) {
                                            pc = 67;
                                            tmpO = ((LuaValueCallback) v3o).getXmORun((LuaValue[]) v6o, v2i);
                                            v0o = tmpO;
                                            v0i = 0;
                                            break M69;
                                        } else {
                                            break M69;
                                        }
                                    }
                                    if ((v0o == null && v0i == 0)) {
                                        break M77;
                                    } else {
                                        v2i = v2i + v1i;
                                        v1j = v2i;
                                        pc = 72;
                                        tmpO = LuaLong.getXmI2(v1j);
                                        v6o = tmpO;
                                        pc = 74;
                                        tmpO = LuaValue.getVarargs23((LuaValue) v6o, (Varargs) v0o);
                                        v6o = tmpO;
                                        resultO = v6o;
                                        return (Varargs) resultO;
                                    }
                                }
                            }
                            v2i = v2i + 1;
                            continue L59;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_v3_handler(pc, e);
                if (h < 0) {
                    xm_v3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_v3_ctypes = {
    };
    private static final int[] xm_v3_handlers = {
        
    };
    private static int xm_v3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_v3_handlers.length; i += 4) {
            if (pc < xm_v3_handlers[i] || pc >= xm_v3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_v3_handlers[i + 3];
            if (ti < 0 || xm_v3_ctypes[ti].isInstance(obj)) {
                return xm_v3_handlers[i + 2];
            }
        }
        return -1;
    }

    public void handleXmW3(int v2i, int v3i) {
        xm_w3State st = new xm_w3State();
        st.v1o = this;
        st.v2i = v2i;
        st.v3i = v3i;
        xm_w3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_w3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_w3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static void xm_w3_run(xm_w3State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M4: {
                        if (v3i <= 0) {
                            break M4;
                        } else {
                            v0i = 2;
                            if (v3i >= v0i) {
                                break M4;
                            } else {
                                v3i = 2;
                                break M4;
                            }
                        }
                    }
                    v0i = 1;
                    M12: {
                        if (v2i <= 0) {
                            pc = 11;
                            v2o = LuaValue.LUA_VALUE_ARRAY;
                            break M12;
                        } else {
                            pc = 6;
                            tmpI = LuaTable.getXmU3(v2i);
                            v2i = tmpI;
                            v2i = v0i << v2i;
                            pc = 9;
                            v2o = new LuaValue[v2i];
                            break M12;
                        }
                    }
                    pc = 12;
                    ((LuaTable) v1o).luaValueArray = (LuaValue[]) v2o;
                    M20: {
                        if (v3i <= 0) {
                            pc = 19;
                            v2o = LuaTable.LUA_TABLE_LUA_VALUE_CALLBACK_ARRAY;
                            break M20;
                        } else {
                            pc = 14;
                            tmpI = LuaTable.getXmU3(v3i);
                            v2i = tmpI;
                            v2i = v0i << v2i;
                            pc = 17;
                            v2o = new LuaTableLuaValueCallback[v2i];
                            break M20;
                        }
                    }
                    pc = 20;
                    ((LuaTable) v1o).luaTableLuaValueCallbackArray = (LuaTableLuaValueCallback[]) v2o;
                    v2i = 0;
                    pc = 22;
                    ((LuaTable) v1o).intValue31 = v2i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_w3_handler(pc, e);
                if (h < 0) {
                    xm_w3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_w3_ctypes = {
    };
    private static final int[] xm_w3_handlers = {
        
    };
    private static int xm_w3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_w3_handlers.length; i += 4) {
            if (pc < xm_w3_handlers[i] || pc >= xm_w3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_w3_handlers[i + 3];
            if (ti < 0 || xm_w3_ctypes[ti].isInstance(obj)) {
                return xm_w3_handlers[i + 2];
            }
        }
        return -1;
    }

    public LuaValue getXmX3(int v3i) {
        xm_x3State st = new xm_x3State();
        st.v2o = this;
        st.v3i = v3i;
        return xm_x3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_x3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_x3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
    }

    private static LuaValue xm_x3_run(xm_x3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M15: {
                        if (v3i <= 0) {
                            break M15;
                        } else {
                            pc = 1;
                            v0o = ((LuaTable) v2o).luaValueArray;
                            pc = 2;
                            v1i = Array.getLength(v0o);
                            if (v3i > v1i) {
                                break M15;
                            } else {
                                pc = 4;
                                v1o = ((LuaTable) v2o).luaValueCallback;
                                v1i = 0;
                                v3i = v3i + 0xffffffff;
                                M11: {
                                    if ((v1o != null || v1i != 0)) {
                                        pc = 9;
                                        tmpO = ((LuaValueCallback) v1o).getXmORun((LuaValue[]) v0o, v3i);
                                        v3o = tmpO;
                                        v3i = 0;
                                        break M11;
                                    } else {
                                        pc = 7;
                                        v3o = ((Object[]) v0o)[v3i];
                                        v3i = 0;
                                        break M11;
                                    }
                                }
                                M14: {
                                    if ((v3o == null && v3i == 0)) {
                                        pc = 13;
                                        v3o = LuaValue.LUA_VALUE5;
                                        break M14;
                                    } else {
                                        break M14;
                                    }
                                }
                                resultO = v3o;
                                return (LuaValue) resultO;
                            }
                        }
                    }
                    v0j = v3i;
                    pc = 16;
                    tmpO = LuaLong.getXmI2(v0j);
                    v3o = tmpO;
                    pc = 18;
                    tmpO = ((LuaTable) v2o).getXmK3((LuaValue) v3o);
                    v3o = tmpO;
                    resultO = v3o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_x3_handler(pc, e);
                if (h < 0) {
                    xm_x3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_x3_ctypes = {
    };
    private static final int[] xm_x3_handlers = {
        
    };
    private static int xm_x3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_x3_handlers.length; i += 4) {
            if (pc < xm_x3_handlers[i] || pc >= xm_x3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_x3_handlers[i + 3];
            if (ti < 0 || xm_x3_ctypes[ti].isInstance(obj)) {
                return xm_x3_handlers[i + 2];
            }
        }
        return -1;
    }

    /* ------------------------------------------------------------- *
     *  .method public z3(II)Lluaj/LuaValue;
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    public LuaValue getXmZ3(int v3i, int v4i) {
        xm_z3State st = new xm_z3State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4i = v4i;
        return xm_z3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_z3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_z3State {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static LuaValue xm_z3_run(xm_z3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    M6: {
                        if (v3i != 0 || v3o != null) {
                            if (v3i <= v4i) {
                                break M6;
                            } else {
                                pc = 4;
                                v3o = LuaValue.LUA_VALUE6;
                                resultO = v3o;
                                return (LuaValue) resultO;
                            }
                        } else {
                            v3i = v4i;
                            break M6;
                        }
                    }
                    pc = 6;
                    tmpO = ((LuaTable) v2o).getXmC32(v3i);
                    v4o = tmpO;
                    v0o = v4o;
                    L9: while (true) {
                        pc = 9;
                        tmpI = (((LuaValue) v0o).isL1()) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        if (v0i != 0 || v0o != null) {
                            pc = 19;
                            tmpI = (((LuaValue) v4o).isL1()) ? 1 : 0;
                            v3i = tmpI;
                            v3o = null;
                            M23: {
                                if (v3i == 0 && v3o == null) {
                                    break M23;
                                } else {
                                    pc = 22;
                                    v4o = LuaValue.LUA_VALUE6;
                                    break M23;
                                }
                            }
                            resultO = v4o;
                            return (LuaValue) resultO;
                        } else {
                            v0i = v3i + 1;
                            pc = 13;
                            tmpO = ((LuaTable) v2o).getXmC32(v0i);
                            v1o = tmpO;
                            pc = 15;
                            ((LuaTable) v2o).handleXmE2(v3i, (LuaValue) v1o);
                            v3i = v0i;
                            v0o = v1o;
                            continue L9;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_z3_handler(pc, e);
                if (h < 0) {
                    xm_z3_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_z3_ctypes = {
    };
    private static final int[] xm_z3_handlers = {
        
    };
    private static int xm_z3_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_z3_handlers.length; i += 4) {
            if (pc < xm_z3_handlers[i] || pc >= xm_z3_handlers[i + 1]) {
                continue;
            }
            int ti = xm_z3_handlers[i + 3];
            if (ti < 0 || xm_z3_ctypes[ti].isInstance(obj)) {
                return xm_z3_handlers[i + 2];
            }
        }
        return -1;
    }

    static class LuaValue6 extends LuaTableLuaValue4 {

        private final int intValue28;

        private LuaValue luaValue12;

        LuaValue6(int key, LuaValue value) {
            this.intValue28 = key;
            this.luaValue12 = value;
        }

        @Override
        public int getB(int hashMask) {
            return LuaTable.getXmL3(LuaLong.getXmV2(this.intValue28), hashMask);
        }

        @Override
        public LuaValue getLuaValue132() {
            return LuaValue.getLuaLong(this.intValue28);
        }

        @Override
        public LuaTableLuaValue4 getLuaTableLua(LuaValue value) {
            this.luaValue12 = value;
            return this;
        }

        @Override
        public int getR(int max) {
            int key = this.intValue28;
            if (key < 1 || key > max) {
                return 0;
            }
            return key;
        }

        @Override
        public boolean isLuaValue(LuaValue otherKey) {
            return otherKey.isM1() && this.intValue28 == otherKey.getXmY22();
        }

        @Override
        public LuaValue getLuaValue122() {
            return this.luaValue12;
        }
    }

}

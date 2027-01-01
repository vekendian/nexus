package org.vekendian.nexus.lua.lib;


import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.Globals;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.LuaValueException;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.runtime.LuaBuffer;
import org.vekendian.nexus.util.Tools;


public class OsLib extends TwoArgFunction {
    private static final long LONG_VALUE;
    private static long longValue5;
    private Globals globals7;

    static {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LONG_VALUE = jCurrentTimeMillis;
        longValue5 = jCurrentTimeMillis;
    }

    private LuaValue getXmF3(LuaValue luaValue, boolean z) {
        xm_f3State st = new xm_f3State();
        st.v1o = this;
        st.v2o = luaValue;
        st.v3i = (z ? 1 : 0);
        return xm_f3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_f3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_f3State {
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

    private static LuaValue xm_f3_run(xm_f3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (((LuaValue) v2o).isL1()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    M12: {
                        if (v0i == 0 && v0o == null) {
                            pc = 9;
                            tmpI = (((LuaValue) v2o).isXmI1()) ? 1 : 0;
                            v3i = tmpI;
                            v3o = null;
                            if (v3i == 0 && v3o == null) {
                                v3o = "is not an integer";
                                pc = 15;
                                v2o = new LuaValueException((String) v3o);
                                pc = 16;
                                throw (Throwable) v2o;
                            } else {
                                break M12;
                            }
                        } else {
                            if (v3i != 0 || v3o != null) {
                                v3o = "missing in date table";
                                pc = 7;
                                v2o = new LuaValueException((String) v3o);
                                pc = 8;
                                throw (Throwable) v2o;
                            } else {
                                break M12;
                            }
                        }
                    }
                    resultO = v2o;
                    return (LuaValue) resultO;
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

    double getXmG3() {
        xm_g3State st = new xm_g3State();
        st.v4o = this;
        return xm_g3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_g3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_g3State {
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
        Object v4o;
    }

    private static double xm_g3_run(xm_g3State st) {
        int pc = st.intValue;
        double resultD = st.resultD;
        long tmpJ = st.tmpJ;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        double v0d = st.v0d;
        int v2i = st.v2i;
        long v2j = st.v2j;
        Object v2o = st.v2o;
        double v2d = st.v2d;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpJ = System.currentTimeMillis();
                    v0j = tmpJ;
                    pc = 2;
                    v2j = OsLib.LONG_VALUE;
                    v0j = v0j - v2j;
                    pc = 4;
                    v2o = ((OsLib) v4o).globals7;
                    pc = 5;
                    v2i = ((Globals) v2o).intValue15;
                    v2j = v2i;
                    v0j = v0j - v2j;
                    v0d = (double) v0j;
                    v2j = 4652007308841189376L;
                    v2d = Double.longBitsToDouble(v2j);
                    v0d = v0d / v2d;
                    resultD = v0d;
                    return resultD;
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

    double getXmI3(double v3d, double v5d) {
        xm_i3State st = new xm_i3State();
        st.v2o = this;
        st.v3d = v3d;
        st.v5d = v5d;
        return xm_i3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_i3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_i3State {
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
        Object v2o;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        double v5d;
    }

    private static double xm_i3_run(xm_i3State st) {
        int pc = st.intValue;
        double resultD = st.resultD;
        Throwable throwable = st.throwable;
        double v3d = st.v3d;
        double v5d = st.v5d;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v3d = v3d - v5d;
                    resultD = v3d;
                    return resultD;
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

    Varargs getXmJ3(String v4o) {
        xm_j3State st = new xm_j3State();
        st.v3o = this;
        st.v4o = v4o;
        return xm_j3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_j3State {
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

    private static Varargs xm_j3_run(xm_j3State st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 2;
                    v1o = new StringBuilder();
                    v2o = "Failed os.execute('";
                    pc = 4;
                    tmpO = ((StringBuilder) v1o).append((String) v2o);
                    pc = 5;
                    tmpO = ((StringBuilder) v1o).append((String) v4o);
                    v4o = "'): disabled by security reason";
                    pc = 7;
                    tmpO = ((StringBuilder) v1o).append((String) v4o);
                    pc = 8;
                    tmpO = ((StringBuilder) v1o).toString();
                    v4o = tmpO;
                    pc = 10;
                    v0o = new LuaValueException((String) v4o);
                    pc = 11;
                    throw (Throwable) v0o;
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

    void handleXmK3(int v1i) {
        xm_k3State st = new xm_k3State();
        st.v0o = this;
        st.v1i = v1i;
        xm_k3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_k3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_k3State {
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
    }

    private static void xm_k3_run(xm_k3State st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        while (true) {
            try {
            switch (pc) {
                default: {
                    return;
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

    String getXmM3(String v6o) {
        xm_m3State st = new xm_m3State();
        st.v5o = this;
        st.v6o = v6o;
        return xm_m3_run(st);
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

    private static String xm_m3_run(xm_m3State st) {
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
        Object v4o = st.v4o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            M35: {
                M20: {
                    switch (pc) {
                        case 10: {
                            v2o = throwable;
                            pc = 12;
                            v3o = new StringBuilder();
                            v4o = "Failed getenv '";
                            pc = 14;
                            tmpO = ((StringBuilder) v3o).append((String) v4o);
                            pc = 15;
                            tmpO = ((StringBuilder) v3o).append((String) v6o);
                            pc = 16;
                            tmpO = ((StringBuilder) v3o).append((String) v0o);
                            pc = 17;
                            tmpO = ((StringBuilder) v3o).toString();
                            v3o = tmpO;
                            pc = 19;
                            tmpI = WriteHelper.getG((String) v3o, (Throwable) v2o);
                            break M20;
                        }
                        case 25: {
                            v2o = throwable;
                            pc = 27;
                            v3o = new StringBuilder();
                            v4o = "Failed getProperty '";
                            pc = 29;
                            tmpO = ((StringBuilder) v3o).append((String) v4o);
                            pc = 30;
                            tmpO = ((StringBuilder) v3o).append((String) v6o);
                            pc = 31;
                            tmpO = ((StringBuilder) v3o).append((String) v0o);
                            pc = 32;
                            tmpO = ((StringBuilder) v3o).toString();
                            v6o = tmpO;
                            pc = 34;
                            tmpI = WriteHelper.getG((String) v6o, (Throwable) v2o);
                            break M35;
                        }
                        default: {
                            v0o = "'";
                            v1i = 0;
                            v1o = null;
                            if ((v6o == null && v6i == 0)) {
                                break M35;
                            } else {
                                pc = 3;
                                tmpI = ((String) v6o).length();
                                v2i = tmpI;
                                v2o = null;
                                if (v2i != 0 || v2o != null) {
                                    pc = 7;
                                    tmpO = System.getenv((String) v6o);
                                    v1o = tmpO;
                                    v1i = 0;
                                    break M20;
                                } else {
                                    break M35;
                                }
                            }
                        }
                    }
                }
                if ((v1o == null && v1i == 0)) {
                    pc = 22;
                    tmpO = System.getProperty((String) v6o);
                    v1o = tmpO;
                    break M35;
                } else {
                    resultO = v1o;
                    return (String) resultO;
                }
            }
            resultO = v1o;
            return (String) resultO;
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
        7, 9, 10, -1, 22, 24, 25, -1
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

    private static LuaValue getXmN3(byte[] v2o, int v3i, int v4i) {
        xm_n3State st = new xm_n3State();
        st.v2o = v2o;
        st.v3i = v3i;
        st.v4i = v4i;
        return xm_n3_run(st);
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
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static LuaValue xm_n3_run(xm_n3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new StringBuilder();
                    v1o = "invalid conversion specifier '";
                    pc = 3;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    v4i = v4i - v3i;
                    pc = 5;
                    tmpO = LuaValue.getLuaString12((byte[]) v2o, v3i, v4i);
                    v2o = tmpO;
                    pc = 7;
                    tmpO = ((StringBuilder) v0o).append(v2o);
                    v2o = "' at offset ";
                    pc = 9;
                    tmpO = ((StringBuilder) v0o).append((String) v2o);
                    pc = 10;
                    tmpO = ((StringBuilder) v0o).append(v3i);
                    pc = 11;
                    tmpO = ((StringBuilder) v0o).toString();
                    v2o = tmpO;
                    v3i = 1;
                    v4o = "os.date";
                    pc = 15;
                    tmpO = LuaValue.getLuaValue22(v3i, (String) v4o, (String) v2o);
                    v2o = tmpO;
                    resultO = v2o;
                    return (LuaValue) resultO;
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

    private Calendar getXmO3(Calendar calendar) {
        xm_o3State st = new xm_o3State();
        st.v5o = this;
        st.v6o = calendar;
        return xm_o3_run(st);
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

    private static Calendar xm_o3_run(xm_o3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v4o = st.v4o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 6;
                    pc = 1;
                    tmpI = ((Calendar) v6o).get(v0i);
                    v1i = tmpI;
                    v2i = 7;
                    pc = 4;
                    tmpI = ((Calendar) v6o).get(v2i);
                    v3i = tmpI;
                    v3i = v3i + 5;
                    pc = 7;
                    v3i = v3i % v2i;
                    v2i = 1;
                    v3i = v3i + v2i;
                    pc = 10;
                    tmpO = Calendar.getInstance();
                    v4o = tmpO;
                    pc = 12;
                    ((Calendar) v4o).setLenient((v2i != 0));
                    pc = 13;
                    tmpI = ((Calendar) v6o).get(v2i);
                    v6i = tmpI;
                    pc = 15;
                    ((Calendar) v4o).set(v2i, v6i);
                    v1i = v1i - v3i;
                    v1i = v1i + 4;
                    pc = 18;
                    ((Calendar) v4o).set(v0i, v1i);
                    resultO = v4o;
                    return (Calendar) resultO;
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

    private int getXmP3(Calendar calendar) {
        xm_p3State st = new xm_p3State();
        st.v1o = this;
        st.v2o = calendar;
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
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static int xm_p3_run(xm_p3State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((OsLib) v1o).getXmO3((Calendar) v2o);
                    v2o = tmpO;
                    v0i = 6;
                    pc = 3;
                    tmpI = ((Calendar) v2o).get(v0i);
                    v2i = tmpI;
                    v2i = v2i + 0xffffffff;
                    pc = 6;
                    v2i = v2i / 7;
                    v2i = v2i + 1;
                    resultI = v2i;
                    return resultI;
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

    private int getXmQ3(Calendar calendar) {
        xm_q3State st = new xm_q3State();
        st.v1o = this;
        st.v2o = calendar;
        return xm_q3_run(st);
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
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static int xm_q3_run(xm_q3State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((OsLib) v1o).getXmO3((Calendar) v2o);
                    v2o = tmpO;
                    v0i = 1;
                    pc = 3;
                    tmpI = ((Calendar) v2o).get(v0i);
                    v2i = tmpI;
                    resultI = v2i;
                    return resultI;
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

    String getXmT3(String v1o, String v2o) {
        xm_t3State st = new xm_t3State();
        st.v0o = this;
        st.v1o = v1o;
        st.v2o = v2o;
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
        Object v0o;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        Object v2o;
    }

    private static String xm_t3_run(xm_t3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v1o = "C";
                    resultO = v1o;
                    return (String) resultO;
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

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    long getXmU3(LuaTable luaTable) {
        xm_u3State st = new xm_u3State();
        st.v7o = this;
        st.v8o = luaTable;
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
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private static long xm_u3_run(xm_u3State st) {
        int pc = st.intValue;
        long resultJ = st.resultJ;
        int tmpI = st.tmpI;
        long tmpJ = st.tmpJ;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        long v2j = st.v2j;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        int v6i = st.v6i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            M76: {
                switch (pc) {
                    case 74: {
                        v8o = throwable;
                        v2o = "";
                        break M76;
                    }
                    case 72: {
                        v8o = throwable;
                        break M76;
                    }
                    default: {
                        pc = 0;
                        tmpO = Calendar.getInstance();
                        v0o = tmpO;
                        v1i = 14;
                        M67: {
                            if ((v8o != null || v8i != 0)) {
                                v2o = "year";
                                pc = 10;
                                tmpO = ((LuaValue) v8o).getLuaValue29((String) v2o);
                                v3o = tmpO;
                                v4i = 1;
                                pc = 13;
                                tmpO = ((OsLib) v7o).getXmF3((LuaValue) v3o, (v4i != 0));
                                v3o = tmpO;
                                pc = 15;
                                tmpI = ((LuaValue) v3o).getXmA0();
                                v3i = tmpI;
                                pc = 17;
                                ((Calendar) v0o).set(v4i, v3i);
                                v2o = "month";
                                pc = 19;
                                tmpO = ((LuaValue) v8o).getLuaValue29((String) v2o);
                                v3o = tmpO;
                                pc = 21;
                                tmpO = ((OsLib) v7o).getXmF3((LuaValue) v3o, (v4i != 0));
                                v3o = tmpO;
                                pc = 23;
                                tmpI = ((LuaValue) v3o).getXmA0();
                                v3i = tmpI;
                                v3i = v3i - v4i;
                                v5i = 2;
                                pc = 27;
                                ((Calendar) v0o).set(v5i, v3i);
                                v2o = "day";
                                pc = 29;
                                tmpO = ((LuaValue) v8o).getLuaValue29((String) v2o);
                                v3o = tmpO;
                                pc = 31;
                                tmpO = ((OsLib) v7o).getXmF3((LuaValue) v3o, (v4i != 0));
                                v3o = tmpO;
                                pc = 33;
                                tmpI = ((LuaValue) v3o).getXmA0();
                                v3i = tmpI;
                                v4i = 5;
                                pc = 36;
                                ((Calendar) v0o).set(v4i, v3i);
                                v2o = "hour";
                                pc = 38;
                                tmpO = ((LuaValue) v8o).getLuaValue29((String) v2o);
                                v3o = tmpO;
                                v4i = 0;
                                pc = 41;
                                tmpO = ((OsLib) v7o).getXmF3((LuaValue) v3o, (v4i != 0));
                                v3o = tmpO;
                                v5i = 12;
                                pc = 44;
                                tmpI = ((LuaValue) v3o).getXmH1(v5i);
                                v3i = tmpI;
                                v6i = 11;
                                pc = 47;
                                ((Calendar) v0o).set(v6i, v3i);
                                v2o = "min";
                                pc = 49;
                                tmpO = ((LuaValue) v8o).getLuaValue29((String) v2o);
                                v3o = tmpO;
                                pc = 51;
                                tmpO = ((OsLib) v7o).getXmF3((LuaValue) v3o, (v4i != 0));
                                v3o = tmpO;
                                pc = 53;
                                tmpI = ((LuaValue) v3o).getXmH1(v4i);
                                v3i = tmpI;
                                pc = 55;
                                ((Calendar) v0o).set(v5i, v3i);
                                v2o = "sec";
                                pc = 57;
                                tmpO = ((LuaValue) v8o).getLuaValue29((String) v2o);
                                v3o = tmpO;
                                pc = 59;
                                tmpO = ((OsLib) v7o).getXmF3((LuaValue) v3o, (v4i != 0));
                                v3o = tmpO;
                                pc = 61;
                                tmpI = ((LuaValue) v3o).getXmH1(v4i);
                                v3i = tmpI;
                                v5i = 13;
                                pc = 64;
                                ((Calendar) v0o).set(v5i, v3i);
                                pc = 65;
                                ((Calendar) v0o).set(v1i, v4i);
                                pc = 66;
                                ((OsLib) v7o).handleXmL3((LuaTable) v8o, (Calendar) v0o);
                                break M67;
                            } else {
                                pc = 4;
                                v8o = ((OsLib) v7o).globals7;
                                pc = 5;
                                v8i = ((Globals) v8o).intValue15;
                                v8i = -v8i;
                                pc = 7;
                                ((Calendar) v0o).add(v1i, v8i);
                                break M67;
                            }
                        }
                        pc = 67;
                        tmpJ = ((Calendar) v0o).getTimeInMillis();
                        v0j = tmpJ;
                        v2j = 1000L;
                        pc = 70;
                        v0j = v0j / v2j;
                        resultJ = v0j;
                        return resultJ;
                    }
                }
            }
            pc = 78;
            v1o = new StringBuilder();
            v3o = "field '";
            pc = 80;
            tmpO = ((StringBuilder) v1o).append((String) v3o);
            pc = 81;
            tmpO = ((StringBuilder) v1o).append((String) v2o);
            v2o = "' ";
            pc = 83;
            tmpO = ((StringBuilder) v1o).append((String) v2o);
            pc = 84;
            tmpO = ((LuaValueException) v8o).getMessage();
            v2o = tmpO;
            pc = 86;
            tmpO = ((StringBuilder) v1o).append((String) v2o);
            pc = 87;
            tmpO = ((StringBuilder) v1o).toString();
            v1o = tmpO;
            pc = 89;
            v0o = new LuaValueException((String) v1o, (Throwable) v8o);
            pc = 90;
            throw (Throwable) v0o;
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
        LuaValueException.class
    };
    private static final int[] xm_u3_handlers = {
        9, 10, 74, 0, 10, 65, 72, 0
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

    String getXmV3() {
        xm_v3State st = new xm_v3State();
        st.v5o = this;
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
        ReentrantLock mon;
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
        Object v5o;
    }

    private static String xm_v3_run(xm_v3State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        long resultJ = st.resultJ;
        double resultD = st.resultD;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        long tmpJ = st.tmpJ;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        ReentrantLock mon = st.mon;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        double v0d = st.v0d;
        int v1i = st.v1i;
        long v1j = st.v1j;
        Object v1o = st.v1o;
        double v1d = st.v1d;
        int v2i = st.v2i;
        long v2j = st.v2j;
        Object v2o = st.v2o;
        double v2d = st.v2d;
        int v3i = st.v3i;
        long v3j = st.v3j;
        Object v3o = st.v3o;
        double v3d = st.v3d;
        while (true) {
            try {
                while (true) {
                    switch (pc) {
                    case 0:
                        v0o = ".gg.";
                        v0i = 0;
                        v0j = 0L;
                        v0d = 0.0;
                    case 1:
                        v1o = ".tmp";
                        v1i = 0;
                        v1j = 0L;
                        v1d = 0.0;
                    case 2:
                        pc = 2;
                        tmpO = File.createTempFile((String) v0o, (String) v1o);
                        tmpI = 0;
                        tmpJ = 0L;
                    case 3:
                        v0o = tmpO;
                        v0i = 0;
                        v0j = 0L;
                        v0d = 0.0;
                    case 4:
                        pc = 4;
                        ((File) v0o).deleteOnExit();
                    case 5:
                        pc = 5;
                        tmpI = (((File) v0o).delete()) ? 1 : 0;
                        tmpJ = 0L;
                        tmpO = null;
                    case 6:
                        pc = 6;
                        tmpO = ((File) v0o).getAbsolutePath();
                        tmpI = 0;
                        tmpJ = 0L;
                    case 7:
                        v0o = tmpO;
                        v0i = 0;
                        v0j = 0L;
                        v0d = 0.0;
                    case 8:
                        pc = 8;
                        resultO = v0o;
                        resultI = 0;
                        resultJ = 0L;
                        resultD = 0.0;
                        return (String) resultO;
                    case 9:
                        pc = 9;
                        v0o = OsLib.class;
                        v0i = 0;
                        v0j = 0L;
                        v0d = 0.0;
                    case 10:
                        pc = 10;
                        mon = xm_v3_monitor((Object) v0o);
                        mon.lock();
                    case 11:
                        pc = 11;
                        v1j = OsLib.longValue5;
                        v1d = Double.longBitsToDouble(v1j);
                        v1i = 0;
                        v1o = null;
                    case 12:
                        v3j = 1L;
                        v3d = Double.longBitsToDouble(v3j);
                        v3i = 0;
                        v3o = null;
                    case 13:
                        v3j = v3j + v1j;
                        v3d = Double.longBitsToDouble(v3j);
                        v3i = 0;
                        v3o = null;
                    case 14:
                        pc = 14;
                        OsLib.longValue5 = v3j;
                    case 15:
                        pc = 15;
                        if (mon != null) {
                            mon.unlock();
                            mon = null;
                        }
                    case 16:
                        pc = 16;
                        v0o = null;
                        v0i = 0;
                        v0j = 0L;
                        v0d = 0.0;
                    case 17:
                        pc = 17;
                        v0o = new StringBuilder();
                        v0i = 0;
                        v0j = 0L;
                        v0d = 0.0;
                    case 18:
                        v3o = ".gg.";
                        v3i = 0;
                        v3j = 0L;
                        v3d = 0.0;
                    case 19:
                        pc = 19;
                        tmpO = ((StringBuilder) v0o).append((String) v3o);
                        tmpI = 0;
                        tmpJ = 0L;
                    case 20:
                        pc = 20;
                        tmpO = ((StringBuilder) v0o).append(v1j);
                        tmpI = 0;
                        tmpJ = 0L;
                    case 21:
                        v1o = ".tmp";
                        v1i = 0;
                        v1j = 0L;
                        v1d = 0.0;
                    case 22:
                        pc = 22;
                        tmpO = ((StringBuilder) v0o).append((String) v1o);
                        tmpI = 0;
                        tmpJ = 0L;
                    case 23:
                        pc = 23;
                        tmpO = ((StringBuilder) v0o).toString();
                        tmpI = 0;
                        tmpJ = 0L;
                    case 24:
                        v0o = tmpO;
                        v0i = 0;
                        v0j = 0L;
                        v0d = 0.0;
                    case 25:
                        pc = 25;
                        v1o = null;
                        v1i = 0;
                        v1j = 0L;
                        v1d = 0.0;
                    case 26:
                        pc = 26;
                        v1o = new StringBuilder();
                        v1i = 0;
                        v1j = 0L;
                        v1d = 0.0;
                    case 27:
                        pc = 27;
                        tmpO = Tools.getFile();
                        tmpI = 0;
                        tmpJ = 0L;
                    case 28:
                        v2o = tmpO;
                        v2i = 0;
                        v2j = 0L;
                        v2d = 0.0;
                    case 29:
                        pc = 29;
                        tmpO = ((StringBuilder) v1o).append(v2o);
                        tmpI = 0;
                        tmpJ = 0L;
                    case 30:
                        v2o = "/";
                        v2i = 0;
                        v2j = 0L;
                        v2d = 0.0;
                    case 31:
                        pc = 31;
                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                        tmpI = 0;
                        tmpJ = 0L;
                    case 32:
                        pc = 32;
                        tmpO = ((StringBuilder) v1o).append((String) v0o);
                        tmpI = 0;
                        tmpJ = 0L;
                    case 33:
                        pc = 33;
                        tmpO = ((StringBuilder) v1o).toString();
                        tmpI = 0;
                        tmpJ = 0L;
                    case 34:
                        v0o = tmpO;
                        v0i = 0;
                        v0j = 0L;
                        v0d = 0.0;
                    case 35:
                        pc = 35;
                        resultO = v0o;
                        resultI = 0;
                        resultJ = 0L;
                        resultD = 0.0;
                        return (String) resultO;
                    case 36:
                        pc = 36;
                        v1o = throwable;
                        v1i = 0;
                        v1j = 0L;
                        v1d = 0.0;
                    case 37:
                        pc = 37;
                        if (mon != null) {
                            mon.unlock();
                            mon = null;
                        }
                    case 38:
                        pc = 38;
                        throw (Throwable) v1o;
                    default:
                        throw new IllegalStateException("bad pc " + pc);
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

    private static final ConcurrentHashMap<Object, ReentrantLock> xm_v3_monitors = new ConcurrentHashMap<Object, ReentrantLock>();
    private static ReentrantLock xm_v3_monitor(Object key) {
        ReentrantLock value = xm_v3_monitors.get(key);
        if (value == null) {
            value = new ReentrantLock();
            ReentrantLock prev = xm_v3_monitors.putIfAbsent(key, value);
            if (prev != null) {
                value = prev;
            }
        }
        return value;
    }



    private static final Class<?>[] xm_v3_ctypes = {
        IOException.class
    };
    private static final int[] xm_v3_handlers = {
        0, 4, 9, 0, 4, 6, 6, -1, 6, 8, 9, 0, 11, 16, 36, -1, 37, 38, 36, -1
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

    private int getXmW3(Calendar calendar, boolean z) {
        xm_w3State st = new xm_w3State();
        st.v2o = this;
        st.v3o = calendar;
        st.v4i = (z ? 1 : 0);
        return xm_w3_run(st);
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

    private static int xm_w3_run(xm_w3State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        double tmpD = st.tmpD;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        double v0d = st.v0d;
        int v1i = st.v1i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        double v4d = st.v4d;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 6;
                    pc = 1;
                    tmpI = ((Calendar) v3o).get(v0i);
                    v0i = tmpI;
                    v1i = 7;
                    pc = 4;
                    tmpI = ((Calendar) v3o).get(v1i);
                    v3i = tmpI;
                    M10: {
                        if (v4i == 0 && v4o == null) {
                            break M10;
                        } else {
                            v3i = v3i + 5;
                            pc = 8;
                            v3i = v3i % v1i;
                            v3i = v3i + 1;
                            break M10;
                        }
                    }
                    if (v0i > v3i) {
                        v3i = v0i - v3i;
                        pc = 14;
                        v3i = v3i % v1i;
                        v3o = null;
                        v0i = v0i - v3i;
                        v4i = 0;
                        v0i = 1088421888;
                        pc = 18;
                        v4i = v4i / v0i;
                        v4d = 0.0;
                        v0d = v4d;
                        pc = 20;
                        tmpD = Math.ceil(v0d);
                        v0d = tmpD;
                        v4i = (int) v0d;
                        v0i = v4i + 0xffffffff;
                        M27: {
                            if (v3i == 0 && v3o == null) {
                                v4i = v0i;
                                break M27;
                            } else {
                                break M27;
                            }
                        }
                        resultI = v4i;
                        return resultI;
                    } else {
                        v3i = 0;
                        resultI = v3i;
                        return resultI;
                    }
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

    @Override
    public LuaValue call(LuaValue luaValue, LuaValue v13o) {
        xm_callState st = new xm_callState();
        st.v11o = this;
        st.v12o = luaValue;
        st.v13o = v13o;
        return xm_call_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_call_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_callState {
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
        Object v11o;
        int v12i;
        long v12j;
        Object v12o;
        double v12d;
        int v13i;
        long v13j;
        Object v13o;
        double v13d;
    }

    private static LuaValue xm_call_run(xm_callState st) {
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
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        Object v8o = st.v8o;
        Object v9o = st.v9o;
        Object v10o = st.v10o;
        Object v11o = st.v11o;
        Object v12o = st.v12o;
        Object v13o = st.v13o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0o = "clock";
                    v1o = "date";
                    v2o = "difftime";
                    v3o = "execute";
                    v4o = "exit";
                    v5o = "getenv";
                    v6o = "remove";
                    v7o = "rename";
                    v8o = "setlocale";
                    v9o = "time";
                    v10o = "tmpname";
                    pc = 11;
                    tmpO = new String[] {(String) v0o, (String) v1o, (String) v2o, (String) v3o, (String) v4o, (String) v5o, (String) v6o, (String) v7o, (String) v8o, (String) v9o, (String) v10o};
                    v12o = tmpO;
                    pc = 13;
                    tmpO = ((LuaValue) v13o).getThis12();
                    v0o = tmpO;
                    pc = 15;
                    ((OsLib) v11o).globals7 = (Globals) v0o;
                    pc = 17;
                    v0o = new LuaTable();
                    v1i = 0;
                    v1o = null;
                    L19: while (true) {
                        v2i = 11;
                        if (v1i >= v2i) {
                            v12o = "os";
                            pc = 41;
                            ((LuaValue) v13o).handleI2((String) v12o, (LuaValue) v0o);
                            v1o = "package";
                            pc = 43;
                            tmpO = ((LuaValue) v13o).getLuaValue29((String) v1o);
                            v2o = tmpO;
                            pc = 45;
                            tmpI = (((LuaValue) v2o).isL1()) ? 1 : 0;
                            v2i = tmpI;
                            v2o = null;
                            M54: {
                                if (v2i != 0 || v2o != null) {
                                    break M54;
                                } else {
                                    pc = 48;
                                    tmpO = ((LuaValue) v13o).getLuaValue29((String) v1o);
                                    v13o = tmpO;
                                    v1o = "loaded";
                                    pc = 51;
                                    tmpO = ((LuaValue) v13o).getLuaValue29((String) v1o);
                                    v13o = tmpO;
                                    pc = 53;
                                    ((LuaValue) v13o).handleI2((String) v12o, (LuaValue) v0o);
                                    break M54;
                                }
                            }
                            resultO = v0o;
                            return (LuaValue) resultO;
                        } else {
                            pc = 21;
                            v2o = ((OsLib) v11o).globals7;
                            pc = 22;
                            v2i = (((Globals) v2o).flag5 ? 1 : 0);
                            v2o = null;
                            M38: {
                                M34: {
                                    if (v2i != 0 || v2o != null) {
                                        break M34;
                                    } else {
                                        v2i = 3;
                                        v2o = null;
                                        if ((v1i == v2i && v1o == v2o)) {
                                            break M38;
                                        } else {
                                            v2i = 4;
                                            v2o = null;
                                            if ((v1i == v2i && v1o == v2o)) {
                                                break M38;
                                            } else {
                                                v2i = 6;
                                                v2o = null;
                                                if ((v1i == v2i && v1o == v2o)) {
                                                    break M38;
                                                } else {
                                                    v2i = 7;
                                                    v2o = null;
                                                    if ((v1i == v2i && v1o == v2o)) {
                                                        break M38;
                                                    } else {
                                                        v2i = 10;
                                                        v2o = null;
                                                        if ((v1i == v2i && v1o == v2o)) {
                                                            break M38;
                                                        } else {
                                                            break M34;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                pc = 34;
                                v2o = ((Object[]) v12o)[v1i];
                                pc = 36;
                                v3o = new OsLibFunc((OsLib) v11o, v1i, (String) v2o);
                                pc = 37;
                                ((LuaValue) v0o).handleI2((String) v2o, (LuaValue) v3o);
                                break M38;
                            }
                            v1i = v1i + 1;
                            v1o = null;
                            continue L19;
                        }
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_call_handler(pc, e);
                if (h < 0) {
                    xm_call_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_call_ctypes = {
    };
    private static final int[] xm_call_handlers = {
        
    };
    private static int xm_call_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_call_handlers.length; i += 4) {
            if (pc < xm_call_handlers[i] || pc >= xm_call_handlers[i + 1]) {
                continue;
            }
            int ti = xm_call_handlers[i + 3];
            if (ti < 0 || xm_call_ctypes[ti].isInstance(obj)) {
                return xm_call_handlers[i + 2];
            }
        }
        return -1;
    }

    public String getXmH3(String v14o, Calendar calendar) {
        xm_h3State st = new xm_h3State();
        st.v13o = this;
        st.v14o = v14o;
        st.v15o = calendar;
        return xm_h3_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_h3_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_h3State {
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
        Object v13o;
        int v14i;
        long v14j;
        Object v14o;
        double v14d;
        int v15i;
        Object v15o;
    }

    private static String xm_h3_run(xm_h3State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        int v9i = st.v9i;
        Object v9o = st.v9o;
        int v10i = st.v10i;
        Object v10o = st.v10o;
        int v11i = st.v11i;
        Object v11o = st.v11o;
        int v12i = st.v12i;
        Object v13o = st.v13o;
        Object v14o = st.v14o;
        Object v15o = st.v15o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((String) v14o).getBytes();
                    v14o = tmpO;
                    pc = 2;
                    v0i = Array.getLength(v14o);
                    pc = 4;
                    v1o = new LuaBuffer(v0i);
                    v2i = 0;
                    v3i = 0;
                    L7: while (true) {
                        if (v3i >= v0i) {
                            pc = 156;
                            tmpO = ((LuaBuffer) v1o).toJavaString();
                            v14o = tmpO;
                            resultO = v14o;
                            return (String) resultO;
                        } else {
                            v4i = v3i + 1;
                            pc = 9;
                            v5i = ((byte[]) v14o)[v3i];
                            v5o = null;
                            v6o = "\n";
                            v7i = 10;
                            v7o = null;
                            M154: {
                                if ((v5i == v7i && v5o == v7o)) {
                                    pc = 153;
                                    tmpO = ((LuaBuffer) v1o).appendString((String) v6o);
                                    break M154;
                                } else {
                                    v8i = 37;
                                    v8o = null;
                                    if ((v5i == v8i && v5o == v8o)) {
                                        M19: {
                                            if (v4i < v0i) {
                                                break M19;
                                            } else {
                                                pc = 18;
                                                tmpO = OsLib.getXmN3((byte[]) v14o, v3i, v4i);
                                                break M19;
                                            }
                                        }
                                        v5i = v3i + 2;
                                        pc = 20;
                                        v4i = ((byte[]) v14o)[v4i];
                                        v4o = null;
                                        v9i = 69;
                                        v9o = null;
                                        M42: {
                                            M25: {
                                                if ((v4i == v9i && v4o == v9o)) {
                                                    break M25;
                                                } else {
                                                    v10i = 79;
                                                    v10o = null;
                                                    if ((v4i != v10i || v4o != v10o)) {
                                                        break M42;
                                                    } else {
                                                        break M25;
                                                    }
                                                }
                                            }
                                            M27: {
                                                if (v5i < v0i) {
                                                    break M27;
                                                } else {
                                                    pc = 26;
                                                    tmpO = OsLib.getXmN3((byte[]) v14o, v3i, v5i);
                                                    break M27;
                                                }
                                            }
                                            M31: {
                                                if ((v4i != v9i || v4o != v9o)) {
                                                    v4o = "deHImMSuUVwwy";
                                                    break M31;
                                                } else {
                                                    v4o = "cCxXyY";
                                                    break M31;
                                                }
                                            }
                                            v9i = v3i + 3;
                                            pc = 32;
                                            v5i = ((byte[]) v14o)[v5i];
                                            v10i = v5i & 255;
                                            v10i = (char) v10i;
                                            pc = 35;
                                            tmpI = ((String) v4o).indexOf(v10i);
                                            v4i = tmpI;
                                            v4o = null;
                                            v10i = 0xffffffff;
                                            v10o = null;
                                            M40: {
                                                if ((v4i != v10i || v4o != v10o)) {
                                                    break M40;
                                                } else {
                                                    pc = 39;
                                                    tmpO = OsLib.getXmN3((byte[]) v14o, v3i, v9i);
                                                    break M40;
                                                }
                                            }
                                            v4i = v5i;
                                            v4o = null;
                                            v5i = v9i;
                                            break M42;
                                        }
                                        v9o = "%";
                                        v10i = 84;
                                        v11i = 112;
                                        v11o = null;
                                        v12i = 1;
                                        M132: {
                                            M131: {
                                                M130: {
                                                    if ((v4i == v8i && v4o == v8o)) {
                                                        break M130;
                                                    } else {
                                                        v8i = 77;
                                                        v8o = null;
                                                        if ((v4i == v8i && v4o == v8o)) {
                                                            break M132;
                                                        } else {
                                                            if ((v4i == v11i && v4o == v11o)) {
                                                                break M132;
                                                            } else {
                                                                v8i = 103;
                                                                v8o = null;
                                                                M73: {
                                                                    if ((v4i == v8i && v4o == v8o)) {
                                                                        pc = 121;
                                                                        tmpI = ((OsLib) v13o).getXmQ3((Calendar) v15o);
                                                                        v3i = tmpI;
                                                                        v3i = v3i + 10000;
                                                                        pc = 124;
                                                                        tmpO = String.valueOf(v3i);
                                                                        v3o = tmpO;
                                                                        v4i = 3;
                                                                        pc = 127;
                                                                        tmpO = ((String) v3o).substring(v4i);
                                                                        v3o = tmpO;
                                                                        break M73;
                                                                    } else {
                                                                        v8i = 104;
                                                                        v8o = null;
                                                                        if ((v4i == v8i && v4o == v8o)) {
                                                                            v4i = 98;
                                                                            v4o = null;
                                                                            break M132;
                                                                        } else {
                                                                            M100: {
                                                                                M99: {
                                                                                    switch (v4i) {
                                                                                        case 65: {
                                                                                            break M132;
                                                                                        }
                                                                                        case 66: {
                                                                                            break M132;
                                                                                        }
                                                                                        case 67: {
                                                                                            pc = 115;
                                                                                            tmpI = ((Calendar) v15o).get(v12i);
                                                                                            v3i = tmpI;
                                                                                            pc = 117;
                                                                                            v3i = v3i / 100;
                                                                                            break M99;
                                                                                        }
                                                                                        case 68: {
                                                                                            break M132;
                                                                                        }
                                                                                        default: {
                                                                                            switch (v4i) {
                                                                                                case 70: {
                                                                                                    break M132;
                                                                                                }
                                                                                                case 71: {
                                                                                                    pc = 111;
                                                                                                    tmpI = ((OsLib) v13o).getXmQ3((Calendar) v15o);
                                                                                                    v3i = tmpI;
                                                                                                    v3i = v3i + 10000;
                                                                                                    break M100;
                                                                                                }
                                                                                                case 72: {
                                                                                                    break M132;
                                                                                                }
                                                                                                case 73: {
                                                                                                    break M132;
                                                                                                }
                                                                                                default: {
                                                                                                    switch (v4i) {
                                                                                                        case 82: {
                                                                                                            break M132;
                                                                                                        }
                                                                                                        case 83: {
                                                                                                            break M132;
                                                                                                        }
                                                                                                        case 84: {
                                                                                                            break M132;
                                                                                                        }
                                                                                                        case 85: {
                                                                                                            pc = 108;
                                                                                                            tmpI = ((OsLib) v13o).getXmW3((Calendar) v15o, (v2i != 0));
                                                                                                            v3i = tmpI;
                                                                                                            break M99;
                                                                                                        }
                                                                                                        case 86: {
                                                                                                            pc = 105;
                                                                                                            tmpI = ((OsLib) v13o).getXmP3((Calendar) v15o);
                                                                                                            v3i = tmpI;
                                                                                                            break M99;
                                                                                                        }
                                                                                                        case 87: {
                                                                                                            pc = 97;
                                                                                                            tmpI = ((OsLib) v13o).getXmW3((Calendar) v15o, (v12i != 0));
                                                                                                            v3i = tmpI;
                                                                                                            break M99;
                                                                                                        }
                                                                                                        case 88: {
                                                                                                            v4i = 84;
                                                                                                            v4o = null;
                                                                                                            break M132;
                                                                                                        }
                                                                                                        case 89: {
                                                                                                            break M132;
                                                                                                        }
                                                                                                        case 90: {
                                                                                                            break M132;
                                                                                                        }
                                                                                                        default: {
                                                                                                            v8i = 5;
                                                                                                            M71: {
                                                                                                                switch (v4i) {
                                                                                                                    case 97: {
                                                                                                                        break M132;
                                                                                                                    }
                                                                                                                    case 98: {
                                                                                                                        break M132;
                                                                                                                    }
                                                                                                                    case 99: {
                                                                                                                        v3o = "%a %b %d %H:%M:%S %Y";
                                                                                                                        pc = 92;
                                                                                                                        tmpO = ((OsLib) v13o).getXmH3((String) v3o, (Calendar) v15o);
                                                                                                                        v3o = tmpO;
                                                                                                                        break M73;
                                                                                                                    }
                                                                                                                    case 100: {
                                                                                                                        break M132;
                                                                                                                    }
                                                                                                                    case 101: {
                                                                                                                        pc = 85;
                                                                                                                        tmpI = ((Calendar) v15o).get(v8i);
                                                                                                                        v3i = tmpI;
                                                                                                                        if (v3i >= v7i) {
                                                                                                                            break M71;
                                                                                                                        } else {
                                                                                                                            v4o = " ";
                                                                                                                            pc = 89;
                                                                                                                            tmpO = ((LuaBuffer) v1o).appendString((String) v4o);
                                                                                                                            break M71;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    default: {
                                                                                                                        switch (v4i) {
                                                                                                                            case 106: {
                                                                                                                                break M132;
                                                                                                                            }
                                                                                                                            case 107: {
                                                                                                                                break M132;
                                                                                                                            }
                                                                                                                            case 108: {
                                                                                                                                break M132;
                                                                                                                            }
                                                                                                                            case 109: {
                                                                                                                                break M132;
                                                                                                                            }
                                                                                                                            case 110: {
                                                                                                                                pc = 83;
                                                                                                                                tmpO = ((LuaBuffer) v1o).appendString((String) v6o);
                                                                                                                                break M131;
                                                                                                                            }
                                                                                                                            default: {
                                                                                                                                v6i = 7;
                                                                                                                                switch (v4i) {
                                                                                                                                    case 114: {
                                                                                                                                        break M132;
                                                                                                                                    }
                                                                                                                                    case 115: {
                                                                                                                                        break M132;
                                                                                                                                    }
                                                                                                                                    case 116: {
                                                                                                                                        v3o = "\t";
                                                                                                                                        break M73;
                                                                                                                                    }
                                                                                                                                    case 117: {
                                                                                                                                        pc = 75;
                                                                                                                                        tmpI = ((Calendar) v15o).get(v6i);
                                                                                                                                        v3i = tmpI;
                                                                                                                                        v3i = v3i + v8i;
                                                                                                                                        pc = 78;
                                                                                                                                        v3i = v3i % v6i;
                                                                                                                                        v3i = v3i + v12i;
                                                                                                                                        break M71;
                                                                                                                                    }
                                                                                                                                    default: {
                                                                                                                                        switch (v4i) {
                                                                                                                                            case 119: {
                                                                                                                                                pc = 67;
                                                                                                                                                tmpI = ((Calendar) v15o).get(v6i);
                                                                                                                                                v3i = tmpI;
                                                                                                                                                v3i = v3i + 6;
                                                                                                                                                pc = 70;
                                                                                                                                                v3i = v3i % v6i;
                                                                                                                                                break M71;
                                                                                                                                            }
                                                                                                                                            case 120: {
                                                                                                                                                v4i = 68;
                                                                                                                                                v4o = null;
                                                                                                                                                break M132;
                                                                                                                                            }
                                                                                                                                            case 121: {
                                                                                                                                                break M132;
                                                                                                                                            }
                                                                                                                                            case 122: {
                                                                                                                                                break M132;
                                                                                                                                            }
                                                                                                                                            default: {
                                                                                                                                                pc = 63;
                                                                                                                                                tmpO = OsLib.getXmN3((byte[]) v14o, v3i, v5i);
                                                                                                                                                break M130;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                            pc = 71;
                                                                                                            tmpO = String.valueOf(v3i);
                                                                                                            v3o = tmpO;
                                                                                                            break M73;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                v3i = v3i + 100;
                                                                                break M100;
                                                                            }
                                                                            pc = 100;
                                                                            tmpO = String.valueOf(v3i);
                                                                            v3o = tmpO;
                                                                            pc = 102;
                                                                            tmpO = ((String) v3o).substring(v12i);
                                                                            v3o = tmpO;
                                                                            break M73;
                                                                        }
                                                                    }
                                                                }
                                                                pc = 73;
                                                                tmpO = ((LuaBuffer) v1o).appendString((String) v3o);
                                                                break M131;
                                                            }
                                                        }
                                                    }
                                                }
                                                pc = 130;
                                                tmpO = ((LuaBuffer) v1o).appendString((String) v9o);
                                                break M131;
                                            }
                                            v4i = 0;
                                            v4o = null;
                                            break M132;
                                        }
                                        M151: {
                                            if (v4i == 0 && v4o == null) {
                                                break M151;
                                            } else {
                                                pc = 133;
                                                v3o = Locale.US;
                                                pc = 135;
                                                v6o = new StringBuilder();
                                                pc = 136;
                                                tmpO = ((StringBuilder) v6o).append((String) v9o);
                                                M140: {
                                                    if ((v4i != v11i || v4o != v11o)) {
                                                        v10i = 116;
                                                        break M140;
                                                    } else {
                                                        break M140;
                                                    }
                                                }
                                                pc = 140;
                                                tmpO = ((StringBuilder) v6o).append((char) v10i);
                                                v4i = v4i & 255;
                                                v4i = (char) v4i;
                                                pc = 143;
                                                tmpO = ((StringBuilder) v6o).append((char) v4i);
                                                pc = 144;
                                                tmpO = ((StringBuilder) v6o).toString();
                                                v4o = tmpO;
                                                pc = 146;
                                                v6o = new Object[v12i];
                                                pc = 147;
                                                ((Object[]) v6o)[v2i] = v15o;
                                                pc = 148;
                                                tmpO = String.format((Locale) v3o, (String) v4o, (Object[]) v6o);
                                                v3o = tmpO;
                                                pc = 150;
                                                tmpO = ((LuaBuffer) v1o).appendString((String) v3o);
                                                break M151;
                                            }
                                        }
                                        v3i = v5i;
                                        continue L7;
                                    } else {
                                        pc = 15;
                                        tmpO = ((LuaBuffer) v1o).appendByte((byte) v5i);
                                        break M154;
                                    }
                                }
                            }
                            v3i = v4i;
                            continue L7;
                        }
                    }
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

    void handleXmL3(LuaTable luaTable, Calendar calendar) {
        xm_l3State st = new xm_l3State();
        st.v3o = this;
        st.v4o = luaTable;
        st.v5o = calendar;
        xm_l3_run(st);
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
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        Object v3o;
        Object v4o;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static void xm_l3_run(xm_l3State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        long v1j = st.v1j;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 1;
                    pc = 1;
                    tmpI = ((Calendar) v5o).get(v0i);
                    v1i = tmpI;
                    v1j = v1i;
                    pc = 4;
                    tmpO = LuaValue.getLuaLong(v1j);
                    v1o = tmpO;
                    v2o = "year";
                    pc = 7;
                    ((LuaValue) v4o).handleI2((String) v2o, (LuaValue) v1o);
                    v1i = 2;
                    pc = 9;
                    tmpI = ((Calendar) v5o).get(v1i);
                    v1i = tmpI;
                    v1i = v1i + v0i;
                    v0j = v1i;
                    pc = 13;
                    tmpO = LuaValue.getLuaLong(v0j);
                    v0o = tmpO;
                    v1o = "month";
                    pc = 16;
                    ((LuaValue) v4o).handleI2((String) v1o, (LuaValue) v0o);
                    v0i = 5;
                    pc = 18;
                    tmpI = ((Calendar) v5o).get(v0i);
                    v0i = tmpI;
                    v0j = v0i;
                    pc = 21;
                    tmpO = LuaValue.getLuaLong(v0j);
                    v0o = tmpO;
                    v1o = "day";
                    pc = 24;
                    ((LuaValue) v4o).handleI2((String) v1o, (LuaValue) v0o);
                    v0i = 11;
                    pc = 26;
                    tmpI = ((Calendar) v5o).get(v0i);
                    v0i = tmpI;
                    v0j = v0i;
                    pc = 29;
                    tmpO = LuaValue.getLuaLong(v0j);
                    v0o = tmpO;
                    v1o = "hour";
                    pc = 32;
                    ((LuaValue) v4o).handleI2((String) v1o, (LuaValue) v0o);
                    v0i = 12;
                    pc = 34;
                    tmpI = ((Calendar) v5o).get(v0i);
                    v0i = tmpI;
                    v0j = v0i;
                    pc = 37;
                    tmpO = LuaValue.getLuaLong(v0j);
                    v0o = tmpO;
                    v1o = "min";
                    pc = 40;
                    ((LuaValue) v4o).handleI2((String) v1o, (LuaValue) v0o);
                    v0i = 13;
                    pc = 42;
                    tmpI = ((Calendar) v5o).get(v0i);
                    v0i = tmpI;
                    v0j = v0i;
                    pc = 45;
                    tmpO = LuaValue.getLuaLong(v0j);
                    v0o = tmpO;
                    v1o = "sec";
                    pc = 48;
                    ((LuaValue) v4o).handleI2((String) v1o, (LuaValue) v0o);
                    v0i = 7;
                    pc = 50;
                    tmpI = ((Calendar) v5o).get(v0i);
                    v0i = tmpI;
                    v0j = v0i;
                    pc = 53;
                    tmpO = LuaValue.getLuaLong(v0j);
                    v0o = tmpO;
                    v1o = "wday";
                    pc = 56;
                    ((LuaValue) v4o).handleI2((String) v1o, (LuaValue) v0o);
                    v0i = 6;
                    pc = 58;
                    tmpI = ((Calendar) v5o).get(v0i);
                    v0i = tmpI;
                    v0j = v0i;
                    pc = 61;
                    tmpO = LuaValue.getLuaLong(v0j);
                    v0o = tmpO;
                    v1o = "yday";
                    pc = 64;
                    ((LuaValue) v4o).handleI2((String) v1o, (LuaValue) v0o);
                    pc = 65;
                    tmpO = ((Calendar) v5o).getTimeZone();
                    v0o = tmpO;
                    pc = 67;
                    tmpO = ((Calendar) v5o).getTime();
                    v5o = tmpO;
                    pc = 69;
                    tmpI = (((TimeZone) v0o).inDaylightTime((Date) v5o)) ? 1 : 0;
                    v5i = tmpI;
                    pc = 71;
                    tmpO = LuaValue.getLuaBoolean((v5i != 0));
                    v5o = tmpO;
                    v0o = "isdst";
                    pc = 74;
                    ((LuaValue) v4o).handleI2((String) v0o, (LuaValue) v5o);
                    return;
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

    protected void handleXmR3(String v5o) throws IOException {
        xm_r3State st = new xm_r3State();
        st.v4o = this;
        st.v5o = v5o;
        xm_r3_run(st);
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
        Object v4o;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private static void xm_r3_run(xm_r3State st) {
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
                    v0o = ((OsLib) v4o).globals7;
                    pc = 1;
                    tmpO = ((Globals) v0o).getCharAt2((String) v5o);
                    v0o = tmpO;
                    pc = 3;
                    tmpI = (((File) v0o).exists()) ? 1 : 0;
                    v1i = tmpI;
                    v1o = null;
                    v2o = "'";
                    if (v1i == 0 && v1o == null) {
                        pc = 24;
                        v1o = new StringBuilder();
                        v3o = "No such file or directory: '";
                        pc = 26;
                        tmpO = ((StringBuilder) v1o).append((String) v3o);
                        pc = 27;
                        tmpO = ((StringBuilder) v1o).append((String) v5o);
                        pc = 28;
                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                        pc = 29;
                        tmpO = ((StringBuilder) v1o).toString();
                        v5o = tmpO;
                        pc = 31;
                        v0o = new IOException((String) v5o);
                        pc = 32;
                        throw (Throwable) v0o;
                    } else {
                        pc = 7;
                        tmpI = (((File) v0o).delete()) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        if (v0i == 0 && v0o == null) {
                            pc = 13;
                            v1o = new StringBuilder();
                            v3o = "Failed to delete: '";
                            pc = 15;
                            tmpO = ((StringBuilder) v1o).append((String) v3o);
                            pc = 16;
                            tmpO = ((StringBuilder) v1o).append((String) v5o);
                            pc = 17;
                            tmpO = ((StringBuilder) v1o).append((String) v2o);
                            pc = 18;
                            tmpO = ((StringBuilder) v1o).toString();
                            v5o = tmpO;
                            pc = 20;
                            v0o = new IOException((String) v5o);
                            pc = 21;
                            throw (Throwable) v0o;
                        } else {
                            return;
                        }
                    }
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

    /* ------------------------------------------------------------- *
     *  .method protected s3(Ljava/lang/String;Ljava/lang/String;)V
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    protected void handleXmS3(String v5o, String v6o) throws IOException {
        xm_s3State st = new xm_s3State();
        st.v4o = this;
        st.v5o = v5o;
        st.v6o = v6o;
        xm_s3_run(st);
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
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private static void xm_s3_run(xm_s3State st) {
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
        Object v6o = st.v6o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((OsLib) v4o).globals7;
                    pc = 1;
                    tmpO = ((Globals) v0o).getCharAt2((String) v5o);
                    v0o = tmpO;
                    pc = 3;
                    tmpI = (((File) v0o).exists()) ? 1 : 0;
                    v1i = tmpI;
                    v1o = null;
                    v2o = "'";
                    if (v1i == 0 && v1o == null) {
                        pc = 30;
                        v0o = new StringBuilder();
                        v1o = "No such file or directory: '";
                        pc = 32;
                        tmpO = ((StringBuilder) v0o).append((String) v1o);
                        pc = 33;
                        tmpO = ((StringBuilder) v0o).append((String) v5o);
                        pc = 34;
                        tmpO = ((StringBuilder) v0o).append((String) v2o);
                        pc = 35;
                        tmpO = ((StringBuilder) v0o).toString();
                        v5o = tmpO;
                        pc = 37;
                        v6o = new IOException((String) v5o);
                        pc = 38;
                        throw (Throwable) v6o;
                    } else {
                        pc = 7;
                        v1o = ((OsLib) v4o).globals7;
                        pc = 8;
                        tmpO = ((Globals) v1o).getCharAt2((String) v6o);
                        v1o = tmpO;
                        pc = 10;
                        tmpI = (((File) v0o).renameTo((File) v1o)) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        if (v0i == 0 && v0o == null) {
                            pc = 16;
                            v1o = new StringBuilder();
                            v3o = "Failed to rename '";
                            pc = 18;
                            tmpO = ((StringBuilder) v1o).append((String) v3o);
                            pc = 19;
                            tmpO = ((StringBuilder) v1o).append((String) v5o);
                            v5o = "' to '";
                            pc = 21;
                            tmpO = ((StringBuilder) v1o).append((String) v5o);
                            pc = 22;
                            tmpO = ((StringBuilder) v1o).append((String) v6o);
                            pc = 23;
                            tmpO = ((StringBuilder) v1o).append((String) v2o);
                            pc = 24;
                            tmpO = ((StringBuilder) v1o).toString();
                            v5o = tmpO;
                            pc = 26;
                            v0o = new IOException((String) v5o);
                            pc = 27;
                            throw (Throwable) v0o;
                        } else {
                            return;
                        }
                    }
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

    static class OsLibFunc extends VarArgFunction {
        final OsLib osLib2;

        public OsLibFunc(OsLib library, int opcode, String name) {
            this.osLib2 = library;
            this.intValue18 = opcode;
            this.text11 = name;
        }

        @Override
        public Varargs invoke(Varargs args) {
            try {
                switch (this.intValue18) {
                    case 0:
                        return LuaValue.getLuaNumber2(this.osLib2.getXmG3());
                    case 1:
                        String format = args.getZ3(1, "%c");
                        long time = args.isR(2) ? args.getI0(2) : this.osLib2.getXmU3(null);
                        if (time == -1) {
                            time = this.osLib2.getXmU3(null);
                        }
                        if (time > 9223372036854775L || time < -9223372036854775L) {
                            throw new LuaValueException("time result cannot be represented in this installation");
                        }
                        Calendar calendar = Calendar.getInstance(format.startsWith("!") ? TimeZone.getTimeZone("UTC") : TimeZone.getDefault());
                        calendar.setTimeInMillis(time * 1000);
                        if (format.startsWith("!")) {
                            format = format.substring(1);
                        }
                        if (!format.equals("*t")) {
                            return LuaValue.getLuaString11(this.osLib2.getXmH3(format, calendar));
                        }
                        LuaTable dateTable = LuaValue.getLuaTable6();
                        this.osLib2.handleXmL3(dateTable, calendar);
                        return dateTable;
                    case 2:
                        return LuaValue.getLuaNumber2(this.osLib2.getXmI3(args.getB2(1), args.getB2(2)));
                    case 3:
                        return this.osLib2.getXmJ3(args.getZ3(1, null));
                    case 4:
                        this.osLib2.handleXmK3(args.getY3(1, 0));
                        return LuaValue.LUA_VALUE6;
                    case 5:
                        String value = this.osLib2.getXmM3(args.getE(1));
                        return value != null ? LuaValue.getLuaString11(value) : LuaValue.LUA_VALUE5;
                    case 6:
                        this.osLib2.handleXmR3(args.getE(1));
                        return LuaValue.LUA_BOOLEAN;
                    case 7:
                        this.osLib2.handleXmS3(args.getE(1), args.getE(2));
                        return LuaValue.LUA_BOOLEAN;
                    case 8:
                        String locale = this.osLib2.getXmT3(args.getZ3(1, null), args.getZ3(2, "all"));
                        return locale != null ? LuaValue.getLuaString11(locale) : LuaValue.LUA_VALUE5;
                    case 9:
                        return LuaValue.getLuaLong(this.osLib2.getXmU3(args.getLuaTable10(1, null)));
                    case 10:
                        return LuaValue.getLuaString11(this.osLib2.getXmV3());
                    default:
                        return LuaValue.LUA_VALUE6;
                }
            } catch (IOException e) {
                return LuaValue.getVarargs22(LuaValue.LUA_VALUE5, LuaValue.getLuaString11(e.getMessage()), LuaValue.getLuaLong(this.intValue18));
            }
        }
    }

}

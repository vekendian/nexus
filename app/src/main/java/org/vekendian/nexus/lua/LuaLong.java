package org.vekendian.nexus.lua;

public class LuaLong extends LuaNumber {
    public static final LuaLong LUA_LONG = new LuaLong(Long.MAX_VALUE);
    public static final LuaLong LUA_LONG2 = new LuaLong(Long.MIN_VALUE);
    private static final LuaLong[] LUA_LONG_ARRAY = new LuaLong[512];
    private static final LuaString[] LUA_STRING_ARRAY2 = new LuaString[512];
    private static final String[] STRING_ARRAY4 = new String[512];
    public final long longValue6;

    LuaLong(long value) {
        this.longValue6 = value;
    }

    public static LuaLong getXmI2(long v4j) {
        xm_I2State st = new xm_I2State();
        st.v4j = v4j;
        return xm_I2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_I2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_I2State {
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
    }

    private static LuaLong xm_I2_run(xm_I2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        long v1j = st.v1j;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        long v4j = st.v4j;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0j = 255L;
                    v2i = Long.compare(v4j, v0j);
                    M16: {
                        if (v2i > 0) {
                            break M16;
                        } else {
                            v0j = 0xffffffffffffff00L;
                            v2i = Long.compare(v4j, v0j);
                            if (v2i < 0) {
                                break M16;
                            } else {
                                pc = 6;
                                v0o = LuaLong.LUA_LONG_ARRAY;
                                v1j = 256L;
                                v1j = v1j + v4j;
                                v2i = (int) v1j;
                                pc = 10;
                                v1o = ((Object[]) v0o)[v2i];
                                v1i = 0;
                                M15: {
                                    if ((v1o != null || v1i != 0)) {
                                        break M15;
                                    } else {
                                        pc = 13;
                                        v1o = new LuaLong(v4j);
                                        pc = 14;
                                        ((Object[]) v0o)[v2i] = v1o;
                                        break M15;
                                    }
                                }
                                resultO = v1o;
                                return (LuaLong) resultO;
                            }
                        }
                    }
                    v0j = 9223372036854775807L;
                    v2i = Long.compare(v4j, v0j);
                    v2o = null;
                    if (v2i != 0 || v2o != null) {
                        v0j = 0x8000000000000000L;
                        v2i = Long.compare(v4j, v0j);
                        v2o = null;
                        if (v2i != 0 || v2o != null) {
                            pc = 27;
                            v0o = new LuaLong(v4j);
                            resultO = v0o;
                            return (LuaLong) resultO;
                        } else {
                            pc = 24;
                            v4o = LuaLong.LUA_LONG2;
                            resultO = v4o;
                            return (LuaLong) resultO;
                        }
                    } else {
                        pc = 19;
                        v4o = LuaLong.LUA_LONG;
                        resultO = v4o;
                        return (LuaLong) resultO;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_I2_handler(pc, e);
                if (h < 0) {
                    xm_I2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_I2_ctypes = {
    };
    private static final int[] xm_I2_handlers = {
        
    };
    private static int xm_I2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_I2_handlers.length; i += 4) {
            if (pc < xm_I2_handlers[i] || pc >= xm_I2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_I2_handlers[i + 3];
            if (ti < 0 || xm_I2_ctypes[ti].isInstance(obj)) {
                return xm_I2_handlers[i + 2];
            }
        }
        return -1;
    }

    public static long getXmS2(long v9j, long v11j) {
        xm_S2State st = new xm_S2State();
        st.v9j = v9j;
        st.v11j = v11j;
        return xm_S2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_S2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_S2State {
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
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
        int v11i;
        long v11j;
        Object v11o;
        double v11d;
    }

    private static long xm_S2_run(xm_S2State st) {
        int pc = st.intValue;
        long resultJ = st.resultJ;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        long v2j = st.v2j;
        Object v2o = st.v2o;
        long v4j = st.v4j;
        int v6i = st.v6i;
        long v9j = st.v9j;
        Object v9o = st.v9o;
        long v11j = st.v11j;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0j = 0L;
                    v2i = Long.compare(v11j, v0j);
                    v2o = null;
                    if (v2i == 0 && v2o == null) {
                        pc = 15;
                        v1o = new StringBuilder();
                        v2o = "attempt to divide by zero (as '";
                        pc = 17;
                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                        pc = 18;
                        tmpO = ((StringBuilder) v1o).append(v9j);
                        v9o = " // ";
                        pc = 20;
                        tmpO = ((StringBuilder) v1o).append((String) v9o);
                        pc = 21;
                        tmpO = ((StringBuilder) v1o).append(v11j);
                        v9o = "')";
                        pc = 23;
                        tmpO = ((StringBuilder) v1o).append((String) v9o);
                        pc = 24;
                        tmpO = ((StringBuilder) v1o).toString();
                        v9o = tmpO;
                        pc = 26;
                        v0o = new LuaValueException((String) v9o);
                        pc = 27;
                        throw (Throwable) v0o;
                    } else {
                        pc = 3;
                        v2j = v9j / v11j;
                        v4j = v9j ^ v11j;
                        v6i = Long.compare(v4j, v0j);
                        M12: {
                            if (v6i >= 0) {
                                break M12;
                            } else {
                                v11j = v11j * v2j;
                                v0i = Long.compare(v11j, v9j);
                                v0o = null;
                                if (v0i == 0 && v0o == null) {
                                    break M12;
                                } else {
                                    v9j = 1L;
                                    v2j = v2j - v9j;
                                    break M12;
                                }
                            }
                        }
                        resultJ = v2j;
                        return resultJ;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_S2_handler(pc, e);
                if (h < 0) {
                    xm_S2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_S2_ctypes = {
    };
    private static final int[] xm_S2_handlers = {
        
    };
    private static int xm_S2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_S2_handlers.length; i += 4) {
            if (pc < xm_S2_handlers[i] || pc >= xm_S2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_S2_handlers[i + 3];
            if (ti < 0 || xm_S2_ctypes[ti].isInstance(obj)) {
                return xm_S2_handlers[i + 2];
            }
        }
        return -1;
    }

    private LuaString getXmT2() {
        xm_T2State st = new xm_T2State();
        st.v7o = this;
        return xm_T2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_T2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_T2State {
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
    }

    private static LuaString xm_T2_run(xm_T2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        long v2j = st.v2j;
        Object v2o = st.v2o;
        long v3j = st.v3j;
        int v4i = st.v4i;
        int v5i = st.v5i;
        long v5j = st.v5j;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v7o).longValue6;
                    v2j = 255L;
                    v4i = Long.compare(v0j, v2j);
                    M21: {
                        if (v4i > 0) {
                            break M21;
                        } else {
                            v2j = 0xffffffffffffff00L;
                            v4i = Long.compare(v0j, v2j);
                            if (v4i < 0) {
                                break M21;
                            } else {
                                pc = 7;
                                v2o = LuaLong.LUA_STRING_ARRAY2;
                                v3j = 256L;
                                v5j = v0j + v3j;
                                v6i = (int) v5j;
                                pc = 11;
                                v5o = ((Object[]) v2o)[v6i];
                                v5i = 0;
                                M20: {
                                    if ((v5o != null || v5i != 0)) {
                                        break M20;
                                    } else {
                                        v0j = v0j + v3j;
                                        v1i = (int) v0j;
                                        pc = 15;
                                        tmpO = ((LuaLong) v7o).getXmU2();
                                        v0o = tmpO;
                                        pc = 17;
                                        tmpO = LuaString.getBytes((String) v0o);
                                        v5o = tmpO;
                                        pc = 19;
                                        ((Object[]) v2o)[v1i] = v5o;
                                        break M20;
                                    }
                                }
                                resultO = v5o;
                                return (LuaString) resultO;
                            }
                        }
                    }
                    pc = 21;
                    tmpO = ((LuaLong) v7o).getXmU2();
                    v0o = tmpO;
                    pc = 23;
                    tmpO = LuaString.getBytes((String) v0o);
                    v0o = tmpO;
                    resultO = v0o;
                    return (LuaString) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_T2_handler(pc, e);
                if (h < 0) {
                    xm_T2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_T2_ctypes = {
    };
    private static final int[] xm_T2_handlers = {
        
    };
    private static int xm_T2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_T2_handlers.length; i += 4) {
            if (pc < xm_T2_handlers[i] || pc >= xm_T2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_T2_handlers[i + 3];
            if (ti < 0 || xm_T2_ctypes[ti].isInstance(obj)) {
                return xm_T2_handlers[i + 2];
            }
        }
        return -1;
    }

    private String getXmU2() {
        xm_U2State st = new xm_U2State();
        st.v7o = this;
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
    }

    private static String xm_U2_run(xm_U2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        long v2j = st.v2j;
        Object v2o = st.v2o;
        long v3j = st.v3j;
        int v4i = st.v4i;
        int v5i = st.v5i;
        long v5j = st.v5j;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v7o).longValue6;
                    v2j = 255L;
                    v4i = Long.compare(v0j, v2j);
                    M19: {
                        if (v4i > 0) {
                            break M19;
                        } else {
                            v2j = 0xffffffffffffff00L;
                            v4i = Long.compare(v0j, v2j);
                            if (v4i < 0) {
                                break M19;
                            } else {
                                pc = 7;
                                v2o = LuaLong.STRING_ARRAY4;
                                v3j = 256L;
                                v5j = v0j + v3j;
                                v6i = (int) v5j;
                                pc = 11;
                                v5o = ((Object[]) v2o)[v6i];
                                v5i = 0;
                                M18: {
                                    if ((v5o != null || v5i != 0)) {
                                        break M18;
                                    } else {
                                        v3j = v3j + v0j;
                                        v4i = (int) v3j;
                                        pc = 15;
                                        tmpO = Long.toString(v0j);
                                        v5o = tmpO;
                                        pc = 17;
                                        ((Object[]) v2o)[v4i] = v5o;
                                        break M18;
                                    }
                                }
                                resultO = v5o;
                                return (String) resultO;
                            }
                        }
                    }
                    pc = 19;
                    tmpO = Long.toString(v0j);
                    v0o = tmpO;
                    resultO = v0o;
                    return (String) resultO;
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

    public static int getXmV2(long v3j) {
        xm_V2State st = new xm_V2State();
        st.v3j = v3j;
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
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
    }

    private static int xm_V2_run(xm_V2State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        long v3j = st.v3j;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 32;
                    v0j = v3j >>> v0i;
                    v3j = v3j ^ v0j;
                    v4i = (int) v3j;
                    resultI = v4i;
                    return resultI;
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

    public static long getXmW2(long v6j, long v8j) {
        xm_W2State st = new xm_W2State();
        st.v6j = v6j;
        st.v8j = v8j;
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
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        long v8j;
    }

    private static long xm_W2_run(xm_W2State st) {
        int pc = st.intValue;
        long resultJ = st.resultJ;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        long v6j = st.v6j;
        Object v6o = st.v6o;
        long v8j = st.v8j;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0j = 0L;
                    v2i = Long.compare(v8j, v0j);
                    v2o = null;
                    if (v2i == 0 && v2o == null) {
                        pc = 20;
                        v1o = new StringBuilder();
                        v2o = "attempt to perform 'n%0' (as '";
                        pc = 22;
                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                        pc = 23;
                        tmpO = ((StringBuilder) v1o).append(v6j);
                        v6o = " % ";
                        pc = 25;
                        tmpO = ((StringBuilder) v1o).append((String) v6o);
                        pc = 26;
                        tmpO = ((StringBuilder) v1o).append(v8j);
                        v6o = "')";
                        pc = 28;
                        tmpO = ((StringBuilder) v1o).append((String) v6o);
                        pc = 29;
                        tmpO = ((StringBuilder) v1o).toString();
                        v6o = tmpO;
                        pc = 31;
                        v0o = new LuaValueException((String) v6o);
                        pc = 32;
                        throw (Throwable) v0o;
                    } else {
                        pc = 3;
                        v6j = v6j % v8j;
                        v3i = Long.compare(v6j, v0j);
                        v3o = null;
                        M17: {
                            if (v3i == 0 && v3o == null) {
                                break M17;
                            } else {
                                v0i = 0;
                                M12: {
                                    if (v3i >= 0) {
                                        v3i = 0;
                                        break M12;
                                    } else {
                                        v3i = 1;
                                        break M12;
                                    }
                                }
                                M14: {
                                    if (v2i >= 0) {
                                        break M14;
                                    } else {
                                        v0i = 1;
                                        break M14;
                                    }
                                }
                                v0i = v0i ^ v3i;
                                v0o = null;
                                if (v0i == 0 && v0o == null) {
                                    break M17;
                                } else {
                                    v6j = v6j + v8j;
                                    break M17;
                                }
                            }
                        }
                        resultJ = v6j;
                        return resultJ;
                    }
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

    public static LuaValue getXmX2(long v5j, long v7j) {
        xm_X2State st = new xm_X2State();
        st.v5j = v5j;
        st.v7j = v7j;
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
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private static LuaValue xm_X2_run(xm_X2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        int v2i = st.v2i;
        long v5j = st.v5j;
        Object v5o = st.v5o;
        long v7j = st.v7j;
        int v8i = st.v8i;
        long v8j = st.v8j;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0j = 0L;
                    v2i = Long.compare(v7j, v0j);
                    if (v2i >= 0) {
                        v0j = 63L;
                        v2i = Long.compare(v7j, v0j);
                        if (v2i <= 0) {
                            v8i = (int) v7j;
                            v8j = 0L;
                            v5j = v5j << (int) (v8i | v8j);
                            pc = 14;
                            tmpO = LuaLong.getXmI2(v5j);
                            v5o = tmpO;
                            resultO = v5o;
                            return (LuaValue) resultO;
                        } else {
                            pc = 10;
                            v5o = LuaValue.LUA_NUMBER;
                            resultO = v5o;
                            return (LuaValue) resultO;
                        }
                    } else {
                        v7j = -v7j;
                        pc = 4;
                        tmpO = LuaLong.getXmY2(v5j, v7j);
                        v5o = tmpO;
                        resultO = v5o;
                        return (LuaValue) resultO;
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

    public static LuaValue getXmY2(long v5j, long v7j) {
        xm_Y2State st = new xm_Y2State();
        st.v5j = v5j;
        st.v7j = v7j;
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
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private static LuaValue xm_Y2_run(xm_Y2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        int v2i = st.v2i;
        long v5j = st.v5j;
        Object v5o = st.v5o;
        long v7j = st.v7j;
        int v8i = st.v8i;
        long v8j = st.v8j;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0j = 0L;
                    v2i = Long.compare(v7j, v0j);
                    if (v2i >= 0) {
                        v0j = 63L;
                        v2i = Long.compare(v7j, v0j);
                        if (v2i <= 0) {
                            v8i = (int) v7j;
                            v8j = 0L;
                            v5j = v5j >>> (int) (v8i | v8j);
                            pc = 14;
                            tmpO = LuaLong.getXmI2(v5j);
                            v5o = tmpO;
                            resultO = v5o;
                            return (LuaValue) resultO;
                        } else {
                            pc = 10;
                            v5o = LuaValue.LUA_NUMBER;
                            resultO = v5o;
                            return (LuaValue) resultO;
                        }
                    } else {
                        v7j = -v7j;
                        pc = 4;
                        tmpO = LuaLong.getXmX2(v5j, v7j);
                        v5o = tmpO;
                        resultO = v5o;
                        return (LuaValue) resultO;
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

    @Override
    public int getXmA0() {
        xm_A0State st = new xm_A0State();
        st.v2o = this;
        return xm_A0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_A0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_A0State {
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

    private static int xm_A0_run(xm_A0State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    v1i = (int) v0j;
                    resultI = v1i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_A0_handler(pc, e);
                if (h < 0) {
                    xm_A0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_A0_ctypes = {
    };
    private static final int[] xm_A0_handlers = {
        
    };
    private static int xm_A0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_A0_handlers.length; i += 4) {
            if (pc < xm_A0_handlers[i] || pc >= xm_A0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_A0_handlers[i + 3];
            if (ti < 0 || xm_A0_ctypes[ti].isInstance(obj)) {
                return xm_A0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getCall6() {
        xm_A1State st = new xm_A1State();
        st.v2o = this;
        return xm_A1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_A1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_A1State {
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
    }

    private static LuaValue xm_A1_run(xm_A1State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    v0j = -v0j;
                    pc = 2;
                    tmpO = LuaLong.getXmI2(v0j);
                    v0o = tmpO;
                    resultO = v0o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_A1_handler(pc, e);
                if (h < 0) {
                    xm_A1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_A1_ctypes = {
    };
    private static final int[] xm_A1_handlers = {
        
    };
    private static int xm_A1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_A1_handlers.length; i += 4) {
            if (pc < xm_A1_handlers[i] || pc >= xm_A1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_A1_handlers[i + 3];
            if (ti < 0 || xm_A1_ctypes[ti].isInstance(obj)) {
                return xm_A1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public String getXmB0() {
        xm_B0State st = new xm_B0State();
        st.v2o = this;
        return xm_B0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_B0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_B0State {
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
    }

    private static String xm_B0_run(xm_B0State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    pc = 1;
                    tmpO = String.valueOf(v0j);
                    v0o = tmpO;
                    resultO = v0o;
                    return (String) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_B0_handler(pc, e);
                if (h < 0) {
                    xm_B0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_B0_ctypes = {
    };
    private static final int[] xm_B0_handlers = {
        
    };
    private static int xm_B0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_B0_handlers.length; i += 4) {
            if (pc < xm_B0_handlers[i] || pc >= xm_B0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_B0_handlers[i + 3];
            if (ti < 0 || xm_B0_ctypes[ti].isInstance(obj)) {
                return xm_B0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getThis4() {
        xm_B2State st = new xm_B2State();
        st.v1o = this;
        return xm_B2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_B2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_B2State {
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

    private static LuaValue xm_B2_run(xm_B2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaLong) v1o).getXmT2();
                    v0o = tmpO;
                    resultO = v0o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_B2_handler(pc, e);
                if (h < 0) {
                    xm_B2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_B2_ctypes = {
    };
    private static final int[] xm_B2_handlers = {
        
    };
    private static int xm_B2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_B2_handlers.length; i += 4) {
            if (pc < xm_B2_handlers[i] || pc >= xm_B2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_B2_handlers[i + 3];
            if (ti < 0 || xm_B2_ctypes[ti].isInstance(obj)) {
                return xm_B2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public long getXmC0() {
        xm_C0State st = new xm_C0State();
        st.v2o = this;
        return xm_C0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_C0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_C0State {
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
    }

    private static long xm_C0_run(xm_C0State st) {
        int pc = st.intValue;
        long resultJ = st.resultJ;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    resultJ = v0j;
                    return resultJ;
                }
            }
            } catch (Throwable e) {
                int h = xm_C0_handler(pc, e);
                if (h < 0) {
                    xm_C0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_C0_ctypes = {
    };
    private static final int[] xm_C0_handlers = {
        
    };
    private static int xm_C0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_C0_handlers.length; i += 4) {
            if (pc < xm_C0_handlers[i] || pc >= xm_C0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_C0_handlers[i + 3];
            if (ti < 0 || xm_C0_ctypes[ti].isInstance(obj)) {
                return xm_C0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public double getXmF1(double v2d) {
        xm_F1State st = new xm_F1State();
        st.v1o = this;
        st.v2d = v2d;
        return xm_F1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_F1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_F1State {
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
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static double xm_F1_run(xm_F1State st) {
        int pc = st.intValue;
        double resultD = st.resultD;
        Throwable throwable = st.throwable;
        Object v1o = st.v1o;
        long v2j = st.v2j;
        double v2d = st.v2d;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v2j = ((LuaLong) v1o).longValue6;
                    v2d = (double) v2j;
                    resultD = v2d;
                    return resultD;
                }
            }
            } catch (Throwable e) {
                int h = xm_F1_handler(pc, e);
                if (h < 0) {
                    xm_F1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_F1_ctypes = {
    };
    private static final int[] xm_F1_handlers = {
        
    };
    private static int xm_F1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_F1_handlers.length; i += 4) {
            if (pc < xm_F1_handlers[i] || pc >= xm_F1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_F1_handlers[i + 3];
            if (ti < 0 || xm_F1_ctypes[ti].isInstance(obj)) {
                return xm_F1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaString getThis6() {
        xm_G0State st = new xm_G0State();
        st.v2o = this;
        return xm_G0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_G0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_G0State {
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
    }

    private static LuaString xm_G0_run(xm_G0State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    pc = 1;
                    tmpO = String.valueOf(v0j);
                    v0o = tmpO;
                    pc = 3;
                    tmpO = LuaValue.getLuaString11((String) v0o);
                    v0o = tmpO;
                    resultO = v0o;
                    return (LuaString) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_G0_handler(pc, e);
                if (h < 0) {
                    xm_G0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_G0_ctypes = {
    };
    private static final int[] xm_G0_handlers = {
        
    };
    private static int xm_G0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_G0_handlers.length; i += 4) {
            if (pc < xm_G0_handlers[i] || pc >= xm_G0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_G0_handlers[i + 3];
            if (ti < 0 || xm_G0_ctypes[ti].isInstance(obj)) {
                return xm_G0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public int getXmH1(int v3i) {
        xm_H1State st = new xm_H1State();
        st.v2o = this;
        st.v3i = v3i;
        return xm_H1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_H1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_H1State {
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

    private static int xm_H1_run(xm_H1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    v3i = (int) v0j;
                    resultI = v3i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_H1_handler(pc, e);
                if (h < 0) {
                    xm_H1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_H1_ctypes = {
    };
    private static final int[] xm_H1_handlers = {
        
    };
    private static int xm_H1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_H1_handlers.length; i += 4) {
            if (pc < xm_H1_handlers[i] || pc >= xm_H1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_H1_handlers[i + 3];
            if (ti < 0 || xm_H1_ctypes[ti].isInstance(obj)) {
                return xm_H1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public String getXmI1(String v1o) {
        xm_I1State st = new xm_I1State();
        st.v0o = this;
        st.v1o = v1o;
        return xm_I1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_I1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_I1State {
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

    private static String xm_I1_run(xm_I1State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaLong) v0o).getXmU2();
                    v1o = tmpO;
                    resultO = v1o;
                    return (String) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_I1_handler(pc, e);
                if (h < 0) {
                    xm_I1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_I1_ctypes = {
    };
    private static final int[] xm_I1_handlers = {
        
    };
    private static int xm_I1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_I1_handlers.length; i += 4) {
            if (pc < xm_I1_handlers[i] || pc >= xm_I1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_I1_handlers[i + 3];
            if (ti < 0 || xm_I1_ctypes[ti].isInstance(obj)) {
                return xm_I1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public long getXmJ1(long v2j) {
        xm_J1State st = new xm_J1State();
        st.v1o = this;
        st.v2j = v2j;
        return xm_J1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_J1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_J1State {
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
        Object v1o;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
    }

    private static long xm_J1_run(xm_J1State st) {
        int pc = st.intValue;
        long resultJ = st.resultJ;
        Throwable throwable = st.throwable;
        Object v1o = st.v1o;
        long v2j = st.v2j;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v2j = ((LuaLong) v1o).longValue6;
                    resultJ = v2j;
                    return resultJ;
                }
            }
            } catch (Throwable e) {
                int h = xm_J1_handler(pc, e);
                if (h < 0) {
                    xm_J1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_J1_ctypes = {
    };
    private static final int[] xm_J1_handlers = {
        
    };
    private static int xm_J1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_J1_handlers.length; i += 4) {
            if (pc < xm_J1_handlers[i] || pc >= xm_J1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_J1_handlers[i + 3];
            if (ti < 0 || xm_J1_ctypes[ti].isInstance(obj)) {
                return xm_J1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaString getXmK1(LuaString luaString) {
        xm_K1State st = new xm_K1State();
        st.v0o = this;
        st.v1o = luaString;
        return xm_K1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_K1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_K1State {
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

    private static LuaString xm_K1_run(xm_K1State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaLong) v0o).getXmT2();
                    v1o = tmpO;
                    resultO = v1o;
                    return (LuaString) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_K1_handler(pc, e);
                if (h < 0) {
                    xm_K1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_K1_ctypes = {
    };
    private static final int[] xm_K1_handlers = {
        
    };
    private static int xm_K1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_K1_handlers.length; i += 4) {
            if (pc < xm_K1_handlers[i] || pc >= xm_K1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_K1_handlers[i + 3];
            if (ti < 0 || xm_K1_ctypes[ti].isInstance(obj)) {
                return xm_K1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmO0(LuaValue luaValue) {
        xm_O0State st = new xm_O0State();
        st.v5o = this;
        st.v6o = luaValue;
        return xm_O0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_O0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_O0State {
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
        Object v5o;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
    }

    private LuaValue xm_O0_run(xm_O0State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 28) {
                done = xm_O0_c0(st);
            }
            else {
                done = xm_O0_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_O0_c0(xm_O0State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v6o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmO0((LuaValue) st.v6o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 27;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.tmpI = (((LuaValue) st.v6o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 7:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 8:
                        st.intValue = 8;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 21;
                            continue;
                        }
                    case 9:
                        st.intValue = 9;
                        st.tmpJ = ((LuaValue) st.v6o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 10:
                        st.v0j = st.tmpJ;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 11:
                        st.v2j = 0L;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 12:
                        st.v4i = Long.compare(st.v0j, st.v2j);
                        st.v4j = 0L;
                        st.v4o = null;
                        st.v4d = 0.0;
                    case 13:
                        st.intValue = 13;
                        if (st.v4i == 0 && st.v4o == null) {
                            st.intValue = 21;
                            continue;
                        }
                    case 14:
                        st.intValue = 14;
                        st.v0j = ((LuaLong) st.v5o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 15:
                        st.intValue = 15;
                        st.tmpJ = ((LuaValue) st.v6o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 16:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 17:
                        st.intValue = 17;
                        st.v0j = st.v0j / st.v2j;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 18:
                        st.intValue = 18;
                        st.tmpO = LuaLong.getXmI2(st.v0j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 19:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 20:
                        st.intValue = 20;
                        st.intValue = 27;
                        continue;
                    case 21:
                        st.intValue = 21;
                        st.v0j = ((LuaLong) st.v5o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 22:
                        st.v0d = (double) st.v0j;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 23:
                        st.intValue = 23;
                        st.tmpD = ((LuaValue) st.v6o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 24:
                        st.v2d = st.tmpD;
                        st.v2j = Double.doubleToRawLongBits(st.v2d);
                        st.v2i = 0;
                        st.v2o = null;
                    case 25:
                        st.intValue = 25;
                        st.tmpO = LuaDouble.getLuaValue14(st.v0d, st.v2d);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 26:
                        st.v6o = st.tmpO;
                        st.v6i = 0;
                        st.v6j = 0L;
                        st.v6d = 0.0;
                    case 27:
                        st.intValue = 27;
                        st.resultO = st.v6o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_O0_handler(st.intValue, e);
            if (h < 0) {
                xm_O0_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_O0_ctypes = {
    };
    private static final int[] xm_O0_handlers = {
        
    };
    private static int xm_O0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_O0_handlers.length; i += 4) {
            if (pc < xm_O0_handlers[i] || pc >= xm_O0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_O0_handlers[i + 3];
            if (ti < 0 || xm_O0_ctypes[ti].isInstance(obj)) {
                return xm_O0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmP0(LuaValue luaValue) {
        xm_P0State st = new xm_P0State();
        st.v7o = this;
        st.v8o = luaValue;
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private boolean xm_P0_run(xm_P0State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 27) {
                done = xm_P0_c0(st);
            }
            else {
                done = xm_P0_c0(st);
            }
            if (done) {
                return st.resultI != 0;
            }
        }
    }

    private boolean xm_P0_c0(xm_P0State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v8o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpI = (super.isXmP0((LuaValue) st.v8o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 4:
                        st.v8i = st.tmpI;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 26;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.tmpI = (((LuaValue) st.v8o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 7:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 8:
                        st.v1i = 0;
                        st.v1j = 0L;
                        st.v1o = null;
                        st.v1d = 0.0;
                    case 9:
                        st.v2i = 1;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 10:
                        st.intValue = 10;
                        st.v3j = ((LuaLong) st.v7o).longValue6;
                        st.v3d = Double.longBitsToDouble(st.v3j);
                        st.v3i = 0;
                        st.v3o = null;
                    case 11:
                        st.intValue = 11;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 20;
                            continue;
                        }
                    case 12:
                        st.intValue = 12;
                        st.tmpJ = ((LuaValue) st.v8o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 13:
                        st.v5j = st.tmpJ;
                        st.v5d = Double.longBitsToDouble(st.v5j);
                        st.v5i = 0;
                        st.v5o = null;
                    case 14:
                        st.v8i = Long.compare(st.v3j, st.v5j);
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 15:
                        st.intValue = 15;
                        if (st.v8i != 0 || st.v8o != null) {
                            st.intValue = 18;
                            continue;
                        }
                    case 16:
                        st.v8i = 1;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 17:
                        st.intValue = 17;
                        st.intValue = 26;
                        continue;
                    case 18:
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 19:
                        st.intValue = 19;
                        st.intValue = 26;
                        continue;
                    case 20:
                        st.v3d = (double) st.v3j;
                        st.v3j = Double.doubleToRawLongBits(st.v3d);
                        st.v3i = 0;
                        st.v3o = null;
                    case 21:
                        st.intValue = 21;
                        st.tmpD = ((LuaValue) st.v8o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 22:
                        st.v5d = st.tmpD;
                        st.v5j = Double.doubleToRawLongBits(st.v5d);
                        st.v5i = 0;
                        st.v5o = null;
                    case 23:
                        st.intValue = 23;
                        st.v8i = (Double.isNaN(st.v3d) || Double.isNaN(st.v5d) ? -1 : (st.v3d < st.v5d ? -1 : (st.v3d == st.v5d ? 0 : 1)));
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 24:
                        st.intValue = 24;
                        if (st.v8i != 0 || st.v8o != null) {
                            st.intValue = 18;
                            continue;
                        }
                    case 25:
                        st.intValue = 25;
                        st.intValue = 16;
                        continue;
                    case 26:
                        st.intValue = 26;
                        st.resultI = st.v8i;
                        st.resultJ = 0L;
                        st.resultO = null;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_P0_handler(st.intValue, e);
            if (h < 0) {
                xm_P0_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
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
    public LuaValue getXmQ1(LuaValue luaValue) {
        xm_Q1State st = new xm_Q1State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_Q1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Q1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Q1State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_Q1_run(xm_Q1State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 15) {
                done = xm_Q1_c0(st);
            }
            else {
                done = xm_Q1_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_Q1_c0(xm_Q1State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmQ1((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 14;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 7:
                        st.v0d = (double) st.v0j;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 8:
                        st.intValue = 8;
                        st.tmpD = ((LuaValue) st.v5o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 9:
                        st.v2d = st.tmpD;
                        st.v2j = Double.doubleToRawLongBits(st.v2d);
                        st.v2i = 0;
                        st.v2o = null;
                    case 10:
                        st.intValue = 10;
                        st.tmpD = Math.pow(st.v0d, st.v2d);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 11:
                        st.v0d = st.tmpD;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 12:
                        st.intValue = 12;
                        st.tmpO = LuaValue.getLuaNumber2(st.v0d);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 13:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 14:
                        st.intValue = 14;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_Q1_handler(st.intValue, e);
            if (h < 0) {
                xm_Q1_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_Q1_ctypes = {
    };
    private static final int[] xm_Q1_handlers = {
        
    };
    private static int xm_Q1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Q1_handlers.length; i += 4) {
            if (pc < xm_Q1_handlers[i] || pc >= xm_Q1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Q1_handlers[i + 3];
            if (ti < 0 || xm_Q1_ctypes[ti].isInstance(obj)) {
                return xm_Q1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmT1(LuaValue luaValue) {
        xm_T1State st = new xm_T1State();
        st.v7o = this;
        st.v8o = luaValue;
        return xm_T1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_T1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_T1State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private static boolean xm_T1_run(xm_T1State st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        long tmpJ = st.tmpJ;
        double tmpD = st.tmpD;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        long v3j = st.v3j;
        double v3d = st.v3d;
        long v5j = st.v5j;
        double v5d = st.v5d;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = (((LuaValue) v8o).isM1()) ? 1 : 0;
                    v0i = tmpI;
                    v0o = null;
                    v1i = 0;
                    M22: {
                        if (v0i != 0 || v0o != null) {
                            pc = 5;
                            tmpI = (((LuaValue) v8o).isXmK1()) ? 1 : 0;
                            v0i = tmpI;
                            v0o = null;
                            pc = 8;
                            v3j = ((LuaLong) v7o).longValue6;
                            M14: {
                                if (v0i == 0 && v0o == null) {
                                    v3d = (double) v3j;
                                    pc = 17;
                                    tmpD = ((LuaValue) v8o).getDoubleValue2();
                                    v5d = tmpD;
                                    pc = 19;
                                    v8i = (Double.isNaN(v3d) || Double.isNaN(v5d) ? -1 : (v3d < v5d ? -1 : (v3d == v5d ? 0 : 1)));
                                    v8o = null;
                                    if (v8i != 0 || v8o != null) {
                                        break M22;
                                    } else {
                                        break M14;
                                    }
                                } else {
                                    pc = 10;
                                    tmpJ = ((LuaValue) v8o).getXmZ22();
                                    v5j = tmpJ;
                                    v8i = Long.compare(v3j, v5j);
                                    v8o = null;
                                    if (v8i != 0 || v8o != null) {
                                        break M22;
                                    } else {
                                        break M14;
                                    }
                                }
                            }
                            v1i = 1;
                            break M22;
                        } else {
                            break M22;
                        }
                    }
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_T1_handler(pc, e);
                if (h < 0) {
                    xm_T1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_T1_ctypes = {
    };
    private static final int[] xm_T1_handlers = {
        
    };
    private static int xm_T1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_T1_handlers.length; i += 4) {
            if (pc < xm_T1_handlers[i] || pc >= xm_T1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_T1_handlers[i + 3];
            if (ti < 0 || xm_T1_ctypes[ti].isInstance(obj)) {
                return xm_T1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmX0(LuaValue luaValue) {
        xm_X0State st = new xm_X0State();
        st.v7o = this;
        st.v8o = luaValue;
        return xm_X0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_X0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_X0State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private boolean xm_X0_run(xm_X0State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 26) {
                done = xm_X0_c0(st);
            }
            else {
                done = xm_X0_c0(st);
            }
            if (done) {
                return st.resultI != 0;
            }
        }
    }

    private boolean xm_X0_c0(xm_X0State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.v0i = (st.v8o instanceof LuaNumber) ? 1 : 0;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 1:
                        st.intValue = 1;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 5;
                            continue;
                        }
                    case 2:
                        st.intValue = 2;
                        st.tmpI = (super.isXmX0((LuaValue) st.v8o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 3:
                        st.v8i = st.tmpI;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 4:
                        st.intValue = 4;
                        st.intValue = 25;
                        continue;
                    case 5:
                        st.intValue = 5;
                        st.tmpI = (((LuaValue) st.v8o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 6:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 7:
                        st.v1i = 0;
                        st.v1j = 0L;
                        st.v1o = null;
                        st.v1d = 0.0;
                    case 8:
                        st.v2i = 1;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 9:
                        st.intValue = 9;
                        st.v3j = ((LuaLong) st.v7o).longValue6;
                        st.v3d = Double.longBitsToDouble(st.v3j);
                        st.v3i = 0;
                        st.v3o = null;
                    case 10:
                        st.intValue = 10;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 19;
                            continue;
                        }
                    case 11:
                        st.intValue = 11;
                        st.tmpJ = ((LuaValue) st.v8o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 12:
                        st.v5j = st.tmpJ;
                        st.v5d = Double.longBitsToDouble(st.v5j);
                        st.v5i = 0;
                        st.v5o = null;
                    case 13:
                        st.v8i = Long.compare(st.v3j, st.v5j);
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 14:
                        st.intValue = 14;
                        if (st.v8i <= 0) {
                            st.intValue = 17;
                            continue;
                        }
                    case 15:
                        st.v8i = 1;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 16:
                        st.intValue = 16;
                        st.intValue = 25;
                        continue;
                    case 17:
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 18:
                        st.intValue = 18;
                        st.intValue = 25;
                        continue;
                    case 19:
                        st.v3d = (double) st.v3j;
                        st.v3j = Double.doubleToRawLongBits(st.v3d);
                        st.v3i = 0;
                        st.v3o = null;
                    case 20:
                        st.intValue = 20;
                        st.tmpD = ((LuaValue) st.v8o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 21:
                        st.v5d = st.tmpD;
                        st.v5j = Double.doubleToRawLongBits(st.v5d);
                        st.v5i = 0;
                        st.v5o = null;
                    case 22:
                        st.intValue = 22;
                        st.v8i = (Double.isNaN(st.v3d) || Double.isNaN(st.v5d) ? -1 : (st.v3d < st.v5d ? -1 : (st.v3d == st.v5d ? 0 : 1)));
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 23:
                        st.intValue = 23;
                        if (st.v8i <= 0) {
                            st.intValue = 17;
                            continue;
                        }
                    case 24:
                        st.intValue = 24;
                        st.intValue = 15;
                        continue;
                    case 25:
                        st.intValue = 25;
                        st.resultI = st.v8i;
                        st.resultJ = 0L;
                        st.resultO = null;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_X0_handler(st.intValue, e);
            if (h < 0) {
                xm_X0_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_X0_ctypes = {
    };
    private static final int[] xm_X0_handlers = {
        
    };
    private static int xm_X0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_X0_handlers.length; i += 4) {
            if (pc < xm_X0_handlers[i] || pc >= xm_X0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_X0_handlers[i + 3];
            if (ti < 0 || xm_X0_ctypes[ti].isInstance(obj)) {
                return xm_X0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmY0(LuaValue luaValue) {
        xm_Y0State st = new xm_Y0State();
        st.v7o = this;
        st.v8o = luaValue;
        return xm_Y0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Y0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Y0State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private boolean xm_Y0_run(xm_Y0State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 26) {
                done = xm_Y0_c0(st);
            }
            else {
                done = xm_Y0_c0(st);
            }
            if (done) {
                return st.resultI != 0;
            }
        }
    }

    private boolean xm_Y0_c0(xm_Y0State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.v0i = (st.v8o instanceof LuaNumber) ? 1 : 0;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 1:
                        st.intValue = 1;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 5;
                            continue;
                        }
                    case 2:
                        st.intValue = 2;
                        st.tmpI = (super.isXmY0((LuaValue) st.v8o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 3:
                        st.v8i = st.tmpI;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 4:
                        st.intValue = 4;
                        st.intValue = 25;
                        continue;
                    case 5:
                        st.intValue = 5;
                        st.tmpI = (((LuaValue) st.v8o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 6:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 7:
                        st.v1i = 0;
                        st.v1j = 0L;
                        st.v1o = null;
                        st.v1d = 0.0;
                    case 8:
                        st.v2i = 1;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 9:
                        st.intValue = 9;
                        st.v3j = ((LuaLong) st.v7o).longValue6;
                        st.v3d = Double.longBitsToDouble(st.v3j);
                        st.v3i = 0;
                        st.v3o = null;
                    case 10:
                        st.intValue = 10;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 19;
                            continue;
                        }
                    case 11:
                        st.intValue = 11;
                        st.tmpJ = ((LuaValue) st.v8o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 12:
                        st.v5j = st.tmpJ;
                        st.v5d = Double.longBitsToDouble(st.v5j);
                        st.v5i = 0;
                        st.v5o = null;
                    case 13:
                        st.v8i = Long.compare(st.v3j, st.v5j);
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 14:
                        st.intValue = 14;
                        if (st.v8i < 0) {
                            st.intValue = 17;
                            continue;
                        }
                    case 15:
                        st.v8i = 1;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 16:
                        st.intValue = 16;
                        st.intValue = 25;
                        continue;
                    case 17:
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 18:
                        st.intValue = 18;
                        st.intValue = 25;
                        continue;
                    case 19:
                        st.v3d = (double) st.v3j;
                        st.v3j = Double.doubleToRawLongBits(st.v3d);
                        st.v3i = 0;
                        st.v3o = null;
                    case 20:
                        st.intValue = 20;
                        st.tmpD = ((LuaValue) st.v8o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 21:
                        st.v5d = st.tmpD;
                        st.v5j = Double.doubleToRawLongBits(st.v5d);
                        st.v5i = 0;
                        st.v5o = null;
                    case 22:
                        st.intValue = 22;
                        st.v8i = (Double.isNaN(st.v3d) || Double.isNaN(st.v5d) ? -1 : (st.v3d < st.v5d ? -1 : (st.v3d == st.v5d ? 0 : 1)));
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 23:
                        st.intValue = 23;
                        if (st.v8i < 0) {
                            st.intValue = 17;
                            continue;
                        }
                    case 24:
                        st.intValue = 24;
                        st.intValue = 15;
                        continue;
                    case 25:
                        st.intValue = 25;
                        st.resultI = st.v8i;
                        st.resultJ = 0L;
                        st.resultO = null;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_Y0_handler(st.intValue, e);
            if (h < 0) {
                xm_Y0_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_Y0_ctypes = {
    };
    private static final int[] xm_Y0_handlers = {
        
    };
    private static int xm_Y0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Y0_handlers.length; i += 4) {
            if (pc < xm_Y0_handlers[i] || pc >= xm_Y0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Y0_handlers[i + 3];
            if (ti < 0 || xm_Y0_ctypes[ti].isInstance(obj)) {
                return xm_Y0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmZ0(LuaValue luaValue) {
        xm_Z0State st = new xm_Z0State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_Z0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_Z0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_Z0State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_Z0_run(xm_Z0State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 24) {
                done = xm_Z0_c0(st);
            }
            else {
                done = xm_Z0_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_Z0_c0(xm_Z0State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmZ0((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 23;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.tmpI = (((LuaValue) st.v5o).isXmJ1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 7:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 8:
                        st.intValue = 8;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 17;
                            continue;
                        }
                    case 9:
                        st.intValue = 9;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 10:
                        st.intValue = 10;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 11:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 12:
                        st.intValue = 12;
                        st.tmpJ = LuaLong.getXmS2(st.v0j, st.v2j);
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 13:
                        st.v0j = st.tmpJ;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 14:
                        st.intValue = 14;
                        st.tmpO = LuaLong.getXmI2(st.v0j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 15:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 16:
                        st.intValue = 16;
                        st.intValue = 23;
                        continue;
                    case 17:
                        st.intValue = 17;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 18:
                        st.v0d = (double) st.v0j;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 19:
                        st.intValue = 19;
                        st.tmpD = ((LuaValue) st.v5o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 20:
                        st.v2d = st.tmpD;
                        st.v2j = Double.doubleToRawLongBits(st.v2d);
                        st.v2i = 0;
                        st.v2o = null;
                    case 21:
                        st.intValue = 21;
                        st.tmpO = LuaDouble.getFloor(st.v0d, st.v2d);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 22:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 23:
                        st.intValue = 23;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_Z0_handler(st.intValue, e);
            if (h < 0) {
                xm_Z0_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_Z0_ctypes = {
    };
    private static final int[] xm_Z0_handlers = {
        
    };
    private static int xm_Z0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_Z0_handlers.length; i += 4) {
            if (pc < xm_Z0_handlers[i] || pc >= xm_Z0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_Z0_handlers[i + 3];
            if (ti < 0 || xm_Z0_ctypes[ti].isInstance(obj)) {
                return xm_Z0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean equals(Object obj) {
        xm_equalsState st = new xm_equalsState();
        st.v6o = this;
        st.v7o = obj;
        return xm_equals_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_equals_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_equalsState {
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
    }

    private static boolean xm_equals_run(xm_equalsState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        long v2j = st.v2j;
        long v4j = st.v4j;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = (v7o instanceof LuaLong) ? 1 : 0;
                    v0o = null;
                    v1i = 0;
                    M9: {
                        if (v0i == 0 && v0o == null) {
                            break M9;
                        } else {
                            v7o = (LuaLong) v7o;
                            pc = 4;
                            v2j = ((LuaLong) v7o).longValue6;
                            pc = 5;
                            v4j = ((LuaLong) v6o).longValue6;
                            v7i = Long.compare(v2j, v4j);
                            v7o = null;
                            if (v7i != 0 || v7o != null) {
                                break M9;
                            } else {
                                v1i = 1;
                                break M9;
                            }
                        }
                    }
                    resultI = v1i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_equals_handler(pc, e);
                if (h < 0) {
                    xm_equals_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_equals_ctypes = {
    };
    private static final int[] xm_equals_handlers = {
        
    };
    private static int xm_equals_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_equals_handlers.length; i += 4) {
            if (pc < xm_equals_handlers[i] || pc >= xm_equals_handlers[i + 1]) {
                continue;
            }
            int ti = xm_equals_handlers[i + 3];
            if (ti < 0 || xm_equals_ctypes[ti].isInstance(obj)) {
                return xm_equals_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public String getIndexOf4() {
        xm_g0StateLc st = new xm_g0StateLc();
        st.v1o = this;
        return xm_g0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_g0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_g0StateLc {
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

    private static String xm_g0_run(xm_g0StateLc st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaLong) v1o).getXmU2();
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
    };
    private static final int[] xm_g0_handlers = {
        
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

    @Override
    public boolean isXmH1() {
        xm_h1StateLc st = new xm_h1StateLc();
        st.v1o = this;
        return xm_h1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_h1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_h1StateLc {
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

    private static boolean xm_h1_run(xm_h1StateLc st) {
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
                int h = xm_h1_handler(pc, e);
                if (h < 0) {
                    xm_h1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_h1_ctypes = {
    };
    private static final int[] xm_h1_handlers = {
        
    };
    private static int xm_h1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_h1_handlers.length; i += 4) {
            if (pc < xm_h1_handlers[i] || pc >= xm_h1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_h1_handlers[i + 3];
            if (ti < 0 || xm_h1_ctypes[ti].isInstance(obj)) {
                return xm_h1_handlers[i + 2];
            }
        }
        return -1;
    }

    public int hashCode() {
        xm_hashCodeState st = new xm_hashCodeState();
        st.v2o = this;
        return xm_hashCode_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_hashCode_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_hashCodeState {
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
    }

    private static int xm_hashCode_run(xm_hashCodeState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    pc = 1;
                    tmpI = LuaLong.getXmV2(v0j);
                    v0i = tmpI;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_hashCode_handler(pc, e);
                if (h < 0) {
                    xm_hashCode_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_hashCode_ctypes = {
    };
    private static final int[] xm_hashCode_handlers = {
        
    };
    private static int xm_hashCode_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_hashCode_handlers.length; i += 4) {
            if (pc < xm_hashCode_handlers[i] || pc >= xm_hashCode_handlers[i + 1]) {
                continue;
            }
            int ti = xm_hashCode_handlers[i + 3];
            if (ti < 0 || xm_hashCode_ctypes[ti].isInstance(obj)) {
                return xm_hashCode_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmI1() {
        xm_i1StateLc st = new xm_i1StateLc();
        st.v5o = this;
        return xm_i1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_i1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_i1StateLc {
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
        Object v5o;
    }

    private static boolean xm_i1_run(xm_i1StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        int v2i = st.v2i;
        long v2j = st.v2j;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v5o).longValue6;
                    v2i = (int) v0j;
                    v2j = v2i;
                    v4i = Long.compare(v2j, v0j);
                    v4o = null;
                    M8: {
                        if (v4i != 0 || v4o != null) {
                            v0i = 0;
                            break M8;
                        } else {
                            v0i = 1;
                            break M8;
                        }
                    }
                    resultI = v0i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_i1_handler(pc, e);
                if (h < 0) {
                    xm_i1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_i1_ctypes = {
    };
    private static final int[] xm_i1_handlers = {
        
    };
    private static int xm_i1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_i1_handlers.length; i += 4) {
            if (pc < xm_i1_handlers[i] || pc >= xm_i1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_i1_handlers[i + 3];
            if (ti < 0 || xm_i1_ctypes[ti].isInstance(obj)) {
                return xm_i1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmJ0(LuaValue luaValue) {
        xm_j0State st = new xm_j0State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_j0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_j0State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_j0_run(xm_j0State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 24) {
                done = xm_j0_c0(st);
            }
            else {
                done = xm_j0_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_j0_c0(xm_j0State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmJ0((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 23;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.tmpI = (((LuaValue) st.v5o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 7:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 8:
                        st.intValue = 8;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 16;
                            continue;
                        }
                    case 9:
                        st.intValue = 9;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 10:
                        st.intValue = 10;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 11:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 12:
                        st.v0j = st.v0j + st.v2j;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 13:
                        st.intValue = 13;
                        st.tmpO = LuaLong.getXmI2(st.v0j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 14:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 15:
                        st.intValue = 15;
                        st.intValue = 23;
                        continue;
                    case 16:
                        st.intValue = 16;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 17:
                        st.v0d = (double) st.v0j;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 18:
                        st.intValue = 18;
                        st.tmpD = ((LuaValue) st.v5o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 19:
                        st.v2d = st.tmpD;
                        st.v2j = Double.doubleToRawLongBits(st.v2d);
                        st.v2i = 0;
                        st.v2o = null;
                    case 20:
                        st.v0d = st.v0d + st.v2d;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 21:
                        st.intValue = 21;
                        st.tmpO = LuaValue.getLuaNumber2(st.v0d);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 22:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 23:
                        st.intValue = 23;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_j0_handler(st.intValue, e);
            if (h < 0) {
                xm_j0_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_j0_ctypes = {
    };
    private static final int[] xm_j0_handlers = {
        
    };
    private static int xm_j0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_j0_handlers.length; i += 4) {
            if (pc < xm_j0_handlers[i] || pc >= xm_j0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_j0_handlers[i + 3];
            if (ti < 0 || xm_j0_ctypes[ti].isInstance(obj)) {
                return xm_j0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmJ1() {
        xm_j1StateLc st = new xm_j1StateLc();
        st.v1o = this;
        return xm_j1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_j1StateLc {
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

    private static boolean xm_j1_run(xm_j1StateLc st) {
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
                int h = xm_j1_handler(pc, e);
                if (h < 0) {
                    xm_j1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_j1_ctypes = {
    };
    private static final int[] xm_j1_handlers = {
        
    };
    private static int xm_j1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_j1_handlers.length; i += 4) {
            if (pc < xm_j1_handlers[i] || pc >= xm_j1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_j1_handlers[i + 3];
            if (ti < 0 || xm_j1_ctypes[ti].isInstance(obj)) {
                return xm_j1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmK1() {
        xm_k1StateLc st = new xm_k1StateLc();
        st.v1o = this;
        return xm_k1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_k1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_k1StateLc {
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

    private static boolean xm_k1_run(xm_k1StateLc st) {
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
                int h = xm_k1_handler(pc, e);
                if (h < 0) {
                    xm_k1_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_k1_ctypes = {
    };
    private static final int[] xm_k1_handlers = {
        
    };
    private static int xm_k1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_k1_handlers.length; i += 4) {
            if (pc < xm_k1_handlers[i] || pc >= xm_k1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_k1_handlers[i + 3];
            if (ti < 0 || xm_k1_ctypes[ti].isInstance(obj)) {
                return xm_k1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmM2(LuaValue luaValue) {
        xm_m2State st = new xm_m2State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_m2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_m2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_m2State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_m2_run(xm_m2State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 12) {
                done = xm_m2_c0(st);
            }
            else {
                done = xm_m2_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_m2_c0(xm_m2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmM2((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 11;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 7:
                        st.intValue = 7;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 8:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 9:
                        st.intValue = 9;
                        st.tmpO = LuaLong.getXmX2(st.v0j, st.v2j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 10:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 11:
                        st.intValue = 11;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_m2_handler(st.intValue, e);
            if (h < 0) {
                xm_m2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_m2_ctypes = {
    };
    private static final int[] xm_m2_handlers = {
        
    };
    private static int xm_m2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_m2_handlers.length; i += 4) {
            if (pc < xm_m2_handlers[i] || pc >= xm_m2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_m2_handlers[i + 3];
            if (ti < 0 || xm_m2_ctypes[ti].isInstance(obj)) {
                return xm_m2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmN2(LuaValue luaValue) {
        xm_n2State st = new xm_n2State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_n2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_n2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_n2State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_n2_run(xm_n2State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 12) {
                done = xm_n2_c0(st);
            }
            else {
                done = xm_n2_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_n2_c0(xm_n2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmN2((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 11;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 7:
                        st.intValue = 7;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 8:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 9:
                        st.intValue = 9;
                        st.tmpO = LuaLong.getXmY2(st.v0j, st.v2j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 10:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 11:
                        st.intValue = 11;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_n2_handler(st.intValue, e);
            if (h < 0) {
                xm_n2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_n2_ctypes = {
    };
    private static final int[] xm_n2_handlers = {
        
    };
    private static int xm_n2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_n2_handlers.length; i += 4) {
            if (pc < xm_n2_handlers[i] || pc >= xm_n2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_n2_handlers[i + 3];
            if (ti < 0 || xm_n2_ctypes[ti].isInstance(obj)) {
                return xm_n2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmO02(LuaValue rhs) {
        xm_o0StateLc st = new xm_o0StateLc();
        st.v4o = this;
        st.v5o = rhs;
        return xm_o0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_o0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_o0StateLc {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_o0_run(xm_o0StateLc st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 13) {
                done = xm_o0_c0(st);
            }
            else {
                done = xm_o0_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_o0_c0(xm_o0StateLc st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmO02((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 12;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 7:
                        st.intValue = 7;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 8:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 9:
                        st.v0j = st.v0j & st.v2j;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 10:
                        st.intValue = 10;
                        st.tmpO = LuaLong.getXmI2(st.v0j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 11:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 12:
                        st.intValue = 12;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_o0_handler(st.intValue, e);
            if (h < 0) {
                xm_o0_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_o0_ctypes = {
    };
    private static final int[] xm_o0_handlers = {
        
    };
    private static int xm_o0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_o0_handlers.length; i += 4) {
            if (pc < xm_o0_handlers[i] || pc >= xm_o0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_o0_handlers[i + 3];
            if (ti < 0 || xm_o0_ctypes[ti].isInstance(obj)) {
                return xm_o0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getCall9() {
        xm_q0State st = new xm_q0State();
        st.v2o = this;
        return xm_q0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_q0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_q0State {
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
    }

    private static LuaValue xm_q0_run(xm_q0State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    v0j = ~v0j;
                    pc = 2;
                    tmpO = LuaLong.getXmI2(v0j);
                    v0o = tmpO;
                    resultO = v0o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_q0_handler(pc, e);
                if (h < 0) {
                    xm_q0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_q0_ctypes = {
    };
    private static final int[] xm_q0_handlers = {
        
    };
    private static int xm_q0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_q0_handlers.length; i += 4) {
            if (pc < xm_q0_handlers[i] || pc >= xm_q0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_q0_handlers[i + 3];
            if (ti < 0 || xm_q0_ctypes[ti].isInstance(obj)) {
                return xm_q0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaString getThis9() {
        xm_q2State st = new xm_q2State();
        st.v1o = this;
        return xm_q2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_q2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_q2State {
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

    private static LuaString xm_q2_run(xm_q2State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaLong) v1o).getXmT2();
                    v0o = tmpO;
                    resultO = v0o;
                    return (LuaString) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_q2_handler(pc, e);
                if (h < 0) {
                    xm_q2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_q2_ctypes = {
    };
    private static final int[] xm_q2_handlers = {
        
    };
    private static int xm_q2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_q2_handlers.length; i += 4) {
            if (pc < xm_q2_handlers[i] || pc >= xm_q2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_q2_handlers[i + 3];
            if (ti < 0 || xm_q2_ctypes[ti].isInstance(obj)) {
                return xm_q2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmR0(LuaValue luaValue) {
        xm_r0State st = new xm_r0State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_r0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_r0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_r0State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_r0_run(xm_r0State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 13) {
                done = xm_r0_c0(st);
            }
            else {
                done = xm_r0_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_r0_c0(xm_r0State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmR0((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 12;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 7:
                        st.intValue = 7;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 8:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 9:
                        st.v0j = st.v0j | st.v2j;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 10:
                        st.intValue = 10;
                        st.tmpO = LuaLong.getXmI2(st.v0j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 11:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 12:
                        st.intValue = 12;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_r0_handler(st.intValue, e);
            if (h < 0) {
                xm_r0_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_r0_ctypes = {
    };
    private static final int[] xm_r0_handlers = {
        
    };
    private static int xm_r0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_r0_handlers.length; i += 4) {
            if (pc < xm_r0_handlers[i] || pc >= xm_r0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_r0_handlers[i + 3];
            if (ti < 0 || xm_r0_ctypes[ti].isInstance(obj)) {
                return xm_r0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmR2(LuaValue luaValue) {
        xm_r2State st = new xm_r2State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_r2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_r2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_r2State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_r2_run(xm_r2State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 24) {
                done = xm_r2_c0(st);
            }
            else {
                done = xm_r2_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_r2_c0(xm_r2State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmR2((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 23;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.tmpI = (((LuaValue) st.v5o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 7:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 8:
                        st.intValue = 8;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 16;
                            continue;
                        }
                    case 9:
                        st.intValue = 9;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 10:
                        st.intValue = 10;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 11:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 12:
                        st.v0j = st.v0j - st.v2j;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 13:
                        st.intValue = 13;
                        st.tmpO = LuaLong.getXmI2(st.v0j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 14:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 15:
                        st.intValue = 15;
                        st.intValue = 23;
                        continue;
                    case 16:
                        st.intValue = 16;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 17:
                        st.v0d = (double) st.v0j;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 18:
                        st.intValue = 18;
                        st.tmpD = ((LuaValue) st.v5o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 19:
                        st.v2d = st.tmpD;
                        st.v2j = Double.doubleToRawLongBits(st.v2d);
                        st.v2i = 0;
                        st.v2o = null;
                    case 20:
                        st.v0d = st.v0d - st.v2d;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 21:
                        st.intValue = 21;
                        st.tmpO = LuaValue.getLuaNumber2(st.v0d);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 22:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 23:
                        st.intValue = 23;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_r2_handler(st.intValue, e);
            if (h < 0) {
                xm_r2_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_r2_ctypes = {
    };
    private static final int[] xm_r2_handlers = {
        
    };
    private static int xm_r2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_r2_handlers.length; i += 4) {
            if (pc < xm_r2_handlers[i] || pc >= xm_r2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_r2_handlers[i + 3];
            if (ti < 0 || xm_r2_ctypes[ti].isInstance(obj)) {
                return xm_r2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmT0(LuaValue luaValue) {
        xm_t0State st = new xm_t0State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_t0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_t0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_t0State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_t0_run(xm_t0State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 13) {
                done = xm_t0_c0(st);
            }
            else {
                done = xm_t0_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_t0_c0(xm_t0State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmT0((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 12;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 7:
                        st.intValue = 7;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 8:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 9:
                        st.v0j = st.v0j ^ st.v2j;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 10:
                        st.intValue = 10;
                        st.tmpO = LuaLong.getXmI2(st.v0j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 11:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 12:
                        st.intValue = 12;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_t0_handler(st.intValue, e);
            if (h < 0) {
                xm_t0_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_t0_ctypes = {
    };
    private static final int[] xm_t0_handlers = {
        
    };
    private static int xm_t0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_t0_handlers.length; i += 4) {
            if (pc < xm_t0_handlers[i] || pc >= xm_t0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_t0_handlers[i + 3];
            if (ti < 0 || xm_t0_ctypes[ti].isInstance(obj)) {
                return xm_t0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmU1(LuaValue luaValue) {
        xm_u1State st = new xm_u1State();
        st.v7o = this;
        st.v8o = luaValue;
        return xm_u1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_u1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_u1State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private boolean xm_u1_run(xm_u1State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 26) {
                done = xm_u1_c0(st);
            }
            else {
                done = xm_u1_c0(st);
            }
            if (done) {
                return st.resultI != 0;
            }
        }
    }

    private boolean xm_u1_c0(xm_u1State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.v0i = (st.v8o instanceof LuaNumber) ? 1 : 0;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 1:
                        st.intValue = 1;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 5;
                            continue;
                        }
                    case 2:
                        st.intValue = 2;
                        st.tmpI = (super.isXmU1((LuaValue) st.v8o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 3:
                        st.v8i = st.tmpI;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 4:
                        st.intValue = 4;
                        st.intValue = 25;
                        continue;
                    case 5:
                        st.intValue = 5;
                        st.tmpI = (((LuaValue) st.v8o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 6:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 7:
                        st.v1i = 0;
                        st.v1j = 0L;
                        st.v1o = null;
                        st.v1d = 0.0;
                    case 8:
                        st.v2i = 1;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 9:
                        st.intValue = 9;
                        st.v3j = ((LuaLong) st.v7o).longValue6;
                        st.v3d = Double.longBitsToDouble(st.v3j);
                        st.v3i = 0;
                        st.v3o = null;
                    case 10:
                        st.intValue = 10;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 19;
                            continue;
                        }
                    case 11:
                        st.intValue = 11;
                        st.tmpJ = ((LuaValue) st.v8o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 12:
                        st.v5j = st.tmpJ;
                        st.v5d = Double.longBitsToDouble(st.v5j);
                        st.v5i = 0;
                        st.v5o = null;
                    case 13:
                        st.v8i = Long.compare(st.v3j, st.v5j);
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 14:
                        st.intValue = 14;
                        if (st.v8i >= 0) {
                            st.intValue = 17;
                            continue;
                        }
                    case 15:
                        st.v8i = 1;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 16:
                        st.intValue = 16;
                        st.intValue = 25;
                        continue;
                    case 17:
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 18:
                        st.intValue = 18;
                        st.intValue = 25;
                        continue;
                    case 19:
                        st.v3d = (double) st.v3j;
                        st.v3j = Double.doubleToRawLongBits(st.v3d);
                        st.v3i = 0;
                        st.v3o = null;
                    case 20:
                        st.intValue = 20;
                        st.tmpD = ((LuaValue) st.v8o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 21:
                        st.v5d = st.tmpD;
                        st.v5j = Double.doubleToRawLongBits(st.v5d);
                        st.v5i = 0;
                        st.v5o = null;
                    case 22:
                        st.intValue = 22;
                        st.v8i = (Double.isNaN(st.v3d) || Double.isNaN(st.v5d) ? 1 : (st.v3d < st.v5d ? -1 : (st.v3d == st.v5d ? 0 : 1)));
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 23:
                        st.intValue = 23;
                        if (st.v8i >= 0) {
                            st.intValue = 17;
                            continue;
                        }
                    case 24:
                        st.intValue = 24;
                        st.intValue = 15;
                        continue;
                    case 25:
                        st.intValue = 25;
                        st.resultI = st.v8i;
                        st.resultJ = 0L;
                        st.resultO = null;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_u1_handler(st.intValue, e);
            if (h < 0) {
                xm_u1_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_u1_ctypes = {
    };
    private static final int[] xm_u1_handlers = {
        
    };
    private static int xm_u1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_u1_handlers.length; i += 4) {
            if (pc < xm_u1_handlers[i] || pc >= xm_u1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_u1_handlers[i + 3];
            if (ti < 0 || xm_u1_ctypes[ti].isInstance(obj)) {
                return xm_u1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public boolean isXmV1(LuaValue luaValue) {
        xm_v1State st = new xm_v1State();
        st.v7o = this;
        st.v8o = luaValue;
        return xm_v1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_v1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_v1State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private boolean xm_v1_run(xm_v1State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 26) {
                done = xm_v1_c0(st);
            }
            else {
                done = xm_v1_c0(st);
            }
            if (done) {
                return st.resultI != 0;
            }
        }
    }

    private boolean xm_v1_c0(xm_v1State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.v0i = (st.v8o instanceof LuaNumber) ? 1 : 0;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 1:
                        st.intValue = 1;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 5;
                            continue;
                        }
                    case 2:
                        st.intValue = 2;
                        st.tmpI = (super.isXmV1((LuaValue) st.v8o)) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 3:
                        st.v8i = st.tmpI;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 4:
                        st.intValue = 4;
                        st.intValue = 25;
                        continue;
                    case 5:
                        st.intValue = 5;
                        st.tmpI = (((LuaValue) st.v8o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 6:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 7:
                        st.v1i = 0;
                        st.v1j = 0L;
                        st.v1o = null;
                        st.v1d = 0.0;
                    case 8:
                        st.v2i = 1;
                        st.v2j = 0L;
                        st.v2o = null;
                        st.v2d = 0.0;
                    case 9:
                        st.intValue = 9;
                        st.v3j = ((LuaLong) st.v7o).longValue6;
                        st.v3d = Double.longBitsToDouble(st.v3j);
                        st.v3i = 0;
                        st.v3o = null;
                    case 10:
                        st.intValue = 10;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 19;
                            continue;
                        }
                    case 11:
                        st.intValue = 11;
                        st.tmpJ = ((LuaValue) st.v8o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 12:
                        st.v5j = st.tmpJ;
                        st.v5d = Double.longBitsToDouble(st.v5j);
                        st.v5i = 0;
                        st.v5o = null;
                    case 13:
                        st.v8i = Long.compare(st.v3j, st.v5j);
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 14:
                        st.intValue = 14;
                        if (st.v8i > 0) {
                            st.intValue = 17;
                            continue;
                        }
                    case 15:
                        st.v8i = 1;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 16:
                        st.intValue = 16;
                        st.intValue = 25;
                        continue;
                    case 17:
                        st.v8i = 0;
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 18:
                        st.intValue = 18;
                        st.intValue = 25;
                        continue;
                    case 19:
                        st.v3d = (double) st.v3j;
                        st.v3j = Double.doubleToRawLongBits(st.v3d);
                        st.v3i = 0;
                        st.v3o = null;
                    case 20:
                        st.intValue = 20;
                        st.tmpD = ((LuaValue) st.v8o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 21:
                        st.v5d = st.tmpD;
                        st.v5j = Double.doubleToRawLongBits(st.v5d);
                        st.v5i = 0;
                        st.v5o = null;
                    case 22:
                        st.intValue = 22;
                        st.v8i = (Double.isNaN(st.v3d) || Double.isNaN(st.v5d) ? 1 : (st.v3d < st.v5d ? -1 : (st.v3d == st.v5d ? 0 : 1)));
                        st.v8j = 0L;
                        st.v8o = null;
                        st.v8d = 0.0;
                    case 23:
                        st.intValue = 23;
                        if (st.v8i > 0) {
                            st.intValue = 17;
                            continue;
                        }
                    case 24:
                        st.intValue = 24;
                        st.intValue = 15;
                        continue;
                    case 25:
                        st.intValue = 25;
                        st.resultI = st.v8i;
                        st.resultJ = 0L;
                        st.resultO = null;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_v1_handler(st.intValue, e);
            if (h < 0) {
                xm_v1_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_v1_ctypes = {
    };
    private static final int[] xm_v1_handlers = {
        
    };
    private static int xm_v1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_v1_handlers.length; i += 4) {
            if (pc < xm_v1_handlers[i] || pc >= xm_v1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_v1_handlers[i + 3];
            if (ti < 0 || xm_v1_ctypes[ti].isInstance(obj)) {
                return xm_v1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public double getDoubleValue() {
        xm_x0StateLc st = new xm_x0StateLc();
        st.v2o = this;
        return xm_x0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_x0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_x0StateLc {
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
    }

    private static double xm_x0_run(xm_x0StateLc st) {
        int pc = st.intValue;
        double resultD = st.resultD;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        double v0d = st.v0d;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    v0d = (double) v0j;
                    resultD = v0d;
                    return resultD;
                }
            }
            } catch (Throwable e) {
                int h = xm_x0_handler(pc, e);
                if (h < 0) {
                    xm_x0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_x0_ctypes = {
    };
    private static final int[] xm_x0_handlers = {
        
    };
    private static int xm_x0_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_x0_handlers.length; i += 4) {
            if (pc < xm_x0_handlers[i] || pc >= xm_x0_handlers[i + 1]) {
                continue;
            }
            int ti = xm_x0_handlers[i + 3];
            if (ti < 0 || xm_x0_ctypes[ti].isInstance(obj)) {
                return xm_x0_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public double getDoubleValue2() {
        xm_x2StateLc st = new xm_x2StateLc();
        st.v2o = this;
        return xm_x2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_x2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_x2StateLc {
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
    }

    private static double xm_x2_run(xm_x2StateLc st) {
        int pc = st.intValue;
        double resultD = st.resultD;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        double v0d = st.v0d;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    v0d = (double) v0j;
                    resultD = v0d;
                    return resultD;
                }
            }
            } catch (Throwable e) {
                int h = xm_x2_handler(pc, e);
                if (h < 0) {
                    xm_x2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_x2_ctypes = {
    };
    private static final int[] xm_x2_handlers = {
        
    };
    private static int xm_x2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_x2_handlers.length; i += 4) {
            if (pc < xm_x2_handlers[i] || pc >= xm_x2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_x2_handlers[i + 3];
            if (ti < 0 || xm_x2_ctypes[ti].isInstance(obj)) {
                return xm_x2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmY1(LuaValue luaValue) {
        xm_y1State st = new xm_y1State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_y1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_y1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_y1State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_y1_run(xm_y1State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 24) {
                done = xm_y1_c0(st);
            }
            else {
                done = xm_y1_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_y1_c0(xm_y1State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmY1((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 23;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.tmpI = (((LuaValue) st.v5o).isXmJ1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 7:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 8:
                        st.intValue = 8;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 17;
                            continue;
                        }
                    case 9:
                        st.intValue = 9;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 10:
                        st.intValue = 10;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 11:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 12:
                        st.intValue = 12;
                        st.tmpJ = LuaLong.getXmW2(st.v0j, st.v2j);
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 13:
                        st.v0j = st.tmpJ;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 14:
                        st.intValue = 14;
                        st.tmpO = LuaLong.getXmI2(st.v0j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 15:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 16:
                        st.intValue = 16;
                        st.intValue = 23;
                        continue;
                    case 17:
                        st.intValue = 17;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 18:
                        st.v0d = (double) st.v0j;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 19:
                        st.intValue = 19;
                        st.tmpD = ((LuaValue) st.v5o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 20:
                        st.v2d = st.tmpD;
                        st.v2j = Double.doubleToRawLongBits(st.v2d);
                        st.v2i = 0;
                        st.v2o = null;
                    case 21:
                        st.intValue = 21;
                        st.tmpO = LuaDouble.getFloor2(st.v0d, st.v2d);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 22:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 23:
                        st.intValue = 23;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_y1_handler(st.intValue, e);
            if (h < 0) {
                xm_y1_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_y1_ctypes = {
    };
    private static final int[] xm_y1_handlers = {
        
    };
    private static int xm_y1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_y1_handlers.length; i += 4) {
            if (pc < xm_y1_handlers[i] || pc >= xm_y1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_y1_handlers[i + 3];
            if (ti < 0 || xm_y1_ctypes[ti].isInstance(obj)) {
                return xm_y1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public int getXmY22() {
        xm_y2StateLc st = new xm_y2StateLc();
        st.v2o = this;
        return xm_y2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_y2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_y2StateLc {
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

    private static int xm_y2_run(xm_y2StateLc st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    v1i = (int) v0j;
                    resultI = v1i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_y2_handler(pc, e);
                if (h < 0) {
                    xm_y2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_y2_ctypes = {
    };
    private static final int[] xm_y2_handlers = {
        
    };
    private static int xm_y2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_y2_handlers.length; i += 4) {
            if (pc < xm_y2_handlers[i] || pc >= xm_y2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_y2_handlers[i + 3];
            if (ti < 0 || xm_y2_ctypes[ti].isInstance(obj)) {
                return xm_y2_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    public LuaValue getXmZ1(LuaValue luaValue) {
        xm_z1State st = new xm_z1State();
        st.v4o = this;
        st.v5o = luaValue;
        return xm_z1_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_z1_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_z1State {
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
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
    }

    private LuaValue xm_z1_run(xm_z1State st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 24) {
                done = xm_z1_c0(st);
            }
            else {
                done = xm_z1_c0(st);
            }
            if (done) {
                return (LuaValue) st.resultO;
            }
        }
    }

    private boolean xm_z1_c0(xm_z1State st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = (((LuaValue) st.v5o).isM1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 2:
                        st.intValue = 2;
                        if (st.v0i != 0 || st.v0o != null) {
                            st.intValue = 6;
                            continue;
                        }
                    case 3:
                        st.intValue = 3;
                        st.tmpO = super.getXmZ1((LuaValue) st.v5o);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 4:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 5:
                        st.intValue = 5;
                        st.intValue = 23;
                        continue;
                    case 6:
                        st.intValue = 6;
                        st.tmpI = (((LuaValue) st.v5o).isXmK1()) ? 1 : 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 7:
                        st.v0i = st.tmpI;
                        st.v0j = 0L;
                        st.v0o = null;
                        st.v0d = 0.0;
                    case 8:
                        st.intValue = 8;
                        if (st.v0i == 0 && st.v0o == null) {
                            st.intValue = 16;
                            continue;
                        }
                    case 9:
                        st.intValue = 9;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 10:
                        st.intValue = 10;
                        st.tmpJ = ((LuaValue) st.v5o).getXmZ22();
                        st.tmpI = 0;
                        st.tmpO = null;
                    case 11:
                        st.v2j = st.tmpJ;
                        st.v2d = Double.longBitsToDouble(st.v2j);
                        st.v2i = 0;
                        st.v2o = null;
                    case 12:
                        st.v0j = st.v0j * st.v2j;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 13:
                        st.intValue = 13;
                        st.tmpO = LuaLong.getXmI2(st.v0j);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 14:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 15:
                        st.intValue = 15;
                        st.intValue = 23;
                        continue;
                    case 16:
                        st.intValue = 16;
                        st.v0j = ((LuaLong) st.v4o).longValue6;
                        st.v0d = Double.longBitsToDouble(st.v0j);
                        st.v0i = 0;
                        st.v0o = null;
                    case 17:
                        st.v0d = (double) st.v0j;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 18:
                        st.intValue = 18;
                        st.tmpD = ((LuaValue) st.v5o).getDoubleValue2();
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 19:
                        st.v2d = st.tmpD;
                        st.v2j = Double.doubleToRawLongBits(st.v2d);
                        st.v2i = 0;
                        st.v2o = null;
                    case 20:
                        st.v0d = st.v0d * st.v2d;
                        st.v0j = Double.doubleToRawLongBits(st.v0d);
                        st.v0i = 0;
                        st.v0o = null;
                    case 21:
                        st.intValue = 21;
                        st.tmpO = LuaValue.getLuaNumber2(st.v0d);
                        st.tmpI = 0;
                        st.tmpJ = 0L;
                    case 22:
                        st.v5o = st.tmpO;
                        st.v5i = 0;
                        st.v5j = 0L;
                        st.v5d = 0.0;
                    case 23:
                        st.intValue = 23;
                        st.resultO = st.v5o;
                        st.resultI = 0;
                        st.resultJ = 0L;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_z1_handler(st.intValue, e);
            if (h < 0) {
                xm_z1_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_z1_ctypes = {
    };
    private static final int[] xm_z1_handlers = {
        
    };
    private static int xm_z1_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_z1_handlers.length; i += 4) {
            if (pc < xm_z1_handlers[i] || pc >= xm_z1_handlers[i + 1]) {
                continue;
            }
            int ti = xm_z1_handlers[i + 3];
            if (ti < 0 || xm_z1_ctypes[ti].isInstance(obj)) {
                return xm_z1_handlers[i + 2];
            }
        }
        return -1;
    }

    @Override
    /* ------------------------------------------------------------- *
     *  .method public z2()J
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    public long getXmZ22() {
        xm_z2State st = new xm_z2State();
        st.v2o = this;
        return xm_z2_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_z2_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_z2State {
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
    }

    private static long xm_z2_run(xm_z2State st) {
        int pc = st.intValue;
        long resultJ = st.resultJ;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0j = ((LuaLong) v2o).longValue6;
                    resultJ = v0j;
                    return resultJ;
                }
            }
            } catch (Throwable e) {
                int h = xm_z2_handler(pc, e);
                if (h < 0) {
                    xm_z2_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_z2_ctypes = {
    };
    private static final int[] xm_z2_handlers = {
        
    };
    private static int xm_z2_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_z2_handlers.length; i += 4) {
            if (pc < xm_z2_handlers[i] || pc >= xm_z2_handlers[i + 1]) {
                continue;
            }
            int ti = xm_z2_handlers[i + 3];
            if (ti < 0 || xm_z2_ctypes[ti].isInstance(obj)) {
                return xm_z2_handlers[i + 2];
            }
        }
        return -1;
    }
}

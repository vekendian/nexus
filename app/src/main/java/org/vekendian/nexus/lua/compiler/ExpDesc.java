package org.vekendian.nexus.lua.compiler;

import org.vekendian.nexus.lua.LuaValue;



class ExpDesc {

    int kind;

    final ExpDescValue value = new ExpDescValue();

    final IntPtr trueJumps = new IntPtr();

    final IntPtr falseJumps = new IntPtr();

    ExpDesc() {
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    boolean hasJumps() {
        xm_aState st = new xm_aState();
        st.v2o = this;
        return xm_a_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_a_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_aState {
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

    private static boolean xm_a_run(xm_aState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((ExpDesc) v2o).trueJumps;
                    pc = 1;
                    v0i = ((IntPtr) v0o).intValue;
                    v0o = null;
                    pc = 2;
                    v1o = ((ExpDesc) v2o).falseJumps;
                    pc = 3;
                    v1i = ((IntPtr) v1o).intValue;
                    v1o = null;
                    M8: {
                        if ((v0i == v1i && v0o == v1o)) {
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
                int h = xm_a_handler(pc, e);
                if (h < 0) {
                    xm_a_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_a_ctypes = {
    };
    private static final int[] xm_a_handlers = {
        
    };
    private static int xm_a_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_a_handlers.length; i += 4) {
            if (pc < xm_a_handlers[i] || pc >= xm_a_handlers[i + 1]) {
                continue;
            }
            int ti = xm_a_handlers[i + 3];
            if (ti < 0 || xm_a_ctypes[ti].isInstance(obj)) {
                return xm_a_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    void init(int v3i, int v4i) {
        xm_bState st = new xm_bState();
        st.v2o = this;
        st.v3i = v3i;
        st.v4i = v4i;
        xm_b_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_b_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_bState {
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
    }

    private static void xm_b_run(xm_bState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((ExpDesc) v2o).falseJumps;
                    v1i = 0xffffffff;
                    pc = 2;
                    ((IntPtr) v0o).intValue = v1i;
                    pc = 3;
                    v0o = ((ExpDesc) v2o).trueJumps;
                    pc = 4;
                    ((IntPtr) v0o).intValue = v1i;
                    pc = 5;
                    ((ExpDesc) v2o).kind = v3i;
                    pc = 6;
                    v3o = ((ExpDesc) v2o).value;
                    pc = 7;
                    ((ExpDescValue) v3o).info = v4i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_b_handler(pc, e);
                if (h < 0) {
                    xm_b_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_b_ctypes = {
    };
    private static final int[] xm_b_handlers = {
        
    };
    private static int xm_b_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_b_handlers.length; i += 4) {
            if (pc < xm_b_handlers[i] || pc >= xm_b_handlers[i + 1]) {
                continue;
            }
            int ti = xm_b_handlers[i + 3];
            if (ti < 0 || xm_b_ctypes[ti].isInstance(obj)) {
                return xm_b_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    boolean isNumeral() {
        xm_cState st = new xm_cState();
        st.v2o = this;
        return xm_c_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_c_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_cState {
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

    private static boolean xm_c_run(xm_cState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0i = ((ExpDesc) v2o).kind;
                    v0o = null;
                    v1i = 5;
                    v1o = null;
                    M13: {
                        M12: {
                            if ((v0i != v1i || v0o != v1o)) {
                                break M12;
                            } else {
                                pc = 3;
                                v0o = ((ExpDesc) v2o).trueJumps;
                                pc = 4;
                                v0i = ((IntPtr) v0o).intValue;
                                v0o = null;
                                v1i = 0xffffffff;
                                v1o = null;
                                if ((v0i != v1i || v0o != v1o)) {
                                    break M12;
                                } else {
                                    pc = 7;
                                    v0o = ((ExpDesc) v2o).falseJumps;
                                    pc = 8;
                                    v0i = ((IntPtr) v0o).intValue;
                                    v0o = null;
                                    if ((v0i != v1i || v0o != v1o)) {
                                        break M12;
                                    } else {
                                        v0i = 1;
                                        break M13;
                                    }
                                }
                            }
                        }
                        v0i = 0;
                        break M13;
                    }
                    resultI = v0i;
                    return resultI != 0;
                }
            }
            } catch (Throwable e) {
                int h = xm_c_handler(pc, e);
                if (h < 0) {
                    xm_c_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_c_ctypes = {
    };
    private static final int[] xm_c_handlers = {
        
    };
    private static int xm_c_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_c_handlers.length; i += 4) {
            if (pc < xm_c_handlers[i] || pc >= xm_c_handlers[i + 1]) {
                continue;
            }
            int ti = xm_c_handlers[i + 3];
            if (ti < 0 || xm_c_ctypes[ti].isInstance(obj)) {
                return xm_c_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine (dex: public d(Lgg_g/g$k;)V); original bytecode is overlaid at build time (tools/overlay).
    public void copyFrom(ExpDesc v3o) {
        xm_dState st = new xm_dState();
        st.v2o = this;
        st.v3o = v3o;
        xm_d_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_d_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_dState {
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

    private static void xm_d_run(xm_dState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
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
                    v0o = ((ExpDesc) v2o).falseJumps;
                    pc = 1;
                    v1o = ((ExpDesc) v3o).falseJumps;
                    pc = 2;
                    v1i = ((IntPtr) v1o).intValue;
                    pc = 3;
                    ((IntPtr) v0o).intValue = v1i;
                    pc = 4;
                    v0i = ((ExpDesc) v3o).kind;
                    pc = 5;
                    ((ExpDesc) v2o).kind = v0i;
                    pc = 6;
                    v0o = ((ExpDesc) v2o).trueJumps;
                    pc = 7;
                    v1o = ((ExpDesc) v3o).trueJumps;
                    pc = 8;
                    v1i = ((IntPtr) v1o).intValue;
                    pc = 9;
                    ((IntPtr) v0o).intValue = v1i;
                    pc = 10;
                    v0o = ((ExpDesc) v2o).value;
                    pc = 11;
                    v3o = ((ExpDesc) v3o).value;
                    pc = 12;
                    v1o = ((ExpDescValue) v3o).numberValue;
                    pc = 13;
                    ((ExpDescValue) v0o).numberValue = (LuaValue) v1o;
                    pc = 14;
                    v1i = ((ExpDescValue) v3o).indexKey;
                    pc = 15;
                    ((ExpDescValue) v0o).indexKey = (short) v1i;
                    pc = 16;
                    v1i = ((ExpDescValue) v3o).indexTable;
                    pc = 17;
                    ((ExpDescValue) v0o).indexTable = (short) v1i;
                    pc = 18;
                    v1i = ((ExpDescValue) v3o).indexTableKind;
                    pc = 19;
                    ((ExpDescValue) v0o).indexTableKind = (short) v1i;
                    pc = 20;
                    v3i = ((ExpDescValue) v3o).info;
                    pc = 21;
                    ((ExpDescValue) v0o).info = v3i;
                    return;
                }
            }
            } catch (Throwable e) {
                int h = xm_d_handler(pc, e);
                if (h < 0) {
                    xm_d_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_d_ctypes = {
    };
    private static final int[] xm_d_handlers = {
        
    };
    private static int xm_d_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_d_handlers.length; i += 4) {
            if (pc < xm_d_handlers[i] || pc >= xm_d_handlers[i + 1]) {
                continue;
            }
            int ti = xm_d_handlers[i + 3];
            if (ti < 0 || xm_d_ctypes[ti].isInstance(obj)) {
                return xm_d_handlers[i + 2];
            }
        }
        return -1;
    }
}

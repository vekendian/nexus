package org.vekendian.nexus.lua.compiler;

import org.vekendian.nexus.lua.LuaLong;
import org.vekendian.nexus.lua.LuaValue;



class ExpDescValue {

    short indexKey;

    short indexTable;

    short indexTableKind;

    LuaValue numberValue;

    int info;

    ExpDescValue() {
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public LuaValue getNumberValue() {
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
        Object v2o;
    }

    private static LuaValue xm_a_run(xm_aState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((ExpDescValue) v2o).numberValue;
                    v0i = 0;
                    M6: {
                        if ((v0o != null || v0i != 0)) {
                            break M6;
                        } else {
                            pc = 2;
                            v0i = ((ExpDescValue) v2o).info;
                            v0j = v0i;
                            pc = 4;
                            tmpO = LuaLong.getXmI2(v0j);
                            v0o = tmpO;
                            break M6;
                        }
                    }
                    resultO = v0o;
                    return (LuaValue) resultO;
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

    // Translated state machine (dex: public b(Lluaj/LuaValue;)V); original bytecode is overlaid at build time (tools/overlay).
    public void setNumberValue(LuaValue luaValue) {
        xm_bState st = new xm_bState();
        st.v0o = this;
        st.v1o = luaValue;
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
        Object v0o;
        Object v1o;
    }

    private static void xm_b_run(xm_bState st) {
        int pc = st.intValue;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    ((ExpDescValue) v0o).numberValue = (LuaValue) v1o;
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
}

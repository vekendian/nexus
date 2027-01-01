package org.vekendian.nexus.lua.compiler;

import org.vekendian.nexus.lua.asm.LasmFunction;



public class LasmFuncState extends LuaValueHelper2 {
    final LasmFunction bVar2;

    public LasmFuncState(LasmFunction assembler) {
        this.bVar2 = assembler;
        this.luaStringHelper2 = new LuaStringHelper2(null, null);
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    @Override
    int code(int v1i, int v2i) {
        xm_SState st = new xm_SState();
        st.v0o = this;
        st.v1i = v1i;
        st.v2i = v2i;
        return xm_S_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_S_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_SState {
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
    }

    private static int xm_S_run(xm_SState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v2o = ((LasmFuncState) v0o).bVar2;
                    pc = 1;
                    tmpI = ((LasmFunction) v2o).emitInstruction(v1i);
                    v1i = tmpI;
                    resultI = v1i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_S_handler(pc, e);
                if (h < 0) {
                    xm_S_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_S_ctypes = {
    };
    private static final int[] xm_S_handlers = {
        
    };
    private static int xm_S_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_S_handlers.length; i += 4) {
            if (pc < xm_S_handlers[i] || pc >= xm_S_handlers[i + 1]) {
                continue;
            }
            int ti = xm_S_handlers[i + 3];
            if (ti < 0 || xm_S_ctypes[ti].isInstance(obj)) {
                return xm_S_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    @Override
    public int codeABC(int v1i, int v2i, int v3i, int v4i) {
        xm_TState st = new xm_TState();
        st.v0o = this;
        st.v1i = v1i;
        st.v2i = v2i;
        st.v3i = v3i;
        st.v4i = v4i;
        return xm_T_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_T_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_TState {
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
        int v3i;
        int v4i;
    }

    private int xm_T_run(xm_TState st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 3) {
                done = xm_T_c0(st);
            }
            else {
                done = xm_T_c0(st);
            }
            if (done) {
                return st.resultI;
            }
        }
    }

    private boolean xm_T_c0(xm_TState st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = super.codeABC(st.v1i, st.v2i, st.v3i, st.v4i);
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v1i = st.tmpI;
                        st.v1j = 0L;
                        st.v1o = null;
                        st.v1d = 0.0;
                    case 2:
                        st.intValue = 2;
                        st.resultI = st.v1i;
                        st.resultJ = 0L;
                        st.resultO = null;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_T_handler(st.intValue, e);
            if (h < 0) {
                xm_T_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_T_ctypes = {
    };
    private static final int[] xm_T_handlers = {
        
    };
    private static int xm_T_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_T_handlers.length; i += 4) {
            if (pc < xm_T_handlers[i] || pc >= xm_T_handlers[i + 1]) {
                continue;
            }
            int ti = xm_T_handlers[i + 3];
            if (ti < 0 || xm_T_ctypes[ti].isInstance(obj)) {
                return xm_T_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    @Override
    public int codeABx(int v1i, int v2i, int v3i) {
        xm_UState st = new xm_UState();
        st.v0o = this;
        st.v1i = v1i;
        st.v2i = v2i;
        st.v3i = v3i;
        return xm_U_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_U_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_UState {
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
        int v3i;
    }

    private int xm_U_run(xm_UState st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 3) {
                done = xm_U_c0(st);
            }
            else {
                done = xm_U_c0(st);
            }
            if (done) {
                return st.resultI;
            }
        }
    }

    private boolean xm_U_c0(xm_UState st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = super.codeABx(st.v1i, st.v2i, st.v3i);
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v1i = st.tmpI;
                        st.v1j = 0L;
                        st.v1o = null;
                        st.v1d = 0.0;
                    case 2:
                        st.intValue = 2;
                        st.resultI = st.v1i;
                        st.resultJ = 0L;
                        st.resultO = null;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_U_handler(st.intValue, e);
            if (h < 0) {
                xm_U_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_U_ctypes = {
    };
    private static final int[] xm_U_handlers = {
        
    };
    private static int xm_U_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_U_handlers.length; i += 4) {
            if (pc < xm_U_handlers[i] || pc >= xm_U_handlers[i + 1]) {
                continue;
            }
            int ti = xm_U_handlers[i + 3];
            if (ti < 0 || xm_U_ctypes[ti].isInstance(obj)) {
                return xm_U_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    @Override
    public int codeAsBx(int v1i, int v2i, int v3i) {
        xm_VState st = new xm_VState();
        st.v0o = this;
        st.v1i = v1i;
        st.v2i = v2i;
        st.v3i = v3i;
        return xm_V_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_V_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_VState {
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
        int v3i;
    }

    private int xm_V_run(xm_VState st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 3) {
                done = xm_V_c0(st);
            }
            else {
                done = xm_V_c0(st);
            }
            if (done) {
                return st.resultI;
            }
        }
    }

    private boolean xm_V_c0(xm_VState st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = super.codeAsBx(st.v1i, st.v2i, st.v3i);
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v1i = st.tmpI;
                        st.v1j = 0L;
                        st.v1o = null;
                        st.v1d = 0.0;
                    case 2:
                        st.intValue = 2;
                        st.resultI = st.v1i;
                        st.resultJ = 0L;
                        st.resultO = null;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_V_handler(st.intValue, e);
            if (h < 0) {
                xm_V_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_V_ctypes = {
    };
    private static final int[] xm_V_handlers = {
        
    };
    private static int xm_V_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_V_handlers.length; i += 4) {
            if (pc < xm_V_handlers[i] || pc >= xm_V_handlers[i + 1]) {
                continue;
            }
            int ti = xm_V_handlers[i + 3];
            if (ti < 0 || xm_V_ctypes[ti].isInstance(obj)) {
                return xm_V_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    @Override
    public int codeK(int v1i, int v2i) {
        xm_WState st = new xm_WState();
        st.v0o = this;
        st.v1i = v1i;
        st.v2i = v2i;
        return xm_W_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_W_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_WState {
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

    private int xm_W_run(xm_WState st) {
        while (true) {
            boolean done;
            int pc = st.intValue;
            if (pc < 3) {
                done = xm_W_c0(st);
            }
            else {
                done = xm_W_c0(st);
            }
            if (done) {
                return st.resultI;
            }
        }
    }

    private boolean xm_W_c0(xm_WState st) {
        try {
            while (true) {
                switch (st.intValue) {
                    case 0:
                        st.intValue = 0;
                        st.tmpI = super.codeK(st.v1i, st.v2i);
                        st.tmpJ = 0L;
                        st.tmpO = null;
                    case 1:
                        st.v1i = st.tmpI;
                        st.v1j = 0L;
                        st.v1o = null;
                        st.v1d = 0.0;
                    case 2:
                        st.intValue = 2;
                        st.resultI = st.v1i;
                        st.resultJ = 0L;
                        st.resultO = null;
                        st.resultD = 0.0;
                        return true;
                    default:
                        return false;
                }
            }
        } catch (Throwable e) {
            int h = xm_W_handler(st.intValue, e);
            if (h < 0) {
                xm_W_rethrow(e);
            }
            st.throwable = e;
            st.intValue = h;
            return false;
        }
    }

    private static final Class<?>[] xm_W_ctypes = {
    };
    private static final int[] xm_W_handlers = {
        
    };
    private static int xm_W_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_W_handlers.length; i += 4) {
            if (pc < xm_W_handlers[i] || pc >= xm_W_handlers[i + 1]) {
                continue;
            }
            int ti = xm_W_handlers[i + 3];
            if (ti < 0 || xm_W_ctypes[ti].isInstance(obj)) {
                return xm_W_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine (dex: public o1(III)V); original bytecode is overlaid at build time (tools/overlay).
    public void codeSetList(int v3i, int v4i, int v5i) {
        xm_o1State st = new xm_o1State();
        st.v2o = this;
        st.v3i = v3i;
        st.v4i = v4i;
        st.v5i = v5i;
        xm_o1_run(st);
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
        int v5i;
    }

    private static void xm_o1_run(xm_o1State st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        int v5i = st.v5i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 511;
                    v1i = 36;
                    M10: {
                        if (v5i > v0i) {
                            v0i = 0;
                            pc = 6;
                            tmpI = ((LasmFuncState) v2o).codeABC(v1i, v3i, v4i, v0i);
                            pc = 7;
                            v3o = ((LuaValueHelper2) v2o).luaStringHelper2;
                            pc = 8;
                            v3i = ((LuaStringHelper2) v3o).intValue8;
                            pc = 9;
                            tmpI = ((LasmFuncState) v2o).code(v5i, v3i);
                            break M10;
                        } else {
                            pc = 3;
                            tmpI = ((LasmFuncState) v2o).codeABC(v1i, v3i, v4i, v5i);
                            break M10;
                        }
                    }
                    return;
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
}

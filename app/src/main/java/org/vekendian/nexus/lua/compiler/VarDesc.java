package org.vekendian.nexus.lua.compiler;

class VarDesc {

    final short shortValue;

    VarDesc(int index) {
        this.shortValue = (short) index;
    }

    // Translated state machine (dex: public toString()Ljava/lang/String;); original bytecode is overlaid at build time (tools/overlay).
    public String toString() {
        xm_toStringState st = new xm_toStringState();
        st.v2o = this;
        return xm_toString_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_toString_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_toStringState {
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

    private static String xm_toString_run(xm_toStringState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 1;
                    v0o = new StringBuilder();
                    v1o = "Vardesc [idx=";
                    pc = 3;
                    tmpO = ((StringBuilder) v0o).append((String) v1o);
                    pc = 4;
                    v1i = ((VarDesc) v2o).shortValue;
                    pc = 5;
                    tmpO = ((StringBuilder) v0o).append(v1i);
                    v1i = 93;
                    pc = 7;
                    tmpO = ((StringBuilder) v0o).append((char) v1i);
                    pc = 8;
                    tmpO = ((StringBuilder) v0o).toString();
                    v0o = tmpO;
                    resultO = v0o;
                    return (String) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_toString_handler(pc, e);
                if (h < 0) {
                    xm_toString_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_toString_ctypes = {
    };
    private static final int[] xm_toString_handlers = {
        
    };
    private static int xm_toString_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_toString_handlers.length; i += 4) {
            if (pc < xm_toString_handlers[i] || pc >= xm_toString_handlers[i + 1]) {
                continue;
            }
            int ti = xm_toString_handlers[i + 3];
            if (ti < 0 || xm_toString_ctypes[ti].isInstance(obj)) {
                return xm_toString_handlers[i + 2];
            }
        }
        return -1;
    }
}

package org.vekendian.nexus.lua.compiler;

class CharBufferSequence implements CharSequence {

    char[] chars;

    int count;

    CharBufferSequence() {
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    @Override
    public char charAt(int index) {
        xm_charAtState st = new xm_charAtState();
        st.v1o = this;
        st.v2i = index;
        return xm_charAt_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_charAt_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_charAtState {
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

    private static char xm_charAt_run(xm_charAtState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    v0o = ((CharBufferSequence) v1o).chars;
                    pc = 1;
                    v2i = ((char[]) v0o)[v2i];
                    resultI = v2i;
                    return (char) resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_charAt_handler(pc, e);
                if (h < 0) {
                    xm_charAt_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_charAt_ctypes = {
    };
    private static final int[] xm_charAt_handlers = {
        
    };
    private static int xm_charAt_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_charAt_handlers.length; i += 4) {
            if (pc < xm_charAt_handlers[i] || pc >= xm_charAt_handlers[i + 1]) {
                continue;
            }
            int ti = xm_charAt_handlers[i + 3];
            if (ti < 0 || xm_charAt_ctypes[ti].isInstance(obj)) {
                return xm_charAt_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    @Override
    public int length() {
        xm_lengthState st = new xm_lengthState();
        st.v1o = this;
        return xm_length_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_length_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_lengthState {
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

    private static int xm_length_run(xm_lengthState st) {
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
                    v0i = ((CharBufferSequence) v1o).count;
                    resultI = v0i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_length_handler(pc, e);
                if (h < 0) {
                    xm_length_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_length_ctypes = {
    };
    private static final int[] xm_length_handlers = {
        
    };
    private static int xm_length_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_length_handlers.length; i += 4) {
            if (pc < xm_length_handlers[i] || pc >= xm_length_handlers[i + 1]) {
                continue;
            }
            int ti = xm_length_handlers[i + 3];
            if (ti < 0 || xm_length_ctypes[ti].isInstance(obj)) {
                return xm_length_handlers[i + 2];
            }
        }
        return -1;
    }

    // Translated state machine (dex: public subSequence(II)Ljava/lang/CharSequence;); original bytecode is overlaid at build time (tools/overlay).
    @Override
    public CharSequence subSequence(int start, int end) {
        xm_subSequenceState st = new xm_subSequenceState();
        st.v0o = this;
        st.v1i = start;
        st.v2i = end;
        return xm_subSequence_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_subSequence_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_subSequenceState {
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

    private static CharSequence xm_subSequence_run(xm_subSequenceState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Throwable throwable = st.throwable;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v1o = null;
                    resultO = v1o;
                    return (CharSequence) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_subSequence_handler(pc, e);
                if (h < 0) {
                    xm_subSequence_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }

    private static final Class<?>[] xm_subSequence_ctypes = {
    };
    private static final int[] xm_subSequence_handlers = {
        
    };
    private static int xm_subSequence_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_subSequence_handlers.length; i += 4) {
            if (pc < xm_subSequence_handlers[i] || pc >= xm_subSequence_handlers[i + 1]) {
                continue;
            }
            int ti = xm_subSequence_handlers[i + 3];
            if (ti < 0 || xm_subSequence_ctypes[ti].isInstance(obj)) {
                return xm_subSequence_handlers[i + 2];
            }
        }
        return -1;
    }
}

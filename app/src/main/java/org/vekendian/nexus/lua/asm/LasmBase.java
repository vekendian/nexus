package org.vekendian.nexus.lua.asm;


import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Array;

import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.runtime.LuaBuffer;
import org.vekendian.nexus.lua.support.LasmParseException;
import org.vekendian.nexus.lua.support.LasmToken;
import org.vekendian.nexus.lua.support.LasmTokenException;


/** Base of the LASM (Lua assembler) parser: operand checks, literal parsing and error-context helpers. */
public abstract class LasmBase {
    static void checkRegisterRange(LasmRegisterOperand v0o, LasmRegisterOperand v1o, int v2i) {
        xm_aState st = new xm_aState();
        st.v0o = v0o;
        st.v1o = v1o;
        st.v2i = v2i;
        xm_a_run(st);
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
        Object v0o;
        Object v1o;
        int v2i;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_a_run(xm_aState st) {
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

    static void requireSameRegister(LasmRegisterOperand v3o, LasmRegisterOperand v4o) throws LasmTokenException {
        xm_bState st = new xm_bState();
        st.v3o = v3o;
        st.v4o = v4o;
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static void xm_b_run(xm_bState st) {
        int pc = st.intValue;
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
                    v0i = ((LasmOperand) v3o).intValue13;
                    v0o = null;
                    pc = 1;
                    v1i = ((LasmOperand) v4o).intValue13;
                    v1o = null;
                    if ((v0i != v1i || v0o != v1o)) {
                        pc = 5;
                        v4o = ((LasmOperand) v4o).fVar13;
                        pc = 7;
                        v1o = new StringBuilder();
                        v2o = "Register must be ";
                        pc = 9;
                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                        pc = 10;
                        v3o = ((LasmOperand) v3o).fVar13;
                        pc = 11;
                        v3o = ((LasmToken) v3o).text;
                        pc = 12;
                        tmpO = ((StringBuilder) v1o).append((String) v3o);
                        pc = 13;
                        tmpO = ((StringBuilder) v1o).toString();
                        v3o = tmpO;
                        pc = 15;
                        v0o = new LasmTokenException((LasmToken) v4o, (String) v3o);
                        pc = 16;
                        throw (Throwable) v0o;
                    } else {
                        return;
                    }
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

    public static String getErrorLineHint(Throwable v6o, String v7o, boolean z) throws IOException {
        xm_cState st = new xm_cState();
        st.v6o = v6o;
        st.v7o = v7o;
        st.v8i = (z ? 1 : 0);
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
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static String xm_c_run(xm_cState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = (v6o instanceof LasmTokenException) ? 1 : 0;
                    v0o = null;
                    v1i = 0;
                    M22: {
                        M5: {
                            if (v0i == 0 && v0o == null) {
                                v0i = (v6o instanceof LasmParseException) ? 1 : 0;
                                v0o = null;
                                if (v0i == 0 && v0o == null) {
                                    v0i = (v6o instanceof LasmLexicalError) ? 1 : 0;
                                    v0o = null;
                                    if (v0i == 0 && v0o == null) {
                                        v6i = 0;
                                        v0i = 0;
                                        v0o = null;
                                        break M22;
                                    } else {
                                        v6o = (LasmLexicalError) v6o;
                                        pc = 17;
                                        v0i = ((LasmLexicalError) v6o).intValue2;
                                        v0o = null;
                                        pc = 18;
                                        v6i = ((LasmLexicalError) v6o).intValue3;
                                        break M22;
                                    }
                                } else {
                                    v6o = (LasmParseException) v6o;
                                    pc = 11;
                                    v6o = ((LasmParseException) v6o).fVar3;
                                    pc = 12;
                                    v6o = ((LasmToken) v6o).dataF;
                                    break M5;
                                }
                            } else {
                                v6o = (LasmTokenException) v6o;
                                pc = 4;
                                v6o = ((LasmParseException) v6o).fVar3;
                                break M5;
                            }
                        }
                        pc = 5;
                        v0i = ((LasmToken) v6o).intValue2;
                        v0o = null;
                        pc = 6;
                        v6i = ((LasmToken) v6o).intValue3;
                        break M22;
                    }
                    v2o = "";
                    M73: {
                        if (v0i <= 0) {
                            break M73;
                        } else {
                            pc = 27;
                            v5o = new FileInputStream((String) v7o);
                            pc = 28;
                            v4o = new InputStreamReader((InputStream) v5o);
                            pc = 29;
                            v3o = new BufferedReader((Reader) v4o);
                            v7i = 0;
                            L31: while (true) {
                                pc = 31;
                                tmpO = ((BufferedReader) v3o).readLine();
                                v4o = tmpO;
                                v4i = 0;
                                M72: {
                                    if ((v4o == null && v4i == 0)) {
                                        break M72;
                                    } else {
                                        v7i = v7i + 1;
                                        v7o = null;
                                        if ((v7i != v0i || v7o != v0o)) {
                                            continue L31;
                                        } else {
                                            v7o = "\n";
                                            M51: {
                                                if (v8i == 0 && v8o == null) {
                                                    pc = 56;
                                                    v8o = new StringBuilder();
                                                    pc = 57;
                                                    tmpO = ((StringBuilder) v8o).append((String) v7o);
                                                    pc = 58;
                                                    tmpO = ((StringBuilder) v8o).append((String) v4o);
                                                    pc = 59;
                                                    tmpO = ((StringBuilder) v8o).append((String) v7o);
                                                    v6i = v6i + 0xffffffff;
                                                    pc = 62;
                                                    v6o = new char[v6i];
                                                    pc = 63;
                                                    v7o = new String((char[]) v6o);
                                                    v6o = "\u0000";
                                                    v0o = "_";
                                                    pc = 66;
                                                    tmpO = ((String) v7o).replace((CharSequence) v6o, (CharSequence) v0o);
                                                    v6o = tmpO;
                                                    pc = 68;
                                                    tmpO = ((StringBuilder) v8o).append((String) v6o);
                                                    v6o = "^\n";
                                                    pc = 70;
                                                    tmpO = ((StringBuilder) v8o).append((String) v6o);
                                                    break M51;
                                                } else {
                                                    pc = 39;
                                                    v8o = new StringBuilder();
                                                    pc = 40;
                                                    tmpO = ((StringBuilder) v8o).append((String) v7o);
                                                    v6i = v6i + 0xffffffff;
                                                    pc = 42;
                                                    tmpO = ((String) v4o).substring(v1i, v6i);
                                                    v0o = tmpO;
                                                    pc = 44;
                                                    tmpO = ((StringBuilder) v8o).append((String) v0o);
                                                    v0i = 8291;
                                                    pc = 46;
                                                    tmpO = ((StringBuilder) v8o).append((char) v0i);
                                                    pc = 47;
                                                    tmpO = ((String) v4o).substring(v6i);
                                                    v6o = tmpO;
                                                    pc = 49;
                                                    tmpO = ((StringBuilder) v8o).append((String) v6o);
                                                    pc = 50;
                                                    tmpO = ((StringBuilder) v8o).append((String) v7o);
                                                    break M51;
                                                }
                                            }
                                            pc = 51;
                                            tmpO = ((StringBuilder) v8o).toString();
                                            v6o = tmpO;
                                            v2o = v6o;
                                            break M72;
                                        }
                                    }
                                }
                                pc = 72;
                                ((BufferedReader) v3o).close();
                                break M73;
                            }
                        }
                    }
                    resultO = v2o;
                    return (String) resultO;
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

    static int parseHexInt(LasmToken v4o) throws LasmTokenException {
        xm_dState st = new xm_dState();
        st.v4o = v4o;
        return xm_d_run(st);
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static int xm_d_run(xm_dState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        long tmpJ = st.tmpJ;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                case 9: {
                    v0o = throwable;
                    pc = 12;
                    v2o = new StringBuilder();
                    v3o = "Failed parse '";
                    pc = 14;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    pc = 15;
                    v3o = ((LasmToken) v4o).text;
                    pc = 16;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    v3o = "' as hex";
                    pc = 18;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    pc = 19;
                    tmpO = ((StringBuilder) v2o).toString();
                    v2o = tmpO;
                    pc = 21;
                    v1o = new LasmTokenException((LasmToken) v4o, (String) v2o, (Throwable) v0o);
                    pc = 22;
                    throw (Throwable) v1o;
                }
                default: {
                    pc = 0;
                    v0o = ((LasmToken) v4o).text;
                    v1i = 2;
                    pc = 2;
                    tmpO = ((String) v0o).substring(v1i);
                    v0o = tmpO;
                    v1i = 16;
                    pc = 5;
                    tmpJ = Long.parseLong((String) v0o, v1i);
                    v0j = tmpJ;
                    v4i = (int) v0j;
                    resultI = v4i;
                    return resultI;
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
        NumberFormatException.class
    };
    private static final int[] xm_d_handlers = {
        0, 7, 9, 0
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

    static int parseInt(LasmToken v1o) {
        xm_eState st = new xm_eState();
        st.v1o = v1o;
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
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static int xm_e_run(xm_eState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    pc = 1;
                    tmpI = LasmBase.parseIntFrom((LasmToken) v1o, v0i);
                    v1i = tmpI;
                    resultI = v1i;
                    return resultI;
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

    static int parseIntFrom(LasmToken v3o, int v4i) throws LasmTokenException {
        xm_fState st = new xm_fState();
        st.v3o = v3o;
        st.v4i = v4i;
        return xm_f_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_f_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_fState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static int xm_f_run(xm_fState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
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
                case 6: {
                    v4o = throwable;
                    pc = 9;
                    v1o = new StringBuilder();
                    v2o = "Failed parse '";
                    pc = 11;
                    tmpO = ((StringBuilder) v1o).append((String) v2o);
                    pc = 12;
                    v2o = ((LasmToken) v3o).text;
                    pc = 13;
                    tmpO = ((StringBuilder) v1o).append((String) v2o);
                    v2o = "' as integer";
                    pc = 15;
                    tmpO = ((StringBuilder) v1o).append((String) v2o);
                    pc = 16;
                    tmpO = ((StringBuilder) v1o).toString();
                    v1o = tmpO;
                    pc = 18;
                    v0o = new LasmTokenException((LasmToken) v3o, (String) v1o, (Throwable) v4o);
                    pc = 19;
                    throw (Throwable) v0o;
                }
                default: {
                    pc = 0;
                    v0o = ((LasmToken) v3o).text;
                    pc = 1;
                    tmpO = ((String) v0o).substring(v4i);
                    v4o = tmpO;
                    pc = 3;
                    tmpI = Integer.parseInt((String) v4o);
                    v3i = tmpI;
                    v3o = null;
                    resultI = v3i;
                    return resultI;
                }
            }
            } catch (Throwable e) {
                int h = xm_f_handler(pc, e);
                if (h < 0) {
                    xm_f_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_f_ctypes = {
        NumberFormatException.class
    };
    private static final int[] xm_f_handlers = {
        0, 5, 6, 0
    };
    private static int xm_f_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_f_handlers.length; i += 4) {
            if (pc < xm_f_handlers[i] || pc >= xm_f_handlers[i + 1]) {
                continue;
            }
            int ti = xm_f_handlers[i + 3];
            if (ti < 0 || xm_f_ctypes[ti].isInstance(obj)) {
                return xm_f_handlers[i + 2];
            }
        }
        return -1;
    }

    static int parseIntUpTo(LasmToken v4o, int v5i) throws LasmTokenException {
        xm_gState st = new xm_gState();
        st.v4o = v4o;
        st.v5i = v5i;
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static int xm_g_run(xm_gState st) {
        int pc = st.intValue;
        int resultI = st.resultI;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0i = 0;
                    pc = 1;
                    tmpI = LasmBase.parseIntFrom((LasmToken) v4o, v0i);
                    v0i = tmpI;
                    if (v0i > v5i) {
                        pc = 7;
                        v2o = new StringBuilder();
                        v3o = "'";
                        pc = 9;
                        tmpO = ((StringBuilder) v2o).append((String) v3o);
                        pc = 10;
                        v3o = ((LasmToken) v4o).text;
                        pc = 11;
                        tmpO = ((StringBuilder) v2o).append((String) v3o);
                        v3o = "' parsed as ";
                        pc = 13;
                        tmpO = ((StringBuilder) v2o).append((String) v3o);
                        pc = 14;
                        tmpO = ((StringBuilder) v2o).append(v0i);
                        v0o = " out of possible range [0; ";
                        pc = 16;
                        tmpO = ((StringBuilder) v2o).append((String) v0o);
                        pc = 17;
                        tmpO = ((StringBuilder) v2o).append(v5i);
                        v5o = "]";
                        pc = 19;
                        tmpO = ((StringBuilder) v2o).append((String) v5o);
                        pc = 20;
                        tmpO = ((StringBuilder) v2o).toString();
                        v5o = tmpO;
                        pc = 22;
                        v1o = new LasmTokenException((LasmToken) v4o, (String) v5o);
                        pc = 23;
                        throw (Throwable) v1o;
                    } else {
                        resultI = v0i;
                        return resultI;
                    }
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

    static long parseLong(LasmToken v4o) throws LasmTokenException {
        xm_hState st = new xm_hState();
        st.v4o = v4o;
        return xm_h_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_h_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_hState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static long xm_h_run(xm_hState st) {
        int pc = st.intValue;
        long resultJ = st.resultJ;
        long tmpJ = st.tmpJ;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                case 4: {
                    v0o = throwable;
                    pc = 7;
                    v2o = new StringBuilder();
                    v3o = "Failed parse '";
                    pc = 9;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    pc = 10;
                    v3o = ((LasmToken) v4o).text;
                    pc = 11;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    v3o = "' as long";
                    pc = 13;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    pc = 14;
                    tmpO = ((StringBuilder) v2o).toString();
                    v2o = tmpO;
                    pc = 16;
                    v1o = new LasmTokenException((LasmToken) v4o, (String) v2o, (Throwable) v0o);
                    pc = 17;
                    throw (Throwable) v1o;
                }
                default: {
                    pc = 0;
                    v0o = ((LasmToken) v4o).text;
                    pc = 1;
                    tmpJ = Long.parseLong((String) v0o);
                    v0j = tmpJ;
                    resultJ = v0j;
                    return resultJ;
                }
            }
            } catch (Throwable e) {
                int h = xm_h_handler(pc, e);
                if (h < 0) {
                    xm_h_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_h_ctypes = {
        NumberFormatException.class
    };
    private static final int[] xm_h_handlers = {
        0, 3, 4, 0
    };
    private static int xm_h_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_h_handlers.length; i += 4) {
            if (pc < xm_h_handlers[i] || pc >= xm_h_handlers[i + 1]) {
                continue;
            }
            int ti = xm_h_handlers[i + 3];
            if (ti < 0 || xm_h_ctypes[ti].isInstance(obj)) {
                return xm_h_handlers[i + 2];
            }
        }
        return -1;
    }

    static LuaValue parseLuaNumber(LasmToken v4o) throws LasmTokenException {
        xm_iState st = new xm_iState();
        st.v4o = v4o;
        return xm_i_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_i_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_iState {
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static LuaValue xm_i_run(xm_iState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        Object v1o = st.v1o;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        Object v4o = st.v4o;
        while (true) {
            try {
            switch (pc) {
                case 5: {
                    v0o = throwable;
                    pc = 8;
                    v2o = new StringBuilder();
                    v3o = "Failed parse '";
                    pc = 10;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    pc = 11;
                    v3o = ((LasmToken) v4o).text;
                    pc = 12;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    v3o = "' as Lua number";
                    pc = 14;
                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                    pc = 15;
                    tmpO = ((StringBuilder) v2o).toString();
                    v2o = tmpO;
                    pc = 17;
                    v1o = new LasmTokenException((LasmToken) v4o, (String) v2o, (Throwable) v0o);
                    pc = 18;
                    throw (Throwable) v1o;
                }
                default: {
                    pc = 0;
                    v0o = ((LasmToken) v4o).text;
                    pc = 1;
                    v1o = LuaValue.LUA_NUMBER;
                    pc = 2;
                    tmpO = LuaValue.getLuaValue18((String) v0o, (LuaValue) v1o);
                    v4o = tmpO;
                    resultO = v4o;
                    return (LuaValue) resultO;
                }
            }
            } catch (Throwable e) {
                int h = xm_i_handler(pc, e);
                if (h < 0) {
                    xm_i_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_i_ctypes = {
        NumberFormatException.class
    };
    private static final int[] xm_i_handlers = {
        0, 4, 5, 0
    };
    private static int xm_i_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_i_handlers.length; i += 4) {
            if (pc < xm_i_handlers[i] || pc >= xm_i_handlers[i + 1]) {
                continue;
            }
            int ti = xm_i_handlers[i + 3];
            if (ti < 0 || xm_i_ctypes[ti].isInstance(obj)) {
                return xm_i_handlers[i + 2];
            }
        }
        return -1;
    }

    /* ------------------------------------------------------------- *
     *  .method static j(Lgg_e/f;)Lluaj/LuaString;
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    static LuaString parseStringLiteral(LasmToken v16o) throws LasmTokenException {
        xm_jState st = new xm_jState();
        st.v16o = v16o;
        return xm_j_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void xm_j_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class xm_jState {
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
        Object v16o;
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    private static LuaString xm_j_run(xm_jState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        Object v6o = st.v6o;
        int v7i = st.v7i;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        int v9i = st.v9i;
        int v10i = st.v10i;
        Object v10o = st.v10o;
        int v11i = st.v11i;
        Object v11o = st.v11o;
        Object v12o = st.v12o;
        int v13i = st.v13i;
        Object v13o = st.v13o;
        int v14i = st.v14i;
        int v15i = st.v15i;
        Object v15o = st.v15o;
        Object v16o = st.v16o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0o = v16o;
                    pc = 1;
                    v1i = ((LasmToken) v0o).intValue;
                    v1o = null;
                    v2i = 56;
                    v2o = null;
                    if ((v1i != v2i || v1o != v2o)) {
                        pc = 6;
                        v1o = ((LasmToken) v0o).text;
                        pc = 7;
                        tmpO = ((String) v1o).getBytes();
                        v1o = tmpO;
                        pc = 10;
                        v3i = Array.getLength(v1o);
                        v4i = 2;
                        v4o = null;
                        v3i = v3i - v4i;
                        pc = 13;
                        v2o = new LuaBuffer(v3i);
                        pc = 14;
                        v3i = Array.getLength(v1o);
                        v5i = 1;
                        v5o = null;
                        v3i = v3i - v5i;
                        v7i = 1;
                        v8i = 0;
                        v8o = null;
                        v9i = 0;
                        v10i = 0;
                        v10o = null;
                        L21: while (true) {
                            v11o = "hex";
                            v12o = "unicode";
                            v13i = 3;
                            v13o = null;
                            if (v7i >= v3i) {
                                M204: {
                                    if ((v8i != v13i || v8o != v13o)) {
                                        break M204;
                                    } else {
                                        v3i = (byte) v9i;
                                        pc = 203;
                                        tmpO = ((LuaBuffer) v2o).appendByte((byte) v3i);
                                        break M204;
                                    }
                                }
                                v3i = 6;
                                v3o = null;
                                M211: {
                                    if ((v8i == v3i && v8o == v3o)) {
                                        break M211;
                                    } else {
                                        if ((v8i != v4i || v8o != v4o)) {
                                            pc = 208;
                                            tmpO = ((LuaBuffer) v2o).toLuaString();
                                            v0o = tmpO;
                                            resultO = v0o;
                                            return (LuaString) resultO;
                                        } else {
                                            break M211;
                                        }
                                    }
                                }
                                pc = 211;
                                v2i = ((LasmToken) v0o).intValue3;
                                pc = 212;
                                v1i = Array.getLength(v1o);
                                v1i = v1i - v5i;
                                v2i = v2i + v1i;
                                pc = 215;
                                ((LasmToken) v0o).intValue3 = v2i;
                                pc = 218;
                                v2o = new StringBuilder();
                                v3o = "Unfinished ";
                                pc = 220;
                                tmpO = ((StringBuilder) v2o).append((String) v3o);
                                v3i = 6;
                                v3o = null;
                                M224: {
                                    if ((v8i != v3i || v8o != v3o)) {
                                        break M224;
                                    } else {
                                        v11o = v12o;
                                        break M224;
                                    }
                                }
                                pc = 224;
                                tmpO = ((StringBuilder) v2o).append((String) v11o);
                                v3o = " escape sequence";
                                pc = 226;
                                tmpO = ((StringBuilder) v2o).append((String) v3o);
                                pc = 227;
                                tmpO = ((StringBuilder) v2o).toString();
                                v2o = tmpO;
                                pc = 229;
                                v1o = new LasmTokenException((LasmToken) v0o, (String) v2o);
                                pc = 230;
                                throw (Throwable) v1o;
                            } else {
                                pc = 25;
                                v15i = ((byte[]) v1o)[v7i];
                                v15o = null;
                                M199: {
                                    M198: {
                                        if (v8i == 0 && v8o == null) {
                                            v6i = 92;
                                            v6o = null;
                                            if ((v15i != v6i || v15o != v6o)) {
                                                break M198;
                                            } else {
                                                v8i = 1;
                                                v8o = null;
                                                break M199;
                                            }
                                        } else {
                                            v6i = 4;
                                            v6o = null;
                                            v14i = 48;
                                            M39: {
                                                if ((v8i == v5i && v8o == v5o)) {
                                                    M151: {
                                                        if (v14i > v15i) {
                                                            break M151;
                                                        } else {
                                                            v11i = 57;
                                                            if (v15i > v11i) {
                                                                break M151;
                                                            } else {
                                                                v9i = v15i + 0xffffffd0;
                                                                v8i = 3;
                                                                v8o = null;
                                                                v10i = 1;
                                                                v10o = null;
                                                                break M199;
                                                            }
                                                        }
                                                    }
                                                    v11i = 97;
                                                    v11o = null;
                                                    if ((v15i == v11i && v15o == v11o)) {
                                                        v15i = 7;
                                                        break M39;
                                                    } else {
                                                        v11i = 98;
                                                        v11o = null;
                                                        if ((v15i == v11i && v15o == v11o)) {
                                                            v15i = 8;
                                                            break M39;
                                                        } else {
                                                            v11i = 102;
                                                            v11o = null;
                                                            if ((v15i == v11i && v15o == v11o)) {
                                                                v15i = 12;
                                                                break M39;
                                                            } else {
                                                                v11i = 110;
                                                                v11o = null;
                                                                if ((v15i == v11i && v15o == v11o)) {
                                                                    v15i = 10;
                                                                    break M39;
                                                                } else {
                                                                    v11i = 114;
                                                                    v11o = null;
                                                                    if ((v15i == v11i && v15o == v11o)) {
                                                                        v15i = 13;
                                                                        break M39;
                                                                    } else {
                                                                        v11i = 120;
                                                                        v11o = null;
                                                                        M173: {
                                                                            if ((v15i == v11i && v15o == v11o)) {
                                                                                break M173;
                                                                            } else {
                                                                                v11i = 122;
                                                                                v11o = null;
                                                                                if ((v15i == v11i && v15o == v11o)) {
                                                                                    v8i = 4;
                                                                                    v8o = null;
                                                                                    break M199;
                                                                                } else {
                                                                                    switch (v15i) {
                                                                                        case 116: {
                                                                                            v15i = 9;
                                                                                            break M39;
                                                                                        }
                                                                                        case 117: {
                                                                                            break M173;
                                                                                        }
                                                                                        case 118: {
                                                                                            v15i = 11;
                                                                                            break M39;
                                                                                        }
                                                                                        default: {
                                                                                            break M39;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        v6i = 117;
                                                                        v6o = null;
                                                                        M178: {
                                                                            if ((v15i != v6i || v15o != v6o)) {
                                                                                v10i = 0;
                                                                                v10o = null;
                                                                                break M178;
                                                                            } else {
                                                                                v10i = 0xffffffff;
                                                                                v10o = null;
                                                                                break M178;
                                                                            }
                                                                        }
                                                                        M182: {
                                                                            if ((v15i != v6i || v15o != v6o)) {
                                                                                v8i = 2;
                                                                                v8o = null;
                                                                                break M182;
                                                                            } else {
                                                                                v8i = 6;
                                                                                v8o = null;
                                                                                break M182;
                                                                            }
                                                                        }
                                                                        v9i = 0;
                                                                        break M199;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    M51: {
                                                        M53: {
                                                            if ((v8i == v4i && v8o == v4o)) {
                                                                break M53;
                                                            } else {
                                                                if ((v8i == v13i && v8o == v13o)) {
                                                                    M50: {
                                                                        if (v14i > v15i) {
                                                                            break M50;
                                                                        } else {
                                                                            v6i = 57;
                                                                            if (v15i > v6i) {
                                                                                break M50;
                                                                            } else {
                                                                                v9i = v9i * 10;
                                                                                v15i = v15i + 0xffffffd0;
                                                                                v9i = v9i + v15i;
                                                                                v10i = v10i + 1;
                                                                                v10o = null;
                                                                                if (v10i >= v13i) {
                                                                                    break M51;
                                                                                } else {
                                                                                    break M199;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    v7i = v7i + 0xffffffff;
                                                                    break M51;
                                                                } else {
                                                                    if ((v8i == v6i && v8o == v6o)) {
                                                                        v6i = 32;
                                                                        v6o = null;
                                                                        if ((v15i == v6i && v15o == v6o)) {
                                                                            break M199;
                                                                        } else {
                                                                            switch (v15i) {
                                                                                case 9: {
                                                                                    break M199;
                                                                                }
                                                                                case 10: {
                                                                                    break M199;
                                                                                }
                                                                                case 11: {
                                                                                    break M199;
                                                                                }
                                                                                case 12: {
                                                                                    break M199;
                                                                                }
                                                                                case 13: {
                                                                                    break M199;
                                                                                }
                                                                                default: {
                                                                                    break M39;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        v6i = 6;
                                                                        v6o = null;
                                                                        if ((v8i == v6i && v8o == v6o)) {
                                                                            break M53;
                                                                        } else {
                                                                            break M198;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        v9i = v9i * 16;
                                                        v6i = 0xffffffff;
                                                        v6o = null;
                                                        M107: {
                                                            M58: {
                                                                if ((v10i != v6i || v10o != v6o)) {
                                                                    v6i = 6;
                                                                    v6o = null;
                                                                    M89: {
                                                                        if ((v8i != v6i || v8o != v6o)) {
                                                                            break M89;
                                                                        } else {
                                                                            v6i = 125;
                                                                            v6o = null;
                                                                            if ((v15i != v6i || v15o != v6o)) {
                                                                                break M89;
                                                                            } else {
                                                                                pc = 64;
                                                                                v9i = v9i / 16;
                                                                                v6i = 1114111;
                                                                                if (v9i > v6i) {
                                                                                    pc = 72;
                                                                                    v2o = new StringBuilder();
                                                                                    v3o = "UTF-8 value too large: 0x";
                                                                                    pc = 74;
                                                                                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                                    pc = 75;
                                                                                    tmpO = Integer.toHexString(v9i);
                                                                                    v3o = tmpO;
                                                                                    pc = 77;
                                                                                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                                    v3o = " (max allowed = 0x";
                                                                                    pc = 79;
                                                                                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                                    pc = 80;
                                                                                    tmpO = Integer.toHexString(v6i);
                                                                                    v3o = tmpO;
                                                                                    pc = 82;
                                                                                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                                    v3o = ")";
                                                                                    pc = 84;
                                                                                    tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                                    pc = 85;
                                                                                    tmpO = ((StringBuilder) v2o).toString();
                                                                                    v2o = tmpO;
                                                                                    pc = 87;
                                                                                    v1o = new LasmTokenException((LasmToken) v0o, (String) v2o);
                                                                                    pc = 88;
                                                                                    throw (Throwable) v1o;
                                                                                } else {
                                                                                    pc = 67;
                                                                                    tmpO = ((LuaBuffer) v2o).appendCodePoint(v9i);
                                                                                    v8i = 0;
                                                                                    v8o = null;
                                                                                    break M199;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    M93: {
                                                                        M95: {
                                                                            if (v14i > v15i) {
                                                                                break M95;
                                                                            } else {
                                                                                v6i = 57;
                                                                                if (v15i > v6i) {
                                                                                    break M95;
                                                                                } else {
                                                                                    v6i = v15i + 0xffffffd0;
                                                                                    break M93;
                                                                                }
                                                                            }
                                                                        }
                                                                        v6i = 97;
                                                                        M101: {
                                                                            if (v6i > v15i) {
                                                                                break M101;
                                                                            } else {
                                                                                v6i = 102;
                                                                                if (v15i > v6i) {
                                                                                    break M101;
                                                                                } else {
                                                                                    v6i = v15i + 0xffffffa9;
                                                                                    break M93;
                                                                                }
                                                                            }
                                                                        }
                                                                        v6i = 65;
                                                                        if (v6i > v15i) {
                                                                            break M58;
                                                                        } else {
                                                                            v6i = 70;
                                                                            if (v15i > v6i) {
                                                                                break M58;
                                                                            } else {
                                                                                v6i = v15i + 0xffffffc9;
                                                                                break M93;
                                                                            }
                                                                        }
                                                                    }
                                                                    v9i = v9i + v6i;
                                                                    break M107;
                                                                } else {
                                                                    v6i = 123;
                                                                    v6o = null;
                                                                    if ((v15i == v6i && v15o == v6o)) {
                                                                        break M107;
                                                                    } else {
                                                                        break M58;
                                                                    }
                                                                }
                                                            }
                                                            v10i = v10i + 100;
                                                            break M107;
                                                        }
                                                        v10i = v10i + v5i;
                                                        v10o = null;
                                                        if (v10i >= v8i) {
                                                            if ((v10i != v4i || v10o != v4o)) {
                                                                pc = 112;
                                                                v1i = ((LasmToken) v0o).intValue3;
                                                                v1i = v1i + v7i;
                                                                pc = 114;
                                                                ((LasmToken) v0o).intValue3 = v1i;
                                                                pc = 117;
                                                                v2o = new StringBuilder();
                                                                v3o = "Invalid char '";
                                                                pc = 119;
                                                                tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                pc = 120;
                                                                tmpO = ((StringBuilder) v2o).append(v15i);
                                                                v3o = "' (code 0x";
                                                                pc = 122;
                                                                tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                pc = 123;
                                                                tmpO = Integer.toHexString(v15i);
                                                                v3o = tmpO;
                                                                pc = 125;
                                                                tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                v3o = ") in ";
                                                                pc = 127;
                                                                tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                v3i = 6;
                                                                v3o = null;
                                                                M131: {
                                                                    if ((v8i != v3i || v8o != v3o)) {
                                                                        break M131;
                                                                    } else {
                                                                        v11o = v12o;
                                                                        break M131;
                                                                    }
                                                                }
                                                                pc = 131;
                                                                tmpO = ((StringBuilder) v2o).append((String) v11o);
                                                                v4o = " escape sequence, must be ";
                                                                pc = 133;
                                                                tmpO = ((StringBuilder) v2o).append((String) v4o);
                                                                M138: {
                                                                    if ((v8i != v3i || v8o != v3o)) {
                                                                        v3o = "\\xXX";
                                                                        break M138;
                                                                    } else {
                                                                        v3o = "\\u{XXX}";
                                                                        break M138;
                                                                    }
                                                                }
                                                                pc = 138;
                                                                tmpO = ((StringBuilder) v2o).append((String) v3o);
                                                                pc = 139;
                                                                tmpO = ((StringBuilder) v2o).toString();
                                                                v2o = tmpO;
                                                                pc = 141;
                                                                v1o = new LasmTokenException((LasmToken) v0o, (String) v2o);
                                                                pc = 142;
                                                                throw (Throwable) v1o;
                                                            } else {
                                                                break M51;
                                                            }
                                                        } else {
                                                            break M199;
                                                        }
                                                    }
                                                    v15i = (byte) v9i;
                                                    break M39;
                                                }
                                            }
                                            v8i = 0;
                                            v8o = null;
                                            break M198;
                                        }
                                    }
                                    pc = 198;
                                    tmpO = ((LuaBuffer) v2o).appendByte((byte) v15i);
                                    break M199;
                                }
                                v7i = v7i + v5i;
                                continue L21;
                            }
                        }
                    } else {
                        v0o = null;
                        resultO = v0o;
                        return (LuaString) resultO;
                    }
                }
            }
            } catch (Throwable e) {
                int h = xm_j_handler(pc, e);
                if (h < 0) {
                    xm_j_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] xm_j_ctypes = {
    };
    private static final int[] xm_j_handlers = {
        
    };
    private static int xm_j_handler(int pc, Throwable obj) {
        for (int i = 0; i < xm_j_handlers.length; i += 4) {
            if (pc < xm_j_handlers[i] || pc >= xm_j_handlers[i + 1]) {
                continue;
            }
            int ti = xm_j_handlers[i + 3];
            if (ti < 0 || xm_j_ctypes[ti].isInstance(obj)) {
                return xm_j_handlers[i + 2];
            }
        }
        return -1;
    }
}

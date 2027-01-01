package org.vekendian.nexus.lua.lib;


import java.util.Locale;

import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.lua.LuaString;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.lua.runtime.LuaBuffer;


/** Parsed {@code string.format} conversion spec ({@code %[flags][width][.precision]conv}) that formats one value. */
class StringLibLuaString {
    /** '-' flag. */
    private boolean leftJustify;
    /** '0' flag (cleared when left-adjusting). */
    private boolean zeroPad;
    /** '+' flag. */
    private boolean explicitPlus;
    /** ' ' flag. */
    private boolean spacePrefix;
    /** '#' flag; parsed but not used by any conversion. */
    private boolean alternateForm;
    /** Minimum field width, or -1. */
    private int width;

    int intValue2;
    public final int intValue3;
    public final int intValue4;
    public final String text;

    public StringLibLuaString(Varargs args, LuaString format, int start) {
        int formatLength = format.getIntValue262();
        int nextChar = 0;
        int pos = start;
        boolean readingFlags = true;
        int ch = 0;
        while (readingFlags) {
            if (pos < formatLength) {
                ch = format.getG3(pos);
                pos++;
            } else {
                ch = 0;
            }
            if (ch == ' ') {
                spacePrefix = true;
            } else if (ch == '#') {
                alternateForm = true;
            } else if (ch == '+') {
                explicitPlus = true;
            } else if (ch == '-') {
                leftJustify = true;
            } else if (ch == '0') {
                zeroPad = true;
            } else {
                readingFlags = false;
            }
        }
        if (pos - start > 5) {
            LuaValue.getLuaValue19("invalid format (repeated flags)");
        }
        width = -1;
        if (Character.isDigit((char) ch)) {
            width = ch - '0';
            if (pos < formatLength) {
                ch = format.getG3(pos);
                pos++;
            } else {
                ch = 0;
            }
            if (Character.isDigit((char) ch)) {
                width = (width * 10) + (ch - '0');
                if (pos < formatLength) {
                    ch = format.getG3(pos);
                    pos++;
                } else {
                    ch = 0;
                }
            }
        }
        intValue2 = -1;
        if (ch == '.') {
            if (pos < formatLength) {
                ch = format.getG3(pos);
                pos++;
            } else {
                ch = 0;
            }
            if (Character.isDigit((char) ch)) {
                intValue2 = ch - '0';
                if (pos < formatLength) {
                    ch = format.getG3(pos);
                    pos++;
                } else {
                    ch = 0;
                }
                if (Character.isDigit((char) ch)) {
                    intValue2 = (intValue2 * 10) + (ch - '0');
                    if (pos < formatLength) {
                        nextChar = format.getG3(pos);
                        pos++;
                    }
                    ch = nextChar;
                }
            }
        }
        if (Character.isDigit((char) ch)) {
            LuaValue.getLuaValue19("invalid format (width or precision too long) at pos " + pos);
        }
        zeroPad &= !leftJustify;
        this.intValue3 = ch;
        this.intValue4 = pos - start;
        this.text = format.getLuaString10(start - 1, pos).getIndexOf4();
    }

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public static final void handleXmERun(LuaBuffer v1o, char c2, int v3i) {
        xm_eState st = new xm_eState();
        st.v1o = v1o;
        st.v2i = (int) c2;
        st.v3i = v3i;
        xm_e_run(st);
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

    private static void xm_e_run(xm_eState st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v2i = (byte) v2i;
                    L1: while (true) {
                        v0i = v3i + 0xffffffff;
                        if (v3i <= 0) {
                            return;
                        } else {
                            pc = 3;
                            tmpO = ((LuaBuffer) v1o).appendByte((byte) v2i);
                            v3i = v0i;
                            continue L1;
                        }
                    }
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public void handleXmARun(LuaBuffer v1o, byte b2) {
        xm_aState st = new xm_aState();
        st.v0o = this;
        st.v1o = v1o;
        st.v2i = (int) b2;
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

    private static void xm_a_run(xm_aState st) {
        int pc = st.intValue;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpO = ((LuaBuffer) v1o).appendByte((byte) v2i);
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

    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public void handleXmBRun(LuaBuffer v7o, double v8d) {
        xm_bState st = new xm_bState();
        st.v6o = this;
        st.v7o = v7o;
        st.v8d = v8d;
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
        Object v6o;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
    }

    private static void xm_b_run(xm_bState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        double v0d = st.v0d;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        double v8d = st.v8d;
        int v9i = st.v9i;
        while (true) {
            try {
            M52: {
                switch (pc) {
                    case 35: {
                        v0o = throwable;
                        pc = 37;
                        v1o = new StringBuilder();
                        v2o = "Failed format double ";
                        pc = 39;
                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                        pc = 40;
                        tmpO = ((StringBuilder) v1o).append(v8d);
                        v2o = " with '";
                        pc = 42;
                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                        pc = 43;
                        v2o = ((StringLibLuaString) v6o).text;
                        pc = 44;
                        tmpO = ((StringBuilder) v1o).append((String) v2o);
                        v2i = 39;
                        pc = 46;
                        tmpO = ((StringBuilder) v1o).append((char) v2i);
                        pc = 47;
                        tmpO = ((StringBuilder) v1o).toString();
                        v1o = tmpO;
                        pc = 49;
                        tmpI = WriteHelper.getS((String) v1o, (Throwable) v0o);
                        pc = 50;
                        tmpO = String.valueOf(v8d);
                        v0o = tmpO;
                        break M52;
                    }
                    default: {
                        pc = 0;
                        tmpI = (Double.isNaN(v8d)) ? 1 : 0;
                        v0i = tmpI;
                        v0o = null;
                        M16: {
                            if (v0i == 0 && v0o == null) {
                                pc = 5;
                                tmpI = (Double.isInfinite(v8d)) ? 1 : 0;
                                v0i = tmpI;
                                v0o = null;
                                if (v0i == 0 && v0o == null) {
                                    v0i = 0;
                                    v0o = null;
                                    break M16;
                                } else {
                                    v0j = 0L;
                                    v0d = Double.longBitsToDouble(v0j);
                                    pc = 9;
                                    v2i = (Double.isNaN(v8d) || Double.isNaN(v0d) ? 1 : (v8d < v0d ? -1 : (v8d == v0d ? 0 : 1)));
                                    if (v2i >= 0) {
                                        v0o = "inf";
                                        v0i = 0;
                                        break M16;
                                    } else {
                                        v0o = "-inf";
                                        v0i = 0;
                                        break M16;
                                    }
                                }
                            } else {
                                v0o = "nan";
                                v0i = 0;
                                break M16;
                            }
                        }
                        if ((v0o == null && v0i == 0)) {
                            pc = 24;
                            v0o = Locale.US;
                            pc = 25;
                            v1o = ((StringLibLuaString) v6o).text;
                            v2i = 1;
                            pc = 27;
                            v2o = new Object[v2i];
                            pc = 28;
                            tmpO = Double.valueOf(v8d);
                            v3o = tmpO;
                            v4i = 0;
                            pc = 31;
                            ((Object[]) v2o)[v4i] = v3o;
                            pc = 32;
                            tmpO = String.format((Locale) v0o, (String) v1o, (Object[]) v2o);
                            v0o = tmpO;
                            break M52;
                        } else {
                            pc = 17;
                            v8i = ((StringLibLuaString) v6o).intValue3;
                            v9i = 97;
                            if (v8i >= v9i) {
                                break M52;
                            } else {
                                pc = 20;
                                v8o = Locale.US;
                                pc = 21;
                                tmpO = ((String) v0o).toUpperCase((Locale) v8o);
                                v0o = tmpO;
                                break M52;
                            }
                        }
                    }
                }
            }
            pc = 52;
            tmpO = ((LuaBuffer) v7o).appendString((String) v0o);
            return;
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
        24, 34, 35, -1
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
    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public void handleXmCRun(LuaBuffer v11o, long v12j) {
        xm_cState st = new xm_cState();
        st.v10o = this;
        st.v11o = v11o;
        st.v12j = v12j;
        xm_c_run(st);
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
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        Object v10o;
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

    private static void xm_c_run(xm_cState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        long v0j = st.v0j;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        long v4j = st.v4j;
        Object v4o = st.v4o;
        long v6j = st.v6j;
        int v8i = st.v8i;
        Object v10o = st.v10o;
        Object v11o = st.v11o;
        int v12i = st.v12i;
        long v12j = st.v12j;
        Object v12o = st.v12o;
        int v13i = st.v13i;
        Object v13o = st.v13o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    v0j = 0L;
                    v2i = 1;
                    v3i = Long.compare(v12j, v0j);
                    v3o = null;
                    M47: {
                        M8: {
                            if (v3i != 0 || v3o != null) {
                                break M8;
                            } else {
                                pc = 4;
                                v0i = ((StringLibLuaString) v10o).intValue2;
                                v0o = null;
                                if (v0i != 0 || v0o != null) {
                                    break M8;
                                } else {
                                    v12o = "";
                                    break M47;
                                }
                            }
                        }
                        pc = 8;
                        v0i = ((StringLibLuaString) v10o).intValue3;
                        v0o = null;
                        v1i = 88;
                        v1o = null;
                        M42: {
                            M40: {
                                if ((v0i == v1i && v0o == v1o)) {
                                    break M40;
                                } else {
                                    v4i = 111;
                                    v4o = null;
                                    if ((v0i == v4i && v0o == v4o)) {
                                        pc = 37;
                                        tmpO = Long.toOctalString(v12j);
                                        v12o = tmpO;
                                        break M42;
                                    } else {
                                        v4i = 117;
                                        v4o = null;
                                        M17: {
                                            if ((v0i == v4i && v0o == v4o)) {
                                                if (v3i < 0) {
                                                    v4j = v12j >>> v2i;
                                                    v6j = 5L;
                                                    pc = 24;
                                                    v4j = v4j / v6j;
                                                    v6j = 10L;
                                                    v6j = v6j * v4j;
                                                    v12j = v12j - v6j;
                                                    pc = 29;
                                                    v0o = new StringBuilder();
                                                    pc = 30;
                                                    tmpO = Long.toString(v4j);
                                                    v4o = tmpO;
                                                    pc = 32;
                                                    tmpO = ((StringBuilder) v0o).append((String) v4o);
                                                    pc = 33;
                                                    tmpO = ((StringBuilder) v0o).append(v12j);
                                                    pc = 34;
                                                    tmpO = ((StringBuilder) v0o).toString();
                                                    v12o = tmpO;
                                                    break M42;
                                                } else {
                                                    break M17;
                                                }
                                            } else {
                                                v4i = 120;
                                                v4o = null;
                                                if ((v0i == v4i && v0o == v4o)) {
                                                    break M40;
                                                } else {
                                                    break M17;
                                                }
                                            }
                                        }
                                        pc = 17;
                                        tmpO = Long.toString(v12j);
                                        v12o = tmpO;
                                        break M42;
                                    }
                                }
                            }
                            pc = 40;
                            tmpO = Long.toHexString(v12j);
                            v12o = tmpO;
                            break M42;
                        }
                        pc = 42;
                        v13i = ((StringLibLuaString) v10o).intValue3;
                        v13o = null;
                        if ((v13i != v1i || v13o != v1o)) {
                            break M47;
                        } else {
                            pc = 44;
                            v13o = Locale.US;
                            pc = 45;
                            tmpO = ((String) v12o).toUpperCase((Locale) v13o);
                            v12o = tmpO;
                            break M47;
                        }
                    }
                    pc = 47;
                    tmpI = ((String) v12o).length();
                    v13i = tmpI;
                    M63: {
                        if (v3i >= 0) {
                            pc = 55;
                            v0i = (((StringLibLuaString) v10o).explicitPlus ? 1 : 0);
                            v0o = null;
                            M62: {
                                if (v0i != 0 || v0o != null) {
                                    break M62;
                                } else {
                                    pc = 57;
                                    v0i = (((StringLibLuaString) v10o).spacePrefix ? 1 : 0);
                                    v0o = null;
                                    if (v0i == 0 && v0o == null) {
                                        v0i = v13i;
                                        break M63;
                                    } else {
                                        break M62;
                                    }
                                }
                            }
                            v0i = v13i + 1;
                            break M63;
                        } else {
                            v0i = v13i + 0xffffffff;
                            v8i = v0i;
                            v0i = v13i;
                            v13i = v8i;
                            break M63;
                        }
                    }
                    pc = 63;
                    v1i = ((StringLibLuaString) v10o).intValue2;
                    v1o = null;
                    v4i = 0;
                    M77: {
                        if (v1i <= v13i) {
                            v13i = 0xffffffff;
                            v13o = null;
                            M76: {
                                if ((v1i != v13i || v1o != v13o)) {
                                    break M76;
                                } else {
                                    pc = 70;
                                    v13i = (((StringLibLuaString) v10o).zeroPad ? 1 : 0);
                                    v13o = null;
                                    if (v13i == 0 && v13o == null) {
                                        break M76;
                                    } else {
                                        pc = 72;
                                        v13i = ((StringLibLuaString) v10o).width;
                                        if (v13i <= v0i) {
                                            break M76;
                                        } else {
                                            v1i = v13i - v0i;
                                            break M77;
                                        }
                                    }
                                }
                            }
                            v1i = 0;
                            break M77;
                        } else {
                            v1i = v1i - v13i;
                            break M77;
                        }
                    }
                    v0i = v0i + v1i;
                    pc = 78;
                    v13i = ((StringLibLuaString) v10o).width;
                    M81: {
                        if (v13i <= v0i) {
                            break M81;
                        } else {
                            v4i = v13i - v0i;
                            break M81;
                        }
                    }
                    pc = 81;
                    v13i = (((StringLibLuaString) v10o).leftJustify ? 1 : 0);
                    v13o = null;
                    v0i = 32;
                    M85: {
                        if (v13i != 0 || v13o != null) {
                            break M85;
                        } else {
                            pc = 84;
                            StringLibLuaString.handleXmERun((LuaBuffer) v11o, (char) v0i, v4i);
                            break M85;
                        }
                    }
                    M100: {
                        if (v3i >= 0) {
                            pc = 92;
                            v13i = (((StringLibLuaString) v10o).explicitPlus ? 1 : 0);
                            v13o = null;
                            if (v13i == 0 && v13o == null) {
                                pc = 97;
                                v13i = (((StringLibLuaString) v10o).spacePrefix ? 1 : 0);
                                v13o = null;
                                if (v13i == 0 && v13o == null) {
                                    break M100;
                                } else {
                                    pc = 99;
                                    tmpO = ((LuaBuffer) v11o).appendByte((byte) v0i);
                                    break M100;
                                }
                            } else {
                                v13i = 43;
                                pc = 95;
                                tmpO = ((LuaBuffer) v11o).appendByte((byte) v13i);
                                break M100;
                            }
                        } else {
                            if (v1i <= 0) {
                                break M100;
                            } else {
                                v13i = 45;
                                pc = 88;
                                tmpO = ((LuaBuffer) v11o).appendByte((byte) v13i);
                                pc = 89;
                                tmpO = ((String) v12o).substring(v2i);
                                v12o = tmpO;
                                break M100;
                            }
                        }
                    }
                    M103: {
                        if (v1i <= 0) {
                            break M103;
                        } else {
                            v13i = 48;
                            pc = 102;
                            StringLibLuaString.handleXmERun((LuaBuffer) v11o, (char) v13i, v1i);
                            break M103;
                        }
                    }
                    pc = 103;
                    tmpO = ((LuaBuffer) v11o).appendString((String) v12o);
                    pc = 104;
                    v12i = (((StringLibLuaString) v10o).leftJustify ? 1 : 0);
                    v12o = null;
                    M107: {
                        if (v12i == 0 && v12o == null) {
                            break M107;
                        } else {
                            pc = 106;
                            StringLibLuaString.handleXmERun((LuaBuffer) v11o, (char) v0i, v4i);
                            break M107;
                        }
                    }
                    return;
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

    /* ------------------------------------------------------------- *
     *  .method public d(Lgg_f/a;Lluaj/LuaString;)V
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    // Translated state machine; original bytecode is overlaid at build time (tools/overlay).
    public void handleXmDRun(LuaBuffer v7o, LuaString luaString) {
        xm_dState st = new xm_dState();
        st.v6o = this;
        st.v7o = v7o;
        st.v8o = luaString;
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
        Object v6o;
        Object v7o;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
    }

    private static void xm_d_run(xm_dState st) {
        int pc = st.intValue;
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
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        while (true) {
            try {
            switch (pc) {
                default: {
                    pc = 0;
                    tmpI = ((LuaString) v8o).getIntValue262();
                    v0i = tmpI;
                    pc = 2;
                    v1i = ((StringLibLuaString) v6o).width;
                    pc = 3;
                    v2i = ((StringLibLuaString) v6o).intValue2;
                    v2o = null;
                    v3i = 0xffffffff;
                    v3o = null;
                    M7: {
                        if ((v2i != v3i || v2o != v3o)) {
                            break M7;
                        } else {
                            v2i = v0i;
                            break M7;
                        }
                    }
                    M9: {
                        if (v0i <= v2i) {
                            break M9;
                        } else {
                            v0i = v2i;
                            break M9;
                        }
                    }
                    v2i = 32;
                    M25: {
                        if (v0i >= v1i) {
                            break M25;
                        } else {
                            pc = 12;
                            v4i = (((StringLibLuaString) v6o).leftJustify ? 1 : 0);
                            v4o = null;
                            if (v4i != 0 || v4o != null) {
                                break M25;
                            } else {
                                pc = 14;
                                v4i = (((StringLibLuaString) v6o).zeroPad ? 1 : 0);
                                v4o = null;
                                M19: {
                                    if (v4i == 0 && v4o == null) {
                                        v4i = 32;
                                        break M19;
                                    } else {
                                        v4i = 48;
                                        break M19;
                                    }
                                }
                                v4i = (byte) v4i;
                                v5i = v1i - v0i;
                                L21: while (true) {
                                    if (v5i <= 0) {
                                        break M25;
                                    } else {
                                        pc = 22;
                                        tmpO = ((LuaBuffer) v7o).appendByte((byte) v4i);
                                        v5i = v5i + 0xffffffff;
                                        continue L21;
                                    }
                                }
                            }
                        }
                    }
                    pc = 25;
                    v4o = ((LuaString) v8o).byteArray3;
                    pc = 26;
                    v8i = ((LuaString) v8o).intValue25;
                    pc = 27;
                    tmpO = ((LuaBuffer) v7o).appendBytes((byte[]) v4o, v8i, v0i);
                    M40: {
                        if (v0i >= v1i) {
                            break M40;
                        } else {
                            pc = 29;
                            v8i = (((StringLibLuaString) v6o).leftJustify ? 1 : 0);
                            v8o = null;
                            if (v8i == 0 && v8o == null) {
                                break M40;
                            } else {
                                pc = 31;
                                v8i = (((StringLibLuaString) v6o).zeroPad ? 1 : 0);
                                v8o = null;
                                M34: {
                                    if (v8i == 0 && v8o == null) {
                                        break M34;
                                    } else {
                                        v2i = 48;
                                        break M34;
                                    }
                                }
                                v8i = (byte) v2i;
                                v1i = v1i - v0i;
                                L36: while (true) {
                                    if (v1i <= 0) {
                                        break M40;
                                    } else {
                                        pc = 37;
                                        tmpO = ((LuaBuffer) v7o).appendByte((byte) v8i);
                                        v1i = v1i + 0xffffffff;
                                        continue L36;
                                    }
                                }
                            }
                        }
                    }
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

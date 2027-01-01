package org.vekendian.nexus.lua;

import java.io.File;

/** Lua 5.2 instruction encoding helpers (field extraction, RK constants, opcode modes) and chunk-id formatting. */
public abstract class SubstringHelper {

    /** Per-opcode mode bits: bit 7 = T mode, bit 6 = A mode, bits 4-5 = B mode, bits 2-3 = C mode, bits 0-1 = op mode. */
    public static final int[] INT_ARRAY = {96, 113, 65, 84, 80, 80, 92, 108, 60, 16, 60, 84, 108, 124, 124, 124, 124, 124, 124, 96, 96, 96, 104, 34, 188, 188, 188, 132, 228, 84, 80, 16, 98, 98, 4, 226, 20, 81, 80, 23, 124, 96, 124, 124, 124, 124, 124};

    /** Argument A (8 bits at position 6). */
    public static int getC(int instruction) {
        return (instruction >>> 6) & 255;
    }

    /** Argument Ax (26 bits at position 6). */
    public static int getD(int instruction) {
        return (instruction >>> 6) & 67108863;
    }

    /** Argument B (9 bits at position 23). */
    public static int getE(int instruction) {
        return (instruction >>> 23) & 511;
    }

    /** Argument Bx (18 bits at position 14). */
    public static int getF(int instruction) {
        return (instruction >>> 14) & 262143;
    }

    /** Argument C (9 bits at position 14). */
    public static int getG(int instruction) {
        return (instruction >>> 14) & 511;
    }

    /** Signed argument sBx (Bx minus bias). */
    public static int getH(int instruction) {
        return ((instruction >>> 14) & 262143) - 131071;
    }

    /** Opcode (low 6 bits). */
    public static int getI(int instruction) {
        return instruction & 63;
    }

    /** Constant index encoded in an RK operand. */
    public static int getJ(int rk) {
        return rk & (-257);
    }

    /** Whether an RK operand refers to a constant. */
    public static boolean isK(int rk) {
        return (rk & 256) != 0;
    }

    /** Encodes a constant index as an RK operand. */
    public static int getL(int register) {
        return register | 256;
    }

    /** Formats a chunk name the way Lua error messages show it. */
    public static String getSubstring(String source) {
        if (source.startsWith("="))
            return source.substring(1);
        if (source.startsWith("@"))
            source = source.substring(1);
        if (new File(source).exists())
            return source;
        if (source.length() > 69)
            source = source.substring(0, 66) + "...";
        return "[string '" + source + "']";
    }

    /** B argument mode of an opcode. */
    public static int getN(int opcode) {
        return (INT_ARRAY[opcode] >>> 4) & 3;
    }

    /** C argument mode of an opcode. */
    public static int getO(int opcode) {
        return (INT_ARRAY[opcode] >>> 2) & 3;
    }

    /** Instruction format (iABC, iABx, iAsBx, iAx) of an opcode. */
    public static int getP(int opcode) {
        return INT_ARRAY[opcode] & 3;
    }

    /** Whether the opcode sets register A. */
    public static boolean isQ(int opcode) {
        return (INT_ARRAY[opcode] & 64) != 0;
    }

    /** Whether the opcode is a test (next instruction is a jump). */
    public static boolean isR(int opcode) {
        return (INT_ARRAY[opcode] & 128) != 0;
    }
}

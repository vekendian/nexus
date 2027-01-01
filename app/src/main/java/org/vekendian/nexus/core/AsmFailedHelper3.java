package org.vekendian.nexus.core;

import org.vekendian.nexus.R;

import java.util.Locale;

import org.vekendian.nexus.ui.listener.ItemContextMenu;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper11;


public class AsmFailedHelper3 {

    static final String[] STRING_ARRAY = {"EQ", "NE", "CS", "CC", "MI", "PL", "VS", "VC", "HI", "LS", "GE", "LT", "GT", "LE", "AL", "<UND>", ""};

    static final String[] STRING_ARRAY2 = {"R0", "R1", "R2", "R3", "R4", "R5", "R6", "R7", "R8", "R9", "R10", "R11", "R12", "SP", "LR", "PC"};

    static final String[] STRING_ARRAY3 = {"0.0", "1.0", "2.0", "3.0", "4.0", "5.0", "0.5", "10.0"};

    static final String[] STRING_ARRAY4 = {"LSL", "LSR", "ASR", "ROR"};
    static final AsmFailedException2 ASM_FAILED_EXCEPTION2 = new AsmFailedException2();

    int intValue;

    int intValue2;

    AsmFailedCharAt asmFailedCharAt;

    /*
     * The original dex carried these three synthetic accessors.  They are the
     * only way the nested classes (n$a, ...) reach the private fields above,
     * so they are kept verbatim as plain java source.
     */

    static int getAsmFailedHelper(AsmFailedHelper3 nVar) {
        return nVar.intValue;
    }

    static int getAsmFailedHelper2(AsmFailedHelper3 nVar, int i) {
        nVar.intValue = i;
        return i;
    }

    static int getAsmFailedHelper3(AsmFailedHelper3 nVar) {
        return nVar.intValue2;
    }

    static final void handleStringBuilder(StringBuilder sb, char c2) {
        if (c2 != 0) {
            sb.append(c2);
        }
    }

    static int getAsmFailedChar(AsmFailedCharAt n_d) {
        if (n_d.isCharAt("CPSR")) {
            return 15;
        }
        if (n_d.isCharAt("R8_USR")) {
            return 32;
        }
        if (n_d.isCharAt("R9_USR")) {
            return 33;
        }
        if (n_d.isCharAt("R10_USR")) {
            return 34;
        }
        if (n_d.isCharAt("R11_USR")) {
            return 35;
        }
        if (n_d.isCharAt("R12_USR")) {
            return 36;
        }
        if (n_d.isCharAt("SP_USR")) {
            return 37;
        }
        if (n_d.isCharAt("LR_USR")) {
            return 38;
        }
        if (n_d.isCharAt("R8_FIQ")) {
            return 40;
        }
        if (n_d.isCharAt("R9_FIQ")) {
            return 41;
        }
        if (n_d.isCharAt("R10_FIQ")) {
            return 42;
        }
        if (n_d.isCharAt("R11_FIQ")) {
            return 43;
        }
        if (n_d.isCharAt("R12_FIQ")) {
            return 44;
        }
        if (n_d.isCharAt("SP_FIQ")) {
            return 45;
        }
        if (n_d.isCharAt("LR_FIQ")) {
            return 46;
        }
        if (n_d.isCharAt("LR_IRQ")) {
            return 48;
        }
        if (n_d.isCharAt("SP_IRQ")) {
            return 49;
        }
        if (n_d.isCharAt("LR_SVC")) {
            return 50;
        }
        if (n_d.isCharAt("SP_SVC")) {
            return 51;
        }
        if (n_d.isCharAt("LR_ABT")) {
            return 52;
        }
        if (n_d.isCharAt("SP_ABT")) {
            return 53;
        }
        if (n_d.isCharAt("LR_UND")) {
            return 54;
        }
        if (n_d.isCharAt("SP_UND")) {
            return 55;
        }
        if (n_d.isCharAt("LR_MON")) {
            return 60;
        }
        if (n_d.isCharAt("SP_MON")) {
            return 61;
        }
        if (n_d.isCharAt("ELR_HYP")) {
            return 62;
        }
        if (n_d.isCharAt("SP_HYP")) {
            return 63;
        }
        if (n_d.isCharAt("SPSR_FIQ")) {
            return 110;
        }
        if (n_d.isCharAt("SPSR_IRQ")) {
            return 112;
        }
        if (n_d.isCharAt("SPSR_SVC")) {
            return 114;
        }
        if (n_d.isCharAt("SPSR_ABT")) {
            return 116;
        }
        if (n_d.isCharAt("SPSR_UND")) {
            return 118;
        }
        if (n_d.isCharAt("SPSR_MON")) {
            return 124;
        }
        if (n_d.isCharAt("SPSR_HYP")) {
            return 126;
        }
        if (n_d.isCharAt("SPSR")) {
            return 79;
        }
        if (!n_d.isCharAt("(UNDEF: ")) {
            return -1;
        }
        int iG = (int) n_d.getG();
        if ((iG & (-128)) != 0) {
            throw ASM_FAILED_EXCEPTION2;
        }
        if (n_d.isA(')')) {
            return iG;
        }
        throw ASM_FAILED_EXCEPTION2;
    }

    static void handleStringBuilder2(StringBuilder sb, int i) {
        String str;
        if (i == 15) {
            str = "CPSR";
        } else if (i == 79) {
            str = "SPSR";
        } else if (i == 110) {
            str = "SPSR_fiq";
        } else if (i == 112) {
            str = "SPSR_irq";
        } else if (i == 114) {
            str = "SPSR_svc";
        } else if (i == 116) {
            str = "SPSR_abt";
        } else if (i == 118) {
            str = "SPSR_und";
        } else if (i == 124) {
            str = "SPSR_mon";
        } else if (i != 126) {
            switch (i) {
                case 32:
                    str = "R8_usr";
                    break;
                case 33:
                    str = "R9_usr";
                    break;
                case 34:
                    str = "R10_usr";
                    break;
                case 35:
                    str = "R11_usr";
                    break;
                case 36:
                    str = "R12_usr";
                    break;
                case 37:
                    str = "SP_usr";
                    break;
                case 38:
                    str = "LR_usr";
                    break;
                default:
                    switch (i) {
                        case 40:
                            str = "R8_fiq";
                            break;
                        case 41:
                            str = "R9_fiq";
                            break;
                        case 42:
                            str = "R10_fiq";
                            break;
                        case 43:
                            str = "R11_fiq";
                            break;
                        case 44:
                            str = "R12_fiq";
                            break;
                        case 45:
                            str = "SP_fiq";
                            break;
                        case 46:
                            str = "LR_fiq";
                            break;
                        default:
                            switch (i) {
                                case 48:
                                    str = "LR_irq";
                                    break;
                                case 49:
                                    str = "SP_irq";
                                    break;
                                case 50:
                                    str = "LR_svc";
                                    break;
                                case 51:
                                    str = "SP_svc";
                                    break;
                                case 52:
                                    str = "LR_abt";
                                    break;
                                case 53:
                                    str = "SP_abt";
                                    break;
                                case 54:
                                    str = "LR_und";
                                    break;
                                case 55:
                                    str = "SP_und";
                                    break;
                                default:
                                    switch (i) {
                                        case 60:
                                            str = "LR_mon";
                                            break;
                                        case 61:
                                            str = "SP_mon";
                                            break;
                                        case 62:
                                            str = "ELR_hyp";
                                            break;
                                        case 63:
                                            str = "SP_hyp";
                                            break;
                                        default:
                                            sb.append("(UNDEF: ");
                                            sb.append(i);
                                            sb.append(')');
                                            return;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            str = "SPSR_hyp";
        }
        sb.append(str);
    }

    static final char getCharAt(String str, int i, int index) {
        if (index < i) {
            return str.charAt(index);
        }
        return (char) 0;
    }

    static int getAsmFailedChar2(AsmFailedCharAt n_d) {
        if (n_d.isCharAt("OSHLD")) {
            return 1;
        }
        if (n_d.isCharAt("OSHST")) {
            return 2;
        }
        if (n_d.isCharAt("OSH")) {
            return 3;
        }
        if (n_d.isCharAt("NSHLD")) {
            return 5;
        }
        if (n_d.isCharAt("UNST")) {
            return 6;
        }
        if (n_d.isCharAt("UN")) {
            return 7;
        }
        if (n_d.isCharAt("ISHLD")) {
            return 9;
        }
        if (n_d.isCharAt("ISHST")) {
            return 10;
        }
        if (n_d.isCharAt("ISH")) {
            return 11;
        }
        if (n_d.isCharAt("LD")) {
            return 13;
        }
        if (n_d.isCharAt("ST")) {
            return 14;
        }
        if (n_d.isCharAt("SY")) {
            return 15;
        }
        if (!n_d.isA('#')) {
            return -1;
        }
        int iG = (int) n_d.getG();
        if ((iG & (-16)) == 0) {
            return iG;
        }
        throw ASM_FAILED_EXCEPTION2;
    }

    static void handleStringBuilder3(StringBuilder sb, int i) {
        String str;
        int i2 = i & 15;
        switch (i2) {
            case 1:
                str = "oshld";
                break;
            case 2:
                str = "oshst";
                break;
            case 3:
                str = "osh";
                break;
            case 4:
            case 8:
            case 12:
            default:
                sb.append('#');
                sb.append(i2);
                return;
            case 5:
                str = "nshld";
                break;
            case 6:
                str = "unst";
                break;
            case 7:
                str = "un";
                break;
            case 9:
                str = "ishld";
                break;
            case 10:
                str = "ishst";
                break;
            case 11:
                str = "ish";
                break;
            case 13:
                str = "ld";
                break;
            case 14:
                str = "st";
                break;
            case 15:
                str = "sy";
                break;
        }
        sb.append(str);
    }

    static int getToHexString(String str, int i, int i2, int i3, AsmFailedHelper3 nVar) {
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            char charAt = getCharAt(str, i, i2);
            int i7 = 0;
            while (charAt >= '0' && charAt <= '9') {
                i7 = ((i7 * 10) + charAt) - 48;
                i2++;
                charAt = getCharAt(str, i, i2);
            }
            if (charAt == '-') {
                i2++;
                charAt = getCharAt(str, i, i2);
                i4 = 0;
                while (charAt >= '0' && charAt <= '9') {
                    i4 = ((i4 * 10) + charAt) - 48;
                    i2++;
                    charAt = getCharAt(str, i, i2);
                }
            } else {
                i4 = i7;
            }
            int i8 = i4 - i7;
            if (i8 < 0) {
                throw new RuntimeException("140 Bits is negative: " + i8 + "; " + i7 + "; " + i4 + "; '" + str + "'; " + i2 + "; " + i + "; 0x" + Integer.toHexString(i3));
            }
            i5 |= ((i3 >> i7) & ((2 << i8) - 1)) << i6;
            i6 += i8 + 1;
            int i9 = i2 + 1;
            if (charAt != ',') {
                nVar.intValue = i5;
                nVar.intValue2 = i6;
                return i2;
            }
            i2 = i9;
        }
    }

    static int getToHexString2(String str, int i, int i2, AsmFailedHelper3 nVar, int i3) {
        int i4;
        int i5 = nVar.intValue;
        int i6 = 0;
        while (true) {
            char charAt = getCharAt(str, i, i2);
            int i7 = 0;
            while (charAt >= '0' && charAt <= '9') {
                i7 = ((i7 * 10) + charAt) - 48;
                i2++;
                charAt = getCharAt(str, i, i2);
            }
            if (charAt == '-') {
                i2++;
                charAt = getCharAt(str, i, i2);
                i4 = 0;
                while (charAt >= '0' && charAt <= '9') {
                    i4 = ((i4 * 10) + charAt) - 48;
                    i2++;
                    charAt = getCharAt(str, i, i2);
                }
            } else {
                i4 = i7;
            }
            int i8 = i4 - i7;
            if (i8 < 0) {
                throw new RuntimeException("141 Bits is negative: " + i8 + "; " + i7 + "; " + i4 + "; '" + str + "'; " + i2 + "; " + i + "; 0x" + Integer.toHexString(i3));
            }
            int i9 = (2 << i8) - 1;
            int i10 = ((i3 >> i6) & i9) << i7;
            i5 |= i10;
            if ((((i9 & ((-1) >> i6)) << i7) & i5) != i10) {
                throw ASM_FAILED_EXCEPTION2;
            }
            i6 += i8 + 1;
            int i11 = i2 + 1;
            if (charAt != ',') {
                nVar.intValue = i5;
                nVar.intValue2 = i6;
                return i2;
            }
            i2 = i11;
        }
    }

    static int getL(int i, AsmFailedCharAt n_d, boolean z) {
        int i2;
        String[] strArr = STRING_ARRAY2;
        int iJ = n_d.getCharAt2(strArr);
        if (iJ == -1) {
            throw ASM_FAILED_EXCEPTION2;
        }
        int i3 = i | iJ;
        if (!n_d.isCharAt(", ")) {
            return i3;
        }
        if (n_d.isCharAt("RRX")) {
            return i3 | 96;
        }
        if (z) {
            int iJ2 = n_d.getCharAt2(STRING_ARRAY4);
            if (iJ2 == -1) {
                throw ASM_FAILED_EXCEPTION2;
            }
            i3 |= iJ2 << 5;
            if (!n_d.isA(' ')) {
                throw ASM_FAILED_EXCEPTION2;
            }
        }
        if (n_d.isA('#')) {
            int iG = (int) n_d.getG();
            if (iG < 0 || iG > 32) {
                throw ASM_FAILED_EXCEPTION2;
            }
            if (iG == 32) {
                iG = 0;
            }
            i2 = iG << 7;
        } else {
            i3 |= 16;
            int iJ3 = n_d.getCharAt2(strArr);
            if (iJ3 == -1) {
                throw ASM_FAILED_EXCEPTION2;
            }
            i2 = iJ3 << 8;
        }
        return i3 | i2;
    }

    static void handleStringBuilder4(StringBuilder sb, int i, boolean z) {
        String str;
        String[] strArr = STRING_ARRAY2;
        sb.append(strArr[i & 15]);
        if ((i & 4080) != 0) {
            if ((i & 16) != 0) {
                if ((i & 128) == 128) {
                    str = " <illegal shifter operand>";
                } else {
                    sb.append(", ");
                    if (z) {
                        sb.append(STRING_ARRAY4[(i & 96) >> 5]);
                        sb.append(' ');
                    }
                    str = strArr[(i & 3840) >> 8];
                }
                sb.append(str);
                return;
            }
            int i2 = (i & 3968) >> 7;
            int i3 = (i & 96) >> 5;
            if (i2 == 0) {
                if (i3 == 3) {
                    sb.append(", RRX");
                    return;
                }
                i2 = 32;
            }
            sb.append(", ");
            if (z) {
                sb.append(STRING_ARRAY4[i3]);
                sb.append(' ');
            }
            sb.append('#');
            sb.append(i2);
        }
    }

    public static int getAsmFailed(AsmFailedHelper3 nVar, long j, String str) {
        if (nVar == null) {
            nVar = new AsmFailedHelper3();
        }
        int iA = AsmFailedLongBits.getNaARun(nVar, j, str, -1);
        if (iA != -1) {
            return iA;
        }
        String strTrim = getReplace(nVar, j, nVar.asmFailedCharAt.intValue4).trim();
        StringBuilder sb = new StringBuilder();
        sb.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.asm_failed), "ARM").trim());
        sb.append("\n'");
        sb.append(str);
        sb.append("'\n\n");
        sb.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.asm_suggestion), "\n'" + strTrim + "'\n").trim());
        AsmFailedException n_b = new AsmFailedException(sb.toString());
        int iIndexOf = strTrim.indexOf(59);
        if (iIndexOf != -1) {
            strTrim = strTrim.substring(0, iIndexOf).trim();
        }
        n_b.text2 = strTrim;
        n_b.text3 = str;
        throw n_b;
    }

    public static String getReplace(AsmFailedHelper3 nVar, long j, long j2) {
        if (nVar == null) {
            try {
                nVar = new AsmFailedHelper3();
            } catch (Throwable e) {
                String strReplace = e.toString().replace("java.lang.RuntimeException:", "RE:");
                WriteHelper.getG("Failed get OP 2", e);
                return strReplace;
            }
        }
        return AsmFailedLongBits.getToHexString(nVar, j, (int) j2);
    }

    public static int getAsmFailed2(AsmFailedHelper3 nVar, long j, String str) {
        if (nVar == null) {
            nVar = new AsmFailedHelper3();
        }
        int iA = AsmFailedLongBits4.getXmARun(nVar, j, str, -1);
        if (iA != -1) {
            return 65535 & iA;
        }
        String strTrim = getReplace2(nVar, j, nVar.asmFailedCharAt.intValue4).trim();
        StringBuilder sb = new StringBuilder();
        sb.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.asm_failed), "Thumb").trim());
        sb.append("\n'");
        sb.append(str);
        sb.append("'\n\n");
        sb.append(Tools.getConfigNumberLocale(DHelper.getF(R.string.asm_suggestion), "\n'" + strTrim + "'\n").trim());
        AsmFailedException n_b = new AsmFailedException(sb.toString());
        int iIndexOf = strTrim.indexOf(59);
        if (iIndexOf != -1) {
            strTrim = strTrim.substring(0, iIndexOf).trim();
        }
        n_b.text2 = strTrim;
        n_b.text3 = str;
        throw n_b;
    }

    public static String getReplace2(AsmFailedHelper3 nVar, long j, long j2) {
        long j3 = j2 & 63488;
        try {
            if (j3 != 63488 && j3 != 61440 && j3 != 59392) {
                return AsmFailedLongBits4.getXmBRun(j, (int) j2);
            }
            long j4 = (((j2 & (-65536)) >> 16) & 65535) | ((j2 & 65535) << 16);
            if (nVar == null) {
                nVar = new AsmFailedHelper3();
            }
            return AsmFailedToHex.getToHexString(nVar, j, (int) j4);
        } catch (Throwable e) {
            String strReplace = e.toString().replace("java.lang.RuntimeException:", "RE:");
            WriteHelper.getG("Failed get OP 1", e);
            return strReplace;
        }
    }

    static void handleToHexString(StringBuilder sb, long j, long j2) {
        if (j == 0) {
            if (j2 < 0) {
                sb.append('-');
                j2 = -j2;
            } else {
                sb.append('+');
            }
        }
        sb.append("0x");
        long j3 = j + j2;
        if (j3 != 0) {
            ItemContextMenu.getB(j3);
        }
        ToolsHelper11.getToHexString2(sb, 8, j3);
        sb.append("; ");
        sb.append(j2 <= 0 ? '-' : '+');
        sb.append("0x");
        if (j2 <= 0) {
            j2 = -j2;
        }
        sb.append(Long.toHexString(j2).toUpperCase(Locale.US));
        sb.append(' ');
        sb.append(j2 > 0 ? (char) 8595 : (char) 8593);
    }
}

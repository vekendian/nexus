package org.vekendian.nexus.core;

import android.util.SparseIntArray;

import org.vekendian.nexus.R;

import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper11;
import org.vekendian.nexus.util.ToolsHelper8;
import org.vekendian.nexus.util.ToolsHelper9;


public class NumberNameHelper {

    private static DeclaredFieldHelper declaredFieldHelper;

    private static DeclaredFieldHelper declaredFieldHelper2;

    private static DeclaredFieldHelper declaredFieldHelper3;
    private static DeclaredFieldHelper declaredFieldHelper4;
    private static final int[] INT_ARRAY;

    public long longValue;

    public long longValue2;

    public int intValue;

    public static final long[] LONG_ARRAY = {0, 255, 65535, 16777215, 4294967295L, 1099511627775L, 281474976710655L, 72057594037927935L, -1};
    private static SparseIntArray sparseIntArray2 = null;
    private static int intValue2 = 16777215;

    static {
        declaredFieldHelper = null;
        declaredFieldHelper2 = null;
        declaredFieldHelper3 = null;
        declaredFieldHelper4 = null;
        Object[] objArrK = TextHelper.getShiftLeft();
        DeclaredFieldHelper eVar = new DeclaredFieldHelper();
        DeclaredFieldHelper eVar2 = new DeclaredFieldHelper();
        handleDeclaredFieldHelper(eVar, eVar2, 1, "B: %s (%,d - %,d)", R.string.type_byte, objArrK[0], objArrK[1]);
        handleDeclaredFieldHelper(eVar, eVar2, 2, "W: %s (%,d - %,d)", R.string.type_word, objArrK[2], objArrK[3]);
        handleDeclaredFieldHelper(eVar, eVar2, 4, "D: %s (%,d - %,d)", R.string.type_dword, objArrK[4], objArrK[5]);
        handleDeclaredFieldHelper(eVar, eVar2, 8, "X: %s (%,d - %,d)", R.string.type_xor, objArrK[4], objArrK[5]);
        handleDeclaredFieldHelper(eVar, eVar2, 16, "F: %s (%.1e - %.1e)", R.string.type_float, Float.valueOf(-3.4028235E38f), Float.valueOf(Float.MAX_VALUE));
        handleDeclaredFieldHelper(eVar, eVar2, 32, "Q: %s (%,d - %,d)", R.string.type_qword, objArrK[6], objArrK[7]);
        handleDeclaredFieldHelper(eVar, eVar2, 64, "E: %s (%.1e - %.1e)", R.string.type_double, Double.valueOf(-1.7976931348623157E308d), Double.valueOf(Double.MAX_VALUE));
        declaredFieldHelper2 = eVar2;
        declaredFieldHelper = eVar;
        updateLocale();
        DeclaredFieldHelper eVar3 = new DeclaredFieldHelper();
        eVar3.append(536870912, "=");
        eVar3.append(67108864, "≥");
        eVar3.append(134217728, "≤");
        eVar3.append(268435456, "≠");
        declaredFieldHelper3 = eVar3;
        DeclaredFieldHelper eVar4 = new DeclaredFieldHelper();
        eVar4.append(536870912, "=");
        eVar4.append(268435456, "≠");
        declaredFieldHelper4 = eVar4;
        ToolsHelper9.handleClass(NumberNameHelper.class);
        INT_ARRAY = new int[]{8, 32, 1, 2, 64, 16, 4};
    }

    public NumberNameHelper() {
    }

    public NumberNameHelper(long address, long value, int flags) {
        this.longValue = address;
        this.longValue2 = value;
        this.intValue = flags;
    }

    public NumberNameHelper(NumberNameHelper item) {
        this(item.longValue, item.longValue2, item.intValue);
    }

    public static CharSequence getIntern(int flags) {
        return getCharSequence(flags & 127).toString().substring(0, 1).intern();
    }

    public static DeclaredFieldHelper getDeclaredFieldHelper3() {
        return declaredFieldHelper3;
    }

    public static DeclaredFieldHelper getDeclaredFieldHelper4() {
        return declaredFieldHelper4;
    }

    public static int getE(int flags) {
        if ((flags & 96) != 0) {
            return 8;
        }
        if ((flags & 28) != 0) {
            return 4;
        }
        if ((flags & 2) != 0) {
            return 2;
        }
        return (flags & 1) != 0 ? 1 : 8;
    }

    public static String getG(long address, int flags) {
        return ToolsHelper11.getToHexString3(8, getJ(address, flags));
    }

    public static String getI(long address, long value, int flags) {
        int type = flags & 127;
        String floatText = null;
        if (type == 8) {
            value ^= address;
        } else if (type == 16) {
            floatText = EMaxShowHelper.getE(value);
        } else if (type == 64 || type == 80) {
            floatText = EMaxShowHelper.getLongBitsTo(value);
        }
        return floatText == null ? ToolsHelper8.getC(value, type) : floatText;
    }

    public static String getTrim(long address, long value, int flags) {
        return getI(address, value, flags).trim();
    }

    public static String getM(long address, long value, int flags) {
        return getReverseBytes(address, value, flags, false);
    }

    private static String getReverseBytes(long address, long value, int flags, boolean reverse) {
        int type = flags & 127;
        if (type == 8) {
            value ^= address;
        }
        if (reverse) {
            int size = getE(type);
            int bits = size * 8;
            long reversed = Long.reverseBytes(value) >> (64 - bits);
            value = size != 8 ? reversed & ((1L << bits) - 1) : reversed;
        }
        return ToolsHelper8.getD(value, type, true);
    }

    public static String getP(long address, long value, int flags) {
        return getReverseBytes(address, value, flags, true);
    }

    public static int getR(int flags) {
        int type = flags & 127;
        if (type == 0 || type == 1 || type == 2 || type == 4 || type == 8 || type == 16 || type == 32 || type == 64 || type == 127) {
            return type;
        }
        return 127;
    }

    public static int getS(long address, boolean largestOnly) {
        return getT(address, largestOnly, null);
    }

    public static int getT(long address, boolean largestOnly, SparseIntArray typeCounts) {
        int types;
        long alignment = 3 & address;
        if (alignment != 0) {
            types = 0;
        } else {
            if (largestOnly) {
                return 32;
            }
            if (typeCounts != null) {
                typeCounts.put(32, typeCounts.get(32) + 1);
                typeCounts.put(64, typeCounts.get(64) + 1);
            }
            types = 96;
        }
        if (alignment == 0) {
            if (largestOnly) {
                return 4;
            }
            types |= 28;
            if (typeCounts != null) {
                typeCounts.put(4, typeCounts.get(4) + 1);
                typeCounts.put(8, typeCounts.get(8) + 1);
                typeCounts.put(16, typeCounts.get(16) + 1);
            }
        }
        if ((address & 1) == 0) {
            if (largestOnly) {
                return 2;
            }
            types |= 2;
            if (typeCounts != null) {
                typeCounts.put(2, typeCounts.get(2) + 1);
            }
        }
        int result = types | 1;
        if (typeCounts != null) {
            typeCounts.put(1, typeCounts.get(1) + 1);
        }
        return result;
    }

    private static void handleDeclaredFieldHelper(DeclaredFieldHelper fullNames, DeclaredFieldHelper shortNames, int key, String format, int nameRes, Object min, Object max) {
        String name = DHelper.getF(nameRes);
        int color = getTypeByte(key);
        fullNames.append(key, Tools.applySpan(Tools.getConfigNumberLocale(format, name, min, max), color));
        shortNames.append(key, Tools.applySpan(name, color));
    }

    public static TextHelperToHex getMessage2(TextHelperToHex result, String text, int flags, int nameRes, long address) {
        try {
            return TextHelper.getNumberOutOf(result, text, flags, true, address);
        } catch (NumberFormatException e) {
            String fieldName = DHelper.getF(nameRes);
            WriteHelper.getS("Failed parse '" + text + "' as " + flags + " on '" + fieldName + '\'', e);
            if ((e instanceof TextHelperLocaleDescException) || (e instanceof AsmFailedException)) {
                throw e;
            }
            NumberFormatException numberFormatException = new NumberFormatException(fieldName + ": " + e.getMessage());
            numberFormatException.initCause(e);
            throw numberFormatException;
        }
    }

    public static long getNumberName(TextHelperToHex result, String text, int flags) {
        return getMessage2(result, text, flags & 127, R.string.number_name, 0L).longValue;
    }

    public static long getNumberName2(long address, String text, int flags) {
        int type = flags & 127;
        long value = getMessage2(null, text, type, R.string.number_name, address).longValue;
        return type == 8 ? value ^ address : value;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0029 A[PHI: r0
      0x0029: PHI (r0v8 int) = (r0v4 int), (r0v11 int) binds: [B:27:0x0048, B:17:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    public static int getG2(int flags, long value, boolean signed) {
        int excluded;
        if (flags == 80 || flags == 64) {
            return flags;
        }
        if (signed) {
            excluded = (value >> 7) == -1 ? 0 : 1;
            if ((value >> 15) != -1) {
                excluded |= 2;
            }
            if ((value >> 31) != -1) {
                excluded |= 12;
            }
        } else {
            excluded = (value >> 8) == 0 ? 0 : 1;
            if ((value >> 16) != 0) {
                excluded |= 2;
            }
            if ((value >> 32) != 0) {
                excluded |= 12;
            }
        }
        return flags & (~excluded);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001e  */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x001e, please report this as an issue */
    public static long getToHexString(long value, int flags) {
        long fixed;
        int type = flags & 127;
        if (type == 1) {
            fixed = (byte) value;
        } else if (type == 2) {
            fixed = (short) value;
        } else if (type == 4 || type == 8) {
            fixed = (int) value;
        } else {
            fixed = value;
        }
        if (value != fixed) {
            WriteHelper.getD("fixValue[" + flags + ", " + Integer.toHexString(flags) + "]: " + value + '[' + Long.toHexString(value) + "] -> " + fixed + '[' + Long.toHexString(fixed) + ']');
        }
        return fixed;
    }

    public static long getJ(long address, int flags) {
        return address;
    }

    public static int getL(int flags) {
        if ((flags & 96) != 0 || (flags & 28) != 0) {
            return 4;
        }
        if ((flags & 2) != 0) {
            return 2;
        }
        return (flags & 1) != 0 ? 1 : 4;
    }

    public static int getTypeByte(int flags) {
        try {
            SparseIntArray sparseIntArray = sparseIntArray2;
            if (sparseIntArray == null) {
                sparseIntArray = new SparseIntArray(8);
                sparseIntArray.append(1, Tools.getD0(R.color.type_byte));
                sparseIntArray.append(2, Tools.getD0(R.color.type_word));
                sparseIntArray.append(4, Tools.getD0(R.color.type_dword));
                sparseIntArray.append(8, Tools.getD0(R.color.type_xor));
                sparseIntArray.append(16, Tools.getD0(R.color.type_float));
                sparseIntArray.append(32, Tools.getD0(R.color.type_qword));
                sparseIntArray.append(64, Tools.getD0(R.color.type_double));
                sparseIntArray2 = sparseIntArray;
                intValue2 = Tools.getD0(R.color.type_unknown);
            }
            int color = sparseIntArray.get(getR(flags));
            return color == 0 ? intValue2 : color;
        } catch (Throwable e) {
            WriteHelper.getL("Failed getColor for: " + flags, e);
            return intValue2;
        }
    }

    public static DeclaredFieldHelper getDeclaredFieldHelper(int flags) {
        return getDeclaredFieldHelper2(flags, 0L);
    }

    public static DeclaredFieldHelper getDeclaredFieldHelper2(int flags, long address) {
        DeclaredFieldHelper types = getDeclaredFieldHelper5(flags);
        types.remove(127);
        long alignment = 3 & address;
        if (alignment != 0) {
            types.remove(32);
            types.remove(64);
        }
        if (alignment != 0) {
            types.remove(4);
            types.remove(8);
            types.remove(16);
        }
        if ((address & 1) != 0) {
            types.remove(2);
        }
        return types;
    }

    public static DeclaredFieldHelper getDeclaredFieldHelper5(int flags) {
        return getKeyAt(flags, false);
    }

    public static DeclaredFieldHelper getKeyAt(int key, boolean withAuto) {
        DeclaredFieldHelper types = new DeclaredFieldHelper();
        int size = declaredFieldHelper.size();
        for (int i = 0; i < size; i++) {
            int typeKey = declaredFieldHelper.keyAt(i);
            if ((key & typeKey) == typeKey) {
                types.append(typeKey, (CharSequence) declaredFieldHelper.valueAt(i));
            }
        }
        if (withAuto && types.get(key) == null) {
            types.append(key, (CharSequence) declaredFieldHelper.get(127));
        }
        return types;
    }

    public static String getTypeEditLimit(int flags) {
        if (flags == 0 || (flags & 64) != 0) {
            return Tools.getConfigNumberLocale(DHelper.getF(R.string.type_edit_limit), Tools.getConfigNumberLocale("%.1e", Double.valueOf(-1.7976931348623157E308d)), Tools.getConfigNumberLocale("%.1e", Double.valueOf(Double.MAX_VALUE)));
        }
        if ((flags & 16) != 0) {
            return Tools.getConfigNumberLocale(DHelper.getF(R.string.type_edit_limit), Tools.getConfigNumberLocale("%.1e", Float.valueOf(-3.4028235E38f)), Tools.getConfigNumberLocale("%.1e", Float.valueOf(Float.MAX_VALUE)));
        }
        Object[] shiftLeft = TextHelper.getShiftLeft();
        int sizeIndex = getY2(flags) * 2;
        return Tools.getConfigNumberLocale(DHelper.getF(R.string.type_edit_limit), Tools.getConfigNumberLocale("%,d", shiftLeft[sizeIndex]), Tools.getConfigNumberLocale("%,d", shiftLeft[sizeIndex + 1]));
    }

    public static CharSequence getCharSequence(int flags) {
        CharSequence charSequence = (CharSequence) declaredFieldHelper.get(getR(flags));
        return charSequence == null ? "Unknown" : charSequence;
    }

    public static void updateLocale() {
        handleDeclaredFieldHelper(declaredFieldHelper, declaredFieldHelper2, 127, "A: %s (%.1e - %.1e) (" + DHelper.getF(R.string.slow) + ')', R.string.type_auto, Double.valueOf(-1.7976931348623157E308d), Double.valueOf(Double.MAX_VALUE));
    }

    public static CharSequence getCharSequence2(int flags) {
        CharSequence charSequence = (CharSequence) declaredFieldHelper2.get(getR(flags));
        return charSequence == null ? "Unknown" : charSequence;
    }

    public static int getW(int type) {
        if (type == 1) {
            return 50;
        }
        if (type == 2) {
            return 40;
        }
        if (type == 4) {
            return 10;
        }
        if (type == 8) {
            return 70;
        }
        if (type == 16) {
            return 20;
        }
        if (type != 32) {
            return type != 64 ? 250 : 30;
        }
        return 60;
    }

    public static NumberNameHelper2[] getValueAt(DeclaredFieldHelper types, SparseIntArray typeCounts) {
        int size = types.size();
        NumberNameHelper2[] items = new NumberNameHelper2[size];
        if (size == 1) {
            int onlyKey = types.keyAt(0);
            items[0] = new NumberNameHelper2(onlyKey, (CharSequence) types.valueAt(0), typeCounts == null ? 0 : typeCounts.get(onlyKey));
        } else {
            boolean[] placed = new boolean[size];
            int tailIndex = size - 1;
            for (int i = 0; i < size; i++) {
                int key = types.keyAt(i);
                if (key > -10) {
                    break;
                }
                items[tailIndex] = new NumberNameHelper2(key, (CharSequence) types.valueAt(i), typeCounts == null ? 0 : typeCounts.get(key));
                placed[i] = true;
                tailIndex--;
            }
            for (int key : INT_ARRAY) {
                int index = types.indexOfKey(key);
                if (index >= 0 && !placed[index]) {
                    items[tailIndex] = new NumberNameHelper2(key, (CharSequence) types.valueAt(index), typeCounts == null ? 0 : typeCounts.get(key));
                    placed[index] = true;
                    tailIndex--;
                }
            }
            int headIndex = 0;
            for (int i = 0; i < size; i++) {
                if (!placed[i]) {
                    int key = types.keyAt(i);
                    items[headIndex] = new NumberNameHelper2(key, (CharSequence) types.valueAt(i), typeCounts == null ? 0 : typeCounts.get(key));
                    headIndex++;
                }
            }
        }
        return items;
    }

    public static int getY2(int flags) {
        if ((flags & 96) != 0) {
            return 3;
        }
        if ((flags & 28) != 0) {
            return 2;
        }
        if ((flags & 2) != 0) {
            return 1;
        }
        return (flags & 1) != 0 ? 0 : 3;
    }

    public int getD() {
        return getE(this.intValue);
    }

    public String getF() {
        return getG(this.longValue, this.intValue);
    }

    public String getH() {
        return getI(this.longValue, this.longValue2, this.intValue);
    }

    public String getJ2() {
        return getTrim(this.longValue, this.longValue2, this.intValue);
    }

    public String getL2() {
        return getReverseBytes(this.longValue, this.longValue2, this.intValue, false);
    }

    public String getO() {
        return getReverseBytes(this.longValue, this.longValue2, this.intValue, true);
    }

    public int getQ() {
        return getR(this.intValue);
    }

    public boolean isV() {
        return (this.longValue & ((long) (getK() - 1))) == 0;
    }

    public void handleX(String text) {
        this.longValue2 = getNumberName2(this.longValue, text, this.intValue);
    }

    public void runA() {
        handleB(0);
    }

    public void handleB(int i2) {
        MainService.instance.exitHelper.handleNumberNameHelper(this, i2);
    }

    public NumberNameHelper getNumberNameHelper() {
        return new NumberNameHelper(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof NumberNameHelper)) {
            return false;
        }
        NumberNameHelper other = (NumberNameHelper) obj;
        if (this.longValue != other.longValue) {
            return false;
        }
        return ((other.intValue ^ this.intValue) & 127) == 0;
    }

    public NumberNameHelper3 getNumberName3(NumberNameHelper3 step, TextHelperToHex parsed, String text, long address, String stepText, int stepCount) {
        if (parsed == null) {
            parsed = getMessage2(null, text, this.intValue, R.string.number_name, address);
        }
        long value = parsed.longValue;
        if (stepCount != 0) {
            if (step == null) {
                TextHelperToHex stepValue = getMessage2(null, stepText, this.intValue, R.string.step_name, 0L);
                NumberNameHelper3 newStep = new NumberNameHelper3();
                newStep.floatValue = Float.intBitsToFloat((int) stepValue.longValue);
                newStep.doubleValue = Double.longBitsToDouble(stepValue.longValue);
                newStep.longValue = stepValue.longValue;
                step = newStep;
            }
            int type = parsed.intValue;
            if (type == 16) {
                value = Float.floatToRawIntBits(Float.intBitsToFloat((int) value) + (step.floatValue * stepCount));
            } else {
                value = type == 64 ? Double.doubleToRawLongBits(Double.longBitsToDouble(value) + (step.doubleValue * ((double) stepCount))) : value + (step.longValue * ((long) stepCount));
            }
        }
        if (this.intValue == 8) {
            value ^= this.longValue;
        }
        this.longValue2 = value;
        return step;
    }

    public int hashCode() {
        long address = this.longValue;
        return ((((int) (address ^ (address >>> 32))) + 31) * 31) + (this.intValue & 127);
    }

    public long getI2() {
        return getJ(this.longValue, this.intValue);
    }

    public int getK() {
        return getL(this.intValue);
    }

    public int getM2() {
        return getTypeByte(this.intValue);
    }

    public String toString() {
        return getF() + ": " + getH() + ' ' + ((Object) getCharSequence3()) + " (" + this.intValue + ')';
    }

    public CharSequence getCharSequence3() {
        return getCharSequence2(this.intValue);
    }

    public CharSequence getCharSequence4() {
        return getIntern(this.intValue);
    }
}

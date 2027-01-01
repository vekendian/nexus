package org.vekendian.nexus.util;

import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.WriteHelper;



public abstract class ToolsHelper8 {

    private static long[] longArray = new long[12];

    static {
        for (int i = 0; i < 3; i++) {
            /* the original dex builds the mask with a 64 bit shift
               (shl-long): for the 32 bit slot the shift distance is 32 and
               only the long form yields 0x100000000.  A java int shift
               masks the distance to five bits (1 << 32 == 1) which turns
               the dword mask into 0 and makes every dword value render as
               0. */
            long mask = (1L << ((1 << i) * 8)) - 1;
            long maxPositive = mask >> 1;
            long signExtension = ~maxPositive;
            int slot = i * 4;
            long[] masks = longArray;
            masks[slot] = mask & signExtension;
            masks[slot + 1] = maxPositive;
            masks[slot + 2] = signExtension;
            masks[slot + 3] = mask;
        }
    }

    public static boolean isA(long a, long b, int type) {
        int sizeIndex = NumberNameHelper.getY2(type);
        if (sizeIndex == 3) {
            return a < b;
        }
        int slot = sizeIndex * 4;
        long[] masks = longArray;
        long signBit = masks[slot];
        long aSign = a & signBit;
        long bSign = signBit & b;
        long valueMask = masks[slot + 1];
        long aValue = a & valueMask;
        long bValue = b & valueMask;
        if (aSign == bSign) {
            if (aValue >= bValue) {
                return false;
            }
        } else if (aSign == 0) {
            return false;
        }
        return true;
    }

    public static long getB(long value, int sizeIndex, boolean unsigned) {
        long mask;
        if (sizeIndex == 3) {
            return value;
        }
        int slot = sizeIndex * 4;
        if (unsigned) {
            mask = longArray[slot + 3];
        } else {
            long[] masks = longArray;
            if ((masks[slot] & value) != 0) {
                return value | masks[slot + 2];
            }
            mask = masks[slot + 1];
        }
        return value & mask;
    }

    public static String getC(long value, int type) {
        return getD(value, type, false);
    }

    public static String getD(long value, int type, boolean hex) {
        int sizeIndex = NumberNameHelper.getY2(type);
        long normalized = getB(value, sizeIndex, hex);
        return hex ? ToolsHelper11.getToHexString3(1 << (sizeIndex + 1), normalized) : getE(normalized);
    }

    private static String getE(long value) {
        String formatted = Tools.getFormat("%,d", "%d", null, Long.valueOf(value));
        if (formatted == null) {
            try {
                formatted = Long.toString(value);
            } catch (Throwable e) {
                WriteHelper.getS("Format fail 3", e);
            }
        }
        if (formatted == null) {
            try {
                formatted = "" + value;
            } catch (Throwable e) {
                WriteHelper.getS("Format fail 4", e);
            }
        }
        return formatted == null ? "fail" : formatted;
    }
}

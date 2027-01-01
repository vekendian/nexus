package org.vekendian.nexus.core;

import org.vekendian.nexus.R;

import java.text.DecimalFormat;

import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;


/** Number formatting for result values and the result-list limit/filter state behind gg.getResults. */
/** Number formatting for result values and the result-list limit/filter state behind gg.getResults. */
public abstract class EMaxShowHelper {

    private static int maxResultCount;

    private static EMaxHelper resultFilter = new EMaxHelper(0, 0, 0, 0, 0, 0, 0, 0, 0, 0.0d, 0);

    private static final DecimalFormat SCIENTIFIC_FORMAT = new DecimalFormat("0.0#######E0");

    private static final DecimalFormat PLAIN_FORMAT = new DecimalFormat("###,###,##0.0##########");

    public static String getFormat(double number) {
        double magnitude = Math.abs(number);
        return (((1.0E-6d >= magnitude || magnitude >= 1.0E10d) && magnitude != 0.0d) ? SCIENTIFIC_FORMAT : PLAIN_FORMAT).format(number).replace('E', 'e');
    }

    public static String getLongBitsTo(long bits) {
        return getFormat(Double.longBitsToDouble(bits));
    }

    public static String getC(float value) {
        return getFormat(value);
    }

    public static String getIntBitsTo(int bits) {
        return getC(Float.intBitsToFloat(bits));
    }

    public static String getE(long bits) {
        return getIntBitsTo((int) bits);
    }

    public static EMaxHelper getTrim(long addressMin, long addressMax, String valueMin, String valueMax, int type, String fractional, int pointer) {
        long valueMinBits;
        int valueMinType;
        long valueMaxBits;
        int valueMaxType;
        double fractionalValue;
        int fractionalMode;
        int mask = addressMin != 0 ? 1 : 0;
        if (addressMax != -1) {
            mask |= 2;
        }
        if (valueMin != null) {
            mask |= 4;
            TextHelperToHex parsed = TextHelper.getTextHelperTo(null, valueMin.trim(), 127, false);
            valueMinBits = parsed.longValue;
            valueMinType = parsed.intValue;
        } else {
            valueMinBits = 0;
            valueMinType = 0;
        }
        if (valueMax != null) {
            mask |= 8;
            TextHelperToHex parsed = TextHelper.getTextHelperTo(null, valueMax.trim(), 127, false);
            valueMaxBits = parsed.longValue;
            valueMaxType = parsed.intValue;
        } else {
            valueMaxBits = 0;
            valueMaxType = 0;
        }
        if (type != 0) {
            mask |= 16;
        }
        if (fractional != null) {
            String fractionalText = fractional.trim();
            mask |= 32;
            if (fractionalText.length() > 0 && fractionalText.charAt(0) == '!') {
                fractionalText = fractionalText.substring(1);
                fractionalMode = 268435456;
            } else {
                fractionalMode = 536870912;
            }
            fractionalValue = Double.longBitsToDouble(TextHelper.getTextHelperTo(null, fractionalText, 64, false).longValue);
        } else {
            fractionalValue = 0.0d;
            fractionalMode = 0;
        }
        return new EMaxHelper(pointer != 0 ? mask | 64 : mask, addressMin, addressMax, valueMinBits, valueMinType, valueMaxBits, valueMaxType, type, fractionalMode, fractionalValue, pointer);
    }

    public static void runG() {
        handleH((byte) 0, getIntValue(), 0, resultFilter);
    }

    public static void handleH(byte seq, int maxCount, int skip, EMaxHelper filter) {
        MainService.instance.exitHelper.handleY(seq, maxCount, skip, filter.intValue, filter.longValue, filter.longValue2, filter.longValue3, filter.intValue2, filter.longValue4, filter.intValue3, filter.intValue4, filter.intValue5, filter.doubleValue, filter.intValue6);
    }

    public static int getIntValue() {
        return maxResultCount;
    }

    public static void handleEMaxShow(MainService mainService) {
        int maxShown;
        try {
            maxShown = getFloatToRaw(Tools.getSharedPreferences2().getString(DHelper.getResourceEntryName(R.id.eMaxShow), "100"));
        } catch (NumberFormatException unused) {
            maxShown = 100;
        }
        handleP(maxShown);
    }

    public static boolean isK() {
        return resultFilter.intValue != 0;
    }

    public static int getL(long value) {
        int low = (int) (value & 2147483647L);
        return ((-2147483648L) & value) != 0 ? Integer.MIN_VALUE | low : low;
    }

    public static int getFloatToRaw(String text) {
        String trimmed = text.trim();
        Integer bits = trimmed.indexOf('.') != -1 ? Integer.valueOf(Float.floatToRawIntBits(Float.parseFloat(trimmed))) : null;
        int length = trimmed.length();
        int radix = 10;
        if (length >= 1) {
            int lastIndex = length - 1;
            char suffix = trimmed.charAt(lastIndex);
            if (suffix == 'h') {
                trimmed = trimmed.substring(0, lastIndex);
                radix = 16;
            }
            if (suffix == 'f') {
                trimmed = trimmed.substring(0, lastIndex);
                bits = Integer.valueOf(Float.floatToRawIntBits(Float.parseFloat(trimmed)));
            }
        }
        if (bits == null) {
            bits = Integer.valueOf(getL(TextHelper.getR(trimmed, radix)));
        }
        return bits.intValue();
    }

    public static void handleWrite(ScriptRecorder writer, boolean withFilter) {
        writer.write("gg.getResults(");
        writer.write(Integer.toString(getIntValue()));
        if (withFilter) {
            EMaxHelper filter = resultFilter;
            int mask = filter.intValue;
            writer.write(", ");
            writer.write("nil");
            writer.write(", ");
            if ((mask & 1) == 0) {
                writer.write("nil");
            } else {
                Script$Consts.isWrite2(writer, filter.longValue);
            }
            writer.write(", ");
            if ((mask & 2) == 0) {
                writer.write("nil");
            } else {
                Script$Consts.isWrite2(writer, filter.longValue2);
            }
            writer.write(", ");
            if ((mask & 4) == 0) {
                writer.write("nil");
            } else {
                Script$Consts.isWrite3(writer, NumberNameHelper.getI(0L, filter.longValue3, filter.intValue2));
            }
            writer.write(", ");
            if ((mask & 8) == 0) {
                writer.write("nil");
            } else {
                Script$Consts.isWrite3(writer, NumberNameHelper.getI(0L, filter.longValue4, filter.intValue3));
            }
            writer.write(", ");
            if ((mask & 16) == 0) {
                writer.write("nil");
            } else {
                Script$Consts.isWrite(writer, writer.scriptConsts.scriptConstArray2, filter.intValue4);
            }
            writer.write(", ");
            if ((mask & 32) == 0) {
                writer.write("nil");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(filter.intValue5 == 268435456 ? "|" : "");
                sb.append(filter.doubleValue);
                Script$Consts.isWrite3(writer, sb.toString());
            }
            writer.write(", ");
            if ((mask & 64) == 0) {
                writer.write("nil");
            } else {
                Script$Consts.isWrite(writer, writer.scriptConsts.scriptConstArray8, filter.intValue6);
            }
        }
        writer.write(")\n");
    }

    public static void handleTrim(String addressMinText, String addressMaxText, String valueMin, String valueMax, int type, String fractional, int pointer) {
        long addressMin;
        long addressMax;
        if (addressMinText == null) {
            addressMin = 0;
        } else {
            addressMin = TextHelper.getTextHelperTo(null, addressMinText.trim() + 'h', 127, false).longValue;
        }
        if (addressMaxText == null) {
            addressMax = -1;
        } else {
            addressMax = TextHelper.getTextHelperTo(null, addressMaxText.trim() + 'h', 127, false).longValue;
        }
        resultFilter = getTrim(addressMin, addressMax, valueMin, valueMax, type, fractional, pointer);
    }

    public static void handleP(int count) {
        maxResultCount = Math.min(Math.max(1, count), 100000);
    }
}

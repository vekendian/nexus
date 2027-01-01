package org.vekendian.nexus.ui.listener;

import android.content.DialogInterface;
import android.view.View;

import org.vekendian.nexus.R;

import java.util.Arrays;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.TextHelperLocaleDescException;
import org.vekendian.nexus.core.TextHelperToHex;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.view.MemoryRange;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/**
 * "Search known value" tool and the shared number-search engine behind it (also used by gg.searchNumber,
 * gg.searchPointer and the text search): parses plain, range (a~b), group (a;b::n) and XOR (aXn) queries
 * and starts the daemon search.
 */
public class BusyDialogFailClickListener extends ErrorClickListener implements View.OnClickListener {

    private static final int SIGN_EQUAL = 536870912;
    private static final int SIGN_NOT_EQUAL = 268435456;
    private static final int SIGN_LESS_OR_EQUAL = 134217728;
    private static final int SIGN_GREATER_OR_EQUAL = 67108864;
    /** Search flag: the value is XOR-encoded with a neighbour at the given offset. */
    private static final int FLAG_XOR = 2097152;
    /** Search flag: group values must appear in the given order ("::"). */
    private static final int FLAG_ORDERED_GROUP = 4194304;

    public static String text;

    public BusyDialogFailClickListener() {
        super(R.string.search_known_value, R.drawable.ic_magnify_white_24dp);
    }

    private static boolean startRangeSearch(byte callerId, long rangeFrom, long rangeTo, int xorOffset, int flags, long memoryFrom, long memoryTo, boolean newSearch, long limit) {
        MainService mainService = MainService.instance;
        if (!mainService.isA1()) {
            throw new NumberFormatException(DHelper.getF(R.string.busy_dialog_fail));
        }
        if (mainService.longValue4 != 0 && newSearch) {
            mainService.handleN(callerId);
        }
        if (mainService.longValue4 == 0) {
            mainService.flag14 = false;
            mainService.exitHelper.handleAbsolutePath(callerId);
        }
        mainService.handleVersionNumber(callerId);
        mainService.flag15 = false;
        mainService.exitHelper.handleValue2(callerId, rangeFrom, rangeTo, xorOffset, flags, memoryFrom, memoryTo, limit);
        MainService.handleN0(flags, callerId);
        return false;
    }

    private static boolean searchGroup(byte callerId, String input, int types, boolean ordered, boolean encrypted, int sign, long memoryFrom, long memoryTo, boolean newSearch, long limit) {
        BusyDialogHelper_2 group = parseGroupQuery(input.trim(), types, ordered);
        int flags = ordered ? FLAG_ORDERED_GROUP : 0;
        String errors = "";
        if (encrypted) {
            errors = Tools.getConfigNumberLocale(DHelper.getF(R.string.does_not_support), DHelper.getF(R.string.help_group_search_title), DHelper.getF(R.string.mode_hacking)) + '\n';
        }
        if (sign == SIGN_EQUAL || sign == SIGN_NOT_EQUAL) {
            flags |= sign;
        } else {
            errors = errors + Tools.getConfigNumberLocale(DHelper.getF(R.string.does_not_support), DHelper.getF(R.string.help_group_search_title), NumberNameHelper.getDeclaredFieldHelper3().get(sign)) + '\n';
        }
        if (errors.length() > 0) {
            throw new NumberFormatException(errors);
        }
        return startGroupSearch(callerId, group.longArray, group.longArray2, group.intArray, group.intValue, flags, memoryFrom, memoryTo, newSearch, limit);
    }

    private static boolean searchRange(byte callerId, String input, int types, boolean encrypted, int sign, long memoryFrom, long memoryTo, boolean newSearch, long limit, int extraFlags) {
        String query = input.trim();
        BusyDialogHelper3 xorQuery = getNumberOutOf(query, true);
        int xorOffset = xorQuery != null ? xorQuery.intValue : 0;
        if (xorQuery != null) {
            query = xorQuery.text;
        }
        BusyDialogHelper2 range = getRangeBoundsDiff(null, query, types, sign);
        String errors = "";
        if (encrypted) {
            errors = Tools.getConfigNumberLocale(DHelper.getF(R.string.does_not_support), DHelper.getF(R.string.help_range_search_title), DHelper.getF(R.string.mode_hacking)) + '\n';
        }
        if (sign != SIGN_EQUAL && sign != SIGN_NOT_EQUAL) {
            errors = errors + Tools.getConfigNumberLocale(DHelper.getF(R.string.does_not_support), DHelper.getF(R.string.help_range_search_title), NumberNameHelper.getDeclaredFieldHelper3().get(sign)) + '\n';
        }
        if (errors.length() > 0) {
            throw new NumberFormatException(errors);
        }
        if (xorOffset != 0) {
            range.intValue |= FLAG_XOR;
        }
        return startRangeSearch(callerId, range.longValue, range.longValue2, xorOffset, range.intValue | range.intValue2 | extraFlags, memoryFrom, memoryTo, newSearch, limit);
    }

    public static boolean isBusyDialogFail2(byte callerId, int textTypes, byte[] bytes, long memoryFrom, long memoryTo, boolean newSearch, long limit) {
        int types = textTypes & 127;
        MainService mainService = MainService.instance;
        if (mainService.longValue4 != 0 && !newSearch) {
            types &= MainService.getD() & 127;
        }
        if (types == 0) {
            mainService.handleN(callerId);
            return true;
        }
        if (!mainService.isA1()) {
            throw new NumberFormatException(DHelper.getF(R.string.busy_dialog_fail));
        }
        if (mainService.longValue4 != 0 && newSearch) {
            mainService.handleN(callerId);
        }
        if (mainService.longValue4 == 0) {
            mainService.flag14 = false;
            mainService.exitHelper.handleAbsolutePath(callerId);
        }
        mainService.handleVersionNumber(callerId);
        mainService.flag15 = false;
        mainService.exitHelper.handleText(callerId, types, bytes, memoryFrom, memoryTo, limit);
        MainService.handleN0(types, callerId);
        return false;
    }

    public static boolean isN(byte callerId, String input, int types, boolean encrypted, int sign, long memoryFrom, long memoryTo, boolean newSearch, long limit) {
        return isBusyDialogFail3(callerId, input, types, encrypted, sign, memoryFrom, memoryTo, newSearch, limit, 0);
    }

    public static boolean isBusyDialogFail3(byte callerId, String input, int types, boolean encrypted, int signFlags, long memoryFrom, long memoryTo, boolean newSearch, long limit, int extraFlags) {
        String query = input;
        int activeTypes = types & 127;
        int sign = signFlags & 1006632960;
        MainService mainService = MainService.instance;
        if (TextHelper.isCharAt(input)) {
            boolean result = isBusyDialogFail2(callerId, query.charAt(0) == ';' ? 2 : 1, TextHelper.getSubstring(input), memoryFrom, memoryTo, newSearch, limit);
            text = query;
            return result;
        }
        if (query.indexOf(';') != -1) {
            return searchGroup(callerId, input, activeTypes, query.contains("::"), encrypted, sign, memoryFrom, memoryTo, newSearch, limit);
        }
        if (query.indexOf('~') != -1 && TextHelper.getCharAt2(input) == 0) {
            return searchRange(callerId, input, activeTypes, encrypted, sign, memoryFrom, memoryTo, newSearch, limit, extraFlags);
        }
        if (mainService.longValue4 != 0 && !newSearch) {
            activeTypes &= MainService.getD() & 127;
        }
        if (activeTypes == 0) {
            mainService.handleN(callerId);
            return true;
        }
        BusyDialogHelper3 xorQuery = getNumberOutOf(query, true);
        int xorOffset = xorQuery != null ? xorQuery.intValue : 0;
        if (xorQuery != null) {
            query = xorQuery.text;
        }
        TextHelperToHex parsed = new TextHelperToHex();
        long value = NumberNameHelper.getNumberName(parsed, query, activeTypes);
        int resolvedTypes = activeTypes & parsed.intValue;
        if (Integer.bitCount(resolvedTypes) > 1) {
            resolvedTypes = NumberNameHelper.getG2(resolvedTypes, value, parsed.flag);
        } else if (!encrypted && resolvedTypes != 16 && resolvedTypes != 64
                && (sign == SIGN_LESS_OR_EQUAL || sign == SIGN_GREATER_OR_EQUAL)
                && query.indexOf('-') == -1
                && (value & (1L << ((NumberNameHelper.getE(resolvedTypes) * 8) - 1))) != 0) {
            // A "<=" / ">=" search for a value with the sign bit set is rewritten as an unsigned range search.
            WriteHelper.getD("unsigned search 1: '" + query + "' " + Integer.toHexString(resolvedTypes) + ' ' + encrypted + ' ' + Integer.toHexString(sign));
            String unsignedQuery;
            if (sign == SIGN_LESS_OR_EQUAL) {
                unsignedQuery = query + "~0";
                sign = SIGN_NOT_EQUAL;
            } else {
                unsignedQuery = query + "~-1";
                sign = SIGN_EQUAL;
            }
            WriteHelper.getD("unsigned search 2: '" + unsignedQuery + "' " + Integer.toHexString(resolvedTypes) + ' ' + encrypted + ' ' + Integer.toHexString(sign));
            return isBusyDialogFail3(callerId, unsignedQuery, resolvedTypes, encrypted, sign, memoryFrom, memoryTo, newSearch, limit, extraFlags);
        }
        if (encrypted && xorOffset == 0) {
            sign = 33554432;
        }
        int searchFlags = resolvedTypes | sign;
        if (xorOffset != 0) {
            if (encrypted) {
                throw new NumberFormatException(Tools.getConfigNumberLocale(DHelper.getF(R.string.does_not_support), DHelper.getF(R.string.help_xor_search_title), DHelper.getF(R.string.mode_hacking)));
            }
            searchFlags |= FLAG_XOR;
        }
        searchFlags |= extraFlags;
        if (!mainService.isA1()) {
            throw new NumberFormatException(DHelper.getF(R.string.busy_dialog_fail));
        }
        if (mainService.longValue4 != 0 && newSearch) {
            mainService.handleN(callerId);
        }
        if (mainService.longValue4 == 0) {
            mainService.flag14 = false;
            mainService.exitHelper.handleAbsolutePath(callerId);
        }
        mainService.handleVersionNumber(callerId);
        mainService.flag15 = false;
        mainService.exitHelper.handleValue(callerId, value, xorOffset, searchFlags, memoryFrom, memoryTo, limit);
        MainService.handleN0(resolvedTypes, callerId);
        return false;
    }

    public static boolean isBusyDialogFail4(byte callerId, short maxOffset, long memoryFrom, long memoryTo, long limit) {
        MainService mainService = MainService.instance;
        if (mainService.longValue4 == 0) {
            mainService.handleN(callerId);
            return true;
        }
        if (!mainService.isA1()) {
            throw new NumberFormatException(DHelper.getF(R.string.busy_dialog_fail));
        }
        mainService.handleVersionNumber(callerId);
        mainService.flag15 = false;
        ToolsHelperProcessName processInfo = mainService.z1_d3;
        int pointerType = (processInfo == null || !processInfo.flag4) ? 4 : 32;
        mainService.exitHelper.handleToHexString2(callerId, maxOffset, pointerType, memoryFrom, memoryTo, limit);
        MainService.handleN0(pointerType, callerId);
        return false;
    }

    public static boolean isQ(String input, int types, boolean encrypted, int sign, long memoryFrom, long memoryTo, boolean newSearch, long limit) {
        return isWrite(input, types, encrypted, sign, memoryFrom, memoryTo, newSearch, limit, 0);
    }

    public static boolean isWrite(String input, int types, boolean encrypted, int sign, long memoryFrom, long memoryTo, boolean newSearch, long limit, int extraFlags) {
        String query = ErrorClickListener.getCharAt(input);
        boolean result = isBusyDialogFail3((byte) 0, query, types, encrypted, sign, memoryFrom, memoryTo, newSearch, limit, extraFlags);
        ScriptRecorder recorder = MainService.instance.c2Var3;
        if (recorder == null) {
            return result;
        }
        String scriptTail;
        if ((extraFlags & 1048576) != 0) {
            scriptTail = "\n-- pointer search by address: not recorded (no gg.searchNumber/gg.refineNumber equivalent for the ARM64 tag-normalizing pointer comparison)\n";
        } else {
            if (newSearch) {
                recorder.write("\ngg.clearResults()\n");
            }
            recorder.write((newSearch || MainService.instance.longValue4 == 0) ? "gg.searchNumber(" : "gg.refineNumber(");
            Script$Consts.isWriter(recorder, query);
            recorder.write(", ");
            Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray2, types);
            recorder.write(", ");
            recorder.write(Boolean.toString(encrypted));
            recorder.write(", ");
            Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray4, sign);
            recorder.write(", ");
            Script$Consts.isWrite2(recorder, memoryFrom);
            recorder.write(", ");
            Script$Consts.isWrite2(recorder, memoryTo);
            recorder.write(", ");
            recorder.write(Long.toString(limit));
            scriptTail = ")\n";
        }
        recorder.write(scriptTail);
        return result;
    }

    /**
     * For a single integer type whose lower bound is non-negative and upper bound has the sign bit set,
     * swaps the bounds and inverts the sign so the range is searched as unsigned.
     */
    private static void makeRangeUnsigned(BusyDialogHelper2 range, String query) {
        int type = range.intValue & 127;
        long signBit = 1L << ((NumberNameHelper.getE(type) * 8) - 1);
        if (Integer.bitCount(type) != 1 || type == 16 || type == 64 || query.indexOf('-') != -1 || (range.longValue & signBit) != 0 || (range.longValue2 & signBit) == 0) {
            return;
        }
        WriteHelper.getD("unsigned search 3: '" + query + "' " + range.longValue + ' ' + range.longValue2 + ' ' + Integer.toHexString(type) + ' ' + Integer.toHexString(range.intValue2));
        long upperBound = range.longValue2;
        range.longValue2 = range.longValue;
        range.longValue = upperBound;
        range.intValue2 = range.intValue2 == SIGN_EQUAL ? SIGN_NOT_EQUAL : SIGN_EQUAL;
        WriteHelper.getD("unsigned search 4: '" + query + "' " + range.longValue + ' ' + range.longValue2 + ' ' + Integer.toHexString(type) + ' ' + Integer.toHexString(range.intValue2));
    }

    public static int getT(String input, int types, boolean ordered) {
        try {
            BusyDialogHelper_2 group = parseGroupQuery(input, types, ordered);
            int lastIndex = group.intArray.length - 1;
            int size = 0;
            for (int index = 0; index < lastIndex; index++) {
                size += NumberNameHelper.getE(group.intArray[index]);
            }
            return size + 1;
        } catch (NumberFormatException unused) {
            return 2;
        }
    }

    /** Parses "v1;v2;...[:area]" (or "::" for an ordered group) into its values, types and search area. */
    private static BusyDialogHelper_2 parseGroupQuery(String input, int types, boolean ordered) {
        String query = input.trim();
        String separator = ordered ? "::" : ":";
        String[] parts = query.split(separator);
        if (parts.length > 2) {
            throw new NumberFormatException(DHelper.getF(R.string.too_many) + " '" + separator + '\'');
        }
        int area = (int) (parts.length == 1 ? 512L : TextHelper.getTextHelperTo4(parts[1]).longValue);
        if (area < 2 || area > 65536) {
            TextHelperLocaleDescException error = new TextHelperLocaleDescException(Tools.getConfigNumberLocale(DHelper.getF(R.string.invalid_area), 2, 65536) + ' ' + area);
            error.handleA(65536L);
            throw error;
        }
        String[] numbers = parts[0].split(";");
        if (numbers.length < 2) {
            throw new NumberFormatException(DHelper.getF(R.string.union_need_two_numbers));
        }
        if (numbers.length > 64) {
            throw new NumberFormatException(Tools.getN1(R.string.too_many_union_numbers) + ": 64");
        }
        BusyDialogHelper_2 group = new BusyDialogHelper_2(numbers.length);
        TextHelperToHex parsed = null;
        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index].indexOf('~') != -1) {
                BusyDialogHelper2 range = getRangeBoundsDiff(parsed, numbers[index], types, SIGN_EQUAL);
                group.longArray[index] = range.longValue;
                group.longArray2[index] = range.longValue2;
                group.intArray[index] = range.intValue2 | range.intValue;
            } else {
                parsed = TextHelper.getTextHelperTo(parsed, numbers[index], types, false);
                group.longArray[index] = parsed.longValue;
                group.longArray2[index] = 0;
                group.intArray[index] = parsed.intValue;
            }
        }
        group.intValue = area;
        return group;
    }

    public static BusyDialogHelper2 getRangeBoundsDiff(TextHelperToHex parsed, String input, int types, int sign) {
        String query = input.trim();
        String separator = "~~";
        if (query.contains("~~")) {
            sign = sign == SIGN_EQUAL ? SIGN_NOT_EQUAL : SIGN_EQUAL;
        } else {
            separator = "~";
        }
        String[] bounds = query.split(separator);
        if (bounds.length > 2) {
            throw new NumberFormatException(DHelper.getF(R.string.too_many) + " '" + separator + '\'');
        }
        if (bounds.length != 2) {
            bounds = Arrays.copyOf(bounds, 2);
        }
        long[] values = new long[2];
        int[] boundTypes = new int[2];
        // The upper bound is parsed first; the lower bound must then match its type.
        for (int index = 1; index >= 0; index--) {
            String bound = bounds[index];
            String boundText = bound != null ? bound.trim() : "";
            parsed = TextHelper.getTextHelperTo(parsed, boundText, index == 1 ? types : boundTypes[1], false);
            if (types == 127 && parsed.intValue == 64 && "BWDXFQEAbwdxfqea".indexOf(boundText.charAt(boundText.length() - 1)) == -1) {
                parsed.intValue |= 16;
            }
            values[index] = parsed.longValue;
            boundTypes[index] = parsed.intValue;
        }
        int commonTypes = boundTypes[0] & boundTypes[1];
        if (commonTypes == 0) {
            throw new NumberFormatException(DHelper.getF(R.string.range_bounds_diff_types) + '\n');
        }
        if (types == 127 && (commonTypes & 32) == 0) {
            for (int boundIndex = 0; boundIndex < 2; boundIndex++) {
                if ((boundTypes[boundIndex] & 32) != 0) {
                    values[boundIndex] = Double.doubleToRawLongBits(values[boundIndex]);
                }
            }
        }
        BusyDialogHelper2 range = new BusyDialogHelper2();
        range.longValue = values[0];
        range.longValue2 = values[1];
        range.intValue = commonTypes;
        range.intValue2 = sign;
        makeRangeUnsigned(range, query);
        return range;
    }

    public static BusyDialogHelper3 getNumberOutOf(String input, boolean validate) {
        if (TextHelper.isCharAt(input) || TextHelper.getCharAt2(input) != 0) {
            return null;
        }
        if (input.indexOf('X') == -1 && input.indexOf('x') == -1) {
            return null;
        }
        BusyDialogHelper3 xorQuery = new BusyDialogHelper3();
        String[] parts = input.split("[Xx]");
        String offsetText = parts.length == 2 ? parts[1] : "";
        int xorOffset = (int) TextHelper.getTextHelperTo(null, offsetText, 2, false).longValue;
        xorQuery.text = parts.length > 0 ? parts[0] : "";
        if (!validate || (xorOffset >= 1 && xorOffset <= 4096)) {
            xorQuery.intValue = xorOffset;
            return xorQuery;
        }
        TextHelperLocaleDescException error = new TextHelperLocaleDescException(Tools.getConfigNumberLocale(DHelper.getF(R.string.number_out_of_range), offsetText) + " [1; 4096]");
        error.handleC(offsetText);
        throw error;
    }

    private static boolean startGroupSearch(byte callerId, long[] values, long[] upperValues, int[] valueTypes, int area, int flags, long memoryFrom, long memoryTo, boolean newSearch, long limit) {
        MainService mainService = MainService.instance;
        if (!mainService.isA1()) {
            throw new NumberFormatException(DHelper.getF(R.string.busy_dialog_fail));
        }
        if (mainService.longValue4 != 0 && newSearch) {
            mainService.handleN(callerId);
        }
        if (mainService.longValue4 == 0) {
            mainService.flag14 = false;
            mainService.exitHelper.handleAbsolutePath(callerId);
        }
        mainService.runQ();
        mainService.flag15 = false;
        mainService.exitHelper.handleN0(callerId, flags, area, valueTypes, values, upperValues, memoryFrom, memoryTo, limit);
        int allTypes = 0;
        for (int valueType : valueTypes) {
            allTypes |= valueType;
        }
        MainService.handleN0(allTypes, callerId);
        return false;
    }

    @Override
    public void handleDialogInterface(DialogInterface dialogInterface, int types) {
        isQ(searcher3.getQuery(), types, searcher3.isHackingMode(), searcher3.getSign(), searcher3.getMemoryBound(0), searcher3.getMemoryBound(1), intValue2 == -3, searcher3.getResultLimit());
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        text2 = searcher3.getQuery();
        intValue = searcher3.getSign();
        MainService.intValue2 = searcher3.getEffectiveType();
        super.onDismiss(dialog);
    }

    public void handlePerformClick(String query) {
        if (query == null) {
            query = "";
        }
        text2 = query;
        getImageView().performClick();
    }

    public void handlePerformClick2(String query) {
        getImageView().performClick();
        MemoryRange memoryRange = searcher3.memoryRange2;
        memoryRange.setType(2);
        memoryRange.setAddress(query);
    }

    /** Parsed group search query ("a;b;c:area"): per-value lower/upper bounds, value types and the search area. */
    static class BusyDialogHelper_2 {

        long[] longArray;

        long[] longArray2;

        int[] intArray;

        int intValue = 2;

        public BusyDialogHelper_2(int valueCount) {
            this.longArray = new long[valueCount];
            this.longArray2 = new long[valueCount];
            this.intArray = new int[valueCount];
        }
    }

}

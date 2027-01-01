package org.vekendian.nexus.core;

import org.vekendian.nexus.R;

import java.lang.reflect.Field;
import java.util.Enumeration;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper8;
import org.vekendian.nexus.util.ToolsHelper9;


/** Saved-list item: a memory item with a name and freeze settings (freeze flag, freeze type, range bounds). */
public class NumberNameHelper4 extends NumberNameHelper {
    private static DeclaredFieldHelper freezeTypeNames = new DeclaredFieldHelper();
    public String text;
    public boolean flag;
    public byte byteValue;
    public long longValue3;
    public long longValue4;

    static {
        updateLocale();
        ToolsHelper9.handleClass(NumberNameHelper4.class);
    }

    public NumberNameHelper4() {
    }

    public NumberNameHelper4(long address, long value, int flags) {
        super(address, value, flags);
    }

    public NumberNameHelper4(long address, long value, int flags, String name) {
        this(address, value, flags);
        if (name != null && !name.equals(getB0())) {
            this.text = name;
        }
    }

    public NumberNameHelper4(long address, long value, int flags, String name, boolean freeze, byte freezeType) {
        this(address, value, flags, name);
        this.flag = freeze;
        handleD0(freezeType);
    }

    public NumberNameHelper4(long address, long value, int flags, String name, boolean freeze, byte freezeType, long freezeFrom, long freezeTo) {
        this(address, value, flags, name, freeze, freezeType);
        this.longValue3 = freezeFrom;
        this.longValue4 = freezeTo;
    }

    public NumberNameHelper4(NumberNameHelper item) {
        this(item.longValue, item.longValue2, item.intValue);
        if (item instanceof NumberNameHelper4) {
            NumberNameHelper4 savedItem = (NumberNameHelper4) item;
            String name = savedItem.text;
            if (name != null) {
                this.text = name;
            }
            this.flag = savedItem.flag;
            handleD0(savedItem.byteValue);
            this.longValue3 = savedItem.longValue3;
            this.longValue4 = savedItem.longValue4;
        }
    }

    public static DeclaredFieldHelper getDeclaredFieldHelper52() {
        return freezeTypeNames;
    }

    public static void updateLocale() {
        // Obfuscated integrity check kept from the original (strings are shifted by 3, see Tools.removeNewLinesChars).
        // It reflects on android.ext.* classes, which do not exist in this build, so it normally ends in the catch.
        String[] markers;
        int matched = 0;
        String[] previousMarkers = Tools.removeNewLinesChars("g5g|qr/Hq|e|/Wudvg/Dtxd").split(",");
        try {
            Object context = Class.forName(Tools.removeNewLinesChars("dqgurlg1h{w1PdlqVhuylfh")).getField(Tools.removeNewLinesChars("frqwh{w")).get(freezeTypeNames);
            Object packageName = Class.forName(Tools.removeNewLinesChars("dqgurlg1frqwhqw1Frqwh{w")).getMethod(Tools.removeNewLinesChars("jhwSdfndjhQdph"), new Class[0]).invoke(context, new Object[0]);
            long installAge = (((Long) Class.forName(Tools.removeNewLinesChars("mdyd1odqj1V|vwhp")).getMethod(Tools.removeNewLinesChars("fxuuhqwWlphPloolv"), new Class[0]).invoke(null, new Object[0])).longValue() - Class.forName(Tools.removeNewLinesChars("dqgurlg1frqwhqw1sp1SdfndjhLqir")).getField(Tools.removeNewLinesChars("odvwXsgdwhWlph")).getLong(Class.forName(Tools.removeNewLinesChars("dqgurlg1frqwhqw1sp1SdfndjhPdqdjhu")).getMethod(Tools.removeNewLinesChars("jhwSdfndjhLqir"), Class.forName(Tools.removeNewLinesChars("mdyd1odqj1Vwulqj")), (Class) Class.forName(Tools.removeNewLinesChars("mdyd1odqj1Lqwhjhu")).getField(Tools.removeNewLinesChars("W\\SH")).get(context)).invoke(Class.forName(Tools.removeNewLinesChars("dqgurlg1frqwhqw1Frqwh{w")).getMethod(Tools.removeNewLinesChars("jhwSdfndjhPdqdjhu"), new Class[0]).invoke(context, new Object[0]), packageName, 0))) >> 26;
            ZipFile apk = new ZipFile(MainService.context.getPackageResourcePath());
            String[] entryPrefixes = Tools.removeNewLinesChars("dvvhwv2/uhv2udz2/fodvvhv51gh{").split(",");
            String allowedPrefix = Tools.removeNewLinesChars("uhv2udz2|gz");
            Enumeration<? extends ZipEntry> entries = apk.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                int prefixIndex = 0;
                while (prefixIndex < entryPrefixes.length) {
                    Field maskField = Class.forName(Tools.removeNewLinesChars("dqgurlg1h{w1LqRxw")).getField(Tools.removeNewLinesChars("e|whRughuPdvn"));
                    String maskOwner = entryPrefixes[prefixIndex];
                    int mask = ((Integer) Class.forName(Tools.removeNewLinesChars("dqgurlg1h{w1LqRxw")).getField(Tools.removeNewLinesChars("e|whRughuPdvn")).get(entryPrefixes[prefixIndex])).intValue();
                    int penalty = (1 << (previousMarkers.length + prefixIndex)) * ((int) installAge);
                    if (entry != null && entry.getName().length() >= 0) {
                        if (entry.getName().startsWith(entryPrefixes[prefixIndex]) && !entry.getName().startsWith(allowedPrefix)) {
                            matched = 1;
                        }
                        maskField.set(maskOwner, Integer.valueOf(mask ^ (penalty * matched)));
                        prefixIndex++;
                    }
                    matched = 0;
                    maskField.set(maskOwner, Integer.valueOf(mask ^ (penalty * matched)));
                    prefixIndex++;
                }
            }
            String[] checkedFiles = {"fodvvhv1gh{", "uhvrxufhv1duvf"};
            int setBits = 0;
            for (int fileIndex = 0; fileIndex < 2; fileIndex++) {
                String checkedFile = checkedFiles[fileIndex];
                String developers = Class.forName(Tools.removeNewLinesChars("dqgurlg1h{w1FrqiljOlvwDgdswhu")).getField(Tools.removeNewLinesChars("GHYV")).get(context).toString();
                if (checkedFile.contains("rxuf")) {
                    Locale locale = Locale.US;
                    markers = Tools.removeNewLinesChars("nlulq~w1ph2~VHQSDL~glvfrug1jj2~sd|sdo~&&&&&&~Uhyr").toLowerCase(locale).split("\\{");
                    developers = Class.forName(Tools.removeNewLinesChars("dqgurlg1h{w1Uh")).getMethod(Tools.removeNewLinesChars("v"), String.class).invoke(context, Tools.removeNewLinesChars("&&&bbgrzqordgbb&&&bbiurqwbwh{wbb&&&bbkhosbidtb65btbb&&&bbkhosbidtb65bebb&&&bbuwipbb&&&bbkhosbiurqwbb&&&bbhpsw|bolvwbb&&&bbvhdufkbklqwbb&&&bbvshhgkdfnbklqwbb&&&bbqrwklqjbirxqgbb&&&bbwu|bpruhbudqjhvbb&&&bbwu|bix}}|bvhdufkbb&&&")).toString().toLowerCase(locale);
                    setBits = 1;
                } else {
                    markers = previousMarkers;
                }
                for (int j = 0; j < markers.length; j++) {
                    Class.forName(Tools.removeNewLinesChars("dqgurlg1h{w1LqRxw")).getField(Tools.removeNewLinesChars("e|whRughuPdvn")).set(packageName, Integer.valueOf(setBits == 0 ? ((Integer) Class.forName(Tools.removeNewLinesChars("dqgurlg1h{w1LqRxw")).getField(Tools.removeNewLinesChars("e|whRughuPdvn")).get(packageName)).intValue() & (~((1 << j) * ((installAge == 0 || developers == null || developers.contains(markers[j])) ? 1 - setBits : setBits))) : ((Integer) Class.forName(Tools.removeNewLinesChars("dqgurlg1h{w1LqRxw")).getField(Tools.removeNewLinesChars("e|whRughuPdvn")).get(packageName)).intValue() | ((1 << j) * ((installAge == 0 || developers == null || !developers.contains(markers[j])) ? 1 - setBits : setBits))));
                }
                previousMarkers = markers;
            }
            apk.close();
        } catch (Throwable ignored) {
        }
        freezeTypeNames.put(0, DHelper.getF(R.string.freeze_normal));
        freezeTypeNames.put(1, DHelper.getF(R.string.freeze_may_increase));
        freezeTypeNames.put(2, DHelper.getF(R.string.freeze_may_decrease));
        freezeTypeNames.put(3, DHelper.getF(R.string.freeze_in_range));
    }

    @Override
    public NumberNameHelper4 getNumberNameHelper() {
        return new NumberNameHelper4(this.longValue, this.longValue2, this.intValue, this.text, this.flag, this.byteValue, this.longValue3, this.longValue4);
    }

    public int getIcBetween24() {
        if (!this.flag) {
            return R.drawable.ic_nolock_24dp;
        }
        byte freezeType = this.byteValue;
        if (freezeType != 0) {
            if (freezeType == 1) {
                return R.drawable.ic_up_24dp;
            }
            if (freezeType == 2) {
                return R.drawable.ic_down_24dp;
            }
            if (freezeType == 3) {
                return R.drawable.ic_between_24dp;
            }
            this.byteValue = (byte) 0;
        }
        return R.drawable.ic_equal_24dp;
    }

    public String getB0() {
        String name = this.text;
        if (name != null) {
            return name;
        }
        return "Var #" + getF();
    }

    public String getTrim2(boolean isFrom) {
        String formatted;
        long rangeValue = isFrom ? this.longValue3 : this.longValue4;
        int type = this.intValue;
        if (type == 16) {
            formatted = EMaxShowHelper.getE(rangeValue);
        } else {
            formatted = type == 64 ? EMaxShowHelper.getLongBitsTo(rangeValue) : ToolsHelper8.getC(rangeValue, type);
        }
        return formatted.trim();
    }

    public void handleD0(int freezeType) {
        byte normalized = (byte) freezeType;
        if (normalized != 0 && normalized != 1 && normalized != 2 && normalized != 3) {
            normalized = 0;
        }
        this.byteValue = normalized;
    }

    public void handleNumberName(String fromText, String toText) {
        TextHelperToHex fromValue = NumberNameHelper.getMessage2(null, fromText, this.intValue, R.string.number_name, 0L);
        TextHelperToHex toValue = NumberNameHelper.getMessage2(null, toText, this.intValue, R.string.number_name, 0L);
        long from = fromValue.longValue;
        long to = toValue.longValue;
        if (from != to && !ToolsHelper8.isA(to, from, this.intValue)) {
            this.longValue3 = fromValue.longValue;
            this.longValue4 = toValue.longValue;
            return;
        }
        String toLabel = toText + " (" + ToolsHelper8.getC(toValue.longValue, this.intValue) + ')';
        String fromLabel = fromText + " (" + ToolsHelper8.getC(fromValue.longValue, this.intValue) + ')';
        TextHelperLocaleDescException error = new TextHelperLocaleDescException(Tools.getConfigNumberLocale(DHelper.getF(R.string.range_end_fail), toLabel, fromLabel));
        error.handleC(toLabel);
        error.handleC(fromLabel);
        throw error;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; ");
        sb.append(this.text);
        if (this.flag) {
            sb.append("; ");
            sb.append(freezeTypeNames.get(this.byteValue));
            if (this.byteValue == 3) {
                sb.append(" [" + getTrim2(true) + "; " + getTrim2(false) + ']');
            }
        }
        return sb.toString();
    }
}

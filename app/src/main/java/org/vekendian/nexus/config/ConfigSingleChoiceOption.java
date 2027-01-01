package org.vekendian.nexus.config;

import android.content.DialogInterface;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.util.Tools;


/** Single-choice option shown as a list dialog, with the default item marked; values may map through a value table. */
public class ConfigSingleChoiceOption extends ConfigOption {
    int[] intArray2;
    CharSequence[] charSequenceArray3;
    int[] itemValues;

    public ConfigSingleChoiceOption(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
        super(id, titleRes, defaultValue, key, perProcess);
        this.charSequenceArray3 = null;
        this.itemValues = null;
        this.intArray2 = itemNameRes;
    }

    public ConfigSingleChoiceOption(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess, int helpRes) {
        this(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        this.intValue8 = helpRes;
    }

    @Override
    public void showDialog() {
        buildItems();
        CharSequence[] itemNames = this.charSequenceArray3;
        int[] nameRes = this.intArray2;
        if (nameRes != null) {
            itemNames = new CharSequence[nameRes.length];
            for (int index = 0; index < nameRes.length; index++) {
                itemNames[index] = DHelper.getF(nameRes[index]);
            }
        }
        showChoiceDialog(itemNames);
    }

    @Override
    public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
        this.intValue6 = valueAt(which);
        Config.save();
        Tools.handleClass(dialogInterface);
        return true;
    }

    /** Stored value for the list item at {@code index}. */
    public int valueAt(int index) {
        buildItems();
        int[] values = this.itemValues;
        return values == null ? index : values[index];
    }

    /** Lazily builds the value table and item names; overridden by options with computed items. */
    protected void buildItems() {
    }

    protected void showChoiceDialog(CharSequence[] itemNames) {
        int defaultIndex = indexOfValue(this.intValue5);
        CharSequence[] items = new CharSequence[itemNames.length];
        for (int index = 0; index < itemNames.length; index++) {
            items[index] = (index != defaultIndex || itemNames[index] == null) ? itemNames[index] : itemNames[index] + " (" + DHelper.getF(R.string.default_mark) + ')';
        }
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Config.inflateOptionTitle(this.intValue4, this.intValue8, this.flag2)).setSingleChoiceItems(items, indexOfValue(this.intValue6), this));
    }

    /** List item index showing the stored {@code value} (0 when unknown). */
    public int indexOfValue(int value) {
        buildItems();
        if (this.itemValues == null) {
            return value;
        }
        int[] values = this.itemValues;
        for (int index = 1; index < values.length; index++) {
            if (values[index] == value) {
                return index;
            }
        }
        return 0;
    }

    @Override
    public String toString() {
        CharSequence valueName;
        try {
            int index = indexOfValue(this.intValue6);
            int[] nameRes = this.intArray2;
            valueName = nameRes != null ? DHelper.getF(nameRes[index]) : this.charSequenceArray3[index];
        } catch (IndexOutOfBoundsException unused) {
            valueName = null;
        }
        if (valueName == null) {
            valueName = "int:" + this.intValue6;
        }
        return Tools.getN1(this.intValue4) + ": " + valueName;
    }
}

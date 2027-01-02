package org.vekendian.nexus.config;

import android.content.DialogInterface;

import org.vekendian.nexus.core.DHelper;



/**
 * Base class of a persisted configuration option: holds its key, default and current value, registers itself
 * in {@link Config} by view id and handles the dialog button that changes it.
 */
public abstract class ConfigOption implements DialogInterface.OnClickListener {

    int intValue4;

    int intValue5;

    String text;

    public int intValue6;

    public boolean nexusPerProcess() {
        return flag2;
    }

    boolean isLong;

    boolean flag2;
    protected ConfigOptionChangeListener config$p$b2;

    int valueHigh = 0;
    int intValue8 = -1;
    protected ConfigOptionWhichFilter config$p$a2 = null;

    public ConfigOption(int id, int titleRes, int defaultValue, String key, boolean perProcess) {
        this.intValue4 = titleRes;
        this.intValue5 = defaultValue;
        this.text = key;
        this.intValue6 = defaultValue;
        this.flag2 = perProcess;
        applyValue();
        Config.declaredFieldHelper.put(id, this);
    }

    public CharSequence getDisplayText() {
        return toString();
    }

    public abstract void showDialog();

    public long getLongValue() {
        return ((long) this.intValue6) | (((long) this.valueHigh) << 32);
    }

    protected void applyValue() {
    }

    public abstract boolean saveFromDialog(DialogInterface dialogInterface, int which);

    public void setWhichFilter(ConfigOptionWhichFilter whichFilter) {
        this.config$p$a2 = whichFilter;
    }

    public void setChangeListener(ConfigOptionChangeListener changeListener) {
        this.config$p$b2 = changeListener;
    }

    @Override
    public final void onClick(DialogInterface dialog, int which) {
        ConfigOptionWhichFilter whichFilter = this.config$p$a2;
        if (whichFilter != null) {
            which = whichFilter.filterWhich(dialog, which);
        }
        if (!saveFromDialog(dialog, which)) {
            return;
        }
        ConfigOptionChangeListener changeListener = this.config$p$b2;
        if (changeListener != null) {
            changeListener.onOptionChanged(this.intValue6);
        }
    }

    public String toString() {
        return DHelper.getF(this.intValue4) + ' ' + this.intValue6;
    }
}

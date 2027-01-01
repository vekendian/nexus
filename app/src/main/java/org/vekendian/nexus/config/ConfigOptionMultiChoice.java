package org.vekendian.nexus.config;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.widget.AbsListView;
import android.widget.CheckedTextView;
import android.widget.ListView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;


/** Bit-mask option edited in a multi-choice dialog; each checked item sets its bit in the stored value. */
public class ConfigOptionMultiChoice extends ConfigSingleChoiceOption implements DialogInterface.OnMultiChoiceClickListener, DialogInterface.OnShowListener, AbsListView.OnScrollListener {
    boolean[] checkedItems;

    public ConfigOptionMultiChoice(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess) {
        super(id, titleRes, itemNameRes, defaultValue, key, perProcess);
    }

    public ConfigOptionMultiChoice(int id, int titleRes, int[] itemNameRes, int defaultValue, String key, boolean perProcess, int helpRes) {
        this(id, titleRes, itemNameRes, defaultValue, key, perProcess);
        this.intValue8 = helpRes;
    }

    @Override
    public boolean saveFromDialog(DialogInterface dialogInterface, int which) {
        if (which != -1 && which != -3) {
            return false;
        }
        boolean[] checked = this.checkedItems;
        int newValue = this.intValue5;
        if (checked != null && which == -1) {
            for (int index = 0; index < checked.length; index++) {
                int bit = valueAt(index);
                newValue = checked[index] ? bit | newValue : (~bit) & newValue;
            }
            this.checkedItems = null;
        }
        this.intValue6 = newValue;
        Config.save();
        Tools.handleClass(dialogInterface);
        return true;
    }

    @Override
    protected void showChoiceDialog(CharSequence[] itemNames) {
        boolean[] checked = new boolean[itemNames.length];
        this.checkedItems = checked;
        int value = this.intValue6;
        for (int index = 0; index < itemNames.length; index++) {
            int bit = valueAt(index);
            checked[index] = (value & bit) == bit;
        }
        AlertDialog dialog = KeyboardHelper.getBuilder2(Tools.getContext3()).setCustomTitle(Config.inflateOptionTitle(this.intValue4, this.intValue8, this.flag2)).setMultiChoiceItems(itemNames, checked, this).setPositiveButton(R.string.save, this).setNeutralButton(R.string.reset_button, this).setNegativeButton(R.string.cancel, this).create();
        KeyboardHelper.handleOnShowListener(dialog, this);
        KeyboardHelper.getAlertDialog(dialog);
    }

    protected void buildScreenItems(boolean withOrientation) {
        if (this.itemValues == null) {
            int count = withOrientation ? 6 : 3;
            int[] values = new int[count];
            CharSequence[] names = new CharSequence[count];
            if (withOrientation) {
                values[0] = 1;
                names[0] = DHelper.getF(R.string.search) + ", " + DHelper.getF(R.string.portrait);
                values[1] = 2;
                names[1] = DHelper.getF(R.string.search) + ", " + DHelper.getF(R.string.landscape);
                values[2] = 4;
                names[2] = DHelper.getF(R.string.saved_list) + ", " + DHelper.getF(R.string.portrait);
                values[3] = 8;
                names[3] = DHelper.getF(R.string.saved_list) + ", " + DHelper.getF(R.string.landscape);
                values[4] = 16;
                names[4] = DHelper.getF(R.string.memory_editor) + ", " + DHelper.getF(R.string.portrait);
                values[5] = 32;
                names[5] = DHelper.getF(R.string.memory_editor) + ", " + DHelper.getF(R.string.landscape);
            } else {
                values[0] = 1;
                names[0] = DHelper.getF(R.string.search);
                values[1] = 2;
                names[1] = DHelper.getF(R.string.saved_list);
                values[2] = 4;
                names[2] = DHelper.getF(R.string.memory_editor);
            }
            this.itemValues = values;
            this.charSequenceArray3 = names;
            this.intArray2 = null;
        }
    }

    @Override
    public void onClick(DialogInterface dialog, int which, boolean isChecked) {
        boolean[] checked = this.checkedItems;
        if (checked == null) {
            WriteHelper.getL("", new NullPointerException(toString()));
            return;
        }
        try {
            checked[which] = isChecked;
        } catch (ArrayIndexOutOfBoundsException e) {
            WriteHelper.getL("", e);
        }
    }

    @Override
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        onScrollStateChanged(view, 0);
    }

    @Override
    public void onScrollStateChanged(AbsListView view, int scrollState) {
        try {
            int childCount = view.getChildCount();
            for (int i = 0; i < childCount; i++) {
                try {
                    View child = view.getChildAt(i);
                    if (child instanceof CheckedTextView) {
                        ((CheckedTextView) child).refreshDrawableState();
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onShow(DialogInterface dialog) {
        if (Build.VERSION.SDK_INT < 23 || !(dialog instanceof AlertDialog)) {
            return;
        }
        // Keeps the check marks redrawn while scrolling (stale CheckedTextView state on API 23+).
        ListView listView = ((AlertDialog) dialog).getListView();
        if (listView != null) {
            listView.setOnScrollListener(this);
        }
    }

    @Override
    public String toString() {
        return Tools.getN1(this.intValue4);
    }
}

package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.widget.ListView;

import org.vekendian.nexus.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/** Browser-like history of memory editor jumps (up to 100 entries) with back, forward and a pick-from-list dialog. */
public class HistoryEmptyClickListener implements DialogInterface.OnClickListener {

    private static final int MAX_ENTRIES = 100;

    /** Number of entries up to and including the current one (the current entry is at {@code position - 1}). */
    private int position = 0;

    private final List<HistoryEmptyAddress> entries = new ArrayList<>();

    public boolean isA(long address, CharSequence label) {
        return isB(address, label, 0);
    }

    /** Appends a new current entry, dropping all "forward" entries and the oldest one when the history is full. */
    public boolean isB(long address, CharSequence label, int scrollTop) {
        int size = entries.size();
        if (position < size) {
            for (int index = size - 1; index >= position; index--) {
                entries.remove(index);
            }
            size = position;
        }
        if (size >= MAX_ENTRIES) {
            position--;
            entries.remove(0);
        }
        position++;
        ToolsHelperProcessName process = MainService.instance.z1_d3;
        return entries.add(new HistoryEmptyAddress(address, label, process != null ? process.text3 : null, scrollTop));
    }

    public void runHistoryEmpty() {
        if (entries.size() == 0) {
            Tools.handleH1(R.string.history_empty);
            return;
        }
        if (position < 2) {
            Tools.handleI1(R.string.no_previous, 0);
            return;
        }
        onClick(null, position - 2);
    }

    public void runCancel() {
        int size = entries.size();
        if (size == 0) {
            Tools.handleH1(R.string.history_empty);
            return;
        }
        CharSequence[] labels = new CharSequence[size];
        Drawable[] icons = new Drawable[size];
        HashMap<String, Drawable> iconsByPackage = new HashMap<>();
        for (int i = 0; i < size; i++) {
            HistoryEmptyAddress entry = entries.get(i);
            labels[i] = entry.getAddress();
            String packageName = entry.text;
            if (packageName == null) {
                continue;
            }
            Drawable icon = iconsByPackage.get(packageName);
            if (icon == null) {
                try {
                    icon = Tools.getConstantState(Tools.getCurrentTimeMillis(Tools.getApplicationIcon(Tools.getRethrow(packageName)), Tools.getH()));
                } catch (Throwable e) {
                    WriteHelper.getL("Failed load icon for " + packageName, e);
                }
                iconsByPackage.put(packageName, icon);
            }
            icons[i] = icon;
        }
        AlertDialog historyDialog = KeyboardHelper.getBuilder2(Tools.getContext3())
                .setCustomTitle(Tools.getView2(R.string.goto_address))
                .setSingleChoiceItems(labels, position - 1, this)
                .setNegativeButton(DHelper.getF(R.string.cancel), null)
                .create();
        ListView listView = historyDialog.getListView();
        if (listView != null) {
            Tools.handleOnHierarchyChange2(listView, labels, icons, 48, R.style.SmallText);
        }
        KeyboardHelper.getAlertDialog(historyDialog);
    }

    public void runHistoryEmpty2() {
        int size = entries.size();
        if (size == 0) {
            Tools.handleH1(R.string.history_empty);
            return;
        }
        if (position >= size) {
            Tools.handleI1(R.string.no_next, 0);
            return;
        }
        onClick(null, position);
    }

    public long getF() {
        if (position <= 0 || position > entries.size()) {
            return 0L;
        }
        return entries.get(position - 1).longValue;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        HistoryEmptyAddress entry = entries.get(which);
        if (entry != null) {
            position = which + 1;
            MainService.instance.handleCurrentTab(entry.longValue, entry.intValue);
        }
        if (dialog != null) {
            Tools.handleClass(dialog);
        }
    }
}

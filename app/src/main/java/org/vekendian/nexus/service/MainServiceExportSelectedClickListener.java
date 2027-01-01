package org.vekendian.nexus.service;

import android.util.SparseIntArray;
import android.view.View;

import org.vekendian.nexus.R;

import java.util.ArrayList;
import java.util.List;
import android.content.DialogInterface;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.data.CheckedLongSparseArray;
import org.vekendian.nexus.data.SearchResultList;
import org.vekendian.nexus.ui.adapter.MemoryEditorAdapter;
import org.vekendian.nexus.ui.listener.CancelClickListener2;
import org.vekendian.nexus.ui.listener.SaveClickListener;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


class MainServiceExportSelectedClickListener extends ToolsClickListener {

    int intValue3;

    final MainService mainService9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainServiceExportSelectedClickListener(MainService mainService) {
        super(R.string.export_selected, R.drawable.ic_download_checked_white_24dp);
        this.mainService9 = mainService;
        this.intValue3 = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainServiceExportSelectedClickListener(MainService mainService, int textId, int iconId) {
        super(textId, iconId);
        this.mainService9 = mainService;
        this.intValue3 = 0;
    }

    void handleBusyDialogFail(List items, Object selection) {
        int size = items.size();
        NumberNameHelper4[] savedItems = new NumberNameHelper4[size];
        for (int i = 0; i < size; i++) {
            NumberNameHelper item = (NumberNameHelper) items.get(i);
            savedItems[i] = item instanceof NumberNameHelper4 ? (NumberNameHelper4) item : new NumberNameHelper4(item);
        }
        new SaveClickListener(this.mainService9.z1_d3, savedItems).flag = true;
    }

    void runChangedNotFound() {
        Object selection = this.mainService9.getZ2();
        if (Tools.getL0(selection) == 0) {
            Tools.handleH1(R.string.nothing_selected);
            return;
        }
        ArrayList items = new ArrayList();
        int i = 0;
        if (selection instanceof boolean[]) {
            if (this.intValue3 == 0) {
                SparseIntArray sparseIntArray = new SparseIntArray();
                new CancelClickListener2(NumberNameHelper.getDeclaredFieldHelper(this.mainService9.serviceMemoryItemAdapter.getSelectedTypes((boolean[]) selection, sparseIntArray)), sparseIntArray, "0", DHelper.getF(R.string.type_change_request), new MainServiceClickListener7_2(this));
                return;
            }
            MemoryEditorAdapter memoryAdapter = this.mainService9.serviceMemoryItemAdapter;
            boolean[] selected = (boolean[]) selection;
            int length = selected.length - 1;
            for (int i2 = 1; i2 < length; i2++) {
                if (selected[i2]) {
                    Object item = memoryAdapter.getItem(i2);
                    if (item instanceof NumberNameHelper) {
                        NumberNameHelper entry = (NumberNameHelper) item;
                        entry.intValue = this.intValue3;
                        if (entry.isV()) {
                            items.add(entry);
                        }
                    }
                }
            }
            this.intValue3 = 0;
        } else if (selection instanceof SearchResultList) {
            SearchResultList results = (SearchResultList) selection;
            int i3 = results.size();
            while (i < i3) {
                if (results.isSelected(i)) {
                    items.add(results.get(i, null));
                }
                i++;
            }
        } else if (selection instanceof CheckedLongSparseArray) {
            CheckedLongSparseArray savedList = (CheckedLongSparseArray) selection;
            int iL = savedList.size();
            while (i < iL) {
                if (savedList.isCheckedAt(i)) {
                    NumberNameHelper4 savedItem = (NumberNameHelper4) savedList.valueAt(i);
                    if (savedItem instanceof NumberNameHelper4) {
                        items.add(savedItem);
                    }
                }
                i++;
            }
        }
        handleBusyDialogFail(items, selection);
    }

    void runJ() {
        this.intValue3 = 0;
        runChangedNotFound();
    }

    @Override
    public void onClick(View v) {
        runJ();
    }

    static class MainServiceClickListener7_2 implements DialogInterface.OnClickListener {

        final MainServiceExportSelectedClickListener mainService$l02;

        MainServiceClickListener7_2(MainServiceExportSelectedClickListener selectedItemsButton) {
            this.mainService$l02 = selectedItemsButton;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            MainServiceExportSelectedClickListener selectedItemsButton = this.mainService$l02;
            selectedItemsButton.intValue3 = which;
            selectedItemsButton.runChangedNotFound();
        }
    }

}

package org.vekendian.nexus.service;

import android.util.SparseIntArray;
import android.view.View;

import org.vekendian.nexus.R;

import java.util.ArrayList;
import android.content.DialogInterface;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.EMaxShowHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.data.SearchResultList;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.ui.adapter.MemoryEditorAdapter;
import org.vekendian.nexus.ui.listener.CancelClickListener2;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


class MainServiceItemsAddedClickListener extends ToolsClickListener {

    final MainService mainService15;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainServiceItemsAddedClickListener(MainService mainService) {
        super(R.string.save_selected, R.drawable.ic_content_save_white_24dp);
        this.mainService15 = mainService;
    }

    @Override
    public void onClick(View v) {
        Object selection = this.mainService15.getZ2();
        int selectedCount = Tools.getL0(selection);
        if (selectedCount == 0) {
            Tools.handleH1(R.string.nothing_selected);
            return;
        }
        if (selection instanceof boolean[]) {
            SparseIntArray sparseIntArray = new SparseIntArray();
            new CancelClickListener2(NumberNameHelper.getDeclaredFieldHelper(this.mainService15.serviceMemoryItemAdapter.getSelectedTypes((boolean[]) selection, sparseIntArray)), sparseIntArray, "0", DHelper.getF(R.string.type_change_request), new Inner2(this, selection, selectedCount));
            return;
        }
        if (selection instanceof SearchResultList) {
            ArrayList<NumberNameHelper> items = new ArrayList();
            SearchResultList results = (SearchResultList) selection;
            int i = results.size();
            for (int i2 = 0; i2 < i; i2++) {
                if (results.isSelected(i2)) {
                    items.add(results.get(i2, null));
                }
            }
            for (NumberNameHelper item : items) {
                NumberNameHelper4 existing = this.mainService15.savedListAdapter5.findByAddress(item.longValue);
                if (existing == null || existing.intValue != item.intValue) {
                    this.mainService15.savedListAdapter5.putItem(new NumberNameHelper4(item), (byte) 0, false);
                }
            }
            this.mainService15.savedListAdapter5.notifyDataSetChanged();
            this.mainService15.savedListAdapter5.reloadValues();
            Tools.handleJ1(Tools.getConfigNumberLocale(DHelper.getF(R.string.items_added), Integer.valueOf(selectedCount)));
            ScriptRecorder recorder = MainService.instance.c2Var3;
            if (recorder != null) {
                recorder.write("\nlocal t = ");
                EMaxShowHelper.handleWrite(recorder, true);
                recorder.write("gg.addListItems(t)\n");
                recorder.write("t = nil\n\n");
            }
        }
    }

    static class Inner2 implements DialogInterface.OnClickListener {

        final Object object;

        final int intValue;

        final MainServiceItemsAddedClickListener mainService$r02;

        Inner2(MainServiceItemsAddedClickListener saveButton, Object selection, int selectedCount) {
            this.mainService$r02 = saveButton;
            this.object = selection;
            this.intValue = selectedCount;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            MemoryEditorAdapter memoryAdapter = this.mainService$r02.mainService15.serviceMemoryItemAdapter;
            boolean[] selected = (boolean[]) this.object;
            int length = selected.length - 1;
            for (int i = 1; i < length; i++) {
                if (selected[i]) {
                    long address = memoryAdapter.getAddressAt(i);
                    NumberNameHelper4 savedItem = new NumberNameHelper4(address, 0L, which);
                    if (!savedItem.isV()) {
                        savedItem.intValue = NumberNameHelper.getS(savedItem.longValue, true);
                    }
                    NumberNameHelper4 existing = this.mainService$r02.mainService15.savedListAdapter5.findByAddress(address);
                    if (existing == null || existing.intValue != savedItem.intValue) {
                        this.mainService$r02.mainService15.savedListAdapter5.putItem(savedItem, (byte) 0, false);
                    }
                }
            }
            this.mainService$r02.mainService15.savedListAdapter5.notifyDataSetChanged();
            this.mainService$r02.mainService15.savedListAdapter5.reloadValues();
            Tools.handleJ1(Tools.getConfigNumberLocale(DHelper.getF(R.string.items_added), Integer.valueOf(this.intValue)));
        }
    }

}

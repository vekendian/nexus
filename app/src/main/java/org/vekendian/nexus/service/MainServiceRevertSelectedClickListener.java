package org.vekendian.nexus.service;

import android.content.DialogInterface;
import android.util.SparseIntArray;
import android.view.View;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.ui.adapter.MemoryEditorAdapter;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.ui.listener.CancelClickListener2;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


class MainServiceRevertSelectedClickListener extends ToolsClickListener {

    int intValue4;

    final MainService mainService14;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainServiceRevertSelectedClickListener(MainService mainService) {
        super(R.string.revert_selected, R.drawable.ic_undo_variant_white_24dp);
        this.mainService14 = mainService;
        this.intValue4 = 0;
    }

    void runNo() {
        Object selection = this.mainService14.getZ2();
        MainServiceHelper revertValues = new MainServiceHelper();
        MainServiceHelper originalValues = this.mainService14.mainServiceHelper;
        MainServiceHelper2 lookup = new MainServiceHelper2();
        if (!(selection instanceof boolean[])) {
            this.mainService14.handleL0(selection, revertValues);
        } else if (this.intValue4 == 0) {
            SparseIntArray sparseIntArray = new SparseIntArray();
            DeclaredFieldHelper declaredFieldHelper = NumberNameHelper.getDeclaredFieldHelper(this.mainService14.serviceMemoryItemAdapter.getSelectedTypes((boolean[]) selection, sparseIntArray));
            if (sparseIntArray.size() > 0) {
                new CancelClickListener2(declaredFieldHelper, sparseIntArray, "0", DHelper.getF(R.string.type_change_request), new MainServiceClickListener12_2(this));
                return;
            }
        } else {
            MemoryEditorAdapter memoryAdapter = this.mainService14.serviceMemoryItemAdapter;
            boolean[] selected = (boolean[]) selection;
            int length = selected.length - 1;
            for (int i = 1; i < length; i++) {
                if (selected[i]) {
                    NumberNameHelper item = new NumberNameHelper(memoryAdapter.getAddressAt(i), 0L, this.intValue4);
                    if (item.isV()) {
                        originalValues.handleNumberOfTrailing(item.longValue, item.intValue, lookup);
                        if (lookup.flag2) {
                            revertValues.isNumberOfTrailing(item.longValue, item.intValue, lookup.longValue);
                        }
                    }
                }
            }
            this.intValue4 = 0;
        }
        int revertCount = revertValues.getE();
        if (revertCount == 0) {
            Tools.handleH1(R.string.nothing_to_revert);
        } else {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.revert_selected)).setMessage(Tools.getConfigNumberLocale(DHelper.getF(R.string.revert_prompt), Integer.valueOf(revertCount))).setPositiveButton(DHelper.getF(R.string.yes), new MainServiceClickListener13_2(this, revertValues)).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null));
        }
    }

    @Override
    public void onClick(View v) {
        this.intValue4 = 0;
        runNo();
    }

    static class MainServiceClickListener12_2 implements DialogInterface.OnClickListener {

        final MainServiceRevertSelectedClickListener mainService$q02;

        MainServiceClickListener12_2(MainServiceRevertSelectedClickListener revertButton) {
            this.mainService$q02 = revertButton;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            MainServiceRevertSelectedClickListener revertButton = this.mainService$q02;
            revertButton.intValue4 = which;
            revertButton.runNo();
        }
    }

    static class MainServiceClickListener13_2 implements DialogInterface.OnClickListener {

        final MainServiceHelper dVar2;

        final MainServiceRevertSelectedClickListener mainService$q02;

        MainServiceClickListener13_2(MainServiceRevertSelectedClickListener revertButton, MainServiceHelper revertValues) {
            this.mainService$q02 = revertButton;
            this.dVar2 = revertValues;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.dVar2.runD();
            ScriptRecorder recorder = MainService.instance.c2Var3;
            if (recorder != null) {
                recorder.write("if revert ~= nil then gg.setValues(revert) end\n");
            }
        }
    }

}

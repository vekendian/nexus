package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.CheckBox;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


/** "Allocate page" dialog: asks for an address and R/W/X protection, allocates the page and records gg.allocatePage(). */
class AllocatePageClickListener2 implements DialogInterface.OnClickListener, DialogInterface.OnShowListener, View.OnClickListener {

    private CheckBox readCheckBox;

    private CheckBox writeCheckBox;

    private CheckBox execCheckBox;

    private EditText addressEdit;

    private AlertDialog allocDialog;

    private AllocatePageClickListener2() {
    }

    AllocatePageClickListener2(AllocatePageHelper_2 unused) {
        this();
    }

    public void showAlloc(String address) {
        View layout = TabIndicatorHoloInflater.getInflate(R.layout.alloc, null);
        EditText addressInput = (EditText) layout.findViewById(R.id.memory_from);
        addressEdit = addressInput;
        layout.findViewById(R.id.region_from).setTag(addressInput);
        if (address != null) {
            addressInput.setText(address);
        }
        addressInput.setDataType(1);
        readCheckBox = (CheckBox) layout.findViewById(R.id.read);
        writeCheckBox = (CheckBox) layout.findViewById(R.id.write);
        execCheckBox = (CheckBox) layout.findViewById(R.id.exec);
        AlertDialog dialog = KeyboardHelper.getBuilder()
                .setCustomTitle(Tools.getView2(R.string.allocate_page))
                .setView(InternalKeyboard.getView2(layout))
                .setPositiveButton(DHelper.getF(R.string.ok), this)
                .setNegativeButton(DHelper.getF(R.string.cancel), null)
                .create();
        allocDialog = dialog;
        KeyboardHelper.handleOnShowListener(dialog, this);
        KeyboardHelper.applyOnEditorAction(dialog, addressInput);
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        EditText edit = addressEdit;
        if (edit == null) {
            return;
        }
        try {
            String input = ErrorClickListener.getCharAt(edit.getText().toString().trim());
            if (input.endsWith("h")) {
                input = input.substring(0, input.length() - 1);
            }
            if (input.length() == 0) {
                input = "0";
            }
            try {
                long address = TextHelper.getR(input, 16);
                if (address != 0) {
                    ClickEditHelper.handleB(input, 1);
                }
                int protection = readCheckBox.isChecked() ? 2 : 0;
                if (writeCheckBox.isChecked()) {
                    protection |= 1;
                }
                if (execCheckBox.isChecked()) {
                    protection |= 4;
                }
                WriteHelper.getD("Allocate: " + protection + "; " + address);
                Tools.handleClass(allocDialog);
                MainService.instance.exitHelper.handleG(address, protection);
                ScriptRecorder recorder = MainService.instance.c2Var3;
                if (recorder != null) {
                    recorder.write("gg.allocatePage(");
                    Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray7, protection);
                    recorder.write(", ");
                    Script$Consts.isWrite2(recorder, address);
                    recorder.write(")\n");
                }
            } catch (NumberFormatException e) {
                edit.requestFocus();
                throw e;
            }
        } catch (NumberFormatException e) {
            ErrorClickListener.handleError(e, edit);
        }
    }

    @Override
    public void onClick(View v) {
        if (v == null || v.getTag() instanceof ToolsClickListener) {
            showAlloc(null);
        } else {
            onClick(null, -1);
        }
    }

    @Override
    public void onShow(DialogInterface dialog) {
        Tools.isButton(allocDialog, -1, null, this);
    }

    static abstract class AllocatePageHelper_2 {
    }

}

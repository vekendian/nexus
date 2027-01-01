package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.MemoryRange;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.util.ToolsHelper8;


/** "Copy memory" dialog: copies a number of bytes from a source to a destination address and records gg.copyMemory(). */
public class CopyMemoryMemoryCopyClickListener implements View.OnClickListener, DialogInterface.OnClickListener, DialogInterface.OnShowListener {

    private EditText byteCountEdit;

    private AlertDialog copyDialog;

    private EditText sourceEdit;

    private EditText destinationEdit;

    private long sourceAddress;

    private long destinationAddress;

    private int byteCount;

    private CopyMemoryMemoryCopyClickListener() {
    }

    CopyMemoryMemoryCopyClickListener(CopyMemoryHelper_2 unused) {
        this();
    }

    /** Parses the source (bound 0) or destination (bound 1) address field and remembers the result. */
    private long readAddress(int bound) {
        long address = MemoryRange.getText2(bound, sourceEdit, "0", destinationEdit, "0");
        if (bound == 0) {
            sourceAddress = address;
        } else {
            destinationAddress = address;
        }
        return address;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        EditText countEdit = byteCountEdit;
        if (countEdit == null) {
            return;
        }
        try {
            readAddress(0);
            readAddress(1);
            String input = ErrorClickListener.getCharAt(countEdit.getText().toString().trim());
            if (input.length() == 0) {
                input = "0";
            }
            try {
                int count = (int) TextHelper.getTextHelperTo4(input).longValue;
                byteCount = count;
                if (count != 0) {
                    ClickEditHelper.handleB(input, 1);
                }
                WriteHelper.getD("Copy: " + byteCount + "; " + Long.toHexString(sourceAddress) + '-' + Long.toHexString(destinationAddress));
                Tools.handleClass(copyDialog);
                MainService.instance.exitHelper.handleQ(sourceAddress, destinationAddress, byteCount);
                ScriptRecorder recorder = MainService.instance.c2Var3;
                if (recorder != null) {
                    recorder.write("gg.copyMemory(");
                    Script$Consts.isWrite2(recorder, sourceAddress);
                    recorder.write(", ");
                    Script$Consts.isWrite2(recorder, destinationAddress);
                    recorder.write(", ");
                    recorder.write(Integer.toString(byteCount));
                    recorder.write(")\n");
                }
            } catch (NumberFormatException e) {
                countEdit.requestFocus();
                throw e;
            }
        } catch (NumberFormatException e) {
            ErrorClickListener.handleError(e, countEdit);
        }
    }

    @Override
    public void onClick(View v) {
        if (v != null && !(v.getTag() instanceof ToolsClickListener)) {
            onClick(null, -1);
            return;
        }
        View layout = TabIndicatorHoloInflater.getInflate(R.layout.memory_copy, null);
        EditText countInput = (EditText) layout.findViewById(R.id.count_bytes);
        byteCountEdit = countInput;
        layout.findViewById(R.id.bytes_converter).setTag(countInput);
        countInput.setText(ToolsHelper8.getC(byteCount, 4));
        countInput.setDataType(1);
        EditText fromInput = (EditText) layout.findViewById(R.id.memory_from);
        sourceEdit = fromInput;
        layout.findViewById(R.id.region_from).setTag(fromInput);
        EditText destInput = (EditText) layout.findViewById(R.id.memory_dst);
        destinationEdit = destInput;
        layout.findViewById(R.id.region_dst).setTag(destInput);
        fromInput.setText(NumberNameHelper.getG(sourceAddress, 4));
        fromInput.setDataType(1);
        destInput.setText(NumberNameHelper.getG(destinationAddress, 4));
        destInput.setDataType(1);
        AlertDialog dialog = KeyboardHelper.getBuilder()
                .setCustomTitle(Tools.getView2(R.string.copy_memory))
                .setView(InternalKeyboard.getView2(layout))
                .setPositiveButton(DHelper.getF(R.string.ok), this)
                .setNegativeButton(DHelper.getF(R.string.cancel), null)
                .create();
        copyDialog = dialog;
        KeyboardHelper.handleOnShowListener(dialog, this);
        KeyboardHelper.applyOnEditorAction(dialog, countInput);
    }

    @Override
    public void onShow(DialogInterface dialog) {
        Tools.isButton(dialog, -1, null, this);
    }

    static abstract class CopyMemoryHelper_2 {
    }

}

package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditTextPath;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.InternalKeyboardFocusChangeListener2;
import org.vekendian.nexus.ui.view.MemoryRange;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.util.ToolsHelper7;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/** "Dump memory" dialog: dumps a memory range of the target process into a directory and records gg.dumpMemory(). */
public class DumpMemoryClickListener2 implements View.OnClickListener, DialogInterface.OnClickListener, DialogInterface.OnShowListener, DialogInterface.OnDismissListener {

    private android.widget.EditText pathEdit;

    private AlertDialog dumpDialog;

    private org.vekendian.nexus.ui.edit.EditText fromEdit;

    private org.vekendian.nexus.ui.edit.EditText toEdit;

    private CheckBox skipSystemLibsCheckBox;

    private long memoryFrom = 0L;

    private long memoryTo = -1L;

    private DumpMemoryClickListener2() {
    }

    DumpMemoryClickListener2(DumpMemoryHelper_2 unused) {
        this();
    }

    private String getDefaultDumpDir() {
        return Tools.getSubstring() + "/dump";
    }

    /** Parses the start (bound 0) or end (bound 1) address field and remembers the result. */
    private long readAddress(int bound) {
        long address = MemoryRange.getText2(bound, fromEdit, "0", toEdit, "-1");
        if (bound == 0) {
            memoryFrom = address;
        } else {
            memoryTo = address;
        }
        return address;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        android.widget.EditText edit = pathEdit;
        if (edit == null) {
            return;
        }
        try {
            readAddress(0);
            readAddress(1);
            String dumpDir = Tools.getCharAt2(edit.getText().toString().trim());
            if (!Tools.isError2(dumpDir)) {
                return;
            }
            ClickEditHelper.handleB(dumpDir, 4);
            boolean skipSystemLibs = skipSystemLibsCheckBox.isChecked();
            int dumpFlags = skipSystemLibs ? 1 : 0;
            WriteHelper.getD("Dump: " + dumpDir + "; " + Long.toHexString(memoryFrom) + '-' + Long.toHexString(memoryTo) + "; " + Integer.toHexString(dumpFlags));
            Tools.handleClass(dumpDialog);
            ToolsHelperProcessName process = MainService.instance.z1_d3;
            String processName = process == null ? "unknown" : process.text3;
            if (!MainService.instance.isA1()) {
                return;
            }
            MainService.instance.exitHelper.handleX2(memoryFrom, memoryTo, dumpFlags, dumpDir, processName);
            ScriptRecorder recorder = MainService.instance.c2Var3;
            if (recorder != null) {
                recorder.write("gg.dumpMemory(");
                Script$Consts.isWrite2(recorder, memoryFrom);
                recorder.write(", ");
                Script$Consts.isWrite2(recorder, memoryTo);
                recorder.write(", ");
                Script$Consts.isWrite3(recorder, dumpDir);
                recorder.write(", ");
                Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray9, dumpFlags);
                recorder.write(")\n");
            }
        } catch (NumberFormatException e) {
            ErrorClickListener.handleError(e, edit);
        }
    }

    @Override
    public void onClick(View v) {
        if (v != null && !(v.getTag() instanceof ToolsClickListener)) {
            onClick(null, -1);
            return;
        }
        View layout = TabIndicatorHoloInflater.getInflate(R.layout.dump, null);
        EditTextPath pathInput = (EditTextPath) layout.findViewById(R.id.path);
        pathEdit = pathInput;
        pathInput.setText(Tools.getSharedPreferences2().getString("dump-path", getDefaultDumpDir()));
        pathInput.setDataType(4);
        pathInput.setPathType(0);
        layout.findViewById(R.id.path_selector).setTag(pathInput);
        CancelClickListener3.handleExternalStorage((Button) layout.findViewById(R.id.typical_values), pathInput);
        org.vekendian.nexus.ui.edit.EditText memoryFromEdit = (org.vekendian.nexus.ui.edit.EditText) layout.findViewById(R.id.memory_from);
        fromEdit = memoryFromEdit;
        layout.findViewById(R.id.region_from).setTag(memoryFromEdit);
        org.vekendian.nexus.ui.edit.EditText memoryToEdit = (org.vekendian.nexus.ui.edit.EditText) layout.findViewById(R.id.memory_to);
        toEdit = memoryToEdit;
        layout.findViewById(R.id.region_to).setTag(memoryToEdit);
        memoryFromEdit.setText(NumberNameHelper.getG(memoryFrom, 4));
        memoryFromEdit.setDataType(1);
        InternalKeyboard.handleView(memoryFromEdit, 1);
        memoryToEdit.setText(NumberNameHelper.getG(memoryTo, 4));
        memoryToEdit.setDataType(1);
        skipSystemLibsCheckBox = (CheckBox) layout.findViewById(R.id.skip_system_libs);
        DumpMemoryEditTextFocusChangeListener_2 keyboardFocusListener = new DumpMemoryEditTextFocusChangeListener_2(this, pathInput);
        for (View focusable : layout.getFocusables(View.FOCUS_FORWARD)) {
            if (focusable instanceof org.vekendian.nexus.ui.edit.EditText) {
                Tools.showMemoryRange(focusable, keyboardFocusListener);
            }
        }
        AlertDialog dialog = KeyboardHelper.getBuilder()
                .setView(InternalKeyboard.getView2(layout))
                .setPositiveButton(DHelper.getF(R.string.save), this)
                .setNegativeButton(DHelper.getF(R.string.cancel), null)
                .create();
        dumpDialog = dialog;
        KeyboardHelper.handleOnShowListener(dialog, this);
        KeyboardHelper.handleOnDismissListener(dialog, this);
        KeyboardHelper.applyOnEditorAction(dialog, pathInput);
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        android.widget.EditText edit = pathEdit;
        if (edit == null) {
            return;
        }
        new ToolsHelper7().getPutString("dump-path", edit.getText().toString().trim(), getDefaultDumpDir()).commit();
    }

    @Override
    public void onShow(DialogInterface dialog) {
        Tools.isButton(dialog, -1, null, this);
    }

    /** Internal-keyboard focus handling of the "Dump memory" dialog: the path field is the one treated specially. */
    static class DumpMemoryEditTextFocusChangeListener_2 extends InternalKeyboardFocusChangeListener2 {

        final EditTextPath editTextPath2;

        final DumpMemoryClickListener2 j0_b2;

        DumpMemoryEditTextFocusChangeListener_2(DumpMemoryClickListener2 dumpDialog, EditTextPath pathEdit) {
            this.j0_b2 = dumpDialog;
            this.editTextPath2 = pathEdit;
        }

        @Override
        protected boolean isView(View view, boolean hasFocus) {
            return view == this.editTextPath2;
        }
    }

    static abstract class DumpMemoryHelper_2 {
    }

}

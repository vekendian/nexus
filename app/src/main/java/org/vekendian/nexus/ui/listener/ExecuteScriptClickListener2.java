package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.io.File;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.activity.OpenUrlClickListener;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditTextPath;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.util.ToolsHelper14;


/**
 * "Execute script" dialog: picks a Lua script file and runs it, with optional debug output (disassembly, load
 * and log files); also offers script examples, downloads and extraction of the offline help.
 */
class ExecuteScriptClickListener2 implements DialogInterface.OnClickListener, DialogInterface.OnShowListener, DialogInterface.OnDismissListener, View.OnClickListener, View.OnLongClickListener {

    private AlertDialog scriptDialog;

    private EditText scriptPathEdit;

    private EditText debugPathEdit;

    private CheckBox disassembleCheckBox;

    private CheckBox loadCheckBox;

    private CheckBox logCheckBox;

    private Button moreButton;
    private View debugOptionsView;
    final ExecuteScriptClickListener o0Var2;

    private ExecuteScriptClickListener2(ExecuteScriptClickListener owner) {
        this.o0Var2 = owner;
    }

    ExecuteScriptClickListener2(ExecuteScriptClickListener owner, ExecuteScriptHelper_2 unused) {
        this(owner);
    }

    private void updateDebugOptionsVisibility() {
        boolean expanded = ExecuteScriptClickListener.flag4;
        moreButton.setText(DHelper.getF(expanded ? R.string.less : R.string.more));
        debugOptionsView.setVisibility(expanded ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (!org.vekendian.nexus.saf.SafMode.beforeRun()) {
            return;
        }
        ExecuteScriptClickListener.flag5 = disassembleCheckBox.isChecked();
        ExecuteScriptClickListener.flag6 = loadCheckBox.isChecked();
        ExecuteScriptClickListener.flag7 = logCheckBox.isChecked();
        String debugPath = debugPathEdit.getText().toString().trim();
        int debugFlags = 0;
        if (ExecuteScriptClickListener.flag4) {
            if (!Tools.isError2(debugPath)) {
                return;
            }
            // NOTE: kept as decompiled: the "load" option (bit 2) is never added to the flags.
            debugFlags = ExecuteScriptClickListener.flag5 ? 1 : 0;
            if (ExecuteScriptClickListener.flag7) {
                debugFlags |= 4;
            }
        }
        ClickEditHelper.handleB(debugPath, 4);
        EditText scriptEdit = scriptPathEdit;
        if (scriptEdit == null) {
            return;
        }
        String scriptPath = scriptEdit.getText().toString().trim();
        try {
            if (!Tools.isError2(scriptPath) || !Tools.isError(scriptPath)) {
                return;
            }
            ClickEditHelper.handleB(scriptPath, 4);
            if (MainService.instance.script2 != null) {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder()
                        .setCustomTitle(Tools.getView2(R.string.error))
                        .setMessage(DHelper.getF(R.string.another_script))
                        .setPositiveButton(DHelper.getF(R.string.interrupt), new ExecuteScriptMainServiceClickListener_2(this, which))
                        .setNegativeButton(DHelper.getF(R.string.no), null));
                return;
            }
            MainService.instance.handleX2(scriptPath, debugFlags, debugPath);
            Tools.handleClass(scriptDialog);
            ScriptRecorder recorder = MainService.instance.c2Var3;
            if (recorder != null) {
                recorder.write("loadfile(");
                Script$Consts.isWrite3(recorder, scriptPath);
                recorder.write(")()\n");
            }
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    @Override
    public void onClick(View v) {
        if (v != null && !(v.getTag() instanceof ToolsClickListener)) {
            onButtonClick(v);
            return;
        }
        if (MainService.instance.exitHelper.isDaemonFail()) {
            showDialog();
        }
    }

    private void onButtonClick(View v) {
        int id = v.getId();
        if (id == R.id.examples) {
            new Script("print('gg =', gg)", 0, "").getStart();
            return;
        }
        if (id == R.id.ext_btn) {
            ExecuteScriptClickListener.flag4 = !ExecuteScriptClickListener.flag4;
            updateDebugOptionsVisibility();
            return;
        }
        if (id != R.id.help_extract) {
            onClick(null, -1);
            return;
        }
        File file = new File(Tools.getSubstring(), "help.zip");
        String extractError;
        try {
            Tools.handleAbsolutePath("he", file);
            extractError = null;
        } catch (RuntimeException e) {
            extractError = "" + e.getMessage();
        }
        AlertDialog.Builder builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.help_extract));
        String message;
        if (extractError == null) {
            message = Tools.getConfigNumberLocale(DHelper.getF(R.string.help_extract_done), file.getAbsolutePath());
        } else {
            message = Tools.getN1(R.string.help_extract_fail) + ": " + extractError;
        }
        KeyboardHelper.handleBuilder(builder.setMessage(message).setNegativeButton(DHelper.getF(R.string.ok), null));
    }

    private void showDialog() {
        View layout = TabIndicatorHoloInflater.getInflate(R.layout.execute, null);
        ((TextView) layout.findViewById(R.id.message)).setText(DHelper.getF(R.string.execute_script));
        EditTextPath scriptInput = (EditTextPath) layout.findViewById(R.id.file);
        scriptPathEdit = scriptInput;
        scriptInput.setText(ToolsHelper14.getString2("script-path", "-script", ".lua"));
        scriptInput.setDataType(4);
        scriptInput.setPathType(1);
        layout.findViewById(R.id.file_selector).setTag(scriptInput);
        Config.fitIcon((ImageView) layout.findViewById(R.id.examples)).setOnClickListener(this);
        // nexus_saf_mode: the Help button becomes the Normal/SAF mode switch and
        // the "..." file picker is replaced by the SAF folder picker.
        View safModeToggle = layout.findViewById(R.id.help);
        View safFolder = layout.findViewById(R.id.nexus_saf_folder);
        View safFolderText = layout.findViewById(R.id.nexus_saf_folder_text);
        View safScriptText = layout.findViewById(R.id.nexus_saf_script_text);
        org.vekendian.nexus.saf.SafMode.install(safModeToggle, null, scriptInput, safFolder, safFolderText, safScriptText);
        debugOptionsView = layout.findViewById(R.id.debug);
        EditTextPath debugInput = (EditTextPath) layout.findViewById(R.id.path);
        debugPathEdit = debugInput;
        debugInput.setText(ToolsHelper14.getCommit(null, "script-debug"));
        debugInput.setDataType(4);
        debugInput.setPathType(0);
        layout.findViewById(R.id.path_selector).setTag(debugInput);
        CheckBox disassembleBox = (CheckBox) layout.findViewById(R.id.disassemble);
        disassembleCheckBox = disassembleBox;
        disassembleBox.setChecked(ExecuteScriptClickListener.flag5);
        Tools.handleIcInformationWhite(disassembleBox);
        disassembleBox.setOnLongClickListener(this);
        CheckBox loadBox = (CheckBox) layout.findViewById(R.id.load);
        loadCheckBox = loadBox;
        loadBox.setChecked(ExecuteScriptClickListener.flag6);
        CheckBox logBox = (CheckBox) layout.findViewById(R.id.log);
        logCheckBox = logBox;
        logBox.setChecked(ExecuteScriptClickListener.flag7);
        Button extButton = (Button) layout.findViewById(R.id.ext_btn);
        moreButton = extButton;
        extButton.setOnClickListener(this);
        updateDebugOptionsVisibility();
        AlertDialog dialog = KeyboardHelper.getBuilder()
                .setView(InternalKeyboard.inflateKeyboard2(layout, false))
                .setPositiveButton(DHelper.getF(R.string.execute), this)
                .setNegativeButton(DHelper.getF(R.string.cancel), null)
                .create();
        KeyboardHelper.handleOnShowListener(dialog, this);
        KeyboardHelper.handleOnDismissListener(dialog, this);
        scriptDialog = dialog;
        KeyboardHelper.applyOnEditorAction(dialog, scriptInput);
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        EditText scriptEdit = scriptPathEdit;
        if (scriptEdit != null) {
            ToolsHelper14.handleCommit(scriptEdit.getText().toString(), "script-path", "-script", ".lua");
        }
        EditText debugEdit = debugPathEdit;
        if (debugEdit != null) {
            ToolsHelper14.getCommit(debugEdit.getText().toString().trim(), "script-debug");
        }
    }

    @Override
    public boolean onLongClick(View v) {
        if (v == null || v.getId() != R.id.disassemble) {
            return false;
        }
        SettingsListAdapter.showHelpTopic(R.string.help_lasm);
        return true;
    }

    @Override
    public void onShow(DialogInterface dialog) {
        Tools.isButton(dialog, -1, null, this);
    }

    static abstract class ExecuteScriptHelper_2 {
    }

    /** "Interrupt" of the "another script is running" warning: stops that script and retries the launch. */
    static class ExecuteScriptMainServiceClickListener_2 implements DialogInterface.OnClickListener {

        final int intValue;

        final ExecuteScriptClickListener2 o0_b2;

        ExecuteScriptMainServiceClickListener_2(ExecuteScriptClickListener2 scriptDialog, int which) {
            this.o0_b2 = scriptDialog;
            this.intValue = which;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            MainService.instance.runP();
            this.o0_b2.onClick(null, this.intValue);
        }
    }

}

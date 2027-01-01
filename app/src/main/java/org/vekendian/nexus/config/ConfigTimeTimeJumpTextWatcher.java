package org.vekendian.nexus.config;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.listener.ErrorClickListener;
import org.vekendian.nexus.ui.listener.SearchForm;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


class ConfigTimeTimeJumpTextWatcher implements View.OnClickListener, DialogInterface.OnClickListener, DialogInterface.OnShowListener, DialogInterface.OnDismissListener, TextWatcher {

    EditText editText2;

    TextView textView2;

    TextView textView3;

    AlertDialog alertDialog;

    final ConfigTimeJumpClickListener o2Var2;

    private ConfigTimeTimeJumpTextWatcher(ConfigTimeJumpClickListener timeJumpButton) {
        this.o2Var2 = timeJumpButton;
    }

    ConfigTimeTimeJumpTextWatcher(ConfigTimeJumpClickListener timeJumpButton, ConfigTimeMainServiceTask unused) {
        this(timeJumpButton);
    }

    public void runText() {
        String text;
        EditText editText = this.editText2;
        TextView hintView = this.textView2;
        if (editText == null) {
            text = "?";
        } else {
            try {
                text = Tools.getInsert2(ConfigTimeJumpClickListener.getNumberGreater(editText.getText().toString().trim()) / 1000000000);
            } catch (NumberFormatException unused) {
                text = "???";
            }
        }
        if (hintView != null) {
            hintView.setText(text);
        }
    }

    @Override
    public void afterTextChanged(Editable s) {
        runText();
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        try {
            String input = ErrorClickListener.getCharAt(this.editText2.getText().toString().trim());
            ConfigTimeJumpClickListener.handleWrite(ConfigTimeJumpClickListener.getNumberGreater(input));
            ClickEditHelper.handleB(input, 1);
            Tools.handleClass(dialog);
        } catch (NumberFormatException e) {
            ErrorClickListener.handleError(e, this.editText2);
        }
    }

    @Override
    public void onClick(View v) {
        if (v != null && !(v.getTag() instanceof ToolsClickListener)) {
            int id = v.getId();
            if (id == 2131034205) {
                ConfigOption panelOption = Config.getOption(R.id.config_time_jump_panel);
                panelOption.setChangeListener(new ConfigTimeText(this, panelOption));
                panelOption.showDialog();
                return;
            } else if (id != 2131034246) {
                onClick(this.alertDialog, -1);
                return;
            } else {
                SearchForm.showExamplesDialog(DHelper.getF(R.string.examples_timejump));
                return;
            }
        }
        View view = TabIndicatorHoloInflater.getInflate(R.layout.time_jump, null);
        Config.fitIcon((ImageView) view.findViewById(R.id.examples)).setOnClickListener(this);
        this.textView2 = (TextView) view.findViewById(R.id.hint);
        TextView panelOptionView = (TextView) view.findViewById(R.id.config_time_jump_panel);
        this.textView3 = panelOptionView;
        panelOptionView.setOnClickListener(this);
        this.textView3.setText(Config.getOption(R.id.config_time_jump_panel).toString());
        this.editText2 = (EditText) view.findViewById(R.id.time_jump);
        String lastInput = ConfigTimeJumpClickListener.text4;
        if (lastInput.length() == 0 || "0".equals(lastInput)) {
            lastInput = Tools.getInsert(((double) Config.timeJumpLast) / 1000.0d);
        }
        this.editText2.setText(lastInput);
        this.editText2.addTextChangedListener(this);
        this.editText2.setDataType(1);
        runText();
        AlertDialog dialog = KeyboardHelper.getBuilder().setView(InternalKeyboard.getView2(view)).setPositiveButton(DHelper.getF(R.string.ok), this).setNegativeButton(DHelper.getF(R.string.back), (DialogInterface.OnClickListener) null).create();
        this.alertDialog = dialog;
        KeyboardHelper.handleOnShowListener(dialog, this);
        KeyboardHelper.handleOnDismissListener(this.alertDialog, this);
        KeyboardHelper.applyOnEditorAction(this.alertDialog, this.editText2);
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        ConfigTimeJumpClickListener.text4 = this.editText2.getText().toString().trim();
        try {
            ConfigTimeJumpClickListener.handleConfigTimeJump(ConfigTimeJumpClickListener.getNumberGreater(ErrorClickListener.getCharAt(ConfigTimeJumpClickListener.text4)));
        } catch (NumberFormatException unused) {
        }
    }

    @Override
    public void onShow(DialogInterface dialog) {
        Tools.isButton(dialog, -1, null, this);
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        runText();
    }
}

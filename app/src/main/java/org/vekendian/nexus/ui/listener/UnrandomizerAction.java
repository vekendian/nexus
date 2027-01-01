package org.vekendian.nexus.ui.listener;

import android.view.View;

import org.vekendian.nexus.R;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.util.ToolsHelper8;


/** "Unrandomizer" menu action; keeps the last dialog values for the session. */
public class UnrandomizerAction extends ToolsClickListener {

    static volatile boolean flag10 = false;
    static volatile long qwordValue = 0;
    static volatile boolean flag11 = false;
    static volatile long longValue6 = 1;
    static volatile boolean flag12 = false;
    static volatile double doubleValue = 0.0d;
    static volatile boolean flag13 = false;
    static volatile double doubleValue2 = 0.01d;
    static volatile UnrandomizerAction instance;

    public UnrandomizerAction() {
        super(R.string.unrandomizer, R.drawable.ic_dice_multiple_white_24dp);
        instance = this;
    }

    /** Sends the unrandomizer settings to the daemon; flags: 2 = QWORD values, 4 = DOUBLE values. */
    public static void applyUnrandomizer(int flags, long qwordStart, long qwordIncrement, double doubleStart, double doubleIncrement) {
        MainService.instance.exitHelper.handleV0(flags, qwordStart, qwordIncrement, doubleStart, doubleIncrement);
    }

    /** Clears all "use" switches (the daemon dropped the unrandomizer). */
    public static void resetSwitches() {
        flag10 = false;
        flag11 = false;
        flag12 = false;
        flag13 = false;
    }

    @Override
    public void onClick(View v) {
        new UnrandomizerDialog(this, null).onClick(v);
    }

    /**
     * Unrandomizer dialog (layout unrand): optional fixed QWORD and DOUBLE results for the random generators,
     * each with an optional increment. OK sends them to the daemon and records gg.unrandomizer(...).
     */
    static class UnrandomizerDialog implements View.OnClickListener, DialogInterface.OnClickListener, DialogInterface.OnShowListener {

        CheckBox qwordUseCheckBox;
        EditText qwordInput;
        CheckBox qwordIncrementUseCheckBox;
        EditText qwordIncrementInput;
        CheckBox doubleUseCheckBox;
        EditText doubleInput;
        CheckBox doubleIncrementUseCheckBox;
        EditText doubleIncrementInput;
        AlertDialog alertDialog;
        final UnrandomizerAction action;

        private UnrandomizerDialog(UnrandomizerAction owner) {
            this.action = owner;
        }

        UnrandomizerDialog(UnrandomizerAction owner, UnrandomizerClickHelper_2 unused) {
            this(owner);
        }

        /**
         * Initializes one value row; {@code parentCheckBox} (the "use value" box of an increment row) is kept in
         * sync: using the increment requires the value, dropping the value drops the increment.
         */
        private void bindValueRow(CheckBox parentCheckBox, CheckBox useCheckBox, boolean checked, EditText valueEdit, String initialText) {
            useCheckBox.setChecked(checked);
            useCheckBox.setText(DHelper.getG(useCheckBox.getText().toString()));
            valueEdit.setDataType(1);
            valueEdit.setText(initialText);
            valueEdit.setTag(useCheckBox);
            valueEdit.addTextChangedListener(new UnrandomizerInputWatcher(this, useCheckBox, parentCheckBox));
            if (parentCheckBox != null) {
                parentCheckBox.setOnCheckedChangeListener(new UnrandomizerValueUncheckListener(this, useCheckBox));
                useCheckBox.setOnCheckedChangeListener(new UnrandomizerIncrementCheckListener(this, parentCheckBox));
            }
        }

        /** Parses an input as QWORD or as DOUBLE (returned as raw bits). */
        private long parseValue(EditText valueEdit, boolean asQword) {
            String input = ErrorClickListener.getCharAt(valueEdit.getText().toString().trim());
            long value = (asQword ? TextHelper.getTextHelperTo4(input) : TextHelper.getTextHelperTo3(input)).longValue;
            ClickEditHelper.handleB(input, 1);
            return value;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            try {
                int modeFlags = 0;
                boolean useQword = qwordUseCheckBox.isChecked();
                boolean useQwordIncrement = false;
                long qwordStart = 0;
                long qwordIncrement = 0;
                if (useQword) {
                    qwordStart = parseValue(qwordInput, true);
                    UnrandomizerAction.qwordValue = qwordStart;
                    useQwordIncrement = qwordIncrementUseCheckBox.isChecked();
                    modeFlags = 2;
                    if (useQwordIncrement) {
                        qwordIncrement = parseValue(qwordIncrementInput, true);
                        UnrandomizerAction.longValue6 = qwordIncrement;
                    }
                }
                UnrandomizerAction.flag10 = useQword;
                UnrandomizerAction.flag11 = useQwordIncrement;
                boolean useDouble = doubleUseCheckBox.isChecked();
                boolean useDoubleIncrement = false;
                double doubleStart = 0.0d;
                double doubleIncrement = 0.0d;
                if (useDouble) {
                    modeFlags |= 4;
                    doubleStart = Double.longBitsToDouble(parseValue(doubleInput, false));
                    UnrandomizerAction.doubleValue = doubleStart;
                    useDoubleIncrement = doubleIncrementUseCheckBox.isChecked();
                    if (useDoubleIncrement) {
                        doubleIncrement = Double.longBitsToDouble(parseValue(doubleIncrementInput, false));
                        UnrandomizerAction.doubleValue2 = doubleIncrement;
                    }
                }
                UnrandomizerAction.flag12 = useDouble;
                UnrandomizerAction.flag13 = useDoubleIncrement;
                UnrandomizerAction.applyUnrandomizer(modeFlags, qwordStart, qwordIncrement, doubleStart, doubleIncrement);
                Tools.handleClass(dialog);
                ScriptRecorder recorder = MainService.instance.c2Var3;
                if (recorder == null) return;
                recorder.write("gg.unrandomizer(");
                if (useQword) {
                    recorder.write(Long.toString(qwordStart));
                    recorder.write(", ");
                    recorder.write(Long.toString(qwordIncrement));
                    recorder.write(", ");
                } else {
                    recorder.write("nil, nil, ");
                }
                if (useDouble) {
                    recorder.write(Double.toString(doubleStart));
                    recorder.write(", ");
                    recorder.write(Double.toString(doubleIncrement));
                } else {
                    recorder.write("nil, nil");
                }
                recorder.write(")\n");
            } catch (NumberFormatException e) {
                ErrorClickListener.handleError(e, null);
            }
        }

        /** Opens the dialog (menu click); inside it the message shows help and the OK button applies. */
        @Override
        public void onClick(View v) {
            if (v != null && !(v.getTag() instanceof ToolsClickListener)) {
                if (v.getId() == R.id.message) {
                    SettingsListAdapter.showHelpTopic(R.string.help_unrandomizer);
                } else {
                    onClick(alertDialog, DialogInterface.BUTTON_POSITIVE);
                }
                return;
            }
            View content = TabIndicatorHoloInflater.getInflate(R.layout.unrand, null);
            TextView messageView = (TextView) content.findViewById(R.id.message);
            Tools.handleIcInformationWhite(messageView);
            messageView.setOnClickListener(this);
            qwordUseCheckBox = (CheckBox) content.findViewById(R.id.rd_qword_use);
            qwordInput = (EditText) content.findViewById(R.id.rd_qword);
            qwordIncrementUseCheckBox = (CheckBox) content.findViewById(R.id.rd_qword_inc_use);
            qwordIncrementInput = (EditText) content.findViewById(R.id.rd_qword_inc);
            bindValueRow(null, qwordUseCheckBox, UnrandomizerAction.flag10, qwordInput, ToolsHelper8.getC(UnrandomizerAction.qwordValue, 32));
            bindValueRow(qwordUseCheckBox, qwordIncrementUseCheckBox, UnrandomizerAction.flag11, qwordIncrementInput, ToolsHelper8.getC(UnrandomizerAction.longValue6, 32));
            doubleUseCheckBox = (CheckBox) content.findViewById(R.id.rd_double_use);
            doubleInput = (EditText) content.findViewById(R.id.rd_double);
            doubleIncrementUseCheckBox = (CheckBox) content.findViewById(R.id.rd_double_inc_use);
            doubleIncrementInput = (EditText) content.findViewById(R.id.rd_double_inc);
            bindValueRow(null, doubleUseCheckBox, UnrandomizerAction.flag12, doubleInput, Double.toString(UnrandomizerAction.doubleValue));
            bindValueRow(doubleUseCheckBox, doubleIncrementUseCheckBox, UnrandomizerAction.flag13, doubleIncrementInput, Double.toString(UnrandomizerAction.doubleValue2));
            AlertDialog unrandDialog = KeyboardHelper.getBuilder().setView(InternalKeyboard.getView2(content)).setPositiveButton(DHelper.getF(R.string.ok), this).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).create();
            alertDialog = unrandDialog;
            KeyboardHelper.handleOnShowListener(unrandDialog, this);
            KeyboardHelper.applyOnEditorAction(alertDialog, qwordInput);
        }

        @Override
        public void onShow(DialogInterface dialog) {
            Tools.isButton(dialog, DialogInterface.BUTTON_POSITIVE, null, this);
        }

        /** Unchecking an unrandomizer value also unchecks its increment. */
        static class UnrandomizerValueUncheckListener implements CompoundButton.OnCheckedChangeListener {

            final CheckBox checkBox2;

            final UnrandomizerDialog y2_b2;

            UnrandomizerValueUncheckListener(UnrandomizerDialog unrandDialog, CheckBox incrementCheckBox) {
                this.y2_b2 = unrandDialog;
                this.checkBox2 = incrementCheckBox;
            }

            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) return;
                checkBox2.setChecked(false);
            }
        }

        /** Checking an unrandomizer increment also checks its value. */
        static class UnrandomizerIncrementCheckListener implements CompoundButton.OnCheckedChangeListener {

            final CheckBox checkBox2;

            final UnrandomizerDialog y2_b2;

            UnrandomizerIncrementCheckListener(UnrandomizerDialog unrandDialog, CheckBox parentCheckBox) {
                this.y2_b2 = unrandDialog;
                this.checkBox2 = parentCheckBox;
            }

            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    checkBox2.setChecked(true);
                }
            }
        }

        /** Editing an unrandomizer input checks its "use" box (and the parent value box for increments). */
        static class UnrandomizerInputWatcher implements TextWatcher {

            final CheckBox checkBox3;

            final CheckBox checkBox22;

            final UnrandomizerDialog y2_b2;

            UnrandomizerInputWatcher(UnrandomizerDialog unrandDialog, CheckBox useCheckBox, CheckBox parentCheckBox) {
                this.y2_b2 = unrandDialog;
                this.checkBox3 = useCheckBox;
                this.checkBox22 = parentCheckBox;
            }

            @Override
            public void afterTextChanged(Editable s) {
                checkBox3.setChecked(true);
                if (checkBox22 != null) {
                    checkBox22.setChecked(true);
                }
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        }

        /** Empty marker type left over from a synthetic-accessor constructor of {@link UnrandomizerClickClickListener}; never instantiated. */
        static abstract class UnrandomizerClickHelper_2 {
        }

    }

}

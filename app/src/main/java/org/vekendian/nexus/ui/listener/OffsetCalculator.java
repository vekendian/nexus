package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;

import org.vekendian.nexus.R;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.adapter.MemoryEditorAdapter;
import org.vekendian.nexus.ui.adapter.SavedListAdapter;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.util.ToolsHelper11;


public class OffsetCalculator extends ToolsClickListener implements DialogInterface.OnClickListener, DialogInterface.OnShowListener, TextWatcher, Runnable, CompoundButton.OnCheckedChangeListener, DialogInterface.OnDismissListener {
    private static String text5 = "";
    private static String text6 = "";
    private static boolean flag8 = true;

    long longValue;

    private final Long long2;
    private EditText editText2;
    private EditText editText3;
    private TextView textView2;
    private CheckBox checkBox2;
    private ImageView imageView;
    private TextView textView3;
    private TextView textView4;
    private TextView textView5;
    private TextView textView6;
    private TextView textView7;
    private TextView textView8;
    private TextView textView9;
    private TextView textView10;
    private TextView textView11;
    private TextView textView12;
    private TextView textView13;

    public OffsetCalculator() {
        this(null);
    }

    public OffsetCalculator(Long contextAddress) {
        super(R.string.offset_calculator, R.drawable.ic_calculator_white_24dp);
        this.longValue = 0L;
        this.editText2 = null;
        this.editText3 = null;
        this.textView2 = null;
        this.checkBox2 = null;
        this.imageView = null;
        this.long2 = contextAddress;
    }

    private int applyText(long address, long value, int bestSize, TextView valueView, int type, int size, int alignment, boolean invalid) {
        String valueText;
        if (invalid || (((long) (alignment - 1)) & address) != 0) {
            valueText = "-";
        } else {
            valueText = NumberNameHelper.getTrim(address, value, type);
            if (bestSize == 0) {
                bestSize = size;
            }
        }
        valueView.setText(valueText + ((Object) NumberNameHelper.getIntern(type)) + ';');
        return bestSize;
    }

    private void runTypeChangeRequest() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        new CancelClickListener2(NumberNameHelper.getDeclaredFieldHelper(NumberNameHelper.getT(this.longValue, false, sparseIntArray)), sparseIntArray, "0", DHelper.getF(R.string.type_change_request), new ItemsAddedClickListener(this));
    }

    private void runAddress() {
        long baseAddress;
        if (this.editText3 == null || this.textView2 == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int radix = 16;
        try {
            baseAddress = TextHelper.getR(this.editText2.getText().toString().trim(), 16);
        } catch (Throwable e) {
            WriteHelper.getG("Failed parse", e);
            if (sb.length() != 0) {
                sb.append("; ");
            }
            sb.append(DHelper.getF(R.string.address));
            sb.append(' ');
            sb.append(e.getMessage());
            baseAddress = 0;
        }
        String offsetText = this.editText3.getText().toString().trim();
        try {
            if (!this.checkBox2.isChecked()) {
                radix = 10;
            }
            this.longValue = baseAddress + TextHelper.getR(offsetText, radix);
        } catch (Throwable e) {
            WriteHelper.getG("Failed parse", e);
            if (sb.length() != 0) {
                sb.append("; ");
            }
            sb.append(DHelper.getF(R.string.offset));
            sb.append(' ');
            sb.append(e.getMessage());
            this.longValue = 0L;
        }
        boolean hasError = sb.length() != 0;
        if (hasError) {
            handleText(0L, 0L, hasError);
        } else {
            sb.append(NumberNameHelper.getG(this.longValue, 4));
            Handler handler = LooperHelper.getHandler3();
            handler.removeCallbacks(this);
            handler.post(this);
        }
        this.textView2.setText(sb.toString());
    }

    @Override
    public void afterTextChanged(Editable s) {
        runAddress();
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    public void showServiceOffset(String initialAddress) {
        View inflate = TabIndicatorHoloInflater.getInflate(R.layout.service_offset, null);
        this.editText2 = (EditText) inflate.findViewById(R.id.address);
        this.editText3 = (EditText) inflate.findViewById(R.id.offset);
        this.textView2 = (TextView) inflate.findViewById(R.id.result);
        ImageView saveButton = Config.fitIcon((ImageView) inflate.findViewById(R.id.save));
        this.imageView = saveButton;
        saveButton.setOnClickListener(this);
        CheckBox hexCheckBox = (CheckBox) inflate.findViewById(R.id.hex);
        this.checkBox2 = hexCheckBox;
        hexCheckBox.setChecked(flag8);
        this.checkBox2.setOnCheckedChangeListener(this);
        this.textView3 = (TextView) inflate.findViewById(R.id.value_hex);
        this.textView4 = (TextView) inflate.findViewById(R.id.value_rhex);
        this.textView5 = (TextView) inflate.findViewById(R.id.value_string);
        this.textView6 = (TextView) inflate.findViewById(R.id.value_java);
        this.textView7 = (TextView) inflate.findViewById(R.id.value_dword);
        this.textView8 = (TextView) inflate.findViewById(R.id.value_float);
        this.textView9 = (TextView) inflate.findViewById(R.id.value_double);
        this.textView10 = (TextView) inflate.findViewById(R.id.value_word);
        this.textView11 = (TextView) inflate.findViewById(R.id.value_byte);
        this.textView12 = (TextView) inflate.findViewById(R.id.value_qword);
        this.textView13 = (TextView) inflate.findViewById(R.id.value_xor);
        EditText addressEdit = this.editText2;
        if (initialAddress == null) {
            initialAddress = text5;
        }
        addressEdit.setText(initialAddress);
        this.editText2.setDataType(1);
        this.editText3.setText(text6);
        this.editText3.setDataType(1);
        this.editText2.addTextChangedListener(this);
        this.editText3.addTextChangedListener(this);
        runAddress();
        AlertDialog calcDialog = KeyboardHelper.getBuilder().setView(InternalKeyboard.getView2(inflate)).setPositiveButton(DHelper.getF(R.string.goto1), this).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).setNeutralButton(DHelper.getF(R.string.copy), this).create();
        KeyboardHelper.handleOnDismissListener(calcDialog, this);
        KeyboardHelper.handleOnShowListener(calcDialog, this);
        KeyboardHelper.applyOnEditorAction(calcDialog, this.editText3);
    }

    void handleText(long address, long value, boolean invalid) {
        String hexText;
        long maskedValue;
        String reversedHexText;
        String stringText;
        if (this.textView2 == null) {
            return;
        }
        int size = applyText(address, value, applyText(address, value, applyText(address, value, applyText(address, value, applyText(address, value, applyText(address, value, applyText(address, value, 0, this.textView9, 64, 8, 4, invalid), this.textView12, 32, 8, 4, invalid), this.textView8, 16, 4, 4, invalid), this.textView7, 4, 4, 4, invalid), this.textView13, 8, 4, 4, invalid), this.textView10, 2, 2, 2, invalid), this.textView11, 1, 1, 1, invalid);
        if (size == 0) {
            size = 1;
        }
        if (invalid) {
            hexText = "-h;";
            maskedValue = value;
        } else {
            maskedValue = size != 8 ? ((1L << (size * 8)) - 1) & value : value;
            hexText = ToolsHelper11.getToHexString3(size * 2, maskedValue) + "h;";
        }
        this.textView3.setText(hexText);
        if (invalid) {
            reversedHexText = "-r;";
        } else {
            int bits = size * 8;
            long reversedValue = Long.reverseBytes(maskedValue) >> (64 - bits);
            if (size != 8) {
                reversedValue &= (1L << bits) - 1;
            }
            reversedHexText = ToolsHelper11.getToHexString3(size * 2, reversedValue) + "r;";
        }
        this.textView4.setText(reversedHexText);
        String javaText = "-;";
        if (invalid) {
            stringText = "-;";
        } else {
            stringText = '\'' + MemoryEditorAdapter.toAsciiText(maskedValue, size) + "';";
        }
        this.textView5.setText(stringText);
        if (!invalid) {
            javaText = '\"' + MemoryEditorAdapter.decodeUtf16(maskedValue, size) + "\";";
        }
        this.textView6.setText(javaText);
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        runAddress();
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        String addressText = NumberNameHelper.getG(this.longValue, 4);
        if (which == -3) {
            ClickEditHelper.handleB(this.editText3.getText().toString().trim(), 1);
            Tools.handleZ(addressText);
            return;
        }
        if (which != -1) {
            return;
        }
        ClickEditHelper.handleB(this.editText3.getText().toString().trim(), 1);
        MainService.instance.handleEndsWith(this.long2, addressText, Tools.getN1(R.string.from_calc) + ": (" + this.editText2.getText().toString().trim() + " + " + this.editText3.getText().toString().trim() + ')');
    }

    @Override
    public void onClick(View v) {
        if (v == null || v.getId() != 2131034384) {
            new OffsetCalculator().showServiceOffset(null);
        } else {
            runTypeChangeRequest();
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        if (this.editText2 != null) {
            flag8 = this.checkBox2.isChecked();
            text6 = this.editText3.getText().toString().trim();
            text5 = this.editText2.getText().toString().trim();
        }
    }

    @Override
    public void onShow(DialogInterface dialog) {
        (this.editText2.getText().length() > 0 ? this.editText3 : this.editText2).requestFocus();
        Tools.handleEditText(this.editText3);
        runAddress();
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        runAddress();
    }

    @Override
    public void run() {
        long address = this.longValue;
        try {
            LooperHelper.handleRunnable3(new Task(this, address, MainService.instance.exitHelper.getQ(address, NumberNameHelper.getS(address, true))));
        } catch (Throwable e) {
            WriteHelper.getS("Failed update value: " + address, e);
        }
    }

    static class ItemsAddedClickListener implements DialogInterface.OnClickListener {

        final OffsetCalculator offsetCalculator2;

        ItemsAddedClickListener(OffsetCalculator calculator) {
            this.offsetCalculator2 = calculator;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            SavedListAdapter savedListAdapter = MainService.instance.savedListAdapter5;
            NumberNameHelper4 newItem = new NumberNameHelper4(this.offsetCalculator2.longValue, 0L, which);
            if (!newItem.isV()) {
                newItem.intValue = NumberNameHelper.getS(newItem.longValue, true);
            }
            NumberNameHelper4 existingItem = savedListAdapter.findByAddress(this.offsetCalculator2.longValue);
            if (existingItem == null || existingItem.intValue != newItem.intValue) {
                savedListAdapter.putItem(newItem);
                savedListAdapter.reloadValues();
            }
            Tools.handleJ1(Tools.getConfigNumberLocale(DHelper.getF(R.string.items_added), 1));
        }
    }

    static class Task implements Runnable {

        final long longValue;

        final long longValue2;

        final OffsetCalculator offsetCalculator2;

        Task(OffsetCalculator calculator, long address, long value) {
            this.offsetCalculator2 = calculator;
            this.longValue = address;
            this.longValue2 = value;
        }

        @Override
        public void run() {
            try {
                this.offsetCalculator2.handleText(this.longValue, this.longValue2, false);
            } catch (Throwable e) {
                WriteHelper.getS("Failed update value: " + this.longValue + ' ' + this.longValue2, e);
            }
        }
    }

}

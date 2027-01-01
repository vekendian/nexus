package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;

import org.vekendian.nexus.R;

import java.util.ArrayList;
import java.util.Arrays;

import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.data.CheckedLongSparseArray;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.adapter.SavedListAdapter;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.SystemSpinnerType;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;
import org.vekendian.nexus.widget.TextView;


/**
 * "Change address" dialog of the saved list: shifts the selected items by an offset (or moves them relative to a
 * base address), optionally as copies and with a new type, warning about items that would become misaligned.
 */
class ChangeAddressServiceAddressTextWatcher implements View.OnClickListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnShowListener, TextWatcher, CompoundButton.OnCheckedChangeListener {
    private static String lastOffsetText = "0";
    private static boolean lastHexChecked = true;

    /** When set, the entered text is a new address and the offset is computed relative to this one. */
    private final String baseAddress;

    /** Selected items per value size: 1, 2 and 4+ bytes. */
    private final int[] countsBySize = new int[3];

    /** Selected items per address modulo 4. */
    private final int[] countsByAddressLow = new int[4];

    private AlertDialog addressDialog;

    private EditText offsetEdit;

    private CheckBox makeCopyCheckBox;

    private CheckBox hexCheckBox;
    private TextView alignWarningView;
    private SystemSpinnerType typeSpinner;

    ChangeAddressServiceAddressTextWatcher(String baseAddress) {
        this.baseAddress = baseAddress;
    }

    private void updateAlignmentWarning() {
        if (offsetEdit == null) {
            return;
        }
        int type = typeSpinner.getSelected();
        int alignment = 0;
        int misalignedCount = 0;
        try {
            long offset = parseOffset(false);
            try {
                if (type == 127) {
                    alignment = 1;
                    for (int sizeIndex = 0; sizeIndex < countsBySize.length; sizeIndex++) {
                        int count = countsBySize[sizeIndex];
                        if (count == 0) {
                            continue;
                        }
                        int size = 1 << sizeIndex;
                        if (((size - 1) & offset) != 0) {
                            misalignedCount += count;
                            alignment = size;
                        }
                    }
                } else {
                    alignment = NumberNameHelper.getL(type);
                    for (int addressLow = 0; addressLow < countsByAddressLow.length; addressLow++) {
                        int count = countsByAddressLow[addressLow];
                        if (count != 0 && ((alignment - 1) & (addressLow + offset)) != 0) {
                            misalignedCount += count;
                        }
                    }
                }
            } catch (Throwable ignored) {
            }
        } catch (Throwable e) {
            alignment = 1;
            misalignedCount = 0;
        }
        alignWarningView.setText(Tools.getConfigNumberLocale(DHelper.getF(type == 127 ? R.string.align_warn_offset : R.string.align_warn_result), alignment, misalignedCount));
        alignWarningView.setVisibility(misalignedCount > 0 ? View.VISIBLE : View.INVISIBLE);
    }

    private long parseOffset(boolean commit) {
        String input = ErrorClickListener.getCharAt(offsetEdit.getText().toString().trim());
        if (input.length() == 0) {
            input = "0";
        }
        long offset = TextHelper.getR(input, (baseAddress != null || hexCheckBox.isChecked()) ? 16 : 10);
        if (baseAddress != null) {
            offset -= TextHelper.getR(baseAddress, 16);
        }
        if (commit) {
            ClickEditHelper.handleB(input, 1);
        }
        return offset;
    }

    @Override
    public void afterTextChanged(Editable s) {
        updateAlignmentWarning();
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        updateAlignmentWarning();
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        updateAlignmentWarning();
        if (which == -1) {
            onClick(((AlertDialog) dialog).getButton(which));
        }
    }

    @Override
    public void onClick(View v) {
        Object selection = MainService.instance.getZ2();
        if (Tools.getL0(selection) == 0) {
            Tools.handleH1(R.string.nothing_selected);
            return;
        }
        if (!(selection instanceof CheckedLongSparseArray)) {
            return;
        }
        CheckedLongSparseArray savedList = (CheckedLongSparseArray) selection;
        if (v == null || v.getTag() instanceof ToolsClickListener) {
            showDialog(savedList);
            return;
        }
        applyChange(savedList);
    }

    private void showDialog(CheckedLongSparseArray savedList) {
        View layout = TabIndicatorHoloInflater.getInflate(R.layout.service_address_editor, null);
        EditText addressInput = (EditText) layout.findViewById(R.id.mem_edit_addr);
        offsetEdit = addressInput;
        makeCopyCheckBox = (CheckBox) layout.findViewById(R.id.make_copy);
        CheckBox hexBox = (CheckBox) layout.findViewById(R.id.hex);
        hexCheckBox = hexBox;
        hexBox.setChecked(lastHexChecked);
        hexBox.setOnCheckedChangeListener(this);
        alignWarningView = (TextView) layout.findViewById(R.id.align_warn);
        SystemSpinnerType spinner = (SystemSpinnerType) layout.findViewById(R.id.type);
        typeSpinner = spinner;
        spinner.setData(NumberNameHelper.getKeyAt(127, true));
        spinner.setSelected(127);
        spinner.setOnItemSelectedListener(this);
        int count = savedList.size();
        Arrays.fill(countsBySize, 0);
        Arrays.fill(countsByAddressLow, 0);
        for (int i = 0; i < count; i++) {
            if (!savedList.isCheckedAt(i)) {
                continue;
            }
            NumberNameHelper4 savedItem = (NumberNameHelper4) savedList.valueAt(i);
            if (savedItem == null) {
                continue;
            }
            int size = savedItem.getK();
            int sizeIndex = size == 1 ? 0 : size == 2 ? 1 : 2;
            countsBySize[sizeIndex]++;
            countsByAddressLow[(int) (savedItem.longValue & 3)]++;
        }
        addressInput.setDataType(1);
        addressInput.addTextChangedListener(this);
        if (baseAddress != null) {
            ((LinearLayout) layout.findViewById(R.id.group)).setOrientation(LinearLayout.VERTICAL);
            ((TextView) layout.findViewById(R.id.name)).setText(Tools.getN1(R.string.new_address) + ":");
            hexBox.setVisibility(View.GONE);
        } else {
            addressInput.setText(lastOffsetText);
        }
        updateAlignmentWarning();
        AlertDialog dialog = KeyboardHelper.getBuilder()
                .setView(InternalKeyboard.getView2(layout))
                .setPositiveButton(DHelper.getF(R.string.ok), this)
                .setNegativeButton(DHelper.getF(R.string.cancel), null)
                .create();
        addressDialog = dialog;
        KeyboardHelper.handleOnDismissListener(dialog, this);
        KeyboardHelper.handleOnShowListener(dialog, this);
        KeyboardHelper.applyOnEditorAction(dialog, addressInput);
    }

    private void applyChange(CheckedLongSparseArray savedList) {
        try {
            if (offsetEdit != null) {
                long offset = parseOffset(true);
                ArrayList<NumberNameHelper4> selectedItems = new ArrayList<>();
                int count = savedList.size();
                for (int i = 0; i < count; i++) {
                    if (!savedList.isCheckedAt(i)) {
                        continue;
                    }
                    NumberNameHelper4 savedItem = (NumberNameHelper4) savedList.valueAt(i);
                    if (savedItem != null) {
                        selectedItems.add(savedItem.getNumberNameHelper());
                    }
                }
                MainService.instance.handleJ2(0);
                boolean makeCopy = makeCopyCheckBox.isChecked();
                SavedListAdapter savedListAdapter = MainService.instance.savedListAdapter5;
                if (!makeCopy) {
                    savedListAdapter.removeItems(selectedItems);
                }
                int type = typeSpinner.getSelected();
                for (NumberNameHelper4 selectedItem : selectedItems) {
                    NumberNameHelper4 movedItem = selectedItem.getNumberNameHelper();
                    if (makeCopy) {
                        movedItem.text = movedItem.getB0() + " #2";
                    }
                    if (type != 127) {
                        movedItem.intValue = type;
                    }
                    movedItem.longValue += offset;
                    if (!movedItem.isV()) {
                        movedItem.intValue = NumberNameHelper.getS(movedItem.longValue, true);
                    }
                    savedListAdapter.putItem(movedItem, (byte) 1, false);
                }
                savedListAdapter.notifyDataSetChanged();
                savedListAdapter.reloadValues();
                recordChange(makeCopy, offset);
            }
            Tools.handleClass(addressDialog);
        } catch (NumberFormatException e) {
            ErrorClickListener.handleError(e, offsetEdit);
        }
    }

    private void recordChange(boolean makeCopy, long offset) {
        ScriptRecorder recorder = MainService.instance.c2Var3;
        if (recorder == null) {
            return;
        }
        recorder.write("\nlocal copy = ");
        recorder.write(makeCopy ? "true" : "false");
        recorder.write("\n");
        recorder.write("local t = gg.getListItems()\n");
        recorder.write("if not copy then gg.removeListItems(t) end\n");
        recorder.write("for i, v in ipairs(t) do\n");
        recorder.write("\tv.address = v.address + ");
        if (baseAddress != null || hexCheckBox.isChecked()) {
            Script$Consts.isWrite2(recorder, offset);
        } else {
            recorder.write(Long.toString(offset));
        }
        recorder.write("\n");
        recorder.write("\tif copy then v.name = v.name..' #2' end\n");
        recorder.write("end\n");
        recorder.write("gg.addListItems(t)\n");
        recorder.write("t = nil\n");
        recorder.write("copy = nil\n\n");
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        if (baseAddress != null || offsetEdit == null) {
            return;
        }
        lastOffsetText = offsetEdit.getText().toString().trim();
        lastHexChecked = hexCheckBox.isChecked();
    }

    @Override
    public void onShow(DialogInterface dialog) {
        Tools.isRequestFocus(dialog, -1, null, this, offsetEdit);
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        updateAlignmentWarning();
    }
}

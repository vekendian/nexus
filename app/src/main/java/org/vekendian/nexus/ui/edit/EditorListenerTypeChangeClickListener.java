package org.vekendian.nexus.ui.edit;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.AdapterView;

import org.vekendian.nexus.R;

import java.util.ArrayList;
import java.util.List;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.EMaxShowHelper;
import org.vekendian.nexus.core.HelperV0;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LangCodeHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.NumberNameHelper3;
import org.vekendian.nexus.core.NumberNameHelper4;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.TextHelperToHex;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.CheckedLongSparseArray;
import org.vekendian.nexus.data.SearchResultList;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.adapter.MemoryEditorAdapter;
import org.vekendian.nexus.ui.adapter.SavedListAdapter;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.listener.BusyDialogFailClickListener;
import org.vekendian.nexus.ui.listener.BusyDialogHelper3;
import org.vekendian.nexus.ui.listener.CancelClickListener2;
import org.vekendian.nexus.ui.listener.ErrorClickListener;
import org.vekendian.nexus.ui.listener.SearchForm;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.InternalKeyboardFocusChangeListener2;
import org.vekendian.nexus.ui.view.SystemSpinner;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


/**
 * One "edit value(s)" session: collects the selected items (search results, saved list or memory editor), asks for
 * a type when needed, shows the edit dialog, applies the new value / freeze settings to every item and records the
 * change in the script being recorded. Also handles the "fill" buttons and "Goto" of the dialog.
 */
class EditorListenerTypeChangeClickListener implements View.OnClickListener, AdapterView.OnItemClickListener, DialogInterface.OnClickListener, DialogInterface.OnShowListener, DialogInterface.OnDismissListener {

    private static final int SOURCE_SEARCH_RESULTS = 1;

    private static final int SOURCE_SAVED_LIST = 2;

    private static final int SOURCE_MEMORY_EDITOR = 3;

    private AlertDialog editDialog;

    /** Several items are edited at once ("edit all"). */
    private boolean editAll;

    /** The single edited item already exists in the saved list. */
    private boolean editingSavedItem;

    /** Where the edited items come from: 0 = a single clicked item, else SOURCE_*. */
    private int selectionSource;

    private List selectedItems;

    /** Type chosen for a memory-editor selection; 0 = not chosen yet. */
    int intValue2;

    /** Type the selected items are filtered to; 0 = not chosen yet. */
    int intValue3;

    private ValueEditorForm editor;

    final EditorListener editorListener2;

    EditorListenerTypeChangeClickListener(EditorListener owner, EditorListenerHelper_2 unused) {
        editorListener2 = owner;
        editingSavedItem = false;
        selectionSource = 0;
        selectedItems = null;
        intValue2 = 0;
        intValue3 = 0;
    }

    /**
     * Handles the "fill" buttons of the edit dialog: builds the value text from the selected items' values
     * (hex bytes, UTF-8/UTF-16 text or the plain value list) and puts it into the value input.
     * Some branches keep the decompiled control flow of the original build unchanged: "hex" only takes the first
     * byte, UTF-16 only the first char (padded with NULs and followed by "null"), and the hex+text buttons never
     * leave their loop.
     */
    private boolean fillValueFromSelection(View view) {
        StringBuilder filled;
        String decodedText = null;
        switch (view.getId()) {
            case R.id.fill_hex: {
                filled = new StringBuilder();
                filled.append('h');
                char[] hexDigits = LangCodeHelper.CHAR_ARRAY;
                if (selectedItems.size() > 0) {
                    NumberNameHelper item = (NumberNameHelper) selectedItems.get(0);
                    filled.append(' ');
                    int byteValue = (int) item.longValue2;
                    filled.append(hexDigits[(byteValue & 240) >> 4]);
                    filled.append(hexDigits[byteValue & 15]);
                }
                break;
            }
            case R.id.fill_hex_utf16le:
            case R.id.fill_hex_utf8:
            case R.id.fill_hex_utf8_utf16le: {
                filled = new StringBuilder();
                filled.append('Q');
                filled.append(' ');
                int count = selectedItems.size();
                byte[] hexBytes = new byte[count];
                long lastAddress = 0;
                int index = 0;
                while (true) {
                    if (index < count) {
                        NumberNameHelper item = (NumberNameHelper) selectedItems.get(index);
                        if (lastAddress == 0 || lastAddress + 1 == item.longValue) {
                            lastAddress = item.longValue;
                            hexBytes[index] = (byte) item.longValue2;
                            index++;
                        }
                    }
                }
            }
            case R.id.fill_utf16le:
            case R.id.fill_utf8: {
                filled = new StringBuilder();
                boolean isUtf8 = view.getId() == R.id.fill_utf8;
                filled.append(isUtf8 ? ':' : ';');
                int itemType = editor.getEditedItem().intValue;
                if (isUtf8 || itemType == 1) {
                    // Consecutive bytes up to the first address gap.
                    int count = selectedItems.size();
                    byte[] bytes = new byte[count];
                    long lastAddress = 0;
                    int index = 0;
                    while (index < count) {
                        NumberNameHelper item = (NumberNameHelper) selectedItems.get(index);
                        if (lastAddress == 0 || lastAddress + 1 == item.longValue) {
                            lastAddress = item.longValue;
                            bytes[index] = (byte) item.longValue2;
                            index++;
                        } else {
                            count = index;
                        }
                    }
                    decodedText = new String(bytes, 0, count, TextHelper.getCharset(!isUtf8));
                } else if (itemType == 2) {
                    int count = selectedItems.size();
                    char[] chars = new char[count];
                    if (count > 0)
                        chars[0] = (char) ((NumberNameHelper) selectedItems.get(0)).longValue2;
                    filled.append(new String(chars, 0, count));
                } else if (itemType == 4) {
                    // Each dword holds two UTF-16 chars; consecutive dwords up to the first address gap.
                    int count = selectedItems.size();
                    char[] chars = new char[count * 2];
                    long lastAddress = 0;
                    for (int index = 0; index < count; index++) {
                        NumberNameHelper item = (NumberNameHelper) selectedItems.get(index);
                        if (lastAddress == 0 || lastAddress + 4 == item.longValue) {
                            lastAddress = item.longValue;
                            int charIndex = index * 2;
                            long packedChars = item.longValue2;
                            chars[charIndex] = (char) packedChars;
                            chars[charIndex + 1] = (char) (packedChars >> 16);
                        } else {
                            count = index;
                        }
                    }
                    decodedText = new String(chars, 0, count * 2);
                }
                filled.append(decodedText);
                break;
            }
            case R.id.fill_values: {
                filled = new StringBuilder();
                int count = selectedItems.size();
                for (int index = 0; index < count; index++) {
                    NumberNameHelper item = (NumberNameHelper) selectedItems.get(index);
                    if (index != 0)
                        filled.append(';');
                    filled.append(item.getJ2());
                }
                break;
            }
            default:
                filled = null;
                break;
        }
        if (filled != null)
            editor.setValueText(filled.toString());
        return filled != null;
    }

    /** Appends the Lua code reproducing this edit to the script recorder, if a recording is running. */
    private void recordEditInScript(boolean singleItemEdit, boolean addToSavedList, String valueText) {
        if (singleItemEdit) {
            int currentTab = MainService.instance.getCurrentTab2();
            if (currentTab == 2 && MainService.instance.longValue4 == 1)
                selectionSource = SOURCE_SEARCH_RESULTS;
            else if (currentTab == 3 && MainService.instance.savedListAdapter5.getCount() == 1)
                selectionSource = SOURCE_SAVED_LIST;
            else
                return;
        }
        int source = selectionSource;
        if (source != SOURCE_SEARCH_RESULTS && source != SOURCE_SAVED_LIST)
            return;
        ScriptRecorder recorder = MainService.instance.c2Var3;
        if (recorder == null)
            return;
        NumberNameHelper4 editedItem = editor.buildSavedItem();
        if (selectionSource != SOURCE_SAVED_LIST && !addToSavedList) {
            recorder.write("revert = ");
            EMaxShowHelper.handleWrite(recorder, true);
            int flags = editedItem.intValue;
            if ((flags & 1073741824) == 1073741824) {
                // "Add to value" flag: emit a loop adding the value instead of gg.editAll.
                editedItem.intValue = flags & (-1073741825);
                recorder.write("local t = ");
                EMaxShowHelper.handleWrite(recorder, true);
                recorder.write("for i, v in ipairs(t) do\n");
                recorder.write("\tif v.flags == ");
                Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray2, editedItem.intValue);
                recorder.write(" then\n");
                recorder.write("\t\tv.value = ");
                recorder.write("v.value + ");
                Script$Consts.isWriter(recorder, valueText);
                recorder.write("\n");
                recorder.write("\tend\n");
                recorder.write("end\n");
                recorder.write("gg.setValues(t)\n");
                recorder.write("t = nil\n\n");
            } else {
                recorder.write("gg.editAll(");
                Script$Consts.isWriter(recorder, valueText);
                recorder.write(", ");
                Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray2, editedItem.intValue);
                recorder.write(")\n");
            }
            return;
        }
        recorder.write("\nrevert = ");
        if (selectionSource == SOURCE_SEARCH_RESULTS)
            EMaxShowHelper.handleWrite(recorder, true);
        else
            recorder.write("gg.getListItems()\n");
        recorder.write("local t = ");
        if (selectionSource == SOURCE_SEARCH_RESULTS)
            EMaxShowHelper.handleWrite(recorder, true);
        else
            recorder.write("gg.getListItems()\n");
        recorder.write("for i, v in ipairs(t) do\n");
        recorder.write("\tif v.flags == ");
        Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray2, editedItem.intValue);
        recorder.write(" then\n");
        recorder.write("\t\tv.value = ");
        int flags = editedItem.intValue;
        if ((flags & 1073741824) == 1073741824) {
            editedItem.intValue = flags & (-1073741825);
            recorder.write("v.value + ");
        }
        Script$Consts.isWriter(recorder, valueText);
        recorder.write("\n");
        if (selectionSource == SOURCE_SAVED_LIST || editedItem.flag) {
            recorder.write("\t\tv.freeze = ");
            recorder.write(Boolean.toString(editedItem.flag));
            recorder.write("\n");
            if (selectionSource == SOURCE_SAVED_LIST || editedItem.byteValue != 0) {
                byte freezeType = editedItem.byteValue;
                String freezeTypeName;
                switch (freezeType) {
                    case 0:
                        freezeTypeName = "gg.FREEZE_NORMAL";
                        break;
                    case 1:
                        freezeTypeName = "gg.FREEZE_MAY_INCREASE";
                        break;
                    case 2:
                        freezeTypeName = "gg.FREEZE_MAY_DECREASE";
                        break;
                    case 3:
                        freezeTypeName = "gg.FREEZE_IN_RANGE";
                        break;
                    default:
                        freezeTypeName = Integer.toString(freezeType);
                        break;
                }
                recorder.write("\t\tv.freezeType = ");
                recorder.write(freezeTypeName);
                recorder.write("\n");
                if (editedItem.byteValue == 3) {
                    recorder.write("\t\tv.freezeFrom = ");
                    Script$Consts.isWriter(recorder, editedItem.getTrim2(true));
                    recorder.write("\n");
                    recorder.write("\t\tv.freezeTo = ");
                    Script$Consts.isWriter(recorder, editedItem.getTrim2(false));
                    recorder.write("\n");
                }
            }
        }
        recorder.write("\tend\n");
        recorder.write("end\n");
        recorder.write("gg.addListItems(t)\n");
        recorder.write("t = nil\n\n");
    }

    /**
     * Opens the edit dialog for {@code item}, or (item == null) for the current selection; asks for the value
     * type first when the selection has none or mixed types.
     */
    void handleNothingSelected(NumberNameHelper item) {
        NumberNameHelper editItem;
        int itemCount;
        editAll = false;
        editingSavedItem = false;
        if (item == null) {
            editAll = true;
            Object selection = MainService.instance.getZ2();
            if (Tools.getL0(selection) == 0) {
                Tools.handleH1(R.string.nothing_selected);
                return;
            }
            if (selectedItems == null) {
                selectedItems = new ArrayList();
                if (selection instanceof boolean[]) {
                    selectionSource = SOURCE_MEMORY_EDITOR;
                    if (intValue2 == 0) {
                        selectedItems = null;
                        SparseIntArray typeCounts = new SparseIntArray();
                        new CancelClickListener2(NumberNameHelper.getDeclaredFieldHelper(MainService.instance.serviceMemoryItemAdapter.getSelectedTypes((boolean[]) selection, typeCounts)), typeCounts, "0", DHelper.getF(R.string.type_change_request), new EditorListenerClickListener_2(this));
                        return;
                    }
                    MemoryEditorAdapter memoryAdapter = MainService.instance.serviceMemoryItemAdapter;
                    boolean[] selected = (boolean[]) selection;
                    int lastRow = selected.length - 1;
                    for (int row = 1; row < lastRow; row++) {
                        if (!selected[row])
                            continue;
                        NumberNameHelper memoryItem = new NumberNameHelper(memoryAdapter.getAddressAt(row), 0L, intValue2);
                        if (memoryItem.isV()) {
                            memoryItem.longValue2 = MainService.instance.getB(memoryItem.longValue, memoryItem.intValue);
                            selectedItems.add(memoryItem);
                        }
                    }
                    intValue2 = 0;
                } else if (selection instanceof CheckedLongSparseArray) {
                    selectionSource = SOURCE_SAVED_LIST;
                    CheckedLongSparseArray savedSelection = (CheckedLongSparseArray) selection;
                    int savedCount = savedSelection.size();
                    for (int index = 0; index < savedCount; index++) {
                        if (savedSelection.isCheckedAt(index))
                            selectedItems.add((NumberNameHelper) savedSelection.valueAt(index));
                    }
                } else {
                    if (!(selection instanceof SearchResultList))
                        throw new IllegalArgumentException("Obj is unknown: " + selection);
                    selectionSource = SOURCE_SEARCH_RESULTS;
                    SearchResultList searchResults = (SearchResultList) selection;
                    int resultCount = searchResults.size();
                    for (int index = 0; index < resultCount; index++) {
                        if (searchResults.isSelected(index))
                            selectedItems.add(searchResults.get(index, null));
                    }
                }
            }
            if (selectedItems == null) {
                editItem = item;
                itemCount = 0;
            } else {
                if (selectedItems.size() == 0) {
                    Tools.handleH1(R.string.nothing_selected);
                    WriteHelper.getD("It must never happen.");
                    return;
                }
                if (intValue3 == 0) {
                    int typeMask = 0;
                    SparseIntArray typeCounts = new SparseIntArray();
                    for (Object selectedItem : selectedItems) {
                        int type = ((NumberNameHelper) selectedItem).intValue;
                        typeMask |= type;
                        typeCounts.put(type, typeCounts.get(type) + 1);
                    }
                    new CancelClickListener2(NumberNameHelper.getDeclaredFieldHelper(typeMask), typeCounts, "0", DHelper.getF(R.string.type_change_request), new EditorListenerClickListener2_2(this));
                    return;
                }
                int index = 0;
                while (index < selectedItems.size()) {
                    if (((NumberNameHelper) selectedItems.get(index)).intValue != intValue3) {
                        selectedItems.remove(index);
                        index--;
                    }
                    index++;
                }
                intValue3 = 0;
                if (selectedItems.size() == 0) {
                    Tools.handleH1(R.string.no_items_for_editing);
                    WriteHelper.getD("It must never happen. " + intValue3);
                    return;
                }
                editItem = ((NumberNameHelper) selectedItems.get(0)).getNumberNameHelper();
                itemCount = selectedItems.size();
                if (itemCount == 1)
                    editAll = false;
            }
            if (editItem == null)
                throw new NullPointerException("Something going wrong");
        } else {
            editItem = item;
            itemCount = 0;
        }
        if (!editAll) {
            NumberNameHelper4 savedEntry = MainService.instance.savedListAdapter5.findByAddress(editItem.longValue);
            NumberNameHelper4 savedItem;
            if (savedEntry == null || savedEntry.getQ() != editItem.getQ()) {
                savedItem = new NumberNameHelper4(editItem);
            } else {
                savedItem = savedEntry.getNumberNameHelper();
                savedItem.longValue2 = editItem.longValue2;
                editingSavedItem = true;
            }
            editItem = savedItem;
        }
        if (editAll)
            editItem.intValue = editItem.getQ();
        ValueEditorForm textWatcher = new ValueEditorForm(editAll ? 2 : editingSavedItem ? 0 : 1, editItem);
        editor = textWatcher;
        if (editAll) {
            String initialText = BusyDialogFailClickListener.text;
            if (initialText == null || selectionSource != SOURCE_SEARCH_RESULTS)
                initialText = editItem.getJ2();
            editor.setValueText(initialText);
            editor.setFillListener(this);
        } else if (editingSavedItem) {
            textWatcher.markSaveAs();
        }
        CharSequence typeName = editItem.getCharSequence3();
        String info = editAll
                ? Tools.getConfigNumberLocale(DHelper.getF(R.string.edit_all_info), Integer.valueOf(itemCount), typeName)
                : Tools.getConfigNumberLocale(DHelper.getF(R.string.edit_info), editItem.getF(), typeName);
        editor.setMessage(Tools.getIndexOf(new SpannableString(info), typeName, editItem.getM2()));
        AlertDialog dialog = KeyboardHelper.getBuilder().setView(editor.getView3()).setPositiveButton(DHelper.getF(R.string.yes), this).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null).create();
        editDialog = dialog;
        if (!editAll)
            dialog.setButton(DialogInterface.BUTTON_NEUTRAL, DHelper.getF(R.string.goto1), this);
        KeyboardHelper.handleOnShowListener(dialog, this);
        KeyboardHelper.handleOnDismissListener(dialog, this);
        KeyboardHelper.applyOnEditorAction(dialog, editor.getValueInput());
    }

    /** Starts a fresh edit of a single item (null = the current selection). */
    void handleNumberNameHelper(NumberNameHelper item) {
        selectedItems = null;
        intValue2 = 0;
        intValue3 = 0;
        selectionSource = 0;
        handleNothingSelected(item);
    }

    /** "Goto" button of the single-item dialog. */
    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (which != DialogInterface.BUTTON_NEUTRAL || editAll)
            return;
        NumberNameHelper editedItem = editor.getEditedItem();
        MainService mainService = MainService.instance;
        Long gotoAddress = editorListener2.flag ? Long.valueOf(editedItem.longValue) : null;
        mainService.handleEndsWith(gotoAddress, editedItem.getF(), Tools.getN1(R.string.from_item) + ": (" + editedItem + ')');
    }

    /** Toolbar click starts the edit; dialog "Yes" (and the fill buttons) apply it. */
    @Override
    public void onClick(View v) {
        if (v == null || (v.getTag() instanceof ToolsClickListener)) {
            handleNumberNameHelper(null);
            return;
        }
        try {
            if (!editAll) {
                applySingleEdit();
                return;
            }
            if (fillValueFromSelection(v))
                return;
            try {
                applyEditToAll();
            } catch (Throwable ignored) {
                // Failures outside the per-item loop are swallowed, as in the original build.
            }
        } catch (NumberFormatException e) {
            ErrorClickListener.handleError(e, editor.getValueInput());
        } catch (Throwable e) {
            WriteHelper.getL("Exception in EditorListener", e);
        }
    }

    private void applySingleEdit() {
        String valueText = ErrorClickListener.getCharAt(editor.getValueText());
        BusyDialogHelper3 xorQuery = BusyDialogFailClickListener.getNumberOutOf(valueText, false);
        int xorOffset = xorQuery != null ? xorQuery.intValue : 0;
        if (xorQuery != null)
            valueText = xorQuery.text;
        NumberNameHelper4 editedItem = editor.buildSavedItem();
        editedItem.handleX(valueText);
        editedItem.handleB(xorOffset);
        boolean addToSavedList = editor.shouldSaveToList();
        if (addToSavedList || editingSavedItem)
            MainService.instance.savedListAdapter5.putItem(editedItem);
        Tools.handleClass(editDialog);
        recordEditInScript(true, addToSavedList, valueText);
        MainService.instance.runE02();
    }

    /**
     * Applies the dialog to every selected item: a hex/UTF byte string or UTF-16 text is spread over consecutive
     * addresses, ';'-separated values are cycled over the items, otherwise one value (plus step) is written.
     */
    private void applyEditToAll() {
        String rawInput = ErrorClickListener.getCharAt(editor.getValueText());
        BusyDialogHelper3 xorQuery = BusyDialogFailClickListener.getNumberOutOf(rawInput, false);
        int xorOffset = xorQuery != null ? xorQuery.intValue : 0;
        String valueText = xorQuery != null ? xorQuery.text : rawInput;
        boolean addToSavedList = editor.shouldSaveToList();
        String stepText = ErrorClickListener.getCharAt(editor.getStepText());
        int count = selectedItems.size();
        boolean changeValue = editor.isChangeValue();
        int itemType = editor.getEditedItem().intValue;
        byte[] bytes = null;
        char[] chars = null;
        String[] parts = null;
        if (itemType == 1 && TextHelper.isCharAt(valueText)) {
            bytes = TextHelper.getSubstring(valueText);
        } else if ((itemType & 6) != 0 && TextHelper.isCharAt(valueText) && valueText.charAt(0) == ';') {
            chars = valueText.substring(1).toCharArray();
        } else if (valueText.indexOf(';') != -1) {
            String[] split = valueText.split(";");
            if (split.length != 0)
                parts = split;
        }
        SavedListAdapter savedList = MainService.instance.savedListAdapter5;
        TextHelperToHex[] parsedParts = parts == null ? null : new TextHelperToHex[parts.length];
        TextHelperToHex parsedValue = null;
        NumberNameHelper3 step = null;
        long lastAddress = 0;
        int position = 0;
        int stepCount = 0;
        for (int index = 0; index < count; index++) {
            NumberNameHelper item = (NumberNameHelper) selectedItems.get(index);
            try {
                NumberNameHelper4 savedEntry = MainService.instance.savedListAdapter5.findByAddress(item.longValue);
                boolean inSavedList = savedEntry != null && savedEntry.getQ() == item.getQ();
                NumberNameHelper4 edited = editor.buildSavedItem(item);
                if (changeValue) {
                    if (bytes != null) {
                        // Restart the byte string at every address gap.
                        int next = lastAddress + 1 != item.longValue ? 0 : position;
                        if (next < bytes.length) {
                            position = next + 1;
                            edited.longValue2 = ((long) bytes[next]) & 255;
                        } else {
                            position = next;
                            edited.longValue2 = 0;
                        }
                        lastAddress = item.longValue;
                    } else if (chars != null) {
                        boolean isWord = item.intValue == 2;
                        int next = lastAddress + (isWord ? 2 : 4) != item.longValue ? 0 : position;
                        long lowChar;
                        if (next < chars.length) {
                            lowChar = ((long) chars[next]) & 65535;
                            next++;
                        } else {
                            lowChar = 0;
                        }
                        edited.longValue2 = lowChar;
                        if (!isWord) {
                            long highChar;
                            if (next < chars.length) {
                                highChar = (((long) chars[next]) & 65535) << 16;
                                next++;
                            } else {
                                highChar = 0;
                            }
                            edited.longValue2 = highChar | lowChar;
                        }
                        position = next;
                        lastAddress = item.longValue;
                    } else {
                        if (parts != null) {
                            position = index % parts.length;
                            valueText = parts[position];
                            parsedValue = parsedParts[position];
                            if (parsedValue == null) {
                                parsedValue = NumberNameHelper.getMessage2(null, valueText, edited.intValue, R.string.number_name, item.longValue);
                                parsedParts[position] = parsedValue;
                            }
                        } else if (parsedValue == null) {
                            parsedValue = NumberNameHelper.getMessage2(null, valueText, edited.intValue, R.string.number_name, item.longValue);
                        }
                        stepCount++;
                        step = edited.getNumberName3(step, parsedValue, valueText, item.longValue, stepText, stepCount);
                    }
                    edited.handleB(xorOffset);
                }
                if (addToSavedList || inSavedList)
                    savedList.putItem(edited, (byte) 0, false);
            } catch (NumberFormatException e) {
                ErrorClickListener.handleError(e, editor.getValueInput());
                return;
            } catch (Throwable e) {
                WriteHelper.getL("Exception in EditorListener", e);
                return;
            }
        }
        savedList.notifyDataSetChanged();
        MainService.instance.runE02();
        Tools.handleClass(editDialog);
        if (BusyDialogFailClickListener.text != null && selectionSource == SOURCE_SEARCH_RESULTS && (bytes != null || chars != null))
            BusyDialogFailClickListener.text = rawInput;
        recordEditInScript(false, addToSavedList, rawInput);
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        try {
            editor.getView4();
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void onItemClick(AdapterView parent, View view, int position, long id) {
        Object clickedItem = parent.getItemAtPosition(position);
        if (clickedItem instanceof HelperV0) {
            HelperV0 boundary = (HelperV0) clickedItem;
            MainService.instance.handleEndsWith(Long.valueOf(boundary.getLongValue2()), boundary.getA(), Tools.getN1(R.string.from_boundary));
            return;
        }
        if (!(clickedItem instanceof NumberNameHelper))
            return;
        NumberNameHelper item = (NumberNameHelper) clickedItem;
        // Memory editor rows: ask for a type unless the option allows editing an item that already has exactly one type.
        if (parent.getId() != R.id.mem_listview || ((Config.intValue2 & 1024) != 0 && Integer.bitCount(item.intValue) == 1))
            handleNumberNameHelper(item);
        else
            new CancelClickListener2(NumberNameHelper.getDeclaredFieldHelper2(127, item.longValue), "0", DHelper.getF(R.string.type_change_request), new EditorListenerClickListener3_2(this, item));
    }

    @Override
    public void onShow(DialogInterface dialog) {
        Tools.isRequestFocus(dialog, -1, null, this, editor.getValueInput());
    }

    /** Type chosen for the memory-editor selection: stores it and reopens the edit flow. */
    static class EditorListenerClickListener_2 implements DialogInterface.OnClickListener {

        final EditorListenerTypeChangeClickListener editorListener$b2;

        EditorListenerClickListener_2(EditorListenerTypeChangeClickListener typeChangeListener) {
            editorListener$b2 = typeChangeListener;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            EditorListenerTypeChangeClickListener session = editorListener$b2;
            session.intValue2 = which;
            session.handleNothingSelected(null);
        }
    }

    /** Type chosen among the mixed-type selection: stores it as the filter type and reopens the edit flow. */
    static class EditorListenerClickListener2_2 implements DialogInterface.OnClickListener {

        final EditorListenerTypeChangeClickListener editorListener$b2;

        EditorListenerClickListener2_2(EditorListenerTypeChangeClickListener typeChangeListener) {
            editorListener$b2 = typeChangeListener;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            EditorListenerTypeChangeClickListener session = editorListener$b2;
            session.intValue3 = which;
            session.handleNothingSelected(null);
        }
    }

    /** Type chosen for a clicked memory-editor item: applies it to the item and opens its edit dialog. */
    static class EditorListenerClickListener3_2 implements DialogInterface.OnClickListener {

        final NumberNameHelper cVar2;

        final EditorListenerTypeChangeClickListener editorListener$b2;

        EditorListenerClickListener3_2(EditorListenerTypeChangeClickListener typeChangeListener, NumberNameHelper item) {
            editorListener$b2 = typeChangeListener;
            cVar2 = item;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            NumberNameHelper item = cVar2;
            item.intValue = which;
            editorListener$b2.handleNumberNameHelper(item);
        }
    }

    /** Marker type of the synthetic-accessor constructor parameter of EditorListenerTypeChangeClickListener (always null). */
    static abstract class EditorListenerHelper_2 {
    }

    /**
     * Value editor form (layout service_editor): new value, name, increment step, "add instead of replace",
     * fill buttons and freeze options. Typing into the name ticks "save as".
     */
    public static class ValueEditorForm implements TextWatcher, View.OnClickListener, View.OnLongClickListener {
        private static volatile boolean extendedShown = false;
        private final View[] modeViews;
        private final int[][] visibilityByMode;
        private final NumberNameHelper editedItem;
        private final int mode;
        private String examplesText;

        private final View rootView;
        private final TextView messageView;
        private final View nameRow;
        private final CheckBox saveAsCheckBox;
        private final View nameText;
        final EditText nameInput;
        private final TextView typeHintView;
        private final EditText valueInput;
        private final View stepRow;
        private final EditText stepInput;
        private final View fillRow;
        private final View fillValuesButton;
        private final View fillUtf8Button;
        private final View fillUtf16Button;
        private final View fillHexButton;
        private final View fillHexUtf8Button;
        private final View fillHexUtf16Button;
        private final View fillHexUtf8Utf16Button;
        final CheckBox addNotReplaceCheckBox;
        final CheckBox changeValueCheckBox;
        final CheckBox freezeCheckBox;
        private final SystemSpinner freezeTypeSpinner;
        final View freezeRangeRow;
        private final EditText freezeFromInput;
        private final EditText freezeToInput;
        private final Button moreButton;

        public ValueEditorForm(int mode, NumberNameHelper item) {
            this.mode = mode;
            editedItem = item.getNumberNameHelper();
            View root = TabIndicatorHoloInflater.getInflate(R.layout.service_editor, null);
            rootView = root;
            messageView = (TextView) root.findViewById(R.id.message);
            nameRow = root.findViewById(R.id.name_row);
            saveAsCheckBox = (CheckBox) root.findViewById(R.id.save_as);
            nameText = root.findViewById(R.id.name_text);
            nameInput = (EditText) root.findViewById(R.id.name);
            nameInput.setDataType(3);
            typeHintView = (TextView) root.findViewById(R.id.type_hint);
            valueInput = (EditText) root.findViewById(R.id.number);
            valueInput.setDataType(1);
            root.findViewById(R.id.number_converter).setTag(new Object[]{valueInput, Integer.valueOf(item.intValue)});
            stepRow = root.findViewById(R.id.edit_step_row);
            stepInput = (EditText) root.findViewById(R.id.edit_step);
            stepInput.setDataType(1);
            root.findViewById(R.id.step_converter).setTag(stepInput);
            View stepLabel = root.findViewById(R.id.edit_step_label);
            Tools.handleIcInformationWhite(stepLabel);
            stepLabel.setOnClickListener(this);
            addNotReplaceCheckBox = (CheckBox) root.findViewById(R.id.add_not_replace);
            Tools.handleIcInformationWhite(addNotReplaceCheckBox);
            addNotReplaceCheckBox.setOnLongClickListener(this);
            fillRow = root.findViewById(R.id.fill);
            fillValuesButton = root.findViewById(R.id.fill_values);
            fillUtf8Button = root.findViewById(R.id.fill_utf8);
            fillUtf16Button = root.findViewById(R.id.fill_utf16le);
            fillHexButton = root.findViewById(R.id.fill_hex);
            fillHexUtf8Button = root.findViewById(R.id.fill_hex_utf8);
            fillHexUtf16Button = root.findViewById(R.id.fill_hex_utf16le);
            fillHexUtf8Utf16Button = root.findViewById(R.id.fill_hex_utf8_utf16le);
            changeValueCheckBox = (CheckBox) root.findViewById(R.id.change_value);
            freezeCheckBox = (CheckBox) root.findViewById(R.id.freeze);
            freezeTypeSpinner = (SystemSpinner) root.findViewById(R.id.freeze_spinner);
            freezeRangeRow = root.findViewById(R.id.freeze_range);
            freezeFromInput = (EditText) root.findViewById(R.id.freeze_from);
            freezeFromInput.setDataType(1);
            root.findViewById(R.id.from_converter).setTag(freezeFromInput);
            freezeToInput = (EditText) root.findViewById(R.id.freeze_to);
            freezeToInput.setDataType(1);
            root.findViewById(R.id.to_converter).setTag(freezeToInput);
            moreButton = (Button) root.findViewById(R.id.ext_btn);
            EditorKeyboardFocusListener keyboardFocusListener = new EditorKeyboardFocusListener(this);
            for (View focusable : root.getFocusables(View.FOCUS_FORWARD)) {
                if (focusable instanceof EditText) {
                    Tools.showMemoryRange(focusable, keyboardFocusListener);
                }
            }
            modeViews = new View[]{nameRow, saveAsCheckBox, nameText, stepRow, fillRow, moreButton, changeValueCheckBox};
            // One row per mode, one column per entry of modeViews: 1 = visible, 0 = gone.
            visibilityByMode = new int[][]{
                    {1, 0, 1, 0, 0, 0, 0},
                    {1, 1, 0, 0, 0, 0, 0},
                    {0, 0, 0, 1, 1, 1, 1},
                    {1, 1, 0, 0, 0, 0, 0}};
            if (mode < 0 || mode >= visibilityByMode.length) {
                throw new IllegalArgumentException("Type must be between: 0 and " + (visibilityByMode.length - 1) + " but got: " + mode);
            }
            applyModeVisibility(mode);
            examplesText = DHelper.getF(R.string.edit_examples);
            TextView valueLabel = (TextView) rootView.findViewById(R.id.value);
            if (mode == 2) {
                Tools.handleIcInformationWhite(valueLabel);
                valueLabel.setOnClickListener(this);
                examplesText = DHelper.getF(R.string.edit_all_examples);
                setExtendedShown(extendedShown);
            } else if (mode == 1) {
                Tools.handleIcInformationWhite(valueLabel);
                valueLabel.setOnClickListener(this);
            }
            moreButton.setOnClickListener(this);
            valueLabel.setText(Tools.getO1(valueLabel.getText().toString()) + ':');
            initValueControls();
            nameInput.addTextChangedListener(this);
        }

        /** Fills the value/freeze controls from the edited item and wires their listeners. */
        private void initValueControls() {
            typeHintView.setText(NumberNameHelper.getTypeEditLimit(editedItem.intValue));
            valueInput.setText(editedItem.getJ2());
            stepInput.setText("0");
            changeValueCheckBox.setChecked(true);
            EditorValueChangeWatcher changeValueTicker = new EditorValueChangeWatcher(this);
            valueInput.addTextChangedListener(changeValueTicker);
            stepInput.addTextChangedListener(changeValueTicker);
            addNotReplaceCheckBox.setOnCheckedChangeListener(new EditorAddModeListener(this));
            freezeCheckBox.setOnCheckedChangeListener(new EditorFreezeListener(this));
            freezeTypeSpinner.setData(NumberNameHelper4.getDeclaredFieldHelper52());
            freezeTypeSpinner.setOnItemSelectedListener(new EditorFreezeTypeListener(this));
            if (!(editedItem instanceof NumberNameHelper4)) {
                freezeCheckBox.setChecked(false);
                freezeTypeSpinner.setSelected(0);
                freezeFromInput.setText("0");
                freezeToInput.setText("0");
                return;
            }
            NumberNameHelper4 savedItem = (NumberNameHelper4) editedItem;
            nameInput.setText(savedItem.getB0());
            freezeCheckBox.setChecked(savedItem.flag);
            freezeTypeSpinner.setSelected(savedItem.byteValue);
            freezeFromInput.setText(savedItem.getTrim2(true));
            freezeToInput.setText(savedItem.getTrim2(false));
        }

        /** Toggles the extended "edit all" form: step row and the fill buttons that suit the value type. */
        private void setExtendedShown(boolean expanded) {
            extendedShown = expanded;
            moreButton.setText(DHelper.getF(expanded ? R.string.less : R.string.more));
            int type = editedItem.intValue;
            boolean byteType = expanded && type == 1;
            stepRow.setVisibility(expanded ? View.VISIBLE : View.GONE);
            fillRow.setVisibility(expanded ? View.VISIBLE : View.GONE);
            fillUtf8Button.setVisibility(byteType ? View.VISIBLE : View.GONE);
            fillUtf16Button.setVisibility((!expanded || (type & 7) == 0) ? View.GONE : View.VISIBLE);
            int hexVisibility = byteType ? View.VISIBLE : View.GONE;
            fillHexButton.setVisibility(hexVisibility);
            fillHexUtf8Button.setVisibility(hexVisibility);
            fillHexUtf16Button.setVisibility(hexVisibility);
            fillHexUtf8Utf16Button.setVisibility(hexVisibility);
        }

        private void applyModeVisibility(int editorMode) {
            int[] visibilities = visibilityByMode[editorMode];
            for (int index = 0; index < visibilities.length; index++) {
                modeViews[index].setVisibility(visibilities[index] == 1 ? View.VISIBLE : View.GONE);
            }
        }

        /** Shows the internal text keyboard when a text value is being typed; returns whether it is shown. */
        boolean updateTextKeyboard() {
            if ((Config.intValue2 & 1) == 0) return false;
            boolean textInput = valueInput.isFocused() && TextHelper.isCharAt2(valueInput.getText().toString());
            InternalKeyboard.handleKeyboard(valueInput, textInput);
            return textInput;
        }

        @Override
        public void afterTextChanged(Editable s) {
            saveAsCheckBox.setChecked(true);
        }

        public String getStepText() {
            if (stepRow.getVisibility() != View.VISIBLE) return "0";
            String step = stepInput.getText().toString().trim();
            ClickEditHelper.handleB(step, 1);
            return step;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        public NumberNameHelper getEditedItem() {
            return editedItem;
        }

        public String getNameText() {
            String name = nameInput.getText().toString().trim();
            ClickEditHelper.handleB(name, 2);
            return name;
        }

        public String getValueText() {
            String value = valueInput.getText().toString().trim();
            ClickEditHelper.handleB(value, 1);
            return value;
        }

        public EditText getValueInput() {
            return valueInput;
        }

        public NumberNameHelper4 buildSavedItem() {
            return buildSavedItem(editedItem);
        }

        /** Builds the saved-list item for {@code item} from the freeze, "add" and name controls. */
        public NumberNameHelper4 buildSavedItem(NumberNameHelper item) {
            NumberNameHelper4 savedItem = new NumberNameHelper4(item);
            savedItem.flag = freezeCheckBox.isChecked();
            savedItem.handleD0(freezeTypeSpinner.getSelected());
            if (savedItem.byteValue == 3) {
                savedItem.handleNumberName(ErrorClickListener.getCharAt(freezeFromInput.getText().toString().trim()), ErrorClickListener.getCharAt(freezeToInput.getText().toString().trim()));
            }
            if (!savedItem.flag && addNotReplaceCheckBox.isChecked()) {
                // "Add to value instead of replace" flag bit of the item type.
                savedItem.intValue |= 1073741824;
            }
            if ((saveAsCheckBox.getVisibility() == View.VISIBLE && saveAsCheckBox.isChecked()) || nameText.getVisibility() == View.VISIBLE) {
                String name = getNameText();
                if (!savedItem.getB0().equals(name)) {
                    savedItem.text = name;
                }
            }
            return savedItem;
        }

        public View getView2() {
            return rootView;
        }

        public View getView3() {
            return InternalKeyboard.getView2(getView4());
        }

        public View getView4() {
            return Tools.getParent3(getView2());
        }

        public void markSaveAs() {
            saveAsCheckBox.setChecked(true);
        }

        /** Whether the edited value must be stored in the saved list (frozen or saved under a name). */
        public boolean shouldSaveToList() {
            if (freezeCheckBox.isChecked()) return true;
            if (nameRow.getVisibility() != View.VISIBLE) return false;
            return (saveAsCheckBox.getVisibility() == View.VISIBLE && saveAsCheckBox.isChecked()) || nameText.getVisibility() == View.VISIBLE;
        }

        public boolean isChangeValue() {
            return changeValueCheckBox.isChecked();
        }

        @Override
        public void onClick(View v) {
            if (v == null) return;
            int id = v.getId();
            if (id == R.id.edit_step_label) {
                SettingsListAdapter.showHelpTopic(R.string.help_fill);
            } else if (id == R.id.ext_btn) {
                if (mode == 2) {
                    setExtendedShown(!extendedShown);
                }
                valueInput.requestFocus();
            } else if (id == R.id.value) {
                SearchForm.showExamplesDialog(examplesText);
            }
        }

        @Override
        public boolean onLongClick(View v) {
            if (v == null || v.getId() != R.id.add_not_replace) return false;
            SettingsListAdapter.showHelpTopic(R.string.help_add_to_value);
            return true;
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            saveAsCheckBox.setChecked(true);
        }

        public void setFillListener(View.OnClickListener fillListener) {
            fillValuesButton.setOnClickListener(fillListener);
            fillUtf8Button.setOnClickListener(fillListener);
            fillUtf16Button.setOnClickListener(fillListener);
            fillHexButton.setOnClickListener(fillListener);
            fillHexUtf8Button.setOnClickListener(fillListener);
            fillHexUtf16Button.setOnClickListener(fillListener);
            fillHexUtf8Utf16Button.setOnClickListener(fillListener);
        }

        public void setMessage(CharSequence message) {
            messageView.setText(message);
        }

        public void setValueText(String value) {
            valueInput.setText(value.trim());
        }

        /** Editor "add instead of replace" box: excludes freezing and marks the value as changed. */
        static class EditorAddModeListener implements CompoundButton.OnCheckedChangeListener {

            final ValueEditorForm l0Var2;

            EditorAddModeListener(ValueEditorForm editor) {
                this.l0Var2 = editor;
            }

            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    l0Var2.freezeCheckBox.setChecked(false);
                }
                l0Var2.changeValueCheckBox.setChecked(true);
            }
        }

        /** Editor "freeze" box: freezing excludes "add instead of replace". */
        static class EditorFreezeListener implements CompoundButton.OnCheckedChangeListener {

            final ValueEditorForm l0Var2;

            EditorFreezeListener(ValueEditorForm editor) {
                this.l0Var2 = editor;
            }

            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    l0Var2.addNotReplaceCheckBox.setChecked(false);
                }
            }
        }

        /** Editing the value or step ticks "change value" and refreshes the internal text keyboard. */
        static class EditorValueChangeWatcher implements TextWatcher {

            final ValueEditorForm l0Var2;

            EditorValueChangeWatcher(ValueEditorForm editor) {
                this.l0Var2 = editor;
            }

            private void markValueChanged() {
                l0Var2.changeValueCheckBox.setChecked(true);
                l0Var2.updateTextKeyboard();
            }

            @Override
            public void afterTextChanged(Editable s) {
                markValueChanged();
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                markValueChanged();
            }
        }

        /** Editor inputs use the system keyboard for text values and for the name field, the internal one otherwise. */
        static class EditorKeyboardFocusListener extends InternalKeyboardFocusChangeListener2 {

            final ValueEditorForm l0Var2;

            EditorKeyboardFocusListener(ValueEditorForm editor) {
                this.l0Var2 = editor;
            }

            @Override
            protected boolean isView(View view, boolean hasFocus) {
                return l0Var2.updateTextKeyboard() || view == l0Var2.nameInput;
            }
        }

        /** Freeze-type spinner of the editor: the from/to range row is shown only for the "in range" freeze type (3). */
        static class EditorFreezeTypeListener implements DialogInterface.OnClickListener {

            final ValueEditorForm l0Var2;

            EditorFreezeTypeListener(ValueEditorForm editor) {
                this.l0Var2 = editor;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                l0Var2.freezeRangeRow.setVisibility(which == 3 ? View.VISIBLE : View.GONE);
            }
        }

    }

}

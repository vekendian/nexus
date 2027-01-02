package org.vekendian.nexus.ui.listener;

import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.util.Locale;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.InOut;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LangCodeHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.edit.EditText;
import org.vekendian.nexus.ui.view.InternalKeyboard;
import org.vekendian.nexus.ui.view.MemoryRange;
import org.vekendian.nexus.ui.view.SystemSpinner;
import org.vekendian.nexus.ui.view.SystemSpinnerType;
import org.vekendian.nexus.util.Tools;


/**
 * Search dialog form (layout service_searcher) shared by the value, fuzzy, refine, address-mask and pointer
 * searches; the mode selects which rows are visible and how the value input is interpreted.
 */
public class SearchForm implements DialogInterface.OnClickListener, TextWatcher, View.OnFocusChangeListener, CompoundButton.OnCheckedChangeListener, View.OnClickListener, Runnable {
    /** Search sign "equal", the only sign allowed for text and hacking-mode searches. */
    private static final int SIGN_EQUAL = 536870912;

    public static final int[] MEMORY_RANGE_TYPE_BY_MODE = new int[5];
    public static volatile boolean fuzzyExpanded = false;
    private final Button moreButton;
    private final Button cancelButton;
    private final View[] modeViews;
    private final int[][] visibilityByMode;
    private final int initialType;
    private final int mode;
    private String examplesText;

    private final View rootView;
    private final TextView messageView;
    private final SystemSpinner signSpinner;
    private final TextView typeHintView;
    private final EditText valueInput;
    private final View numberConverter;
    private final View valueRow;
    private final View maskRow;
    private final EditText maskInput;
    private final TextView maskView;
    private final View offsetRow;
    private final EditText offsetInput;
    private final CheckBox hexCheckBox;
    private final View typeRow;
    private final SystemSpinnerType typeSpinner;
    private final View hackingModeRow;
    private final CheckBox hackingModeCheckBox;
    private final CheckBox orderedCheckBox;
    private final Button hex1Button;
    private final Button hex2Button;
    private final Button groupSizeButton;
    private final View fuzzyRow;
    final MemoryRange memoryRange2;
    final EditText limitInput;

    public volatile boolean focusValueInput = true;
    private boolean textKeyboardShown = false;
    private char hintPrefix = 0;
    private int hintType = 0;

    public SearchForm(int mode, int types) {
        this.mode = mode;
        initialType = types;
        View root = TabIndicatorHoloInflater.getInflate(R.layout.service_searcher, null);
        rootView = root;
        messageView = (TextView) root.findViewById(R.id.message);
        signSpinner = (SystemSpinner) root.findViewById(R.id.sign_spinner);
        signSpinner.setOnItemSelectedListener(this);
        typeHintView = (TextView) root.findViewById(R.id.type_hint);
        valueInput = (EditText) root.findViewById(R.id.number);
        valueInput.setDataType(1);
        numberConverter = root.findViewById(R.id.number_converter);
        valueRow = root.findViewById(R.id.value_row);
        maskRow = root.findViewById(R.id.edit_mask_row);
        maskInput = (EditText) root.findViewById(R.id.edit_mask);
        maskView = (TextView) root.findViewById(R.id.mask_view);
        ResultantMaskWatcher maskWatcher = new ResultantMaskWatcher(this);
        maskInput.addTextChangedListener(maskWatcher);
        offsetRow = root.findViewById(R.id.offset_row);
        offsetInput = (EditText) root.findViewById(R.id.offset);
        hexCheckBox = (CheckBox) root.findViewById(R.id.hex);
        typeRow = root.findViewById(R.id.type_row);
        typeSpinner = (SystemSpinnerType) root.findViewById(R.id.type);
        numberConverter.setTag(new Object[]{valueInput, typeSpinner});
        typeSpinner.setOnItemSelectedListener(this);
        hackingModeRow = root.findViewById(R.id.mode_hacking_row);
        hackingModeCheckBox = (CheckBox) root.findViewById(R.id.mode_hacking);
        hackingModeCheckBox.setOnCheckedChangeListener(this);
        orderedCheckBox = (CheckBox) root.findViewById(R.id.ordered);
        orderedCheckBox.setOnCheckedChangeListener(this);
        hex1Button = (Button) root.findViewById(R.id.hex1);
        hex1Button.setOnClickListener(this);
        hex2Button = (Button) root.findViewById(R.id.hex2);
        hex2Button.setOnClickListener(this);
        groupSizeButton = (Button) root.findViewById(R.id.min_group_size);
        groupSizeButton.setTag(2);
        groupSizeButton.setOnClickListener(this);
        fuzzyRow = root.findViewById(R.id.fuzzy_row);
        limitInput = (EditText) root.findViewById(R.id.limit);
        limitInput.setDataType(1);
        memoryRange2 = (MemoryRange) root.findViewById(R.id.memory_range);
        memoryRange2.showMemoryRange();
        moreButton = (Button) root.findViewById(R.id.ext_btn);
        cancelButton = (Button) root.findViewById(R.id.cancel);
        for (View focusable : root.getFocusables(View.FOCUS_FORWARD)) {
            if (focusable instanceof EditText) {
                Tools.showMemoryRange(focusable, this);
            }
        }
        memoryRange2.setType(MEMORY_RANGE_TYPE_BY_MODE[mode]);
        memoryRange2.setTypeChangeListener(this);
        modeViews = new View[]{signSpinner, valueRow, typeRow, hackingModeRow, fuzzyRow, moreButton, cancelButton, maskRow, typeHintView, numberConverter, offsetRow};
        // One row per mode, one column per entry of modeViews: 1 = visible, 0 = gone.
        visibilityByMode = new int[][]{
                {1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 0},
                {0, 0, 1, 0, 0, 0, 0, 0, 1, 1, 0},
                {0, 1, 1, 0, 1, 1, 1, 0, 1, 1, 0},
                {1, 1, 1, 0, 0, 0, 0, 1, 0, 0, 0},
                {0, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1}};
        if (mode < 0 || mode >= visibilityByMode.length) {
            throw new IllegalArgumentException("Type must be between: 0 and " + (visibilityByMode.length - 1) + " but got: " + mode);
        }
        applyModeVisibility(mode);
        examplesText = DHelper.getF(R.string.examples_search);
        TextView valueLabel = (TextView) rootView.findViewById(R.id.value);
        if (mode == 2) {
            valueLabel.setText(R.string.difference);
            ((TextView) rootView.findViewById(R.id.fuzzy_text)).setText(DHelper.getG("N - __new_value__; O - __old_value__; D - __difference__;"));
            Tools.handleIcInformationWhite(valueLabel);
            valueLabel.setOnClickListener(this);
            examplesText = DHelper.getF(R.string.diff_examples);
            setFuzzyExpanded(fuzzyExpanded);
        } else if (mode == 0) {
            Tools.handleIcInformationWhite(valueLabel);
            valueLabel.setOnClickListener(this);
        } else if (mode == 3) {
            Tools.handleIcInformationWhite(valueLabel);
            valueLabel.setOnClickListener(this);
            valueLabel.setText(R.string.address);
            examplesText = DHelper.getF(R.string.mask_examples);
            valueInput.addTextChangedListener(maskWatcher);
            updateResultantMask();
        } else if (mode == 4) {
            valueLabel.setText(R.string.address);
            TextView offsetLabel = (TextView) rootView.findViewById(R.id.offset_text);
            Tools.handleIcInformationWhite(offsetLabel);
            offsetLabel.setOnClickListener(this);
        }
        moreButton.setOnClickListener(this);
        String label = Tools.getO1(valueLabel.getText().toString());
        valueLabel.setText(signSpinner.getVisibility() != View.VISIBLE ? label + ':' : label);
        initTypeSpinner();
    }

    private void applyModeVisibility(int searchMode) {
        int[] visibilities = visibilityByMode[searchMode];
        for (int index = 0; index < visibilities.length; index++) {
            modeViews[index].setVisibility(visibilities[index] == 1 ? View.VISIBLE : View.GONE);
        }
    }

    /** Shows a dialog listing search input examples with a link to the help. */
    public static void showExamplesDialog(String examples) {
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.examples) + ":\n" + examples).setPositiveButton(DHelper.getF(R.string.help), SettingsListAdapter.getHelpClickListener()).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null));
    }

    /**
     * Re-adapts the value-search form to the current input: text/hex searches, inline type suffixes and
     * group searches ("a;b;c::N") each show a different set of controls.
     */
    private void updateForInput(boolean firstCharDeleted) {
        if (mode != 0) return;
        String input = valueInput.getText().toString();
        boolean isText = TextHelper.isCharAt(input);
        boolean hasInlineType = TextHelper.getCharAt2(input) != 0;
        boolean isGroup = !isText && isGroupSearch();
        boolean wantsTextKeyboard = TextHelper.isCharAt2(input);
        boolean showUtf16 = isText && wantsTextKeyboard;
        if ((orderedCheckBox.getTag() != null) != showUtf16) {
            orderedCheckBox.setText(showUtf16 ? "UTF-16LE" : DHelper.getF(R.string.ordered));
            orderedCheckBox.setTag(showUtf16 ? orderedCheckBox : null);
        }
        if ((Config.intValue2 & 1) != 0) {
            boolean showKeyboard = wantsTextKeyboard && valueInput.isFocused();
            if (textKeyboardShown != showKeyboard && (!showKeyboard || !firstCharDeleted)) {
                textKeyboardShown = showKeyboard;
                InternalKeyboard.handleKeyboard(valueInput, showKeyboard);
            }
        }
        updateTypeHint(isText ? input.charAt(0) : (char) 0, typeSpinner.getSelected());
        typeRow.setVisibility((isText || hasInlineType) ? View.GONE : View.VISIBLE);
        signSpinner.setVisibility(isText ? View.GONE : View.VISIBLE);
        DeclaredFieldHelper signChoices = isGroup ? NumberNameHelper.getDeclaredFieldHelper4() : NumberNameHelper.getDeclaredFieldHelper3();
        if (signSpinner.getTag() != signChoices) {
            signSpinner.setTag(signChoices);
            int selected = getSign();
            if (signChoices.get(selected) == null) {
                selected = SIGN_EQUAL;
            }
            signSpinner.setData(signChoices);
            setSign(selected);
        }
        hackingModeCheckBox.setVisibility((isText || hasInlineType || isGroup) ? View.GONE : View.VISIBLE);
        orderedCheckBox.setVisibility((showUtf16 || isGroup) ? View.VISIBLE : View.GONE);
        groupSizeButton.setVisibility((isText || isGroup) ? View.VISIBLE : View.GONE);
        hex1Button.setVisibility(isText ? View.VISIBLE : View.GONE);
        hex2Button.setVisibility(View.GONE);
        if (!isText && !isGroup) return;
        if (hackingModeCheckBox.isChecked()) {
            hackingModeCheckBox.setChecked(false);
        }
        if (isText && getSign() != SIGN_EQUAL) {
            setSign(SIGN_EQUAL);
        }
        if (isGroup) {
            String query = input.trim();
            boolean ordered = query.contains("::");
            int type = getEffectiveType();
            if (type == 0) {
                type = 4;
            }
            int groupSize = BusyDialogFailClickListener.getT(query, type, ordered);
            orderedCheckBox.setChecked(ordered);
            groupSizeButton.setTag(groupSize);
            groupSizeButton.setText((ordered ? "::" : ":") + groupSize);
            return;
        }
        char quoteChar = TextHelper.getCharAt3(input);
        orderedCheckBox.setChecked(quoteChar == ':' || quoteChar == '\'');
        char firstChar = input.charAt(0);
        boolean isHexText = firstChar == 'h' || firstChar == 'H';
        groupSizeButton.setText(isHexText ? "HEX+U8" : "HEX");
        hex1Button.setText((isHexText || firstChar == ';') ? "HEX+U16" : "HEX+U8");
        if (isHexText || firstChar == 'Q' || firstChar == 'q') {
            hex2Button.setVisibility(View.VISIBLE);
        }
        hex2Button.setText(isHexText ? "HEX+U8+U16" : "HEX+U16");
    }

    private void refreshForSelectedType() {
        updateTypeHint(hintPrefix, typeSpinner.getSelected());
        updateForInput(false);
    }

    /** Converts a hex pattern with '?' wildcards into its bit mask: '?' becomes 0, any other digit F. */
    private static String wildcardMask(String pattern) {
        char wildcard = '?';
        StringBuilder mask = new StringBuilder();
        for (int index = 0; index < pattern.length(); index++) {
            mask.append(pattern.charAt(index) == wildcard ? "0" : "F");
        }
        return mask.toString();
    }

    private void initTypeSpinner() {
        updateTypeHint(hintPrefix, initialType);
        signSpinner.setData(mode == 3 ? NumberNameHelper.getDeclaredFieldHelper4() : NumberNameHelper.getDeclaredFieldHelper3());
        setTypeChoices(NumberNameHelper.getKeyAt(initialType, true), initialType);
        valueInput.addTextChangedListener(this);
    }

    /** Value search whose input is a group ("a;b;c") rather than a single value. */
    private boolean isGroupSearch() {
        if (mode != 0) return false;
        String query = valueInput.getText().toString().trim();
        return query.length() >= 1 && query.charAt(0) != '=' && query.indexOf(';') > 0;
    }

    /** Parses a hex address pattern with '?' wildcards into {value &amp; mask, mask}. */
    public static long[] parseMaskedAddress(String pattern, long mask) {
        long value = TextHelper.getR(pattern.replace("?", "0"), 16);
        long effectiveMask = TextHelper.getR(wildcardMask(pattern), 16) & mask;
        return new long[]{value & effectiveMask, effectiveMask};
    }

    /** Toggles the extended fuzzy-search form (difference value and "N = O+D" style buttons). */
    private void setFuzzyExpanded(boolean expanded) {
        fuzzyExpanded = expanded;
        moreButton.setText(DHelper.getF(expanded ? R.string.less : R.string.more));
        valueRow.setVisibility(expanded ? View.VISIBLE : View.GONE);
        typeRow.setVisibility(expanded ? View.VISIBLE : View.GONE);
        rootView.findViewById(R.id.fuzzy_text).setVisibility(expanded ? View.VISIBLE : View.GONE);
        ((TextView) rootView.findViewById(R.id.equal_btn)).setText(expanded ? "N = O+D" : DHelper.getF(R.string.equal));
        ((TextView) rootView.findViewById(R.id.not_equal_btn)).setText(expanded ? "N ≠ O+D" : DHelper.getF(R.string.inequal));
        ((TextView) rootView.findViewById(R.id.larger_btn)).setText(expanded ? "N > O+D" : DHelper.getF(R.string.larger));
        ((TextView) rootView.findViewById(R.id.smaller_btn)).setText(expanded ? "N < O+D" : DHelper.getF(R.string.smaller));
    }

    private void updateTypeHint(char prefix, int type) {
        if (hintType == type && hintPrefix == prefix) return;
        String hint;
        if (mode != 0 || prefix == 0) {
            hint = NumberNameHelper.getTypeEditLimit(type);
        } else {
            hint = Tools.getN1(R.string.examples) + ": " + TextHelper.getText2(valueInput.getText().toString());
        }
        typeHintView.setText(hint);
        hintPrefix = prefix;
        hintType = type;
    }

    public void setOffset(String offset) {
        offsetInput.setText(offset.trim());
    }

    public void setHexOffset(boolean checked) {
        hexCheckBox.setChecked(checked);
    }

    public void setCancelListener(View.OnClickListener listener) {
        cancelButton.setOnClickListener(listener);
    }

    public void setSign(int sign) {
        signSpinner.setSelected(sign);
        if (isHackingMode() && sign != SIGN_EQUAL) {
            hackingModeCheckBox.setChecked(false);
        }
    }

    public void setType(int type) {
        typeSpinner.setSelected(type);
        refreshForSelectedType();
    }

    public void setTypeChoices(DeclaredFieldHelper types, int selectedType) {
        if (mode == 0) {
            String textLabel = DHelper.getF(R.string.text);
            types.put(-100, textLabel + " UTF-8");
            types.put(-200, textLabel + " UTF-16LE");
            types.put(-300, "HEX");
            types.put(-400, "HEX + UTF-8 + UTF-16LE");
            types.put(-500, "ARM (x32)");
            types.put(-600, "Thumb");
            types.put(-700, "ARM (x64)");
        }
        typeSpinner.setData(types);
        setType(selectedType);
    }

    DeclaredFieldHelper initTypeChoices(int type) {
        DeclaredFieldHelper typeChoices = NumberNameHelper.getKeyAt(type, true);
        int lastType = MainService.getE();
        if (lastType == 0 || typeChoices.get(lastType) != null) {
            type = lastType;
        }
        setTypeChoices(typeChoices, type);
        return typeChoices;
    }

    void updateResultantMask() {
        if (mode != 3) return;
        String maskText;
        try {
            maskText = Long.toHexString(getMaskedAddress()[1]).toUpperCase(Locale.US);
        } catch (Throwable unused) {
            maskText = "???";
        }
        maskView.setText(Tools.getN1(R.string.resultant_mask) + ": " + maskText);
    }

    public long getMask() {
        return TextHelper.getR(getMaskText(), 16);
    }

    @Override
    public void afterTextChanged(Editable s) {
    }

    public long getResultLimit() {
        String limitText = limitInput.getText().toString().trim();
        if (limitText.length() <= 0) return 0L;
        String evaluated = ErrorClickListener.getCharAt(limitText);
        try {
            long limit = TextHelper.getR(evaluated, 10);
            ClickEditHelper.handleB(evaluated, 1);
            return limit;
        } catch (NumberFormatException e) {
            limitInput.requestFocus();
            throw e;
        }
    }

    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    public String getMaskText() {
        String mask = maskInput.getText().toString().trim();
        ClickEditHelper.handleB(mask, 1);
        return mask;
    }

    public long getMemoryBound(int bound) {
        return memoryRange2.getText3(bound);
    }

    public String getQuery() {
        if (mode == 2 && !fuzzyExpanded) return "0";
        String query = valueInput.getText().toString().trim();
        ClickEditHelper.handleB(query, 1);
        return query;
    }

    public EditText getValueInput() {
        return valueInput;
    }

    public String getOffsetText() {
        String offset = offsetInput.getText().toString().trim();
        ClickEditHelper.handleB(offset, 1);
        return offset;
    }

    public int getSign() {
        return signSpinner.getSelected();
    }

    public int getEffectiveType() {
        if (mode == 0) {
            String input = valueInput.getText().toString();
            if (TextHelper.isCharAt(input)) {
                return input.charAt(0) == ';' ? 2 : 1;
            }
            int inlineType = TextHelper.getCharAt2(input);
            if (inlineType != 0) {
                return inlineType;
            }
        }
        return typeSpinner.getSelected();
    }

    /** Nexus: direct accessors so callers do not need reflection. */
    public int nexusMode() {
        return this.mode;
    }

    public View nexusRootView() {
        return this.rootView;
    }

    public View getRootView() {
        return rootView;
    }

    public View getDialogViewWithKeyboard() {
        return InternalKeyboard.getView2(getScrollWrappedView());
    }

    public View getScrollWrappedView() {
        return Tools.getParent3(getRootView());
    }

    @Override
    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        int id = buttonView.getId();
        if (id == R.id.mode_hacking) {
            if (isChecked && getSign() != SIGN_EQUAL) {
                setSign(SIGN_EQUAL);
            }
            return;
        }
        if (id != R.id.ordered) return;
        if (mode == 0) {
            String input = valueInput.getText().toString();
            if (TextHelper.isCharAt(input)) {
                switchTextEncoding(input, isChecked);
                return;
            }
        }
        if (!isGroupSearch()) return;
        String query = valueInput.getText().toString();
        if (query.contains("::") == isChecked) return;
        String separator = isChecked ? ":" : "::";
        int start = query.indexOf(separator);
        int end = separator.length() + start;
        if (start == -1) {
            start = query.length();
            end = start;
        }
        valueInput.getText().replace(start, end, isChecked ? "::" : ":");
    }

    /** Rewrites the quote characters of a text search so it matches the "UTF-16LE" check box. */
    private void switchTextEncoding(String input, boolean utf16) {
        char quoteChar = TextHelper.getCharAt3(input);
        if ((quoteChar == ':' || quoteChar == '\'') == utf16) return;
        if (quoteChar != '\'' && quoteChar != '\"') {
            valueInput.getText().replace(0, 1, String.valueOf(quoteChar));
            return;
        }
        char oldQuote = utf16 ? '\'' : '\"';
        String newQuote = String.valueOf(quoteChar);
        Editable editable = valueInput.getText();
        int length = input.length();
        for (int index = 1; index < length; index++) {
            if (input.charAt(index) == oldQuote) {
                editable.replace(index, index + 1, newQuote);
            }
        }
    }

    /** Sign/type spinner selection; the negative type ids are the text/HEX/ARM pseudo types added in handleText2. */
    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (which <= -100) {
            String prefix;
            int type = 2;
            switch (which) {
                case -700:
                    prefix = "~A8 ";
                    type = 4;
                    break;
                case -600:
                    prefix = "~T ";
                    break;
                case -500:
                    prefix = "~A ";
                    break;
                case -400:
                    prefix = "Q";
                    break;
                case -300:
                    prefix = "h";
                    break;
                case -200:
                    prefix = ";";
                    break;
                case -100:
                    prefix = ":";
                    break;
                default:
                    prefix = null;
                    break;
            }
            if (prefix != null) {
                valueInput.getText().insert(0, prefix);
                setType(type);
            }
        }
        refreshForSelectedType();
        if (isHackingMode() && getSign() != SIGN_EQUAL) {
            hackingModeCheckBox.setChecked(false);
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ext_btn:
                if (mode == 2) {
                    setFuzzyExpanded(!fuzzyExpanded);
                }
                if (valueInput.getVisibility() == View.VISIBLE && valueRow.getVisibility() == View.VISIBLE) {
                    valueInput.requestFocus();
                }
                break;
            case R.id.hex1:
            case R.id.hex2:
            case R.id.min_group_size:
                if (isGroupSearch()) {
                    applyGroupSize(v.getTag());
                } else {
                    convertTextInput(v.getId());
                }
                break;
            case R.id.offset_text:
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(DHelper.getF(R.string.offset_help)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
                break;
            case R.id.value:
                showExamplesDialog(examplesText);
                break;
        }
    }

    /** Replaces the ":N" / "::N" group-size suffix of a group search. */
    private void applyGroupSize(Object tag) {
        if (!(tag instanceof Integer)) return;
        int groupSize = (Integer) tag;
        String query = valueInput.getText().toString();
        String separator = query.contains("::") ? "::" : ":";
        int start = query.indexOf(separator);
        int end = query.length();
        if (start == -1) {
            start = end;
        }
        valueInput.getText().replace(start, end, separator + groupSize);
    }

    /** Converts a text search (UTF-8/UTF-16LE/HEX) into the HEX/"Q" mixed form chosen by the pressed button. */
    private void convertTextInput(int buttonId) {
        Editable editable = valueInput.getText();
        String replacement = null;
        int replaceLength = 1;
        try {
            if (editable.length() <= 0) return;
            char firstChar = editable.charAt(0);
            boolean isHex = firstChar == 'h' || firstChar == 'H';
            if (buttonId == R.id.min_group_size && !isHex) {
                TextHelper.getSubstring(editable);
                replacement = "h";
            } else if (buttonId == R.id.hex1 && firstChar == ':') {
                replacement = "Q '" + editable.toString().substring(1).replace("'", "' 27 '") + '\'';
                replaceLength = editable.length();
            } else if (buttonId == R.id.hex1 && firstChar == ';') {
                replacement = "Q \"" + editable.toString().substring(1).replace("\"", "\" 22 \"") + '\"';
                replaceLength = editable.length();
            } else if (!isHex) {
                // Inline every quoted string of a "Q" input as its hex bytes.
                char quote = buttonId == R.id.hex1 ? '\"' : '\'';
                int index = 1;
                int beginIndex = 0;
                while (index < editable.length()) {
                    if (editable.charAt(index) == quote) {
                        if (beginIndex == 0) {
                            beginIndex = index + 1;
                        } else {
                            byte[] bytes = editable.toString().substring(beginIndex, index).getBytes(TextHelper.getCharset(quote == '\"'));
                            String hexText = InOut.getB(bytes, 0, bytes.length).trim();
                            int quoteStart = beginIndex - 1;
                            int quoteEnd = index + 1;
                            editable.replace(quoteStart, quoteEnd, hexText);
                            index += hexText.length() - (quoteEnd - quoteStart);
                            beginIndex = 0;
                        }
                    }
                    index++;
                }
            } else {
                byte[] textBytes = TextHelper.getSubstring(editable.toString());
                LangCodeHelper.getIndexOf(null, 0, textBytes, textBytes.length, buttonId == R.id.min_group_size || buttonId == R.id.hex2, buttonId == R.id.hex1 || buttonId == R.id.hex2, editable);
                replacement = "Q";
            }
            editable.replace(0, replaceLength, replacement);
        } catch (Throwable e) {
            WriteHelper.getG("Failed convert '" + editable + "'", e);
        }
    }

    @Override
    public void onFocusChange(View v, boolean hasFocus) {
        if ((Config.intValue2 & 1) == 0) return;
        InternalKeyboard internalKeyboard = (InternalKeyboard) v.getRootView().findViewById(R.id.keyboard);
        if (internalKeyboard == null) return;
        if (mode == 0 && TextHelper.isCharAt2(valueInput.getText().toString())) {
            InternalKeyboard.handleKeyboard(valueInput, valueInput.isFocused());
            return;
        }
        internalKeyboard.setHideKeyboard(false);
        Tools.handleView4(v);
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        boolean firstCharDeleted = start == 0 && before == 1 && count == 0;
        updateForInput(firstCharDeleted);
    }

    public boolean isHackingMode() {
        return hackingModeCheckBox.isChecked();
    }

    public boolean isHexOffset() {
        return hexCheckBox.isChecked();
    }

    public void focusInitialInput() {
        EditText focusTarget;
        switch (mode) {
            case 1:
                focusTarget = null;
                break;
            case 2:
                focusTarget = fuzzyExpanded ? valueInput : null;
                break;
            case 3:
                focusTarget = focusValueInput ? valueInput : maskInput;
                break;
            case 4:
                focusTarget = focusValueInput ? valueInput : offsetInput;
                break;
            default:
                focusTarget = valueInput;
                break;
        }
        if (focusTarget == null) {
            onFocusChange(rootView, false);
            return;
        }
        focusTarget.requestFocus();
        Tools.handleEditText(focusTarget);
    }

    /** Called by the memory range when its type changes: remembers it per search mode. */
    @Override
    public void run() {
        MEMORY_RANGE_TYPE_BY_MODE[mode] = memoryRange2.getType();
    }

    public long[] getMaskedAddress() {
        return parseMaskedAddress(getQuery(), getMask());
    }

    public void setFocusValueInput(boolean focusValue) {
        focusValueInput = focusValue;
    }

    public void setMask(String mask) {
        maskInput.setText(mask.trim());
    }

    public void setMessage(CharSequence message) {
        messageView.setText(message);
    }

    public void setQuery(String value) {
        valueInput.setText(value.trim());
    }

    /** Refreshes the "resultant mask" line of a {@link Searcher} when the address or mask input changes. */
    static class ResultantMaskWatcher implements TextWatcher {

        final SearchForm searchForm;

        ResultantMaskWatcher(SearchForm searcher) {
            this.searchForm = searcher;
        }

        @Override
        public void afterTextChanged(Editable s) {
            this.searchForm.updateResultantMask();
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            this.searchForm.updateResultantMask();
        }
    }

}

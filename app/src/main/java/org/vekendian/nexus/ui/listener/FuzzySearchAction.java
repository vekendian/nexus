package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.lang.ref.WeakReference;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelperToHex;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


/**
 * "Search unknown value" (fuzzy search) action: starts the fuzzy search over the chosen types, then refines it
 * by comparing current and previous values (equal, not equal, larger, smaller, optionally with a difference).
 */
public class FuzzySearchAction extends ErrorClickListener implements View.OnClickListener {
    private static final int SIGN_EQUAL = 536870912;
    private static final int SIGN_NOT_EQUAL = 268435456;
    private static final int SIGN_SMALLER = 134217728;
    private static final int SIGN_LARGER = 67108864;

    private DeclaredFieldHelper typeChoices;
    private long memoryFrom;
    private long memoryTo;
    private long resultLimit;

    public FuzzySearchAction() {
        super(R.string.search_unknown_value, R.drawable.ic_fuzzy_white_24dp);
        memoryFrom = 0L;
        memoryTo = -1L;
        resultLimit = 0L;
    }

    /**
     * Refines the running fuzzy search by comparing new values with old ones plus {@code difference}
     * (a number or a "a~b" range). Returns true when there were no types to search.
     */
    public static boolean refineFuzzy(byte requestId, String difference, int types, int signFlags, int repeatCount, long memoryFrom, long memoryTo, long limit) {
        int sign = signFlags & 1006632960;
        MainService mainService = MainService.instance;
        int activeTypes = types & 127 & MainService.getD() & 127;
        if (activeTypes == 0) {
            mainService.handleN(requestId);
            return true;
        }
        boolean isRange = difference.indexOf('~') != -1;
        TextHelperToHex parsed = new TextHelperToHex();
        long value;
        long upperValue;
        int effectiveSign;
        int searchTypes;
        if (isRange) {
            if (sign != SIGN_EQUAL && sign != SIGN_NOT_EQUAL) {
                throw new NumberFormatException(Tools.getConfigNumberLocale(DHelper.getF(R.string.does_not_support), DHelper.getF(R.string.help_range_search_title), NumberNameHelper.getDeclaredFieldHelper3().get(sign)));
            }
            BusyDialogHelper2 range = BusyDialogFailClickListener.getRangeBoundsDiff(parsed, difference, activeTypes, sign);
            value = range.longValue;
            upperValue = range.longValue2;
            searchTypes = range.intValue;
            effectiveSign = range.intValue2;
        } else {
            value = NumberNameHelper.getNumberName(parsed, difference, activeTypes);
            upperValue = 0;
            searchTypes = activeTypes & parsed.intValue;
            effectiveSign = sign;
        }
        if (Integer.bitCount(searchTypes) > 1) {
            searchTypes = NumberNameHelper.getG2(searchTypes, value, parsed.flag);
            if (upperValue != 0) {
                searchTypes = NumberNameHelper.getG2(searchTypes, upperValue, parsed.flag);
            }
        }
        if (!mainService.isA1()) {
            throw new NumberFormatException(DHelper.getF(R.string.busy_dialog_fail));
        }
        mainService.handleVersionNumber(requestId);
        mainService.flag15 = false;
        // 8388608 marks a range difference in the type flags.
        mainService.exitHelper.handleFuzzyEqual(requestId, value, upperValue, isRange ? 8388608 | searchTypes : searchTypes, effectiveSign, repeatCount, memoryFrom, memoryTo, limit);
        MainService.handleN0(searchTypes, requestId);
        return false;
    }

    /** UI variant of {@link #isBusyDialogFail6}; also records the call as gg.searchFuzzy(...) when a script is being recorded. */
    public static boolean refineFuzzyAndRecord(String input, int types, int sign, int repeatCount, long memoryFrom, long memoryTo, long limit) {
        String difference = ErrorClickListener.getCharAt(input);
        boolean result = refineFuzzy((byte) 0, difference, types, sign, repeatCount, memoryFrom, memoryTo, limit);
        ScriptRecorder recorder = MainService.instance.c2Var3;
        if (recorder != null) {
            recorder.write("gg.searchFuzzy(");
            Script$Consts.isWrite3(recorder, difference);
            recorder.write(", ");
            Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray3, sign);
            recorder.write(", ");
            Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray2, types);
            recorder.write(", ");
            Script$Consts.isWrite2(recorder, memoryFrom);
            recorder.write(", ");
            Script$Consts.isWrite2(recorder, memoryTo);
            recorder.write(", ");
            recorder.write(Long.toString(limit));
            recorder.write(")\n");
        }
        return result;
    }

    /** Starts a new fuzzy search (snapshot of all values of {@code types}). Returns true when there were no types to search. */
    public static boolean startFuzzy(byte requestId, int types, long memoryFrom, long memoryTo, long limit) {
        int activeTypes = types & 127;
        MainService mainService = MainService.instance;
        if (activeTypes == 0) {
            mainService.handleN(requestId);
            return true;
        }
        if (!mainService.isA1()) {
            throw new NumberFormatException(DHelper.getF(R.string.busy_dialog_fail));
        }
        if (mainService.longValue4 != 0) {
            mainService.handleN(requestId);
        }
        mainService.flag14 = true;
        mainService.exitHelper.handleAbsolutePath(requestId);
        mainService.handleVersionNumber(requestId);
        mainService.flag15 = false;
        mainService.exitHelper.handleSearchUnknownValue(requestId, activeTypes, memoryFrom, memoryTo, limit);
        MainService.handleN0(activeTypes, requestId);
        return false;
    }

    /** UI variant of {@link #isBusyDialogFail2}; also records the call as gg.startFuzzy(...) when a script is being recorded. */
    public static boolean startFuzzyAndRecord(int types, long memoryFrom, long memoryTo, long limit) {
        boolean result = startFuzzy((byte) 0, types, memoryFrom, memoryTo, limit);
        ScriptRecorder recorder = MainService.instance.c2Var3;
        if (recorder != null) {
            recorder.write("\ngg.startFuzzy(");
            Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray2, types);
            recorder.write(", ");
            Script$Consts.isWrite2(recorder, memoryFrom);
            recorder.write(", ");
            Script$Consts.isWrite2(recorder, memoryTo);
            recorder.write(", ");
            recorder.write(Long.toString(limit));
            recorder.write(")\n");
        }
        return result;
    }

    /** Asks how many times the "unchanged" refine should be repeated. */
    private void showRepeatCountDialog() {
        View dialogView = TabIndicatorHoloInflater.getInflate(R.layout.service_fuzzy_equal, null);
        SeekBar countSeekBar = (SeekBar) dialogView.findViewById(R.id.count_fuzzy_equal_seekbar);
        countSeekBar.setOnSeekBarChangeListener(new FuzzyRepeatCountListener(this, (TextView) dialogView.findViewById(R.id.count_fuzzy_equal)));
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.fuzzy_equal)).setMessage(DHelper.getF(R.string.count_fuzzy_equal_run)).setPositiveButton(DHelper.getF(R.string.ok), new FuzzyRepeatConfirmListener(this, countSeekBar)).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).setView(dialogView));
    }

    /** Shows the type dialog that starts a fuzzy search, or the compare dialog when one is already running. */
    private void showSearchDialog() {
        MainService mainService = MainService.instance;
        if (!mainService.exitHelper.isDaemonFail()) return;
        int types = MainService.getD();
        if (mainService.longValue4 == 0) {
            SearchForm startSearcher = new SearchForm(1, types);
            searcher3 = startSearcher;
            typeChoices = startSearcher.initTypeChoices(types);
            searcher3.setMessage(DHelper.getF(R.string.type_request));
            AlertDialog searchDialog = KeyboardHelper.getBuilder().setView(searcher3.getDialogViewWithKeyboard()).setPositiveButton(DHelper.getF(R.string.search), this).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null).create();
            KeyboardHelper.handleOnDismissListener(searchDialog, this);
            KeyboardHelper.handleOnShowListener(searchDialog, this);
            weakReference = new WeakReference(searchDialog);
            KeyboardHelper.getAlertDialog(searchDialog);
            return;
        }
        SearchForm refineSearcher = new SearchForm(2, types);
        searcher3 = refineSearcher;
        typeChoices = refineSearcher.initTypeChoices(types);
        searcher3.setMessage(DHelper.getF(R.string.compare_current_last));
        searcher3.setCancelListener(this);
        View dialogView = searcher3.getDialogViewWithKeyboard();
        ((Button) dialogView.findViewById(R.id.equal_btn)).setOnClickListener(this);
        ((Button) dialogView.findViewById(R.id.not_equal_btn)).setOnClickListener(this);
        ((Button) dialogView.findViewById(R.id.larger_btn)).setOnClickListener(this);
        ((Button) dialogView.findViewById(R.id.smaller_btn)).setOnClickListener(this);
        AlertDialog compareDialog = KeyboardHelper.getBuilder().setView(dialogView).create();
        KeyboardHelper.handleOnDismissListener(compareDialog, this);
        KeyboardHelper.handleOnShowListener(compareDialog, this);
        weakReference = new WeakReference(compareDialog);
        KeyboardHelper.applyOnEditorAction(compareDialog, searcher3.getValueInput());
    }

    @Override
    public void handleDialogInterface(DialogInterface dialogInterface, int types) {
    }

    /** Positive button of the start dialog, or a type picked from the type chooser. */
    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (which == DialogInterface.BUTTON_POSITIVE) {
            onClick(((AlertDialog) dialog).getButton(DialogInterface.BUTTON_POSITIVE));
        } else if (MainService.instance.longValue4 == 0) {
            MainService.intValue2 = which;
            startFuzzyAndRecord(which, memoryFrom, memoryTo, resultLimit);
        }
    }

    @Override
    public void onClick(View v) {
        MainService mainService = MainService.instance;
        if (v == null || (v.getTag() instanceof ToolsClickListener)) {
            new FuzzySearchAction().showSearchDialog();
            return;
        }
        // Dialog buttons are tagged with an Integer: start the fuzzy search when none is running yet.
        if ((v.getTag() instanceof Integer) && mainService.longValue4 == 0) {
            try {
                memoryFrom = searcher3.getMemoryBound(0);
                memoryTo = searcher3.getMemoryBound(1);
                resultLimit = searcher3.getResultLimit();
                Tools.handleWeakReference2(weakReference);
                int types = searcher3.getEffectiveType();
                if (types == 0) {
                    new CancelClickListener2(typeChoices, "0", DHelper.getF(R.string.type_request), this);
                } else {
                    startFuzzyAndRecord(types, memoryFrom, memoryTo, resultLimit);
                }
            } catch (NumberFormatException e) {
                ErrorClickListener.handleError(e, null);
                return;
            }
        }
        int sign;
        switch (v.getId()) {
            case R.id.equal_btn:
                if (SearchForm.fuzzyExpanded || mainService.flag8) {
                    sign = SIGN_EQUAL;
                } else {
                    showRepeatCountDialog();
                    sign = 0;
                }
                break;
            case R.id.larger_btn:
                sign = SIGN_LARGER;
                break;
            case R.id.not_equal_btn:
                sign = SIGN_NOT_EQUAL;
                break;
            case R.id.smaller_btn:
                sign = SIGN_SMALLER;
                break;
            default:
                sign = 0;
                break;
        }
        if (sign != 0) {
            try {
                int types = searcher3.getEffectiveType();
                if (types == 0 || !SearchForm.fuzzyExpanded) {
                    types = MainService.getD() & 127;
                }
                refineFuzzyAndRecord(searcher3.getQuery(), types, sign, 1, searcher3.getMemoryBound(0), searcher3.getMemoryBound(1), searcher3.getResultLimit());
            } catch (NumberFormatException e) {
                ErrorClickListener.handleError(e, searcher3.getValueInput());
                return;
            }
        }
        Tools.handleWeakReference2(weakReference);
        Tools.handleWeakReference(weakReference);
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        MainService.intValue2 = searcher3.getEffectiveType();
        super.onDismiss(dialog);
    }

    /** OK of the fuzzy "unchanged" repeat dialog: refines with "equal, difference 0" the chosen number of times. */
    static class FuzzyRepeatConfirmListener implements DialogInterface.OnClickListener {

        final SeekBar seekBar2;

        final FuzzySearchAction fuzzyAction;

        FuzzyRepeatConfirmListener(FuzzySearchAction owner, SeekBar countSeekBar) {
            this.fuzzyAction = owner;
            this.seekBar2 = countSeekBar;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            SearchForm searcher = fuzzyAction.searcher3;
            try {
                FuzzySearchAction.refineFuzzyAndRecord("0", MainService.getD() & 127, 536870912, seekBar2.getProgress() + 1, searcher.getMemoryBound(0), searcher.getMemoryBound(1), searcher.getResultLimit());
            } catch (NumberFormatException e) {
                ErrorClickListener.handleError(e, fuzzyAction.searcher3.getValueInput());
            }
        }
    }

    /** Shows the repeat count (progress + 1) of the fuzzy "unchanged" repeat dialog. */
    static class FuzzyRepeatCountListener implements SeekBar.OnSeekBarChangeListener {

        final TextView textView2;

        final FuzzySearchAction fuzzyAction;

        FuzzyRepeatCountListener(FuzzySearchAction owner, TextView countView) {
            this.fuzzyAction = owner;
            this.textView2 = countView;
        }

        @Override
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            textView2.setText("" + (progress + 1));
        }

        @Override
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

}

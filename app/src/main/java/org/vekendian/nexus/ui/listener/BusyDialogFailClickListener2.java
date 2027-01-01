package org.vekendian.nexus.ui.listener;

import android.content.DialogInterface;
import android.view.View;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.io.ScriptRecorder;
import org.vekendian.nexus.script.Script$Consts;
import org.vekendian.nexus.service.MainService;


/** "Search by address mask" tool: searches/refines results whose address matches a value under a bit mask (gg.searchAddress). */
public class BusyDialogFailClickListener2 extends ErrorClickListener implements View.OnClickListener {
    public BusyDialogFailClickListener2() {
        super(R.string.help_mask_search_title, R.drawable.ic_mask_white_24dp);
    }

    public static boolean isBusyDialogFail6(byte callerId, String input, long mask, int types, int sign, long memoryFrom, long memoryTo, boolean newSearch, long limit) {
        int searchTypes = types & 127;
        MainService mainService = MainService.instance;
        if (mainService.longValue4 != 0 && !newSearch) {
            searchTypes &= MainService.getD() & 127;
        }
        if (searchTypes == 0) {
            mainService.handleN(callerId);
            return true;
        }
        long[] range = SearchForm.parseMaskedAddress(input, mask);
        int flags = searchTypes | sign;
        if (!mainService.isA1()) {
            throw new NumberFormatException(DHelper.getF(R.string.busy_dialog_fail));
        }
        if (mainService.longValue4 != 0 && newSearch) {
            mainService.handleN(callerId);
        }
        if (mainService.longValue4 == 0) {
            mainService.flag14 = false;
            mainService.exitHelper.handleAbsolutePath(callerId);
        }
        mainService.handleVersionNumber(callerId);
        mainService.flag15 = false;
        mainService.exitHelper.handleAddress(callerId, range[0], range[1], flags, memoryFrom, memoryTo, limit);
        MainService.handleN0(searchTypes, callerId);
        return false;
    }

    public static boolean isWrite2(String input, long mask, int types, int sign, long memoryFrom, long memoryTo, boolean newSearch, long limit) {
        String query = ErrorClickListener.getCharAt(input);
        boolean result = isBusyDialogFail6((byte) 0, query, mask, types, sign, memoryFrom, memoryTo, newSearch, limit);
        ScriptRecorder recorder = MainService.instance.c2Var3;
        if (recorder == null) {
            return result;
        }
        if (newSearch) {
            recorder.write("\ngg.clearResults()\n");
        }
        recorder.write((newSearch || MainService.instance.longValue4 == 0) ? "gg.searchAddress(" : "gg.refineAddress(");
        Script$Consts.isWriter(recorder, query);
        recorder.write(", ");
        Script$Consts.isWrite2(recorder, mask);
        recorder.write(", ");
        Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray2, types);
        recorder.write(", ");
        Script$Consts.isWrite(recorder, recorder.scriptConsts.scriptConstArray4, sign);
        recorder.write(", ");
        Script$Consts.isWrite2(recorder, memoryFrom);
        recorder.write(", ");
        Script$Consts.isWrite2(recorder, memoryTo);
        recorder.write(", ");
        recorder.write(Long.toString(limit));
        recorder.write(")\n");
        return result;
    }

    @Override
    public void handleDialogInterface(DialogInterface dialogInterface, int types) {
        isWrite2(searcher3.getQuery(), searcher3.getMask(), types, searcher3.getSign(), searcher3.getMemoryBound(0), searcher3.getMemoryBound(1), intValue2 == -3, searcher3.getResultLimit());
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        text2 = searcher3.getQuery();
        text3 = searcher3.getMaskText();
        MainService.intValue2 = searcher3.getEffectiveType();
        intValue = searcher3.getSign();
        super.onDismiss(dialog);
    }
}

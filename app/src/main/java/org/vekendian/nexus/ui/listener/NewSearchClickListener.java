package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;

import org.vekendian.nexus.R;

import java.lang.ref.WeakReference;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelperProcessName;


public class NewSearchClickListener extends ErrorClickListener {
    private static String text8 = "0";
    private static boolean flag9 = true;

    public NewSearchClickListener() {
        super(R.string.help_pointer_search_title, R.drawable.ic_pointer_white_24dp);
    }

    private int getK() {
        ToolsHelperProcessName processInfo = MainService.instance.z1_d3;
        return (processInfo == null || !processInfo.flag4) ? 4 : 36;
    }

    @Override
    public void handleDialogInterface(DialogInterface dialogInterface, int types) {
    }

    public void handleNewSearch(String address) {
        if (MainService.instance.exitHelper.isDaemonFail()) {
            MainService mainService = MainService.instance;
            int pointerTypes = getK();
            if (this.searcher3 == null) {
                this.searcher3 = new SearchForm(4, pointerTypes);
            }
            this.searcher3.setFocusValueInput(address == null);
            SearchForm searcher = this.searcher3;
            if (address == null) {
                address = this.text2;
            }
            searcher.setQuery(address);
            this.searcher3.setMessage(DHelper.getF(R.string.mask_request));
            this.searcher3.setOffset(text8);
            this.searcher3.setHexOffset(flag9);
            this.searcher3.setTypeChoices(NumberNameHelper.getKeyAt(pointerTypes, pointerTypes != 4), pointerTypes);
            AlertDialog.Builder builder = KeyboardHelper.getBuilder().setView(this.searcher3.getDialogViewWithKeyboard()).setNegativeButton(DHelper.getF(R.string.cancel), (DialogInterface.OnClickListener) null);
            if (mainService.longValue4 == 0 || (pointerTypes & MainService.getD()) == 0) {
                builder.setPositiveButton(DHelper.getF(R.string.new_search), this);
            } else {
                builder.setPositiveButton(DHelper.getF(R.string.refine), this).setNeutralButton(DHelper.getF(R.string.new_search), this);
            }
            AlertDialog searchDialog = builder.create();
            KeyboardHelper.handleOnDismissListener(searchDialog, this);
            KeyboardHelper.handleOnShowListener(searchDialog, this);
            this.weakReference = new WeakReference(searchDialog);
            KeyboardHelper.applyOnEditorAction(searchDialog, this.searcher3.getValueInput());
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ab  */
    @Override
    public void onClick(DialogInterface dialog, int which) {
        StringBuilder sb;
        boolean newSearch;
        try {
            int radix = 16;
            long address = TextHelper.getR(ErrorClickListener.getCharAt(this.searcher3.getQuery()), 16);
            String offsetText = ErrorClickListener.getCharAt(this.searcher3.getOffsetText());
            if (!this.searcher3.isHexOffset()) {
                radix = 10;
            }
            long offset = TextHelper.getR(offsetText, radix);
            int types = this.searcher3.getEffectiveType();
            String addressText = NumberNameHelper.getG(address, types) + 'h';
            String offsetAddressText = NumberNameHelper.getG(address - offset, types) + 'h';
            if (offset <= 0) {
                if (offset < 0) {
                    sb = new StringBuilder();
                    sb.append(addressText);
                    sb.append('~');
                    sb.append(offsetAddressText);
                }
                String query = addressText;
                long memoryFrom = this.searcher3.getMemoryBound(0);
                long memoryTo = this.searcher3.getMemoryBound(1);
                if (which != -3 || (MainService.getD() & types) == 0) {
                    newSearch = true;
                } else {
                    newSearch = false;
                }
                BusyDialogFailClickListener.isWrite(query, types, false, 536870912, memoryFrom, memoryTo, newSearch, this.searcher3.getResultLimit(), 1048576);
                MainService.instance.handleCurrentTab2(2);
                Tools.handleWeakReference2(this.weakReference);
                Tools.handleWeakReference(this.weakReference);
            }
            sb = new StringBuilder();
            sb.append(offsetAddressText);
            sb.append('~');
            sb.append(addressText);
            addressText = sb.toString();
            String query = addressText;
            long memoryFrom = this.searcher3.getMemoryBound(0);
            long memoryTo = this.searcher3.getMemoryBound(1);
            if (which != -3) {
                newSearch = true;
            } else {
                newSearch = true;
            }
            BusyDialogFailClickListener.isWrite(query, types, false, 536870912, memoryFrom, memoryTo, newSearch, this.searcher3.getResultLimit(), 1048576);
            MainService.instance.handleCurrentTab2(2);
            Tools.handleWeakReference2(this.weakReference);
        } catch (NumberFormatException e) {
            ErrorClickListener.handleError(e, this.searcher3.getValueInput());
            return;
        } catch (Throwable e) {
            WriteHelper.getL("Exception on start search", e);
        }
        Tools.handleWeakReference(this.weakReference);
    }

    @Override
    public void onClick(View v) {
        if (v == null || !(v.getTag() instanceof Integer)) {
            handleNewSearch(null);
        } else {
            onClick(null, ((Integer) v.getTag()).intValue());
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        SearchForm searcher = this.searcher3;
        if (searcher != null) {
            flag9 = searcher.isHexOffset();
            text8 = this.searcher3.getOffsetText();
            this.text2 = this.searcher3.getQuery();
        }
        super.onDismiss(dialog);
    }
}

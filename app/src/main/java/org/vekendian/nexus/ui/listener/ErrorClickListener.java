package org.vekendian.nexus.ui.listener;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.EditText;

import org.vekendian.nexus.R;

import java.lang.ref.WeakReference;
import android.text.Editable;

import org.vekendian.nexus.core.AsmFailedException;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.script.Script;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.view.InternalKeyboardHelper;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsClickListener;


/**
 * Base of the search tools (value, address mask and pointer search): builds the search dialog around a
 * {@link Searcher} panel, asks for the value type when needed and reports input errors. Also hosts the
 * "=expression" one-liner evaluation shared by all numeric inputs.
 */
public abstract class ErrorClickListener extends ToolsClickListener implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnShowListener {

    protected String text2;

    protected int intValue;
    protected String text3;
    protected int intValue2;
    protected SearchForm searcher3;
    protected WeakReference weakReference;

    public ErrorClickListener(int titleRes, int iconRes) {
        super(titleRes, iconRes);
        this.text2 = "";
        this.intValue = 536870912;
        this.text3 = "FFFFFFFFFFFFFFFF";
        this.intValue2 = -1;
        this.weakReference = new WeakReference(null);
    }

    /** Input starting with '=' is evaluated as a Lua expression and replaced by its result; other input is returned as is. */
    public static String getCharAt(String input) {
        if (input == null) {
            return null;
        }
        String trimmed = input.trim();
        if (trimmed.length() <= 0 || input.charAt(0) != '=') {
            return input;
        }
        String script = trimmed.substring(1);
        if (script.indexOf("return") < 0) {
            script = "return " + script;
        }
        try {
            WriteHelper.getD("oneLiner IN: '" + script + "'");
            String result = Script.getCall(script);
            WriteHelper.getD("oneLiner OUT: '" + result + "'");
            return result;
        } catch (Throwable e) {
            WriteHelper.getG("oneLiner ERR:", e);
            NumberFormatException error = new NumberFormatException(e.getMessage());
            error.initCause(e);
            throw error;
        }
    }

    /** Shows an input error; assembler errors with a suggested fix offer to apply it to {@code inputEdit}. */
    public static void handleError(NumberFormatException error, EditText inputEdit) {
        WriteHelper.getS("Error", error);
        AlertDialog.Builder builder = KeyboardHelper.getBuilder()
                .setCustomTitle(Tools.getView2(R.string.error))
                .setMessage(error.getMessage());
        if (inputEdit == null || !(error instanceof AsmFailedException)) {
            builder.setPositiveButton(DHelper.getF(R.string.ok), null);
        } else {
            builder.setPositiveButton(DHelper.getF(R.string.yes), new ErrorClickContainsClickListener_2(inputEdit, (AsmFailedException) error))
                    .setNegativeButton(DHelper.getF(R.string.no), null);
        }
        KeyboardHelper.handleBuilder(builder);
    }

    public abstract void handleDialogInterface(DialogInterface dialogInterface, int types);

    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (org.vekendian.nexus.modules.NexusHost.tryRunParallelSearch(this.searcher3, which)) {
            return;
        }
        if (which == -1 || which == -3) {
            intValue2 = which;
            onClick(null);
            return;
        }
        if (which == -2) {
            return;
        }
        // Any other value is the type chosen in the type request dialog.
        try {
            searcher3.setType(which);
            handleDialogInterface(dialog, which);
            Tools.handleWeakReference2(weakReference);
        } catch (NumberFormatException e) {
            handleError(e, searcher3.getValueInput());
            return;
        } catch (Throwable e) {
            WriteHelper.getL("Exception on start search", e);
        }
        Tools.handleWeakReference(weakReference);
    }

    @Override
    public void onClick(View v) {
        if (v != null && v.getTag() instanceof Integer) {
            intValue2 = (Integer) v.getTag();
        }
        boolean isAddressSearch = this instanceof BusyDialogFailClickListener2;
        if (v == null || !(v.getTag() instanceof ToolsClickListener)) {
            int type = searcher3.getEffectiveType();
            if (type != 0) {
                onClick(null, type);
                return;
            }
            if (isAddressSearch) {
                new CancelClickListener2(NumberNameHelper.getKeyAt(127, true), "0", DHelper.getF(R.string.type_request), this);
                return;
            }
            try {
                String query = getCharAt(searcher3.getQuery());
                // Group, range and XOR queries are not validated against a single type.
                boolean plainNumber = query.indexOf(';') == -1 && query.indexOf('~') == -1 && query.indexOf('X') == -1 && query.indexOf('x') == -1;
                new CancelClickListener2(NumberNameHelper.getKeyAt(127, true), plainNumber ? query : "0", DHelper.getF(R.string.type_request), this);
            } catch (NumberFormatException e) {
                handleError(e, searcher3.getValueInput());
            }
            return;
        }
        if (!MainService.instance.exitHelper.isDaemonFail()) {
            return;
        }
        if (searcher3 == null) {
            searcher3 = new SearchForm(isAddressSearch ? 3 : 0, 127);
        }
        searcher3.setMessage(DHelper.getF(isAddressSearch ? R.string.mask_request : R.string.value_request));
        searcher3.setSign(intValue);
        searcher3.setQuery(text2);
        if (isAddressSearch) {
            searcher3.setMask(text3);
            searcher3.getRootView().setTag(new InternalKeyboardHelper(1));
        }
        searcher3.initTypeChoices(127);
        AlertDialog.Builder builder = KeyboardHelper.getBuilder()
                .setView(searcher3.getDialogViewWithKeyboard())
                .setNegativeButton(DHelper.getF(R.string.cancel), null);
        if (MainService.instance.longValue4 == 0) {
            builder.setPositiveButton(DHelper.getF(R.string.new_search), this);
        } else {
            builder.setPositiveButton(DHelper.getF(R.string.refine), this).setNeutralButton(DHelper.getF(R.string.new_search), this);
        }
        intValue2 = -1;
        AlertDialog searchDialog = builder.create();
        KeyboardHelper.handleOnDismissListener(searchDialog, this);
        KeyboardHelper.handleOnShowListener(searchDialog, this);
        weakReference = new WeakReference(searchDialog);
        KeyboardHelper.applyOnEditorAction(searchDialog, searcher3.getValueInput());
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        SearchForm searcher = searcher3;
        if (searcher != null) {
            searcher.getScrollWrappedView();
        }
    }

    @Override
    public void onShow(DialogInterface dialog) {
        Tools.isButton(dialog, -1, -1, this);
        Tools.isButton(dialog, -3, -3, this);
        SearchForm searcher = searcher3;
        if (searcher != null) {
            try {
                org.vekendian.nexus.modules.NexusHost.installSearchParallel(searcher);
            } catch (Throwable ignored) {
            }
            searcher.focusInitialInput();
        }
    }

    /** "Yes" of an assembler error dialog: replaces the faulty fragment in the input with the suggested correction. */
    static class ErrorClickContainsClickListener_2 implements DialogInterface.OnClickListener {

        final EditText editText2;

        final AsmFailedException asmFailedException;

        ErrorClickContainsClickListener_2(EditText inputEdit, AsmFailedException error) {
            this.editText2 = inputEdit;
            this.asmFailedException = error;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            Editable editable = this.editText2.getText();
            String text = editable.toString();
            String wrongPart = this.asmFailedException.text3;
            if (!text.contains(wrongPart)) {
                return;
            }
            int start = text.indexOf(wrongPart);
            editable.replace(start, start + wrongPart.length(), this.asmFailedException.text2);
        }
    }

}

package org.vekendian.nexus.script;

import android.content.DialogInterface;


import java.util.ArrayList;
import android.app.AlertDialog;
import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.lua.LuaTable;
import org.vekendian.nexus.lua.LuaTable2;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;


final class Script$multiChoice extends Script$ApiFunction implements DialogInterface.OnDismissListener, DialogInterface.OnClickListener, DialogInterface.OnMultiChoiceClickListener {
    volatile boolean[] booleanArray;
    private volatile boolean flag2;

    Script$multiChoice() {
    }

    @Override
    protected int getY2() {
        return 3;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        int index;
        LuaTable items = varargs.getLuaTable9(1);
        LuaTable selection = varargs.getLuaTable10(2, null);
        ArrayList keys = new ArrayList();
        ArrayList labels = new ArrayList();
        ArrayList checked = new ArrayList();
        LuaTable2 iterator = items.getXmS3();
        while (true) {
            boolean isChecked = false;
            if (!iterator.isC()) {
                break;
            }
            LuaValue key = iterator.getLuaValue();
            labels.add(DHelper.getG(iterator.getLuaValue2().getXmB0()));
            if (selection != null && Script.isLuaTable(selection, key, false)) {
                isChecked = true;
            }
            checked.add(Boolean.valueOf(isChecked));
            keys.add(key);
        }
        this.booleanArray = Tools.getBooleanValue(checked);
        this.flag2 = false;
        String messageText = DHelper.getG(varargs.getZ3(3, ""));
        String message = messageText.length() > 0 ? '\n' + messageText : null;
        CharSequence[] labelArray = (CharSequence[]) labels.toArray(new CharSequence[labels.size()]);
        synchronized (this) {
            try {
                LooperHelper.handleRunnable3(new Inner1(this, message, labelArray));
                Script.handleCurrentThread2(this);
            } catch (Throwable e) {
                throw e;
            }
        }
        if (!this.flag2) {
            return LuaValue.LUA_VALUE5;
        }
        LuaTable result = new LuaTable();
        for (index = 0; index < keys.size(); index++) {
            if (this.booleanArray[index]) {
                result.handleXmD2((LuaValue) keys.get(index), LuaValue.LUA_BOOLEAN);
            }
        }
        return result;
    }

    @Override
    String getReplace() {
        return "gg.multiChoice(table items [, table selection = {} [, string message = nil]]) -> table || nil";
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        if (which == -1) {
            this.flag2 = true;
        }
    }

    @Override
    public void onClick(DialogInterface dialog, int which, boolean isChecked) {
        this.booleanArray[which] = isChecked;
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        synchronized (this) {
            try {
                notify();
            } catch (Throwable e) {
                throw e;
            }
        }
        MainService.instance.handleY(false);
    }

    static class Inner1 implements Runnable {

        final String text;

        final CharSequence[] charSequenceArr2;

        final Script$multiChoice script$multiChoice2;

        Inner1(Script$multiChoice script$multiChoice, String title, CharSequence[] items) {
            this.script$multiChoice2 = script$multiChoice;
            this.text = title;
            this.charSequenceArr2 = items;
        }

        @Override
        public void run() {
            AlertDialog dialog = KeyboardHelper.getBuilder2(Tools.getContext3()).setCustomTitle(Tools.getView4(Tools.getN1(R.string.script), this.text)).setPositiveButton(DHelper.getF(R.string.ok), this.script$multiChoice2).setNegativeButton(DHelper.getF(R.string.cancel), this.script$multiChoice2).setMultiChoiceItems(this.charSequenceArr2, this.script$multiChoice2.booleanArray, this.script$multiChoice2).create();
            KeyboardHelper.handleOnDismissListener(dialog, this.script$multiChoice2);
            KeyboardHelper.getAlertDialog(dialog);
            MainService.instance.handleY(true);
        }
    }

}

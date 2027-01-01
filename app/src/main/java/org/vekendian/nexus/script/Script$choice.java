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


final class Script$choice extends Script$ApiFunction implements DialogInterface.OnDismissListener, DialogInterface.OnClickListener {
    private volatile int intValue2 = 0;

    Script$choice() {
    }

    @Override
    protected int getY2() {
        return 3;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        String message;
        LuaTable items = varargs.getLuaTable9(1);
        LuaValue selected = varargs.getLuaValue37(2);
        ArrayList keys = new ArrayList();
        ArrayList labels = new ArrayList();
        LuaTable2 iterator = items.getXmS3();
        int index = 0;
        int selectedIndex = -1;
        while (iterator.isC()) {
            LuaValue key = iterator.getLuaValue();
            LuaValue label = iterator.getLuaValue2();
            if (key.isXmP0(selected)) {
                selectedIndex = index;
            }
            labels.add(DHelper.getG(label.getXmB0()));
            keys.add(key);
            index++;
        }
        String messageText = DHelper.getG(varargs.getZ3(3, ""));
        if (messageText.length() > 0) {
            message = '\n' + messageText;
        } else {
            message = null;
        }
        CharSequence[] labelArray = (CharSequence[]) labels.toArray(new CharSequence[labels.size()]);
        this.intValue2 = -1;
        synchronized (this) {
            try {
                LooperHelper.handleRunnable3(new Inner1(this, message, selected, labelArray, selectedIndex));
                Script.handleCurrentThread2(this);
            } catch (Throwable e) {
                throw e;
            }
        }
        return this.intValue2 < 0 ? LuaValue.LUA_VALUE5 : (Varargs) keys.get(this.intValue2);
    }

    @Override
    String getReplace() {
        return "gg.choice(table items [, string selected = nil [, string message = nil]]) -> string || nil";
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        this.intValue2 = which;
        Tools.handleClass(dialog);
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

        final LuaValue luaValue2;

        final CharSequence[] charSequenceArr2;

        final int intValue;

        final Script$choice script$choice2;

        Inner1(Script$choice script$choice, String title, LuaValue selected, CharSequence[] items, int selectedIndex) {
            this.script$choice2 = script$choice;
            this.text = title;
            this.luaValue2 = selected;
            this.charSequenceArr2 = items;
            this.intValue = selectedIndex;
        }

        @Override
        public void run() {
            AlertDialog.Builder builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView4(Tools.getN1(R.string.script), this.text)).setNegativeButton(DHelper.getF(R.string.cancel), this.script$choice2);
            if (this.luaValue2.isL1()) {
                builder.setItems(this.charSequenceArr2, this.script$choice2);
            } else {
                builder.setSingleChoiceItems(this.charSequenceArr2, this.intValue, this.script$choice2);
            }
            AlertDialog dialog = builder.create();
            KeyboardHelper.handleOnDismissListener(dialog, this.script$choice2);
            KeyboardHelper.getAlertDialog(dialog);
            MainService.instance.handleY(true);
        }
    }

}

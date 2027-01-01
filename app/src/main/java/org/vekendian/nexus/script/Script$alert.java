package org.vekendian.nexus.script;

import android.content.DialogInterface;

import org.vekendian.nexus.R;
import android.app.AlertDialog;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.lua.LuaValue;
import org.vekendian.nexus.lua.Varargs;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;


final class Script$alert extends Script$ApiFunction implements DialogInterface.OnDismissListener, DialogInterface.OnClickListener {
    private volatile int intValue = 0;

    Script$alert() {
    }

    @Override
    protected int getY2() {
        return 4;
    }

    @Override
    public Varargs getNumberName(Varargs varargs) {
        String message = varargs.getE(1);
        String positiveText = varargs.getZ3(2, DHelper.getF(R.string.ok));
        String negativeText = varargs.getZ3(3, null);
        String neutralText = varargs.getZ3(4, null);
        this.intValue = 0;
        synchronized (this) {
            try {
                LooperHelper.handleRunnable3(new Inner1(this, message, positiveText, negativeText, neutralText));
                Script.handleCurrentThread2(this);
            } catch (Throwable e) {
                throw e;
            }
        }
        return LuaValue.getLuaLong(this.intValue);
    }

    @Override
    String getReplace() {
        return "gg.alert(string text [, string positive = 'ok' [, string negative = nil [, string neutral = nil]]]) -> int: 0 = cancel, 1 = positive, 2 = negative, 3 = neutral";
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        this.intValue = -which;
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

        final String text2;

        final String text3;

        final String text4;

        final Script$alert script$alert2;

        Inner1(Script$alert script$alert, String message, String positiveText, String negativeText, String neutralText) {
            this.script$alert2 = script$alert;
            this.text = message;
            this.text2 = positiveText;
            this.text3 = negativeText;
            this.text4 = neutralText;
        }

        @Override
        public void run() {
            AlertDialog.Builder builder = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView3(Tools.getN1(R.string.script))).setMessage(DHelper.getG(this.text)).setPositiveButton(DHelper.getG(this.text2), this.script$alert2);
            String negativeText = this.text3;
            if (negativeText != null) {
                builder.setNegativeButton(DHelper.getG(negativeText), this.script$alert2);
            }
            String neutralText = this.text4;
            if (neutralText != null) {
                builder.setNeutralButton(DHelper.getG(neutralText), this.script$alert2);
            }
            AlertDialog dialog = builder.create();
            KeyboardHelper.handleOnDismissListener(dialog, this.script$alert2);
            KeyboardHelper.getAlertDialog(dialog);
            MainService.instance.handleY(true);
        }
    }

}

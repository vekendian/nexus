package org.vekendian.nexus.lua;

import android.app.AlertDialog;
import android.content.DialogInterface;

import org.vekendian.nexus.R;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.ui.activity.OpenUrlClickListener;
import org.vekendian.nexus.util.Tools;


/** UI-thread task showing the "invalid bytecode header" dialog that asks whether to load the script anyway. */
class ExpectedFoundNoTask implements Runnable {

    final ExpectedFoundHelper2 expectedFoundHelper2;

    final ExpectedFoundHelper aVar2;

    ExpectedFoundNoTask(ExpectedFoundHelper loader, ExpectedFoundHelper2 prompt) {
        aVar2 = loader;
        expectedFoundHelper2 = prompt;
    }

    @Override
    public void run() {
        String message = aVar2.text2 + "\n\n" + Tools.getConfigNumberLocale(DHelper.getF(R.string.invalid_header), expectedFoundHelper2.text);
        AlertDialog.Builder builder = KeyboardHelper.getBuilder2(Tools.getContext2())
                .setMessage(message)
                .setNeutralButton(DHelper.getF(R.string.fix_it), new OpenUrlClickListener("kwws=22jdphjxdugldq1qhw2iruxp2wrslf2594440elqdu|0vfulswv0zlwk0fruuxswhg0ru0lqydolg0khdghuv2"));
        ExpectedFoundClickListener_2 loadAnywayListener = new ExpectedFoundClickListener_2(this);
        // Button order is randomized so the user has to actually read the dialog.
        if (Tools.RANDOM.nextBoolean()) {
            builder.setPositiveButton(DHelper.getF(R.string.yes), loadAnywayListener).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null);
        } else {
            builder.setNegativeButton(DHelper.getF(R.string.yes), loadAnywayListener).setPositiveButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null);
        }
        AlertDialog dialog = builder.create();
        KeyboardHelper.handleOnDismissListener(dialog, new ExpectedFoundNotifyDismissListener_2(this));
        KeyboardHelper.getAlertDialog(dialog);
    }

    /** "Yes" button of the invalid-header dialog: clears the error so the script is loaded anyway. */
    static class ExpectedFoundClickListener_2 implements DialogInterface.OnClickListener {

        final ExpectedFoundNoTask expectedFoundNoTask;

        ExpectedFoundClickListener_2(ExpectedFoundNoTask task) {
            expectedFoundNoTask = task;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            expectedFoundNoTask.expectedFoundHelper2.text = null;
        }
    }

    /** Wakes the loader thread waiting on the invalid-header prompt once the dialog is dismissed. */
    static class ExpectedFoundNotifyDismissListener_2 implements DialogInterface.OnDismissListener {

        final ExpectedFoundNoTask expectedFoundNoTask;

        ExpectedFoundNotifyDismissListener_2(ExpectedFoundNoTask task) {
            expectedFoundNoTask = task;
        }

        @Override
        public void onDismiss(DialogInterface dialog) {
            synchronized (expectedFoundNoTask.expectedFoundHelper2) {
                expectedFoundNoTask.expectedFoundHelper2.notify();
            }
        }
    }

}

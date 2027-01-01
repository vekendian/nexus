package com.gameguardian.ui.listener;

import android.content.DialogInterface;

import com.gameguardian.core.ServiceDialogHelper;
import com.gameguardian.core.WriteHelper;



public class ClickListenerP0 implements DialogInterface.OnClickListener {

    private boolean flag;

    private final int intValue;

    public ClickListenerP0(int i) {
        this(i, false);
    }

    public ClickListenerP0(int i, boolean z) {
        this.intValue = i;
        this.flag = z;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        WriteHelper.getD("ExitListener called: " + this.intValue);
        ServiceDialogHelper.intValue = this.flag ? 1 : 0;
        ServiceDialogHelper.runDelete();
    }
}

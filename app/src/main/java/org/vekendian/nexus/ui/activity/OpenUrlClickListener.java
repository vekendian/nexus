package org.vekendian.nexus.ui.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;

import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;



/** Opens an (obfuscated) URL, defaulting to the GG download page, in the browser. */
public class OpenUrlClickListener implements DialogInterface.OnClickListener, View.OnClickListener {

    private final String encodedUrl;

    public OpenUrlClickListener(String encodedUrl) {
        this.encodedUrl = encodedUrl == null ? "https://github.com/vekendian/nexus/releases" : encodedUrl;
    }

    @Override
    public void onClick(DialogInterface dialog, int which) {
        try {
            Tools.getContext2().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(Tools.removeNewLinesChars(this.encodedUrl))));
            KeyboardHelper.runShowing();
        } catch (Throwable e) {
            WriteHelper.getS("Failed call activity", e);
        }
    }

    @Override
    public void onClick(View v) {
        onClick(null, 0);
    }
}

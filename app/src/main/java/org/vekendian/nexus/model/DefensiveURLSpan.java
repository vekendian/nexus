package org.vekendian.nexus.model;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.widget.TextView;

import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;



/** URLSpan whose click never crashes: on failure it logs and retries with an explicit VIEW intent in a new task. */
public class DefensiveURLSpan extends URLSpan {
    public DefensiveURLSpan(String url) {
        super(url);
    }

    public static void makeLinksDefensive(TextView textView) {
        replaceUrlSpans(textView.getText());
    }

    /** Replaces every URLSpan of a SpannableString with a DefensiveURLSpan over the same range. */
    public static void replaceUrlSpans(CharSequence text) {
        if (!(text instanceof SpannableString)) return;
        SpannableString spannable = (SpannableString) text;
        for (URLSpan span : spannable.getSpans(0, spannable.length(), URLSpan.class)) {
            int spanStart = spannable.getSpanStart(span);
            int spanEnd = spannable.getSpanEnd(span);
            spannable.removeSpan(span);
            spannable.setSpan(new DefensiveURLSpan(span.getURL()), spanStart, spanEnd, 0);
        }
    }

    @Override
    public void onClick(View widget) {
        Throwable failure;
        try {
            try {
                super.onClick(widget);
                failure = null;
            } catch (ActivityNotFoundException e) {
                WriteHelper.getS("failed call activity", e);
                return;
            }
        } catch (AndroidRuntimeException e) { // also covers WindowManager.BadTokenException
            failure = e;
        } catch (SecurityException e) {
            failure = e;
        }
        if (failure != null) {
            try {
                WriteHelper.getS("failed onClick on URLSpan: " + getURL(), failure);
                Uri uri = Uri.parse(getURL());
                Context context = widget.getContext();
                Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                intent.putExtra("com.android.browser.application_id", Tools.getC0());
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                try {
                    context.startActivity(intent);
                } catch (Throwable ignored) {
                    WriteHelper.getS("failed2 onClick on URLSpan: " + getURL(), failure);
                }
            } catch (SecurityException e) {
                WriteHelper.getS("failed onClick on URLSpan: " + getURL(), e);
                return;
            }
        }
        KeyboardHelper.runShowing();
    }
}

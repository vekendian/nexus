package org.vekendian.nexus.ui.base;

import android.content.Context;


import java.lang.reflect.Field;

import org.vekendian.nexus.core.WriteHelper;


/** Theme context used inside the Wobian virtual space (WBContext): captures and logs the ContextImpl package info. */
class FixThemeForNameThemeContext extends FixThemeThemeContext {

    private Object mPackageInfo;

    FixThemeForNameThemeContext(Context context) {
        super(context);
        try {
            Context baseContext = getBaseContext();
            Class<?> contextImplClass = Class.forName("android.app.ContextImpl");
            if (contextImplClass.isInstance(baseContext)) {
                Field packageInfoField = contextImplClass.getDeclaredField("mPackageInfo");
                packageInfoField.setAccessible(true);
                mPackageInfo = packageInfoField.get(baseContext);
                WriteHelper.getD("WBContext: " + mPackageInfo);
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }
}

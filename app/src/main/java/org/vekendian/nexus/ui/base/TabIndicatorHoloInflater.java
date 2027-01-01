package org.vekendian.nexus.ui.base;

import android.R;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

import org.xmlpull.v1.XmlPullParser;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;


public class TabIndicatorHoloInflater extends LayoutInflater {

    private static final int[] INT_ARRAY;

    private Context context2;

    private LayoutInflater layoutInflater3;

    static {
        ArrayList themeIds = new ArrayList();
        themeIds.add(0);
        themeIds.add(1);
        themeIds.add(Integer.valueOf(R.style.Theme_DeviceDefault));
        themeIds.add(Integer.valueOf(R.style.Theme_Material));
        themeIds.add(Integer.valueOf(R.style.Theme_Holo));
        themeIds.add(Integer.valueOf(R.style.Theme));
        themeIds.add(Integer.valueOf(R.style.Theme_Black));
        for (Field field : R.class.getFields()) {
            int modifiers = field.getModifiers();
            if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers) && field.getName().startsWith("Theme") && field.getType().equals(Integer.TYPE)) {
                try {
                    themeIds.add(Integer.valueOf(field.getInt(null)));
                } catch (IllegalAccessException | IllegalArgumentException unused) {
                }
            }
        }
        INT_ARRAY = new int[themeIds.size()];
        int size = themeIds.size();
        for (int i = 0; i < size; i++) {
            INT_ARRAY[i] = ((Integer) themeIds.get(i)).intValue();
        }
    }

    public TabIndicatorHoloInflater(LayoutInflater layoutInflater) {
        super(layoutInflater, layoutInflater.getContext());
        this.layoutInflater3 = layoutInflater;
        this.context2 = layoutInflater.getContext();
    }

    private void handleCloneInContext(int themeResId) {
        if (themeResId == 0 || getDeclaredMethod(this.layoutInflater3.getContext()) == themeResId) {
            return;
        }
        this.layoutInflater3 = this.layoutInflater3.cloneInContext(getContext2(themeResId));
    }

    private Context getContext2(int themeResId) {
        return themeResId == 1 ? this.context2 : new ContextThemeWrapper(this.context2, themeResId);
    }

    public static TabIndicatorHoloInflater getFrom() {
        return (TabIndicatorHoloInflater) HelperF.getA(LayoutInflater.from(Tools.getContext2()));
    }

    private int getDeclaredMethod(Context context) {
        if (context == this.context2) {
            return 1;
        }
        if (context instanceof ContextThemeWrapper) {
            try {
                Object themeResId = ContextThemeWrapper.class.getDeclaredMethod("getThemeResId", new Class[0]).invoke(context, new Object[0]);
                if (themeResId instanceof Integer) {
                    return ((Integer) themeResId).intValue();
                }
            } catch (Throwable e) {
                WriteHelper.getL("getThemeResId failed call", e);
            }
        }
        return 0;
    }

    private View inflateTabIndicatorHolo(int resource, XmlPullParser parser, ViewGroup root, boolean attachToRoot) {
        if (this.layoutInflater3 == null) {
            return parser == null ? super.inflate(resource, root, attachToRoot) : super.inflate(parser, root, attachToRoot);
        }
        try {
            return getInflate3(resource, parser, root, attachToRoot);
        } catch (InflateException e) {
            if (!isContains(e, "tab_indicator_holo") && !isContains(e, "tab_selected_holo")) {
                throw e;
            }
            WriteHelper.getL("Try fix", e);
            return getInflate3(org.vekendian.nexus.R.layout.tab_indicator_holo, null, root, attachToRoot);
        }
    }

    public static View getInflate(int resource, ViewGroup root) {
        return getFrom().inflate(resource, root);
    }

    public static View getInflate2(int resource, ViewGroup root, boolean attachToRoot) {
        return getFrom().inflate(resource, root, attachToRoot);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r10v9 */
    private View getInflate3(int resource, XmlPullParser parser, ViewGroup root, boolean attachToRoot) {
        int[] themeIds = INT_ARRAY;
        int themeCount = themeIds.length;
        RuntimeException firstError = null;
        int themeIndex = 0;
        int layoutResId = resource;
        while (themeIndex < themeCount) {
            int themeResId = themeIds[themeIndex];
            LayoutInflater originalInflater = this.layoutInflater3;
            try {
                handleCloneInContext(themeResId);
                return parser == null ? this.layoutInflater3.inflate((int) layoutResId, root, attachToRoot) : this.layoutInflater3.inflate(parser, root, attachToRoot);
            } catch (Exception e) {
                if (firstError == null) {
                    firstError = e instanceof RuntimeException ? (RuntimeException) e : new RuntimeException(e);
                }
                if (!(e instanceof InflateException) && !(e instanceof InvocationTargetException)) {
                    throw firstError;
                }
                WriteHelper.getL("Exception on inflate with theme: " + themeResId, e);
                if (Config.vSpaceReal) {
                    if (getContext().getPackageName().equals(Config.vSpaceHostPackage)) {
                        continue;
                    } else {
                        LayoutInflater currentInflater = this.layoutInflater3;
                        LayoutInflater vSpaceInflater = currentInflater.cloneInContext(Config.wrapForHostPackage(currentInflater.getContext()));
                        this.layoutInflater3 = vSpaceInflater;
                        try {
                            return parser == null ? vSpaceInflater.inflate(layoutResId, root, attachToRoot) : vSpaceInflater.inflate(parser, root, attachToRoot);
                        } catch (InflateException e2) {
                            WriteHelper.getL("Exception on inflate with theme: " + themeResId, e2);
                            this.layoutInflater3 = originalInflater;
                            themeIndex++;
                            layoutResId = layoutResId;
                        }
                    }
                }
                this.layoutInflater3 = originalInflater;
                themeIndex++;
                layoutResId = layoutResId;
            }
        }
        throw firstError;
    }

    private boolean isContains(Throwable th, String text) {
        if (text == null || th == null) {
            return false;
        }
        String message = th.getMessage();
        if (message == null || !message.contains(text)) {
            return isContains(th.getCause(), text);
        }
        return true;
    }

    @Override
    public LayoutInflater cloneInContext(Context newContext) {
        return new TabIndicatorHoloInflater(this.layoutInflater3.cloneInContext(newContext));
    }

    public boolean equals(Object obj) {
        LayoutInflater layoutInflater = this.layoutInflater3;
        return layoutInflater == null ? super.equals(obj) : layoutInflater.equals(obj);
    }

    @Override
    public Context getContext() {
        LayoutInflater layoutInflater = this.layoutInflater3;
        return layoutInflater == null ? super.getContext() : layoutInflater.getContext();
    }

    @Override
    public LayoutInflater.Filter getFilter() {
        LayoutInflater layoutInflater = this.layoutInflater3;
        return layoutInflater == null ? super.getFilter() : layoutInflater.getFilter();
    }

    public int hashCode() {
        LayoutInflater layoutInflater = this.layoutInflater3;
        return layoutInflater == null ? super.hashCode() : layoutInflater.hashCode();
    }

    @Override
    public View inflate(int resource, ViewGroup root) {
        return inflate(resource, root, root != null);
    }

    @Override
    public View inflate(int resource, ViewGroup root, boolean attachToRoot) {
        return inflateTabIndicatorHolo(resource, null, root, attachToRoot);
    }

    @Override
    public View inflate(XmlPullParser parser, ViewGroup root) {
        return inflate(parser, root, root != null);
    }

    @Override
    public View inflate(XmlPullParser parser, ViewGroup root, boolean attachToRoot) {
        return inflateTabIndicatorHolo(0, parser, root, attachToRoot);
    }

    @Override
    public void setFactory(LayoutInflater.Factory factory) {
        LayoutInflater layoutInflater = this.layoutInflater3;
        if (layoutInflater == null) {
            super.setFactory(factory);
        } else {
            layoutInflater.setFactory(factory);
        }
    }

    @Override
    public void setFactory2(LayoutInflater.Factory2 factory) {
        LayoutInflater layoutInflater = this.layoutInflater3;
        if (layoutInflater == null) {
            super.setFactory2(factory);
        } else {
            layoutInflater.setFactory2(factory);
        }
    }

    @Override
    public void setFilter(LayoutInflater.Filter filter) {
        LayoutInflater layoutInflater = this.layoutInflater3;
        if (layoutInflater == null) {
            super.setFilter(filter);
        } else {
            layoutInflater.setFilter(filter);
        }
    }

    public String toString() {
        LayoutInflater layoutInflater = this.layoutInflater3;
        return layoutInflater == null ? super.toString() : layoutInflater.toString();
    }
}

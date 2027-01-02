package org.vekendian.nexus.core;

import android.content.res.Resources;

import org.vekendian.nexus.R;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import android.os.Handler;

import org.vekendian.nexus.data.ContainerArrays;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper11;
import org.vekendian.nexus.util.ToolsHelper9;


public abstract class DHelper {

    private static volatile WeakReference resourcesRef = new WeakReference(null);

    static volatile DeclaredFieldHelper declaredFieldHelper = new DeclaredFieldHelper();

    static int[] intArray = ContainerArrays.EMPTY_INTS;

    static volatile long longValue = 0;

    private static final Runnable CACHE_TRIM_TASK = new CurrentTimeTask();

    private static Pattern placeholderPattern = Pattern.compile("__([a-z0-9_]+?)__");

    public static void runA() {
        DeclaredFieldHelper cache = declaredFieldHelper;
        if (cache.size() <= intArray.length) {
            return;
        }
        DeclaredFieldHelper trimmed = new DeclaredFieldHelper();
        for (int id : intArray) {
            String value = (String) cache.getB(id);
            if (value != null) {
                trimmed.put(id, value);
            }
        }
        declaredFieldHelper = trimmed;
        longValue = 0L;
    }

    public static String getResourceEntryName(int resid) {
        try {
            return getResources().getResourceEntryName(resid);
        } catch (Throwable e) {
            String error = "Resource name for id 0x" + ToolsHelper11.getToHexString3(8, resid) + " not found";
            WriteHelper.getL(error, e);
            return error;
        }
    }

    private static Resources getResources() {
        Resources resources = (Resources) resourcesRef.get();
        if (resources == null) {
            resources = Tools.getContext2().getResources();
            resourcesRef = new WeakReference(resources);
            CACHE_TRIM_TASK.run();
            DeclaredFieldHelper cache = new DeclaredFieldHelper();
            ArrayList pinnedIds = intArray.length == 0 ? new ArrayList() : null;
            int appNameId = getD2(Tools.removeNewLinesChars("dssbqdph"), "string");
            String appName = "Nexus".intern();
            if (pinnedIds != null) {
                pinnedIds.add(Integer.valueOf(appNameId));
            }
            cache.put(appNameId, appName);
            try {
                String.format(ToolsHelper9.getLocale2(), getCachedString(R.string.d), 1000);
            } catch (Exception e) {
                WriteHelper.getL("Check format", e);
                if (pinnedIds != null) {
                    pinnedIds.add(Integer.valueOf(R.string.d));
                }
                cache.put(R.string.d, "%d");
            }
            String forumUrl = "https://github.com/vekendian/nexus/discussions";
            if (pinnedIds != null) {
                pinnedIds.add(Integer.valueOf(R.string.forum));
            }
            cache.put(R.string.forum, forumUrl);
            if (pinnedIds != null) {
                pinnedIds.add(Integer.valueOf(R.string.decimal));
            }
            cache.put(R.string.decimal, String.valueOf(TextHelper.charValue));
            if (pinnedIds != null) {
                pinnedIds.add(Integer.valueOf(R.string.thousands));
            }
            cache.put(R.string.thousands, TextHelper.text);
            if (pinnedIds != null) {
                intArray = Tools.getIntValue(pinnedIds);
            }
            declaredFieldHelper = cache;
        }
        return resources;
    }

    public static int getD2(String name, String defType) {
        try {
            Resources resources = getResources();
            return resources.getIdentifier(name, defType, resources.getResourcePackageName(R.string.d));
        } catch (Throwable e) {
            WriteHelper.getS("Resource id for name '" + name + "' not found", e);
            return 0;
        }
    }

    /** Replaces every {@code __name__} placeholder with the string resource of that name.
     * Expansion is repeated until the text stops changing so nested placeholders
     * (e.g. {@code __pkg__} -> {@code __pkg_1____pkg_2__}) are resolved too. */
    private static String expandPlaceholders(String input) {
        if (input == null) {
            input = "null";
        }
        if (input.indexOf('_') < 0) {
            return input;
        }
        String result = input;
        try {
            for (int pass = 0; pass < 8; pass++) {
                Matcher matcher = placeholderPattern.matcher(result);
                StringBuffer sb = new StringBuffer(result.length());
                boolean changed = false;
                while (matcher.find()) {
                    String name = matcher.group(1);
                    String replacement = null;
                    try {
                        int id = getD2(name, "string");
                        if (id != 0) {
                            replacement = getCachedString(id);
                        }
                    } catch (Throwable e) {
                        WriteHelper.getL("Exception for: " + input, e);
                    }
                    if (replacement != null && !replacement.equals(matcher.group(0))) {
                        matcher.appendReplacement(sb, Matcher.quoteReplacement(replacement));
                        changed = true;
                    } else {
                        matcher.appendReplacement(sb, Matcher.quoteReplacement(matcher.group(0)));
                    }
                }
                matcher.appendTail(sb);
                result = sb.toString();
                if (!changed) {
                    break;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        return result;
    }

    public static String getF(int id) {
        return getCachedString(id);
    }

    public static String getG(String text) {
        return expandPlaceholders(text);
    }

    private static String getCachedString(int id) {
        String raw;
        if (id == 0 || id == -1) {
            return "(Invalid resource id " + id + ")";
        }
        DeclaredFieldHelper cache = declaredFieldHelper;
        Object cached = cache.getB(id);
        String value = cached == null ? null : cached.toString();
        if (value == null) {
            try {
                raw = getResources().getString(id);
            } catch (Throwable e) {
                String error = "Resource for id 0x" + ToolsHelper11.getToHexString3(8, id) + " not found";
                WriteHelper.getL(error, e);
                raw = error;
            }
            value = expandPlaceholders(raw);
            try {
                cache.handleC(id, value);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            longValue = System.currentTimeMillis();
        }
        return value;
    }

    static class CurrentTimeTask implements Runnable {
        CurrentTimeTask() {
        }

        @Override
        public void run() {
            long lastTime = DHelper.longValue;
            if (lastTime != 0 && System.currentTimeMillis() - lastTime > 5000) {
                DHelper.runA();
            }
            Handler handler = LooperHelper.getHandler4();
            try {
                handler.removeCallbacks(this);
            } catch (NullPointerException e) {
                WriteHelper.getThrowable(e);
            }
            handler.postDelayed(this, 1000L);
        }
    }

}

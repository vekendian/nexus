package org.vekendian.nexus.util;

import android.content.Context;
import android.content.SharedPreferences;


import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;

import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.ContainerArrays;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.base.FixThemeThemeContext;


public abstract class ToolsHelper9 {

    private static String text = "locale";

    private static volatile String text2 = null;

    private static String text3 = "crashed-vm";

    private static String text4 = "crashed-vm2";

    private static volatile Locale locale2;

    private static List list = new ArrayList();

    private static final Pattern PATTERN;

    static {
        Pattern compiled;
        try {
            compiled = Pattern.compile("~~~([-_A-Za-z0-9]{1,10})~~~");
        } catch (Throwable th) {
            WriteHelper.getThrowable(th);
            compiled = null;
        }
        PATTERN = compiled;
    }

    public static void handleDefault(String localeName) {
        Locale locale = getSplit(localeName);
        Locale.setDefault(locale);
        FixThemeThemeContext.handleConfiguration(null, locale);
        handleResources(MainActivity.themedContext);
        handleResources(MainActivity.themedAppContext);
        handleResources(MainService.context);
        WriteHelper.getD("Loaded locale: " + localeName);
        runMethod();
        if (localeName.equals(text2)) {
            return;
        }
        text2 = localeName;
        DHelper.runA();
    }

    public static String getDefault() {
        try {
            return Tools.getSharedPreferences2().getString(text, Locale.getDefault().toString());
        } catch (Throwable e) {
            WriteHelper.getL("Failed get locale", e);
            return "";
        }
    }

    public static Locale getLocale() {
        return getSplit(getDefault());
    }

    public static Locale getSplit(String language) {
        String[] strArrSplit = language.split("[-_]");
        return strArrSplit.length > 1 ? new Locale(strArrSplit[0], strArrSplit[1]) : new Locale(language);
    }

    public static String[] getContains() {
        Locale[] availableLocales;
        String[] locales = ContainerArrays.EMPTY_STRINGS;
        SharedPreferences prefs = Tools.getSharedPreferences2();
        if (!prefs.getBoolean(text3, false)) {
            prefs.edit().putBoolean(text3, true).commit();
            locales = Tools.getContext2().getAssets().getLocales();
            prefs.edit().remove(text3).commit();
        }
        ArrayList result = new ArrayList();
        String tail = "";
        result.add("");
        for (String localeName : locales) {
            if (localeName != null && !result.contains(localeName)) {
                result.add(localeName);
            }
        }
        if (prefs.getBoolean(text4, false)) {
            availableLocales = null;
        } else {
            prefs.edit().putBoolean(text4, true).commit();
            availableLocales = Locale.getAvailableLocales();
            prefs.edit().remove(text4).commit();
        }
        if (availableLocales != null) {
            for (Locale locale : availableLocales) {
                if (locale != null) {
                    String country = locale.getCountry();
                    String language = locale.getLanguage();
                    String underscoreName = (country == null || country.length() == 0) ? language : language + '_' + country;
                    if (country != null && country.length() != 0) {
                        language = language + '-' + country;
                    }
                    if (!result.contains(underscoreName) && !result.contains(language)) {
                        result.add(language);
                    }
                }
            }
        }
        if (PATTERN != null) {
            try {
                ZipFile zipFile = new ZipFile(Tools.getContext2().getPackageResourcePath());
                InputStream inputStream = zipFile.getInputStream(zipFile.getEntry("resources.arsc"));
                byte[] buffer = new byte[1024];
                while (true) {
                    int length = inputStream.read(buffer);
                    if (length == -1) {
                        break;
                    }
                    String chunk = new String(buffer, 0, length, Charset.forName("US-ASCII"));
                    if (chunk.indexOf(126) != -1) {
                        Matcher matcher = PATTERN.matcher(tail + chunk);
                        while (matcher.find()) {
                            String found = matcher.group(1);
                            String normalized = found.replace('_', '-');
                            if (!result.contains(found) && !result.contains(normalized)) {
                                result.add(normalized);
                            }
                        }
                    }
                    tail = chunk.substring(0, Math.min(40, chunk.length()));
                }
                inputStream.close();
                zipFile.close();
            } catch (Throwable e) {
                WriteHelper.getL("Failed load locales from apk", e);
            }
        }
        return (String[]) result.toArray(new String[result.size()]);
    }

    public static Locale getLocale2() {
        Locale locale = locale2;
        if (locale != null) {
            return locale;
        }
        Locale loaded = getLocale();
        locale2 = loaded;
        return loaded;
    }

    public static void runG() {
        try {
            handleDefault(getDefault());
        } catch (Throwable e) {
            WriteHelper.getL("Failed load locale", e);
        }
    }

    public static void handleClass(Class cls) {
        list.add(cls);
    }

    public static void handleCommit(String localeName) {
        new ToolsHelper7().putString(text, localeName).commit();
        handleDefault(localeName);
    }

    public static void setLocale2(Locale locale) {
        locale2 = locale;
    }

    private static void handleResources(Context context) {
        if (context == null) {
            return;
        }
        context.getResources();
    }

    private static void runMethod() {
        for (Class cls : (Collection<Class>) list) {
            try {
                cls.getMethod("updateLocale", null).invoke(null, null);
            } catch (Throwable e) {
                WriteHelper.getS("Failed call updateLocale for " + cls.getName(), e);
            }
        }
    }
}

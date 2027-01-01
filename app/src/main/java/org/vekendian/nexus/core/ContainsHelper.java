package org.vekendian.nexus.core;

import android.content.SharedPreferences;

import java.util.Map;
import java.util.Set;

public class ContainsHelper implements SharedPreferences {

    final SharedPreferences sharedPreferences2;

    private ContainsHelper(SharedPreferences sharedPreferences) {
        this.sharedPreferences2 = sharedPreferences;
    }

    public static SharedPreferences getSharedPreferences2(SharedPreferences sharedPreferences) {
        return !(sharedPreferences instanceof ContainsHelper) ? new ContainsHelper(sharedPreferences) : sharedPreferences;
    }

    @Override
    public boolean contains(String key) {
        try {
            return this.sharedPreferences2.contains(key);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return false;
        }
    }

    @Override
    public SharedPreferences.Editor edit() {
        return this.sharedPreferences2.edit();
    }

    @Override
    public Map getAll() {
        return this.sharedPreferences2.getAll();
    }

    @Override
    public boolean getBoolean(String key, boolean defValue) {
        try {
            return this.sharedPreferences2.getBoolean(key, defValue);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return defValue;
        }
    }

    @Override
    public float getFloat(String key, float defValue) {
        try {
            return this.sharedPreferences2.getFloat(key, defValue);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return defValue;
        }
    }

    @Override
    public int getInt(String key, int defValue) {
        try {
            return this.sharedPreferences2.getInt(key, defValue);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return defValue;
        }
    }

    @Override
    public long getLong(String key, long defValue) {
        try {
            return this.sharedPreferences2.getLong(key, defValue);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return defValue;
        }
    }

    @Override
    public String getString(String key, String defValue) {
        try {
            return this.sharedPreferences2.getString(key, defValue);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return defValue;
        }
    }

    @Override
    public Set getStringSet(String key, Set defValues) {
        try {
            return this.sharedPreferences2.getStringSet(key, defValues);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return defValues;
        }
    }

    @Override
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        try {
            this.sharedPreferences2.registerOnSharedPreferenceChangeListener(listener);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    @Override
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
        try {
            this.sharedPreferences2.unregisterOnSharedPreferenceChangeListener(listener);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }
}

package org.vekendian.nexus.util;

import android.content.SharedPreferences;

import java.util.Set;

public class ToolsHelper7 implements SharedPreferences.Editor {

    final SharedPreferences.Editor sharedPreferences$Editor2;

    public ToolsHelper7() {
        this.sharedPreferences$Editor2 = Tools.getSharedPreferences2().edit();
    }

    public ToolsHelper7(SharedPreferences.Editor editor) {
        this.sharedPreferences$Editor2 = editor;
    }

    @Override
    public ToolsHelper7 clear() {
        this.sharedPreferences$Editor2.clear();
        return this;
    }

    @Override
    public void apply() {
        this.sharedPreferences$Editor2.apply();
    }

    @Override
    public ToolsHelper7 putBoolean(String key, boolean value) {
        this.sharedPreferences$Editor2.putBoolean(key, value);
        return this;
    }

    public ToolsHelper7 getPutBoolean(String key, boolean value, boolean defaultValue) {
        if (value == defaultValue) {
            this.sharedPreferences$Editor2.remove(key);
        } else {
            this.sharedPreferences$Editor2.putBoolean(key, value);
        }
        return this;
    }

    @Override
    public boolean commit() {
        return this.sharedPreferences$Editor2.commit();
    }

    @Override
    public ToolsHelper7 putFloat(String key, float value) {
        this.sharedPreferences$Editor2.putFloat(key, value);
        return this;
    }

    public ToolsHelper7 getPutFloat(String key, float value, float defaultValue) {
        if (value == defaultValue) {
            this.sharedPreferences$Editor2.remove(key);
        } else {
            this.sharedPreferences$Editor2.putFloat(key, value);
        }
        return this;
    }

    @Override
    public ToolsHelper7 putInt(String key, int value) {
        this.sharedPreferences$Editor2.putInt(key, value);
        return this;
    }

    public ToolsHelper7 getPutInt(String key, int value, int defaultValue) {
        if (value == defaultValue) {
            this.sharedPreferences$Editor2.remove(key);
        } else {
            this.sharedPreferences$Editor2.putInt(key, value);
        }
        return this;
    }

    @Override
    public ToolsHelper7 putLong(String key, long value) {
        this.sharedPreferences$Editor2.putLong(key, value);
        return this;
    }

    public ToolsHelper7 getPutLong(String key, long value, long defaultValue) {
        if (value == defaultValue) {
            this.sharedPreferences$Editor2.remove(key);
        } else {
            this.sharedPreferences$Editor2.putLong(key, value);
        }
        return this;
    }

    @Override
    public ToolsHelper7 putString(String key, String value) {
        this.sharedPreferences$Editor2.putString(key, value);
        return this;
    }

    public ToolsHelper7 getPutString(String key, String value, String defaultValue) {
        if (value.equals(defaultValue)) {
            this.sharedPreferences$Editor2.remove(key);
        } else {
            this.sharedPreferences$Editor2.putString(key, value);
        }
        return this;
    }

    @Override
    public ToolsHelper7 putStringSet(String key, Set values) {
        this.sharedPreferences$Editor2.putStringSet(key, values);
        return this;
    }

    @Override
    public ToolsHelper7 remove(String key) {
        this.sharedPreferences$Editor2.remove(key);
        return this;
    }
}

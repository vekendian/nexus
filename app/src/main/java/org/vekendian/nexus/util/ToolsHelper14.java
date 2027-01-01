package org.vekendian.nexus.util;


import java.io.File;

import org.vekendian.nexus.service.MainService;


/** Remembers per-package file paths (keyed by package name + suffix) and the default notes directory. */
public abstract class ToolsHelper14 {
    public static String getString2(String dirKey, String keySuffix, String fileSuffix) {
        StringBuilder path;
        ToolsHelperProcessName process = MainService.instance.z1_d3;
        if (process == null) {
            path = new StringBuilder();
            path.append(getCommit(null, dirKey));
            path.append("/file");
        } else {
            String packageName = process.text3;
            String saved = Tools.getSharedPreferences2().getString(packageName + keySuffix, null);
            if (saved != null) {
                return saved;
            }
            path = new StringBuilder();
            path.append(getCommit(null, dirKey));
            path.append('/');
            path.append(packageName);
        }
        path.append(fileSuffix);
        return path.toString();
    }

    public static String getCommit(String dir, String key) {
        String defValue = Tools.getSubstring() + "/Notes";
        if (dir == null) {
            return Tools.getSharedPreferences2().getString(key, defValue);
        }
        new ToolsHelper7().getPutString(key, dir, defValue).commit();
        return null;
    }

    public static void handleCommit(String path, String dirKey, String keySuffix, String fileSuffix) {
        File file = new File(path.trim());
        String parent = file.getParent();
        if (dirKey != null && parent != null && parent.length() > 0) {
            getCommit(parent, dirKey);
        }
        ToolsHelperProcessName process = MainService.instance.z1_d3;
        if (process != null) {
            String packageName = process.text3;
            new ToolsHelper7().getPutString(packageName + keySuffix, file.getAbsolutePath(), getCommit(null, dirKey) + '/' + packageName + fileSuffix).commit();
        }
    }
}

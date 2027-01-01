package org.vekendian.nexus.util;

import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

import org.vekendian.nexus.core.CollectDataToHelper;
import org.vekendian.nexus.core.MainActivityHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.ContainerArrays;


public abstract class ToolsHelper3 {

    private static volatile String text = ";;";

    private static final boolean FLAG = isExists();

    private static final String TEXT = "bugged-packages";

    private static final String TEXT2 = "bugged-uids";

    private static final String TEXT3 = "native_crash.txt";

    private static final String TEXT4 = " _QAZ_WSX_EDC_RFV_TGB_YHN_UJM_ ";

    public static boolean isBytes(String packageName, String operation) {
        boolean affected = FLAG;
        if (!affected || MainActivityHelper.TEXT3.equals(packageName)) {
            return false;
        }
        if (packageName.startsWith("uid:")) {
            if (packageName.equals("uid:" + Process.myUid())) {
                return false;
            }
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("CNC[");
            sb.append(affected ? '1' : '0');
            sb.append("] - n: ");
            sb.append(operation);
            sb.append("; ");
            sb.append(packageName);
            WriteHelper.getD(sb.toString());
            if (!affected) {
                return true;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(getParentFile());
            fileOutputStream.write(packageName.getBytes());
            fileOutputStream.write(TEXT4.getBytes());
            fileOutputStream.write((operation + '\n' + CollectDataToHelper.getC()).getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (Throwable e) {
            WriteHelper.getL("Failed n CNC", e);
            return true;
        }
    }

    public static void handleDelete(boolean markerWritten) {
        boolean affected = FLAG;
        if (affected && markerWritten) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("CNC[");
                sb.append(affected ? '1' : '0');
                sb.append("] - x");
                WriteHelper.getD(sb.toString());
                if (affected) {
                    getParentFile().delete();
                }
            } catch (Throwable e) {
                WriteHelper.getL("Failed x CNC", e);
            }
        }
    }

    public static String[] getSplit() {
        if (FLAG) {
            String packages = getString2();
            if (packages.length() > 0) {
                WriteHelper.getD("BUGGED_PACKAGES: " + packages);
                return packages.split(";");
            }
        }
        return ContainerArrays.EMPTY_STRINGS;
    }

    private static String getString2() {
        String packages = getAsList(Tools.getSharedPreferences2().getString(TEXT, ""));
        if (packages.length() > 0) {
            text = ';' + packages + ';';
        }
        return packages;
    }

    public static String[] getSplit2() {
        if (FLAG) {
            String uids = getString3();
            if (uids.length() > 0) {
                WriteHelper.getD("BUGGED_UIDS: " + uids);
                return uids.split(";");
            }
        }
        return ContainerArrays.EMPTY_STRINGS;
    }

    private static String getString3() {
        return getAsList(Tools.getSharedPreferences2().getString(TEXT2, ""));
    }

    private static File getParentFile() {
        File file = new File(Tools.getMkdirs2(), Process.myPid() + TEXT3);
        try {
            file.getParentFile().mkdirs();
        } catch (Throwable e) {
            WriteHelper.getL("Failed mkdirs CNC", e);
        }
        return file;
    }

    private static String[] getDelete() {
        File[] files;
        File crashDir = getParentFile().getParentFile();
        if (crashDir == null || (files = crashDir.listFiles()) == null) {
            return null;
        }
        int length = files.length;
        String[] markers = new String[length * 2];
        for (int i = 0; i < length; i++) {
            File file = files[i];
            if (file != null && file.getName().endsWith(TEXT3)) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    byte[] content = new byte[Math.min(((int) file.length()) + 8192, 102400)];
                    int bytesRead = fileInputStream.read(content);
                    fileInputStream.close();
                    if (bytesRead > 0) {
                        String[] parts = new String(content, 0, bytesRead).split(TEXT4, 2);
                        if (parts.length == 2) {
                            int slot = i * 2;
                            markers[slot] = parts[0];
                            markers[slot + 1] = parts[1];
                        }
                    }
                } catch (Throwable e) {
                    WriteHelper.getL("Failed read native crash", e);
                }
                file.delete();
            }
        }
        return markers;
    }

    public static boolean isContains(String packageName) {
        if (!FLAG) {
            return false;
        }
        return text.contains(';' + packageName + ';');
    }

    private static boolean isExists() {
        Throwable error;
        boolean found;
        boolean result = false;
        try {
            File file = new File("/system/lib/libandroidfw.so");
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] signature = "_ZN7android12AssetManager10getPkgNameEPKc".getBytes();
                byte[] buffer = new byte[8192];
                int signatureLength = signature.length;
                int filled = 0;
                found = false;
                while (true) {
                    try {
                        int bytesRead = fileInputStream.read(buffer, filled, 8192 - filled);
                        if (bytesRead <= 0) {
                            break;
                        }
                        filled += bytesRead;
                        if (filled >= signatureLength) {
                            int lastStart = (filled - signatureLength) + 1;
                            for (int i = 0; i < lastStart; i++) {
                                int matchLength = 0;
                                while (true) {
                                    if (matchLength >= signatureLength) {
                                        found = true;
                                        break;
                                    }
                                    if (buffer[i + matchLength] != signature[matchLength]) {
                                        break;
                                    }
                                    matchLength++;
                                }
                            }
                            if (found) {
                                break;
                            }
                            int keepLength = signatureLength - 1;
                            for (int i = 0; i < keepLength; i++) {
                                buffer[i] = buffer[(filled - keepLength) + i];
                            }
                            filled = keepLength;
                        }
                    } catch (Throwable e) {
                        error = e;
                    }
                }
                result = found;
                try {
                    fileInputStream.close();
                } catch (Throwable e) {
                    found = result;
                    error = e;
                    WriteHelper.getS("Failed detect CM13", error);
                    result = found;
                }
            }
        } catch (Throwable e) {
            error = e;
            found = false;
        }
        WriteHelper.getD("CM13: " + result);
        return result;
    }

    public static void runContains() {
        WriteHelper.getD("lLC - 1");
        getString2();
        getString3();
        String[] markers = getDelete();
        if (markers != null) {
            int length = markers.length;
            for (int i = 0; i < length; i += 2) {
                String entry = markers[i];
                if (entry != null) {
                    WriteHelper.getI("Bad package: '" + entry + "' " + markers[i + 1]);
                    String key = TEXT;
                    if (entry.contains("uid:")) {
                        key = TEXT2;
                        entry = entry.split(":", -1)[1];
                    }
                    SharedPreferences prefs = Tools.getSharedPreferences2();
                    String existing = prefs.getString(key, "");
                    if (existing != null && existing.length() != 0) {
                        entry = (';' + existing + ';').contains(';' + entry + ';') ? existing : existing + ';' + entry;
                    }
                    prefs.edit().putString(key, getAsList(entry)).commit();
                }
            }
        }
        getString2();
        getString3();
        WriteHelper.getD("lLC - 0");
    }

    private static String getAsList(String list) {
        ArrayList unique = new ArrayList(new HashSet(Arrays.asList(list.split(";"))));
        return TextUtils.join(";", unique.toArray(new String[unique.size()]));
    }
}

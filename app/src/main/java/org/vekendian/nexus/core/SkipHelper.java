package org.vekendian.nexus.core;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;

import org.vekendian.nexus.R;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import org.vekendian.nexus.io.PrefsXmlReader;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.ui.listener.ClickListenerP0;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper17;
import org.vekendian.nexus.util.ToolsHelper7;


public abstract class SkipHelper {
    /* JADX WARN: Code duplicated, block: B:7:0x003d  */
    public static InputStream getExists(String path, int attempt) {
        String externalTemp;
        String fallbackTemp = Tools.getSubstring() + "/tmp.file.tmp";
        File externalFilesDir = Tools.getContext2().getExternalFilesDir(null);
        if (externalFilesDir != null) {
            externalFilesDir.mkdirs();
            if (externalFilesDir.exists()) {
                externalTemp = externalFilesDir.getAbsolutePath() + "/tmp.file.tmp";
            } else {
                externalTemp = null;
            }
        } else {
            externalTemp = null;
        }
        if (externalTemp == null) {
            externalTemp = fallbackTemp;
        }
        String[][] commands = {new String[]{"exec cat " + path, null}, new String[]{"exec dalvikvm -cp " + Tools.getSplit() + ' ' + Cat.class.getName() + ' ' + path, null}, new String[]{"exec cp " + path + ' ' + externalTemp, externalTemp}, new String[]{"exec cp " + path + ' ' + fallbackTemp, fallbackTemp}, new String[]{"exec cp " + path + ' ' + externalTemp.replace("/emulated/0", "/emulated/legacy"), externalTemp}};
        if (attempt >= 5) {
            return null;
        }
        String[] command = commands[attempt];
        Process process = GgNoopHelper.getProcess(command[0]);
        if (process == null) {
            WriteHelper.getP("Failed run " + Arrays.toString(command));
            return null;
        }
        try {            if (GgNoop.never) {
                        throw new IOException();
                    }

            if (command[1] == null) {
                return process.getInputStream();
            }
            try {
                process.waitFor();
            } catch (InterruptedException e) {
                WriteHelper.getS("Wait fail: " + command[0], e);
            }
            return new SkipHelperGgNoopInputStream(command[1], command[1]);
        } catch (IOException e) {
            WriteHelper.getS("Failed read xml", e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00d8 A[SYNTHETIC] */
    private static void handleEndsWith(File prefsDir, File targetDir, String skipName) {
Throwable e = null;
Throwable th = null;
        int copied;
        int attempt = 0;
        while (true) {
            int i3 = 10;
            if (attempt >= 10) {
                return;
            }
            InputStream inputStream = getInputStream(prefsDir.getAbsolutePath(), attempt);
            if (inputStream != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                int lineCount = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            bufferedReader.close();
                            break;
                        }
                        lineCount++;
                        if (!line.endsWith("_preferences.xml") && line.endsWith(".xml")) {
                            File source = line.startsWith("/") ? new File(line) : new File(prefsDir, line);
                            String name = source.getName();
                            try {
                                if (!name.equals(skipName) && !name.equals("DefaultStorage.xml")) {
                                    try {
                                        File target = new File(targetDir, source.getName());
                                        targetDir.mkdirs();
                                        if (!target.exists()) {
                                            int copyAttempt = 0;
                                            while (copyAttempt < i3) {
                                                InputStream input = getExists(source.getAbsolutePath(), copyAttempt);
                                                if (input != null) {
                                                    try {
                                                        byte[] buffer = new byte[8192];
                                                        FileOutputStream fileOutputStream = new FileOutputStream(target);
                                                        copied = 0;
                                                        while (true) {
                                                            try {
                                                                int len = input.read(buffer);
                                                                if (len != -1) {
                                                                    fileOutputStream.write(buffer, 0, len);
                                                                    copied += len;
                                                                } else {
                                                                    try {                                                                        if (GgNoop.never) {
                        throw new IOException();
                    }

                                                                        break;
                                                                    } catch (IOException e2) {
                                                                        e = e2;
                                                                        WriteHelper.getS("Failed read data from " + source, e);
                                                                    }
                                                                }
                                                                if (copied > 0) {
                                                                    break;
                                                                }
                                                            } catch (Throwable e2) {
                                                                fileOutputStream.close();
                                                                throw e2;
                                                            }
                                                        }
                                                        fileOutputStream.close();
                                                        input.close();
                                                    } catch (IOException e2) {
                                                        e = e2;
                                                        copied = 0;
                                                    }
                                                    if (copied > 0) {
                                                        break;
                                                    }
                                                }
                                                copyAttempt++;
                                                i3 = 10;
                                            }
                                        }
                                    } catch (Throwable e2) {
                                        th = e2;
                                        WriteHelper.getS("Failed read list from " + prefsDir, th);
                                        if (lineCount > 0) {
                                            return;
                                        } else {
                                            attempt++;
                                        }
                                    }
                                }
                            } catch (Throwable e2) {
                                th = e2;
                            }
                        }
                        i3 = 10;
                    } catch (Throwable e2) {
                        th = e2;
                    }
                }
                if (lineCount > 0) {
                    return;
                }
            }
            attempt++;
        }
    }

    private static boolean isCommit(DeclaredFieldHelper oldVersions) {
        File prefsFile = getClass2(MainService.TEXT);
        boolean copiedDefault = false;
        if (isBoolean()) {
            return false;
        }
        SharedPreferences prefs = Tools.getSharedPreferences2();
        HashMap existing = new HashMap(prefs.getAll());
        SharedPreferences.Editor editor = prefs.edit();
        String prefsPath = prefsFile.getAbsolutePath();
        String packageName = Tools.getC0();
        File defaultStorageFile = getClass2("DefaultStorage");
        if (defaultStorageFile.exists()) {
            copiedDefault = isReplace(prefsPath, packageName, prefsFile, existing, editor, packageName, true);
            defaultStorageFile.delete();
        }
        boolean copied = copiedDefault;
        for (int i = oldVersions.size() - 1; i >= 0; i--) {
            if (isReplace(prefsPath, packageName, prefsFile, existing, editor, ((Inner2) oldVersions.valueAt(i)).text, false)) {
                copied = true;
            }
        }
        WriteHelper.getD("New: " + getValue(editor, existing) + " from " + existing.size());
        editor.putBoolean("installed", true).commit();
        return copied;
    }

    private static boolean isReplace(String prefsPath, String target, File prefsFile, Map existing, SharedPreferences.Editor editor, String replacement, boolean isDefaultStorage) {
        String otherPath = prefsPath.replace(target, replacement);
        int newCount = 0;
        if (!isDefaultStorage && prefsPath.equals(otherPath)) {
            return false;
        }
        if (!isDefaultStorage) {
            handleEndsWith(new File(otherPath).getParentFile(), prefsFile.getParentFile(), MainService.TEXT.replace(target, replacement));
        }
        HashMap otherPrefs = isDefaultStorage ? null : getHashMap(otherPath);
        if (otherPrefs == null && (otherPrefs = getHashMap(prefsPath.replace(MainService.TEXT, "DefaultStorage").replace(target, replacement))) == null) {
            return false;
        }
        Iterator it = otherPrefs.entrySet().iterator();
        while (it.hasNext()) {
            if (!existing.containsKey(((Map.Entry) it.next()).getKey())) {
                newCount++;
            }
        }
        WriteHelper.getD("Copy: " + getValue(editor, otherPrefs) + " from " + otherPrefs.size() + " new " + newCount);
        return true;
    }

    private static DeclaredFieldHelper getSubstring(String encoded) {
        int versionCode;
        DeclaredFieldHelper versions = new DeclaredFieldHelper();
        if (encoded != null && encoded.length() != 0) {
            for (String entry : encoded.split(";")) {
                int firstBar = entry.indexOf(124);
                int secondBar = firstBar < 0 ? -1 : entry.indexOf(124, firstBar + 1);
                if (firstBar >= 0 && secondBar >= 0) {
                    try {
                        versionCode = Integer.parseInt(entry.substring(firstBar + 1, secondBar));
                    } catch (NumberFormatException e) {
                        WriteHelper.getS("Failed parse deferred old version code", e);
                        versionCode = 0;
                    }
                    versions.put(versions.size(), new Inner2(MoreHelper.getCharAt(entry.substring(0, firstBar)), versionCode, MoreHelper.getCharAt(entry.substring(secondBar + 1))));
                }
            }
        }
        return versions;
    }

    private static String getValueAt(DeclaredFieldHelper versions) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < versions.size(); i++) {
            Inner2 version = (Inner2) versions.valueAt(i);
            if (version != null && version.text != null) {
                if (sb.length() > 0) {
                    sb.append(';');
                }
                sb.append(MoreHelper.getCharAt2(version.text));
                sb.append('|');
                sb.append(version.intValue);
                sb.append('|');
                String versionName = version.text2;
                if (versionName == null) {
                    versionName = "";
                }
                sb.append(MoreHelper.getCharAt2(versionName));
            }
        }
        return sb.toString();
    }

    public static File getClass2(String name) {
        File file;
        Context context = MainService.context;
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    file = (File) context.getClass().getMethod("getSharedPreferencesPath", String.class).invoke(context, name);
                } catch (Throwable e) {
                    WriteHelper.getS("Failed call getSharedPreferencesPath", e);
                    file = null;
                }
            } else {
                file = null;
            }
            return file == null ? (File) context.getClass().getMethod("getSharedPrefsFile", String.class).invoke(context, name) : file;
        } catch (Throwable e) {
            WriteHelper.getS("Failed call getSharedPrefsFile", e);
            return new File(Tools.getFile2(), "../shared_prefs/" + name + ".xml");
        }
    }

    public static boolean isBoolean() {
        return Tools.getSharedPreferences2().getBoolean("installed", false);
    }

    public static InputStream getInputStream(String dir, int attempt) {
        String[] commands = {"exec ls " + dir, "exec dalvikvm -cp " + Tools.getSplit() + ' ' + AbsolutePathHelper_2.class.getName() + ' ' + dir};
        if (attempt >= 2) {
            return null;
        }
        String command = commands[attempt];
        Process process = GgNoopHelper.getProcess(command);
        if (process != null) {
            return process.getInputStream();
        }
        WriteHelper.getP("Failed run " + command);
        return null;
    }

    private static final String getDigest(String text) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(text.getBytes());
            return Tools.getToHexString(messageDigest.digest());
        } catch (Throwable e) {
            WriteHelper.getS("Failed check old versions", e);
            return null;
        }
    }

    public static HashMap getHashMap(String path) {
        HashMap prefs = null;
        for (int i = 0; i < 10; i++) {
            try {
                InputStream input = getExists(path, i);
                if (input != null) {
                    GgNoopInputStream2 recorder = new GgNoopInputStream2(input);
                    try {
                        prefs = PrefsXmlReader.readMapXml(recorder);
                    } catch (Throwable e) {
                        WriteHelper.getS("Fail: " + path, e);
                        WriteHelper.getP("Last data: " + recorder.getA());
                    }
                    recorder.close();
                    if (prefs != null) {
                        break;
                    }
                }
            } catch (IOException e) {
                WriteHelper.getS("Failed read xml", e);
            }
        }
        if (prefs == null) {
            try {
                GgNoopHelper.getN("exec ls -l " + path, 10);
            } catch (Throwable e) {
                WriteHelper.getS("Failed check xml", e);
            }
        }
        return prefs;
    }

    private static void handleDeclaredFieldHelper(DeclaredFieldHelper oldVersions) {
        isAppName(oldVersions, null);
    }

    private static boolean isAppName(DeclaredFieldHelper oldVersions, Runnable onDone) {
        boolean[] handled = new boolean[1];
        AlertDialog restartDialog = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.app_name)).setMessage(DHelper.getF(R.string.exit_confirm)).setPositiveButton(DHelper.getF(R.string.restart), new ClickClickListener(handled, new ClickListenerP0(1300, true))).setNegativeButton(DHelper.getF(R.string.skip), new ClickListener(oldVersions, onDone, handled)).setCancelable(false).create();
        if (onDone != null) {
            KeyboardHelper.handleOnDismissListener(restartDialog, new DismissListener(handled, onDone));
        }
        KeyboardHelper.getAlertDialog(restartDialog);
        return true;
    }

    private static int getValue(SharedPreferences.Editor editor, Map prefs) {
        int count = 0;
        for (Map.Entry entry : (Collection<Map.Entry>) prefs.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Boolean) {
                editor.putBoolean((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue());
                count++;
            }
            if (value instanceof Float) {
                editor.putFloat((String) entry.getKey(), ((Float) entry.getValue()).floatValue());
                count++;
            }
            if (value instanceof Integer) {
                editor.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                count++;
            }
            if (value instanceof Long) {
                editor.putLong((String) entry.getKey(), ((Long) entry.getValue()).longValue());
                count++;
            }
            if (value instanceof String) {
                editor.putString((String) entry.getKey(), (String) entry.getValue());
                count++;
            }
            if (value instanceof Set) {
                editor.putStringSet((String) entry.getKey(), (Set) entry.getValue());
                count++;
            }
        }
        return count;
    }

    static boolean isO(String encoded, Runnable onDone) {
        DeclaredFieldHelper versions = getSubstring(encoded);
        if (versions.size() == 0) {
            return false;
        }
        return isFoundOldVersion(versions, onDone);
    }

    static boolean isP(String encoded, Runnable onDone) {
        DeclaredFieldHelper versions = getSubstring(encoded);
        if (versions.size() == 0) {
            return false;
        }
        return isAppName(versions, onDone);
    }

    static void handleDeclaredFieldHelper2(DeclaredFieldHelper oldVersions) {
        isFoundOldVersion(oldVersions, null);
    }

    static boolean isFoundOldVersion(DeclaredFieldHelper oldVersions, Runnable onDone) {
        String logMessage;
        PackageInfo packageInfo;
        float f2 = 1;
        int currentVersionCode = (int) (((16391.2f * f2) - 236.2f) + 0.5f);
        int index = 0;
        while (index < oldVersions.size()) {
            Inner2 version = (Inner2) oldVersions.valueAt(index);
            if ((version.intValue == currentVersionCode && !MainActivityHelper.TEXT.equals(version.text)) || !Tools.isE1(version.text)) {
                oldVersions.removeAt(index);
                index--;
                WriteHelper.getD("Un: ignore: " + version.text + ' ' + version.intValue);
            }
            index++;
        }
        if (oldVersions.size() == 0) {
            logMessage = "Un: empty";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(DHelper.getF(R.string.found_old_version));
            int index2 = 0;
            while (true) {
                if (index2 >= oldVersions.size()) {
                    break;
                }
                Inner2 version = (Inner2) oldVersions.valueAt(index2);
                sb.append("\n\n");
                try {                    if (GgNoop.never) {
                        throw new PackageManager.NameNotFoundException();
                    }

                    packageInfo = Tools.getRethrow2(version.text);
                } catch (PackageManager.NameNotFoundException e) {
                    WriteHelper.getL("Package not found: " + version.text, e);
                    packageInfo = null;
                }
                if (packageInfo != null) {
                    ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                    sb.append(applicationInfo != null ? Tools.getApplicationLabel(applicationInfo) : null);
                    sb.append(" (");
                    sb.append(version.text);
                    sb.append(") - ");
                    sb.append(version.text2.length() > 0 ? version.text2 : packageInfo.versionName);
                    sb.append(" (");
                    int versionCode = version.intValue;
                    if (versionCode <= 0) {
                        versionCode = packageInfo.versionCode;
                    }
                    sb.append(versionCode);
                    sb.append(')');
                } else {
                    sb.append(version.text);
                    sb.append(" - ");
                    sb.append(version.intValue);
                }
                index2++;
            }
            WriteHelper.getD("Un: alert: " + oldVersions.size());
            String message = sb.toString();
            int skipHash = ((int) (((f2 * 17734.3f) - 1579.3f) + 0.5f)) ^ message.hashCode();
            if (skipHash != Tools.getSharedPreferences2().getInt("skip-old", 0)) {
                ToolsClickListener listener = new ToolsClickListener(skipHash, oldVersions);
                AlertDialog alertDialogCreate = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.old_version)).setMessage(message).setCancelable(false).setPositiveButton(DHelper.getF(R.string.yes), listener).setNeutralButton(DHelper.getF(R.string.skip), listener).setNegativeButton(DHelper.getF(R.string.no), (DialogInterface.OnClickListener) null).create();
                if (onDone != null) {
                    KeyboardHelper.handleOnDismissListener(alertDialogCreate, new DismissListener2(onDone));
                }
                KeyboardHelper.getAlertDialog(alertDialogCreate);
                return true;
            }
            logMessage = "Un: skip";
        }
        WriteHelper.getD(logMessage);
        return false;
    }

    public static void handleNeedUninstall(String packageName, Runnable onDone) {
        if (!Tools.isE1(packageName)) {
            WriteHelper.getD(onDone + ": 50");
            if (onDone != null) {
                onDone.run();
                return;
            }
            return;
        }
        if (onDone == null) {
            isStartActivity(packageName);
            return;
        }
        WriteHelper.getD(onDone + ": 60");
        try {
            GgNoopHelper.getN("exec pm uninstall --user -1 " + packageName, 45);
        } catch (Throwable e) {
            WriteHelper.getL("run cmd fail", e);
        }
        WriteHelper.getD(onDone + ": 70");
        if (Tools.isE1(packageName)) {
            try {
                GgNoopHelper.getN("exec pm uninstall " + packageName, 45);
            } catch (Throwable e) {
                WriteHelper.getL("run cmd fail", e);
            }
        }
        WriteHelper.getD(onDone + ": 80");
        if (Tools.isE1(packageName)) {
            KeyboardHelper.handlePostDelayed(KeyboardHelper.getBuilder2(MainActivity.themedContext).setMessage(DHelper.getF(R.string.need_uninstall)).setPositiveButton(DHelper.getF(R.string.ok), new ClickListener2(onDone, packageName)).create(), onDone, true);
            return;
        }
        WriteHelper.getD(onDone + ": 110");
        onDone.run();
    }

    static boolean isStartActivity(String packageName) {
        for (Intent intent : ManualInstallHelper.getFromParts(packageName)) {
            try {
                Tools.getContext2().startActivity(intent);
                return true;
            } catch (Throwable e) {
                WriteHelper.getL("intent fail", e);
            }
        }
        return false;
    }

    public static void handleEqualsIgnoreCase(GgNoopHelper6 packageList, boolean collectVersions) {
        String[] knownDigests = {"df1e68bf2355bb69260b6efaa7fdacc1", "f63d4ea576f8d71e0963de6834e0c219", "b333d385ec3aeaaf7598031a42f99961", "f6d10cdcc825ab580f2fbb8ae2752990", "6c188a31fe500c3ada0914215e7df3b3", "4aa610afe8a9f409d98e62b4ed2ef780", "bbc0c87ac43ea5b61f59d6607a1eaf84", "70fb9cca0e11cb09250a11ba0c23b4c2", "b4d8929ffb0484d60369dd2c2e5c919d", "1517a1932503e400deef335e1d331593", "761cf7c032752696b26cd60ea3f3d74d", "1027157cbd6831cfebb80321570bb784", "8791855c8c65cb6a950f34ec0b093668", "a517cf7078e7e9b25ae975b4bdb2cc65", "b4ab3afbb70f23f600d048be0e8d49b2", "bd2173c6afb552fae3d9428756430123", "9bcf2de327544b17352830f9b004b229", "94d8ee3a7d26aa70f473e0ac8845b040", "d6683c02b361fed6c0ece0338921cf2b", "2cba6ddcf12910bc651455907da1fa00", "95760d2d26320be5d407e9823fd089ea", "db2aaa81ea92a69ae45642d0f5142c24", "6e513de086b0378f970968445a5da263", "60ee44a5be7a862f6615d5b68ca0d017", "0e41efb62a276c61f7b2253a1cb70c96", "3534ed8e94149e09012244b0053f387c", "7e146f369544a77f5bd3dcaa498a1e93", "5ff0619a03b5424a273491e365b6356a", "7abdd4c0904fe8f0a78424f971ff52f4", "4be2ea55d617fc0362440a93ae8a0bda", "25a4c4b1be1822ea6b990582e5038364", "b3ea34ef077e6fb86332e03b5321b28c", "ff748cbd537fd83894360f37ac9ccb03", "1353d43dff30877182f5d709e282d224"};
        DeclaredFieldHelper oldVersions = new DeclaredFieldHelper();
        packageList.runPosition();
        int currentVersionCode = (int) (((1 * 16327.1f) - 172.1f) + 0.5f);
        String ownPackage = Tools.getC0();
        int bucketSize = packageList.getCapacity() / 9;
        HashMap versionsByPackage = collectVersions ? new HashMap() : null;
        int olderCount = 0;
        while (true) {
            try {                if (GgNoop.never) {
                        throw new IOException();
                    }

                int nameLength = packageList.getInt();
                if (nameLength < 0 || nameLength > 1024) {
                    WriteHelper.getL("Bad pkg length: " + nameLength, new RuntimeException());
                    break;
                }
                if (nameLength == 0) {
                    break;
                }
                int versionCode = packageList.getInt();
                int intValue3 = packageList.getInt();
                String packageName = packageList.getPosition4(nameLength, null);
                String versionName = packageList.getPosition4(packageList.getE(), null);
                if (collectVersions) {
                    versionsByPackage.put(packageName, Integer.valueOf(intValue3));
                }
                if (!ownPackage.equals(packageName)) {
                    if (versionCode <= 0) {
                        if (packageName.equals(MainActivityHelper.TEXT)) {
                            oldVersions.put((bucketSize * currentVersionCode) + 1, new Inner2(packageName, versionCode, versionName));
                        }
                        String digest = getDigest(packageName);
                        for (int i3 = 33; i3 >= 0; i3--) {
                            if (knownDigests[i3].equalsIgnoreCase(digest)) {
                                oldVersions.put((35 - i3) + (bucketSize * currentVersionCode), new Inner2(packageName, versionCode, versionName));
                                break;
                            }
                        }
                    } else if (versionCode <= currentVersionCode) {
                        oldVersions.put(((currentVersionCode - versionCode) * bucketSize) + olderCount, new Inner2(packageName, versionCode, versionName));
                        olderCount++;
                    }
                }
            } catch (IOException e) {
                WriteHelper.getL("???", e);
                String logMessage = oldVersions.size() == 0 ? "Un: what?" : "Un: drain owns recovery";
                WriteHelper.getD(logMessage);
                return;
            }
        }
        if (collectVersions) {
            ToolsHelper17.hashMap = versionsByPackage;
        }
        boolean firstRun = !isBoolean();
        WriteHelper.getD("Un: copy " + oldVersions.size());
        boolean prefsCopied = isCommit(oldVersions);
        if (MoreHelper.isU()) {
            String encodedVersions = getValueAt(oldVersions);
            if (prefsCopied) {
                WriteHelper.getD("Un: defer restart");
                MoreHelper.handleCommit2(1, encodedVersions);
                return;
            } else {
                WriteHelper.getD("Un: defer show");
                MoreHelper.handleCommit2(2, encodedVersions);
                return;
            }
        }
        if (MoreHelper.isN()) {
            WriteHelper.getD("Un: drain owns recovery");
            return;
        }
        if (prefsCopied) {
            WriteHelper.getD("Un: restart?");
            handleDeclaredFieldHelper(oldVersions);
        } else {
            WriteHelper.getD("Un: show");
            handleDeclaredFieldHelper2(oldVersions);
        }
        if (firstRun && isBoolean()) {
            WriteHelper.getD("Un: faq");
            ServiceDialogHelper.handleContext(Tools.getContext2());
        }
    }

    public static class AbsolutePathHelper_2 {
        public static void main(String[] args) {
            File[] files = new File(args[0]).listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file != null) {
                        System.out.println(file.getAbsolutePath());
                    }
                }
            }
        }
    }

    /** "Restart" button of the settings-imported dialog: marks the dialog handled and restarts the app. */
    static class ClickClickListener implements DialogInterface.OnClickListener {

        final boolean[] zArr2;

        final DialogInterface.OnClickListener dialogInterface$OnClickListener2;

        ClickClickListener(boolean[] handled, DialogInterface.OnClickListener restartListener) {
            this.zArr2 = handled;
            this.dialogInterface$OnClickListener2 = restartListener;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            this.zArr2[0] = true;
            this.dialogInterface$OnClickListener2.onClick(dialog, which);
        }
    }

    /** "Skip" button of the settings-imported dialog: goes on with the old-version uninstall prompt. */
    static class ClickListener implements DialogInterface.OnClickListener {

        final DeclaredFieldHelper eVar2;

        final Runnable runnable2;

        final boolean[] zArr2;

        ClickListener(DeclaredFieldHelper oldVersions, Runnable onDone, boolean[] handled) {
            this.eVar2 = oldVersions;
            this.runnable2 = onDone;
            this.zArr2 = handled;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            WriteHelper.getD("Un: no");
            if (SkipHelper.isFoundOldVersion(this.eVar2, this.runnable2)) {
                this.zArr2[0] = true;
            }
        }
    }

    /** "OK" of the need-uninstall message: opens the system uninstall screen for the package. */
    static class ClickListener2 implements DialogInterface.OnClickListener {

        final Runnable runnable2;

        final String text;

        ClickListener2(Runnable onDone, String packageName) {
            this.runnable2 = onDone;
            this.text = packageName;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            WriteHelper.getD(this.runnable2 + ": 120");
            SkipHelper.isStartActivity(this.text);
            WriteHelper.getD(this.runnable2 + ": 130");
        }
    }

    /** Runs the completion callback when the restart dialog is dismissed without being handled. */
    static class DismissListener implements DialogInterface.OnDismissListener {

        final boolean[] zArr2;

        final Runnable runnable2;

        DismissListener(boolean[] handled, Runnable onDone) {
            this.zArr2 = handled;
            this.runnable2 = onDone;
        }

        @Override
        public void onDismiss(DialogInterface dialog) {
            if (this.zArr2[0]) {
                return;
            }
            this.runnable2.run();
        }
    }

    /** Runs the completion callback when the old-version dialog is dismissed. */
    static class DismissListener2 implements DialogInterface.OnDismissListener {

        final Runnable runnable2;

        DismissListener2(Runnable onDone) {
            this.runnable2 = onDone;
        }

        @Override
        public void onDismiss(DialogInterface dialog) {
            this.runnable2.run();
        }
    }

    static class GgNoopInputStream2 extends InputStream {

        private final InputStream inputStream2;

        private int intValue = 0;

        private int intValue2 = 0;

        private final byte[] byteArray = new byte[512];

        public GgNoopInputStream2(InputStream inputStream) {
            this.inputStream2 = inputStream;
        }

        public String getA() {
            StringBuilder dump;
            String headPart;
            String header = "buf[" + this.intValue + "]: ";
            if (this.intValue <= this.byteArray.length) {
                dump = new StringBuilder();
                dump.append(header);
                headPart = new String(this.byteArray, 0, this.intValue2);
            } else {
                dump = new StringBuilder();
                dump.append(header);
                byte[] byteArray = this.byteArray;
                int offset = this.intValue2;
                dump.append(new String(byteArray, offset, byteArray.length - offset));
                headPart = new String(this.byteArray, 0, this.intValue2);
            }
            dump.append(headPart);
            return dump.toString();
        }

        @Override
        public int available() {try {

            return this.inputStream2.available();
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        @Override
        public void close() throws IOException {
            this.inputStream2.close();
        }

        public boolean equals(Object obj) {
            return this.inputStream2.equals(obj);
        }

        public int hashCode() {
            return this.inputStream2.hashCode();
        }

        @Override
        public void mark(int readlimit) {
            this.inputStream2.mark(readlimit);
        }

        @Override
        public boolean markSupported() {
            return this.inputStream2.markSupported();
        }

        @Override
        public int read() throws IOException {
            int value = this.inputStream2.read();
            if (value > 0) {
                this.intValue++;
                byte[] byteArray = this.byteArray;
                int pos = this.intValue2;
                byteArray[pos] = (byte) value;
                this.intValue2 = (pos + 1) % byteArray.length;
            }
            return value;
        }

        @Override
        public void reset() throws IOException {
            this.inputStream2.reset();
        }

        @Override
        public long skip(long n) {try {

            return this.inputStream2.skip(n);
    } catch (Throwable e) {
        throw GgNoop.<RuntimeException>rethrow(e);
    }
        }

        public String toString() {
            return this.inputStream2.toString();
        }
    }

    /** Old-version dialog buttons: "Skip" remembers this exact list, "Yes" starts uninstalling the old builds. */
    static class ToolsClickListener implements DialogInterface.OnClickListener {

        final int intValue;

        final DeclaredFieldHelper eVar2;

        ToolsClickListener(int skipHash, DeclaredFieldHelper oldVersions) {
            this.intValue = skipHash;
            this.eVar2 = oldVersions;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            if (which == -3) {
                new ToolsHelper7().putInt("skip-old", this.intValue).commit();
                return;
            }
            boolean uninstallStarted = false;
            for (int i = 0; i < this.eVar2.size(); i++) {
                String packageName = ((Inner2) this.eVar2.valueAt(i)).text;
                if (Tools.isE1(packageName) && SkipHelper.isStartActivity(packageName)) {
                    uninstallStarted = true;
                }
            }
            if (uninstallStarted) {
                MoreHelper.runH();
            } else {
                MoreHelper.runE();
            }
        }
    }

    /** Another installed GameGuardian build: package name, version code and version name. */
    static class Inner2 {

        String text;

        int intValue;

        String text2;

        public Inner2(String packageName, int versionCode, String versionName) {
            this.text = packageName;
            this.intValue = versionCode;
            this.text2 = versionName;
        }
    }

}

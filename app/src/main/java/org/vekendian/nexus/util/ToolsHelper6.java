package org.vekendian.nexus.util;

import android.content.res.Resources;
import android.system.ErrnoException;
import android.system.Os;


import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import android.content.DialogInterface;
import android.content.Intent;
import org.vekendian.nexus.R;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.InOut;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.MainActivityHelper;
import org.vekendian.nexus.core.ManualInstallHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.system.process.ProcessBuilder;


public class ToolsHelper6 {

    private static volatile String text = null;

    private static volatile String text2 = null;

    private static volatile int intValue = 100;

    private static volatile char charValue = 'i';

    private static volatile char charValue2 = 'g';

    public static StringBuilder stringBuilder = new StringBuilder();
    public static StringBuilder stringBuilder2 = new StringBuilder();

    private final String text3 = getAbsolutePath2();

    private static void handleExists(ArrayList candidates, String baseDir, String hiddenDirName, boolean mustExist) {
        File file = new File(baseDir);
        if (!mustExist || file.exists()) {
            candidates.add(new File(baseDir + "/files", hiddenDirName));
            candidates.add(new File(baseDir + "/cache", hiddenDirName));
            candidates.add(new File(baseDir + "/files"));
            candidates.add(new File(baseDir + "/cache"));
            candidates.add(file);
        }
    }

    private static void handleB(char libId) {
        handleAbsolutePath(Character.toString(libId));
    }

    private static void handleAbsolutePath(String libId) {
        File file = new File(getAbsolutePath(), getR(libId));
        if (file.isFile()) {
            return;
        }
        WriteHelper.getD("Extract file " + file);
        Resources resources = Tools.getContext2().getResources();
        int id = DHelper.getD2("ydw" + libId, "raw");
        if (id == 0) {
            WriteHelper.getD("Nothing extract file " + libId + ' ' + file.getAbsolutePath());
            return;
        }
        try {
            byte[] buffer = new byte[8192];
            InputStream input = resources.openRawResource(id);
            FileOutputStream output = new FileOutputStream(file);
            while (true) {
                int len = input.read(buffer);
                if (len <= 0) {
                    output.close();
                    input.close();
                    return;
                }
                output.write(buffer, 0, len);
            }
        } catch (Throwable e) {
            WriteHelper.getG("Failed extract file " + libId + ' ' + file.getAbsolutePath(), e);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0017. Please report as an issue. */
    private void handleD(char libId) {
        handleB(libId);
        try {
            if (libId == '5') {
                /*
                 * The 64 bit arm daemon (arch 105) needs the full helper set:
                 * lib5/lib08/lib6/libg/libl come first and the block falls
                 * through into the '7'/'8' block, so lib9, libh and libn are
                 * extracted as well.  lib9.so holds the hook payload the daemon
                 * copies for the new style speed hack - without it the daemon
                 * aborts the hook with error 107 and the speed panel reports
                 * "this process does not support speed hack".
                 */
                handleAbsolutePath("08");
                handleB('6');
                handleB('g');
                charValue2 = 'g';
                handleB('l');
                handleB('9');
                handleB('h');
                charValue = 'h';
                handleB('n');
            } else if (libId == '7' || libId == '8') {
                handleB('9');
                handleB('h');
                charValue = 'h';
                handleB('n');
            } else if (libId == 'a' || libId == 'b') {
                handleB('d');
                handleB('i');
                charValue = 'i';
                handleB('o');
            } else if (libId == '0' || libId == '1') {
                handleB('3');
                handleB('e');
                charValue = 'e';
                handleB('j');
            } else if (libId == '2') {
                handleAbsolutePath("01");
                handleB('4');
                handleB('f');
                charValue2 = 'f';
                handleB('k');
                /* the '2' block falls through into the '0'/'1' block */
                handleB('3');
                handleB('e');
                charValue = 'e';
                handleB('j');
            }
            Tools.handleAbsolutePath("sh", new File(Tools.getMkdirs2(), "sh.jar"));
        } catch (Throwable e) {
            WriteHelper.getL("JVM fail", e);
        }
    }

    private int getExitValue(String path) {
        Tools.isCanExecute(path);
        for (int i = 0; i < 2; i++) {
            try {                if (GgNoop.never) {
                        throw new IOException();
                    }

                String[] command = new String[2];
                command[0] = Tools.getReplace(path);
                command[1] = Config.vSpaceReal ? Config.vSpaceHostPackage : "1";
                Process process = Tools.getProcess(command);
                if (Tools.isBooleanValue(process, 30)) {
                    return process.exitValue();
                }
                throw new RuntimeException("timeout: 30");
            } catch (IOException e) {
                if (i == 0) {
                    try {
                        String message = e.getMessage();
                        if (message != null && message.indexOf("denied") != -1) {
                            Tools.handleChmod2(path, "0755");
                        }
                    } catch (Throwable e2) {
                        WriteHelper.getS("getArch: " + path, e2);
                        stringBuilder2.append(e2.toString());
                        return 100;
                    }
                }
                throw new RuntimeException(e);
            }
        }
        return 100;
    }

    /**
     * Arch probe of one helper binary.
     *
     * <p>The original dex lets the {@link java.io.IOException} of a failed
     * exec escape the probe (e0.smali: {@code :catch_0 -> :cond_2 -> throw}).
     * A helper that was built for another ABI cannot be started at all - the
     * kernel refuses the exec with error=13 - so on every device that is not
     * x86_64 the first entry of the list ('2') would abort the whole
     * selection.  The reconstruction keeps the probe but turns the failure
     * into "this lib is not the one of this device", which is what the loop
     * around it expects: the helper of the ABI the device runs is the one
     * that starts and reports its arch code (101..105).</p>
     */
    private int getE0(String path, char libId) {
        try {
            return getExitValue(path);
        } catch (Throwable e) {
            WriteHelper.getD("getArch " + libId + " failed: " + e);
            stringBuilder2.append(libId);
            stringBuilder2.append(": exec failed\n");
            return -1;
        }
    }

    public static int getF() {
        getH();
        return intValue;
    }

    public static String getAbsolutePath() {
        if (text2 == null) {
            File dir = getParentFile();
            if (dir == null) {
                dir = Tools.getMkdirs2();
            }
            text2 = getExists(dir.getAbsolutePath());
        }
        return text2;
    }

    public static String getH() {
        if (text == null) {
            text = new ToolsHelper6().text3;
        }
        return text;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x0053, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x008e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00d0, please report this as an issue */
    private String getAbsolutePath2() {
        String libId;
        File libFile;
        int arch;
        char[] libIds = {0, '2', '1', '5', '8', 'b', '0', '7', 'a'};
        String libDir = getAbsolutePath();
        boolean is64Bit = true;
        char fixerState = (Config.inVirtualSpace && (Config.byteValue == 1 || (Config.byteValue == 0 && Config.vSpaceHostPackage.contains("64")))) ? (char) 0 : (char) 2;
        for (int i = 0; i < libIds.length; i++) {
            if (i == 0) {
                for (int j = 1; j < libIds.length; j++) {
                    if (new File(libDir, getQ(libIds[j])).exists()) {
                        libIds[0] = libIds[j];
                        break;
                    }
                }
                if (libIds[0] == 0) {
                    continue;
                } else {
                    stringBuilder2.append(libIds[i]);
                    stringBuilder2.append(": ");
                    libId = "0" + libIds[i];
                    libFile = new File(libDir, getR(libId));
                    if (!libFile.isFile()) {
                        handleAbsolutePath(libId);
                    }
                    if (libFile.isFile()) {
                        stringBuilder.append(libIds[i]);
                            arch = getE0(libFile.getAbsolutePath(), libIds[i]);
                            if (isO(libIds[i], arch)) {
                            if (arch != 105 && arch != 102) {
                                is64Bit = false;
                            }
                            InOut.handleP(is64Bit);
                            stringBuilder = new StringBuilder(0);
                            stringBuilder2 = new StringBuilder(0);
                            String daemonPath = new File(libDir, getQ(libIds[i])).getAbsolutePath();
                            WriteHelper.getD("Daemon: " + daemonPath);
                            intValue = arch;
                            handleD(libIds[i]);
                            Tools.isCanExecute(daemonPath);
                            return daemonPath;
                        }
                        WriteHelper.getD("getArch " + libIds[i] + ' ' + arch);
                        stringBuilder2.append("; ");
                        stringBuilder2.append(arch);
                        stringBuilder2.append('\n');
                        if (fixerState != 0 && (arch & 127) < 100) {
                            fixerState = 1;
                        }
                    } else {
                        stringBuilder2.append(libFile);
                        stringBuilder2.append(" NF.\n");
                        WriteHelper.getD("Not a file " + libFile + ' ' + libFile.getAbsolutePath());
                    }
                }
            } else {
                stringBuilder2.append(libIds[i]);
                stringBuilder2.append(": ");
                libId = "0" + libIds[i];
                libFile = new File(libDir, getR(libId));
                if (!libFile.isFile()) {
                    handleAbsolutePath(libId);
                }
                if (libFile.isFile()) {
                    stringBuilder.append(libIds[i]);
                    arch = getE0(libFile.getAbsolutePath(), libIds[i]);
                    if (isO(libIds[i], arch)) {
                        if (arch != 105 && arch != 102) {
                            is64Bit = false;
                        }
                        InOut.handleP(is64Bit);
                        stringBuilder = new StringBuilder(0);
                        stringBuilder2 = new StringBuilder(0);
                        String daemonPath = new File(libDir, getQ(libIds[i])).getAbsolutePath();
                        WriteHelper.getD("Daemon: " + daemonPath);
                        intValue = arch;
                        handleD(libIds[i]);
                        Tools.isCanExecute(daemonPath);
                        return daemonPath;
                    }
                    WriteHelper.getD("getArch " + libIds[i] + ' ' + arch);
                    stringBuilder2.append("; ");
                    stringBuilder2.append(arch);
                    stringBuilder2.append('\n');
                    if (fixerState != 0 && (arch & 127) < 100) {
                        fixerState = 1;
                    }
                } else {
                    stringBuilder2.append(libFile);
                    stringBuilder2.append(" NF.\n");
                    WriteHelper.getD("Not a file " + libFile + ' ' + libFile.getAbsolutePath());
                }
            }
        }
        if (fixerState == 1) {
            try {
                File fixerDir = new File(Tools.getSubstring());
                if (isExists(fixerDir)) {
                    fixerDir = Tools.getContext2().getExternalCacheDir();
                    if (isExists(fixerDir)) {
                        fixerDir = Tools.getContext2().getExternalFilesDir(null);
                        if (isExists(fixerDir)) {
                            fixerDir = new File("/sdcard");
                        }
                    }
                }
                File fixerApk = new File(fixerDir, "gg_fixer.apk");
                if (fixerApk.exists()) {
                    fixerApk.delete();
                }
                Tools.handleAbsolutePath("fx", fixerApk);
                LooperHelper.handleRunnable3(new ToolsHelperFixItTask_2(this, fixerApk));
            } catch (Throwable e) {
                WriteHelper.getS("Failed extract fx", e);
            }
        }
        stringBuilder.append(';');
        String libDirArg = Tools.getReplace(libDir);
        String[] lsCommand = {"ls", "-l", libDirArg};
        try {
            stringBuilder2.append("\n\n");
            stringBuilder2.append("ls -l ");
            stringBuilder2.append(libDirArg);
            stringBuilder2.append(":\n");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Tools.getProcess(lsCommand).getInputStream()));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.indexOf("lib") != -1 && line.indexOf(".so") != -1) {
                    WriteHelper.getD("ls: " + line);
                    stringBuilder2.append(line);
                    stringBuilder2.append('\n');
                }
            }
            bufferedReader.close();
        } catch (Exception e) {
            WriteHelper.getS("ls: " + libDirArg, e);
            stringBuilder2.append(e);
            stringBuilder2.append('\n');
        }
        stringBuilder2.append('\n');
        return "no_binary_for_your_arch";
    }

    private static File getParentFile() {
        File filesDir = Tools.getFile2();
        File cacheDir = Tools.getFile();
        String hiddenDirName = Tools.getEdit();
        ArrayList<File> candidates = new ArrayList(64);
        candidates.add(Tools.getMkdirs2());
        candidates.add(Tools.getMkdirs());
        candidates.add(filesDir);
        candidates.add(cacheDir);
        candidates.add(new File(filesDir.getParentFile(), hiddenDirName));
        candidates.add(new File(cacheDir.getParentFile(), hiddenDirName));
        candidates.add(filesDir.getParentFile());
        candidates.add(cacheDir.getParentFile());
        String filesPath = filesDir.getAbsolutePath();
        String userId = filesPath.startsWith("/data/user/") ? filesPath.split("/", -1)[3] : "0";
        String dataRoot = filesPath.startsWith("/data/user/") ? "/data/user/" + userId + "/" : "/data/data/";
        if (Config.vSpaceReal) {
            String hostDataDir = dataRoot + Config.vSpaceHostPackage;
            StringBuilder sb = new StringBuilder();
            sb.append(hostDataDir);
            sb.append("/parallel_intl/0/");
            String ownPackage = MainActivityHelper.TEXT3;
            sb.append(ownPackage);
            handleExists(candidates, sb.toString(), hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/parallel_lite/0/" + ownPackage, hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/parallel_pro/0/" + ownPackage, hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/virtual/data/user/0/" + ownPackage, hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/gaia/data/user/0/" + ownPackage, hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/com.vmos.glb/osimg/r/ot01/data/data/" + ownPackage, hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/mopen/data/user/0/" + ownPackage, hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/vbox/data/user/0/" + ownPackage, hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/sandboxdata/" + ownPackage, hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/gameplugins/" + ownPackage, hiddenDirName, true);
            handleExists(candidates, hostDataDir + "/Plugin/0/" + ownPackage + "/data/" + ownPackage, hiddenDirName, true);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("/data/user_de/");
            sb2.append(userId);
            sb2.append("/");
            sb2.append(Config.vSpaceHostPackage);
            handleExists(candidates, sb2.toString(), hiddenDirName, false);
            handleExists(candidates, hostDataDir, hiddenDirName, false);
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(dataRoot);
            String ownPackage = MainActivityHelper.TEXT3;
            sb3.append(ownPackage);
            handleExists(candidates, sb3.toString(), hiddenDirName, false);
            handleExists(candidates, "/data/user_de/" + userId + "/" + ownPackage, hiddenDirName, false);
            candidates.add(new File("/data/data"));
            candidates.add(new File("/data"));
        }
        for (File candidate : candidates) {
            if (candidate != null) {
                if (!candidate.exists()) {
                    candidate.mkdirs();
                }
                if (candidate.exists()) {
                    return candidate;
                }
                try {
                    String path = candidate.getAbsolutePath();
                    try {
                        if ((Os.stat(path).st_mode & 16384) != 0) {
                            return candidate;
                        }
                    } catch (Exception e) {
                        WriteHelper.getS(e instanceof ErrnoException ? "Errno for path '" + path + "': " + ((ErrnoException) e).errno : "Exception for path '" + path + "'", e);
                    }
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
        }
        WriteHelper.getP("Failed get dir for fix");
        return null;
    }

    public static String getK(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("/lib");
        sb.append(z ? charValue2 : charValue);
        sb.append(".so");
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:18:0x0044  */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x0051, please report this as an issue */
    public static void runAbsolutePath() {
        char[] libIds = {0, 'q', 'p', 'r', 's', 't'};
        String libDir = getAbsolutePath();
        for (int i = 0; i < libIds.length; i++) {
            if (i == 0) {
                for (int j = 1; j < libIds.length; j++) {
                    if (new File(libDir, getQ(libIds[j])).exists()) {
                        libIds[0] = libIds[j];
                        break;
                    }
                }
                if (libIds[0] == 0) {
                    continue;
                }
            }
            File libFile = new File(libDir, getQ(libIds[i]));
            if (!libFile.isFile()) {
                handleB(libIds[i]);
            }
            if (!libFile.isFile()) {
                WriteHelper.getD("Not a file " + libFile + ' ' + libFile.getAbsolutePath());
                continue;
            }
            try {
                System.load(libFile.getAbsolutePath());
                try {
                    ProcessBuilder.loaded();
                    return;
                } catch (Throwable e) {
                    WriteHelper.getG("Failed check " + libFile + ' ' + libFile.getAbsolutePath(), e);
                }
            } catch (Throwable e) {
                WriteHelper.getG("Failed load " + libFile + ' ' + libFile.getAbsolutePath(), e);
            }
        }
    }

    public static boolean isM() {
        return getF() == 105;
    }

    private boolean isExists(File file) {
        if (file == null) {
            return true;
        }
        if (file.exists()) {
            return false;
        }
        file.mkdirs();
        return !file.exists();
    }

    private boolean isO(char libId, int arch) {
        if (libId != '5') {
            if (libId != '7') {
                if (libId != '8') {
                    if (libId != 'a') {
                        if (libId != 'b') {
                            switch (libId) {
                                case '0':
                                    if (101 != arch) {
                                        return false;
                                    }
                                    break;
                                case '1':
                                    if (101 != arch) {
                                        return false;
                                    }
                                    break;
                                case '2':
                                    if (102 != arch) {
                                        return false;
                                    }
                                    break;
                                default:
                                    throw new RuntimeException("Unknown lib: " + libId);
                            }
                        } else if (103 != arch) {
                            return false;
                        }
                    } else if (103 != arch) {
                        return false;
                    }
                } else if (104 != arch) {
                    return false;
                }
            } else if (104 != arch) {
                return false;
            }
        } else if (105 != arch) {
            return false;
        }
        return true;
    }

    public static boolean isP() {
        int arch = getF();
        return arch == 101 || arch == 102;
    }

    private static String getQ(char libId) {
        return getR(Character.toString(libId));
    }

    private static String getR(String libId) {
        return "lib" + libId + ".so";
    }

    private static String getExists(String parent) {
        char[] libIds = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'd'};
        for (int i = 0; i < 13; i++) {
            File libFile = new File(parent, getQ(libIds[i]));
            if (libFile.exists()) {
                String libPath = libFile.getAbsolutePath();
                if (!Tools.isCanExecute(libPath)) {
                    WriteHelper.getD("Can not execute " + libPath);
                }
            }
        }
        return parent;
    }

    static class ToolsHelperFixItTask_2 implements Runnable {

        final File file2;

        final ToolsHelper6 e0Var2;

        ToolsHelperFixItTask_2(ToolsHelper6 daemonLocator, File fixerApk) {
            this.e0Var2 = daemonLocator;
            this.file2 = fixerApk;
        }

        @Override
        public void run() {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setMessage(Tools.getConfigNumberLocale(DHelper.getF(R.string.need_fixer), this.file2.getAbsolutePath())).setPositiveButton(DHelper.getF(R.string.fix_it), new ToolsHelperClickListener_2(this)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
        }

        static class ToolsHelperClickListener_2 implements DialogInterface.OnClickListener {

            final ToolsHelperFixItTask_2 e0_a2;

            ToolsHelperClickListener_2(ToolsHelperFixItTask_2 fixItTask) {
                this.e0_a2 = fixItTask;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                for (Intent intent : ManualInstallHelper.getAddFlags(this.e0_a2.file2)) {
                    try {
                        Tools.getContext2().startActivity(intent);
                        return;
                    } catch (Throwable e) {
                        WriteHelper.getThrowable(e);
                    }
                }
            }
        }

    }

}

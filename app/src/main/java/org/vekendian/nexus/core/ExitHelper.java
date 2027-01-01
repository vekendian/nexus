package org.vekendian.nexus.core;

import android.content.DialogInterface;

import org.vekendian.nexus.R;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Exchanger;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import android.os.Handler;
import android.app.AlertDialog;
import android.os.Build;

import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.SettingsListAdapter;
import org.vekendian.nexus.data.ContainerArrays;
import org.vekendian.nexus.script.Script;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.service.MainServiceHelper;
import org.vekendian.nexus.service.MainServiceHelper2;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;
import org.vekendian.nexus.ui.listener.BusyDialogFailClickListener;
import org.vekendian.nexus.ui.listener.ClickListenerP0;
import org.vekendian.nexus.ui.listener.HookTableEditor;
import org.vekendian.nexus.ui.listener.UnrandomizerAction;
import org.vekendian.nexus.ui.view.RegionList;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper15;
import org.vekendian.nexus.util.ToolsHelper16;
import org.vekendian.nexus.util.ToolsHelper17;
import org.vekendian.nexus.util.ToolsHelper6;
import org.vekendian.nexus.util.ToolsHelper7;


public class ExitHelper {
    public static volatile boolean flag2 = false;
    public static volatile boolean flag3 = false;
    public static volatile boolean flag = false;
    static Inner5 exitHelper5;
    private static final List LIST = new ArrayList();
    private static boolean flag4 = true;
    static volatile String text = null;
    private static volatile String text2 = null;

    Inner5 exitHelper52 = null;

    Exchanger exchanger2 = new Exchanger();

    private volatile boolean flag5 = false;

    volatile int intValue = -1;

    volatile int intValue2 = -1;

    volatile String text3 = "???";
    private volatile int intValue3 = 0;
    private volatile int intValue4 = 0;
    private volatile long longValue = 0;
    private volatile long longValue2 = -1;
    private volatile long longValue3 = 0;
    Thread thread = new InOutThread(this, "mReaderThread");
    private volatile int intValue5 = 1;
    private volatile int intValue6 = 1;
    private volatile long longValue4 = 0;
    private final ArrayList arrayList3 = new ArrayList();
    private final ArrayList arrayList4 = new ArrayList();
    private final ArrayList arrayList5 = new ArrayList();
    long longValue5 = 0;
    private Integer integer = null;

    public final InOut inOut2 = new InOut();

    private int getClear(byte requestId) {
        NumberNameHelper4[] pending;
        ArrayList queue = this.arrayList5;
        synchronized (queue) {
            try {
                pending = (NumberNameHelper4[]) queue.toArray(new NumberNameHelper4[queue.size()]);
                queue.clear();
                queue.trimToSize();
            } catch (Throwable e) {
                throw e;
            }
        }
        int length = pending.length;
        if (length != 0) {
            LooperHelper.handleRunnable4(new InOutTask20(this, pending, requestId));
        }
        return length;
    }

    private boolean[] getArray(int i) {
        return (i == 1 ? MainService.instance.timersEditor3 : MainService.instance.timersEditor2).getEnabledCells();
    }

    private String[] getAbsolutePath(boolean direct, String daemonPath, File workDir) {
        String[] args = new String[5];
        args[0] = daemonPath;
        args[1] = Tools.getC0();
        args[2] = workDir.getAbsolutePath();
        args[3] = getReplace();
        args[4] = Config.inVirtualSpace ? "1" : "0";
        if (direct) {
            return args;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("exec");
        for (int i = 0; i < 5; i++) {
            String arg = args[i];
            sb.append(' ');
            sb.append(arg);
        }
        return new String[]{sb.toString()};
    }

    static Inner2 getSort(List list, boolean z2) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            NumberNameHelper item = (NumberNameHelper) list.get(i);
            if (item != null) {
                arrayList.add(new Inner4(HelperE.getA(item.longValue, z2), item.intValue));
            }
        }
        Inner4[] sorted = (Inner4[]) arrayList.toArray(new Inner4[arrayList.size()]);
        Arrays.sort(sorted);
        ArrayList unique = new ArrayList(sorted.length);
        Inner4 previous = null;
        for (Inner4 current : sorted) {
            if (current != null) {
                if (previous == null || previous.longValue != current.longValue) {
                    unique.add(current);
                    previous = current;
                } else {
                    previous.intValue = current.intValue | previous.intValue;
                }
            }
        }
        int uniqueCount = unique.size();
        long[] addresses = new long[uniqueCount];
        int[] flags = new int[uniqueCount];
        int allFlags = 0;
        for (int i = 0; i < uniqueCount; i++) {
            Inner4 entry = (Inner4) unique.get(i);
            addresses[i] = entry.longValue;
            int itemFlags = entry.intValue;
            flags[i] = itemFlags;
            allFlags |= itemFlags;
        }
        Inner2 result = new Inner2(addresses, flags);
        result.intValue = allFlags & 127;
        return result;
    }

    private void runR0() {
        this.flag5 = false;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x030c A[Catch: all -> 0x033e, TryCatch #17 {all -> 0x033e, blocks: (B:151:0x02e9, B:152:0x0303, B:155:0x030c, B:159:0x0339, B:158:0x0317, B:162:0x0342), top: B:217:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0316  */
    /* JADX WARN: Code duplicated, block: B:158:0x0317 A[Catch: all -> 0x033e, TryCatch #17 {all -> 0x033e, blocks: (B:151:0x02e9, B:152:0x0303, B:155:0x030c, B:159:0x0339, B:158:0x0317, B:162:0x0342), top: B:217:0x02e9 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0367 A[Catch: all -> 0x0392, TryCatch #13 {all -> 0x0392, blocks: (B:163:0x034b, B:165:0x0367, B:178:0x0395, B:168:0x0370, B:170:0x037b, B:172:0x0381, B:174:0x038d, B:179:0x0398), top: B:210:0x034b }] */
    /* JADX WARN: Code duplicated, block: B:167:0x036f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0370 A[Catch: all -> 0x0392, TryCatch #13 {all -> 0x0392, blocks: (B:163:0x034b, B:165:0x0367, B:178:0x0395, B:168:0x0370, B:170:0x037b, B:172:0x0381, B:174:0x038d, B:179:0x0398), top: B:210:0x034b }] */
    /* JADX WARN: Code duplicated, block: B:170:0x037b A[Catch: all -> 0x0392, TryCatch #13 {all -> 0x0392, blocks: (B:163:0x034b, B:165:0x0367, B:178:0x0395, B:168:0x0370, B:170:0x037b, B:172:0x0381, B:174:0x038d, B:179:0x0398), top: B:210:0x034b }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0395 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public static String getAbsolutePath2(String str) {
/* gg-shared-throwable */ Throwable th = null;
        String str2;
        String str3;
        String str4;
        File file;
        String str5;
        String string = null;
        String blockDevice;
        String fsType;
        String str8;
        String str9;
        String typeField;
        StringBuilder copyScript;
        int i;
        String prefix;
        String string2;
        int i2 = 0;
        String parent;
        File file2;
        String parent2;
        String prefix2;
        String pathname = str;
        String str10 = "\n";
        try {
            File sourceFile = new File(pathname);
            if (!sourceFile.exists() || !sourceFile.canExecute()) {
                return null;
            }
            String name = sourceFile.getName();
            int i3 = 5;
            String[] installDirs = {"/system/bin", "/system/xbin", "/sbin/.magisk/mirror/data", "/sbin/.magisk/modules", "/sbin"};
            int i4 = 0;
            while (true) {
                String str16 = "exit";
                str3 = "; chmod 0755 ";
                if (i4 < i3) {
                    try {
                        File installedFile = new File(installDirs[i4], name);
                        if (installedFile.exists() && installedFile.canExecute() && sourceFile.length() == installedFile.length()) {
                            return installedFile.getAbsolutePath();
                        }
                        i4++;
                        i3 = 5;
                    } catch (Throwable e) {
                        th = e;
                        str4 = "/sbin";
                        str10 = "\n";
                        file = sourceFile;
                        str3 = "; chmod 0755 ";
                        string = null;
                        pathname = pathname;
                        str5 = "exit";
                    }
                } else {
                    try {
                        String[] mountLines = GgNoopHelper.getN("exec mount", 10).split("\n");
                        int length = mountLines.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                blockDevice = null;
                                fsType = null;
                                break;
                            }
                            int i6 = length;
                            String mountLine = mountLines[i5];
                            if (mountLine != null && mountLine.contains(" /system ")) {
                                String[] mountFields = mountLine.trim().split(" ");
                                int length2 = mountFields.length;
                                int i7 = 0;
                                String deviceField = null;
                                while (true) {
                                    if (i7 >= length2) {
                                        typeField = null;
                                        break;
                                    }
                                    String[] strArr2 = mountFields;
                                    typeField = mountFields[i7].trim();
                                    int i8 = length2;
                                    if (!"on".equals(typeField) && !"type".equals(typeField) && !"/system".equals(typeField)) {
                                        if (deviceField != null) {
                                            break;
                                        }
                                        deviceField = typeField;
                                    }
                                    i7++;
                                    length2 = i8;
                                    mountFields = strArr2;
                                }
                                fsType = typeField;
                                blockDevice = deviceField;
                                break;
                            }
                            i5++;
                            length = i6;
                            mountLines = mountLines;
                        }
                        if (blockDevice == null) {
                            return null;
                        }
                        StringBuilder remountScript = new StringBuilder();
                        str4 = "/sbin";
                        file = sourceFile;
                        try {
                            String[] strArr3 = new String[2];
                            try {
                                strArr3[0] = "rw";
                                strArr3[1] = "ro";
                                int i9 = 0;
                                for (int i10 = 2; i9 < i10; i10 = 2) {
                                    try {
                                        String mountMode = strArr3[i9];
                                        String[] strArr4 = strArr3;
                                        str8 = str16;
                                        try {
                                            String[] strArr5 = new String[4];
                                            try {
                                                strArr5[0] = "";
                                                strArr5[1] = "/system/bin/";
                                                int i11 = i9;
                                                strArr5[2] = "/system/xbin/";
                                                strArr5[3] = "/system/sbin/";
                                                int i12 = 0;
                                                for (int i13 = 4; i12 < i13; i13 = 4) {
                                                    try {
                                                        String binDir = strArr5[i12];
                                                        str9 = str3;
                                                        String[] strArr6 = strArr5;
                                                        try {
                                                            String[] strArr7 = new String[2];
                                                            try {
                                                                strArr7[0] = mountMode + ",remount";
                                                                strArr7[1] = "remount," + mountMode;
                                                                int i14 = 0;
                                                                while (i14 < 2) {
                                                                    String remountOption = strArr7[i14];
                                                                    String[] strArr8 = strArr7;
                                                                    String[] strArr9 = {null, fsType};
                                                                    String str22 = fsType;
                                                                    int i15 = 0;
                                                                    for (int i16 = 2; i15 < i16; i16 = 2) {
                                                                        String fsTypeArg = strArr9[i15];
                                                                        remountScript.append(binDir);
                                                                        String str24 = binDir;
                                                                        remountScript.append("mount -o ");
                                                                        remountScript.append(remountOption);
                                                                        if (fsTypeArg != null) {
                                                                            remountScript.append(" -t ");
                                                                            remountScript.append(fsTypeArg);
                                                                        }
                                                                        remountScript.append(" ");
                                                                        remountScript.append(blockDevice);
                                                                        remountScript.append(" /system; ");
                                                                        i15++;
                                                                        binDir = str24;
                                                                    }
                                                                    i14++;
                                                                    fsType = str22;
                                                                    strArr7 = strArr8;
                                                                }
                                                                i12++;
                                                                strArr5 = strArr6;
                                                                str3 = str9;
                                                            } catch (Throwable e) {
                                                                th = e;
                                                                pathname = str;
                                                                str10 = "\n";
                                                                str5 = str8;
                                                                str3 = str9;
                                                                string = null;
                                                                WriteHelper.getL("Failed remount 2 " + pathname + str10 + string, th);
                                                                copyScript = new StringBuilder();
                                                                i = 0;
                                                                while (i < 5) {
                                                                    parent2 = installDirs[i];
                                                                    prefix2 = str4;
                                                                    if (!parent2.startsWith(prefix2)) {
                                                                        File file5 = new File(parent2, name);
                                                                        copyScript.append("cp -f ");
                                                                        copyScript.append(pathname);
                                                                        copyScript.append(" ");
                                                                        copyScript.append(file5.getAbsolutePath());
                                                                        copyScript.append(str3);
                                                                        copyScript.append(file5.getAbsolutePath());
                                                                        copyScript.append("; ");
                                                                    }
                                                                    i++;
                                                                    str4 = prefix2;
                                                                }
                                                                prefix = str4;
                                                                copyScript.append(str5);
                                                                string2 = copyScript.toString();
                                                                String str25 = string2 + str10 + GgNoopHelper.getN(string2, 15);
                                                                for (i2 = 0; i2 < 5; i2++) {
                                                                    parent = installDirs[i2];
                                                                    if (!parent.startsWith(prefix)) {
                                                                        file2 = new File(parent, name);
                                                                        if (file2.exists()) {
                                                                            continue;
                                                                        }
                                                                    }
                                                                }
                                                                WriteHelper.getI("Failed remount 3 " + pathname + str10 + str25);
                                                                return null;
                                                            }
                                                        } catch (Throwable e) {
                                                            th = e;
                                                            pathname = str;
                                                            str10 = "\n";
                                                            str5 = str8;
                                                            str3 = str9;
                                                            string = null;
                                                            WriteHelper.getL("Failed remount 2 " + pathname + str10 + string, th);
                                                            copyScript = new StringBuilder();
                                                            i = 0;
                                                            while (i < 5) {
                                                                parent2 = installDirs[i];
                                                                prefix2 = str4;
                                                                if (!parent2.startsWith(prefix2)) {
                                                                    File file6 = new File(parent2, name);
                                                                    copyScript.append("cp -f ");
                                                                    copyScript.append(pathname);
                                                                    copyScript.append(" ");
                                                                    copyScript.append(file6.getAbsolutePath());
                                                                    copyScript.append(str3);
                                                                    copyScript.append(file6.getAbsolutePath());
                                                                    copyScript.append("; ");
                                                                }
                                                                i++;
                                                                str4 = prefix2;
                                                            }
                                                            prefix = str4;
                                                            copyScript.append(str5);
                                                            string2 = copyScript.toString();
                                                            String str26 = string2 + str10 + GgNoopHelper.getN(string2, 15);
                                                            while (i2 < 5) {
                                                                parent = installDirs[i2];
                                                                if (!parent.startsWith(prefix)) {
                                                                    file2 = new File(parent, name);
                                                                    if (file2.exists()) {
                                                                        continue;
                                                                    }
                                                                }
                                                            }
                                                            WriteHelper.getI("Failed remount 3 " + pathname + str10 + str26);
                                                            return null;
                                                        }
                                                    } catch (Throwable e) {
                                                        th = e;
                                                        str9 = str3;
                                                    }
                                                }
                                                String str27 = fsType;
                                                String str28 = str3;
                                                try {
                                                    remountScript.append("blockdev --set");
                                                    remountScript.append(mountMode);
                                                    remountScript.append(" ");
                                                    remountScript.append(blockDevice);
                                                    remountScript.append("; ");
                                                    if (mountMode.equals("rw")) {
                                                        int i17 = 0;
                                                        while (i17 < 5) {
                                                            String parent3 = installDirs[i17];
                                                            if (parent3.startsWith("/system")) {
                                                                File file7 = new File(parent3, name);
                                                                remountScript.append("cp -f ");
                                                                pathname = str;
                                                                try {
                                                                    remountScript.append(pathname);
                                                                    remountScript.append(" ");
                                                                    remountScript.append(file7.getAbsolutePath());
                                                                    str3 = str28;
                                                                    try {
                                                                        remountScript.append(str3);
                                                                        remountScript.append(file7.getAbsolutePath());
                                                                        remountScript.append("; ");
                                                                    } catch (Throwable e) {
                                                                        th = e;
                                                                        str10 = "\n";
                                                                        str5 = str8;
                                                                        string = null;
                                                                        WriteHelper.getL("Failed remount 2 " + pathname + str10 + string, th);
                                                                        copyScript = new StringBuilder();
                                                                        i = 0;
                                                                        while (i < 5) {
                                                                            parent2 = installDirs[i];
                                                                            prefix2 = str4;
                                                                            if (!parent2.startsWith(prefix2)) {
                                                                                File file8 = new File(parent2, name);
                                                                                copyScript.append("cp -f ");
                                                                                copyScript.append(pathname);
                                                                                copyScript.append(" ");
                                                                                copyScript.append(file8.getAbsolutePath());
                                                                                copyScript.append(str3);
                                                                                copyScript.append(file8.getAbsolutePath());
                                                                                copyScript.append("; ");
                                                                            }
                                                                            i++;
                                                                            str4 = prefix2;
                                                                        }
                                                                        prefix = str4;
                                                                        copyScript.append(str5);
                                                                        string2 = copyScript.toString();
                                                                        String str210 = string2 + str10 + GgNoopHelper.getN(string2, 15);
                                                                        while (i2 < 5) {
                                                                            parent = installDirs[i2];
                                                                            if (!parent.startsWith(prefix)) {
                                                                                file2 = new File(parent, name);
                                                                                if (file2.exists()) {
                                                                                    continue;
                                                                                }
                                                                            }
                                                                        }
                                                                        WriteHelper.getI("Failed remount 3 " + pathname + str10 + str210);
                                                                        return null;
                                                                    }
                                                                } catch (Throwable e) {
                                                                    th = e;
                                                                    str3 = str28;
                                                                    str10 = "\n";
                                                                    str5 = str8;
                                                                    string = null;
                                                                    WriteHelper.getL("Failed remount 2 " + pathname + str10 + string, th);
                                                                    copyScript = new StringBuilder();
                                                                    i = 0;
                                                                    while (i < 5) {
                                                                        parent2 = installDirs[i];
                                                                        prefix2 = str4;
                                                                        if (!parent2.startsWith(prefix2)) {
                                                                            File file9 = new File(parent2, name);
                                                                            copyScript.append("cp -f ");
                                                                            copyScript.append(pathname);
                                                                            copyScript.append(" ");
                                                                            copyScript.append(file9.getAbsolutePath());
                                                                            copyScript.append(str3);
                                                                            copyScript.append(file9.getAbsolutePath());
                                                                            copyScript.append("; ");
                                                                        }
                                                                        i++;
                                                                        str4 = prefix2;
                                                                    }
                                                                    prefix = str4;
                                                                    copyScript.append(str5);
                                                                    string2 = copyScript.toString();
                                                                    String str211 = string2 + str10 + GgNoopHelper.getN(string2, 15);
                                                                    while (i2 < 5) {
                                                                        parent = installDirs[i2];
                                                                        if (!parent.startsWith(prefix)) {
                                                                            file2 = new File(parent, name);
                                                                            if (file2.exists()) {
                                                                                continue;
                                                                            }
                                                                        }
                                                                    }
                                                                    WriteHelper.getI("Failed remount 3 " + pathname + str10 + str211);
                                                                    return null;
                                                                }
                                                            } else {
                                                                str3 = str28;
                                                            }
                                                            i17++;
                                                            str28 = str3;
                                                        }
                                                    }
                                                    i9 = i11 + 1;
                                                    pathname = str;
                                                    str3 = str28;
                                                    fsType = str27;
                                                    strArr3 = strArr4;
                                                    str16 = str8;
                                                } catch (Throwable e) {
                                                    th = e;
                                                    pathname = str;
                                                }
                                            } catch (Throwable e) {
                                                th = e;
                                                pathname = pathname;
                                                str3 = str3;
                                            }
                                        } catch (Throwable e) {
                                            th = e;
                                            str10 = "\n";
                                            str5 = str8;
                                            string = null;
                                            WriteHelper.getL("Failed remount 2 " + pathname + str10 + string, th);
                                            copyScript = new StringBuilder();
                                            i = 0;
                                            while (i < 5) {
                                                parent2 = installDirs[i];
                                                prefix2 = str4;
                                                if (!parent2.startsWith(prefix2)) {
                                                    File file10 = new File(parent2, name);
                                                    copyScript.append("cp -f ");
                                                    copyScript.append(pathname);
                                                    copyScript.append(" ");
                                                    copyScript.append(file10.getAbsolutePath());
                                                    copyScript.append(str3);
                                                    copyScript.append(file10.getAbsolutePath());
                                                    copyScript.append("; ");
                                                }
                                                i++;
                                                str4 = prefix2;
                                            }
                                            prefix = str4;
                                            copyScript.append(str5);
                                            string2 = copyScript.toString();
                                            String str212 = string2 + str10 + GgNoopHelper.getN(string2, 15);
                                            while (i2 < 5) {
                                                parent = installDirs[i2];
                                                if (!parent.startsWith(prefix)) {
                                                    file2 = new File(parent, name);
                                                    if (file2.exists()) {
                                                        continue;
                                                    }
                                                }
                                            }
                                            WriteHelper.getI("Failed remount 3 " + pathname + str10 + str212);
                                            return null;
                                        }
                                    } catch (Throwable e) {
                                        th = e;
                                        str8 = str16;
                                    }
                                }
                                pathname = pathname;
                                str3 = str3;
                                str5 = str16;
                                try {
                                    remountScript.append(str5);
                                    string = remountScript.toString();
                                    try {
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(string);
                                        str10 = "\n";
                                        try {
                                            sb3.append(str10);
                                            sb3.append(GgNoopHelper.getN(string, 15));
                                            string = sb3.toString();
                                            for (int i6 = 0; i6 < 5; i6++) {
                                                File file11 = new File(installDirs[i6], name);
                                                if (file11.exists() && file11.canExecute() && file.length() == file11.length()) {
                                                    return file11.getAbsolutePath();
                                                }
                                            }
                                            WriteHelper.getI("Failed remount 1 " + pathname + str10 + string);
                                            break;
                                        } catch (Throwable e) {
                                            th = e;
                                            WriteHelper.getL("Failed remount 2 " + pathname + str10 + string, th);
                                        }
                                    } catch (Throwable e) {
                                        th = e;
                                        str10 = "\n";
                                    }
                                } catch (Throwable e) {
                                    th = e;
                                    str10 = "\n";
                                    string = null;
                                }
                            } catch (Throwable e) {
                                th = e;
                                str5 = "exit";
                            }
                        } catch (Throwable e) {
                            th = e;
                            pathname = pathname;
                            str10 = "\n";
                            str3 = "; chmod 0755 ";
                            str5 = "exit";
                        }
                    } catch (Throwable e) {
                        th = e;
                        str4 = "/sbin";
                        file = sourceFile;
                    }
                    str5 = "exit";
                    string = null;
                }
                try {
                    WriteHelper.getL("Failed remount 2 " + pathname + str10 + string, th);
                } catch (Throwable e) {
                    th = e;
                    str2 = string;
                }
            }
            copyScript = new StringBuilder();
            i = 0;
            while (i < 5) {
                parent2 = installDirs[i];
                prefix2 = str4;
                if (!parent2.startsWith(prefix2)) {
                    File file12 = new File(parent2, name);
                    copyScript.append("cp -f ");
                    copyScript.append(pathname);
                    copyScript.append(" ");
                    copyScript.append(file12.getAbsolutePath());
                    copyScript.append(str3);
                    copyScript.append(file12.getAbsolutePath());
                    copyScript.append("; ");
                }
                i++;
                str4 = prefix2;
            }
            prefix = str4;
            copyScript.append(str5);
            string2 = copyScript.toString();
            try {
                String str213 = string2 + str10 + GgNoopHelper.getN(string2, 15);
                while (i2 < 5) {
                    parent = installDirs[i2];
                    if (!parent.startsWith(prefix)) {
                        file2 = new File(parent, name);
                        if (file2.exists() && file2.canExecute() && file.length() == file2.length()) {
                            return file2.getAbsolutePath();
                        }
                    }
                }
                WriteHelper.getI("Failed remount 3 " + pathname + str10 + str213);
                return null;
            } catch (Throwable e) {
                th = e;
                str2 = string2;
            }
        } catch (Throwable e) {
            th = e;
            pathname = pathname;
            str10 = "\n";
            str2 = null;
        }
        WriteHelper.getL("Failed remount 4 " + pathname + str10 + str2, th);
        return null;
    }

    public static String getReplace() {
        return ToolsHelper15.getUpdate(CollectDataToHelper.getC(), "S!H!A!-!3!8!4".replace("!", ""));
    }

    private void runC0() {
        MainService.instance.runQ();
        MainService.instance.runStart();
    }

    private static boolean isRead(Inner5 daemon, File fifoDir) throws IOException {
        boolean fifoOk = false;
        if (daemon == null || daemon.process2 == null) {
            return false;
        }
        InputStream inputStream = daemon.inputStream2;
        boolean started = isAvailable(daemon.inputStream3, "android-daemon err") && isAvailable(inputStream, "android-daemon out");
        if (!Config.inVirtualSpace && started) {
            new ToolsHelper7().putInt("root-ok", (int) (((1 * 16338.7f) - 183.7f) + 0.5f)).commit();
        }
        if (started) {
            int reply = inputStream.read();
            if (reply == 49 || reply == 48) {
                inputStream.read();
            }
            if (reply == 49) {
                try {
                    OutputStream daemonInput = daemon.outputStream2;
                    try {
                        WriteHelper.getD("IF 0");
                        FileInputStream fileInputStream = new FileInputStream(new File(fifoDir, "o"));
                        WriteHelper.getD("IF 1");
                        FileInputStream fileInputStream2 = new FileInputStream(new File(fifoDir, "e"));
                        WriteHelper.getD("IF 2");
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(fifoDir, "i"));
                        WriteHelper.getD("IF 3");
                        daemon.outputStream2 = fileOutputStream;
                        daemon.inputStream2 = fileInputStream;
                        daemon.inputStream3 = fileInputStream2;
                        fifoOk = true;
                    } catch (Throwable e) {
                        WriteHelper.getL("Fifo fail", e);
                    }
                    daemonInput.write(fifoOk ? 89 : 78);
                    daemonInput.write(10);
                    daemonInput.flush();
                    InOut.flag2 = fifoOk;
                } catch (Throwable e) {
                    WriteHelper.getL("Fifo fail 2", e);
                }
            } else if (reply != 48) {
                WriteHelper.getP("Odd fifo: " + reply);
            }
        }
        return started;
    }

    private static boolean isAvailable(InputStream inputStream, String marker) throws IOException {
        byte[] markerBytes = marker.getBytes();
        byte[] received = new byte[4096];
        WriteHelper.getD("Start: " + marker);
        int receivedCount = 0;
        int matched = 0;
        while (true) {
            int read = inputStream.read();
            if (read == -1) {
                break;
            }
            byte readByte = (byte) read;
            if (receivedCount >= 4096) {
                break;
            }
            int nextCount = receivedCount + 1;
            received[receivedCount] = readByte;
            if (readByte == markerBytes[matched]) {
                matched++;
                if (matched == markerBytes.length) {
                    WriteHelper.getD("Good: " + marker);
                    return true;
                }
            } else {
                matched = 0;
            }
            if (inputStream.available() == 0) {
                for (int i = 0; i < 30; i++) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                    if (inputStream.available() != 0) {
                        break;
                    }
                }
            }
            if (inputStream.available() == 0) {
                GgNoopHelper.text += "No more data: " + nextCount + '\n';
                receivedCount = nextCount;
                break;
            }
            receivedCount = nextCount;
        }
        String failure = "Fail: '" + marker + "' " + receivedCount + " '" + new String(received, 0, receivedCount) + '\'';
        GgNoopHelper.text += failure + '\n';
        WriteHelper.getD(failure);
        return false;
    }

    public static void handleStart(Runnable runnable) {
        List pending = LIST;
        synchronized (pending) {
            try {
                if (flag4) {
                    pending.add(runnable);
                } else {
                    new DaemonThread(runnable, "runAfterDaemonStart").start();
                }
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    static void runStart() {
        List pending = LIST;
        synchronized (pending) {
            try {
                flag4 = false;
                Iterator it = pending.iterator();
                while (it.hasNext()) {
                    new DaemonThread((Runnable) it.next(), "waitForDaemonStart").start();
                }
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    private int getClear2(byte requestId) {
        Object[] pending;
        ArrayList queue = this.arrayList3;
        synchronized (queue) {
            try {
                pending = queue.toArray(new Object[queue.size()]);
                queue.clear();
                queue.trimToSize();
            } catch (Throwable e) {
                throw e;
            }
        }
        int length = pending.length;
        if (length != 0) {
            LooperHelper.handleRunnable4(new InOutTask18(this, pending, requestId));
        }
        return length;
    }

    private void runAllocate() {
        if (this.flag5 && this.intValue > 0) {
            File stopFile = new File(Tools.getMkdirs2(), "stop.tmp");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(stopFile);
                fileOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(this.intValue).array());
                fileOutputStream.close();
                if (stopFile.renameTo(new File(Tools.getMkdirs2(), "stop"))) {
                    return;
                }
                WriteHelper.getS("Failed rename stop file: " + stopFile, new RuntimeException());
                this.flag5 = false;
                stopFile.delete();
            } catch (IOException e) {
                WriteHelper.getS("Failed make stop file: " + stopFile, e);
                this.flag5 = false;
            }
        }
    }

    private int getClear3(byte requestId) {
        NumberNameHelper4[] pending;
        ArrayList queue = this.arrayList4;
        synchronized (queue) {
            try {
                pending = (NumberNameHelper4[]) queue.toArray(new NumberNameHelper4[queue.size()]);
                queue.clear();
                queue.trimToSize();
            } catch (Throwable e) {
                throw e;
            }
        }
        int length = pending.length;
        if (length != 0) {
            LooperHelper.handleRunnable4(new InOutTask19(this, pending, requestId));
            if ((Config.intValue & 128) != 0 && !flag) {
                flag = true;
                LooperHelper.handleRunnable3(new BadSettingsTask(this));
            }
        }
        return length;
    }

    private void handleToHexString(byte requestId, long value, long maxValue, int i, int flags, long memoryFrom, long memoryTo, long limit) {
        long typedValue = NumberNameHelper.getToHexString(value, flags);
        long typedMaxValue = NumberNameHelper.getToHexString(maxValue, flags);
        WriteHelper.getD("sendSearchNumber: " + typedValue + "; " + typedMaxValue + " x" + i + " as " + Integer.toHexString(flags) + " in " + Long.toHexString(memoryFrom) + '-' + Long.toHexString(memoryTo) + ", " + Long.toString(limit));
        LooperHelper.handleRunnable4(new InOutTask17(this, requestId, typedValue, typedMaxValue, i, flags, memoryFrom, memoryTo, limit));
        BusyDialogFailClickListener.text = null;
    }

    private void handleZ0(byte requestId, long value, long maxValue, int flags, long memoryFrom, long memoryTo, long limit) {
        handleToHexString(requestId, value, maxValue, 0, flags, memoryFrom, memoryTo, limit);
    }

    public void handleBytes(byte requestId, String str) {
        byte[] bytes = str.getBytes();
        if (bytes.length == 0) {
            return;
        }
        if (bytes.length <= 4000) {
            LooperHelper.handleRunnable4(new InOutTask13(this, bytes, requestId));
            return;
        }
        WriteHelper.getI("path big: " + bytes.length + " > 4000");
    }

    public void runB() {
        handleC((byte) 0);
    }

    public void handleB0(String str) {
        handleBytes((byte) 0, str);
    }

    public void handleC(byte requestId) {
        if (getClear2(requestId) + getClear3(requestId) + getClear(requestId) > 0) {
            MainService.instance.runPostDelayed();
        }
    }

    public void handleC0(byte requestId, int i, String str, String str2) {
        LooperHelper.handleRunnable4(new InOutTask12(this, str, str2, requestId, i));
        handleAbsolutePath(requestId);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x008c A[PHI: r6
      0x008c: PHI (r6v5 java.lang.String) = (r6v4 java.lang.String), (r6v17 java.lang.String), (r6v18 java.lang.String) binds: [B:40:0x00a9, B:37:0x009b, B:31:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    public void handleFuzzyEqual(byte requestId, long delta, long deltaMax, int flags, int fuzzyMode, int i3, long memoryFrom, long memoryTo, long limit) {
        String formula;
        int labelRes;
        String label;
        String title;
        boolean isEqual;
        String description;
        int type = flags & 127;
        CharSequence typeName = NumberNameHelper.getCharSequence2(type);
        boolean isRange = (flags & 8388608) != 0;
        boolean noDelta = !isRange && delta == 0;
        String deltaText = NumberNameHelper.getTrim(0L, delta, type);
        if (isRange) {
            deltaText = deltaText + '~' + NumberNameHelper.getTrim(0L, deltaMax, type);
        }
        if (fuzzyMode == 67108864) {
            formula = "N > O+D";
            if (noDelta) {
                labelRes = R.string.fuzzy_larger;
                label = DHelper.getF(labelRes);
            } else {
                label = formula;
            }
            title = label;
            isEqual = false;
        } else if (fuzzyMode == 134217728) {
            formula = "N < O+D";
            if (noDelta) {
                labelRes = R.string.fuzzy_smaller;
                label = DHelper.getF(labelRes);
            } else {
                label = formula;
            }
            title = label;
            isEqual = false;
        } else if (fuzzyMode != 268435456) {
            if (this.intValue4 == 0) {
                this.intValue4 = i3;
            }
            this.intValue3 = i3 - 1;
            this.longValue = memoryFrom;
            this.longValue2 = memoryTo;
            this.longValue3 = limit;
            formula = "N = O+D";
            title = noDelta ? DHelper.getF(R.string.fuzzy_equal) : "N = O+D";
            isEqual = true;
        } else {
            formula = "N ≠ O+D";
            if (noDelta) {
                labelRes = R.string.fuzzy_inequal;
                label = DHelper.getF(labelRes);
            } else {
                label = formula;
            }
            title = label;
            isEqual = false;
        }
        if (noDelta) {
            description = title + " (" + formula.replace("+D", "") + ')';
        } else {
            description = title.replace("+D", " + (" + deltaText + ')');
        }
        CharSequence message = new ToolsHelper16().getSubstring("%s %s", description, typeName).getToArray();
        if (isEqual) {
            MainService.instance.handleLength(message, -1L, 1L, this.intValue4 - this.intValue3, this.intValue4, 0L);
        } else {
            MainService.instance.handleCharSequence(message);
        }
        handleZ0(requestId, delta, deltaMax, flags | Integer.MIN_VALUE | fuzzyMode, memoryFrom, memoryTo, limit);
    }

    public void handleD0(int i, String str, String str2) {
        handleC0((byte) 0, i, str, str2);
    }

    public void handleE(long delta, long deltaMax, int flags, int fuzzyMode, int i3, long memoryFrom, long memoryTo, long limit) {
        handleFuzzyEqual((byte) 0, delta, deltaMax, flags, fuzzyMode, i3, memoryFrom, memoryTo, limit);
    }

    public void handleE0(byte requestId) {
        handleF0(requestId, this.intValue5, this.intValue6);
    }

    public void handleSearchUnknownValue(byte requestId, int flags, long memoryFrom, long memoryTo, long limit) {
        MainService.instance.handleCharSequence(new ToolsHelper16().getSubstring("%s %s", DHelper.getF(R.string.search_unknown_value), NumberNameHelper.getCharSequence2(flags & 127)).getToArray());
        handleZ0(requestId, 0L, 0L, flags | Integer.MIN_VALUE, memoryFrom, memoryTo, limit);
    }

    public void handleF0(byte requestId, int i, int i2) {
        runC0();
        boolean[] array = getArray(0);
        long j = this.longValue4;
        this.intValue5 = i;
        this.intValue6 = i2;
        LooperHelper.handleRunnable4(new InOutTask5(this, requestId, array, i, i2, j));
        this.longValue4 = 0L;
    }

    public void runG() {
        handleH((byte) 0);
    }

    public void handleG0(byte requestId, int i) {
        runC0();
        LooperHelper.handleRunnable4(new InOutTask7(this, requestId, i, getArray(i)));
    }

    public void handleH(byte requestId) {
        handleU02(requestId, (byte) 57);
    }

    public void handleH0(int i) {
        handleG0((byte) 0, i);
    }

    public void handleI0(byte requestId, int i) {
        runC0();
        LooperHelper.handleRunnable4(new InOutTask9(this, requestId, i, getArray(i)));
    }

    public int getIntValue() {
        return this.intValue;
    }

    public void handleJ0(int i) {
        handleI0((byte) 0, i);
    }

    public void handleK0(byte requestId) {
        handleL0((byte) 0, requestId);
    }

    public void runL() {
        handleM((byte) 0);
    }

    public void handleL0(byte requestId, byte b3) {
        LooperHelper.handleRunnable4(new InOutTask23(this, requestId, b3));
    }

    public void handleM(byte requestId) {
        handleU02(requestId, (byte) 58);
    }

    public void handleN(byte requestId, long j, int i) {
        LooperHelper.handleRunnable4(new InOutTask11(this, requestId, j, i));
    }

    public void runStart2() {
        new FailedLoadThread(this, "DaemonLoader").start();
    }

    public void handleO(long j, int i) {
        handleN((byte) 0, j, i);
    }

    public Inner5 getDaemonFailed(String pathname) throws ExitHelperException {
        String remountedPath;
        try {
            boolean direct = Config.inVirtualSpace;
            File workDir = Tools.getMkdirs2();
            String[] command = getAbsolutePath(direct, pathname, workDir);
            boolean chmodDone = false;
            boolean remountTried = false;
            while (true) {
                String[] fifoNames = {"i", "o", "e"};
                for (int i = 0; i < 3; i++) {
                    new File(workDir, fifoNames[i]).delete();
                }
                if (direct) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("try: direct");
                    for (String str : command) {
                        sb.append(' ');
                        sb.append(str);
                    }
                    WriteHelper.getD(sb.toString());
                }
                Process process = direct ? Tools.getProcess(command) : GgNoopHelper.getContains(command[0], null, true);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Daemon process: ");
                sb2.append(process);
                sb2.append("; pid=");
                sb2.append(process == null ? "n/a" : Integer.valueOf(Tools.applyAccessible(process)));
                WriteHelper.getD(sb2.toString());
                Inner5 daemon = new Inner5();
                daemon.process2 = process;
                if (process != null) {
                    daemon.outputStream2 = process.getOutputStream();
                    daemon.inputStream2 = process.getInputStream();
                    daemon.inputStream3 = process.getErrorStream();
                }
                if (isRead(daemon, workDir)) {
                    exitHelper5 = daemon;
                    this.intValue2 = Tools.applyAccessible(process);
                    if (!isDaemonExited()) {
                        break;
                    }
                    LooperHelper.handleRunnable2(new PostDelayedTask(this));
                    return daemon;
                }
                if (!chmodDone) {
                    String testCommand = Tools.removeNewLinesChars("h{hf#lg");
                    WriteHelper.getD("Test 1 start");
                    if (direct) {
                        testCommand = "id";
                    }
                    GgNoopHelper.getRethrow2(testCommand, 45, direct ? "" : null);
                    GgNoopHelper.text = "";
                    WriteHelper.getD("Test 1 end");
                    Tools.handleChmod(new File(pathname), 493);
                    Tools.handleChmod2(pathname, "0755");
                    chmodDone = true;
                } else if (Config.inVirtualSpace) {
                    if (!direct) {
                        handleCheckInstall(pathname, chmodDone);
                        Thread.sleep(1000L);
                        String errorLog = GgNoopHelper.text + GgNoopHelper.getExitValue(process);
                        GgNoopHelper.text = errorLog;
                        WriteHelper.getD(errorLog);
                        MainActivity.daemonErrorShown = true;
                        WriteHelper.getI("Show error alert");
                        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.daemon_failed)).setMessage(DHelper.getF(R.string.failed_run_daemon) + "\n\n" + GgNoopHelper.text).setPositiveButton(DHelper.getF(R.string.exit), new ClickListenerP0(400)).setNeutralButton("SU", new ConfigListClickListener(this)).setNegativeButton(DHelper.getF(R.string.skip), (DialogInterface.OnClickListener) null));
                        return null;
                    }
                    command = getAbsolutePath(false, pathname, workDir);
                    direct = false;
                } else {
                    if (remountTried || (remountedPath = getAbsolutePath2(pathname)) == null) {
                        handleCheckInstall(pathname, chmodDone);
                        Thread.sleep(1000L);
                        String errorLog2 = GgNoopHelper.text + GgNoopHelper.getExitValue(process);
                        GgNoopHelper.text = errorLog2;
                        WriteHelper.getD(errorLog2);
                        MainActivity.daemonErrorShown = true;
                        WriteHelper.getI("Show error alert");
                        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.daemon_failed)).setMessage(DHelper.getF(R.string.failed_run_daemon) + "\n\n" + GgNoopHelper.text).setPositiveButton(DHelper.getF(R.string.exit), new ClickListenerP0(400)).setNeutralButton("SU", new ConfigListClickListener(this)).setNegativeButton(DHelper.getF(R.string.skip), (DialogInterface.OnClickListener) null));
                        return null;
                    }
                    command = getAbsolutePath(direct, remountedPath, workDir);
                    remountTried = true;
                }
            }
        } catch (ExitHelperException e) {
            throw e;
        } catch (Exception e) {
            WriteHelper.getL("" + e.getMessage(), e);
            Tools.handleJ1(e.getMessage());
        }
        return null;
    }

    public long getExchange(byte requestId, long address, int i) {
        if (!this.inOut2.isFlag4()) {
            return -1L;
        }
        LooperHelper.handleRunnable4(new InOutTask10(this, requestId, address, i));
        Exchanger exchanger = this.exchanger2;
        while (true) {
            try {
                GgNoopHelper6 reply = new GgNoopHelper6((byte[]) exchanger.exchange(null, 500L, TimeUnit.MILLISECONDS));
                reply.handlePosition(3);
                if (reply.getLong() == address) {
                    reply.handlePosition(4);
                    return reply.getLong2();
                }
                continue;
            } catch (InterruptedException unused) {
            } catch (TimeoutException e) {
                return -1L;
            } catch (Throwable e) {
                WriteHelper.getL("getMemoryContent failed", e);
                return -1L;
            }
        }
    }

    public void runP0() {
        handleSleep((byte) 0);
    }

    public long getQ(long address, int i) {
        return getExchange((byte) 0, address, i);
    }

    public void handleSleep(byte requestId) {
        LooperHelper.handleRunnable4(new InOutTask2(this, requestId));
        try {
            Thread.sleep(3L);
        } catch (InterruptedException unused) {
        }
    }

    public void handleR(byte requestId, int[] iArr, long[] jArr) {
        if (iArr.length == jArr.length) {
            LooperHelper.handleRunnable4(new InOutTask8(this, iArr, requestId, jArr));
            return;
        }
        throw new RuntimeException("Size mismatch: " + iArr.length + " != " + jArr.length);
    }

    public void handleArray(int[] iArr, long[] jArr) {
        handleR((byte) 0, iArr, jArr);
    }

    public void runT0() {
        handleU02((byte) 0, (byte) 51);
    }

    public void runU() {
        handleV((byte) 0);
    }

    public void handleU0(byte requestId, int i, long j, long j2, double d2, double d3) {
        runC0();
        LooperHelper.handleRunnable4(new InOutTask4(this, requestId, i, getArray(1), j, j2, d2, d3));
    }

    public void handleV(byte requestId) {
        handleU02(requestId, (byte) 56);
    }

    public void handleV0(int i, long j, long j2, double d2, double d3) {
        handleU0((byte) 0, i, j, j2, d2, d3);
    }

    public void runW() {
        handleX((byte) 0);
    }

    void handleArray2(boolean[] enabled) {
        InOut inOut = this.inOut2;
        for (boolean isEnabled : enabled) {
            inOut.handleS(isEnabled ? (byte) 1 : (byte) 0);
        }
    }

    public void handleX(byte requestId) {
        handleU02(requestId, (byte) 60);
    }

    public void handleY(byte requestId, int i, int i2, int i3, long j, long j2, long j3, int i4, long j4, int i5, int i6, int i7, double d2, int i8) {
        LooperHelper.handleRunnable4(new InOutTask6(this, requestId, i, i2, i3, j, j2, j3, i4, j4, i5, i6, i7, d2, i8));
    }

    public double getZ2() {
        return ((double) this.intValue5) / ((double) this.intValue6);
    }

    public void handleNumberNameHelper(NumberNameHelper item, int i) {
        Object entry = item;
        if (i != 0) {
            entry = new Inner3(item, i);
        }
        synchronized (this.arrayList3) {
            try {
                this.arrayList3.add(entry);
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    public CharSequence getDaemonBad() {
        int color;
        String symbol;
        String stateSymbol;
        int colorRes;
        if (this.inOut2.isFlag4()) {
            if (Config.inVirtualSpace) {
                color = Tools.getD0(R.color.daemon_user);
                symbol = "$";
            } else if (Config.vSpaceReal) {
                color = Tools.getD0(R.color.daemon_vroot);
                symbol = "@";
            } else {
                color = Tools.getD0(R.color.daemon_root);
                symbol = "#";
            }
            return Tools.applySpan(symbol, color);
        }
        Inner5 daemon = this.exitHelper52;
        if (daemon == null || daemon.process2 == null) {
            if (Config.inVirtualSpace) {
                stateSymbol = "!";
            } else {
                stateSymbol = Config.vSpaceReal ? "I" : "?";
            }
            colorRes = R.color.daemon_bad;
        } else {
            if (Config.inVirtualSpace) {
                stateSymbol = "V";
            } else {
                stateSymbol = Config.vSpaceReal ? "U" : "W";
            }
            colorRes = R.color.daemon_wait;
        }
        return Tools.applySpan(stateSymbol, Tools.getD0(colorRes));
    }

    public void handleNumberNameHelper2(NumberNameHelper4 h2Var) {
        synchronized (this.arrayList4) {
            try {
                this.arrayList4.add(h2Var);
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    public int getIntValue2() {
        return this.intValue2;
    }

    public void handleNumberNameHelper3(NumberNameHelper4 h2Var) {
        synchronized (this.arrayList5) {
            try {
                this.arrayList5.add(h2Var);
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    public void handleD(byte requestId, long j) {
        this.longValue4 += j;
        handleE0(requestId);
    }

    public boolean isDaemonFail() {
        boolean notReady = (flag2 || this.inOut2.isFlag4()) ? false : true;
        if (notReady) {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.daemon_fail)).setMessage(DHelper.getF(R.string.wait_daemon)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
        }
        return !notReady;
    }

    public void handleE2(long j) {
        handleD((byte) 0, j);
    }

    public boolean isDaemonExited() {
        Process process;
        Integer exitCode;
        String killReason;
        String report;
        Inner5 daemon = exitHelper5;
        if (daemon == null || (process = daemon.process2) == null) {
            return false;
        }
        try {
            exitCode = Integer.valueOf(process.exitValue());
        } catch (IllegalThreadStateException unused) {
            exitCode = null;
        }
        if (exitCode == null && text2 == null && text == null) {
            return true;
        }
        if (!MainActivity.daemonErrorShown && !ServiceDialogHelper.flag2) {
            if (exitCode == null || (!(exitCode.intValue() == 9 || exitCode.intValue() == 15 || exitCode.intValue() == 137) || Config.dataInRam == 0)) {
                killReason = null;
            } else {
                Config.getOption(R.id.config_ram).intValue6 = 0;
                Config.save();
                killReason = "Found SIGKILL/SIGTERM/SIGKILL_OOM: " + exitCode;
            }
            if (killReason != null) {
                WriteHelper.getI(killReason);
                LooperHelper.handleRunnable3(new MainServiceTask(this));
            }
            StringBuilder sb = new StringBuilder();
            int pid = Tools.applyAccessible(process);
            sb.append('\n');
            sb.append(this.text3);
            sb.append(" ( ");
            sb.append(android.os.Process.myPid());
            sb.append(" / ");
            sb.append(pid);
            sb.append(" / ");
            sb.append(this.intValue);
            sb.append(" )\n");
            sb.append(exitCode);
            sb.append(" / ");
            sb.append(text2);
            sb.append(" / ");
            sb.append(text);
            sb.append('\n');
            sb.append(MainService.instance.intValue4 / 1024);
            sb.append(" / ");
            sb.append(Tools.getMemoryInfo());
            sb.append(" / ");
            sb.append(MainService.instance.intValue3 / 1024);
            sb.append('\n');
            String str3 = ToolsHelper6.getH();
            sb.append(str3);
            sb.append('\n');
            sb.append(ToolsHelper15.getUpdate(str3, "S$H$A$-$3$8$4".replace("$", "")));
            sb.append('\n');
            File file = new File(str3);
            sb.append(file.length());
            sb.append('\n');
            sb.append(ToolsHelper15.getUpdate(file, "S#H#A#-#3#8#4".replace("#", "")));
            if (exitCode != null) {
                sb.append("\nOutput:\n");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(daemon.inputStream3));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            try {
                                sb.append(line);
                                sb.append('\n');
                            } catch (OutOfMemoryError e) {
                                WriteHelper.getS("Failed get err for daemon exit", e);
                                sb.append(e);
                                sb.append('\n');
                            }
                        } catch (IOException e) {
                            WriteHelper.getL("checkProcess", e);
                        }
                    } catch (OutOfMemoryError e) {
                        WriteHelper.getS("Failed get err for daemon exit", e);
                        sb.append(e);
                        sb.append('\n');
                    }
                }
            }
            sb.append("\nDEBUG:\n");
            sb.append(CollectDataToHelper.getF(false));
            try {
                report = sb.toString();
            } catch (OutOfMemoryError e) {
                WriteHelper.getS("Failed get string for daemon exit", e);
                report = e.toString();
            }
            String message = report;
            try {
                WriteHelper.getI("Daemon closed" + message);
            } catch (OutOfMemoryError e) {
                WriteHelper.getS("Failed out string for daemon exit", e);
            }
            if (!LastRunFailedHelper.isFixIt(message) && killReason == null) {
                try {
                    if (message.contains("backtrace:") && message.contains(this.text3) && !message.contains("SIGPIPE")) {
                        LastRunFailedHelper.handleI(message);
                    }
                } catch (OutOfMemoryError e) {
                    WriteHelper.getS("Failed send string for daemon exit", e);
                }
            }
            try {
                message = DHelper.getF(R.string.daemon_unexpected_closed) + '\n' + message;
            } catch (OutOfMemoryError e) {
                WriteHelper.getS("Failed out string for daemon exit", e);
            }
            MainActivity.daemonErrorShown = true;
            WriteHelper.getI("Show error alert");
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.daemon_exited)).setMessage(message).setPositiveButton(DHelper.getF(R.string.exit), new ClickListenerP0(500)).setNegativeButton(DHelper.getF(R.string.skip), (DialogInterface.OnClickListener) null));
            this.inOut2.setFlag4(false);
            MainService.instance.runQ0();
            if (exitCode != null && (exitCode.intValue() == 9 || exitCode.intValue() == 15 || exitCode.intValue() == 137)) {
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.daemon_exited)).setMessage(DHelper.getF(exitCode.intValue() == 137 ? R.string.daemon_killed_oom : R.string.daemon_killed)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
            }
        }
        return false;
    }

    public void handleF(byte requestId, long j, int i) {
        LooperHelper.handleRunnable4(new InOutTask(this, requestId, i, j));
    }

    public void handleF02(byte requestId, List list) {
        Inner2 sort = getSort(list, ToolsHelper6.isM());
        if (sort.jArr3.length == 0) {
            return;
        }
        if (sort.intValue == 0) {
            handleL(requestId);
            return;
        }
        LooperHelper.handleRunnable4(new InOutTask21(this, sort, requestId));
        MainService.handleN0(sort.intValue, requestId);
        BusyDialogFailClickListener.text = null;
    }

    public void handleG(long j, int i) {
        handleF((byte) 0, j, i);
    }

    public void runG0() {
        WriteHelper.getD("messageFailed");
        isDaemonExited();
        MainService.instance.runS();
    }

    public void runH() {
        this.flag5 = true;
        runAllocate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.ext.f0] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.StringBuilder] */
    void handleArray3(byte[] message) throws Throwable {
/* gg-shared-throwable */ Throwable e = null;
        String r15;
        byte b2 = 0;
        MainService mainService;
        HookTableEditor timersEditor;
        int i;
        ExitHelper r16 = this;
        String size = ", size: ";
        byte b3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        try {
            GgNoopHelper6 reader = new GgNoopHelper6(message);
            byte messageType = reader.getE();
            try {
                byte requestId = reader.getE();
                try {
                    try {
                        switch (messageType) {
                            case 16:
                                b2 = messageType;
                                size = ", size: ";
                                MainService.instance.handleOutOfMemory(reader);
                                break;
                            case 17:
                                long longValue = reader.getLong();
                                long longValue2 = reader.getLong();
                                int intValue = reader.getInt();
                                if (intValue == 0 && r16.intValue3 > 0 && requestId == 0) {
                                    long j = requestId;
                                    int iD = MainService.getD() & 127;
                                    int i2 = r16.intValue3;
                                    long j2 = r16.longValue;
                                    long j3 = r16.longValue2;
                                    long j4 = r16.longValue3;
                                    b2 = messageType;
                                    size = ", size: ";
                                    handleE(j, 0L, iD, 536870912, i2, j2, j3, j4);
                                } else {
                                    b2 = messageType;
                                    String obj = ", size: ";
                                    MainService.instance.handleFoundCount(requestId, longValue, longValue2, intValue);
                                    size = obj;
                                    if (intValue == 0) {
                                        MainService.instance.handleX(requestId, null);
                                        size = obj;
                                    }
                                }
                                break;
                            case 18:
                                runM();
                                MainService.instance.runR0();
                                break;
                            case 19:
                                runM();
                                MainService.instance.handleResetSearch(reader.getInt());
                                break;
                            case 20:
                            default:
                                WriteHelper.getP("Unknown message: " + ((int) messageType) + ", size: " + message.length);
                                break;
                            case 21:
                                MainService.instance.handleLength(null, reader.getLong(), reader.getLong(), -1, -1, reader.getLong());
                                runAllocate();
                                break;
                            case 22:
                                MainService.instance.savedListAdapter5.applyValueUpdates(reader);
                                if (requestId != 0) {
                                    Script.handleCurrentThread(reader);
                                    mainService = MainService.instance;
                                    mainService.handleX(requestId, null);
                                }
                                break;
                            case 23:
                                MainServiceHelper mainServiceHelper = MainService.instance.mainServiceHelper;
                                new MainServiceHelper2();
                                while (true) {
                                    int intValue2 = reader.getInt();
                                    if (intValue2 == 0) {
                                        if (z3) {
                                            MainService.instance.runE02();
                                        }
                                        break;
                                    } else {
                                        long longValue3 = reader.getLong();
                                        long jH = reader.getLong2();
                                        if ((16777216 & intValue2) == 0 && mainServiceHelper.isNumberOfTrailing(longValue3, intValue2, jH)) {
                                            z3 = true;
                                        }
                                    }
                                }
                                break;
                            case 24:
                                ToolsHelper17.handleGgNoopHelper(reader);
                                break;
                            case 25:
                                if (Config.vSpaceReal && !Config.inVirtualSpace) {
                                    z2 = true;
                                }
                                SkipHelper.handleEqualsIgnoreCase(reader, z2);
                                break;
                            case 26:
                                MainService.instance.handleO0(reader.getInt(), reader.getInt());
                                break;
                            case 27:
                                MainService.instance.handleGgNoopHelper(reader);
                                break;
                            case 28:
                                int intValue2 = reader.getInt();
                                int iE = reader.getE();
                                int[] iArr = iE > 0 ? new int[iE] : null;
                                for (int i2 = 0; i2 < iE; i2++) {
                                    iArr[i2] = reader.getInt();
                                }
                                MainService.instance.handleOk(requestId, intValue2, iArr);
                                if (intValue2 == 7) {
                                    runR0();
                                }
                                break;
                            case 29:
                                RegionList.handleEnsureCapacity(reader);
                                break;
                            case 30:
                                if (reader.getInt() == 1) {
                                    timersEditor = MainService.instance.timersEditor3;
                                    i = 19;
                                } else {
                                    timersEditor = MainService.instance.timersEditor2;
                                    i = 44;
                                }
                                int i4 = i * 4;
                                boolean[] zArr = new boolean[i4];
                                for (int i2 = 0; i2 < i4; i2++) {
                                    zArr[i2] = reader.getE() != 0;
                                }
                                timersEditor.setUsage(zArr);
                                mainService = MainService.instance;
                                mainService.handleX(requestId, null);
                                break;
                            case 31:
                                long longValue3 = reader.getLong();
                                if (requestId != 0) {
                                    Script.setLongValue3(longValue3);
                                    mainService = MainService.instance;
                                    mainService.handleX(requestId, null);
                                } else {
                                    MainService.instance.handleH(longValue3);
                                }
                                break;
                        }
                    } catch (BufferUnderflowException e2) {
                        e = e2;
                        b3 = b2;
                        r15 = size;
                        WriteHelper.getL("Failed process message: " + b3 + r15 + message.length, e);
                    }
                } catch (BufferUnderflowException e2) {
                    e = e2;
                    b3 = messageType;
                    r15 = ", size: ";
                    WriteHelper.getL("Failed process message: " + b3 + r15 + message.length, e);
                }
            } catch (BufferUnderflowException e2) {
                e = e2;
                b2 = messageType;
                size = ", size: ";
            }
        } catch (BufferUnderflowException e2) {
            e = e2;
        }
    }

    void handleCheckInstall(String pathname, boolean z2) throws ExitHelperException {
        int errorRes;
        String hint;
        File file = new File(pathname);
        if (!file.exists()) {
            errorRes = R.string.file_not_found;
        } else if (file.isFile()) {
            String[] lsCommand = {"ls", "-l", Tools.getReplace(pathname)};
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Tools.getProcess(lsCommand).getInputStream()));
                WriteHelper.getP("ls for '" + pathname + "' got: " + bufferedReader.readLine());
                bufferedReader.close();
            } catch (Exception e) {
                WriteHelper.getL("run '" + Arrays.toString(lsCommand) + "' error", e);
            }
            errorRes = !file.canExecute() ? R.string.not_execute : 0;
        } else {
            errorRes = R.string.not_file;
        }
        if (errorRes != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(Tools.getN1(errorRes));
            sb.append(": '");
            sb.append(pathname);
            sb.append("'\n\n");
            sb.append(DHelper.getF(R.string.check_install));
            if (errorRes == 2131296817) {
                hint = "\n\n" + DHelper.getF(R.string.sdcard_install);
            } else {
                hint = "";
            }
            sb.append(hint);
            throw new ExitHelperException(sb.toString());
        }
    }

    public void handleI02(byte requestId, List list) {
        Inner2 sort = getSort(list, false);
        if (sort.jArr3.length == 0) {
            return;
        }
        LooperHelper.handleRunnable4(new InOutTask22(this, sort, requestId));
    }

    public void handleList(List list) {
        handleI02((byte) 0, list);
    }

    public void runK0() {
        handleL02((byte) 0);
    }

    public void handleL(byte requestId) {
        handleU02(requestId, (byte) 44);
        BusyDialogFailClickListener.text = null;
    }

    public void handleL02(byte requestId) {
        this.intValue5 = 1;
        this.intValue6 = 1;
        this.longValue4 = 0L;
        UnrandomizerAction.resetSwitches();
        this.inOut2.runR();
        handleU02(requestId, (byte) 42);
        BusyDialogFailClickListener.text = null;
    }

    public void runM() {
        this.intValue3 = 0;
        this.intValue4 = 0;
    }

    public void runN() {
        handleO2((byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034 A[LOOP:1: B:20:0x0032->B:21:0x0034, LOOP_END] */
    public void handleN0(byte requestId, int i, int i2, int[] iArr, long[] jArr, long[] jArr2, long memoryFrom, long memoryTo, long limit) {
        int length;
        byte[] textBytes;
        boolean z2 = (i & 4194304) != 0;
        if (z2 && i2 != jArr.length) {
            z2 = false;
        }
        if (z2) {
            for (int i3 : iArr) {
                if (((i3 | i) & (-4194306)) == 0) {
                }
            }
            if (z2) {
                length = jArr.length;
                textBytes = new byte[length];
                for (int i3 = 0; i3 < length; i3++) {
                    textBytes[i3] = (byte) jArr[i3];
                }
                handleText(requestId, 1, textBytes, memoryFrom, memoryTo, limit);
                return;
            }
        } else if (z2) {
            length = jArr.length;
            textBytes = new byte[length];
            for (int i3 = 0; i3 < length; i3++) {
                textBytes[i3] = (byte) jArr[i3];
            }
            handleText(requestId, 1, textBytes, memoryFrom, memoryTo, limit);
            return;
        }
        LooperHelper.handleRunnable4(new UnionTask(this, iArr, requestId, i, i2, memoryFrom, memoryTo, limit, jArr, jArr2));
        BusyDialogFailClickListener.text = null;
    }

    public void handleO2(byte requestId) {
        handleU02(requestId, (byte) 46);
    }

    public void handleAddress(byte requestId, long address, long mask, int flags, long memoryFrom, long memoryTo, long limit) {
        WriteHelper.getD("searchMask: " + Long.toHexString(address) + ':' + Long.toHexString(mask) + " as " + Integer.toHexString(flags) + " in " + Long.toHexString(memoryFrom) + '-' + Long.toHexString(memoryTo) + ", " + Long.toString(limit));
        DeclaredFieldHelper typeNames = NumberNameHelper.getDeclaredFieldHelper3();
        CharSequence typeName = null;
        for (int i2 = 0; i2 < typeNames.size(); i2++) {
            int typeKey = typeNames.keyAt(i2);
            if (typeKey != 0 && (flags & typeKey) == typeKey) {
                typeName = (CharSequence) typeNames.valueAt(i2);
            }
        }
        String hexString = Long.toHexString(address);
        Locale locale = Locale.US;
        String addressHex = hexString.toUpperCase(locale);
        String maskHex = Long.toHexString(mask).toUpperCase(locale);
        if (addressHex.length() < maskHex.length()) {
            addressHex = new String(new char[maskHex.length() - addressHex.length()]).replace((char) 0, '0') + addressHex;
        } else if (addressHex.length() > maskHex.length()) {
            maskHex = new String(new char[addressHex.length() - maskHex.length()]).replace((char) 0, '0') + maskHex;
        }
        MainService.instance.handleCharSequence(new ToolsHelper16().getSubstring("%s %s %s; %s: %s; %s: %s", Tools.getN1(R.string.address), typeName, addressHex, Tools.getN1(R.string.mask), maskHex, Tools.getN1(R.string.type), NumberNameHelper.getCharSequence2(flags & 127)).getToArray());
        LooperHelper.handleRunnable4(new InOutTask14(this, requestId, address, mask, flags, memoryFrom, memoryTo, limit));
        BusyDialogFailClickListener.text = null;
    }

    public void handleP(byte requestId, long j, long j2, int i) {
        LooperHelper.handleRunnable4(new InOutTask3(this, requestId, j, j2, i));
    }

    public void handleValue(byte requestId, long value, int i, int flags, long memoryFrom, long memoryTo, long limit) {
        CharSequence typeName;
        DeclaredFieldHelper typeNames = NumberNameHelper.getDeclaredFieldHelper3();
        if ((flags & 33554432) != 0) {
            typeName = "" + typeNames.get(536870912) + '*';
        } else {
            CharSequence matchedName = null;
            for (int i3 = 0; i3 < typeNames.size(); i3++) {
                int typeKey = typeNames.keyAt(i3);
                if (typeKey != 0 && (flags & typeKey) == typeKey) {
                    matchedName = (CharSequence) typeNames.valueAt(i3);
                }
            }
            typeName = matchedName;
        }
        NumberNameHelper item = new NumberNameHelper(0L, value, flags & 127);
        ToolsHelper16 builder = new ToolsHelper16();
        CharSequence[] parts = new CharSequence[3];
        parts[0] = DHelper.getF(R.string.value);
        parts[1] = typeName;
        Object[] formatArgs = new Object[3];
        formatArgs[0] = item.getJ2();
        formatArgs[1] = i != 0 ? " X" + i : "";
        formatArgs[2] = item.getCharSequence3();
        parts[2] = Tools.applySpan(Tools.getConfigNumberLocale("%s%s %s", formatArgs), item.getM2());
        builder.getSubstring("%s %s %s", parts);
        MainService.instance.handleCharSequence(builder.getToArray());
        handleToHexString(requestId, value, 0L, i, flags, memoryFrom, memoryTo, limit);
    }

    public void handleQ(long j, long j2, int i) {
        handleP((byte) 0, j, j2, i);
    }

    public void handleToHexString2(byte requestId, short maxOffset, int flags, long memoryFrom, long memoryTo, long limit) {
        String offsetHex = Integer.toHexString(maxOffset);
        WriteHelper.getD("searchPointer: " + offsetHex + " as " + Integer.toHexString(flags) + " in " + Long.toHexString(memoryFrom) + '-' + Long.toHexString(memoryTo) + ", " + Long.toString(limit));
        MainService mainService = MainService.instance;
        StringBuilder sb = new StringBuilder();
        sb.append("-> ");
        sb.append(offsetHex);
        mainService.handleCharSequence(sb.toString());
        LooperHelper.handleRunnable4(new InOutTask15(this, requestId, maxOffset, flags, memoryFrom, memoryTo, limit));
        BusyDialogFailClickListener.text = null;
    }

    public void handleValue2(byte requestId, long value, long maxValue, int i, int flags, long memoryFrom, long memoryTo, long limit) {
        DeclaredFieldHelper typeNames = NumberNameHelper.getDeclaredFieldHelper3();
        int searchFlags = (flags & 33554432) != 0 ? flags & (-33554433) : flags;
        CharSequence typeName = null;
        for (int i4 = 0; i4 < typeNames.size(); i4++) {
            int typeKey = typeNames.keyAt(i4);
            if (typeKey != 0 && (searchFlags & typeKey) == typeKey) {
                typeName = (CharSequence) typeNames.valueAt(i4);
            }
        }
        int type = searchFlags & 127;
        NumberNameHelper item = new NumberNameHelper(0L, value, type);
        NumberNameHelper maxItem = new NumberNameHelper(0L, maxValue, type);
        ToolsHelper16 builder = new ToolsHelper16();
        CharSequence[] parts = new CharSequence[3];
        parts[0] = DHelper.getF(R.string.value);
        parts[1] = typeName;
        Object[] formatArgs = new Object[4];
        formatArgs[0] = item.getJ2();
        formatArgs[1] = maxItem.getJ2();
        formatArgs[2] = i == 0 ? "" : " X" + i;
        formatArgs[3] = item.getCharSequence3();
        parts[2] = Tools.applySpan(Tools.getConfigNumberLocale("%s ~ %s%s %s", formatArgs), item.getM2());
        builder.getSubstring("%s %s %s", parts);
        MainService.instance.handleCharSequence(builder.getToArray());
        handleToHexString(requestId, value, maxValue, i, searchFlags | 8388608, memoryFrom, memoryTo, limit);
    }

    public void runS() {
        handleT((byte) 0);
    }

    public void handleText(byte requestId, int i, byte[] textBytes, long memoryFrom, long memoryTo, long limit) {
        String preview = LangCodeHelper.getIndexOf(null, i, textBytes, textBytes.length, true, true, null).toString();
        if (preview.length() > 48) {
            preview = preview.substring(0, 48) + "...";
        }
        WriteHelper.getD("searchText: [" + textBytes.length + "] = " + preview + " in " + Long.toHexString(memoryFrom) + '-' + Long.toHexString(memoryTo) + ", " + Long.toString(limit));
        if (textBytes.length == 0) {
            return;
        }
        if (textBytes.length == 1) {
            handleValue(requestId, textBytes[0], 0, 536870913, memoryFrom, memoryTo, limit);
            return;
        }
        MainService.instance.handleCharSequence(Tools.getConfigNumberLocale("%s[%d] = %s", Tools.getN1(R.string.text), Integer.valueOf(textBytes.length), preview));
        LooperHelper.handleRunnable4(new InOutTask16(this, requestId, i, memoryFrom, memoryTo, limit, textBytes));
        BusyDialogFailClickListener.text = null;
    }

    public void handleT(byte requestId) {
        handleU02(requestId, (byte) 49);
    }

    void runPost() {
        InOut inOut = this.inOut2;
        if (text2 != null) {
            WriteHelper.getI("Last send error: " + text2);
            inOut.runD();
            return;
        }
        try {
            inOut.runCopyOf();
            text2 = null;
        } catch (Throwable e) {
            inOut.runD();
            WriteHelper.getL("Send error", e);
            text2 = e.toString();
            LooperHelper.getHandler4().post(new Task3(this));
        }
    }

    void handleU02(byte requestId, byte command) {
        LooperHelper.handleRunnable4(new Task2(this, requestId, command));
    }

    void handleV02(byte requestId) {
        LooperHelper.handleRunnable4(new InOutTask24(this, requestId));
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:19:0x006e  */
    /* JADX WARN: Code duplicated, block: B:21:0x008a  */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x004b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x006e, please report this as an issue */
    public void handleBytes2(byte requestId, long memoryFrom, long memoryTo, int i, String dumpPath, String packageName) {
        String paths = null;
        StringBuilder sb;
        String altPath;
        byte[] pathBytes;
        byte[] packageBytes;
        if (!dumpPath.contains("/emulated/legacy")) {
            if (dumpPath.contains("/emulated/0")) {
                sb = new StringBuilder();
                sb.append(dumpPath);
                sb.append('|');
                altPath = dumpPath.replace("/emulated/0", "/emulated/legacy");
            } else {
                paths = dumpPath;
            }
            pathBytes = paths.getBytes();
            if (pathBytes.length == 0) {
                return;
            }
            if (pathBytes.length > 4000) {
                WriteHelper.getI("path big: " + pathBytes.length + " > 4000");
                return;
            }
            packageBytes = packageName.getBytes();
            if (packageBytes.length > 4000) {
                LooperHelper.handleRunnable4(new DumpMemoryTask(this, pathBytes, packageBytes, requestId, memoryFrom, memoryTo, i, dumpPath));
                return;
            }
            WriteHelper.getI("pkg big: " + packageBytes.length + " > 4000");
        }
        sb = new StringBuilder();
        sb.append(dumpPath);
        sb.append('|');
        altPath = dumpPath.replace("/emulated/legacy", "/emulated/0");
        sb.append(altPath);
        paths = sb.toString();
        pathBytes = paths.getBytes();
        if (pathBytes.length == 0) {
            return;
        }
        if (pathBytes.length > 4000) {
            WriteHelper.getI("path big: " + pathBytes.length + " > 4000");
            return;
        }
        packageBytes = packageName.getBytes();
        if (packageBytes.length > 4000) {
            LooperHelper.handleRunnable4(new DumpMemoryTask(this, pathBytes, packageBytes, requestId, memoryFrom, memoryTo, i, dumpPath));
            return;
        }
        WriteHelper.getI("pkg big: " + packageBytes.length + " > 4000");
    }

    public void runW0() {
        handleAbsolutePath((byte) 0);
    }

    public void handleX2(long memoryFrom, long memoryTo, int i, String dumpPath, String packageName) {
        handleBytes2((byte) 0, memoryFrom, memoryTo, i, dumpPath, packageName);
    }

    public void handleAbsolutePath(byte requestId) {
        if (this.integer == null || Config.dataInRam != this.integer.intValue()) {
            if (this.integer != null) {
                MainService.instance.runM2();
            }
            this.integer = Integer.valueOf(Config.dataInRam);
        }
        String workDirPath = Tools.getMkdirs2().getAbsolutePath();
        LooperHelper.handleRunnable4(new ConfigTask(this, requestId, workDirPath.getBytes(), workDirPath));
    }

    public void runAllocate2() {
        this.inOut2.runR();
        if (this.intValue <= 0) {
            return;
        }
        File oomFile = new File(Tools.getMkdirs2(), "OOM.tmp");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(oomFile);
            fileOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(this.intValue).array());
            fileOutputStream.close();
            if (oomFile.renameTo(new File(Tools.getMkdirs2(), "OOM"))) {
                return;
            }
            WriteHelper.getS("Failed rename OOM file: " + oomFile, new RuntimeException());
            oomFile.delete();
        } catch (IOException e) {
            WriteHelper.getS("Failed make OOM file: " + oomFile, e);
        }
    }

    static class Inner4 implements Comparable<Inner4> {

        long longValue;

        int intValue;

        public Inner4(long address, int flags) {
            this.longValue = address;
            this.intValue = flags;
        }

        @Override
        public int compareTo(Inner4 o) {
            long address = this.longValue;
            long otherAddress = o.longValue;
            if (address < otherAddress) {
                return -1;
            }
            return address == otherAddress ? 0 : 1;
        }
    }

    static class ConfigListClickListener implements DialogInterface.OnClickListener {

        final ExitHelper f0Var2;

        ConfigListClickListener(ExitHelper daemon) {
            this.f0Var2 = daemon;
        }

        @Override
        public void onClick(DialogInterface dialog, int which) {
            SettingsListAdapter.showSuConfig();
        }
    }

    static class ConfigTask implements Runnable {

        final byte byteValue;

        final byte[] byteArray;

        final String text;

        final ExitHelper f0Var2;

        ConfigTask(ExitHelper daemon, byte seq, byte[] byteArray, String tempPath) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.byteArray = byteArray;
            this.text = tempPath;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 54, 0);
            inOut.handlePutInt(Config.dataInRam);
            inOut.handlePutInt(Config.intValue);
            inOut.handlePutLong2(Config.interceptMask);
            inOut.handlePutInt(Config.freezeInterval);
            inOut.handlePutInt(Config.searchRanges);
            inOut.handlePutInt(this.byteArray.length);
            byte[] byteArray = this.byteArray;
            inOut.handleArraycopy2(byteArray, byteArray.length);
            long checksum = inOut.getValue();
            ExitHelper daemon = this.f0Var2;
            if (checksum != daemon.longValue5) {
                daemon.longValue5 = checksum;
                daemon.runPost();
                WriteHelper.getD("Sended config: " + Config.dataInRam + ' ' + Integer.toBinaryString(Config.intValue) + ' ' + Long.toBinaryString(Config.interceptMask) + ' ' + Config.freezeInterval + ' ' + Config.searchRanges + ' ' + this.text + "; " + this.byteArray.length);
            }
        }
    }

    static class DumpMemoryTask implements Runnable {

        final byte[] byteArray;

        final byte[] byteArray2;

        final byte byteValue;

        final long longValue;

        final long longValue2;

        final int intValue;

        final String text;
        final ExitHelper f0Var2;

        DumpMemoryTask(ExitHelper daemon, byte[] byteArray, byte[] packageBytes, byte seq, long from, long to, int flags, String path) {
            this.f0Var2 = daemon;
            this.byteArray = byteArray;
            this.byteArray2 = packageBytes;
            this.byteValue = seq;
            this.longValue = from;
            this.longValue2 = to;
            this.intValue = flags;
            this.text = path;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            int pathLength = this.byteArray.length;
            int packageLength = this.byteArray2.length;
            inOut.handleQ(this.byteValue, (byte) 61, 0);
            inOut.handlePutLong(this.longValue);
            inOut.handlePutLong(this.longValue2);
            inOut.handlePutInt(this.intValue);
            inOut.handlePutInt(pathLength);
            inOut.handleArraycopy2(this.byteArray, pathLength);
            inOut.handlePutInt(packageLength);
            inOut.handleArraycopy2(this.byteArray2, packageLength);
            this.f0Var2.runPost();
            MainService.instance.handleCharSequence(Tools.getConfigNumberLocale("%s: %s - %s > %s", DHelper.getF(R.string.dump_memory), NumberNameHelper.getG(this.longValue, 4), NumberNameHelper.getG(this.longValue2, 4), this.text));
        }
    }

    static class InOutTask implements Runnable {

        final byte byteValue;

        final int intValue;

        final long longValue;

        final ExitHelper f0Var2;

        InOutTask(ExitHelper daemon, byte seq, int mode, long address) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.intValue = mode;
            this.longValue = address;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 32, 0);
            inOut.handlePutInt(this.intValue);
            inOut.handlePutLong(this.longValue);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask10 implements Runnable {

        final byte byteValue;

        final long longValue;

        final int intValue;

        final ExitHelper f0Var2;

        InOutTask10(ExitHelper daemon, byte seq, long address, int valueType) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.longValue = address;
            this.intValue = valueType;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 50, 0);
            inOut.handlePutLong(this.longValue);
            inOut.handlePutInt(this.intValue);
            inOut.handleS((byte) 0);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask11 implements Runnable {

        final byte byteValue;

        final long longValue;

        final int intValue;

        final ExitHelper f0Var2;

        InOutTask11(ExitHelper daemon, byte seq, long address, int i) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.longValue = address;
            this.intValue = i;
        }

        @Override
        public void run() {
            ExitHelper daemon = this.f0Var2;
            InOut inOut = daemon.inOut2;
            daemon.handleU02(this.byteValue, (byte) 58);
            inOut.handleQ(this.byteValue, (byte) 59, 0);
            inOut.handlePutLong(this.longValue);
            inOut.handlePutInt(this.intValue);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask12 implements Runnable {

        final String text;

        final String text2;

        final byte byteValue;

        final int intValue;

        final ExitHelper f0Var2;

        InOutTask12(ExitHelper daemon, String packageName, String nativeLibraryDir, byte seq, int pid) {
            this.f0Var2 = daemon;
            this.text = packageName;
            this.text2 = nativeLibraryDir;
            this.byteValue = seq;
            this.intValue = pid;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            byte[] packageBytes = this.text.getBytes();
            int packageLength = packageBytes.length;
            if (packageLength > 255) {
                packageLength = 255;
            }
            String libDir = this.text2;
            byte[] libDirBytes = libDir == null ? ContainerArrays.EMPTY_BYTES : libDir.getBytes();
            int libDirFullLength = libDirBytes.length;
            int libDirLength = libDirFullLength <= 255 ? libDirFullLength : 255;
            inOut.handleQ(this.byteValue, (byte) 37, 0);
            inOut.handlePutInt(this.intValue);
            inOut.handleS((byte) packageLength);
            inOut.handleArraycopy2(packageBytes, packageLength);
            inOut.handleS((byte) libDirLength);
            inOut.handleArraycopy2(libDirBytes, libDirLength);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask13 implements Runnable {

        final byte[] byteArray;

        final byte byteValue;

        final ExitHelper f0Var2;

        InOutTask13(ExitHelper daemon, byte[] byteArray, byte seq) {
            this.f0Var2 = daemon;
            this.byteArray = byteArray;
            this.byteValue = seq;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            int length = this.byteArray.length;
            inOut.handleQ(this.byteValue, (byte) 48, length + 4);
            inOut.handlePutInt(length);
            inOut.handleArraycopy2(this.byteArray, length);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask14 implements Runnable {

        final byte byteValue;

        final long longValue;

        final long longValue2;

        final int intValue;

        final long longValue3;

        final long longValue4;

        final long longValue5;
        final ExitHelper f0Var2;

        InOutTask14(ExitHelper daemon, byte seq, long address, long mask, int searchFlags, long memoryFrom, long memoryTo, long limit) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.longValue = address;
            this.longValue2 = mask;
            this.intValue = searchFlags;
            this.longValue3 = memoryFrom;
            this.longValue4 = memoryTo;
            this.longValue5 = limit;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 63, 0);
            inOut.handlePutLong(this.longValue);
            inOut.handlePutLong(this.longValue2);
            inOut.handlePutInt(this.intValue);
            inOut.handlePutLong(this.longValue3);
            inOut.handlePutLong(this.longValue4);
            inOut.handlePutLong(this.longValue5);
            this.f0Var2.runPost();
            ExitHelper.flag3 = false;
        }
    }

    static class InOutTask15 implements Runnable {

        final byte byteValue;

        final short shortValue;

        final int intValue;

        final long longValue;

        final long longValue2;

        final long longValue3;

        final ExitHelper f0Var2;

        InOutTask15(ExitHelper daemon, byte seq, short maxOffset, int pointerType, long memoryFrom, long memoryTo, long limit) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.shortValue = maxOffset;
            this.intValue = pointerType;
            this.longValue = memoryFrom;
            this.longValue2 = memoryTo;
            this.longValue3 = limit;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 64, 0);
            inOut.handlePutInt(this.shortValue);
            inOut.handlePutInt(this.intValue);
            inOut.handlePutLong(this.longValue);
            inOut.handlePutLong(this.longValue2);
            inOut.handlePutLong(this.longValue3);
            this.f0Var2.runPost();
            ExitHelper.flag3 = false;
        }
    }

    static class InOutTask16 implements Runnable {

        final byte byteValue;

        final int intValue;

        final long longValue;

        final long longValue2;

        final long longValue3;

        final byte[] byteArray;

        final ExitHelper f0Var2;

        InOutTask16(ExitHelper daemon, byte seq, int i, long memoryFrom, long memoryTo, long limit, byte[] byteArray) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.intValue = i;
            this.longValue = memoryFrom;
            this.longValue2 = memoryTo;
            this.longValue3 = limit;
            this.byteArray = byteArray;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 34, 0);
            inOut.handlePutInt(this.intValue);
            inOut.handlePutLong(this.longValue);
            inOut.handlePutLong(this.longValue2);
            inOut.handlePutLong(this.longValue3);
            inOut.handlePutInt(this.byteArray.length);
            byte[] byteArray = this.byteArray;
            inOut.handleArraycopy2(byteArray, byteArray.length);
            this.f0Var2.runPost();
            ExitHelper.flag3 = false;
        }
    }

    static class InOutTask17 implements Runnable {

        final byte byteValue;

        final long longValue;

        final long longValue2;

        final int intValue;

        final int intValue2;

        final long longValue3;

        final long longValue4;
        final long longValue5;
        final ExitHelper f0Var2;

        InOutTask17(ExitHelper daemon, byte seq, long value, long maxValue, int xorOffset, int searchFlags, long memoryFrom, long memoryTo, long limit) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.longValue = value;
            this.longValue2 = maxValue;
            this.intValue = xorOffset;
            this.intValue2 = searchFlags;
            this.longValue3 = memoryFrom;
            this.longValue4 = memoryTo;
            this.longValue5 = limit;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 38, 0);
            inOut.handlePutLong2(this.longValue);
            inOut.handlePutLong2(this.longValue2);
            inOut.handlePutInt(this.intValue);
            inOut.handlePutInt(this.intValue2);
            inOut.handlePutLong(this.longValue3);
            inOut.handlePutLong(this.longValue4);
            inOut.handlePutLong(this.longValue5);
            this.f0Var2.runPost();
            ExitHelper.flag3 = (this.intValue2 & Integer.MIN_VALUE) != 0;
        }
    }

    static class InOutTask18 implements Runnable {

        final Object[] objArr2;

        final byte byteValue;

        final ExitHelper f0Var2;

        InOutTask18(ExitHelper daemon, Object[] items, byte seq) {
            this.f0Var2 = daemon;
            this.objArr2 = items;
            this.byteValue = seq;
        }

        @Override
        public void run() {
            NumberNameHelper item;
            int writeFlags;
            InOut inOut = this.f0Var2.inOut2;
            int length = this.objArr2.length;
            int index = 0;
            while (index < length) {
                int chunkSize = length - index;
                if (chunkSize > 100000000) {
                    chunkSize = 100000000;
                }
                inOut.handleQ(this.byteValue, (byte) 43, (InOut.intValue + 16) * chunkSize);
                inOut.handlePutInt(chunkSize);
                int chunkEnd = chunkSize + index;
                while (index < chunkEnd) {
                    Object entry = this.objArr2[index];
                    if (entry instanceof Inner3) {
                        Inner3 request = (Inner3) entry;
                        item = request.cVar2;
                        writeFlags = request.intValue;
                    } else {
                        item = (NumberNameHelper) entry;
                        writeFlags = 0;
                    }
                    int valueType = item.intValue;
                    if (valueType != 0) {
                        inOut.handlePutInt(valueType);
                        inOut.handlePutLong(item.longValue);
                        inOut.handlePutLong2(item.longValue2);
                        inOut.handlePutInt(writeFlags);
                    }
                    index++;
                }
                inOut.handlePutInt(0);
                this.f0Var2.runPost();
                index = chunkEnd;
            }
        }
    }

    static class InOutTask19 implements Runnable {

        final NumberNameHelper4[] h2VarArr2;

        final byte byteValue;

        final ExitHelper f0Var2;

        InOutTask19(ExitHelper daemon, NumberNameHelper4[] items, byte seq) {
            this.f0Var2 = daemon;
            this.h2VarArr2 = items;
            this.byteValue = seq;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            int length = this.h2VarArr2.length;
            int index = 0;
            while (index < length) {
                int chunkSize = length - index;
                if (chunkSize > 100000000) {
                    chunkSize = 100000000;
                }
                inOut.handleQ(this.byteValue, (byte) 40, (InOut.intValue + 29) * chunkSize);
                int chunkEnd = chunkSize + index;
                while (index < chunkEnd) {
                    NumberNameHelper4 item = this.h2VarArr2[index];
                    int valueType = item.intValue;
                    if (valueType != 0) {
                        inOut.handlePutInt(valueType);
                        inOut.handlePutLong(item.longValue);
                        inOut.handlePutLong2(item.longValue2);
                        inOut.handleS(item.byteValue);
                        inOut.handlePutLong2(item.longValue3);
                        inOut.handlePutLong2(item.longValue4);
                    }
                    index++;
                }
                inOut.handlePutInt(0);
                this.f0Var2.runPost();
                index = chunkEnd;
            }
        }
    }

    static class InOutTask2 implements Runnable {

        final byte byteValue;

        final ExitHelper f0Var2;

        InOutTask2(ExitHelper daemon, byte seq) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
        }

        @Override
        public void run() {
            ExitHelper daemon = this.f0Var2;
            InOut inOut = daemon.inOut2;
            daemon.handleL0(this.byteValue, (byte) 1);
            this.f0Var2.handleU02(this.byteValue, (byte) 45);
            inOut.setFlag4(false);
            MainService.instance.runQ0();
        }
    }

    static class InOutTask20 implements Runnable {

        final NumberNameHelper4[] h2VarArr2;

        final byte byteValue;

        final ExitHelper f0Var2;

        InOutTask20(ExitHelper daemon, NumberNameHelper4[] items, byte seq) {
            this.f0Var2 = daemon;
            this.h2VarArr2 = items;
            this.byteValue = seq;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            int length = this.h2VarArr2.length;
            int index = 0;
            while (index < length) {
                int chunkSize = length - index;
                if (chunkSize > 100000000) {
                    chunkSize = 100000000;
                }
                inOut.handleQ(this.byteValue, (byte) 41, (InOut.intValue + 4) * chunkSize);
                int chunkEnd = chunkSize + index;
                while (index < chunkEnd) {
                    NumberNameHelper4 item = this.h2VarArr2[index];
                    int valueType = item.intValue;
                    if (valueType != 0) {
                        inOut.handlePutInt(valueType);
                        inOut.handlePutLong(item.longValue);
                    }
                    index++;
                }
                inOut.handlePutInt(0);
                this.f0Var2.runPost();
                index = chunkEnd;
            }
        }
    }

    static class InOutTask21 implements Runnable {

        final Inner2 exitHelper2;

        final byte byteValue;

        final ExitHelper f0Var2;

        InOutTask21(ExitHelper daemon, Inner2 addressList, byte seq) {
            this.f0Var2 = daemon;
            this.exitHelper2 = addressList;
            this.byteValue = seq;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            int length = this.exitHelper2.jArr3.length;
            int index = 0;
            while (index < length) {
                int chunkSize = length - index;
                if (chunkSize > 100000000) {
                    chunkSize = 100000000;
                }
                inOut.handleQ(this.byteValue, (byte) 33, (InOut.intValue + 4) * chunkSize);
                inOut.handlePutInt(chunkSize);
                Inner2 addressList = this.exitHelper2;
                int[] valueTypes = addressList.intArray;
                long[] addresses = addressList.jArr3;
                int chunkEnd = chunkSize + index;
                while (index < chunkEnd) {
                    inOut.handlePutInt(valueTypes[index]);
                    inOut.handlePutLong(addresses[index]);
                    index++;
                }
                this.f0Var2.runPost();
                index = chunkEnd;
            }
        }
    }

    static class InOutTask22 implements Runnable {

        final Inner2 exitHelper2;

        final byte byteValue;

        final ExitHelper f0Var2;

        InOutTask22(ExitHelper daemon, Inner2 addressList, byte seq) {
            this.f0Var2 = daemon;
            this.exitHelper2 = addressList;
            this.byteValue = seq;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            int length = this.exitHelper2.jArr3.length;
            int index = 0;
            while (index < length) {
                int chunkSize = length - index;
                if (chunkSize > 100000000) {
                    chunkSize = 100000000;
                }
                inOut.handleQ(this.byteValue, (byte) 52, (InOut.intValue + 4) * chunkSize);
                inOut.handlePutInt(chunkSize);
                Inner2 addressList = this.exitHelper2;
                int[] valueTypes = addressList.intArray;
                long[] addresses = addressList.jArr3;
                int chunkEnd = chunkSize + index;
                while (index < chunkEnd) {
                    inOut.handlePutInt(valueTypes[index]);
                    inOut.handlePutLong(addresses[index]);
                    index++;
                }
                this.f0Var2.runPost();
                index = chunkEnd;
            }
        }
    }

    static class InOutTask23 implements Runnable {

        final byte byteValue;

        final byte byteValue2;

        final ExitHelper f0Var2;

        InOutTask23(ExitHelper daemon, byte seq, byte action) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.byteValue2 = action;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 53, 0);
            inOut.handleS(this.byteValue2);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask24 implements Runnable {

        final byte byteValue;

        final ExitHelper f0Var2;

        InOutTask24(ExitHelper daemon, byte seq) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 47, 0);
            inOut.handlePutInt(android.os.Process.myPid());
            inOut.handlePutInt(this.f0Var2.intValue2);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask3 implements Runnable {

        final byte byteValue;

        final long longValue;

        final long longValue2;

        final int intValue;

        final ExitHelper f0Var2;

        InOutTask3(ExitHelper daemon, byte seq, long from, long to, int size) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.longValue = from;
            this.longValue2 = to;
            this.intValue = size;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 62, 0);
            inOut.handlePutLong(this.longValue);
            inOut.handlePutLong(this.longValue2);
            inOut.handlePutInt(this.intValue);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask4 implements Runnable {

        final byte byteValue;

        final int intValue;

        final boolean[] zArr2;

        final long longValue;

        final long longValue2;

        final double doubleValue;

        final double doubleValue2;
        final ExitHelper f0Var2;

        InOutTask4(ExitHelper daemon, byte seq, int flags, boolean[] enabledTimers, long qwordStart, long qwordIncrement, double doubleStart, double doubleIncrement) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.intValue = flags;
            this.zArr2 = enabledTimers;
            this.longValue = qwordStart;
            this.longValue2 = qwordIncrement;
            this.doubleValue = doubleStart;
            this.doubleValue2 = doubleIncrement;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 35, 0);
            inOut.handlePutInt(this.intValue | 17);
            this.f0Var2.handleArray2(this.zArr2);
            inOut.handlePutLong2(this.longValue);
            inOut.handlePutLong2(this.longValue2);
            inOut.handlePutLong2(Double.doubleToRawLongBits(this.doubleValue));
            inOut.handlePutLong2(Double.doubleToRawLongBits(this.doubleValue2));
            this.f0Var2.runPost();
        }
    }

    static class InOutTask5 implements Runnable {

        final byte byteValue;

        final boolean[] zArr2;

        final int intValue;

        final int intValue2;

        final long longValue;

        final ExitHelper f0Var2;

        InOutTask5(ExitHelper daemon, byte seq, boolean[] enabledTimers, int speedNumerator, int speedDenominator, long timeJump) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.zArr2 = enabledTimers;
            this.intValue = speedNumerator;
            this.intValue2 = speedDenominator;
            this.longValue = timeJump;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 35, 0);
            inOut.handlePutInt(16);
            this.f0Var2.handleArray2(this.zArr2);
            inOut.handlePutInt(this.intValue);
            inOut.handlePutInt(this.intValue2);
            inOut.handlePutLong2(this.longValue);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask6 implements Runnable {

        final byte byteValue;

        final int intValue;

        final int intValue2;

        final int intValue3;

        final long longValue;

        final long longValue2;

        final long longValue3;
        final int intValue4;
        final long longValue4;
        final int intValue5;
        final int intValue6;
        final int intValue7;
        final double doubleValue;
        final int intValue8;
        final ExitHelper f0Var2;

        InOutTask6(ExitHelper daemon, byte seq, int maxCount, int skip, int mask, long addressMin, long addressMax, long valueMin, int valueMinType, long valueMax, int valueMaxType, int type, int fractionalMode, double fractional, int pointer) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.intValue = maxCount;
            this.intValue2 = skip;
            this.intValue3 = mask;
            this.longValue = addressMin;
            this.longValue2 = addressMax;
            this.longValue3 = valueMin;
            this.intValue4 = valueMinType;
            this.longValue4 = valueMax;
            this.intValue5 = valueMaxType;
            this.intValue6 = type;
            this.intValue7 = fractionalMode;
            this.doubleValue = fractional;
            this.intValue8 = pointer;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 39, 0);
            inOut.handlePutInt(this.intValue);
            inOut.handlePutInt(this.intValue2);
            inOut.handlePutInt(this.intValue3);
            inOut.handlePutLong2(this.longValue);
            inOut.handlePutLong2(this.longValue2);
            inOut.handlePutLong2(this.longValue3);
            inOut.handlePutInt(this.intValue4);
            inOut.handlePutLong2(this.longValue4);
            inOut.handlePutInt(this.intValue5);
            inOut.handlePutInt(this.intValue6);
            inOut.handlePutInt(this.intValue7);
            inOut.handlePutLong2(Double.doubleToRawLongBits(this.doubleValue));
            inOut.handlePutInt(this.intValue8);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask7 implements Runnable {

        final byte byteValue;

        final int intValue;

        final boolean[] zArr2;

        final ExitHelper f0Var2;

        InOutTask7(ExitHelper daemon, byte seq, int timerTable, boolean[] enabledTimers) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.intValue = timerTable;
            this.zArr2 = enabledTimers;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 35, 0);
            inOut.handlePutInt(this.intValue | 32);
            this.f0Var2.handleArray2(this.zArr2);
            this.f0Var2.runPost();
        }
    }

    static class InOutTask8 implements Runnable {

        final int[] intArray;

        final byte byteValue;

        final long[] jArr2;

        final ExitHelper f0Var2;

        InOutTask8(ExitHelper daemon, int[] intArray, byte seq, long[] addresses) {
            this.f0Var2 = daemon;
            this.intArray = intArray;
            this.byteValue = seq;
            this.jArr2 = addresses;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            int length = this.intArray.length;
            int index = 0;
            while (index < length) {
                int chunkSize = length - index;
                if (chunkSize > 100000000) {
                    chunkSize = 100000000;
                }
                inOut.handleQ(this.byteValue, (byte) 36, (InOut.intValue + 4) * chunkSize);
                inOut.handlePutInt(chunkSize);
                int chunkEnd = chunkSize + index;
                while (index < chunkEnd) {
                    int valueType = this.intArray[index];
                    if (valueType != 0) {
                        inOut.handlePutInt(valueType);
                        inOut.handlePutLong(this.jArr2[index]);
                    }
                    index++;
                }
                inOut.handlePutInt(0);
                this.f0Var2.runPost();
                index = chunkEnd;
            }
        }
    }

    static class InOutTask9 implements Runnable {

        final byte byteValue;

        final int intValue;

        final boolean[] zArr2;

        final ExitHelper f0Var2;

        InOutTask9(ExitHelper daemon, byte seq, int timerTable, boolean[] enabledTimers) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.intValue = timerTable;
            this.zArr2 = enabledTimers;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            inOut.handleQ(this.byteValue, (byte) 35, 0);
            inOut.handlePutInt(this.intValue | 8);
            this.f0Var2.handleArray2(this.zArr2);
            this.f0Var2.runPost();
        }
    }

    static class MainServiceTask implements Runnable {

        final ExitHelper f0Var2;

        MainServiceTask(ExitHelper daemon) {
            this.f0Var2 = daemon;
        }

        @Override
        public void run() {
            MainService.instance.handleAdapter2(MainService.instance.listView5);
        }
    }

    static class PostDelayedTask implements Runnable {

        final ExitHelper f0Var2;

        PostDelayedTask(ExitHelper daemon) {
            this.f0Var2 = daemon;
        }

        @Override
        public void run() {
            Handler handler = LooperHelper.getHandler3();
            handler.removeCallbacks(this);
            if (this.f0Var2.isDaemonExited()) {
                handler.postDelayed(this, 1000L);
            }
        }
    }

    static class Task2 implements Runnable {

        final byte byteValue;

        final byte byteValue2;

        final ExitHelper f0Var2;

        Task2(ExitHelper daemon, byte seq, byte command) {
            this.f0Var2 = daemon;
            this.byteValue = seq;
            this.byteValue2 = command;
        }

        @Override
        public void run() {
            this.f0Var2.inOut2.handleQ(this.byteValue, this.byteValue2, 0);
            this.f0Var2.runPost();
        }
    }

    static class Task3 implements Runnable {

        final ExitHelper f0Var2;

        Task3(ExitHelper daemon) {
            this.f0Var2 = daemon;
        }

        @Override
        public void run() {
            this.f0Var2.runG0();
        }
    }

    static class UnionTask implements Runnable {

        final int[] intArray;

        final byte byteValue;

        final int intValue;

        final int intValue2;

        final long longValue;

        final long longValue2;

        final long longValue3;
        final long[] jArr3;
        final long[] longArray;
        final ExitHelper f0Var2;

        UnionTask(ExitHelper daemon, int[] valueTypes, byte seq, int searchFlags, int groupSize, long memoryFrom, long memoryTo, long limit, long[] values, long[] maxValues) {
            this.f0Var2 = daemon;
            this.intArray = valueTypes;
            this.byteValue = seq;
            this.intValue = searchFlags;
            this.intValue2 = groupSize;
            this.longValue = memoryFrom;
            this.longValue2 = memoryTo;
            this.longValue3 = limit;
            this.jArr3 = values;
            this.longArray = maxValues;
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var2.inOut2;
            int length = this.intArray.length;
            ToolsHelper16 description = new ToolsHelper16();
            description.getToolsHelper16(DHelper.getF(R.string.union));
            description.getToolsHelper16(" = ");
            inOut.handleQ(this.byteValue, (byte) 55, 0);
            inOut.handlePutInt(this.intValue);
            inOut.handlePutInt(this.intValue2);
            inOut.handlePutLong(this.longValue);
            inOut.handlePutLong(this.longValue2);
            inOut.handlePutLong(this.longValue3);
            inOut.handlePutInt(length);
            for (int i = 0; i < length; i++) {
                long[] values = this.jArr3;
                values[i] = NumberNameHelper.getToHexString(values[i], this.intArray[i]);
                long[] maxValues = this.longArray;
                maxValues[i] = NumberNameHelper.getToHexString(maxValues[i], this.intArray[i]);
                inOut.handlePutInt(this.intArray[i]);
                inOut.handlePutLong2(this.jArr3[i]);
                inOut.handlePutLong2(this.longArray[i]);
                String valueText = NumberNameHelper.getTrim(0L, this.jArr3[i], this.intArray[i]);
                if ((this.intArray[i] & 805306368) != 0) {
                    valueText = valueText + '~' + NumberNameHelper.getTrim(0L, this.longArray[i], this.intArray[i]);
                }
                if ((this.intArray[i] & 268435456) != 0) {
                    valueText = "≠ " + valueText;
                }
                if (i != 0) {
                    description.getToolsHelper16("; ");
                }
                description.getToolsHelper16(Tools.applySpan(valueText + ((Object) NumberNameHelper.getIntern(this.intArray[i])), NumberNameHelper.getTypeByte(this.intArray[i])));
            }
            this.f0Var2.runPost();
            description.getToolsHelper16(" :");
            if ((this.intValue & 4194304) != 0) {
                description.getToolsHelper16(":");
            }
            description.getToolsHelper16(Tools.getConfigNumberLocale("%,d", Integer.valueOf(this.intValue2)));
            MainService.instance.handleCharSequence(description.getToArray());
            ExitHelper.flag3 = false;
        }
    }

    static class Inner2 {

        long[] jArr3;

        int[] intArray;

        int intValue;

        public Inner2(long[] addresses, int[] intArray) {
            this.jArr3 = addresses;
            this.intArray = intArray;
        }
    }

    static class Inner3 {

        final NumberNameHelper cVar2;

        final int intValue;

        public Inner3(NumberNameHelper item, int i) {
            this.cVar2 = item;
            this.intValue = i;
        }
    }

    static class BadSettingsTask implements Runnable {

        final ExitHelper f0Var2;

        BadSettingsTask(ExitHelper daemon) {
            this.f0Var2 = daemon;
        }

        @Override
        public void run() {
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.bad_settings)).setMessage(DHelper.getF(R.string.freeze_lags)).setPositiveButton(DHelper.getF(R.string.fix_it), new ExitHelperConfigHideClickListener_2(this)).setNegativeButton(DHelper.getF(R.string.skip), (DialogInterface.OnClickListener) null));
        }

        static class ExitHelperConfigHideClickListener_2 implements DialogInterface.OnClickListener {

            final BadSettingsTask f0_q2;

            ExitHelperConfigHideClickListener_2(BadSettingsTask dialogTask) {
                this.f0_q2 = dialogTask;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                Config.getOption(R.id.config_hide_from_game).intValue6 = 0;
                Config.save();
            }
        }

    }

    static class InOutThread extends DaemonThread {

        final ExitHelper f0Var3;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        InOutThread(ExitHelper daemon, String name) {
            super(name);
            this.f0Var3 = daemon;
        }

        private void handleExchange(byte[] message) {
            try {
                Exchanger exchanger = this.f0Var3.exchanger2;
                while (!Thread.interrupted()) {
                    try {
                        exchanger.exchange(message, 500L, TimeUnit.MILLISECONDS);
                        return;
                    } catch (InterruptedException unused) {
                    }
                }
            } catch (Throwable e) {
                WriteHelper.getL("handleMemoryItem failed", e);
            }
        }

        private void handlePost(byte[] message) {
            if (message[0] == 20 && message[1] == 0) {
                handleExchange(message);
            } else {
                LooperHelper.getHandler4().post(new ExitHelperGgNoopTask_2(this, message));
            }
        }

        @Override
        public void run() {
            InOut inOut = this.f0Var3.inOut2;
            while (!Thread.interrupted()) {
                try {
                    byte[] message = inOut.getRead2();
                    ExitHelper.text = null;
                    if (message != null) {
                        handlePost(message);
                    }
                } catch (Throwable e) {
                    WriteHelper.getL("Read error", e);
                    ExitHelper.text = e.toString();
                    LooperHelper.getHandler4().post(new ExitHelperTask_2(this));
                    return;
                }
            }
        }

        static class ExitHelperGgNoopTask_2 implements Runnable {

            final byte[] byteArray;

            final InOutThread exitHelperInOutThread;

            ExitHelperGgNoopTask_2(InOutThread readerThread, byte[] byteArray) {
                this.exitHelperInOutThread = readerThread;
                this.byteArray = byteArray;
            }

            @Override
            public void run() {try {

                try { if (GgNoop.never) {
                                throw new IOException();
                            }
        try {

                    this.exitHelperInOutThread.f0Var3.handleArray3(this.byteArray);
        } catch (Throwable e3) {
            throw GgNoop.<RuntimeException>rethrow(e3);
        }
                } catch (IOException e2) {
                    WriteHelper.getL("Failed process message: " + ((int) this.byteArray[0]) + ' ' + this.byteArray.length, e2);
                };
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
            }
        }

        static class ExitHelperTask_2 implements Runnable {

            final InOutThread exitHelperInOutThread;

            ExitHelperTask_2(InOutThread readerThread) {
                this.exitHelperInOutThread = readerThread;
            }

            @Override
            public void run() {
                this.exitHelperInOutThread.f0Var3.runG0();
            }
        }

    }

    static class FailedLoadThread extends DaemonThread {

        final ExitHelper f0Var2;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        FailedLoadThread(ExitHelper daemon, String name) {
            super(name);
            this.f0Var2 = daemon;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x0177 A[Catch: all -> 0x0189, TRY_LEAVE, TryCatch #3 {all -> 0x0189, blocks: (B:37:0x0171, B:39:0x0177), top: B:76:0x0171 }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0185  */
        /* JADX WARN: Code duplicated, block: B:47:0x0193 A[Catch: all -> 0x01a5, TRY_LEAVE, TryCatch #1 {all -> 0x01a5, blocks: (B:45:0x018d, B:47:0x0193), top: B:74:0x018d }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:55:0x01af A[Catch: all -> 0x01c1, TRY_LEAVE, TryCatch #0 {all -> 0x01c1, blocks: (B:53:0x01a9, B:55:0x01af), top: B:72:0x01a9 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x01bd  */
        /* JADX WARN: Code duplicated, block: B:68:0x0202  */
        /* JADX WARN: Code duplicated, block: B:85:0x0186 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:0x01a2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:0x01be A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:68:0x0202, please report this as an issue */
        @Override
        public void run() {
    /* gg-shared-throwable */ Throwable th = null;
            boolean hasArmeabi;
            String abiList;
            int i;
            int i2;
            int i3;
            String handshakeLog;
            InOut inOut = this.f0Var2.inOut2;
            try {
                String daemonPath = ToolsHelper6.getH();
                ExitHelper daemon = this.f0Var2;
                Inner5 daemonProcess = daemon.getDaemonFailed(daemonPath);
                daemon.exitHelper52 = daemonProcess;
                GgNoopHelper.text = "";
                inOut.handleInputStream(daemonProcess.inputStream2, daemonProcess.outputStream2);
                inOut.setFlag4(true);
                MainService.instance.runQ0();
                WriteHelper.handleStart(daemonProcess.process2, daemonProcess.inputStream3);
                byte[] handshake = inOut.getRead2();
                if (handshake == null) {
                    handshakeLog = "DI: null";
                } else if (handshake.length != 7) {
                    handshakeLog = "DI: " + handshake.length;
                } else {
                    GgNoopHelper6 handshakeReader = new GgNoopHelper6(handshake);
                    byte pointerSize = handshakeReader.getE();
                    InOut.handleP(pointerSize == 8);
                    byte alignment = handshakeReader.getE();
                    if (alignment != 4) {
                        WriteHelper.getI("DI: QE " + ((int) alignment));
                    }
                    this.f0Var2.intValue = handshakeReader.getInt();
                    handshakeLog = "DI: " + ((int) pointerSize) + " " + ((int) alignment) + " " + this.f0Var2.intValue;
                }
                WriteHelper.getD(handshakeLog);
                GgNoopHelper6 infoReader = new GgNoopHelper6(inOut.getRead2());
                infoReader.getE();
                byte[] infoBytes = new byte[infoReader.getE()];
                infoReader.handleArray(infoBytes);
                this.f0Var2.text3 = new String(infoBytes);
                WriteHelper.getD("InOut: x64: " + InOut.flag + "; QE_ALIGN: 4; " + this.f0Var2.intValue + "; " + this.f0Var2.text3);
                this.f0Var2.thread.start();
                MainService.instance.runQ0();
                inOut.runClear();
                this.f0Var2.handleV02((byte) 0);
            } catch (ExitHelperException e) {
                WriteHelper.getL("start daemon failed", e);
                String errorMessage = "" + e.getMessage();
                StringBuilder sb = new StringBuilder();
                try {
                    String abi = Build.CPU_ABI;
                    sb.append(abi);
                    sb.append("; ");
                    hasArmeabi = "armeabi".equals(abi);
                } catch (Throwable e2) {
                    WriteHelper.getS("Failed get ABI", e2);
                    hasArmeabi = false;
                }
                try {
                    String abi = Build.CPU_ABI2;
                    sb.append(abi);
                    sb.append("; ");
                    if ("armeabi".equals(abi)) {
                        hasArmeabi = true;
                    }
                } catch (Throwable e2) {
                    WriteHelper.getS("Failed get ABI", e2);
                }
                try {
                    for (String abi : Build.SUPPORTED_ABIS) {
                        sb.append(abi);
                        sb.append("; ");
                        if ("armeabi".equals(abi)) {
                            hasArmeabi = true;
                        }
                    }
                } catch (Throwable e2) {
                    WriteHelper.getS("Failed get ABI", e2);
                }
                try {
                    for (String abi : Build.SUPPORTED_32_BIT_ABIS) {
                        sb.append(abi);
                        sb.append("; ");
                        if ("armeabi".equals(abi)) {
                            hasArmeabi = true;
                        }
                    }
                } catch (Throwable e2) {
                    WriteHelper.getS("Failed get ABI", e2);
                }
                try {
                    for (String abi : Build.SUPPORTED_64_BIT_ABIS) {
                        sb.append(abi);
                        sb.append("; ");
                        if ("armeabi".equals(abi)) {
                            hasArmeabi = true;
                        }
                    }
                } catch (Throwable e2) {
                    WriteHelper.getS("Failed get ABI", e2);
                }
                if (hasArmeabi && DHelper.getD2("ydwa", "raw") == 0) {
                    errorMessage = errorMessage + "\n\n" + Tools.getN1(R.string.try_arm_version) + ": " + MainActivityHelper.floatValue;
                }
                abiList = sb.toString();
                if (abiList.contains("mips")) {
                    errorMessage = errorMessage + "\n\n" + DHelper.getF(R.string.mips_arch);
                }
                String message = errorMessage + "\n\nABIs: " + abiList + '\n' + ((Object) ToolsHelper6.stringBuilder) + '\n' + Build.VERSION.SDK_INT + '\n' + ((Object) ToolsHelper6.stringBuilder2);
                WriteHelper.getD("Supported ABIs: " + abiList);
                KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.failed_load_daemon)).setMessage(message).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
                inOut.setFlag4(false);
                MainService.instance.runQ0();
                MainService.instance.runQ0();
            } catch (Throwable e) {
                WriteHelper.getL("start daemon failed", e);
                LooperHelper.handleRunnable3(new ExitHelperFailedLoadTask_2(this));
                inOut.setFlag4(false);
                MainService.instance.runQ0();
            }
            ExitHelper.runStart();
        }

        static class ExitHelperFailedLoadTask_2 implements Runnable {

            final FailedLoadThread exitHelperFailedLoadThread;

            ExitHelperFailedLoadTask_2(FailedLoadThread loaderThread) {
                this.exitHelperFailedLoadThread = loaderThread;
            }

            @Override
            public void run() {
                try {
                    AlertDialog dialog = KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.failed_load_daemon)).setMessage(DHelper.getF(R.string.is_device_rooted) + "\n\n" + DHelper.getF(R.string.must_be_root)).setPositiveButton(DHelper.getF(R.string.fix_it), new ExitHelperConfigVspaceClickListener_2(this)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).create();
                    KeyboardHelper.getAlertDialog(dialog);
                    Tools.getFindViewBy(dialog);
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }

            static class ExitHelperConfigVspaceClickListener_2 implements DialogInterface.OnClickListener {

                final ExitHelperFailedLoadTask_2 f0_a0_a2;

                ExitHelperConfigVspaceClickListener_2(ExitHelperFailedLoadTask_2 dialogTask) {
                    this.f0_a0_a2 = dialogTask;
                }

                @Override
                public void onClick(DialogInterface dialog, int which) {
                    if (!Config.vSpaceReal || Config.inVirtualSpace || (Config.intValue2 & 512) == 0) {
                        SettingsListAdapter.showHelpTopic(R.string.work_without_root);
                    } else {
                        Config.getOption(R.id.config_vspace_root).showDialog();
                    }
                }
            }

        }

    }

    static final class Inner5 {

        Process process2;

        OutputStream outputStream2;

        InputStream inputStream2;

        InputStream inputStream3;

        Inner5() {
        }
    }

}

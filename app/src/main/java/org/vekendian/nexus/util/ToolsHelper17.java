package org.vekendian.nexus.util;

import android.app.ActivityManager;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.util.SparseArray;
import android.util.SparseIntArray;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.ExitHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.GgNoopHelper6;
import org.vekendian.nexus.core.HelpGameNotHelper;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.ui.base.DeclaredFieldHelper;


public class ToolsHelper17 {

    private static final Map MAP;

    private static final SparseIntArray SPARSE_INT_ARRAY;
    static final SparseIntArray SPARSE_INT_ARRAY2;
    static ToolsHelper17 toolsHelper17;
    public static HashMap hashMap;

    private ActivityManager activityManager2;

    private PackageManager packageManager2;

    static final Map MAP2 = new ToolsHelperData(128, 0.75f, true);

    static volatile int intValue = 0;

    private static final int INT_VALUE = -1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        SPARSE_INT_ARRAY = sparseIntArray;
        MAP = new HashMap();
        ToolsHelper3.runContains();
        runF();
        for (String uid : ToolsHelper3.getSplit2()) {
            if (uid != null && uid.length() != 0) {
                try {
                    sparseIntArray.put(Integer.parseInt(uid), 1);
                } catch (NumberFormatException e2) {
                    WriteHelper.getL("Failed load bugged uid: " + uid, e2);
                }
            }
        }
        SPARSE_INT_ARRAY2 = new SparseIntArray();
        toolsHelper17 = null;
        hashMap = null;
    }

    public ToolsHelper17(ActivityManager activityManager, PackageManager packageManager) {
        this.activityManager2 = activityManager;
        this.packageManager2 = packageManager;
        toolsHelper17 = this;
    }

    private static void runF() {
        Map map = MAP;
        for (String packageName : ToolsHelper3.getSplit()) {
            if (packageName != null && packageName.length() != 0) {
                map.put(packageName, getToolsHelper18(packageName, null));
            }
        }
    }

    public static void runClear() {
        Map iconCache = MAP2;
        synchronized (iconCache) {
            try {
                intValue++;
                iconCache.clear();
            } catch (Throwable e) {
                throw e;
            }
        }
        Map appCache = MAP;
        int size = appCache.size();
        if (size == 0) {
            return;
        }
        appCache.clear();
        runF();
        WriteHelper.getD("PL: " + size + " -> " + appCache.size());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004a A[PHI: r2
      0x004a: PHI (r2v12 android.content.pm.ApplicationInfo) = 
      (r2v1 android.content.pm.ApplicationInfo)
      (r2v1 android.content.pm.ApplicationInfo)
      (r2v1 android.content.pm.ApplicationInfo)
      (r2v4 android.content.pm.ApplicationInfo)
     binds: [B:20:0x003a, B:25:0x0045, B:26:0x0049, B:22:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd A[Catch: NoSuchMethodError -> 0x00b5, PackageManager$NameNotFoundException -> 0x00b8, TryCatch #3 {PackageManager$NameNotFoundException -> 0x00b8, NoSuchMethodError -> 0x00b5, blocks: (B:66:0x00b0, B:72:0x00bd, B:74:0x00c5, B:75:0x00da, B:77:0x00e4, B:79:0x00ea, B:84:0x00f1, B:87:0x00fb, B:90:0x010b, B:92:0x0113, B:94:0x011b, B:95:0x013d, B:97:0x0141), top: B:109:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00c5 A[Catch: NoSuchMethodError -> 0x00b5, PackageManager$NameNotFoundException -> 0x00b8, TryCatch #3 {PackageManager$NameNotFoundException -> 0x00b8, NoSuchMethodError -> 0x00b5, blocks: (B:66:0x00b0, B:72:0x00bd, B:74:0x00c5, B:75:0x00da, B:77:0x00e4, B:79:0x00ea, B:84:0x00f1, B:87:0x00fb, B:90:0x010b, B:92:0x0113, B:94:0x011b, B:95:0x013d, B:97:0x0141), top: B:109:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00e4 A[Catch: NoSuchMethodError -> 0x00b5, PackageManager$NameNotFoundException -> 0x00b8, TryCatch #3 {PackageManager$NameNotFoundException -> 0x00b8, NoSuchMethodError -> 0x00b5, blocks: (B:66:0x00b0, B:72:0x00bd, B:74:0x00c5, B:75:0x00da, B:77:0x00e4, B:79:0x00ea, B:84:0x00f1, B:87:0x00fb, B:90:0x010b, B:92:0x0113, B:94:0x011b, B:95:0x013d, B:97:0x0141), top: B:109:0x00b0 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:97:0x0141 A[Catch: NoSuchMethodError -> 0x00b5, PackageManager$NameNotFoundException -> 0x00b8, TRY_LEAVE, TryCatch #3 {PackageManager$NameNotFoundException -> 0x00b8, NoSuchMethodError -> 0x00b5, blocks: (B:66:0x00b0, B:72:0x00bd, B:74:0x00c5, B:75:0x00da, B:77:0x00e4, B:79:0x00ea, B:84:0x00f1, B:87:0x00fb, B:90:0x010b, B:92:0x0113, B:94:0x011b, B:95:0x013d, B:97:0x0141), top: B:109:0x00b0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:74:0x00c5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x0141, please report this as an issue */
    private ToolsHelper18 getIndexOf(int pid, int uid, String processName, List list, SparseArray sparseArray) {
        boolean resolved = false;
        String packageName;
        String label;
        boolean isSystem;
        HashMap realUids;
        Integer realUid = null;
        int flags;
        ToolsHelper18 cached;
        String uidPackage;
        String cachedPackage;
        String[] pkgList;
        if (processName.indexOf(58) != -1) {
            processName = processName.split(":", -1)[0];
        }
        boolean looksLikePackage = processName.indexOf(46) != -1 && processName.indexOf(47) == -1;
        ApplicationInfo appInfo = null;
        ToolsHelper18 known = looksLikePackage ? getStartsWith(processName) : null;
        if (known != null) {
            if (known.intValue == INT_VALUE) {
                known.intValue = uid;
            }
            return known;
        }
        if (looksLikePackage) {try {

            try {                if (GgNoop.never) {
                        throw new PackageManager.NameNotFoundException();
                    }

                appInfo = Tools.getRethrow(processName);
                if (appInfo != null) {
                    resolved = true;
                } else {
                    resolved = false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (NoSuchMethodError e) {
                WriteHelper.getThrowable(e);
            };
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        } else {
            resolved = false;
        }
        if (appInfo == null) {
            if (list == null) {
                packageName = processName;
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        packageName = processName;
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo processInfo = (ActivityManager.RunningAppProcessInfo) it.next();
                    if (processInfo != null && processInfo.pid == pid && (pkgList = processInfo.pkgList) != null && pkgList.length > 0) {
                        packageName = pkgList[0];
                        resolved = true;
                        break;
                    }
                }
            }
            if (!Config.vSpaceReal) {
                if (!resolved && (cachedPackage = (String) sparseArray.get(uid)) != null) {
                    packageName = cachedPackage;
                    resolved = true;
                }
                if (!resolved && (uidPackage = getEntrySet(uid)) != null) {
                    sparseArray.put(uid, uidPackage);
                    packageName = uidPackage;
                    resolved = true;
                }
            }
            if (resolved && (cached = getStartsWith(packageName)) != null) {
                if (cached.intValue == INT_VALUE) {
                    cached.intValue = uid;
                }
                if (looksLikePackage) {
                    MAP.put(processName, cached);
                }
                return cached;
            }
        } else {
            packageName = processName;
        }
        ToolsHelper18 entry = new ToolsHelper18(uid, packageName);
        if (resolved) {
            if (appInfo == null) {try {

                try {                    if (GgNoop.never) {
                        throw new PackageManager.NameNotFoundException();
                    }

                    appInfo = Tools.getRethrow(packageName);
                    if (appInfo != null) {
                        label = getJ(packageName, appInfo);
                        entry.text2 = label;
                        if (label != null) {
                            entry.text2 += "";
                        }
                        if (appInfo.sourceDir.startsWith("/system/")) {
                            isSystem = true;
                        } else {
                            flags = appInfo.flags;
                            if ((flags & 128) == 0 || (flags & 1) != 0) {
                                isSystem = true;
                            } else {
                                isSystem = false;
                            }
                        }
                        entry.flag = isSystem;
                        entry.flag2 = (appInfo.flags & 33554432) != 0;
                        entry.text3 = appInfo.nativeLibraryDir;
                        entry.intValue2 = appInfo.uid;
                        realUids = hashMap;
                        if (realUids != null && (realUid = (Integer) realUids.get(packageName)) != null && realUid.intValue() != appInfo.uid) {
                            WriteHelper.getP("real uid: " + appInfo.uid + " != " + realUid);
                            entry.intValue2 = realUid.intValue();
                        }
                        if (entry.intValue2 != uid) {
                            WriteHelper.getP("vs app: " + entry.intValue2 + " != " + uid);
                        }
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    WriteHelper.getL("Package not found: " + entry.text + " [" + entry.intValue + ']', e);
                } catch (NoSuchMethodError e) {
                    WriteHelper.getThrowable(e);
                };
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
            } else if (appInfo != null) {
                label = getJ(packageName, appInfo);
                entry.text2 = label;
                if (label != null) {
                    entry.text2 += "";
                }
                if (appInfo.sourceDir.startsWith("/system/")) {
                    flags = appInfo.flags;
                    if ((flags & 128) == 0) {
                        isSystem = true;
                    } else {
                        isSystem = true;
                    }
                } else {
                    isSystem = true;
                }
                entry.flag = isSystem;
                entry.flag2 = (appInfo.flags & 33554432) != 0;
                entry.text3 = appInfo.nativeLibraryDir;
                entry.intValue2 = appInfo.uid;
                realUids = hashMap;
                if (realUids != null) {
                    WriteHelper.getP("real uid: " + appInfo.uid + " != " + realUid);
                    entry.intValue2 = realUid.intValue();
                }
                if (entry.intValue2 != uid) {
                    WriteHelper.getP("vs app: " + entry.intValue2 + " != " + uid);
                }
            }
        }
        Map map2 = MAP;
        map2.put(packageName, entry);
        if (looksLikePackage && !processName.equals(packageName)) {
            map2.put(processName, entry);
        }
        return entry;
    }

    ToolsHelper18 getStartsWith(String packageName) {
        String ownPackage = Tools.getC0();
        if (packageName.equals(ownPackage)) {
            return getToolsHelper18(ownPackage, "GG");
        }
        return packageName.startsWith("com.bluestacks.") ? getToolsHelper18(packageName, packageName) : (ToolsHelper18) MAP.get(packageName);
    }

    private String getJ(String str, ApplicationInfo applicationInfo) {
        String packageName = applicationInfo.packageName;
        try {
            String applicationLabel = Tools.getApplicationLabel(applicationInfo);
            return applicationLabel != null ? applicationLabel : packageName;
        } catch (Throwable e) {
            WriteHelper.getL("Failed load label for: " + applicationInfo.packageName, e);
            return packageName;
        }
    }

    private static ToolsHelper18 getToolsHelper18(String packageName, String name) {
        ToolsHelper18 placeholder = new ToolsHelper18(INT_VALUE, packageName);
        if (name != null) {
            placeholder.text2 = name;
        }
        placeholder.flag3 = true;
        return placeholder;
    }

    public static Drawable getDrawable2(String packageName) {
        Drawable drawable;
        Drawable copy;
        if (packageName == null) {
            return null;
        }
        Map cache = MAP2;
        synchronized (cache) {
            try {
                drawable = (Drawable) cache.get(packageName);
            } catch (Throwable e) {
                throw e;
            }
        }
        if (drawable == null || (copy = Tools.getConstantState(drawable)) == drawable) {
            return null;
        }
        return copy;
    }

    String getEntrySet(int uid) {
        if (Config.inVirtualSpace) {
            return Config.vSpaceHostPackage;
        }
        String packageName = null;
        if (Config.vSpaceReal) {
            HashMap realUids = hashMap;
            if (realUids != null) {
                for (Map.Entry entry : (Collection<Map.Entry>) realUids.entrySet()) {
                    if (entry != null && ((Integer) entry.getValue()).intValue() == uid) {
                        break;
                    }
                }
                return null;
            }
        } else if (SPARSE_INT_ARRAY.get(uid) != 1) {
            try {
                PackageManager packageManager = this.packageManager2;
                boolean markerWritten = ToolsHelper3.isBytes("uid:" + uid, "uid");
                try {
                    String[] packagesForUid = packageManager.getPackagesForUid(uid);
                    if (packagesForUid != null && packagesForUid.length > 0) {
                        packageName = packagesForUid[0];
                    }
                    ToolsHelper3.handleDelete(markerWritten);
                } catch (Throwable e) {
                    ToolsHelper3.handleDelete(markerWritten);
                    throw e;
                }
            } catch (Throwable e) {
                WriteHelper.getL("Failed getPackagesForUid", e);
            }
        }
        return packageName;
    }

    /* ------------------------------------------------------------- *
     *  .method private n(Landroid/ext/w;)V
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    private void handleZ1n(GgNoopHelper6 v23o) {
        z1nState st = new z1nState();
        st.v22o = this;
        st.v23o = v23o;
        z1n_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void z1n_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class z1nState {
        int intValue;
        int resultI;
        long resultJ;
        double resultD;
        Object resultO;
        int tmpI;
        long tmpJ;
        double tmpD;
        Object tmpO;
        Throwable throwable;
        int v0i;
        long v0j;
        Object v0o;
        double v0d;
        int v1i;
        long v1j;
        Object v1o;
        double v1d;
        int v2i;
        long v2j;
        Object v2o;
        double v2d;
        int v3i;
        long v3j;
        Object v3o;
        double v3d;
        int v4i;
        long v4j;
        Object v4o;
        double v4d;
        int v5i;
        long v5j;
        Object v5o;
        double v5d;
        int v6i;
        long v6j;
        Object v6o;
        double v6d;
        int v7i;
        long v7j;
        Object v7o;
        double v7d;
        int v8i;
        long v8j;
        Object v8o;
        double v8d;
        int v9i;
        long v9j;
        Object v9o;
        double v9d;
        int v10i;
        long v10j;
        Object v10o;
        double v10d;
        int v11i;
        long v11j;
        Object v11o;
        double v11d;
        int v12i;
        long v12j;
        Object v12o;
        double v12d;
        int v13i;
        long v13j;
        Object v13o;
        double v13d;
        int v14i;
        long v14j;
        Object v14o;
        double v14d;
        int v15i;
        long v15j;
        Object v15o;
        double v15d;
        int v16i;
        long v16j;
        Object v16o;
        double v16d;
        int v17i;
        long v17j;
        Object v17o;
        double v17d;
        int v18i;
        long v18j;
        Object v18o;
        double v18d;
        int v19i;
        long v19j;
        Object v19o;
        double v19d;
        int v20i;
        long v20j;
        Object v20o;
        double v20d;
        int v21i;
        long v21j;
        Object v21o;
        double v21d;
        Object v22o;
        Object v23o;
    }

    private static void z1n_run(z1nState st) {
        int pc = st.intValue;
        int tmpI = st.tmpI;
        Object tmpO = st.tmpO;
        Throwable throwable = st.throwable;
        int v0i = st.v0i;
        Object v0o = st.v0o;
        int v1i = st.v1i;
        Object v1o = st.v1o;
        int v2i = st.v2i;
        Object v2o = st.v2o;
        int v3i = st.v3i;
        Object v3o = st.v3o;
        int v4i = st.v4i;
        Object v4o = st.v4o;
        Object v5o = st.v5o;
        Object v6o = st.v6o;
        Object v7o = st.v7o;
        Object v8o = st.v8o;
        Object v9o = st.v9o;
        Object v10o = st.v10o;
        int v11i = st.v11i;
        Object v11o = st.v11o;
        int v12i = st.v12i;
        Object v12o = st.v12o;
        Object v13o = st.v13o;
        int v14i = st.v14i;
        int v15i = st.v15i;
        Object v15o = st.v15o;
        int v16i = st.v16i;
        int v17i = st.v17i;
        Object v18o = st.v18o;
        int v19i = st.v19i;
        int v20i = st.v20i;
        int v21i = st.v21i;
        Object v22o = st.v22o;
        Object v23o = st.v23o;
        while (true) {
            try {
            M130: {
                M22: {
                    M28: {
                        switch (pc) {
                            case 26: {
                                v0o = throwable;
                                v1o = v9o;
                                break M28;
                            }
                            case 24: {
                                v0o = throwable;
                                break M28;
                            }
                            case 115: {
                                v0o = throwable;
                                v1o = "???";
                                pc = 129;
                                tmpI = WriteHelper.getL((String) v1o, (Throwable) v0o);
                                break M130;
                            }
                            default: {
                                v7o = v22o;
                                pc = 1;
                                ((GgNoopHelper6) v23o).runPosition();
                                pc = 3;
                                v8o = new ArrayList();
                                pc = 4;
                                v0o = ToolsHelper17.SPARSE_INT_ARRAY2;
                                pc = 5;
                                ((SparseIntArray) v0o).clear();
                                v9o = null;
                                v0o = "getRunningAppProcesses: start";
                                pc = 8;
                                tmpI = WriteHelper.getD((String) v0o);
                                pc = 9;
                                v0o = ((ToolsHelper17) v7o).activityManager2;
                                pc = 10;
                                tmpO = ((ActivityManager) v0o).getRunningAppProcesses();
                                v1o = tmpO;
                                pc = 13;
                                v0o = new StringBuilder();
                                v2o = "getRunningAppProcesses: end ";
                                pc = 15;
                                tmpO = ((StringBuilder) v0o).append((String) v2o);
                                pc = 16;
                                tmpI = ((List) v1o).size();
                                v2i = tmpI;
                                pc = 18;
                                tmpO = ((StringBuilder) v0o).append(v2i);
                                pc = 19;
                                tmpO = ((StringBuilder) v0o).toString();
                                v0o = tmpO;
                                pc = 21;
                                tmpI = WriteHelper.getD((String) v0o);
                                break M22;
                            }
                        }
                    }
                    v2o = "Failed getRunningAppProcesses";
                    pc = 29;
                    tmpI = WriteHelper.getL((String) v2o, (Throwable) v0o);
                    break M22;
                }
                v10o = v1o;
                pc = 31;
                tmpI = Process.myPid();
                v0i = tmpI;
                v0o = null;
                pc = 33;
                v1o = MainService.instance;
                pc = 34;
                v1o = ((MainService) v1o).exitHelper;
                pc = 35;
                tmpI = ((ExitHelper) v1o).getIntValue();
                v11i = tmpI;
                v11o = null;
                pc = 37;
                v1o = MainService.instance;
                pc = 38;
                v1o = ((MainService) v1o).exitHelper;
                pc = 39;
                tmpI = ((ExitHelper) v1o).getIntValue2();
                v12i = tmpI;
                v12o = null;
                pc = 42;
                v13o = new DeclaredFieldHelper();
                L43: while (true) {
                    pc = 43;
                    tmpI = ((GgNoopHelper6) v23o).getInt();
                    v15i = tmpI;
                    v15o = null;
                    if (v15i != 0 || v15o != null) {
                        pc = 47;
                        tmpI = ((GgNoopHelper6) v23o).getInt();
                        v17i = tmpI;
                        pc = 49;
                        tmpI = (int) ((GgNoopHelper6) v23o).getE();
                        v1i = tmpI;
                        v1o = null;
                        M57: {
                            if (v1i == 0 && v1o == null) {
                                v20i = 0;
                                break M57;
                            } else {
                                v20i = 1;
                                break M57;
                            }
                        }
                        pc = 57;
                        tmpI = ((GgNoopHelper6) v23o).getInt();
                        v21i = tmpI;
                        pc = 59;
                        tmpI = ((GgNoopHelper6) v23o).getInt();
                        v19i = tmpI;
                        pc = 61;
                        tmpI = ((GgNoopHelper6) v23o).getInt();
                        v14i = tmpI;
                        pc = 63;
                        tmpI = ((GgNoopHelper6) v23o).getInt();
                        v1i = tmpI;
                        M117: {
                            if (v1i < 0) {
                                break M117;
                            } else {
                                v2i = 200;
                                if (v1i <= v2i) {
                                    v6o = v23o;
                                    pc = 70;
                                    tmpO = ((GgNoopHelper6) v6o).getPosition4(v1i, (String) v9o);
                                    v18o = tmpO;
                                    if ((v15i == v0i && v15o == v0o)) {
                                        continue L43;
                                    } else {
                                        if ((v15i == v11i && v15o == v11o)) {
                                            continue L43;
                                        } else {
                                            if ((v15i != v12i || v15o != v12o)) {
                                                v1o = v22o;
                                                v2i = v15i;
                                                v3i = v17i;
                                                v4o = v18o;
                                                v5o = v10o;
                                                v6o = v13o;
                                                pc = 82;
                                                tmpO = ((ToolsHelper17) v1o).getIndexOf(v2i, v3i, (String) v4o, (List) v5o, (SparseArray) v6o);
                                                v1o = tmpO;
                                                v1i = 0;
                                                if ((v1o == null && v1i == 0)) {
                                                    continue L43;
                                                } else {
                                                    pc = 85;
                                                    v2o = ((ToolsHelper18) v1o).text;
                                                    pc = 86;
                                                    tmpO = Tools.getC0();
                                                    v3o = tmpO;
                                                    pc = 88;
                                                    tmpI = (((String) v2o).equals(v3o)) ? 1 : 0;
                                                    v2i = tmpI;
                                                    v2o = null;
                                                    if (v2i == 0 && v2o == null) {
                                                        v2o = null;
                                                        v3i = v14i;
                                                        v3o = null;
                                                        v4i = v15i;
                                                        v15o = v1o;
                                                        v16i = v4i;
                                                        pc = 98;
                                                        v2o = new ToolsHelperProcessName((ToolsHelper18) v15o, v16i, v17i, (String) v18o, v19i, (v20i != 0), v21i);
                                                        pc = 99;
                                                        tmpI = (((List) v8o).add(v2o)) ? 1 : 0;
                                                        if (v3i == 0 && v3o == null) {
                                                            continue L43;
                                                        } else {
                                                            pc = 101;
                                                            v1o = ToolsHelper17.SPARSE_INT_ARRAY2;
                                                            pc = 102;
                                                            ((SparseIntArray) v1o).put(v4i, v3i);
                                                            pc = 104;
                                                            v1o = new StringBuilder();
                                                            v2o = "Tracer: ";
                                                            pc = 106;
                                                            tmpO = ((StringBuilder) v1o).append((String) v2o);
                                                            pc = 107;
                                                            tmpO = ((StringBuilder) v1o).append(v3i);
                                                            v2o = " -> ";
                                                            pc = 109;
                                                            tmpO = ((StringBuilder) v1o).append((String) v2o);
                                                            pc = 110;
                                                            tmpO = ((StringBuilder) v1o).append(v4i);
                                                            pc = 111;
                                                            tmpO = ((StringBuilder) v1o).toString();
                                                            v1o = tmpO;
                                                            pc = 113;
                                                            tmpI = WriteHelper.getD((String) v1o);
                                                            continue L43;
                                                        }
                                                    } else {
                                                        continue L43;
                                                    }
                                                }
                                            } else {
                                                continue L43;
                                            }
                                        }
                                    }
                                } else {
                                    break M117;
                                }
                            }
                        }
                        pc = 118;
                        v0o = new StringBuilder();
                        v2o = "Bad cmdline length: ";
                        pc = 120;
                        tmpO = ((StringBuilder) v0o).append((String) v2o);
                        pc = 121;
                        tmpO = ((StringBuilder) v0o).append(v1i);
                        pc = 122;
                        tmpO = ((StringBuilder) v0o).toString();
                        v0o = tmpO;
                        pc = 125;
                        v1o = new RuntimeException();
                        pc = 126;
                        tmpI = WriteHelper.getL((String) v0o, (Throwable) v1o);
                        break M130;
                    } else {
                        break M130;
                    }
                }
            }
            pc = 130;
            v0o = MainService.instance;
            pc = 131;
            v0o = ((MainService) v0o).helpGameNotHelper;
            pc = 132;
            tmpO = ((ToolsHelper17) v7o).getPackageName2((List) v8o, (List) v10o);
            v1o = tmpO;
            pc = 134;
            ((HelpGameNotHelper) v0o).handleHelpGameNot((List) v1o);
            return;
            } catch (Throwable e) {
                int h = z1n_handler(pc, e);
                if (h < 0) {
                    z1n_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] z1n_ctypes = {
        IOException.class
    };
    private static final int[] z1n_handlers = {
        7, 12, 26, -1, 12, 22, 24, -1, 31, 127, 115, 0
    };
    private static int z1n_handler(int pc, Throwable obj) {
        for (int i = 0; i < z1n_handlers.length; i += 4) {
            if (pc < z1n_handlers[i] || pc >= z1n_handlers[i + 1]) {
                continue;
            }
            int ti = z1n_handlers[i + 3];
            if (ti < 0 || z1n_ctypes[ti].isInstance(obj)) {
                return z1n_handlers[i + 2];
            }
        }
        return -1;
    }
    public static void handleGgNoopHelper(GgNoopHelper6 wVar) {
        toolsHelper17.handleZ1n(wVar);
    }

    public static void handleList(List processes) {
        if (processes == null) {
            return;
        }
        int generation = intValue + 1;
        intValue = generation;
        handleList2(processes, generation, 0, Math.min(processes.size(), 128));
    }

    static void handleList2(List processes, int generation, int start, int end) {
        LooperHelper.handleRunnable2(new ToolsHelperTask2_2(generation, start, end, processes));
    }

    public static void handleR(String packageName, Drawable drawable) {
        Drawable copy;
        if (packageName == null || drawable == null || (copy = Tools.getConstantState(drawable)) == null || copy == drawable) {
            return;
        }
        Map cache = MAP2;
        synchronized (cache) {
            try {
                cache.put(packageName, copy);
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    private List getPackageName2(List processes, List runningAppProcesses) {
Throwable e = null;
        long weightFactor = 0L;
        ToolsHelperProcessName process;
        String classNotFoundMessage = "Class not found";
        ToolsHelperProcessName[] processArray = (ToolsHelperProcessName[]) processes.toArray(new ToolsHelperProcessName[processes.size()]);
        char c2 = 0;
        for (ToolsHelperProcessName processInfo : processArray) {
            processInfo.longValue = 0L;
        }
        int sourceCount = 2;
        List[] sources = new List[2];
        try {
            sources[0] = this.activityManager2.getRunningTasks(50);
        } catch (Throwable e5) {
            WriteHelper.getL("Failed getRunningTasks", e5);
        }
        char c3 = 1;
        sources[1] = runningAppProcesses;
        int sourceIndex = 0;
        while (sourceIndex < sourceCount) {
            List source = sources[sourceIndex];
            if (source != null) {
                boolean[] matched = new boolean[processArray.length];
                int position = 0;
                while (position < source.size()) {
                    Object entry = source.get(position);
                    if (entry != null) {
                        String[] packages = null;
                        try {
                            if (entry instanceof ActivityManager.RunningTaskInfo) {
                                ActivityManager.RunningTaskInfo taskInfo = (ActivityManager.RunningTaskInfo) entry;
                                String[] taskPackages = new String[sourceCount];
                                taskPackages[c2] = taskInfo.topActivity != null ? taskInfo.topActivity.getPackageName() : null;
                                String packageName = taskInfo.baseActivity != null ? taskInfo.baseActivity.getPackageName() : null;
                                taskPackages[c3] = packageName;
                                try {
                                    String topPackage = taskPackages[c2];
                                    if (topPackage != null && topPackage.equals(packageName)) {
                                        taskPackages[c3] = null;
                                    }
                                    weightFactor = 1000000;
                                    packages = taskPackages;
                                } catch (NoClassDefFoundError e2) {
                                    e = e2;
                                    packages = taskPackages;
                                    WriteHelper.getS(classNotFoundMessage, e);
                                    weightFactor = 0;
                                }
                            } else {
                                weightFactor = 0;
                            }
                        } catch (NoClassDefFoundError e2) {
                            e = e2;
                        }
                        try {
                            if (entry instanceof ActivityManager.RunningAppProcessInfo) {
                                packages = ((ActivityManager.RunningAppProcessInfo) entry).pkgList;
                                weightFactor = 1000;
                            }
                        } catch (NoClassDefFoundError e2) {
                            WriteHelper.getS(classNotFoundMessage, e2);
                        }
                        if (packages != null) {
                            int length = packages.length;
                            int packageIndex = 0;
                            while (packageIndex < length) {
                                String pkg = packages[packageIndex];
                                if (pkg != null) {
                                    int processIndex = 0;
                                    while (processIndex < processArray.length) {
                                        if (!matched[processIndex] && (process = processArray[processIndex]) != null && pkg.equals(process.text3)) {
                                            process.longValue += ((long) (source.size() - position)) * weightFactor;
                                            matched[processIndex] = true;
                                        }
                                        processIndex++;
                                        sourceIndex = sourceIndex;
                                        classNotFoundMessage = classNotFoundMessage;
                                        length = length;
                                    }
                                }
                                packageIndex++;
                                sourceIndex = sourceIndex;
                                classNotFoundMessage = classNotFoundMessage;
                                length = length;
                            }
                        }
                    }
                    position++;
                    sourceIndex = sourceIndex;
                    classNotFoundMessage = classNotFoundMessage;
                    c2 = 0;
                    sourceCount = 2;
                    c3 = 1;
                }
            }
            sourceIndex++;
            classNotFoundMessage = classNotFoundMessage;
            c2 = 0;
            sourceCount = 2;
            c3 = 1;
        }
        try {
            Arrays.sort(processArray);
        } catch (Throwable e2) {
            WriteHelper.getThrowable(e2);
        }
        ArrayList result = new ArrayList(processArray.length);
        for (ToolsHelperProcessName processInfo : processArray) {
            result.add(processInfo);
        }
        return result;
    }

    static class ToolsHelperTask2_2 implements Runnable {

        final int intValue;

        final int intValue2;

        final int intValue3;

        final List list2;

        ToolsHelperTask2_2(int generation, int start, int end, List processes) {
            this.intValue = generation;
            this.intValue2 = start;
            this.intValue3 = end;
            this.list2 = processes;
        }

        @Override
        public void run() {
            if (this.intValue != ToolsHelper17.intValue) {
                return;
            }
            int batchEnd = Math.min(this.intValue2 + 8, this.intValue3);
            for (int index = this.intValue2; index < batchEnd; index++) {
                if (this.intValue != ToolsHelper17.intValue) {
                    return;
                }
                ToolsHelperProcessName process = (ToolsHelperProcessName) this.list2.get(index);
                if (process != null && !process.flag5) {
                    process.handleI(this.intValue);
                }
            }
            if (batchEnd < this.intValue3) {
                LooperHelper.getHandler3().post(new ToolsHelperTask3_2(this, batchEnd));
            }
        }

        static class ToolsHelperTask3_2 implements Runnable {

            final int intValue;

            final ToolsHelperTask2_2 z1_b2;

            ToolsHelperTask3_2(ToolsHelperTask2_2 batchTask, int nextStart) {
                this.z1_b2 = batchTask;
                this.intValue = nextStart;
            }

            @Override
            public void run() {
                ToolsHelperTask2_2 batchTask = this.z1_b2;
                ToolsHelper17.handleList2(batchTask.list2, batchTask.intValue, this.intValue, batchTask.intValue3);
            }
        }

    }

}

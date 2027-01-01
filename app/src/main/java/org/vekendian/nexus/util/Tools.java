package org.vekendian.nexus.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.provider.Settings;
import android.system.Os;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.text.style.ForegroundColorSpan;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.Editable;
import android.text.method.LinkMovementMethod;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import android.text.TextWatcher;
import android.text.style.BackgroundColorSpan;

import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.config.ToastHelper;
import org.vekendian.nexus.core.ClickEditHelper;
import org.vekendian.nexus.core.DHelper;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.GgNoopHelper;
import org.vekendian.nexus.core.KeyboardHelper;
import org.vekendian.nexus.core.LastRunFailedHelper;
import org.vekendian.nexus.core.LastRunThread;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.MainActivityHelper;
import org.vekendian.nexus.core.NumberNameHelper;
import org.vekendian.nexus.core.TextHelper;
import org.vekendian.nexus.core.TextHelperToHex;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.data.CheckedLongSparseArray;
import org.vekendian.nexus.data.ContainerArrays;
import org.vekendian.nexus.data.SearchResultList;
import org.vekendian.nexus.model.DefensiveURLSpan;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.system.process.ProcessBuilder;
import org.vekendian.nexus.ui.activity.MainActivity;
import org.vekendian.nexus.ui.base.TabIndicatorHoloInflater;
import org.vekendian.nexus.ui.base.ViewG;
import org.vekendian.nexus.widget.ScrollView;


public abstract class Tools {

    public static final Random RANDOM = new Random(System.currentTimeMillis());

    private static volatile int intValue;

    private static float floatValue;

    private static volatile int intValue2;

    static volatile int intValue3;

    private static Pattern pattern;

    static InputMethodManager inputMethodManager2;
    private static String text;
    private static String text2;
    private static String text3;
    private static volatile PackageManager packageManager2;
    private static volatile String text4;
    private static String text5;
    private static final ToolsIntValue TOOLS_INT_VALUE;
    private static int[] intArray;
    private static volatile Object object;
    private static volatile WeakReference weakReference2;
    private static int intValue4;
    private static WeakReference weakReference3;
    private static volatile boolean flag;
    private static volatile byte byteValue;
    public static volatile String[] stringArray;
    private static volatile int intValue5;

    static {
        intValue = Build.VERSION.SDK_INT >= 23 ? -1 : 1;
        floatValue = 0.0f;
        intValue2 = -1;
        intValue3 = -1;
        pattern = Pattern.compile("(\\d+)");
        text = null;
        text2 = null;
        text3 = null;
        packageManager2 = null;
        text4 = null;
        text5 = null;
        TOOLS_INT_VALUE = new ToolsIntValue(null);
        intArray = new int[]{R.string.unit_seconds_short, 60, R.string.unit_minutes_short, 60, R.string.unit_hours_short, 24, R.string.unit_days_short, 365, R.string.unit_years_short, -1};
        object = null;
        weakReference2 = new WeakReference(null);
        intValue4 = 0;
        weakReference3 = new WeakReference(null);
        flag = false;
        byteValue = (byte) 0;
        stringArray = null;
        intValue5 = -1;
    }

    public static void handleA(String text, boolean addToHistory) {
        if (text == null) {
            return;
        }
        LooperHelper.handleRunnable3(new CopiedTask(text, addToHistory));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4 A[Catch: all -> 0x00ca, TRY_LEAVE, TryCatch #3 {all -> 0x00ca, blocks: (B:31:0x005e, B:33:0x00b4, B:35:0x00be, B:38:0x00c4, B:39:0x00c9, B:43:0x00cd, B:44:0x00d1, B:45:0x00d2, B:47:0x00d6, B:34:0x00ba), top: B:62:0x005e, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4 A[Catch: all -> 0x00ca, TryCatch #3 {all -> 0x00ca, blocks: (B:31:0x005e, B:33:0x00b4, B:35:0x00be, B:38:0x00c4, B:39:0x00c9, B:43:0x00cd, B:44:0x00d1, B:45:0x00d2, B:47:0x00d6, B:34:0x00ba), top: B:62:0x005e, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6 A[Catch: all -> 0x00ca, TRY_LEAVE, TryCatch #3 {all -> 0x00ca, blocks: (B:31:0x005e, B:33:0x00b4, B:35:0x00be, B:38:0x00c4, B:39:0x00c9, B:43:0x00cd, B:44:0x00d1, B:45:0x00d2, B:47:0x00d6, B:34:0x00ba), top: B:62:0x005e, inners: #5 }] */
    public static PackageInfo getToolsA0(String v20o, int v21i) throws PackageManager.NameNotFoundException {
        toolsA0State st = new toolsA0State();
        st.v20o = v20o;
        st.v21i = v21i;
        return toolsA0_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void toolsA0_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class toolsA0State {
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
        Object v20o;
        int v21i;
    }

    private static PackageInfo toolsA0_run(toolsA0State st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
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
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        Object v9o = st.v9o;
        Object v10o = st.v10o;
        Object v11o = st.v11o;
        Object v12o = st.v12o;
        Object v13o = st.v13o;
        int v14i = st.v14i;
        Object v15o = st.v15o;
        Object v16o = st.v16o;
        int v17i = st.v17i;
        Object v18o = st.v18o;
        int v19i = st.v19i;
        Object v20o = st.v20o;
        int v21i = st.v21i;
        while (true) {
            try {
            M124: {
                M123: {
                    M47: {
                        M39: {
                            M34: {
                                switch (pc) {
                                    case 36: {
                                        v0o = throwable;
                                        break M34;
                                    }
                                    case 29: {
                                        v0o = throwable;
                                        v7o = v0o;
                                        pc = 31;
                                        ToolsHelper3.handleDelete((v5i != 0));
                                        pc = 32;
                                        throw (Throwable) v7o;
                                    }
                                    case 27: {
                                        v0o = throwable;
                                        break M39;
                                    }
                                    case 33: {
                                        v0o = throwable;
                                        break M34;
                                    }
                                    case 107: {
                                        v0o = throwable;
                                        v1i = (v0o instanceof PackageManager.NameNotFoundException) ? 1 : 0;
                                        v1o = null;
                                        if (v1i != 0 || v1o != null) {
                                            pc = 121;
                                            v0o = (PackageManager.NameNotFoundException) v0o;
                                            pc = 122;
                                            throw (Throwable) v0o;
                                        } else {
                                            pc = 119;
                                            tmpI = WriteHelper.getL((String) v4o, (Throwable) v0o);
                                            break M123;
                                        }
                                    }
                                    case 109: {
                                        v0o = throwable;
                                        v1o = v0o;
                                        pc = 111;
                                        ToolsHelper3.handleDelete((v2i != 0));
                                        pc = 112;
                                        throw (Throwable) v1o;
                                    }
                                    default: {
                                        v1o = v20o;
                                        pc = 1;
                                        v2o = String.class;
                                        pc = 2;
                                        tmpI = (ToolsHelper3.isContains((String) v20o)) ? 1 : 0;
                                        v0i = tmpI;
                                        v0o = null;
                                        v3o = null;
                                        if (v0i == 0 && v0o == null) {
                                            pc = 15;
                                            tmpO = Tools.getPackageManager2();
                                            v0o = tmpO;
                                            v0i = 0;
                                            v4o = "Failed getPackageInfo";
                                            if ((v0o == null && v0i == 0)) {
                                                v7o = v3o;
                                                v7i = 0;
                                                break M47;
                                            } else {
                                                v5o = "pkg_info";
                                                pc = 20;
                                                tmpI = (ToolsHelper3.isBytes((String) v1o, (String) v5o)) ? 1 : 0;
                                                v5i = tmpI;
                                                v6i = v21i;
                                                pc = 23;
                                                tmpO = ((PackageManager) v0o).getPackageInfo((String) v1o, v6i);
                                                v7o = tmpO;
                                                v7i = 0;
                                                pc = 25;
                                                ToolsHelper3.handleDelete((v5i != 0));
                                                break M47;
                                            }
                                        } else {
                                            pc = 7;
                                            v0o = new StringBuilder();
                                            v2o = "Failed getPackageInfo, isBuggedPackage: ";
                                            pc = 9;
                                            tmpO = ((StringBuilder) v0o).append((String) v2o);
                                            pc = 10;
                                            tmpO = ((StringBuilder) v0o).append((String) v1o);
                                            pc = 11;
                                            tmpO = ((StringBuilder) v0o).toString();
                                            v0o = tmpO;
                                            pc = 13;
                                            tmpI = WriteHelper.getI((String) v0o);
                                            break M124;
                                        }
                                    }
                                }
                            }
                            v7o = v3o;
                            v7i = 0;
                            break M39;
                        }
                        v5i = (v0o instanceof PackageManager.NameNotFoundException) ? 1 : 0;
                        v5o = null;
                        if (v5i != 0 || v5o != null) {
                            pc = 43;
                            v0o = (PackageManager.NameNotFoundException) v0o;
                            pc = 44;
                            throw (Throwable) v0o;
                        } else {
                            pc = 41;
                            tmpI = WriteHelper.getL((String) v4o, (Throwable) v0o);
                            break M47;
                        }
                    }
                    if ((v7o != null || v7i != 0)) {
                        break M123;
                    } else {
                        pc = 48;
                        tmpO = Tools.getDeclaredMethod();
                        v0o = tmpO;
                        v0i = 0;
                        if ((v0o == null && v0i == 0)) {
                            break M123;
                        } else {
                            pc = 51;
                            tmpO = ((Object) v0o).getClass();
                            v5o = tmpO;
                            v14i = 2;
                            pc = 54;
                            v15o = new ToolsGgNoop[v14i];
                            v16o = null;
                            v10o = "getPackageInfo";
                            v8i = 3;
                            pc = 58;
                            v11o = new Class[v8i];
                            v17i = 0;
                            pc = 60;
                            ((Object[]) v11o)[v17i] = v2o;
                            pc = 61;
                            v18o = Integer.TYPE;
                            v19i = 1;
                            pc = 63;
                            ((Object[]) v11o)[v19i] = v18o;
                            pc = 64;
                            ((Object[]) v11o)[v14i] = v18o;
                            pc = 65;
                            v13o = new Object[v8i];
                            pc = 66;
                            ((Object[]) v13o)[v17i] = v1o;
                            pc = 67;
                            tmpO = Integer.valueOf(v21i);
                            v8o = tmpO;
                            pc = 69;
                            ((Object[]) v13o)[v19i] = v8o;
                            pc = 70;
                            tmpO = Integer.valueOf(v17i);
                            v8o = tmpO;
                            pc = 72;
                            ((Object[]) v13o)[v14i] = v8o;
                            v9o = v5o;
                            v12o = v0o;
                            pc = 76;
                            v16o = new ToolsGgNoop((Class) v9o, (String) v10o, (Class[]) v11o, v12o, (Object[]) v13o);
                            pc = 77;
                            ((Object[]) v15o)[v17i] = v16o;
                            v16o = null;
                            v10o = "getPackageInfo";
                            pc = 80;
                            v11o = new Class[v14i];
                            pc = 81;
                            ((Object[]) v11o)[v17i] = v2o;
                            pc = 82;
                            ((Object[]) v11o)[v19i] = v18o;
                            pc = 83;
                            v13o = new Object[v14i];
                            pc = 84;
                            ((Object[]) v13o)[v17i] = v1o;
                            pc = 85;
                            tmpO = Integer.valueOf(v21i);
                            v2o = tmpO;
                            pc = 87;
                            ((Object[]) v13o)[v19i] = v2o;
                            v9o = v5o;
                            v12o = v0o;
                            pc = 91;
                            v16o = new ToolsGgNoop((Class) v9o, (String) v10o, (Class[]) v11o, v12o, (Object[]) v13o);
                            pc = 92;
                            ((Object[]) v15o)[v19i] = v16o;
                            pc = 93;
                            tmpO = Tools.getMethods((Class) v5o, (ToolsGgNoop[]) v15o);
                            v0o = tmpO;
                            v0i = 0;
                            M113: {
                                if ((v0o == null && v0i == 0)) {
                                    break M113;
                                } else {
                                    v2o = "pkg_info2";
                                    pc = 97;
                                    tmpI = (ToolsHelper3.isBytes((String) v1o, (String) v2o)) ? 1 : 0;
                                    v2i = tmpI;
                                    pc = 99;
                                    tmpO = ((ToolsGgNoop) v0o).getInvoke();
                                    v3o = tmpO;
                                    v3i = 0;
                                    pc = 101;
                                    ToolsHelper3.handleDelete((v2i != 0));
                                    if ((v3o == null && v3i == 0)) {
                                        pc = 105;
                                        v0o = new PackageManager.NameNotFoundException((String) v1o);
                                        pc = 106;
                                        throw (Throwable) v0o;
                                    } else {
                                        break M113;
                                    }
                                }
                            }
                            v0i = (v3o instanceof PackageInfo) ? 1 : 0;
                            v0o = null;
                            if (v0i == 0 && v0o == null) {
                                break M123;
                            } else {
                                pc = 115;
                                v3o = (PackageInfo) v3o;
                                break M124;
                            }
                        }
                    }
                }
                v3o = v7o;
                break M124;
            }
            resultO = v3o;
            return (PackageInfo) resultO;
            } catch (Throwable e) {
                int h = toolsA0_handler(pc, e);
                if (h < 0) {
                    toolsA0_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] toolsA0_ctypes = {
    };
    private static final int[] toolsA0_handlers = {
        19, 22, 36, -1, 23, 25, 29, -1, 25, 26, 27, -1, 31, 33, 33, -1, 51, 99, 107, -1, 99, 101, 109, -1, 101, 116, 107, -1
    };
    private static int toolsA0_handler(int pc, Throwable obj) {
        for (int i = 0; i < toolsA0_handlers.length; i += 4) {
            if (pc < toolsA0_handlers[i] || pc >= toolsA0_handlers[i + 1]) {
                continue;
            }
            int ti = toolsA0_handlers[i + 3];
            if (ti < 0 || toolsA0_ctypes[ti].isInstance(obj)) {
                return toolsA0_handlers[i + 2];
            }
        }
        return -1;
    }
    public static void handleListView(ListView listView, ToolsHelper scrollPosition) {
        if (scrollPosition == null) {
            return;
        }
        handlePost(listView, scrollPosition.intValue, scrollPosition.intValue2);
    }

    public static void handleTrim(String pkg, StringBuilder sb) {
        PackageInfo packageInfo;
        StringBuilder output = sb == null ? new StringBuilder() : sb;
        output.append("\nActivities:\n");
        if (sb == null) {
            WriteHelper.getD(output.toString().trim());
            output = new StringBuilder();
        }
        try {
            packageInfo = getToolsA0(pkg, 1);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            output.append("Null for: " + pkg);
            if (sb != null) {
                return;
            }
        } else {
            ActivityInfo[] activityInfoArr = packageInfo.activities;
            if (activityInfoArr != null) {
                for (ActivityInfo activityInfo : activityInfoArr) {
                    try {
                        output.append(activityInfo);
                        if (activityInfo != null) {
                            output.append('\n');
                            for (Field field : ActivityInfo.class.getFields()) {
                                int modifiers = field.getModifiers();
                                if (Modifier.isPublic(modifiers) && !Modifier.isStatic(modifiers)) {
                                    output.append(field.getName());
                                    output.append(": ");
                                    try {
                                        output.append(field.get(activityInfo));
                                    } catch (Throwable e) {
                                        output.append(e);
                                    }
                                    output.append("; ");
                                }
                            }
                        }
                    } catch (Throwable e) {
                        output.append(e);
                    }
                    try {
                        ComponentName componentName = new ComponentName(pkg, activityInfo.name);
                        output.append("enabled: ");
                        output.append(getPackageManager2().getComponentEnabledSetting(componentName));
                        output.append("; ");
                    } catch (Throwable e) {
                        output.append(e);
                    }
                    output.append('\n');
                    if (sb == null) {
                        WriteHelper.getD(output.toString().trim());
                        output = new StringBuilder();
                    }
                }
                return;
            }
            output.append("Null");
            if (sb != null) {
                return;
            }
        }
        WriteHelper.getD(output.toString().trim());
    }

    public static PackageManager getPackageManager2() {
        if (packageManager2 == null && TOOLS_INT_VALUE.isIntValue(1)) {
            try {
                packageManager2 = MainActivity.instance.getPackageManager();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            TOOLS_INT_VALUE.handleIntValue(1);
        }
        if (packageManager2 == null && TOOLS_INT_VALUE.isIntValue(2)) {
            try {
                packageManager2 = MainActivity.instance.getApplication().getPackageManager();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            TOOLS_INT_VALUE.handleIntValue(2);
        }
        if (packageManager2 == null && TOOLS_INT_VALUE.isIntValue(4)) {
            try {
                packageManager2 = MainActivity.instance.getApplicationContext().getPackageManager();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            TOOLS_INT_VALUE.handleIntValue(4);
        }
        if (packageManager2 == null && TOOLS_INT_VALUE.isIntValue(8)) {
            try {
                packageManager2 = MainService.context.getPackageManager();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            TOOLS_INT_VALUE.handleIntValue(8);
        }
        if (packageManager2 == null && TOOLS_INT_VALUE.isIntValue(16)) {
            try {
                packageManager2 = MainService.context.getApplicationContext().getPackageManager();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
            TOOLS_INT_VALUE.handleIntValue(16);
        }
        return packageManager2;
    }

    public static void handlePost(ListView listView, int position, int offsetTop) {
        listView.setSelectionFromTop(position, offsetTop);
        listView.post(new SelectionFromTask(listView, position, offsetTop));
    }

    private static void handleChildAt(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            try {
                View child = viewGroup.getChildAt(i);
                if (child != null) {
                    child.setSoundEffectsEnabled(false);
                    if (child instanceof ViewGroup) {
                        handleChildAt((ViewGroup) child);
                    }
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
    }

    public static String getC0() {
        String packageName = text;
        return packageName == null ? MainActivityHelper.TEXT3 : packageName;
    }

    public static void handleOnHierarchyChange(ListView listView, int textAppearanceResId) {
        listView.setOnHierarchyChangeListener(new HierarchyChangeListener(textAppearanceResId));
    }

    public static void handleClass(DialogInterface dialog) {
        dialog.getClass();
        LooperHelper.handleRunnable3(new DismissTask(dialog));
    }

    public static int applyAccessible(Process process) {
        try {
            Field pidField = process.getClass().getDeclaredField("pid");
            pidField.setAccessible(true);
            int pid = pidField.getInt(process);
            pidField.setAccessible(false);
            return pid;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static void handleTextAppearance(TextView textView, int resId) {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                textView.setTextAppearance(resId);
            } else {
                textView.setTextAppearance(textView.getContext(), resId);
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public static void handleWeakReference(WeakReference dialogRef) {
        AlertDialog alertDialog;
        if (dialogRef == null || (alertDialog = (AlertDialog) dialogRef.get()) == null) {
            return;
        }
        handleClass(alertDialog);
    }

    public static int getFind() {
        try {
            RandomAccessFile meminfoFile = new RandomAccessFile("/proc/meminfo", "r");
            Matcher matcher = pattern.matcher(meminfoFile.readLine());
            String lastNumber = "-2";
            while (matcher.find()) {
                lastNumber = matcher.group(1);
            }
            meminfoFile.close();
            return Integer.parseInt(lastNumber);
        } catch (Throwable e) {
            WriteHelper.getS("Failed get RAM size", e);
            return -1;
        }
    }

    public static void handleSoundEffectsEnabled(View view) {
        if ((Config.intValue2 & 32) == 0 && view != null) {
            View rootView = getParent2(view);
            rootView.setSoundEffectsEnabled(false);
            if (rootView instanceof ViewGroup) {
                handleChildAt((ViewGroup) rootView);
            }
        }
    }

    public static String getInsert(double seconds) {
        long higherUnits;
        StringBuilder sb = new StringBuilder();
        long remaining = Math.abs((long) seconds);
        int unitIndex = 0;
        while (true) {
            int[] units = intArray;
            if (unitIndex >= units.length) {
                break;
            }
            int unitSize = units[unitIndex + 1];
            if (unitSize <= 0) {
                higherUnits = 0;
            } else {
                long divisor = unitSize;
                long remainder = remaining % divisor;
                higherUnits = remaining / divisor;
                remaining = remainder;
            }
            if (remaining >= 0) {
                if (sb.length() > 0) {
                    sb.insert(0, ":");
                }
                if (unitIndex == 0) {
                    sb.insert(0, getConfigNumberLocale("%f", Double.valueOf(Math.abs(seconds) % ((double) unitSize))).replaceFirst("\\D?0+$", ""));
                } else {
                    sb.insert(0, remaining);
                }
            }
            if (higherUnits == 0) {
                break;
            }
            unitIndex += 2;
            remaining = higherUnits;
        }
        if (sb.length() == 0) {
            sb.insert(0, "0");
        }
        if (seconds < 0.0d) {
            sb.insert(0, "-");
        }
        return sb.toString();
    }

    public static String getReplace(String str) {
        return stringArray != null ? str.replace(stringArray[0], stringArray[1]) : str;
    }

    private static void handleView(View view, WindowManager.LayoutParams layoutParams, boolean add) {
        getWindow2(layoutParams);
        LooperHelper.handleRunnable3(new MainServiceTask(add, layoutParams, view));
    }

    public static float getDisplayMetrics(float dp) {
        Context context;
        float density = floatValue;
        if (density == 0.0f && (context = getContext2()) != null) {
            density = context.getResources().getDisplayMetrics().density;
        }
        if (density == 0.0f) {
            density = 1.0f;
        }
        return dp * density;
    }

    public static Drawable getCurrentTimeMillis(Drawable drawable, int size) {
Throwable error = null;
        Bitmap bitmap;
        try {
            if (!(drawable instanceof BitmapDrawable) || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null) {
                return drawable;
            }
            int maxSize = size + 4;
            if (bitmap.getWidth() <= maxSize && bitmap.getHeight() <= maxSize) {
                return drawable;
            }
            long startTime = System.currentTimeMillis();
            BitmapDrawable bitmapDrawable = new BitmapDrawable(getContext2().getResources(), Bitmap.createScaledBitmap(bitmap, size, size, false));
            try {
                WriteHelper.getD("getResized: " + bitmap.getWidth() + 'x' + bitmap.getHeight() + " -> " + size + 'x' + size + " in " + (System.currentTimeMillis() - startTime));
                return bitmapDrawable;
            } catch (Throwable e) {
                error = e;
                drawable = bitmapDrawable;
            }
        } catch (Throwable e) {
            error = e;
        }
        WriteHelper.getThrowable(error);
        return drawable;
    }

    public static void handleLayoutParams(View view, float width) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) width;
            view.setLayoutParams(layoutParams);
        }
    }

    public static int getH() {
        if (intValue2 < 0) {
            intValue2 = (int) getDisplayMetrics(48.0f);
        }
        return intValue2;
    }

    private static String getNextInt() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            int charIndex = RANDOM.nextInt(63);
            sb.append((char) (charIndex < 10 ? charIndex + 48 : charIndex < 36 ? charIndex + 55 : charIndex + 61));
        }
        return sb.toString();
    }

    public static void handleH1(int resId) {
        handleK1(DHelper.getF(resId), 1);
    }

    public static Process getProcess(String[] cmdarray) {
        return getContains(cmdarray, null, null);
    }

    public static View getParent2(View view) {
        View rootView = view.getRootView();
        if (rootView != null) {
            return rootView;
        }
        while (true) {
            Object parent = view.getParent();
            if (parent == null || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return view;
    }

    public static void handleI1(int resId, int duration) {
        handleK1(DHelper.getF(resId), duration);
    }

    public static Process getProcess2(String[] cmdarray, String[] envp) {
        return getContains(cmdarray, envp, null);
    }

    public static ToolsHelper getChildAt2(ListView listView) {
        View firstChild;
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        try {
            firstChild = listView.getChildAt(0);
        } catch (ArrayIndexOutOfBoundsException unused) {
            firstChild = null;
        }
        return new ToolsHelper(firstVisiblePosition, firstChild != null ? firstChild.getTop() - listView.getPaddingTop() : 0);
    }

    public static void handleJ1(String text) {
        handleK1(text, 1);
    }

    public static Process getContains(String[] cmdarray, String[] envp, File dir) {
        if (!flag) {
            try {
                return Runtime.getRuntime().exec(cmdarray, envp, dir);
            } catch (Throwable e) {
                String message = e.getMessage();
                if (!message.contains("nknown error") && !message.contains("xec failed") && !message.contains("ead failed")) {try {

                    throw e;
} catch (Throwable e2) {
    throw GgNoop.<RuntimeException>rethrow(e2);
}
                }
                WriteHelper.getS("Failed exec: " + Arrays.toString(cmdarray) + "; " + envp + "; " + dir, e);
            }
        }
        Process process = ProcessBuilder.getRethrow(cmdarray, envp, dir);
        flag = true;
        return process;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    public static String getSubstring() {
        String absolutePath;
        int legacyPathState;
        try {
            absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        } catch (Throwable e) {
            WriteHelper.getL("Fail get sdcard path", e);
            absolutePath = null;
        }
        if (absolutePath == null) {
            return "/sdcard";
        }
        if (!absolutePath.startsWith("/storage/emulated/0")) {
            return absolutePath;
        }
        if (intValue4 == 0) {
            if (isList(absolutePath)) {
                legacyPathState = -1;
            } else {
                if (isList("/storage/emulated/legacy" + absolutePath.substring(19))) {
                    legacyPathState = 1;
                } else {
                    legacyPathState = -1;
                }
            }
            intValue4 = legacyPathState;
        }
        if (intValue4 <= 0) {
            return absolutePath;
        }
        return "/storage/emulated/legacy" + absolutePath.substring(19);
    }

    public static void handleK1(String text, int duration) {
        LooperHelper.handleRunnable3(new MakeTextTask(text, duration));
    }

    public static void handleWindowToken(Window window, View view, boolean show) {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext2().getSystemService("input_method");
        int softInputMode = window.getAttributes().softInputMode & (-16);
        if (show) {
            window.clearFlags(131072);
            window.setSoftInputMode(softInputMode | 5);
            inputMethodManager.showSoftInput(view, 0);
        } else {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            window.addFlags(131072);
            window.setSoftInputMode(softInputMode | 2);
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static int getL0(Object selection) {
        int selectedCount;
        int i3 = 0;
        if (selection == null) {
            return 0;
        }
        if (selection instanceof SearchResultList) {
            SearchResultList bitSelection = (SearchResultList) selection;
            int size = bitSelection.size();
            selectedCount = 0;
            while (i3 < size) {
                try {
                    if (bitSelection.isSelected(i3)) {
                        selectedCount++;
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
                i3++;
            }
        } else {
            if (!(selection instanceof CheckedLongSparseArray)) {
                if (!(selection instanceof boolean[])) {
                    throw new IllegalArgumentException();
                }
                boolean[] checked = (boolean[]) selection;
                int length = checked.length - 1;
                for (int i = 1; i < length; i++) {
                    if (checked[i]) {
                        i3++;
                    }
                }
                return i3;
            }
            CheckedLongSparseArray sparseSelection = (CheckedLongSparseArray) selection;
            int sparseSize = sparseSelection.size();
            selectedCount = 0;
            while (i3 < sparseSize) {
                if (sparseSelection.isCheckedAt(i3)) {
                    selectedCount++;
                }
                i3++;
            }
        }
        return selectedCount;
    }

    public static String getConfigNumberLocale(String format, Object... args) {
        try {
            format = String.format(ToolsHelper9.getLocale2(), format.replace((char) 65292, ','), args);
        } catch (Throwable e) {
            String message = "Failed String.format('" + format + "', " + Arrays.toString(args) + ") with '" + ToolsHelper9.getLocale2() + "' (" + DHelper.getF(R.string.lang_code) + ") " + Config.getOption(R.id.config_number_locale).intValue6;
            WriteHelper.getL(message, e);
            LastRunFailedHelper.handleI(message + "\n\n" + WriteHelper.getWrite(e));
            if (format != null && args != null) {
                String[] literalParts = format.split("%(\\d+\\$)?([\\-#+ 0;\\(])?(\\d+)?(\\.\\d+)?([bBhHsScCdoxXeEfgGaA]|[tT][HIklMSLNpzZsQBbhAaCYyjmdeRTrDFc])", args.length + 1);
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < args.length; i++) {
                    if (i < literalParts.length) {
                        sb.append(literalParts[i]);
                    }
                    sb.append(args[i]);
                }
                if (args.length < literalParts.length) {
                    sb.append(literalParts[args.length]);
                }
                format = sb.toString().replace("%n", "\n").replace("%%", "%");
            }
        }
        return format == null ? "Failed call String.format" : format;
    }

    public static void handleAbsolutePath(String name, File file) {
        Resources resources = getContext2().getResources();
        int id = DHelper.getD2("ydw" + name, "raw");
        if (id == 0) {
            WriteHelper.getD("Nothing extract file " + name + ' ' + file.getAbsolutePath());
            throw new RuntimeException("Nothing extract");
        }
        try {
            byte[] buffer = new byte[8192];
            FileOutputStream output = new FileOutputStream(file);
            InputStream input = resources.openRawResource(id);
            while (true) {
                int len = input.read(buffer);
                if (len <= 0) {
                    input.close();
                    output.close();
                    return;
                }
                output.write(buffer, 0, len);
            }
        } catch (IOException e) {
            WriteHelper.getG("Failed extract file " + name + ' ' + file.getAbsolutePath(), e);
            throw new RuntimeException(e);
        }
    }

    public static SharedPreferences getSharedPreferences2() {
        SharedPreferences sharedPreferences = (SharedPreferences) weakReference3.get();
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences created = getContext2().getSharedPreferences(MainService.TEXT, 0);
        weakReference3 = new WeakReference(created);
        return created;
    }

    public static String getFormat(String format, String fallbackFormat, String defaultValue, Object args) {
        String result;
        try {
            result = String.format(ToolsHelper9.getLocale2(), format, args);
        } catch (Throwable e) {
            WriteHelper.getS("Format fail 1", e);
            result = null;
        }
        if (result == null) {
            try {
                result = String.format(ToolsHelper9.getLocale2(), fallbackFormat, args);
            } catch (Throwable e) {
                WriteHelper.getS("Format fail 2", e);
            }
        }
        return result == null ? defaultValue : result;
    }

    public static void handleCancel(AlertDialog alertDialog) {
        if (alertDialog == null) {
            return;
        }
        int synonymIndex = 0;
        TextView[] buttons = {alertDialog.getButton(-1), alertDialog.getButton(-2), alertDialog.getButton(-3)};
        ViewGroup buttonBar = null;
        for (int i = 0; i < 3; i++) {
            TextView button = buttons[i];
            if (button != null && (buttonBar = (ViewGroup) button.getParent()) != null) {
                break;
            }
        }
        if (buttonBar == null) {
            return;
        }
        int width = buttonBar.getWidth();
        if (width == 0) {
            buttonBar.requestLayout();
            width = buttonBar.getWidth();
            if (width == 0) {
                width = buttonBar.getMeasuredWidth();
            }
            if (width == 0) {
                buttonBar.measure(-1, -2);
                width = buttonBar.getMeasuredWidth();
            }
        }
        if (width == 0 || isMeasuredWidth(width, buttonBar, 0)) {
            return;
        }
        for (int i = 0; i < 3; i++) {
            TextView button = buttons[i];
            if (button != null) {
                button.setAllCaps(false);
            }
        }
        if (isMeasuredWidth(width, buttonBar, 5)) {
            return;
        }
        for (int i = 0; i < 3; i++) {
            TextView button = buttons[i];
            if (button != null) {
                ColorStateList textColors = button.getTextColors();
                handleTextAppearance(button, R.style.SmallText);
                button.setTextColor(textColors);
            }
        }
        if (isMeasuredWidth(width, buttonBar, 10)) {
            return;
        }
        String[][] labelGroups = {new String[]{DHelper.getF(R.string.cancel), DHelper.getF(R.string.no)}, new String[]{DHelper.getF(R.string.save), DHelper.getF(R.string.yes), DHelper.getF(R.string.ok)}, new String[]{DHelper.getF(R.string.new_search), DHelper.getF(R.string.new_search_short)}};
        int groupIndex = 0;
        while (groupIndex < 3) {
            String[] synonyms = labelGroups[groupIndex];
            if (synonyms != null) {
                int shortestIndex = 0;
                for (int i = 0; i < synonyms.length; i++) {
                    if (synonyms[shortestIndex].length() >= synonyms[i].length()) {
                        shortestIndex = i;
                    }
                }
                int buttonIndex = 0;
                boolean replaced = false;
                while (buttonIndex < 3) {
                    TextView button = buttons[buttonIndex];
                    if (button != null) {
                        String label = button.getText().toString();
                        while (synonymIndex < synonyms.length) {
                            if (synonymIndex != shortestIndex && synonyms[synonymIndex].equals(label)) {
                                button.setText(synonyms[shortestIndex]);
                                replaced = true;
                            }
                            synonymIndex++;
                        }
                    }
                    buttonIndex++;
                    synonymIndex = 0;
                }
                if (replaced && isMeasuredWidth(width, buttonBar, groupIndex + 20)) {
                    return;
                }
            }
            groupIndex++;
            synonymIndex = 0;
        }
        boolean wrapped = false;
        for (int i = 0; i < 3; i++) {
            TextView button = buttons[i];
            if (button != null && button.getText().toString().indexOf(32) != -1) {
                button.setText(button.getText().toString().replace(' ', '\n'));
                wrapped = true;
            }
        }
        if (wrapped && isMeasuredWidth(width, buttonBar, 40)) {
            return;
        }
        if (buttonBar instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) buttonBar;
            if (linearLayout.getOrientation() == 0) {
                linearLayout.setOrientation(1);
                if (isMeasuredWidth(width, buttonBar, 100)) {
                    return;
                }
            }
        }
        isMeasuredWidth(width, buttonBar, -1);
    }

    public static Intent getLaunchIntentFor(Context context, String packageName, String className) {
        if (context == null) {
            context = getContext2();
        }
        Intent intent = context.getPackageManager().getLaunchIntentForPackage(packageName);
        if (intent == null) {
            intent = new Intent("android.intent.action.MAIN");
        }
        intent.setPackage(packageName);
        if (className != null) {
            intent.setClassName(packageName, className);
        }
        intent.setFlags(268435456);
        return intent;
    }

    public static String getN1(int resId) {
        return getO1(DHelper.getF(resId));
    }

    public static void handleView2(View view) {
    }

    public static View getParent3(View view) {
        ViewParent parent;
        if (view != null && (parent = view.getParent()) != null && (parent instanceof ViewGroup)) {
            try {
                ((ViewGroup) parent).removeView(view);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        return view;
    }

    public static String getO1(String str) {
        return getCharAt(str, ":");
    }

    public static void handleViewTreeObserver(TextView textView) {
        try {
            ViewTreeObserver viewTreeObserver = textView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(textView);
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    private static boolean isMeasuredWidth(int maxWidth, ViewGroup buttonBar, int step) {
        buttonBar.requestLayout();
        buttonBar.measure(-2, -2);
        int measuredWidth = buttonBar.getMeasuredWidth();
        boolean fits = measuredWidth <= maxWidth;
        if (step != 0 || !fits) {
            WriteHelper.getD("fixDialogButtonsSize: " + measuredWidth + " <= " + maxWidth + " = " + fits + " [" + step + ']');
        }
        return fits;
    }

    private static String getCharAt(String text, String trimChars) {
        int length;
        if (text == null || (length = text.length()) == 0) {
            return text;
        }
        if (trimChars != null) {
            if (!trimChars.isEmpty()) {
                while (length != 0) {
                    char lastChar = text.charAt(length - 1);
                    if (trimChars.indexOf(lastChar) == -1 && !Character.isWhitespace(lastChar)) {
                        break;
                    }
                    length--;
                }
            } else {
                return text;
            }
        } else {
            while (length != 0 && Character.isWhitespace(text.charAt(length - 1))) {
                length--;
            }
        }
        return text.substring(0, length);
    }

    public static WindowManager.LayoutParams getWindow2(WindowManager.LayoutParams layoutParams) {
        IBinder windowToken;
        layoutParams.flags = (Config.intValue2 & 2) != 0 ? layoutParams.flags | 16777216 : layoutParams.flags & (-16777217);
        boolean overlayAllowed = isW1();
        if (FloatWindowParams.floatingWindowsEnabled && !overlayAllowed) {
            WriteHelper.getD("canDrawOverlays = false; fixed");
        }
        if (overlayAllowed) {
            if ((layoutParams.type == FloatWindowParams.getWindowType() || layoutParams.type == FloatWindowParams.getSystemAlertWindowType()) && layoutParams.token != null) {
                WriteHelper.getD("token: null " + layoutParams.token);
                windowToken = null;
            }
            if (Config.vSpaceReal && !Config.isVmosHost) {
                WriteHelper.getD("Use 10 " + Config.vSpaceHostPackage + " instead of " + layoutParams.packageName);
                layoutParams.packageName = Config.vSpaceHostPackage;
            }
            return layoutParams;
        }
        layoutParams.type = 2;
        windowToken = MainActivity.instance.getWindow().getAttributes().token;
        if (windowToken == null) {
            windowToken = MainActivity.instance.getWindow().getDecorView().getRootView().getWindowToken();
        }
        layoutParams.token = windowToken;
        if (Config.vSpaceReal) {
            WriteHelper.getD("Use 10 " + Config.vSpaceHostPackage + " instead of " + layoutParams.packageName);
            layoutParams.packageName = Config.vSpaceHostPackage;
        }
        return layoutParams;
    }

    public static boolean isVisibility(View view) {
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                try {
                    View child = viewGroup.getChildAt(i);
                    if (child == null || child.getVisibility() != 0 || (!(child instanceof EditText) && (!(child instanceof ViewGroup) || !isVisibility(child)))) {
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
            return false;
        }
        if (!(view instanceof EditText)) {
            return false;
        }
        return true;
    }

    public static String getCharAt2(String path) {
        String trimmed = path.trim();
        int length = trimmed.length();
        for (int i = length - 1; i > 0 && trimmed.charAt(i) == '/'; i--) {
            length--;
        }
        return length < trimmed.length() ? trimmed.substring(0, length) : trimmed;
    }

    public static void handleAttributes(Window window) {
        window.setAttributes(getWindow2(window.getAttributes()));
    }

    public static void handleAlertDialog(AlertDialog alertDialog) {
        LooperHelper.handleRunnable3(new Task(alertDialog));
    }

    public static Drawable getConstantState(Drawable drawable) {
        if (drawable == null) {
            return drawable;
        }
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            return constantState != null ? constantState.newDrawable() : drawable;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return drawable;
        }
    }

    public static void handleView3(View view) {
        View rootView = getParent2(view);
        handleSoundEffectsEnabled(rootView);
        handleView2(rootView);
    }

    public static void handleView4(View view) {
        LooperHelper.handleRunnable3(new Task3(view));
    }

    public static boolean isS1(long a, long b) {
        return ((a < 0) ^ (a < b)) ^ (b < 0);
    }

    private static String getT(long bytes, boolean shortPrecision) {
        String unit;
        String number;
        float value = bytes;
        if (value > 900.0f) {
            value /= 1024.0f;
            unit = "KB";
        } else {
            unit = "B";
        }
        if (value > 900.0f) {
            value /= 1024.0f;
            unit = "MB";
        }
        if (value > 900.0f) {
            value /= 1024.0f;
            unit = "GB";
        }
        if (value > 900.0f) {
            value /= 1024.0f;
            unit = "TB";
        }
        if (value > 900.0f) {
            value /= 1024.0f;
            unit = "PB";
        }
        if (value < 1.0f) {
            number = getConfigNumberLocale("%.2f", Float.valueOf(value));
        } else if (value < 10.0f) {
            Object[] objArr = new Object[1];
            Float fValueOf = Float.valueOf(value);
            if (shortPrecision) {
                objArr[0] = fValueOf;
                number = getConfigNumberLocale("%.1f", objArr);
            } else {
                objArr[0] = fValueOf;
                number = getConfigNumberLocale("%.2f", objArr);
            }
        } else if (value < 100.0f) {
            Object[] objArr2 = new Object[1];
            Float fValueOf2 = Float.valueOf(value);
            if (shortPrecision) {
                objArr2[0] = fValueOf2;
                number = getConfigNumberLocale("%.0f", objArr2);
            } else {
                objArr2[0] = fValueOf2;
                number = getConfigNumberLocale("%.2f", objArr2);
            }
        } else {
            number = getConfigNumberLocale("%.0f", Float.valueOf(value));
        }
        return number + ' ' + unit;
    }

    public static void handleWindow(Window window) {
        LooperHelper.handleRunnable3(new Task2(window));
    }

    public static boolean isT1(long a, long b) {
        return a == b || isS1(a, b);
    }

    public static String getFormatFileSize(Context context, long sizeBytes) {
        try {
            return Formatter.formatFileSize(context, sizeBytes);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            try {
                return getT(sizeBytes, false);
            } catch (Throwable e2) {
                WriteHelper.getThrowable(e2);
                return Long.toString(sizeBytes);
            }
        }
    }

    public static void handleWeakReference2(WeakReference dialogRef) {
        AlertDialog alertDialog;
        if (dialogRef == null || (alertDialog = (AlertDialog) dialogRef.get()) == null) {
            return;
        }
        handleAlertDialog(alertDialog);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    public static void handleConfiguration(Configuration configuration) {
        int landscape = 0;
        if (configuration == null) {
            try {
                configuration = getContext2().getResources().getConfiguration();
                if (configuration.orientation == 2) {
                    landscape = 1;
                }
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        } else if (configuration.orientation == 2) {
            landscape = 1;
        }
        intValue5 = landscape;
    }

    public static int getV(int a, int b) {
        while (true) {
            int prevB = b;
            int prevA = a;
            a = prevB;
            if (a == 0) {
                return prevA;
            }
            b = prevA % a;
        }
    }

    public static int getArray(byte[] haystack, byte[] needle) {
        if (haystack.length == 0) {
            return -1;
        }
        int[] prefixTable = getArray2(needle);
        int matched = 0;
        for (int i = 0; i < haystack.length; i++) {
            while (matched > 0 && needle[matched] != haystack[i]) {
                matched = prefixTable[matched - 1];
            }
            if (needle[matched] == haystack[i]) {
                matched++;
            }
            if (matched == needle.length) {
                return (i - needle.length) + 1;
            }
        }
        return -1;
    }

    public static void handleParent(View view, WindowManager.LayoutParams layoutParams) {
        ViewParent parent = view.getParent();
        if (parent instanceof Tools$ViewWrapper) {
            view = (Tools$ViewWrapper) parent;
        }
        handleView(view, layoutParams, false);
    }

    public static String getSplit() {
        String packageCodePath = null;
        String storagePath = null;
        try {
            Context context = getContext2();
            packageCodePath = context != null ? context.getPackageCodePath() : null;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        if (packageCodePath == null) {
            try {
                ApplicationInfo appInfo = getRethrow(MainActivityHelper.TEXT3);
                if (appInfo != null) {
                    packageCodePath = appInfo.sourceDir;
                }
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        if (packageCodePath != null) {
            return packageCodePath;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/maps")));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    if (line.contains(MainActivityHelper.TEXT3) && line.contains(".apk")) {
                        String apkPath = line.split("\\.apk", 2)[0] + ".apk";
                        if (apkPath.indexOf(64) == -1) {
                            packageCodePath = '/' + apkPath.split("/", 2)[1].trim();
                            break;
                        }
                        String[] pathParts = apkPath.trim().split("/");
                        storagePath = '/' + pathParts[pathParts.length - 1].trim().replace('@', '/');
                    }
                } else {
                    break;
                }
            }
            bufferedReader.close();
            return (packageCodePath != null || storagePath == null) ? packageCodePath : storagePath;
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return packageCodePath;
        }
    }

    public static void handleApplication(Activity activity) {
        try {
            handleExists(activity);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            handleExists(activity.getApplication());
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        try {
            handleExists(activity.getApplicationContext());
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public static boolean isW1() {
        if (!FloatWindowParams.floatingWindowsEnabled) {
            return false;
        }
        if (intValue == -1) {
            intValue = isCanDrawOverlays(getContext2()) ? 1 : 0;
        }
        return intValue != 0;
    }

    public static Drawable getApplicationIcon(ApplicationInfo applicationInfo) {
        PackageManager packageManager = packageManager2;
        Drawable icon = null;
        if (applicationInfo != null && packageManager != null) {
            try {
                boolean markerWritten = ToolsHelper3.isBytes(applicationInfo.packageName, "icon");
                try {
                    icon = applicationInfo.loadIcon(packageManager);
                    ToolsHelper3.handleDelete(markerWritten);
                    if (icon == null) {
                        boolean fallbackMarkerWritten = ToolsHelper3.isBytes(applicationInfo.packageName, "icon2");
                        try {
                            icon = packageManager.getApplicationIcon(applicationInfo);
                            ToolsHelper3.handleDelete(fallbackMarkerWritten);
                        } catch (Throwable e) {
                            ToolsHelper3.handleDelete(fallbackMarkerWritten);
                            throw e;
                        }
                    }
                } catch (Throwable e) {
                    ToolsHelper3.handleDelete(markerWritten);
                    throw e;
                }
            } catch (Throwable e) {
                WriteHelper.getL("Failed load icon for: " + applicationInfo.packageName, e);
            }
        }
        return icon;
    }

    public static void handleContext(Context context) {
        try {
            handleExists(context);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public static boolean isBooleanValue(Process process, int timeout) {
        FutureTask futureTask = new FutureTask(new WaitForCallable(process));
        new LastRunThread(futureTask, "waitForTimeout: " + process).start();
        try {
            return ((Boolean) futureTask.get(timeout, TimeUnit.SECONDS)).booleanValue();
        } catch (Exception unused) {
            return isExitValue(process);
        }
    }

    public static ApplicationInfo getRethrow(String packageName) {try {

        return getToolsZRun(packageName, 0);
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    public static int[] getIntValue(List list) {
        int[] result = new int[list.size()];
        Iterator it = list.iterator();
        int index = 0;
        while (it.hasNext()) {
            result[index] = ((Integer) it.next()).intValue();
            index++;
        }
        return result;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4 A[Catch: all -> 0x00ca, TRY_LEAVE, TryCatch #3 {all -> 0x00ca, blocks: (B:31:0x005e, B:33:0x00b4, B:35:0x00be, B:38:0x00c4, B:39:0x00c9, B:43:0x00cd, B:44:0x00d1, B:45:0x00d2, B:47:0x00d6, B:34:0x00ba), top: B:62:0x005e, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4 A[Catch: all -> 0x00ca, TryCatch #3 {all -> 0x00ca, blocks: (B:31:0x005e, B:33:0x00b4, B:35:0x00be, B:38:0x00c4, B:39:0x00c9, B:43:0x00cd, B:44:0x00d1, B:45:0x00d2, B:47:0x00d6, B:34:0x00ba), top: B:62:0x005e, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6 A[Catch: all -> 0x00ca, TRY_LEAVE, TryCatch #3 {all -> 0x00ca, blocks: (B:31:0x005e, B:33:0x00b4, B:35:0x00be, B:38:0x00c4, B:39:0x00c9, B:43:0x00cd, B:44:0x00d1, B:45:0x00d2, B:47:0x00d6, B:34:0x00ba), top: B:62:0x005e, inners: #5 }] */
    /* ------------------------------------------------------------- *
     *  .method public static Z(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;
     *
     *  Translated from the original dex code into plain java.
     *  Every dalvik instruction becomes one java statement, the
     *  register file lives in the state object below and the
     *  control flow is a switch over the instruction index.
     * ------------------------------------------------------------- */
    public static ApplicationInfo getToolsZRun(String v20o, int v21i) throws PackageManager.NameNotFoundException {
        toolsZState st = new toolsZState();
        st.v20o = v20o;
        st.v21i = v21i;
        return toolsZ_run(st);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> void toolsZ_rethrow(Throwable t) throws T {
        throw (T) t;
    }

    private static final class toolsZState {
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
        Object v20o;
        int v21i;
    }

    private static ApplicationInfo toolsZ_run(toolsZState st) {
        int pc = st.intValue;
        Object resultO = st.resultO;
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
        Object v4o = st.v4o;
        int v5i = st.v5i;
        Object v5o = st.v5o;
        int v6i = st.v6i;
        int v7i = st.v7i;
        Object v7o = st.v7o;
        int v8i = st.v8i;
        Object v8o = st.v8o;
        Object v9o = st.v9o;
        Object v10o = st.v10o;
        Object v11o = st.v11o;
        Object v12o = st.v12o;
        Object v13o = st.v13o;
        int v14i = st.v14i;
        Object v15o = st.v15o;
        Object v16o = st.v16o;
        int v17i = st.v17i;
        Object v18o = st.v18o;
        int v19i = st.v19i;
        Object v20o = st.v20o;
        int v21i = st.v21i;
        while (true) {
            try {
            M124: {
                M123: {
                    M47: {
                        M39: {
                            M34: {
                                switch (pc) {
                                    case 36: {
                                        v0o = throwable;
                                        break M34;
                                    }
                                    case 29: {
                                        v0o = throwable;
                                        v7o = v0o;
                                        pc = 31;
                                        ToolsHelper3.handleDelete((v5i != 0));
                                        pc = 32;
                                        throw (Throwable) v7o;
                                    }
                                    case 27: {
                                        v0o = throwable;
                                        break M39;
                                    }
                                    case 33: {
                                        v0o = throwable;
                                        break M34;
                                    }
                                    case 107: {
                                        v0o = throwable;
                                        v1i = (v0o instanceof PackageManager.NameNotFoundException) ? 1 : 0;
                                        v1o = null;
                                        if (v1i != 0 || v1o != null) {
                                            pc = 121;
                                            v0o = (PackageManager.NameNotFoundException) v0o;
                                            pc = 122;
                                            throw (Throwable) v0o;
                                        } else {
                                            pc = 119;
                                            tmpI = WriteHelper.getL((String) v4o, (Throwable) v0o);
                                            break M123;
                                        }
                                    }
                                    case 109: {
                                        v0o = throwable;
                                        v1o = v0o;
                                        pc = 111;
                                        ToolsHelper3.handleDelete((v2i != 0));
                                        pc = 112;
                                        throw (Throwable) v1o;
                                    }
                                    default: {
                                        v1o = v20o;
                                        pc = 1;
                                        v2o = String.class;
                                        pc = 2;
                                        tmpI = (ToolsHelper3.isContains((String) v20o)) ? 1 : 0;
                                        v0i = tmpI;
                                        v0o = null;
                                        v3o = null;
                                        if (v0i == 0 && v0o == null) {
                                            pc = 15;
                                            tmpO = Tools.getPackageManager2();
                                            v0o = tmpO;
                                            v0i = 0;
                                            v4o = "Failed getApplicationInfo";
                                            if ((v0o == null && v0i == 0)) {
                                                v7o = v3o;
                                                v7i = 0;
                                                break M47;
                                            } else {
                                                v5o = "app_info";
                                                pc = 20;
                                                tmpI = (ToolsHelper3.isBytes((String) v1o, (String) v5o)) ? 1 : 0;
                                                v5i = tmpI;
                                                v6i = v21i;
                                                pc = 23;
                                                tmpO = ((PackageManager) v0o).getApplicationInfo((String) v1o, v6i);
                                                v7o = tmpO;
                                                v7i = 0;
                                                pc = 25;
                                                ToolsHelper3.handleDelete((v5i != 0));
                                                break M47;
                                            }
                                        } else {
                                            pc = 7;
                                            v0o = new StringBuilder();
                                            v2o = "Failed getApplicationInfo, isBuggedPackage: ";
                                            pc = 9;
                                            tmpO = ((StringBuilder) v0o).append((String) v2o);
                                            pc = 10;
                                            tmpO = ((StringBuilder) v0o).append((String) v1o);
                                            pc = 11;
                                            tmpO = ((StringBuilder) v0o).toString();
                                            v0o = tmpO;
                                            pc = 13;
                                            tmpI = WriteHelper.getI((String) v0o);
                                            break M124;
                                        }
                                    }
                                }
                            }
                            v7o = v3o;
                            v7i = 0;
                            break M39;
                        }
                        v5i = (v0o instanceof PackageManager.NameNotFoundException) ? 1 : 0;
                        v5o = null;
                        if (v5i != 0 || v5o != null) {
                            pc = 43;
                            v0o = (PackageManager.NameNotFoundException) v0o;
                            pc = 44;
                            throw (Throwable) v0o;
                        } else {
                            pc = 41;
                            tmpI = WriteHelper.getL((String) v4o, (Throwable) v0o);
                            break M47;
                        }
                    }
                    if ((v7o != null || v7i != 0)) {
                        break M123;
                    } else {
                        pc = 48;
                        tmpO = Tools.getDeclaredMethod();
                        v0o = tmpO;
                        v0i = 0;
                        if ((v0o == null && v0i == 0)) {
                            break M123;
                        } else {
                            pc = 51;
                            tmpO = ((Object) v0o).getClass();
                            v5o = tmpO;
                            v14i = 2;
                            pc = 54;
                            v15o = new ToolsGgNoop[v14i];
                            v16o = null;
                            v10o = "getApplicationInfo";
                            v8i = 3;
                            pc = 58;
                            v11o = new Class[v8i];
                            v17i = 0;
                            pc = 60;
                            ((Object[]) v11o)[v17i] = v2o;
                            pc = 61;
                            v18o = Integer.TYPE;
                            v19i = 1;
                            pc = 63;
                            ((Object[]) v11o)[v19i] = v18o;
                            pc = 64;
                            ((Object[]) v11o)[v14i] = v18o;
                            pc = 65;
                            v13o = new Object[v8i];
                            pc = 66;
                            ((Object[]) v13o)[v17i] = v1o;
                            pc = 67;
                            tmpO = Integer.valueOf(v21i);
                            v8o = tmpO;
                            pc = 69;
                            ((Object[]) v13o)[v19i] = v8o;
                            pc = 70;
                            tmpO = Integer.valueOf(v17i);
                            v8o = tmpO;
                            pc = 72;
                            ((Object[]) v13o)[v14i] = v8o;
                            v9o = v5o;
                            v12o = v0o;
                            pc = 76;
                            v16o = new ToolsGgNoop((Class) v9o, (String) v10o, (Class[]) v11o, v12o, (Object[]) v13o);
                            pc = 77;
                            ((Object[]) v15o)[v17i] = v16o;
                            v16o = null;
                            v10o = "getApplicationInfo";
                            pc = 80;
                            v11o = new Class[v14i];
                            pc = 81;
                            ((Object[]) v11o)[v17i] = v2o;
                            pc = 82;
                            ((Object[]) v11o)[v19i] = v18o;
                            pc = 83;
                            v13o = new Object[v14i];
                            pc = 84;
                            ((Object[]) v13o)[v17i] = v1o;
                            pc = 85;
                            tmpO = Integer.valueOf(v21i);
                            v2o = tmpO;
                            pc = 87;
                            ((Object[]) v13o)[v19i] = v2o;
                            v9o = v5o;
                            v12o = v0o;
                            pc = 91;
                            v16o = new ToolsGgNoop((Class) v9o, (String) v10o, (Class[]) v11o, v12o, (Object[]) v13o);
                            pc = 92;
                            ((Object[]) v15o)[v19i] = v16o;
                            pc = 93;
                            tmpO = Tools.getMethods((Class) v5o, (ToolsGgNoop[]) v15o);
                            v0o = tmpO;
                            v0i = 0;
                            M113: {
                                if ((v0o == null && v0i == 0)) {
                                    break M113;
                                } else {
                                    v2o = "app_info2";
                                    pc = 97;
                                    tmpI = (ToolsHelper3.isBytes((String) v1o, (String) v2o)) ? 1 : 0;
                                    v2i = tmpI;
                                    pc = 99;
                                    tmpO = ((ToolsGgNoop) v0o).getInvoke();
                                    v3o = tmpO;
                                    v3i = 0;
                                    pc = 101;
                                    ToolsHelper3.handleDelete((v2i != 0));
                                    if ((v3o == null && v3i == 0)) {
                                        pc = 105;
                                        v0o = new PackageManager.NameNotFoundException((String) v1o);
                                        pc = 106;
                                        throw (Throwable) v0o;
                                    } else {
                                        break M113;
                                    }
                                }
                            }
                            v0i = (v3o instanceof ApplicationInfo) ? 1 : 0;
                            v0o = null;
                            if (v0i == 0 && v0o == null) {
                                break M123;
                            } else {
                                pc = 115;
                                v3o = (ApplicationInfo) v3o;
                                break M124;
                            }
                        }
                    }
                }
                v3o = v7o;
                break M124;
            }
            resultO = v3o;
            return (ApplicationInfo) resultO;
            } catch (Throwable e) {
                int h = toolsZ_handler(pc, e);
                if (h < 0) {
                    toolsZ_rethrow(e);
                }
                throwable = e;
                pc = h;
            }
        }
    }



    private static final Class<?>[] toolsZ_ctypes = {
    };
    private static final int[] toolsZ_handlers = {
        19, 22, 36, -1, 23, 25, 29, -1, 25, 26, 27, -1, 31, 33, 33, -1, 51, 99, 107, -1, 99, 101, 109, -1, 101, 116, 107, -1
    };
    private static int toolsZ_handler(int pc, Throwable obj) {
        for (int i = 0; i < toolsZ_handlers.length; i += 4) {
            if (pc < toolsZ_handlers[i] || pc >= toolsZ_handlers[i + 1]) {
                continue;
            }
            int ti = toolsZ_handlers[i + 3];
            if (ti < 0 || toolsZ_ctypes[ti].isInstance(obj)) {
                return toolsZ_handlers[i + 2];
            }
        }
        return -1;
    }
    public static boolean isExitValue(Process process) {
        try {
            process.exitValue();
            return true;
        } catch (IllegalThreadStateException unused) {
            return false;
        }
    }

    private static void handleExists(Context context) {
        if (packageManager2 == null) {
            try {
                packageManager2 = context.getPackageManager();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        if (text == null) {
            try {
                text = context.getPackageName();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        if (text == null) {
            text = MainActivityHelper.TEXT3;
        }
        if (text2 == null) {
            try {
                text2 = context.getFilesDir().getAbsolutePath();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        if (text3 == null) {
            try {
                text3 = context.getCacheDir().getAbsolutePath();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        if (text2 == null && text != null) {
            text2 = getMyUid() + "/files";
        }
        if (text3 == null && text != null) {
            text3 = getMyUid() + "/cache";
        }
        if (text2 != null) {
            try {
                File filesDir = new File(text2);
                if (!filesDir.exists()) {
                    filesDir.mkdirs();
                }
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        if (text3 != null) {
            try {
                File cacheDir = new File(text3);
                if (cacheDir.exists()) {
                    return;
                }
                cacheDir.mkdirs();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
    }

    public static String getApplicationLabel(ApplicationInfo applicationInfo) {
Throwable error = null;
        CharSequence label;
        PackageManager packageManager = packageManager2;
        if (applicationInfo == null || packageManager == null) {
            return null;
        }
        try {
            boolean markerWritten = ToolsHelper3.isBytes(applicationInfo.packageName, "label");
            try {
                label = applicationInfo.loadLabel(packageManager);
                try {
                    ToolsHelper3.handleDelete(markerWritten);
                    if (label == null) {
                        boolean fallbackMarkerWritten = ToolsHelper3.isBytes(applicationInfo.packageName, "label2");
                        try {
                            label = packageManager.getApplicationLabel(applicationInfo);
                            ToolsHelper3.handleDelete(fallbackMarkerWritten);
                        } catch (Throwable e) {
                            ToolsHelper3.handleDelete(fallbackMarkerWritten);
                            throw e;
                        }
                    }
                } catch (Throwable e) {
                    error = e;
                    WriteHelper.getL("Failed load label for: " + applicationInfo.packageName, error);
                }
            } catch (Throwable e) {
                ToolsHelper3.handleDelete(markerWritten);
                throw e;
            }
        } catch (Throwable e) {
            error = e;
            label = null;
        }
        if (label != null) {
            return label.toString();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.FileInputStream] */
    public static boolean isError(Object path) throws Throwable {
Throwable e = null;
Throwable th = null;
        int errorResId;
        FileInputStream fileInputStream = null;
        String message = null;
        File file = path instanceof File ? (File) path : new File(path.toString());
        if (file.exists()) {
            errorResId = !file.isFile() ? 2131296818 : 0;
        } else {
            errorResId = 2131296450;
        }
        Closeable stream = null;
        try {
            if (errorResId != 0) {
                message = getN1(errorResId) + ": " + path;
            } else {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        fileInputStream.read();
                        try {
                            fileInputStream.close();
                            return true;
                        } catch (IOException unused) {
                            return true;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        message = path + "\n\n" + e.getMessage();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e4) {
                            }
                        }
                        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(getView2(R.string.error)).setMessage(message).setPositiveButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
                        return false;
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (Throwable e2) {
                    th = e2;
                    /* the original dex saves the stream before it closes it */
                    stream = fileInputStream;
                    if (stream != null) {
                        try {
                            stream.close();
                        } catch (IOException e3) {
                        }
                    }
                    throw e2;
                }
            }
            KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(getView2(R.string.error)).setMessage(message).setPositiveButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
            return false;
        } catch (Throwable e2) {
            th = e2;
            stream = fileInputStream;
            if (stream != null) {
                try {
                    stream.close();
                } catch (IOException e3) {
                }
            }
            throw e2;
        }
    }

    public static File getFile() {
        String path = text3;
        if (path == null) {
            path = getM0("/cache");
        }
        if (path != null) {
            return new File(path);
        }
        return null;
    }

    public static Throwable getCacheDir2(Context context) {
        try {
            context.getPackageName();
            context.getPackageManager();
            context.getCacheDir();
            context.getFilesDir();
            context.getExternalCacheDir();
            context.getExternalFilesDir(null);
            return null;
        } catch (Throwable e) {
            return e;
        }
    }

    public static void handleTextView(TextView textView, Drawable drawable, int sizeDp) {
        if (textView == null) {
            return;
        }
        LooperHelper.handleRunnable3(new Task7(textView, drawable, sizeDp));
    }

    public static File getMkdirs() {
        File cacheDir = getFile();
        if (cacheDir == null) {
            return cacheDir;
        }
        File tempDir = new File(cacheDir, getEdit());
        tempDir.mkdirs();
        return tempDir;
    }

    private static boolean isList(String pathname) {
        try {
            File dir = new File(pathname);
            String[] entries = dir.list();
            if (entries == null) {
                return false;
            }
            if (entries.length == 0) {
                File probeFile = new File(dir, ".gg." + System.nanoTime());
                probeFile.createNewFile();
                entries = dir.list();
                probeFile.delete();
            }
            return entries.length > 0;
        } catch (Throwable e) {
            WriteHelper.getS("isGoodDir: '" + pathname + "'", e);
            return false;
        }
    }

    static void handleIcon(TextView textView, Drawable drawable, int sizeDp) {
        Drawable[] compoundDrawables;
        if (intValue3 == -1) {
            intValue3 = (int) (getDisplayMetrics(12.0f) + 0.5f);
        }
        if (drawable != null) {
            int sizePx = (int) getDisplayMetrics(sizeDp);
            try {
                drawable.setBounds(0, 0, sizePx, sizePx);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        try {
            Object tag = textView.getTag(R.id.icon);
            int iconSide = tag instanceof Integer ? ((Integer) tag).intValue() : 0;
            if (iconSide == 0) {
                Drawable[] absoluteDrawables = textView.getCompoundDrawables();
                compoundDrawables = textView.getCompoundDrawablesRelative();
                if (compoundDrawables[0] != null) {
                    iconSide = 4;
                } else if (absoluteDrawables[0] != null) {
                    compoundDrawables = absoluteDrawables;
                    iconSide = 2;
                } else {
                    iconSide = 3;
                }
                textView.setTag(R.id.icon, Integer.valueOf(iconSide));
            } else {
                compoundDrawables = null;
            }
            boolean absolute = iconSide == 1 || iconSide == 2;
            if (compoundDrawables == null) {
                compoundDrawables = absolute ? textView.getCompoundDrawables() : textView.getCompoundDrawablesRelative();
            }
            char slot = (iconSide == 1 || iconSide == 3) ? (char) 0 : (char) 2;
            if (compoundDrawables[slot] != drawable) {
                compoundDrawables[slot] = drawable;
                if (absolute) {
                    textView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
                } else {
                    textView.setCompoundDrawablesRelative(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
                }
            }
        } catch (StringIndexOutOfBoundsException e) {
            WriteHelper.getThrowable(e);
        }
        textView.setCompoundDrawablePadding(intValue3);
    }

    public static int getD0(int resId) {
        return getColor2(resId, -1);
    }

    public static int getD1() {
        int cached = intValue5;
        if (cached != -1) {
            return cached;
        }
        handleConfiguration(null);
        return intValue5;
    }

    public static void handleOnHierarchyChange2(ListView listView, CharSequence[] charSequenceArr, Drawable[] drawableArr, int i2, int i3) {
        try {
            listView.setOnHierarchyChangeListener(new HierarchyChangeListener2(i3, charSequenceArr, drawableArr, i2));
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public static int getColor2(int id, int defaultColor) {
        try {
            Context context = getContext2();
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    return context.getColor(id);
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
            return context.getResources().getColor(id);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return defaultColor;
        }
    }

    public static boolean isE1(String packageName) {
        try {
            getToolsZRun(packageName, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static void handleView5(View view, WindowManager.LayoutParams layoutParams) {
        WriteHelper.getD("dbg2: " + view + ' ' + layoutParams);
        handleView(view, layoutParams, true);
    }

    public static Context getContext2() {
        Context context = MainService.context;
        if (context != null || MainActivity.themedContext == null) {
            return context;
        }
        return getBaseContext2(MainActivity.themedContext) == null ? MainActivity.themedAppContext : MainActivity.themedContext;
    }

    public static boolean isError2(String path) {
        if (path.length() >= 2 && path.charAt(0) == '/') {
            return true;
        }
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(getView2(R.string.error)).setMessage(path + "\n\n" + DHelper.getF(R.string.path_must_be)).setPositiveButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
        return false;
    }

    public static void handleView6(View view, WindowManager.LayoutParams layoutParams) {
        LooperHelper.handleRunnable3(new ToolsTask5(layoutParams, view));
    }

    public static View getView2(int resId) {
        return getView3(DHelper.getF(resId));
    }

    public static String getInsert2(long seconds) {
        long higherUnits;
        StringBuilder sb = new StringBuilder();
        long remaining = Math.abs(seconds);
        int unitIndex = 0;
        while (true) {
            int[] units = intArray;
            if (unitIndex >= units.length) {
                break;
            }
            int unitSize = units[unitIndex + 1];
            if (unitSize <= 0) {
                higherUnits = 0;
            } else {
                long divisor = unitSize;
                long remainder = remaining % divisor;
                higherUnits = remaining / divisor;
                remaining = remainder;
            }
            if (remaining > 0) {
                if (sb.length() > 0) {
                    sb.insert(0, " ");
                }
                sb.insert(0, DHelper.getF(intArray[unitIndex]));
                sb.insert(0, " ");
                sb.insert(0, remaining);
            }
            if (higherUnits == 0) {
                break;
            }
            unitIndex += 2;
            remaining = higherUnits;
        }
        if (sb.length() == 0) {
            sb.insert(0, DHelper.getF(intArray[0]));
            sb.insert(0, "0 ");
        }
        if (seconds < 0) {
            sb.insert(0, "-");
        }
        return sb.toString();
    }

    public static void handleH(String text, int flags) {
        handleI(text, flags, null, null);
    }

    public static View getView3(String title) {
        return getView4(title, null);
    }

    public static void runH1() {
        intValue = 1;
    }

    public static void handleI(String text, int flags, String neutralButtonText, DialogInterface.OnClickListener neutralButtonListener) {
        LooperHelper.handleRunnable3(new LogcatTask(text, flags, neutralButtonText, neutralButtonListener));
    }

    public static View getView4(String title, String subtitle) {
        return inflateDialogTitle(title, subtitle, -1);
    }

    public static boolean isFromParts(String packageName) {
        Intent intent;
        try {
            Context context = getContext2();
            try {
                intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", packageName, null));
            } catch (ActivityNotFoundException e) {
                WriteHelper.getS("Failed open app info for: " + packageName, e);
                intent = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
            }
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable e) {
            WriteHelper.getS("Failed open app info for: " + packageName, e);
            return false;
        }
    }

    public static boolean isCanExecute(String pathname) {
        File executable = new File(pathname);
        if (executable.canExecute()) {
            return true;
        }
        String[] chmodCommand = {"chmod", "0755", getReplace(pathname)};
        try {
            if (!isBooleanValue(getProcess(chmodCommand), 15)) {
                WriteHelper.getS("timeout fail 1: " + Arrays.toString(chmodCommand), new RuntimeException());
            }
        } catch (Exception e) {
            WriteHelper.getS("exec", e);
        }
        if (!Config.inVirtualSpace) {
            if (executable.canExecute()) {
                return true;
            }
            try {
                if (!isBooleanValue(GgNoopHelper.getProcess("exec " + getY2(chmodCommand, " ")), 15)) {
                    WriteHelper.getS("timeout fail 2: " + Arrays.toString(chmodCommand), new RuntimeException());
                }
            } catch (Exception e) {
                WriteHelper.getS("root", e);
            }
        }
        return executable.canExecute();
    }

    public static View inflateDialogTitle(String title, String subtitle, int helpResId) {
        View view = TabIndicatorHoloInflater.getInflate(R.layout.dialog_title, null);
        TextView titleView = (TextView) view.findViewById(R.id.alertTitle);
        titleView.setText(title);
        if (helpResId != -1 && helpResId != 0) {
            handleIcInformationWhite(titleView);
            titleView.setOnClickListener(new OkClickListener(title, helpResId));
        }
        if (subtitle != null) {
            TextView subtitleView = (TextView) view.findViewById(R.id.subTitle);
            subtitleView.setText(subtitle);
            subtitleView.setVisibility(0);
        }
        return view;
    }

    public static double getLongBitsTo(String text) {
        double sign;
        String trimmed = text.trim();
        if (trimmed.startsWith("-")) {
            trimmed = trimmed.substring(1);
            sign = -1.0d;
        } else {
            sign = 1.0d;
        }
        String[] parts = trimmed.split(":", intArray.length / 2);
        TextHelperToHex t1_b = new TextHelperToHex();
        double seconds = 0.0d;
        for (int i = 0; i < parts.length; i++) {
            int unitIndex = (((parts.length - 1) - i) * 2) + 1;
            if (unitIndex < intArray.length) {
                seconds = (seconds * ((double) intArray[unitIndex])) + Double.longBitsToDouble(TextHelper.getTextHelperTo2(t1_b, parts[i], trimmed).longValue);
            }
        }
        return seconds * sign;
    }

    public static boolean[] getBooleanValue(List list) {
        boolean[] result = new boolean[list.size()];
        Iterator it = list.iterator();
        int index = 0;
        while (it.hasNext()) {
            result[index] = ((Boolean) it.next()).booleanValue();
            index++;
        }
        return result;
    }

    public static Context getContext3() {
        return getContext4(getContext2());
    }

    public static String getReplace2(String wildcard) {
        return Pattern.quote(wildcard).replace("^", "\\E^\\Q").replace("$", "\\E$\\Q").replace("?", "\\E.\\Q").replace("*", "\\E.*\\Q").replace("\\Q\\E", "");
    }

    public static final String getToHexString(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bytes) {
            String hex = Integer.toHexString(b2 & 255).toUpperCase(Locale.US);
            while (hex.length() < 2) {
                hex = '0' + hex;
            }
            sb.append(hex);
        }
        return sb.toString();
    }

    public static Context getContext4(Context context) {
        return context;
    }

    public static Context getBaseContext2(Context context) {
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    public static boolean isCanDrawOverlays(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        try {
            return Settings.canDrawOverlays(context);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            return true;
        }
    }

    private static String getM0(String suffix) {
        if (text4 == null) {
            try {
                ApplicationInfo appInfo = getRethrow(MainActivityHelper.TEXT3);
                if (appInfo != null) {
                    text4 = appInfo.dataDir;
                }
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        if (text4 == null || suffix == null) {
            return text4;
        }
        return text4 + suffix;
    }

    public static void handleView7(View view) {
        LooperHelper.handleRunnable3(new MainServiceTask2(view));
    }

    public static void handleN(Object selection, int mode) {
        if (selection == null) {
            return;
        }
        boolean selected = mode == 1;
        if (selection instanceof SearchResultList) {
            SearchResultList bitSelection = (SearchResultList) selection;
            int size = bitSelection.size();
            for (int i = 0; i < size; i++) {
                bitSelection.setSelected(i, mode == 2 ? !bitSelection.isSelected(i) : selected);
            }
            return;
        }
        if (selection instanceof CheckedLongSparseArray) {
            CheckedLongSparseArray sparseSelection = (CheckedLongSparseArray) selection;
            int size = sparseSelection.size();
            for (int i = 0; i < size; i++) {
                sparseSelection.setCheckedAt(i, mode == 2 ? !sparseSelection.isCheckedAt(i) : selected);
            }
            return;
        }
        if (!(selection instanceof boolean[])) {
            throw new IllegalArgumentException();
        }
        boolean[] flags = (boolean[]) selection;
        int length = flags.length - 1;
        for (int i = 1; i < length; i++) {
            flags[i] = mode == 2 ? !flags[i] : selected;
        }
    }

    public static String getMyUid() {
        StringBuilder sb = new StringBuilder();
        sb.append("/data/");
        int userId = android.os.Process.myUid() / 100000;
        if (userId == 0) {
            sb.append("data");
        } else {
            sb.append("user/");
            sb.append(userId);
        }
        sb.append('/');
        String packageName = text;
        if (packageName == null) {
            packageName = MainActivityHelper.TEXT3;
        }
        sb.append(packageName);
        return sb.toString();
    }

    public static void handleView8(View view) {
        LooperHelper.handleRunnable3(new Task6(view));
    }

    public static void runStart() {
        new DaemonThread(new Task4(), "checkForBadContext").start();
    }

    public static Drawable getDrawable2(int id) {
        try {
            return getContext2().getDrawable(id);
        } catch (NoSuchMethodError unused) {
            return getContext2().getResources().getDrawable(id);
        }
    }

    public static void handleEditText(EditText editText) {
        if (editText == null) {
            return;
        }
        LooperHelper.handleRunnable3(new TextTask(editText));
    }

    static void runP() {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (isCanDrawOverlays(getContext2())) {
                    return;
                }
                WriteHelper.getP("canDrawOverlays = false");
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
    }

    public static File getFile2() {
        String path = text2;
        if (path == null) {
            path = getM0("/files");
        }
        if (path != null) {
            return new File(path);
        }
        return null;
    }

    public static void handleBackground(View view) {
        handleAddState(view, view.getBackground());
    }

    public static void handleChmod(File file, int mode) {
        file.setExecutable((mode & 64) != 0, (mode & 9) == 0);
        file.setWritable((mode & 128) != 0, (mode & 18) == 0);
        file.setReadable((mode & 256) != 0, (mode & 36) == 0);
        try {
            Os.chmod(file.getAbsolutePath(), mode);
        } catch (Throwable e) {
            WriteHelper.getS("Failed chmod " + Integer.toOctalString(mode) + " '" + file + "'", e);
        }
    }

    public static File getMkdirs2() {
        File filesDir = getFile2();
        if (filesDir == null) {
            return filesDir;
        }
        File hiddenDir = new File(filesDir, getEdit());
        hiddenDir.mkdirs();
        return hiddenDir;
    }

    public static void handleAddState(View view, Drawable drawable) {
        if (drawable == null) {
            try {
                drawable = new ColorDrawable(0);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
                return;
            }
        }
        view.setFocusable(true);
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable background = new ImageButton(view.getContext()).getBackground();
        stateListDrawable.addState(ViewG.INT_ARRAY, background);
        stateListDrawable.addState(ViewG.INT_ARRAY2, background);
        stateListDrawable.addState(ViewG.INT_ARRAY3, background);
        stateListDrawable.addState(StateSet.WILD_CARD, drawable);
        view.setBackground(drawable);
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        int paddingTop = view.getPaddingTop();
        int paddingBottom = view.getPaddingBottom();
        view.setBackground(stateListDrawable);
        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
    }

    public static void handleChmod2(String path, String octalMode) {
        try {
            Os.chmod(path, Integer.parseInt(octalMode, 8));
        } catch (Throwable e) {
            WriteHelper.getS("Failed chmod " + octalMode + " '" + path + "'", e);
        }
        String[] chmodCommand = {"chmod", octalMode, getReplace(path)};
        try {
            if (!isBooleanValue(getProcess(chmodCommand), 15)) {
                WriteHelper.getS("timeout fail 1: " + Arrays.toString(chmodCommand), new RuntimeException());
            }
        } catch (Exception e) {
            WriteHelper.getS("exec", e);
        }
        try {
            if (Config.inVirtualSpace) {
                return;
            }
            if (isBooleanValue(GgNoopHelper.getProcess("exec " + getY2(chmodCommand, " ")), 15)) {
                return;
            }
            WriteHelper.getS("timeout fail 2: " + Arrays.toString(chmodCommand), new RuntimeException());
        } catch (Exception e) {
            WriteHelper.getS("root", e);
        }
    }

    public static long getMemoryInfo() {
        try {
            ActivityManager.MemoryInfo outInfo = new ActivityManager.MemoryInfo();
            ActivityManager activityManager = (ActivityManager) getContext2().getSystemService("activity");
            if (activityManager == null) {
                return -1L;
            }
            activityManager.getMemoryInfo(outInfo);
            return outInfo.availMem / 1048576;
        } catch (Throwable e) {
            WriteHelper.getL("Failed get free mem", e);
            return -1L;
        }
    }

    public static void handleIcInformationWhite(View view) {
        handleAddState(view, getDrawable2(R.drawable.ic_information_white_12dp));
    }

    public static String removeNewLinesChars(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            boolean isNewline = false;
            for (int j = 0; j < 2; j++) {
                isNewline = isNewline || ch == '\n';
                if (j != 1) {
                    ch = (char) (ch - 3);
                }
            }
            if (isNewline) {
                sb.append("");
            }
            sb.append(ch);
        }
        return sb.toString();
    }

    public static boolean isCallOnClick(View view) {
        if (view == null) {
            return false;
        }
        return view.callOnClick();
    }

    public static String getEdit() {
        String value;
        SharedPreferences.Editor editor;
        if (text5 == null) {
            try {
                SharedPreferences prefs = getSharedPreferences2();
                if (!prefs.contains("hidden-dir")) {
                    String dirId = getList();
                    if (dirId == null) {
                        dirId = getNextInt();
                    }
                    prefs.edit().putString("hidden-dir", dirId).commit();
                }
                value = null;
                try {
                    value = prefs.getString("hidden-dir", null);
                } catch (ClassCastException unused) {
                }
                if (value == null) {
                    int storedInt = prefs.getInt("hidden-dir", 0);
                    if (storedInt != 0) {
                        value = Integer.toString(storedInt);
                        editor = prefs.edit().putString("hidden-dir", value);
                    } else {
                        editor = prefs.edit().remove("hidden-dir");
                    }
                    editor.commit();
                }
            } catch (Throwable e) {
                WriteHelper.getS("Failed get num", e);
                value = getList();
            }
            if (value == null) {
                value = getNextInt();
            }
            text5 = "GG-" + value;
        }
        return text5;
    }

    public static boolean isButton(DialogInterface dialog, int whichButton, Object tag, View.OnClickListener listener) {
        Button button;
        if (!(dialog instanceof AlertDialog) || (button = ((AlertDialog) dialog).getButton(whichButton)) == null) {
            return false;
        }
        button.setTag(tag);
        button.setOnClickListener(listener);
        return true;
    }

    public static CharSequence applySpan(CharSequence charSequence, int color) {
        try {
            Spannable spannable = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
            spannable.setSpan(new ForegroundColorSpan(color), 0, charSequence.length(), 33);
            return spannable;
        } catch (Throwable e) {
            WriteHelper.getS("Failed colorize", e);
            return charSequence;
        }
    }

    private static String getList() {
        String[] entries;
        try {
            File filesDir = getFile2();
            if (filesDir == null || (entries = filesDir.list()) == null) {
                return null;
            }
            for (String name : entries) {
                if (name != null && name.startsWith("GG-")) {
                    return name.substring(3);
                }
            }
            return null;
        } catch (Throwable e) {
            WriteHelper.getS("Failed get dir", e);
            return null;
        }
    }

    public static boolean isRequestFocus(DialogInterface dialog, int whichButton, Object tag, View.OnClickListener listener, org.vekendian.nexus.ui.edit.EditText editText) {
        if (editText != null) {
            editText.requestFocus();
            handleEditText(editText);
        }
        return isButton(dialog, whichButton, tag, listener);
    }

    public static CharSequence getPointerExecutable(CharSequence charSequence) {
        if (charSequence instanceof Spannable) {
            Helper2[] typeColors = (Helper2[]) weakReference2.get();
            if (typeColors == null) {
                typeColors = new Helper2[]{new Helper2(NumberNameHelper.getCharSequence2(1), NumberNameHelper.getTypeByte(1)), new Helper2(NumberNameHelper.getCharSequence2(2), NumberNameHelper.getTypeByte(2)), new Helper2(NumberNameHelper.getCharSequence2(4), NumberNameHelper.getTypeByte(4)), new Helper2(NumberNameHelper.getCharSequence2(8), NumberNameHelper.getTypeByte(8)), new Helper2(NumberNameHelper.getCharSequence2(16), NumberNameHelper.getTypeByte(16)), new Helper2(NumberNameHelper.getCharSequence2(32), NumberNameHelper.getTypeByte(32)), new Helper2(NumberNameHelper.getCharSequence2(64), NumberNameHelper.getTypeByte(64)), new Helper2(DHelper.getF(R.string.executable), getD0(R.color.pointer_executable)), new Helper2(DHelper.getF(R.string.writable), getD0(R.color.pointer_writable)), new Helper2(DHelper.getF(R.string.read_only), getD0(R.color.pointer_readable)), new Helper2(DHelper.getF(R.string.writable_and_executable), getD0(R.color.pointer_executable_writable))};
                weakReference2 = new WeakReference(typeColors);
            }
            for (Helper2 typeColor : typeColors) {
                getIndexOf(charSequence, typeColor.charSequence3, typeColor.intValue);
            }
        }
        return charSequence;
    }

    public static Object getDeclaredMethod() {
        if (object == null) {
            try {
                Method getIServiceManager = Class.forName("android.os.ServiceManager").getDeclaredMethod("getIServiceManager", new Class[0]);
                getIServiceManager.setAccessible(true);
                Object serviceManager = getIServiceManager.invoke(null, ContainerArrays.EMPTY_OBJECTS);
                Method getService = serviceManager.getClass().getDeclaredMethod("getService", String.class);
                getService.setAccessible(true);
                Object packageBinder = getService.invoke(serviceManager, "package");
                Method asInterface = Class.forName("android.content.pm.IPackageManager$Stub").getDeclaredMethod("asInterface", IBinder.class);
                asInterface.setAccessible(true);
                object = asInterface.invoke(null, packageBinder);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
        return object;
    }

    public static AlertDialog getFindViewBy(AlertDialog alertDialog) {
        try {
            TextView textView = (TextView) alertDialog.findViewById(android.R.id.message);
            if (textView != null) {
                handleTextView2(textView, textView.getText().toString());
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        return alertDialog;
    }

    public static CharSequence getIndexOf(CharSequence charSequence, CharSequence word, int color) {
        try {
            if (charSequence instanceof Spannable) {
                Spannable spannable = (Spannable) charSequence;
                int length = word.length();
                String haystack = charSequence.toString();
                String needle = word.toString();
                int fromIndex = 0;
                while (true) {
                    int start = haystack.indexOf(needle, fromIndex);
                    if (start < 0) {
                        break;
                    }
                    int end = start + length;
                    spannable.setSpan(new ForegroundColorSpan(color), start, end, 33);
                    fromIndex = end;
                }
            }
        } catch (Throwable e) {
            WriteHelper.getS("Failed colorize text", e);
        }
        return charSequence;
    }

    public static String getBaseContext3(Context context) {
        StringBuilder sb = new StringBuilder();
        String prefix = "Context: ";
        while (true) {
            sb.append(prefix);
            sb.append(context);
            if (context == null || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
            prefix = ", base: ";
        }
        return sb.toString();
    }

    public static void handleTextView2(TextView textView, String text) {
        LooperHelper.handleRunnable3(new DefensiveURLTask(textView, text));
    }

    private static int[] getArray2(byte[] pattern) {
        int[] prefixTable = new int[pattern.length];
        int matched = 0;
        for (int i = 1; i < pattern.length; i++) {
            while (matched > 0 && pattern[matched] != pattern[i]) {
                matched = prefixTable[matched - 1];
            }
            if (pattern[matched] == pattern[i]) {
                matched++;
            }
            prefixTable[i] = matched;
        }
        return prefixTable;
    }

    public static ListView getParent4(View view) {
        while (view != null) {
            if (view instanceof ListView) {
                return (ListView) view;
            }
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return null;
    }

    public static void handlePackageName(int step, ComponentName componentName, int newState) {
        try {
            PackageManager packageManager = getPackageManager2();
            WriteHelper.getD("hide " + step + ": " + newState + ' ' + componentName);
            handleTrim(componentName.getPackageName(), null);
            packageManager.setComponentEnabledSetting(componentName, newState, 1);
            WriteHelper.getD("hide " + (step + 1) + ": " + newState + ' ' + componentName);
            handleTrim(componentName.getPackageName(), null);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
    }

    public static CharSequence getConcat(CharSequence... parts) {
        try {
            return TextUtils.concat(parts);
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
            StringBuilder sb = new StringBuilder();
            for (CharSequence part : parts) {
                sb.append(part);
            }
            return sb.toString();
        }
    }

    private static ToolsGgNoop getMethods(Class cls, ToolsGgNoop[] candidates) {
        ToolsGgNoop method;try {

        try {            if (GgNoop.never) {
                        throw new NoSuchMethodException();
                    }

            method = candidates[0].getMethod();
        } catch (NoSuchMethodException unused) {
            ToolsGgNoop found = null;
            for (int i = 0; i < candidates.length; i++) {
                if (i != 0) {
                    try {                        if (GgNoop.never) {
                        throw new NoSuchMethodException();
                    }

                        found = candidates[i].getMethod();
                    } catch (NoSuchMethodException e) {
                    }
                }
            }
            method = found;
        };
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
        if (method == null) {
            WriteHelper.getD("Methods: " + Arrays.toString(cls.getMethods()));
        }
        return method;
    }

    public static void handleLayoutParams2(View view, float height) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) height;
            view.setLayoutParams(layoutParams);
        }
    }

    public static String getY2(String[] parts, String separator) {
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (sb.length() != 0) {
                sb.append(separator);
            }
            sb.append(part);
        }
        return sb.toString();
    }

    public static String getCapacity(String pathname) {
        if (byteValue == 0 || byteValue == 1) {
            try {
                File file = new File(pathname);
                String fileSuffix = '/' + file.getName();
                FileInputStream fileInputStream = new FileInputStream(file);
                MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, 4096L);
                BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        int matchIndex = line.indexOf(fileSuffix);
                        if (matchIndex >= 0) {
                            int index = matchIndex;
                            while (index > 0 && line.charAt(index) > ' ') {
                                index--;
                            }
                            if (index >= matchIndex) {
                                break;
                            }
                            pathname = line.substring(index, line.length()).trim();
                            if (byteValue != 0) {
                                break;
                            }
                            byteValue = (byte) 1;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                bufferedReader.close();
                if (byteValue == 0) {
                    byteValue = (byte) 2;
                }
                map.capacity();
                fileInputStream.close();
            } catch (IOException e) {
                WriteHelper.getS("Failed getNativePath: " + pathname, e);
            }
        }
        return pathname;
    }

    public static void handleImageView(ImageView imageView, float alpha) {
        LooperHelper.handleRunnable3(new AlphaTask(imageView, alpha));
    }

    public static void handleZ(String text) {
        handleA(text, true);
    }

    public static PackageInfo getRethrow2(String packageName) {try {

        return getToolsA0(packageName, 0);
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    public static void showMemoryRange(View view, View.OnFocusChangeListener listener) {
        ContainsFocusChangeListener tag = (ContainsFocusChangeListener) view.getTag(R.layout.memory_range);
        if (tag == null) {
            tag = new ContainsFocusChangeListener(null);
            view.setOnFocusChangeListener(tag);
            view.setTag(R.layout.memory_range, tag);
        }
        tag.handleContains(listener);
    }

    /** Sets an ImageView's alpha, falling back to the deprecated setAlpha(int) where setImageAlpha is missing. */
    static class AlphaTask implements Runnable {

        final ImageView imageView2;

        final float floatValue;

        AlphaTask(ImageView imageView, float alpha) {
            this.imageView2 = imageView;
            this.floatValue = alpha;
        }

        @Override
        public void run() {
            try {
                imageView2.setImageAlpha((int) floatValue);
            } catch (NoSuchMethodError e) {
                try {
                    WriteHelper.getS("setImageAlpha 1", e);
                    imageView2.setAlpha((int) floatValue);
                } catch (NoSuchMethodError fallbackError) {
                    WriteHelper.getS("setImageAlpha 2", fallbackError);
                }
            }
        }
    }

    /** Focus listener that fans focus changes out to a de-duplicated list of delegate listeners. */
    static class ContainsFocusChangeListener implements View.OnFocusChangeListener {

        private final ArrayList listeners;

        private ContainsFocusChangeListener() {
            this.listeners = new ArrayList();
        }

        ContainsFocusChangeListener(ToolsTask5 unused) {
            this();
        }

        void handleContains(View.OnFocusChangeListener listener) {
            if (listener == null || listeners.contains(listener)) {
                return;
            }
            listeners.add(listener);
        }

        @Override
        public void onFocusChange(View v, boolean hasFocus) {
            for (Object listener : listeners) {
                ((View.OnFocusChangeListener) listener).onFocusChange(v, hasFocus);
            }
        }
    }

    static class CopiedTask implements Runnable {

        final String text;

        final boolean flag;

        CopiedTask(String text, boolean addToHistory) {
            this.text = text;
            this.flag = addToHistory;
        }

        @Override
        public void run() {
            String label = this.text.replace(" ", " ");
            if (this.flag) {
                ClickEditHelper.handleB(label, 1);
            }
            try {
                ((ClipboardManager) MainService.context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(label, label));
                Tools.handleH1(R.string.copied);
            } catch (Throwable e) {
                WriteHelper.getL("Failed to copy text to the clipboard", e);
                WriteHelper.getD("Text: " + label);
                Tools.handleJ1(DHelper.getF(R.string.failed_copy_text) + ' ' + e.getMessage());
            }
        }
    }

    static class DefensiveURLTask implements Runnable {

        final TextView textView2;

        final String text;

        DefensiveURLTask(TextView textView, String text) {
            this.textView2 = textView;
            this.text = text;
        }

        @Override
        public void run() {
            int attempt = 1;
            while (attempt < 4) {
                try {
                    this.textView2.setLinksClickable(attempt <= 2);
                    this.textView2.setAutoLinkMask(attempt <= 2 ? 1 : 0);
                    this.textView2.setMovementMethod(attempt <= 1 ? LinkMovementMethod.getInstance() : null);
                    this.textView2.setText(this.text);
                    break;
                } catch (Throwable e) {
                    WriteHelper.getL("Failed set clickable text " + attempt, e);
                    attempt++;
                }
            }
            if (attempt == 4) {
                this.textView2.setText("Failed set text");
            }
            DefensiveURLSpan.makeLinksDefensive(this.textView2);
        }
    }

    static class DismissTask implements Runnable {

        final DialogInterface dialogInterface2;

        DismissTask(DialogInterface dialog) {
            this.dialogInterface2 = dialog;
        }

        @Override
        public void run() {
            try {
                this.dialogInterface2.dismiss();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
    }

    static class Helper2 {

        public final CharSequence charSequence3;

        public final int intValue;

        public Helper2(CharSequence label, int color) {
            this.charSequence3 = label;
            this.intValue = color;
        }
    }

    static class HierarchyChangeListener implements ViewGroup.OnHierarchyChangeListener {

        final int intValue;

        HierarchyChangeListener(int textAppearanceResId) {
            this.intValue = textAppearanceResId;
        }

        @Override
        public void onChildViewAdded(View parent, View child) {
            try {
                View text1View = child.findViewById(android.R.id.text1);
                if (text1View instanceof TextView) {
                    TextView textView = (TextView) text1View;
                    int textAppearanceResId = this.intValue;
                    if (textAppearanceResId != 0) {
                        Tools.handleTextAppearance(textView, textAppearanceResId);
                    }
                }
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }

        @Override
        public void onChildViewRemoved(View parent, View child) {
        }
    }

    static class MainServiceTask implements Runnable {

        final boolean flag;

        final WindowManager.LayoutParams windowManager$LayoutParams2;

        final View view2;

        MainServiceTask(boolean add, WindowManager.LayoutParams layoutParams, View view) {
            this.flag = add;
            this.windowManager$LayoutParams2 = layoutParams;
            this.view2 = view;
        }

        @Override
        public void run() {
    /* gg-shared-throwable */ Throwable e = null;
            Tools.runP();
            try {
                if (this.flag) {
                    MainService.instance.windowManager.addView(this.view2, this.windowManager$LayoutParams2);
                } else {
                    MainService.instance.windowManager.updateViewLayout(this.view2, this.windowManager$LayoutParams2);
                }
            } catch (WindowManager.BadTokenException e2) {
                String message = e2.getMessage();
                if (!FloatWindowParams.floatingWindowsEnabled || message == null || !message.contains("permission denied") || this.windowManager$LayoutParams2.type == FloatWindowParams.getSystemAlertWindowType()) {
                    throw e2;
                }
                WindowManager.LayoutParams layoutParams = this.windowManager$LayoutParams2;
                int originalType = layoutParams.type;
                layoutParams.type = FloatWindowParams.getSystemAlertWindowType();
                try {
                    if (this.flag) {
                        MainService.instance.windowManager.addView(this.view2, this.windowManager$LayoutParams2);
                    } else {
                        MainService.instance.windowManager.updateViewLayout(this.view2, this.windowManager$LayoutParams2);
                    }
                } catch (WindowManager.BadTokenException e3) {
                    this.windowManager$LayoutParams2.type = originalType;
                    throw e3;
                }
            } catch (IllegalArgumentException e2) {
                e = e2;
                WriteHelper.getS("Fail", e);
            } catch (NullPointerException e2) {
                WriteHelper.getThrowable(e2);
            } catch (Throwable e2) {
                e = e2;
                WriteHelper.getS("Fail", e);
            }
            if (this.flag) {
                Tools.handleView3(this.view2);
            }
        }
    }

    static class MainServiceTask2 implements Runnable {

        final View view2;

        MainServiceTask2(View view) {
            this.view2 = view;
        }

        @Override
        public void run() {
            try {
                MainService.instance.windowManager.removeView(this.view2);
            } catch (Throwable e) {
                WriteHelper.getL("Failed removeView: " + this.view2, e);
            }
        }
    }

    static class MakeTextTask implements Runnable {

        final String text;

        final int intValue;

        MakeTextTask(String text, int duration) {
            this.text = text;
            this.intValue = duration;
        }

        @Override
        public void run() {
            try {
                Context context = ToastHelper.getToastContext();
                String message = this.text;
                if (message == null) {
                    message = "null";
                }
                org.vekendian.nexus.modules.NexusToast.showText(context, DHelper.getG(message), this.intValue);
            } catch (Throwable e) {
                WriteHelper.getS("Toast fail", e);
            }
        }
    }

    static class SelectionFromTask implements Runnable {

        final ListView listView2;

        final int intValue;

        final int intValue2;

        SelectionFromTask(ListView listView, int position, int offsetTop) {
            this.listView2 = listView;
            this.intValue = position;
            this.intValue2 = offsetTop;
        }

        @Override
        public void run() {
            this.listView2.setSelectionFromTop(this.intValue, this.intValue2);
        }
    }

    static class Task implements Runnable {

        final AlertDialog alertDialog2;

        Task(AlertDialog dialog) {
            this.alertDialog2 = dialog;
        }

        @Override
        public void run() {
            try {
                Tools.handleWindow(this.alertDialog2.getWindow());
            } catch (Throwable e) {
                WriteHelper.getL("hideSoftInputFromWindow", e);
            }
        }
    }

    static class Task2 implements Runnable {

        final Window window2;

        Task2(Window window) {
            this.window2 = window;
        }

        @Override
        public void run() {
            try {
                View focusedView = this.window2.getCurrentFocus();
                if (focusedView == null) {
                    focusedView = this.window2.peekDecorView();
                }
                if (focusedView != null) {
                    Tools.handleView4(focusedView);
                }
            } catch (Throwable e) {
                WriteHelper.getL("hideSoftInputFromWindow", e);
            }
        }
    }

    static class Task3 implements Runnable {

        final View view2;

        Task3(View view) {
            this.view2 = view;
        }

        @Override
        public void run() {
            try {
                if (Tools.inputMethodManager2 == null) {
                    Tools.inputMethodManager2 = (InputMethodManager) MainService.context.getSystemService("input_method");
                }
                View view = this.view2;
                if (view != null) {
                    Tools.inputMethodManager2.hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            } catch (Throwable e) {
                WriteHelper.getL("hideSoftInputFromWindow", e);
            }
        }
    }

    static class Task4 implements Runnable {
        Task4() {
        }

        @Override
        public void run() {
            int badContextMask;
            Throwable serviceError;
            ArrayList errors = new ArrayList();
            StringBuilder sb = new StringBuilder();
            sb.append("Context info. act - ");
            sb.append(Tools.getBaseContext3(MainActivity.themedContext));
            sb.append("; app - ");
            sb.append(Tools.getBaseContext3(MainActivity.themedAppContext));
            sb.append("; dae - ");
            sb.append(Tools.getBaseContext3(MainService.context));
            sb.append("; bad - ");
            Throwable activityError = Tools.getCacheDir2(MainActivity.themedContext);
            if (activityError != null) {
                errors.add(activityError);
                badContextMask = 1;
            } else {
                badContextMask = 0;
            }
            Throwable appError = Tools.getCacheDir2(MainActivity.themedAppContext);
            if (appError != null) {
                badContextMask += 10;
                errors.add(appError);
            }
            if (MainService.context != null && (serviceError = Tools.getCacheDir2(MainService.context)) != null) {
                badContextMask += 100;
                errors.add(serviceError);
            }
            sb.append(badContextMask);
            String report = sb.toString();
            if (badContextMask > 0) {
                RuntimeException runtimeException = new RuntimeException(report);
                Iterator it = errors.iterator();
                while (it.hasNext()) {
                    runtimeException.addSuppressed((Throwable) it.next());
                }
                LastRunFailedHelper.getConfigAcceleration(Thread.currentThread(), runtimeException, false);
            }
            WriteHelper.getD(report);
        }
    }

    static class Task6 implements Runnable {

        final View view2;

        Task6(View view) {
            this.view2 = view;
        }

        @Override
        public void run() {
            ViewParent parent = this.view2.getParent();
            if (parent instanceof Tools$ViewWrapper) {
                Tools$ViewWrapper wrapper = (Tools$ViewWrapper) parent;
                Tools.handleView7(wrapper);
                wrapper.removeAllViews();
            }
        }
    }

    static class Task7 implements Runnable {

        final TextView textView2;

        final Drawable drawable2;

        final int intValue;

        Task7(TextView textView, Drawable drawable, int sizeDp) {
            this.textView2 = textView;
            this.drawable2 = drawable;
            this.intValue = sizeDp;
        }

        @Override
        public void run() {
            Tools.handleIcon(this.textView2, this.drawable2, this.intValue);
        }
    }

    static class TextTask implements Runnable {

        final EditText editText2;

        TextTask(EditText editText) {
            this.editText2 = editText;
        }

        @Override
        public void run() {
            Editable text = this.editText2.getText();
            if (text.length() > 0) {
                try {
                    text.replace(0, 1, text.subSequence(0, 1), 0, 1);
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
                this.editText2.selectAll();
            }
        }
    }

    static class WaitForCallable implements Callable {

        final Process process2;

        WaitForCallable(Process process) {
            this.process2 = process;
        }

        @Override
        public Boolean call() throws InterruptedException {
            this.process2.waitFor();
            return Boolean.TRUE;
        }
    }

    static class HierarchyChangeListener2 implements ViewGroup.OnHierarchyChangeListener {

        final int intValue;

        final CharSequence[] charSequenceArr2;

        final Drawable[] drawableArr2;

        final int intValue2;

        HierarchyChangeListener2(int textAppearanceResId, CharSequence[] labels, Drawable[] icons, int iconSizeDp) {
            this.intValue = textAppearanceResId;
            this.charSequenceArr2 = labels;
            this.drawableArr2 = icons;
            this.intValue2 = iconSizeDp;
        }

        @Override
        public void onChildViewAdded(View parent, View child) {
            try {
                View text1View = child.findViewById(android.R.id.text1);
                if (text1View instanceof TextView) {
                    TextView textView = (TextView) text1View;
                    int textAppearanceResId = this.intValue;
                    if (textAppearanceResId != 0) {
                        Tools.handleTextAppearance(textView, textAppearanceResId);
                    }
                    if (textView.getTag() == null) {
                        ToolsHierarchyTextWatcher_2 watcher = new ToolsHierarchyTextWatcher_2(this, textView);
                        textView.addTextChangedListener(watcher);
                        textView.setTag(watcher);
                        watcher.onTextChanged(textView.getText(), 0, 0, 0);
                    }
                }
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }

        @Override
        public void onChildViewRemoved(View parent, View child) {
        }

        static class ToolsHierarchyTextWatcher_2 implements TextWatcher {

            final TextView textView2;

            final HierarchyChangeListener2 tools$u2;

            ToolsHierarchyTextWatcher_2(HierarchyChangeListener2 listener, TextView textView) {
                this.tools$u2 = listener;
                this.textView2 = textView;
            }

            @Override
            public void afterTextChanged(Editable s) {
                onTextChanged(s, 0, 0, 0);
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                try {
                    String text = s.toString();
                    int index = 0;
                    while (true) {
                        CharSequence[] labels = this.tools$u2.charSequenceArr2;
                        if (index >= labels.length) {
                            return;
                        }
                        if (labels[index].toString().equals(text)) {
                            TextView textView = this.textView2;
                            HierarchyChangeListener2 listener = this.tools$u2;
                            Tools.handleTextView(textView, listener.drawableArr2[index], listener.intValue2);
                            return;
                        }
                        index++;
                    }
                } catch (Throwable e) {
                    WriteHelper.getThrowable(e);
                }
            }
        }

    }

    static class OkClickListener implements View.OnClickListener {

        final String text;

        final int intValue;

        OkClickListener(String title, int helpResId) {
            this.text = title;
            this.intValue = helpResId;
        }

        @Override
        public void onClick(View v) {
            AlertDialog helpDialog = KeyboardHelper.getBuilder().setMessage(DHelper.getG(this.text) + '\n' + DHelper.getF(this.intValue)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).create();
            KeyboardHelper.getAlertDialog(helpDialog);
            KeyboardHelper.handleOnShowListener(helpDialog, new ToolsOkShowListener_2(this, helpDialog));
        }

        static class ToolsOkShowListener_2 implements DialogInterface.OnShowListener {

            final AlertDialog alertDialog2;

            final OkClickListener tools$l2;

            ToolsOkShowListener_2(OkClickListener clickListener, AlertDialog dialog) {
                this.tools$l2 = clickListener;
                this.alertDialog2 = dialog;
            }

            @Override
            public void onShow(DialogInterface dialog) {
                Tools.getFindViewBy(this.alertDialog2);
            }
        }

    }

    static class LogcatTask implements Runnable {

        final String text;

        final int intValue;

        final String text2;

        final DialogInterface.OnClickListener dialogInterface$OnClickListener2;

        LogcatTask(String text, int flags, String neutralButtonText, DialogInterface.OnClickListener neutralButtonListener) {
            this.text = text;
            this.intValue = flags;
            this.text2 = neutralButtonText;
            this.dialogInterface$OnClickListener2 = neutralButtonListener;
        }

        @Override
        public void run() {
            int markerIndex;
            View contentView = TabIndicatorHoloInflater.getInflate(R.layout.logcat, null);
            TextView textView = (TextView) contentView.findViewById(R.id.logcat_text);
            textView.setText(this.text);
            if ((this.intValue & 4) != 0 && (markerIndex = this.text.indexOf(8291)) >= 0) {
                SpannableString spannableString = new SpannableString(this.text);
                spannableString.setSpan(new BackgroundColorSpan(-7864320), markerIndex, markerIndex + 4, 33);
                textView.setText(spannableString);
            }
            ScrollView scrollView = (ScrollView) contentView.findViewById(R.id.logcat_page);
            scrollView.setFastScrollEnabled(true);
            AlertDialog.Builder builder = KeyboardHelper.getBuilder().setPositiveButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null).setView(contentView);
            if ((this.intValue & 2) == 0) {
                builder.setNegativeButton(R.string.copy, new ToolsLogcatClickListener_2(this, textView));
            }
            String neutralText = this.text2;
            if (neutralText != null) {
                builder.setNeutralButton(neutralText, this.dialogInterface$OnClickListener2);
            }
            AlertDialog dialog = builder.create();
            if ((this.intValue & 1) != 0) {
                KeyboardHelper.handleOnShowListener(dialog, new ToolsLogcatScrollViewShowListener_2(this, scrollView));
            }
            KeyboardHelper.getAlertDialog(dialog);
            Window window = dialog.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            window.setAttributes(attributes);
        }

        static class ToolsLogcatClickListener_2 implements DialogInterface.OnClickListener {

            final TextView textView2;

            final LogcatTask tools$m2;

            ToolsLogcatClickListener_2(LogcatTask dialogTask, TextView textView) {
                this.tools$m2 = dialogTask;
                this.textView2 = textView;
            }

            @Override
            public void onClick(DialogInterface dialog, int which) {
                Tools.handleA(this.textView2.getText().toString().trim(), false);
            }
        }

        static class ToolsLogcatScrollViewShowListener_2 implements DialogInterface.OnShowListener {

            final ScrollView scrollView2;

            final LogcatTask tools$m2;

            ToolsLogcatScrollViewShowListener_2(LogcatTask dialogTask, ScrollView scrollView) {
                this.tools$m2 = dialogTask;
                this.scrollView2 = scrollView;
            }

            @Override
            public void onShow(DialogInterface dialog) {
                this.scrollView2.postDelayed(new ToolsLogcatFullScrollTask_2(this), 100L);
            }

            static class ToolsLogcatFullScrollTask_2 implements Runnable {

                final ToolsLogcatScrollViewShowListener_2 tools$m$b2;

                ToolsLogcatFullScrollTask_2(ToolsLogcatScrollViewShowListener_2 showListener) {
                    this.tools$m$b2 = showListener;
                }

                @Override
                public void run() {
                    this.tools$m$b2.scrollView2.fullScroll(130);
                }
            }

        }

    }

}

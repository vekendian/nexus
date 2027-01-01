package org.vekendian.nexus.util;

import android.content.pm.ApplicationInfo;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.widget.TextView;

import org.vekendian.nexus.R;

import java.lang.ref.WeakReference;

import org.vekendian.nexus.config.Config;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;


public class ToolsHelperProcessName implements Comparable<ToolsHelperProcessName> {
    private static WeakReference weakReference2;
    public static final int PROCESS_PID_COLOR = Tools.getColor2(R.color.process_pid, -5570561);
    public static final int PROCESS_NAME_COLOR = Tools.getColor2(R.color.process_name, -1);
    public static final int PROCESS_SIZE_COLOR = Tools.getColor2(R.color.process_size, -5570646);

    public String text;

    public String text2;

    public String text3;

    public String text4;

    public volatile Drawable drawable;

    public int intValue;

    public int intValue2;
    public int intValue3;
    public boolean flag;
    public boolean flag2;
    public long longValue;
    public boolean flag3;
    public int intValue4;
    public boolean flag4;
    public int intValue5;
    volatile boolean flag5;

    public ToolsHelperProcessName(ToolsHelper18 appInfo, int pid, int uid, String cmdline, int order, boolean isX64, int rss) {
        this.flag5 = false;
        this.text = cmdline;
        this.text2 = appInfo.text2;
        this.text3 = appInfo.text;
        String libDir = appInfo.text3;
        this.text4 = libDir == null ? "" : libDir;
        this.drawable = null;
        this.intValue = pid;
        this.intValue2 = uid;
        this.intValue3 = appInfo.flag3 ? uid : appInfo.intValue2;
        this.flag3 = cmdline.equals(appInfo.text);
        this.flag = appInfo.flag;
        this.flag2 = appInfo.flag2;
        this.intValue4 = order;
        this.flag4 = isX64;
        this.intValue5 = rss;
        if (appInfo.flag3) {
            this.flag5 = true;
        }
    }

    private String getReplace() {
        if (this.flag3) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(" (");
        sb.append(this.text.replace(this.text3 + ':', ""));
        sb.append(')');
        return sb.toString();
    }

    void handleI(int generation) {
        Drawable icon;
        if (this.flag5) {
            return;
        }
        Drawable cachedIcon = ToolsHelper17.getDrawable2(this.text3);
        if (cachedIcon != null) {
            synchronized (ToolsHelper17.MAP2) {
                if (generation != 0) {
                    try {
                        if (generation != ToolsHelper17.intValue) {
                            return;
                        }
                    } catch (Throwable e) {
                        throw e;
                    }
                }
                this.drawable = cachedIcon;
                this.flag5 = true;
                return;
            }
        }
        try {
            icon = Tools.getConstantState(Tools.getCurrentTimeMillis(Tools.getApplicationIcon(Tools.getRethrow(this.text3)), Tools.getH()));
        } catch (Throwable unused) {
            WriteHelper.getP("Failed load icon for " + this.text3);
            icon = null;
        }
        synchronized (ToolsHelper17.MAP2) {
            if (generation != 0) {
                try {
                    if (generation != ToolsHelper17.intValue) {
                        return;
                    }
                } catch (Throwable e) {
                    throw e;
                }
            }
            this.drawable = icon;
            if (icon != null) {
                ToolsHelper17.handleR(this.text3, icon);
            }
            this.flag5 = true;
        }
    }

    @Override
    public int compareTo(ToolsHelperProcessName o) {
        int order = this.intValue4;
        int otherOrder = o.intValue4;
        if (order == otherOrder) {
            boolean isGame = this.flag2;
            if (isGame == o.flag2) {
                boolean isSystem = this.flag;
                if (isSystem == o.flag) {
                    long weight = this.longValue;
                    long otherWeight = o.longValue;
                    if (weight == otherWeight) {
                        boolean isMain = this.flag3;
                        if (isMain == o.flag3) {
                            if ((getIndexOfValue() > 0) == (o.getIndexOfValue() > 0)) {
                                int pid = this.intValue;
                                int otherPid = o.intValue;
                                if (pid == otherPid) {
                                    return 0;
                                }
                                if (pid > otherPid) {
                                    return -1;
                                }
                            } else if (getIndexOfValue() <= 0) {
                                return -1;
                            }
                        } else if (isMain) {
                            return -1;
                        }
                    } else if (weight > otherWeight) {
                        return -1;
                    }
                } else if (!isSystem) {
                    return -1;
                }
            } else if (isGame) {
                return -1;
            }
        } else if (order > otherOrder) {
            return -1;
        }
        return 1;
    }

    public String getD() {
        return "ProcessInfo [cmdline=" + this.text + ", name=" + this.text2 + ", packageName=" + this.text3 + ", icon=" + this.drawable + ", pid=" + this.intValue + ", uid=" + this.intValue2 + ", isSystem=" + this.flag + ", isGame=" + this.flag2 + ", weight=" + this.longValue + ", main=" + this.flag3 + ", order=" + this.intValue4 + ", x64=" + this.flag4 + ", rss=" + this.intValue5 + ", getTracer()=" + getG() + ", getTrace()=" + getIndexOfValue() + ']';
    }

    public int getIndexOfValue() {
        SparseIntArray tracers = ToolsHelper17.SPARSE_INT_ARRAY2;
        int index = tracers.indexOfValue(this.intValue);
        return index >= 0 ? tracers.keyAt(index) : index;
    }

    public int getG() {
        return ToolsHelper17.SPARSE_INT_ARRAY2.get(this.intValue);
    }

    public void runH() {
        handleI(0);
    }

    public void handleEmpty(TextView textView) {
        Drawable cachedIcon;
        if (textView == null) {
            return;
        }
        boolean iconLoaded = this.flag5;
        Drawable icon = this.drawable;
        if (icon == null && (cachedIcon = ToolsHelper17.getDrawable2(this.text3)) != null) {
            this.drawable = cachedIcon;
            iconLoaded = true;
            this.flag5 = true;
            icon = cachedIcon;
        }
        if (icon == null) {
            WeakReference iconRef = weakReference2;
            if (iconRef != null) {
                icon = (Drawable) iconRef.get();
            }
            if (icon == null) {
                icon = Tools.getDrawable2(R.drawable.empty);
                weakReference2 = new WeakReference(icon);
            }
        }
        Tools.handleTextView(textView, icon, 48);
        if (iconLoaded) {
            return;
        }
        LooperHelper.handleRunnable2(new ToolsHelperTask4_2(this, textView));
    }

    public void runK() {
        ApplicationInfo appInfo;
        if (this.intValue2 == this.intValue3) {
            return;
        }
        WriteHelper.getP("vs app: " + this.intValue3 + " != " + this.intValue2);
        try {
            String packageName = ToolsHelper17.toolsHelper17.getEntrySet(this.intValue2);
            if (packageName == null || (appInfo = Tools.getRethrow(packageName)) == null || appInfo.nativeLibraryDir == null) {
                return;
            }
            WriteHelper.getP("vs: " + this.text4 + " => " + appInfo.nativeLibraryDir);
            this.text4 = appInfo.nativeLibraryDir;
        } catch (Throwable e) {
            WriteHelper.getS("Failed get vs info for " + this.intValue2, e);
        }
    }

    public CharSequence getCharSequence() {
        ToolsHelper16 builder = new ToolsHelper16();
        StringBuilder markers = new StringBuilder();
        if (getG() > 0) {
            markers.append('#');
        }
        if (getIndexOfValue() > 0) {
            markers.append('!');
        }
        if (!Config.inVirtualSpace && this.intValue2 != this.intValue3) {
            markers.append('v');
        }
        if (this.intValue > 1) {
            markers.append('[');
            markers.append(Integer.toString(this.intValue));
            markers.append("] ");
        }
        builder.getToolsHelper16(Tools.applySpan(markers.toString(), PROCESS_PID_COLOR));
        builder.getToolsHelper16(Tools.applySpan(this.text2 + getReplace(), PROCESS_NAME_COLOR));
        StringBuilder details = new StringBuilder();
        if (this.flag4) {
            details.append(" [x64]");
        }
        if (this.intValue5 != 0) {
            details.append(" [");
            details.append(Tools.getFormatFileSize(Tools.getContext2(), ((long) this.intValue5) * 1024));
            details.append(']');
        }
        builder.getToolsHelper16(Tools.applySpan(details.toString(), PROCESS_SIZE_COLOR));
        return builder.getToArray();
    }

    public String toString() {
        return getCharSequence().toString();
    }

    static class ToolsHelperTask4_2 implements Runnable {

        final TextView textView2;

        final ToolsHelperProcessName z1_d2;

        ToolsHelperTask4_2(ToolsHelperProcessName process, TextView textView) {
            this.z1_d2 = process;
            this.textView2 = textView;
        }

        @Override
        public void run() {
            this.z1_d2.runH();
            if (this.z1_d2.drawable != null) {
                LooperHelper.handleRunnable3(new ToolsHelperTask5_2(this));
            }
        }

        static class ToolsHelperTask5_2 implements Runnable {

            final ToolsHelperTask4_2 z1_d_a2;

            ToolsHelperTask5_2(ToolsHelperTask4_2 loadTask) {
                this.z1_d_a2 = loadTask;
            }

            @Override
            public void run() {
                Object tag = this.z1_d_a2.textView2.getTag();
                ToolsHelperTask4_2 loadTask = this.z1_d_a2;
                ToolsHelperProcessName process = loadTask.z1_d2;
                if (tag == process) {
                    Tools.handleTextView(loadTask.textView2, process.drawable, 48);
                }
            }
        }

    }

}

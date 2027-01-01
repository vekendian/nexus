package org.vekendian.nexus.core;

import android.content.DialogInterface;
import android.os.Build;

import org.vekendian.nexus.R;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.GregorianCalendar;

import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.data.CheckedLongSparseArray;
import org.vekendian.nexus.data.SearchResultList;
import org.vekendian.nexus.service.MainService;
import org.vekendian.nexus.util.Tools;
import org.vekendian.nexus.util.ToolsHelper11;
import org.vekendian.nexus.util.ToolsHelperProcessName;


/** Diagnostics: region log file, filtered logcat dump, app version and Android build description. */
public abstract class CollectDataToHelper {

    /** Writes the region log (process maps, search results, saved list) to the sdcard and shows where it went. */
    public static void runFailedSave() {
        int messageRes;
        String directory = Tools.getSubstring();
        String release = Build.VERSION.RELEASE;
        int sdkInt = Build.VERSION.SDK_INT;
        String logPath = new File(directory, "GG_" + release + "_API_" + sdkInt + ".log").getAbsolutePath();
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(logPath, false));
            writer.write(new GregorianCalendar().getTime().toString());
            writer.write("\n");
            writer.write("Release: ");
            writer.write(release);
            writer.write("\n");
            writer.write("SDK: ");
            writer.write("" + sdkInt);
            writer.write("\n");
            try {
                writeRegionLogBody(writer);
            } catch (Exception e) {
                writer.write(e.getMessage());
                writer.write("\n");
            }
            writer.close();
            messageRes = R.string.log_saved;
        } catch (Exception e) {
            WriteHelper.getL("Error opening file to save: " + logPath, e);
            messageRes = R.string.failed_save;
        }
        KeyboardHelper.handleBuilder(KeyboardHelper.getBuilder().setCustomTitle(Tools.getView2(R.string.region_log)).setMessage(Tools.getConfigNumberLocale(DHelper.getF(messageRes), logPath)).setNegativeButton(DHelper.getF(R.string.ok), (DialogInterface.OnClickListener) null));
    }

    private static void writeRegionLogBody(BufferedWriter writer) throws Exception {
        Process shell = GgNoopHelper.getContains(Tools.removeNewLinesChars("hfkr#%olvw=%>#ov#0o#2surf2>#iru#l#lq#2surf2->#gr#hfkr#%fdw#'l2pdsv=%>#fdw#'l2pdsv>#grqh>#h{lw>"), null, true);
        if (shell == null) {
            writer.write(GgNoopHelper.text);
        } else {
            BufferedReader reader = new BufferedReader(new InputStreamReader(shell.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.write("\n");
            }
            reader.close();
        }
        GgNoopHelper.text = "";
        writer.write("current pid: ");
        ToolsHelperProcessName process = MainService.instance.z1_d3;
        writer.write(process != null ? "" + process.intValue : "0");
        writer.write("\n");
        writer.write("search results:\n");
        SearchResultList results = MainService.instance.arraycopyHelper;
        NumberNameHelper item = new NumberNameHelper();
        synchronized (results) {
            int count = results.size();
            for (int index = 0; index < count; index++) {
                results.get(index, item);
                writer.write(ToolsHelper11.getToHexString3(8, item.longValue) + ' ' + item.getJ2() + ' ' + ((Object) item.getCharSequence3()) + " (" + Integer.toBinaryString(item.intValue) + ")\n");
            }
        }
        writer.write("saved list:\n");
        CheckedLongSparseArray savedList = MainService.instance.savedListAdapter5.getSavedItems();
        for (int index = 0; index < savedList.size(); index++) {
            NumberNameHelper4 savedItem = (NumberNameHelper4) savedList.valueAt(index);
            if (savedItem != null) {
                writer.write(ToolsHelper11.getToHexString3(8, savedItem.longValue) + ' ' + savedItem.getJ2() + ' ' + ((Object) savedItem.getCharSequence3()) + " (" + Integer.toBinaryString(savedItem.intValue) + ")\n");
            }
        }
    }

    /** " Android(NAME: value; ...)" built from every public static field of {@link Build} and {@link Build.VERSION}. */
    public static String getMessage2() {
        StringBuilder out = new StringBuilder();
        out.append(" Android(");
        Class[] buildClasses = {Build.VERSION.class, Build.class};
        for (int classIndex = 0; classIndex < 2; classIndex++) {
            for (Field field : buildClasses[classIndex].getFields()) {
                try {
                    int modifiers = field.getModifiers();
                    if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers)) {
                        out.append(field.getName());
                        out.append(": ");
                        try {
                            Object value = field.get(null);
                            if (value instanceof Object[]) {
                                out.append(Arrays.toString((Object[]) value));
                            } else {
                                out.append(value);
                            }
                        } catch (Throwable e) {
                            out.append(e.getMessage());
                        }
                        out.append("; ");
                    }
                } catch (Throwable e) {
                    out.append(e.getMessage());
                }
            }
        }
        out.append(')');
        return out.toString();
    }

    /** Full version line: "101.4 (16155) &lt;build time&gt; on Android(...)". */
    public static String getC() {
        StringBuilder out = new StringBuilder();
        float one = 1;
        out.append((103.5f * one) - 2.1f);
        out.append(" (");
        out.append((int) (((one * 16372.7f) - 217.7f) + 0.5f));
        out.append(") ");
        out.append(ManualInstallHelper.getCurrentTimeMillis());
        out.append(" on ");
        out.append(getMessage2());
        return out.toString();
    }

    /** Numeric app version (101.4 -> 10104). */
    public static int getD() {
        return getParseInt("" + ((1 * 112.8f) - 11.4f));
    }

    /** Packs a dotted version string into an int, two decimal digits per part ("101.4" -> 10104). */
    public static int getParseInt(String version) {
        String[] parts = version.replaceAll("[^\\d.]", "").split("\\.", -1);
        int result = 0;
        for (String part : parts) {
            try {
                result = (result * 100) + Integer.parseInt(part);
            } catch (NumberFormatException e) {
                WriteHelper.getS("bad part of version: " + part + '(' + version + ')', e);
            }
        }
        return result;
    }

    /** Logcat filtered to GG/Android crash-relevant lines; {@code threadTime} selects the "-v threadtime" format. */
    public static String getF(boolean threadTime) {
        return getContains(threadTime, 0);
    }

    /** Reads the filtered logcat; with {@code tailSize > 0} only the last {@code tailSize} matching lines are kept. */
    private static String getContains(boolean threadTime, int tailSize) {
        StringBuilder out = new StringBuilder();
        try {
            try {
                String logcatCommand = Tools.removeNewLinesChars("h{hf#orjfdw#0g#");
                String command = threadTime ? logcatCommand + "-v threadtime " : logcatCommand + "-v brief ";
                Process shell = GgNoopHelper.getContains(command, null, true);
                if (shell == null) {
                    out.append(GgNoopHelper.text);
                } else {
                    BufferedReader reader = new BufferedReader(new InputStreamReader(shell.getInputStream()));
                    String[] tail = tailSize > 0 ? new String[tailSize] : null;
                    int tailPos = 0;
                    String line;
                    while (!Thread.interrupted() && (line = reader.readLine()) != null) {
                        if (!isRelevantLogLine(line)) {
                            continue;
                        }
                        if (tail == null) {
                            out.append(line);
                            out.append('\n');
                            continue;
                        }
                        tail[tailPos] = line;
                        tailPos++;
                        if (tailPos >= tailSize) {
                            tailPos = 0;
                        }
                    }
                    if (tail != null) {
                        // Ring buffer: print from the oldest kept line (the next write slot) around to the newest.
                        int index = tailPos;
                        while (!Thread.interrupted()) {
                            int next = index + 1;
                            String kept = tail[index];
                            if (kept != null) {
                                out.append(kept);
                                out.append('\n');
                            }
                            index = next >= tailSize ? 0 : next;
                            if (index == tailPos) {
                                break;
                            }
                        }
                    }
                }
            } catch (OutOfMemoryError unused) {
                StringBuilder oom = new StringBuilder();
                oom.append("OutOfMemoryError\n");
                out = oom;
            }
        } catch (OutOfMemoryError e) {
            StringBuilder retry = new StringBuilder();
            retry.append(getContains(threadTime, 500));
            out = retry;
        } catch (Throwable e) {
            out.append(e.getMessage());
            out.append('\n');
            WriteHelper.getG("getLogcat fail.", e);
        }
        GgNoopHelper.text = "";
        try {
            return out.toString();
        } catch (OutOfMemoryError e) {
            return "OutOfMemoryError\n";
        }
    }

    /** Lines from Android/GG tags, crash dumps, or mentioning the GG pid, the daemon pid or the reported pid. */
    private static boolean isRelevantLogLine(String line) {
        boolean relevant = line.contains("AndroidService")
                || line.contains("android-daemon")
                || line.contains("AndroidRuntime")
                || line.contains("libc")
                || line.contains("Vold")
                || line.contains("DEBUG")
                || line.contains("CRASH")
                || line.contains("*** *** *** *** *** *** ***")
                || line.contains(Tools.getC0())
                || line.contains("--- beginning of ");
        int myPid = android.os.Process.myPid();
        if (!relevant && myPid > 0 && line.contains(Integer.toString(myPid))) {
            relevant = true;
        }
        int reportedPid = MainService.instance.exitHelper.getIntValue();
        if (!relevant && reportedPid > 0 && line.contains(Integer.toString(reportedPid))) {
            relevant = true;
        }
        int daemonPid = MainService.instance.exitHelper.getIntValue2();
        return relevant || (daemonPid > 0 && line.contains(Integer.toString(daemonPid)));
    }

    /** Collects the region log on a background thread. */
    public static void runCollectDataTo() {
        Tools.handleH1(R.string.collect_data_to_region_log);
        new CollectDataThread_2("runCollectRegionLog").start();
    }

    /** Logs the "GG started" version line on a background thread. */
    public static void runStart() {
        new CollectDataThread2_2("showInfo").start();
    }

    static class CollectDataThread_2 extends DaemonThread {
        CollectDataThread_2(String name) {
            super(name);
        }

        @Override
        public void run() {
            super.run();
            CollectDataToHelper.runFailedSave();
        }
    }

    static class CollectDataThread2_2 extends DaemonThread {
        CollectDataThread2_2(String name) {
            super(name);
        }

        @Override
        public void run() {
            WriteHelper.getSubstring("GG started: " + CollectDataToHelper.getC());
        }
    }

}

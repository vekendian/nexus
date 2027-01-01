package org.vekendian.nexus.util;

import android.content.SharedPreferences;


import java.io.BufferedReader;
import java.io.InputStreamReader;

import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.config.FloatWindowParams;
import org.vekendian.nexus.core.WriteHelper;


/** Decides whether the floating window must be disabled (user preference "float-off" or Remix OS 2.x). */
public final class ToolsHelper10 {
    public ToolsHelper10(boolean inBackground) {
        if (inBackground) {
            new DaemonThread(new ToolsHelperTask_2(this), "FloatCheck").start();
        } else {
            runContains2();
        }
    }

    private void disableFloat(String reason) {
        WriteHelper.getD("FloatCheck: float off by " + reason);
        FloatWindowParams.floatingWindowsEnabled = false;
    }

    private void detectRemixOs() {
        String line;
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(Tools.getProcess(new String[]{"getprop"}).getInputStream()));
            // Faithful to the original: the reader is closed inside the loop, so only the first
            // getprop line is really inspected; a second readLine fails and lands in the catch.
            do {
                line = reader.readLine();
                reader.close();
            } while (!line.contains("ro.build.remixos.version"));
            WriteHelper.getD("Remix-detect: " + line);
            if (line.contains("[2.")) {
                disableFloat(line);
            }
            reader.close();
        } catch (Throwable e) {
            WriteHelper.getL("Remix-detect", e);
        }
    }

    public static void handleCommit(boolean floatOff) {
        new ToolsHelper7().getPutBoolean("float-off", floatOff, false).commit();
    }

    void runContains2() {
        SharedPreferences prefs = Tools.getSharedPreferences2();
        if (!prefs.contains("float-off")) {
            detectRemixOs();
        } else if (prefs.getBoolean("float-off", false)) {
            disableFloat("pref");
        }
    }

    static class ToolsHelperTask_2 implements Runnable {

        final ToolsHelper10 r0Var2;

        ToolsHelperTask_2(ToolsHelper10 floatCheck) {
            this.r0Var2 = floatCheck;
        }

        @Override
        public void run() {
            this.r0Var2.runContains2();
        }
    }

}

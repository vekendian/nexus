package org.vekendian.nexus.system.process;


import java.io.File;
import java.io.IOException;
import java.util.Map;

import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.util.ToolsHelper6;


/** Minimal copy of {@code java.lang.ProcessBuilder} that spawns processes through GG's own native fork/exec. */
public final class ProcessBuilder {

    private static volatile boolean nativeLibrariesLoaded = false;

    private String[] command;

    private File directory;

    private Map environment;

    public ProcessBuilder(String... command) {
        this.command = command;
    }

    /** {@code Runtime.exec(cmdarray, envp, dir)} replacement; loads GG's native libraries on first use. */
    public static Process getRethrow(String[] cmdarray, String[] envp, File dir) {
        if (!nativeLibrariesLoaded) {
            nativeLibrariesLoaded = true;
            ToolsHelper6.runAbsolutePath();
        }
        try {
            return new ProcessBuilder(cmdarray).getIndexOf(envp).getProcessBuilder(dir).getCheckExec();
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public static native boolean loaded();

    public ProcessBuilder getProcessBuilder(File directory) {
        this.directory = directory;
        return this;
    }

    /** Replaces the environment with the {@code NAME=value} strings of {@code envp}; null keeps the inherited one. */
    ProcessBuilder getIndexOf(String[] envp) {
        if (envp == null) {
            return this;
        }
        environment = ProcessEnvironment.getMap(envp.length);
        for (String envString : envp) {
            if (envString.indexOf(0) != -1) {
                envString = envString.replaceFirst("\u0000.*", "");
            }
            int equalsIndex = envString.indexOf('=', 0);
            if (equalsIndex != -1) {
                environment.put(envString.substring(0, equalsIndex), envString.substring(equalsIndex + 1));
            }
        }
        return this;
    }

    public Process getCheckExec() throws IOException {
        String[] cmdarray = command.clone();
        for (String arg : cmdarray) {
            arg.getClass(); // null check
        }
        String program = cmdarray[0];
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            securityManager.checkExec(program);
        }
        String dir = directory == null ? null : directory.toString();
        for (int i = 1; i < cmdarray.length; i++) {
            if (cmdarray[i].indexOf(0) >= 0) {
                throw new IOException("invalid null character in command");
            }
        }
        try {
            try {
                // Keeps the original IOException handler reachable for javac (see GgNoop).
                if (GgNoop.never) {
                    throw new IOException();
                }
                return GgNoopHelper.getArraycopy(cmdarray, environment, dir, false);
            } catch (IOException | IllegalArgumentException e) {
                Throwable cause = e;
                String exceptionInfo = ": " + cause.getMessage();
                if ((cause instanceof IOException) && securityManager != null) {
                    try {
                        securityManager.checkRead(program);
                    } catch (SecurityException securityException) {
                        cause = securityException;
                        exceptionInfo = "";
                    }
                }
                StringBuilder message = new StringBuilder();
                message.append("Cannot run program \"");
                message.append(program);
                message.append('\"');
                message.append(dir != null ? " (in directory \"" + dir + "\")" : "");
                message.append(exceptionInfo);
                throw new IOException(message.toString(), cause);
            }
        } catch (Throwable e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }
}

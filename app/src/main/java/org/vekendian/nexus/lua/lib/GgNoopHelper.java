package org.vekendian.nexus.lua.lib;

import android.system.Os;


import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.vekendian.nexus.core.GgNoop;


public abstract class GgNoopHelper {

    /** Cached private int field of {@link FileDescriptor} ("descriptor" on Android, "fd" on the JVM). */
    private static volatile Field descriptorField;

    public static String getAbsolutePath(File file) {
        try {
            return file.getCanonicalPath();
        } catch (IOException ignored) {
            return file.getAbsolutePath();
        }
    }

    /** Checks the real path behind an opened descriptor (via /proc/self/fd) against the guard. */
    public static boolean isFileDescriptor(FileDescriptor fileDescriptor, CallbackE fileGuard, boolean forReading) {
        if (fileGuard == null) {
            return true;
        }
        String path = getG(fileDescriptor);
        if (path == null) {
            return false;
        }
        return !fileGuard.isM(path, forReading);
    }

    static int getDeclaredField(FileDescriptor fileDescriptor) throws NoSuchFieldException {
        Field field = descriptorField;
        if (field == null) {
            try {
                field = FileDescriptor.class.getDeclaredField("descriptor");
            } catch (NoSuchFieldException ignored) {
                field = FileDescriptor.class.getDeclaredField("fd");
            }
            field.setAccessible(true);
            descriptorField = field;
        }
        try {
            return field.getInt(fileDescriptor);
        } catch (IllegalAccessException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public static String getStartsWith(String path) {
        if (!path.startsWith("/data/data/")) {
            return path;
        }
        return "/data/user/0/" + path.substring(11);
    }

    /**
     * Opens a file for reading if the guard allows both its canonical path and the opened descriptor;
     * returns null when denied. IOExceptions are rethrown unchecked.
     */
    public static FileInputStream getRethrow(File file, CallbackE fileGuard) {
        try {
            if (fileGuard == null) {
                return new FileInputStream(file);
            }
            String canonicalPath = getAbsolutePath(file);
            if (fileGuard.isM(canonicalPath, true)) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(new File(canonicalPath));
            if (isFileDescriptor(fileInputStream.getFD(), fileGuard, true)) {
                return fileInputStream;
            }
            try {
                fileInputStream.close();
            } catch (IOException ignored) {
            }
            return null;
        } catch (IOException e) {
            throw GgNoop.<RuntimeException>rethrow(e);
        }
    }

    public static RandomAccessFile applyLength(File file, CallbackE fileGuard) throws IOException {
        if (fileGuard == null) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.setLength(0L);
            return randomAccessFile;
        }
        String canonicalPath = getAbsolutePath(file);
        if (fileGuard.isM(canonicalPath, false)) {
            return null;
        }
        RandomAccessFile guardedFile = new RandomAccessFile(new File(canonicalPath), "rw");
        if (isFileDescriptor(guardedFile.getFD(), fileGuard, false)) {
            guardedFile.setLength(0L);
            return guardedFile;
        }
        try {
            guardedFile.close();
        } catch (IOException ignored) {
        }
        return null;
    }

    /** Resolves the path an opened descriptor points to, or null. */
    public static String getG(FileDescriptor fileDescriptor) {
        try {
            return readSymbolicLink("/proc/self/fd/" + getDeclaredField(fileDescriptor));
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static String readSymbolicLink(String linkPath) {
        try {
            try {
                return Files.readSymbolicLink(Paths.get(linkPath)).toString();
            } catch (Throwable nioUnavailable) {
                return Os.readlink(linkPath);
            }
        } catch (Throwable ignored) {
            return null;
        }
    }
}

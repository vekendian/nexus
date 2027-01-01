package org.vekendian.nexus.system.process;


import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.concurrent.Executor;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.util.Arrays;

import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.WriteHelper;


final class UNIXProcess extends Process {

    private static final Executor EXECUTOR = (Executor) getDoPrivileged(new UNIXProcessNewCached());

    private int intValue;

    private boolean flag;

    private OutputStream outputStream2;

    private InputStream inputStream3;

    private InputStream inputStream4;
    final int pid;

    static {
        initIDs();
    }

    UNIXProcess(byte[] prog, byte[] argBlock, int argc, byte[] envBlock, int envc, byte[] dir, int[] fds, boolean redirectErrorStream) throws IOException {
        this.pid = forkAndExec(prog, argBlock, argc, envBlock, envc, dir, fds, redirectErrorStream);try {

        try {            if (GgNoop.never) {
                        throw new PrivilegedActionException(null);
                    }

            getDoPrivileged2(new Inner2(this, fds));
        } catch (PrivilegedActionException e) {
            throw ((IOException) e.getException());
        };
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    private static native void destroyProcess(int i);

    public static Object getDoPrivileged(PrivilegedAction action) {
        return AccessController.doPrivileged(action);
    }

    public static Object getDoPrivileged2(PrivilegedExceptionAction action) {try {

        return AccessController.doPrivileged(action);
} catch (Throwable e) {
    throw GgNoop.<RuntimeException>rethrow(e);
}
    }

    private native int forkAndExec(byte[] bArr, byte[] bArr2, int i, byte[] bArr3, int i2, byte[] bArr4, int[] iArr, boolean z);

    static FileInputStream getDeclaredField(int fd) {
        Field fdOwnerField;
        FileInputStream fileInputStream = new FileInputStream(getDeclaredField3(fd));
        try {
            try {
                fdOwnerField = FileInputStream.class.getDeclaredField("isFdOwner");
            } catch (NoSuchFieldException unused) {
                fdOwnerField = FileInputStream.class.getDeclaredField("shouldClose");
            }
            fdOwnerField.setAccessible(true);
            fdOwnerField.set(fileInputStream, Boolean.TRUE);
        } catch (Throwable e) {
            WriteHelper.getG("Failed set isFdOwner", e);
        }
        return fileInputStream;
    }

    static FileOutputStream getDeclaredField2(int fd) {
        Field fdOwnerField;
        FileOutputStream fileOutputStream = new FileOutputStream(getDeclaredField3(fd));
        try {
            try {
                fdOwnerField = FileOutputStream.class.getDeclaredField("isFdOwner");
            } catch (NoSuchFieldException unused) {
                fdOwnerField = FileOutputStream.class.getDeclaredField("shouldClose");
            }
            fdOwnerField.setAccessible(true);
            fdOwnerField.set(fileOutputStream, Boolean.TRUE);
        } catch (Throwable e) {
            WriteHelper.getG("Failed set isFdOwner", e);
        }
        return fileOutputStream;
    }

    private static native void initIDs();

    static FileDescriptor getDeclaredField3(int fd) {
        FileDescriptor fileDescriptor = new FileDescriptor();
        try {
            Field descriptorField = FileDescriptor.class.getDeclaredField("descriptor");
            descriptorField.setAccessible(true);
            descriptorField.set(fileDescriptor, Integer.valueOf(fd));
            return fileDescriptor;
        } catch (Throwable e) {
            throw new RuntimeException("Failed set fd", e);
        }
    }

    native int waitForProcessExit(int i);

    @Override
    public void destroy() {
        synchronized (this) {
            try {
                if (!this.flag) {
                    destroyProcess(this.pid);
                }
            } catch (Throwable e) {
                throw e;
            }
        }
        try {
            this.outputStream2.close();
        } catch (IOException unused) {
        }
        try {
            this.inputStream3.close();
        } catch (IOException e) {
        }
        try {
            this.inputStream4.close();
        } catch (IOException e) {
        }
    }

    @Override
    public synchronized int exitValue() {
        try {
            if (!this.flag) {
                throw new IllegalThreadStateException("process hasn't exited");
            }
        } catch (Throwable e) {
            throw e;
        }
        return this.intValue;
    }

    @Override
    public InputStream getErrorStream() {
        return this.inputStream4;
    }

    @Override
    public InputStream getInputStream() {
        return this.inputStream3;
    }

    @Override
    public OutputStream getOutputStream() {
        return this.outputStream2;
    }

    void handleExecute(int[] fds) {
        this.outputStream2 = fds[0] == -1 ? UNIXProcessOutputStream.UNI_XPROCESS_OUTPUT_STREAM : new OutputStream2(fds[0]);
        this.inputStream3 = fds[1] == -1 ? UNIXProcessInputStream.UNI_XPROCESS_INPUT_STREAM : new InputStream2(fds[1]);
        this.inputStream4 = fds[2] == -1 ? UNIXProcessInputStream.UNI_XPROCESS_INPUT_STREAM : new InputStream2(fds[2]);
        EXECUTOR.execute(new Task(this));
    }

    void handleNotifyAll(int exitCode) {
        synchronized (this) {
            try {
                this.intValue = exitCode;
                this.flag = true;
                notifyAll();
            } catch (Throwable e) {
                throw e;
            }
        }
        InputStream stdout = this.inputStream3;
        if (stdout instanceof InputStream2) {
            ((InputStream2) stdout).runB();
        }
        InputStream stderr = this.inputStream4;
        if (stderr instanceof InputStream2) {
            ((InputStream2) stderr).runB();
        }
        OutputStream stdin = this.outputStream2;
        if (stdin instanceof OutputStream2) {
            ((OutputStream2) stdin).runA();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Process[pid=");
        sb.append(this.pid);
        if (this.flag) {
            sb.append(", hasExited=true, exitcode=");
            sb.append(this.intValue);
            sb.append(']');
        } else {
            sb.append(", hasExited=false]");
        }
        return sb.toString();
    }

    @Override
    public synchronized int waitFor() {
        while (!this.flag) {
            try {
                wait();
            } catch (Throwable e) {try {

                throw e;
} catch (Throwable e2) {
    throw GgNoop.<RuntimeException>rethrow(e2);
}
            }
        }
        return this.intValue;
    }

    static class Inner2 implements PrivilegedExceptionAction {

        final int[] intArray;

        final UNIXProcess uNIXProcess2;

        Inner2(UNIXProcess process, int[] fds) {
            this.uNIXProcess2 = process;
            this.intArray = fds;
        }

        @Override
        public Void run() {
            this.uNIXProcess2.handleExecute(this.intArray);
            return null;
        }
    }

    static class InputStream2 extends BufferedInputStream {
        InputStream2(int fd) {
            super(UNIXProcess.getDeclaredField(fd));
        }

        private static byte[] getCopyOf(InputStream inputStream) throws IOException {
            byte[] data = null;
            if (inputStream == null) {
                return null;
            }
            int offset = 0;
            while (true) {
                int available = inputStream.available();
                if (available <= 0) {
                    break;
                }
                data = data == null ? new byte[available] : Arrays.copyOf(data, offset + available);
                offset += inputStream.read(data, offset, available);
            }
            return (data == null || offset == data.length) ? data : Arrays.copyOf(data, offset);
        }

        synchronized void runB() {
            try {
                InputStream inputStream = this.in;
                if (inputStream != null) {
                    byte[] remaining = getCopyOf(inputStream);
                    inputStream.close();
                    this.in = remaining == null ? UNIXProcessInputStream.UNI_XPROCESS_INPUT_STREAM : new ByteArrayInputStream(remaining);
                    if (this.buf == null) {
                        this.in = null;
                    }
                }
            } catch (IOException unused) {
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    static class OutputStream2 extends BufferedOutputStream {
        OutputStream2(int fd) {
            super(UNIXProcess.getDeclaredField2(fd));
        }

        synchronized void runA() {
            try {
                OutputStream outputStream = this.out;
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (IOException unused) {
                    }
                    this.out = UNIXProcessOutputStream.UNI_XPROCESS_OUTPUT_STREAM;
                }
            } catch (Throwable e) {
                throw e;
            }
        }
    }

    static class Task implements Runnable {

        final UNIXProcess uNIXProcess2;

        Task(UNIXProcess process) {
            this.uNIXProcess2 = process;
        }

        @Override
        public void run() {
            UNIXProcess process = this.uNIXProcess2;
            this.uNIXProcess2.handleNotifyAll(process.waitForProcessExit(process.pid));
        }
    }

}

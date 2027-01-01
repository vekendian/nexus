package org.vekendian.nexus.config;

import android.content.Context;
import android.os.Handler;
import android.widget.Toast;


import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import android.os.Message;
import android.view.View;

import org.vekendian.nexus.concurrent.DaemonThread;
import org.vekendian.nexus.core.GgNoop;
import org.vekendian.nexus.core.LooperHelper;
import org.vekendian.nexus.core.WriteHelper;
import org.vekendian.nexus.util.Tools;


/** Toast helper: shows toasts with hardened callbacks, auto-cancels them and keeps a keep-alive toast thread. */
public abstract class ToastHelper {

    static volatile Toast keepAliveToast;

    private static volatile WeakReference lastToastRef;

    private static volatile WeakReference lastCancelTaskRef;

    private static Context wrappedBaseContext;

    private static Context wrappedContext;

    static final Object KEEP_ALIVE_LOCK = new Object();

    private static final Object LAST_TOAST_LOCK = new Object();

    static {
        new DaemonThread(new ToastThreadTask(), "toastThread").start();
        wrappedBaseContext = null;
        wrappedContext = null;
    }

    static void cancelToastAsync(Toast toast) {
        if (toast != null) {
            LooperHelper.handleRunnable3(new ToastCancelTask(toast));
        }
    }

    /** Wraps the toast's internal show/hide callbacks and handler so their crashes are caught. */
    static Toast hardenToast(Toast toast) {
        try {
            Field tnField = Toast.class.getDeclaredField("mTN");
            tnField.setAccessible(true);
            Object tn = tnField.get(toast);
            for (Field field : tn.getClass().getDeclaredFields()) {
                String name = field.getName();
                if (name.equals("mShow") || name.equals("mHide")) {
                    field.setAccessible(true);
                    Object callback = field.get(tn);
                    if (callback instanceof Runnable) {
                        field.set(tn, ToolsTask8_2.getRunnable((Runnable) callback));
                    }
                } else if (name.equals("mHandler")) {
                    field.setAccessible(true);
                    Object handler = field.get(tn);
                    if (handler instanceof Handler) {
                        field.set(tn, ToolsLooperHandler_2.getHandler2((Handler) handler));
                    }
                }
            }
        } catch (Throwable e) {
            WriteHelper.getThrowable(e);
        }
        return toast;
    }

    /** Application context; in a virtual space it is wrapped so it reports the host package name. */
    public static Context getToastContext() {
        Context baseContext = Tools.getContext2();
        if (!Config.vSpaceReal || Config.isVmosHost) {
            return baseContext;
        }
        Context cachedBase = wrappedBaseContext;
        if (cachedBase == null || cachedBase != baseContext) {
            wrappedContext = Config.wrapForHostPackage(baseContext);
            wrappedBaseContext = baseContext;
        }
        return wrappedContext;
    }

    public static void ensureInitialized() {
    }

    /** Shows a toast, cancels the previously shown one and schedules this one to be cancelled after 3 s. */
    public static void showToast(Toast toast) {
        Toast previousToast;
        Runnable previousCancelTask;
        Toast pendingToast;
        synchronized (LAST_TOAST_LOCK) {
            WeakReference toastRef = lastToastRef;
            previousToast = toastRef == null ? null : (Toast) toastRef.get();
            lastToastRef = null;
            WeakReference cancelTaskRef = lastCancelTaskRef;
            previousCancelTask = cancelTaskRef == null ? null : (Runnable) cancelTaskRef.get();
            lastCancelTaskRef = null;
        }
        hardenToast(toast).show();
        ToastTimeoutTask cancelTask = new ToastTimeoutTask(toast);
        synchronized (LAST_TOAST_LOCK) {
            lastToastRef = new WeakReference(toast);
            lastCancelTaskRef = new WeakReference(cancelTask);
        }
        synchronized (KEEP_ALIVE_LOCK) {
            pendingToast = keepAliveToast;
            keepAliveToast = null;
        }
        cancelToastAsync(pendingToast);
        cancelToastAsync(previousToast);
        Handler handler = LooperHelper.getHandler4();
        if (previousCancelTask != null) {
            handler.removeCallbacks(previousCancelTask);
        }
        handler.postDelayed(cancelTask, 3000L);
    }

    /** UI-thread task cancelling a toast. */
    static class ToastCancelTask implements Runnable {

        final Toast toast2;

        ToastCancelTask(Toast toast) {
            this.toast2 = toast;
        }

        @Override
        public void run() {
            try {
                this.toast2.cancel();
            } catch (Throwable e) {
                WriteHelper.getS("Toast cancel", e);
            }
        }
    }

    /** Delayed task cancelling a shown toast. */
    static class ToastTimeoutTask implements Runnable {

        final Toast toast2;

        ToastTimeoutTask(Toast toast) {
            this.toast2 = toast;
        }

        @Override
        public void run() {
            ToastHelper.cancelToastAsync(this.toast2);
        }
    }

    public static class ToolsLooperHandler_2 extends Handler {

        final Handler handler2;

        public ToolsLooperHandler_2(Handler handler) {
            super(handler.getLooper());
            this.handler2 = handler;
        }

        public static Handler getHandler2(Handler handler) {
            return !(handler instanceof ToolsLooperHandler_2) ? new ToolsLooperHandler_2(handler) : handler;
        }

        @Override
        public void handleMessage(Message msg) {
            try {
                this.handler2.handleMessage(msg);
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
    }

    public static class ToolsTask8_2 implements Runnable {

        final Runnable runnable2;

        public ToolsTask8_2(Runnable runnable) {
            this.runnable2 = runnable;
        }

        public static Runnable getRunnable(Runnable runnable) {
            return !(runnable instanceof ToolsTask8_2) ? new ToolsTask8_2(runnable) : runnable;
        }

        @Override
        public void run() {
            try {
                this.runnable2.run();
            } catch (Throwable e) {
                WriteHelper.getThrowable(e);
            }
        }
    }

    /** Body of "toastThread": periodically cancels the keep-alive toast and re-shows it when prevent-unload level 3 is on. */
    static class ToastThreadTask implements Runnable {
        ToastThreadTask() {
        }

        @Override
        public void run() {
            try {
                Thread.sleep(3000L);
            } catch (Throwable e) {
                WriteHelper.getL("toastThread", e);
            }
            while (!Thread.currentThread().isInterrupted()) {
                Toast toast;
                synchronized (ToastHelper.KEEP_ALIVE_LOCK) {
                    toast = ToastHelper.keepAliveToast;
                    ToastHelper.keepAliveToast = null;
                }
                // Prevent-unload level 3 (uiFlags bit 8192): keep an invisible toast on screen.
                if ((Config.intValue2 & 8192) != 0) {
                    LooperHelper.handleRunnable3(new ShowKeepAliveToastTask(this));
                }
                ToastHelper.cancelToastAsync(toast);
                try {
                    Thread.sleep(1500L);
                } catch (Throwable e) {
                    throw GgNoop.<RuntimeException>rethrow(e);
                }
            }
        }

        /** UI-thread task showing an invisible keep-alive toast. */
        static class ShowKeepAliveToastTask implements Runnable {

            final ToastThreadTask p2_a2;

            ShowKeepAliveToastTask(ToastThreadTask toastThreadTask) {
                this.p2_a2 = toastThreadTask;
            }

            @Override
            public void run() {
                try {
                    Toast toast = Toast.makeText(ToastHelper.getToastContext(), " ", 1);
                    View view = toast.getView();
                    view.setBackgroundColor(0);
                    toast.setView(view);
                    ToastHelper.hardenToast(toast).show();
                    synchronized (ToastHelper.KEEP_ALIVE_LOCK) {
                        ToastHelper.keepAliveToast = toast;
                    }
                } catch (Throwable e) {
                    WriteHelper.getS("Toast show", e);
                }
            }
        }

    }

}

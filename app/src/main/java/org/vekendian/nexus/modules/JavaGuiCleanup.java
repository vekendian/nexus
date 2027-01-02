package org.vekendian.nexus.modules;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Removes the Java views and dialogs a finished script or module created
 * through luajava, so they cannot outlive the Lua that made them.
 *
 * <p>Tracking lives at the two creation sites, both in smali this project
 * patches: {@code JavaMethod.invokeMethod} records every
 * {@code addView(receiver, view)} into {@code Script.s2} as
 * {@code Object[]{receiver, view, owner}}, and {@code f.t} records every
 * dialog it shows into {@code Script.s1}. Both fields are public static: the
 * tracking site is in {@code luaj.lib.jse}, a different package, so a
 * package-private field raises {@code IllegalAccessError} on the very first
 * write and the entry is silently lost. That was the first version's bug.
 *
 * <p>The owner is the calling thread, except on the main thread -- where
 * luajava callbacks run -- where it is the script currently executing,
 * registered by {@link #begin(Object)} from {@code Script.nexusInstall}.
 * {@code MainService.b} is only a fallback: agent runs do not populate it,
 * so relying on it would tag main-thread views with the thread that never
 * dies and they would stick forever.
 *
 * <p>Cleanup is scoped by that owner: a script ending removes entries owned
 * by it or by its thread, plus a sweep of entries owned by dead threads and
 * by other (stale) scripts. Module threads never pass through
 * {@code ScriptThread}'s exit path, so {@code LuaModuleLoader} registers its
 * thread with {@link #begin(Object)} and calls
 * {@link #cleanupForThread(Thread)} from its own thread's end as well.
 *
 * <p>Removal is posted to the main thread: {@code ViewGroup.removeView}
 * requires it, and the script thread is usually already dying. Each entry is
 * removed in its own try/catch -- one unattached view must not strand the
 * rest, which is how the old smali loop behaved (a ViewGroup receiver hit
 * {@code WindowManager.removeView}, threw, and the outer catch aborted the
 * whole sweep).
 *
 * <p>The tracked dialogs in {@code s1} are dismissed rather than merely
 * dropped; that is only safe because {@code f$k.onDismiss} is hardened
 * against corrupted listener lists, so a dismiss cannot crash the main looper
 * asynchronously the way it once could.
 *
 * <p>Everything is reflective (the host is compiled without GG's classes)
 * and everything is swallowed: cleanup runs inside script teardown, and a
 * failure here must never abort it.
 */
public final class JavaGuiCleanup {

    private JavaGuiCleanup() {
    }

    /** The script (or module thread) whose Lua is running right now. */
    private static volatile Object activeOwner;

    /**
     * Module classloaders imported while a script ran, as
     * {@code Object[]{ClassLoader, null, owner}}. Java code inside a module
     * adds its windows itself ({@code WindowManager.addView} called from Java,
     * not through luajava), so the tracking site in
     * {@code JavaMethod.invokeMethod} never sees them. At teardown the windows
     * whose view class came from one of these loaders are removed instead:
     * that catches a module-owned GUI without needing the module to cooperate.
     */
    private static final ArrayList<Object[]> moduleLoaders = new ArrayList<Object[]>();

    /**
     * Registers the owner for luajava views created from main-thread
     * callbacks while {@code owner} runs. Called from {@code nexusInstall}
     * for scripts and from {@code LuaModuleLoader} for module threads;
     * cleared by the matching cleanup.
     */
    public static void begin(Object owner) {
        activeOwner = owner;
    }

    /**
     * The owner tag for a view being added right now, called from the
     * luajava tracking site: the calling thread off the main thread, or the
     * active script on it (luajava callbacks run on the main thread, and
     * {@code MainService.b} is package-private to {@code android.ext}, which
     * is why this read lives here and not in the tracking smali).
     */
    public static Object currentOwner() {
        Thread thread = Thread.currentThread();
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return thread;
        }
        Object active = activeOwner;
        if (active != null) {
            return active;
        }
        try {
            Class<?> service = Class.forName("org.vekendian.nexus.service.MainService");
            Object current = field(service, "script2");
            return current != null ? current : thread;
        } catch (Throwable t) {
            return thread;
        }
    }

    /**
     * Records a module classloader imported by the running script, so windows
     * created inside that module are removed when the script ends. Called by
     * {@code LuaModules.loader} on the thread that imported the module: the
     * owner is that thread (or the active script when the import came from a
     * main-thread callback), exactly like a luajava {@code addView}.
     */
    public static void registerModuleLoader(ClassLoader loader) {
        if (loader == null) {
            return;
        }
        Object owner = currentOwner();
        synchronized (JavaGuiCleanup.class) {
            for (int i = 0; i < moduleLoaders.size(); i++) {
                Object[] entry = moduleLoaders.get(i);
                if (entry[0] == loader && entry[2] == owner) {
                    return;
                }
            }
            moduleLoaders.add(new Object[]{loader, null, owner});
        }
    }

    /** Teardown for a module thread, which has no Script of its own. */
    public static void cleanupForThread(Thread thread) {
        cleanup(null, thread);
    }

    /** Teardown for a script: its own views and its thread's views. */
    public static void cleanupForScript(Object script, Thread thread) {
        cleanup(script, thread);
    }

    private static void cleanup(Object script, Thread thread) {
        try {
            Class<?> s = Class.forName("org.vekendian.nexus.script.Script");
            final ArrayList<Object[]> views = new ArrayList<Object[]>();
            final ArrayList<Object> dialogs = new ArrayList<Object>();
            final ArrayList<ClassLoader> loaders = new ArrayList<ClassLoader>();
            // The tracking sites lock on Script.class; hold the same monitor
            // while partitioning so no addView can slip between read and
            // write-back and vanish from both lists.
            synchronized (s) {
                Object raw2 = field(s, "s2");
                if (raw2 instanceof ArrayList) {
                    ArrayList<?> src = (ArrayList<?>) raw2;
                    ArrayList<Object> keep = new ArrayList<Object>(src.size());
                    for (Object entry : src) {
                        Object[] pair = entry instanceof Object[] ? (Object[]) entry : null;
                        if (pair != null && pair.length >= 2 && ownedBy(pair, script, thread)) {
                            views.add(pair);
                        } else if (pair != null && pair.length < 3) {
                            // A legacy two-slot entry predates owner tags:
                            // it belongs to no living owner we can name, so
                            // treat it as garbage and remove it now.
                            views.add(pair);
                        } else {
                            keep.add(entry);
                        }
                    }
                    setField(s, "s2", keep);
                }
                Object raw1 = field(s, "s1");
                if (raw1 instanceof ArrayList) {
                    ArrayList<?> src = (ArrayList<?>) raw1;
                    ArrayList<Object> keep = new ArrayList<Object>(src.size());
                    for (Object entry : src) {
                        if (entry instanceof Object[] && ((Object[]) entry).length >= 2) {
                            Object[] pair = (Object[]) entry;
                            if (ownedBy(pair, script, thread)) {
                                dialogs.add(pair[0]);
                            } else {
                                keep.add(entry);
                            }
                        } else {
                            // Untagged dialog recorded by the legacy smali hook:
                            // no owner information, so dismiss it as before.
                            dialogs.add(entry);
                        }
                    }
                    setField(s, "s1", keep);
                }
            }
            // Module loaders are keyed by the same owner as the tracked
            // views. Partition under our own monitor; unlike Script.s2 no
            // other code writes this list.
            synchronized (JavaGuiCleanup.class) {
                for (int i = moduleLoaders.size() - 1; i >= 0; i--) {
                    Object[] entry = moduleLoaders.get(i);
                    if (ownedBy(entry, script, thread)) {
                        loaders.add((ClassLoader) entry[0]);
                        moduleLoaders.remove(i);
                    }
                }
            }
            Object active = activeOwner;
            if (active == script || active == thread) {
                activeOwner = null;
            }
            if (views.isEmpty() && dialogs.isEmpty() && loaders.isEmpty()) {
                return;
            }
            Runnable remove = new Runnable() {
                public void run() {
                    for (Object dialog : dialogs) {
                        try {
                            if (dialog instanceof Dialog) {
                                ((Dialog) dialog).dismiss();
                            }
                        } catch (Throwable ignored) {
                            // One bad dialog must not strand the views.
                        }
                    }
                    for (Object[] pair : views) {
                        removeView(pair[0], pair[1]);
                    }
                    sweepModuleWindows(loaders);
                    for (ClassLoader loader : loaders) {
                        try {
                            org.vekendian.nexus.lua.JavaBridge.unregisterDex(loader);
                        } catch (Throwable ignored) {
                        }
                    }
                }
            };
            if (Looper.myLooper() == Looper.getMainLooper()) {
                remove.run();
            } else {
                new Handler(Looper.getMainLooper()).post(remove);
            }
        } catch (Throwable ignored) {
            // Cleanup is best-effort by contract: teardown continues either way.
        }
    }

    /** One entry's owner against the script and thread being torn down. */
    private static boolean ownedBy(Object[] pair, Object script, Thread thread) {
        Object owner = pair.length >= 3 ? pair[2] : null;
        if (owner == null || owner == script || owner == thread) {
            return true;
        }
        if (owner instanceof Thread) {
            Thread t = (Thread) owner;
            if (!t.isAlive()) {
                return true;
            }
            // A main-thread owner with no script identity can only come from
            // a callback that ran while nothing was active; nothing will ever
            // claim it, so remove it now. Cleanup never runs on the main
            // looper, so this cannot match the thread doing the sweep.
            return t == Looper.getMainLooper().getThread();
        }
        // A Script: stale unless it is the one running right now.
        return owner != activeOwner;
    }

    private static void removeView(Object receiver, Object view) {
        try {
            if (!(view instanceof View)) {
                return;
            }
            View v = (View) view;
            if (receiver instanceof WindowManager) {
                ((WindowManager) receiver).removeView(v);
            } else if (receiver instanceof ViewGroup) {
                ((ViewGroup) receiver).removeView(v);
            }
            // Any other receiver type cannot remove a child; nothing to do.
        } catch (Throwable ignored) {
            // Unattached already, wrong window, detached parent: per-entry
            // failures are expected and must not stop the sweep.
        }
    }

    /** Teardown methods a module object is asked for, most specific first. */
    private static final String[] TEARDOWN = {
            "hide", "dismiss", "close", "shutdown", "stop", "dispose", "destroy", "release", "exit",
    };

    /**
     * Ends the top-level windows whose view tree contains a class from one of
     * {@code loaders}. Runs on the main thread (the caller posts there),
     * because {@code WindowManager.removeViewImmediate} checks the thread.
     *
     * <p>{@code WindowManagerGlobal.mViews} is the only list that sees a
     * window regardless of which {@code WindowManager} instance added it, and
     * a module reaches the window manager itself.
     *
     * <p>A window is not removed behind the module's back first. The module's
     * handlers keep running after the Lua that started them is gone (Eclipse's
     * config watcher, for example), and a later
     * {@code WindowManager.updateViewLayout} on a force-detached view throws
     * {@code IllegalArgumentException} on the main looper -- a process crash.
     * So the enclosing module object is asked to hide/close the window, which
     * lets it cancel its callbacks and clear its own flags; only windows left
     * attached after that are removed directly, one main-loop turn later so a
     * teardown that posts its own removal gets to run first.
     *
     * <p>The candidates are the window's own module-class views and the
     * objects their synthetic {@code this$0} fields point at, and only when
     * those classes come from a module loader. A module that exposes no such
     * method still loses its window -- at the cost of a possible stale-view
     * exception in the module, which is why the graceful path comes first.
     */
    private static void sweepModuleWindows(List<ClassLoader> loaders) {
        if (loaders.isEmpty()) {
            return;
        }
        try {
            Context context = application();
            if (context == null) {
                return;
            }
            final WindowManager wm =
                    (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
            if (wm == null) {
                return;
            }
            final List<View> windows = moduleWindows(loaders);
            if (windows.isEmpty()) {
                return;
            }
            List<Object> owners = new ArrayList<Object>();
            for (View window : windows) {
                collectModuleObjects(window, loaders, 0, owners);
            }
            for (Object owner : owners) {
                teardown(owner);
            }
            // Let a teardown that posts its removal run before we decide what
            // is still attached.
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                public void run() {
                    for (View window : windows) {
                        if (!attached(window)) {
                            continue;
                        }
                        try {
                            wm.removeViewImmediate(window);
                        } catch (Throwable ignored) {
                            // Already detached, or another owner won the race.
                        }
                    }
                }
            });
        } catch (Throwable ignored) {
            // Best-effort, like every other step here.
        }
    }

    /**
     * Adds the module objects around {@code view}: the view itself and every
     * enclosing instance its synthetic {@code this$N} fields expose. Only
     * module-loader classes qualify, so a plain Android view or the app's own
     * Activity can never be a teardown target.
     */
    private static void collectModuleObjects(View view, List<ClassLoader> loaders,
                                             int depth, List<Object> out) {
        if (view == null || depth > 64) {
            return;
        }
        if (isModuleClass(view.getClass(), loaders)) {
            addIdentity(out, view);
            for (Class<?> type = view.getClass(); type != null; type = type.getSuperclass()) {
                Field[] fields;
                try {
                    fields = type.getDeclaredFields();
                } catch (Throwable ignored) {
                    continue;
                }
                for (Field field : fields) {
                    String name = field.getName();
                    if (!field.isSynthetic() && !name.startsWith("this$")) {
                        continue;
                    }
                    try {
                        field.setAccessible(true);
                        Object outer = field.get(view);
                        if (outer != null && isModuleClass(outer.getClass(), loaders)) {
                            addIdentity(out, outer);
                        }
                    } catch (Throwable ignored) {
                        // Inaccessible outer field: skip that candidate.
                    }
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                collectModuleObjects(group.getChildAt(i), loaders, depth + 1, out);
            }
        }
    }

    /** Identity-based add: the same outer object may be reached twice. */
    private static void addIdentity(List<Object> list, Object value) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == value) {
                return;
            }
        }
        list.add(value);
    }

    private static boolean isModuleClass(Class<?> type, List<ClassLoader> loaders) {
        ClassLoader cl = type.getClassLoader();
        for (int i = 0; i < loaders.size(); i++) {
            if (cl == loaders.get(i)) {
                return true;
            }
        }
        return false;
    }

    /** Invokes the first no-arg teardown method the object has. */
    private static boolean teardown(Object target) {
        for (String name : TEARDOWN) {
            Method method;
            try {
                method = target.getClass().getMethod(name);
            } catch (NoSuchMethodException ignored) {
                try {
                    method = target.getClass().getDeclaredMethod(name);
                } catch (NoSuchMethodException missing) {
                    continue;
                }
            }
            try {
                if (method.getParameterTypes().length != 0) {
                    continue;
                }
                method.setAccessible(true);
                method.invoke(target);
                return true;
            } catch (Throwable ignored) {
                return false;
            }
        }
        return false;
    }

    private static boolean attached(View view) {
        try {
            return view.isAttachedToWindow();
        } catch (Throwable ignored) {
            return view.getWindowToken() != null;
        }
    }

    /** A snapshot of attached window roots that contain a module view. */
    private static List<View> moduleWindows(List<ClassLoader> loaders) {
        List<View> found = new ArrayList<View>();
        try {
            Class<?> global = Class.forName("android.view.WindowManagerGlobal");
            Object instance = global.getMethod("getInstance").invoke(null);
            Field f = global.getDeclaredField("mViews");
            f.setAccessible(true);
            Object raw = f.get(instance);
            if (!(raw instanceof List)) {
                return found;
            }
            // Copy before removing: removeViewImmediate mutates the list.
            List<?> snapshot = new ArrayList<Object>((List<?>) raw);
            for (Object item : snapshot) {
                if (item instanceof View && fromModule((View) item, loaders, 0)) {
                    found.add((View) item);
                }
            }
        } catch (Throwable ignored) {
            // No global list on this build: nothing to sweep.
        }
        return found;
    }

    /** True when the view, or a child, was created by one of the modules. */
    private static boolean fromModule(View view, List<ClassLoader> loaders, int depth) {
        if (view == null || depth > 64) {
            return false;
        }
        ClassLoader cl = view.getClass().getClassLoader();
        for (int i = 0; i < loaders.size(); i++) {
            if (cl == loaders.get(i)) {
                return true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                if (fromModule(group.getChildAt(i), loaders, depth + 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** The application context, which owns no Activity and outlives scripts. */
    private static Context application() {
        try {
            Object app = Class.forName("android.app.ActivityThread")
                    .getMethod("currentApplication")
                    .invoke(null);
            if (app instanceof Context) {
                return (Context) app;
            }
        } catch (Throwable ignored) {
            // No application (or the reflection is blocked): skip the sweep.
        }
        return null;
    }

    private static Object field(Class<?> cls, String name) {
        try {
            Field f = cls.getDeclaredField(name);
            f.setAccessible(true);
            return f.get(null);
        } catch (Throwable t) {
            return null;
        }
    }

    private static void setField(Class<?> cls, String name, Object value) {
        try {
            Field f = cls.getDeclaredField(name);
            f.setAccessible(true);
            f.set(null, value);
        } catch (Throwable ignored) {
            // Best-effort: a failed write-back leaves the old list, whose
            // already-removed entries are harmless no-ops next cleanup.
        }
    }
}

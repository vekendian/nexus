"""Luajava GUI cleanup: views a script or module adds must not outlive it.

The failure this guards against is a GUI stuck on screen forever. Three
mechanisms conspire to guarantee removal:

* tracking (JavaMethod.smali) records every addView with an OWNER -- the
  calling thread, or the current Script for main-thread callbacks -- under
  the Script.class monitor, failure-proof so tracking can never break the
  script's own call;
* teardown (JavaGuiCleanup) removes only the ending thread's entries (plus
  dead-owner sweep), on the main thread, dispatching removeView per
  receiver type with a per-entry catch;
* both ScriptThread exit (:goto_e) and module-thread exit reach teardown --
  module threads never pass through :goto_e, which is how their views used
  to leak until some unrelated script ended.
"""

from __future__ import annotations

from pathlib import Path

import pytest

from nexus.anchors import PatchError
from nexus.luapatch import (NEXUS_JAVA_CLEANUP,
                            SCRIPT_THREAD_ANCHOR,
                            SCRIPT_THREAD_CATCHALL_ANCHOR,
                            SCRIPT_THREAD_CATCHALL_MARK,
                            transform_script_thread)
from nexus.tree import RES_DIR

ROOT = Path(__file__).resolve().parent.parent
JAVA = RES_DIR / "java/host/org/vekendian/nexus"
JM = RES_DIR / "smali_luajava/luaj/lib/jse/JavaMethod.smali"


def _cleanup() -> str:
    return (JAVA / "modules/JavaGuiCleanup.java").read_text(encoding="utf-8")


def _jm() -> str:
    return JM.read_text(encoding="utf-8")


# --------------------------------------------------------------- tracking ---

def test_the_script_end_helper_only_calls_the_host_cleanup():
    """A dead first step used to swallow the cleanup call.

    The helper once removed GameGuardian's floating UI-button window before
    delegating to the host, reading MainService.l/d with sget-object even
    though both are instance fields. That instruction throws
    IncompatibleClassChangeError inside the helper's try, the catch returns,
    and cleanupForScript never runs -- every script leaked its views."""
    body = NEXUS_JAVA_CLEANUP
    assert ("JavaGuiCleanup;->cleanupForScript(Ljava/lang/Object;Ljava/lang/Thread;)V"
            in body)
    assert "MainService;->l:Landroid/view/WindowManager;" not in body
    assert "MainService;->d:Landroid/view/View;" not in body
    # The comment may name the old instruction; the method body must not.
    assert "\n    sget-object" not in body
    assert "\n    sput-object" not in body


def test_addview_is_tracked_with_an_owner_under_lock():
    src = _jm()
    assert "nexus_jm_track_list" in src
    # Same monitor the cleanup partitions under.
    assert "const-class v3, Landroid/ext/Script;" in src
    assert "monitor-enter v3" in src
    # Three slots now: receiver, view, owner.
    assert "const/4 v5, 0x3" in src
    assert "JavaGuiCleanup;->currentOwner()Ljava/lang/Object;" in src
    assert "Script;->s2:Ljava/util/ArrayList;" in src
    # ArrayList.add is a class method: invoke-interface throws
    # IncompatibleClassChangeError, which the tracking catch then swallows,
    # leaving an initialized-but-empty list (the second failure mode).
    assert "invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z" in src
    assert "invoke-interface {v6, v5}" not in src


def test_tracking_failure_cannot_break_the_addview_call():
    src = _jm()
    at = src.index("monitor-enter v3")
    block = src[at:src.index(":try_start_0", at)]
    assert ".catch Ljava/lang/Throwable;" in block
    assert "nexus_jm_track_failed" in block
    # The catch exits the monitor and falls through to the real invoke.
    assert block.index("monitor-exit v3") < block.index(":nexus_jm_skip_track")


def test_tracking_never_touches_mainservice_b_directly():
    """b is package-private to android.ext; luajava cannot read it (the host
    helper does, reflectively)."""
    src = _jm()
    assert "MainService;->b:Landroid/ext/Script;" not in src


# --------------------------------------------------------------- teardown ---

def test_cleanup_removes_per_receiver_type_on_the_main_thread():
    src = _cleanup()
    assert "instanceof WindowManager" in src
    assert "instanceof ViewGroup" in src
    assert "((WindowManager) receiver).removeView(v)" in src
    assert "((ViewGroup) receiver).removeView(v)" in src
    assert "Looper.getMainLooper()" in src
    assert ".post(remove)" in src


def test_cleanup_is_scoped_and_sweeps_dead_owners():
    src = _cleanup()
    assert "cleanupForScript" in src
    assert "ownedBy" in src
    assert "!t.isAlive()" in src, "dead-owner sweep"
    # Partition under the same Script.class monitor tracking uses.
    assert "synchronized (s)" in src


def test_cleanup_dismisses_tracked_dialogs():
    src = _cleanup()
    assert "((Dialog) dialog).dismiss()" in src
    assert '"s1"' in src


def test_cleanup_never_throws():
    src = _cleanup()
    assert "catch (Throwable ignored)" in src
    assert "catch (Throwable t)" in src or "catch (Throwable ignored)" in src


def test_current_owner_prefers_the_active_script_on_main():
    src = _cleanup()
    assert "currentOwner()" in src
    # Agent runs do not populate MainService.b, so the active script
    # registered by begin() must win; b is only a fallback.
    assert "Object active = activeOwner;" in src
    assert 'field(service, "b")' in src
    assert "Looper.myLooper() != Looper.getMainLooper()" in src


def test_tracked_fields_are_public():
    """The tracking site is in luaj.lib.jse, another package: a
    package-private Script field raises IllegalAccessError on first write."""
    from nexus.luapatch import SCRIPT_FIELD_NEW
    assert ".field public static volatile s1:Ljava/util/ArrayList;" in SCRIPT_FIELD_NEW
    assert ".field public static volatile s2:Ljava/util/ArrayList;" in SCRIPT_FIELD_NEW


# ------------------------------------------------------------- entry points ---

def test_script_thread_passes_script_and_thread_to_cleanup():
    both = SCRIPT_THREAD_ANCHOR + "\n" + SCRIPT_THREAD_CATCHALL_ANCHOR
    patched = transform_script_thread(both)
    sig = "nexusJavaCleanup(Landroid/ext/Script;Ljava/lang/Thread;)V"
    assert sig in patched
    # :goto_e loads the Script into v0; catchall_2 already has it in v1.
    assert "invoke-static {v0, p0}, Landroid/ext/Script;->" + sig in patched
    assert "invoke-static {v1, p0}, Landroid/ext/Script;->" + sig in patched
    # The double-fault exit cleans up too instead of rethrowing past it.
    assert SCRIPT_THREAD_CATCHALL_MARK in patched
    assert patched.count(sig) == 2
    with pytest.raises(PatchError):
        transform_script_thread(patched)


def test_module_thread_cleans_up_its_views_on_exit():
    src = (RES_DIR / "java/dexexec/nexus/LuaModuleLoader.java").read_text(
        encoding="utf-8")
    assert "cleanupViews()" in src
    assert "beginViews()" in src
    assert "finally" in src
    assert "org.vekendian.nexus.modules.JavaGuiCleanup" in src
    assert '"cleanupForThread"' in src
    assert '"begin"' in src


def test_module_loader_is_recorded_when_a_script_imports_it():
    """A module's Java code adds its own windows; the import is the one hook
    Nexus sees, so the loader is tagged with the importing thread there."""
    src = (JAVA / "modules/LuaModules.java").read_text(encoding="utf-8")
    assert "Object loader = executor.loadLibrary(id);" in src
    assert "JavaGuiCleanup.registerModuleLoader((ClassLoader) loader);" in src
    # Only a JAR/DEX import has a loader; a .lua import keeps returning null.
    assert "loader instanceof ClassLoader" in src


def test_module_owned_windows_are_swept_by_classloader_on_exit():
    """Eclipse's window is added inside Java (wm.addView from the module), so
    JavaMethod.invokeMethod never sees it and Script.s2 stays empty. Teardown
    must therefore look at WindowManagerGlobal.mViews and remove the windows
    whose view classes came from a loader imported by this script."""
    src = _cleanup()
    # Registration is owner-tagged, partitioned like s2, and safe to repeat.
    assert "registerModuleLoader(ClassLoader loader)" in src
    assert "Object owner = currentOwner();" in src
    assert "moduleLoaders.add(new Object[]{loader, null, owner});" in src
    assert "ownedBy(entry, script, thread)" in src
    assert "loaders.add((ClassLoader) entry[0]);" in src
    # Empty tracked lists must not skip the module sweep.
    assert "views.isEmpty() && dialogs.isEmpty() && loaders.isEmpty()" in src
    assert "sweepModuleWindows(loaders);" in src
    # The window list and the public removal path.
    assert '"android.view.WindowManagerGlobal"' in src
    assert '"mViews"' in src
    assert '"getInstance"' in src
    assert "removeViewImmediate(window)" in src
    # A root can be a plain FrameLayout with module children.
    assert "fromModule((View) item, loaders, 0)" in src
    assert "view.getClass().getClassLoader()" in src
    # Only imports of this run, never Nexus/GG/game windows: they carry the
    # app or boot loader, not the module's DexClassLoader.
    assert "cl == loaders.get(i)" in src


def test_module_windows_are_hidden_before_they_are_force_removed():
    """Force-removing a module window crashes the process later: Eclipse's
    config watcher calls applySize -> updateViewLayout on the detached view
    and the main looper throws IllegalArgumentException. Ask the enclosing
    module object to hide first, and force-remove only what remains."""
    src = _cleanup()
    # Conventional no-arg teardown methods, hide first.
    assert '"hide", "dismiss", "close", "shutdown", "stop", "dispose"' in src
    assert 'target.getClass().getMethod(name)' in src
    assert "method.getParameterTypes().length != 0" in src
    # Eclipse's window is an inner LiquidFrame: this$0 -> EclipseOverlay.hide().
    assert 'name.startsWith("this$")' in src
    assert "field.get(view)" in src
    # Only module-loader objects are candidates (never the GG Activity).
    assert "isModuleClass(outer.getClass(), loaders)" in src
    # A teardown that posts its own removal must run before the fallback.
    assert "new Handler(Looper.getMainLooper()).post(new Runnable()" in src
    assert "if (!attached(window))" in src
    assert "view.isAttachedToWindow()" in src


def test_generated_smali_is_committed_for_the_cleanup_class():
    rel = "smali/org/vekendian/nexus/modules/JavaGuiCleanup.smali"
    assert (RES_DIR / rel).is_file(), "run bash build-engine.sh"
    body = (RES_DIR / rel).read_text(encoding="utf-8")
    assert "cleanupForThread" in body and "currentOwner" in body
    assert "registerModuleLoader" in body
    assert "WindowManagerGlobal" in body and '"mViews"' in body
    lua_modules = (RES_DIR / "smali/org/vekendian/nexus/modules/LuaModules.smali")
    assert "JavaGuiCleanup;->registerModuleLoader(Ljava/lang/ClassLoader;)V" in (
        lua_modules.read_text(encoding="utf-8"))

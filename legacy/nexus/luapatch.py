"""The Lua-facing `nexus.*` namespace, rendered and injected.

Four jobs, one file, because they share one contract:

* **Templates** live in ``resources/smali_lua/org/vekendian/nexus/lua/`` with
  ``@@ID:name@@`` placeholders and are rendered against the id lock file at
  apply time. They cannot live in ``resources/smali`` (which copy_smali copies
  verbatim) because a placeholder must never reach the tree.

* **Script.smali** gets one call line (``nexusInstall``) right after
  GameGuardian registers ``gg``, the helper method it calls, and the
  LuajavaLib install in ``u3()`` (fault-tolerant, recorded in
  ``_G.luajava_error`` on failure).

* **BaseLib.smali** gets the ``import`` registration Pivot has and stock 101.4
  dropped, so ``BaseLib$import`` (shipped but never instantiated) becomes the
  ``_G.import`` global scripts expect.

* **o0$b.smali** (the Execute script dialog) gets its "?" (examples) action
  replaced. It used to run ``print('gg =', gg)`` and show a table reference;
  now it opens the static ``nexus_str_lua_help`` dialog, which documents the
  gg API and the nexus.* surface in GameGuardian's scrollable/copyable text
  window.

Everything else is the ordinary Java pipeline: ``resources/java/host`` compiles
to the tree's ``org/vekendian/nexus/modules`` package, and the smali here only
builds the Lua tables, blocks on the permission prompt, and dispatches into
``LuaBridge``. See ``resources/java/host/org/vekendian/nexus/modules/LuaBridge.java``
for the category registry and the reason the split is where it is.
"""

from __future__ import annotations

import re
from pathlib import Path

from .anchors import PatchError, replace_once
from .tree import RES_DIR, read, write

TEMPLATE_DIR = RES_DIR / "smali_lua"
# Where rendered classes land in the tree. Same root as ModulePicker.smali.
TREE_SMALI = "smali"

SCRIPT_REL = "smali/android/ext/Script.smali"
SCRIPT_CLASS = "Landroid/ext/Script;"

TOKEN_RE = re.compile(r"@@ID:(\w+)@@")

# The registration point in Script.call: the line after the script environment
# receives `gg`. The call is spliced BETWEEN the i2("gg", ...) store and the
# next statement, and runs before the script body is executed (call() builds the
# environment and only then runs the chunk), so `nexus` is visible to the
# script's top level.
SCRIPT_ANCHOR = '''\
    const-string p1, "gg"

    invoke-virtual {p2, p1, v5}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    const-string v0, "package"
'''

SCRIPT_CALL_RE = re.compile(
    r"^    invoke-static \{p0, p2\}, Landroid/ext/Script;->nexusInstall"
    r"\(Landroid/ext/Script;Lluaj/LuaValue;\)V$", re.M)

SCRIPT_HELPER_MARK = ".method private static nexusInstall(Landroid/ext/Script;Lluaj/LuaValue;)V"

# ------------------------------------------------------------------- link ---
# Nexus Link runs an agent's chunk through the same environment a script gets,
# and the only way to get that is Script itself: its constructor builds the
# LuaJ globals, u3/v3 install the libraries and call() is the sole place gg is
# registered. So two methods are added to GG's class, and this is the module
# that owns edits to it.
#
# Both are marker-guarded appends. A GG release that reshapes the constructor,
# K3 or call() fails the anchor check in preflight rather than producing a
# runner that throws NoSuchMethod on the first request.
LINK_LUA_MARK = "nexus_link_lua"
LINK_BUSY_MARK = "nexus_link_busy"
LINK_LUA_SIG = ".method public static lua(Ljava/lang/String;)Ljava/lang/String;"
LINK_FILE_SIG = ".method public static luaFile(Ljava/lang/String;)Ljava/lang/String;"
LINK_BUSY_SIG = ".method public static luaBusyLabel()Ljava/lang/String;"

# What Script.lua() depends on, checked before the append so the failure names
# the member rather than arriving as a runtime NoSuchMethodError.
LINK_SCRIPT_ANCHORS = (
    ".method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V",
    ".method public constructor <init>(Ljava/io/File;ILjava/lang/String;)V",
    ".method public static K3(Lluaj/Globals;)V",
    ".method public R3()Landroid/ext/Script;",
    ".field final T:Lluaj/Globals;",
    ".field final U:Ljava/lang/Object;",
    ".field final V:Ljava/lang/Thread;",
    ".field final W:Landroid/ext/Script$Logger;",
    ".field final Y:Ljava/lang/String;",
)

# The runner also calls out of Script: Globals compiles the chunk, LuaValue
# renders the captured result, and MainService.b is where the script
# registers as current. They are separate files, so they are checked separately
# rather than pretending Script owns them.
LINK_LUAJ_ANCHORS = (
    ("smali/luaj/Globals.smali",
     ".method public O3(Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;"
     "Lluaj/LuaValue;)Lluaj/LuaValue;"),
    ("smali/luaj/LuaValue.smali", ".method public g0()Ljava/lang/String;"),
    ("smali/android/ext/MainService.smali",
     ".field b:Landroid/ext/Script;"),
)

# The agent runs as a real Script through GG's own thread (see LINK_METHODS),
# so a string script's U is the chunk text. nexusInstall therefore derives the
# principal as "agent" for a script named Y="agent" instead of hashing the
# source, which would change on every request and could never be remembered.
LINK_METHODS = r"""
# nexus_link_lua - runs one agent chunk with the full script environment.
# Built here, not in resources/smali: it reaches GG's own constructors, T, V,
# R3, O3 and g0, so it is an edit to a class this project does not own.
.method public static lua(Ljava/lang/String;)Ljava/lang/String;
    .locals 10

    new-instance v2, Landroid/ext/Script;

    const-string v8, "agent"

    const/4 v4, 0x0

    invoke-direct {v2, p0, v4, v8}, Landroid/ext/Script;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    # Compile-check first, so a syntax error is reported as-is instead of
    # dying inside the script thread's log. The thread compiles it again;
    # the check is cheap and the error text is not.
    new-instance v4, Ljava/io/ByteArrayInputStream;

    const-string v8, "UTF-8"

    invoke-virtual {p0, v8}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    iget-object v3, v2, Landroid/ext/Script;->T:Lluaj/Globals;

    const-string v8, "@nexus-link"

    const-string v9, "t"

    invoke-virtual {v3, v4, v8, v9, v3}, Lluaj/Globals;->O3(Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;Lluaj/LuaValue;)Lluaj/LuaValue;

    move-result-object v4

    invoke-static {v2}, Landroid/ext/Script;->luaExec(Landroid/ext/Script;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

# nexus_link_lua_file - run a script file from the device, the way GG's
# "Execute script" dialog does: a real Script(File) on its own thread.
# The file never travels as text, so compiled/binary chunks, files past the
# /v1/run body cap, and scripts that read their own path (gg.getFile(),
# relative requires -- M3 points package.path at the file's directory) all
# work exactly as they do from the dialog.
.method public static luaFile(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    move-result v1

    if-eqz v1, :nexus_file_missing

    new-instance v2, Landroid/ext/Script;

    const-string v3, "agent"

    const/4 v4, 0x0

    invoke-direct {v2, v0, v4, v3}, Landroid/ext/Script;-><init>(Ljava/io/File;ILjava/lang/String;)V

    invoke-static {v2}, Landroid/ext/Script;->luaExec(Landroid/ext/Script;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :nexus_file_missing
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "no such file: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

# nexus_link_exec - register the agent Script as the current script, run it
# on its own thread, and hand back its captured return value. Registering
# matters: BusyApiFunction completions (search, getResults, ...) are
# delivered by MainService.X() to MainService.b only, so an unregistered
# script parks in ApiFunction.b3's wait forever ("notifyScript no script").
# A run that produces no captured value died (compile error, Lua error,
# os.exit): its script log is the error text, read exactly once here.
.method private static luaExec(Landroid/ext/Script;)Ljava/lang/String;
    .locals 8

    const/4 v0, 0x0

    sput-object v0, Landroid/ext/Script;->nexusResult:Lluaj/LuaValue;

    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    if-eqz v0, :nexus_exec_no_svc

    iput-object p0, v0, Landroid/ext/MainService;->b:Landroid/ext/Script;

    :nexus_exec_no_svc
    invoke-virtual {p0}, Landroid/ext/Script;->R3()Landroid/ext/Script;

    iget-object v1, p0, Landroid/ext/Script;->V:Ljava/lang/Thread;

    :nexus_exec_join
    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    move-result v0

    if-eqz v0, :nexus_exec_done

    const-wide/16 v3, 0x32

    :nexus_exec_try
    invoke-virtual {v1, v3, v4}, Ljava/lang/Thread;->join(J)V

    :nexus_exec_try_end
    goto :nexus_exec_join

    .catch Ljava/lang/InterruptedException; {:nexus_exec_try .. :nexus_exec_try_end} :nexus_exec_interrupted

    :nexus_exec_interrupted
    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    new-instance v0, Ljava/lang/RuntimeException;

    const-string v2, "agent run interrupted"

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :nexus_exec_done
    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    if-eqz v0, :nexus_exec_no_svc2

    iget-object v2, v0, Landroid/ext/MainService;->b:Landroid/ext/Script;

    if-ne v2, p0, :nexus_exec_no_svc2

    const/4 v2, 0x0

    iput-object v2, v0, Landroid/ext/MainService;->b:Landroid/ext/Script;

    :nexus_exec_no_svc2
    sget-object v5, Landroid/ext/Script;->nexusResult:Lluaj/LuaValue;

    if-eqz v5, :nexus_exec_error

    invoke-virtual {v5}, Lluaj/LuaValue;->g0()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :nexus_exec_error
    iget-object v2, p0, Landroid/ext/Script;->W:Landroid/ext/Script$Logger;

    invoke-virtual {v2}, Landroid/ext/Script$Logger;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :nexus_exec_throw_log

    const-string v2, "agent script ended without a result"

    :nexus_exec_throw_log
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

# nexus_link_busy - the label of the script the user is running, or null.
# Null means free; "" means a running script with no name, which is still busy
# and must not read as free.
.method public static luaBusyLabel()Ljava/lang/String;
    .locals 3

    sget-object v0, Landroid/ext/MainService;->instance:Landroid/ext/MainService;

    if-eqz v0, :nexus_lbl_free

    iget-object v0, v0, Landroid/ext/MainService;->b:Landroid/ext/Script;

    if-eqz v0, :nexus_lbl_free

    iget-object v1, v0, Landroid/ext/Script;->V:Ljava/lang/Thread;

    if-eqz v1, :nexus_lbl_free

    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    move-result v1

    if-nez v1, :nexus_lbl_free

    # Our own agent script never blocks the next agent run: LinkLua
    # interrupts the previous worker, which interrupts its Script thread.
    iget-object v1, v0, Landroid/ext/Script;->Y:Ljava/lang/String;

    if-eqz v1, :nexus_lbl_named

    const-string v2, "agent"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :nexus_lbl_free

    :nexus_lbl_named
    iget-object v1, v0, Landroid/ext/Script;->U:Ljava/lang/Object;

    instance-of v2, v1, Ljava/io/File;

    if-eqz v2, :nexus_lbl_string

    check-cast v1, Ljava/io/File;

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    return-object v1

    :nexus_lbl_string
    instance-of v2, v1, Ljava/lang/String;

    if-eqz v2, :nexus_lbl_other

    check-cast v1, Ljava/lang/String;

    return-object v1

    :nexus_lbl_other
    iget-object v1, v0, Landroid/ext/Script;->Y:Ljava/lang/String;

    if-eqz v1, :nexus_lbl_empty

    return-object v1

    :nexus_lbl_empty
    const-string v1, ""

    return-object v1

    :nexus_lbl_free
    const/4 v1, 0x0

    return-object v1
.end method
"""


def transform_link_lua(smali: str) -> str:
    """Append lua() and luaBusyLabel() to Script.smali, once.

    Both anchors and the absence of a prior append are checked here rather than
    at the call site, so a GG update that moves the class is a PatchError with
    the missing member named.
    """
    if LINK_LUA_MARK in smali or LINK_BUSY_MARK in smali:
        return smali
    for anchor in LINK_SCRIPT_ANCHORS:
        if anchor not in smali:
            raise PatchError(
                f"Script.smali is missing {anchor!r}: Nexus Link's runner needs it")
    if LINK_LUA_SIG in smali or LINK_BUSY_SIG in smali:
        raise PatchError(
            "Script.smali already declares lua() or luaBusyLabel(): refusing to add a second")
    return smali.rstrip("\n") + "\n\n" + LINK_METHODS


# ------------------------------------------------------------------ Java GUI ---
# When a Lua script stops (thread interrupted, os.exit, exception, or the target
# process dies) GameGuardian tears down the Lua VM but leaves the Java side
# running: dialogs a script showed (gg.alert/prompt/choice/multiChoice,
# funnelled through f.smali t()), and any raw Java views a script added through
# luajava (WindowManager.addView / ViewGroup.addView). Those Java views outlive
# the script because WindowManager holds a strong reference to them.
#
# Script.s1 (java.util.ArrayList) tracks the dialogs a script shows so they
# can be dismissed when the owning script or module ends. Dismissal is safe
# now that GG's f$k OnDismissListener wrapper is hardened against corrupted
# listener entries (see transform_fk_onDismiss).
# Script.s2 (java.util.ArrayList) tracks {receiver, view, owner} triples for
# views added through luajava so they can be removed when their owner ends.
# The owner is the calling thread, or the script that is currently running
# (registered by JavaGuiCleanup.begin from nexusInstall) when the call came
# from a main-thread callback. MainService.b is only a fallback: agent runs do
# not populate it. Both lists are lazily initialised under the
# Script.class monitor (the tracking sites and JavaGuiCleanup share it)
# because we do not touch Script.<clinit>. Actual removal lives in the host
# (org.vekendian.nexus.modules.JavaGuiCleanup): it posts to the main thread,
# dispatches removeView per receiver type, and catches per entry -- the old
# all-in-smali loop called WindowManager.removeView on ViewGroup receivers
# from the script thread and one throw stranded every remaining view.
SCRIPT_FIELD_ANCHOR = '.field static w0:Landroid/ext/Script$DebugLog;'
SCRIPT_FIELD_NEW = (SCRIPT_FIELD_ANCHOR
                    # public: the tracking site lives in luaj.lib.jse, a
                    # different package; a package-private field raises
                    # IllegalAccessError there and the entry is silently lost.
                    + '\n.field public static volatile s1:Ljava/util/ArrayList;'
                    + '\n.field public static volatile s2:Ljava/util/ArrayList;'
                    # Written by nexusCapture() from M3's chunk call, read by
                    # Script.luaExec() once the script thread has ended. Null
                    # (Java null, cleared before each agent run) means the
                    # chunk never produced a value.
                    + '\n.field static volatile nexusResult:Lluaj/LuaValue;')

SCRIPT_THREAD_REL = "smali/android/ext/Script$ScriptThread.smali"
# :goto_e is the convergence point every ScriptThread.run() exit path reaches
# (normal completion, interrupt, os.exit, Lua error), and it sits outside every
# try range, so code inserted here cannot be skipped by a catch block.
SCRIPT_THREAD_ANCHOR = '''\
:goto_e
    iget-object v0, p0, Landroid/ext/Script$ScriptThread;->a:Landroid/ext/Script;

    invoke-virtual {v0}, Landroid/ext/Script;->k3()V

    goto :goto_10'''

SCRIPT_THREAD_NEW = '''\
:goto_e
    iget-object v0, p0, Landroid/ext/Script$ScriptThread;->a:Landroid/ext/Script;

    invoke-static {v0, p0}, Landroid/ext/Script;->nexusJavaCleanup(Landroid/ext/Script;Ljava/lang/Thread;)V

    invoke-virtual {v0}, Landroid/ext/Script;->k3()V

    goto :goto_10'''

# nexusJavaCleanup() runs on every script termination. It must never throw -- a
# failure here would abort script teardown -- so every step is null-guarded and
# the whole body is wrapped in a Throwable catch that simply gives up.
NEXUS_JAVA_CLEANUP = '''\

.method public static nexusJavaCleanup(Landroid/ext/Script;Ljava/lang/Thread;)V
    .locals 3

    # Luajava views (Script.s2) and tracked dialogs (Script.s1): scoped
    # removal on the main thread lives in the host. It is looked up by
    # descriptor here so this still links in a UI-off build that has no
    # host classes -- the Throwable catch below swallows that case.
    #
    # Nothing else belongs in this method. An earlier version first removed
    # GameGuardian's own floating UI-button window, but it read MainService.l
    # and MainService.d with sget-object/sput-object while both are instance
    # fields: the instruction threw IncompatibleClassChangeError, the catch
    # below swallowed it, and the host cleanup never ran. Nexus does not own
    # that window; do not put it back in front of this call.
    :nexus_jc_try
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->cleanupForScript(Ljava/lang/Object;Ljava/lang/Thread;)V

    :nexus_jc_done
    return-void

    .catch Ljava/lang/Throwable; {:nexus_jc_try .. :nexus_jc_done} :nexus_jc_catch

    :nexus_jc_catch
    return-void
.end method'''

# Appended as one method. Two properties matter and both are deliberate:
#
#   * the call site passes the Script instance, and the helper reads U (the
#     File or String the script was created from, package-private) to label the
#     permission prompt with the script's own path;
#   * every failure mode is swallowed. This code runs inside GameGuardian's
#     script startup: a missing class (NEXUS_UI=0 build half-copied), a null
#     environment, a broken template must never stop the user's script from
#     starting. The Lua side reports "module system is not running" instead.
SCRIPT_HELPER = '''\

# M3() runs every chunk through this at its one call site and discards the
# return value. Capturing it here is what lets Nexus Link hand a chunk's
# result back to the agent, for agent scripts and user scripts alike; the
# stored value is only ever read after an agent run clears it first.
.method private static nexusCapture(Lluaj/LuaValue;)Lluaj/LuaValue;
    .locals 1

    invoke-virtual {p0}, Lluaj/LuaValue;->call()Lluaj/LuaValue;

    move-result-object v0

    sput-object v0, Landroid/ext/Script;->nexusResult:Lluaj/LuaValue;

    return-object v0
.end method

.method private static nexusInstall(Landroid/ext/Script;Lluaj/LuaValue;)V
    .locals 3

    :nexus_install_try
    if-eqz p0, :nexus_install_end

    if-eqz p1, :nexus_install_end

    # Register this script as the owner of luajava views created from
    # main-thread callbacks while it runs; cleanup clears it at script end.
    invoke-static {p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->begin(Ljava/lang/Object;)V

    iget-object v0, p0, Landroid/ext/Script;->U:Ljava/lang/Object;

    if-eqz v0, :nexus_install_end

    # Nexus Link's agent scripts are named "agent": a string script's U is
    # the chunk text and a file script's U is its path, both of which change
    # between runs, so the principal is the fixed name -- that is what
    # LuaBridge.policy short-circuits. Every other script keeps U as its
    # principal, exactly as before.
    iget-object v1, p0, Landroid/ext/Script;->Y:Ljava/lang/String;

    if-eqz v1, :nexus_principal_valueof

    const-string v2, "agent"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :nexus_principal_valueof

    const-string v0, "agent"

    goto :nexus_principal_done

    :nexus_principal_valueof
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :nexus_principal_done
    invoke-static {v0, p1}, Lorg/vekendian/nexus/lua/NexusLua;->install(Ljava/lang/String;Lluaj/LuaValue;)V

    :nexus_install_end
    return-void

    .catch Ljava/lang/Throwable; {:nexus_install_try .. :nexus_install_end} :nexus_install_cleanup

    :nexus_install_cleanup
    return-void
.end method

# Records why the luajava install failed instead of letting it kill the app.
# The port is third-party and has already shipped broken twice (a missing
# dispatch field, then a stubbed table builder), and GameGuardian does not catch
# Throwables raised while Script.<init> builds its Globals -- the click just force
# closes. u3() only has v0/v1 to spare, so the Throwable is flattened to its
# String on the caller's side and only the message is stored here. The script
# reads _G.luajava_error and prints it, which is how the failure gets reported
# without a logcat capture.
.method private static nexusLuajavaFail(Lluaj/LuaValue;Ljava/lang/String;)V
    .locals 2

    invoke-static {p1}, Lluaj/LuaValue;->K2(Ljava/lang/String;)Lluaj/LuaString;

    move-result-object v0

    const-string v1, "luajava_error"

    invoke-virtual {p0, v1, v0}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    return-void
.end method
'''

# --- Script.W3() main-looper guard -------------------------------------------
# GameGuardian's decoded tree at smali/android/ext/Script.smali method
# W3(Ljava/lang/Object;)V just does `Object.wait()`. n2.i() targets the main
# looper (index 0) and, per n2.f with flag false, runs its Runnable *inline*
# when already on the main thread — i.e. before W3() reaches wait(). A thread
# that waits there loses that wakeup and deadlocks the main thread.
# n2.e()Z (already present in this GG build) returns true iff myLooper() ==
# getMainLooper(), so W3() returns immediately on the main thread and keeps the
# original wait() + InterruptedException handling off-main.
# Caveat: dialog-based APIs (alert/choice/prompt/multiChoice/makeRequest...)
# display the dialog and return after showing it; they do not block until the
# user interacts, so on the main thread these calls return once the dialog is
# posted rather than waiting for user interaction.
W3_REL = SCRIPT_REL
W3_GUARD_MARK = "Landroid/ext/n2;->e()Z"
W3_ENTRY_ANCHOR = '''.method static W3(Ljava/lang/Object;)V
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->wait()V'''

W3_ENTRY_NEW = '''.method static W3(Ljava/lang/Object;)V
    .locals 3

    .line 1
    # Main-looper guard: n2.i() targets the main looper (index 0) and runs its
    # Runnable inline when already on the main thread (n2.f with flag false),
    # i.e. before W3() reaches wait(). Waiting here would lose that wakeup and
    # deadlock the main thread, so return immediately on the main thread.
    # Off-main threads keep the original wait() + InterruptedException handling
    # exactly as before.
    # Caveat: dialog-based APIs (alert/choice/prompt/multiChoice/makeRequest...)
    # display the dialog and return after showing it; they do not block until
    # the user interacts, so on the main thread these calls return once the
    # dialog is posted rather than waiting for user interaction.
    invoke-static {}, Landroid/ext/n2;->e()Z
    move-result v0

    if-eqz v0, :cond_w3_main

    # Main-thread deadlock prevented: notify the user via GG's own toast path.
    const-string v1, "Nexus: deadlock prevented"
    const/4 v2, 0x0
    invoke-static {v1, v2}, Landroid/ext/Tools;->K1(Ljava/lang/String;I)V

    return-void

    :cond_w3_main
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Object;->wait()V'''


def transform_w3_guard(smali: str) -> str:
    """Insert the main-looper guard into Script.W3().

    Idempotent: raises PatchError if the guard is already present, so re-applying
    to an output tree fails loudly instead of duplicating the guard.
    """
    if W3_GUARD_MARK in smali:
        raise PatchError("Script.smali: W3 main-looper guard already present "
                         "(already patched?)")
    return replace_once(smali, W3_ENTRY_ANCHOR, W3_ENTRY_NEW,
                        "Script.W3 main-looper guard")

HELP_REL = "smali/android/ext/o0$b.smali"
R_HELP_REL = "smali/android/ext/r.smali"

# The Execute script dialog's "?" (examples) case. GG builds a one-line Script
# around print('gg =', gg) and runs it: the user sees a table address and the
# dialog documents nothing. The whole case block is the anchor, so a GG dialog
# reshuffle fails loudly instead of editing the wrong branch.
HELP_ANCHOR = r'''
    :cond_4
    new-instance p1, Landroid/ext/Script;

    const-string v0, "print(\'gg =\', gg)"

    invoke-direct {p1, v0, v4, v6}, Landroid/ext/Script;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    invoke-virtual {p1}, Landroid/ext/Script;->R3()Landroid/ext/Script;

    goto/16 :goto_3
'''

# Static help. b2.f(id) is the raw getString path: b2.h only Caesar-decodes ids
# present in its cache (GG's own encoded pack), so Nexus's plain resource is
# returned unchanged. Tools.h(text, 0) is GG's scrollable, copyable text dialog
# (Copy stays enabled at flags 0).
#
# The case body writes NO registers, and that is the whole point. onClick(View)
# has .locals 10 and this case jumps to :goto_3, where a dozen other branches
# merge with v0/v1 holding objects on some paths and ints on others. Writing
# v0 (int, then a String) here adds a third type to that merge and ART's
# verifier rejects the entire class: the device log shows
# "VerifyError: Verifier rejected class android.ext.o0$b ... onClick". The work
# therefore lives in a self-contained static method on android/ext/r, which the
# verifier can check on its own, and this branch is one argument-free call.
HELP_BLOCK = '''\
:cond_4
    invoke-static {}, Landroid/ext/r;->nexusLuaHelp()V

    goto/16 :goto_3'''

# The body the case calls. Its own frame (.registers 2 = v0, v1), no arguments,
# nothing shared with the caller. b2.f(int) and Tools.h(String,int) are both
# static, so no Context is needed.
HELP_HELPER_MARK = "nexusLuaHelp()V"

HELP_HELPER = '''\
.method public static nexusLuaHelp()V
    .registers 2

    const v0, @@ID:nexus_str_lua_help@@

    invoke-static {v0}, Landroid/ext/b2;->f(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroid/ext/Tools;->h(Ljava/lang/String;I)V

    return-void
.end method'''

# LuajavaLib ships in the additions tree but nothing in GameGuardian ever
# constructs it: its only <init> call site in the whole tree is inside
# JsePlatform.standardGlobals(), and no code calls JsePlatform. So every script
# sees `luajava` as nil until it is installed here.
#
# The install is the same three lines JsePlatform uses, because that is the
# proven wiring for this exact class: `new-instance` -> `<init>()` ->
# `globals.t1(lib)`. LuaValue.t1 is `library.call(LuaValue.L, this)`, the same
# call every other library (BaseLib, PackageLib, ...) is installed with; for a
# VarArgFunction that lands in LuajavaLib.invoke(Varargs), where the `aj`
# dispatch field is never written and so defaults to 0 -- the branch that builds
# a table from NAMES, sets globals["luajava"], package.loaded["luajava"] and the
# primitive type classes.
#
# u3() and not F3() for two reasons, both load-bearing:
#   * u3() installs into this.T, the real script environment, and both Script
#     constructors call it; F3() builds a throwaway Globals that only
#     android/ext/j2.smali uses;
#   * u3() loads PackageLib. LuajavaLib's install path indexes
#     package.loaded, so in F3()'s package-less Globals the second get() on a
#     nil would throw and take the script environment down with it.
#
# u3() ends with the DebugLib load followed by the v3() stream setup, and that
# exact pair occurs once. u3() has .locals 2 with v0 = Globals and v1 the
# scratch register each library is built in, so this needs no register change.
#
# The block below deliberately starts at column 0 and ends without a newline:
# replace_once matches on a whitespace-collapsed view and splices at the first
# NON-whitespace character, so the anchor's own leading indentation and trailing
# newline survive the splice. A block indented on both its first and last line
# would come out doubled. Same convention HELP_BLOCK follows.
LUAJAVA_CLASS_REL = "smali/luaj/lib/jse/LuajavaLib.smali"

LUAJAVA_MARK = "new-instance v1, Lluaj/lib/jse/LuajavaLib;"

# `import` is the second luajava global Pivot exposes (after the `luajava`
# table itself). Stock 101.4 ships no BaseLib registration for it -- its
# BaseLib has no "import" literal at all -- while the ported additions tree
# carries BaseLib$import.smali as an orphan nobody instantiates. Pivot's fix
# is four instructions at the end of BaseLib.call(); this replicates them so
# `_G.import` exists exactly the way it does on Pivot.
BASELIB_REL = "smali/luaj/lib/BaseLib.smali"
BASEIMPORT_CLASS_REL = "smali/luaj/lib/BaseLib$import.smali"

BASEIMPORT_MARK = "new-instance v0, Lluaj/lib/BaseLib$import;"

# Anchored on the ipairs registration plus return that end call(): ipairs is
# the last function BaseLib registers, so the pair occurs once and pins both
# the method and the register frame (p0=this, p1=func, p2=env under
# .locals 2 -- the guard below refuses to patch if that frame changes).
BASEIMPORT_ANCHOR = '''\
    invoke-direct {p1}, Lluaj/lib/BaseLib$ipairs;-><init>()V

    const-string v0, "ipairs"

    invoke-virtual {p2, v0, p1}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    return-object p2
'''

# Column-0 first line, no trailing newline: replace_once splices at the
# anchor's first non-whitespace character, whose indentation is preserved
# outside the splice. v0/v1 are dead at this point (last writer was the pairs
# registration; the anchor itself rewrites v0 with "ipairs" after our block),
# p1 holds the not-yet-registered ipairs instance and is left untouched.
BASEIMPORT_BLOCK = '''\
new-instance v0, Lluaj/lib/BaseLib$import;

    invoke-direct {v0, p0}, Lluaj/lib/BaseLib$import;-><init>(Lluaj/lib/BaseLib;)V

    const-string v1, "import"

    invoke-virtual {p2, v1, v0}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    invoke-direct {p1}, Lluaj/lib/BaseLib$ipairs;-><init>()V

    const-string v0, "ipairs"

    invoke-virtual {p2, v0, p1}, Lluaj/LuaValue;->i2(Ljava/lang/String;Lluaj/LuaValue;)V

    return-object p2
'''

# Pivot's LuaValue carries a real `uservalue` field and a virtual
# setuservalue(LuaValue) that JavaMethod / JavaMethod$Overload inherit. The
# JavaInstance lookup paths (U0 getter/method branches, j2 setter branch) call
# it to bind the receiver onto the method value. Stock 101.4 has no userdata
# support and no such method; the porter rewired those calls to LuaValue.c1(),
# an empty hook, so every looked-up JavaMethod kept uservalue == null and
# Method.invoke got a null receiver ("null receiver (method 'append')").
# This adds the virtual slot back (Pivot parity): the base is a no-op, and
# JavaMethod / JavaMethod$Overload override it.
LUAVALUE_REL = "smali/luaj/LuaValue.smali"
LUAVALUE_SETUSERVALUE_MARK = ".method public setuservalue(Lluaj/LuaValue;)V"
LUAVALUE_SETUSERVALUE = '''\

.method public setuservalue(Lluaj/LuaValue;)V
    .locals 0

    return-void
.end method
'''


LUAJAVA_ANCHOR = '''\
    new-instance v1, Lluaj/lib/DebugLib;

    invoke-direct {v1}, Lluaj/lib/DebugLib;-><init>()V

    invoke-virtual {v0, v1}, Lluaj/LuaValue;->t1(Lluaj/LuaValue;)Lluaj/LuaValue;

    invoke-direct {p0}, Landroid/ext/Script;->v3()V
'''

LUAJAVA_BLOCK = '''\
new-instance v1, Lluaj/lib/DebugLib;

    invoke-direct {v1}, Lluaj/lib/DebugLib;-><init>()V

    invoke-virtual {v0, v1}, Lluaj/LuaValue;->t1(Lluaj/LuaValue;)Lluaj/LuaValue;

    :nexus_luajava_try
    check-cast v0, Lluaj/Globals;

    sput-object v0, Lluaj/Hlp;->G:Lluaj/Globals;

    new-instance v1, Lluaj/lib/jse/LuajavaLib;

    invoke-direct {v1}, Lluaj/lib/jse/LuajavaLib;-><init>()V

    invoke-virtual {v0, v1}, Lluaj/LuaValue;->t1(Lluaj/LuaValue;)Lluaj/LuaValue;
    :nexus_luajava_end

    goto :nexus_luajava_done

    .catch Ljava/lang/Throwable; {:nexus_luajava_try .. :nexus_luajava_end} :nexus_luajava_cleanup

    :nexus_luajava_cleanup
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/ext/Script;->nexusLuajavaFail(Lluaj/LuaValue;Ljava/lang/String;)V

    :nexus_luajava_done
    invoke-direct {p0}, Landroid/ext/Script;->v3()V'''


def templates() -> list:
    """Template paths relative to TEMPLATE_DIR, sorted for determinism."""
    if not TEMPLATE_DIR.is_dir():
        return []
    return sorted(p.relative_to(TEMPLATE_DIR).as_posix()
                  for p in TEMPLATE_DIR.rglob("*.smali"))


def template_tokens() -> dict:
    """``{rel: [name, ...]}`` for every placeholder a template carries."""
    out = {}
    for rel in templates():
        text = (TEMPLATE_DIR / rel).read_text(encoding="utf-8")
        out[rel] = sorted(set(TOKEN_RE.findall(text)))
    return out


def render(ids) -> dict:
    """``{rel: smali text}`` with every ``@@ID:name@@`` resolved.

    Unknown names raise from the lock file, and a leftover ``@@`` is treated as
    an error rather than shipped: a template that grows a placeholder this
    function does not understand must fail the apply, not produce a tree whose
    smali still contains it.
    """
    out = {}
    from . import manifest
    for rel in templates():
        text = (TEMPLATE_DIR / rel).read_text(encoding="utf-8")
        text = TOKEN_RE.sub(lambda m: ids.hex(m.group(1)), text)
        text = manifest.render_version(text)
        if "@@" in text:
            raise PatchError(f"{rel}: unresolved placeholder after id interpolation")
        out[rel] = text
    return out


def install(tree: Path, ids) -> None:
    """Write the rendered namespace under the tree's primary smali root."""
    for rel, text in render(ids).items():
        dest = tree / TREE_SMALI / rel
        dest.parent.mkdir(parents=True, exist_ok=True)
        dest.write_text(text, encoding="utf-8")


# --- M3 chunk-result capture -------------------------------------------------
# M3() is where every script chunk runs: K3(globals) then chunk.call(), with
# the return value dropped. Routing that one call through nexusCapture()
# stores the chunk's first return value where Script.luaExec() can read it
# after the script thread ends. User scripts are unaffected beyond the
# store: nexusCapture returns exactly what call() returned, and M3 ignores
# it either way.
M3_CAPTURE_ANCHOR = '''\
    invoke-static {v4}, Landroid/ext/Script;->K3(Lluaj/Globals;)V

    invoke-virtual {v8}, Lluaj/LuaValue;->call()Lluaj/LuaValue;'''

M3_CAPTURE_NEW = '''\
    invoke-static {v4}, Landroid/ext/Script;->K3(Lluaj/Globals;)V

    invoke-static {v8}, Landroid/ext/Script;->nexusCapture(Lluaj/LuaValue;)Lluaj/LuaValue;'''

# The call site, not the method definition (SCRIPT_HELPER also carries the
# definition's signature into the same file, just later in apply()).
M3_CAPTURE_MARK = "invoke-static {v8}, Landroid/ext/Script;->nexusCapture(Lluaj/LuaValue;)Lluaj/LuaValue;"


def transform_m3_capture(smali: str) -> str:
    """Route M3's chunk call through nexusCapture() so its result is kept."""
    if M3_CAPTURE_MARK in smali:
        raise PatchError("Script.smali: M3 chunk capture already present "
                         "(already patched?)")
    return replace_once(smali, M3_CAPTURE_ANCHOR, M3_CAPTURE_NEW,
                        "M3 chunk result capture")


def transform_script(smali: str) -> str:
    """Splice the nexusInstall() call into Script.call and append the helper.

    Anchored on GG's own lines, so a weekly release that changes the shape of
    call() fails in preflight instead of patching a random method.
    """
    if SCRIPT_HELPER_MARK in smali:
        raise PatchError("Script.smali: nexusInstall already present (already patched?)")
    smali = replace_once(smali, SCRIPT_ANCHOR,
                         SCRIPT_ANCHOR.replace(
                             '    const-string v0, "package"',
                             '    invoke-static {p0, p2}, Landroid/ext/Script;->nexusInstall'
                             '(Landroid/ext/Script;Lluaj/LuaValue;)V\n\n'
                             '    const-string v0, "package"'),
                         "Script.call nexus registration")
    smali = replace_once(smali, SCRIPT_FIELD_ANCHOR, SCRIPT_FIELD_NEW,
                         "Script static field s1 (tracked Java GUI dialogs)")
    return smali.rstrip("\n") + "\n\n" + SCRIPT_HELPER + NEXUS_JAVA_CLEANUP


# --- agent scripts skip the "Script ended" dialog ---------------------------
# Every ScriptThread completion (normal, Lua error, interrupt, os.exit)
# converges on :cond_c, which builds a "Script ended" dialog (message plus
# the script log, read once via Script$Logger.toString()). An agent run ends
# like that dozens of times a session, and each one buries the game screen
# under a dialog whose only content the agent already has. Agent scripts
# (Y == "agent", the name Script.lua()/luaFile() give their Script) branch
# to :goto_e instead -- the same convergence point the Java-GUI cleanup
# uses. Branching at :cond_c, before the log is read, also leaves the
# logger unread so luaExec() can read the error text from it exactly once.
SCRIPT_END_ANCHOR = '''\
    :cond_c
    iget-object v3, p0, Landroid/ext/Script$ScriptThread;->a:Landroid/ext/Script;

    invoke-virtual {v3}, Landroid/ext/Script;->L3()V

    iget-object v3, p0, Landroid/ext/Script$ScriptThread;->a:Landroid/ext/Script;

    iget-object v3, v3, Landroid/ext/Script;->U:Ljava/lang/Object;'''

SCRIPT_END_NEW = '''\
    :cond_c
    iget-object v3, p0, Landroid/ext/Script$ScriptThread;->a:Landroid/ext/Script;

    invoke-virtual {v3}, Landroid/ext/Script;->L3()V

    # nexus_agent_no_end_dialog: agent scripts skip the dialog (see above).
    iget-object v8, p0, Landroid/ext/Script$ScriptThread;->a:Landroid/ext/Script;

    iget-object v8, v8, Landroid/ext/Script;->Y:Ljava/lang/String;

    if-eqz v8, :nexus_end_dialog_user

    const-string v9, "agent"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :goto_e

    :nexus_end_dialog_user
    iget-object v3, p0, Landroid/ext/Script$ScriptThread;->a:Landroid/ext/Script;

    iget-object v3, v3, Landroid/ext/Script;->U:Ljava/lang/Object;'''

SCRIPT_END_MARK = ":nexus_end_dialog_user"


def transform_agent_end_dialog(smali: str) -> str:
    """Skip GG's "Script ended" dialog for agent scripts only.

    v8/v9 are dead at :cond_c (the dialog builder below reassigns both) and
    v0..v7 are left untouched, so the branch to :goto_e -- and the fall
    through for user scripts -- sees exactly the registers stock would.
    """
    if SCRIPT_END_MARK in smali:
        raise PatchError("ScriptThread.smali: agent end-dialog skip already "
                         "present (already patched?)")
    return replace_once(smali, SCRIPT_END_ANCHOR, SCRIPT_END_NEW,
                        "ScriptThread agent end-dialog skip")


# The double-fault exit: if even the exit-path logger throws, catchall_2
# unregisters and rethrows, skipping :goto_e (and so the cleanup) entirely.
# The cleanup runs there too, before k3(), so an interrupted script whose
# teardown itself faults still loses its Java views and dialogs. Cleanup is
# idempotent and failure-swallowed, so running it on this path is safe.
SCRIPT_THREAD_CATCHALL_ANCHOR = '''\
    :catchall_2
    move-exception v0

    iget-object v1, p0, Landroid/ext/Script$ScriptThread;->a:Landroid/ext/Script;

    invoke-virtual {v1}, Landroid/ext/Script;->k3()V

    throw v0'''

SCRIPT_THREAD_CATCHALL_NEW = '''\
    :catchall_2
    move-exception v0

    iget-object v1, p0, Landroid/ext/Script$ScriptThread;->a:Landroid/ext/Script;

    invoke-static {v1, p0}, Landroid/ext/Script;->nexusJavaCleanup(Landroid/ext/Script;Ljava/lang/Thread;)V

    :nexus_jc_catchall_done
    invoke-virtual {v1}, Landroid/ext/Script;->k3()V

    throw v0'''

SCRIPT_THREAD_CATCHALL_MARK = ":nexus_jc_catchall_done"


def transform_script_thread(smali: str) -> str:
    """Invoke nexusJavaCleanup() at ScriptThread.run()'s :goto_e convergence
    point, right before k3() unregisters the script -- and again in the
    double-fault catchall_2 handler that would otherwise skip it.

    Every exit path (manual stop/interrupt, os.exit, Lua exception) flows
    through :goto_e, so the Java side (overlay window, luajava views,
    script dialogs) is cleaned up whenever the Lua side stops, however it
    stopped.
    """
    if "Script;->nexusJavaCleanup(Landroid/ext/Script;Ljava/lang/Thread;)V" in smali:
        raise PatchError("ScriptThread.smali: nexusJavaCleanup already present "
                         "(already patched?)")
    smali = replace_once(smali, SCRIPT_THREAD_ANCHOR, SCRIPT_THREAD_NEW,
                         "ScriptThread.run() Java-GUI cleanup before k3()")
    # A re-apply is refused by the guard above (the :goto_e call is already
    # there) rather than doubling either call.
    return replace_once(smali, SCRIPT_THREAD_CATCHALL_ANCHOR,
                        SCRIPT_THREAD_CATCHALL_NEW,
                        "ScriptThread.run() Java-GUI cleanup on double-fault")


def transform_luajava(smali: str) -> str:
    """Install LuajavaLib into Script.u3()'s library list.

    Anchored on the DebugLib load plus the v3() call that ends u3(): DebugLib is
    the last library, v3() sets up the streams, and that pair occurs once. A GG
    release that reshapes u3() fails here instead of patching a random method.
    """
    if LUAJAVA_MARK in smali:
        raise PatchError("Script.smali: LuajavaLib already wired (already patched?)")
    if LUAJAVA_ANCHOR not in smali:
        raise PatchError("Script.smali: u3() DebugLib -> v3() anchor not found")
    # The block spends v0 (Globals), v1 (scratch) and p0 (this) and nothing
    # else. p0 is an alias computed from .locals, so a GG release that widens
    # u3()'s register frame would silently shift it under a block whose text
    # still matches the anchor. Pin the count instead of trusting the names.
    at = smali.index(LUAJAVA_ANCHOR)
    sig = smali.index("\n", smali.rfind(".method", 0, at))
    loc = smali.index(".locals", sig)
    if smali[loc:smali.index("\n", loc)] != ".locals 2":
        raise PatchError(
            "Script.smali: u3() is %r, not '.locals 2' -- register frame "
            "changed, re-derive LUAJAVA_BLOCK" % smali[loc:smali.index("\n", loc)])
    return replace_once(smali, LUAJAVA_ANCHOR, LUAJAVA_BLOCK,
                        "Script.u3 LuajavaLib install")


def transform_help(smali: str, ids) -> str:
    """Replace the Execute script dialog's print(gg) example with a help screen.

    Static text on purpose: tapping "?" must not execute anything. The id is
    resolved here rather than baked into the anchor, so the dialog follows the
    lock file like every other Nexus string.
    """
    hex_id = ids.hex("nexus_str_lua_help")
    # The id lives in the r.smali helper now, so the call is the marker here.
    if (hex_id in smali or "@@ID:nexus_str_lua_help@@" in smali
            or HELP_HELPER_MARK in smali):
        raise PatchError(f"{HELP_REL}: help dialog already patched")
    block = TOKEN_RE.sub(lambda m: ids.hex(m.group(1)), HELP_BLOCK)
    return replace_once(smali, HELP_ANCHOR, block,
                        "o0$b Execute-script help dialog")


def transform_r_help(smali: str, ids) -> str:
    """Append the help body to android/ext/r, idempotent by method name."""
    if HELP_HELPER_MARK in smali:
        return smali
    body = TOKEN_RE.sub(lambda m: ids.hex(m.group(1)), HELP_HELPER)
    return smali.rstrip("\n") + "\n\n" + body + "\n"


def transform_baseimport(smali: str) -> str:
    """Register `_G.import` at the end of BaseLib.call() (Pivot parity).

    BaseLib$import already ships in the additions tree but nothing ever
    instantiates it, so scripts see `import` as nil. This splices Pivot's
    four-instruction registration ahead of the return, reusing v0/v1 (dead
    scratch) and leaving the ipairs instance in p1 alone. The .locals pin and
    the method signature check follow transform_luajava's reasoning: p0/p1/p2
    are aliases computed from the frame, so a GG release that widens it must
    fail here instead of patching with shifted registers.
    """
    if BASEIMPORT_MARK in smali:
        raise PatchError("BaseLib.smali: import already registered (already patched?)")
    if BASEIMPORT_ANCHOR not in smali:
        raise PatchError("BaseLib.smali: ipairs -> return anchor not found")
    at = smali.index(BASEIMPORT_ANCHOR)
    msig_start = smali.rfind(".method", 0, at)
    msig = smali[msig_start:smali.index("\n", msig_start)]
    if "call(Lluaj/LuaValue;Lluaj/LuaValue;)Lluaj/LuaValue;" not in msig:
        raise PatchError(
            "BaseLib.smali: anchor sits in %r, not call() -- anchor drifted"
            % msig)
    loc = smali.index(".locals", msig_start)
    if smali[loc:smali.index("\n", loc)] != ".locals 2":
        raise PatchError(
            "BaseLib.smali: call() is %r, not '.locals 2' -- register frame "
            "changed, re-derive BASEIMPORT_BLOCK"
            % smali[loc:smali.index("\n", loc)])
    return replace_once(smali, BASEIMPORT_ANCHOR, BASEIMPORT_BLOCK,
                        "BaseLib.call import registration")


def transform_luavalue(smali: str) -> str:
    """Add the setuservalue() virtual slot stock 101.4 dropped (Pivot parity).

    Pivot's LuaValue.setuservalue stores the receiver on a looked-up
    JavaMethod; stock 101.4 has no userdata layer, and the porter mapped those
    calls to LuaValue.c1(), an empty hook. The ported JavaMethod /
    JavaMethod$Overload declare their own uservalue field and override this
    slot, so the JavaInstance binding calls dispatch to them again.
    """
    if LUAVALUE_SETUSERVALUE_MARK in smali:
        raise PatchError("LuaValue.smali: setuservalue already added (already patched?)")
    return smali.rstrip("\n") + "\n" + LUAVALUE_SETUSERVALUE



# ------------------------------------------------------- x86_64 disasm ---

DISASM_REL = "smali/android/ext/Script$disasm.smali"

# b3() prologue reorder: read the type (arg1) BEFORE the opcode (arg3), so
# the x86_64 branch can take arg3 as a hex string without the stock D(3)
# int conversion throwing on a non-numeric string first. Register
# expectations of the stock branches are preserved: v2 = opcode int,
# v3 = 1, v4 = type, addr wide in v0/v1.
DISASM_PROLOGUE_ANCHOR = """    const/4 v2, 0x3

    invoke-virtual {p1, v2}, Lluaj/Varargs;->D(I)I

    move-result v2

    const/4 v3, 0x1

    invoke-virtual {p1, v3}, Lluaj/Varargs;->D(I)I

    move-result v4"""

DISASM_PROLOGUE_NEW = """    const/4 v3, 0x1

    invoke-virtual {p1, v3}, Lluaj/Varargs;->D(I)I

    move-result v4

    const/4 v5, 0x7

    if-eq v4, v5, :cond_x86

    const/4 v2, 0x3

    invoke-virtual {p1, v2}, Lluaj/Varargs;->D(I)I

    move-result v2"""

DISASM_X86_BLOCK = """    :cond_x86
    sget-object v2, Lluaj/LuaValue;->c:Lluaj/LuaValue;

    const/4 v3, 0x3

    invoke-virtual {p1, v3, v2}, Lluaj/Varargs;->d0(ILluaj/LuaValue;)Lluaj/LuaValue;

    move-result-object v2

    instance-of v3, v2, Lluaj/LuaString;

    if-eqz v3, :x86_int

    check-cast v2, Lluaj/LuaString;

    invoke-virtual {v2}, Lluaj/LuaValue;->g0()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/disasm/X86Disasm;->disasmHex(JLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :x86_done

    :x86_int
    const/4 v3, 0x3

    invoke-virtual {p1, v3}, Lluaj/Varargs;->D(I)I

    move-result v2

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/disasm/X86Disasm;->disasmInt(JI)Ljava/lang/String;

    move-result-object v0

    :x86_done
    if-eqz v0, :x86_unavailable

    invoke-static {v0}, Lluaj/LuaString;->K2(Ljava/lang/String;)Lluaj/LuaString;

    move-result-object p1

    return-object p1

    :x86_unavailable
    const/4 v3, 0x1

    const-string v0, "gg.disasm"

    const-string v1, "x86_64 disassembler unavailable"

    invoke-static {v3, v0, v1}, Lluaj/LuaValue;->l0(ILjava/lang/String;Ljava/lang/String;)Lluaj/LuaValue;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;"""

DISASM_COND0_ANCHOR = """    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;"""


def transform_disasm_x86(smali: str) -> str:
    """Add the ASM_X86_64 (type 7) branch to Script$disasm.b3, once."""
    if ":cond_x86" in smali:
        return smali
    smali = replace_once(smali, DISASM_PROLOGUE_ANCHOR, DISASM_PROLOGUE_NEW,
                         "disasm x86 prologue")
    smali = replace_once(smali, DISASM_COND0_ANCHOR, DISASM_X86_BLOCK,
                         "disasm x86 branch")
    return smali


DISASM_CONST_ANCHOR = """    const-string v0, "ASM_ARM64"

    const/4 v1, 0x6

    invoke-static {p1, p0, v0, v1}, Landroid/ext/Script;->P3(Ljava/util/ArrayList;Lluaj/LuaTable;Ljava/lang/String;I)V"""

DISASM_CONST_NEW = DISASM_CONST_ANCHOR + """

    const-string v0, "ASM_X86_64"

    const/4 v1, 0x7

    invoke-static {p1, p0, v0, v1}, Landroid/ext/Script;->P3(Ljava/util/ArrayList;Lluaj/LuaTable;Ljava/lang/String;I)V"""


def transform_disasm_const(smali: str) -> str:
    """Register gg.ASM_X86_64 = 7 beside the other ASM constants, once."""
    if "ASM_X86_64" in smali:
        return smali
    return replace_once(smali, DISASM_CONST_ANCHOR, DISASM_CONST_NEW,
                        "ASM_X86_64 constant")


def apply(tree: Path, ids) -> None:
    """install() + all smali transforms, the set cli._patch calls.

    copy_smali (and with it copy_luajava) has already run by this point, so the
    class the wiring references is in the tree; if it is not, wiring it would
    leave a dangling descriptor, so that is refused rather than built.
    """
    install(tree, ids)
    if not (tree / LUAJAVA_CLASS_REL).is_file():
        raise PatchError(f"{LUAJAVA_CLASS_REL} missing: cannot wire LuajavaLib")
    if not (tree / BASEIMPORT_CLASS_REL).is_file():
        raise PatchError(f"{BASEIMPORT_CLASS_REL} missing: cannot wire import")
    write(tree, SCRIPT_REL, transform_luajava(read(tree, SCRIPT_REL)))
    write(tree, SCRIPT_REL, transform_m3_capture(read(tree, SCRIPT_REL)))
    write(tree, SCRIPT_REL, transform_script(read(tree, SCRIPT_REL)))
    write(tree, SCRIPT_THREAD_REL,
          transform_script_thread(read(tree, SCRIPT_THREAD_REL)))
    write(tree, SCRIPT_THREAD_REL,
          transform_agent_end_dialog(read(tree, SCRIPT_THREAD_REL)))
    write(tree, W3_REL, transform_w3_guard(read(tree, W3_REL)))
    write(tree, BASELIB_REL, transform_baseimport(read(tree, BASELIB_REL)))
    write(tree, LUAVALUE_REL, transform_luavalue(read(tree, LUAVALUE_REL)))
    write(tree, SCRIPT_REL, transform_link_lua(read(tree, SCRIPT_REL)))
    write(tree, SCRIPT_REL, transform_disasm_const(read(tree, SCRIPT_REL)))
    write(tree, DISASM_REL, transform_disasm_x86(read(tree, DISASM_REL)))
    write(tree, HELP_REL, transform_help(read(tree, HELP_REL), ids))
    write(tree, R_HELP_REL, transform_r_help(read(tree, R_HELP_REL), ids))


def tree_files() -> list:
    """Tree-relative paths a completed apply must have produced."""
    return [f"{TREE_SMALI}/{rel}" for rel in templates()]

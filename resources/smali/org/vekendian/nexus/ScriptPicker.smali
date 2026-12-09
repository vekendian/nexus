.class public Lorg/vekendian/nexus/ScriptPicker;
.super Landroid/app/Activity;
.source "ScriptPicker.java"

# A result proxy for the execute dialog's SAF mode.
#
# Same reason as ModulePicker: GameGuardian's activities are singleInstance, so
# a picker started from one can never deliver its result back. This activity
# has the default launch mode, opens the folder picker on its own behalf, hands
# the chosen tree to ScriptPick (which resolves it to a directory before this
# activity finishes, while the grant is still live), and closes.
#
# One shape: OPEN_DOCUMENT_TREE (0x4e5a). The dialog asks for the folder that
# holds the script, and the script itself is then picked inside it with
# GameGuardian's own "..." browser, so there is no document pick here.
#
# Theme comes from the manifest. It must be opaque: a translucent proxy lets the
# singleInstance host resume before the result arrives.

.method public constructor <init>()V
    .registers 1

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .registers 5

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.OPEN_DOCUMENT_TREE"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    # 0x4e5a: one above the module picker's 0x4e58, so the two results can
    # never be mistaken for each other by the shared host dispatch.
    const/16 v1, 0x4e5a

    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method protected onActivityResult(IILandroid/content/Intent;)V
    # this + two ints + Intent = 4 parameter registers, so .registers 8 leaves
    # v0..v3 as locals (p0 = v4 .. p3 = v7).
    .registers 8

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    # Equality, not a negated jump: a mismatch sent a tree result straight to
    # finish() and the folder was silently dropped. Anything that is not this
    # request, a success, with data, falls through to finish() untouched.
    const/16 v0, 0x4e5a

    if-ne p1, v0, :sp_finish

    if-eqz p2, :sp_finish

    if-eqz p3, :sp_finish

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :sp_finish

    # Maps the tree to a real directory and hands it back to the dialog.
    # Nothing is executed here.
    invoke-static {p0, v0}, Lorg/vekendian/nexus/saf/ScriptPick;->folder(Landroid/app/Activity;Landroid/net/Uri;)V

    :sp_finish
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

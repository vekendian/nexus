.class public Lorg/vekendian/nexus/ScriptPicker;
.super Landroid/app/Activity;
.source "ScriptPicker.java"

# A result proxy for the execute dialog's SAF mode.
#
# Same reason as ModulePicker: GameGuardian's activities are singleInstance, so
# a picker started from one can never deliver its result back. This activity
# has the default launch mode, opens the picker on its own behalf, hands the
# chosen thing to ScriptPick (which resolves it before this activity finishes,
# while the grant is still live), and closes.
#
# Two shapes: a single OPEN_DOCUMENT (0x4e59) for a self-contained script, and
# an OPEN_DOCUMENT_TREE (0x4e5a) for a source tree whose main.lua loads
# siblings. SafMode's "nexus.saf.folder" extra picks one.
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

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "nexus.saf.folder"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :sp_file

    # Folder mode: the chosen tree is mapped to a real directory and shown in
    # the dialog. The main script is picked separately with the stock "..."
    # browser; Run executes it from that real path.
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.OPEN_DOCUMENT_TREE"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/16 v1, 0x4e5a

    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void

    :sp_file
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.OPEN_DOCUMENT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    # Any document, not just a MIME type: providers disagree about what a .lua
    # file is, and DocumentsUI only shows files whose type matches the filter.
    const-string v1, "*/*"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "android.intent.category.OPENABLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    # 0x4e59: one above the module picker's 0x4e58, so the two results can
    # never be mistaken for each other by the shared host dispatch.
    const/16 v1, 0x4e59

    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method

.method protected onActivityResult(IILandroid/content/Intent;)V
    # this + two ints + Intent = 4 parameter registers, so .registers 8 leaves
    # v0..v3 as locals (p0 = v4 .. p3 = v7).
    .registers 8

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    const/16 v0, 0x4e5a

    if-ne p1, v0, :sp_tree

    const/16 v0, 0x4e59

    if-ne p1, v0, :sp_finish

    if-eqz p2, :sp_finish

    if-eqz p3, :sp_finish

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :sp_finish

    # Resolves and runs the document. The read has to happen before finish()
    # releases the temporary grant.
    invoke-static {p0, v0}, Lorg/vekendian/nexus/saf/ScriptPick;->picked(Landroid/app/Activity;Landroid/net/Uri;)V

    goto :sp_finish

    :sp_tree
    if-eqz p2, :sp_finish

    if-eqz p3, :sp_finish

    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :sp_finish

    # Maps the tree to a real directory and hands the path back to the dialog
    # for display. Nothing is executed here.
    invoke-static {p0, v0}, Lorg/vekendian/nexus/saf/ScriptPick;->folder(Landroid/app/Activity;Landroid/net/Uri;)V

    :sp_finish
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

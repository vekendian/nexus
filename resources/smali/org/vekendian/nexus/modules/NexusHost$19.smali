.class Lorg/vekendian/nexus/modules/NexusHost$19;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->askReplace(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

.field final synthetic val$ui:Landroid/content/Context;

.field final synthetic val$uri:Landroid/net/Uri;


# direct methods
.method constructor <init>(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;Landroid/net/Uri;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1561
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$ui:Landroid/content/Context;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$uri:Landroid/net/Uri;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 1563
    new-instance v0, Landroid/app/AlertDialog$Builder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$ui:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$ui:Landroid/content/Context;

    const-string v2, "nexus_str_module_replace_title"

    const-string v3, "Replace this module?"

    .line 1564
    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->access$1200(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$ui:Landroid/content/Context;

    .line 1568
    iget-object v2, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {v2}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v2

    .line 1569
    iget-object v3, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    if-nez v2, :cond_2a

    .line 1568
    invoke-virtual {v3}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_2e

    .line 1569
    :cond_2a
    invoke-virtual {v3}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v2

    :goto_2e
    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v2, v3, v4

    .line 1566
    const-string v2, "nexus_str_module_replace_msg"

    const-string v4, "%1$s is already installed. Replace it with the picked file?"

    invoke-static {v1, v2, v4, v3}, Lorg/vekendian/nexus/modules/NexusHost;->access$1500(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$ui:Landroid/content/Context;

    const-string v2, "nexus_str_module_replace"

    const-string v3, "Replace"

    .line 1570
    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->access$1200(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$19$1;

    iget-object v3, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$uri:Landroid/net/Uri;

    iget-object v4, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-direct {v2, p0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost$19$1;-><init>(Lorg/vekendian/nexus/modules/NexusHost$19;Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/high16 v1, 0x1040000

    const/4 v2, 0x0

    .line 1577
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 1578
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 1579
    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$19;->val$ui:Landroid/content/Context;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$1600(Landroid/content/Context;Landroid/app/AlertDialog;)V

    return-void
.end method

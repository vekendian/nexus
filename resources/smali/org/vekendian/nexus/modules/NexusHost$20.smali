.class Lorg/vekendian/nexus/modules/NexusHost$20;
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

    .line 1715
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$ui:Landroid/content/Context;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$uri:Landroid/net/Uri;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 1717
    new-instance v0, Landroid/app/AlertDialog$Builder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$ui:Landroid/content/Context;

    invoke-direct {v0, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$ui:Landroid/content/Context;

    const-string v2, "nexus_str_module_replace_title"

    const-string v3, "Replace this module?"

    .line 1718
    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->access$1300(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$ui:Landroid/content/Context;

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    .line 1722
    iget-object v3, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {v3}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_2d

    iget-object v3, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {v3}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_33

    .line 1723
    :cond_2d
    iget-object v3, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$existing:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {v3}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v3

    :goto_33
    const/4 v4, 0x0

    aput-object v3, v2, v4

    const-string v3, "nexus_str_module_replace_msg"

    const-string v4, "%1$s is already installed. Replace it with the picked file?"

    .line 1720
    invoke-static {v1, v3, v4, v2}, Lorg/vekendian/nexus/modules/NexusHost;->access$1600(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$ui:Landroid/content/Context;

    const-string v2, "nexus_str_module_replace"

    const-string v3, "Replace"

    .line 1724
    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->access$1300(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$20$1;

    invoke-direct {v2, p0}, Lorg/vekendian/nexus/modules/NexusHost$20$1;-><init>(Lorg/vekendian/nexus/modules/NexusHost$20;)V

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/high16 v1, 0x1040000

    const/4 v2, 0x0

    .line 1731
    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 1732
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    .line 1733
    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$20;->val$ui:Landroid/content/Context;

    invoke-static {v1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$1700(Landroid/content/Context;Landroid/app/AlertDialog;)V

    return-void
.end method

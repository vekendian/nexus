.class Lorg/vekendian/nexus/modules/NexusHost$15;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->showModuleDetail(Lorg/vekendian/nexus/api/ModuleInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$holder:[Landroid/app/AlertDialog;

.field final synthetic val$s:Lorg/vekendian/nexus/api/ModuleInfo;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/api/ModuleInfo;[Landroid/app/AlertDialog;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1537
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$15;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$15;->val$holder:[Landroid/app/AlertDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 5

    const/4 p1, 0x0

    .line 1540
    :try_start_1
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$1000()Lorg/vekendian/nexus/api/NexusExecutor;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$15;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {v1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lorg/vekendian/nexus/modules/NexusHost$15;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {v2}, Lorg/vekendian/nexus/api/ModuleInfo;->autostart()Z

    move-result v2

    if-nez v2, :cond_15

    const/4 v2, 0x1

    goto :goto_16

    :cond_15
    const/4 v2, 0x0

    :goto_16
    invoke-interface {v0, v1, v2}, Lorg/vekendian/nexus/api/NexusExecutor;->setAutostart(Ljava/lang/String;Z)Z
    :try_end_19
    .catchall {:try_start_1 .. :try_end_19} :catchall_1a

    goto :goto_33

    :catchall_1a
    move-exception v0

    .line 1542
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "setAutostart failed: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 1544
    :goto_33
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$15;->val$holder:[Landroid/app/AlertDialog;

    aget-object p1, v0, p1

    if-eqz p1, :cond_3c

    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    .line 1545
    :cond_3c
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->rerender()V

    .line 1546
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$15;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1100(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object p1

    if-eqz p1, :cond_4e

    .line 1548
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1200(Lorg/vekendian/nexus/api/ModuleInfo;)V

    :cond_4e
    return-void
.end method

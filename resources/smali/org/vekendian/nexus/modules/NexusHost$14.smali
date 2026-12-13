.class Lorg/vekendian/nexus/modules/NexusHost$14;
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

    .line 1365
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$holder:[Landroid/app/AlertDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 1368
    :try_start_0
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$900()Lorg/vekendian/nexus/api/NexusExecutor;

    move-result-object p1

    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {v0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {v1}, Lorg/vekendian/nexus/api/ModuleInfo;->autostart()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-interface {p1, v0, v1}, Lorg/vekendian/nexus/api/NexusExecutor;->setAutostart(Ljava/lang/String;Z)Z
    :try_end_15
    .catchall {:try_start_0 .. :try_end_15} :catchall_16

    goto :goto_2c

    :catchall_16
    move-exception p1

    .line 1370
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "setAutostart failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 1372
    :goto_2c
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$holder:[Landroid/app/AlertDialog;

    const/4 v0, 0x0

    aget-object p1, p1, v0

    if-eqz p1, :cond_36

    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    .line 1373
    :cond_36
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->rerender()V

    .line 1374
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$s:Lorg/vekendian/nexus/api/ModuleInfo;

    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1000(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object p1

    if-eqz p1, :cond_48

    .line 1376
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1100(Lorg/vekendian/nexus/api/ModuleInfo;)V

    :cond_48
    return-void
.end method

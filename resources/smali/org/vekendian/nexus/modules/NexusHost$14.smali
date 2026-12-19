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

.field final synthetic val$path:Ljava/lang/String;

.field final synthetic val$running:Z


# direct methods
.method constructor <init>(ZLjava/lang/String;[Landroid/app/AlertDialog;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1513
    iput-boolean p1, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$running:Z

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$path:Ljava/lang/String;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$holder:[Landroid/app/AlertDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 1516
    :try_start_0
    iget-boolean p1, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$running:Z

    if-eqz p1, :cond_e

    .line 1517
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$1000()Lorg/vekendian/nexus/api/NexusExecutor;

    move-result-object p1

    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$path:Ljava/lang/String;

    invoke-interface {p1, v0}, Lorg/vekendian/nexus/api/NexusExecutor;->stop(Ljava/lang/String;)V

    goto :goto_31

    .line 1519
    :cond_e
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$1000()Lorg/vekendian/nexus/api/NexusExecutor;

    move-result-object p1

    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$path:Ljava/lang/String;

    invoke-interface {p1, v0}, Lorg/vekendian/nexus/api/NexusExecutor;->run(Ljava/lang/String;)Z
    :try_end_17
    .catchall {:try_start_0 .. :try_end_17} :catchall_18

    goto :goto_31

    :catchall_18
    move-exception p1

    .line 1522
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "module action failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 1524
    :goto_31
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$holder:[Landroid/app/AlertDialog;

    const/4 v0, 0x0

    aget-object p1, p1, v0

    if-eqz p1, :cond_3b

    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    .line 1525
    :cond_3b
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->rerender()V

    .line 1526
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$14;->val$path:Ljava/lang/String;

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1100(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object p1

    if-eqz p1, :cond_49

    .line 1528
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1200(Lorg/vekendian/nexus/api/ModuleInfo;)V

    :cond_49
    return-void
.end method

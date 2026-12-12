.class Lorg/vekendian/nexus/modules/JavaGuiCleanup$2;
.super Ljava/lang/Object;
.source "JavaGuiCleanup.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/JavaGuiCleanup;->sweepModuleWindows(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$windows:Ljava/util/List;

.field final synthetic val$wm:Landroid/view/WindowManager;


# direct methods
.method constructor <init>(Ljava/util/List;Landroid/view/WindowManager;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 323
    iput-object p1, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$2;->val$windows:Ljava/util/List;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$2;->val$wm:Landroid/view/WindowManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 325
    iget-object v0, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$2;->val$windows:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_21

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;

    .line 326
    invoke-static {v1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->access$200(Landroid/view/View;)Z

    move-result v2

    if-nez v2, :cond_19

    goto :goto_6

    .line 330
    :cond_19
    :try_start_19
    iget-object v2, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$2;->val$wm:Landroid/view/WindowManager;

    invoke-interface {v2, v1}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V
    :try_end_1e
    .catchall {:try_start_19 .. :try_end_1e} :catchall_1f

    goto :goto_6

    :catchall_1f
    nop

    goto :goto_6

    :cond_21
    return-void
.end method

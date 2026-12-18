.class Lorg/vekendian/nexus/modules/NexusToast$3;
.super Ljava/lang/Object;
.source "NexusToast.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusToast;->dismissWithAnimation(Landroid/view/View;Landroid/view/WindowManager;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$pill:Landroid/view/View;

.field final synthetic val$wm:Landroid/view/WindowManager;


# direct methods
.method constructor <init>(Landroid/view/WindowManager;Landroid/view/View;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 169
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusToast$3;->val$wm:Landroid/view/WindowManager;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusToast$3;->val$pill:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 172
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusToast$3;->val$wm:Landroid/view/WindowManager;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusToast$3;->val$pill:Landroid/view/View;

    invoke-interface {v0, v1}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V
    :try_end_7
    .catchall {:try_start_0 .. :try_end_7} :catchall_8

    goto :goto_9

    :catchall_8
    nop

    .line 174
    :goto_9
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusToast;->access$200()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusToast$3;->val$pill:Landroid/view/View;

    if-ne v0, v1, :cond_1b

    const/4 v0, 0x0

    .line 175
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusToast;->access$202(Landroid/view/View;)Landroid/view/View;

    .line 176
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusToast;->access$302(Landroid/os/Handler;)Landroid/os/Handler;

    .line 177
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusToast;->access$402(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    :cond_1b
    return-void
.end method

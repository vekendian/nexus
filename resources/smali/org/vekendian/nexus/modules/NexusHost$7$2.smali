.class Lorg/vekendian/nexus/modules/NexusHost$7$2;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost$7;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/modules/NexusHost$7;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/modules/NexusHost$7;)V
    .registers 2

    .line 632
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$7$2;->this$0:Lorg/vekendian/nexus/modules/NexusHost$7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .registers 2

    .line 636
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7$2;->this$0:Lorg/vekendian/nexus/modules/NexusHost$7;

    iget-object v0, v0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$decor:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    .line 637
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V
    :try_end_b
    .catchall {:try_start_0 .. :try_end_b} :catchall_c

    goto :goto_d

    :catchall_c
    nop

    .line 640
    :goto_d
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7$2;->this$0:Lorg/vekendian/nexus/modules/NexusHost$7;

    iget-object v0, v0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$dialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1e

    .line 641
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7$2;->this$0:Lorg/vekendian/nexus/modules/NexusHost$7;

    iget-object v0, v0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$dialog:Landroid/app/Dialog;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$100(Landroid/app/Dialog;)V

    :cond_1e
    return-void
.end method

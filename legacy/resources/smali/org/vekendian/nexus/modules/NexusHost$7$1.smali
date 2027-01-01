.class Lorg/vekendian/nexus/modules/NexusHost$7$1;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/Runnable;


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

    .line 616
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$7$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    .line 618
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$7;

    iget-object v0, v0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$dialog:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_11

    .line 619
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$7$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$7;

    iget-object v0, v0, Lorg/vekendian/nexus/modules/NexusHost$7;->val$dialog:Landroid/app/Dialog;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$100(Landroid/app/Dialog;)V

    :cond_11
    return-void
.end method

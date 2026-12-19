.class Lorg/vekendian/nexus/modules/NexusHost$28;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->refreshWorkersSummary()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$root:Landroid/view/View;

.field final synthetic val$workers:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Landroid/content/Context;Landroid/view/View;Landroid/widget/TextView;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 4159
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$28;->val$context:Landroid/content/Context;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$28;->val$root:Landroid/view/View;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/NexusHost$28;->val$workers:Landroid/widget/TextView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 4161
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$28;->val$context:Landroid/content/Context;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$2800(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 4162
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$2900(Ljava/util/List;)V

    .line 4163
    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$28;->val$root:Landroid/view/View;

    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$28$1;

    invoke-direct {v2, p0, v0}, Lorg/vekendian/nexus/modules/NexusHost$28$1;-><init>(Lorg/vekendian/nexus/modules/NexusHost$28;Ljava/util/List;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

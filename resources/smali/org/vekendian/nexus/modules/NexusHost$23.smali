.class Lorg/vekendian/nexus/modules/NexusHost$23;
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

    .line 1901
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$context:Landroid/content/Context;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$root:Landroid/view/View;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$workers:Landroid/widget/TextView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 1903
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$context:Landroid/content/Context;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$2300(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 1904
    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$root:Landroid/view/View;

    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$23$1;

    iget-object v3, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$workers:Landroid/widget/TextView;

    iget-object v4, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$context:Landroid/content/Context;

    invoke-direct {v2, p0, v0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost$23$1;-><init>(Lorg/vekendian/nexus/modules/NexusHost$23;Ljava/util/List;Landroid/widget/TextView;Landroid/content/Context;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

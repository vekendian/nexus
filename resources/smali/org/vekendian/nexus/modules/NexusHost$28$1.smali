.class Lorg/vekendian/nexus/modules/NexusHost$28$1;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost$28;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/modules/NexusHost$28;

.field final synthetic val$attached:Ljava/util/List;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/modules/NexusHost$28;Ljava/util/List;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 4120
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$28$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$28;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$28$1;->val$attached:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 7

    .line 4122
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$28$1;->val$attached:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1d

    .line 4123
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$28$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$28;

    iget-object v0, v0, Lorg/vekendian/nexus/modules/NexusHost$28;->val$workers:Landroid/widget/TextView;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/NexusHost$28$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$28;

    iget-object v2, v2, Lorg/vekendian/nexus/modules/NexusHost$28;->val$context:Landroid/content/Context;

    const-string v3, "nexus_str_search_no_workers"

    const-string v4, "No workers attached"

    invoke-static {v2, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->access$1300(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_3f

    .line 4127
    :cond_1d
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$28$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$28;

    iget-object v0, v0, Lorg/vekendian/nexus/modules/NexusHost$28;->val$workers:Landroid/widget/TextView;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/NexusHost$28$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$28;

    iget-object v2, v2, Lorg/vekendian/nexus/modules/NexusHost$28;->val$context:Landroid/content/Context;

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    iget-object v4, p0, Lorg/vekendian/nexus/modules/NexusHost$28$1;->val$attached:Ljava/util/List;

    .line 4129
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    aput-object v4, v3, v1

    const-string v4, "nexus_str_search_workers_attached"

    const-string v5, "%1$d workers attached"

    .line 4127
    invoke-static {v2, v4, v5, v3}, Lorg/vekendian/nexus/modules/NexusHost;->access$1600(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4131
    :goto_3f
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$28$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$28;

    iget-object v0, v0, Lorg/vekendian/nexus/modules/NexusHost$28;->val$workers:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    return-void
.end method

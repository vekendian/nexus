.class Lorg/vekendian/nexus/modules/NexusHost$23$1;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost$23;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/modules/NexusHost$23;

.field final synthetic val$attached:Ljava/util/List;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$workers:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/modules/NexusHost$23;Ljava/util/List;Landroid/widget/TextView;Landroid/content/Context;)V
    .registers 5
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            null,
            null,
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1904
    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->val$attached:Ljava/util/List;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->val$workers:Landroid/widget/TextView;

    iput-object p4, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->val$context:Landroid/content/Context;

    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->this$0:Lorg/vekendian/nexus/modules/NexusHost$23;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 7

    .line 1906
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->val$attached:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    .line 1911
    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->val$workers:Landroid/widget/TextView;

    const/4 v2, 0x0

    if-eqz v0, :cond_19

    .line 1907
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->val$context:Landroid/content/Context;

    const-string v3, "nexus_str_search_no_workers"

    const-string v4, "No workers attached"

    invoke-static {v0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->access$1200(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_35

    .line 1911
    :cond_19
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->val$context:Landroid/content/Context;

    iget-object v3, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->val$attached:Ljava/util/List;

    .line 1913
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    aput-object v3, v4, v2

    .line 1911
    const-string v3, "nexus_str_search_workers_attached"

    const-string v5, "%1$d workers attached"

    invoke-static {v0, v3, v5, v4}, Lorg/vekendian/nexus/modules/NexusHost;->access$1500(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1915
    :goto_35
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$23$1;->val$workers:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setVisibility(I)V

    return-void
.end method

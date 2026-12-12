.class Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;
.super Ljava/lang/Object;
.source "JavaGuiCleanup.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/JavaGuiCleanup;->cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$dialogs:Ljava/util/ArrayList;

.field final synthetic val$loaders:Ljava/util/ArrayList;

.field final synthetic val$views:Ljava/util/ArrayList;


# direct methods
.method constructor <init>(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 200
    iput-object p1, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;->val$dialogs:Ljava/util/ArrayList;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;->val$views:Ljava/util/ArrayList;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;->val$loaders:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .line 202
    iget-object v0, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;->val$dialogs:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_6
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 204
    :try_start_10
    instance-of v2, v1, Landroid/app/Dialog;

    if-eqz v2, :cond_6

    .line 205
    check-cast v1, Landroid/app/Dialog;

    invoke-virtual {v1}, Landroid/app/Dialog;->dismiss()V
    :try_end_19
    .catchall {:try_start_10 .. :try_end_19} :catchall_1a

    goto :goto_6

    :catchall_1a
    nop

    goto :goto_6

    .line 211
    :cond_1c
    iget-object v0, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;->val$views:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_22
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_38

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    .line 212
    aget-object v2, v1, v2

    const/4 v3, 0x1

    aget-object v1, v1, v3

    invoke-static {v2, v1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->access$000(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_22

    .line 214
    :cond_38
    iget-object v0, p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;->val$loaders:Ljava/util/ArrayList;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->access$100(Ljava/util/List;)V

    return-void
.end method

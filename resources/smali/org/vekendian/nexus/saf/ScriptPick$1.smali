.class Lorg/vekendian/nexus/saf/ScriptPick$1;
.super Ljava/lang/Object;
.source "ScriptPick.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/saf/ScriptPick;->picked(Landroid/app/Activity;Landroid/net/Uri;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$app:Landroid/content/Context;

.field final synthetic val$source:Ljava/lang/String;


# direct methods
.method constructor <init>(Ljava/lang/String;Landroid/content/Context;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 64
    iput-object p1, p0, Lorg/vekendian/nexus/saf/ScriptPick$1;->val$source:Ljava/lang/String;

    iput-object p2, p0, Lorg/vekendian/nexus/saf/ScriptPick$1;->val$app:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    const/4 v0, 0x1

    .line 67
    :try_start_1
    invoke-static {}, Lorg/vekendian/nexus/saf/ScriptPick;->access$000()Lorg/vekendian/nexus/link/LinkLua;

    move-result-object v1

    iget-object v2, p0, Lorg/vekendian/nexus/saf/ScriptPick$1;->val$source:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lorg/vekendian/nexus/link/LinkLua;->run(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    iget-object v1, p0, Lorg/vekendian/nexus/saf/ScriptPick$1;->val$app:Landroid/content/Context;

    const-string v2, "Script finished"

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/saf/ScriptPick;->access$100(Landroid/content/Context;Ljava/lang/String;Z)V
    :try_end_12
    .catch Lorg/vekendian/nexus/link/LinkBusy; {:try_start_1 .. :try_end_12} :catch_2f
    .catchall {:try_start_1 .. :try_end_12} :catchall_13

    goto :goto_53

    :catchall_13
    move-exception v1

    .line 74
    iget-object v2, p0, Lorg/vekendian/nexus/saf/ScriptPick$1;->val$app:Landroid/content/Context;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Script error: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v1}, Lorg/vekendian/nexus/saf/ScriptPick;->access$200(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1, v0}, Lorg/vekendian/nexus/saf/ScriptPick;->access$100(Landroid/content/Context;Ljava/lang/String;Z)V

    goto :goto_53

    :catch_2f
    move-exception v1

    .line 70
    iget-object v2, p0, Lorg/vekendian/nexus/saf/ScriptPick$1;->val$app:Landroid/content/Context;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Script running: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    iget-object v4, v1, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_47

    const-string v1, "unnamed"

    goto :goto_49

    :cond_47
    iget-object v1, v1, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    :goto_49
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 70
    invoke-static {v2, v1, v0}, Lorg/vekendian/nexus/saf/ScriptPick;->access$100(Landroid/content/Context;Ljava/lang/String;Z)V

    :goto_53
    return-void
.end method

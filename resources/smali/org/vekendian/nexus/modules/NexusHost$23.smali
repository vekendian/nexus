.class Lorg/vekendian/nexus/modules/NexusHost$23;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->showThemePicker(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 3633
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$context:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 6

    .line 3637
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$context:Landroid/content/Context;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$2000(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v0

    .line 3638
    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$context:Landroid/content/Context;

    const-string v2, "ui_mode"

    invoke-static {v1, v2, p2}, Lorg/vekendian/nexus/modules/NexusHost;->access$2100(Landroid/content/Context;Ljava/lang/String;I)V

    .line 3639
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "theme saved mode="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 3640
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 3641
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$context:Landroid/content/Context;

    instance-of p2, p1, Landroid/app/Activity;

    if-eqz p2, :cond_2f

    .line 3642
    check-cast p1, Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->recreate()V

    .line 3644
    :cond_2f
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$23;->val$context:Landroid/content/Context;

    const-string p2, "nexus_str_theme_applied"

    const-string v1, "Theme updated"

    invoke-static {p1, p2, v1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1300(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x1

    invoke-static {v0, p1, p2}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V
    :try_end_3d
    .catchall {:try_start_0 .. :try_end_3d} :catchall_3e

    goto :goto_57

    :catchall_3e
    move-exception p1

    .line 3648
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "theme apply failed: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3649
    invoke-static {p1}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 3648
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_57
    return-void
.end method

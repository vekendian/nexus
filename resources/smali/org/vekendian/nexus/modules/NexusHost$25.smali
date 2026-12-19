.class Lorg/vekendian/nexus/modules/NexusHost$25;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->showAccentPicker(Landroid/content/Context;)V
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

    .line 3950
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$25;->val$context:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .registers 6

    .line 3954
    :try_start_0
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$25;->val$context:Landroid/content/Context;

    const-string v1, "accent_mode"

    invoke-static {v0, v1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->access$2100(Landroid/content/Context;Ljava/lang/String;I)V

    .line 3955
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$25;->val$context:Landroid/content/Context;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->accentMode(Landroid/content/Context;)I

    move-result v0

    .line 3956
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "accent saved mode="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " readback="

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " color=0x"

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$25;->val$context:Landroid/content/Context;

    .line 3960
    invoke-static {p2}, Lorg/vekendian/nexus/modules/NexusHost;->accentColor(Landroid/content/Context;)I

    move-result p2

    .line 3959
    invoke-static {p2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 3956
    invoke-static {p2}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 3961
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2200()V

    .line 3962
    iget-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$25;->val$context:Landroid/content/Context;

    instance-of v0, p2, Landroid/app/Activity;

    if-eqz v0, :cond_49

    .line 3963
    check-cast p2, Landroid/app/Activity;

    invoke-static {p2}, Lorg/vekendian/nexus/modules/NexusHost;->refreshPowerCardAccent(Landroid/app/Activity;)V

    .line 3965
    :cond_49
    iget-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$25;->val$context:Landroid/content/Context;

    const-string v0, "nexus_str_accent_applied"

    const-string v1, "Accent updated"

    invoke-static {p2, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1300(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {p2, v0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    .line 3974
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    .line 3975
    iget-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$25;->val$context:Landroid/content/Context;

    instance-of v0, p2, Landroid/app/Activity;

    if-eqz v0, :cond_7f

    .line 3976
    check-cast p2, Landroid/app/Activity;

    invoke-virtual {p2}, Landroid/app/Activity;->recreate()V
    :try_end_65
    .catchall {:try_start_0 .. :try_end_65} :catchall_66

    goto :goto_7f

    :catchall_66
    move-exception p2

    .line 3979
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "accent apply failed: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3980
    invoke-static {p2}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 3979
    invoke-static {p2}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 3982
    :cond_7f
    :goto_7f
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method

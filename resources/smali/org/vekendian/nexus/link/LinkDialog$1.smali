.class Lorg/vekendian/nexus/link/LinkDialog$1;
.super Ljava/lang/Object;
.source "LinkDialog.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/link/LinkDialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/link/LinkDialog;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/link/LinkDialog;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 57
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$1;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 59
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$1;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$000(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/widget/TextView;

    move-result-object v0

    if-eqz v0, :cond_19

    .line 60
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$1;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    .line 61
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$000(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/widget/TextView;

    move-result-object v0

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog$1;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkDialog;->access$100(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;

    move-result-object v1

    const/16 v2, 0x96

    .line 60
    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusAnim;->fadeOutHide(Landroid/view/View;Landroid/content/Context;I)V

    :cond_19
    return-void
.end method

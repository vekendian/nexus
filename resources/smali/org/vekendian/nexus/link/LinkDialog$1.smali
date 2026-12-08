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

    .line 56
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$1;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 3

    .line 58
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$1;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$000(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/widget/TextView;

    move-result-object v0

    if-eqz v0, :cond_13

    .line 59
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$1;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$000(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/widget/TextView;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_13
    return-void
.end method

.class Lorg/vekendian/nexus/link/LinkDialog$10;
.super Ljava/lang/Object;
.source "LinkDialog.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkDialog;->actionButton(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)Landroid/widget/Button;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/link/LinkDialog;

.field final synthetic val$action:Ljava/lang/Runnable;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/Runnable;)V
    .registers 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 415
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkDialog$10;->val$action:Ljava/lang/Runnable;

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$10;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 417
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$10;->val$action:Ljava/lang/Runnable;

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void
.end method

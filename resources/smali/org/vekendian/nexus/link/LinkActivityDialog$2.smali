.class Lorg/vekendian/nexus/link/LinkActivityDialog$2;
.super Ljava/lang/Object;
.source "LinkActivityDialog.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkActivityDialog;->build()Landroid/widget/LinearLayout;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/link/LinkActivityDialog;)V
    .registers 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 123
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$2;->this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 125
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$2;->this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->access$100(Lorg/vekendian/nexus/link/LinkActivityDialog;)Landroid/app/AlertDialog;

    move-result-object p1

    if-eqz p1, :cond_11

    .line 126
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$2;->this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->access$100(Lorg/vekendian/nexus/link/LinkActivityDialog;)Landroid/app/AlertDialog;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    :cond_11
    return-void
.end method

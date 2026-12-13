.class Lorg/vekendian/nexus/link/LinkActivityDialog$1;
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

    .line 104
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$1;->this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 106
    invoke-static {}, Lorg/vekendian/nexus/link/LinkActivity;->clear()V

    .line 107
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$1;->this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkActivityDialog;->access$000(Lorg/vekendian/nexus/link/LinkActivityDialog;)V

    return-void
.end method

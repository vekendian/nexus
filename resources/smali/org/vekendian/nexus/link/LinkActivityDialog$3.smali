.class Lorg/vekendian/nexus/link/LinkActivityDialog$3;
.super Ljava/lang/Object;
.source "LinkActivityDialog.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkActivityDialog;->row(Lorg/vekendian/nexus/link/LinkActivity$Entry;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

.field final synthetic val$entry:Lorg/vekendian/nexus/link/LinkActivity$Entry;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/link/LinkActivityDialog;Lorg/vekendian/nexus/link/LinkActivity$Entry;)V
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

    .line 207
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$3;->val$entry:Lorg/vekendian/nexus/link/LinkActivity$Entry;

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$3;->this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    .line 209
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$3;->this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$3;->val$entry:Lorg/vekendian/nexus/link/LinkActivity$Entry;

    invoke-static {p1, v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->access$200(Lorg/vekendian/nexus/link/LinkActivityDialog;Lorg/vekendian/nexus/link/LinkActivity$Entry;)V

    return-void
.end method

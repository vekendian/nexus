.class Lorg/vekendian/nexus/link/LinkActivityDialog$4;
.super Ljava/lang/Object;
.source "LinkActivityDialog.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkActivityDialog;->detail(Lorg/vekendian/nexus/link/LinkActivity$Entry;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

.field final synthetic val$detailDialog:Landroid/app/AlertDialog;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/link/LinkActivityDialog;Landroid/app/AlertDialog;)V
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

    .line 281
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$4;->val$detailDialog:Landroid/app/AlertDialog;

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$4;->this$0:Lorg/vekendian/nexus/link/LinkActivityDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 283
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkActivityDialog$4;->val$detailDialog:Landroid/app/AlertDialog;

    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    return-void
.end method

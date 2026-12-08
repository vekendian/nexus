.class Lorg/vekendian/nexus/link/LinkDialog$3;
.super Ljava/lang/Object;
.source "LinkDialog.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkDialog;->build()Landroid/widget/LinearLayout;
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

    .line 166
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$3;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 2

    .line 168
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$3;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkDialog;->access$300(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/app/AlertDialog;

    move-result-object p1

    if-eqz p1, :cond_11

    .line 169
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$3;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkDialog;->access$300(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/app/AlertDialog;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/AlertDialog;->dismiss()V

    :cond_11
    return-void
.end method

.class Lorg/vekendian/nexus/debug/DebugHost$7;
.super Ljava/lang/Object;
.source "DebugHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/debug/DebugHost;->showAddDialog(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$len:[I

.field final synthetic val$lenButton:Landroid/widget/Button;


# direct methods
.method constructor <init>([ILandroid/widget/Button;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 288
    iput-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$7;->val$len:[I

    iput-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$7;->val$lenButton:Landroid/widget/Button;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 7

    .line 290
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$7;->val$len:[I

    const/4 v0, 0x0

    aget v1, p1, v0

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-ne v1, v3, :cond_a

    goto :goto_15

    :cond_a
    const/4 v4, 0x4

    if-ne v1, v2, :cond_f

    const/4 v2, 0x4

    goto :goto_15

    :cond_f
    if-ne v1, v4, :cond_14

    const/16 v2, 0x8

    goto :goto_15

    :cond_14
    const/4 v2, 0x1

    :goto_15
    aput v2, p1, v0

    .line 291
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$7;->val$lenButton:Landroid/widget/Button;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Len: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lorg/vekendian/nexus/debug/DebugHost$7;->val$len:[I

    aget v0, v2, v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

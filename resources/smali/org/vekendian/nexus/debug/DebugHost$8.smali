.class Lorg/vekendian/nexus/debug/DebugHost$8;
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
.field final synthetic val$backtrace:[Z

.field final synthetic val$btButton:Landroid/widget/Button;


# direct methods
.method constructor <init>([ZLandroid/widget/Button;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 296
    iput-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$8;->val$backtrace:[Z

    iput-object p2, p0, Lorg/vekendian/nexus/debug/DebugHost$8;->val$btButton:Landroid/widget/Button;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 4

    .line 298
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$8;->val$backtrace:[Z

    const/4 v0, 0x0

    aget-boolean v1, p1, v0

    xor-int/lit8 v1, v1, 0x1

    aput-boolean v1, p1, v0

    .line 299
    iget-object p1, p0, Lorg/vekendian/nexus/debug/DebugHost$8;->val$btButton:Landroid/widget/Button;

    iget-object v1, p0, Lorg/vekendian/nexus/debug/DebugHost$8;->val$backtrace:[Z

    aget-boolean v0, v1, v0

    if-eqz v0, :cond_14

    const-string v0, "on"

    goto :goto_16

    :cond_14
    const-string v0, "off"

    :goto_16
    const-string v1, "Backtrace: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

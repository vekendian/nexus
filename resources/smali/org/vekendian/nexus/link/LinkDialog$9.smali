.class Lorg/vekendian/nexus/link/LinkDialog$9;
.super Ljava/lang/Object;
.source "LinkDialog.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkDialog;->addUsagePrompt(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/vekendian/nexus/link/LinkDialog;

.field final synthetic val$value:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/link/LinkDialog;Landroid/widget/TextView;)V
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

    .line 389
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkDialog$9;->val$value:Landroid/widget/TextView;

    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$9;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 5

    .line 391
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$9;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog$9;->val$value:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "nexus_str_link_usage_copied"

    const-string v3, "Usage prompt copied"

    invoke-static {v0, v1, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->access$400(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.class Lorg/vekendian/nexus/link/LinkDialog$7;
.super Ljava/lang/Object;
.source "LinkDialog.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkDialog;->addToken(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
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
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010
        }
        names = {
            null
        }
    .end annotation

    .line 305
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$7;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 307
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$7;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$100(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->rotateToken(Landroid/content/Context;)Ljava/lang/String;

    .line 308
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$7;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$500(Lorg/vekendian/nexus/link/LinkDialog;)V

    .line 309
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$7;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    const-string v1, "nexus_str_link_rotated"

    const-string v2, "Token rotated"

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/link/LinkDialog;->access$600(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->access$700(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;)V

    return-void
.end method

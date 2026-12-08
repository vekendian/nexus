.class Lorg/vekendian/nexus/link/LinkDialog$2;
.super Ljava/lang/Object;
.source "LinkDialog.java"

# interfaces
.implements Ljava/lang/Runnable;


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

    .line 132
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$2;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    .line 134
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$2;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$100(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->newPort(Landroid/content/Context;)Z

    .line 135
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$2;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$200(Lorg/vekendian/nexus/link/LinkDialog;)V

    return-void
.end method

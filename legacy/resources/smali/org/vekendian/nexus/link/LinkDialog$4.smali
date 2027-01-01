.class Lorg/vekendian/nexus/link/LinkDialog$4;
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

    .line 155
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$4;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 157
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v0

    if-eqz v0, :cond_14

    .line 158
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$4;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$100(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->newPort(Landroid/content/Context;)Z

    goto :goto_21

    .line 160
    :cond_14
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$4;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$100(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->pickPort(Landroid/content/Context;)I

    .line 162
    :goto_21
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$4;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$500(Lorg/vekendian/nexus/link/LinkDialog;)V

    .line 163
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v0

    if-eqz v0, :cond_31

    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->port()I

    move-result v0

    goto :goto_3f

    .line 164
    :cond_31
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$4;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$100(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->rememberedPort(Landroid/content/Context;)I

    move-result v0

    .line 165
    :goto_3f
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog$4;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    if-lez v0, :cond_5a

    const-string v2, "nexus_str_link_port_changed"

    const-string v3, "New port: %1$s"

    .line 166
    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->access$600(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    .line 167
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v3, v4

    .line 166
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_62

    :cond_5a
    const-string v0, "nexus_str_link_not_listening"

    const-string v2, "Not listening"

    .line 168
    invoke-static {v1, v0, v2}, Lorg/vekendian/nexus/link/LinkDialog;->access$600(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 165
    :goto_62
    invoke-static {v1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$700(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;)V

    return-void
.end method

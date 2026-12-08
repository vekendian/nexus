.class Lorg/vekendian/nexus/link/LinkDialog$3;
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

    .line 142
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$3;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 6

    .line 144
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$3;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$200(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->newPort(Landroid/content/Context;)Z

    .line 145
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$3;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$300(Lorg/vekendian/nexus/link/LinkDialog;)V

    .line 146
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->port()I

    move-result v0

    .line 147
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkDialog$3;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    if-lez v0, :cond_31

    const-string v2, "nexus_str_link_port_changed"

    const-string v3, "New port: %1$s"

    .line 148
    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/link/LinkDialog;->access$400(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    .line 149
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v3, v4

    .line 148
    invoke-static {v2, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_39

    :cond_31
    const-string v0, "nexus_str_link_not_listening"

    const-string v2, "Not listening"

    .line 150
    invoke-static {v1, v0, v2}, Lorg/vekendian/nexus/link/LinkDialog;->access$400(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 147
    :goto_39
    invoke-static {v1, v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$500(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;)V

    return-void
.end method

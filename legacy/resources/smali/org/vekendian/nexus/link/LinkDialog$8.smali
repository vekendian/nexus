.class Lorg/vekendian/nexus/link/LinkDialog$8;
.super Ljava/lang/Object;
.source "LinkDialog.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/link/LinkDialog;->addWireless(Landroid/widget/LinearLayout;)Landroid/widget/TextView;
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

    .line 353
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkDialog$8;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 355
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$8;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$100(Lorg/vekendian/nexus/link/LinkDialog;)Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 356
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHost;->wireless(Landroid/content/Context;)Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    .line 357
    invoke-static {v0, v1}, Lorg/vekendian/nexus/link/LinkHost;->setWireless(Landroid/content/Context;Z)Z

    .line 358
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkDialog$8;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$500(Lorg/vekendian/nexus/link/LinkDialog;)V

    .line 359
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->problem()Ljava/lang/String;

    move-result-object v0

    .line 360
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkDialog$8;->this$0:Lorg/vekendian/nexus/link/LinkDialog;

    if-eqz v0, :cond_21

    goto :goto_33

    :cond_21
    if-eqz v1, :cond_26

    const-string v0, "nexus_str_link_wireless_on"

    goto :goto_28

    :cond_26
    const-string v0, "nexus_str_link_wireless_off"

    :goto_28
    if-eqz v1, :cond_2d

    const-string v1, "Wireless on (encrypted Wi-Fi)"

    goto :goto_2f

    :cond_2d
    const-string v1, "Wireless off (loopback only)"

    .line 361
    :goto_2f
    invoke-static {v2, v0, v1}, Lorg/vekendian/nexus/link/LinkDialog;->access$600(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 360
    :goto_33
    invoke-static {v2, v0}, Lorg/vekendian/nexus/link/LinkDialog;->access$700(Lorg/vekendian/nexus/link/LinkDialog;Ljava/lang/String;)V

    return-void
.end method

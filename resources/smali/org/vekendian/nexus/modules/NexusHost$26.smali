.class Lorg/vekendian/nexus/modules/NexusHost$26;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->installSearchParallel(Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .registers 1

    .line 4019
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    const/4 p1, 0x0

    .line 4021
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->access$2302(Z)Z

    .line 4022
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2400()V

    .line 4023
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2500()Landroid/widget/TextView;

    move-result-object p1

    const/16 v0, 0x8

    if-eqz p1, :cond_16

    .line 4024
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2500()Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    .line 4026
    :cond_16
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2600()Landroid/widget/TextView;

    move-result-object p1

    if-eqz p1, :cond_23

    .line 4027
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2600()Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_23
    return-void
.end method

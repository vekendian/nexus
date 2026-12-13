.class Lorg/vekendian/nexus/modules/NexusHost$21;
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

    .line 1824
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    const/4 p1, 0x0

    .line 1826
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->access$1802(Z)Z

    .line 1827
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$1900()V

    .line 1828
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2000()Landroid/widget/TextView;

    move-result-object p1

    const/16 v0, 0x8

    if-eqz p1, :cond_16

    .line 1829
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2000()Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    .line 1831
    :cond_16
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2100()Landroid/widget/TextView;

    move-result-object p1

    if-eqz p1, :cond_23

    .line 1832
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$2100()Landroid/widget/TextView;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    :cond_23
    return-void
.end method

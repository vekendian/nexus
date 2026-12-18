.class Lorg/vekendian/nexus/modules/NexusHost$24;
.super Landroid/view/ViewOutlineProvider;
.source "NexusHost.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->clipFloatIcon(Landroid/view/View;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$radius:F


# direct methods
.method constructor <init>(F)V
    .registers 2

    .line 3827
    iput p1, p0, Lorg/vekendian/nexus/modules/NexusHost$24;->val$radius:F

    invoke-direct {p0}, Landroid/view/ViewOutlineProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public getOutline(Landroid/view/View;Landroid/graphics/Outline;)V
    .registers 9

    .line 3831
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v3

    .line 3832
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v4

    iget v5, p0, Lorg/vekendian/nexus/modules/NexusHost$24;->val$radius:F

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p2

    .line 3831
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    return-void
.end method

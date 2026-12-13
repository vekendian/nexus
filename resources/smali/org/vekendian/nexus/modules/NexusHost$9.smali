.class Lorg/vekendian/nexus/modules/NexusHost$9;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->draw(Landroid/app/Activity;[I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .registers 1

    .line 930
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .registers 3

    const/4 p1, 0x0

    .line 932
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->access$302(Ljava/lang/String;)Ljava/lang/String;

    .line 933
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$400()V

    .line 934
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$500()Landroid/app/Activity;

    move-result-object p1

    if-eqz p1, :cond_1a

    .line 935
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$600()[I

    move-result-object v0

    if-eqz v0, :cond_1a

    .line 936
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->access$600()[I

    move-result-object v0

    invoke-static {p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$700(Landroid/app/Activity;[I)V

    :cond_1a
    return-void
.end method

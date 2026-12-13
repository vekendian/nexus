.class Lorg/vekendian/nexus/modules/NexusHost$10;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->draw(Landroid/app/Activity;[I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$savedScrollY:I

.field final synthetic val$scroller:Landroid/widget/ScrollView;


# direct methods
.method constructor <init>(Landroid/widget/ScrollView;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 942
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$10;->val$scroller:Landroid/widget/ScrollView;

    iput p2, p0, Lorg/vekendian/nexus/modules/NexusHost$10;->val$savedScrollY:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 4

    .line 944
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$10;->val$scroller:Landroid/widget/ScrollView;

    const/4 v1, 0x0

    iget v2, p0, Lorg/vekendian/nexus/modules/NexusHost$10;->val$savedScrollY:I

    invoke-virtual {v0, v1, v2}, Landroid/widget/ScrollView;->scrollTo(II)V

    return-void
.end method

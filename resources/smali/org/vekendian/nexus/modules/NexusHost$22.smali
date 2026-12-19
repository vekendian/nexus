.class Lorg/vekendian/nexus/modules/NexusHost$22;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/reflect/InvocationHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->applySelectionLook(Landroid/widget/TextView;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$accent:I

.field final synthetic val$text:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Landroid/widget/TextView;I)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 2508
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$22;->val$text:Landroid/widget/TextView;

    iput p2, p0, Lorg/vekendian/nexus/modules/NexusHost$22;->val$accent:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;
    .registers 4

    .line 2514
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object p1

    const-string p2, "onSelectionChanged"

    .line 2513
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_13

    .line 2515
    iget-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$22;->val$text:Landroid/widget/TextView;

    iget p2, p0, Lorg/vekendian/nexus/modules/NexusHost$22;->val$accent:I

    invoke-static {p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->access$1900(Landroid/widget/TextView;I)V

    :cond_13
    const/4 p1, 0x0

    return-object p1
.end method

.class Lorg/vekendian/nexus/modules/NexusHost$29;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->startParallelSearch(Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$searcher:Ljava/lang/Object;


# direct methods
.method constructor <init>(Ljava/lang/Object;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 4200
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$29;->val$searcher:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    .line 4202
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$29;->val$searcher:Ljava/lang/Object;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->access$3000(Ljava/lang/Object;)V

    return-void
.end method

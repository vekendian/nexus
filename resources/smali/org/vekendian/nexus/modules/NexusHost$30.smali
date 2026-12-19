.class Lorg/vekendian/nexus/modules/NexusHost$30;
.super Ljava/lang/Object;
.source "NexusHost.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/vekendian/nexus/modules/NexusHost;->runParallelSearch(Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/TreeSet<",
        "Ljava/lang/Long;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic val$encArg:Z

.field final synthetic val$limitArg:J

.field final synthetic val$maskArg:J

.field final synthetic val$mine:Ljava/util/List;

.field final synthetic val$signArg:I

.field final synthetic val$textArg:Ljava/lang/String;

.field final synthetic val$typeArg:I

.field final synthetic val$worker:Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;


# direct methods
.method constructor <init>(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/util/List;Ljava/lang/String;IZIJJ)V
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 4287
    iput-object p1, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$worker:Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;

    iput-object p2, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$mine:Ljava/util/List;

    iput-object p3, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$textArg:Ljava/lang/String;

    iput p4, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$typeArg:I

    iput-boolean p5, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$encArg:Z

    iput p6, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$signArg:I

    iput-wide p7, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$limitArg:J

    iput-wide p9, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$maskArg:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic call()Ljava/lang/Object;
    .registers 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 4287
    invoke-virtual {p0}, Lorg/vekendian/nexus/modules/NexusHost$30;->call()Ljava/util/TreeSet;

    move-result-object v0

    return-object v0
.end method

.method public call()Ljava/util/TreeSet;
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/TreeSet<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 4289
    iget-object v0, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$worker:Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$mine:Ljava/util/List;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$textArg:Ljava/lang/String;

    iget v3, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$typeArg:I

    iget-boolean v4, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$encArg:Z

    iget v5, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$signArg:I

    iget-wide v6, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$limitArg:J

    iget-wide v8, p0, Lorg/vekendian/nexus/modules/NexusHost$30;->val$maskArg:J

    invoke-static/range {v0 .. v9}, Lorg/vekendian/nexus/modules/NexusHost;->access$3100(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/util/List;Ljava/lang/String;IZIJJ)Ljava/util/TreeSet;

    move-result-object v0

    return-object v0
.end method

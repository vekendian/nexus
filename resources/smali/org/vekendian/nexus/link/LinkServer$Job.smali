.class final Lorg/vekendian/nexus/link/LinkServer$Job;
.super Ljava/lang/Object;
.source "LinkServer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/link/LinkServer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Job"
.end annotation


# instance fields
.field volatile error:Ljava/lang/String;

.field future:Ljava/util/concurrent/Future;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation
.end field

.field final id:Ljava/lang/String;

.field volatile json:Z

.field final kind:Ljava/lang/String;

.field volatile ms:J

.field requestId:Ljava/lang/String;

.field volatile result:Ljava/lang/String;

.field source:Ljava/lang/String;

.field volatile status:Ljava/lang/String;

.field timeoutMs:J


# direct methods
.method constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    .line 576
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "queued"

    .line 566
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v0, ""

    .line 567
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->result:Ljava/lang/String;

    .line 568
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    .line 571
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    .line 573
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->requestId:Ljava/lang/String;

    .line 577
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    .line 578
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->kind:Ljava/lang/String;

    return-void
.end method

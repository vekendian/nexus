.class public final Lorg/vekendian/nexus/modules/ScanHost$Job;
.super Ljava/lang/Object;
.source "ScanHost.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/modules/ScanHost;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Job"
.end annotation


# instance fields
.field public volatile error:Ljava/lang/String;

.field public final hi:Ljava/lang/String;

.field final hits:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final id:I

.field public final lo:Ljava/lang/String;

.field public final pid:I

.field process:Ljava/lang/Process;

.field public volatile progressDone:I

.field public volatile progressTotal:I

.field public volatile status:Ljava/lang/String;

.field public final type:Ljava/lang/String;


# direct methods
.method constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .registers 7

    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "new"

    .line 37
    iput-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    const-string v0, ""

    .line 38
    iput-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    .line 41
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    .line 45
    iput p1, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->id:I

    .line 46
    iput-object p2, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->type:Ljava/lang/String;

    .line 47
    iput-object p3, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->lo:Ljava/lang/String;

    .line 48
    iput-object p4, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->hi:Ljava/lang/String;

    .line 49
    iput p5, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->pid:I

    return-void
.end method


# virtual methods
.method public hitCount()I
    .registers 3

    .line 53
    iget-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    monitor-enter v0

    .line 54
    :try_start_3
    iget-object v1, p0, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    monitor-exit v0

    return v1

    :catchall_b
    move-exception v1

    .line 55
    monitor-exit v0
    :try_end_d
    .catchall {:try_start_3 .. :try_end_d} :catchall_b

    throw v1
.end method

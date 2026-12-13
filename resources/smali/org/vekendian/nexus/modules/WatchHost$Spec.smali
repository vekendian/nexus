.class public final Lorg/vekendian/nexus/modules/WatchHost$Spec;
.super Ljava/lang/Object;
.source "WatchHost.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/vekendian/nexus/modules/WatchHost;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Spec"
.end annotation


# instance fields
.field public final address:J

.field public final backtrace:Z

.field public final createdMs:J

.field public volatile error:Ljava/lang/String;

.field final events:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public volatile hits:J

.field public final id:J

.field public final len:I

.field public volatile lost:J

.field public final mode:Ljava/lang/String;

.field public final module:Ljava/lang/String;

.field public final offset:J

.field public volatile pid:I

.field process:Ljava/lang/Process;

.field public volatile status:Ljava/lang/String;

.field public final type:Ljava/lang/String;


# direct methods
.method constructor <init>(JJLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)V
    .registers 14

    .line 60
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 50
    const-string v0, "new"

    iput-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 51
    const-string v0, ""

    iput-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    .line 56
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    .line 61
    iput-wide p1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    .line 62
    iput-wide p3, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->address:J

    if-nez p5, :cond_19

    move-object p5, v0

    .line 63
    :cond_19
    iput-object p5, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    .line 64
    iput-wide p6, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->offset:J

    .line 65
    iput-object p8, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    .line 66
    iput p9, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->len:I

    .line 67
    iput-boolean p10, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->backtrace:Z

    .line 68
    iput-object p11, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->mode:Ljava/lang/String;

    .line 69
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->createdMs:J

    return-void
.end method


# virtual methods
.method declared-synchronized eventsSince(J)Ljava/util/List;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    monitor-enter p0

    const-wide/16 v0, 0x0

    .line 74
    :try_start_3
    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    int-to-long v0, v0

    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p1

    long-to-int p2, p1

    .line 75
    new-instance p1, Ljava/util/ArrayList;

    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {v0, p2, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V
    :try_end_22
    .catchall {:try_start_3 .. :try_end_22} :catchall_24

    monitor-exit p0

    return-object p1

    :catchall_24
    move-exception p1

    :try_start_25
    monitor-exit p0
    :try_end_26
    .catchall {:try_start_25 .. :try_end_26} :catchall_24

    throw p1
.end method

.method declared-synchronized storedEvents()I
    .registers 2

    monitor-enter p0

    .line 79
    :try_start_1
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0
    :try_end_7
    .catchall {:try_start_1 .. :try_end_7} :catchall_9

    monitor-exit p0

    return v0

    :catchall_9
    move-exception v0

    :try_start_a
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_a .. :try_end_b} :catchall_9

    throw v0
.end method

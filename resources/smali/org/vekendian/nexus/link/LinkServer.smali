.class public final Lorg/vekendian/nexus/link/LinkServer;
.super Ljava/lang/Object;
.source "LinkServer.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/link/LinkServer$Job;
    }
.end annotation


# static fields
.field private static final BACKLOG:I = 0x8

.field private static final HINT_BUSY:Ljava/lang/String; = "Ask the user to stop the running script, then retry."

.field private static final HINT_STUCK:Ljava/lang/String; = "The previous agent run ignored the interrupt. Stop it from GameGuardian, then retry."

.field private static final HINT_TOKEN:Ljava/lang/String; = "Send Authorization: Bearer <token>. The token is in Nexus > Settings > Nexus Link > Server."

.field public static final LOOPBACK:Ljava/lang/String; = "127.0.0.1"

.field private static final MAX_BODY:I = 0x10000

.field private static final MAX_HEAD:I = 0x2000

.field private static final TIMEOUT_MS:I = 0x3a98

.field public static final VERSION:I = 0x1


# instance fields
.field private final httpPool:Ljava/util/concurrent/ExecutorService;

.field private final jobPool:Ljava/util/concurrent/ExecutorService;

.field private final jobSeq:Ljava/util/concurrent/atomic/AtomicLong;

.field private final jobs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lorg/vekendian/nexus/link/LinkServer$Job;",
            ">;"
        }
    .end annotation
.end field

.field private final lua:Lorg/vekendian/nexus/link/LinkLua;

.field private volatile running:Z

.field private volatile socket:Ljava/net/ServerSocket;

.field private final token:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 11

    .line 98
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 70
    new-instance v0, Lorg/vekendian/nexus/link/LinkLua;

    invoke-direct {v0}, Lorg/vekendian/nexus/link/LinkLua;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    .line 75
    new-instance v1, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v7, Ljava/util/concurrent/LinkedBlockingQueue;

    const/16 v0, 0x10

    invoke-direct {v7, v0}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(I)V

    new-instance v8, Lorg/vekendian/nexus/link/LinkServer$1;

    invoke-direct {v8, p0}, Lorg/vekendian/nexus/link/LinkServer$1;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    const/4 v2, 0x2

    const/4 v3, 0x4

    const-wide/16 v4, 0x1e

    invoke-direct/range {v1 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->httpPool:Ljava/util/concurrent/ExecutorService;

    .line 84
    new-instance v0, Lorg/vekendian/nexus/link/LinkServer$2;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkServer$2;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    .line 85
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobPool:Ljava/util/concurrent/ExecutorService;

    .line 92
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    .line 93
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x1

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobSeq:Ljava/util/concurrent/atomic/AtomicLong;

    .line 99
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    return-void
.end method

.method private accept()V
    .registers 4

    .line 158
    :cond_0
    :goto_0
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    if-eqz v0, :cond_23

    .line 159
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-nez v0, :cond_9

    goto :goto_23

    .line 164
    :cond_9
    :try_start_9
    invoke-virtual {v0}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    move-result-object v0
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_d} :catch_1e

    .line 166
    :try_start_d
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->httpPool:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lorg/vekendian/nexus/link/LinkServer$4;

    invoke-direct {v2, p0, v0}, Lorg/vekendian/nexus/link/LinkServer$4;-><init>(Lorg/vekendian/nexus/link/LinkServer;Ljava/net/Socket;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V
    :try_end_17
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_d .. :try_end_17} :catch_18
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_17} :catch_1e

    goto :goto_0

    .line 173
    :catch_18
    :try_start_18
    invoke-virtual {v0}, Ljava/net/Socket;->close()V
    :try_end_1b
    .catch Ljava/io/IOException; {:try_start_18 .. :try_end_1b} :catch_1c

    goto :goto_0

    :catch_1c
    nop

    goto :goto_0

    :catch_1e
    nop

    .line 178
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    if-nez v0, :cond_0

    :cond_23
    :goto_23
    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/link/LinkServer;)V
    .registers 1

    .line 48
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkServer;->accept()V

    return-void
.end method

.method static synthetic access$100(Lorg/vekendian/nexus/link/LinkServer;Ljava/net/Socket;)V
    .registers 2

    .line 48
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkServer;->serve(Ljava/net/Socket;)V

    return-void
.end method

.method static synthetic access$200(Lorg/vekendian/nexus/link/LinkServer;Lorg/vekendian/nexus/link/LinkServer$Job;)V
    .registers 2

    .line 48
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkServer;->executeJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V

    return-void
.end method

.method private authorised(Ljava/util/Map;)Z
    .registers 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 839
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_35

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_c

    goto :goto_35

    .line 842
    :cond_c
    const-string v0, "authorization"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_18

    return v1

    :cond_18
    const/4 v6, 0x0

    const/4 v7, 0x7

    const/4 v3, 0x1

    const/4 v4, 0x0

    .line 847
    const-string v5, "Bearer "

    invoke-virtual/range {v2 .. v7}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    move-result p1

    if-nez p1, :cond_25

    return v1

    .line 850
    :cond_25
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    const/4 v0, 0x7

    invoke-virtual {v2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lorg/vekendian/nexus/link/LinkServer;->constantTimeEquals(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_35
    :goto_35
    return v1
.end method

.method private cancel(Ljava/io/OutputStream;)V
    .registers 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 454
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->cancelCurrent()Z

    move-result v0

    const/16 v1, 0xc8

    const/4 v2, 0x0

    if-eqz v0, :cond_11

    .line 455
    const-string v0, "{\"ok\":true,\"interrupted\":true}"

    invoke-direct {p0, p1, v1, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 458
    :cond_11
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->busyLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_36

    .line 460
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "{\"error\":\"script-running\",\"script\":"

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 461
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ",\"hint\":\"Ask the user to stop the running script, then retry.\"}"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x199

    .line 460
    invoke-direct {p0, p1, v1, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 464
    :cond_36
    const-string v0, "{\"ok\":true,\"interrupted\":false,\"reason\":\"idle\"}"

    invoke-direct {p0, p1, v1, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private cancelJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V
    .registers 4

    .line 604
    const-string v0, "queued"

    iget-object v1, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_19

    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->future:Ljava/util/concurrent/Future;

    if-eqz v0, :cond_19

    .line 605
    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->future:Ljava/util/concurrent/Future;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 606
    const-string v0, "cancelled"

    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    return-void

    .line 607
    :cond_19
    const-string v0, "running"

    iget-object v1, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 608
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->cancelCurrent()Z

    .line 609
    const-string v0, "interrupted"

    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    :cond_2c
    return-void
.end method

.method private static constantTimeEquals(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 7

    .line 855
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_c

    return v2

    :cond_c
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 859
    :goto_e
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v0, v3, :cond_21

    .line 860
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v3

    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v4

    xor-int/2addr v3, v4

    or-int/2addr v1, v3

    add-int/lit8 v0, v0, 0x1

    goto :goto_e

    :cond_21
    if-nez v1, :cond_25

    const/4 p0, 0x1

    return p0

    :cond_25
    return v2
.end method

.method private executeJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V
    .registers 12

    .line 614
    const-string v0, "stuck"

    .line 0
    const-string v1, ": "

    const-string v2, "timeout after "

    .line 614
    const-string v3, "running"

    iput-object v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 615
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 616
    const-string v5, "run-file"

    iget-object v6, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->kind:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    .line 617
    iget-boolean v6, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->json:Z

    if-eqz v6, :cond_21

    iget-object v6, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    invoke-static {v6}, Lorg/vekendian/nexus/link/LinkServer;->wrapJsonSource(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    goto :goto_23

    :cond_21
    iget-object v6, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    .line 620
    :goto_23
    iget-object v7, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    if-eqz v5, :cond_32

    .line 619
    :try_start_27
    iget-object v5, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    iget-wide v8, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    iget-object v6, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->requestId:Ljava/lang/String;

    invoke-virtual {v7, v5, v8, v9, v6}, Lorg/vekendian/nexus/link/LinkLua;->runFile(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object v5

    goto :goto_3a

    .line 620
    :cond_32
    iget-wide v8, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    iget-object v5, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->requestId:Ljava/lang/String;

    invoke-virtual {v7, v6, v8, v9, v5}, Lorg/vekendian/nexus/link/LinkLua;->run(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object v5

    :goto_3a
    iput-object v5, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->result:Ljava/lang/String;

    .line 621
    const-string v5, "ok"

    iput-object v5, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;
    :try_end_40
    .catch Lorg/vekendian/nexus/link/LinkLua$LinkTimeout; {:try_start_27 .. :try_end_40} :catch_a1
    .catch Lorg/vekendian/nexus/link/LinkBusy; {:try_start_27 .. :try_end_40} :catch_66
    .catchall {:try_start_27 .. :try_end_40} :catchall_48

    .line 633
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sub-long/2addr v0, v3

    iput-wide v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    return-void

    :catchall_48
    move-exception v0

    .line 629
    :try_start_49
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 630
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    .line 631
    const-string v1, "agent run interrupted"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5a

    const-string v0, "interrupted"

    goto :goto_5c

    :cond_5a
    const-string v0, "error"

    :goto_5c
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;
    :try_end_5e
    .catchall {:try_start_49 .. :try_end_5e} :catchall_bc

    .line 633
    :goto_5e
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sub-long/2addr v0, v3

    iput-wide v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    goto :goto_bb

    :catch_66
    move-exception v2

    .line 626
    :try_start_67
    iget-object v5, v2, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_70

    goto :goto_72

    :cond_70
    const-string v0, "busy"

    :goto_72
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 627
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v2, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v2, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-lez v5, :cond_95

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v2, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_97

    :cond_95
    const-string v1, ""

    :goto_97
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    goto :goto_5e

    .line 623
    :catch_a1
    const-string v0, "timeout"

    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 624
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, " ms"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;
    :try_end_ba
    .catchall {:try_start_67 .. :try_end_ba} :catchall_bc

    goto :goto_5e

    :goto_bb
    return-void

    :catchall_bc
    move-exception v0

    .line 633
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    sub-long/2addr v1, v3

    iput-wide v1, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    .line 634
    throw v0
.end method

.method private static hostAllowed(Ljava/lang/String;)Z
    .registers 4

    const/4 v0, 0x1

    if-eqz p0, :cond_59

    .line 822
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_a

    goto :goto_59

    .line 825
    :cond_a
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    .line 827
    const-string v1, "["

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_2b

    const/16 v1, 0x5d

    .line 828
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-lez v1, :cond_37

    add-int/2addr v1, v0

    .line 829
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    goto :goto_37

    :cond_2b
    const/16 v1, 0x3a

    .line 831
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-lez v1, :cond_37

    .line 832
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    .line 834
    :cond_37
    :goto_37
    const-string v1, "127.0.0.1"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_59

    const-string v1, "localhost"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_59

    const-string v1, "[::1]"

    .line 835
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_59

    const-string v1, "::1"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_58

    goto :goto_59

    :cond_58
    return v2

    :cond_59
    :goto_59
    return v0
.end method

.method private static jobJson(Lorg/vekendian/nexus/link/LinkServer$Job;Z)Ljava/lang/String;
    .registers 5

    .line 638
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "{\"ok\":true,\"id\":"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 639
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 640
    const-string v1, ",\"status\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 641
    const-string v1, ",\"kind\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->kind:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 642
    const-string v1, ",\"ms\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    if-eqz p1, :cond_69

    .line 644
    const-string p1, "ok"

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_53

    .line 645
    const-string p1, ",\"result\":"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->result:Ljava/lang/String;

    iget-boolean p0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->json:Z

    invoke-static {p1, p0}, Lorg/vekendian/nexus/link/LinkServer;->resultJson(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_69

    .line 646
    :cond_53
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_69

    .line 647
    const-string p1, ",\"error\":"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_69
    :goto_69
    const/16 p0, 0x7d

    .line 650
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 651
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 782
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    if-nez p0, :cond_9

    return-object p2

    :cond_9
    return-object p0
.end method

.method private static message(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 866
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 867
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_d

    goto :goto_e

    :cond_d
    return-object v0

    :cond_e
    :goto_e
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static parseDecLenient(Ljava/lang/String;J)J
    .registers 3

    if-nez p0, :cond_3

    goto :goto_c

    .line 814
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p0
    :try_end_b
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_b} :catch_c

    return-wide p0

    :catch_c
    :goto_c
    return-wide p1
.end method

.method private static parseHexLenient(Ljava/lang/String;)J
    .registers 4

    const-wide/16 v0, 0x0

    if-eqz p0, :cond_32

    .line 799
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_b

    goto :goto_32

    .line 800
    :cond_b
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    .line 802
    :try_start_f
    const-string v2, "0x"

    invoke-virtual {p0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_27

    const-string v2, "0X"

    invoke-virtual {p0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_20

    goto :goto_27

    :cond_20
    const/16 v2, 0xa

    .line 805
    invoke-static {p0, v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v0

    return-wide v0

    :cond_27
    :goto_27
    const/4 v2, 0x2

    .line 803
    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const/16 v2, 0x10

    invoke-static {p0, v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v0
    :try_end_32
    .catch Ljava/lang/NumberFormatException; {:try_start_f .. :try_end_32} :catch_32

    :catch_32
    :cond_32
    :goto_32
    return-wide v0
.end method

.method private static parseKv(Ljava/lang/String;)Ljava/util/Map;
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 787
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 788
    const-string v1, "[&\\n]"

    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_e
    if-ge v3, v1, :cond_32

    aget-object v4, p0, v3

    const/16 v5, 0x3d

    .line 789
    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-lez v5, :cond_2f

    .line 791
    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    add-int/lit8 v5, v5, 0x1

    .line 792
    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    .line 791
    invoke-interface {v0, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2f
    add-int/lit8 v3, v3, 0x1

    goto :goto_e

    :cond_32
    return-object v0
.end method

.method public static quote(Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    if-nez p0, :cond_5

    .line 882
    const-string p0, "null"

    return-object p0

    .line 884
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x10

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/16 v1, 0x22

    .line 885
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v2, 0x0

    .line 886
    :goto_16
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v2, v3, :cond_76

    .line 887
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/16 v4, 0x9

    if-eq v3, v4, :cond_6e

    const/16 v4, 0xa

    if-eq v3, v4, :cond_68

    const/16 v4, 0xd

    if-eq v3, v4, :cond_62

    if-eq v3, v1, :cond_5c

    const/16 v4, 0x5c

    if-eq v3, v4, :cond_56

    const/16 v4, 0x20

    if-ge v3, v4, :cond_52

    .line 906
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v3

    .line 907
    const-string v4, "\\u"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 908
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    :goto_43
    const/4 v5, 0x4

    if-ge v4, v5, :cond_4e

    const/16 v5, 0x30

    .line 909
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_43

    .line 911
    :cond_4e
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 913
    :cond_52
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 893
    :cond_56
    const-string v3, "\\\\"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 890
    :cond_5c
    const-string v3, "\\\""

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 899
    :cond_62
    const-string v3, "\\r"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 896
    :cond_68
    const-string v3, "\\n"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 902
    :cond_6e
    const-string v3, "\\t"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_73
    add-int/lit8 v2, v2, 0x1

    goto :goto_16

    .line 917
    :cond_76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 918
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static readBody(Ljava/io/InputStream;I)[B
    .registers 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 993
    new-array v0, p1, [B

    const/4 v1, 0x0

    :goto_3
    if-ge v1, p1, :cond_11

    sub-int v2, p1, v1

    .line 996
    invoke-virtual {p0, v0, v1, v2}, Ljava/io/InputStream;->read([BII)I

    move-result v2

    if-gez v2, :cond_f

    const/4 p0, 0x0

    return-object p0

    :cond_f
    add-int/2addr v1, v2

    goto :goto_3

    :cond_11
    return-object v0
.end method

.method private readBodyText(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/String;
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            "Ljava/io/OutputStream;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 376
    const-string v0, "content-length"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const/16 v0, 0x190

    const/4 v1, 0x0

    if-nez p1, :cond_13

    .line 378
    const-string p1, "{\"ok\":false,\"error\":\"content-length-required\"}"

    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 383
    :cond_13
    :try_start_13
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1
    :try_end_1b
    .catch Ljava/lang/NumberFormatException; {:try_start_13 .. :try_end_1b} :catch_42

    if-ltz p1, :cond_3c

    const/high16 v2, 0x10000

    if-le p1, v2, :cond_22

    goto :goto_3c

    .line 393
    :cond_22
    invoke-static {p2, p1}, Lorg/vekendian/nexus/link/LinkServer;->readBody(Ljava/io/InputStream;I)[B

    move-result-object p1

    if-nez p1, :cond_2e

    .line 395
    const-string p1, "{\"ok\":false,\"error\":\"body-truncated\"}"

    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 399
    :cond_2e
    :try_start_2e
    new-instance p2, Ljava/lang/String;

    const-string p3, "UTF-8"

    invoke-direct {p2, p1, p3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_35
    .catch Ljava/io/IOException; {:try_start_2e .. :try_end_35} :catch_36

    return-object p2

    .line 401
    :catch_36
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, p1}, Ljava/lang/String;-><init>([B)V

    return-object p2

    .line 389
    :cond_3c
    :goto_3c
    const-string p1, "{\"ok\":false,\"error\":\"body-too-large\",\"limit\":65536}"

    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 385
    :catch_42
    const-string p1, "{\"ok\":false,\"error\":\"content-length-invalid\"}"

    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method

.method private static readLine(Ljava/io/InputStream;I)Ljava/lang/String;
    .registers 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 973
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    const/16 v1, 0x50

    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 975
    :goto_7
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    move-result v1

    const/4 v2, 0x0

    const-string v3, "ISO-8859-1"

    const/4 v4, -0x1

    if-eq v1, v4, :cond_38

    const/16 v4, 0xa

    if-ne v1, v4, :cond_2d

    .line 977
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    .line 978
    array-length p1, p0

    if-lez p1, :cond_26

    add-int/lit8 v0, p1, -0x1

    .line 979
    aget-byte v0, p0, v0

    const/16 v1, 0xd

    if-ne v0, v1, :cond_26

    add-int/lit8 p1, p1, -0x1

    .line 982
    :cond_26
    new-instance v0, Ljava/lang/String;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, p1, v3}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    return-object v0

    .line 984
    :cond_2d
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v3

    if-lt v3, p1, :cond_34

    return-object v2

    .line 987
    :cond_34
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    goto :goto_7

    .line 989
    :cond_38
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result p0

    if-nez p0, :cond_3f

    return-object v2

    :cond_3f
    new-instance p0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p1

    invoke-direct {p0, p1, v3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    return-object p0
.end method

.method private static reason(I)Ljava/lang/String;
    .registers 2

    const/16 v0, 0xc8

    if-eq p0, v0, :cond_28

    const/16 v0, 0x199

    if-eq p0, v0, :cond_25

    const/16 v0, 0x190

    if-eq p0, v0, :cond_22

    const/16 v0, 0x191

    if-eq p0, v0, :cond_1f

    packed-switch p0, :pswitch_data_2c

    .line 961
    const-string p0, "Internal Server Error"

    return-object p0

    .line 957
    :pswitch_16
    const-string p0, "Method Not Allowed"

    return-object p0

    .line 955
    :pswitch_19
    const-string p0, "Not Found"

    return-object p0

    .line 953
    :pswitch_1c
    const-string p0, "Forbidden"

    return-object p0

    .line 951
    :cond_1f
    const-string p0, "Unauthorized"

    return-object p0

    .line 949
    :cond_22
    const-string p0, "Bad Request"

    return-object p0

    .line 959
    :cond_25
    const-string p0, "Conflict"

    return-object p0

    .line 947
    :cond_28
    const-string p0, "OK"

    return-object p0

    nop

    :pswitch_data_2c
    .packed-switch 0x193
        :pswitch_1c
        :pswitch_19
        :pswitch_16
    .end packed-switch
.end method

.method private static resultJson(Ljava/lang/String;Z)Ljava/lang/String;
    .registers 4

    if-eqz p1, :cond_44

    if-eqz p0, :cond_44

    .line 426
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    .line 427
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_44

    const/4 v0, 0x0

    .line 428
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const/16 v1, 0x7b

    if-eq v0, v1, :cond_43

    const/16 v1, 0x5b

    if-eq v0, v1, :cond_43

    const/16 v1, 0x22

    if-eq v0, v1, :cond_43

    const/16 v1, 0x2d

    if-eq v0, v1, :cond_43

    const/16 v1, 0x30

    if-lt v0, v1, :cond_2b

    const/16 v1, 0x39

    if-le v0, v1, :cond_43

    .line 429
    :cond_2b
    const-string v0, "true"

    .line 431
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_43

    const-string v0, "false"

    .line 432
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_43

    const-string v0, "null"

    .line 433
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_44

    :cond_43
    return-object p1

    .line 438
    :cond_44
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private route(Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)V
    .registers 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            "Ljava/io/OutputStream;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    .line 234
    const-string v1, " "

    move-object/from16 v2, p1

    invoke-virtual {v2, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    .line 235
    array-length v2, v1

    const/4 v4, 0x2

    const/16 v6, 0x190

    const/4 v7, 0x0

    if-ge v2, v4, :cond_1b

    .line 236
    const-string v1, "{\"ok\":false,\"error\":\"malformed-request\"}"

    invoke-direct {v0, v5, v6, v1, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1b
    const/4 v2, 0x0

    .line 239
    aget-object v4, v1, v2

    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v4, v8}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x1

    .line 240
    aget-object v1, v1, v8

    .line 241
    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    const/16 v9, 0x3f

    .line 242
    invoke-virtual {v1, v9}, Ljava/lang/String;->indexOf(I)I

    move-result v9

    .line 243
    const-string v10, ""

    if-ltz v9, :cond_6e

    add-int/lit8 v11, v9, 0x1

    .line 244
    invoke-virtual {v1, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v11

    .line 245
    invoke-virtual {v1, v2, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    .line 246
    const-string v9, "&"

    invoke-virtual {v11, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v9

    array-length v11, v9

    const/4 v12, 0x0

    :goto_48
    if-ge v12, v11, :cond_6e

    aget-object v13, v9, v12

    const/16 v14, 0x3d

    .line 247
    invoke-virtual {v13, v14}, Ljava/lang/String;->indexOf(I)I

    move-result v14

    if-lez v14, :cond_62

    .line 249
    invoke-virtual {v13, v2, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v15

    add-int/lit8 v14, v14, 0x1

    invoke-virtual {v13, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v13

    invoke-interface {v8, v15, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6b

    .line 250
    :cond_62
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v14

    if-lez v14, :cond_6b

    .line 251
    invoke-interface {v8, v13, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6b
    :goto_6b
    add-int/lit8 v12, v12, 0x1

    goto :goto_48

    :cond_6e
    move-object v2, v1

    .line 255
    const-string v1, "x-request-id"

    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_7a

    goto :goto_7b

    :cond_7a
    move-object v10, v1

    .line 257
    :goto_7b
    const-string v1, "host"

    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->hostAllowed(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_8f

    .line 258
    const-string v1, "{\"ok\":false,\"error\":\"host-not-allowed\"}"

    invoke-direct {v0, v5, v6, v1, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 261
    :cond_8f
    const-string v1, "origin"

    invoke-interface {v3, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_9f

    const/16 v1, 0x193

    .line 262
    const-string v2, "{\"ok\":false,\"error\":\"origin-not-allowed\"}"

    invoke-direct {v0, v5, v1, v2, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 265
    :cond_9f
    const-string v1, "transfer-encoding"

    invoke-interface {v3, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_ad

    .line 266
    const-string v1, "{\"ok\":false,\"error\":\"content-length-required\"}"

    invoke-direct {v0, v5, v6, v1, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 269
    :cond_ad
    const-string v1, "/v1/health"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v6, "GET"

    const-string v9, "{\"ok\":false,\"error\":\"method-not-allowed\"}"

    const/16 v11, 0x195

    if-eqz v1, :cond_cd

    .line 270
    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c5

    .line 271
    invoke-direct {v0, v5, v11, v9, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_c5
    const/16 v1, 0xc8

    .line 274
    const-string v2, "{\"ok\":true,\"link\":\"nexus\",\"version\":1,\"help\":\"/v1/help\",\"rules\":\"/v1/rules\",\"auth\":\"bearer\",\"features\":[\"run\",\"run-file\",\"cancel\",\"runs\",\"watch\"]}"

    invoke-direct {v0, v5, v1, v2, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 279
    :cond_cd
    invoke-direct {v0, v3}, Lorg/vekendian/nexus/link/LinkServer;->authorised(Ljava/util/Map;)Z

    move-result v1

    if-nez v1, :cond_dd

    .line 280
    const-string v1, "{\"ok\":false,\"error\":\"token-required\",\"hint\":\"Send Authorization: Bearer <token>. The token is in Nexus > Settings > Nexus Link > Server.\"}"

    const-string v2, "Bearer"

    const/16 v3, 0x191

    invoke-direct {v0, v5, v3, v1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 284
    :cond_dd
    const-string v1, "/v1/help"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_175

    const-string v12, "/v1/rules"

    invoke-virtual {v12, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_ef

    goto/16 :goto_175

    .line 294
    :cond_ef
    const-string v1, "/v1/run"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v6, "/v1/run-file"

    const-string v12, "POST"

    if-nez v1, :cond_159

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_102

    goto :goto_159

    .line 302
    :cond_102
    const-string v1, "/v1/cancel"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_118

    .line 303
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_114

    .line 304
    invoke-direct {v0, v5, v11, v9, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 307
    :cond_114
    invoke-direct {v0, v5}, Lorg/vekendian/nexus/link/LinkServer;->cancel(Ljava/io/OutputStream;)V

    return-void

    .line 310
    :cond_118
    const-string v1, "/v1/runs"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14a

    const-string v1, "/v1/runs/"

    invoke-virtual {v2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_129

    goto :goto_150

    .line 314
    :cond_129
    const-string v1, "/v1/watch"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_142

    const-string v1, "/v1/watch/"

    invoke-virtual {v2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_13a

    goto :goto_142

    :cond_13a
    const/16 v1, 0x194

    .line 318
    const-string v2, "{\"ok\":false,\"error\":\"not-found\"}"

    invoke-direct {v0, v5, v1, v2, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_142
    :goto_142
    move-object v1, v4

    move-object v6, v8

    move-object/from16 v4, p3

    .line 315
    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkServer;->watch(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;)V

    return-void

    :cond_14a
    move-object/from16 v0, p0

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    :goto_150
    move-object v1, v4

    move-object v6, v8

    move-object v7, v10

    move-object/from16 v4, p3

    .line 311
    invoke-direct/range {v0 .. v7}, Lorg/vekendian/nexus/link/LinkServer;->runs(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;Ljava/lang/String;)V

    return-void

    :cond_159
    :goto_159
    move-object v3, v2

    move-object v2, v4

    move-object v1, v8

    .line 295
    invoke-virtual {v12, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_166

    .line 296
    invoke-direct {v0, v5, v11, v9, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 299
    :cond_166
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    move-object/from16 v2, p3

    move-object v3, v5

    move-object v6, v10

    move-object v5, v1

    move-object/from16 v1, p2

    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkServer;->run(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;ZLjava/util/Map;Ljava/lang/String;)V

    return-void

    :cond_175
    :goto_175
    move-object v3, v2

    move-object v2, v4

    .line 285
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_181

    .line 286
    invoke-direct {v0, v5, v11, v9, v7}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 289
    :cond_181
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_190

    .line 290
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v1

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkHelp;->render(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_194

    :cond_190
    invoke-static {}, Lorg/vekendian/nexus/link/LinkRules;->render()Ljava/lang/String;

    move-result-object v1

    :goto_194
    move-object v3, v1

    const/4 v4, 0x0

    .line 291
    const-string v5, "text/plain; charset=utf-8"

    const/16 v2, 0xc8

    move-object/from16 v1, p4

    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private run(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;ZLjava/util/Map;Ljava/lang/String;)V
    .registers 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            "Ljava/io/OutputStream;",
            "Z",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "{\"ok\":true,\"result\":"

    .line 336
    invoke-direct {p0, p1, p2, p3}, Lorg/vekendian/nexus/link/LinkServer;->readBodyText(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_a

    goto/16 :goto_cb

    .line 340
    :cond_a
    invoke-static {p5, p1}, Lorg/vekendian/nexus/link/LinkServer;->timeoutMs(Ljava/util/Map;Ljava/util/Map;)J

    move-result-wide v1

    const-wide/16 v3, 0x0

    const/16 p1, 0x190

    const/4 v5, 0x0

    cmp-long v6, v1, v3

    if-gez v6, :cond_1d

    .line 342
    const-string p2, "{\"ok\":false,\"error\":\"timeout-invalid\"}"

    invoke-direct {p0, p3, p1, p2, v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 345
    :cond_1d
    const-string v3, "format"

    invoke-interface {p5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    const-string v3, "json"

    invoke-virtual {v3, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-eqz p5, :cond_33

    if-eqz p4, :cond_33

    .line 347
    const-string p2, "{\"ok\":false,\"error\":\"format-not-supported-for-run-file\"}"

    invoke-direct {p0, p3, p1, p2, v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_33
    if-eqz p5, :cond_3a

    .line 351
    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkServer;->wrapJsonSource(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_3b

    :cond_3a
    move-object p1, p2

    .line 352
    :goto_3b
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 355
    iget-object v6, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    .line 354
    const-string v7, "}"

    if-eqz p4, :cond_4a

    :try_start_45
    invoke-virtual {v6, p2, v1, v2, p6}, Lorg/vekendian/nexus/link/LinkLua;->runFile(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_4e

    .line 355
    :cond_4a
    invoke-virtual {v6, p1, v1, v2, p6}, Lorg/vekendian/nexus/link/LinkLua;->run(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 356
    :goto_4e
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1, p5}, Lorg/vekendian/nexus/link/LinkServer;->resultJson(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ",\"ms\":"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p4

    sub-long/2addr p4, v3

    invoke-virtual {p2, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/16 p2, 0xc8

    .line 356
    invoke-direct {p0, p3, p2, p1, v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_73
    .catch Lorg/vekendian/nexus/link/LinkLua$LinkTimeout; {:try_start_45 .. :try_end_73} :catch_c4
    .catch Lorg/vekendian/nexus/link/LinkBusy; {:try_start_45 .. :try_end_73} :catch_94
    .catchall {:try_start_45 .. :try_end_73} :catchall_74

    return-void

    :catchall_74
    move-exception p1

    .line 369
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p4, "{\"ok\":false,\"error\":"

    invoke-direct {p2, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/16 p2, 0x1f4

    invoke-direct {p0, p3, p2, p1, v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_cb

    :catch_94
    move-exception p1

    .line 362
    const-string p2, "stuck"

    iget-object p4, p1, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const/16 p4, 0x199

    if-eqz p2, :cond_a7

    .line 363
    const-string p1, "{\"error\":\"stuck\",\"hint\":\"The previous agent run ignored the interrupt. Stop it from GameGuardian, then retry.\"}"

    invoke-direct {p0, p3, p4, p1, v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_cb

    .line 365
    :cond_a7
    new-instance p2, Ljava/lang/StringBuilder;

    const-string p5, "{\"error\":\"script-running\",\"script\":"

    invoke-direct {p2, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ",\"hint\":\"Ask the user to stop the running script, then retry.\"}"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p3, p4, p1, v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_cb

    :catch_c4
    const/16 p1, 0x1f8

    .line 359
    const-string p2, "{\"ok\":false,\"error\":\"timeout\",\"hint\":\"The run exceeded its deadline and was interrupted.\"}"

    invoke-direct {p0, p3, p1, p2, v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    :goto_cb
    return-void
.end method

.method private runs(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;Ljava/lang/String;)V
    .registers 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            "Ljava/io/OutputStream;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    .line 491
    const-string v6, "/v1/runs"

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    const-string v7, "{\"ok\":false,\"error\":\"method-not-allowed\"}"

    const/16 v8, 0x195

    const-string v9, "GET"

    const-string v10, ",\"status\":"

    const-string v11, "{\"ok\":true,\"id\":"

    const/4 v12, 0x0

    const/16 v13, 0xc8

    const-string v14, "}"

    const/4 v15, 0x0

    if-eqz v6, :cond_133

    .line 492
    const-string v2, "POST"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_da

    move-object/from16 v2, p4

    .line 493
    invoke-direct {v0, v3, v2, v4}, Lorg/vekendian/nexus/link/LinkServer;->readBodyText(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_35

    return-void

    .line 495
    :cond_35
    invoke-static {v5, v3}, Lorg/vekendian/nexus/link/LinkServer;->timeoutMs(Ljava/util/Map;Ljava/util/Map;)J

    move-result-wide v2

    const-wide/16 v6, 0x0

    const/16 v8, 0x190

    cmp-long v9, v2, v6

    if-gez v9, :cond_47

    .line 497
    const-string v1, "{\"ok\":false,\"error\":\"timeout-invalid\"}"

    invoke-direct {v0, v4, v8, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 500
    :cond_47
    const-string v6, "kind"

    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    const-string v7, "file"

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    .line 501
    const-string v7, "format"

    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-string v7, "json"

    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_69

    if-eqz v6, :cond_69

    .line 503
    const-string v1, "{\"ok\":false,\"error\":\"format-not-supported-for-run-file\"}"

    invoke-direct {v0, v4, v8, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 508
    :cond_69
    new-instance v7, Lorg/vekendian/nexus/link/LinkServer$Job;

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "run-"

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v9, v0, Lorg/vekendian/nexus/link/LinkServer;->jobSeq:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v12

    invoke-virtual {v8, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    if-eqz v6, :cond_84

    .line 509
    const-string v6, "run-file"

    goto :goto_86

    :cond_84
    const-string v6, "run"

    :goto_86
    invoke-direct {v7, v8, v6}, Lorg/vekendian/nexus/link/LinkServer$Job;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 510
    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    .line 511
    iput-wide v2, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    move-object/from16 v1, p7

    .line 512
    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->requestId:Ljava/lang/String;

    .line 513
    iput-boolean v5, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->json:Z

    .line 514
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    iget-object v2, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-interface {v1, v2, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 515
    invoke-direct {v0}, Lorg/vekendian/nexus/link/LinkServer;->trimJobs()V

    .line 517
    :try_start_9d
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkServer;->jobPool:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lorg/vekendian/nexus/link/LinkServer$5;

    invoke-direct {v2, v0, v7}, Lorg/vekendian/nexus/link/LinkServer$5;-><init>(Lorg/vekendian/nexus/link/LinkServer;Lorg/vekendian/nexus/link/LinkServer$Job;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v1

    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->future:Ljava/util/concurrent/Future;
    :try_end_aa
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_9d .. :try_end_aa} :catch_ab

    goto :goto_b3

    .line 523
    :catch_ab
    const-string v1, "error"

    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 524
    const-string v1, "queue-full"

    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    .line 526
    :goto_b3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 527
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0xca

    .line 526
    invoke-direct {v0, v4, v2, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 530
    :cond_da
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_12f

    .line 531
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, v0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 532
    new-instance v2, Lorg/vekendian/nexus/link/LinkServer$6;

    invoke-direct {v2, v0}, Lorg/vekendian/nexus/link/LinkServer$6;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 537
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "{\"ok\":true,\"runs\":["

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 539
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v3, 0x0

    :goto_ff
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_122

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/vekendian/nexus/link/LinkServer$Job;

    add-int/lit8 v6, v3, 0x1

    if-lez v3, :cond_114

    const/16 v3, 0x2c

    .line 540
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 541
    :cond_114
    invoke-static {v5, v12}, Lorg/vekendian/nexus/link/LinkServer;->jobJson(Lorg/vekendian/nexus/link/LinkServer$Job;Z)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x32

    if-lt v6, v3, :cond_120

    goto :goto_122

    :cond_120
    move v3, v6

    goto :goto_ff

    .line 544
    :cond_122
    :goto_122
    const-string v1, "]}"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 545
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v4, v13, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 548
    :cond_12f
    invoke-direct {v0, v4, v8, v7, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_133
    const/16 v3, 0x9

    .line 551
    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    .line 552
    const-string v3, "/result"

    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_14b

    .line 554
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    add-int/lit8 v5, v5, -0x7

    invoke-virtual {v2, v12, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    .line 555
    :cond_14b
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/vekendian/nexus/link/LinkServer$Job;

    if-nez v2, :cond_15d

    const/16 v1, 0x194

    .line 557
    const-string v2, "{\"ok\":false,\"error\":\"unknown-run\"}"

    invoke-direct {v0, v4, v1, v2, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 560
    :cond_15d
    const-string v5, "DELETE"

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_18f

    if-nez v3, :cond_18f

    .line 561
    invoke-direct {v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->cancelJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V

    .line 562
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v3}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 563
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 562
    invoke-direct {v0, v4, v13, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 566
    :cond_18f
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_199

    .line 567
    invoke-direct {v0, v4, v8, v7, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_199
    if-eqz v3, :cond_24a

    .line 571
    const-string v1, "running"

    iget-object v3, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22d

    const-string v1, "queued"

    iget-object v3, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b1

    goto/16 :goto_22d

    .line 574
    :cond_1b1
    const-string v1, "ok"

    iget-object v3, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v3, ",\"ms\":"

    if-eqz v1, :cond_1ee

    .line 575
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ",\"result\":"

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->result:Ljava/lang/String;

    iget-boolean v6, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->json:Z

    .line 576
    invoke-static {v5, v6}, Lorg/vekendian/nexus/link/LinkServer;->resultJson(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 575
    invoke-direct {v0, v4, v13, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 579
    :cond_1ee
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v5, "{\"ok\":false,\"id\":"

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 580
    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ",\"error\":"

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    .line 581
    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x1f4

    .line 579
    invoke-direct {v0, v4, v2, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 572
    :cond_22d
    :goto_22d
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "{\"ok\":false,\"error\":\"not-ready\",\"status\":"

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 573
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x199

    .line 572
    invoke-direct {v0, v4, v2, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_24a
    const/4 v1, 0x1

    .line 585
    invoke-static {v2, v1}, Lorg/vekendian/nexus/link/LinkServer;->jobJson(Lorg/vekendian/nexus/link/LinkServer$Job;Z)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v4, v13, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    .registers 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 923
    const-string v5, "application/json; charset=utf-8"

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 928
    const-string v0, "UTF-8"

    invoke-virtual {p3, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p3

    .line 929
    new-instance v1, Ljava/lang/StringBuilder;

    const/16 v2, 0xa0

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 930
    const-string v2, "HTTP/1.1 "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkServer;->reason(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\r\nContent-Type: "

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 931
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\r\nContent-Length: "

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 932
    array-length p2, p3

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, "\r\nConnection: close\r\nCache-Control: no-store\r\n"

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 935
    const-string p2, "\r\n"

    if-eqz p4, :cond_46

    .line 936
    const-string p5, "WWW-Authenticate: "

    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 938
    :cond_46
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 939
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/io/OutputStream;->write([B)V

    .line 940
    invoke-virtual {p1, p3}, Ljava/io/OutputStream;->write([B)V

    .line 941
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    return-void
.end method

.method private serve(Ljava/net/Socket;)V
    .registers 12

    const/16 v0, 0x3a98

    .line 191
    :try_start_2
    invoke-virtual {p1, v0}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 192
    invoke-virtual {p1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    .line 193
    invoke-virtual {p1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v1

    const/16 v2, 0x2000

    .line 194
    invoke-static {v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->readLine(Ljava/io/InputStream;I)Ljava/lang/String;

    move-result-object v3
    :try_end_13
    .catchall {:try_start_2 .. :try_end_13} :catchall_71

    if-nez v3, :cond_19

    .line 225
    :try_start_15
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_18
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_18} :catch_18

    :catch_18
    return-void

    .line 198
    :cond_19
    :try_start_19
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 199
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    .line 201
    :cond_22
    :goto_22
    invoke-static {v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->readLine(Ljava/io/InputStream;I)Ljava/lang/String;

    move-result-object v6
    :try_end_26
    .catchall {:try_start_19 .. :try_end_26} :catchall_71

    if-nez v6, :cond_2c

    .line 225
    :try_start_28
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_2b
    .catch Ljava/io/IOException; {:try_start_28 .. :try_end_2b} :catch_2b

    :catch_2b
    return-void

    .line 205
    :cond_2c
    :try_start_2c
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    add-int/2addr v5, v7

    if-le v5, v2, :cond_3f

    .line 207
    const-string v0, "{\"ok\":false,\"error\":\"headers-too-large\"}"

    const/4 v2, 0x0

    const/16 v3, 0x190

    invoke-direct {p0, v1, v3, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_3b
    .catchall {:try_start_2c .. :try_end_3b} :catchall_71

    .line 225
    :try_start_3b
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_3e
    .catch Ljava/io/IOException; {:try_start_3b .. :try_end_3e} :catch_3e

    :catch_3e
    return-void

    .line 210
    :cond_3f
    :try_start_3f
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_4c

    .line 219
    invoke-direct {p0, v3, v4, v0, v1}, Lorg/vekendian/nexus/link/LinkServer;->route(Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)V
    :try_end_48
    .catchall {:try_start_3f .. :try_end_48} :catchall_71

    .line 225
    :try_start_48
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_4b
    .catch Ljava/io/IOException; {:try_start_48 .. :try_end_4b} :catch_74

    return-void

    :cond_4c
    const/16 v7, 0x3a

    .line 213
    :try_start_4e
    invoke-virtual {v6, v7}, Ljava/lang/String;->indexOf(I)I

    move-result v7

    if-lez v7, :cond_22

    const/4 v8, 0x0

    .line 215
    invoke-virtual {v6, v8, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v8, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    add-int/lit8 v7, v7, 0x1

    .line 216
    invoke-virtual {v6, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    .line 215
    invoke-interface {v4, v8, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_70
    .catchall {:try_start_4e .. :try_end_70} :catchall_71

    goto :goto_22

    .line 225
    :catchall_71
    :try_start_71
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_74
    .catch Ljava/io/IOException; {:try_start_71 .. :try_end_74} :catch_74

    :catch_74
    return-void
.end method

.method private static timeoutMs(Ljava/util/Map;Ljava/util/Map;)J
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)J"
        }
    .end annotation

    .line 408
    const-string v0, "timeout_ms"

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    if-nez p0, :cond_12

    .line 410
    const-string p0, "x-nexus-timeout-ms"

    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    :cond_12
    const-wide/16 v0, 0x0

    if-eqz p0, :cond_35

    .line 412
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_1d

    goto :goto_35

    :cond_1d
    const-wide/16 v2, -0x1

    .line 416
    :try_start_1f
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p0
    :try_end_27
    .catch Ljava/lang/NumberFormatException; {:try_start_1f .. :try_end_27} :catch_34

    cmp-long v4, p0, v0

    if-ltz v4, :cond_34

    const-wide/32 v0, 0x927c0

    cmp-long v4, p0, v0

    if-lez v4, :cond_33

    goto :goto_34

    :cond_33
    return-wide p0

    :catch_34
    :cond_34
    :goto_34
    return-wide v2

    :cond_35
    :goto_35
    return-wide v0
.end method

.method private trimJobs()V
    .registers 6

    .line 589
    :goto_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    const/16 v1, 0x80

    if-le v0, v1, :cond_58

    .line 591
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :cond_15
    :goto_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 592
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/vekendian/nexus/link/LinkServer$Job;

    iget-object v3, v3, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 593
    const-string v4, "running"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_15

    const-string v4, "queued"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3a

    goto :goto_15

    :cond_3a
    if-eqz v1, :cond_48

    .line 594
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v3, v1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result v3

    if-gez v3, :cond_15

    .line 595
    :cond_48
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    goto :goto_15

    :cond_4f
    if-nez v1, :cond_52

    goto :goto_58

    .line 599
    :cond_52
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_58
    :goto_58
    return-void
.end method

.method private watch(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;)V
    .registers 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            "Ljava/io/OutputStream;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p5

    .line 660
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object v4

    .line 661
    const-string v5, "/v1/watch"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    const/16 v6, 0x2c

    const-string v7, "0"

    const-string v8, "{\"ok\":false,\"error\":\"method-not-allowed\"}"

    const/16 v9, 0x195

    const-string v10, "GET"

    const-string v14, "}"

    const/16 v15, 0x190

    const/16 v11, 0xc8

    const/16 v16, 0x1

    if-eqz v5, :cond_149

    .line 662
    const-string v2, "POST"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_105

    move-object/from16 v2, p3

    move-object/from16 v5, p4

    .line 663
    invoke-direct {v1, v2, v5, v3}, Lorg/vekendian/nexus/link/LinkServer;->readBodyText(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_39

    return-void

    .line 665
    :cond_39
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->parseKv(Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    .line 666
    const-string v2, "address"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->parseHexLenient(Ljava/lang/String;)J

    move-result-wide v5

    .line 667
    const-string v2, "module"

    const-string v8, ""

    invoke-static {v0, v2, v8}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 668
    const-string v8, "offset"

    invoke-static {v0, v8, v7}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lorg/vekendian/nexus/link/LinkServer;->parseHexLenient(Ljava/lang/String;)J

    move-result-wide v8

    .line 669
    const-string v7, "type"

    const-string v10, "w"

    invoke-static {v0, v7, v10}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 670
    const-string v7, "len"

    const-string v11, "4"

    invoke-static {v0, v7, v11}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-wide/16 v12, 0x4

    invoke-static {v7, v12, v13}, Lorg/vekendian/nexus/link/LinkServer;->parseDecLenient(Ljava/lang/String;J)J

    move-result-wide v11

    long-to-int v11, v11

    .line 671
    const-string v7, "true"

    const-string v12, "backtrace"

    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8f

    const-string v7, "1"

    .line 672
    invoke-interface {v0, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    invoke-virtual {v7, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8d

    goto :goto_8f

    :cond_8d
    const/4 v12, 0x0

    goto :goto_90

    :cond_8f
    :goto_8f
    const/4 v12, 0x1

    .line 673
    :goto_90
    const-string v7, "mode"

    const-string v13, "sampled"

    invoke-static {v0, v7, v13}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    move-object v7, v2

    const/4 v2, 0x0

    const/16 v17, 0x0

    .line 676
    :try_start_9c
    invoke-virtual/range {v4 .. v13}, Lorg/vekendian/nexus/modules/WatchHost;->create(JLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object v0
    :try_end_a0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_9c .. :try_end_a0} :catch_e7

    .line 683
    iget-wide v5, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v4, v5, v6}, Lorg/vekendian/nexus/modules/WatchHost;->start(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object v0

    .line 684
    const-string v4, "running"

    iget-object v5, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    const/16 v5, 0xc9

    if-eqz v4, :cond_b5

    const/16 v15, 0xc9

    goto :goto_c1

    .line 685
    :cond_b5
    const-string v4, "unavailable"

    iget-object v6, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_c1

    const/16 v15, 0x1f7

    .line 686
    :cond_c1
    :goto_c1
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v6, "{\"ok\":"

    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-ne v15, v5, :cond_cc

    const/4 v5, 0x1

    goto :goto_cd

    :cond_cc
    const/4 v5, 0x0

    :goto_cd
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v5, ",\"watch\":"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 687
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 686
    invoke-direct {v1, v3, v15, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :catch_e7
    move-exception v0

    .line 679
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "{\"ok\":false,\"error\":"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 680
    invoke-virtual {v0}, Ljava/lang/IllegalArgumentException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 679
    invoke-direct {v1, v3, v15, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_105
    const/4 v2, 0x0

    const/16 v17, 0x0

    .line 690
    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_145

    .line 691
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v5, "{\"ok\":true,\"watches\":["

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 693
    invoke-virtual {v4}, Lorg/vekendian/nexus/modules/WatchHost;->list()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_11d
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_138

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    if-nez v16, :cond_12e

    .line 694
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 696
    :cond_12e
    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkServer;->watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v16, 0x0

    goto :goto_11d

    .line 698
    :cond_138
    const-string v4, "]}"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 699
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v3, v11, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 702
    :cond_145
    invoke-direct {v1, v3, v9, v8, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_149
    const/4 v5, 0x0

    const/4 v12, 0x0

    const/16 v13, 0xa

    .line 705
    invoke-virtual {v2, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    .line 706
    const-string v13, "/events"

    invoke-virtual {v2, v13}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_163

    .line 708
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v17

    add-int/lit8 v15, v17, -0x7

    invoke-virtual {v2, v5, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    .line 711
    :cond_163
    :try_start_163
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v5
    :try_end_167
    .catch Ljava/lang/NumberFormatException; {:try_start_163 .. :try_end_167} :catch_233

    .line 716
    invoke-virtual {v4, v5, v6}, Lorg/vekendian/nexus/modules/WatchHost;->find(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object v2

    if-nez v2, :cond_175

    const/16 v0, 0x194

    .line 718
    const-string v2, "{\"ok\":false,\"error\":\"unknown-watch\"}"

    invoke-direct {v1, v3, v0, v2, v12}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 721
    :cond_175
    const-string v15, "DELETE"

    invoke-virtual {v15, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_188

    if-nez v13, :cond_188

    .line 722
    invoke-virtual {v4, v5, v6}, Lorg/vekendian/nexus/modules/WatchHost;->clear(J)Z

    .line 723
    const-string v0, "{\"ok\":true,\"cleared\":true}"

    invoke-direct {v1, v3, v11, v0, v12}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 726
    :cond_188
    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_192

    .line 727
    invoke-direct {v1, v3, v9, v8, v12}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_192
    if-eqz v13, :cond_21a

    .line 731
    const-string v0, "since"

    move-object/from16 v4, p6

    invoke-static {v4, v0, v7}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-wide/16 v4, 0x0

    invoke-static {v0, v4, v5}, Lorg/vekendian/nexus/link/LinkServer;->parseDecLenient(Ljava/lang/String;J)J

    move-result-wide v4

    .line 733
    invoke-static {v2, v4, v5}, Lorg/vekendian/nexus/link/LinkServer;->watchEvents(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;

    move-result-object v0

    .line 734
    new-instance v6, Ljava/lang/StringBuilder;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "{\"ok\":true,\"id\":"

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v8, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v7, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v8, ",\"events\":["

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 737
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_1c4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1dd

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    const/16 v15, 0x2c

    if-nez v16, :cond_1d7

    .line 738
    invoke-virtual {v6, v15}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 740
    :cond_1d7
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v16, 0x0

    goto :goto_1c4

    .line 742
    :cond_1dd
    const-string v7, "],\"cursor\":"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    int-to-long v7, v0

    add-long/2addr v4, v7

    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 743
    const-string v0, ",\"hits\":"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 744
    const-string v0, ",\"lost\":"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 745
    const-string v0, ",\"status\":"

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x7d

    .line 746
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 747
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v3, v11, v0, v12}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 750
    :cond_21a
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v4, "{\"ok\":true,\"watch\":"

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v3, v11, v0, v12}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 713
    :catch_233
    const-string v0, "{\"ok\":false,\"error\":\"bad-watch-id\"}"

    const/16 v2, 0x190

    invoke-direct {v1, v3, v2, v0, v12}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private static watchEvents(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/vekendian/nexus/modules/WatchHost$Spec;",
            "J)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 755
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost;->eventsSince(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private static watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;
    .registers 4

    .line 759
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "{\"id\":"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 760
    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 761
    const-string v1, ",\"address\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->address:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 762
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_36

    .line 763
    const-string v1, ",\"module\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 764
    const-string v1, ",\"offset\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->offset:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 766
    :cond_36
    const-string v1, ",\"type\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 767
    const-string v1, ",\"len\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->len:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 768
    const-string v1, ",\"backtrace\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->backtrace:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 769
    const-string v1, ",\"mode\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->mode:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 770
    const-string v1, ",\"status\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 771
    const-string v1, ",\"hits\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 772
    const-string v1, ",\"lost\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 773
    const-string v1, ",\"pid\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->pid:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 774
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_a8

    .line 775
    const-string v1, ",\"error\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_a8
    const/16 p0, 0x7d

    .line 777
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 778
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static wrapJsonSource(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 450
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "local __r=(function()\n"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\nend)()\nlocal __seen={}\nlocal function __esc(s) local o=\'\"\' for i=1,#s do local c=string.byte(s,i) if c==34 then o=o..\'\\\\\"\' elseif c==92 then o=o..\'\\\\\\\\\' elseif c==10 then o=o..\'\\\\n\' elseif c==13 then o=o..\'\\\\r\' elseif c==9 then o=o..\'\\\\t\' elseif c<32 then o=o..string.format(\'\\\\u%04x\',c) else o=o..string.char(c) end end return o..\'\"\' end\nlocal __enc\n__enc=function(v,d)\n local t=type(v)\n if t==\'nil\' then return \'null\' end\n if t==\'boolean\' then return v and \'true\' or \'false\' end\n if t==\'number\' then local s=tostring(v) if string.match(s,\'^-?%d+$\') then return s end local f=string.format(\'%.17g\',v) if string.match(f,\'^[%-%d%.eE+]+$\') then return f end return s end\n if t==\'string\' then return __esc(v) end\n if t==\'table\' then\n  if d>=6 then return \'\"...\"\' end\n  if __seen[v] then return \'\"<cycle>\"\' end\n  __seen[v]=true\n  local n=#v local cnt=0 local isarr=true\n  for k in pairs(v) do cnt=cnt+1 if type(k)~=\'number\' or k<1 or k>n or math.floor(k)~=k then isarr=false end end\n  local parts={}\n  if isarr and cnt==n and n>0 then for i=1,n do parts[#parts+1]=__enc(v[i],d+1) end __seen[v]=nil return \'[\'..table.concat(parts,\',\')..\']\' end\n  local keys={} for k in pairs(v) do keys[#keys+1]=k end\n  table.sort(keys,function(a,b) return tostring(a)<tostring(b) end)\n  for _,k in ipairs(keys) do parts[#parts+1]=__esc(tostring(k))..\':\'..__enc(v[k],d+1) end\n  __seen[v]=nil return \'{\'..table.concat(parts,\',\')..\'}\'\n end\n return __esc(tostring(v))\nend\nreturn __enc(__r,0)\n"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public address()Ljava/lang/String;
    .registers 3

    .line 128
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    .line 129
    const-string v1, "127.0.0.1"

    if-nez v0, :cond_7

    return-object v1

    .line 132
    :cond_7
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getInetAddress()Ljava/net/InetAddress;

    move-result-object v0

    if-nez v0, :cond_e

    return-object v1

    .line 133
    :cond_e
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public port()I
    .registers 2

    .line 122
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 123
    :cond_6
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getLocalPort()I

    move-result v0

    return v0
.end method

.method public running()Z
    .registers 2

    .line 137
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    return v0
.end method

.method public start(I)V
    .registers 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 104
    new-instance v0, Ljava/net/ServerSocket;

    invoke-direct {v0}, Ljava/net/ServerSocket;-><init>()V

    const/4 v1, 0x1

    .line 105
    invoke-virtual {v0, v1}, Ljava/net/ServerSocket;->setReuseAddress(Z)V

    .line 109
    new-instance v2, Ljava/net/InetSocketAddress;

    const-string v3, "127.0.0.1"

    invoke-static {v3}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v3

    invoke-direct {v2, v3, p1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    const/16 p1, 0x8

    invoke-virtual {v0, v2, p1}, Ljava/net/ServerSocket;->bind(Ljava/net/SocketAddress;I)V

    .line 110
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    .line 111
    iput-boolean v1, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    .line 112
    new-instance p1, Ljava/lang/Thread;

    new-instance v0, Lorg/vekendian/nexus/link/LinkServer$3;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkServer$3;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    const-string v2, "nexus-link-accept"

    invoke-direct {p1, v0, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 117
    invoke-virtual {p1, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 118
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public stop()V
    .registers 3

    const/4 v0, 0x0

    .line 141
    iput-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    .line 142
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    const/4 v1, 0x0

    .line 143
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-eqz v0, :cond_d

    .line 146
    :try_start_a
    invoke-virtual {v0}, Ljava/net/ServerSocket;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_d} :catch_d

    .line 152
    :catch_d
    :cond_d
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->stop()V

    .line 153
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->httpPool:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 154
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobPool:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    return-void
.end method

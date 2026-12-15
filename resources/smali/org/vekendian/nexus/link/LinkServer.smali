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
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v7, Ljava/util/concurrent/LinkedBlockingQueue;

    const/16 v1, 0x10

    invoke-direct {v7, v1}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>(I)V

    new-instance v8, Lorg/vekendian/nexus/link/LinkServer$1;

    invoke-direct {v8, p0}, Lorg/vekendian/nexus/link/LinkServer$1;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    const/4 v2, 0x2

    const/4 v3, 0x4

    const-wide/16 v4, 0x1e

    move-object v1, v0

    invoke-direct/range {v1 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->httpPool:Ljava/util/concurrent/ExecutorService;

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

    return-void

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

    .line 829
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_35

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_c

    goto :goto_35

    :cond_c
    const-string v0, "authorization"

    .line 832
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_17

    return v1

    :cond_17
    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x7

    const-string v5, "Bearer "

    move-object v2, p1

    .line 837
    invoke-virtual/range {v2 .. v7}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    move-result v0

    if-nez v0, :cond_25

    return v1

    .line 840
    :cond_25
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    const/4 v1, 0x7

    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lorg/vekendian/nexus/link/LinkServer;->constantTimeEquals(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_35
    :goto_35
    return v1
.end method

.method private cancel(Ljava/io/OutputStream;)V
    .registers 7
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

    const-string v0, "{\"ok\":true,\"interrupted\":true}"

    .line 455
    invoke-direct {p0, p1, v1, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 458
    :cond_11
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->busyLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_43

    const/16 v1, 0x199

    .line 460
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "{\"error\":\"script-running\",\"script\":"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 461
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ",\"hint\":\""

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "Ask the user to stop the running script, then retry."

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\"}"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 460
    invoke-direct {p0, p1, v1, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_43
    const-string v0, "{\"ok\":true,\"interrupted\":false,\"reason\":\"idle\"}"

    .line 464
    invoke-direct {p0, p1, v1, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private cancelJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V
    .registers 4

    .line 604
    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v1, "queued"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_19

    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->future:Ljava/util/concurrent/Future;

    if-eqz v0, :cond_19

    .line 605
    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->future:Ljava/util/concurrent/Future;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    const-string v0, "cancelled"

    .line 606
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    goto :goto_2c

    .line 607
    :cond_19
    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v1, "running"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 608
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->cancelCurrent()Z

    const-string v0, "interrupted"

    .line 609
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    :cond_2c
    :goto_2c
    return-void
.end method

.method private static constantTimeEquals(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 7

    .line 845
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

    .line 849
    :goto_e
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v0, v3, :cond_21

    .line 850
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v3

    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v4

    xor-int/2addr v3, v4

    or-int/2addr v1, v3

    add-int/lit8 v0, v0, 0x1

    goto :goto_e

    :cond_21
    if-nez v1, :cond_24

    const/4 v2, 0x1

    :cond_24
    return v2
.end method

.method private executeJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V
    .registers 10

    const-string v0, "stuck"

    const-string v1, "running"

    .line 614
    iput-object v1, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 615
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 616
    iget-object v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->kind:Ljava/lang/String;

    const-string v4, "run-file"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    .line 617
    iget-boolean v4, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->json:Z

    if-eqz v4, :cond_1d

    iget-object v4, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    invoke-static {v4}, Lorg/vekendian/nexus/link/LinkServer;->wrapJsonSource(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    goto :goto_1f

    :cond_1d
    iget-object v4, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    :goto_1f
    if-eqz v3, :cond_2e

    .line 619
    :try_start_21
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    iget-object v4, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    iget-wide v5, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    iget-object v7, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->requestId:Ljava/lang/String;

    invoke-virtual {v3, v4, v5, v6, v7}, Lorg/vekendian/nexus/link/LinkLua;->runFile(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_38

    .line 620
    :cond_2e
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    iget-wide v5, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    iget-object v7, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->requestId:Ljava/lang/String;

    invoke-virtual {v3, v4, v5, v6, v7}, Lorg/vekendian/nexus/link/LinkLua;->run(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :goto_38
    iput-object v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->result:Ljava/lang/String;

    const-string v3, "ok"

    .line 621
    iput-object v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;
    :try_end_3e
    .catch Lorg/vekendian/nexus/link/LinkLua$LinkTimeout; {:try_start_21 .. :try_end_3e} :catch_9e
    .catch Lorg/vekendian/nexus/link/LinkBusy; {:try_start_21 .. :try_end_3e} :catch_5e
    .catchall {:try_start_21 .. :try_end_3e} :catchall_47

    .line 633
    :goto_3e
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sub-long/2addr v3, v1

    iput-wide v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    goto/16 :goto_bd

    :catchall_47
    move-exception v0

    .line 629
    :try_start_48
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 630
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    const-string v3, "agent run interrupted"

    .line 631
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_59

    const-string v0, "interrupted"

    goto :goto_5b

    :cond_59
    const-string v0, "error"

    :goto_5b
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    goto :goto_3e

    :catch_5e
    move-exception v3

    .line 626
    iget-object v4, v3, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_68

    goto :goto_6a

    :cond_68
    const-string v0, "busy"

    :goto_6a
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 627
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v3, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v3, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_92

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, ": "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v3, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_94

    :cond_92
    const-string v3, ""

    :goto_94
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    goto :goto_3e

    :catch_9e
    const-string v0, "timeout"

    .line 623
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 624
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "timeout after "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, " ms"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;
    :try_end_bc
    .catchall {:try_start_48 .. :try_end_bc} :catchall_be

    goto :goto_3e

    :goto_bd
    return-void

    :catchall_be
    move-exception v0

    .line 633
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sub-long/2addr v3, v1

    iput-wide v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    .line 634
    throw v0
.end method

.method private static hostAllowed(Ljava/lang/String;)Z
    .registers 4

    const/4 v0, 0x1

    if-eqz p0, :cond_59

    .line 812
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_a

    goto :goto_59

    .line 815
    :cond_a
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "["

    .line 817
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_2b

    const/16 v1, 0x5d

    .line 818
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-lez v1, :cond_37

    add-int/2addr v1, v0

    .line 819
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    goto :goto_37

    :cond_2b
    const/16 v1, 0x3a

    .line 821
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-lez v1, :cond_37

    .line 822
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    :cond_37
    :goto_37
    const-string v1, "127.0.0.1"

    .line 824
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_59

    const-string v1, "localhost"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_59

    const-string v1, "[::1]"

    .line 825
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_59

    const-string v1, "::1"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_58

    goto :goto_59

    :cond_58
    const/4 v0, 0x0

    :cond_59
    :goto_59
    return v0
.end method

.method private static jobJson(Lorg/vekendian/nexus/link/LinkServer$Job;Z)Ljava/lang/String;
    .registers 5

    .line 638
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "{\"ok\":true,\"id\":"

    .line 639
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"status\":"

    .line 640
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"kind\":"

    .line 641
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->kind:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"ms\":"

    .line 642
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    if-eqz p1, :cond_6c

    .line 644
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v1, "ok"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_56

    const-string p1, ",\"result\":"

    .line 645
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->result:Ljava/lang/String;

    iget-boolean p0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->json:Z

    invoke-static {p1, p0}, Lorg/vekendian/nexus/link/LinkServer;->resultJson(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_6c

    .line 646
    :cond_56
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_6c

    const-string p1, ",\"error\":"

    .line 647
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_6c
    :goto_6c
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

    .line 785
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    if-nez p0, :cond_9

    goto :goto_a

    :cond_9
    move-object p2, p0

    :goto_a
    return-object p2
.end method

.method private static message(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 856
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 857
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_14

    :cond_c
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    :cond_14
    return-object v0
.end method

.method private static parseDecLenient(Ljava/lang/String;J)J
    .registers 3

    if-nez p0, :cond_3

    return-wide p1

    .line 804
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
    return-wide p1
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

    .line 790
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "[&\\n]"

    .line 791
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_e
    if-ge v3, v1, :cond_32

    aget-object v4, p0, v3

    const/16 v5, 0x3d

    .line 792
    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-lez v5, :cond_2f

    .line 794
    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    add-int/lit8 v5, v5, 0x1

    .line 795
    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    .line 794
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

    const-string p0, "null"

    return-object p0

    .line 874
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x10

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/16 v1, 0x22

    .line 875
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v2, 0x0

    .line 876
    :goto_16
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v2, v3, :cond_76

    .line 877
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

    .line 896
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "\\u"

    .line 897
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 898
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    :goto_43
    const/4 v5, 0x4

    if-ge v4, v5, :cond_4e

    const/16 v5, 0x30

    .line 899
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_43

    .line 901
    :cond_4e
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 903
    :cond_52
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_56
    const-string v3, "\\\\"

    .line 883
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_5c
    const-string v3, "\\\""

    .line 880
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_62
    const-string v3, "\\r"

    .line 889
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_68
    const-string v3, "\\n"

    .line 886
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_6e
    const-string v3, "\\t"

    .line 892
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_73
    add-int/lit8 v2, v2, 0x1

    goto :goto_16

    .line 907
    :cond_76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 908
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

    .line 983
    new-array v0, p1, [B

    const/4 v1, 0x0

    :goto_3
    if-ge v1, p1, :cond_11

    sub-int v2, p1, v1

    .line 986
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

    const-string v0, "content-length"

    .line 376
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const/16 v0, 0x190

    const/4 v1, 0x0

    if-nez p1, :cond_13

    const-string p1, "{\"ok\":false,\"error\":\"content-length-required\"}"

    .line 378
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

    const-string p1, "{\"ok\":false,\"error\":\"body-truncated\"}"

    .line 395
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

    :cond_3c
    :goto_3c
    const-string p1, "{\"ok\":false,\"error\":\"body-too-large\",\"limit\":65536}"

    .line 389
    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-object v1

    :catch_42
    const-string p1, "{\"ok\":false,\"error\":\"content-length-invalid\"}"

    .line 385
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

    .line 963
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    const/16 v1, 0x50

    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 965
    :goto_7
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    move-result v1

    const/4 v2, 0x0

    const-string v3, "ISO-8859-1"

    const/4 v4, -0x1

    if-eq v1, v4, :cond_38

    const/16 v4, 0xa

    if-ne v1, v4, :cond_2d

    .line 967
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    .line 968
    array-length p1, p0

    if-lez p1, :cond_26

    add-int/lit8 v0, p1, -0x1

    .line 969
    aget-byte v0, p0, v0

    const/16 v1, 0xd

    if-ne v0, v1, :cond_26

    add-int/lit8 p1, p1, -0x1

    .line 972
    :cond_26
    new-instance v0, Ljava/lang/String;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, p1, v3}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    return-object v0

    .line 974
    :cond_2d
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v3

    if-lt v3, p1, :cond_34

    return-object v2

    .line 977
    :cond_34
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    goto :goto_7

    .line 979
    :cond_38
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result p0

    if-nez p0, :cond_3f

    goto :goto_48

    :cond_3f
    new-instance v2, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    invoke-direct {v2, p0, v3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    :goto_48
    return-object v2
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

    const-string p0, "Internal Server Error"

    return-object p0

    :pswitch_16
    const-string p0, "Method Not Allowed"

    return-object p0

    :pswitch_19
    const-string p0, "Not Found"

    return-object p0

    :pswitch_1c
    const-string p0, "Forbidden"

    return-object p0

    :cond_1f
    const-string p0, "Unauthorized"

    return-object p0

    :cond_22
    const-string p0, "Bad Request"

    return-object p0

    :cond_25
    const-string p0, "Conflict"

    return-object p0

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

    move-object/from16 v8, p0

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    const-string v0, " "

    move-object/from16 v1, p1

    .line 234
    invoke-virtual {v1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    .line 235
    array-length v1, v0

    const/16 v2, 0x190

    const/4 v4, 0x0

    const/4 v6, 0x2

    if-ge v1, v6, :cond_1b

    const-string v0, "{\"ok\":false,\"error\":\"malformed-request\"}"

    .line 236
    invoke-direct {v8, v5, v2, v0, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1b
    const/4 v1, 0x0

    .line 239
    aget-object v6, v0, v1

    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v6, v7}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x1

    .line 240
    aget-object v0, v0, v7

    .line 241
    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    const/16 v9, 0x3f

    .line 242
    invoke-virtual {v0, v9}, Ljava/lang/String;->indexOf(I)I

    move-result v9

    const-string v10, ""

    if-ltz v9, :cond_6e

    add-int/lit8 v11, v9, 0x1

    .line 244
    invoke-virtual {v0, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v11

    .line 245
    invoke-virtual {v0, v1, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const-string v9, "&"

    .line 246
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
    invoke-virtual {v13, v1, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v15

    add-int/lit8 v14, v14, 0x1

    invoke-virtual {v13, v14}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v13

    invoke-interface {v7, v15, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6b

    .line 250
    :cond_62
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v14

    if-lez v14, :cond_6b

    .line 251
    invoke-interface {v7, v13, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6b
    :goto_6b
    add-int/lit8 v12, v12, 0x1

    goto :goto_48

    :cond_6e
    move-object v9, v0

    const-string v0, "x-request-id"

    .line 255
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_7a

    goto :goto_7b

    :cond_7a
    move-object v10, v0

    :goto_7b
    const-string v0, "host"

    .line 257
    invoke-interface {v3, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->hostAllowed(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_8f

    const-string v0, "{\"ok\":false,\"error\":\"host-not-allowed\"}"

    .line 258
    invoke-direct {v8, v5, v2, v0, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_8f
    const-string v0, "origin"

    .line 261
    invoke-interface {v3, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9f

    const/16 v0, 0x193

    const-string v1, "{\"ok\":false,\"error\":\"origin-not-allowed\"}"

    .line 262
    invoke-direct {v8, v5, v0, v1, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_9f
    const-string v0, "transfer-encoding"

    .line 265
    invoke-interface {v3, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_ad

    const-string v0, "{\"ok\":false,\"error\":\"content-length-required\"}"

    .line 266
    invoke-direct {v8, v5, v2, v0, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_ad
    const-string v0, "/v1/health"

    .line 269
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "GET"

    const-string v2, "{\"ok\":false,\"error\":\"method-not-allowed\"}"

    const/16 v11, 0x195

    if-eqz v0, :cond_cd

    .line 270
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c5

    .line 271
    invoke-direct {v8, v5, v11, v2, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_c5
    const/16 v0, 0xc8

    const-string v1, "{\"ok\":true,\"link\":\"nexus\",\"version\":1,\"help\":\"/v1/help\",\"rules\":\"/v1/rules\",\"auth\":\"bearer\",\"features\":[\"run\",\"run-file\",\"cancel\",\"runs\",\"watch\"]}"

    .line 274
    invoke-direct {v8, v5, v0, v1, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 279
    :cond_cd
    invoke-direct {v8, v3}, Lorg/vekendian/nexus/link/LinkServer;->authorised(Ljava/util/Map;)Z

    move-result v0

    if-nez v0, :cond_dd

    const/16 v0, 0x191

    const-string v1, "{\"ok\":false,\"error\":\"token-required\",\"hint\":\"Send Authorization: Bearer <token>. The token is in Nexus > Settings > Nexus Link > Server.\"}"

    const-string v2, "Bearer"

    .line 280
    invoke-direct {v8, v5, v0, v1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_dd
    const-string v0, "/v1/help"

    .line 284
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_17e

    const-string v12, "/v1/rules"

    invoke-virtual {v12, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_ef

    goto/16 :goto_17e

    :cond_ef
    const-string v0, "/v1/run"

    .line 294
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "/v1/run-file"

    const-string v12, "POST"

    if-nez v0, :cond_162

    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_103

    goto/16 :goto_162

    :cond_103
    const-string v0, "/v1/cancel"

    .line 302
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_119

    .line 303
    invoke-virtual {v12, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_115

    .line 304
    invoke-direct {v8, v5, v11, v2, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 307
    :cond_115
    invoke-direct {v8, v5}, Lorg/vekendian/nexus/link/LinkServer;->cancel(Ljava/io/OutputStream;)V

    return-void

    :cond_119
    const-string v0, "/v1/runs"

    .line 310
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_152

    const-string v0, "/v1/runs/"

    invoke-virtual {v9, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_12a

    goto :goto_152

    :cond_12a
    const-string v0, "/v1/watch"

    .line 314
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_143

    const-string v0, "/v1/watch/"

    invoke-virtual {v9, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_13b

    goto :goto_143

    :cond_13b
    const/16 v0, 0x194

    const-string v1, "{\"ok\":false,\"error\":\"not-found\"}"

    .line 318
    invoke-direct {v8, v5, v0, v1, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_143
    :goto_143
    move-object/from16 v0, p0

    move-object v1, v6

    move-object v2, v9

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object v6, v7

    .line 315
    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkServer;->watch(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;)V

    return-void

    :cond_152
    :goto_152
    move-object/from16 v0, p0

    move-object v1, v6

    move-object v2, v9

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object v6, v7

    move-object v7, v10

    .line 311
    invoke-direct/range {v0 .. v7}, Lorg/vekendian/nexus/link/LinkServer;->runs(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;Ljava/lang/String;)V

    return-void

    .line 295
    :cond_162
    :goto_162
    invoke-virtual {v12, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16c

    .line 296
    invoke-direct {v8, v5, v11, v2, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 299
    :cond_16c
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object v5, v7

    move-object v6, v10

    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkServer;->run(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;ZLjava/util/Map;Ljava/lang/String;)V

    return-void

    .line 285
    :cond_17e
    :goto_17e
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_188

    .line 286
    invoke-direct {v8, v5, v11, v2, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 289
    :cond_188
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_197

    .line 290
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkHelp;->render(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_19b

    :cond_197
    invoke-static {}, Lorg/vekendian/nexus/link/LinkRules;->render()Ljava/lang/String;

    move-result-object v0

    :goto_19b
    move-object v3, v0

    const/16 v2, 0xc8

    const/4 v4, 0x0

    const-string v6, "text/plain; charset=utf-8"

    move-object/from16 v0, p0

    move-object/from16 v1, p4

    move-object v5, v6

    .line 291
    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private run(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;ZLjava/util/Map;Ljava/lang/String;)V
    .registers 13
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

    .line 336
    invoke-direct {p0, p1, p2, p3}, Lorg/vekendian/nexus/link/LinkServer;->readBodyText(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_7

    return-void

    .line 340
    :cond_7
    invoke-static {p5, p1}, Lorg/vekendian/nexus/link/LinkServer;->timeoutMs(Ljava/util/Map;Ljava/util/Map;)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    const/16 p1, 0x190

    const/4 v4, 0x0

    cmp-long v5, v0, v2

    if-gez v5, :cond_1a

    const-string p2, "{\"ok\":false,\"error\":\"timeout-invalid\"}"

    .line 342
    invoke-direct {p0, p3, p1, p2, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1a
    const-string v2, "format"

    .line 345
    invoke-interface {p5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    const-string v2, "json"

    invoke-virtual {v2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-eqz p5, :cond_30

    if-eqz p4, :cond_30

    const-string p2, "{\"ok\":false,\"error\":\"format-not-supported-for-run-file\"}"

    .line 347
    invoke-direct {p0, p3, p1, p2, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_30
    if-eqz p5, :cond_37

    .line 351
    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkServer;->wrapJsonSource(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_38

    :cond_37
    move-object p1, p2

    .line 352
    :goto_38
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    const-string v5, "}"

    if-eqz p4, :cond_47

    .line 354
    :try_start_40
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {p1, p2, v0, v1, p6}, Lorg/vekendian/nexus/link/LinkLua;->runFile(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_4d

    .line 355
    :cond_47
    iget-object p2, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {p2, p1, v0, v1, p6}, Lorg/vekendian/nexus/link/LinkLua;->run(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_4d
    const/16 p2, 0xc8

    .line 356
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string p6, "{\"ok\":true,\"result\":"

    invoke-virtual {p4, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1, p5}, Lorg/vekendian/nexus/link/LinkServer;->resultJson(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ",\"ms\":"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 357
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p5

    sub-long/2addr p5, v2

    invoke-virtual {p4, p5, p6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 356
    invoke-direct {p0, p3, p2, p1, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_77
    .catch Lorg/vekendian/nexus/link/LinkLua$LinkTimeout; {:try_start_40 .. :try_end_77} :catch_d8
    .catch Lorg/vekendian/nexus/link/LinkBusy; {:try_start_40 .. :try_end_77} :catch_9b
    .catchall {:try_start_40 .. :try_end_77} :catchall_78

    goto :goto_df

    :catchall_78
    move-exception p1

    const/16 p2, 0x1f4

    .line 369
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string p5, "{\"ok\":false,\"error\":"

    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p3, p2, p1, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_df

    :catch_9b
    move-exception p1

    .line 362
    iget-object p2, p1, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    const-string p4, "stuck"

    invoke-virtual {p4, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const/16 p4, 0x199

    if-eqz p2, :cond_ae

    const-string p1, "{\"error\":\"stuck\",\"hint\":\"The previous agent run ignored the interrupt. Stop it from GameGuardian, then retry.\"}"

    .line 363
    invoke-direct {p0, p3, p4, p1, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_df

    .line 365
    :cond_ae
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p5, "{\"error\":\"script-running\",\"script\":"

    invoke-virtual {p2, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ",\"hint\":\""

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "Ask the user to stop the running script, then retry."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\"}"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p3, p4, p1, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_df

    :catch_d8
    const/16 p1, 0x1f8

    const-string p2, "{\"ok\":false,\"error\":\"timeout\",\"hint\":\"The run exceeded its deadline and was interrupted.\"}"

    .line 359
    invoke-direct {p0, p3, p1, p2, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    :goto_df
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

    const-string v6, "/v1/runs"

    .line 491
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

    if-eqz v6, :cond_139

    const-string v2, "POST"

    .line 492
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e0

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

    const-string v1, "{\"ok\":false,\"error\":\"timeout-invalid\"}"

    .line 497
    invoke-direct {v0, v4, v8, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_47
    const-string v6, "kind"

    .line 500
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    const-string v7, "file"

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    const-string v7, "format"

    .line 501
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-string v7, "json"

    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_69

    if-eqz v6, :cond_69

    const-string v1, "{\"ok\":false,\"error\":\"format-not-supported-for-run-file\"}"

    .line 503
    invoke-direct {v0, v4, v8, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 508
    :cond_69
    new-instance v7, Lorg/vekendian/nexus/link/LinkServer$Job;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "run-"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v9, v0, Lorg/vekendian/nexus/link/LinkServer;->jobSeq:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v12

    invoke-virtual {v8, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    if-eqz v6, :cond_87

    const-string v6, "run-file"

    goto :goto_89

    :cond_87
    const-string v6, "run"

    .line 509
    :goto_89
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
    invoke-direct/range {p0 .. p0}, Lorg/vekendian/nexus/link/LinkServer;->trimJobs()V

    .line 517
    :try_start_a0
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkServer;->jobPool:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lorg/vekendian/nexus/link/LinkServer$5;

    invoke-direct {v2, v0, v7}, Lorg/vekendian/nexus/link/LinkServer$5;-><init>(Lorg/vekendian/nexus/link/LinkServer;Lorg/vekendian/nexus/link/LinkServer$Job;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v1

    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->future:Ljava/util/concurrent/Future;
    :try_end_ad
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_a0 .. :try_end_ad} :catch_ae

    goto :goto_b6

    :catch_ae
    const-string v1, "error"

    .line 523
    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v1, "queue-full"

    .line 524
    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    :goto_b6
    const/16 v1, 0xca

    .line 526
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v3}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 527
    invoke-static {v3}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 526
    invoke-direct {v0, v4, v1, v2, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 530
    :cond_e0
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_135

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

    :goto_105
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_128

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/vekendian/nexus/link/LinkServer$Job;

    add-int/lit8 v6, v3, 0x1

    if-lez v3, :cond_11a

    const/16 v3, 0x2c

    .line 540
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 541
    :cond_11a
    invoke-static {v5, v12}, Lorg/vekendian/nexus/link/LinkServer;->jobJson(Lorg/vekendian/nexus/link/LinkServer$Job;Z)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v3, 0x32

    if-lt v6, v3, :cond_126

    goto :goto_128

    :cond_126
    move v3, v6

    goto :goto_105

    :cond_128
    :goto_128
    const-string v1, "]}"

    .line 544
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 545
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v4, v13, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 548
    :cond_135
    invoke-direct {v0, v4, v8, v7, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_139
    const/16 v3, 0x9

    .line 551
    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    const-string v3, "/result"

    .line 552
    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_151

    .line 554
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    add-int/lit8 v5, v5, -0x7

    invoke-virtual {v2, v12, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    .line 555
    :cond_151
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/vekendian/nexus/link/LinkServer$Job;

    if-nez v2, :cond_163

    const/16 v1, 0x194

    const-string v2, "{\"ok\":false,\"error\":\"unknown-run\"}"

    .line 557
    invoke-direct {v0, v4, v1, v2, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_163
    const-string v5, "DELETE"

    .line 560
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_198

    if-nez v3, :cond_198

    .line 561
    invoke-direct {v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->cancelJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V

    .line 562
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
    :cond_198
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a2

    .line 567
    invoke-direct {v0, v4, v8, v7, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1a2
    if-eqz v3, :cond_25c

    .line 571
    iget-object v1, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v3, "running"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_23c

    iget-object v1, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v3, "queued"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1ba

    goto/16 :goto_23c

    .line 574
    :cond_1ba
    iget-object v1, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v3, "ok"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v3, ",\"ms\":"

    if-eqz v1, :cond_1fa

    .line 575
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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

    goto :goto_25b

    :cond_1fa
    const/16 v1, 0x1f4

    .line 579
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "{\"ok\":false,\"id\":"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v6}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 580
    invoke-static {v6}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ",\"error\":"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    .line 581
    invoke-static {v6}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 579
    invoke-direct {v0, v4, v1, v2, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_25b

    :cond_23c
    :goto_23c
    const/16 v1, 0x199

    .line 572
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "{\"ok\":false,\"error\":\"not-ready\",\"status\":"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 573
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 572
    invoke-direct {v0, v4, v1, v2, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    :goto_25b
    return-void

    :cond_25c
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

    const-string v5, "application/json; charset=utf-8"

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 913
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

    const-string v0, "UTF-8"

    .line 918
    invoke-virtual {p3, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p3

    .line 919
    new-instance v1, Ljava/lang/StringBuilder;

    const/16 v2, 0xa0

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "HTTP/1.1 "

    .line 920
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkServer;->reason(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\r\n"

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "Content-Type: "

    .line 921
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Content-Length: "

    .line 922
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p5, p3

    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Connection: close\r\n"

    .line 923
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Cache-Control: no-store\r\n"

    .line 924
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p4, :cond_54

    const-string p5, "WWW-Authenticate: "

    .line 926
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 928
    :cond_54
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 929
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/io/OutputStream;->write([B)V

    .line 930
    invoke-virtual {p1, p3}, Ljava/io/OutputStream;->write([B)V

    .line 931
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
    .catchall {:try_start_2 .. :try_end_13} :catchall_48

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
    .catchall {:try_start_19 .. :try_end_26} :catchall_48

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

    const/16 v0, 0x190

    const-string v2, "{\"ok\":false,\"error\":\"headers-too-large\"}"

    const/4 v3, 0x0

    .line 207
    invoke-direct {p0, v1, v0, v2, v3}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_3b
    .catchall {:try_start_2c .. :try_end_3b} :catchall_48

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
    .catchall {:try_start_3f .. :try_end_48} :catchall_48

    .line 225
    :catchall_48
    :try_start_48
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_4b
    .catch Ljava/io/IOException; {:try_start_48 .. :try_end_4b} :catch_71

    goto :goto_71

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
    .catchall {:try_start_4e .. :try_end_70} :catchall_48

    goto :goto_22

    :catch_71
    :goto_71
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

    const-string v0, "timeout_ms"

    .line 408
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    if-nez p0, :cond_12

    const-string p0, "x-nexus-timeout-ms"

    .line 410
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
    move-wide v2, p0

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

    const/4 v0, 0x0

    .line 591
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_15
    :goto_15
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 592
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/vekendian/nexus/link/LinkServer$Job;

    iget-object v3, v3, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v4, "running"

    .line 593
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_15

    const-string v4, "queued"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3a

    goto :goto_15

    :cond_3a
    if-eqz v0, :cond_48

    .line 594
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result v3

    if-gez v3, :cond_15

    .line 595
    :cond_48
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_15

    :cond_4f
    if-nez v0, :cond_52

    return-void

    .line 599
    :cond_52
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_58
    return-void
.end method

.method private watch(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;)V
    .registers 31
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

    const-string v4, "backtrace"

    .line 660
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object v15

    const-string v5, "/v1/watch"

    .line 661
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    const/16 v6, 0x2c

    const-string v7, "{\"ok\":false,\"error\":\"method-not-allowed\"}"

    const/16 v8, 0x195

    const-string v9, "GET"

    const-string v14, "}"

    const/16 v13, 0x190

    const/16 v10, 0xc8

    const/16 v16, 0x1

    const/4 v12, 0x0

    const/4 v11, 0x0

    if-eqz v5, :cond_166

    const-string v2, "POST"

    .line 662
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_124

    move-object/from16 v2, p3

    move-object/from16 v5, p4

    .line 663
    invoke-direct {v1, v2, v5, v3}, Lorg/vekendian/nexus/link/LinkServer;->readBodyText(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3b

    return-void

    .line 665
    :cond_3b
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->parseKv(Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    :try_start_3f
    const-string v2, "address"

    .line 670
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, Ljava/lang/String;

    const-string v2, "module"

    const-string v5, ""

    .line 671
    invoke-static {v0, v2, v5}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    const-string v2, "offset"

    const-string v5, "0x0"

    .line 672
    invoke-static {v0, v2, v5}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    const-string v2, "type"

    const-string v5, "w"

    .line 673
    invoke-static {v0, v2, v5}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v20

    const-string v2, "len"

    const-string v5, "4"

    .line 674
    invoke-static {v0, v2, v5}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v21

    const-string v2, "true"

    .line 675
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_85

    const-string v2, "1"

    .line 676
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_82

    goto :goto_85

    :cond_82
    const/16 v22, 0x0

    goto :goto_87

    :cond_85
    :goto_85
    const/16 v22, 0x1

    :goto_87
    const-string v2, "mode"

    const-string v4, "sampled"

    .line 677
    invoke-static {v0, v2, v4}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v23

    .line 669
    invoke-static/range {v17 .. v23}, Lorg/vekendian/nexus/modules/WatchSpec;->parseFields(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lorg/vekendian/nexus/modules/WatchSpec$Parsed;

    move-result-object v0

    .line 678
    iget-wide v6, v0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->address:J

    iget-object v8, v0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->module:Ljava/lang/String;

    iget-wide v9, v0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->offset:J

    iget-object v2, v0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->type:Ljava/lang/String;

    iget v4, v0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->len:I

    iget-boolean v5, v0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->backtrace:Z

    iget-object v0, v0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->mode:Ljava/lang/String;
    :try_end_a1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3f .. :try_end_a1} :catch_100

    move/from16 v17, v5

    move-object v5, v15

    move-object v11, v2

    const/4 v2, 0x0

    move v12, v4

    const/16 v4, 0x190

    move/from16 v13, v17

    move-object v4, v14

    move-object v14, v0

    :try_start_ad
    invoke-virtual/range {v5 .. v14}, Lorg/vekendian/nexus/modules/WatchHost;->create(JLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object v0
    :try_end_b1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_ad .. :try_end_b1} :catch_fd

    .line 686
    iget-wide v5, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v15, v5, v6}, Lorg/vekendian/nexus/modules/WatchHost;->start(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object v0

    .line 687
    iget-object v5, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    const-string v6, "running"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    const/16 v13, 0xc9

    if-eqz v5, :cond_c6

    const/16 v5, 0xc9

    goto :goto_d5

    .line 688
    :cond_c6
    iget-object v5, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    const-string v6, "unavailable"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_d3

    const/16 v5, 0x1f7

    goto :goto_d5

    :cond_d3
    const/16 v5, 0x190

    .line 689
    :goto_d5
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "{\"ok\":"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-ne v5, v13, :cond_e2

    const/4 v2, 0x1

    :cond_e2
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, ",\"watch\":"

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 690
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v11, 0x0

    .line 689
    invoke-direct {v1, v3, v5, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :catch_fd
    move-exception v0

    const/4 v11, 0x0

    goto :goto_102

    :catch_100
    move-exception v0

    move-object v4, v14

    .line 682
    :goto_102
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "{\"ok\":false,\"error\":"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 683
    invoke-virtual {v0}, Ljava/lang/IllegalArgumentException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x190

    .line 682
    invoke-direct {v1, v3, v2, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_124
    const/4 v2, 0x0

    .line 693
    invoke-virtual {v9, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_162

    .line 694
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v4, "{\"ok\":true,\"watches\":["

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 696
    invoke-virtual {v15}, Lorg/vekendian/nexus/modules/WatchHost;->list()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_13a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_155

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    if-nez v16, :cond_14b

    .line 697
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 699
    :cond_14b
    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkServer;->watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v16, 0x0

    goto :goto_13a

    :cond_155
    const-string v2, "]}"

    .line 701
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 702
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v3, v10, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 705
    :cond_162
    invoke-direct {v1, v3, v8, v7, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_166
    move-object v4, v14

    const/4 v5, 0x0

    const/16 v12, 0xa

    .line 708
    invoke-virtual {v2, v12}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    const-string v12, "/events"

    .line 709
    invoke-virtual {v2, v12}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_180

    .line 711
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v13

    add-int/lit8 v13, v13, -0x7

    invoke-virtual {v2, v5, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    .line 714
    :cond_180
    :try_start_180
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v13
    :try_end_184
    .catch Ljava/lang/NumberFormatException; {:try_start_180 .. :try_end_184} :catch_256

    .line 719
    invoke-virtual {v15, v13, v14}, Lorg/vekendian/nexus/modules/WatchHost;->find(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object v2

    if-nez v2, :cond_192

    const/16 v0, 0x194

    const-string v2, "{\"ok\":false,\"error\":\"unknown-watch\"}"

    .line 721
    invoke-direct {v1, v3, v0, v2, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_192
    const-string v5, "DELETE"

    .line 724
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a5

    if-nez v12, :cond_1a5

    .line 725
    invoke-virtual {v15, v13, v14}, Lorg/vekendian/nexus/modules/WatchHost;->clear(J)Z

    const-string v0, "{\"ok\":true,\"cleared\":true}"

    .line 726
    invoke-direct {v1, v3, v10, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 729
    :cond_1a5
    invoke-virtual {v9, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1af

    .line 730
    invoke-direct {v1, v3, v8, v7, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1af
    if-eqz v12, :cond_23a

    const-string v0, "since"

    const-string v4, "0"

    move-object/from16 v5, p6

    .line 734
    invoke-static {v5, v0, v4}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-wide/16 v4, 0x0

    invoke-static {v0, v4, v5}, Lorg/vekendian/nexus/link/LinkServer;->parseDecLenient(Ljava/lang/String;J)J

    move-result-wide v4

    .line 736
    invoke-static {v2, v4, v5}, Lorg/vekendian/nexus/link/LinkServer;->watchEvents(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;

    move-result-object v0

    .line 737
    new-instance v7, Ljava/lang/StringBuilder;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "{\"ok\":true,\"id\":"

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v12, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v8, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v9, ",\"events\":["

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 740
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1e6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_1fd

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    if-nez v16, :cond_1f7

    .line 741
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 743
    :cond_1f7
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v16, 0x0

    goto :goto_1e6

    :cond_1fd
    const-string v6, "],\"cursor\":"

    .line 745
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    int-to-long v8, v0

    add-long/2addr v4, v8

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ",\"hits\":"

    .line 746
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ",\"lost\":"

    .line 747
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ",\"status\":"

    .line 748
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x7d

    .line 749
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 750
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v3, v10, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 753
    :cond_23a
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "{\"ok\":true,\"watch\":"

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v3, v10, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :catch_256
    const-string v0, "{\"ok\":false,\"error\":\"bad-watch-id\"}"

    const/16 v2, 0x190

    .line 716
    invoke-direct {v1, v3, v2, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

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

    .line 758
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost;->eventsSince(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private static watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;
    .registers 4

    .line 762
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "{\"id\":"

    .line 763
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ",\"address\":"

    .line 764
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->address:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 765
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_39

    const-string v1, ",\"module\":"

    .line 766
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"offset\":"

    .line 767
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->offset:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    :cond_39
    const-string v1, ",\"type\":"

    .line 769
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"len\":"

    .line 770
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->len:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ",\"backtrace\":"

    .line 771
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->backtrace:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ",\"mode\":"

    .line 772
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->mode:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"status\":"

    .line 773
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"hits\":"

    .line 774
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ",\"lost\":"

    .line 775
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ",\"pid\":"

    .line 776
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->pid:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 777
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_ab

    const-string v1, ",\"error\":"

    .line 778
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_ab
    const/16 p0, 0x7d

    .line 780
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 781
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static wrapJsonSource(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 450
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "local __r=(function()\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\nend)()\n"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "local __seen={}\nlocal function __esc(s) local o=\'\"\' for i=1,#s do local c=string.byte(s,i) if c==34 then o=o..\'\\\\\"\' elseif c==92 then o=o..\'\\\\\\\\\' elseif c==10 then o=o..\'\\\\n\' elseif c==13 then o=o..\'\\\\r\' elseif c==9 then o=o..\'\\\\t\' elseif c<32 then o=o..string.format(\'\\\\u%04x\',c) else o=o..string.char(c) end end return o..\'\"\' end\nlocal __enc\n__enc=function(v,d)\n local t=type(v)\n if t==\'nil\' then return \'null\' end\n if t==\'boolean\' then return v and \'true\' or \'false\' end\n if t==\'number\' then local s=tostring(v) if string.match(s,\'^-?%d+$\') then return s end local f=string.format(\'%.17g\',v) if string.match(f,\'^[%-%d%.eE+]+$\') then return f end return s end\n if t==\'string\' then return __esc(v) end\n if t==\'table\' then\n  if d>=6 then return \'\"...\"\' end\n  if __seen[v] then return \'\"<cycle>\"\' end\n  __seen[v]=true\n  local n=#v local cnt=0 local isarr=true\n  for k in pairs(v) do cnt=cnt+1 if type(k)~=\'number\' or k<1 or k>n or math.floor(k)~=k then isarr=false end end\n  local parts={}\n  if isarr and cnt==n and n>0 then for i=1,n do parts[#parts+1]=__enc(v[i],d+1) end __seen[v]=nil return \'[\'..table.concat(parts,\',\')..\']\' end\n  local keys={} for k in pairs(v) do keys[#keys+1]=k end\n  table.sort(keys,function(a,b) return tostring(a)<tostring(b) end)\n  for _,k in ipairs(keys) do parts[#parts+1]=__esc(tostring(k))..\':\'..__enc(v[k],d+1) end\n  __seen[v]=nil return \'{\'..table.concat(parts,\',\')..\'}\'\n end\n return __esc(tostring(v))\nend\nreturn __enc(__r,0)\n"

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

    const-string v1, "127.0.0.1"

    if-nez v0, :cond_7

    return-object v1

    .line 132
    :cond_7
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getInetAddress()Ljava/net/InetAddress;

    move-result-object v0

    if-nez v0, :cond_e

    goto :goto_12

    .line 133
    :cond_e
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v1

    :goto_12
    return-object v1
.end method

.method public port()I
    .registers 2

    .line 122
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_a

    .line 123
    :cond_6
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getLocalPort()I

    move-result v0

    :goto_a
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

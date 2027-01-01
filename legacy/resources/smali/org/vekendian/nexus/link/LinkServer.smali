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
.field private static final AUTH_LOCK_MS:J = 0xea60L

.field private static final AUTH_MAX_FAILS:I = 0x5

.field private static final AUTH_WINDOW_MS:J = 0xea60L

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
.field private final authFails:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[J>;"
        }
    .end annotation
.end field

.field private final bindAddress:Ljava/net/InetAddress;

.field private final fingerprint:Ljava/lang/String;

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

.field private final tlsFactory:Ljavax/net/ssl/SSLServerSocketFactory;

.field private final token:Ljava/lang/String;

.field private final wireless:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 126
    invoke-direct {p0, p1, v0, v0, v0}, Lorg/vekendian/nexus/link/LinkServer;-><init>(Ljava/lang/String;Ljava/net/InetAddress;Ljavax/net/ssl/SSLServerSocketFactory;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/net/InetAddress;Ljavax/net/ssl/SSLServerSocketFactory;Ljava/lang/String;)V
    .registers 14

    .line 136
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 94
    new-instance v0, Lorg/vekendian/nexus/link/LinkLua;

    invoke-direct {v0}, Lorg/vekendian/nexus/link/LinkLua;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    .line 96
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->authFails:Ljava/util/Map;

    .line 101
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

    .line 110
    new-instance v0, Lorg/vekendian/nexus/link/LinkServer$2;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkServer$2;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    .line 111
    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobPool:Ljava/util/concurrent/ExecutorService;

    .line 118
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    .line 119
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x1

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobSeq:Ljava/util/concurrent/atomic/AtomicLong;

    .line 137
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    .line 138
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkServer;->bindAddress:Ljava/net/InetAddress;

    .line 139
    iput-object p3, p0, Lorg/vekendian/nexus/link/LinkServer;->tlsFactory:Ljavax/net/ssl/SSLServerSocketFactory;

    .line 140
    iput-object p4, p0, Lorg/vekendian/nexus/link/LinkServer;->fingerprint:Ljava/lang/String;

    if-eqz p3, :cond_52

    const/4 p1, 0x1

    goto :goto_53

    :cond_52
    const/4 p1, 0x0

    .line 141
    :goto_53
    iput-boolean p1, p0, Lorg/vekendian/nexus/link/LinkServer;->wireless:Z

    return-void
.end method

.method private accept()V
    .registers 4

    .line 226
    :cond_0
    :goto_0
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    if-eqz v0, :cond_23

    .line 227
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-nez v0, :cond_9

    return-void

    .line 232
    :cond_9
    :try_start_9
    invoke-virtual {v0}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    move-result-object v0
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_d} :catch_1e

    .line 234
    :try_start_d
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->httpPool:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lorg/vekendian/nexus/link/LinkServer$4;

    invoke-direct {v2, p0, v0}, Lorg/vekendian/nexus/link/LinkServer$4;-><init>(Lorg/vekendian/nexus/link/LinkServer;Ljava/net/Socket;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V
    :try_end_17
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_d .. :try_end_17} :catch_18
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_17} :catch_1e

    goto :goto_0

    .line 241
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

    .line 246
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    if-nez v0, :cond_0

    :cond_23
    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/link/LinkServer;)V
    .registers 1

    .line 63
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkServer;->accept()V

    return-void
.end method

.method static synthetic access$100(Lorg/vekendian/nexus/link/LinkServer;Ljava/net/Socket;)V
    .registers 2

    .line 63
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkServer;->serve(Ljava/net/Socket;)V

    return-void
.end method

.method static synthetic access$200(Lorg/vekendian/nexus/link/LinkServer;Lorg/vekendian/nexus/link/LinkServer$Job;)V
    .registers 2

    .line 63
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkServer;->executeJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V

    return-void
.end method

.method private authFailed(Ljava/lang/String;)V
    .registers 16

    .line 938
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 939
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkServer;->authFails:Ljava/util/Map;

    invoke-interface {v2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [J

    const-wide/32 v3, 0xea60

    const/4 v5, 0x2

    const-wide/16 v6, 0x0

    const/4 v8, 0x1

    const/4 v9, 0x0

    if-eqz v2, :cond_1e

    .line 940
    aget-wide v10, v2, v9

    sub-long v10, v0, v10

    cmp-long v12, v10, v3

    if-lez v12, :cond_2c

    :cond_1e
    const/4 v2, 0x3

    new-array v2, v2, [J

    aput-wide v0, v2, v9

    aput-wide v6, v2, v8

    aput-wide v6, v2, v5

    .line 942
    iget-object v10, p0, Lorg/vekendian/nexus/link/LinkServer;->authFails:Ljava/util/Map;

    invoke-interface {v10, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 944
    :cond_2c
    aget-wide v10, v2, v8

    const-wide/16 v12, 0x1

    add-long/2addr v10, v12

    aput-wide v10, v2, v8

    const-wide/16 v12, 0x5

    cmp-long p1, v10, v12

    if-ltz p1, :cond_40

    add-long/2addr v3, v0

    .line 946
    aput-wide v3, v2, v5

    .line 947
    aput-wide v6, v2, v8

    .line 948
    aput-wide v0, v2, v9

    :cond_40
    return-void
.end method

.method private authLocked(Ljava/lang/String;)Z
    .registers 6

    .line 933
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->authFails:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [J

    if-eqz p1, :cond_17

    .line 934
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const/4 v2, 0x2

    aget-wide v2, p1, v2

    cmp-long p1, v0, v2

    if-gez p1, :cond_17

    const/4 p1, 0x1

    goto :goto_18

    :cond_17
    const/4 p1, 0x0

    :goto_18
    return p1
.end method

.method private authSucceeded(Ljava/lang/String;)V
    .registers 3

    .line 953
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->authFails:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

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

    .line 957
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_35

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_c

    goto :goto_35

    :cond_c
    const-string v0, "authorization"

    .line 960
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

    .line 965
    invoke-virtual/range {v2 .. v7}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    move-result v0

    if-nez v0, :cond_25

    return v1

    .line 968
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

    .line 548
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->cancelCurrent()Z

    move-result v0

    const/16 v1, 0xc8

    const/4 v2, 0x0

    if-eqz v0, :cond_11

    const-string v0, "{\"ok\":true,\"interrupted\":true}"

    .line 549
    invoke-direct {p0, p1, v1, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 552
    :cond_11
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->busyLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_43

    const/16 v1, 0x199

    .line 554
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "{\"error\":\"script-running\",\"script\":"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 555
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

    .line 554
    invoke-direct {p0, p1, v1, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_43
    const-string v0, "{\"ok\":true,\"interrupted\":false,\"reason\":\"idle\"}"

    .line 558
    invoke-direct {p0, p1, v1, v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private cancelJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V
    .registers 4

    .line 698
    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v1, "queued"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_19

    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->future:Ljava/util/concurrent/Future;

    if-eqz v0, :cond_19

    .line 699
    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->future:Ljava/util/concurrent/Future;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    const-string v0, "cancelled"

    .line 700
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    goto :goto_2c

    .line 701
    :cond_19
    iget-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v1, "running"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2c

    .line 702
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->cancelCurrent()Z

    const-string v0, "interrupted"

    .line 703
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    :cond_2c
    :goto_2c
    return-void
.end method

.method private static constantTimeEquals(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 7

    .line 973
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

    .line 977
    :goto_e
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v0, v3, :cond_21

    .line 978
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

    .line 708
    iput-object v1, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 709
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 710
    iget-object v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->kind:Ljava/lang/String;

    const-string v4, "run-file"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    .line 711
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

    .line 713
    :try_start_21
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    iget-object v4, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    iget-wide v5, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    iget-object v7, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->requestId:Ljava/lang/String;

    invoke-virtual {v3, v4, v5, v6, v7}, Lorg/vekendian/nexus/link/LinkLua;->runFile(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_38

    .line 714
    :cond_2e
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    iget-wide v5, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    iget-object v7, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->requestId:Ljava/lang/String;

    invoke-virtual {v3, v4, v5, v6, v7}, Lorg/vekendian/nexus/link/LinkLua;->run(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :goto_38
    iput-object v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->result:Ljava/lang/String;

    const-string v3, "ok"

    .line 715
    iput-object v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;
    :try_end_3e
    .catch Lorg/vekendian/nexus/link/LinkLua$LinkTimeout; {:try_start_21 .. :try_end_3e} :catch_9e
    .catch Lorg/vekendian/nexus/link/LinkBusy; {:try_start_21 .. :try_end_3e} :catch_5e
    .catchall {:try_start_21 .. :try_end_3e} :catchall_47

    .line 727
    :goto_3e
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sub-long/2addr v3, v1

    iput-wide v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    goto/16 :goto_bd

    :catchall_47
    move-exception v0

    .line 723
    :try_start_48
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    .line 724
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    const-string v3, "agent run interrupted"

    .line 725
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

    .line 720
    iget-object v4, v3, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_68

    goto :goto_6a

    :cond_68
    const-string v0, "busy"

    :goto_6a
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 721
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

    .line 717
    iput-object v0, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 718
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

    .line 727
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    sub-long/2addr v3, v1

    iput-wide v3, p1, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    .line 728
    throw v0
.end method

.method private hostAllowed(Ljava/lang/String;)Z
    .registers 5

    const/4 v0, 0x1

    if-eqz p1, :cond_6c

    .line 910
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_a

    goto :goto_6c

    .line 913
    :cond_a
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p1, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "["

    .line 915
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_2b

    const/16 v1, 0x5d

    .line 916
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-lez v1, :cond_37

    add-int/2addr v1, v0

    .line 917
    invoke-virtual {p1, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    goto :goto_37

    :cond_2b
    const/16 v1, 0x3a

    .line 919
    invoke-virtual {p1, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-lez v1, :cond_37

    .line 920
    invoke-virtual {p1, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    :cond_37
    :goto_37
    const-string v1, "127.0.0.1"

    .line 922
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6c

    const-string v1, "localhost"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6c

    const-string v1, "[::1]"

    .line 923
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6c

    const-string v1, "::1"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_58

    goto :goto_6c

    .line 926
    :cond_58
    iget-boolean v1, p0, Lorg/vekendian/nexus/link/LinkServer;->wireless:Z

    if-eqz v1, :cond_6b

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->bindAddress:Ljava/net/InetAddress;

    if-eqz v1, :cond_6b

    .line 927
    invoke-virtual {v1}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6b

    goto :goto_6c

    :cond_6b
    const/4 v0, 0x0

    :cond_6c
    :goto_6c
    return v0
.end method

.method private static jobJson(Lorg/vekendian/nexus/link/LinkServer$Job;Z)Ljava/lang/String;
    .registers 5

    .line 732
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "{\"ok\":true,\"id\":"

    .line 733
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"status\":"

    .line 734
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"kind\":"

    .line 735
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->kind:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"ms\":"

    .line 736
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    if-eqz p1, :cond_6c

    .line 738
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v1, "ok"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_56

    const-string p1, ",\"result\":"

    .line 739
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->result:Ljava/lang/String;

    iget-boolean p0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->json:Z

    invoke-static {p1, p0}, Lorg/vekendian/nexus/link/LinkServer;->resultJson(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_6c

    .line 740
    :cond_56
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_6c

    const-string p1, ",\"error\":"

    .line 741
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_6c
    :goto_6c
    const/16 p0, 0x7d

    .line 744
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 745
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

    .line 879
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

    .line 984
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 985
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

    .line 898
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

    .line 884
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "[&\\n]"

    .line 885
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_e
    if-ge v3, v1, :cond_32

    aget-object v4, p0, v3

    const/16 v5, 0x3d

    .line 886
    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    move-result v5

    if-lez v5, :cond_2f

    .line 888
    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    add-int/lit8 v5, v5, 0x1

    .line 889
    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    .line 888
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

    .line 1002
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x10

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/16 v1, 0x22

    .line 1003
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v2, 0x0

    .line 1004
    :goto_16
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v2, v3, :cond_76

    .line 1005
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

    .line 1024
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "\\u"

    .line 1025
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1026
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    :goto_43
    const/4 v5, 0x4

    if-ge v4, v5, :cond_4e

    const/16 v5, 0x30

    .line 1027
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_43

    .line 1029
    :cond_4e
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 1031
    :cond_52
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_56
    const-string v3, "\\\\"

    .line 1011
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_5c
    const-string v3, "\\\""

    .line 1008
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_62
    const-string v3, "\\r"

    .line 1017
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_68
    const-string v3, "\\n"

    .line 1014
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_6e
    const-string v3, "\\t"

    .line 1020
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_73
    add-int/lit8 v2, v2, 0x1

    goto :goto_16

    .line 1035
    :cond_76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 1036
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

    .line 1117
    new-array v0, p1, [B

    const/4 v1, 0x0

    :goto_3
    if-ge v1, p1, :cond_11

    sub-int v2, p1, v1

    .line 1120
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

    .line 470
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const/16 v0, 0x190

    const/4 v1, 0x0

    if-nez p1, :cond_13

    const-string p1, "{\"ok\":false,\"error\":\"content-length-required\"}"

    .line 472
    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 477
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

    .line 487
    :cond_22
    invoke-static {p2, p1}, Lorg/vekendian/nexus/link/LinkServer;->readBody(Ljava/io/InputStream;I)[B

    move-result-object p1

    if-nez p1, :cond_2e

    const-string p1, "{\"ok\":false,\"error\":\"body-truncated\"}"

    .line 489
    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 493
    :cond_2e
    :try_start_2e
    new-instance p2, Ljava/lang/String;

    const-string p3, "UTF-8"

    invoke-direct {p2, p1, p3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_35
    .catch Ljava/io/IOException; {:try_start_2e .. :try_end_35} :catch_36

    return-object p2

    .line 495
    :catch_36
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, p1}, Ljava/lang/String;-><init>([B)V

    return-object p2

    :cond_3c
    :goto_3c
    const-string p1, "{\"ok\":false,\"error\":\"body-too-large\",\"limit\":65536}"

    .line 483
    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-object v1

    :catch_42
    const-string p1, "{\"ok\":false,\"error\":\"content-length-invalid\"}"

    .line 479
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

    .line 1097
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    const/16 v1, 0x50

    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 1099
    :goto_7
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    move-result v1

    const/4 v2, 0x0

    const-string v3, "ISO-8859-1"

    const/4 v4, -0x1

    if-eq v1, v4, :cond_38

    const/16 v4, 0xa

    if-ne v1, v4, :cond_2d

    .line 1101
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    .line 1102
    array-length p1, p0

    if-lez p1, :cond_26

    add-int/lit8 v0, p1, -0x1

    .line 1103
    aget-byte v0, p0, v0

    const/16 v1, 0xd

    if-ne v0, v1, :cond_26

    add-int/lit8 p1, p1, -0x1

    .line 1106
    :cond_26
    new-instance v0, Ljava/lang/String;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, p1, v3}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    return-object v0

    .line 1108
    :cond_2d
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v3

    if-lt v3, p1, :cond_34

    return-object v2

    .line 1111
    :cond_34
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    goto :goto_7

    .line 1113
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

    if-eq p0, v0, :cond_3d

    const/16 v0, 0xca

    if-eq p0, v0, :cond_3a

    const/16 v0, 0x199

    if-eq p0, v0, :cond_37

    const/16 v0, 0x1ad

    if-eq p0, v0, :cond_34

    const/16 v0, 0x1f8

    if-eq p0, v0, :cond_31

    const/16 v0, 0x190

    if-eq p0, v0, :cond_2e

    const/16 v0, 0x191

    if-eq p0, v0, :cond_2b

    packed-switch p0, :pswitch_data_40

    const-string p0, "Internal Server Error"

    return-object p0

    :pswitch_22
    const-string p0, "Method Not Allowed"

    return-object p0

    :pswitch_25
    const-string p0, "Not Found"

    return-object p0

    :pswitch_28
    const-string p0, "Forbidden"

    return-object p0

    :cond_2b
    const-string p0, "Unauthorized"

    return-object p0

    :cond_2e
    const-string p0, "Bad Request"

    return-object p0

    :cond_31
    const-string p0, "Gateway Timeout"

    return-object p0

    :cond_34
    const-string p0, "Too Many Requests"

    return-object p0

    :cond_37
    const-string p0, "Conflict"

    return-object p0

    :cond_3a
    const-string p0, "Accepted"

    return-object p0

    :cond_3d
    const-string p0, "OK"

    return-object p0

    :pswitch_data_40
    .packed-switch 0x193
        :pswitch_28
        :pswitch_25
        :pswitch_22
    .end packed-switch
.end method

.method private static resultJson(Ljava/lang/String;Z)Ljava/lang/String;
    .registers 4

    if-eqz p1, :cond_44

    if-eqz p0, :cond_44

    .line 520
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    .line 521
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_44

    const/4 v0, 0x0

    .line 522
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

    .line 525
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_43

    const-string v0, "false"

    .line 526
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_43

    const-string v0, "null"

    .line 527
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_44

    :cond_43
    return-object p1

    .line 532
    :cond_44
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private route(Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/lang/String;)V
    .registers 22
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
            "Ljava/lang/String;",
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

    move-object/from16 v0, p5

    const-string v1, " "

    move-object/from16 v2, p1

    .line 314
    invoke-virtual {v2, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    .line 315
    array-length v2, v1

    const/16 v4, 0x190

    const/4 v6, 0x0

    const/4 v7, 0x2

    if-ge v2, v7, :cond_1d

    const-string v0, "{\"ok\":false,\"error\":\"malformed-request\"}"

    .line 316
    invoke-direct {v8, v5, v4, v0, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1d
    const/4 v2, 0x0

    .line 319
    aget-object v7, v1, v2

    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v7, v9}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    const/4 v9, 0x1

    .line 320
    aget-object v1, v1, v9

    .line 321
    new-instance v9, Ljava/util/HashMap;

    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    const/16 v10, 0x3f

    .line 322
    invoke-virtual {v1, v10}, Ljava/lang/String;->indexOf(I)I

    move-result v10

    const-string v11, ""

    if-ltz v10, :cond_72

    add-int/lit8 v12, v10, 0x1

    .line 324
    invoke-virtual {v1, v12}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v12

    .line 325
    invoke-virtual {v1, v2, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    const-string v10, "&"

    .line 326
    invoke-virtual {v12, v10}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v10

    array-length v12, v10

    const/4 v13, 0x0

    :goto_4a
    if-ge v13, v12, :cond_72

    aget-object v14, v10, v13

    const/16 v15, 0x3d

    .line 327
    invoke-virtual {v14, v15}, Ljava/lang/String;->indexOf(I)I

    move-result v15

    if-lez v15, :cond_64

    .line 329
    invoke-virtual {v14, v2, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    add-int/lit8 v15, v15, 0x1

    invoke-virtual {v14, v15}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v14

    invoke-interface {v9, v4, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6d

    .line 330
    :cond_64
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_6d

    .line 331
    invoke-interface {v9, v14, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6d
    :goto_6d
    add-int/lit8 v13, v13, 0x1

    const/16 v4, 0x190

    goto :goto_4a

    :cond_72
    move-object v2, v1

    const-string v1, "x-request-id"

    .line 335
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-nez v1, :cond_7e

    goto :goto_7f

    :cond_7e
    move-object v11, v1

    :goto_7f
    const-string v1, "host"

    .line 337
    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-direct {v8, v1}, Lorg/vekendian/nexus/link/LinkServer;->hostAllowed(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_95

    const-string v0, "{\"ok\":false,\"error\":\"host-not-allowed\"}"

    const/16 v1, 0x190

    .line 338
    invoke-direct {v8, v5, v1, v0, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_95
    const-string v1, "origin"

    .line 341
    invoke-interface {v3, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a5

    const/16 v0, 0x193

    const-string v1, "{\"ok\":false,\"error\":\"origin-not-allowed\"}"

    .line 342
    invoke-direct {v8, v5, v0, v1, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_a5
    const-string v1, "transfer-encoding"

    .line 345
    invoke-interface {v3, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b5

    const-string v0, "{\"ok\":false,\"error\":\"content-length-required\"}"

    const/16 v1, 0x190

    .line 346
    invoke-direct {v8, v5, v1, v0, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_b5
    const-string v1, "/v1/health"

    .line 349
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v4, "GET"

    const-string v10, "{\"ok\":false,\"error\":\"method-not-allowed\"}"

    const/16 v12, 0x195

    if-eqz v1, :cond_107

    .line 350
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_cd

    .line 351
    invoke-direct {v8, v5, v12, v10, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 354
    :cond_cd
    iget-boolean v0, v8, Lorg/vekendian/nexus/link/LinkServer;->wireless:Z

    if-eqz v0, :cond_e9

    .line 355
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, ",\"transport\":\"tls\",\"wireless\":true,\"fingerprint\":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v8, Lorg/vekendian/nexus/link/LinkServer;->fingerprint:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_eb

    :cond_e9
    const-string v0, ",\"transport\":\"http\",\"wireless\":false"

    :goto_eb
    const/16 v1, 0xc8

    .line 357
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "{\"ok\":true,\"link\":\"nexus\",\"version\":1,\"help\":\"/v1/help\",\"rules\":\"/v1/rules\",\"auth\":\"bearer\",\"features\":[\"run\",\"run-file\",\"cancel\",\"runs\",\"watch\"]"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "}"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v8, v5, v1, v0, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 363
    :cond_107
    iget-boolean v1, v8, Lorg/vekendian/nexus/link/LinkServer;->wireless:Z

    if-eqz v1, :cond_119

    invoke-direct {v8, v0}, Lorg/vekendian/nexus/link/LinkServer;->authLocked(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_119

    const/16 v0, 0x1ad

    const-string v1, "{\"ok\":false,\"error\":\"too-many-attempts\",\"hint\":\"Too many failed token attempts from this address. Wait a minute, then retry.\"}"

    .line 364
    invoke-direct {v8, v5, v0, v1, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 367
    :cond_119
    invoke-direct {v8, v3}, Lorg/vekendian/nexus/link/LinkServer;->authorised(Ljava/util/Map;)Z

    move-result v1

    if-nez v1, :cond_130

    .line 368
    iget-boolean v1, v8, Lorg/vekendian/nexus/link/LinkServer;->wireless:Z

    if-eqz v1, :cond_126

    .line 369
    invoke-direct {v8, v0}, Lorg/vekendian/nexus/link/LinkServer;->authFailed(Ljava/lang/String;)V

    :cond_126
    const/16 v0, 0x191

    const-string v1, "{\"ok\":false,\"error\":\"token-required\",\"hint\":\"Send Authorization: Bearer <token>. The token is in Nexus > Settings > Nexus Link > Server.\"}"

    const-string v2, "Bearer"

    .line 371
    invoke-direct {v8, v5, v0, v1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 375
    :cond_130
    iget-boolean v1, v8, Lorg/vekendian/nexus/link/LinkServer;->wireless:Z

    if-eqz v1, :cond_137

    .line 376
    invoke-direct {v8, v0}, Lorg/vekendian/nexus/link/LinkServer;->authSucceeded(Ljava/lang/String;)V

    :cond_137
    const-string v0, "/v1/help"

    .line 378
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d5

    const-string v1, "/v1/rules"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_149

    goto/16 :goto_1d5

    :cond_149
    const-string v0, "/v1/run"

    .line 388
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "/v1/run-file"

    const-string v4, "POST"

    if-nez v0, :cond_1b9

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15c

    goto :goto_1b9

    :cond_15c
    const-string v0, "/v1/cancel"

    .line 396
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_172

    .line 397
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16e

    .line 398
    invoke-direct {v8, v5, v12, v10, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 401
    :cond_16e
    invoke-direct {v8, v5}, Lorg/vekendian/nexus/link/LinkServer;->cancel(Ljava/io/OutputStream;)V

    return-void

    :cond_172
    const-string v0, "/v1/runs"

    .line 404
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1aa

    const-string v0, "/v1/runs/"

    invoke-virtual {v2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_183

    goto :goto_1aa

    :cond_183
    const-string v0, "/v1/watch"

    .line 408
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_19c

    const-string v0, "/v1/watch/"

    invoke-virtual {v2, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_194

    goto :goto_19c

    :cond_194
    const/16 v0, 0x194

    const-string v1, "{\"ok\":false,\"error\":\"not-found\"}"

    .line 412
    invoke-direct {v8, v5, v0, v1, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_19c
    :goto_19c
    move-object/from16 v0, p0

    move-object v1, v7

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object v6, v9

    .line 409
    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkServer;->watch(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;)V

    return-void

    :cond_1aa
    :goto_1aa
    move-object/from16 v0, p0

    move-object v1, v7

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object v6, v9

    move-object v7, v11

    .line 405
    invoke-direct/range {v0 .. v7}, Lorg/vekendian/nexus/link/LinkServer;->runs(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/util/Map;Ljava/lang/String;)V

    return-void

    .line 389
    :cond_1b9
    :goto_1b9
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1c3

    .line 390
    invoke-direct {v8, v5, v12, v10, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 393
    :cond_1c3
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object v5, v9

    move-object v6, v11

    invoke-direct/range {v0 .. v6}, Lorg/vekendian/nexus/link/LinkServer;->run(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;ZLjava/util/Map;Ljava/lang/String;)V

    return-void

    .line 379
    :cond_1d5
    :goto_1d5
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1df

    .line 380
    invoke-direct {v8, v5, v12, v10, v6}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 383
    :cond_1df
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1f4

    .line 384
    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/link/LinkServer;->address()Ljava/lang/String;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v1

    iget-boolean v2, v8, Lorg/vekendian/nexus/link/LinkServer;->wireless:Z

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/link/LinkHelp;->render(Ljava/lang/String;IZ)Ljava/lang/String;

    move-result-object v0

    goto :goto_1f8

    :cond_1f4
    invoke-static {}, Lorg/vekendian/nexus/link/LinkRules;->render()Ljava/lang/String;

    move-result-object v0

    :goto_1f8
    move-object v3, v0

    const/16 v2, 0xc8

    const/4 v4, 0x0

    const-string v6, "text/plain; charset=utf-8"

    move-object/from16 v0, p0

    move-object/from16 v1, p4

    move-object v5, v6

    .line 385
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

    .line 430
    invoke-direct {p0, p1, p2, p3}, Lorg/vekendian/nexus/link/LinkServer;->readBodyText(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_7

    return-void

    .line 434
    :cond_7
    invoke-static {p5, p1}, Lorg/vekendian/nexus/link/LinkServer;->timeoutMs(Ljava/util/Map;Ljava/util/Map;)J

    move-result-wide v0

    const-wide/16 v2, 0x0

    const/16 p1, 0x190

    const/4 v4, 0x0

    cmp-long v5, v0, v2

    if-gez v5, :cond_1a

    const-string p2, "{\"ok\":false,\"error\":\"timeout-invalid\"}"

    .line 436
    invoke-direct {p0, p3, p1, p2, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1a
    const-string v2, "format"

    .line 439
    invoke-interface {p5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    const-string v2, "json"

    invoke-virtual {v2, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p5

    if-eqz p5, :cond_30

    if-eqz p4, :cond_30

    const-string p2, "{\"ok\":false,\"error\":\"format-not-supported-for-run-file\"}"

    .line 441
    invoke-direct {p0, p3, p1, p2, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_30
    if-eqz p5, :cond_37

    .line 445
    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkServer;->wrapJsonSource(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_38

    :cond_37
    move-object p1, p2

    .line 446
    :goto_38
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    const-string v5, "}"

    if-eqz p4, :cond_47

    .line 448
    :try_start_40
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {p1, p2, v0, v1, p6}, Lorg/vekendian/nexus/link/LinkLua;->runFile(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_4d

    .line 449
    :cond_47
    iget-object p2, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {p2, p1, v0, v1, p6}, Lorg/vekendian/nexus/link/LinkLua;->run(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_4d
    const/16 p2, 0xc8

    .line 450
    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string p6, "{\"ok\":true,\"result\":"

    invoke-virtual {p4, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1, p5}, Lorg/vekendian/nexus/link/LinkServer;->resultJson(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ",\"ms\":"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 451
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p5

    sub-long/2addr p5, v2

    invoke-virtual {p4, p5, p6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 450
    invoke-direct {p0, p3, p2, p1, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_77
    .catch Lorg/vekendian/nexus/link/LinkLua$LinkTimeout; {:try_start_40 .. :try_end_77} :catch_d8
    .catch Lorg/vekendian/nexus/link/LinkBusy; {:try_start_40 .. :try_end_77} :catch_9b
    .catchall {:try_start_40 .. :try_end_77} :catchall_78

    goto :goto_df

    :catchall_78
    move-exception p1

    const/16 p2, 0x1f4

    .line 463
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

    .line 456
    iget-object p2, p1, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    const-string p4, "stuck"

    invoke-virtual {p4, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const/16 p4, 0x199

    if-eqz p2, :cond_ae

    const-string p1, "{\"error\":\"stuck\",\"hint\":\"The previous agent run ignored the interrupt. Stop it from GameGuardian, then retry.\"}"

    .line 457
    invoke-direct {p0, p3, p4, p1, v4}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_df

    .line 459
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

    .line 453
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

    .line 585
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

    .line 586
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e0

    move-object/from16 v2, p4

    .line 587
    invoke-direct {v0, v3, v2, v4}, Lorg/vekendian/nexus/link/LinkServer;->readBodyText(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_35

    return-void

    .line 589
    :cond_35
    invoke-static {v5, v3}, Lorg/vekendian/nexus/link/LinkServer;->timeoutMs(Ljava/util/Map;Ljava/util/Map;)J

    move-result-wide v2

    const-wide/16 v6, 0x0

    const/16 v8, 0x190

    cmp-long v9, v2, v6

    if-gez v9, :cond_47

    const-string v1, "{\"ok\":false,\"error\":\"timeout-invalid\"}"

    .line 591
    invoke-direct {v0, v4, v8, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_47
    const-string v6, "kind"

    .line 594
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    const-string v7, "file"

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    const-string v7, "format"

    .line 595
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    const-string v7, "json"

    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_69

    if-eqz v6, :cond_69

    const-string v1, "{\"ok\":false,\"error\":\"format-not-supported-for-run-file\"}"

    .line 597
    invoke-direct {v0, v4, v8, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 602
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

    .line 603
    :goto_89
    invoke-direct {v7, v8, v6}, Lorg/vekendian/nexus/link/LinkServer$Job;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 604
    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->source:Ljava/lang/String;

    .line 605
    iput-wide v2, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->timeoutMs:J

    move-object/from16 v1, p7

    .line 606
    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->requestId:Ljava/lang/String;

    .line 607
    iput-boolean v5, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->json:Z

    .line 608
    iget-object v1, v0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    iget-object v2, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-interface {v1, v2, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 609
    invoke-direct/range {p0 .. p0}, Lorg/vekendian/nexus/link/LinkServer;->trimJobs()V

    .line 611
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

    .line 617
    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v1, "queue-full"

    .line 618
    iput-object v1, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    :goto_b6
    const/16 v1, 0xca

    .line 620
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v3}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v7, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 621
    invoke-static {v3}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 620
    invoke-direct {v0, v4, v1, v2, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 624
    :cond_e0
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_135

    .line 625
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, v0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 626
    new-instance v2, Lorg/vekendian/nexus/link/LinkServer$6;

    invoke-direct {v2, v0}, Lorg/vekendian/nexus/link/LinkServer$6;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 631
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "{\"ok\":true,\"runs\":["

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 633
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

    .line 634
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 635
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

    .line 638
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 639
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v4, v13, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 642
    :cond_135
    invoke-direct {v0, v4, v8, v7, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_139
    const/16 v3, 0x9

    .line 645
    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    const-string v3, "/result"

    .line 646
    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_151

    .line 648
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    add-int/lit8 v5, v5, -0x7

    invoke-virtual {v2, v12, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    .line 649
    :cond_151
    iget-object v5, v0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v5, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/vekendian/nexus/link/LinkServer$Job;

    if-nez v2, :cond_163

    const/16 v1, 0x194

    const-string v2, "{\"ok\":false,\"error\":\"unknown-run\"}"

    .line 651
    invoke-direct {v0, v4, v1, v2, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_163
    const-string v5, "DELETE"

    .line 654
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_198

    if-nez v3, :cond_198

    .line 655
    invoke-direct {v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->cancelJob(Lorg/vekendian/nexus/link/LinkServer$Job;)V

    .line 656
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->id:Ljava/lang/String;

    invoke-static {v3}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 657
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 656
    invoke-direct {v0, v4, v13, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 660
    :cond_198
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a2

    .line 661
    invoke-direct {v0, v4, v8, v7, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1a2
    if-eqz v3, :cond_25c

    .line 665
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

    .line 668
    :cond_1ba
    iget-object v1, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v3, "ok"

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v3, ",\"ms\":"

    if-eqz v1, :cond_1fa

    .line 669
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

    .line 670
    invoke-static {v5, v6}, Lorg/vekendian/nexus/link/LinkServer;->resultJson(Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 669
    invoke-direct {v0, v4, v13, v1, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_25b

    :cond_1fa
    const/16 v1, 0x1f4

    .line 673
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

    .line 674
    invoke-static {v6}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, ",\"error\":"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v6, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->error:Ljava/lang/String;

    .line 675
    invoke-static {v6}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->ms:J

    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 673
    invoke-direct {v0, v4, v1, v2, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_25b

    :cond_23c
    :goto_23c
    const/16 v1, 0x199

    .line 666
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "{\"ok\":false,\"error\":\"not-ready\",\"status\":"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v2, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    .line 667
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 666
    invoke-direct {v0, v4, v1, v2, v15}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    :goto_25b
    return-void

    :cond_25c
    const/4 v1, 0x1

    .line 679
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

    .line 1041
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

    .line 1046
    invoke-virtual {p3, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p3

    .line 1047
    new-instance v1, Ljava/lang/StringBuilder;

    const/16 v2, 0xa0

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "HTTP/1.1 "

    .line 1048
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

    .line 1049
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Content-Length: "

    .line 1050
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p5, p3

    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Connection: close\r\n"

    .line 1051
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Cache-Control: no-store\r\n"

    .line 1052
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p4, :cond_54

    const-string p5, "WWW-Authenticate: "

    .line 1054
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1056
    :cond_54
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1057
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/io/OutputStream;->write([B)V

    .line 1058
    invoke-virtual {p1, p3}, Ljava/io/OutputStream;->write([B)V

    .line 1059
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    return-void
.end method

.method private serve(Ljava/net/Socket;)V
    .registers 13

    const/16 v0, 0x3a98

    .line 259
    :try_start_2
    invoke-virtual {p1, v0}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 260
    invoke-virtual {p1}, Ljava/net/Socket;->getInetAddress()Ljava/net/InetAddress;

    move-result-object v0

    if-nez v0, :cond_e

    const-string v1, ""

    goto :goto_12

    .line 261
    :cond_e
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v1

    :goto_12
    move-object v7, v1

    .line 262
    iget-boolean v1, p0, Lorg/vekendian/nexus/link/LinkServer;->wireless:Z

    if-eqz v1, :cond_21

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkLan;->isPrivateOrLocal(Ljava/net/InetAddress;)Z

    move-result v0
    :try_end_1b
    .catchall {:try_start_2 .. :try_end_1b} :catchall_6f

    if-nez v0, :cond_21

    .line 305
    :try_start_1d
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_20
    .catch Ljava/io/IOException; {:try_start_1d .. :try_end_20} :catch_20

    :catch_20
    return-void

    .line 267
    :cond_21
    :try_start_21
    instance-of v0, p1, Ljavax/net/ssl/SSLSocket;

    if-eqz v0, :cond_2b

    .line 270
    move-object v0, p1

    check-cast v0, Ljavax/net/ssl/SSLSocket;

    invoke-virtual {v0}, Ljavax/net/ssl/SSLSocket;->startHandshake()V

    .line 272
    :cond_2b
    invoke-virtual {p1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object v5

    .line 273
    invoke-virtual {p1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v6

    const/16 v0, 0x2000

    .line 274
    invoke-static {v5, v0}, Lorg/vekendian/nexus/link/LinkServer;->readLine(Ljava/io/InputStream;I)Ljava/lang/String;

    move-result-object v3
    :try_end_39
    .catchall {:try_start_21 .. :try_end_39} :catchall_6f

    if-nez v3, :cond_3f

    .line 305
    :try_start_3b
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_3e
    .catch Ljava/io/IOException; {:try_start_3b .. :try_end_3e} :catch_3e

    :catch_3e
    return-void

    .line 278
    :cond_3f
    :try_start_3f
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 279
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v1

    .line 281
    :cond_48
    :goto_48
    invoke-static {v5, v0}, Lorg/vekendian/nexus/link/LinkServer;->readLine(Ljava/io/InputStream;I)Ljava/lang/String;

    move-result-object v2
    :try_end_4c
    .catchall {:try_start_3f .. :try_end_4c} :catchall_6f

    if-nez v2, :cond_52

    .line 305
    :try_start_4e
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_51
    .catch Ljava/io/IOException; {:try_start_4e .. :try_end_51} :catch_51

    :catch_51
    return-void

    .line 285
    :cond_52
    :try_start_52
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v8

    add-int/2addr v1, v8

    if-le v1, v0, :cond_65

    const/16 v0, 0x190

    const-string v1, "{\"ok\":false,\"error\":\"headers-too-large\"}"

    const/4 v2, 0x0

    .line 287
    invoke-direct {p0, v6, v0, v1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_61
    .catchall {:try_start_52 .. :try_end_61} :catchall_6f

    .line 305
    :try_start_61
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_64
    .catch Ljava/io/IOException; {:try_start_61 .. :try_end_64} :catch_64

    :catch_64
    return-void

    .line 290
    :cond_65
    :try_start_65
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v8

    if-nez v8, :cond_73

    move-object v2, p0

    .line 299
    invoke-direct/range {v2 .. v7}, Lorg/vekendian/nexus/link/LinkServer;->route(Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/lang/String;)V
    :try_end_6f
    .catchall {:try_start_65 .. :try_end_6f} :catchall_6f

    .line 305
    :catchall_6f
    :try_start_6f
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_72
    .catch Ljava/io/IOException; {:try_start_6f .. :try_end_72} :catch_98

    goto :goto_98

    :cond_73
    const/16 v8, 0x3a

    .line 293
    :try_start_75
    invoke-virtual {v2, v8}, Ljava/lang/String;->indexOf(I)I

    move-result v8

    if-lez v8, :cond_48

    const/4 v9, 0x0

    .line 295
    invoke-virtual {v2, v9, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v9

    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v9, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    add-int/lit8 v8, v8, 0x1

    .line 296
    invoke-virtual {v2, v8}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 295
    invoke-interface {v4, v9, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_97
    .catchall {:try_start_75 .. :try_end_97} :catchall_6f

    goto :goto_48

    :catch_98
    :goto_98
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

    .line 502
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    if-nez p0, :cond_12

    const-string p0, "x-nexus-timeout-ms"

    .line 504
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    :cond_12
    const-wide/16 v0, 0x0

    if-eqz p0, :cond_35

    .line 506
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_1d

    goto :goto_35

    :cond_1d
    const-wide/16 v2, -0x1

    .line 510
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

    .line 683
    :goto_0
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobs:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    const/16 v1, 0x80

    if-le v0, v1, :cond_58

    const/4 v0, 0x0

    .line 685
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

    .line 686
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/vekendian/nexus/link/LinkServer$Job;

    iget-object v3, v3, Lorg/vekendian/nexus/link/LinkServer$Job;->status:Ljava/lang/String;

    const-string v4, "running"

    .line 687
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

    .line 688
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    move-result v3

    if-gez v3, :cond_15

    .line 689
    :cond_48
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_15

    :cond_4f
    if-nez v0, :cond_52

    return-void

    .line 693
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

    .line 754
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object v15

    const-string v5, "/v1/watch"

    .line 755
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

    .line 756
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_124

    move-object/from16 v2, p3

    move-object/from16 v5, p4

    .line 757
    invoke-direct {v1, v2, v5, v3}, Lorg/vekendian/nexus/link/LinkServer;->readBodyText(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3b

    return-void

    .line 759
    :cond_3b
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->parseKv(Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    :try_start_3f
    const-string v2, "address"

    .line 764
    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, Ljava/lang/String;

    const-string v2, "module"

    const-string v5, ""

    .line 765
    invoke-static {v0, v2, v5}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    const-string v2, "offset"

    const-string v5, "0x0"

    .line 766
    invoke-static {v0, v2, v5}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    const-string v2, "type"

    const-string v5, "w"

    .line 767
    invoke-static {v0, v2, v5}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v20

    const-string v2, "len"

    const-string v5, "4"

    .line 768
    invoke-static {v0, v2, v5}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v21

    const-string v2, "true"

    .line 769
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_85

    const-string v2, "1"

    .line 770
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

    .line 771
    invoke-static {v0, v2, v4}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v23

    .line 763
    invoke-static/range {v17 .. v23}, Lorg/vekendian/nexus/modules/WatchSpec;->parseFields(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lorg/vekendian/nexus/modules/WatchSpec$Parsed;

    move-result-object v0

    .line 772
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

    .line 780
    iget-wide v5, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v15, v5, v6}, Lorg/vekendian/nexus/modules/WatchHost;->start(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object v0

    .line 781
    iget-object v5, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    const-string v6, "running"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    const/16 v13, 0xc9

    if-eqz v5, :cond_c6

    const/16 v5, 0xc9

    goto :goto_d5

    .line 782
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

    .line 783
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

    .line 784
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v11, 0x0

    .line 783
    invoke-direct {v1, v3, v5, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :catch_fd
    move-exception v0

    const/4 v11, 0x0

    goto :goto_102

    :catch_100
    move-exception v0

    move-object v4, v14

    .line 776
    :goto_102
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "{\"ok\":false,\"error\":"

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 777
    invoke-virtual {v0}, Ljava/lang/IllegalArgumentException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x190

    .line 776
    invoke-direct {v1, v3, v2, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_124
    const/4 v2, 0x0

    .line 787
    invoke-virtual {v9, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_162

    .line 788
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v4, "{\"ok\":true,\"watches\":["

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 790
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

    .line 791
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 793
    :cond_14b
    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkServer;->watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v16, 0x0

    goto :goto_13a

    :cond_155
    const-string v2, "]}"

    .line 795
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 796
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v3, v10, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 799
    :cond_162
    invoke-direct {v1, v3, v8, v7, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_166
    move-object v4, v14

    const/4 v5, 0x0

    const/16 v12, 0xa

    .line 802
    invoke-virtual {v2, v12}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    const-string v12, "/events"

    .line 803
    invoke-virtual {v2, v12}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_180

    .line 805
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v13

    add-int/lit8 v13, v13, -0x7

    invoke-virtual {v2, v5, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    .line 808
    :cond_180
    :try_start_180
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v13
    :try_end_184
    .catch Ljava/lang/NumberFormatException; {:try_start_180 .. :try_end_184} :catch_256

    .line 813
    invoke-virtual {v15, v13, v14}, Lorg/vekendian/nexus/modules/WatchHost;->find(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object v2

    if-nez v2, :cond_192

    const/16 v0, 0x194

    const-string v2, "{\"ok\":false,\"error\":\"unknown-watch\"}"

    .line 815
    invoke-direct {v1, v3, v0, v2, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_192
    const-string v5, "DELETE"

    .line 818
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1a5

    if-nez v12, :cond_1a5

    .line 819
    invoke-virtual {v15, v13, v14}, Lorg/vekendian/nexus/modules/WatchHost;->clear(J)Z

    const-string v0, "{\"ok\":true,\"cleared\":true}"

    .line 820
    invoke-direct {v1, v3, v10, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 823
    :cond_1a5
    invoke-virtual {v9, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1af

    .line 824
    invoke-direct {v1, v3, v8, v7, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1af
    if-eqz v12, :cond_23a

    const-string v0, "since"

    const-string v4, "0"

    move-object/from16 v5, p6

    .line 828
    invoke-static {v5, v0, v4}, Lorg/vekendian/nexus/link/LinkServer;->kvGet(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-wide/16 v4, 0x0

    invoke-static {v0, v4, v5}, Lorg/vekendian/nexus/link/LinkServer;->parseDecLenient(Ljava/lang/String;J)J

    move-result-wide v4

    .line 830
    invoke-static {v2, v4, v5}, Lorg/vekendian/nexus/link/LinkServer;->watchEvents(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;

    move-result-object v0

    .line 831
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

    .line 834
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

    .line 835
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 837
    :cond_1f7
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v16, 0x0

    goto :goto_1e6

    :cond_1fd
    const-string v6, "],\"cursor\":"

    .line 839
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    int-to-long v8, v0

    add-long/2addr v4, v8

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ",\"hits\":"

    .line 840
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ",\"lost\":"

    .line 841
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, ",\"status\":"

    .line 842
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x7d

    .line 843
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 844
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v3, v10, v0, v11}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 847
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

    .line 810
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

    .line 852
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost;->eventsSince(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private static watchJson(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;
    .registers 4

    .line 856
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "{\"id\":"

    .line 857
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ",\"address\":"

    .line 858
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->address:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 859
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_39

    const-string v1, ",\"module\":"

    .line 860
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"offset\":"

    .line 861
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->offset:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    :cond_39
    const-string v1, ",\"type\":"

    .line 863
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"len\":"

    .line 864
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->len:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ",\"backtrace\":"

    .line 865
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->backtrace:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ",\"mode\":"

    .line 866
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->mode:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"status\":"

    .line 867
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",\"hits\":"

    .line 868
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ",\"lost\":"

    .line 869
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ",\"pid\":"

    .line 870
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->pid:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 871
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_ab

    const-string v1, ",\"error\":"

    .line 872
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_ab
    const/16 p0, 0x7d

    .line 874
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 875
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static wrapJsonSource(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 544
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

    .line 196
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    const-string v1, "127.0.0.1"

    if-nez v0, :cond_7

    return-object v1

    .line 200
    :cond_7
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getInetAddress()Ljava/net/InetAddress;

    move-result-object v0

    if-nez v0, :cond_e

    goto :goto_12

    .line 201
    :cond_e
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v1

    :goto_12
    return-object v1
.end method

.method public fingerprint()Ljava/lang/String;
    .registers 2

    .line 150
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->fingerprint:Ljava/lang/String;

    return-object v0
.end method

.method public port()I
    .registers 2

    .line 190
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_a

    .line 191
    :cond_6
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getLocalPort()I

    move-result v0

    :goto_a
    return v0
.end method

.method public running()Z
    .registers 2

    .line 205
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    return v0
.end method

.method public start(I)V
    .registers 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "TLSv1.2"

    .line 156
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->tlsFactory:Ljavax/net/ssl/SSLServerSocketFactory;

    const/16 v2, 0x8

    const/4 v3, 0x1

    if-eqz v1, :cond_32

    .line 158
    invoke-virtual {v1}, Ljavax/net/ssl/SSLServerSocketFactory;->createServerSocket()Ljava/net/ServerSocket;

    move-result-object v1

    check-cast v1, Ljavax/net/ssl/SSLServerSocket;

    .line 159
    invoke-virtual {v1, v3}, Ljavax/net/ssl/SSLServerSocket;->setReuseAddress(Z)V

    .line 160
    new-instance v4, Ljava/net/InetSocketAddress;

    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkServer;->bindAddress:Ljava/net/InetAddress;

    invoke-direct {v4, v5, p1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    invoke-virtual {v1, v4, v2}, Ljavax/net/ssl/SSLServerSocket;->bind(Ljava/net/SocketAddress;I)V

    :try_start_1c
    const-string p1, "TLSv1.3"

    .line 162
    filled-new-array {v0, p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljavax/net/ssl/SSLServerSocket;->setEnabledProtocols([Ljava/lang/String;)V
    :try_end_25
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1c .. :try_end_25} :catch_26

    goto :goto_2d

    .line 166
    :catch_26
    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljavax/net/ssl/SSLServerSocket;->setEnabledProtocols([Ljava/lang/String;)V

    :goto_2d
    const/4 p1, 0x0

    .line 168
    invoke-virtual {v1, p1}, Ljavax/net/ssl/SSLServerSocket;->setNeedClientAuth(Z)V

    goto :goto_48

    .line 171
    :cond_32
    new-instance v1, Ljava/net/ServerSocket;

    invoke-direct {v1}, Ljava/net/ServerSocket;-><init>()V

    .line 172
    invoke-virtual {v1, v3}, Ljava/net/ServerSocket;->setReuseAddress(Z)V

    .line 176
    new-instance v0, Ljava/net/InetSocketAddress;

    const-string v4, "127.0.0.1"

    invoke-static {v4}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v4

    invoke-direct {v0, v4, p1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    invoke-virtual {v1, v0, v2}, Ljava/net/ServerSocket;->bind(Ljava/net/SocketAddress;I)V

    .line 178
    :goto_48
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    .line 179
    iput-boolean v3, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    .line 180
    new-instance p1, Ljava/lang/Thread;

    new-instance v0, Lorg/vekendian/nexus/link/LinkServer$3;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkServer$3;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    const-string v1, "nexus-link-accept"

    invoke-direct {p1, v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 185
    invoke-virtual {p1, v3}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 186
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public stop()V
    .registers 3

    const/4 v0, 0x0

    .line 209
    iput-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    .line 210
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    const/4 v1, 0x0

    .line 211
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-eqz v0, :cond_d

    .line 214
    :try_start_a
    invoke-virtual {v0}, Ljava/net/ServerSocket;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_d} :catch_d

    .line 220
    :catch_d
    :cond_d
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->stop()V

    .line 221
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->httpPool:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 222
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->jobPool:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    return-void
.end method

.method public wireless()Z
    .registers 2

    .line 145
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->wireless:Z

    return v0
.end method

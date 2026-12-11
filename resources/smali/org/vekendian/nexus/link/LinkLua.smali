.class public final Lorg/vekendian/nexus/link/LinkLua;
.super Ljava/lang/Object;
.source "LinkLua.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/link/LinkLua$Worker;
    }
.end annotation


# static fields
.field private static final JOIN_MS:J = 0x7d0L

.field private static final SCRIPT:Ljava/lang/String; = "android.ext.Script"

.field private static labelMethod:Ljava/lang/reflect/Method;

.field private static runMethod:Ljava/lang/reflect/Method;


# instance fields
.field private final gate:Ljava/lang/Object;

.field private volatile worker:Ljava/lang/Thread;


# direct methods
.method public constructor <init>()V
    .registers 2

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkLua;->gate:Ljava/lang/Object;

    return-void
.end method

.method static synthetic access$000(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .registers 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    .line 30
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/LinkLua;->method(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$100(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 1

    .line 30
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkLua;->messageOf(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$200(Ljava/lang/Throwable;Ljava/lang/String;)Z
    .registers 2

    .line 30
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/LinkLua;->isInterrupted(Ljava/lang/Throwable;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method private static isInterrupted(Ljava/lang/Throwable;Ljava/lang/String;)Z
    .registers 3

    :goto_0
    if-eqz p0, :cond_14

    .line 183
    instance-of v0, p0, Ljava/lang/InterruptedException;

    if-eqz v0, :cond_8

    const/4 p0, 0x1

    return p0

    .line 186
    :cond_8
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-ne v0, p0, :cond_f

    goto :goto_14

    .line 182
    :cond_f
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    goto :goto_0

    :cond_14
    :goto_14
    const-string p0, "agent run interrupted"

    .line 190
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method private static joinFor(Ljava/lang/Thread;J)V
    .registers 3

    .line 131
    :try_start_0
    invoke-virtual {p0, p1, p2}, Ljava/lang/Thread;->join(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_3} :catch_4

    goto :goto_b

    .line 133
    :catch_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    :goto_b
    return-void
.end method

.method private static messageOf(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 168
    :goto_0
    instance-of v0, p0, Ljava/lang/reflect/InvocationTargetException;

    if-eqz v0, :cond_f

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_f

    .line 169
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    goto :goto_0

    .line 171
    :cond_f
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1b

    .line 172
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_23

    .line 173
    :cond_1b
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    :cond_23
    return-object v0
.end method

.method private static varargs declared-synchronized method(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/reflect/Method;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ReflectiveOperationException;
        }
    .end annotation

    const-class v0, Lorg/vekendian/nexus/link/LinkLua;

    monitor-enter v0

    :try_start_3
    const-string v1, "lua"

    .line 55
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_21

    .line 56
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->runMethod:Ljava/lang/reflect/Method;

    if-nez p0, :cond_1d

    const-string p0, "android.ext.Script"

    .line 57
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string v1, "lua"

    invoke-virtual {p0, v1, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkLua;->runMethod:Ljava/lang/reflect/Method;

    .line 59
    :cond_1d
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->runMethod:Ljava/lang/reflect/Method;
    :try_end_1f
    .catchall {:try_start_3 .. :try_end_1f} :catchall_3a

    monitor-exit v0

    return-object p0

    .line 61
    :cond_21
    :try_start_21
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->labelMethod:Ljava/lang/reflect/Method;

    if-nez p0, :cond_36

    const-string p0, "android.ext.Script"

    .line 62
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string p1, "luaBusyLabel"

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Class;

    invoke-virtual {p0, p1, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkLua;->labelMethod:Ljava/lang/reflect/Method;

    .line 64
    :cond_36
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->labelMethod:Ljava/lang/reflect/Method;
    :try_end_38
    .catchall {:try_start_21 .. :try_end_38} :catchall_3a

    monitor-exit v0

    return-object p0

    :catchall_3a
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method private static rethrow(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;
    .registers 3

    .line 154
    instance-of v0, p0, Ljava/lang/reflect/InvocationTargetException;

    if-eqz v0, :cond_e

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 155
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    .line 157
    :cond_e
    instance-of v0, p0, Ljava/lang/RuntimeException;

    if-eqz v0, :cond_15

    .line 158
    check-cast p0, Ljava/lang/RuntimeException;

    return-object p0

    .line 160
    :cond_15
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 161
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/RuntimeException;->setStackTrace([Ljava/lang/StackTraceElement;)V

    return-object v0
.end method


# virtual methods
.method public busyLabel()Ljava/lang/String;
    .registers 4

    :try_start_0
    const-string v0, "luaBusyLabel"

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Class;

    .line 76
    invoke-static {v0, v2}, Lorg/vekendian/nexus/link/LinkLua;->method(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v2, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;
    :try_end_12
    .catchall {:try_start_0 .. :try_end_12} :catchall_13

    return-object v0

    :catchall_13
    const-string v0, "unknown"

    return-object v0
.end method

.method public run(Ljava/lang/String;)Ljava/lang/String;
    .registers 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/vekendian/nexus/link/LinkBusy;
        }
    .end annotation

    .line 85
    invoke-virtual {p0}, Lorg/vekendian/nexus/link/LinkLua;->busyLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_37

    .line 89
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    const-string v3, "busy"

    const-string v5, ""

    .line 90
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_17

    const-string v4, "script running"

    goto :goto_28

    .line 91
    :cond_17
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "script running: "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_28
    move-object v6, v4

    const-wide/16 v7, 0x0

    move-object v4, p1

    .line 89
    invoke-static/range {v1 .. v8}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 92
    new-instance p1, Lorg/vekendian/nexus/link/LinkBusy;

    const-string v1, "script"

    invoke-direct {p1, v1, v0}, Lorg/vekendian/nexus/link/LinkBusy;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1

    .line 94
    :cond_37
    new-instance v0, Lorg/vekendian/nexus/link/LinkLua$Worker;

    invoke-direct {v0, p1}, Lorg/vekendian/nexus/link/LinkLua$Worker;-><init>(Ljava/lang/String;)V

    .line 95
    new-instance v1, Ljava/lang/Thread;

    const-string v2, "nexus-link"

    invoke-direct {v1, v0, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v2, 0x1

    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 98
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua;->gate:Ljava/lang/Object;

    monitor-enter v2

    .line 99
    :try_start_4a
    iget-object v3, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 100
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 101
    monitor-exit v2
    :try_end_4f
    .catchall {:try_start_4a .. :try_end_4f} :catchall_a9

    if-eqz v3, :cond_8c

    .line 102
    invoke-virtual {v3}, Ljava/lang/Thread;->isAlive()Z

    move-result v2

    if-eqz v2, :cond_8c

    .line 103
    invoke-virtual {v3}, Ljava/lang/Thread;->interrupt()V

    const-wide/16 v4, 0x7d0

    .line 104
    invoke-static {v3, v4, v5}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 105
    invoke-virtual {v3}, Ljava/lang/Thread;->isAlive()Z

    move-result v2

    if-eqz v2, :cond_8c

    .line 109
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua;->gate:Ljava/lang/Object;

    monitor-enter v2

    .line 110
    :try_start_68
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    if-ne v0, v1, :cond_6e

    .line 111
    iput-object v3, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 113
    :cond_6e
    monitor-exit v2
    :try_end_6f
    .catchall {:try_start_68 .. :try_end_6f} :catchall_89

    .line 114
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    const-string v5, "stuck"

    const-string v7, ""

    const-string v8, "previous run ignored its interrupt"

    const-wide/16 v9, 0x0

    move-object v6, p1

    invoke-static/range {v3 .. v10}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 117
    new-instance p1, Lorg/vekendian/nexus/link/LinkBusy;

    const-string v0, "stuck"

    const-string v1, ""

    invoke-direct {p1, v0, v1}, Lorg/vekendian/nexus/link/LinkBusy;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1

    :catchall_89
    move-exception p1

    .line 113
    :try_start_8a
    monitor-exit v2
    :try_end_8b
    .catchall {:try_start_8a .. :try_end_8b} :catchall_89

    throw p1

    .line 120
    :cond_8c
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    const-wide/16 v2, 0x0

    .line 121
    invoke-static {v1, v2, v3}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 122
    iget-object p1, v0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    if-nez p1, :cond_a2

    .line 125
    iget-object p1, v0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    if-nez p1, :cond_9f

    const-string p1, ""

    goto :goto_a1

    :cond_9f
    iget-object p1, v0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    :goto_a1
    return-object p1

    .line 123
    :cond_a2
    iget-object p1, v0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkLua;->rethrow(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    :catchall_a9
    move-exception p1

    .line 101
    :try_start_aa
    monitor-exit v2
    :try_end_ab
    .catchall {:try_start_aa .. :try_end_ab} :catchall_a9

    throw p1
.end method

.method public stop()V
    .registers 3

    .line 139
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    if-eqz v0, :cond_d

    .line 140
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    move-result v1

    if-eqz v1, :cond_d

    .line 141
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_d
    return-void
.end method

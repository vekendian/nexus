.class public final Lorg/vekendian/nexus/link/LinkLua;
.super Ljava/lang/Object;
.source "LinkLua.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/link/LinkLua$Worker;,
        Lorg/vekendian/nexus/link/LinkLua$LinkTimeout;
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

    .line 56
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

    .line 257
    instance-of v0, p0, Ljava/lang/InterruptedException;

    if-eqz v0, :cond_8

    const/4 p0, 0x1

    return p0

    .line 260
    :cond_8
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-ne v0, p0, :cond_f

    goto :goto_14

    .line 256
    :cond_f
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    goto :goto_0

    .line 264
    :cond_14
    :goto_14
    const-string p0, "agent run interrupted"

    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method private static joinFor(Ljava/lang/Thread;J)V
    .registers 3

    .line 191
    :try_start_0
    invoke-virtual {p0, p1, p2}, Ljava/lang/Thread;->join(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_3} :catch_4

    return-void

    .line 193
    :catch_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    return-void
.end method

.method private static messageOf(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 242
    :goto_0
    instance-of v0, p0, Ljava/lang/reflect/InvocationTargetException;

    if-eqz v0, :cond_f

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_f

    .line 243
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    goto :goto_0

    .line 245
    :cond_f
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1d

    .line 246
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_1c

    goto :goto_1d

    :cond_1c
    return-object v0

    .line 247
    :cond_1d
    :goto_1d
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    return-object p0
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

    .line 64
    :try_start_3
    const-string v1, "lua"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_21

    .line 65
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->runMethod:Ljava/lang/reflect/Method;

    if-nez p0, :cond_1d

    .line 66
    const-string p0, "android.ext.Script"

    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string v1, "lua"

    invoke-virtual {p0, v1, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkLua;->runMethod:Ljava/lang/reflect/Method;

    .line 68
    :cond_1d
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->runMethod:Ljava/lang/reflect/Method;
    :try_end_1f
    .catchall {:try_start_3 .. :try_end_1f} :catchall_51

    monitor-exit v0

    return-object p0

    .line 70
    :cond_21
    :try_start_21
    const-string v1, "luaFile"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_37

    .line 73
    const-string p0, "android.ext.Script"

    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string v1, "luaFile"

    invoke-virtual {p0, v1, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0
    :try_end_35
    .catchall {:try_start_21 .. :try_end_35} :catchall_51

    monitor-exit v0

    return-object p0

    .line 75
    :cond_37
    :try_start_37
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->labelMethod:Ljava/lang/reflect/Method;

    if-nez p0, :cond_4d

    .line 76
    const-string p0, "android.ext.Script"

    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string p1, "luaBusyLabel"

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkLua;->labelMethod:Ljava/lang/reflect/Method;

    .line 78
    :cond_4d
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->labelMethod:Ljava/lang/reflect/Method;
    :try_end_4f
    .catchall {:try_start_37 .. :try_end_4f} :catchall_51

    monitor-exit v0

    return-object p0

    :catchall_51
    move-exception p0

    :try_start_52
    monitor-exit v0
    :try_end_53
    .catchall {:try_start_52 .. :try_end_53} :catchall_51

    throw p0
.end method

.method private static rethrow(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;
    .registers 3

    .line 228
    instance-of v0, p0, Ljava/lang/reflect/InvocationTargetException;

    if-eqz v0, :cond_e

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 229
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    .line 231
    :cond_e
    instance-of v0, p0, Ljava/lang/RuntimeException;

    if-eqz v0, :cond_15

    .line 232
    check-cast p0, Ljava/lang/RuntimeException;

    return-object p0

    .line 234
    :cond_15
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 235
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/RuntimeException;->setStackTrace([Ljava/lang/StackTraceElement;)V

    return-object v0
.end method

.method private runInternal(Ljava/lang/String;ZJLjava/lang/String;)Ljava/lang/String;
    .registers 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/vekendian/nexus/link/LinkBusy;
        }
    .end annotation

    move/from16 v0, p2

    move-wide/from16 v1, p3

    .line 134
    invoke-virtual {p0}, Lorg/vekendian/nexus/link/LinkLua;->busyLabel()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_42

    .line 138
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    const-string v6, "busy"

    if-eqz v0, :cond_15

    .line 139
    const-string v0, "run-file"

    goto :goto_17

    :cond_15
    const-string v0, "run"

    :goto_17
    move-object v7, v0

    const-string v10, ""

    .line 140
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_23

    .line 141
    const-string v0, "script running"

    goto :goto_31

    :cond_23
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "script running: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_31
    move-object v11, v0

    const-wide/16 v12, 0x0

    move-object v9, p1

    move-object/from16 v8, p5

    .line 138
    invoke-static/range {v4 .. v13}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 142
    new-instance p1, Lorg/vekendian/nexus/link/LinkBusy;

    const-string v0, "script"

    invoke-direct {p1, v0, v3}, Lorg/vekendian/nexus/link/LinkBusy;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1

    .line 144
    :cond_42
    new-instance v3, Lorg/vekendian/nexus/link/LinkLua$Worker;

    move-object/from16 v8, p5

    invoke-direct {v3, p1, v0, v8}, Lorg/vekendian/nexus/link/LinkLua$Worker;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 145
    new-instance v4, Ljava/lang/Thread;

    const-string v5, "nexus-link"

    invoke-direct {v4, v3, v5}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v5, 0x1

    .line 146
    invoke-virtual {v4, v5}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 148
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkLua;->gate:Ljava/lang/Object;

    monitor-enter v5

    .line 149
    :try_start_57
    iget-object v6, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 150
    iput-object v4, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 151
    monitor-exit v5
    :try_end_5c
    .catchall {:try_start_57 .. :try_end_5c} :catchall_db

    if-eqz v6, :cond_a2

    .line 152
    invoke-virtual {v6}, Ljava/lang/Thread;->isAlive()Z

    move-result v5

    if-eqz v5, :cond_a2

    .line 153
    invoke-virtual {v6}, Ljava/lang/Thread;->interrupt()V

    const-wide/16 v10, 0x7d0

    .line 154
    invoke-static {v6, v10, v11}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 155
    invoke-virtual {v6}, Ljava/lang/Thread;->isAlive()Z

    move-result v5

    if-eqz v5, :cond_a2

    .line 159
    iget-object v5, p0, Lorg/vekendian/nexus/link/LinkLua;->gate:Ljava/lang/Object;

    monitor-enter v5

    .line 160
    :try_start_75
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    if-ne v1, v4, :cond_7b

    .line 161
    iput-object v6, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 163
    :cond_7b
    monitor-exit v5
    :try_end_7c
    .catchall {:try_start_75 .. :try_end_7c} :catchall_9e

    .line 164
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    const-string v6, "stuck"

    if-eqz v0, :cond_87

    .line 165
    const-string v0, "run-file"

    goto :goto_89

    :cond_87
    const-string v0, "run"

    :goto_89
    move-object v7, v0

    const-string v10, ""

    const-string v11, "previous run ignored its interrupt"

    const-wide/16 v12, 0x0

    move-object v9, p1

    .line 164
    invoke-static/range {v4 .. v13}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 168
    new-instance p1, Lorg/vekendian/nexus/link/LinkBusy;

    const-string v0, "stuck"

    const-string v1, ""

    invoke-direct {p1, v0, v1}, Lorg/vekendian/nexus/link/LinkBusy;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1

    :catchall_9e
    move-exception v0

    move-object p1, v0

    .line 163
    :try_start_a0
    monitor-exit v5
    :try_end_a1
    .catchall {:try_start_a0 .. :try_end_a1} :catchall_9e

    throw p1

    .line 171
    :cond_a2
    invoke-virtual {v4}, Ljava/lang/Thread;->start()V

    const-wide/16 v5, 0x0

    cmp-long p1, v1, v5

    if-lez p1, :cond_c3

    .line 173
    invoke-static {v4, v1, v2}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 174
    invoke-virtual {v4}, Ljava/lang/Thread;->isAlive()Z

    move-result p1

    if-nez p1, :cond_b5

    goto :goto_c6

    .line 175
    :cond_b5
    invoke-virtual {v4}, Ljava/lang/Thread;->interrupt()V

    const-wide/16 v5, 0x3e8

    .line 176
    invoke-static {v4, v5, v6}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 177
    new-instance p1, Lorg/vekendian/nexus/link/LinkLua$LinkTimeout;

    invoke-direct {p1, v1, v2}, Lorg/vekendian/nexus/link/LinkLua$LinkTimeout;-><init>(J)V

    throw p1

    .line 180
    :cond_c3
    invoke-static {v4, v5, v6}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 182
    :goto_c6
    iget-object p1, v3, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    if-nez p1, :cond_d4

    .line 185
    iget-object p1, v3, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    if-nez p1, :cond_d1

    const-string p1, ""

    return-object p1

    :cond_d1
    iget-object p1, v3, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    return-object p1

    .line 183
    :cond_d4
    iget-object p1, v3, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkLua;->rethrow(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    :catchall_db
    move-exception v0

    move-object p1, v0

    .line 151
    :try_start_dd
    monitor-exit v5
    :try_end_de
    .catchall {:try_start_dd .. :try_end_de} :catchall_db

    throw p1
.end method


# virtual methods
.method public busyLabel()Ljava/lang/String;
    .registers 3

    .line 90
    :try_start_0
    const-string v0, "luaBusyLabel"

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Class;

    invoke-static {v0, v1}, Lorg/vekendian/nexus/link/LinkLua;->method(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;
    :try_end_10
    .catchall {:try_start_0 .. :try_end_10} :catchall_11

    return-object v0

    .line 93
    :catchall_11
    const-string v0, "unknown"

    return-object v0
.end method

.method public cancelCurrent()Z
    .registers 3

    .line 203
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    if-eqz v0, :cond_f

    .line 204
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    move-result v1

    if-eqz v1, :cond_f

    .line 205
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    const/4 v0, 0x1

    return v0

    :cond_f
    const/4 v0, 0x0

    return v0
.end method

.method public run(Ljava/lang/String;)Ljava/lang/String;
    .registers 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/vekendian/nexus/link/LinkBusy;
        }
    .end annotation

    const-wide/16 v3, 0x0

    .line 99
    const-string v5, ""

    const/4 v2, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkLua;->runInternal(Ljava/lang/String;ZJLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public run(Ljava/lang/String;J)Ljava/lang/String;
    .registers 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/vekendian/nexus/link/LinkBusy;
        }
    .end annotation

    const/4 v2, 0x0

    .line 104
    const-string v5, ""

    move-object v0, p0

    move-object v1, p1

    move-wide v3, p2

    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkLua;->runInternal(Ljava/lang/String;ZJLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public run(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;
    .registers 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/vekendian/nexus/link/LinkBusy;
        }
    .end annotation

    const/4 v2, 0x0

    move-object v0, p0

    move-object v1, p1

    move-wide v3, p2

    move-object v5, p4

    .line 110
    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkLua;->runInternal(Ljava/lang/String;ZJLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public runFile(Ljava/lang/String;)Ljava/lang/String;
    .registers 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/vekendian/nexus/link/LinkBusy;
        }
    .end annotation

    const-wide/16 v3, 0x0

    .line 124
    const-string v5, ""

    const/4 v2, 0x1

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkLua;->runInternal(Ljava/lang/String;ZJLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public runFile(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;
    .registers 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/vekendian/nexus/link/LinkBusy;
        }
    .end annotation

    const/4 v2, 0x1

    move-object v0, p0

    move-object v1, p1

    move-wide v3, p2

    move-object v5, p4

    .line 129
    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkLua;->runInternal(Ljava/lang/String;ZJLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public stop()V
    .registers 3

    .line 213
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    if-eqz v0, :cond_d

    .line 214
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    move-result v1

    if-eqz v1, :cond_d

    .line 215
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_d
    return-void
.end method

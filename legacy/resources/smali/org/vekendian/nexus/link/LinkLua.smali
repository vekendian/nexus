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

    :cond_14
    :goto_14
    const-string p0, "agent run interrupted"

    .line 264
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

    goto :goto_b

    .line 193
    :catch_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    :goto_b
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

    if-eqz v0, :cond_1b

    .line 246
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_23

    .line 247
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

    .line 64
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_21

    .line 65
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->runMethod:Ljava/lang/reflect/Method;

    if-nez p0, :cond_1d

    const-string p0, "android.ext.Script"

    .line 66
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
    .catchall {:try_start_3 .. :try_end_1f} :catchall_50

    monitor-exit v0

    return-object p0

    :cond_21
    :try_start_21
    const-string v1, "luaFile"

    .line 70
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_37

    const-string p0, "android.ext.Script"

    .line 73
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string v1, "luaFile"

    invoke-virtual {p0, v1, p1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0
    :try_end_35
    .catchall {:try_start_21 .. :try_end_35} :catchall_50

    monitor-exit v0

    return-object p0

    .line 75
    :cond_37
    :try_start_37
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->labelMethod:Ljava/lang/reflect/Method;

    if-nez p0, :cond_4c

    const-string p0, "android.ext.Script"

    .line 76
    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p0

    const-string p1, "luaBusyLabel"

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Class;

    invoke-virtual {p0, p1, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkLua;->labelMethod:Ljava/lang/reflect/Method;

    .line 78
    :cond_4c
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->labelMethod:Ljava/lang/reflect/Method;
    :try_end_4e
    .catchall {:try_start_37 .. :try_end_4e} :catchall_50

    monitor-exit v0

    return-object p0

    :catchall_50
    move-exception p0

    monitor-exit v0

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
    .registers 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/vekendian/nexus/link/LinkBusy;
        }
    .end annotation

    move-object v1, p0

    move/from16 v0, p2

    move-wide/from16 v2, p3

    .line 134
    invoke-virtual {p0}, Lorg/vekendian/nexus/link/LinkLua;->busyLabel()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_47

    .line 138
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    const-string v7, "busy"

    if-eqz v0, :cond_16

    const-string v0, "run-file"

    goto :goto_18

    :cond_16
    const-string v0, "run"

    :goto_18
    move-object v8, v0

    const-string v11, ""

    .line 140
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_24

    const-string v0, "script running"

    goto :goto_35

    .line 141
    :cond_24
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "script running: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_35
    move-object v12, v0

    const-wide/16 v13, 0x0

    move-object/from16 v9, p5

    move-object/from16 v10, p1

    .line 138
    invoke-static/range {v5 .. v14}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 142
    new-instance v0, Lorg/vekendian/nexus/link/LinkBusy;

    const-string v2, "script"

    invoke-direct {v0, v2, v4}, Lorg/vekendian/nexus/link/LinkBusy;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw v0

    .line 144
    :cond_47
    new-instance v4, Lorg/vekendian/nexus/link/LinkLua$Worker;

    move-object/from16 v10, p1

    move-object/from16 v9, p5

    invoke-direct {v4, v10, v0, v9}, Lorg/vekendian/nexus/link/LinkLua$Worker;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    .line 145
    new-instance v5, Ljava/lang/Thread;

    const-string v6, "nexus-link"

    invoke-direct {v5, v4, v6}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v6, 0x1

    .line 146
    invoke-virtual {v5, v6}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 148
    iget-object v6, v1, Lorg/vekendian/nexus/link/LinkLua;->gate:Ljava/lang/Object;

    monitor-enter v6

    .line 149
    :try_start_5e
    iget-object v7, v1, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 150
    iput-object v5, v1, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 151
    monitor-exit v6
    :try_end_63
    .catchall {:try_start_5e .. :try_end_63} :catchall_e4

    if-eqz v7, :cond_ab

    .line 152
    invoke-virtual {v7}, Ljava/lang/Thread;->isAlive()Z

    move-result v6

    if-eqz v6, :cond_ab

    .line 153
    invoke-virtual {v7}, Ljava/lang/Thread;->interrupt()V

    const-wide/16 v11, 0x7d0

    .line 154
    invoke-static {v7, v11, v12}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 155
    invoke-virtual {v7}, Ljava/lang/Thread;->isAlive()Z

    move-result v6

    if-eqz v6, :cond_ab

    .line 159
    iget-object v6, v1, Lorg/vekendian/nexus/link/LinkLua;->gate:Ljava/lang/Object;

    monitor-enter v6

    .line 160
    :try_start_7c
    iget-object v2, v1, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    if-ne v2, v5, :cond_82

    .line 161
    iput-object v7, v1, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 163
    :cond_82
    monitor-exit v6
    :try_end_83
    .catchall {:try_start_7c .. :try_end_83} :catchall_a8

    .line 164
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    const-string v7, "stuck"

    if-eqz v0, :cond_8e

    const-string v0, "run-file"

    goto :goto_90

    :cond_8e
    const-string v0, "run"

    :goto_90
    move-object v8, v0

    const-string v11, ""

    const-string v12, "previous run ignored its interrupt"

    const-wide/16 v13, 0x0

    move-object/from16 v9, p5

    move-object/from16 v10, p1

    invoke-static/range {v5 .. v14}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 168
    new-instance v0, Lorg/vekendian/nexus/link/LinkBusy;

    const-string v2, "stuck"

    const-string v3, ""

    invoke-direct {v0, v2, v3}, Lorg/vekendian/nexus/link/LinkBusy;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw v0

    :catchall_a8
    move-exception v0

    .line 163
    :try_start_a9
    monitor-exit v6
    :try_end_aa
    .catchall {:try_start_a9 .. :try_end_aa} :catchall_a8

    throw v0

    .line 171
    :cond_ab
    invoke-virtual {v5}, Ljava/lang/Thread;->start()V

    const-wide/16 v6, 0x0

    cmp-long v0, v2, v6

    if-lez v0, :cond_cc

    .line 173
    invoke-static {v5, v2, v3}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 174
    invoke-virtual {v5}, Ljava/lang/Thread;->isAlive()Z

    move-result v0

    if-nez v0, :cond_be

    goto :goto_cf

    .line 175
    :cond_be
    invoke-virtual {v5}, Ljava/lang/Thread;->interrupt()V

    const-wide/16 v6, 0x3e8

    .line 176
    invoke-static {v5, v6, v7}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 177
    new-instance v0, Lorg/vekendian/nexus/link/LinkLua$LinkTimeout;

    invoke-direct {v0, v2, v3}, Lorg/vekendian/nexus/link/LinkLua$LinkTimeout;-><init>(J)V

    throw v0

    .line 180
    :cond_cc
    invoke-static {v5, v6, v7}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 182
    :goto_cf
    iget-object v0, v4, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    if-nez v0, :cond_dd

    .line 185
    iget-object v0, v4, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    if-nez v0, :cond_da

    const-string v0, ""

    goto :goto_dc

    :cond_da
    iget-object v0, v4, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    :goto_dc
    return-object v0

    .line 183
    :cond_dd
    iget-object v0, v4, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkLua;->rethrow(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    move-result-object v0

    throw v0

    :catchall_e4
    move-exception v0

    .line 151
    :try_start_e5
    monitor-exit v6
    :try_end_e6
    .catchall {:try_start_e5 .. :try_end_e6} :catchall_e4

    throw v0
.end method


# virtual methods
.method public busyLabel()Ljava/lang/String;
    .registers 4

    :try_start_0
    const-string v0, "luaBusyLabel"

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Class;

    .line 90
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

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const-string v5, ""

    move-object v0, p0

    move-object v1, p1

    .line 99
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

    const-string v5, ""

    move-object v0, p0

    move-object v1, p1

    move-wide v3, p2

    .line 104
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

    const/4 v2, 0x1

    const-wide/16 v3, 0x0

    const-string v5, ""

    move-object v0, p0

    move-object v1, p1

    .line 124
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

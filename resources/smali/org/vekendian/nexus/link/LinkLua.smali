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

.method private static joinFor(Ljava/lang/Thread;J)V
    .registers 3

    .line 123
    :try_start_0
    invoke-virtual {p0, p1, p2}, Ljava/lang/Thread;->join(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_3} :catch_4

    goto :goto_b

    .line 125
    :catch_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    :goto_b
    return-void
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

    .line 55
    :try_start_3
    const-string v1, "lua"

    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_21

    .line 56
    sget-object p0, Lorg/vekendian/nexus/link/LinkLua;->runMethod:Ljava/lang/reflect/Method;

    if-nez p0, :cond_1d

    .line 57
    const-string p0, "android.ext.Script"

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

    .line 62
    const-string p0, "android.ext.Script"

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

    .line 146
    instance-of v0, p0, Ljava/lang/reflect/InvocationTargetException;

    if-eqz v0, :cond_e

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 147
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    .line 149
    :cond_e
    instance-of v0, p0, Ljava/lang/RuntimeException;

    if-eqz v0, :cond_15

    .line 150
    check-cast p0, Ljava/lang/RuntimeException;

    return-object p0

    .line 152
    :cond_15
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 153
    invoke-virtual {p0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/RuntimeException;->setStackTrace([Ljava/lang/StackTraceElement;)V

    return-object v0
.end method


# virtual methods
.method public busyLabel()Ljava/lang/String;
    .registers 4

    .line 76
    :try_start_0
    const-string v0, "luaBusyLabel"

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Class;

    invoke-static {v0, v2}, Lorg/vekendian/nexus/link/LinkLua;->method(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;
    :try_end_12
    .catchall {:try_start_0 .. :try_end_12} :catchall_13

    return-object v0

    .line 79
    :catchall_13
    const-string v0, "unknown"

    return-object v0
.end method

.method public run(Ljava/lang/String;)Ljava/lang/String;
    .registers 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/vekendian/nexus/link/LinkBusy;
        }
    .end annotation

    .line 85
    invoke-virtual {p0}, Lorg/vekendian/nexus/link/LinkLua;->busyLabel()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_6b

    .line 89
    new-instance v0, Lorg/vekendian/nexus/link/LinkLua$Worker;

    invoke-direct {v0, p1}, Lorg/vekendian/nexus/link/LinkLua$Worker;-><init>(Ljava/lang/String;)V

    .line 90
    new-instance p1, Ljava/lang/Thread;

    const-string v1, "nexus-link"

    invoke-direct {p1, v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v1, 0x1

    .line 91
    invoke-virtual {p1, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 93
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkLua;->gate:Ljava/lang/Object;

    monitor-enter v1

    .line 94
    :try_start_19
    iget-object v2, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 95
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 96
    monitor-exit v1
    :try_end_1e
    .catchall {:try_start_19 .. :try_end_1e} :catchall_68

    if-eqz v2, :cond_4b

    .line 97
    invoke-virtual {v2}, Ljava/lang/Thread;->isAlive()Z

    move-result v1

    if-eqz v1, :cond_4b

    .line 98
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    const-wide/16 v3, 0x7d0

    .line 99
    invoke-static {v2, v3, v4}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 100
    invoke-virtual {v2}, Ljava/lang/Thread;->isAlive()Z

    move-result v1

    if-eqz v1, :cond_4b

    .line 104
    iget-object v1, p0, Lorg/vekendian/nexus/link/LinkLua;->gate:Ljava/lang/Object;

    monitor-enter v1

    .line 105
    :try_start_37
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    if-ne v0, p1, :cond_3d

    .line 106
    iput-object v2, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    .line 108
    :cond_3d
    monitor-exit v1
    :try_end_3e
    .catchall {:try_start_37 .. :try_end_3e} :catchall_48

    .line 109
    new-instance p1, Lorg/vekendian/nexus/link/LinkBusy;

    const-string v0, "stuck"

    const-string v1, ""

    invoke-direct {p1, v0, v1}, Lorg/vekendian/nexus/link/LinkBusy;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1

    :catchall_48
    move-exception p1

    .line 108
    :try_start_49
    monitor-exit v1
    :try_end_4a
    .catchall {:try_start_49 .. :try_end_4a} :catchall_48

    throw p1

    .line 112
    :cond_4b
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    const-wide/16 v1, 0x0

    .line 113
    invoke-static {p1, v1, v2}, Lorg/vekendian/nexus/link/LinkLua;->joinFor(Ljava/lang/Thread;J)V

    .line 114
    iget-object p1, v0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    if-nez p1, :cond_61

    .line 117
    iget-object p1, v0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    if-nez p1, :cond_5e

    const-string p1, ""

    goto :goto_60

    :cond_5e
    iget-object p1, v0, Lorg/vekendian/nexus/link/LinkLua$Worker;->result:Ljava/lang/String;

    :goto_60
    return-object p1

    .line 115
    :cond_61
    iget-object p1, v0, Lorg/vekendian/nexus/link/LinkLua$Worker;->error:Ljava/lang/Throwable;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkLua;->rethrow(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    :catchall_68
    move-exception p1

    .line 96
    :try_start_69
    monitor-exit v1
    :try_end_6a
    .catchall {:try_start_69 .. :try_end_6a} :catchall_68

    throw p1

    .line 87
    :cond_6b
    new-instance p1, Lorg/vekendian/nexus/link/LinkBusy;

    const-string v1, "script"

    invoke-direct {p1, v1, v0}, Lorg/vekendian/nexus/link/LinkBusy;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw p1
.end method

.method public stop()V
    .registers 3

    .line 131
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkLua;->worker:Ljava/lang/Thread;

    if-eqz v0, :cond_d

    .line 132
    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    move-result v1

    if-eqz v1, :cond_d

    .line 133
    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_d
    return-void
.end method

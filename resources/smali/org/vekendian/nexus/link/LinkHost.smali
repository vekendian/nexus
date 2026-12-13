.class public final Lorg/vekendian/nexus/link/LinkHost;
.super Ljava/lang/Object;
.source "LinkHost.java"


# static fields
.field private static problem:Ljava/lang/String;

.field private static server:Lorg/vekendian/nexus/link/LinkServer;


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static activity(Landroid/content/Context;)V
    .registers 2

    if-nez p0, :cond_3

    return-void

    .line 40
    :cond_3
    new-instance v0, Lorg/vekendian/nexus/link/LinkActivityDialog;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->show()V

    return-void
.end method

.method public static address()Ljava/lang/String;
    .registers 1

    .line 127
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v0, :cond_7

    .line 128
    const-string v0, "127.0.0.1"

    return-object v0

    :cond_7
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->address()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static describe(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 187
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 188
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_d

    goto :goto_e

    :cond_d
    return-object v0

    .line 189
    :cond_e
    :goto_e
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static declared-synchronized disable(Landroid/content/Context;)V
    .registers 3

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    .line 66
    :try_start_3
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    if-eqz p0, :cond_c

    const/4 v1, 0x0

    .line 68
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/LinkStore;->setEnabled(Landroid/content/Context;Z)V
    :try_end_c
    .catchall {:try_start_3 .. :try_end_c} :catchall_e

    .line 70
    :cond_c
    monitor-exit v0

    return-void

    :catchall_e
    move-exception p0

    :try_start_f
    monitor-exit v0
    :try_end_10
    .catchall {:try_start_f .. :try_end_10} :catchall_e

    throw p0
.end method

.method public static declared-synchronized enable(Landroid/content/Context;)Z
    .registers 3

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    .line 59
    :try_start_3
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1
    :try_end_7
    .catchall {:try_start_3 .. :try_end_7} :catchall_12

    if-eqz v1, :cond_c

    .line 60
    monitor-exit v0

    const/4 p0, 0x1

    return p0

    .line 62
    :cond_c
    :try_start_c
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z

    move-result p0
    :try_end_10
    .catchall {:try_start_c .. :try_end_10} :catchall_12

    monitor-exit v0

    return p0

    :catchall_12
    move-exception p0

    :try_start_13
    monitor-exit v0
    :try_end_14
    .catchall {:try_start_13 .. :try_end_14} :catchall_12

    throw p0
.end method

.method public static declared-synchronized newPort(Landroid/content/Context;)Z
    .registers 5

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    .line 79
    :try_start_3
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_16

    if-eqz p0, :cond_14

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->enabled(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_14

    goto :goto_16

    :cond_14
    const/4 v1, 0x0

    goto :goto_17

    :cond_16
    :goto_16
    const/4 v1, 0x1

    .line 80
    :goto_17
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    if-eqz p0, :cond_1f

    .line 82
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->clearPort(Landroid/content/Context;)V

    :cond_1f
    if-eqz v1, :cond_28

    .line 84
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z

    move-result p0
    :try_end_25
    .catchall {:try_start_3 .. :try_end_25} :catchall_2a

    if-eqz p0, :cond_28

    const/4 v2, 0x1

    :cond_28
    monitor-exit v0

    return v2

    :catchall_2a
    move-exception p0

    :try_start_2b
    monitor-exit v0
    :try_end_2c
    .catchall {:try_start_2b .. :try_end_2c} :catchall_2a

    throw p0
.end method

.method public static open(Landroid/content/Context;)V
    .registers 2

    if-nez p0, :cond_3

    return-void

    .line 32
    :cond_3
    new-instance v0, Lorg/vekendian/nexus/link/LinkDialog;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkDialog;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkDialog;->show()V

    return-void
.end method

.method public static declared-synchronized pickPort(Landroid/content/Context;)I
    .registers 5

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    const/4 v1, 0x0

    if-nez p0, :cond_8

    .line 107
    monitor-exit v0

    return v1

    .line 110
    :cond_8
    :try_start_8
    new-instance v2, Ljava/net/ServerSocket;

    invoke-direct {v2, v1}, Ljava/net/ServerSocket;-><init>(I)V

    .line 111
    invoke-virtual {v2}, Ljava/net/ServerSocket;->getLocalPort()I

    move-result v3

    .line 112
    invoke-virtual {v2}, Ljava/net/ServerSocket;->close()V

    .line 113
    invoke-static {p0, v3}, Lorg/vekendian/nexus/link/LinkStore;->setPort(Landroid/content/Context;I)V
    :try_end_17
    .catchall {:try_start_8 .. :try_end_17} :catchall_19

    .line 114
    monitor-exit v0

    return v3

    :catchall_19
    move-exception p0

    .line 116
    :try_start_1a
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;
    :try_end_20
    .catchall {:try_start_1a .. :try_end_20} :catchall_22

    .line 117
    monitor-exit v0

    return v1

    :catchall_22
    move-exception p0

    :try_start_23
    monitor-exit v0
    :try_end_24
    .catchall {:try_start_23 .. :try_end_24} :catchall_22

    throw p0
.end method

.method public static port()I
    .registers 1

    .line 137
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    return v0

    .line 138
    :cond_6
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v0

    return v0
.end method

.method public static problem()Ljava/lang/String;
    .registers 1

    .line 147
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return-object v0
.end method

.method public static rememberedPort(Landroid/content/Context;)I
    .registers 1

    .line 133
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->port(Landroid/content/Context;)I

    move-result p0

    return p0
.end method

.method public static declared-synchronized resume(Landroid/content/Context;)V
    .registers 3

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    if-nez p0, :cond_7

    .line 46
    monitor-exit v0

    return-void

    .line 48
    :cond_7
    :try_start_7
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-nez v1, :cond_e

    goto :goto_f

    :cond_e
    move-object p0, v1

    .line 52
    :goto_f
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->enabled(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    if-nez v1, :cond_1e

    .line 53
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z
    :try_end_1e
    .catchall {:try_start_7 .. :try_end_1e} :catchall_20

    .line 55
    :cond_1e
    monitor-exit v0

    return-void

    :catchall_20
    move-exception p0

    :try_start_21
    monitor-exit v0
    :try_end_22
    .catchall {:try_start_21 .. :try_end_22} :catchall_20

    throw p0
.end method

.method public static declared-synchronized rotateToken(Landroid/content/Context;)Ljava/lang/String;
    .registers 4

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    if-nez p0, :cond_9

    .line 94
    :try_start_5
    const-string p0, ""
    :try_end_7
    .catchall {:try_start_5 .. :try_end_7} :catchall_1b

    monitor-exit v0

    return-object p0

    .line 96
    :cond_9
    :try_start_9
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->rotate(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    .line 97
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v2

    if-eqz v2, :cond_19

    .line 98
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    .line 99
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z
    :try_end_19
    .catchall {:try_start_9 .. :try_end_19} :catchall_1b

    .line 101
    :cond_19
    monitor-exit v0

    return-object v1

    :catchall_1b
    move-exception p0

    :try_start_1c
    monitor-exit v0
    :try_end_1d
    .catchall {:try_start_1c .. :try_end_1d} :catchall_1b

    throw p0
.end method

.method public static running()Z
    .registers 1

    .line 122
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-eqz v0, :cond_c

    .line 123
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->running()Z

    move-result v0

    if-eqz v0, :cond_c

    const/4 v0, 0x1

    return v0

    :cond_c
    const/4 v0, 0x0

    return v0
.end method

.method private static start(Landroid/content/Context;)Z
    .registers 6

    const/4 v0, 0x0

    .line 151
    sput-object v0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    const/4 v1, 0x0

    if-nez p0, :cond_b

    .line 153
    const-string p0, "no context"

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return v1

    .line 156
    :cond_b
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->port(Landroid/content/Context;)I

    move-result v2

    .line 158
    :try_start_f
    new-instance v3, Lorg/vekendian/nexus/link/LinkServer;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Lorg/vekendian/nexus/link/LinkServer;-><init>(Ljava/lang/String;)V

    .line 159
    invoke-virtual {v3, v2}, Lorg/vekendian/nexus/link/LinkServer;->start(I)V

    .line 160
    sput-object v3, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v2, :cond_26

    .line 162
    invoke-virtual {v3}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v2

    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/LinkStore;->setPort(Landroid/content/Context;I)V

    :cond_26
    const/4 v2, 0x1

    .line 164
    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/LinkStore;->setEnabled(Landroid/content/Context;Z)V
    :try_end_2a
    .catchall {:try_start_f .. :try_end_2a} :catchall_2b

    return v2

    :catchall_2b
    move-exception p0

    .line 167
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    .line 168
    sput-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    return v1
.end method

.method private static stop()V
    .registers 2

    .line 178
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    const/4 v1, 0x0

    .line 179
    sput-object v1, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-eqz v0, :cond_a

    .line 181
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->stop()V

    :cond_a
    return-void
.end method

.method public static token(Landroid/content/Context;)Ljava/lang/String;
    .registers 1

    if-nez p0, :cond_5

    .line 142
    const-string p0, ""

    return-object p0

    :cond_5
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

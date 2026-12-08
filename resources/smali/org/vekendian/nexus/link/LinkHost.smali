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

.method public static address()Ljava/lang/String;
    .registers 1

    .line 85
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v0, :cond_7

    const-string v0, "127.0.0.1"

    goto :goto_b

    .line 86
    :cond_7
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->address()Ljava/lang/String;

    move-result-object v0

    :goto_b
    return-object v0
.end method

.method private static describe(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 158
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 159
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_14

    .line 160
    :cond_c
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    :cond_14
    return-object v0
.end method

.method public static declared-synchronized disable(Landroid/content/Context;)V
    .registers 3

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    .line 58
    :try_start_3
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    if-eqz p0, :cond_c

    const/4 v1, 0x0

    .line 60
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/LinkStore;->setEnabled(Landroid/content/Context;Z)V
    :try_end_c
    .catchall {:try_start_3 .. :try_end_c} :catchall_e

    .line 62
    :cond_c
    monitor-exit v0

    return-void

    :catchall_e
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static declared-synchronized enable(Landroid/content/Context;)Z
    .registers 3

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    .line 51
    :try_start_3
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1
    :try_end_7
    .catchall {:try_start_3 .. :try_end_7} :catchall_12

    if-eqz v1, :cond_c

    const/4 p0, 0x1

    .line 52
    monitor-exit v0

    return p0

    .line 54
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

    monitor-exit v0

    throw p0
.end method

.method private static luaHelp(Landroid/content/Context;)Ljava/lang/String;
    .registers 6

    const/4 v0, 0x0

    .line 115
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v2, "nexus_str_lua_help"

    const-string v3, "string"

    .line 116
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    .line 115
    invoke-virtual {v1, v2, v3, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_14

    goto :goto_18

    .line 117
    :cond_14
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0
    :try_end_18
    .catchall {:try_start_1 .. :try_end_18} :catchall_18

    :catchall_18
    :goto_18
    return-object v0
.end method

.method public static declared-synchronized newPort(Landroid/content/Context;)Z
    .registers 5

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    .line 71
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

    .line 72
    :goto_17
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    if-eqz p0, :cond_1f

    .line 74
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->clearPort(Landroid/content/Context;)V

    :cond_1f
    if-eqz v1, :cond_28

    .line 76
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

    monitor-exit v0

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

.method public static port()I
    .registers 1

    .line 95
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_a

    .line 96
    :cond_6
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v0

    :goto_a
    return v0
.end method

.method public static problem()Ljava/lang/String;
    .registers 1

    .line 105
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return-object v0
.end method

.method static rememberedPort(Landroid/content/Context;)I
    .registers 1

    .line 91
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->port(Landroid/content/Context;)I

    move-result p0

    return p0
.end method

.method public static declared-synchronized resume(Landroid/content/Context;)V
    .registers 3

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    if-nez p0, :cond_7

    .line 38
    monitor-exit v0

    return-void

    .line 40
    :cond_7
    :try_start_7
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-nez v1, :cond_e

    goto :goto_f

    :cond_e
    move-object p0, v1

    .line 44
    :goto_f
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->enabled(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    if-nez v1, :cond_1e

    .line 45
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z
    :try_end_1e
    .catchall {:try_start_7 .. :try_end_1e} :catchall_20

    .line 47
    :cond_1e
    monitor-exit v0

    return-void

    :catchall_20
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static running()Z
    .registers 1

    .line 80
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-eqz v0, :cond_c

    .line 81
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->running()Z

    move-result v0

    if-eqz v0, :cond_c

    const/4 v0, 0x1

    goto :goto_d

    :cond_c
    const/4 v0, 0x0

    :goto_d
    return v0
.end method

.method private static start(Landroid/content/Context;)Z
    .registers 7

    const/4 v0, 0x0

    .line 124
    sput-object v0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    const/4 v1, 0x0

    if-nez p0, :cond_b

    const-string p0, "no context"

    .line 126
    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return v1

    .line 129
    :cond_b
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->port(Landroid/content/Context;)I

    move-result v2

    .line 131
    :try_start_f
    new-instance v3, Lorg/vekendian/nexus/link/LinkServer;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    .line 132
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->luaHelp(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v4, v5}, Lorg/vekendian/nexus/link/LinkServer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    invoke-virtual {v3, v2}, Lorg/vekendian/nexus/link/LinkServer;->start(I)V

    .line 134
    sput-object v3, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v2, :cond_2a

    .line 136
    invoke-virtual {v3}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v2

    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/LinkStore;->setPort(Landroid/content/Context;I)V

    :cond_2a
    const/4 v2, 0x1

    .line 138
    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/LinkStore;->setEnabled(Landroid/content/Context;Z)V
    :try_end_2e
    .catchall {:try_start_f .. :try_end_2e} :catchall_2f

    return v2

    :catchall_2f
    move-exception v2

    .line 141
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkHost;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v2

    sput-object v2, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    .line 142
    sput-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    .line 143
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/LinkStore;->setEnabled(Landroid/content/Context;Z)V

    return v1
.end method

.method private static stop()V
    .registers 2

    .line 149
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    const/4 v1, 0x0

    .line 150
    sput-object v1, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-eqz v0, :cond_a

    .line 152
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->stop()V

    :cond_a
    return-void
.end method

.method public static token(Landroid/content/Context;)Ljava/lang/String;
    .registers 1

    if-nez p0, :cond_5

    const-string p0, ""

    goto :goto_9

    .line 100
    :cond_5
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    :goto_9
    return-object p0
.end method

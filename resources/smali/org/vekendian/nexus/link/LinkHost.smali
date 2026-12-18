.class public final Lorg/vekendian/nexus/link/LinkHost;
.super Ljava/lang/Object;
.source "LinkHost.java"


# static fields
.field private static problem:Ljava/lang/String;

.field private static server:Lorg/vekendian/nexus/link/LinkServer;


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 28
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static activity(Landroid/content/Context;)V
    .registers 2

    if-nez p0, :cond_3

    return-void

    .line 44
    :cond_3
    new-instance v0, Lorg/vekendian/nexus/link/LinkActivityDialog;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkActivityDialog;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkActivityDialog;->show()V

    return-void
.end method

.method public static address()Ljava/lang/String;
    .registers 1

    .line 226
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v0, :cond_7

    const-string v0, "127.0.0.1"

    goto :goto_b

    .line 227
    :cond_7
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->address()Ljava/lang/String;

    move-result-object v0

    :goto_b
    return-object v0
.end method

.method private static describe(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 304
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 305
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_14

    .line 306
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

    .line 70
    :try_start_3
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    if-eqz p0, :cond_c

    const/4 v1, 0x0

    .line 72
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/LinkStore;->setEnabled(Landroid/content/Context;Z)V
    :try_end_c
    .catchall {:try_start_3 .. :try_end_c} :catchall_e

    .line 74
    :cond_c
    monitor-exit v0

    return-void

    :catchall_e
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static displayAddress(Landroid/content/Context;)Ljava/lang/String;
    .registers 2

    .line 191
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 192
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->address()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_b
    if-eqz p0, :cond_1e

    .line 194
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->wireless(Landroid/content/Context;)Z

    move-result p0

    if-eqz p0, :cond_1e

    .line 195
    invoke-static {}, Lorg/vekendian/nexus/link/LinkLan;->pick()Ljava/net/InetAddress;

    move-result-object p0

    if-eqz p0, :cond_1e

    .line 197
    invoke-virtual {p0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1e
    const-string p0, "127.0.0.1"

    return-object p0
.end method

.method public static declared-synchronized enable(Landroid/content/Context;)Z
    .registers 3

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    .line 63
    :try_start_3
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1
    :try_end_7
    .catchall {:try_start_3 .. :try_end_7} :catchall_12

    if-eqz v1, :cond_c

    const/4 p0, 0x1

    .line 64
    monitor-exit v0

    return p0

    .line 66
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

.method public static fingerprint(Landroid/content/Context;)Ljava/lang/String;
    .registers 7

    .line 162
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    const-string v1, ""

    if-eqz v0, :cond_15

    .line 163
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->wireless()Z

    move-result v2

    if-eqz v2, :cond_15

    .line 164
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->fingerprint()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_13

    goto :goto_14

    :cond_13
    move-object v1, p0

    :goto_14
    return-object v1

    :cond_15
    if-eqz p0, :cond_4e

    .line 167
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->wireless(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1e

    goto :goto_4e

    .line 170
    :cond_1e
    invoke-static {}, Lorg/vekendian/nexus/link/LinkLan;->pick()Ljava/net/InetAddress;

    move-result-object v0

    if-nez v0, :cond_25

    return-object v1

    .line 175
    :cond_25
    :try_start_25
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v2

    .line 176
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->tlsPassword(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    move-result-object v3

    .line 177
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v4

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->tlsSanIp(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    .line 175
    invoke-static {v2, v3, v4, v5}, Lorg/vekendian/nexus/link/LinkTls;->loadOrCreate(Ljava/io/File;[CLjava/lang/String;Ljava/lang/String;)Lorg/vekendian/nexus/link/LinkTls$Loaded;

    move-result-object v2

    .line 178
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lorg/vekendian/nexus/link/LinkStore;->setTlsSanIp(Landroid/content/Context;Ljava/lang/String;)V

    .line 179
    iget-object p0, v2, Lorg/vekendian/nexus/link/LinkTls$Loaded;->fingerprint:Ljava/lang/String;
    :try_end_46
    .catchall {:try_start_25 .. :try_end_46} :catchall_47

    return-object p0

    :catchall_47
    move-exception p0

    .line 181
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    :cond_4e
    :goto_4e
    return-object v1
.end method

.method public static declared-synchronized newPort(Landroid/content/Context;)Z
    .registers 5

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    .line 83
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

    .line 84
    :goto_17
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    if-eqz p0, :cond_1f

    .line 86
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->clearPort(Landroid/content/Context;)V

    :cond_1f
    if-eqz v1, :cond_28

    .line 88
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

    .line 36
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

    .line 206
    monitor-exit v0

    return v1

    .line 209
    :cond_8
    :try_start_8
    new-instance v2, Ljava/net/ServerSocket;

    invoke-direct {v2, v1}, Ljava/net/ServerSocket;-><init>(I)V

    .line 210
    invoke-virtual {v2}, Ljava/net/ServerSocket;->getLocalPort()I

    move-result v3

    .line 211
    invoke-virtual {v2}, Ljava/net/ServerSocket;->close()V

    .line 212
    invoke-static {p0, v3}, Lorg/vekendian/nexus/link/LinkStore;->setPort(Landroid/content/Context;I)V
    :try_end_17
    .catchall {:try_start_8 .. :try_end_17} :catchall_19

    .line 213
    monitor-exit v0

    return v3

    :catchall_19
    move-exception p0

    .line 215
    :try_start_1a
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;
    :try_end_20
    .catchall {:try_start_1a .. :try_end_20} :catchall_22

    .line 216
    monitor-exit v0

    return v1

    :catchall_22
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static port()I
    .registers 1

    .line 236
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_a

    .line 237
    :cond_6
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v0

    :goto_a
    return v0
.end method

.method public static problem()Ljava/lang/String;
    .registers 1

    .line 246
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return-object v0
.end method

.method public static rememberedPort(Landroid/content/Context;)I
    .registers 1

    .line 232
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->port(Landroid/content/Context;)I

    move-result p0

    return p0
.end method

.method public static declared-synchronized resume(Landroid/content/Context;)V
    .registers 3

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    if-nez p0, :cond_7

    .line 50
    monitor-exit v0

    return-void

    .line 52
    :cond_7
    :try_start_7
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-nez v1, :cond_e

    goto :goto_f

    :cond_e
    move-object p0, v1

    .line 56
    :goto_f
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->enabled(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_1e

    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v1

    if-nez v1, :cond_1e

    .line 57
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z
    :try_end_1e
    .catchall {:try_start_7 .. :try_end_1e} :catchall_20

    .line 59
    :cond_1e
    monitor-exit v0

    return-void

    :catchall_20
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static declared-synchronized rotateToken(Landroid/content/Context;)Ljava/lang/String;
    .registers 4

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    if-nez p0, :cond_9

    :try_start_5
    const-string p0, ""
    :try_end_7
    .catchall {:try_start_5 .. :try_end_7} :catchall_1b

    .line 98
    monitor-exit v0

    return-object p0

    .line 100
    :cond_9
    :try_start_9
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->rotate(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    .line 101
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v2

    if-eqz v2, :cond_19

    .line 102
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    .line 103
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z
    :try_end_19
    .catchall {:try_start_9 .. :try_end_19} :catchall_1b

    .line 105
    :cond_19
    monitor-exit v0

    return-object v1

    :catchall_1b
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static running()Z
    .registers 1

    .line 221
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-eqz v0, :cond_c

    .line 222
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

.method public static servingWireless()Z
    .registers 1

    .line 115
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-eqz v0, :cond_c

    .line 116
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->wireless()Z

    move-result v0

    if-eqz v0, :cond_c

    const/4 v0, 0x1

    goto :goto_d

    :cond_c
    const/4 v0, 0x0

    :goto_d
    return v0
.end method

.method public static declared-synchronized setWireless(Landroid/content/Context;Z)Z
    .registers 6

    const-class v0, Lorg/vekendian/nexus/link/LinkHost;

    monitor-enter v0

    const/4 v1, 0x0

    .line 127
    :try_start_4
    sput-object v1, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    const/4 v1, 0x0

    if-nez p0, :cond_f

    const-string p0, "no context"

    .line 129
    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;
    :try_end_d
    .catchall {:try_start_4 .. :try_end_d} :catchall_52

    .line 130
    monitor-exit v0

    return v1

    .line 132
    :cond_f
    :try_start_f
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->wireless(Landroid/content/Context;)Z

    move-result v2

    const/4 v3, 0x1

    if-ne v2, p1, :cond_24

    .line 133
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v2

    if-eqz v2, :cond_22

    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->servingWireless()Z

    move-result v2
    :try_end_20
    .catchall {:try_start_f .. :try_end_20} :catchall_52

    if-ne v2, p1, :cond_24

    .line 134
    :cond_22
    monitor-exit v0

    return v3

    :cond_24
    if-eqz p1, :cond_32

    .line 136
    :try_start_26
    invoke-static {}, Lorg/vekendian/nexus/link/LinkLan;->pick()Ljava/net/InetAddress;

    move-result-object v2

    if-nez v2, :cond_32

    const-string p0, "No Wi-Fi address was found. Join a Wi-Fi network first; wireless mode will not fall back to loopback or plain HTTP."

    .line 137
    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;
    :try_end_30
    .catchall {:try_start_26 .. :try_end_30} :catchall_52

    .line 139
    monitor-exit v0

    return v1

    .line 141
    :cond_32
    :try_start_32
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/LinkStore;->setWireless(Landroid/content/Context;Z)V

    .line 142
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v2
    :try_end_39
    .catchall {:try_start_32 .. :try_end_39} :catchall_52

    if-nez v2, :cond_3d

    .line 143
    monitor-exit v0

    return v3

    .line 145
    :cond_3d
    :try_start_3d
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    .line 146
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z

    move-result v2
    :try_end_44
    .catchall {:try_start_3d .. :try_end_44} :catchall_52

    if-eqz v2, :cond_48

    .line 147
    monitor-exit v0

    return v3

    :cond_48
    if-eqz p1, :cond_50

    .line 150
    :try_start_4a
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/LinkStore;->setWireless(Landroid/content/Context;Z)V

    .line 151
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z
    :try_end_50
    .catchall {:try_start_4a .. :try_end_50} :catchall_52

    .line 153
    :cond_50
    monitor-exit v0

    return v1

    :catchall_52
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method private static start(Landroid/content/Context;)Z
    .registers 10

    const/4 v0, 0x0

    .line 250
    sput-object v0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    const/4 v1, 0x0

    if-nez p0, :cond_b

    const-string p0, "no context"

    .line 252
    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return v1

    .line 255
    :cond_b
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->port(Landroid/content/Context;)I

    move-result v2

    .line 257
    :try_start_f
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->wireless(Landroid/content/Context;)Z

    move-result v3

    if-eqz v3, :cond_40

    .line 261
    invoke-static {}, Lorg/vekendian/nexus/link/LinkLan;->pick()Ljava/net/InetAddress;

    move-result-object v4

    if-nez v4, :cond_20

    const-string p0, "Wireless is on but no Wi-Fi address was found. Join a Wi-Fi network, then turn the link on again."

    .line 263
    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return v1

    .line 267
    :cond_20
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v5

    .line 268
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->tlsPassword(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->toCharArray()[C

    move-result-object v6

    .line 269
    invoke-virtual {v4}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v7

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->tlsSanIp(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v8

    .line 267
    invoke-static {v5, v6, v7, v8}, Lorg/vekendian/nexus/link/LinkTls;->loadOrCreate(Ljava/io/File;[CLjava/lang/String;Ljava/lang/String;)Lorg/vekendian/nexus/link/LinkTls$Loaded;

    move-result-object v5

    .line 270
    invoke-virtual {v4}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v6

    invoke-static {p0, v6}, Lorg/vekendian/nexus/link/LinkStore;->setTlsSanIp(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_42

    :cond_40
    move-object v4, v0

    move-object v5, v4

    :goto_42
    if-eqz v3, :cond_52

    .line 273
    new-instance v3, Lorg/vekendian/nexus/link/LinkServer;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, v5, Lorg/vekendian/nexus/link/LinkTls$Loaded;->factory:Ljavax/net/ssl/SSLServerSocketFactory;

    iget-object v5, v5, Lorg/vekendian/nexus/link/LinkTls$Loaded;->fingerprint:Ljava/lang/String;

    invoke-direct {v3, v6, v4, v7, v5}, Lorg/vekendian/nexus/link/LinkServer;-><init>(Ljava/lang/String;Ljava/net/InetAddress;Ljavax/net/ssl/SSLServerSocketFactory;Ljava/lang/String;)V

    goto :goto_5b

    .line 275
    :cond_52
    new-instance v3, Lorg/vekendian/nexus/link/LinkServer;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Lorg/vekendian/nexus/link/LinkServer;-><init>(Ljava/lang/String;)V

    .line 276
    :goto_5b
    invoke-virtual {v3, v2}, Lorg/vekendian/nexus/link/LinkServer;->start(I)V

    .line 277
    sput-object v3, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v2, :cond_69

    .line 279
    invoke-virtual {v3}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v2

    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/LinkStore;->setPort(Landroid/content/Context;I)V

    :cond_69
    const/4 v2, 0x1

    .line 281
    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/LinkStore;->setEnabled(Landroid/content/Context;Z)V
    :try_end_6d
    .catchall {:try_start_f .. :try_end_6d} :catchall_6e

    return v2

    :catchall_6e
    move-exception p0

    .line 284
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    .line 285
    sput-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    return v1
.end method

.method private static stop()V
    .registers 2

    .line 295
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    const/4 v1, 0x0

    .line 296
    sput-object v1, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-eqz v0, :cond_a

    .line 298
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->stop()V

    :cond_a
    return-void
.end method

.method public static token(Landroid/content/Context;)Ljava/lang/String;
    .registers 1

    if-nez p0, :cond_5

    const-string p0, ""

    goto :goto_9

    .line 241
    :cond_5
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    :goto_9
    return-object p0
.end method

.method public static wireless(Landroid/content/Context;)Z
    .registers 1

    if-eqz p0, :cond_a

    .line 110
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->wireless(Landroid/content/Context;)Z

    move-result p0

    if-eqz p0, :cond_a

    const/4 p0, 0x1

    goto :goto_b

    :cond_a
    const/4 p0, 0x0

    :goto_b
    return p0
.end method

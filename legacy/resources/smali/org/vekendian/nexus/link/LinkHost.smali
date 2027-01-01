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

    .line 227
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v0, :cond_7

    const-string v0, "127.0.0.1"

    goto :goto_b

    .line 228
    :cond_7
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->address()Ljava/lang/String;

    move-result-object v0

    :goto_b
    return-object v0
.end method

.method private static describe(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 306
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 307
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_14

    .line 308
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

    .line 192
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 193
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->address()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_b
    if-eqz p0, :cond_1e

    .line 195
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->wireless(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1e

    .line 196
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkLan;->pick(Landroid/content/Context;)Ljava/net/InetAddress;

    move-result-object p0

    if-eqz p0, :cond_1e

    .line 198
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

    .line 163
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    const-string v1, ""

    if-eqz v0, :cond_15

    .line 164
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->wireless()Z

    move-result v2

    if-eqz v2, :cond_15

    .line 165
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

    .line 168
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->wireless(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1e

    goto :goto_4e

    .line 171
    :cond_1e
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkLan;->pick(Landroid/content/Context;)Ljava/net/InetAddress;

    move-result-object v0

    if-nez v0, :cond_25

    return-object v1

    .line 176
    :cond_25
    :try_start_25
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v2

    .line 177
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->tlsPassword(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    move-result-object v3

    .line 178
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v4

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->tlsSanIp(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    .line 176
    invoke-static {v2, v3, v4, v5}, Lorg/vekendian/nexus/link/LinkTls;->loadOrCreate(Ljava/io/File;[CLjava/lang/String;Ljava/lang/String;)Lorg/vekendian/nexus/link/LinkTls$Loaded;

    move-result-object v2

    .line 179
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lorg/vekendian/nexus/link/LinkStore;->setTlsSanIp(Landroid/content/Context;Ljava/lang/String;)V

    .line 180
    iget-object p0, v2, Lorg/vekendian/nexus/link/LinkTls$Loaded;->fingerprint:Ljava/lang/String;
    :try_end_46
    .catchall {:try_start_25 .. :try_end_46} :catchall_47

    return-object p0

    :catchall_47
    move-exception p0

    .line 182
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

    .line 207
    monitor-exit v0

    return v1

    .line 210
    :cond_8
    :try_start_8
    new-instance v2, Ljava/net/ServerSocket;

    invoke-direct {v2, v1}, Ljava/net/ServerSocket;-><init>(I)V

    .line 211
    invoke-virtual {v2}, Ljava/net/ServerSocket;->getLocalPort()I

    move-result v3

    .line 212
    invoke-virtual {v2}, Ljava/net/ServerSocket;->close()V

    .line 213
    invoke-static {p0, v3}, Lorg/vekendian/nexus/link/LinkStore;->setPort(Landroid/content/Context;I)V
    :try_end_17
    .catchall {:try_start_8 .. :try_end_17} :catchall_19

    .line 214
    monitor-exit v0

    return v3

    :catchall_19
    move-exception p0

    .line 216
    :try_start_1a
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;
    :try_end_20
    .catchall {:try_start_1a .. :try_end_20} :catchall_22

    .line 217
    monitor-exit v0

    return v1

    :catchall_22
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static port()I
    .registers 1

    .line 237
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_a

    .line 238
    :cond_6
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v0

    :goto_a
    return v0
.end method

.method public static problem()Ljava/lang/String;
    .registers 1

    .line 247
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return-object v0
.end method

.method public static rememberedPort(Landroid/content/Context;)I
    .registers 1

    .line 233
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

    .line 222
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-eqz v0, :cond_c

    .line 223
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
    .catchall {:try_start_4 .. :try_end_d} :catchall_6a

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
    .catchall {:try_start_f .. :try_end_20} :catchall_6a

    if-ne v2, p1, :cond_24

    .line 134
    :cond_22
    monitor-exit v0

    return v3

    :cond_24
    if-eqz p1, :cond_4a

    .line 136
    :try_start_26
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkLan;->pick(Landroid/content/Context;)Ljava/net/InetAddress;

    move-result-object v2

    if-nez v2, :cond_4a

    .line 137
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string p1, "No Wi-Fi address was found. Join a Wi-Fi network first; wireless mode will not fall back to loopback or plain HTTP. ("

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    invoke-static {}, Lorg/vekendian/nexus/link/LinkLan;->lastNote()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ")"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;
    :try_end_48
    .catchall {:try_start_26 .. :try_end_48} :catchall_6a

    .line 140
    monitor-exit v0

    return v1

    .line 142
    :cond_4a
    :try_start_4a
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/LinkStore;->setWireless(Landroid/content/Context;Z)V

    .line 143
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result v2
    :try_end_51
    .catchall {:try_start_4a .. :try_end_51} :catchall_6a

    if-nez v2, :cond_55

    .line 144
    monitor-exit v0

    return v3

    .line 146
    :cond_55
    :try_start_55
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->stop()V

    .line 147
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z

    move-result v2
    :try_end_5c
    .catchall {:try_start_55 .. :try_end_5c} :catchall_6a

    if-eqz v2, :cond_60

    .line 148
    monitor-exit v0

    return v3

    :cond_60
    if-eqz p1, :cond_68

    .line 151
    :try_start_62
    invoke-static {p0, v1}, Lorg/vekendian/nexus/link/LinkStore;->setWireless(Landroid/content/Context;Z)V

    .line 152
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->start(Landroid/content/Context;)Z
    :try_end_68
    .catchall {:try_start_62 .. :try_end_68} :catchall_6a

    .line 154
    :cond_68
    monitor-exit v0

    return v1

    :catchall_6a
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method private static start(Landroid/content/Context;)Z
    .registers 10

    const/4 v0, 0x0

    .line 251
    sput-object v0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    const/4 v1, 0x0

    if-nez p0, :cond_b

    const-string p0, "no context"

    .line 253
    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return v1

    .line 256
    :cond_b
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->port(Landroid/content/Context;)I

    move-result v2

    .line 258
    :try_start_f
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->wireless(Landroid/content/Context;)Z

    move-result v3

    if-eqz v3, :cond_58

    .line 262
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkLan;->pick(Landroid/content/Context;)Ljava/net/InetAddress;

    move-result-object v4

    if-nez v4, :cond_38

    .line 264
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Wireless is on but no Wi-Fi address was found. Join a Wi-Fi network, then turn the link on again. ("

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 266
    invoke-static {}, Lorg/vekendian/nexus/link/LinkLan;->lastNote()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ")"

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    return v1

    .line 269
    :cond_38
    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v5

    .line 270
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->tlsPassword(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->toCharArray()[C

    move-result-object v6

    .line 271
    invoke-virtual {v4}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v7

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->tlsSanIp(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v8

    .line 269
    invoke-static {v5, v6, v7, v8}, Lorg/vekendian/nexus/link/LinkTls;->loadOrCreate(Ljava/io/File;[CLjava/lang/String;Ljava/lang/String;)Lorg/vekendian/nexus/link/LinkTls$Loaded;

    move-result-object v5

    .line 272
    invoke-virtual {v4}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v6

    invoke-static {p0, v6}, Lorg/vekendian/nexus/link/LinkStore;->setTlsSanIp(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_5a

    :cond_58
    move-object v4, v0

    move-object v5, v4

    :goto_5a
    if-eqz v3, :cond_6a

    .line 275
    new-instance v3, Lorg/vekendian/nexus/link/LinkServer;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    iget-object v7, v5, Lorg/vekendian/nexus/link/LinkTls$Loaded;->factory:Ljavax/net/ssl/SSLServerSocketFactory;

    iget-object v5, v5, Lorg/vekendian/nexus/link/LinkTls$Loaded;->fingerprint:Ljava/lang/String;

    invoke-direct {v3, v6, v4, v7, v5}, Lorg/vekendian/nexus/link/LinkServer;-><init>(Ljava/lang/String;Ljava/net/InetAddress;Ljavax/net/ssl/SSLServerSocketFactory;Ljava/lang/String;)V

    goto :goto_73

    .line 277
    :cond_6a
    new-instance v3, Lorg/vekendian/nexus/link/LinkServer;

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkStore;->token(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Lorg/vekendian/nexus/link/LinkServer;-><init>(Ljava/lang/String;)V

    .line 278
    :goto_73
    invoke-virtual {v3, v2}, Lorg/vekendian/nexus/link/LinkServer;->start(I)V

    .line 279
    sput-object v3, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-nez v2, :cond_81

    .line 281
    invoke-virtual {v3}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result v2

    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/LinkStore;->setPort(Landroid/content/Context;I)V

    :cond_81
    const/4 v2, 0x1

    .line 283
    invoke-static {p0, v2}, Lorg/vekendian/nexus/link/LinkStore;->setEnabled(Landroid/content/Context;Z)V
    :try_end_85
    .catchall {:try_start_f .. :try_end_85} :catchall_86

    return v2

    :catchall_86
    move-exception p0

    .line 286
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkHost;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkHost;->problem:Ljava/lang/String;

    .line 287
    sput-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    return v1
.end method

.method private static stop()V
    .registers 2

    .line 297
    sget-object v0, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    const/4 v1, 0x0

    .line 298
    sput-object v1, Lorg/vekendian/nexus/link/LinkHost;->server:Lorg/vekendian/nexus/link/LinkServer;

    if-eqz v0, :cond_a

    .line 300
    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkServer;->stop()V

    :cond_a
    return-void
.end method

.method public static token(Landroid/content/Context;)Ljava/lang/String;
    .registers 1

    if-nez p0, :cond_5

    const-string p0, ""

    goto :goto_9

    .line 242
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

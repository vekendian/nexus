.class final Lorg/vekendian/nexus/link/LinkLan;
.super Ljava/lang/Object;
.source "LinkLan.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/link/LinkLan$Candidate;
    }
.end annotation


# static fields
.field private static volatile lastNote:Ljava/lang/String; = ""


# direct methods
.method static constructor <clinit>()V
    .registers 0

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 53
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static collectByName(Ljava/util/List;)I
    .registers 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/link/LinkLan$Candidate;",
            ">;)I"
        }
    .end annotation

    const-string v0, "wlan0"

    const-string v1, "ap0"

    const-string v2, "eth0"

    const-string v3, "swlan0"

    const-string v4, "softap0"

    .line 166
    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_10
    const/4 v3, 0x5

    if-ge v1, v3, :cond_29

    .line 167
    aget-object v3, v0, v1

    .line 169
    :try_start_15
    invoke-static {v3}, Ljava/net/NetworkInterface;->getByName(Ljava/lang/String;)Ljava/net/NetworkInterface;

    move-result-object v3

    if-eqz v3, :cond_26

    .line 170
    invoke-static {v3}, Lorg/vekendian/nexus/link/LinkLan;->isLoopback(Ljava/net/NetworkInterface;)Z

    move-result v4

    if-nez v4, :cond_26

    .line 171
    invoke-static {v3, p0}, Lorg/vekendian/nexus/link/LinkLan;->collectFromInterface(Ljava/net/NetworkInterface;Ljava/util/List;)I

    move-result v3
    :try_end_25
    .catchall {:try_start_15 .. :try_end_25} :catchall_26

    add-int/2addr v2, v3

    :catchall_26
    :cond_26
    add-int/lit8 v1, v1, 0x1

    goto :goto_10

    :cond_29
    return v2
.end method

.method private static collectFromConnectivityManager(Landroid/content/Context;Ljava/util/List;)I
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/link/LinkLan$Candidate;",
            ">;)I"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p0, :cond_4

    return v0

    :cond_4
    :try_start_4
    const-string v1, "connectivity"

    .line 107
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/ConnectivityManager;

    if-nez p0, :cond_f

    return v0

    .line 112
    :cond_f
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getAllNetworks()[Landroid/net/Network;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_16
    if-ge v3, v2, :cond_5d

    aget-object v5, v1, v3

    .line 113
    invoke-virtual {p0, v5}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v6

    if-eqz v6, :cond_5a

    const/4 v7, 0x1

    .line 115
    invoke-virtual {v6, v7}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v6

    if-nez v6, :cond_28

    goto :goto_5a

    .line 118
    :cond_28
    invoke-virtual {p0, v5}, Landroid/net/ConnectivityManager;->getLinkProperties(Landroid/net/Network;)Landroid/net/LinkProperties;

    move-result-object v5

    if-nez v5, :cond_2f

    goto :goto_5a

    .line 122
    :cond_2f
    invoke-virtual {v5}, Landroid/net/LinkProperties;->getLinkAddresses()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_37
    :goto_37
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5a

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/net/LinkAddress;

    .line 123
    invoke-virtual {v6}, Landroid/net/LinkAddress;->getAddress()Ljava/net/InetAddress;

    move-result-object v6

    .line 124
    invoke-static {v6}, Lorg/vekendian/nexus/link/LinkLan;->isBindableLan(Ljava/net/InetAddress;)Z

    move-result v7

    if-eqz v7, :cond_37

    .line 127
    new-instance v7, Lorg/vekendian/nexus/link/LinkLan$Candidate;

    const-string v8, "wlan0"

    invoke-direct {v7, v8, v6}, Lorg/vekendian/nexus/link/LinkLan$Candidate;-><init>(Ljava/lang/String;Ljava/net/InetAddress;)V

    invoke-interface {p1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_57
    .catchall {:try_start_4 .. :try_end_57} :catchall_5e

    add-int/lit8 v4, v4, 0x1

    goto :goto_37

    :cond_5a
    :goto_5a
    add-int/lit8 v3, v3, 0x1

    goto :goto_16

    :cond_5d
    return v4

    :catchall_5e
    return v0
.end method

.method private static collectFromEnumeration(Ljava/util/List;)I
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/link/LinkLan$Candidate;",
            ">;)I"
        }
    .end annotation

    const/4 v0, 0x0

    .line 148
    :try_start_1
    invoke-static {}, Ljava/net/NetworkInterface;->getNetworkInterfaces()Ljava/util/Enumeration;

    move-result-object v1

    :goto_5
    if-eqz v1, :cond_20

    .line 149
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v2

    if-eqz v2, :cond_20

    .line 150
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/net/NetworkInterface;

    .line 151
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkLan;->isLoopback(Ljava/net/NetworkInterface;)Z

    move-result v3

    if-eqz v3, :cond_1a

    goto :goto_5

    .line 154
    :cond_1a
    invoke-static {v2, p0}, Lorg/vekendian/nexus/link/LinkLan;->collectFromInterface(Ljava/net/NetworkInterface;Ljava/util/List;)I

    move-result v2
    :try_end_1e
    .catchall {:try_start_1 .. :try_end_1e} :catchall_20

    add-int/2addr v0, v2

    goto :goto_5

    :catchall_20
    :cond_20
    return v0
.end method

.method private static collectFromInterface(Ljava/net/NetworkInterface;Ljava/util/List;)I
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/net/NetworkInterface;",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/link/LinkLan$Candidate;",
            ">;)I"
        }
    .end annotation

    const/4 v0, 0x0

    .line 184
    :try_start_1
    invoke-virtual {p0}, Ljava/net/NetworkInterface;->getInetAddresses()Ljava/util/Enumeration;

    move-result-object v1

    .line 185
    :cond_5
    :goto_5
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v2

    if-eqz v2, :cond_26

    .line 186
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/net/InetAddress;

    .line 187
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkLan;->isBindableLan(Ljava/net/InetAddress;)Z

    move-result v3

    if-eqz v3, :cond_5

    .line 188
    new-instance v3, Lorg/vekendian/nexus/link/LinkLan$Candidate;

    invoke-virtual {p0}, Ljava/net/NetworkInterface;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4, v2}, Lorg/vekendian/nexus/link/LinkLan$Candidate;-><init>(Ljava/lang/String;Ljava/net/InetAddress;)V

    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_23
    .catchall {:try_start_1 .. :try_end_23} :catchall_26

    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :catchall_26
    :cond_26
    return v0
.end method

.method private static isBindableLan(Ljava/net/InetAddress;)Z
    .registers 2

    .line 89
    instance-of v0, p0, Ljava/net/Inet4Address;

    if-eqz v0, :cond_18

    .line 90
    invoke-virtual {p0}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    move-result v0

    if-nez v0, :cond_18

    .line 91
    invoke-virtual {p0}, Ljava/net/InetAddress;->isAnyLocalAddress()Z

    move-result v0

    if-nez v0, :cond_18

    .line 92
    invoke-virtual {p0}, Ljava/net/InetAddress;->isSiteLocalAddress()Z

    move-result p0

    if-eqz p0, :cond_18

    const/4 p0, 0x1

    goto :goto_19

    :cond_18
    const/4 p0, 0x0

    :goto_19
    return p0
.end method

.method private static isLoopback(Ljava/net/NetworkInterface;)Z
    .registers 1

    .line 200
    :try_start_0
    invoke-virtual {p0}, Ljava/net/NetworkInterface;->isLoopback()Z

    move-result p0
    :try_end_4
    .catchall {:try_start_0 .. :try_end_4} :catchall_5

    return p0

    :catchall_5
    const/4 p0, 0x0

    return p0
.end method

.method static isPrivateOrLocal(Ljava/net/InetAddress;)Z
    .registers 5

    const/4 v0, 0x0

    if-nez p0, :cond_4

    return v0

    .line 254
    :cond_4
    invoke-virtual {p0}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_4d

    invoke-virtual {p0}, Ljava/net/InetAddress;->isAnyLocalAddress()Z

    move-result v1

    if-nez v1, :cond_4d

    .line 255
    invoke-virtual {p0}, Ljava/net/InetAddress;->isLinkLocalAddress()Z

    move-result v1

    if-nez v1, :cond_4d

    invoke-virtual {p0}, Ljava/net/InetAddress;->isSiteLocalAddress()Z

    move-result v1

    if-eqz v1, :cond_1e

    goto :goto_4d

    .line 258
    :cond_1e
    invoke-virtual {p0}, Ljava/net/InetAddress;->getAddress()[B

    move-result-object p0

    .line 259
    array-length v1, p0

    const/4 v3, 0x4

    if-ne v1, v3, :cond_3c

    .line 260
    aget-byte v1, p0, v0

    and-int/lit16 v1, v1, 0xff

    .line 261
    aget-byte p0, p0, v2

    and-int/lit16 p0, p0, 0xff

    const/16 v3, 0x64

    if-ne v1, v3, :cond_3b

    const/16 v1, 0x40

    if-lt p0, v1, :cond_3b

    const/16 v1, 0x7f

    if-gt p0, v1, :cond_3b

    const/4 v0, 0x1

    :cond_3b
    return v0

    .line 264
    :cond_3c
    array-length v1, p0

    const/16 v3, 0x10

    if-ne v1, v3, :cond_4c

    .line 265
    aget-byte p0, p0, v0

    and-int/lit16 p0, p0, 0xff

    and-int/lit16 p0, p0, 0xfe

    const/16 v1, 0xfc

    if-ne p0, v1, :cond_4c

    const/4 v0, 0x1

    :cond_4c
    return v0

    :cond_4d
    :goto_4d
    return v2
.end method

.method static lastNote()Ljava/lang/String;
    .registers 1

    .line 70
    sget-object v0, Lorg/vekendian/nexus/link/LinkLan;->lastNote:Ljava/lang/String;

    return-object v0
.end method

.method static pick(Landroid/content/Context;)Ljava/net/InetAddress;
    .registers 7

    .line 75
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 76
    invoke-static {p0, v0}, Lorg/vekendian/nexus/link/LinkLan;->collectFromConnectivityManager(Landroid/content/Context;Ljava/util/List;)I

    move-result p0

    .line 77
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkLan;->collectFromEnumeration(Ljava/util/List;)I

    move-result v1

    .line 78
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_18

    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkLan;->collectByName(Ljava/util/List;)I

    move-result v2

    goto :goto_19

    :cond_18
    const/4 v2, 0x0

    .line 79
    :goto_19
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkLan;->pickBest(Ljava/util/List;)Ljava/net/InetAddress;

    move-result-object v3

    .line 80
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "connectivity="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " enumeration="

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " byName="

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " candidates="

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p0

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-nez v3, :cond_4b

    const-string p0, ""

    goto :goto_60

    .line 84
    :cond_4b
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, " picked="

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_60
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/link/LinkLan;->lastNote:Ljava/lang/String;

    return-object v3
.end method

.method static pickBest(Ljava/util/List;)Ljava/net/InetAddress;
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/link/LinkLan$Candidate;",
            ">;)",
            "Ljava/net/InetAddress;"
        }
    .end annotation

    .line 210
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const v0, 0x7fffffff

    const/4 v1, 0x0

    move-object v3, v1

    const v2, 0x7fffffff

    :cond_c
    :goto_c
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_24

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lorg/vekendian/nexus/link/LinkLan$Candidate;

    .line 211
    iget-object v5, v4, Lorg/vekendian/nexus/link/LinkLan$Candidate;->name:Ljava/lang/String;

    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkLan;->rank(Ljava/lang/String;)I

    move-result v5

    if-ge v5, v2, :cond_c

    .line 214
    iget-object v3, v4, Lorg/vekendian/nexus/link/LinkLan$Candidate;->address:Ljava/net/InetAddress;

    move v2, v5

    goto :goto_c

    :cond_24
    if-ne v2, v0, :cond_27

    goto :goto_28

    :cond_27
    move-object v1, v3

    :goto_28
    return-object v1
.end method

.method static rank(Ljava/lang/String;)I
    .registers 3

    const/4 v0, 0x3

    if-nez p0, :cond_4

    return v0

    .line 225
    :cond_4
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "wlan"

    .line 226
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_14

    const/4 p0, 0x0

    return p0

    :cond_14
    const-string v1, "ap"

    .line 229
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1e

    const/4 p0, 0x1

    return p0

    :cond_1e
    const-string v1, "eth"

    .line 232
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_28

    const/4 p0, 0x2

    return p0

    :cond_28
    const-string v1, "tun"

    .line 235
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "tap"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "ipsec"

    .line 236
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "ppp"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "rmnet"

    .line 237
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "ccmni"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "pdp"

    .line 238
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "docker"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "veth"

    .line 239
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "br-"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_79

    goto :goto_7a

    :cond_79
    return v0

    :cond_7a
    :goto_7a
    const p0, 0x7fffffff

    return p0
.end method

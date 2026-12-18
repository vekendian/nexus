.class final Lorg/vekendian/nexus/link/LinkLan;
.super Ljava/lang/Object;
.source "LinkLan.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/link/LinkLan$Candidate;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 35
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static isPrivateOrLocal(Ljava/net/InetAddress;)Z
    .registers 5

    const/4 v0, 0x0

    if-nez p0, :cond_4

    return v0

    .line 131
    :cond_4
    invoke-virtual {p0}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_4d

    invoke-virtual {p0}, Ljava/net/InetAddress;->isAnyLocalAddress()Z

    move-result v1

    if-nez v1, :cond_4d

    .line 132
    invoke-virtual {p0}, Ljava/net/InetAddress;->isLinkLocalAddress()Z

    move-result v1

    if-nez v1, :cond_4d

    invoke-virtual {p0}, Ljava/net/InetAddress;->isSiteLocalAddress()Z

    move-result v1

    if-eqz v1, :cond_1e

    goto :goto_4d

    .line 135
    :cond_1e
    invoke-virtual {p0}, Ljava/net/InetAddress;->getAddress()[B

    move-result-object p0

    .line 136
    array-length v1, p0

    const/4 v3, 0x4

    if-ne v1, v3, :cond_3c

    .line 137
    aget-byte v1, p0, v0

    and-int/lit16 v1, v1, 0xff

    .line 138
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

    .line 141
    :cond_3c
    array-length v1, p0

    const/16 v3, 0x10

    if-ne v1, v3, :cond_4c

    .line 142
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

.method private static isUsable(Ljava/net/NetworkInterface;)Z
    .registers 3

    const/4 v0, 0x0

    .line 77
    :try_start_1
    invoke-virtual {p0}, Ljava/net/NetworkInterface;->isUp()Z

    move-result v1

    if-eqz v1, :cond_e

    invoke-virtual {p0}, Ljava/net/NetworkInterface;->isLoopback()Z

    move-result p0
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_b} :catch_e

    if-nez p0, :cond_e

    const/4 v0, 0x1

    :catch_e
    :cond_e
    return v0
.end method

.method static pick()Ljava/net/InetAddress;
    .registers 7

    .line 50
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 52
    :try_start_5
    invoke-static {}, Ljava/net/NetworkInterface;->getNetworkInterfaces()Ljava/util/Enumeration;

    move-result-object v1

    :cond_9
    :goto_9
    if-eqz v1, :cond_51

    .line 53
    invoke-interface {v1}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v2

    if-eqz v2, :cond_51

    .line 54
    invoke-interface {v1}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/net/NetworkInterface;

    .line 55
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkLan;->isUsable(Ljava/net/NetworkInterface;)Z

    move-result v3

    if-nez v3, :cond_1e

    goto :goto_9

    .line 58
    :cond_1e
    invoke-virtual {v2}, Ljava/net/NetworkInterface;->getInetAddresses()Ljava/util/Enumeration;

    move-result-object v3

    .line 59
    :cond_22
    :goto_22
    invoke-interface {v3}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v4

    if-eqz v4, :cond_9

    .line 60
    invoke-interface {v3}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/net/InetAddress;

    .line 61
    instance-of v5, v4, Ljava/net/Inet4Address;

    if-eqz v5, :cond_22

    .line 62
    invoke-virtual {v4}, Ljava/net/InetAddress;->isLoopbackAddress()Z

    move-result v5

    if-nez v5, :cond_22

    .line 63
    invoke-virtual {v4}, Ljava/net/InetAddress;->isAnyLocalAddress()Z

    move-result v5

    if-nez v5, :cond_22

    .line 64
    invoke-virtual {v4}, Ljava/net/InetAddress;->isSiteLocalAddress()Z

    move-result v5

    if-eqz v5, :cond_22

    .line 65
    new-instance v5, Lorg/vekendian/nexus/link/LinkLan$Candidate;

    invoke-virtual {v2}, Ljava/net/NetworkInterface;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6, v4}, Lorg/vekendian/nexus/link/LinkLan$Candidate;-><init>(Ljava/lang/String;Ljava/net/InetAddress;)V

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_50
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_50} :catch_51

    goto :goto_22

    .line 72
    :catch_51
    :cond_51
    invoke-static {v0}, Lorg/vekendian/nexus/link/LinkLan;->pickBest(Ljava/util/List;)Ljava/net/InetAddress;

    move-result-object v0

    return-object v0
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

    .line 87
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

    .line 88
    iget-object v5, v4, Lorg/vekendian/nexus/link/LinkLan$Candidate;->name:Ljava/lang/String;

    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkLan;->rank(Ljava/lang/String;)I

    move-result v5

    if-ge v5, v2, :cond_c

    .line 91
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

    .line 102
    :cond_4
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "wlan"

    .line 103
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_14

    const/4 p0, 0x0

    return p0

    :cond_14
    const-string v1, "ap"

    .line 106
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1e

    const/4 p0, 0x1

    return p0

    :cond_1e
    const-string v1, "eth"

    .line 109
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_28

    const/4 p0, 0x2

    return p0

    :cond_28
    const-string v1, "tun"

    .line 112
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "tap"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "ipsec"

    .line 113
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "ppp"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "rmnet"

    .line 114
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "ccmni"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "pdp"

    .line 115
    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "docker"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_7a

    const-string v1, "veth"

    .line 116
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

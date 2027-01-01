.class final Lorg/vekendian/nexus/link/LinkTls;
.super Ljava/lang/Object;
.source "LinkTls.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/link/LinkTls$Loaded;
    }
.end annotation


# static fields
.field static final ALIAS:Ljava/lang/String; = "nexus-link"

.field private static final DAY_MS:J = 0x5265c00L

.field private static final STORE_FILE:Ljava/lang/String; = "nexus_link_tls.p12"

.field private static final VALIDITY_MS:J = 0x496cebb800L


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 65
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static bitString([BI)[B
    .registers 5

    .line 269
    array-length v0, p0

    const/4 v1, 0x1

    add-int/2addr v0, v1

    new-array v0, v0, [B

    int-to-byte p1, p1

    const/4 v2, 0x0

    .line 270
    aput-byte p1, v0, v2

    .line 271
    array-length p1, p0

    invoke-static {p0, v2, v0, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/4 p0, 0x3

    .line 272
    invoke-static {p0, v0}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method private static bool(Z)[B
    .registers 4

    const/4 v0, 0x1

    new-array v1, v0, [B

    const/4 v2, 0x0

    if-eqz p0, :cond_8

    const/4 p0, -0x1

    goto :goto_9

    :cond_8
    const/4 p0, 0x0

    :goto_9
    aput-byte p0, v1, v2

    .line 261
    invoke-static {v0, v1}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method private static varargs concat([[B)[B
    .registers 7

    .line 221
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 222
    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_8
    if-ge v3, v1, :cond_13

    aget-object v4, p0, v3

    .line 223
    array-length v5, v4

    invoke-virtual {v0, v4, v2, v5}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_8

    .line 225
    :cond_13
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    return-object p0
.end method

.method private static contextPrimitive(I[B)[B
    .registers 2

    add-int/lit16 p0, p0, 0x80

    .line 243
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method private static explicit(I[B)[B
    .registers 2

    add-int/lit16 p0, p0, 0xa0

    .line 238
    invoke-static {p0, p1}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method static fingerprint(Ljava/security/cert/Certificate;)Ljava/lang/String;
    .registers 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const-string v0, "SHA-256"

    .line 143
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v0

    .line 144
    invoke-virtual {p0}, Ljava/security/cert/Certificate;->getEncoded()[B

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object p0

    .line 145
    new-instance v0, Ljava/lang/StringBuilder;

    array-length v1, p0

    mul-int/lit8 v1, v1, 0x3

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    .line 146
    :goto_17
    array-length v2, p0

    if-ge v1, v2, :cond_3c

    if-lez v1, :cond_21

    const/16 v2, 0x3a

    .line 148
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 150
    :cond_21
    aget-byte v2, p0, v1

    and-int/lit16 v2, v2, 0xff

    shr-int/lit8 v3, v2, 0x4

    const/16 v4, 0x10

    .line 151
    invoke-static {v3, v4}, Ljava/lang/Character;->forDigit(II)C

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    and-int/lit8 v2, v2, 0xf

    .line 152
    invoke-static {v2, v4}, Ljava/lang/Character;->forDigit(II)C

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_17

    .line 154
    :cond_3c
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static integer(Ljava/math/BigInteger;)[B
    .registers 2

    .line 247
    invoke-virtual {p0}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object p0

    const/4 v0, 0x2

    invoke-static {v0, p0}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method static loadOrCreate(Ljava/io/File;[CLjava/lang/String;Ljava/lang/String;)Lorg/vekendian/nexus/link/LinkTls$Loaded;
    .registers 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 87
    new-instance v0, Ljava/io/File;

    const-string v1, "nexus_link_tls.p12"

    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    const-string v1, "PKCS12"

    .line 88
    invoke-static {v1}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    move-result-object v1

    .line 89
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-eqz v2, :cond_2b

    .line 92
    :try_start_15
    new-instance v5, Ljava/io/FileInputStream;

    invoke-direct {v5, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_1a} :catch_26

    .line 94
    :try_start_1a
    invoke-virtual {v1, v5, p1}, Ljava/security/KeyStore;->load(Ljava/io/InputStream;[C)V
    :try_end_1d
    .catchall {:try_start_1a .. :try_end_1d} :catchall_21

    .line 96
    :try_start_1d
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V

    goto :goto_2e

    :catchall_21
    move-exception v2

    invoke-virtual {v5}, Ljava/io/InputStream;->close()V

    .line 97
    throw v2
    :try_end_26
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_26} :catch_26

    .line 105
    :catch_26
    invoke-virtual {v1, v4, p1}, Ljava/security/KeyStore;->load(Ljava/io/InputStream;[C)V

    const/4 v2, 0x0

    goto :goto_2e

    .line 108
    :cond_2b
    invoke-virtual {v1, v4, p1}, Ljava/security/KeyStore;->load(Ljava/io/InputStream;[C)V

    :goto_2e
    const/4 v5, 0x1

    const-string v6, "nexus-link"

    if-eqz v2, :cond_43

    if-eqz p2, :cond_43

    .line 111
    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_43

    .line 112
    invoke-virtual {v1, v6}, Ljava/security/KeyStore;->containsAlias(Ljava/lang/String;)Z

    move-result p3

    if-eqz p3, :cond_43

    const/4 p3, 0x1

    goto :goto_44

    :cond_43
    const/4 p3, 0x0

    :goto_44
    if-eqz p3, :cond_4b

    .line 115
    invoke-virtual {v1, v6}, Ljava/security/KeyStore;->getCertificate(Ljava/lang/String;)Ljava/security/cert/Certificate;

    move-result-object p0

    goto :goto_9e

    :cond_4b
    const-string p3, "RSA"

    .line 117
    invoke-static {p3}, Ljava/security/KeyPairGenerator;->getInstance(Ljava/lang/String;)Ljava/security/KeyPairGenerator;

    move-result-object p3

    const/16 v2, 0x800

    .line 118
    new-instance v7, Ljava/security/SecureRandom;

    invoke-direct {v7}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {p3, v2, v7}, Ljava/security/KeyPairGenerator;->initialize(ILjava/security/SecureRandom;)V

    .line 119
    invoke-virtual {p3}, Ljava/security/KeyPairGenerator;->generateKeyPair()Ljava/security/KeyPair;

    move-result-object p3

    .line 120
    invoke-static {p3, p2}, Lorg/vekendian/nexus/link/LinkTls;->selfSigned(Ljava/security/KeyPair;Ljava/lang/String;)Ljava/security/cert/Certificate;

    move-result-object p2

    .line 121
    invoke-virtual {p3}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    move-result-object p3

    new-array v2, v5, [Ljava/security/cert/Certificate;

    aput-object p2, v2, v3

    invoke-virtual {v1, v6, p3, p1, v2}, Ljava/security/KeyStore;->setKeyEntry(Ljava/lang/String;Ljava/security/Key;[C[Ljava/security/cert/Certificate;)V

    .line 123
    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    move-result p3

    if-nez p3, :cond_92

    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    move-result p3

    if-eqz p3, :cond_7b

    goto :goto_92

    .line 124
    :cond_7b
    new-instance p1, Ljava/io/IOException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "could not create keystore directory "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 126
    :cond_92
    :goto_92
    new-instance p0, Ljava/io/FileOutputStream;

    invoke-direct {p0, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 128
    :try_start_97
    invoke-virtual {v1, p0, p1}, Ljava/security/KeyStore;->store(Ljava/io/OutputStream;[C)V
    :try_end_9a
    .catchall {:try_start_97 .. :try_end_9a} :catchall_c9

    .line 130
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V

    move-object p0, p2

    .line 134
    :goto_9e
    invoke-static {}, Ljavax/net/ssl/KeyManagerFactory;->getDefaultAlgorithm()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljavax/net/ssl/KeyManagerFactory;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/KeyManagerFactory;

    move-result-object p2

    .line 135
    invoke-virtual {p2, v1, p1}, Ljavax/net/ssl/KeyManagerFactory;->init(Ljava/security/KeyStore;[C)V

    const-string p1, "TLS"

    .line 136
    invoke-static {p1}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object p1

    .line 137
    invoke-virtual {p2}, Ljavax/net/ssl/KeyManagerFactory;->getKeyManagers()[Ljavax/net/ssl/KeyManager;

    move-result-object p2

    new-instance p3, Ljava/security/SecureRandom;

    invoke-direct {p3}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {p1, p2, v4, p3}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 138
    new-instance p2, Lorg/vekendian/nexus/link/LinkTls$Loaded;

    invoke-virtual {p1}, Ljavax/net/ssl/SSLContext;->getServerSocketFactory()Ljavax/net/ssl/SSLServerSocketFactory;

    move-result-object p1

    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkTls;->fingerprint(Ljava/security/cert/Certificate;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p2, p1, p0}, Lorg/vekendian/nexus/link/LinkTls$Loaded;-><init>(Ljavax/net/ssl/SSLServerSocketFactory;Ljava/lang/String;)V

    return-object p2

    :catchall_c9
    move-exception p1

    .line 130
    invoke-virtual {p0}, Ljava/io/OutputStream;->close()V

    .line 131
    throw p1
.end method

.method private static octetString([B)[B
    .registers 2

    const/4 v0, 0x4

    .line 265
    invoke-static {v0, p0}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method private static oid(Ljava/lang/String;)[B
    .registers 11

    const-string v0, "\\."

    .line 276
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    .line 277
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/4 v1, 0x0

    .line 278
    aget-object v2, p0, v1

    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    mul-int/lit8 v2, v2, 0x28

    const/4 v3, 0x1

    aget-object v3, p0, v3

    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    add-int/2addr v2, v3

    invoke-virtual {v0, v2}, Ljava/io/ByteArrayOutputStream;->write(I)V

    const/4 v2, 0x2

    .line 279
    :goto_20
    array-length v3, p0

    if-ge v2, v3, :cond_56

    .line 280
    aget-object v3, p0, v2

    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v3

    const/16 v5, 0xa

    new-array v5, v5, [B

    const/4 v6, 0x0

    :goto_2e
    add-int/lit8 v7, v6, 0x1

    const-wide/16 v8, 0x7f

    and-long/2addr v8, v3

    long-to-int v9, v8

    int-to-byte v8, v9

    .line 285
    aput-byte v8, v5, v6

    const/4 v6, 0x7

    ushr-long/2addr v3, v6

    const-wide/16 v8, 0x0

    cmp-long v6, v3, v8

    if-gtz v6, :cond_54

    add-int/lit8 v7, v7, -0x1

    :goto_41
    if-ltz v7, :cond_51

    .line 289
    aget-byte v3, v5, v7

    and-int/lit16 v3, v3, 0xff

    if-eqz v7, :cond_4b

    or-int/lit16 v3, v3, 0x80

    .line 293
    :cond_4b
    invoke-virtual {v0, v3}, Ljava/io/ByteArrayOutputStream;->write(I)V

    add-int/lit8 v7, v7, -0x1

    goto :goto_41

    :cond_51
    add-int/lit8 v2, v2, 0x1

    goto :goto_20

    :cond_54
    move v6, v7

    goto :goto_2e

    :cond_56
    const/4 p0, 0x6

    .line 296
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0

    invoke-static {p0, v0}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method static selfSigned(Ljava/security/KeyPair;Ljava/lang/String;)Ljava/security/cert/Certificate;
    .registers 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const/4 v0, 0x2

    new-array v1, v0, [[B

    const-string v2, "1.2.840.113549.1.1.11"

    .line 161
    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkTls;->oid(Ljava/lang/String;)[B

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v1, v3

    new-array v2, v3, [B

    const/4 v4, 0x5

    invoke-static {v4, v2}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object v2

    const/4 v5, 0x1

    aput-object v2, v1, v5

    .line 160
    invoke-static {v1}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object v1

    new-array v2, v5, [[B

    new-array v6, v5, [[B

    new-array v7, v0, [[B

    const-string v8, "2.5.4.3"

    .line 163
    invoke-static {v8}, Lorg/vekendian/nexus/link/LinkTls;->oid(Ljava/lang/String;)[B

    move-result-object v8

    aput-object v8, v7, v3

    const-string v8, "Nexus Link"

    invoke-static {v8}, Lorg/vekendian/nexus/link/LinkTls;->utf8(Ljava/lang/String;)[B

    move-result-object v8

    aput-object v8, v7, v5

    .line 162
    invoke-static {v7}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object v7

    aput-object v7, v6, v3

    invoke-static {v6}, Lorg/vekendian/nexus/link/LinkTls;->set([[B)[B

    move-result-object v6

    aput-object v6, v2, v3

    invoke-static {v2}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object v2

    .line 164
    new-instance v6, Ljava/util/Date;

    invoke-direct {v6}, Ljava/util/Date;-><init>()V

    new-array v7, v0, [[B

    .line 165
    new-instance v8, Ljava/util/Date;

    .line 166
    invoke-virtual {v6}, Ljava/util/Date;->getTime()J

    move-result-wide v9

    const-wide/32 v11, 0x5265c00

    sub-long/2addr v9, v11

    invoke-direct {v8, v9, v10}, Ljava/util/Date;-><init>(J)V

    invoke-static {v8}, Lorg/vekendian/nexus/link/LinkTls;->utcTime(Ljava/util/Date;)[B

    move-result-object v8

    aput-object v8, v7, v3

    new-instance v8, Ljava/util/Date;

    .line 167
    invoke-virtual {v6}, Ljava/util/Date;->getTime()J

    move-result-wide v9

    const-wide v11, 0x496cebb800L

    add-long/2addr v9, v11

    invoke-direct {v8, v9, v10}, Ljava/util/Date;-><init>(J)V

    invoke-static {v8}, Lorg/vekendian/nexus/link/LinkTls;->utcTime(Ljava/util/Date;)[B

    move-result-object v6

    aput-object v6, v7, v5

    .line 165
    invoke-static {v7}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object v6

    const/4 v7, 0x3

    new-array v8, v7, [[B

    new-array v9, v7, [[B

    const-string v10, "2.5.29.19"

    .line 169
    invoke-static {v10}, Lorg/vekendian/nexus/link/LinkTls;->oid(Ljava/lang/String;)[B

    move-result-object v10

    aput-object v10, v9, v3

    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkTls;->bool(Z)[B

    move-result-object v10

    aput-object v10, v9, v5

    new-array v10, v3, [[B

    .line 170
    invoke-static {v10}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object v10

    invoke-static {v10}, Lorg/vekendian/nexus/link/LinkTls;->octetString([B)[B

    move-result-object v10

    aput-object v10, v9, v0

    .line 169
    invoke-static {v9}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object v9

    aput-object v9, v8, v3

    new-array v9, v7, [[B

    const-string v10, "2.5.29.15"

    .line 171
    invoke-static {v10}, Lorg/vekendian/nexus/link/LinkTls;->oid(Ljava/lang/String;)[B

    move-result-object v10

    aput-object v10, v9, v3

    invoke-static {v5}, Lorg/vekendian/nexus/link/LinkTls;->bool(Z)[B

    move-result-object v10

    aput-object v10, v9, v5

    new-array v10, v5, [B

    const/16 v11, -0x60

    aput-byte v11, v10, v3

    .line 172
    invoke-static {v10, v4}, Lorg/vekendian/nexus/link/LinkTls;->bitString([BI)[B

    move-result-object v10

    invoke-static {v10}, Lorg/vekendian/nexus/link/LinkTls;->octetString([B)[B

    move-result-object v10

    aput-object v10, v9, v0

    .line 171
    invoke-static {v9}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object v9

    aput-object v9, v8, v5

    new-array v9, v0, [[B

    const-string v10, "2.5.29.17"

    .line 173
    invoke-static {v10}, Lorg/vekendian/nexus/link/LinkTls;->oid(Ljava/lang/String;)[B

    move-result-object v10

    aput-object v10, v9, v3

    new-array v10, v0, [[B

    const-string v11, "127.0.0.1"

    .line 174
    invoke-static {v11}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v11

    invoke-virtual {v11}, Ljava/net/InetAddress;->getAddress()[B

    move-result-object v11

    const/4 v12, 0x7

    invoke-static {v12, v11}, Lorg/vekendian/nexus/link/LinkTls;->contextPrimitive(I[B)[B

    move-result-object v11

    aput-object v11, v10, v3

    .line 175
    invoke-static {p1}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object p1

    invoke-virtual {p1}, Ljava/net/InetAddress;->getAddress()[B

    move-result-object p1

    invoke-static {v12, p1}, Lorg/vekendian/nexus/link/LinkTls;->contextPrimitive(I[B)[B

    move-result-object p1

    aput-object p1, v10, v5

    .line 173
    invoke-static {v10}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkTls;->octetString([B)[B

    move-result-object p1

    aput-object p1, v9, v5

    invoke-static {v9}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object p1

    aput-object p1, v8, v0

    .line 168
    invoke-static {v8}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object p1

    invoke-static {v7, p1}, Lorg/vekendian/nexus/link/LinkTls;->explicit(I[B)[B

    move-result-object p1

    .line 176
    new-instance v8, Ljava/math/BigInteger;

    new-instance v9, Ljava/security/SecureRandom;

    invoke-direct {v9}, Ljava/security/SecureRandom;-><init>()V

    const/16 v10, 0x3f

    invoke-direct {v8, v10, v9}, Ljava/math/BigInteger;-><init>(ILjava/util/Random;)V

    sget-object v9, Ljava/math/BigInteger;->ONE:Ljava/math/BigInteger;

    invoke-virtual {v8, v9}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v8

    const/16 v9, 0x8

    new-array v9, v9, [[B

    const-wide/16 v10, 0x2

    .line 178
    invoke-static {v10, v11}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    move-result-object v10

    invoke-static {v10}, Lorg/vekendian/nexus/link/LinkTls;->integer(Ljava/math/BigInteger;)[B

    move-result-object v10

    invoke-static {v3, v10}, Lorg/vekendian/nexus/link/LinkTls;->explicit(I[B)[B

    move-result-object v10

    aput-object v10, v9, v3

    .line 179
    invoke-static {v8}, Lorg/vekendian/nexus/link/LinkTls;->integer(Ljava/math/BigInteger;)[B

    move-result-object v8

    aput-object v8, v9, v5

    aput-object v1, v9, v0

    aput-object v2, v9, v7

    const/4 v8, 0x4

    aput-object v6, v9, v8

    aput-object v2, v9, v4

    .line 184
    invoke-virtual {p0}, Ljava/security/KeyPair;->getPublic()Ljava/security/PublicKey;

    move-result-object v2

    invoke-interface {v2}, Ljava/security/PublicKey;->getEncoded()[B

    move-result-object v2

    const/4 v4, 0x6

    aput-object v2, v9, v4

    aput-object p1, v9, v12

    .line 177
    invoke-static {v9}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object p1

    const-string v2, "SHA256withRSA"

    .line 186
    invoke-static {v2}, Ljava/security/Signature;->getInstance(Ljava/lang/String;)Ljava/security/Signature;

    move-result-object v2

    .line 187
    invoke-virtual {p0}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    move-result-object p0

    new-instance v4, Ljava/security/SecureRandom;

    invoke-direct {v4}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {v2, p0, v4}, Ljava/security/Signature;->initSign(Ljava/security/PrivateKey;Ljava/security/SecureRandom;)V

    .line 188
    invoke-virtual {v2, p1}, Ljava/security/Signature;->update([B)V

    new-array p0, v7, [[B

    aput-object p1, p0, v3

    aput-object v1, p0, v5

    .line 190
    invoke-virtual {v2}, Ljava/security/Signature;->sign()[B

    move-result-object p1

    invoke-static {p1, v3}, Lorg/vekendian/nexus/link/LinkTls;->bitString([BI)[B

    move-result-object p1

    aput-object p1, p0, v0

    .line 189
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkTls;->sequence([[B)[B

    move-result-object p0

    const-string p1, "X.509"

    .line 191
    invoke-static {p1}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    move-result-object p1

    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-direct {v0, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 192
    invoke-virtual {p1, v0}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    move-result-object p0

    return-object p0
.end method

.method private static varargs sequence([[B)[B
    .registers 2

    .line 229
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkTls;->concat([[B)[B

    move-result-object p0

    const/16 v0, 0x30

    invoke-static {v0, p0}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method private static varargs set([[B)[B
    .registers 2

    .line 233
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkTls;->concat([[B)[B

    move-result-object p0

    const/16 v0, 0x31

    invoke-static {v0, p0}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method private static tlv(I[B)[B
    .registers 4

    .line 198
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    array-length v1, p1

    add-int/lit8 v1, v1, 0x6

    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 199
    invoke-virtual {v0, p0}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 200
    array-length p0, p1

    invoke-static {v0, p0}, Lorg/vekendian/nexus/link/LinkTls;->writeLength(Ljava/io/ByteArrayOutputStream;I)V

    .line 201
    array-length p0, p1

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1, p0}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 202
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    return-object p0
.end method

.method private static utcTime(Ljava/util/Date;)[B
    .registers 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 255
    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v2, "yyMMddHHmmss\'Z\'"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    const-string v1, "UTC"

    .line 256
    invoke-static {v1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/text/SimpleDateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 257
    invoke-virtual {v0, p0}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "ASCII"

    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p0

    const/16 v0, 0x17

    invoke-static {v0, p0}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method private static utf8(Ljava/lang/String;)[B
    .registers 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "UTF-8"

    .line 251
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p0

    const/16 v0, 0xc

    invoke-static {v0, p0}, Lorg/vekendian/nexus/link/LinkTls;->tlv(I[B)[B

    move-result-object p0

    return-object p0
.end method

.method private static writeLength(Ljava/io/ByteArrayOutputStream;I)V
    .registers 4

    const/16 v0, 0x80

    if-ge p1, v0, :cond_8

    .line 207
    invoke-virtual {p0, p1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    return-void

    :cond_8
    const/4 v0, 0x0

    move v1, p1

    :goto_a
    if-lez v1, :cond_11

    add-int/lit8 v0, v0, 0x1

    shr-int/lit8 v1, v1, 0x8

    goto :goto_a

    :cond_11
    or-int/lit16 v1, v0, 0x80

    .line 214
    invoke-virtual {p0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    add-int/lit8 v0, v0, -0x1

    mul-int/lit8 v0, v0, 0x8

    :goto_1a
    if-ltz v0, :cond_26

    shr-int v1, p1, v0

    and-int/lit16 v1, v1, 0xff

    .line 216
    invoke-virtual {p0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    add-int/lit8 v0, v0, -0x8

    goto :goto_1a

    :cond_26
    return-void
.end method

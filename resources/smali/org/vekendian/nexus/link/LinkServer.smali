.class public final Lorg/vekendian/nexus/link/LinkServer;
.super Ljava/lang/Object;
.source "LinkServer.java"


# static fields
.field private static final BACKLOG:I = 0x8

.field private static final HINT_BUSY:Ljava/lang/String; = "Ask the user to stop the running script, then retry."

.field private static final HINT_STUCK:Ljava/lang/String; = "The previous agent run ignored the interrupt. Stop it from GameGuardian, then retry."

.field private static final HINT_TOKEN:Ljava/lang/String; = "Send Authorization: Bearer <token>. The token is in Nexus > Settings > Nexus Link > Server."

.field public static final LOOPBACK:Ljava/lang/String; = "127.0.0.1"

.field private static final MAX_BODY:I = 0x10000

.field private static final MAX_HEAD:I = 0x2000

.field private static final TIMEOUT_MS:I = 0x3a98

.field public static final VERSION:I = 0x1


# instance fields
.field private final lua:Lorg/vekendian/nexus/link/LinkLua;

.field private volatile running:Z

.field private volatile socket:Ljava/net/ServerSocket;

.field private final token:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    .line 63
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 58
    new-instance v0, Lorg/vekendian/nexus/link/LinkLua;

    invoke-direct {v0}, Lorg/vekendian/nexus/link/LinkLua;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    .line 64
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    return-void
.end method

.method private accept()V
    .registers 4

    .line 121
    :cond_0
    :goto_0
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    if-eqz v0, :cond_26

    .line 122
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-nez v0, :cond_9

    return-void

    .line 127
    :cond_9
    :try_start_9
    invoke-virtual {v0}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    move-result-object v0

    .line 128
    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lorg/vekendian/nexus/link/LinkServer$2;

    invoke-direct {v2, p0, v0}, Lorg/vekendian/nexus/link/LinkServer$2;-><init>(Lorg/vekendian/nexus/link/LinkServer;Ljava/net/Socket;)V

    const-string v0, "nexus-link-http"

    invoke-direct {v1, v2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 133
    invoke-virtual {v1, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 134
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V
    :try_end_20
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_20} :catch_21

    goto :goto_0

    :catch_21
    nop

    .line 136
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    if-nez v0, :cond_0

    :cond_26
    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/link/LinkServer;)V
    .registers 1

    .line 36
    invoke-direct {p0}, Lorg/vekendian/nexus/link/LinkServer;->accept()V

    return-void
.end method

.method static synthetic access$100(Lorg/vekendian/nexus/link/LinkServer;Ljava/net/Socket;)V
    .registers 2

    .line 36
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/link/LinkServer;->serve(Ljava/net/Socket;)V

    return-void
.end method

.method private authorised(Ljava/util/Map;)Z
    .registers 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 300
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_35

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_c

    goto :goto_35

    :cond_c
    const-string v0, "authorization"

    .line 303
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-nez p1, :cond_17

    return v1

    :cond_17
    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x7

    const-string v5, "Bearer "

    move-object v2, p1

    .line 308
    invoke-virtual/range {v2 .. v7}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    move-result v0

    if-nez v0, :cond_25

    return v1

    .line 311
    :cond_25
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    const/4 v1, 0x7

    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lorg/vekendian/nexus/link/LinkServer;->constantTimeEquals(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1

    :cond_35
    :goto_35
    return v1
.end method

.method private static constantTimeEquals(Ljava/lang/String;Ljava/lang/String;)Z
    .registers 7

    .line 316
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_c

    return v2

    :cond_c
    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 320
    :goto_e
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v0, v3, :cond_21

    .line 321
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v3

    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    move-result v4

    xor-int/2addr v3, v4

    or-int/2addr v1, v3

    add-int/lit8 v0, v0, 0x1

    goto :goto_e

    :cond_21
    if-nez v1, :cond_24

    const/4 v2, 0x1

    :cond_24
    return v2
.end method

.method private static message(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 327
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 328
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_14

    :cond_c
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    :cond_14
    return-object v0
.end method

.method static quote(Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    if-nez p0, :cond_5

    const-string p0, "null"

    return-object p0

    .line 345
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x10

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/16 v1, 0x22

    .line 346
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v2, 0x0

    .line 347
    :goto_16
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v2, v3, :cond_76

    .line 348
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    const/16 v4, 0x9

    if-eq v3, v4, :cond_6e

    const/16 v4, 0xa

    if-eq v3, v4, :cond_68

    const/16 v4, 0xd

    if-eq v3, v4, :cond_62

    if-eq v3, v1, :cond_5c

    const/16 v4, 0x5c

    if-eq v3, v4, :cond_56

    const/16 v4, 0x20

    if-ge v3, v4, :cond_52

    .line 367
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "\\u"

    .line 368
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 369
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    :goto_43
    const/4 v5, 0x4

    if-ge v4, v5, :cond_4e

    const/16 v5, 0x30

    .line 370
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_43

    .line 372
    :cond_4e
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 374
    :cond_52
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_56
    const-string v3, "\\\\"

    .line 354
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_5c
    const-string v3, "\\\""

    .line 351
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_62
    const-string v3, "\\r"

    .line 360
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_68
    const-string v3, "\\n"

    .line 357
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_6e
    const-string v3, "\\t"

    .line 363
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_73
    add-int/lit8 v2, v2, 0x1

    goto :goto_16

    .line 378
    :cond_76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 379
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static readBody(Ljava/io/InputStream;I)[B
    .registers 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 454
    new-array v0, p1, [B

    const/4 v1, 0x0

    :goto_3
    if-ge v1, p1, :cond_11

    sub-int v2, p1, v1

    .line 457
    invoke-virtual {p0, v0, v1, v2}, Ljava/io/InputStream;->read([BII)I

    move-result v2

    if-gez v2, :cond_f

    const/4 p0, 0x0

    return-object p0

    :cond_f
    add-int/2addr v1, v2

    goto :goto_3

    :cond_11
    return-object v0
.end method

.method private static readLine(Ljava/io/InputStream;I)Ljava/lang/String;
    .registers 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 434
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    const/16 v1, 0x50

    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 436
    :goto_7
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    move-result v1

    const/4 v2, 0x0

    const-string v3, "ISO-8859-1"

    const/4 v4, -0x1

    if-eq v1, v4, :cond_38

    const/16 v4, 0xa

    if-ne v1, v4, :cond_2d

    .line 438
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    .line 439
    array-length p1, p0

    if-lez p1, :cond_26

    add-int/lit8 v0, p1, -0x1

    .line 440
    aget-byte v0, p0, v0

    const/16 v1, 0xd

    if-ne v0, v1, :cond_26

    add-int/lit8 p1, p1, -0x1

    .line 443
    :cond_26
    new-instance v0, Ljava/lang/String;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, p1, v3}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    return-object v0

    .line 445
    :cond_2d
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v3

    if-lt v3, p1, :cond_34

    return-object v2

    .line 448
    :cond_34
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    goto :goto_7

    .line 450
    :cond_38
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result p0

    if-nez p0, :cond_3f

    goto :goto_48

    :cond_3f
    new-instance v2, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    invoke-direct {v2, p0, v3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    :goto_48
    return-object v2
.end method

.method private static reason(I)Ljava/lang/String;
    .registers 2

    const/16 v0, 0xc8

    if-eq p0, v0, :cond_28

    const/16 v0, 0x199

    if-eq p0, v0, :cond_25

    const/16 v0, 0x190

    if-eq p0, v0, :cond_22

    const/16 v0, 0x191

    if-eq p0, v0, :cond_1f

    packed-switch p0, :pswitch_data_2c

    const-string p0, "Internal Server Error"

    return-object p0

    :pswitch_16
    const-string p0, "Method Not Allowed"

    return-object p0

    :pswitch_19
    const-string p0, "Not Found"

    return-object p0

    :pswitch_1c
    const-string p0, "Forbidden"

    return-object p0

    :cond_1f
    const-string p0, "Unauthorized"

    return-object p0

    :cond_22
    const-string p0, "Bad Request"

    return-object p0

    :cond_25
    const-string p0, "Conflict"

    return-object p0

    :cond_28
    const-string p0, "OK"

    return-object p0

    nop

    :pswitch_data_2c
    .packed-switch 0x193
        :pswitch_1c
        :pswitch_19
        :pswitch_16
    .end packed-switch
.end method

.method private route(Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)V
    .registers 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            "Ljava/io/OutputStream;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, " "

    .line 192
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    .line 193
    array-length v0, p1

    const/16 v1, 0x190

    const/4 v2, 0x0

    const/4 v3, 0x2

    if-ge v0, v3, :cond_13

    const-string p1, "{\"ok\":false,\"error\":\"malformed-request\"}"

    .line 194
    invoke-direct {p0, p4, v1, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_13
    const/4 v0, 0x0

    .line 197
    aget-object v3, p1, v0

    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v3, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    .line 198
    aget-object p1, p1, v4

    const/16 v4, 0x3f

    .line 199
    invoke-virtual {p1, v4}, Ljava/lang/String;->indexOf(I)I

    move-result v4

    if-ltz v4, :cond_2b

    .line 201
    invoke-virtual {p1, v0, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    :cond_2b
    const-string v0, "origin"

    .line 203
    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3b

    const/16 p1, 0x193

    const-string p2, "{\"ok\":false,\"error\":\"origin-not-allowed\"}"

    .line 204
    invoke-direct {p0, p4, p1, p2, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_3b
    const-string v0, "transfer-encoding"

    .line 207
    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_49

    const-string p1, "{\"ok\":false,\"error\":\"content-length-required\"}"

    .line 208
    invoke-direct {p0, p4, v1, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_49
    const-string v0, "/v1/health"

    .line 211
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "GET"

    const-string v4, "{\"ok\":false,\"error\":\"method-not-allowed\"}"

    const/16 v5, 0x195

    if-eqz v0, :cond_69

    .line 212
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_61

    .line 213
    invoke-direct {p0, p4, v5, v4, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_61
    const/16 p1, 0xc8

    const-string p2, "{\"ok\":true,\"link\":\"nexus\",\"version\":1,\"help\":\"/v1/help\",\"rules\":\"/v1/rules\",\"auth\":\"bearer\"}"

    .line 216
    invoke-direct {p0, p4, p1, p2, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 221
    :cond_69
    invoke-direct {p0, p2}, Lorg/vekendian/nexus/link/LinkServer;->authorised(Ljava/util/Map;)Z

    move-result v0

    if-nez v0, :cond_79

    const/16 p1, 0x191

    const-string p2, "{\"ok\":false,\"error\":\"token-required\",\"hint\":\"Send Authorization: Bearer <token>. The token is in Nexus > Settings > Nexus Link > Server.\"}"

    const-string p3, "Bearer"

    .line 222
    invoke-direct {p0, p4, p1, p2, p3}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_79
    const-string v0, "/v1/help"

    .line 226
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_b7

    const-string v6, "/v1/rules"

    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8a

    goto :goto_b7

    :cond_8a
    const-string v0, "/v1/run"

    .line 236
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "/v1/run-file"

    if-nez v0, :cond_a3

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9b

    goto :goto_a3

    :cond_9b
    const/16 p1, 0x194

    const-string p2, "{\"ok\":false,\"error\":\"not-found\"}"

    .line 244
    invoke-direct {p0, p4, p1, p2, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_a3
    :goto_a3
    const-string v0, "POST"

    .line 237
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_af

    .line 238
    invoke-direct {p0, p4, v5, v4, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 241
    :cond_af
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    invoke-direct {p0, p2, p3, p4, p1}, Lorg/vekendian/nexus/link/LinkServer;->run(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Z)V

    return-void

    .line 227
    :cond_b7
    :goto_b7
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_c1

    .line 228
    invoke-direct {p0, p4, v5, v4, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 231
    :cond_c1
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_d0

    .line 232
    invoke-virtual {p0}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result p1

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkHelp;->render(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_d4

    :cond_d0
    invoke-static {}, Lorg/vekendian/nexus/link/LinkRules;->render()Ljava/lang/String;

    move-result-object p1

    :goto_d4
    move-object v3, p1

    const/16 v2, 0xc8

    const/4 v4, 0x0

    const-string v5, "text/plain; charset=utf-8"

    move-object v0, p0

    move-object v1, p4

    .line 233
    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private run(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;Z)V
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/io/InputStream;",
            "Ljava/io/OutputStream;",
            "Z)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "content-length"

    .line 254
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const/16 v0, 0x190

    const/4 v1, 0x0

    if-nez p1, :cond_13

    const-string p1, "{\"ok\":false,\"error\":\"content-length-required\"}"

    .line 256
    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 261
    :cond_13
    :try_start_13
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1
    :try_end_1b
    .catch Ljava/lang/NumberFormatException; {:try_start_13 .. :try_end_1b} :catch_e2

    if-ltz p1, :cond_dc

    const/high16 v2, 0x10000

    if-le p1, v2, :cond_23

    goto/16 :goto_dc

    .line 271
    :cond_23
    invoke-static {p2, p1}, Lorg/vekendian/nexus/link/LinkServer;->readBody(Ljava/io/InputStream;I)[B

    move-result-object p1

    if-nez p1, :cond_2f

    const-string p1, "{\"ok\":false,\"error\":\"body-truncated\"}"

    .line 273
    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 278
    :cond_2f
    :try_start_2f
    new-instance p2, Ljava/lang/String;

    const-string v0, "UTF-8"

    invoke-direct {p2, p1, v0}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_36
    .catch Ljava/io/IOException; {:try_start_2f .. :try_end_36} :catch_37

    goto :goto_3c

    .line 280
    :catch_37
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, p1}, Ljava/lang/String;-><init>([B)V

    .line 282
    :goto_3c
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    const-string p1, "}"

    if-eqz p4, :cond_4b

    .line 284
    :try_start_44
    iget-object p4, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {p4, p2}, Lorg/vekendian/nexus/link/LinkLua;->runFile(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    goto :goto_51

    :cond_4b
    iget-object p4, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {p4, p2}, Lorg/vekendian/nexus/link/LinkLua;->run(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    :goto_51
    const/16 p4, 0xc8

    .line 285
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "{\"ok\":true,\"result\":"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ",\"ms\":"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 285
    invoke-direct {p0, p3, p4, p2, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_7b
    .catch Lorg/vekendian/nexus/link/LinkBusy; {:try_start_44 .. :try_end_7b} :catch_9f
    .catchall {:try_start_44 .. :try_end_7b} :catchall_7c

    goto :goto_db

    :catchall_7c
    move-exception p2

    const/16 p4, 0x1f4

    .line 295
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "{\"ok\":false,\"error\":"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkServer;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p3, p4, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_db

    :catch_9f
    move-exception p1

    .line 288
    iget-object p2, p1, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    const-string p4, "stuck"

    invoke-virtual {p4, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const/16 p4, 0x199

    if-eqz p2, :cond_b2

    const-string p1, "{\"error\":\"stuck\",\"hint\":\"The previous agent run ignored the interrupt. Stop it from GameGuardian, then retry.\"}"

    .line 289
    invoke-direct {p0, p3, p4, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_db

    .line 291
    :cond_b2
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "{\"error\":\"script-running\",\"script\":"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lorg/vekendian/nexus/link/LinkBusy;->label:Ljava/lang/String;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ",\"hint\":\""

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "Ask the user to stop the running script, then retry."

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\"}"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p3, p4, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    :goto_db
    return-void

    :cond_dc
    :goto_dc
    const-string p1, "{\"ok\":false,\"error\":\"body-too-large\",\"limit\":65536}"

    .line 267
    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :catch_e2
    const-string p1, "{\"ok\":false,\"error\":\"content-length-invalid\"}"

    .line 263
    invoke-direct {p0, p3, v0, p1, v1}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    .registers 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v5, "application/json; charset=utf-8"

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 384
    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .registers 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "UTF-8"

    .line 389
    invoke-virtual {p3, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p3

    .line 390
    new-instance v1, Ljava/lang/StringBuilder;

    const/16 v2, 0xa0

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "HTTP/1.1 "

    .line 391
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-static {p2}, Lorg/vekendian/nexus/link/LinkServer;->reason(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\r\n"

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "Content-Type: "

    .line 392
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Content-Length: "

    .line 393
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p5, p3

    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Connection: close\r\n"

    .line 394
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Cache-Control: no-store\r\n"

    .line 395
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p4, :cond_54

    const-string p5, "WWW-Authenticate: "

    .line 397
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 399
    :cond_54
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 400
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/io/OutputStream;->write([B)V

    .line 401
    invoke-virtual {p1, p3}, Ljava/io/OutputStream;->write([B)V

    .line 402
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    return-void
.end method

.method private serve(Ljava/net/Socket;)V
    .registers 12

    const/16 v0, 0x3a98

    .line 149
    :try_start_2
    invoke-virtual {p1, v0}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 150
    invoke-virtual {p1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    .line 151
    invoke-virtual {p1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v1

    const/16 v2, 0x2000

    .line 152
    invoke-static {v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->readLine(Ljava/io/InputStream;I)Ljava/lang/String;

    move-result-object v3
    :try_end_13
    .catchall {:try_start_2 .. :try_end_13} :catchall_48

    if-nez v3, :cond_19

    .line 183
    :try_start_15
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_18
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_18} :catch_18

    :catch_18
    return-void

    .line 156
    :cond_19
    :try_start_19
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 157
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    .line 159
    :cond_22
    :goto_22
    invoke-static {v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->readLine(Ljava/io/InputStream;I)Ljava/lang/String;

    move-result-object v6
    :try_end_26
    .catchall {:try_start_19 .. :try_end_26} :catchall_48

    if-nez v6, :cond_2c

    .line 183
    :try_start_28
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_2b
    .catch Ljava/io/IOException; {:try_start_28 .. :try_end_2b} :catch_2b

    :catch_2b
    return-void

    .line 163
    :cond_2c
    :try_start_2c
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    add-int/2addr v5, v7

    if-le v5, v2, :cond_3f

    const/16 v0, 0x190

    const-string v2, "{\"ok\":false,\"error\":\"headers-too-large\"}"

    const/4 v3, 0x0

    .line 165
    invoke-direct {p0, v1, v0, v2, v3}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_3b
    .catchall {:try_start_2c .. :try_end_3b} :catchall_48

    .line 183
    :try_start_3b
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_3e
    .catch Ljava/io/IOException; {:try_start_3b .. :try_end_3e} :catch_3e

    :catch_3e
    return-void

    .line 168
    :cond_3f
    :try_start_3f
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_4c

    .line 177
    invoke-direct {p0, v3, v4, v0, v1}, Lorg/vekendian/nexus/link/LinkServer;->route(Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)V
    :try_end_48
    .catchall {:try_start_3f .. :try_end_48} :catchall_48

    .line 183
    :catchall_48
    :try_start_48
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_4b
    .catch Ljava/io/IOException; {:try_start_48 .. :try_end_4b} :catch_71

    goto :goto_71

    :cond_4c
    const/16 v7, 0x3a

    .line 171
    :try_start_4e
    invoke-virtual {v6, v7}, Ljava/lang/String;->indexOf(I)I

    move-result v7

    if-lez v7, :cond_22

    const/4 v8, 0x0

    .line 173
    invoke-virtual {v6, v8, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v8, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    add-int/lit8 v7, v7, 0x1

    .line 174
    invoke-virtual {v6, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    .line 173
    invoke-interface {v4, v8, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_70
    .catchall {:try_start_4e .. :try_end_70} :catchall_48

    goto :goto_22

    :catch_71
    :goto_71
    return-void
.end method


# virtual methods
.method public address()Ljava/lang/String;
    .registers 3

    .line 93
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    const-string v1, "127.0.0.1"

    if-nez v0, :cond_7

    return-object v1

    .line 97
    :cond_7
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getInetAddress()Ljava/net/InetAddress;

    move-result-object v0

    if-nez v0, :cond_e

    goto :goto_12

    .line 98
    :cond_e
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v1

    :goto_12
    return-object v1
.end method

.method public port()I
    .registers 2

    .line 87
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_a

    .line 88
    :cond_6
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getLocalPort()I

    move-result v0

    :goto_a
    return v0
.end method

.method public running()Z
    .registers 2

    .line 102
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    return v0
.end method

.method public start(I)V
    .registers 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 69
    new-instance v0, Ljava/net/ServerSocket;

    invoke-direct {v0}, Ljava/net/ServerSocket;-><init>()V

    const/4 v1, 0x1

    .line 70
    invoke-virtual {v0, v1}, Ljava/net/ServerSocket;->setReuseAddress(Z)V

    .line 74
    new-instance v2, Ljava/net/InetSocketAddress;

    const-string v3, "127.0.0.1"

    invoke-static {v3}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v3

    invoke-direct {v2, v3, p1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    const/16 p1, 0x8

    invoke-virtual {v0, v2, p1}, Ljava/net/ServerSocket;->bind(Ljava/net/SocketAddress;I)V

    .line 75
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    .line 76
    iput-boolean v1, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    .line 77
    new-instance p1, Ljava/lang/Thread;

    new-instance v0, Lorg/vekendian/nexus/link/LinkServer$1;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkServer$1;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    const-string v2, "nexus-link-accept"

    invoke-direct {p1, v0, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 82
    invoke-virtual {p1, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 83
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public stop()V
    .registers 3

    const/4 v0, 0x0

    .line 106
    iput-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    .line 107
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    const/4 v1, 0x0

    .line 108
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-eqz v0, :cond_d

    .line 111
    :try_start_a
    invoke-virtual {v0}, Ljava/net/ServerSocket;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_d} :catch_d

    .line 117
    :catch_d
    :cond_d
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->stop()V

    return-void
.end method

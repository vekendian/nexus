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

.field private final luaHelp:Ljava/lang/String;

.field private volatile running:Z

.field private volatile socket:Ljava/net/ServerSocket;

.field private final token:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 67
    invoke-direct {p0, p1, v0}, Lorg/vekendian/nexus/link/LinkServer;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .registers 4

    .line 70
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 61
    new-instance v0, Lorg/vekendian/nexus/link/LinkLua;

    invoke-direct {v0}, Lorg/vekendian/nexus/link/LinkLua;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    .line 71
    iput-object p1, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    .line 72
    iput-object p2, p0, Lorg/vekendian/nexus/link/LinkServer;->luaHelp:Ljava/lang/String;

    return-void
.end method

.method private accept()V
    .registers 4

    .line 129
    :cond_0
    :goto_0
    iget-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    if-eqz v0, :cond_26

    .line 130
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-nez v0, :cond_9

    return-void

    .line 135
    :cond_9
    :try_start_9
    invoke-virtual {v0}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    move-result-object v0

    .line 136
    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lorg/vekendian/nexus/link/LinkServer$2;

    invoke-direct {v2, p0, v0}, Lorg/vekendian/nexus/link/LinkServer$2;-><init>(Lorg/vekendian/nexus/link/LinkServer;Ljava/net/Socket;)V

    const-string v0, "nexus-link-http"

    invoke-direct {v1, v2, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 141
    invoke-virtual {v1, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 142
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V
    :try_end_20
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_20} :catch_21

    goto :goto_0

    :catch_21
    nop

    .line 144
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

    .line 303
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->token:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_35

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_c

    goto :goto_35

    :cond_c
    const-string v0, "authorization"

    .line 306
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

    .line 311
    invoke-virtual/range {v2 .. v7}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    move-result v0

    if-nez v0, :cond_25

    return v1

    .line 314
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

    .line 319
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

    .line 323
    :goto_e
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v0, v3, :cond_21

    .line 324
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

    .line 330
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 331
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

    .line 348
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    add-int/lit8 v1, v1, 0x10

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/16 v1, 0x22

    .line 349
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v2, 0x0

    .line 350
    :goto_16
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v3

    if-ge v2, v3, :cond_76

    .line 351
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

    .line 370
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v3

    const-string v4, "\\u"

    .line 371
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    :goto_43
    const/4 v5, 0x4

    if-ge v4, v5, :cond_4e

    const/16 v5, 0x30

    .line 373
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_43

    .line 375
    :cond_4e
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    .line 377
    :cond_52
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_56
    const-string v3, "\\\\"

    .line 357
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_5c
    const-string v3, "\\\""

    .line 354
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_62
    const-string v3, "\\r"

    .line 363
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_68
    const-string v3, "\\n"

    .line 360
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_73

    :cond_6e
    const-string v3, "\\t"

    .line 366
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_73
    add-int/lit8 v2, v2, 0x1

    goto :goto_16

    .line 381
    :cond_76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 382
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

    .line 457
    new-array v0, p1, [B

    const/4 v1, 0x0

    :goto_3
    if-ge v1, p1, :cond_11

    sub-int v2, p1, v1

    .line 460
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

    .line 437
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    const/16 v1, 0x50

    invoke-direct {v0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 439
    :goto_7
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    move-result v1

    const/4 v2, 0x0

    const-string v3, "ISO-8859-1"

    const/4 v4, -0x1

    if-eq v1, v4, :cond_38

    const/16 v4, 0xa

    if-ne v1, v4, :cond_2d

    .line 441
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    .line 442
    array-length p1, p0

    if-lez p1, :cond_26

    add-int/lit8 v0, p1, -0x1

    .line 443
    aget-byte v0, p0, v0

    const/16 v1, 0xd

    if-ne v0, v1, :cond_26

    add-int/lit8 p1, p1, -0x1

    .line 446
    :cond_26
    new-instance v0, Ljava/lang/String;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, p1, v3}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    return-object v0

    .line 448
    :cond_2d
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v3

    if-lt v3, p1, :cond_34

    return-object v2

    .line 451
    :cond_34
    invoke-virtual {v0, v1}, Ljava/io/ByteArrayOutputStream;->write(I)V

    goto :goto_7

    .line 453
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

    .line 200
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    .line 201
    array-length v0, p1

    const/16 v1, 0x190

    const/4 v2, 0x0

    const/4 v3, 0x2

    if-ge v0, v3, :cond_13

    const-string p1, "{\"ok\":false,\"error\":\"malformed-request\"}"

    .line 202
    invoke-direct {p0, p4, v1, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_13
    const/4 v0, 0x0

    .line 205
    aget-object v3, p1, v0

    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v3, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    .line 206
    aget-object p1, p1, v4

    const/16 v4, 0x3f

    .line 207
    invoke-virtual {p1, v4}, Ljava/lang/String;->indexOf(I)I

    move-result v4

    if-ltz v4, :cond_2b

    .line 209
    invoke-virtual {p1, v0, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    :cond_2b
    const-string v0, "origin"

    .line 211
    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3b

    const/16 p1, 0x193

    const-string p2, "{\"ok\":false,\"error\":\"origin-not-allowed\"}"

    .line 212
    invoke-direct {p0, p4, p1, p2, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_3b
    const-string v0, "transfer-encoding"

    .line 215
    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_49

    const-string p1, "{\"ok\":false,\"error\":\"content-length-required\"}"

    .line 216
    invoke-direct {p0, p4, v1, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_49
    const-string v0, "/v1/health"

    .line 219
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "GET"

    const-string v4, "{\"ok\":false,\"error\":\"method-not-allowed\"}"

    const/16 v5, 0x195

    if-eqz v0, :cond_69

    .line 220
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_61

    .line 221
    invoke-direct {p0, p4, v5, v4, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_61
    const/16 p1, 0xc8

    const-string p2, "{\"ok\":true,\"link\":\"nexus\",\"version\":1,\"help\":\"/v1/help\",\"rules\":\"/v1/rules\",\"auth\":\"bearer\"}"

    .line 224
    invoke-direct {p0, p4, p1, p2, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 229
    :cond_69
    invoke-direct {p0, p2}, Lorg/vekendian/nexus/link/LinkServer;->authorised(Ljava/util/Map;)Z

    move-result v0

    if-nez v0, :cond_79

    const/16 p1, 0x191

    const-string p2, "{\"ok\":false,\"error\":\"token-required\",\"hint\":\"Send Authorization: Bearer <token>. The token is in Nexus > Settings > Nexus Link > Server.\"}"

    const-string p3, "Bearer"

    .line 230
    invoke-direct {p0, p4, p1, p2, p3}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_79
    const-string v0, "/v1/help"

    .line 234
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_aa

    const-string v6, "/v1/rules"

    invoke-virtual {v6, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_8a

    goto :goto_aa

    :cond_8a
    const-string v0, "/v1/run"

    .line 244
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a2

    const-string p1, "POST"

    .line 245
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9e

    .line 246
    invoke-direct {p0, p4, v5, v4, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 249
    :cond_9e
    invoke-direct {p0, p2, p3, p4}, Lorg/vekendian/nexus/link/LinkServer;->run(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)V

    return-void

    :cond_a2
    const/16 p1, 0x194

    const-string p2, "{\"ok\":false,\"error\":\"not-found\"}"

    .line 252
    invoke-direct {p0, p4, p1, p2, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 235
    :cond_aa
    :goto_aa
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_b4

    .line 236
    invoke-direct {p0, p4, v5, v4, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 239
    :cond_b4
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_c5

    .line 240
    invoke-virtual {p0}, Lorg/vekendian/nexus/link/LinkServer;->port()I

    move-result p1

    iget-object p2, p0, Lorg/vekendian/nexus/link/LinkServer;->luaHelp:Ljava/lang/String;

    invoke-static {p1, p2}, Lorg/vekendian/nexus/link/LinkHelp;->render(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_c9

    :cond_c5
    invoke-static {}, Lorg/vekendian/nexus/link/LinkRules;->render()Ljava/lang/String;

    move-result-object p1

    :goto_c9
    move-object v3, p1

    const/16 v2, 0xc8

    const/4 v4, 0x0

    const-string v5, "text/plain; charset=utf-8"

    move-object v0, p0

    move-object v1, p4

    .line 241
    invoke-direct/range {v0 .. v5}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private run(Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)V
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
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "}"

    const-string v1, "content-length"

    .line 257
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const/16 v1, 0x190

    const/4 v2, 0x0

    if-nez p1, :cond_15

    const-string p1, "{\"ok\":false,\"error\":\"content-length-required\"}"

    .line 259
    invoke-direct {p0, p3, v1, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 264
    :cond_15
    :try_start_15
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p1
    :try_end_1d
    .catch Ljava/lang/NumberFormatException; {:try_start_15 .. :try_end_1d} :catch_d9

    if-ltz p1, :cond_d3

    const/high16 v3, 0x10000

    if-le p1, v3, :cond_25

    goto/16 :goto_d3

    .line 274
    :cond_25
    invoke-static {p2, p1}, Lorg/vekendian/nexus/link/LinkServer;->readBody(Ljava/io/InputStream;I)[B

    move-result-object p1

    if-nez p1, :cond_31

    const-string p1, "{\"ok\":false,\"error\":\"body-truncated\"}"

    .line 276
    invoke-direct {p0, p3, v1, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    .line 281
    :cond_31
    :try_start_31
    new-instance p2, Ljava/lang/String;

    const-string v1, "UTF-8"

    invoke-direct {p2, p1, v1}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_38
    .catch Ljava/io/IOException; {:try_start_31 .. :try_end_38} :catch_39

    goto :goto_3e

    .line 283
    :catch_39
    new-instance p2, Ljava/lang/String;

    invoke-direct {p2, p1}, Ljava/lang/String;-><init>([B)V

    .line 285
    :goto_3e
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    .line 287
    :try_start_42
    iget-object p1, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {p1, p2}, Lorg/vekendian/nexus/link/LinkLua;->run(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/16 p2, 0xc8

    .line 288
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "{\"ok\":true,\"result\":"

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ",\"ms\":"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    sub-long/2addr v5, v3

    invoke-virtual {v1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 288
    invoke-direct {p0, p3, p2, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_72
    .catch Lorg/vekendian/nexus/link/LinkBusy; {:try_start_42 .. :try_end_72} :catch_96
    .catchall {:try_start_42 .. :try_end_72} :catchall_73

    goto :goto_d2

    :catchall_73
    move-exception p1

    const/16 p2, 0x1f4

    .line 298
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "{\"ok\":false,\"error\":"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/link/LinkServer;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p3, p2, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_d2

    :catch_96
    move-exception p1

    .line 291
    iget-object p2, p1, Lorg/vekendian/nexus/link/LinkBusy;->kind:Ljava/lang/String;

    const-string v0, "stuck"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const/16 v0, 0x199

    if-eqz p2, :cond_a9

    const-string p1, "{\"error\":\"stuck\",\"hint\":\"The previous agent run ignored the interrupt. Stop it from GameGuardian, then retry.\"}"

    .line 292
    invoke-direct {p0, p3, v0, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_d2

    .line 294
    :cond_a9
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "{\"error\":\"script-running\",\"script\":"

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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

    invoke-direct {p0, p3, v0, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    :goto_d2
    return-void

    :cond_d3
    :goto_d3
    const-string p1, "{\"ok\":false,\"error\":\"body-too-large\",\"limit\":65536}"

    .line 270
    invoke-direct {p0, p3, v1, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

    return-void

    :catch_d9
    const-string p1, "{\"ok\":false,\"error\":\"content-length-invalid\"}"

    .line 266
    invoke-direct {p0, p3, v1, p1, v2}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V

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

    .line 387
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

    .line 392
    invoke-virtual {p3, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p3

    .line 393
    new-instance v1, Ljava/lang/StringBuilder;

    const/16 v2, 0xa0

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "HTTP/1.1 "

    .line 394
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

    .line 395
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Content-Length: "

    .line 396
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    array-length p5, p3

    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Connection: close\r\n"

    .line 397
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "Cache-Control: no-store\r\n"

    .line 398
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p4, :cond_54

    const-string p5, "WWW-Authenticate: "

    .line 400
    invoke-virtual {v1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 402
    :cond_54
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/io/OutputStream;->write([B)V

    .line 404
    invoke-virtual {p1, p3}, Ljava/io/OutputStream;->write([B)V

    .line 405
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    return-void
.end method

.method private serve(Ljava/net/Socket;)V
    .registers 12

    const/16 v0, 0x3a98

    .line 157
    :try_start_2
    invoke-virtual {p1, v0}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 158
    invoke-virtual {p1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    .line 159
    invoke-virtual {p1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v1

    const/16 v2, 0x2000

    .line 160
    invoke-static {v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->readLine(Ljava/io/InputStream;I)Ljava/lang/String;

    move-result-object v3
    :try_end_13
    .catchall {:try_start_2 .. :try_end_13} :catchall_48

    if-nez v3, :cond_19

    .line 191
    :try_start_15
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_18
    .catch Ljava/io/IOException; {:try_start_15 .. :try_end_18} :catch_18

    :catch_18
    return-void

    .line 164
    :cond_19
    :try_start_19
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 165
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    .line 167
    :cond_22
    :goto_22
    invoke-static {v0, v2}, Lorg/vekendian/nexus/link/LinkServer;->readLine(Ljava/io/InputStream;I)Ljava/lang/String;

    move-result-object v6
    :try_end_26
    .catchall {:try_start_19 .. :try_end_26} :catchall_48

    if-nez v6, :cond_2c

    .line 191
    :try_start_28
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_2b
    .catch Ljava/io/IOException; {:try_start_28 .. :try_end_2b} :catch_2b

    :catch_2b
    return-void

    .line 171
    :cond_2c
    :try_start_2c
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    add-int/2addr v5, v7

    if-le v5, v2, :cond_3f

    const/16 v0, 0x190

    const-string v2, "{\"ok\":false,\"error\":\"headers-too-large\"}"

    const/4 v3, 0x0

    .line 173
    invoke-direct {p0, v1, v0, v2, v3}, Lorg/vekendian/nexus/link/LinkServer;->send(Ljava/io/OutputStream;ILjava/lang/String;Ljava/lang/String;)V
    :try_end_3b
    .catchall {:try_start_2c .. :try_end_3b} :catchall_48

    .line 191
    :try_start_3b
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_3e
    .catch Ljava/io/IOException; {:try_start_3b .. :try_end_3e} :catch_3e

    :catch_3e
    return-void

    .line 176
    :cond_3f
    :try_start_3f
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_4c

    .line 185
    invoke-direct {p0, v3, v4, v0, v1}, Lorg/vekendian/nexus/link/LinkServer;->route(Ljava/lang/String;Ljava/util/Map;Ljava/io/InputStream;Ljava/io/OutputStream;)V
    :try_end_48
    .catchall {:try_start_3f .. :try_end_48} :catchall_48

    .line 191
    :catchall_48
    :try_start_48
    invoke-virtual {p1}, Ljava/net/Socket;->close()V
    :try_end_4b
    .catch Ljava/io/IOException; {:try_start_48 .. :try_end_4b} :catch_71

    goto :goto_71

    :cond_4c
    const/16 v7, 0x3a

    .line 179
    :try_start_4e
    invoke-virtual {v6, v7}, Ljava/lang/String;->indexOf(I)I

    move-result v7

    if-lez v7, :cond_22

    const/4 v8, 0x0

    .line 181
    invoke-virtual {v6, v8, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v8

    sget-object v9, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v8, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    add-int/lit8 v7, v7, 0x1

    .line 182
    invoke-virtual {v6, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    .line 181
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

    .line 101
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    const-string v1, "127.0.0.1"

    if-nez v0, :cond_7

    return-object v1

    .line 105
    :cond_7
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getInetAddress()Ljava/net/InetAddress;

    move-result-object v0

    if-nez v0, :cond_e

    goto :goto_12

    .line 106
    :cond_e
    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object v1

    :goto_12
    return-object v1
.end method

.method public port()I
    .registers 2

    .line 95
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-nez v0, :cond_6

    const/4 v0, 0x0

    goto :goto_a

    .line 96
    :cond_6
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getLocalPort()I

    move-result v0

    :goto_a
    return v0
.end method

.method public running()Z
    .registers 2

    .line 110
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

    .line 77
    new-instance v0, Ljava/net/ServerSocket;

    invoke-direct {v0}, Ljava/net/ServerSocket;-><init>()V

    const/4 v1, 0x1

    .line 78
    invoke-virtual {v0, v1}, Ljava/net/ServerSocket;->setReuseAddress(Z)V

    .line 82
    new-instance v2, Ljava/net/InetSocketAddress;

    const-string v3, "127.0.0.1"

    invoke-static {v3}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v3

    invoke-direct {v2, v3, p1}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    const/16 p1, 0x8

    invoke-virtual {v0, v2, p1}, Ljava/net/ServerSocket;->bind(Ljava/net/SocketAddress;I)V

    .line 83
    iput-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    .line 84
    iput-boolean v1, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    .line 85
    new-instance p1, Ljava/lang/Thread;

    new-instance v0, Lorg/vekendian/nexus/link/LinkServer$1;

    invoke-direct {v0, p0}, Lorg/vekendian/nexus/link/LinkServer$1;-><init>(Lorg/vekendian/nexus/link/LinkServer;)V

    const-string v2, "nexus-link-accept"

    invoke-direct {p1, v0, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 90
    invoke-virtual {p1, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 91
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public stop()V
    .registers 3

    const/4 v0, 0x0

    .line 114
    iput-boolean v0, p0, Lorg/vekendian/nexus/link/LinkServer;->running:Z

    .line 115
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    const/4 v1, 0x0

    .line 116
    iput-object v1, p0, Lorg/vekendian/nexus/link/LinkServer;->socket:Ljava/net/ServerSocket;

    if-eqz v0, :cond_d

    .line 119
    :try_start_a
    invoke-virtual {v0}, Ljava/net/ServerSocket;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_d} :catch_d

    .line 125
    :catch_d
    :cond_d
    iget-object v0, p0, Lorg/vekendian/nexus/link/LinkServer;->lua:Lorg/vekendian/nexus/link/LinkLua;

    invoke-virtual {v0}, Lorg/vekendian/nexus/link/LinkLua;->stop()V

    return-void
.end method

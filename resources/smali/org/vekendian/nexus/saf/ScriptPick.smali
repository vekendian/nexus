.class public final Lorg/vekendian/nexus/saf/ScriptPick;
.super Ljava/lang/Object;
.source "ScriptPick.java"


# static fields
.field private static final LUA:Lorg/vekendian/nexus/link/LinkLua;

.field private static final MAX_BYTES:I = 0x100000


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 40
    new-instance v0, Lorg/vekendian/nexus/link/LinkLua;

    invoke-direct {v0}, Lorg/vekendian/nexus/link/LinkLua;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/saf/ScriptPick;->LUA:Lorg/vekendian/nexus/link/LinkLua;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 42
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000()Lorg/vekendian/nexus/link/LinkLua;
    .registers 1

    .line 34
    sget-object v0, Lorg/vekendian/nexus/saf/ScriptPick;->LUA:Lorg/vekendian/nexus/link/LinkLua;

    return-object v0
.end method

.method static synthetic access$100(Landroid/content/Context;Ljava/lang/String;Z)V
    .registers 3

    .line 34
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/saf/ScriptPick;->toast(Landroid/content/Context;Ljava/lang/String;Z)V

    return-void
.end method

.method static synthetic access$200(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 1

    .line 34
    invoke-static {p0}, Lorg/vekendian/nexus/saf/ScriptPick;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static message(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 101
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 102
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_14

    :cond_c
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    :cond_14
    return-object v0
.end method

.method public static picked(Landroid/app/Activity;Landroid/net/Uri;)V
    .registers 4

    if-eqz p0, :cond_3b

    if-nez p1, :cond_5

    goto :goto_3b

    .line 50
    :cond_5
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 53
    :try_start_9
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    invoke-static {p0, p1}, Lorg/vekendian/nexus/saf/ScriptPick;->read(Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p0
    :try_end_11
    .catchall {:try_start_9 .. :try_end_11} :catchall_21

    .line 58
    new-instance p1, Ljava/lang/Thread;

    new-instance v1, Lorg/vekendian/nexus/saf/ScriptPick$1;

    invoke-direct {v1, p0, v0}, Lorg/vekendian/nexus/saf/ScriptPick$1;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    const-string p0, "nexus-saf"

    invoke-direct {p1, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 71
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void

    :catchall_21
    move-exception p0

    .line 55
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Cannot read script: "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Lorg/vekendian/nexus/saf/ScriptPick;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x1

    invoke-static {v0, p0, p1}, Lorg/vekendian/nexus/saf/ScriptPick;->toast(Landroid/content/Context;Ljava/lang/String;Z)V

    :cond_3b
    :goto_3b
    return-void
.end method

.method private static read(Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;
    .registers 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 75
    invoke-virtual {p0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p0

    if-eqz p0, :cond_3a

    .line 80
    :try_start_6
    new-instance p1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {p1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/16 v0, 0x2000

    new-array v0, v0, [B

    .line 83
    :goto_f
    invoke-virtual {p0, v0}, Ljava/io/InputStream;->read([B)I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_2b

    const/4 v2, 0x0

    .line 84
    invoke-virtual {p1, v0, v2, v1}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 85
    invoke-virtual {p1}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v1

    const/high16 v2, 0x100000

    if-gt v1, v2, :cond_23

    goto :goto_f

    .line 86
    :cond_23
    new-instance p1, Ljava/io/IOException;

    const-string v0, "script is larger than 1 MB"

    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2b
    const-string v0, "UTF-8"

    .line 89
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_31
    .catchall {:try_start_6 .. :try_end_31} :catchall_35

    .line 92
    :try_start_31
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_34
    .catch Ljava/io/IOException; {:try_start_31 .. :try_end_34} :catch_34

    :catch_34
    return-object p1

    :catchall_35
    move-exception p1

    :try_start_36
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_39
    .catch Ljava/io/IOException; {:try_start_36 .. :try_end_39} :catch_39

    .line 97
    :catch_39
    throw p1

    .line 77
    :cond_3a
    new-instance p0, Ljava/io/IOException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "no stream for "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static toast(Landroid/content/Context;Ljava/lang/String;Z)V
    .registers 4

    if-nez p0, :cond_3

    return-void

    .line 110
    :cond_3
    new-instance p2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p2, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lorg/vekendian/nexus/saf/ScriptPick$2;

    invoke-direct {v0, p0, p1}, Lorg/vekendian/nexus/saf/ScriptPick$2;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

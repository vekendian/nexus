.class public final Lorg/vekendian/nexus/saf/ScriptPick;
.super Ljava/lang/Object;
.source "ScriptPick.java"


# static fields
.field private static final LUA:Lorg/vekendian/nexus/link/LinkLua;


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 46
    new-instance v0, Lorg/vekendian/nexus/link/LinkLua;

    invoke-direct {v0}, Lorg/vekendian/nexus/link/LinkLua;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/saf/ScriptPick;->LUA:Lorg/vekendian/nexus/link/LinkLua;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 48
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000()Lorg/vekendian/nexus/link/LinkLua;
    .registers 1

    .line 43
    sget-object v0, Lorg/vekendian/nexus/saf/ScriptPick;->LUA:Lorg/vekendian/nexus/link/LinkLua;

    return-object v0
.end method

.method static synthetic access$100(Landroid/content/Context;Ljava/lang/String;Z)V
    .registers 3

    .line 43
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/saf/ScriptPick;->toast(Landroid/content/Context;Ljava/lang/String;Z)V

    return-void
.end method

.method static synthetic access$200(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 1

    .line 43
    invoke-static {p0}, Lorg/vekendian/nexus/saf/ScriptPick;->message(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static directoryOf(Landroid/net/Uri;)Ljava/io/File;
    .registers 4

    .line 116
    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.android.externalstorage.documents"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_e

    return-object v1

    .line 121
    :cond_e
    :try_start_e
    invoke-static {p0}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p0
    :try_end_12
    .catchall {:try_start_e .. :try_end_12} :catchall_64

    if-nez p0, :cond_15

    return-object v1

    :cond_15
    const/16 v0, 0x3a

    .line 128
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    if-gez v0, :cond_1e

    return-object v1

    :cond_1e
    const/4 v2, 0x0

    .line 132
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    add-int/lit8 v0, v0, 0x1

    .line 133
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const-string v0, "primary"

    .line 135
    invoke-virtual {v0, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3a

    .line 136
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    goto :goto_51

    .line 137
    :cond_3a
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_64

    .line 138
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "/storage/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 142
    :goto_51
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_5d

    new-instance p0, Ljava/io/File;

    invoke-direct {p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    goto :goto_63

    :cond_5d
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    move-object p0, v1

    :goto_63
    return-object p0

    :catchall_64
    :cond_64
    return-object v1
.end method

.method public static folder(Landroid/app/Activity;Landroid/net/Uri;)V
    .registers 5

    if-eqz p0, :cond_3c

    if-nez p1, :cond_5

    goto :goto_3c

    .line 92
    :cond_5
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    .line 93
    invoke-static {p1}, Lorg/vekendian/nexus/saf/ScriptPick;->directoryOf(Landroid/net/Uri;)Ljava/io/File;

    move-result-object p1

    const/4 v0, 0x1

    if-nez p1, :cond_16

    const-string p1, "Pick a folder on local storage"

    .line 95
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/saf/ScriptPick;->toast(Landroid/content/Context;Ljava/lang/String;Z)V

    return-void

    .line 98
    :cond_16
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    move-result v1

    if-nez v1, :cond_35

    .line 99
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Not a directory: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/saf/ScriptPick;->toast(Landroid/content/Context;Ljava/lang/String;Z)V

    return-void

    .line 102
    :cond_35
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/saf/SafMode;->folderPicked(Ljava/lang/String;)V

    :cond_3c
    :goto_3c
    return-void
.end method

.method private static message(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 169
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 170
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

    .line 56
    :cond_5
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 59
    :try_start_9
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    invoke-static {p0, p1}, Lorg/vekendian/nexus/saf/ScriptPick;->read(Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p0
    :try_end_11
    .catchall {:try_start_9 .. :try_end_11} :catchall_21

    .line 64
    new-instance p1, Ljava/lang/Thread;

    new-instance v1, Lorg/vekendian/nexus/saf/ScriptPick$1;

    invoke-direct {v1, p0, v0}, Lorg/vekendian/nexus/saf/ScriptPick$1;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    const-string p0, "nexus-saf"

    invoke-direct {p1, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 77
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void

    :catchall_21
    move-exception p0

    .line 61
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

    .line 146
    invoke-virtual {p0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p0

    if-eqz p0, :cond_2a

    .line 151
    :try_start_6
    new-instance p1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {p1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/16 v0, 0x2000

    new-array v0, v0, [B

    .line 154
    :goto_f
    invoke-virtual {p0, v0}, Ljava/io/InputStream;->read([B)I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1b

    const/4 v2, 0x0

    .line 155
    invoke-virtual {p1, v0, v2, v1}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_f

    :cond_1b
    const-string v0, "UTF-8"

    .line 157
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_21
    .catchall {:try_start_6 .. :try_end_21} :catchall_25

    .line 160
    :try_start_21
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_24
    .catch Ljava/io/IOException; {:try_start_21 .. :try_end_24} :catch_24

    :catch_24
    return-object p1

    :catchall_25
    move-exception p1

    :try_start_26
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_29
    .catch Ljava/io/IOException; {:try_start_26 .. :try_end_29} :catch_29

    .line 165
    :catch_29
    throw p1

    .line 148
    :cond_2a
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

    .line 178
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

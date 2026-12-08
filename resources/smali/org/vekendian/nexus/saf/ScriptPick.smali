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
    .registers 3

    .line 128
    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.android.externalstorage.documents"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_e

    return-object v1

    .line 133
    :cond_e
    :try_start_e
    invoke-static {p0}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p0
    :try_end_12
    .catchall {:try_start_e .. :try_end_12} :catchall_17

    .line 137
    invoke-static {p0}, Lorg/vekendian/nexus/saf/ScriptPick;->localPath(Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    return-object p0

    :catchall_17
    return-object v1
.end method

.method static documentPath(Landroid/net/Uri;)Ljava/lang/String;
    .registers 3

    .line 146
    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.android.externalstorage.documents"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_e

    return-object v1

    .line 151
    :cond_e
    :try_start_e
    invoke-static {p0}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p0
    :try_end_12
    .catchall {:try_start_e .. :try_end_12} :catchall_1d

    .line 155
    invoke-static {p0}, Lorg/vekendian/nexus/saf/ScriptPick;->localPath(Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    if-nez p0, :cond_19

    goto :goto_1d

    .line 156
    :cond_19
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    :catchall_1d
    :goto_1d
    return-object v1
.end method

.method public static folder(Landroid/app/Activity;Landroid/net/Uri;)V
    .registers 6

    if-eqz p0, :cond_55

    if-nez p1, :cond_5

    goto :goto_55

    .line 102
    :cond_5
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    .line 103
    invoke-static {p1}, Lorg/vekendian/nexus/saf/ScriptPick;->directoryOf(Landroid/net/Uri;)Ljava/io/File;

    move-result-object p1

    const/4 v0, 0x1

    if-nez p1, :cond_19

    const-string p1, "Pick a folder on local storage"

    .line 105
    invoke-static {p1}, Lorg/vekendian/nexus/saf/SafMode;->folderFailed(Ljava/lang/String;)V

    .line 106
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/saf/ScriptPick;->toast(Landroid/content/Context;Ljava/lang/String;Z)V

    return-void

    .line 109
    :cond_19
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    move-result v1

    if-nez v1, :cond_4e

    .line 110
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Not a directory: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lorg/vekendian/nexus/saf/SafMode;->folderFailed(Ljava/lang/String;)V

    .line 111
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/saf/ScriptPick;->toast(Landroid/content/Context;Ljava/lang/String;Z)V

    return-void

    .line 114
    :cond_4e
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/saf/SafMode;->folderPicked(Ljava/lang/String;)V

    :cond_55
    :goto_55
    return-void
.end method

.method static localPath(Ljava/lang/String;)Ljava/io/File;
    .registers 4

    const/4 v0, 0x0

    if-nez p0, :cond_4

    return-object v0

    :cond_4
    const/16 v1, 0x3a

    .line 179
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-gez v1, :cond_d

    return-object v0

    :cond_d
    const/4 v2, 0x0

    .line 183
    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    add-int/lit8 v1, v1, 0x1

    .line 184
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const-string v1, "primary"

    .line 186
    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_29

    .line 187
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    goto :goto_40

    .line 188
    :cond_29
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_53

    .line 189
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "/storage/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 193
    :goto_40
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_4c

    new-instance p0, Ljava/io/File;

    invoke-direct {p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    goto :goto_52

    :cond_4c
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    move-object p0, v1

    :goto_52
    return-object p0

    :cond_53
    return-object v0
.end method

.method private static message(Ljava/lang/Throwable;)Ljava/lang/String;
    .registers 3

    .line 220
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 221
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

.method static name(Landroid/net/Uri;)Ljava/lang/String;
    .registers 3

    .line 162
    :try_start_0
    invoke-static {p0}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1c

    .line 163
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1c

    const/16 v1, 0x3a

    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-ltz v1, :cond_1a

    add-int/lit8 v1, v1, 0x1

    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0
    :try_end_1a
    .catchall {:try_start_0 .. :try_end_1a} :catchall_1b

    :cond_1a
    return-object v0

    :catchall_1b
    nop

    .line 170
    :cond_1c
    invoke-virtual {p0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_24

    const-string p0, ""

    :cond_24
    return-object p0
.end method

.method public static picked(Landroid/app/Activity;Landroid/net/Uri;)V
    .registers 4

    if-eqz p0, :cond_57

    if-nez p1, :cond_5

    goto :goto_57

    .line 60
    :cond_5
    invoke-static {p1}, Lorg/vekendian/nexus/saf/ScriptPick;->documentPath(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1a

    .line 61
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    move-result v1

    if-eqz v1, :cond_1a

    .line 62
    invoke-static {v0}, Lorg/vekendian/nexus/saf/SafMode;->scriptPicked(Ljava/lang/String;)V

    return-void

    .line 65
    :cond_1a
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 68
    :try_start_1e
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    invoke-static {p0, p1}, Lorg/vekendian/nexus/saf/ScriptPick;->read(Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p0
    :try_end_26
    .catchall {:try_start_1e .. :try_end_26} :catchall_3d

    .line 73
    invoke-static {p1}, Lorg/vekendian/nexus/saf/ScriptPick;->name(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/saf/SafMode;->documentPicked(Ljava/lang/String;)V

    .line 74
    new-instance p1, Ljava/lang/Thread;

    new-instance v1, Lorg/vekendian/nexus/saf/ScriptPick$1;

    invoke-direct {v1, p0, v0}, Lorg/vekendian/nexus/saf/ScriptPick$1;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    const-string p0, "nexus-saf"

    invoke-direct {p1, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 87
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void

    :catchall_3d
    move-exception p0

    .line 70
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

    :cond_57
    :goto_57
    return-void
.end method

.method private static read(Landroid/content/ContentResolver;Landroid/net/Uri;)Ljava/lang/String;
    .registers 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 197
    invoke-virtual {p0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p0

    if-eqz p0, :cond_2a

    .line 202
    :try_start_6
    new-instance p1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {p1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    const/16 v0, 0x2000

    new-array v0, v0, [B

    .line 205
    :goto_f
    invoke-virtual {p0, v0}, Ljava/io/InputStream;->read([B)I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_1b

    const/4 v2, 0x0

    .line 206
    invoke-virtual {p1, v0, v2, v1}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_f

    :cond_1b
    const-string v0, "UTF-8"

    .line 208
    invoke-virtual {p1, v0}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_21
    .catchall {:try_start_6 .. :try_end_21} :catchall_25

    .line 211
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

    .line 216
    :catch_29
    throw p1

    .line 199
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

    .line 229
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

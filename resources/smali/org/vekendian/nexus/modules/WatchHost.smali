.class public final Lorg/vekendian/nexus/modules/WatchHost;
.super Ljava/lang/Object;
.source "WatchHost.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/modules/WatchHost$Spec;
    }
.end annotation


# static fields
.field private static final INSTANCE:Lorg/vekendian/nexus/modules/WatchHost;

.field private static final LONG_FIELD:Ljava/util/regex/Pattern;

.field private static final MAX_EVENTS:I = 0xc8

.field private static final TYPE_FIELD:Ljava/util/regex/Pattern;


# instance fields
.field private final lock:Ljava/lang/Object;

.field private nextId:J

.field private final specs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Lorg/vekendian/nexus/modules/WatchHost$Spec;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 32
    new-instance v0, Lorg/vekendian/nexus/modules/WatchHost;

    invoke-direct {v0}, Lorg/vekendian/nexus/modules/WatchHost;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/modules/WatchHost;->INSTANCE:Lorg/vekendian/nexus/modules/WatchHost;

    .line 84
    const-string v0, "\"(pid|tid|pc|lr|sp|count)\":(-?\\d+)"

    .line 85
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/WatchHost;->LONG_FIELD:Ljava/util/regex/Pattern;

    .line 86
    const-string v0, "\"type\":\"(\\w+)\""

    .line 87
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/WatchHost;->TYPE_FIELD:Ljava/util/regex/Pattern;

    return-void
.end method

.method private constructor <init>()V
    .registers 3

    .line 93
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 89
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    .line 90
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    const-wide/16 v0, 0x1

    .line 91
    iput-wide v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->nextId:J

    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/modules/WatchHost;Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V
    .registers 3

    .line 30
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost;->readEvents(Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V

    return-void
.end method

.method public static binaryFile()Ljava/io/File;
    .registers 1

    .line 331
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->binaryPath()Ljava/io/File;

    move-result-object v0

    return-object v0
.end method

.method private static binaryPath()Ljava/io/File;
    .registers 3

    .line 336
    :try_start_0
    const-string v0, "nexus.watch.binary"

    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_14

    .line 337
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_14

    .line 338
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_13
    .catchall {:try_start_0 .. :try_end_13} :catchall_14

    return-object v1

    .line 343
    :catchall_14
    :cond_14
    :try_start_14
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_2a

    .line 344
    new-instance v0, Ljava/io/File;

    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "native/pwatch"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_29
    .catchall {:try_start_14 .. :try_end_29} :catchall_2a

    return-object v0

    :catchall_2a
    :cond_2a
    const/4 v0, 0x0

    return-object v0
.end method

.method public static busyLabel()Ljava/lang/String;
    .registers 3

    .line 366
    :try_start_0
    const-string v0, "android.ext.Script"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "luaBusyLabel"

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Class;

    const/4 v2, 0x0

    .line 367
    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 368
    invoke-virtual {v0, v2, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 369
    check-cast v0, Ljava/lang/String;
    :try_end_16
    .catchall {:try_start_0 .. :try_end_16} :catchall_17

    return-object v0

    .line 371
    :catchall_17
    const-string v0, "unknown"

    return-object v0
.end method

.method public static engineAvailable()Z
    .registers 1

    .line 326
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->binaryPath()Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 327
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    move-result v0

    if-eqz v0, :cond_e

    const/4 v0, 0x1

    return v0

    :cond_e
    const/4 v0, 0x0

    return v0
.end method

.method public static eventsSince(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/vekendian/nexus/modules/WatchHost$Spec;",
            "J)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    if-nez p0, :cond_8

    .line 132
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    return-object p0

    :cond_8
    invoke-virtual {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost$Spec;->eventsSince(J)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static get()Lorg/vekendian/nexus/modules/WatchHost;
    .registers 1

    .line 35
    sget-object v0, Lorg/vekendian/nexus/modules/WatchHost;->INSTANCE:Lorg/vekendian/nexus/modules/WatchHost;

    return-object v0
.end method

.method private static longField(Ljava/lang/String;Ljava/lang/String;)J
    .registers 4

    .line 304
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\":(-?\\d+)"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p1

    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    .line 305
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    move-result p1

    if-eqz p1, :cond_2b

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p0

    return-wide p0

    :cond_2b
    const-wide/16 p0, 0x0

    return-wide p0
.end method

.method private onLine(Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/String;)V
    .registers 8

    .line 264
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_8

    goto/16 :goto_9c

    .line 267
    :cond_8
    sget-object v0, Lorg/vekendian/nexus/modules/WatchHost;->TYPE_FIELD:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    .line 268
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v1

    if-eqz v1, :cond_1a

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_1c

    :cond_1a
    const-string v0, ""

    .line 269
    :goto_1c
    const-string v1, "lost"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_30

    .line 270
    iget-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    const-string v2, "count"

    invoke-static {p2, v2}, Lorg/vekendian/nexus/modules/WatchHost;->longField(Ljava/lang/String;Ljava/lang/String;)J

    move-result-wide v2

    add-long/2addr v0, v2

    iput-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    return-void

    .line 273
    :cond_30
    const-string v1, "error"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_55

    .line 274
    const-string v0, "error"

    iput-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 275
    const-string v0, "message"

    invoke-static {p2, v0}, Lorg/vekendian/nexus/modules/WatchHost;->stringField(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    .line 276
    iget-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_9c

    .line 277
    const-string v0, "code"

    invoke-static {p2, v0}, Lorg/vekendian/nexus/modules/WatchHost;->stringField(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    return-void

    .line 281
    :cond_55
    const-string v1, "sample"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_66

    const-string v1, "ready"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_66

    goto :goto_9c

    .line 284
    :cond_66
    const-string v1, "ready"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6f

    goto :goto_9c

    .line 287
    :cond_6f
    iget-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iput-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    .line 288
    const-string v0, "count"

    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->mode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_81

    goto :goto_9c

    .line 291
    :cond_81
    const-string v0, "sampled"

    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->mode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9d

    iget-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    const-wide/16 v2, 0xa

    cmp-long v4, v0, v2

    if-lez v4, :cond_9d

    iget-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    rem-long/2addr v0, v2

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_9d

    :cond_9c
    :goto_9c
    return-void

    .line 295
    :cond_9d
    iget-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    monitor-enter v0

    .line 296
    :try_start_a0
    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 297
    :goto_a5
    iget-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    const/16 v1, 0xc8

    if-le p2, v1, :cond_b6

    .line 298
    iget-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {p2, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_a5

    .line 300
    :cond_b6
    monitor-exit v0

    return-void

    :catchall_b8
    move-exception p1

    monitor-exit v0
    :try_end_ba
    .catchall {:try_start_a0 .. :try_end_ba} :catchall_b8

    throw p1
.end method

.method static pidOfPackage(Ljava/lang/String;)I
    .registers 10

    .line 377
    new-instance v0, Ljava/io/File;

    const-string v1, "/proc"

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 378
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_f

    return v1

    .line 382
    :cond_f
    array-length v2, v0

    const/4 v3, 0x0

    :goto_11
    if-ge v3, v2, :cond_5e

    aget-object v4, v0, v3

    .line 383
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    .line 384
    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    move-result v6

    invoke-static {v6}, Ljava/lang/Character;->isDigit(C)Z

    move-result v6

    if-nez v6, :cond_24

    goto :goto_5b

    .line 388
    :cond_24
    :try_start_24
    new-instance v6, Ljava/io/FileInputStream;

    new-instance v7, Ljava/io/File;

    const-string v8, "cmdline"

    invoke-direct {v7, v4, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-direct {v6, v7}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_30
    .catchall {:try_start_24 .. :try_end_30} :catchall_5b

    .line 391
    :try_start_30
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 393
    :goto_35
    invoke-virtual {v6}, Ljava/io/FileInputStream;->read()I

    move-result v7

    if-lez v7, :cond_40

    int-to-char v7, v7

    .line 394
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_35

    .line 396
    :cond_40
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_52

    .line 397
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4
    :try_end_4e
    .catchall {:try_start_30 .. :try_end_4e} :catchall_56

    .line 400
    :try_start_4e
    invoke-virtual {v6}, Ljava/io/FileInputStream;->close()V

    return v4

    :cond_52
    invoke-virtual {v6}, Ljava/io/FileInputStream;->close()V

    goto :goto_5b

    :catchall_56
    move-exception v4

    invoke-virtual {v6}, Ljava/io/FileInputStream;->close()V

    .line 401
    throw v4
    :try_end_5b
    .catchall {:try_start_4e .. :try_end_5b} :catchall_5b

    :catchall_5b
    :goto_5b
    add-int/lit8 v3, v3, 0x1

    goto :goto_11

    :cond_5e
    return v1
.end method

.method private static pidOverride()I
    .registers 2

    const/4 v0, 0x0

    .line 317
    :try_start_1
    const-string v1, "nexus.watch.pid"

    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_a

    return v0

    .line 318
    :cond_a
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0
    :try_end_12
    .catchall {:try_start_1 .. :try_end_12} :catchall_12

    :catchall_12
    return v0
.end method

.method private readEvents(Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V
    .registers 7

    .line 241
    :try_start_0
    new-instance v0, Ljava/io/BufferedReader;

    new-instance v1, Ljava/io/InputStreamReader;

    .line 242
    invoke-virtual {p2}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    const-string v3, "UTF-8"

    invoke-direct {v1, v2, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 244
    :goto_10
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1e

    .line 245
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p1, v1}, Lorg/vekendian/nexus/modules/WatchHost;->onLine(Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/String;)V
    :try_end_1d
    .catchall {:try_start_0 .. :try_end_1d} :catchall_1e

    goto :goto_10

    .line 251
    :catchall_1e
    :cond_1e
    :try_start_1e
    invoke-virtual {p2}, Ljava/lang/Process;->waitFor()I

    move-result p2

    .line 252
    const-string v0, "running"

    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5a

    if-nez p2, :cond_31

    .line 253
    const-string v0, "exited"

    goto :goto_33

    :cond_31
    const-string v0, "error"

    :goto_33
    iput-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    if-eqz p2, :cond_5a

    .line 254
    iget-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_5a

    .line 255
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "engine exited "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;
    :try_end_52
    .catch Ljava/lang/InterruptedException; {:try_start_1e .. :try_end_52} :catch_53

    goto :goto_5a

    .line 259
    :catch_53
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    :cond_5a
    :goto_5a
    return-void
.end method

.method private stopProcess(Lorg/vekendian/nexus/modules/WatchHost$Spec;)V
    .registers 5

    .line 224
    iget-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->process:Ljava/lang/Process;

    const/4 v1, 0x0

    .line 225
    iput-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->process:Ljava/lang/Process;

    if-eqz v0, :cond_22

    .line 227
    invoke-virtual {v0}, Ljava/lang/Process;->destroy()V

    .line 229
    :try_start_a
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x1f4

    invoke-virtual {v0, v1, v2, p1}, Ljava/lang/Process;->waitFor(JLjava/util/concurrent/TimeUnit;)Z

    move-result p1

    if-nez p1, :cond_22

    .line 230
    invoke-virtual {v0}, Ljava/lang/Process;->destroyForcibly()Ljava/lang/Process;
    :try_end_17
    .catch Ljava/lang/InterruptedException; {:try_start_a .. :try_end_17} :catch_18

    return-void

    .line 233
    :catch_18
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    .line 234
    invoke-virtual {v0}, Ljava/lang/Process;->destroyForcibly()Ljava/lang/Process;

    :cond_22
    return-void
.end method

.method private static stringField(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 309
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\":\"([^\"]*)\""

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p1

    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    .line 310
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    move-result p1

    if-eqz p1, :cond_27

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_27
    const-string p0, ""

    return-object p0
.end method

.method public static targetPackage()Ljava/lang/String;
    .registers 7

    const/4 v0, 0x0

    .line 354
    :try_start_1
    const-string v1, "android.ext.Script"

    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "lua"

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    .line 355
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 356
    new-array v2, v3, [Ljava/lang/Object;

    const-string v3, "return gg.getTargetPackage()"

    aput-object v3, v2, v6

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_22

    return-object v0

    .line 357
    :cond_22
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0
    :try_end_26
    .catchall {:try_start_1 .. :try_end_26} :catchall_26

    :catchall_26
    return-object v0
.end method


# virtual methods
.method public clear(J)Z
    .registers 5

    .line 143
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 144
    :try_start_3
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    .line 145
    monitor-exit v0
    :try_end_10
    .catchall {:try_start_3 .. :try_end_10} :catchall_19

    if-nez p1, :cond_14

    const/4 p1, 0x0

    return p1

    .line 149
    :cond_14
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/modules/WatchHost;->stopProcess(Lorg/vekendian/nexus/modules/WatchHost$Spec;)V

    const/4 p1, 0x1

    return p1

    :catchall_19
    move-exception p1

    .line 145
    :try_start_1a
    monitor-exit v0
    :try_end_1b
    .catchall {:try_start_1a .. :try_end_1b} :catchall_19

    throw p1
.end method

.method public create(JLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)Lorg/vekendian/nexus/modules/WatchHost$Spec;
    .registers 24

    move/from16 v0, p7

    if-nez p6, :cond_7

    .line 100
    const-string v1, ""

    goto :goto_f

    :cond_7
    invoke-virtual/range {p6 .. p6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v1

    :goto_f
    move-object v10, v1

    .line 101
    const-string v1, "r"

    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_39

    const-string v1, "w"

    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_39

    const-string v1, "rw"

    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_39

    const-string v1, "x"

    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_31

    goto :goto_39

    .line 102
    :cond_31
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "bad-type"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 104
    :cond_39
    :goto_39
    const-string v1, "x"

    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/16 v2, 0x8

    if-nez v1, :cond_57

    const/4 v1, 0x1

    if-eq v0, v1, :cond_57

    const/4 v1, 0x2

    if-eq v0, v1, :cond_57

    const/4 v1, 0x4

    if-eq v0, v1, :cond_57

    if-ne v0, v2, :cond_4f

    goto :goto_57

    .line 105
    :cond_4f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "bad-len"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_57
    :goto_57
    if-eqz p9, :cond_65

    .line 107
    invoke-virtual/range {p9 .. p9}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_60

    goto :goto_65

    :cond_60
    invoke-virtual/range {p9 .. p9}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    goto :goto_67

    :cond_65
    :goto_65
    const-string v1, "sampled"

    :goto_67
    move-object v13, v1

    .line 108
    const-string v1, "count"

    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_89

    const-string v1, "sampled"

    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_89

    const-string v1, "full"

    invoke-virtual {v1, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_81

    goto :goto_89

    .line 109
    :cond_81
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "bad-mode"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_89
    :goto_89
    if-nez p3, :cond_8e

    .line 111
    const-string v1, ""

    goto :goto_92

    :cond_8e
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    :goto_92
    move-object v7, v1

    .line 112
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_a8

    const-wide/16 v3, 0x0

    cmp-long v1, p1, v3

    if-lez v1, :cond_a0

    goto :goto_a8

    .line 113
    :cond_a0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "bad-address"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 116
    :cond_a8
    :goto_a8
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v1

    const/16 v3, 0x8

    .line 117
    :try_start_ad
    new-instance v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    const/16 v5, 0x8

    iget-wide v3, p0, Lorg/vekendian/nexus/modules/WatchHost;->nextId:J

    const-wide/16 v8, 0x1

    add-long/2addr v8, v3

    iput-wide v8, p0, Lorg/vekendian/nexus/modules/WatchHost;->nextId:J

    .line 118
    const-string v6, "x"

    invoke-virtual {v6, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_c3

    const/16 v11, 0x8

    goto :goto_c4

    :cond_c3
    move v11, v0

    :goto_c4
    move-wide v5, p1

    move-wide/from16 v8, p4

    move/from16 v12, p8

    invoke-direct/range {v2 .. v13}, Lorg/vekendian/nexus/modules/WatchHost$Spec;-><init>(JJLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)V

    .line 119
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    iget-wide v3, v2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    monitor-exit v1

    return-object v2

    :catchall_d9
    move-exception v0

    monitor-exit v1
    :try_end_db
    .catchall {:try_start_ad .. :try_end_db} :catchall_d9

    throw v0
.end method

.method public find(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;
    .registers 5

    .line 136
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 137
    :try_start_3
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    monitor-exit v0

    return-object p1

    :catchall_11
    move-exception p1

    .line 138
    monitor-exit v0
    :try_end_13
    .catchall {:try_start_3 .. :try_end_13} :catchall_11

    throw p1
.end method

.method public list()Ljava/util/List;
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/modules/WatchHost$Spec;",
            ">;"
        }
    .end annotation

    .line 125
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 126
    :try_start_3
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    monitor-exit v0

    return-object v1

    :catchall_10
    move-exception v1

    .line 127
    monitor-exit v0
    :try_end_12
    .catchall {:try_start_3 .. :try_end_12} :catchall_10

    throw v1
.end method

.method public start(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;
    .registers 11

    .line 170
    invoke-virtual {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost;->find(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object p1

    if-nez p1, :cond_8

    const/4 p1, 0x0

    return-object p1

    .line 174
    :cond_8
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->busyLabel()Ljava/lang/String;

    move-result-object p2

    .line 175
    const-string v0, ""

    const-string v1, "error"

    if-eqz p2, :cond_39

    .line 176
    iput-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 177
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "script-running"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_2f

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_2f
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    return-object p1

    .line 180
    :cond_39
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->pidOverride()I

    move-result p2

    const/4 v2, 0x0

    if-gtz p2, :cond_4c

    .line 182
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->targetPackage()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_48

    const/4 p2, 0x0

    goto :goto_4c

    .line 183
    :cond_48
    invoke-static {p2}, Lorg/vekendian/nexus/modules/WatchHost;->pidOfPackage(Ljava/lang/String;)I

    move-result p2

    :cond_4c
    :goto_4c
    if-gtz p2, :cond_55

    .line 186
    iput-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 187
    const-string p2, "target-not-found"

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    return-object p1

    .line 190
    :cond_55
    iput p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->pid:I

    .line 191
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->binaryPath()Ljava/io/File;

    move-result-object v3

    if-eqz v3, :cond_115

    .line 192
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v4

    if-nez v4, :cond_65

    goto/16 :goto_115

    .line 197
    :cond_65
    iget-object v4, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_99

    .line 198
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->len:I

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, ":"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "+"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->offset:J

    invoke-static {v5, v6}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_ba

    .line 199
    :cond_99
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->len:I

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, ":0x"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->address:J

    invoke-static {v5, v6}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 201
    :goto_ba
    :try_start_ba
    new-instance v5, Ljava/lang/ProcessBuilder;

    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    const-string v6, "--nexus"

    .line 202
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    .line 203
    iget-boolean v7, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->backtrace:Z

    if-eqz v7, :cond_cd

    const-string v7, "1"

    goto :goto_cf

    :cond_cd
    const-string v7, "0"

    :goto_cf
    filled-new-array {v3, v6, p2, v4, v7}, [Ljava/lang/String;

    move-result-object p2

    invoke-direct {v5, p2}, Ljava/lang/ProcessBuilder;-><init>([Ljava/lang/String;)V

    .line 204
    invoke-virtual {v5, v2}, Ljava/lang/ProcessBuilder;->redirectErrorStream(Z)Ljava/lang/ProcessBuilder;

    .line 205
    invoke-virtual {v5}, Ljava/lang/ProcessBuilder;->start()Ljava/lang/Process;

    move-result-object p2

    .line 206
    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->process:Ljava/lang/Process;

    .line 207
    const-string v2, "running"

    iput-object v2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 208
    iput-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    .line 209
    new-instance v0, Ljava/lang/Thread;

    new-instance v2, Lorg/vekendian/nexus/modules/WatchHost$1;

    invoke-direct {v2, p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost$1;-><init>(Lorg/vekendian/nexus/modules/WatchHost;Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V

    const-string p2, "nexus-watch-read"

    invoke-direct {v0, v2, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 p2, 0x1

    .line 214
    invoke-virtual {v0, p2}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 215
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V
    :try_end_f8
    .catchall {:try_start_ba .. :try_end_f8} :catchall_f9

    return-object p1

    :catchall_f9
    move-exception p2

    .line 217
    iput-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 218
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "engine-unavailable: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    return-object p1

    .line 193
    :cond_115
    :goto_115
    const-string p2, "unavailable"

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 194
    const-string p2, "engine-unavailable: no sidecar binary"

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    return-object p1
.end method

.method public stopAll()V
    .registers 4

    .line 155
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 156
    :try_start_3
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 157
    monitor-exit v0
    :try_end_f
    .catchall {:try_start_3 .. :try_end_f} :catchall_24

    .line 158
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_23

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    .line 159
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/modules/WatchHost;->stopProcess(Lorg/vekendian/nexus/modules/WatchHost$Spec;)V

    goto :goto_13

    :cond_23
    return-void

    :catchall_24
    move-exception v1

    .line 157
    :try_start_25
    monitor-exit v0
    :try_end_26
    .catchall {:try_start_25 .. :try_end_26} :catchall_24

    throw v1
.end method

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

.field private static volatile installAttempted:Z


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

    .line 35
    new-instance v0, Lorg/vekendian/nexus/modules/WatchHost;

    invoke-direct {v0}, Lorg/vekendian/nexus/modules/WatchHost;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/modules/WatchHost;->INSTANCE:Lorg/vekendian/nexus/modules/WatchHost;

    const-string v0, "\"(pid|tid|pc|lr|sp|count)\":(-?\\d+)"

    .line 88
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/WatchHost;->LONG_FIELD:Ljava/util/regex/Pattern;

    const-string v0, "\"type\":\"(\\w+)\""

    .line 90
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/WatchHost;->TYPE_FIELD:Ljava/util/regex/Pattern;

    return-void
.end method

.method private constructor <init>()V
    .registers 3

    .line 96
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 92
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    .line 93
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    const-wide/16 v0, 0x1

    .line 94
    iput-wide v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->nextId:J

    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/modules/WatchHost;Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V
    .registers 3

    .line 33
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost;->readEvents(Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V

    return-void
.end method

.method public static binaryFile()Ljava/io/File;
    .registers 1

    .line 330
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->ensureInstalled()V

    .line 331
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->binaryPath()Ljava/io/File;

    move-result-object v0

    return-object v0
.end method

.method private static binaryPath()Ljava/io/File;
    .registers 3

    :try_start_0
    const-string v0, "nexus.watch.binary"

    .line 336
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
    .registers 4

    :try_start_0
    const-string v0, "android.ext.Script"

    .line 517
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "luaBusyLabel"

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    .line 518
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    .line 519
    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 520
    check-cast v0, Ljava/lang/String;
    :try_end_18
    .catchall {:try_start_0 .. :try_end_18} :catchall_19

    return-object v0

    :catchall_19
    const-string v0, "unknown"

    return-object v0
.end method

.method private static chmod755(Ljava/io/File;)V
    .registers 8

    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_2
    const-string v2, "android.system.Os"

    .line 443
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-string v3, "chmod"

    const/4 v4, 0x2

    new-array v5, v4, [Ljava/lang/Class;

    .line 444
    const-class v6, Ljava/lang/String;

    aput-object v6, v5, v0

    sget-object v6, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    aput-object v6, v5, v1

    invoke-virtual {v2, v3, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v3, 0x0

    new-array v4, v4, [Ljava/lang/Object;

    .line 445
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v4, v0

    const/16 v5, 0x1ed

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    aput-object v5, v4, v1

    invoke-virtual {v2, v3, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2d
    .catchall {:try_start_2 .. :try_end_2d} :catchall_2e

    return-void

    .line 449
    :catchall_2e
    invoke-virtual {p0, v1, v0}, Ljava/io/File;->setExecutable(ZZ)Z

    .line 450
    invoke-virtual {p0, v1, v0}, Ljava/io/File;->setReadable(ZZ)Z

    return-void
.end method

.method public static engineAvailable()Z
    .registers 1

    .line 324
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->ensureInstalled()V

    .line 325
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->binaryPath()Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_11

    .line 326
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    move-result v0

    if-eqz v0, :cond_11

    const/4 v0, 0x1

    goto :goto_12

    :cond_11
    const/4 v0, 0x0

    :goto_12
    return v0
.end method

.method public static ensureInstalled()V
    .registers 9

    .line 364
    :try_start_0
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_0 .. :try_end_4} :catchall_5

    goto :goto_6

    :catchall_5
    const/4 v0, 0x0

    :goto_6
    if-eqz v0, :cond_d2

    .line 367
    sget-boolean v1, Lorg/vekendian/nexus/modules/WatchHost;->installAttempted:Z

    if-eqz v1, :cond_e

    goto/16 :goto_d2

    :cond_e
    const/4 v1, 0x1

    .line 370
    sput-boolean v1, Lorg/vekendian/nexus/modules/WatchHost;->installAttempted:Z

    .line 372
    :try_start_11
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->rawNameForAbi()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_18

    return-void

    :cond_18
    const-string v2, "raw"

    .line 376
    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-nez v1, :cond_21

    return-void

    .line 380
    :cond_21
    new-instance v2, Ljava/io/File;

    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v3

    const-string v4, "native"

    invoke-direct {v2, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 381
    new-instance v3, Ljava/io/File;

    const-string v4, "pwatch"

    invoke-direct {v3, v2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_33
    .catchall {:try_start_11 .. :try_end_33} :catchall_b9

    const-wide/16 v4, -0x1

    .line 385
    :try_start_35
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6, v1}, Landroid/content/res/Resources;->openRawResourceFd(I)Landroid/content/res/AssetFileDescriptor;

    move-result-object v6
    :try_end_3d
    .catchall {:try_start_35 .. :try_end_3d} :catchall_4a

    .line 387
    :try_start_3d
    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v4
    :try_end_41
    .catchall {:try_start_3d .. :try_end_41} :catchall_45

    .line 389
    :try_start_41
    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->close()V

    goto :goto_4a

    :catchall_45
    move-exception v7

    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->close()V

    .line 390
    throw v7
    :try_end_4a
    .catchall {:try_start_41 .. :try_end_4a} :catchall_4a

    .line 393
    :catchall_4a
    :goto_4a
    :try_start_4a
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v6

    if-eqz v6, :cond_62

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-lez v8, :cond_62

    invoke-virtual {v3}, Ljava/io/File;->length()J

    move-result-wide v6

    cmp-long v8, v6, v4

    if-nez v8, :cond_62

    .line 394
    invoke-static {v3}, Lorg/vekendian/nexus/modules/WatchHost;->chmod755(Ljava/io/File;)V

    return-void

    .line 397
    :cond_62
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    move-result v4

    if-nez v4, :cond_6f

    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z

    move-result v4

    if-nez v4, :cond_6f

    return-void

    .line 400
    :cond_6f
    new-instance v4, Ljava/io/File;

    const-string v5, "pwatch.tmp"

    invoke-direct {v4, v2, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 401
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    move-result-object v0
    :try_end_7e
    .catchall {:try_start_4a .. :try_end_7e} :catchall_b9

    .line 403
    :try_start_7e
    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_83
    .catchall {:try_start_7e .. :try_end_83} :catchall_b4

    const/high16 v2, 0x10000

    :try_start_85
    new-array v2, v2, [B

    .line 407
    :goto_87
    invoke-virtual {v0, v2}, Ljava/io/InputStream;->read([B)I

    move-result v5

    if-lez v5, :cond_92

    const/4 v6, 0x0

    .line 408
    invoke-virtual {v1, v2, v6, v5}, Ljava/io/FileOutputStream;->write([BII)V
    :try_end_91
    .catchall {:try_start_85 .. :try_end_91} :catchall_af

    goto :goto_87

    .line 411
    :cond_92
    :try_start_92
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V
    :try_end_95
    .catchall {:try_start_92 .. :try_end_95} :catchall_b4

    .line 414
    :try_start_95
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 416
    invoke-static {v4}, Lorg/vekendian/nexus/modules/WatchHost;->chmod755(Ljava/io/File;)V

    .line 417
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v0

    if-eqz v0, :cond_a4

    .line 418
    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    .line 420
    :cond_a4
    invoke-virtual {v4, v3}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v0

    if-nez v0, :cond_ab

    return-void

    .line 423
    :cond_ab
    invoke-static {v3}, Lorg/vekendian/nexus/modules/WatchHost;->chmod755(Ljava/io/File;)V
    :try_end_ae
    .catchall {:try_start_95 .. :try_end_ae} :catchall_b9

    goto :goto_d2

    :catchall_af
    move-exception v2

    .line 411
    :try_start_b0
    invoke-virtual {v1}, Ljava/io/FileOutputStream;->close()V

    .line 412
    throw v2
    :try_end_b4
    .catchall {:try_start_b0 .. :try_end_b4} :catchall_b4

    :catchall_b4
    move-exception v1

    .line 414
    :try_start_b5
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 415
    throw v1
    :try_end_b9
    .catchall {:try_start_b5 .. :try_end_b9} :catchall_b9

    :catchall_b9
    move-exception v0

    .line 425
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "pwatch extract failed: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_d2
    :goto_d2
    return-void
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

    .line 125
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    goto :goto_c

    :cond_8
    invoke-virtual {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost$Spec;->eventsSince(J)Ljava/util/List;

    move-result-object p0

    :goto_c
    return-object p0
.end method

.method public static get()Lorg/vekendian/nexus/modules/WatchHost;
    .registers 1

    .line 38
    sget-object v0, Lorg/vekendian/nexus/modules/WatchHost;->INSTANCE:Lorg/vekendian/nexus/modules/WatchHost;

    return-object v0
.end method

.method public static varargs launchSidecar(Ljava/io/File;[Ljava/lang/String;)Ljava/lang/Process;
    .registers 12

    const/4 v0, 0x0

    if-nez p0, :cond_4

    return-object v0

    .line 466
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "exec \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 467
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x27

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 468
    array-length v2, p1

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_1a
    if-ge v4, v2, :cond_29

    aget-object v5, p1, v4

    const/16 v6, 0x20

    .line 469
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_1a

    :cond_29
    const/4 v2, 0x2

    const/4 v4, 0x3

    const/4 v5, 0x1

    :try_start_2c
    const-string v6, "android.ext.e2"

    .line 472
    invoke-static {v6}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v6

    const-string v7, "r"

    new-array v8, v4, [Ljava/lang/Class;

    const-class v9, Ljava/lang/String;

    aput-object v9, v8, v3

    const-class v9, Ljava/lang/String;

    aput-object v9, v8, v5

    sget-object v9, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    aput-object v9, v8, v2

    .line 473
    invoke-virtual {v6, v7, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v6

    new-array v7, v4, [Ljava/lang/Object;

    .line 474
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    aput-object v8, v7, v3

    aput-object v0, v7, v5

    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    aput-object v8, v7, v2

    invoke-virtual {v6, v0, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 475
    instance-of v7, v6, Ljava/lang/Process;

    if-eqz v7, :cond_5f

    .line 476
    check-cast v6, Ljava/lang/Process;
    :try_end_5e
    .catchall {:try_start_2c .. :try_end_5e} :catchall_5f

    return-object v6

    .line 482
    :catchall_5f
    :cond_5f
    :try_start_5f
    new-instance v6, Ljava/lang/ProcessBuilder;

    new-array v4, v4, [Ljava/lang/String;

    const-string v7, "su"

    aput-object v7, v4, v3

    const-string v7, "-c"

    aput-object v7, v4, v5

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    aput-object v1, v4, v2

    invoke-direct {v6, v4}, Ljava/lang/ProcessBuilder;-><init>([Ljava/lang/String;)V

    .line 483
    invoke-virtual {v6, v3}, Ljava/lang/ProcessBuilder;->redirectErrorStream(Z)Ljava/lang/ProcessBuilder;

    .line 484
    invoke-virtual {v6}, Ljava/lang/ProcessBuilder;->start()Ljava/lang/Process;

    move-result-object p0
    :try_end_7b
    .catchall {:try_start_5f .. :try_end_7b} :catchall_7c

    return-object p0

    .line 489
    :catchall_7c
    :try_start_7c
    array-length v1, p1

    add-int/2addr v1, v5

    new-array v1, v1, [Ljava/lang/String;

    .line 490
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    aput-object p0, v1, v3

    .line 491
    array-length p0, p1

    invoke-static {p1, v3, v1, v5, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 492
    new-instance p0, Ljava/lang/ProcessBuilder;

    invoke-direct {p0, v1}, Ljava/lang/ProcessBuilder;-><init>([Ljava/lang/String;)V

    .line 493
    invoke-virtual {p0, v3}, Ljava/lang/ProcessBuilder;->redirectErrorStream(Z)Ljava/lang/ProcessBuilder;

    .line 494
    invoke-virtual {p0}, Ljava/lang/ProcessBuilder;->start()Ljava/lang/Process;

    move-result-object p0
    :try_end_96
    .catchall {:try_start_7c .. :try_end_96} :catchall_97

    return-object p0

    :catchall_97
    return-object v0
.end method

.method private static longField(Ljava/lang/String;Ljava/lang/String;)J
    .registers 4

    .line 302
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\":(-?\\d+)"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p1

    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    .line 303
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    move-result p1

    if-eqz p1, :cond_2e

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p0

    goto :goto_30

    :cond_2e
    const-wide/16 p0, 0x0

    :goto_30
    return-wide p0
.end method

.method private onLine(Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/String;)V
    .registers 8

    .line 262
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_7

    return-void

    .line 265
    :cond_7
    sget-object v0, Lorg/vekendian/nexus/modules/WatchHost;->TYPE_FIELD:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    .line 266
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v1

    if-eqz v1, :cond_19

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_1b

    :cond_19
    const-string v0, ""

    :goto_1b
    const-string v1, "lost"

    .line 267
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2f

    .line 268
    iget-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    const-string v2, "count"

    invoke-static {p2, v2}, Lorg/vekendian/nexus/modules/WatchHost;->longField(Ljava/lang/String;Ljava/lang/String;)J

    move-result-wide v2

    add-long/2addr v0, v2

    iput-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    return-void

    :cond_2f
    const-string v1, "error"

    .line 271
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_54

    const-string v0, "error"

    .line 272
    iput-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    const-string v0, "message"

    .line 273
    invoke-static {p2, v0}, Lorg/vekendian/nexus/modules/WatchHost;->stringField(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    .line 274
    iget-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_53

    const-string v0, "code"

    .line 275
    invoke-static {p2, v0}, Lorg/vekendian/nexus/modules/WatchHost;->stringField(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    :cond_53
    return-void

    :cond_54
    const-string v1, "sample"

    .line 279
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_65

    const-string v1, "ready"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_65

    return-void

    :cond_65
    const-string v1, "ready"

    .line 282
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6e

    return-void

    .line 285
    :cond_6e
    iget-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iput-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    const-string v0, "count"

    .line 286
    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->mode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_80

    return-void

    :cond_80
    const-string v0, "sampled"

    .line 289
    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->mode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9c

    iget-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    const-wide/16 v2, 0xa

    cmp-long v4, v0, v2

    if-lez v4, :cond_9c

    iget-wide v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    rem-long/2addr v0, v2

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_9c

    return-void

    .line 293
    :cond_9c
    iget-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    monitor-enter v0

    .line 294
    :try_start_9f
    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 295
    :goto_a4
    iget-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    const/16 v1, 0xc8

    if-le p2, v1, :cond_b5

    .line 296
    iget-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->events:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {p2, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    goto :goto_a4

    .line 298
    :cond_b5
    monitor-exit v0

    return-void

    :catchall_b7
    move-exception p1

    monitor-exit v0
    :try_end_b9
    .catchall {:try_start_9f .. :try_end_b9} :catchall_b7

    throw p1
.end method

.method static pidOfPackage(Ljava/lang/String;)I
    .registers 10

    .line 528
    new-instance v0, Ljava/io/File;

    const-string v1, "/proc"

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 529
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_f

    return v1

    .line 533
    :cond_f
    array-length v2, v0

    const/4 v3, 0x0

    :goto_11
    if-ge v3, v2, :cond_5e

    aget-object v4, v0, v3

    .line 534
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    .line 535
    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    move-result v6

    invoke-static {v6}, Ljava/lang/Character;->isDigit(C)Z

    move-result v6

    if-nez v6, :cond_24

    goto :goto_5b

    .line 539
    :cond_24
    :try_start_24
    new-instance v6, Ljava/io/FileInputStream;

    new-instance v7, Ljava/io/File;

    const-string v8, "cmdline"

    invoke-direct {v7, v4, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-direct {v6, v7}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_30
    .catchall {:try_start_24 .. :try_end_30} :catchall_5b

    .line 542
    :try_start_30
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 544
    :goto_35
    invoke-virtual {v6}, Ljava/io/FileInputStream;->read()I

    move-result v7

    if-lez v7, :cond_40

    int-to-char v7, v7

    .line 545
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_35

    .line 547
    :cond_40
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_52

    .line 548
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4
    :try_end_4e
    .catchall {:try_start_30 .. :try_end_4e} :catchall_56

    .line 551
    :try_start_4e
    invoke-virtual {v6}, Ljava/io/FileInputStream;->close()V

    return v4

    :cond_52
    invoke-virtual {v6}, Ljava/io/FileInputStream;->close()V

    goto :goto_5b

    :catchall_56
    move-exception v4

    invoke-virtual {v6}, Ljava/io/FileInputStream;->close()V

    .line 552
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

    :try_start_1
    const-string v1, "nexus.watch.pid"

    .line 315
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_a

    goto :goto_12

    .line 316
    :cond_a
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0
    :try_end_12
    .catchall {:try_start_1 .. :try_end_12} :catchall_12

    :catchall_12
    :goto_12
    return v0
.end method

.method private static rawNameForAbi()Ljava/lang/String;
    .registers 3

    .line 430
    sget-object v0, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    array-length v0, v0

    const/4 v1, 0x0

    if-lez v0, :cond_c

    .line 431
    sget-object v0, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    const/4 v2, 0x0

    aget-object v0, v0, v2

    goto :goto_d

    :cond_c
    move-object v0, v1

    :goto_d
    const-string v2, "arm64-v8a"

    .line 432
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_18

    const-string v0, "ydw_pwatch_arm64"

    return-object v0

    :cond_18
    const-string v2, "x86_64"

    .line 435
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_23

    const-string v0, "ydw_pwatch_x86_64"

    return-object v0

    :cond_23
    return-object v1
.end method

.method private readEvents(Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V
    .registers 7

    .line 239
    :try_start_0
    new-instance v0, Ljava/io/BufferedReader;

    new-instance v1, Ljava/io/InputStreamReader;

    .line 240
    invoke-virtual {p2}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    const-string v3, "UTF-8"

    invoke-direct {v1, v2, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 242
    :goto_10
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1e

    .line 243
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p1, v1}, Lorg/vekendian/nexus/modules/WatchHost;->onLine(Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/String;)V
    :try_end_1d
    .catchall {:try_start_0 .. :try_end_1d} :catchall_1e

    goto :goto_10

    .line 249
    :catchall_1e
    :cond_1e
    :try_start_1e
    invoke-virtual {p2}, Ljava/lang/Process;->waitFor()I

    move-result p2

    const-string v0, "running"

    .line 250
    iget-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5a

    if-nez p2, :cond_31

    const-string v0, "exited"

    goto :goto_33

    :cond_31
    const-string v0, "error"

    .line 251
    :goto_33
    iput-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    if-eqz p2, :cond_5a

    .line 252
    iget-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_5a

    .line 253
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

    .line 257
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

    .line 222
    iget-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->process:Ljava/lang/Process;

    const/4 v1, 0x0

    .line 223
    iput-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->process:Ljava/lang/Process;

    if-eqz v0, :cond_22

    .line 225
    invoke-virtual {v0}, Ljava/lang/Process;->destroy()V

    const-wide/16 v1, 0x1f4

    .line 227
    :try_start_c
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v1, v2, p1}, Ljava/lang/Process;->waitFor(JLjava/util/concurrent/TimeUnit;)Z

    move-result p1

    if-nez p1, :cond_22

    .line 228
    invoke-virtual {v0}, Ljava/lang/Process;->destroyForcibly()Ljava/lang/Process;
    :try_end_17
    .catch Ljava/lang/InterruptedException; {:try_start_c .. :try_end_17} :catch_18

    goto :goto_22

    .line 231
    :catch_18
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    .line 232
    invoke-virtual {v0}, Ljava/lang/Process;->destroyForcibly()Ljava/lang/Process;

    :cond_22
    :goto_22
    return-void
.end method

.method private static stringField(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 307
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\":\"([^\"]*)\""

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object p1

    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p0

    .line 308
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    move-result p1

    if-eqz p1, :cond_2a

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p0

    goto :goto_2c

    :cond_2a
    const-string p0, ""

    :goto_2c
    return-object p0
.end method

.method public static targetPackage()Ljava/lang/String;
    .registers 7

    const/4 v0, 0x0

    :try_start_1
    const-string v1, "android.ext.Script"

    .line 505
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "lua"

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    .line 506
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    new-array v2, v3, [Ljava/lang/Object;

    const-string v3, "return gg.getTargetPackage()"

    aput-object v3, v2, v6

    .line 507
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_22

    goto :goto_26

    .line 508
    :cond_22
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0
    :try_end_26
    .catchall {:try_start_1 .. :try_end_26} :catchall_26

    :catchall_26
    :goto_26
    return-object v0
.end method


# virtual methods
.method public clear(J)Z
    .registers 5

    .line 136
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 137
    :try_start_3
    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    .line 138
    monitor-exit v0
    :try_end_10
    .catchall {:try_start_3 .. :try_end_10} :catchall_19

    if-nez p1, :cond_14

    const/4 p1, 0x0

    return p1

    .line 142
    :cond_14
    invoke-direct {p0, p1}, Lorg/vekendian/nexus/modules/WatchHost;->stopProcess(Lorg/vekendian/nexus/modules/WatchHost$Spec;)V

    const/4 p1, 0x1

    return p1

    :catchall_19
    move-exception p1

    .line 138
    :try_start_1a
    monitor-exit v0
    :try_end_1b
    .catchall {:try_start_1a .. :try_end_1b} :catchall_19

    throw p1
.end method

.method public create(JLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)Lorg/vekendian/nexus/modules/WatchHost$Spec;
    .registers 25

    move-object v1, p0

    .line 103
    invoke-static/range {p6 .. p6}, Lorg/vekendian/nexus/modules/WatchSpec;->validateType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    move/from16 v0, p7

    .line 104
    invoke-static {v0, v10}, Lorg/vekendian/nexus/modules/WatchSpec;->validateLen(ILjava/lang/String;)I

    move-result v11

    .line 105
    invoke-static/range {p9 .. p9}, Lorg/vekendian/nexus/modules/WatchSpec;->validateMode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 106
    invoke-static/range {p1 .. p5}, Lorg/vekendian/nexus/modules/WatchSpec;->validateTarget(JLjava/lang/String;J)V

    if-nez p3, :cond_17

    const-string v0, ""

    goto :goto_1b

    .line 107
    :cond_17
    invoke-virtual/range {p3 .. p3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    :goto_1b
    move-object v7, v0

    .line 109
    iget-object v14, v1, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v14

    .line 110
    :try_start_1f
    new-instance v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    iget-wide v3, v1, Lorg/vekendian/nexus/modules/WatchHost;->nextId:J

    const-wide/16 v5, 0x1

    add-long/2addr v5, v3

    iput-wide v5, v1, Lorg/vekendian/nexus/modules/WatchHost;->nextId:J

    move-object v2, v0

    move-wide/from16 v5, p1

    move-wide/from16 v8, p4

    move/from16 v12, p8

    invoke-direct/range {v2 .. v13}, Lorg/vekendian/nexus/modules/WatchHost$Spec;-><init>(JJLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)V

    .line 112
    iget-object v2, v1, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    iget-wide v3, v0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-interface {v2, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    monitor-exit v14

    return-object v0

    :catchall_3f
    move-exception v0

    monitor-exit v14
    :try_end_41
    .catchall {:try_start_1f .. :try_end_41} :catchall_3f

    throw v0
.end method

.method public find(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;
    .registers 5

    .line 129
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 130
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

    .line 131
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

    .line 118
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 119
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

    .line 120
    monitor-exit v0
    :try_end_12
    .catchall {:try_start_3 .. :try_end_12} :catchall_10

    throw v1
.end method

.method public start(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;
    .registers 10

    .line 163
    invoke-virtual {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost;->find(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object p1

    if-nez p1, :cond_8

    const/4 p1, 0x0

    return-object p1

    .line 167
    :cond_8
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->busyLabel()Ljava/lang/String;

    move-result-object p2

    const-string v0, ""

    const-string v1, "error"

    if-eqz p2, :cond_3f

    .line 169
    iput-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 170
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "script-running"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_35

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, ": "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    return-object p1

    .line 173
    :cond_3f
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->pidOverride()I

    move-result p2

    const/4 v2, 0x0

    if-gtz p2, :cond_52

    .line 175
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->targetPackage()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_4e

    const/4 p2, 0x0

    goto :goto_52

    .line 176
    :cond_4e
    invoke-static {p2}, Lorg/vekendian/nexus/modules/WatchHost;->pidOfPackage(Ljava/lang/String;)I

    move-result p2

    :cond_52
    :goto_52
    if-gtz p2, :cond_5b

    .line 179
    iput-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    const-string p2, "target-not-found"

    .line 180
    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    return-object p1

    .line 183
    :cond_5b
    iput p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->pid:I

    .line 184
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->ensureInstalled()V

    .line 185
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->binaryPath()Ljava/io/File;

    move-result-object v3

    if-eqz v3, :cond_137

    .line 186
    invoke-virtual {v3}, Ljava/io/File;->isFile()Z

    move-result v4

    if-nez v4, :cond_6e

    goto/16 :goto_137

    .line 191
    :cond_6e
    iget-object v4, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    const-string v5, "x"

    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_79

    goto :goto_8c

    :cond_79
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->len:I

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 192
    :goto_8c
    iget-object v4, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_b9

    .line 193
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ":"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "+0x"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->offset:J

    invoke-static {v5, v6}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_d3

    .line 194
    :cond_b9
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ":0x"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v5, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->address:J

    invoke-static {v5, v6}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_d3
    const/4 v5, 0x4

    :try_start_d4
    new-array v5, v5, [Ljava/lang/String;

    const-string v6, "--nexus"

    aput-object v6, v5, v2

    .line 197
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    const/4 v2, 0x1

    aput-object p2, v5, v2

    const/4 p2, 0x2

    aput-object v4, v5, p2

    const/4 p2, 0x3

    .line 198
    iget-boolean v4, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->backtrace:Z

    if-eqz v4, :cond_ec

    const-string v4, "1"

    goto :goto_ee

    :cond_ec
    const-string v4, "0"

    :goto_ee
    aput-object v4, v5, p2

    .line 196
    invoke-static {v3, v5}, Lorg/vekendian/nexus/modules/WatchHost;->launchSidecar(Ljava/io/File;[Ljava/lang/String;)Ljava/lang/Process;

    move-result-object p2

    if-nez p2, :cond_fd

    .line 200
    iput-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    const-string p2, "engine-unavailable: could not launch sidecar (root required)"

    .line 201
    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    return-object p1

    .line 204
    :cond_fd
    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->process:Ljava/lang/Process;

    const-string v3, "running"

    .line 205
    iput-object v3, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 206
    iput-object v0, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    .line 207
    new-instance v0, Ljava/lang/Thread;

    new-instance v3, Lorg/vekendian/nexus/modules/WatchHost$1;

    invoke-direct {v3, p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost$1;-><init>(Lorg/vekendian/nexus/modules/WatchHost;Lorg/vekendian/nexus/modules/WatchHost$Spec;Ljava/lang/Process;)V

    const-string p2, "nexus-watch-read"

    invoke-direct {v0, v3, p2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 212
    invoke-virtual {v0, v2}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 213
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V
    :try_end_117
    .catchall {:try_start_d4 .. :try_end_117} :catchall_118

    goto :goto_136

    :catchall_118
    move-exception p2

    .line 215
    iput-object v1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 216
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "engine-unavailable: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    :goto_136
    return-object p1

    :cond_137
    :goto_137
    const-string p2, "unavailable"

    .line 187
    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    const-string p2, "engine-unavailable: no sidecar binary"

    .line 188
    iput-object p2, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    return-object p1
.end method

.method public stopAll()V
    .registers 4

    .line 148
    iget-object v0, p0, Lorg/vekendian/nexus/modules/WatchHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 149
    :try_start_3
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/WatchHost;->specs:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 150
    monitor-exit v0
    :try_end_f
    .catchall {:try_start_3 .. :try_end_f} :catchall_24

    .line 151
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_13
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_23

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    .line 152
    invoke-direct {p0, v1}, Lorg/vekendian/nexus/modules/WatchHost;->stopProcess(Lorg/vekendian/nexus/modules/WatchHost$Spec;)V

    goto :goto_13

    :cond_23
    return-void

    :catchall_24
    move-exception v1

    .line 150
    :try_start_25
    monitor-exit v0
    :try_end_26
    .catchall {:try_start_25 .. :try_end_26} :catchall_24

    throw v1
.end method

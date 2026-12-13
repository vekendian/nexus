.class final Lorg/vekendian/nexus/link/LinkActivity;
.super Ljava/lang/Object;
.source "LinkActivity.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/link/LinkActivity$Entry;
    }
.end annotation


# static fields
.field static final BUSY:Ljava/lang/String; = "busy"

.field private static final ENTRIES:Ljava/util/ArrayDeque;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayDeque<",
            "Lorg/vekendian/nexus/link/LinkActivity$Entry;",
            ">;"
        }
    .end annotation
.end field

.field static final ERROR:Ljava/lang/String; = "error"

.field static final INTERRUPTED:Ljava/lang/String; = "interrupted"

.field private static final MAX_ENTRIES:I = 0x64

.field private static final MAX_TEXT:I = 0x8000

.field static final OK:Ljava/lang/String; = "ok"

.field static final STUCK:Ljava/lang/String; = "stuck"


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 34
    new-instance v0, Ljava/util/ArrayDeque;

    invoke-direct {v0}, Ljava/util/ArrayDeque;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/link/LinkActivity;->ENTRIES:Ljava/util/ArrayDeque;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 36
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Ljava/lang/String;)Ljava/lang/String;
    .registers 1

    .line 23
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkActivity;->truncate(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$100(Ljava/lang/String;)I
    .registers 1

    .line 23
    invoke-static {p0}, Lorg/vekendian/nexus/link/LinkActivity;->utf8Bytes(Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method static clear()V
    .registers 2

    .line 101
    sget-object v0, Lorg/vekendian/nexus/link/LinkActivity;->ENTRIES:Ljava/util/ArrayDeque;

    monitor-enter v0

    .line 102
    :try_start_3
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    .line 103
    monitor-exit v0

    return-void

    :catchall_8
    move-exception v1

    monitor-exit v0
    :try_end_a
    .catchall {:try_start_3 .. :try_end_a} :catchall_8

    throw v1
.end method

.method static record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .registers 18

    .line 76
    const-string v3, "run"

    const-string v4, ""

    move-wide v0, p0

    move-object v2, p2

    move-object v5, p3

    move-object v6, p4

    move-object v7, p5

    move-wide/from16 v8, p6

    invoke-static/range {v0 .. v9}, Lorg/vekendian/nexus/link/LinkActivity;->record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method static record(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .registers 21

    .line 81
    new-instance v0, Lorg/vekendian/nexus/link/LinkActivity$Entry;

    move-wide v1, p0

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-wide/from16 v9, p8

    invoke-direct/range {v0 .. v10}, Lorg/vekendian/nexus/link/LinkActivity$Entry;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 83
    sget-object p0, Lorg/vekendian/nexus/link/LinkActivity;->ENTRIES:Ljava/util/ArrayDeque;

    monitor-enter p0

    .line 84
    :try_start_14
    invoke-virtual {p0, v0}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    .line 85
    :goto_17
    sget-object p1, Lorg/vekendian/nexus/link/LinkActivity;->ENTRIES:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->size()I

    move-result p2

    const/16 p3, 0x64

    if-le p2, p3, :cond_25

    .line 86
    invoke-virtual {p1}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    goto :goto_17

    .line 88
    :cond_25
    monitor-exit p0

    return-void

    :catchall_27
    move-exception v0

    move-object p1, v0

    monitor-exit p0
    :try_end_2a
    .catchall {:try_start_14 .. :try_end_2a} :catchall_27

    throw p1
.end method

.method static snapshot()Ljava/util/List;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/link/LinkActivity$Entry;",
            ">;"
        }
    .end annotation

    .line 93
    sget-object v0, Lorg/vekendian/nexus/link/LinkActivity;->ENTRIES:Ljava/util/ArrayDeque;

    monitor-enter v0

    .line 94
    :try_start_3
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 95
    invoke-static {v1}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 96
    monitor-exit v0

    return-object v1

    :catchall_d
    move-exception v1

    .line 97
    monitor-exit v0
    :try_end_f
    .catchall {:try_start_3 .. :try_end_f} :catchall_d

    throw v1
.end method

.method private static truncate(Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    if-nez p0, :cond_5

    .line 108
    const-string p0, ""

    return-object p0

    .line 110
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const v1, 0x8000

    if-gt v0, v1, :cond_f

    return-object p0

    .line 113
    :cond_f
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v2, 0x0

    invoke-virtual {p0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\n\u2026 (truncated)"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static utf8Bytes(Ljava/lang/String;)I
    .registers 2

    if-eqz p0, :cond_16

    .line 117
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_9

    goto :goto_16

    .line 121
    :cond_9
    :try_start_9
    const-string v0, "UTF-8"

    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object v0

    array-length p0, v0
    :try_end_10
    .catchall {:try_start_9 .. :try_end_10} :catchall_11

    return p0

    .line 123
    :catchall_11
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p0

    return p0

    :cond_16
    :goto_16
    const/4 p0, 0x0

    return p0
.end method

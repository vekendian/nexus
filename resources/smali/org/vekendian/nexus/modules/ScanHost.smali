.class public final Lorg/vekendian/nexus/modules/ScanHost;
.super Ljava/lang/Object;
.source "ScanHost.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/modules/ScanHost$Job;
    }
.end annotation


# static fields
.field private static final ADDR_FIELD:Ljava/util/regex/Pattern;

.field private static final INSTANCE:Lorg/vekendian/nexus/modules/ScanHost;

.field private static final INT_FIELD:Ljava/util/regex/Pattern;


# instance fields
.field private final jobs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lorg/vekendian/nexus/modules/ScanHost$Job;",
            ">;"
        }
    .end annotation
.end field

.field private final lock:Ljava/lang/Object;

.field private nextId:I


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 25
    new-instance v0, Lorg/vekendian/nexus/modules/ScanHost;

    invoke-direct {v0}, Lorg/vekendian/nexus/modules/ScanHost;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/modules/ScanHost;->INSTANCE:Lorg/vekendian/nexus/modules/ScanHost;

    .line 59
    const-string v0, "\"addr\":(\\d+)"

    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/ScanHost;->ADDR_FIELD:Ljava/util/regex/Pattern;

    .line 60
    const-string v0, "\"(done|total)\":(\\d+)"

    .line 61
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/ScanHost;->INT_FIELD:Ljava/util/regex/Pattern;

    return-void
.end method

.method private constructor <init>()V
    .registers 2

    .line 67
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 63
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost;->lock:Ljava/lang/Object;

    .line 64
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost;->jobs:Ljava/util/Map;

    const/4 v0, 0x1

    .line 65
    iput v0, p0, Lorg/vekendian/nexus/modules/ScanHost;->nextId:I

    return-void
.end method

.method static synthetic access$000(Lorg/vekendian/nexus/modules/ScanHost;Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/Process;)V
    .registers 3

    .line 23
    invoke-direct {p0, p1, p2}, Lorg/vekendian/nexus/modules/ScanHost;->readJob(Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/Process;)V

    return-void
.end method

.method private static flagsFor(Ljava/lang/String;)I
    .registers 3

    .line 245
    const-string v0, "byte"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 p0, 0x1

    return p0

    .line 246
    :cond_a
    const-string v0, "word"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    const/4 p0, 0x2

    return p0

    .line 247
    :cond_14
    const-string v0, "dword"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x4

    if-eqz v0, :cond_1e

    return v1

    .line 248
    :cond_1e
    const-string v0, "float"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_29

    const/16 p0, 0x10

    return p0

    .line 249
    :cond_29
    const-string v0, "qword"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_34

    const/16 p0, 0x20

    return p0

    .line 250
    :cond_34
    const-string v0, "double"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3f

    const/16 p0, 0x40

    return p0

    :cond_3f
    return v1
.end method

.method public static get()Lorg/vekendian/nexus/modules/ScanHost;
    .registers 1

    .line 28
    sget-object v0, Lorg/vekendian/nexus/modules/ScanHost;->INSTANCE:Lorg/vekendian/nexus/modules/ScanHost;

    return-object v0
.end method

.method private onLine(Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/String;)V
    .registers 7

    .line 142
    const-string v0, "\"type\":\"hit\""

    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_39

    .line 143
    sget-object v0, Lorg/vekendian/nexus/modules/ScanHost;->ADDR_FIELD:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p2

    .line 144
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->find()Z

    move-result v0

    if-eqz v0, :cond_9b

    .line 146
    :try_start_15
    invoke-virtual {p2, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    .line 147
    iget-object p2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    monitor-enter p2
    :try_end_20
    .catch Ljava/lang/NumberFormatException; {:try_start_15 .. :try_end_20} :catch_9b

    .line 148
    :try_start_20
    iget-object v2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const v3, 0x30d40

    if-ge v2, v3, :cond_34

    .line 149
    iget-object p1, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 151
    :cond_34
    monitor-exit p2

    goto :goto_9b

    :catchall_36
    move-exception p1

    monitor-exit p2
    :try_end_38
    .catchall {:try_start_20 .. :try_end_38} :catchall_36

    :try_start_38
    throw p1
    :try_end_39
    .catch Ljava/lang/NumberFormatException; {:try_start_38 .. :try_end_39} :catch_9b

    .line 155
    :cond_39
    const-string v0, "\"type\":\"progress\""

    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_6a

    .line 156
    sget-object v0, Lorg/vekendian/nexus/modules/ScanHost;->INT_FIELD:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p2

    .line 157
    :goto_47
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->find()Z

    move-result v0

    if-eqz v0, :cond_9b

    const/4 v0, 0x2

    .line 159
    :try_start_4e
    invoke-virtual {p2, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    .line 160
    const-string v2, "done"

    invoke-virtual {p2, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_65

    .line 161
    iput v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->progressDone:I

    goto :goto_47

    .line 163
    :cond_65
    iput v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->progressTotal:I
    :try_end_67
    .catch Ljava/lang/NumberFormatException; {:try_start_4e .. :try_end_67} :catch_68

    goto :goto_47

    :catch_68
    nop

    goto :goto_47

    .line 168
    :cond_6a
    const-string v0, "\"type\":\"error\""

    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_8f

    .line 169
    const-string v0, "error"

    iput-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    .line 170
    const-string v0, "\"message\":\""

    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v0

    if-ltz v0, :cond_9b

    add-int/lit8 v1, v0, 0xb

    const/16 v2, 0x22

    .line 172
    invoke-virtual {p2, v2, v1}, Ljava/lang/String;->indexOf(II)I

    move-result v2

    if-le v2, v0, :cond_9b

    .line 174
    invoke-virtual {p2, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    return-void

    .line 177
    :cond_8f
    const-string v0, "\"type\":\"done\""

    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p2

    if-eqz p2, :cond_9b

    .line 178
    const-string p2, "done"

    iput-object p2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    :catch_9b
    :cond_9b
    :goto_9b
    return-void
.end method

.method private readJob(Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/Process;)V
    .registers 7

    .line 120
    :try_start_0
    new-instance v0, Ljava/io/BufferedReader;

    new-instance v1, Ljava/io/InputStreamReader;

    .line 121
    invoke-virtual {p2}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    const-string v3, "UTF-8"

    invoke-direct {v1, v2, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 123
    :goto_10
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1e

    .line 124
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p1, v1}, Lorg/vekendian/nexus/modules/ScanHost;->onLine(Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/String;)V
    :try_end_1d
    .catchall {:try_start_0 .. :try_end_1d} :catchall_1e

    goto :goto_10

    .line 129
    :catchall_1e
    :cond_1e
    :try_start_1e
    invoke-virtual {p2}, Ljava/lang/Process;->waitFor()I

    move-result p2

    .line 130
    const-string v0, "running"

    iget-object v1, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5a

    if-nez p2, :cond_31

    .line 131
    const-string v0, "done"

    goto :goto_33

    :cond_31
    const-string v0, "error"

    :goto_33
    iput-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    if-eqz p2, :cond_5a

    .line 132
    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_5a

    .line 133
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "scan exited "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;
    :try_end_52
    .catch Ljava/lang/InterruptedException; {:try_start_1e .. :try_end_52} :catch_53

    goto :goto_5a

    .line 137
    :catch_53
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V

    :cond_5a
    :goto_5a
    return-void
.end method


# virtual methods
.method public cancel(I)Z
    .registers 3

    .line 195
    invoke-virtual {p0, p1}, Lorg/vekendian/nexus/modules/ScanHost;->find(I)Lorg/vekendian/nexus/modules/ScanHost$Job;

    move-result-object p1

    if-eqz p1, :cond_16

    .line 196
    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->process:Ljava/lang/Process;

    if-nez v0, :cond_b

    goto :goto_16

    .line 199
    :cond_b
    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->process:Ljava/lang/Process;

    invoke-virtual {v0}, Ljava/lang/Process;->destroy()V

    .line 200
    const-string v0, "cancelled"

    iput-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    const/4 p1, 0x1

    return p1

    :cond_16
    :goto_16
    const/4 p1, 0x0

    return p1
.end method

.method public find(I)Lorg/vekendian/nexus/modules/ScanHost$Job;
    .registers 4

    .line 189
    iget-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 190
    :try_start_3
    iget-object v1, p0, Lorg/vekendian/nexus/modules/ScanHost;->jobs:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/vekendian/nexus/modules/ScanHost$Job;

    monitor-exit v0

    return-object p1

    :catchall_11
    move-exception p1

    .line 191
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
            "Lorg/vekendian/nexus/modules/ScanHost$Job;",
            ">;"
        }
    .end annotation

    .line 183
    iget-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 184
    :try_start_3
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p0, Lorg/vekendian/nexus/modules/ScanHost;->jobs:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    monitor-exit v0

    return-object v1

    :catchall_10
    move-exception v1

    .line 185
    monitor-exit v0
    :try_end_12
    .catchall {:try_start_3 .. :try_end_12} :catchall_10

    throw v1
.end method

.method public loadIntoGg(Lorg/vekendian/nexus/modules/ScanHost$Job;)Ljava/lang/String;
    .registers 14

    if-nez p1, :cond_5

    .line 207
    const-string p1, "no such scan"

    return-object p1

    .line 209
    :cond_5
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->busyLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 210
    const-string p1, "script-running"

    return-object p1

    .line 213
    :cond_e
    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    monitor-enter v0

    .line 214
    :try_start_11
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 215
    monitor-exit v0
    :try_end_19
    .catchall {:try_start_11 .. :try_end_19} :catchall_b1

    .line 217
    :try_start_19
    const-string v0, "android.ext.Script"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v2, "lua"

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    .line 218
    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v2, 0x0

    .line 219
    :goto_2e
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    if-ge v2, v4, :cond_aa

    .line 220
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v7, "return gg.loadResults({"

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    add-int/lit16 v7, v2, 0x1f4

    .line 221
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    move-result v8

    move v9, v2

    :goto_47
    if-ge v9, v8, :cond_78

    if-le v9, v2, :cond_50

    const/16 v10, 0x2c

    .line 224
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 226
    :cond_50
    const-string v10, "{address="

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    invoke-virtual {v4, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v10, ",flags="

    .line 227
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v10, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->type:Ljava/lang/String;

    invoke-static {v10}, Lorg/vekendian/nexus/modules/ScanHost;->flagsFor(Ljava/lang/String;)I

    move-result v10

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v10, 0x7d

    .line 228
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v9, v9, 0x1

    goto :goto_47

    .line 230
    :cond_78
    const-string v2, "})"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-array v4, v3, [Ljava/lang/Object;

    aput-object v2, v4, v6

    invoke-virtual {v0, v5, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_8e

    .line 232
    const-string v2, ""

    goto :goto_92

    :cond_8e
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 233
    :goto_92
    const-string v4, "true"

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a8

    .line 234
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_a7

    const-string p1, "loadResults failed"
    :try_end_a6
    .catchall {:try_start_19 .. :try_end_a6} :catchall_ab

    return-object p1

    :cond_a7
    return-object v2

    :cond_a8
    move v2, v7

    goto :goto_2e

    :cond_aa
    return-object v5

    :catchall_ab
    move-exception p1

    .line 239
    invoke-static {p1}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :catchall_b1
    move-exception p1

    .line 215
    :try_start_b2
    monitor-exit v0
    :try_end_b3
    .catchall {:try_start_b2 .. :try_end_b3} :catchall_b1

    throw p1
.end method

.method public startScan(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/vekendian/nexus/modules/ScanHost$Job;
    .registers 25

    move-object/from16 v1, p0

    .line 74
    :try_start_2
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->targetPackage()Ljava/lang/String;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_2 .. :try_end_6} :catchall_7

    goto :goto_8

    :catchall_7
    const/4 v0, 0x0

    :goto_8
    const/4 v2, 0x0

    if-nez v0, :cond_d

    const/4 v8, 0x0

    goto :goto_12

    .line 77
    :cond_d
    invoke-static {v0}, Lorg/vekendian/nexus/modules/WatchHost;->pidOfPackage(Ljava/lang/String;)I

    move-result v0

    move v8, v0

    .line 79
    :goto_12
    iget-object v9, v1, Lorg/vekendian/nexus/modules/ScanHost;->lock:Ljava/lang/Object;

    monitor-enter v9

    .line 80
    :try_start_15
    new-instance v3, Lorg/vekendian/nexus/modules/ScanHost$Job;

    iget v4, v1, Lorg/vekendian/nexus/modules/ScanHost;->nextId:I

    add-int/lit8 v0, v4, 0x1

    iput v0, v1, Lorg/vekendian/nexus/modules/ScanHost;->nextId:I

    move-object/from16 v5, p1

    move-object/from16 v6, p2

    move-object/from16 v7, p3

    invoke-direct/range {v3 .. v8}, Lorg/vekendian/nexus/modules/ScanHost$Job;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 81
    iget-object v0, v1, Lorg/vekendian/nexus/modules/ScanHost;->jobs:Ljava/util/Map;

    iget v4, v3, Lorg/vekendian/nexus/modules/ScanHost$Job;->id:I

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v0, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    monitor-exit v9
    :try_end_32
    .catchall {:try_start_15 .. :try_end_32} :catchall_ce

    if-gtz v8, :cond_3d

    .line 84
    const-string v0, "error"

    iput-object v0, v3, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    .line 85
    const-string v0, "target-not-found"

    iput-object v0, v3, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    return-object v3

    .line 88
    :cond_3d
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->binaryFile()Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_c5

    .line 89
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    move-result v4

    if-nez v4, :cond_4b

    goto/16 :goto_c5

    .line 95
    :cond_4b
    :try_start_4b
    new-instance v4, Ljava/lang/ProcessBuilder;

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v10

    const-string v11, "--scan"

    .line 96
    invoke-static {v8}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v12

    if-eqz p4, :cond_63

    .line 97
    invoke-virtual/range {p4 .. p4}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_60

    goto :goto_63

    :cond_60
    move-object/from16 v16, p4

    goto :goto_67

    :cond_63
    :goto_63
    const-string v0, "0"

    move-object/from16 v16, v0

    :goto_67
    if-eqz p5, :cond_73

    .line 98
    invoke-virtual/range {p5 .. p5}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_70

    goto :goto_73

    :cond_70
    move-object/from16 v17, p5

    goto :goto_77

    :cond_73
    :goto_73
    const-string v0, "0"

    move-object/from16 v17, v0

    :goto_77
    const-string v18, "0"

    move-object/from16 v13, p1

    move-object/from16 v14, p2

    move-object/from16 v15, p3

    filled-new-array/range {v10 .. v18}, [Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0}, Ljava/lang/ProcessBuilder;-><init>([Ljava/lang/String;)V

    .line 99
    invoke-virtual {v4, v2}, Ljava/lang/ProcessBuilder;->redirectErrorStream(Z)Ljava/lang/ProcessBuilder;

    .line 100
    invoke-virtual {v4}, Ljava/lang/ProcessBuilder;->start()Ljava/lang/Process;

    move-result-object v0

    .line 101
    iput-object v0, v3, Lorg/vekendian/nexus/modules/ScanHost$Job;->process:Ljava/lang/Process;

    .line 102
    const-string v2, "running"

    iput-object v2, v3, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    .line 104
    new-instance v2, Ljava/lang/Thread;

    new-instance v4, Lorg/vekendian/nexus/modules/ScanHost$1;

    invoke-direct {v4, v1, v3, v0}, Lorg/vekendian/nexus/modules/ScanHost$1;-><init>(Lorg/vekendian/nexus/modules/ScanHost;Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/Process;)V

    const-string v0, "nexus-scan-read"

    invoke-direct {v2, v4, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 109
    invoke-virtual {v2, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 110
    invoke-virtual {v2}, Ljava/lang/Thread;->start()V
    :try_end_a6
    .catchall {:try_start_4b .. :try_end_a6} :catchall_a7

    goto :goto_c4

    :catchall_a7
    move-exception v0

    .line 112
    const-string v2, "error"

    iput-object v2, v3, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    .line 113
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "engine-unavailable: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v3, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    :goto_c4
    return-object v3

    .line 90
    :cond_c5
    :goto_c5
    const-string v0, "unavailable"

    iput-object v0, v3, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    .line 91
    const-string v0, "engine-unavailable: no sidecar binary"

    iput-object v0, v3, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    return-object v3

    :catchall_ce
    move-exception v0

    .line 82
    :try_start_cf
    monitor-exit v9
    :try_end_d0
    .catchall {:try_start_cf .. :try_end_d0} :catchall_ce

    throw v0
.end method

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

    const-string v0, "\"addr\":(\\d+)"

    .line 59
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/ScanHost;->ADDR_FIELD:Ljava/util/regex/Pattern;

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

    const-string v0, "byte"

    .line 248
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 p0, 0x1

    return p0

    :cond_a
    const-string v0, "word"

    .line 249
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    const/4 p0, 0x2

    return p0

    :cond_14
    const-string v0, "dword"

    .line 250
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x4

    if-eqz v0, :cond_1e

    return v1

    :cond_1e
    const-string v0, "float"

    .line 251
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_29

    const/16 p0, 0x10

    return p0

    :cond_29
    const-string v0, "qword"

    .line 252
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_34

    const/16 p0, 0x20

    return p0

    :cond_34
    const-string v0, "double"

    .line 253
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

    const-string v0, "\"type\":\"hit\""

    .line 145
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_39

    .line 146
    sget-object v0, Lorg/vekendian/nexus/modules/ScanHost;->ADDR_FIELD:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p2

    .line 147
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->find()Z

    move-result v0

    if-eqz v0, :cond_9b

    .line 149
    :try_start_15
    invoke-virtual {p2, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0

    .line 150
    iget-object p2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    monitor-enter p2
    :try_end_20
    .catch Ljava/lang/NumberFormatException; {:try_start_15 .. :try_end_20} :catch_9b

    .line 151
    :try_start_20
    iget-object v2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const v3, 0x30d40

    if-ge v2, v3, :cond_34

    .line 152
    iget-object p1, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 154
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

    :cond_39
    const-string v0, "\"type\":\"progress\""

    .line 158
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_6a

    .line 159
    sget-object v0, Lorg/vekendian/nexus/modules/ScanHost;->INT_FIELD:Ljava/util/regex/Pattern;

    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object p2

    .line 160
    :goto_47
    invoke-virtual {p2}, Ljava/util/regex/Matcher;->find()Z

    move-result v0

    if-eqz v0, :cond_9b

    const/4 v0, 0x2

    .line 162
    :try_start_4e
    invoke-virtual {p2, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    const-string v2, "done"

    .line 163
    invoke-virtual {p2, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_65

    .line 164
    iput v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->progressDone:I

    goto :goto_47

    .line 166
    :cond_65
    iput v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->progressTotal:I
    :try_end_67
    .catch Ljava/lang/NumberFormatException; {:try_start_4e .. :try_end_67} :catch_68

    goto :goto_47

    :catch_68
    nop

    goto :goto_47

    :cond_6a
    const-string v0, "\"type\":\"error\""

    .line 171
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_8f

    const-string v0, "error"

    .line 172
    iput-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    const-string v0, "\"message\":\""

    .line 173
    invoke-virtual {p2, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v0

    if-ltz v0, :cond_9b

    const/16 v1, 0x22

    add-int/lit8 v2, v0, 0xb

    .line 175
    invoke-virtual {p2, v1, v2}, Ljava/lang/String;->indexOf(II)I

    move-result v1

    if-le v1, v0, :cond_9b

    .line 177
    invoke-virtual {p2, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    goto :goto_9b

    :cond_8f
    const-string v0, "\"type\":\"done\""

    .line 180
    invoke-virtual {p2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p2

    if-eqz p2, :cond_9b

    const-string p2, "done"

    .line 181
    iput-object p2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    :catch_9b
    :cond_9b
    :goto_9b
    return-void
.end method

.method private readJob(Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/Process;)V
    .registers 7

    .line 123
    :try_start_0
    new-instance v0, Ljava/io/BufferedReader;

    new-instance v1, Ljava/io/InputStreamReader;

    .line 124
    invoke-virtual {p2}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    const-string v3, "UTF-8"

    invoke-direct {v1, v2, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 126
    :goto_10
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1e

    .line 127
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, p1, v1}, Lorg/vekendian/nexus/modules/ScanHost;->onLine(Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/String;)V
    :try_end_1d
    .catchall {:try_start_0 .. :try_end_1d} :catchall_1e

    goto :goto_10

    .line 132
    :catchall_1e
    :cond_1e
    :try_start_1e
    invoke-virtual {p2}, Ljava/lang/Process;->waitFor()I

    move-result p2

    const-string v0, "running"

    .line 133
    iget-object v1, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5a

    if-nez p2, :cond_31

    const-string v0, "done"

    goto :goto_33

    :cond_31
    const-string v0, "error"

    .line 134
    :goto_33
    iput-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    if-eqz p2, :cond_5a

    .line 135
    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_5a

    .line 136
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

    .line 140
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

    .line 198
    invoke-virtual {p0, p1}, Lorg/vekendian/nexus/modules/ScanHost;->find(I)Lorg/vekendian/nexus/modules/ScanHost$Job;

    move-result-object p1

    if-eqz p1, :cond_16

    .line 199
    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->process:Ljava/lang/Process;

    if-nez v0, :cond_b

    goto :goto_16

    .line 202
    :cond_b
    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->process:Ljava/lang/Process;

    invoke-virtual {v0}, Ljava/lang/Process;->destroy()V

    const-string v0, "cancelled"

    .line 203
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

    .line 192
    iget-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 193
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

    .line 194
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

    .line 186
    iget-object v0, p0, Lorg/vekendian/nexus/modules/ScanHost;->lock:Ljava/lang/Object;

    monitor-enter v0

    .line 187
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

    .line 188
    monitor-exit v0
    :try_end_12
    .catchall {:try_start_3 .. :try_end_12} :catchall_10

    throw v1
.end method

.method public loadIntoGg(Lorg/vekendian/nexus/modules/ScanHost$Job;)Ljava/lang/String;
    .registers 14

    if-nez p1, :cond_5

    const-string p1, "no such scan"

    return-object p1

    .line 212
    :cond_5
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->busyLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_e

    const-string p1, "script-running"

    return-object p1

    .line 216
    :cond_e
    iget-object v0, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    monitor-enter v0

    .line 217
    :try_start_11
    new-instance v1, Ljava/util/ArrayList;

    iget-object v2, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->hits:Ljava/util/List;

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 218
    monitor-exit v0
    :try_end_19
    .catchall {:try_start_11 .. :try_end_19} :catchall_b0

    :try_start_19
    const-string v0, "android.ext.Script"

    .line 220
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v2, "lua"

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    .line 221
    invoke-virtual {v0, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    const/4 v2, 0x0

    .line 222
    :goto_2e
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    if-ge v2, v4, :cond_a9

    .line 223
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v7, "return gg.loadResults({"

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    add-int/lit16 v7, v2, 0x1f4

    .line 224
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v8

    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    move-result v8

    move v9, v2

    :goto_47
    if-ge v9, v8, :cond_78

    if-le v9, v2, :cond_50

    const/16 v10, 0x2c

    .line 227
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_50
    const-string v10, "{address="

    .line 229
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Long;->longValue()J

    move-result-wide v10

    invoke-virtual {v4, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v10, ",flags="

    .line 230
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v10, p1, Lorg/vekendian/nexus/modules/ScanHost$Job;->type:Ljava/lang/String;

    invoke-static {v10}, Lorg/vekendian/nexus/modules/ScanHost;->flagsFor(Ljava/lang/String;)I

    move-result v10

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v10, 0x7d

    .line 231
    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v9, v9, 0x1

    goto :goto_47

    :cond_78
    const-string v2, "})"

    .line 233
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-array v2, v3, [Ljava/lang/Object;

    .line 234
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    aput-object v4, v2, v6

    invoke-virtual {v0, v5, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_8e

    const-string v2, ""

    goto :goto_92

    .line 235
    :cond_8e
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    :goto_92
    const-string v4, "true"

    .line 236
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_a7

    .line 237
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result p1

    if-nez p1, :cond_a6

    const-string v2, "loadResults failed"
    :try_end_a6
    .catchall {:try_start_19 .. :try_end_a6} :catchall_aa

    :cond_a6
    return-object v2

    :cond_a7
    move v2, v7

    goto :goto_2e

    :cond_a9
    return-object v5

    :catchall_aa
    move-exception p1

    .line 242
    invoke-static {p1}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :catchall_b0
    move-exception p1

    .line 218
    :try_start_b1
    monitor-exit v0
    :try_end_b2
    .catchall {:try_start_b1 .. :try_end_b2} :catchall_b0

    throw p1
.end method

.method public startScan(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/vekendian/nexus/modules/ScanHost$Job;
    .registers 16

    .line 74
    :try_start_0
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->targetPackage()Ljava/lang/String;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_0 .. :try_end_4} :catchall_5

    goto :goto_6

    :catchall_5
    const/4 v0, 0x0

    :goto_6
    const/4 v1, 0x0

    if-nez v0, :cond_b

    const/4 v0, 0x0

    goto :goto_f

    .line 77
    :cond_b
    invoke-static {v0}, Lorg/vekendian/nexus/modules/WatchHost;->pidOfPackage(Ljava/lang/String;)I

    move-result v0

    .line 79
    :goto_f
    iget-object v8, p0, Lorg/vekendian/nexus/modules/ScanHost;->lock:Ljava/lang/Object;

    monitor-enter v8

    .line 80
    :try_start_12
    new-instance v9, Lorg/vekendian/nexus/modules/ScanHost$Job;

    iget v3, p0, Lorg/vekendian/nexus/modules/ScanHost;->nextId:I

    add-int/lit8 v2, v3, 0x1

    iput v2, p0, Lorg/vekendian/nexus/modules/ScanHost;->nextId:I

    move-object v2, v9

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    move v7, v0

    invoke-direct/range {v2 .. v7}, Lorg/vekendian/nexus/modules/ScanHost$Job;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 81
    iget-object v2, p0, Lorg/vekendian/nexus/modules/ScanHost;->jobs:Ljava/util/Map;

    iget v3, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->id:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v3, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    monitor-exit v8
    :try_end_2e
    .catchall {:try_start_12 .. :try_end_2e} :catchall_d0

    if-gtz v0, :cond_39

    const-string p1, "error"

    .line 84
    iput-object p1, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    const-string p1, "target-not-found"

    .line 85
    iput-object p1, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    return-object v9

    .line 88
    :cond_39
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->binaryFile()Ljava/io/File;

    move-result-object v2

    if-eqz v2, :cond_c7

    .line 89
    invoke-virtual {v2}, Ljava/io/File;->isFile()Z

    move-result v3

    if-nez v3, :cond_47

    goto/16 :goto_c7

    :cond_47
    const/16 v3, 0x8

    :try_start_49
    new-array v3, v3, [Ljava/lang/String;

    const-string v4, "--scan"

    aput-object v4, v3, v1

    .line 96
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    aput-object v0, v3, v1

    const/4 v0, 0x2

    aput-object p1, v3, v0

    const/4 p1, 0x3

    aput-object p2, v3, p1

    const/4 p1, 0x4

    aput-object p3, v3, p1

    const/4 p1, 0x5

    if-eqz p4, :cond_68

    .line 97
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p2

    if-nez p2, :cond_6a

    :cond_68
    const-string p4, "0"

    :cond_6a
    aput-object p4, v3, p1

    const/4 p1, 0x6

    if-eqz p5, :cond_75

    .line 98
    invoke-virtual {p5}, Ljava/lang/String;->length()I

    move-result p2

    if-nez p2, :cond_77

    :cond_75
    const-string p5, "0"

    :cond_77
    aput-object p5, v3, p1

    const/4 p1, 0x7

    const-string p2, "0"

    aput-object p2, v3, p1

    .line 95
    invoke-static {v2, v3}, Lorg/vekendian/nexus/modules/WatchHost;->launchSidecar(Ljava/io/File;[Ljava/lang/String;)Ljava/lang/Process;

    move-result-object p1

    if-nez p1, :cond_8d

    const-string p1, "error"

    .line 100
    iput-object p1, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    const-string p1, "engine-unavailable: could not launch sidecar (root required)"

    .line 101
    iput-object p1, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    return-object v9

    .line 104
    :cond_8d
    iput-object p1, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->process:Ljava/lang/Process;

    const-string p2, "running"

    .line 105
    iput-object p2, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    .line 107
    new-instance p2, Ljava/lang/Thread;

    new-instance p3, Lorg/vekendian/nexus/modules/ScanHost$1;

    invoke-direct {p3, p0, v9, p1}, Lorg/vekendian/nexus/modules/ScanHost$1;-><init>(Lorg/vekendian/nexus/modules/ScanHost;Lorg/vekendian/nexus/modules/ScanHost$Job;Ljava/lang/Process;)V

    const-string p1, "nexus-scan-read"

    invoke-direct {p2, p3, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 112
    invoke-virtual {p2, v1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 113
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V
    :try_end_a5
    .catchall {:try_start_49 .. :try_end_a5} :catchall_a6

    goto :goto_c6

    :catchall_a6
    move-exception p1

    const-string p2, "error"

    .line 115
    iput-object p2, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    .line 116
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "engine-unavailable: "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    :goto_c6
    return-object v9

    :cond_c7
    :goto_c7
    const-string p1, "unavailable"

    .line 90
    iput-object p1, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->status:Ljava/lang/String;

    const-string p1, "engine-unavailable: no sidecar binary"

    .line 91
    iput-object p1, v9, Lorg/vekendian/nexus/modules/ScanHost$Job;->error:Ljava/lang/String;

    return-object v9

    :catchall_d0
    move-exception p1

    .line 82
    :try_start_d1
    monitor-exit v8
    :try_end_d2
    .catchall {:try_start_d1 .. :try_end_d2} :catchall_d0

    throw p1
.end method

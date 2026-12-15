.class public final Lorg/vekendian/nexus/modules/LuaBridge;
.super Ljava/lang/Object;
.source "LuaBridge.java"


# static fields
.field public static final AGENT_PRINCIPAL:Ljava/lang/String; = "agent"

.field static final ERROR_NOT_RUNNING:Ljava/lang/String; = "module system is not running"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static call(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 5

    if-nez p1, :cond_5

    const-string p0, "unknown function"

    return-object p0

    :cond_5
    const/16 v0, 0x2e

    .line 240
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    if-gtz v0, :cond_1f

    .line 242
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "unknown function: nexus."

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1f
    const/4 v1, 0x0

    .line 244
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p0, p1, p2}, Lorg/vekendian/nexus/modules/LuaBridge;->callCategory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static callCategory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 5

    const-string v0, "modules"

    .line 49
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    .line 50
    invoke-static {p1, p2, p3}, Lorg/vekendian/nexus/modules/LuaBridge;->callModules(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_d
    const-string v0, "watch"

    .line 52
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1a

    .line 53
    invoke-static {p1, p2, p3}, Lorg/vekendian/nexus/modules/LuaBridge;->callWatch(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 55
    :cond_1a
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string p1, "unknown function: nexus."

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static callModules(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 7

    .line 145
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object p0

    .line 146
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->executor()Lorg/vekendian/nexus/api/NexusExecutor;

    move-result-object v0

    if-eqz p0, :cond_c1

    if-nez v0, :cond_e

    goto/16 :goto_c1

    :cond_e
    const/16 v1, 0x8

    .line 151
    :try_start_10
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "list"

    .line 152
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_21

    .line 153
    invoke-static {v0}, Lorg/vekendian/nexus/modules/LuaModules;->list(Lorg/vekendian/nexus/api/NexusExecutor;)[Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_21
    if-nez p2, :cond_26

    const-string v2, ""

    goto :goto_2a

    .line 155
    :cond_26
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    .line 156
    :goto_2a
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_b8

    const-string v3, "nil"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3a

    goto/16 :goto_b8

    :cond_3a
    const-string v3, "install"

    .line 159
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_47

    .line 160
    invoke-static {p0, v0, v2}, Lorg/vekendian/nexus/modules/LuaModules;->install(Landroid/content/Context;Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_47
    const-string p0, "spec"

    .line 164
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_54

    .line 165
    invoke-static {v0, v2}, Lorg/vekendian/nexus/modules/LuaModules;->spec(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_54
    const-string p0, "loader"

    .line 167
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_61

    .line 170
    invoke-static {v0, v2}, Lorg/vekendian/nexus/modules/LuaModules;->loader(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_61
    const-string p0, "invoke"

    .line 172
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_6e

    .line 175
    invoke-static {v0, p2}, Lorg/vekendian/nexus/modules/LuaModules;->invoke(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_6e
    const-string p0, "source"

    .line 177
    invoke-virtual {p0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_7b

    .line 178
    invoke-static {v0, v2}, Lorg/vekendian/nexus/modules/LuaModules;->source(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 180
    :cond_7b
    invoke-static {v0, v2}, Lorg/vekendian/nexus/modules/LuaModules;->find(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object p0

    if-nez p0, :cond_93

    .line 182
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string p1, "no module at "

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_93
    const-string p2, "uninstall"

    .line 184
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_a6

    .line 185
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/LuaModules;->uninstall(Lorg/vekendian/nexus/api/NexusExecutor;Lorg/vekendian/nexus/api/ModuleInfo;)Z

    move-result p0

    if-eqz p0, :cond_a3

    const/4 p0, 0x0

    goto :goto_a5

    :cond_a3
    const-string p0, "module could not be removed"

    :goto_a5
    return-object p0

    .line 188
    :cond_a6
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "unknown function: nexus."

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_b8
    :goto_b8
    const-string p0, "missing module path"
    :try_end_ba
    .catchall {:try_start_10 .. :try_end_ba} :catchall_bb

    return-object p0

    :catchall_bb
    move-exception p0

    .line 190
    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_c1
    :goto_c1
    const-string p0, "module system is not running"

    return-object p0
.end method

.method static callWatch(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 10

    .line 68
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object p0

    const/4 v0, 0x6

    .line 70
    :try_start_5
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    if-nez p2, :cond_e

    const-string p2, ""

    goto :goto_12

    .line 71
    :cond_e
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p2

    :goto_12
    const-string v1, "set"

    .line 72
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_58

    .line 73
    invoke-static {p2}, Lorg/vekendian/nexus/modules/LuaBridge;->parseWatchSpec(Ljava/lang/String;)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object p1

    .line 74
    iget-wide p1, p1, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {p0, p1, p2}, Lorg/vekendian/nexus/modules/WatchHost;->start(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object p0

    const-string p1, "running"

    .line 75
    iget-object p2, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_39

    const/4 p1, 0x1

    new-array p1, p1, [Ljava/lang/String;

    .line 76
    invoke-static {p0}, Lorg/vekendian/nexus/modules/LuaBridge;->watchRecord(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object p0

    aput-object p0, p1, v2

    return-object p1

    .line 78
    :cond_39
    iget-object p1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_44

    iget-object p0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    goto :goto_57

    .line 79
    :cond_44
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "watch failed: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    :goto_57
    return-object p0

    :cond_58
    const-string v1, "list"

    .line 81
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_80

    .line 82
    invoke-virtual {p0}, Lorg/vekendian/nexus/modules/WatchHost;->list()Ljava/util/List;

    move-result-object p0

    .line 83
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p1

    new-array p1, p1, [Ljava/lang/String;

    .line 84
    :goto_6a
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p2

    if-ge v2, p2, :cond_7f

    .line 85
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    invoke-static {p2}, Lorg/vekendian/nexus/modules/LuaBridge;->watchRecord(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;

    move-result-object p2

    aput-object p2, p1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_6a

    :cond_7f
    return-object p1

    :cond_80
    const-string v1, "events"

    .line 89
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1
    :try_end_86
    .catch Ljava/lang/IllegalArgumentException; {:try_start_5 .. :try_end_86} :catch_120
    .catchall {:try_start_5 .. :try_end_86} :catchall_11a

    const-string v3, "no watch at "

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    if-eqz v1, :cond_b7

    .line 90
    :try_start_8d
    invoke-static {p2}, Lorg/vekendian/nexus/modules/LuaBridge;->parseWatchId(Ljava/lang/String;)J

    move-result-wide v0

    cmp-long p1, v0, v5

    if-gez p1, :cond_96

    goto :goto_9a

    .line 91
    :cond_96
    invoke-virtual {p0, v0, v1}, Lorg/vekendian/nexus/modules/WatchHost;->find(J)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object v4

    :goto_9a
    if-nez v4, :cond_ac

    .line 93
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 95
    :cond_ac
    invoke-static {v4, v5, v6}, Lorg/vekendian/nexus/modules/WatchHost;->eventsSince(Lorg/vekendian/nexus/modules/WatchHost$Spec;J)Ljava/util/List;

    move-result-object p0

    new-array p1, v2, [Ljava/lang/String;

    .line 96
    invoke-interface {p0, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_b7
    const-string v1, "clear"

    .line 98
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_108

    .line 99
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    if-eqz p1, :cond_ed

    const-string p1, "nil"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_ce

    goto :goto_ed

    .line 105
    :cond_ce
    invoke-static {p2}, Lorg/vekendian/nexus/modules/LuaBridge;->parseWatchId(Ljava/lang/String;)J

    move-result-wide v0

    cmp-long p1, v0, v5

    if-ltz p1, :cond_dd

    .line 106
    invoke-virtual {p0, v0, v1}, Lorg/vekendian/nexus/modules/WatchHost;->clear(J)Z

    move-result p0

    if-eqz p0, :cond_dd

    goto :goto_ec

    :cond_dd
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_ec
    return-object v4

    .line 100
    :cond_ed
    :goto_ed
    invoke-virtual {p0}, Lorg/vekendian/nexus/modules/WatchHost;->list()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_f5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_107

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/vekendian/nexus/modules/WatchHost$Spec;

    .line 101
    iget-wide v0, p2, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {p0, v0, v1}, Lorg/vekendian/nexus/modules/WatchHost;->clear(J)Z

    goto :goto_f5

    :cond_107
    return-object v4

    .line 108
    :cond_108
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "unknown function: nexus."

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_119
    .catch Ljava/lang/IllegalArgumentException; {:try_start_8d .. :try_end_119} :catch_120
    .catchall {:try_start_8d .. :try_end_119} :catchall_11a

    return-object p0

    :catchall_11a
    move-exception p0

    .line 112
    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :catch_120
    move-exception p0

    .line 110
    invoke-virtual {p0}, Ljava/lang/IllegalArgumentException;->getMessage()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static capOf(Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    if-eqz p0, :cond_c

    const-string v0, "watch."

    .line 271
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_c

    const-string p0, "watch.use"

    :cond_c
    return-object p0
.end method

.method public static capabilities()[Ljava/lang/String;
    .registers 1

    .line 284
    sget-object v0, Lorg/vekendian/nexus/modules/PermRules;->CAPABILITIES:[Ljava/lang/String;

    invoke-virtual {v0}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    return-object v0
.end method

.method private static cleanField(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    if-nez p0, :cond_5

    const-string p0, ""

    goto :goto_13

    :cond_5
    const-string v0, "\t"

    const-string v1, " "

    .line 141
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "\n"

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    :goto_13
    return-object p0
.end method

.method public static clearRemembered()V
    .registers 1

    .line 320
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_9

    .line 322
    invoke-static {v0}, Lorg/vekendian/nexus/modules/LuaPerms;->clearRemembered(Landroid/content/Context;)V

    :cond_9
    return-void
.end method

.method public static global(Ljava/lang/String;)Z
    .registers 2

    .line 288
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 289
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/LuaPerms;->global(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_e

    const/4 p0, 0x1

    goto :goto_f

    :cond_e
    const/4 p0, 0x0

    :goto_f
    return p0
.end method

.method public static installBytes([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 12

    .line 215
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    .line 216
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->executor()Lorg/vekendian/nexus/api/NexusExecutor;

    move-result-object v1

    if-eqz v0, :cond_17

    if-nez v1, :cond_d

    goto :goto_17

    :cond_d
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    .line 220
    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/LuaModules;->installBytes(Landroid/content/Context;Lorg/vekendian/nexus/api/NexusExecutor;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_17
    :goto_17
    const-string p0, "module system is not running"

    return-object p0
.end method

.method public static installPath(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 12

    .line 202
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    .line 203
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->executor()Lorg/vekendian/nexus/api/NexusExecutor;

    move-result-object v1

    if-eqz v0, :cond_17

    if-nez v1, :cond_d

    goto :goto_17

    :cond_d
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    .line 207
    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/LuaModules;->install(Landroid/content/Context;Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_17
    :goto_17
    const-string p0, "module system is not running"

    return-object p0
.end method

.method public static migrateBroadGrants()V
    .registers 1

    .line 313
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_9

    .line 315
    invoke-static {v0}, Lorg/vekendian/nexus/modules/LuaPerms;->migrateBroadGrants(Landroid/content/Context;)V

    :cond_9
    return-void
.end method

.method private static parseWatchId(Ljava/lang/String;)J
    .registers 3

    .line 118
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v0
    :try_end_8
    .catchall {:try_start_0 .. :try_end_8} :catchall_9

    return-wide v0

    :catchall_9
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method private static parseWatchSpec(Ljava/lang/String;)Lorg/vekendian/nexus/modules/WatchHost$Spec;
    .registers 11

    .line 125
    invoke-static {p0}, Lorg/vekendian/nexus/modules/WatchSpec;->parse(Ljava/lang/String;)Lorg/vekendian/nexus/modules/WatchSpec$Parsed;

    move-result-object p0

    .line 126
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object v0

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->address:J

    iget-object v3, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->module:Ljava/lang/String;

    iget-wide v4, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->offset:J

    iget-object v6, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->type:Ljava/lang/String;

    iget v7, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->len:I

    iget-boolean v8, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->backtrace:Z

    iget-object v9, p0, Lorg/vekendian/nexus/modules/WatchSpec$Parsed;->mode:Ljava/lang/String;

    invoke-virtual/range {v0 .. v9}, Lorg/vekendian/nexus/modules/WatchHost;->create(JLjava/lang/String;JLjava/lang/String;IZLjava/lang/String;)Lorg/vekendian/nexus/modules/WatchHost$Spec;

    move-result-object p0

    return-object p0
.end method

.method public static permMessage(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    .line 332
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_7

    return-object p2

    .line 336
    :cond_7
    new-instance v1, Ljava/io/File;

    const-string v2, ""

    if-nez p1, :cond_f

    move-object v3, v2

    goto :goto_10

    :cond_f
    move-object v3, p1

    :goto_10
    invoke-direct {v1, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    .line 337
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_21

    if-nez p1, :cond_20

    move-object p1, v2

    :cond_20
    move-object v1, p1

    .line 340
    :cond_21
    invoke-virtual {v0, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x2

    new-array p1, p1, [Ljava/lang/Object;

    const/4 v0, 0x0

    aput-object v1, p1, v0

    const/4 v0, 0x1

    aput-object p2, p1, v0

    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static policy(Ljava/lang/String;Ljava/lang/String;)I
    .registers 3

    const-string v0, "agent"

    .line 256
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 p0, 0x1

    return p0

    .line 259
    :cond_a
    invoke-static {p1}, Lorg/vekendian/nexus/modules/LuaBridge;->capOf(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 260
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_16

    const/4 p0, 0x0

    return p0

    .line 264
    :cond_16
    invoke-static {v0, p0, p1}, Lorg/vekendian/nexus/modules/LuaPerms;->allowed(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static ready()Z
    .registers 1

    .line 226
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_e

    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->executor()Lorg/vekendian/nexus/api/NexusExecutor;

    move-result-object v0

    if-eqz v0, :cond_e

    const/4 v0, 0x1

    goto :goto_f

    :cond_e
    const/4 v0, 0x0

    :goto_f
    return v0
.end method

.method public static remember(Ljava/lang/String;Ljava/lang/String;)V
    .registers 3

    .line 275
    invoke-static {p1}, Lorg/vekendian/nexus/modules/LuaBridge;->capOf(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 276
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_d

    .line 278
    invoke-static {v0, p0, p1}, Lorg/vekendian/nexus/modules/LuaPerms;->remember(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    :cond_d
    return-void
.end method

.method public static scriptOverride(Ljava/lang/String;)Z
    .registers 2

    .line 307
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 308
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/LuaPerms;->anyScriptOverride(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_e

    const/4 p0, 0x1

    goto :goto_f

    :cond_e
    const/4 p0, 0x0

    :goto_f
    return p0
.end method

.method public static setGlobal(Ljava/lang/String;Z)V
    .registers 3

    .line 293
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_9

    .line 295
    invoke-static {v0, p0, p1}, Lorg/vekendian/nexus/modules/LuaPerms;->setGlobal(Landroid/content/Context;Ljava/lang/String;Z)V

    :cond_9
    return-void
.end method

.method private static watchRecord(Lorg/vekendian/nexus/modules/WatchHost$Spec;)Ljava/lang/String;
    .registers 6

    .line 132
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->id:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "\t0x"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->address:J

    invoke-static {v2, v3}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\t"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->module:Ljava/lang/String;

    .line 133
    invoke-static {v3}, Lorg/vekendian/nexus/modules/LuaBridge;->cleanField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->offset:J

    invoke-static {v3, v4}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->type:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->len:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    iget-boolean v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->backtrace:Z

    if-eqz v1, :cond_4c

    const-string v1, "true"

    goto :goto_4e

    :cond_4c
    const-string v1, "false"

    :goto_4e
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->mode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->status:Ljava/lang/String;

    .line 136
    invoke-static {v1}, Lorg/vekendian/nexus/modules/LuaBridge;->cleanField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->hits:J

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->lost:J

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, Lorg/vekendian/nexus/modules/WatchHost$Spec;->error:Ljava/lang/String;

    .line 137
    invoke-static {p0}, Lorg/vekendian/nexus/modules/LuaBridge;->cleanField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

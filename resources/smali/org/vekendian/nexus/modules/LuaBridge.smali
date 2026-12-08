.class public final Lorg/vekendian/nexus/modules/LuaBridge;
.super Ljava/lang/Object;
.source "LuaBridge.java"


# static fields
.field public static final AGENT_PRINCIPAL:Ljava/lang/String; = "agent"

.field static final ERROR_NOT_RUNNING:Ljava/lang/String; = "module system is not running"


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static call(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 5

    if-nez p1, :cond_5

    .line 148
    const-string p0, "unknown function"

    return-object p0

    :cond_5
    const/16 v0, 0x2e

    .line 150
    invoke-virtual {p1, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    if-gtz v0, :cond_1c

    .line 152
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p2, "unknown function: nexus."

    invoke-direct {p0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1c
    const/4 v1, 0x0

    .line 154
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p0, p1, p2}, Lorg/vekendian/nexus/modules/LuaBridge;->callCategory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method static callCategory(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 5

    .line 48
    const-string v0, "modules"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_d

    .line 49
    invoke-static {p1, p2, p3}, Lorg/vekendian/nexus/modules/LuaBridge;->callModules(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 51
    :cond_d
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "unknown function: nexus."

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static callModules(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 9

    const-string p0, "unknown function: nexus."

    const-string v0, "no module at "

    .line 55
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v1

    .line 56
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->executor()Lorg/vekendian/nexus/api/NexusExecutor;

    move-result-object v2

    if-eqz v1, :cond_bb

    if-nez v2, :cond_12

    goto/16 :goto_bb

    :cond_12
    const/16 v3, 0x8

    .line 61
    :try_start_14
    invoke-virtual {p1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    .line 62
    const-string v4, "list"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_25

    .line 63
    invoke-static {v2}, Lorg/vekendian/nexus/modules/LuaModules;->list(Lorg/vekendian/nexus/api/NexusExecutor;)[Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_25
    if-nez p2, :cond_2a

    .line 65
    const-string v4, ""

    goto :goto_2e

    :cond_2a
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    .line 66
    :goto_2e
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-eqz v5, :cond_b2

    const-string v5, "nil"

    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3e

    goto/16 :goto_b2

    .line 69
    :cond_3e
    const-string v5, "install"

    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4b

    .line 70
    invoke-static {v1, v2, v4}, Lorg/vekendian/nexus/modules/LuaModules;->install(Landroid/content/Context;Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 74
    :cond_4b
    const-string v1, "spec"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_58

    .line 75
    invoke-static {v2, v4}, Lorg/vekendian/nexus/modules/LuaModules;->spec(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 77
    :cond_58
    const-string v1, "loader"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_65

    .line 80
    invoke-static {v2, v4}, Lorg/vekendian/nexus/modules/LuaModules;->loader(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 82
    :cond_65
    const-string v1, "invoke"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_72

    .line 85
    invoke-static {v2, p2}, Lorg/vekendian/nexus/modules/LuaModules;->invoke(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 87
    :cond_72
    const-string p2, "source"

    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_7f

    .line 88
    invoke-static {v2, v4}, Lorg/vekendian/nexus/modules/LuaModules;->source(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 90
    :cond_7f
    invoke-static {v2, v4}, Lorg/vekendian/nexus/modules/LuaModules;->find(Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object p2

    if-nez p2, :cond_92

    .line 92
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 94
    :cond_92
    const-string v0, "uninstall"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a5

    .line 95
    invoke-static {v2, p2}, Lorg/vekendian/nexus/modules/LuaModules;->uninstall(Lorg/vekendian/nexus/api/NexusExecutor;Lorg/vekendian/nexus/api/ModuleInfo;)Z

    move-result p0

    if-eqz p0, :cond_a2

    const/4 p0, 0x0

    goto :goto_a4

    .line 96
    :cond_a2
    const-string p0, "module could not be removed"

    :goto_a4
    return-object p0

    .line 98
    :cond_a5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 67
    :cond_b2
    :goto_b2
    const-string p0, "missing module path"
    :try_end_b4
    .catchall {:try_start_14 .. :try_end_b4} :catchall_b5

    return-object p0

    :catchall_b5
    move-exception p0

    .line 100
    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 58
    :cond_bb
    :goto_bb
    const-string p0, "module system is not running"

    return-object p0
.end method

.method public static capabilities()[Ljava/lang/String;
    .registers 1

    .line 187
    sget-object v0, Lorg/vekendian/nexus/modules/PermRules;->CAPABILITIES:[Ljava/lang/String;

    invoke-virtual {v0}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    return-object v0
.end method

.method public static clearRemembered()V
    .registers 1

    .line 223
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_9

    .line 225
    invoke-static {v0}, Lorg/vekendian/nexus/modules/LuaPerms;->clearRemembered(Landroid/content/Context;)V

    :cond_9
    return-void
.end method

.method public static global(Ljava/lang/String;)Z
    .registers 2

    .line 191
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 192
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

    .line 125
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    .line 126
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

    .line 130
    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/LuaModules;->installBytes(Landroid/content/Context;Lorg/vekendian/nexus/api/NexusExecutor;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 128
    :cond_17
    :goto_17
    const-string p0, "module system is not running"

    return-object p0
.end method

.method public static installPath(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .registers 12

    .line 112
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    .line 113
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

    .line 117
    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/LuaModules;->install(Landroid/content/Context;Lorg/vekendian/nexus/api/NexusExecutor;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    .line 115
    :cond_17
    :goto_17
    const-string p0, "module system is not running"

    return-object p0
.end method

.method public static migrateBroadGrants()V
    .registers 1

    .line 216
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_9

    .line 218
    invoke-static {v0}, Lorg/vekendian/nexus/modules/LuaPerms;->migrateBroadGrants(Landroid/content/Context;)V

    :cond_9
    return-void
.end method

.method public static permMessage(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 7

    .line 235
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_7

    return-object p2

    .line 239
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

    .line 240
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_21

    if-nez p1, :cond_20

    move-object p1, v2

    :cond_20
    move-object v1, p1

    .line 243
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

    .line 166
    const-string v0, "agent"

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 p0, 0x1

    return p0

    .line 169
    :cond_a
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_12

    const/4 p0, 0x0

    return p0

    .line 173
    :cond_12
    invoke-static {v0, p0, p1}, Lorg/vekendian/nexus/modules/LuaPerms;->allowed(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static ready()Z
    .registers 1

    .line 136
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

    .line 179
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_9

    .line 181
    invoke-static {v0, p0, p1}, Lorg/vekendian/nexus/modules/LuaPerms;->remember(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    :cond_9
    return-void
.end method

.method public static scriptOverride(Ljava/lang/String;)Z
    .registers 2

    .line 210
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_e

    .line 211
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

    .line 196
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->app()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_9

    .line 198
    invoke-static {v0, p0, p1}, Lorg/vekendian/nexus/modules/LuaPerms;->setGlobal(Landroid/content/Context;Ljava/lang/String;Z)V

    :cond_9
    return-void
.end method

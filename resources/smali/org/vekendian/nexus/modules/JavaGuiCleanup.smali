.class public final Lorg/vekendian/nexus/modules/JavaGuiCleanup;
.super Ljava/lang/Object;
.source "JavaGuiCleanup.java"


# static fields
.field private static volatile activeOwner:Ljava/lang/Object;


# direct methods
.method private constructor <init>()V
    .registers 1

    .line 59
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 2

    .line 57
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->removeView(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method public static begin(Ljava/lang/Object;)V
    .registers 1

    .line 72
    sput-object p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    return-void
.end method

.method private static cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V
    .registers 12

    :try_start_0
    const-string v0, "android.ext.Script"

    .line 112
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 113
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 114
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 118
    monitor-enter v0
    :try_end_11
    .catchall {:try_start_0 .. :try_end_11} :catchall_af

    :try_start_11
    const-string v3, "s2"

    .line 119
    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    .line 120
    instance-of v4, v3, Ljava/util/ArrayList;

    const/4 v5, 0x0

    if-eqz v4, :cond_61

    .line 121
    check-cast v3, Ljava/util/ArrayList;

    .line 122
    new-instance v4, Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 123
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .line 124
    instance-of v7, v6, [Ljava/lang/Object;

    if-eqz v7, :cond_3d

    move-object v7, v6

    check-cast v7, [Ljava/lang/Object;

    goto :goto_3e

    :cond_3d
    move-object v7, v5

    :goto_3e
    if-eqz v7, :cond_4e

    .line 125
    array-length v8, v7

    const/4 v9, 0x2

    if-lt v8, v9, :cond_4e

    invoke-static {v7, p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->ownedBy([Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Thread;)Z

    move-result v8

    if-eqz v8, :cond_4e

    .line 126
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2b

    :cond_4e
    if-eqz v7, :cond_58

    .line 127
    array-length v8, v7

    const/4 v9, 0x3

    if-ge v8, v9, :cond_58

    .line 131
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2b

    .line 133
    :cond_58
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2b

    :cond_5c
    const-string v3, "s2"

    .line 136
    invoke-static {v0, v3, v4}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->setField(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_61
    const-string v3, "s1"

    .line 138
    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    .line 139
    instance-of v4, v3, Ljava/util/ArrayList;

    if-eqz v4, :cond_76

    .line 140
    move-object v4, v3

    check-cast v4, Ljava/util/List;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 141
    check-cast v3, Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 143
    :cond_76
    monitor-exit v0
    :try_end_77
    .catchall {:try_start_11 .. :try_end_77} :catchall_ac

    .line 144
    :try_start_77
    sget-object v0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    if-eq v0, p0, :cond_7d

    if-ne v0, p1, :cond_7f

    .line 146
    :cond_7d
    sput-object v5, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    .line 148
    :cond_7f
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_8c

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_8c

    return-void

    .line 151
    :cond_8c
    new-instance p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;

    invoke-direct {p0, v2, v1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 167
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    if-ne p1, v0, :cond_9f

    .line 168
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    goto :goto_af

    .line 170
    :cond_9f
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_ab
    .catchall {:try_start_77 .. :try_end_ab} :catchall_af

    goto :goto_af

    :catchall_ac
    move-exception p0

    .line 143
    :try_start_ad
    monitor-exit v0
    :try_end_ae
    .catchall {:try_start_ad .. :try_end_ae} :catchall_ac

    :try_start_ae
    throw p0
    :try_end_af
    .catchall {:try_start_ae .. :try_end_af} :catchall_af

    :catchall_af
    :goto_af
    return-void
.end method

.method public static cleanupForScript(Ljava/lang/Object;Ljava/lang/Thread;)V
    .registers 2

    .line 107
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V

    return-void
.end method

.method public static cleanupForThread(Ljava/lang/Thread;)V
    .registers 2

    const/4 v0, 0x0

    .line 102
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V

    return-void
.end method

.method public static currentOwner()Ljava/lang/Object;
    .registers 3

    .line 83
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    .line 84
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    if-eq v1, v2, :cond_f

    return-object v0

    .line 87
    :cond_f
    sget-object v1, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    if-eqz v1, :cond_14

    return-object v1

    :cond_14
    :try_start_14
    const-string v1, "android.ext.MainService"

    .line 92
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "b"

    .line 93
    invoke-static {v1, v2}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1
    :try_end_20
    .catchall {:try_start_14 .. :try_end_20} :catchall_23

    if-eqz v1, :cond_23

    move-object v0, v1

    :catchall_23
    :cond_23
    return-object v0
.end method

.method private static field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 218
    :try_start_1
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0

    const/4 p1, 0x1

    .line 219
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 220
    invoke-virtual {p0, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_d
    .catchall {:try_start_1 .. :try_end_d} :catchall_e

    return-object p0

    :catchall_e
    return-object v0
.end method

.method private static ownedBy([Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Thread;)Z
    .registers 5

    .line 179
    array-length v0, p0

    const/4 v1, 0x3

    if-lt v0, v1, :cond_8

    const/4 v0, 0x2

    aget-object p0, p0, v0

    goto :goto_9

    :cond_8
    const/4 p0, 0x0

    :goto_9
    const/4 v0, 0x1

    if-eqz p0, :cond_32

    if-eq p0, p1, :cond_32

    if-ne p0, p2, :cond_11

    goto :goto_32

    .line 183
    :cond_11
    instance-of p1, p0, Ljava/lang/Thread;

    const/4 p2, 0x0

    if-eqz p1, :cond_2c

    .line 184
    check-cast p0, Ljava/lang/Thread;

    .line 185
    invoke-virtual {p0}, Ljava/lang/Thread;->isAlive()Z

    move-result p1

    if-nez p1, :cond_1f

    return v0

    .line 192
    :cond_1f
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object p1

    if-ne p0, p1, :cond_2a

    goto :goto_2b

    :cond_2a
    const/4 v0, 0x0

    :goto_2b
    return v0

    .line 195
    :cond_2c
    sget-object p1, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    if-eq p0, p1, :cond_31

    goto :goto_32

    :cond_31
    const/4 v0, 0x0

    :cond_32
    :goto_32
    return v0
.end method

.method private static removeView(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 3

    .line 200
    :try_start_0
    instance-of v0, p1, Landroid/view/View;

    if-nez v0, :cond_5

    return-void

    .line 203
    :cond_5
    check-cast p1, Landroid/view/View;

    .line 204
    instance-of v0, p0, Landroid/view/WindowManager;

    if-eqz v0, :cond_11

    .line 205
    check-cast p0, Landroid/view/WindowManager;

    invoke-interface {p0, p1}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V

    goto :goto_1a

    .line 206
    :cond_11
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1a

    .line 207
    check-cast p0, Landroid/view/ViewGroup;

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V
    :try_end_1a
    .catchall {:try_start_0 .. :try_end_1a} :catchall_1a

    :catchall_1a
    :cond_1a
    :goto_1a
    return-void
.end method

.method private static setField(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 228
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0

    const/4 p1, 0x1

    .line 229
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    const/4 p1, 0x0

    .line 230
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_c
    .catchall {:try_start_0 .. :try_end_c} :catchall_c

    :catchall_c
    return-void
.end method

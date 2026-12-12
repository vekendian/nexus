.class public final Lorg/vekendian/nexus/modules/JavaGuiCleanup;
.super Ljava/lang/Object;
.source "JavaGuiCleanup.java"


# static fields
.field private static volatile activeOwner:Ljava/lang/Object;

.field private static final moduleLoaders:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "[",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .registers 1

    .line 75
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleLoaders:Ljava/util/ArrayList;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 60
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 2

    .line 58
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->removeView(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method static synthetic access$100(Ljava/util/List;)V
    .registers 1

    .line 58
    invoke-static {p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->sweepModuleWindows(Ljava/util/List;)V

    return-void
.end method

.method private static application()Landroid/content/Context;
    .registers 5

    const/4 v0, 0x0

    :try_start_1
    const-string v1, "android.app.ActivityThread"

    .line 352
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "currentApplication"

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Class;

    .line 353
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    new-array v2, v3, [Ljava/lang/Object;

    .line 354
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 355
    instance-of v2, v1, Landroid/content/Context;

    if-eqz v2, :cond_1d

    .line 356
    check-cast v1, Landroid/content/Context;
    :try_end_1c
    .catchall {:try_start_1 .. :try_end_1c} :catchall_1d

    return-object v1

    :catchall_1d
    :cond_1d
    return-object v0
.end method

.method public static begin(Ljava/lang/Object;)V
    .registers 1

    .line 84
    sput-object p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    return-void
.end method

.method private static cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V
    .registers 13

    :try_start_0
    const-string v0, "android.ext.Script"

    .line 147
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 148
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 149
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 150
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 154
    monitor-enter v0
    :try_end_16
    .catchall {:try_start_0 .. :try_end_16} :catchall_e7

    :try_start_16
    const-string v4, "s2"

    .line 155
    invoke-static {v0, v4}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    .line 156
    instance-of v5, v4, Ljava/util/ArrayList;

    const/4 v6, 0x0

    if-eqz v5, :cond_66

    .line 157
    check-cast v4, Ljava/util/ArrayList;

    .line 158
    new-instance v5, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 159
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_30
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_61

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 160
    instance-of v8, v7, [Ljava/lang/Object;

    if-eqz v8, :cond_42

    move-object v8, v7

    check-cast v8, [Ljava/lang/Object;

    goto :goto_43

    :cond_42
    move-object v8, v6

    :goto_43
    if-eqz v8, :cond_53

    .line 161
    array-length v9, v8

    const/4 v10, 0x2

    if-lt v9, v10, :cond_53

    invoke-static {v8, p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->ownedBy([Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Thread;)Z

    move-result v9

    if-eqz v9, :cond_53

    .line 162
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_53
    if-eqz v8, :cond_5d

    .line 163
    array-length v9, v8

    const/4 v10, 0x3

    if-ge v9, v10, :cond_5d

    .line 167
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_30

    .line 169
    :cond_5d
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_61
    const-string v4, "s2"

    .line 172
    invoke-static {v0, v4, v5}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->setField(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_66
    const-string v4, "s1"

    .line 174
    invoke-static {v0, v4}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    .line 175
    instance-of v5, v4, Ljava/util/ArrayList;

    if-eqz v5, :cond_7b

    .line 176
    move-object v5, v4

    check-cast v5, Ljava/util/List;

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 177
    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 179
    :cond_7b
    monitor-exit v0
    :try_end_7c
    .catchall {:try_start_16 .. :try_end_7c} :catchall_e4

    .line 183
    :try_start_7c
    const-class v0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;

    monitor-enter v0
    :try_end_7f
    .catchall {:try_start_7c .. :try_end_7f} :catchall_e7

    .line 184
    :try_start_7f
    sget-object v4, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleLoaders:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    :goto_87
    if-ltz v4, :cond_a5

    .line 185
    sget-object v5, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleLoaders:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [Ljava/lang/Object;

    .line 186
    invoke-static {v7, p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->ownedBy([Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Thread;)Z

    move-result v8

    if-eqz v8, :cond_a2

    const/4 v8, 0x0

    .line 187
    aget-object v7, v7, v8

    check-cast v7, Ljava/lang/ClassLoader;

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 188
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_a2
    add-int/lit8 v4, v4, -0x1

    goto :goto_87

    .line 191
    :cond_a5
    monitor-exit v0
    :try_end_a6
    .catchall {:try_start_7f .. :try_end_a6} :catchall_e1

    .line 192
    :try_start_a6
    sget-object v0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    if-eq v0, p0, :cond_ac

    if-ne v0, p1, :cond_ae

    .line 194
    :cond_ac
    sput-object v6, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    .line 196
    :cond_ae
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_c1

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_c1

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_c1

    return-void

    .line 199
    :cond_c1
    new-instance p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;

    invoke-direct {p0, v2, v1, v3}, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 216
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    if-ne p1, v0, :cond_d4

    .line 217
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    goto :goto_e7

    .line 219
    :cond_d4
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-virtual {p1, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_e0
    .catchall {:try_start_a6 .. :try_end_e0} :catchall_e7

    goto :goto_e7

    :catchall_e1
    move-exception p0

    .line 191
    :try_start_e2
    monitor-exit v0
    :try_end_e3
    .catchall {:try_start_e2 .. :try_end_e3} :catchall_e1

    :try_start_e3
    throw p0
    :try_end_e4
    .catchall {:try_start_e3 .. :try_end_e4} :catchall_e7

    :catchall_e4
    move-exception p0

    .line 179
    :try_start_e5
    monitor-exit v0
    :try_end_e6
    .catchall {:try_start_e5 .. :try_end_e6} :catchall_e4

    :try_start_e6
    throw p0
    :try_end_e7
    .catchall {:try_start_e6 .. :try_end_e7} :catchall_e7

    :catchall_e7
    :goto_e7
    return-void
.end method

.method public static cleanupForScript(Ljava/lang/Object;Ljava/lang/Thread;)V
    .registers 2

    .line 142
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V

    return-void
.end method

.method public static cleanupForThread(Ljava/lang/Thread;)V
    .registers 2

    const/4 v0, 0x0

    .line 137
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V

    return-void
.end method

.method public static currentOwner()Ljava/lang/Object;
    .registers 3

    .line 95
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    .line 96
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    if-eq v1, v2, :cond_f

    return-object v0

    .line 99
    :cond_f
    sget-object v1, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    if-eqz v1, :cond_14

    return-object v1

    :cond_14
    :try_start_14
    const-string v1, "android.ext.MainService"

    .line 104
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "b"

    .line 105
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

    .line 366
    :try_start_1
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0

    const/4 p1, 0x1

    .line 367
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 368
    invoke-virtual {p0, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0
    :try_end_d
    .catchall {:try_start_1 .. :try_end_d} :catchall_e

    return-object p0

    :catchall_e
    return-object v0
.end method

.method private static fromModule(Landroid/view/View;Ljava/util/List;I)Z
    .registers 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/List<",
            "Ljava/lang/ClassLoader;",
            ">;I)Z"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p0, :cond_3f

    const/16 v1, 0x40

    if-le p2, v1, :cond_8

    goto :goto_3f

    .line 332
    :cond_8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    const/4 v2, 0x0

    .line 333
    :goto_11
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x1

    if-ge v2, v3, :cond_22

    .line 334
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    if-ne v1, v3, :cond_1f

    return v4

    :cond_1f
    add-int/lit8 v2, v2, 0x1

    goto :goto_11

    .line 338
    :cond_22
    instance-of v1, p0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_3f

    .line 339
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v1, 0x0

    .line 340
    :goto_29
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-ge v1, v2, :cond_3f

    .line 341
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    add-int/lit8 v3, p2, 0x1

    invoke-static {v2, p1, v3}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->fromModule(Landroid/view/View;Ljava/util/List;I)Z

    move-result v2

    if-eqz v2, :cond_3c

    return v4

    :cond_3c
    add-int/lit8 v1, v1, 0x1

    goto :goto_29

    :cond_3f
    :goto_3f
    return v0
.end method

.method private static moduleWindows(Ljava/util/List;)Ljava/util/List;
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/ClassLoader;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation

    .line 304
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :try_start_5
    const-string v1, "android.view.WindowManagerGlobal"

    .line 306
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "getInstance"

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Class;

    .line 307
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v4, 0x0

    new-array v5, v3, [Ljava/lang/Object;

    invoke-virtual {v2, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v4, "mViews"

    .line 308
    invoke-virtual {v1, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    const/4 v4, 0x1

    .line 309
    invoke-virtual {v1, v4}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 310
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 311
    instance-of v2, v1, Ljava/util/List;

    if-nez v2, :cond_2e

    return-object v0

    .line 315
    :cond_2e
    new-instance v2, Ljava/util/ArrayList;

    check-cast v1, Ljava/util/List;

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 316
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_39
    :goto_39
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_56

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 317
    instance-of v4, v2, Landroid/view/View;

    if-eqz v4, :cond_39

    move-object v4, v2

    check-cast v4, Landroid/view/View;

    invoke-static {v4, p0, v3}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->fromModule(Landroid/view/View;Ljava/util/List;I)Z

    move-result v4

    if-eqz v4, :cond_39

    .line 318
    check-cast v2, Landroid/view/View;

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_55
    .catchall {:try_start_5 .. :try_end_55} :catchall_56

    goto :goto_39

    :catchall_56
    :cond_56
    return-object v0
.end method

.method private static ownedBy([Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Thread;)Z
    .registers 5

    .line 228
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

    .line 232
    :cond_11
    instance-of p1, p0, Ljava/lang/Thread;

    const/4 p2, 0x0

    if-eqz p1, :cond_2c

    .line 233
    check-cast p0, Ljava/lang/Thread;

    .line 234
    invoke-virtual {p0}, Ljava/lang/Thread;->isAlive()Z

    move-result p1

    if-nez p1, :cond_1f

    return v0

    .line 241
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

    .line 244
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

.method public static registerModuleLoader(Ljava/lang/ClassLoader;)V
    .registers 8

    if-nez p0, :cond_3

    return-void

    .line 123
    :cond_3
    invoke-static {}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->currentOwner()Ljava/lang/Object;

    move-result-object v0

    .line 124
    const-class v1, Lorg/vekendian/nexus/modules/JavaGuiCleanup;

    monitor-enter v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 125
    :goto_c
    :try_start_c
    sget-object v4, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleLoaders:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v6, 0x2

    if-ge v3, v5, :cond_28

    .line 126
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Ljava/lang/Object;

    .line 127
    aget-object v5, v4, v2

    if-ne v5, p0, :cond_25

    aget-object v4, v4, v6

    if-ne v4, v0, :cond_25

    .line 128
    monitor-exit v1

    return-void

    :cond_25
    add-int/lit8 v3, v3, 0x1

    goto :goto_c

    :cond_28
    const/4 v3, 0x3

    new-array v3, v3, [Ljava/lang/Object;

    aput-object p0, v3, v2

    const/4 p0, 0x0

    const/4 v2, 0x1

    aput-object p0, v3, v2

    aput-object v0, v3, v6

    .line 131
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    monitor-exit v1

    return-void

    :catchall_38
    move-exception p0

    monitor-exit v1
    :try_end_3a
    .catchall {:try_start_c .. :try_end_3a} :catchall_38

    throw p0
.end method

.method private static removeView(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 3

    .line 249
    :try_start_0
    instance-of v0, p1, Landroid/view/View;

    if-nez v0, :cond_5

    return-void

    .line 252
    :cond_5
    check-cast p1, Landroid/view/View;

    .line 253
    instance-of v0, p0, Landroid/view/WindowManager;

    if-eqz v0, :cond_11

    .line 254
    check-cast p0, Landroid/view/WindowManager;

    invoke-interface {p0, p1}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V

    goto :goto_1a

    .line 255
    :cond_11
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1a

    .line 256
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

    .line 376
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0

    const/4 p1, 0x1

    .line 377
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    const/4 p1, 0x0

    .line 378
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_c
    .catchall {:try_start_0 .. :try_end_c} :catchall_c

    :catchall_c
    return-void
.end method

.method private static sweepModuleWindows(Ljava/util/List;)V
    .registers 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/ClassLoader;",
            ">;)V"
        }
    .end annotation

    .line 278
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    .line 282
    :cond_7
    :try_start_7
    invoke-static {}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->application()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_e

    return-void

    :cond_e
    const-string v1, "window"

    .line 286
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_19

    return-void

    .line 290
    :cond_19
    invoke-static {p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleWindows(Ljava/util/List;)Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :catchall_21
    :goto_21
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_31

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/view/View;
    :try_end_2d
    .catchall {:try_start_7 .. :try_end_2d} :catchall_31

    .line 292
    :try_start_2d
    invoke-interface {v0, v1}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V
    :try_end_30
    .catchall {:try_start_2d .. :try_end_30} :catchall_21

    goto :goto_21

    :catchall_31
    :cond_31
    return-void
.end method

.class public final Lorg/vekendian/nexus/modules/JavaGuiCleanup;
.super Ljava/lang/Object;
.source "JavaGuiCleanup.java"


# static fields
.field private static final TEARDOWN:[Ljava/lang/String;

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
    .registers 10

    .line 76
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleLoaders:Ljava/util/ArrayList;

    const-string v1, "hide"

    const-string v2, "dismiss"

    const-string v3, "close"

    const-string v4, "shutdown"

    const-string v5, "stop"

    const-string v6, "dispose"

    const-string v7, "destroy"

    const-string v8, "release"

    const-string v9, "exit"

    .line 267
    filled-new-array/range {v1 .. v9}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->TEARDOWN:[Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 61
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Ljava/lang/Object;Ljava/lang/Object;)V
    .registers 2

    .line 59
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->removeView(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method

.method static synthetic access$100(Ljava/util/List;)V
    .registers 1

    .line 59
    invoke-static {p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->sweepModuleWindows(Ljava/util/List;)V

    return-void
.end method

.method static synthetic access$200(Landroid/view/View;)Z
    .registers 1

    .line 59
    invoke-static {p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->attached(Landroid/view/View;)Z

    move-result p0

    return p0
.end method

.method private static addIdentity(Ljava/util/List;Ljava/lang/Object;)V
    .registers 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 389
    :goto_1
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_11

    .line 390
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, p1, :cond_e

    return-void

    :cond_e
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 394
    :cond_11
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method private static application()Landroid/content/Context;
    .registers 5

    const/4 v0, 0x0

    :try_start_1
    const-string v1, "android.app.ActivityThread"

    .line 492
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "currentApplication"

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Class;

    .line 493
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    new-array v2, v3, [Ljava/lang/Object;

    .line 494
    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 495
    instance-of v2, v1, Landroid/content/Context;

    if-eqz v2, :cond_1d

    .line 496
    check-cast v1, Landroid/content/Context;
    :try_end_1c
    .catchall {:try_start_1 .. :try_end_1c} :catchall_1d

    return-object v1

    :catchall_1d
    :cond_1d
    return-object v0
.end method

.method private static attached(Landroid/view/View;)Z
    .registers 1

    .line 436
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result p0
    :try_end_4
    .catchall {:try_start_0 .. :try_end_4} :catchall_5

    return p0

    .line 438
    :catchall_5
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object p0

    if-eqz p0, :cond_d

    const/4 p0, 0x1

    goto :goto_e

    :cond_d
    const/4 p0, 0x0

    :goto_e
    return p0
.end method

.method public static begin(Ljava/lang/Object;)V
    .registers 1

    .line 85
    sput-object p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    return-void
.end method

.method private static cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V
    .registers 13

    :try_start_0
    const-string v0, "android.ext.Script"

    .line 148
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 149
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 150
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 151
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 155
    monitor-enter v0
    :try_end_16
    .catchall {:try_start_0 .. :try_end_16} :catchall_e7

    :try_start_16
    const-string v4, "s2"

    .line 156
    invoke-static {v0, v4}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    .line 157
    instance-of v5, v4, Ljava/util/ArrayList;

    const/4 v6, 0x0

    if-eqz v5, :cond_66

    .line 158
    check-cast v4, Ljava/util/ArrayList;

    .line 159
    new-instance v5, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-direct {v5, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 160
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_30
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_61

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .line 161
    instance-of v8, v7, [Ljava/lang/Object;

    if-eqz v8, :cond_42

    move-object v8, v7

    check-cast v8, [Ljava/lang/Object;

    goto :goto_43

    :cond_42
    move-object v8, v6

    :goto_43
    if-eqz v8, :cond_53

    .line 162
    array-length v9, v8

    const/4 v10, 0x2

    if-lt v9, v10, :cond_53

    invoke-static {v8, p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->ownedBy([Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Thread;)Z

    move-result v9

    if-eqz v9, :cond_53

    .line 163
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_53
    if-eqz v8, :cond_5d

    .line 164
    array-length v9, v8

    const/4 v10, 0x3

    if-ge v9, v10, :cond_5d

    .line 168
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_30

    .line 170
    :cond_5d
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_30

    :cond_61
    const-string v4, "s2"

    .line 173
    invoke-static {v0, v4, v5}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->setField(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    :cond_66
    const-string v4, "s1"

    .line 175
    invoke-static {v0, v4}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->field(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    .line 176
    instance-of v5, v4, Ljava/util/ArrayList;

    if-eqz v5, :cond_7b

    .line 177
    move-object v5, v4

    check-cast v5, Ljava/util/List;

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 178
    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 180
    :cond_7b
    monitor-exit v0
    :try_end_7c
    .catchall {:try_start_16 .. :try_end_7c} :catchall_e4

    .line 184
    :try_start_7c
    const-class v0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;

    monitor-enter v0
    :try_end_7f
    .catchall {:try_start_7c .. :try_end_7f} :catchall_e7

    .line 185
    :try_start_7f
    sget-object v4, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleLoaders:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v4

    add-int/lit8 v4, v4, -0x1

    :goto_87
    if-ltz v4, :cond_a5

    .line 186
    sget-object v5, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleLoaders:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, [Ljava/lang/Object;

    .line 187
    invoke-static {v7, p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->ownedBy([Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Thread;)Z

    move-result v8

    if-eqz v8, :cond_a2

    const/4 v8, 0x0

    .line 188
    aget-object v7, v7, v8

    check-cast v7, Ljava/lang/ClassLoader;

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 189
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_a2
    add-int/lit8 v4, v4, -0x1

    goto :goto_87

    .line 192
    :cond_a5
    monitor-exit v0
    :try_end_a6
    .catchall {:try_start_7f .. :try_end_a6} :catchall_e1

    .line 193
    :try_start_a6
    sget-object v0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    if-eq v0, p0, :cond_ac

    if-ne v0, p1, :cond_ae

    .line 195
    :cond_ac
    sput-object v6, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    .line 197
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

    .line 200
    :cond_c1
    new-instance p0, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;

    invoke-direct {p0, v2, v1, v3}, Lorg/vekendian/nexus/modules/JavaGuiCleanup$1;-><init>(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    .line 217
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    if-ne p1, v0, :cond_d4

    .line 218
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    goto :goto_e7

    .line 220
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

    .line 192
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

    .line 180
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

    .line 143
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V

    return-void
.end method

.method public static cleanupForThread(Ljava/lang/Thread;)V
    .registers 2

    const/4 v0, 0x0

    .line 138
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->cleanup(Ljava/lang/Object;Ljava/lang/Thread;)V

    return-void
.end method

.method private static collectModuleObjects(Landroid/view/View;Ljava/util/List;ILjava/util/List;)V
    .registers 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/View;",
            "Ljava/util/List<",
            "Ljava/lang/ClassLoader;",
            ">;I",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    if-eqz p0, :cond_6f

    const/16 v0, 0x40

    if-le p2, v0, :cond_7

    goto :goto_6f

    .line 353
    :cond_7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->isModuleClass(Ljava/lang/Class;Ljava/util/List;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_57

    .line 354
    invoke-static {p3, p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->addIdentity(Ljava/util/List;Ljava/lang/Object;)V

    .line 355
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    :goto_1a
    if-eqz v0, :cond_57

    .line 358
    :try_start_1c
    invoke-virtual {v0}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v3
    :try_end_20
    .catchall {:try_start_1c .. :try_end_20} :catchall_52

    .line 362
    array-length v4, v3

    const/4 v5, 0x0

    :goto_22
    if-ge v5, v4, :cond_52

    aget-object v6, v3, v5

    .line 363
    invoke-virtual {v6}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    move-result-object v7

    .line 364
    invoke-virtual {v6}, Ljava/lang/reflect/Field;->isSynthetic()Z

    move-result v8

    if-nez v8, :cond_39

    const-string v8, "this$"

    invoke-virtual {v7, v8}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-nez v7, :cond_39

    goto :goto_4f

    .line 368
    :cond_39
    :try_start_39
    invoke-virtual {v6, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 369
    invoke-virtual {v6, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-eqz v6, :cond_4f

    .line 370
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    invoke-static {v7, p1}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->isModuleClass(Ljava/lang/Class;Ljava/util/List;)Z

    move-result v7

    if-eqz v7, :cond_4f

    .line 371
    invoke-static {p3, v6}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->addIdentity(Ljava/util/List;Ljava/lang/Object;)V
    :try_end_4f
    .catchall {:try_start_39 .. :try_end_4f} :catchall_4f

    :catchall_4f
    :cond_4f
    :goto_4f
    add-int/lit8 v5, v5, 0x1

    goto :goto_22

    .line 355
    :catchall_52
    :cond_52
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0

    goto :goto_1a

    .line 379
    :cond_57
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_6f

    .line 380
    check-cast p0, Landroid/view/ViewGroup;

    .line 381
    :goto_5d
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-ge v1, v0, :cond_6f

    .line 382
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    add-int/lit8 v3, p2, 0x1

    invoke-static {v0, p1, v3, p3}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->collectModuleObjects(Landroid/view/View;Ljava/util/List;ILjava/util/List;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_5d

    :cond_6f
    :goto_6f
    return-void
.end method

.method public static currentOwner()Ljava/lang/Object;
    .registers 3

    .line 96
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    .line 97
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    if-eq v1, v2, :cond_f

    return-object v0

    .line 100
    :cond_f
    sget-object v1, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->activeOwner:Ljava/lang/Object;

    if-eqz v1, :cond_14

    return-object v1

    :cond_14
    :try_start_14
    const-string v1, "android.ext.MainService"

    .line 105
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "b"

    .line 106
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

    .line 506
    :try_start_1
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0

    const/4 p1, 0x1

    .line 507
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 508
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

    .line 472
    :cond_8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    const/4 v2, 0x0

    .line 473
    :goto_11
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x1

    if-ge v2, v3, :cond_22

    .line 474
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    if-ne v1, v3, :cond_1f

    return v4

    :cond_1f
    add-int/lit8 v2, v2, 0x1

    goto :goto_11

    .line 478
    :cond_22
    instance-of v1, p0, Landroid/view/ViewGroup;

    if-eqz v1, :cond_3f

    .line 479
    check-cast p0, Landroid/view/ViewGroup;

    const/4 v1, 0x0

    .line 480
    :goto_29
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-ge v1, v2, :cond_3f

    .line 481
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

.method private static isModuleClass(Ljava/lang/Class;Ljava/util/List;)Z
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/util/List<",
            "Ljava/lang/ClassLoader;",
            ">;)Z"
        }
    .end annotation

    .line 398
    invoke-virtual {p0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p0

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 399
    :goto_6
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_17

    .line 400
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    if-ne p0, v2, :cond_14

    const/4 p0, 0x1

    return p0

    :cond_14
    add-int/lit8 v1, v1, 0x1

    goto :goto_6

    :cond_17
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

    .line 444
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :try_start_5
    const-string v1, "android.view.WindowManagerGlobal"

    .line 446
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "getInstance"

    const/4 v3, 0x0

    new-array v4, v3, [Ljava/lang/Class;

    .line 447
    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    const/4 v4, 0x0

    new-array v5, v3, [Ljava/lang/Object;

    invoke-virtual {v2, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v4, "mViews"

    .line 448
    invoke-virtual {v1, v4}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    const/4 v4, 0x1

    .line 449
    invoke-virtual {v1, v4}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 450
    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 451
    instance-of v2, v1, Ljava/util/List;

    if-nez v2, :cond_2e

    return-object v0

    .line 455
    :cond_2e
    new-instance v2, Ljava/util/ArrayList;

    check-cast v1, Ljava/util/List;

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 456
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_39
    :goto_39
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_56

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 457
    instance-of v4, v2, Landroid/view/View;

    if-eqz v4, :cond_39

    move-object v4, v2

    check-cast v4, Landroid/view/View;

    invoke-static {v4, p0, v3}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->fromModule(Landroid/view/View;Ljava/util/List;I)Z

    move-result v4

    if-eqz v4, :cond_39

    .line 458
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

    .line 229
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

    .line 233
    :cond_11
    instance-of p1, p0, Ljava/lang/Thread;

    const/4 p2, 0x0

    if-eqz p1, :cond_2c

    .line 234
    check-cast p0, Ljava/lang/Thread;

    .line 235
    invoke-virtual {p0}, Ljava/lang/Thread;->isAlive()Z

    move-result p1

    if-nez p1, :cond_1f

    return v0

    .line 242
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

    .line 245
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

    .line 124
    :cond_3
    invoke-static {}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->currentOwner()Ljava/lang/Object;

    move-result-object v0

    .line 125
    const-class v1, Lorg/vekendian/nexus/modules/JavaGuiCleanup;

    monitor-enter v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    .line 126
    :goto_c
    :try_start_c
    sget-object v4, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleLoaders:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v6, 0x2

    if-ge v3, v5, :cond_28

    .line 127
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Ljava/lang/Object;

    .line 128
    aget-object v5, v4, v2

    if-ne v5, p0, :cond_25

    aget-object v4, v4, v6

    if-ne v4, v0, :cond_25

    .line 129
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

    .line 132
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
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

    .line 250
    :try_start_0
    instance-of v0, p1, Landroid/view/View;

    if-nez v0, :cond_5

    return-void

    .line 253
    :cond_5
    check-cast p1, Landroid/view/View;

    .line 254
    instance-of v0, p0, Landroid/view/WindowManager;

    if-eqz v0, :cond_11

    .line 255
    check-cast p0, Landroid/view/WindowManager;

    invoke-interface {p0, p1}, Landroid/view/WindowManager;->removeView(Landroid/view/View;)V

    goto :goto_1a

    .line 256
    :cond_11
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-eqz v0, :cond_1a

    .line 257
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

    .line 516
    :try_start_0
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0

    const/4 p1, 0x1

    .line 517
    invoke-virtual {p0, p1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    const/4 p1, 0x0

    .line 518
    invoke-virtual {p0, p1, p2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_c
    .catchall {:try_start_0 .. :try_end_c} :catchall_c

    :catchall_c
    return-void
.end method

.method private static sweepModuleWindows(Ljava/util/List;)V
    .registers 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/ClassLoader;",
            ">;)V"
        }
    .end annotation

    .line 297
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    return-void

    .line 301
    :cond_7
    :try_start_7
    invoke-static {}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->application()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_e

    return-void

    :cond_e
    const-string v1, "window"

    .line 306
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/WindowManager;

    if-nez v0, :cond_19

    return-void

    .line 310
    :cond_19
    invoke-static {p0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->moduleWindows(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    .line 311
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_24

    return-void

    .line 314
    :cond_24
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 315
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/view/View;

    const/4 v5, 0x0

    .line 316
    invoke-static {v4, p0, v5, v2}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->collectModuleObjects(Landroid/view/View;Ljava/util/List;ILjava/util/List;)V

    goto :goto_2d

    .line 318
    :cond_3e
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_42
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_50

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 319
    invoke-static {v2}, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->teardown(Ljava/lang/Object;)Z

    goto :goto_42

    .line 323
    :cond_50
    new-instance p0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {p0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v2, Lorg/vekendian/nexus/modules/JavaGuiCleanup$2;

    invoke-direct {v2, v1, v0}, Lorg/vekendian/nexus/modules/JavaGuiCleanup$2;-><init>(Ljava/util/List;Landroid/view/WindowManager;)V

    invoke-virtual {p0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_61
    .catchall {:try_start_7 .. :try_end_61} :catchall_61

    :catchall_61
    return-void
.end method

.method private static teardown(Ljava/lang/Object;)Z
    .registers 8

    .line 409
    sget-object v0, Lorg/vekendian/nexus/modules/JavaGuiCleanup;->TEARDOWN:[Ljava/lang/String;

    array-length v1, v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_5
    if-ge v3, v1, :cond_34

    aget-object v4, v0, v3

    .line 412
    :try_start_9
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    new-array v6, v2, [Ljava/lang/Class;

    invoke-virtual {v5, v4, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4
    :try_end_13
    .catch Ljava/lang/NoSuchMethodException; {:try_start_9 .. :try_end_13} :catch_14

    goto :goto_1e

    .line 415
    :catch_14
    :try_start_14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    new-array v6, v2, [Ljava/lang/Class;

    invoke-virtual {v5, v4, v6}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4
    :try_end_1e
    .catch Ljava/lang/NoSuchMethodException; {:try_start_14 .. :try_end_1e} :catch_31

    .line 421
    :goto_1e
    :try_start_1e
    invoke-virtual {v4}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v5

    array-length v5, v5

    if-eqz v5, :cond_26

    goto :goto_31

    :cond_26
    const/4 v0, 0x1

    .line 424
    invoke-virtual {v4, v0}, Ljava/lang/reflect/Method;->setAccessible(Z)V

    new-array v1, v2, [Ljava/lang/Object;

    .line 425
    invoke-virtual {v4, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2f
    .catchall {:try_start_1e .. :try_end_2f} :catchall_30

    return v0

    :catchall_30
    return v2

    :catch_31
    :goto_31
    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :cond_34
    return v2
.end method

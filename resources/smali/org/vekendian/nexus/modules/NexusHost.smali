.class public final Lorg/vekendian/nexus/modules/NexusHost;
.super Ljava/lang/Object;
.source "NexusHost.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;
    }
.end annotation


# static fields
.field private static final I_CARD:I = 0x2

.field private static final I_DESC:I = 0x5

.field private static final I_EMPTY:I = 0x1

.field private static final I_ERROR:I = 0xd

.field private static final I_EXEC:I = 0x7

.field private static final I_FIN:I = 0xb

.field private static final I_IDLE:I = 0x9

.field private static final I_LIST:I = 0x0

.field private static final I_LOADED:I = 0x8

.field private static final I_META:I = 0x4

.field private static final I_REMOVE:I = 0x6

.field private static final I_REMOVE_MSG:I = 0xf

.field private static final I_REMOVE_TITLE:I = 0xe

.field private static final I_RUN:I = 0xa

.field private static final I_STOP:I = 0xc

.field private static final I_TITLE:I = 0x3

.field private static final MODULES_DIR:Ljava/lang/String; = "modules"

.field private static final PICKER_CLASS:Ljava/lang/String; = "org.vekendian.nexus.ModulePicker"

.field private static final PICK_MIME:[Ljava/lang/String;

.field public static final TAG:Ljava/lang/String; = "NexusMod"

.field private static activity:Landroid/app/Activity;

.field private static api:Lorg/vekendian/nexus/modules/ModuleApiImpl;

.field private static app:Landroid/content/Context;

.field private static executor:Lorg/vekendian/nexus/api/NexusExecutor;

.field private static failure:Ljava/lang/String;

.field private static ids:[I

.field private static module:Ljava/lang/Object;

.field private static moduleName:Ljava/lang/String;

.field private static moduleVersion:I

.field private static volatile parallelSearcher:Ljava/lang/Object;

.field private static volatile pending:Landroid/net/Uri;

.field private static rawId:I

.field private static volatile searchParallelButton:Landroid/view/View;

.field private static volatile searchParallelOn:Z

.field private static volatile searchProgressView:Landroid/widget/TextView;

.field private static volatile searchRootView:Landroid/view/View;

.field private static volatile searchSingleButton:Landroid/view/View;

.field private static volatile searchWorkersView:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .registers 4

    .line 78
    const-string v0, "application/java-archive"

    const-string v1, "text/plain"

    const-string v2, "application/octet-stream"

    const-string v3, "application/vnd.android.dex-archive"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->PICK_MIME:[Ljava/lang/String;

    .line 102
    const-string v0, ""

    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->moduleName:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .registers 1

    .line 106
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V
    .registers 4

    .line 60
    invoke-static {p0, p1, p2, p3}, Lorg/vekendian/nexus/modules/NexusHost;->syncPermissionButtons(Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V

    return-void
.end method

.method static synthetic access$100(Landroid/net/Uri;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importUriNow(Landroid/net/Uri;)V

    return-void
.end method

.method static synthetic access$1000(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->freshInfo(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$1100(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->showModuleDetail(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static synthetic access$1200(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    .line 60
    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$1300(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->showModuleSource(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static synthetic access$1400(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->importNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static synthetic access$1500(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .registers 4

    .line 60
    invoke-static {p0, p1, p2, p3}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$1600(Landroid/content/Context;Landroid/app/AlertDialog;)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V

    return-void
.end method

.method static synthetic access$1700(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->importReplaceNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static synthetic access$1802(Z)Z
    .registers 1

    .line 60
    sput-boolean p0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    return p0
.end method

.method static synthetic access$1900()V
    .registers 0

    .line 60
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->updateModeButtons()V

    return-void
.end method

.method static synthetic access$200()Landroid/content/Context;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    return-object v0
.end method

.method static synthetic access$2000()Landroid/widget/TextView;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchWorkersView:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$2100()Landroid/widget/TextView;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchProgressView:Landroid/widget/TextView;

    return-object v0
.end method

.method static synthetic access$2200()V
    .registers 0

    .line 60
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->refreshWorkersSummary()V

    return-void
.end method

.method static synthetic access$2300(Landroid/content/Context;)Ljava/util/List;
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->attachedWorkers(Landroid/content/Context;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$2400(Ljava/lang/Object;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->runParallelSearch(Ljava/lang/Object;)V

    return-void
.end method

.method static synthetic access$2500(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/util/List;Ljava/lang/String;IZIJJ)Ljava/util/TreeSet;
    .registers 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 60
    invoke-static/range {p0 .. p9}, Lorg/vekendian/nexus/modules/NexusHost;->runWorkerSlices(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/util/List;Ljava/lang/String;IZIJJ)Ljava/util/TreeSet;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$302(Ljava/lang/String;)Ljava/lang/String;
    .registers 1

    .line 60
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$400()V
    .registers 0

    .line 60
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->ensureExecutor()V

    return-void
.end method

.method static synthetic access$500()Landroid/app/Activity;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    return-object v0
.end method

.method static synthetic access$502(Landroid/app/Activity;)Landroid/app/Activity;
    .registers 1

    .line 60
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    return-object p0
.end method

.method static synthetic access$600()[I
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    return-object v0
.end method

.method static synthetic access$700(Landroid/app/Activity;[I)V
    .registers 2

    .line 60
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->draw(Landroid/app/Activity;[I)V

    return-void
.end method

.method static synthetic access$800(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 1

    .line 60
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->removeModule(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static synthetic access$900()Lorg/vekendian/nexus/api/NexusExecutor;
    .registers 1

    .line 60
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    return-object v0
.end method

.method private static actionRow(Landroid/content/Context;Landroid/widget/LinearLayout;)Landroid/widget/LinearLayout;
    .registers 5

    .line 1444
    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x0

    .line 1445
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v2, 0x8

    .line 1446
    invoke-static {p0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, v1, p0, v1, v1}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 1447
    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    return-object v0
.end method

.method static activity()Landroid/app/Activity;
    .registers 1

    .line 298
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    return-object v0
.end method

.method static app()Landroid/content/Context;
    .registers 1

    .line 294
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    return-object v0
.end method

.method private static applySystemBars(Landroid/app/Activity;)V
    .registers 5

    .line 270
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-nez v0, :cond_7

    return-void

    .line 274
    :cond_7
    invoke-virtual {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    iget v1, v1, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v1, v1, 0x30

    const/16 v2, 0x20

    if-ne v1, v2, :cond_19

    const/4 v1, 0x1

    goto :goto_1a

    :cond_19
    const/4 v1, 0x0

    .line 277
    :goto_1a
    const-string v2, "nexus_bg"

    if-eqz v1, :cond_22

    const v3, -0xebebea

    goto :goto_25

    :cond_22
    const v3, -0xa0a09

    :goto_25
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 279
    const-string v2, "nexus_surface"

    if-eqz v1, :cond_34

    const v3, -0xe0e0de

    goto :goto_35

    :cond_34
    const/4 v3, -0x1

    :goto_35
    invoke-static {p0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v0, p0}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 281
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p0

    .line 284
    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v0

    if-eqz v1, :cond_49

    and-int/lit16 v0, v0, -0x2011

    goto :goto_4b

    :cond_49
    or-int/lit16 v0, v0, 0x2010

    .line 285
    :goto_4b
    invoke-virtual {p0, v0}, Landroid/view/View;->setSystemUiVisibility(I)V
    :try_end_4e
    .catchall {:try_start_0 .. :try_end_4e} :catchall_4f

    return-void

    :catchall_4f
    move-exception p0

    .line 287
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "system bars failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-void
.end method

.method private static askReplace(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 5

    .line 1555
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    .line 1556
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v0, :cond_14

    if-nez v1, :cond_b

    goto :goto_14

    .line 1561
    :cond_b
    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$19;

    invoke-direct {v2, v1, p1, p0}, Lorg/vekendian/nexus/modules/NexusHost$19;-><init>(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;Landroid/net/Uri;)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void

    :cond_14
    :goto_14
    const/4 p1, 0x0

    .line 1558
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->importNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method private static attachedWorkers(Landroid/content/Context;)Ljava/util/List;
    .registers 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;",
            ">;"
        }
    .end annotation

    .line 1964
    :try_start_0
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->targetPackage()Ljava/lang/String;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_0 .. :try_end_4} :catchall_5

    goto :goto_6

    :catchall_5
    const/4 v0, 0x0

    .line 1967
    :goto_6
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1968
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->discoverFleet(Landroid/content/Context;)Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_13
    :goto_13
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_41

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;

    .line 1969
    iget-boolean v3, v2, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->linkOn:Z

    if-eqz v3, :cond_13

    iget-object v3, v2, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->url:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_2c

    goto :goto_13

    :cond_2c
    if-eqz v0, :cond_3d

    .line 1972
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_3d

    iget-object v3, v2, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->target:Ljava/lang/String;

    .line 1973
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3d

    goto :goto_13

    .line 1976
    :cond_3d
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_41
    return-object v1
.end method

.method public static boot(Landroid/app/Activity;I)V
    .registers 3

    if-nez p0, :cond_3

    return-void

    .line 174
    :cond_3
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-nez v0, :cond_14

    .line 175
    invoke-virtual {p0}, Landroid/app/Activity;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    .line 176
    new-instance v0, Lorg/vekendian/nexus/modules/ModuleApiImpl;

    invoke-direct {v0}, Lorg/vekendian/nexus/modules/ModuleApiImpl;-><init>()V

    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->api:Lorg/vekendian/nexus/modules/ModuleApiImpl;

    .line 178
    :cond_14
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    .line 179
    sput p1, Lorg/vekendian/nexus/modules/NexusHost;->rawId:I

    .line 180
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->applySystemBars(Landroid/app/Activity;)V

    .line 181
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->ensureExecutor()V

    .line 183
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->pending:Landroid/net/Uri;

    if-eqz p0, :cond_28

    const/4 p1, 0x0

    .line 187
    sput-object p1, Lorg/vekendian/nexus/modules/NexusHost;->pending:Landroid/net/Uri;

    .line 188
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importUri(Landroid/net/Uri;)V

    .line 190
    :cond_28
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->powerOn()V

    return-void
.end method

.method private static checkBoxChecked(Landroid/view/View;Ljava/lang/String;)Z
    .registers 2

    .line 2342
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    .line 2343
    instance-of p1, p0, Landroid/widget/CompoundButton;

    if-eqz p1, :cond_12

    check-cast p0, Landroid/widget/CompoundButton;

    .line 2344
    invoke-virtual {p0}, Landroid/widget/CompoundButton;->isChecked()Z

    move-result p0

    if-eqz p0, :cond_12

    const/4 p0, 0x1

    return p0

    :cond_12
    const/4 p0, 0x0

    return p0
.end method

.method private static color(Landroid/content/Context;Ljava/lang/String;)I
    .registers 3

    .line 603
    const-string v0, "color"

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method private static colorValue(Landroid/content/Context;Ljava/lang/String;I)I
    .registers 3

    .line 615
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->color(Landroid/content/Context;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_7

    goto :goto_10

    .line 620
    :cond_7
    :try_start_7
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p0
    :try_end_f
    .catchall {:try_start_7 .. :try_end_f} :catchall_10

    return p0

    :catchall_10
    :goto_10
    return p2
.end method

.method private static detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;
    .registers 5

    .line 1217
    new-instance v0, Landroid/widget/Button;

    invoke-direct {v0, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 1218
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    .line 1219
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setAllCaps(Z)V

    const/16 v1, 0x11

    .line 1220
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setGravity(I)V

    const/16 v1, 0x30

    .line 1221
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setMinimumHeight(I)V

    const/16 v1, 0xc

    .line 1222
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v2, p1, v1, p1}, Landroid/widget/Button;->setPadding(IIII)V

    .line 1223
    const-string p1, "nexus_bg_button"

    const-string v1, "drawable"

    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_38

    .line 1225
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setBackgroundResource(I)V

    const/4 p1, 0x0

    .line 1226
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    .line 1228
    :cond_38
    const-string p1, "nexus_on_orange"

    const v1, -0xe5e5e4

    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {v0, p0}, Landroid/widget/Button;->setTextColor(I)V

    return-object v0
.end method

.method private static detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;
    .registers 8

    .line 1235
    new-instance v0, Landroid/widget/TextView;

    invoke-direct {v0, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    if-nez p1, :cond_9

    .line 1236
    const-string p1, ""

    :cond_9
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    int-to-float p1, p2

    .line 1237
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextSize(F)V

    .line 1238
    invoke-static {p0, p3, p4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    if-eqz p5, :cond_1e

    .line 1240
    sget-object p1, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :cond_1e
    if-eqz p6, :cond_24

    const/4 p1, 0x1

    .line 1243
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 1245
    :cond_24
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    const/4 p2, -0x1

    const/4 p3, -0x2

    invoke-direct {p1, p2, p3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 p2, 0x4

    .line 1248
    invoke-static {p0, p2}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result p0

    iput p0, p1, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 1249
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public static dialogBuilder()Landroid/app/AlertDialog$Builder;
    .registers 2

    .line 496
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_8

    const/4 v0, 0x0

    return-object v0

    .line 497
    :cond_8
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, v0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    return-object v1
.end method

.method public static dialogBuilder(Landroid/content/Context;)Landroid/app/AlertDialog$Builder;
    .registers 2

    if-nez p0, :cond_4

    const/4 p0, 0x0

    return-object p0

    .line 508
    :cond_4
    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->themedContext(Landroid/content/Context;)Landroid/content/Context;

    move-result-object p0

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method private static dialogContext()Landroid/content/Context;
    .registers 1

    .line 478
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-eqz v0, :cond_5

    goto :goto_7

    :cond_5
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    :goto_7
    if-nez v0, :cond_b

    const/4 v0, 0x0

    return-object v0

    .line 479
    :cond_b
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->themedContext(Landroid/content/Context;)Landroid/content/Context;

    move-result-object v0

    return-object v0
.end method

.method static discoverFleet(Landroid/content/Context;)Ljava/util/List;
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;",
            ">;"
        }
    .end annotation

    .line 1926
    const-string v0, ""

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1928
    :try_start_7
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 1930
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/content/pm/PackageManager;->getInstalledPackages(I)Ljava/util/List;

    move-result-object v3

    .line 1931
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :catchall_18
    :cond_18
    :goto_18
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/content/pm/PackageInfo;

    .line 1932
    iget-object v5, v5, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    if-eqz v5, :cond_18

    .line 1933
    const-string v6, "org.vekendian.nexus"

    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_18

    .line 1934
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6
    :try_end_34
    .catchall {:try_start_7 .. :try_end_34} :catchall_8f

    if-eqz v6, :cond_37

    goto :goto_18

    .line 1938
    :cond_37
    :try_start_37
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "content://"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v8, ".fleet"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    .line 1939
    invoke-static {v7}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v7

    const-string v8, "info"

    const/4 v9, 0x0

    .line 1938
    invoke-virtual {v6, v7, v8, v9, v9}, Landroid/content/ContentResolver;->call(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v6

    if-nez v6, :cond_5f

    goto :goto_18

    .line 1944
    :cond_5f
    new-instance v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;

    invoke-direct {v7}, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;-><init>()V

    .line 1945
    iput-object v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->pkg:Ljava/lang/String;

    .line 1946
    const-string v5, "url"

    invoke-virtual {v6, v5, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->url:Ljava/lang/String;

    .line 1947
    const-string v5, "token"

    invoke-virtual {v6, v5, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->token:Ljava/lang/String;

    .line 1948
    const-string v5, "target"

    invoke-virtual {v6, v5, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->target:Ljava/lang/String;

    .line 1949
    const-string v5, "linkOn"

    invoke-virtual {v6, v5, v4}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v5

    if-eqz v5, :cond_88

    const/4 v5, 0x1

    goto :goto_89

    :cond_88
    const/4 v5, 0x0

    :goto_89
    iput-boolean v5, v7, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->linkOn:Z

    .line 1950
    invoke-interface {v1, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_8e
    .catchall {:try_start_37 .. :try_end_8e} :catchall_18

    goto :goto_18

    :catchall_8f
    move-exception p0

    .line 1956
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "discoverFleet failed: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_a5
    return-object v1
.end method

.method private static dp(Landroid/content/Context;I)I
    .registers 2

    int-to-float p1, p1

    .line 721
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    mul-float p1, p1, p0

    const/high16 p0, 0x3f000000    # 0.5f

    add-float/2addr p1, p0

    float-to-int p0, p1

    return p0
.end method

.method private static draw(Landroid/app/Activity;[I)V
    .registers 23

    move-object/from16 v1, p0

    move-object/from16 v4, p1

    const/4 v13, 0x0

    .line 841
    aget v0, v4, v13

    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    .line 842
    instance-of v2, v0, Landroid/view/ViewGroup;

    if-nez v2, :cond_11

    goto/16 :goto_1cb

    .line 845
    :cond_11
    move-object v3, v0

    check-cast v3, Landroid/view/ViewGroup;

    .line 849
    invoke-static {v3}, Lorg/vekendian/nexus/modules/NexusHost;->findScroller(Landroid/view/View;)Landroid/widget/ScrollView;

    move-result-object v14

    if-nez v14, :cond_1c

    const/4 v15, 0x0

    goto :goto_21

    .line 850
    :cond_1c
    invoke-virtual {v14}, Landroid/widget/ScrollView;->getScrollY()I

    move-result v0

    move v15, v0

    .line 851
    :goto_21
    invoke-virtual {v3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 852
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v2

    .line 860
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-eqz v0, :cond_47

    .line 862
    :try_start_2c
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v0
    :try_end_30
    .catchall {:try_start_2c .. :try_end_30} :catchall_31

    goto :goto_48

    :catchall_31
    move-exception v0

    .line 864
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "modules() failed: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_47
    const/4 v0, 0x0

    .line 867
    :goto_48
    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    if-eqz v0, :cond_6b

    .line 869
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_53
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6b

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lorg/vekendian/nexus/api/ModuleInfo;

    .line 870
    invoke-virtual {v7}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v5, v7}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_53

    :cond_6b
    const/4 v6, 0x1

    if-eqz v0, :cond_ea

    .line 874
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    :goto_75
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_ed

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    move-object v12, v10

    check-cast v12, Lorg/vekendian/nexus/api/ModuleInfo;

    add-int/lit8 v16, v7, 0x1

    .line 876
    invoke-virtual {v12}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result v7

    if-ne v7, v6, :cond_8c

    add-int/lit8 v8, v8, 0x1

    :cond_8c
    move/from16 v17, v8

    .line 879
    invoke-virtual {v12}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result v7

    const/4 v8, 0x4

    if-ne v7, v8, :cond_97

    add-int/lit8 v9, v9, 0x1

    :cond_97
    move/from16 v18, v9

    .line 882
    invoke-virtual {v12}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x1

    .line 883
    invoke-static {v1, v12, v5}, Lorg/vekendian/nexus/modules/NexusHost;->moduleMeta(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;Ljava/util/Set;)Ljava/lang/String;

    move-result-object v6

    move-object v9, v5

    move-object v5, v7

    invoke-static {v1, v4, v12}, Lorg/vekendian/nexus/modules/NexusHost;->moduleDesc(Landroid/app/Activity;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;

    move-result-object v7

    const/4 v10, 0x1

    .line 884
    invoke-static {v1, v4, v12}, Lorg/vekendian/nexus/modules/NexusHost;->statusWord(Landroid/content/Context;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;

    move-result-object v8

    move-object v11, v9

    invoke-static {v1, v12}, Lorg/vekendian/nexus/modules/NexusHost;->statusColor(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)I

    move-result v9

    .line 885
    invoke-virtual {v12}, Lorg/vekendian/nexus/api/ModuleInfo;->version()I

    move-result v19

    if-lez v19, :cond_cd

    new-instance v10, Ljava/lang/StringBuilder;

    const/16 v20, 0x0

    const-string v13, "v"

    invoke-direct {v10, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12}, Lorg/vekendian/nexus/api/ModuleInfo;->version()I

    move-result v13

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    goto :goto_d1

    :cond_cd
    const/16 v20, 0x0

    const-string v10, ""

    :goto_d1
    move-object v13, v11

    .line 886
    invoke-static {v12}, Lorg/vekendian/nexus/modules/NexusHost;->iconFor(Lorg/vekendian/nexus/api/ModuleInfo;)I

    move-result v11

    move-object/from16 v19, v0

    const/4 v0, 0x1

    .line 882
    invoke-static/range {v2 .. v12}, Lorg/vekendian/nexus/modules/ModuleCards;->bind(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;[ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILorg/vekendian/nexus/api/ModuleInfo;)V

    move-object/from16 v4, p1

    move-object v5, v13

    move/from16 v7, v16

    move/from16 v8, v17

    move/from16 v9, v18

    move-object/from16 v0, v19

    const/4 v6, 0x1

    const/4 v13, 0x0

    goto :goto_75

    :cond_ea
    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    :cond_ed
    const/4 v0, 0x1

    const/16 v20, 0x0

    .line 892
    aget v2, p1, v0

    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    const/16 v3, 0x8

    if-eqz v2, :cond_13e

    if-nez v7, :cond_117

    .line 894
    sget-object v4, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    if-eqz v4, :cond_117

    .line 895
    instance-of v5, v2, Landroid/widget/TextView;

    if-eqz v5, :cond_117

    .line 896
    move-object v5, v2

    check-cast v5, Landroid/widget/TextView;

    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 897
    const-string v4, "nexus_bad"

    const v6, -0xa3a4

    .line 898
    invoke-static {v1, v4, v6}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v4

    .line 897
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setTextColor(I)V

    goto :goto_135

    .line 899
    :cond_117
    instance-of v4, v2, Landroid/widget/TextView;

    if-eqz v4, :cond_135

    .line 900
    move-object v4, v2

    check-cast v4, Landroid/widget/TextView;

    const-string v5, "nexus_str_no_extensions"

    const-string v6, "No modules yet \u2014 tap + to add one"

    .line 901
    invoke-static {v1, v5, v6}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 900
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 903
    const-string v5, "nexus_text2"

    const v6, -0x575750

    .line 904
    invoke-static {v1, v5, v6}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v5

    .line 903
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_135
    :goto_135
    if-nez v7, :cond_139

    const/4 v4, 0x0

    goto :goto_13b

    :cond_139
    const/16 v4, 0x8

    .line 906
    :goto_13b
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 909
    :cond_13e
    const-string v2, "nexus_extensions_summary"

    .line 910
    const-string v4, "id"

    invoke-static {v1, v2, v4}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    .line 909
    invoke-virtual {v1, v2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v2

    .line 911
    instance-of v5, v2, Landroid/widget/TextView;

    if-eqz v5, :cond_19d

    if-lez v7, :cond_198

    .line 914
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v8, 0x2

    new-array v8, v8, [Ljava/lang/Object;

    aput-object v5, v8, v20

    aput-object v6, v8, v0

    .line 913
    const-string v5, "nexus_str_extensions_summary"

    const-string v6, "%1$d modules \u00b7 %2$d running"

    invoke-static {v1, v5, v6, v8}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    if-lez v9, :cond_18d

    .line 916
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " \u00b7 "

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 917
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-array v0, v0, [Ljava/lang/Object;

    aput-object v5, v0, v20

    .line 916
    const-string v5, "nexus_str_extensions_errors"

    const-string v8, "%1$d errors"

    invoke-static {v1, v5, v8, v0}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 919
    :cond_18d
    move-object v0, v2

    check-cast v0, Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v5, 0x0

    .line 920
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    goto :goto_19e

    :cond_198
    const/4 v5, 0x0

    .line 922
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    goto :goto_19e

    :cond_19d
    const/4 v5, 0x0

    .line 925
    :goto_19e
    const-string v0, "nexus_extensions_retry"

    .line 926
    invoke-static {v1, v0, v4}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    .line 925
    invoke-virtual {v1, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_1bf

    if-nez v7, :cond_1b2

    .line 928
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    if-eqz v1, :cond_1b2

    const/4 v13, 0x0

    goto :goto_1b4

    :cond_1b2
    const/16 v13, 0x8

    :goto_1b4
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 930
    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$9;

    invoke-direct {v1}, Lorg/vekendian/nexus/modules/NexusHost$9;-><init>()V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_1bf
    if-eqz v14, :cond_1cb

    if-lez v15, :cond_1cb

    .line 942
    new-instance v0, Lorg/vekendian/nexus/modules/NexusHost$10;

    invoke-direct {v0, v14, v15}, Lorg/vekendian/nexus/modules/NexusHost$10;-><init>(Landroid/widget/ScrollView;I)V

    invoke-virtual {v14, v0}, Landroid/widget/ScrollView;->post(Ljava/lang/Runnable;)Z

    :cond_1cb
    :goto_1cb
    return-void
.end method

.method private static editText(Landroid/view/View;Ljava/lang/String;)Ljava/lang/String;
    .registers 2

    .line 2319
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    .line 2320
    instance-of p1, p0, Landroid/widget/EditText;

    if-eqz p1, :cond_13

    .line 2321
    check-cast p0, Landroid/widget/EditText;

    .line 2322
    invoke-virtual {p0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p0

    .line 2321
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 2324
    :cond_13
    const-string p0, ""

    return-object p0
.end method

.method private static ensureExecutor()V
    .registers 6

    .line 806
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_92

    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    if-eqz v0, :cond_a

    goto/16 :goto_92

    .line 809
    :cond_a
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-eqz v0, :cond_92

    sget v1, Lorg/vekendian/nexus/modules/NexusHost;->rawId:I

    if-nez v1, :cond_14

    goto/16 :goto_92

    .line 812
    :cond_14
    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/ModuleLoader;->extract(Landroid/content/Context;I)Ljava/io/File;

    move-result-object v0

    if-nez v0, :cond_1f

    .line 814
    const-string v0, "executor asset unavailable"

    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    return-void

    .line 817
    :cond_1f
    new-instance v1, Lorg/vekendian/nexus/modules/ModuleLoader$Meta;

    invoke-direct {v1}, Lorg/vekendian/nexus/modules/ModuleLoader$Meta;-><init>()V

    const/4 v2, 0x1

    .line 818
    new-array v3, v2, [Ljava/lang/String;

    .line 819
    sget-object v4, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    const-class v5, Lorg/vekendian/nexus/modules/NexusHost;

    invoke-virtual {v5}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v5

    invoke-static {v4, v5, v0, v1, v3}, Lorg/vekendian/nexus/modules/ModuleLoader;->load(Landroid/content/Context;Ljava/lang/ClassLoader;Ljava/io/File;Lorg/vekendian/nexus/modules/ModuleLoader$Meta;[Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/4 v4, 0x0

    if-nez v0, :cond_3b

    .line 821
    aget-object v0, v3, v4

    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    return-void

    .line 824
    :cond_3b
    instance-of v5, v0, Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v5, :cond_44

    .line 825
    const-string v0, "entry class does not implement NexusExecutor"

    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    return-void

    .line 828
    :cond_44
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->module:Ljava/lang/Object;

    .line 829
    move-object v5, v0

    check-cast v5, Lorg/vekendian/nexus/api/NexusExecutor;

    sput-object v5, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    .line 830
    iget-object v5, v1, Lorg/vekendian/nexus/modules/ModuleLoader$Meta;->name:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_56

    const-string v5, "Nexus module"

    goto :goto_58

    :cond_56
    iget-object v5, v1, Lorg/vekendian/nexus/modules/ModuleLoader$Meta;->name:Ljava/lang/String;

    :goto_58
    sput-object v5, Lorg/vekendian/nexus/modules/NexusHost;->moduleName:Ljava/lang/String;

    .line 831
    iget v1, v1, Lorg/vekendian/nexus/modules/ModuleLoader$Meta;->version:I

    sput v1, Lorg/vekendian/nexus/modules/NexusHost;->moduleVersion:I

    .line 832
    new-array v1, v2, [Ljava/lang/Class;

    const-class v5, Lorg/vekendian/nexus/api/ModuleApi;

    aput-object v5, v1, v4

    new-array v2, v2, [Ljava/lang/Object;

    sget-object v5, Lorg/vekendian/nexus/modules/NexusHost;->api:Lorg/vekendian/nexus/modules/ModuleApiImpl;

    aput-object v5, v2, v4

    const-string v5, "onLoad"

    invoke-static {v0, v5, v1, v2, v3}, Lorg/vekendian/nexus/modules/ModuleLoader;->call(Ljava/lang/Object;Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;[Ljava/lang/String;)V

    .line 834
    aget-object v0, v3, v4

    if-eqz v0, :cond_75

    .line 835
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    .line 837
    :cond_75
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Module Registry loaded: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->moduleName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " v"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget v1, Lorg/vekendian/nexus/modules/NexusHost;->moduleVersion:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_92
    :goto_92
    return-void
.end method

.method public static executor()Lorg/vekendian/nexus/api/NexusExecutor;
    .registers 1

    .line 308
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    return-object v0
.end method

.method private static findByModuleId(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;
    .registers 5

    .line 1536
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    const/4 v1, 0x0

    if-eqz v0, :cond_2d

    if-nez p0, :cond_8

    goto :goto_2d

    .line 1540
    :cond_8
    :try_start_8
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_2d

    .line 1542
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/vekendian/nexus/api/ModuleInfo;

    .line 1543
    invoke-virtual {v2}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3
    :try_end_2a
    .catchall {:try_start_8 .. :try_end_2a} :catchall_2d

    if-eqz v3, :cond_12

    return-object v2

    :catchall_2d
    :cond_2d
    :goto_2d
    return-object v1
.end method

.method private static findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;
    .registers 4

    .line 2309
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "id"

    invoke-static {v0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_e

    const/4 p0, 0x0

    return-object p0

    .line 2310
    :cond_e
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    return-object p0
.end method

.method private static findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")",
            "Ljava/lang/reflect/Field;"
        }
    .end annotation

    :goto_0
    if-eqz p0, :cond_c

    .line 2351
    :try_start_2
    invoke-virtual {p0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p0
    :try_end_6
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2 .. :try_end_6} :catch_7

    return-object p0

    .line 2349
    :catch_7
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object p0

    goto :goto_0

    :cond_c
    const/4 p0, 0x0

    return-object p0
.end method

.method private static findScroller(Landroid/view/View;)Landroid/widget/ScrollView;
    .registers 3

    const/4 v0, 0x0

    if-nez p0, :cond_5

    move-object p0, v0

    goto :goto_9

    .line 951
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    .line 952
    :goto_9
    instance-of v1, p0, Landroid/view/View;

    if-eqz v1, :cond_1b

    .line 953
    instance-of v1, p0, Landroid/widget/ScrollView;

    if-eqz v1, :cond_14

    .line 954
    check-cast p0, Landroid/widget/ScrollView;

    return-object p0

    .line 956
    :cond_14
    check-cast p0, Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p0

    goto :goto_9

    :cond_1b
    return-object v0
.end method

.method private static footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;
    .registers 5

    .line 714
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    const/4 v1, 0x4

    .line 716
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {v0, v2, v3, p0, v3}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    return-object v0
.end method

.method private static varargs formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    .registers 5

    .line 963
    const-string v0, "string"

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-eqz p1, :cond_d

    .line 966
    :try_start_8
    invoke-virtual {p0, p1, p3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0
    :try_end_c
    .catchall {:try_start_8 .. :try_end_c} :catchall_d

    return-object p0

    .line 970
    :catchall_d
    :cond_d
    sget-object p0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {p0, p2, p3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static freshInfo(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;
    .registers 5

    .line 1198
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    const/4 v1, 0x0

    if-eqz v0, :cond_3f

    if-nez p0, :cond_8

    goto :goto_3f

    .line 1202
    :cond_8
    :try_start_8
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_3f

    .line 1204
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_12
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/vekendian/nexus/api/ModuleInfo;

    .line 1205
    invoke-virtual {v2}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3
    :try_end_26
    .catchall {:try_start_8 .. :try_end_26} :catchall_29

    if-eqz v3, :cond_12

    return-object v2

    :catchall_29
    move-exception p0

    .line 1211
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "freshInfo failed: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_3f
    :goto_3f
    return-object v1
.end method

.method private static iconFor(Lorg/vekendian/nexus/api/ModuleInfo;)I
    .registers 5

    .line 974
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-nez v0, :cond_6

    const/4 p0, 0x0

    return p0

    .line 978
    :cond_6
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v1

    sget-object v2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    const-string v3, "drawable"

    if-eq v1, v2, :cond_20

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object p0

    sget-object v1, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne p0, v1, :cond_19

    goto :goto_20

    .line 981
    :cond_19
    const-string p0, "nexus_ic_code"

    invoke-static {v0, p0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0

    .line 979
    :cond_20
    :goto_20
    const-string p0, "nexus_ic_archive"

    invoke-static {v0, p0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method static idOfPath(Ljava/lang/String;)Ljava/lang/String;
    .registers 3

    if-nez p0, :cond_5

    .line 987
    const-string p0, ""

    return-object p0

    .line 989
    :cond_5
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p0

    .line 990
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    .line 991
    const-string v1, ".lua"

    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2e

    const-string v1, ".jar"

    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2e

    const-string v1, ".dex"

    .line 992
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2d

    goto :goto_2e

    :cond_2d
    return-object p0

    .line 993
    :cond_2e
    :goto_2e
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit8 v0, v0, -0x4

    const/4 v1, 0x0

    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static idOfUri(Landroid/net/Uri;)Ljava/lang/String;
    .registers 9

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 1491
    :try_start_2
    invoke-static {p0}, Landroid/provider/DocumentsContract;->getDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_19

    const/16 v3, 0x3a

    .line 1493
    invoke-virtual {v2, v3}, Ljava/lang/String;->indexOf(I)I

    move-result v3

    if-ltz v3, :cond_16

    add-int/2addr v3, v0

    .line 1494
    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1
    :try_end_15
    .catchall {:try_start_2 .. :try_end_15} :catchall_18

    goto :goto_19

    :cond_16
    move-object v1, v2

    goto :goto_19

    :catchall_18
    nop

    :cond_19
    :goto_19
    if-eqz v1, :cond_21

    .line 1498
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_2f

    .line 1499
    :cond_21
    invoke-virtual {p0}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_2a

    .line 1500
    const-string p0, ""

    goto :goto_2e

    :cond_2a
    invoke-static {p0}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :goto_2e
    move-object v1, p0

    :cond_2f
    const/16 p0, 0x2f

    .line 1502
    invoke-virtual {v1, p0}, Ljava/lang/String;->lastIndexOf(I)I

    move-result p0

    if-ltz p0, :cond_3c

    add-int/2addr p0, v0

    .line 1504
    invoke-virtual {v1, p0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    .line 1506
    :cond_3c
    sget-object p0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v1, p0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    .line 1507
    const-string v2, ".lua"

    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_5b

    const-string v2, ".jar"

    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_5b

    const-string v2, ".dex"

    .line 1508
    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_65

    .line 1509
    :cond_5b
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result p0

    add-int/lit8 p0, p0, -0x4

    invoke-virtual {v1, v3, p0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    .line 1511
    :cond_65
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v2, 0x0

    const/4 v4, 0x0

    .line 1513
    :goto_6c
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v2, v5, :cond_af

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->length()I

    move-result v5

    const/16 v6, 0x30

    if-ge v5, v6, :cond_af

    .line 1514
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v7, 0x61

    if-lt v5, v7, :cond_86

    const/16 v7, 0x7a

    if-le v5, v7, :cond_a8

    :cond_86
    const/16 v7, 0x41

    if-lt v5, v7, :cond_8e

    const/16 v7, 0x5a

    if-le v5, v7, :cond_a8

    :cond_8e
    if-lt v5, v6, :cond_94

    const/16 v6, 0x39

    if-le v5, v6, :cond_a8

    :cond_94
    const/16 v6, 0x2e

    if-eq v5, v6, :cond_a8

    const/16 v6, 0x2d

    if-eq v5, v6, :cond_a8

    const/16 v6, 0x5f

    if-ne v5, v6, :cond_a1

    goto :goto_a8

    :cond_a1
    if-nez v4, :cond_ac

    .line 1521
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v4, 0x1

    goto :goto_ac

    .line 1518
    :cond_a8
    :goto_a8
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v4, 0x0

    :cond_ac
    :goto_ac
    add-int/lit8 v2, v2, 0x1

    goto :goto_6c

    .line 1525
    :cond_af
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 1526
    :goto_b3
    const-string v1, "_"

    invoke-virtual {p0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_f2

    const-string v2, "-"

    invoke-virtual {p0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_f2

    const-string v4, "."

    invoke-virtual {p0, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_cc

    goto :goto_f2

    .line 1529
    :cond_cc
    :goto_cc
    invoke-virtual {p0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_e8

    invoke-virtual {p0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_e8

    invoke-virtual {p0, v4}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_df

    goto :goto_e8

    .line 1532
    :cond_df
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_e7

    const-string p0, "module"

    :cond_e7
    return-object p0

    .line 1530
    :cond_e8
    :goto_e8
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    sub-int/2addr v5, v0

    invoke-virtual {p0, v3, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    goto :goto_cc

    .line 1527
    :cond_f2
    :goto_f2
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    goto :goto_b3
.end method

.method private static importFailed(Ljava/lang/String;)V
    .registers 3

    .line 787
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "import failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 788
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    if-eqz v0, :cond_22

    .line 789
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-nez v1, :cond_1a

    goto :goto_22

    .line 792
    :cond_1a
    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$8;

    invoke-direct {v1, p0}, Lorg/vekendian/nexus/modules/NexusHost$8;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_22
    :goto_22
    return-void
.end method

.method private static importNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 4

    .line 1585
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$20;

    invoke-direct {v1, p0, p1}, Lorg/vekendian/nexus/modules/NexusHost$20;-><init>(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    const-string p0, "NexusModules:replace"

    invoke-direct {v0, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 1590
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method private static importReplaceNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 7

    .line 1594
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_a

    .line 1595
    const-string p0, "executor not loaded"

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    return-void

    :cond_a
    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_16

    .line 1598
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->autostart()Z

    move-result v2

    if-eqz v2, :cond_16

    const/4 v2, 0x1

    goto :goto_17

    :cond_16
    const/4 v2, 0x0

    :goto_17
    if-eqz p1, :cond_22

    .line 1601
    :try_start_19
    sget-object v3, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4}, Lorg/vekendian/nexus/api/NexusExecutor;->remove(Ljava/lang/String;)Z

    .line 1603
    :cond_22
    sget-object v3, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    sget-object v4, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    invoke-interface {v3, v4, p0}, Lorg/vekendian/nexus/api/NexusExecutor;->add(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_32

    .line 1605
    const-string p0, "the picked file is not a loadable module (.lua, .jar or .dex)"

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    return-void

    :cond_32
    if-eqz p1, :cond_4f

    .line 1610
    sget-object p1, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-interface {p1, p0, v2}, Lorg/vekendian/nexus/api/NexusExecutor;->setAutostart(Ljava/lang/String;Z)Z

    .line 1611
    sget-object p1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    const-string v2, "nexus_str_module_updated"

    const-string v3, "Updated %1$s"

    .line 1612
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-array v4, v1, [Ljava/lang/Object;

    aput-object p0, v4, v0

    .line 1611
    invoke-static {p1, v2, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p1, p0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    goto :goto_64

    .line 1614
    :cond_4f
    sget-object p1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    const-string v2, "nexus_str_module_added"

    const-string v3, "Added %1$s"

    .line 1615
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-array v4, v1, [Ljava/lang/Object;

    aput-object p0, v4, v0

    .line 1614
    invoke-static {p1, v2, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p1, p0, v1}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    .line 1617
    :goto_64
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->rerender()V
    :try_end_67
    .catchall {:try_start_19 .. :try_end_67} :catchall_68

    return-void

    :catchall_68
    move-exception p0

    .line 1619
    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    return-void
.end method

.method private static importUri(Landroid/net/Uri;)V
    .registers 3

    .line 733
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_e

    .line 734
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->failure:Ljava/lang/String;

    if-nez p0, :cond_a

    const-string p0, "executor not loaded"

    :cond_a
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    return-void

    .line 739
    :cond_e
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$7;

    invoke-direct {v1, p0}, Lorg/vekendian/nexus/modules/NexusHost$7;-><init>(Landroid/net/Uri;)V

    const-string p0, "NexusModules:import"

    invoke-direct {v0, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 744
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method private static importUriNow(Landroid/net/Uri;)V
    .registers 2

    .line 748
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->probeReadable(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_a

    .line 750
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->importFailed(Ljava/lang/String;)V

    return-void

    .line 753
    :cond_a
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->idOfUri(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->findByModuleId(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object v0

    if-eqz v0, :cond_18

    .line 755
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->askReplace(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void

    :cond_18
    const/4 v0, 0x0

    .line 758
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->importReplaceNow(Landroid/net/Uri;Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method public static installSearchParallel(Ljava/lang/Object;)V
    .registers 6

    if-nez p0, :cond_4

    goto/16 :goto_7d

    .line 1803
    :cond_4
    :try_start_4
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "k"

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/Class;

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, p0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 1804
    instance-of v1, v0, Landroid/view/View;

    if-nez v1, :cond_1b

    goto :goto_7d

    .line 1807
    :cond_1b
    check-cast v0, Landroid/view/View;

    .line 1808
    const-string v1, "nexus_search_mode_row"

    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object v1

    if-nez v1, :cond_26

    goto :goto_7d

    .line 1812
    :cond_26
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->parallelSearcher:Ljava/lang/Object;

    .line 1813
    sput-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchRootView:Landroid/view/View;

    .line 1814
    sput-boolean v2, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    .line 1815
    const-string v3, "nexus_search_workers"

    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object v3

    sput-object v3, Lorg/vekendian/nexus/modules/NexusHost;->searchWorkersView:Landroid/widget/TextView;

    .line 1816
    const-string v3, "nexus_search_progress"

    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;

    move-result-object v3

    sput-object v3, Lorg/vekendian/nexus/modules/NexusHost;->searchProgressView:Landroid/widget/TextView;

    .line 1817
    const-string v3, "F"

    const/4 v4, -0x1

    invoke-static {p0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->readIntField(Ljava/lang/Object;Ljava/lang/String;I)I

    move-result p0

    if-eqz p0, :cond_4b

    const/4 v3, 0x3

    if-ne p0, v3, :cond_49

    goto :goto_4b

    :cond_49
    const/16 v2, 0x8

    .line 1819
    :cond_4b
    :goto_4b
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1820
    const-string p0, "nexus_search_mode_single"

    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    .line 1821
    const-string p0, "nexus_search_mode_parallel"

    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    .line 1822
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->updateModeButtons()V

    .line 1823
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    if-eqz p0, :cond_6f

    .line 1824
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    new-instance v0, Lorg/vekendian/nexus/modules/NexusHost$21;

    invoke-direct {v0}, Lorg/vekendian/nexus/modules/NexusHost$21;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1837
    :cond_6f
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    if-eqz p0, :cond_7d

    .line 1838
    sget-object p0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    new-instance v0, Lorg/vekendian/nexus/modules/NexusHost$22;

    invoke-direct {v0}, Lorg/vekendian/nexus/modules/NexusHost$22;-><init>()V

    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_7d
    .catchall {:try_start_4 .. :try_end_7d} :catchall_7e

    :cond_7d
    :goto_7d
    return-void

    :catchall_7e
    move-exception p0

    .line 1847
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "installSearchParallel failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-void
.end method

.method private static loadHitsIntoPrimary(Landroid/content/Context;Ljava/util/TreeSet;I)V
    .registers 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/TreeSet<",
            "Ljava/lang/Long;",
            ">;I)V"
        }
    .end annotation

    .line 2231
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->busyLabel()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_13

    .line 2232
    const-string p1, "nexus_str_search_no_workers"

    const-string p2, "No workers attached"

    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x2

    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    return-void

    .line 2237
    :cond_13
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const/4 p1, 0x0

    .line 2238
    :goto_19
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    if-ge p1, v1, :cond_6a

    .line 2239
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "return gg.loadResults({"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    add-int/lit16 v2, p1, 0x1f4

    .line 2240
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    move v4, p1

    :goto_31
    if-ge v4, v3, :cond_5c

    if-le v4, p1, :cond_3a

    const/16 v5, 0x2c

    .line 2243
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 2245
    :cond_3a
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Long;

    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    .line 2246
    const-string v7, "{address="

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v5, ",flags="

    .line 2247
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v5, 0x7d

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_31

    .line 2249
    :cond_5c
    const-string p1, "})"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2250
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->scriptLuaString(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move p1, v2

    goto :goto_19

    :cond_6a
    return-void
.end method

.method static log(Ljava/lang/String;)V
    .registers 2

    .line 729
    const-string v0, "NexusMod"

    invoke-static {v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method private static luaString(Ljava/lang/String;)Ljava/lang/String;
    .registers 6

    .line 2295
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x0

    .line 2296
    :goto_8
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0x22

    if-ge v1, v2, :cond_2b

    .line 2297
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x5c

    if-eq v2, v4, :cond_1a

    if-ne v2, v3, :cond_1d

    .line 2299
    :cond_1a
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_1d
    const/16 v3, 0xa

    if-eq v2, v3, :cond_28

    const/16 v3, 0xd

    if-eq v2, v3, :cond_28

    .line 2302
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_28
    add-int/lit8 v1, v1, 0x1

    goto :goto_8

    .line 2305
    :cond_2b
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static markChosen(Landroid/widget/Button;ZI)V
    .registers 4

    const/4 v0, 0x0

    if-eqz p1, :cond_9

    if-eqz p2, :cond_9

    .line 706
    invoke-virtual {p0, v0, v0, p2, v0}, Landroid/widget/Button;->setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V

    return-void

    .line 708
    :cond_9
    invoke-virtual {p0, v0, v0, v0, v0}, Landroid/widget/Button;->setCompoundDrawablesRelativeWithIntrinsicBounds(IIII)V

    return-void
.end method

.method private static moduleDesc(Landroid/app/Activity;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;
    .registers 4

    .line 1090
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_15

    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_15

    .line 1091
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1093
    :cond_15
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object p1

    sget-object v0, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne p1, v0, :cond_26

    .line 1094
    const-string p1, "nexus_str_extension_jar"

    const-string p2, "JAR Module"

    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1096
    :cond_26
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object p1

    sget-object p2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne p1, p2, :cond_37

    .line 1097
    const-string p1, "nexus_str_extension_dex"

    const-string p2, "DEX Module"

    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1099
    :cond_37
    const-string p0, ""

    return-object p0
.end method

.method private static moduleMeta(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;Ljava/util/Set;)Ljava/lang/String;
    .registers 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lorg/vekendian/nexus/api/ModuleInfo;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1007
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_9

    const-string v0, ""

    goto :goto_d

    :cond_9
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v0

    .line 1008
    :goto_d
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->modulesDir()Ljava/lang/String;

    move-result-object v1

    .line 1010
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_20

    .line 1011
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_21

    :cond_20
    move-object v1, v0

    .line 1013
    :goto_21
    const-string v2, "/"

    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_2f

    .line 1014
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_21

    .line 1016
    :cond_2f
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_3e

    .line 1017
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    .line 1020
    :cond_3e
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v0, v2, :cond_4f

    .line 1021
    const-string v0, "nexus_str_extension_jar"

    const-string v2, "JAR Module"

    invoke-static {p0, v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_68

    .line 1022
    :cond_4f
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v0, v2, :cond_60

    .line 1023
    const-string v0, "nexus_str_extension_dex"

    const-string v2, "DEX Module"

    invoke-static {p0, v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_68

    .line 1025
    :cond_60
    const-string v0, "nexus_str_extension_lua"

    const-string v2, "Lua Module"

    invoke-static {p0, v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 1027
    :goto_68
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " \u00b7 "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 1028
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->size()J

    move-result-wide v4

    long-to-double v4, v4

    const-wide/high16 v6, 0x4090000000000000L    # 1024.0

    div-double/2addr v4, v6

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    new-array v5, v3, [Ljava/lang/Object;

    const/4 v6, 0x0

    aput-object v4, v5, v6

    .line 1027
    const-string v4, " \u00b7 %.1f KB"

    invoke-static {v1, v4, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 1029
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->autostart()Z

    move-result v2

    if-eqz v2, :cond_b8

    .line 1030
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "nexus_str_extension_autostart"

    const-string v4, "autostart"

    invoke-static {p0, v1, v4}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 1032
    :cond_b8
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->dependsOn()[Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_149

    .line 1033
    array-length v2, p1

    if-lez v2, :cond_149

    .line 1034
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 1035
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 1036
    array-length v5, p1

    const/4 v7, 0x0

    :goto_cd
    if-ge v7, v5, :cond_f7

    aget-object v8, p1, v7

    .line 1037
    const-string v9, ", "

    if-eqz p2, :cond_e8

    invoke-interface {p2, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_e8

    .line 1038
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result v10

    if-lez v10, :cond_e4

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1039
    :cond_e4
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_f4

    .line 1041
    :cond_e8
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    move-result v10

    if-lez v10, :cond_f1

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1042
    :cond_f1
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_f4
    add-int/lit8 v7, v7, 0x1

    goto :goto_cd

    .line 1045
    :cond_f7
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    move-result p1

    if-lez p1, :cond_120

    .line 1046
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1048
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    new-array v0, v3, [Ljava/lang/Object;

    aput-object p2, v0, v6

    .line 1046
    const-string p2, "nexus_str_extension_missing"

    const-string v1, "missing %1$s"

    invoke-static {p0, p2, v1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1049
    :cond_120
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->length()I

    move-result p1

    if-lez p1, :cond_149

    .line 1050
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1052
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    new-array v0, v3, [Ljava/lang/Object;

    aput-object p2, v0, v6

    .line 1050
    const-string p2, "nexus_str_extension_needs"

    const-string v1, "needs %1$s"

    invoke-static {p0, p2, v1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_149
    return-object v1
.end method

.method static modulesDir()Ljava/lang/String;
    .registers 3

    .line 725
    new-instance v0, Ljava/io/File;

    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v1

    const-string v2, "modules"

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method static onModuleClicked(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 2

    if-nez p0, :cond_3

    return-void

    .line 1193
    :cond_3
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->freshInfo(Ljava/lang/String;)Lorg/vekendian/nexus/api/ModuleInfo;

    move-result-object v0

    if-eqz v0, :cond_e

    move-object p0, v0

    .line 1194
    :cond_e
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->showModuleDetail(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method static onRemoveClicked(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 7

    if-nez p0, :cond_3

    return-void

    .line 1160
    :cond_3
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    .line 1161
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    if-eqz v0, :cond_5f

    if-nez v1, :cond_c

    goto :goto_5f

    .line 1166
    :cond_c
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_16

    .line 1168
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->removeModule(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void

    .line 1171
    :cond_16
    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, v0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const/16 v3, 0xe

    aget v3, v1, v3

    .line 1172
    invoke-virtual {v2, v3}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    move-result-object v2

    const/16 v3, 0xf

    aget v1, v1, v3

    .line 1174
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_32

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v3

    goto :goto_36

    :cond_32
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v3

    :goto_36
    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v3, v4, v5

    .line 1173
    invoke-virtual {v0, v1, v4}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$12;

    invoke-direct {v2, p0}, Lorg/vekendian/nexus/modules/NexusHost$12;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;)V

    const p0, 0x104000a

    .line 1175
    invoke-virtual {v1, p0, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    const/high16 v1, 0x1040000

    const/4 v2, 0x0

    .line 1181
    invoke-virtual {p0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 1182
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p0

    .line 1183
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V

    return-void

    .line 1163
    :cond_5f
    :goto_5f
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->removeModule(Lorg/vekendian/nexus/api/ModuleInfo;)V

    return-void
.end method

.method public static park(Landroid/net/Uri;)V
    .registers 3

    .line 159
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->pending:Landroid/net/Uri;

    if-eqz p0, :cond_15

    .line 161
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "parked "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_15
    return-void
.end method

.method public static parkFromActivity(Landroid/app/Activity;Landroid/net/Uri;)V
    .registers 4

    if-eqz p1, :cond_23

    if-eqz p0, :cond_23

    .line 148
    :try_start_4
    invoke-virtual {p0}, Landroid/app/Activity;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V
    :try_end_c
    .catchall {:try_start_4 .. :try_end_c} :catchall_d

    goto :goto_23

    :catchall_d
    move-exception p0

    .line 151
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "persistable grant refused at pick: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 154
    :cond_23
    :goto_23
    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->park(Landroid/net/Uri;)V

    return-void
.end method

.method private static parseLongOr(Ljava/lang/String;J)J
    .registers 3

    if-nez p0, :cond_3

    goto :goto_c

    .line 2288
    :cond_3
    :try_start_3
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide p0
    :try_end_b
    .catchall {:try_start_3 .. :try_end_b} :catchall_c

    return-wide p0

    :catchall_c
    :goto_c
    return-wide p1
.end method

.method private static permissionButton(Landroid/content/Context;I)Landroid/widget/Button;
    .registers 3

    const/4 v0, 0x1

    .line 639
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object p0

    return-object p0
.end method

.method private static permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;
    .registers 6

    .line 643
    new-instance v0, Landroid/widget/Button;

    invoke-direct {v0, p0}, Landroid/widget/Button;-><init>(Landroid/content/Context;)V

    .line 644
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setText(I)V

    const/4 p1, 0x0

    .line 645
    invoke-virtual {v0, p1}, Landroid/widget/Button;->setAllCaps(Z)V

    const/16 v1, 0x11

    .line 646
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setGravity(I)V

    const/16 v1, 0x58

    .line 647
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setMinWidth(I)V

    .line 648
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setMinimumWidth(I)V

    const/16 v1, 0x30

    .line 649
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setMinimumHeight(I)V

    const/16 v1, 0xa

    .line 650
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    invoke-virtual {v0, v2, p1, v1, p1}, Landroid/widget/Button;->setPadding(IIII)V

    if-eqz p2, :cond_3c

    .line 651
    const-string v1, "nexus_bg_choice"

    goto :goto_3e

    :cond_3c
    const-string v1, "nexus_bg_button"

    :goto_3e
    const-string v2, "drawable"

    invoke-static {p0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_49

    .line 654
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setBackgroundResource(I)V

    :cond_49
    const/4 v1, 0x0

    .line 659
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    if-eqz p2, :cond_65

    .line 661
    const-string p2, "nexus_choice_text"

    const-string v1, "color"

    invoke-static {p0, p2, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    if-eqz p2, :cond_71

    .line 663
    invoke-virtual {v0}, Landroid/widget/Button;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p2}, Landroid/content/res/Resources;->getColorStateList(I)Landroid/content/res/ColorStateList;

    move-result-object p2

    invoke-virtual {v0, p2}, Landroid/widget/Button;->setTextColor(Landroid/content/res/ColorStateList;)V

    goto :goto_71

    .line 667
    :cond_65
    const-string p2, "nexus_on_orange"

    const v1, -0xe5e5e4

    invoke-static {p0, p2, v1}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p2

    invoke-virtual {v0, p2}, Landroid/widget/Button;->setTextColor(I)V

    .line 669
    :cond_71
    :goto_71
    new-instance p2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {p2, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    const/4 v1, 0x6

    .line 672
    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result p0

    invoke-virtual {p2, p0, p1, p1, p1}, Landroid/widget/LinearLayout$LayoutParams;->setMargins(IIII)V

    .line 673
    invoke-virtual {v0, p2}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0
.end method

.method public static permissions(Landroid/content/Context;[I)V
    .registers 20

    move-object/from16 v0, p1

    .line 322
    const-string v1, ""

    if-eqz p0, :cond_1f7

    if-eqz v0, :cond_1f7

    array-length v2, v0

    const/16 v3, 0xb

    if-ge v2, v3, :cond_f

    goto/16 :goto_1f7

    .line 325
    :cond_f
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v6

    if-nez v6, :cond_1b

    .line 327
    const-string v0, "permissions dialog needs a running Nexus host"

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-void

    .line 331
    :cond_1b
    :try_start_1b
    invoke-static {}, Lorg/vekendian/nexus/modules/LuaBridge;->migrateBroadGrants()V

    .line 332
    invoke-static {}, Lorg/vekendian/nexus/modules/LuaBridge;->capabilities()[Ljava/lang/String;

    move-result-object v7

    .line 333
    array-length v2, v7

    new-array v8, v2, [Landroid/widget/Button;

    .line 334
    array-length v2, v7

    new-array v9, v2, [Landroid/widget/Button;

    const/4 v2, 0x1

    .line 335
    new-array v3, v2, [Landroid/app/AlertDialog;

    .line 337
    new-instance v10, Landroid/widget/LinearLayout;

    invoke-direct {v10, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 338
    invoke-virtual {v10, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v4, 0x14

    .line 339
    invoke-static {v6, v4}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v5

    const/16 v11, 0x8

    invoke-static {v6, v11}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v11

    invoke-static {v6, v4}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v4

    const/4 v12, 0x4

    invoke-static {v6, v12}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v13

    invoke-virtual {v10, v5, v11, v4, v13}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 343
    new-instance v4, Landroid/widget/TextView;

    invoke-direct {v4, v6}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 344
    const-string v5, "nexus_str_perm_default_note"

    invoke-static {v6, v5, v1}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v11, 0x41400000    # 12.0f

    .line 345
    invoke-virtual {v4, v11}, Landroid/widget/TextView;->setTextSize(F)V

    .line 346
    const-string v5, "nexus_orange_dim"

    const/16 v13, -0x4c9a

    invoke-static {v6, v5, v13}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 347
    invoke-static {v6, v12}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v5

    const/4 v13, 0x0

    invoke-virtual {v4, v13, v13, v13, v5}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 348
    invoke-virtual {v10, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    const/4 v14, 0x0

    .line 350
    :goto_75
    array-length v4, v7

    const/4 v5, 0x6

    if-ge v14, v4, :cond_123

    .line 351
    aget-object v4, v7, v14

    .line 352
    new-instance v15, Landroid/widget/LinearLayout;

    invoke-direct {v15, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 353
    invoke-virtual {v15, v13}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 p0, 0x4

    const/16 v12, 0x10

    .line 354
    invoke-virtual {v15, v12}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 355
    invoke-static {v6, v5}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v12

    invoke-static {v6, v5}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v5

    invoke-virtual {v15, v13, v12, v13, v5}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 359
    new-instance v5, Landroid/widget/LinearLayout;

    invoke-direct {v5, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 360
    invoke-virtual {v5, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 362
    new-instance v12, Landroid/widget/TextView;

    invoke-direct {v12, v6}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    const/16 v16, 0x1

    add-int/lit8 v2, v14, 0x8

    .line 363
    array-length v13, v0

    if-ge v2, v13, :cond_af

    .line 364
    aget v2, v0, v2

    invoke-virtual {v12, v2}, Landroid/widget/TextView;->setText(I)V

    goto :goto_b2

    .line 366
    :cond_af
    invoke-virtual {v12, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_b2
    const/high16 v2, 0x41700000    # 15.0f

    .line 368
    invoke-virtual {v12, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 369
    invoke-virtual {v5, v12}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 371
    invoke-static {v4}, Lorg/vekendian/nexus/modules/LuaBridge;->scriptOverride(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_e0

    .line 372
    new-instance v2, Landroid/widget/TextView;

    invoke-direct {v2, v6}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 373
    const-string v12, "nexus_str_perm_script_override"

    invoke-static {v6, v12, v1}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v2, v12}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 374
    invoke-virtual {v2, v11}, Landroid/widget/TextView;->setTextSize(F)V

    .line 375
    const-string v12, "nexus_text2"

    const v13, -0x575750

    invoke-static {v6, v12, v13}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v12

    invoke-virtual {v2, v12}, Landroid/widget/TextView;->setTextColor(I)V

    .line 376
    invoke-virtual {v5, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 378
    :cond_e0
    new-instance v2, Landroid/widget/LinearLayout$LayoutParams;

    const/4 v12, -0x2

    const/high16 v13, 0x3f800000    # 1.0f

    const/4 v11, 0x0

    invoke-direct {v2, v11, v12, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    invoke-virtual {v5, v2}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 380
    invoke-virtual {v15, v5}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 382
    aget v2, v0, v16

    invoke-static {v6, v2}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;I)Landroid/widget/Button;

    move-result-object v2

    const/4 v5, 0x2

    .line 383
    aget v5, v0, v5

    invoke-static {v6, v5}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;I)Landroid/widget/Button;

    move-result-object v11

    .line 384
    aput-object v2, v8, v14

    .line 385
    aput-object v11, v9, v14

    move-object v5, v4

    .line 386
    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$1;

    invoke-direct/range {v4 .. v9}, Lorg/vekendian/nexus/modules/NexusHost$1;-><init>(Ljava/lang/String;Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V

    invoke-virtual {v2, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 392
    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$2;

    invoke-direct/range {v4 .. v9}, Lorg/vekendian/nexus/modules/NexusHost$2;-><init>(Ljava/lang/String;Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V

    invoke-virtual {v11, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 398
    invoke-virtual {v15, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 399
    invoke-virtual {v15, v11}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 400
    invoke-virtual {v10, v15}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    add-int/lit8 v14, v14, 0x1

    const/4 v2, 0x1

    const/high16 v11, 0x41400000    # 12.0f

    const/4 v12, 0x4

    const/4 v13, 0x0

    goto/16 :goto_75

    :cond_123
    const/16 p0, 0x4

    const/16 v16, 0x1

    .line 403
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v11, 0x0

    .line 404
    invoke-virtual {v1, v11}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v2, 0xa

    .line 405
    invoke-static {v6, v2}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-virtual {v1, v11, v2, v11, v11}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const/4 v2, 0x3

    .line 406
    aget v2, v0, v2

    invoke-static {v6, v2, v11}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object v2

    .line 407
    invoke-static {v6}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 408
    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$3;

    invoke-direct {v4, v7, v6, v8, v9}, Lorg/vekendian/nexus/modules/NexusHost$3;-><init>([Ljava/lang/String;Landroid/content/Context;[Landroid/widget/Button;[Landroid/widget/Button;)V

    invoke-virtual {v2, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 416
    aget v4, v0, p0

    const/4 v11, 0x0

    invoke-static {v6, v4, v11}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object v4

    .line 417
    invoke-static {v6}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v11

    invoke-virtual {v4, v11}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 418
    new-instance v11, Lorg/vekendian/nexus/modules/NexusHost$4;

    invoke-direct {v11, v7, v6, v8, v9}, Lorg/vekendian/nexus/modules/NexusHost$4;-><init>([Ljava/lang/String;Landroid/content/Context;[Landroid/widget/Button;[Landroid/widget/Button;)V

    invoke-virtual {v4, v11}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 426
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 427
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 428
    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 430
    new-instance v1, Landroid/widget/LinearLayout;

    invoke-direct {v1, v6}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v11, 0x0

    .line 431
    invoke-virtual {v1, v11}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 432
    invoke-static {v6, v5}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    invoke-virtual {v1, v11, v2, v11, v11}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    const/4 v2, 0x5

    .line 433
    aget v2, v0, v2

    invoke-static {v6, v2, v11}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object v2

    .line 434
    invoke-static {v6}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 435
    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$5;

    invoke-direct {v4, v6, v0}, Lorg/vekendian/nexus/modules/NexusHost$5;-><init>(Landroid/content/Context;[I)V

    invoke-virtual {v2, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const/4 v4, 0x7

    .line 441
    aget v4, v0, v4

    const/4 v11, 0x0

    invoke-static {v6, v4, v11}, Lorg/vekendian/nexus/modules/NexusHost;->permissionButton(Landroid/content/Context;IZ)Landroid/widget/Button;

    move-result-object v4

    .line 442
    invoke-static {v6}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v5

    invoke-virtual {v4, v5}, Landroid/widget/Button;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 443
    new-instance v5, Lorg/vekendian/nexus/modules/NexusHost$6;

    invoke-direct {v5, v3}, Lorg/vekendian/nexus/modules/NexusHost$6;-><init>([Landroid/app/AlertDialog;)V

    invoke-virtual {v4, v5}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 450
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 451
    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 452
    invoke-virtual {v10, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 456
    new-instance v1, Landroid/widget/ScrollView;

    invoke-direct {v1, v6}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 457
    invoke-virtual {v1, v10}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 458
    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, v6}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const/16 v17, 0x0

    aget v0, v0, v17

    .line 459
    invoke-virtual {v2, v0}, Landroid/app/AlertDialog$Builder;->setTitle(I)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 460
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    const/4 v1, 0x1

    .line 461
    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object v0

    .line 462
    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    aput-object v0, v3, v17

    .line 463
    invoke-static {v6, v7, v8, v9}, Lorg/vekendian/nexus/modules/NexusHost;->syncPermissionButtons(Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V

    .line 464
    aget-object v0, v3, v17

    invoke-static {v6, v0}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V
    :try_end_1e0
    .catchall {:try_start_1b .. :try_end_1e0} :catchall_1e1

    return-void

    :catchall_1e1
    move-exception v0

    .line 466
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "permissions dialog failed: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_1f7
    :goto_1f7
    return-void
.end method

.method public static pick(Landroid/app/Activity;)V
    .registers 4

    if-nez p0, :cond_3

    return-void

    .line 123
    :cond_3
    :try_start_3
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.OPEN_DOCUMENT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 124
    const-string v1, "android.intent.category.OPENABLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 125
    const-string v1, "*/*"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 126
    const-string v1, "android.intent.extra.MIME_TYPES"

    sget-object v2, Lorg/vekendian/nexus/modules/NexusHost;->PICK_MIME:[Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;

    .line 127
    const-string v1, "org.vekendian.nexus.ModulePicker"

    invoke-virtual {v0, p0, v1}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 128
    invoke-virtual {p0, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_23
    .catchall {:try_start_3 .. :try_end_23} :catchall_24

    return-void

    :catchall_24
    move-exception p0

    .line 130
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "picker failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-void
.end method

.method private static populateRow(Landroid/content/Context;Landroid/view/View;)V
    .registers 5

    .line 1680
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-nez v0, :cond_5

    goto :goto_49

    .line 1683
    :cond_5
    move-object v0, p1

    check-cast v0, Landroid/view/ViewGroup;

    .line 1684
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    const/4 v2, 0x2

    if-ge v1, v2, :cond_10

    goto :goto_49

    :cond_10
    const/4 v1, 0x0

    .line 1687
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v1

    const/4 v2, 0x1

    .line 1688
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    .line 1689
    instance-of v2, v1, Landroid/widget/TextView;

    if-eqz v2, :cond_49

    instance-of v2, v0, Landroid/widget/TextView;

    if-nez v2, :cond_23

    goto :goto_49

    .line 1692
    :cond_23
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    if-gtz p1, :cond_2a

    goto :goto_49

    .line 1698
    :cond_2a
    :try_start_2a
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, p1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v2
    :try_end_32
    .catchall {:try_start_2a .. :try_end_32} :catchall_49

    .line 1702
    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 1703
    invoke-static {p0, v2, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->settingsValueFor(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 1704
    check-cast v0, Landroid/widget/TextView;

    if-nez p0, :cond_46

    const-string p0, ""

    :cond_46
    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :catchall_49
    :cond_49
    :goto_49
    return-void
.end method

.method public static populateSettingsValues(Landroid/view/View;)V
    .registers 5

    if-nez p0, :cond_4

    goto/16 :goto_6e

    .line 1645
    :cond_4
    :try_start_4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 1646
    const-string v1, "config_list"

    const-string v2, "id"

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_15

    move-object p0, v2

    goto :goto_19

    .line 1647
    :cond_15
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p0

    .line 1648
    :goto_19
    instance-of v1, p0, Landroid/widget/ListView;

    if-nez v1, :cond_1e

    goto :goto_6e

    .line 1651
    :cond_1e
    check-cast p0, Landroid/widget/ListView;

    invoke-virtual {p0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object p0

    if-nez p0, :cond_27

    goto :goto_6e

    .line 1656
    :cond_27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1
    :try_end_2b
    .catchall {:try_start_4 .. :try_end_2b} :catchall_58

    :goto_2b
    if-eqz v1, :cond_3a

    if-nez v2, :cond_3a

    .line 1659
    :try_start_2f
    const-string v3, "a"

    invoke-virtual {v1, v3}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2
    :try_end_35
    .catch Ljava/lang/NoSuchFieldException; {:try_start_2f .. :try_end_35} :catch_35
    .catchall {:try_start_2f .. :try_end_35} :catchall_58

    .line 1657
    :catch_35
    :try_start_35
    invoke-virtual {v1}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v1

    goto :goto_2b

    :cond_3a
    if-nez v2, :cond_3d

    goto :goto_6e

    :cond_3d
    const/4 v1, 0x1

    .line 1666
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 1667
    invoke-virtual {v2, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 1668
    instance-of v1, p0, [Landroid/view/View;

    if-nez v1, :cond_4a

    goto :goto_6e

    .line 1671
    :cond_4a
    check-cast p0, [Landroid/view/View;

    array-length v1, p0

    const/4 v2, 0x0

    :goto_4e
    if-ge v2, v1, :cond_6e

    aget-object v3, p0, v2

    .line 1672
    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->populateRow(Landroid/content/Context;Landroid/view/View;)V
    :try_end_55
    .catchall {:try_start_35 .. :try_end_55} :catchall_58

    add-int/lit8 v2, v2, 0x1

    goto :goto_4e

    :catchall_58
    move-exception p0

    .line 1675
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "populateSettingsValues failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_6e
    :goto_6e
    return-void
.end method

.method private static postRun(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/lang/String;I)Ljava/lang/String;
    .registers 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2139
    new-instance v0, Ljava/net/URL;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "http://"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->url:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/v1/run?timeout_ms="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 2141
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    check-cast v0, Ljava/net/HttpURLConnection;

    const/16 v1, 0x1388

    .line 2142
    invoke-virtual {v0, v1}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    add-int/lit16 p2, p2, 0x2710

    .line 2143
    invoke-virtual {v0, p2}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 2144
    const-string p2, "POST"

    invoke-virtual {v0, p2}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 2145
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "Bearer "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->token:Ljava/lang/String;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v1, "Authorization"

    invoke-virtual {v0, v1, p2}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 2146
    const-string p2, "Content-Type"

    const-string v1, "text/plain; charset=utf-8"

    invoke-virtual {v0, p2, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p2, 0x1

    .line 2147
    invoke-virtual {v0, p2}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    .line 2148
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object p2

    .line 2149
    const-string v1, "UTF-8"

    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/io/OutputStream;->write([B)V

    .line 2150
    invoke-virtual {p2}, Ljava/io/OutputStream;->close()V

    .line 2151
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p1

    const/16 p2, 0x190

    if-lt p1, p2, :cond_6f

    .line 2152
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    move-result-object p2

    goto :goto_73

    .line 2153
    :cond_6f
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p2

    .line 2154
    :goto_73
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    if-eqz p2, :cond_91

    .line 2156
    new-instance v3, Ljava/io/BufferedReader;

    new-instance v4, Ljava/io/InputStreamReader;

    invoke-direct {v4, p2, v1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 2159
    :goto_84
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_8e

    .line 2160
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_84

    .line 2162
    :cond_8e
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V

    .line 2164
    :cond_91
    invoke-virtual {v0}, Ljava/net/HttpURLConnection;->disconnect()V

    const/16 p2, 0xc8

    if-ne p1, p2, :cond_b1

    .line 2168
    new-instance p0, Lorg/json/JSONObject;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 2169
    const-string p1, "result"

    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    if-nez p0, :cond_ac

    .line 2170
    const-string p0, ""

    return-object p0

    :cond_ac
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 2166
    :cond_b1
    new-instance p2, Ljava/io/IOException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "worker "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->pkg:Ljava/lang/String;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " HTTP "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public static powerOff()V
    .registers 3

    .line 246
    :try_start_0
    invoke-static {}, Lorg/vekendian/nexus/modules/WatchHost;->get()Lorg/vekendian/nexus/modules/WatchHost;

    move-result-object v0

    invoke-virtual {v0}, Lorg/vekendian/nexus/modules/WatchHost;->stopAll()V
    :try_end_7
    .catchall {:try_start_0 .. :try_end_7} :catchall_8

    goto :goto_9

    :catchall_8
    nop

    .line 250
    :goto_9
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_e

    goto :goto_28

    .line 254
    :cond_e
    :try_start_e
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->stopAll()V
    :try_end_11
    .catchall {:try_start_e .. :try_end_11} :catchall_12

    goto :goto_28

    :catchall_12
    move-exception v0

    .line 256
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "stopAll failed: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :goto_28
    return-void
.end method

.method public static powerOn()V
    .registers 3

    .line 221
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-nez v0, :cond_5

    return-void

    .line 225
    :cond_5
    :try_start_5
    invoke-interface {v0}, Lorg/vekendian/nexus/api/NexusExecutor;->runAll()V
    :try_end_8
    .catchall {:try_start_5 .. :try_end_8} :catchall_9

    return-void

    :catchall_9
    move-exception v0

    .line 227
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "runAll failed: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-void
.end method

.method private static primaryIntervals(Landroid/content/Context;)Ljava/util/List;
    .registers 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "[J>;"
        }
    .end annotation

    .line 2174
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2175
    const-string v1, "local r=gg.getRangesList() local o={} for i=1,#r do o[#o+1]=r[i].start..\':\'..r[i].end end return table.concat(o,\',\')"

    invoke-static {p0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->scriptLuaString(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_4d

    .line 2180
    const-string v1, ","

    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    array-length v1, p0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_16
    if-ge v3, v1, :cond_4d

    aget-object v4, p0, v3

    .line 2181
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    const-string v5, ":"

    invoke-virtual {v4, v5}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v4

    .line 2182
    array-length v5, v4

    const/4 v6, 0x2

    if-ne v5, v6, :cond_4a

    .line 2183
    aget-object v5, v4, v2

    const-wide/16 v7, -0x1

    invoke-static {v5, v7, v8}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v9

    const/4 v5, 0x1

    .line 2184
    aget-object v4, v4, v5

    invoke-static {v4, v7, v8}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v7

    const-wide/16 v11, 0x0

    cmp-long v4, v9, v11

    if-ltz v4, :cond_4a

    cmp-long v4, v7, v9

    if-lez v4, :cond_4a

    .line 2186
    new-array v4, v6, [J

    aput-wide v9, v4, v2

    aput-wide v7, v4, v5

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_4a
    add-int/lit8 v3, v3, 0x1

    goto :goto_16

    :cond_4d
    return-object v0
.end method

.method private static probeReadable(Landroid/net/Uri;)Ljava/lang/String;
    .registers 4

    const/4 v0, 0x0

    .line 765
    :try_start_1
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v1, p0}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p0
    :try_end_b
    .catchall {:try_start_1 .. :try_end_b} :catchall_2b

    if-nez p0, :cond_15

    .line 767
    :try_start_d
    const-string v0, "the picked file cannot be opened"
    :try_end_f
    .catchall {:try_start_d .. :try_end_f} :catchall_29

    if-eqz p0, :cond_14

    .line 778
    :try_start_11
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_14
    .catchall {:try_start_11 .. :try_end_14} :catchall_14

    :catchall_14
    :cond_14
    return-object v0

    .line 769
    :cond_15
    :try_start_15
    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    move-result v1

    if-gez v1, :cond_23

    .line 770
    const-string v0, "the picked file is empty"
    :try_end_1d
    .catchall {:try_start_15 .. :try_end_1d} :catchall_29

    if-eqz p0, :cond_22

    .line 778
    :try_start_1f
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_22
    .catchall {:try_start_1f .. :try_end_22} :catchall_22

    :catchall_22
    :cond_22
    return-object v0

    :cond_23
    if-eqz p0, :cond_28

    :try_start_25
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_28
    .catchall {:try_start_25 .. :try_end_28} :catchall_28

    :catchall_28
    :cond_28
    return-object v0

    :catchall_29
    move-exception v0

    goto :goto_2f

    :catchall_2b
    move-exception p0

    move-object v2, v0

    move-object v0, p0

    move-object p0, v2

    .line 774
    :goto_2f
    :try_start_2f
    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0
    :try_end_33
    .catchall {:try_start_2f .. :try_end_33} :catchall_39

    if-eqz p0, :cond_38

    .line 778
    :try_start_35
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_38
    .catchall {:try_start_35 .. :try_end_38} :catchall_38

    :catchall_38
    :cond_38
    return-object v0

    :catchall_39
    move-exception v0

    if-eqz p0, :cond_3f

    :try_start_3c
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_3f
    .catchall {:try_start_3c .. :try_end_3f} :catchall_3f

    .line 783
    :catchall_3f
    :cond_3f
    throw v0
.end method

.method private static readBooleanField(Ljava/lang/Object;Ljava/lang/String;)Z
    .registers 6

    .line 1758
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    :goto_4
    const/4 v1, 0x0

    if-eqz v0, :cond_1a

    .line 1761
    :try_start_7
    invoke-virtual {v0, p1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v2

    const/4 v3, 0x1

    .line 1762
    invoke-virtual {v2, v3}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 1763
    invoke-virtual {v2, p0}, Ljava/lang/reflect/Field;->getBoolean(Ljava/lang/Object;)Z

    move-result p0
    :try_end_13
    .catch Ljava/lang/NoSuchFieldException; {:try_start_7 .. :try_end_13} :catch_15
    .catchall {:try_start_7 .. :try_end_13} :catchall_14

    return p0

    :catchall_14
    return v1

    .line 1759
    :catch_15
    invoke-virtual {v0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0

    goto :goto_4

    :cond_1a
    return v1
.end method

.method private static readIntField(Ljava/lang/Object;Ljava/lang/String;I)I
    .registers 4

    .line 2359
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    if-nez p1, :cond_b

    goto :goto_14

    :cond_b
    const/4 v0, 0x1

    .line 2364
    :try_start_c
    invoke-virtual {p1, v0}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 2365
    invoke-virtual {p1, p0}, Ljava/lang/reflect/Field;->getInt(Ljava/lang/Object;)I

    move-result p0
    :try_end_13
    .catchall {:try_start_c .. :try_end_13} :catchall_14

    return p0

    :catchall_14
    :goto_14
    return p2
.end method

.method private static refreshWorkersSummary()V
    .registers 5

    .line 1895
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchRootView:Landroid/view/View;

    .line 1896
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->searchWorkersView:Landroid/widget/TextView;

    if-eqz v0, :cond_20

    if-nez v1, :cond_9

    goto :goto_20

    .line 1900
    :cond_9
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    .line 1901
    new-instance v3, Ljava/lang/Thread;

    new-instance v4, Lorg/vekendian/nexus/modules/NexusHost$23;

    invoke-direct {v4, v2, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost$23;-><init>(Landroid/content/Context;Landroid/view/View;Landroid/widget/TextView;)V

    const-string v0, "NexusFleet:discover"

    invoke-direct {v3, v4, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 1920
    invoke-virtual {v3, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 1921
    invoke-virtual {v3}, Ljava/lang/Thread;->start()V

    :cond_20
    :goto_20
    return-void
.end method

.method private static removeModule(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 3

    const-string v0, "remove "

    .line 1124
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-eqz v1, :cond_48

    if-nez p0, :cond_9

    goto :goto_48

    .line 1128
    :cond_9
    :try_start_9
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " -> "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object p0

    invoke-interface {v0, p0}, Lorg/vekendian/nexus/api/NexusExecutor;->remove(Ljava/lang/String;)Z

    move-result p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V
    :try_end_2e
    .catchall {:try_start_9 .. :try_end_2e} :catchall_2f

    goto :goto_45

    :catchall_2f
    move-exception p0

    .line 1130
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "remove failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 1132
    :goto_45
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->rerender()V

    :cond_48
    :goto_48
    return-void
.end method

.method public static render(Landroid/app/Activity;IIIIIIIIIIIIIIII)V
    .registers 17

    if-nez p0, :cond_3

    return-void

    .line 211
    :cond_3
    sput-object p0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    .line 212
    filled-new-array/range {p1 .. p16}, [I

    move-result-object p1

    sput-object p1, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    .line 216
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->draw(Landroid/app/Activity;[I)V

    return-void
.end method

.method static rerender()V
    .registers 3

    .line 1142
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->activity:Landroid/app/Activity;

    .line 1143
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    if-eqz v0, :cond_11

    if-nez v1, :cond_9

    goto :goto_11

    .line 1147
    :cond_9
    new-instance v2, Lorg/vekendian/nexus/modules/NexusHost$11;

    invoke-direct {v2, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost$11;-><init>(Landroid/app/Activity;[I)V

    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    :cond_11
    :goto_11
    return-void
.end method

.method static resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I
    .registers 4

    .line 575
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    .line 576
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    .line 575
    invoke-virtual {v0, p1, p2, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0
    :try_end_c
    .catchall {:try_start_0 .. :try_end_c} :catchall_d

    return p0

    :catchall_d
    const/4 p0, 0x0

    return p0
.end method

.method private static runParallelSearch(Ljava/lang/Object;)V
    .registers 23

    .line 1994
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->app:Landroid/content/Context;

    if-nez v1, :cond_5

    goto :goto_37

    .line 1999
    :cond_5
    new-instance v2, Ljava/util/TreeSet;

    invoke-direct {v2}, Ljava/util/TreeSet;-><init>()V

    const/4 v3, 0x2

    const/4 v4, 0x0

    .line 2003
    :try_start_c
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchRootView:Landroid/view/View;
    :try_end_e
    .catchall {:try_start_c .. :try_end_e} :catchall_130

    const/4 v5, 0x0

    if-nez v0, :cond_35

    .line 2005
    :try_start_11
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v6, "k"

    new-array v7, v4, [Ljava/lang/Class;

    invoke-virtual {v0, v6, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    move-object/from16 v6, p0

    invoke-virtual {v0, v6, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 2006
    instance-of v6, v0, Landroid/view/View;

    if-eqz v6, :cond_2a

    check-cast v0, Landroid/view/View;
    :try_end_29
    .catchall {:try_start_11 .. :try_end_29} :catchall_2c

    goto :goto_35

    :cond_2a
    move-object v0, v5

    goto :goto_35

    :catchall_2c
    move-exception v0

    const/16 v18, 0x0

    :goto_2f
    const/16 v19, 0x2

    const/16 v20, 0x0

    goto/16 :goto_138

    :cond_35
    :goto_35
    if-nez v0, :cond_38

    :goto_37
    return-void

    .line 2011
    :cond_38
    :try_start_38
    const-string v6, "number"

    invoke-static {v0, v6}, Lorg/vekendian/nexus/modules/NexusHost;->editText(Landroid/view/View;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 2012
    const-string v6, "type"

    invoke-static {v0, v6}, Lorg/vekendian/nexus/modules/NexusHost;->spinnerSelected(Landroid/view/View;Ljava/lang/String;)I

    move-result v11

    .line 2013
    const-string v6, "sign_spinner"

    invoke-static {v0, v6}, Lorg/vekendian/nexus/modules/NexusHost;->spinnerSelected(Landroid/view/View;Ljava/lang/String;)I

    move-result v13

    .line 2014
    const-string v6, "mode_hacking"

    invoke-static {v0, v6}, Lorg/vekendian/nexus/modules/NexusHost;->checkBoxChecked(Landroid/view/View;Ljava/lang/String;)Z

    move-result v12

    .line 2015
    const-string v6, "limit"

    invoke-static {v0, v6}, Lorg/vekendian/nexus/modules/NexusHost;->editText(Landroid/view/View;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-wide/16 v6, 0x0

    invoke-static {v0, v6, v7}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v14

    .line 2016
    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0
    :try_end_64
    .catchall {:try_start_38 .. :try_end_64} :catchall_130

    const-string v6, "No workers attached"

    const-string v7, "nexus_str_search_no_workers"

    if-nez v0, :cond_72

    .line 2017
    :try_start_6a
    invoke-static {v1, v7, v6}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0, v3}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V
    :try_end_71
    .catchall {:try_start_6a .. :try_end_71} :catchall_2c

    return-void

    .line 2022
    :cond_72
    :try_start_72
    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->attachedWorkers(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 2023
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v18
    :try_end_7a
    .catchall {:try_start_72 .. :try_end_7a} :catchall_130

    .line 2024
    :try_start_7a
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v8
    :try_end_7e
    .catchall {:try_start_7a .. :try_end_7e} :catchall_129

    if-eqz v8, :cond_8a

    .line 2025
    :try_start_80
    invoke-static {v1, v7, v6}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0, v3}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V
    :try_end_87
    .catchall {:try_start_80 .. :try_end_87} :catchall_88

    return-void

    :catchall_88
    move-exception v0

    goto :goto_2f

    .line 2030
    :cond_8a
    :try_start_8a
    const-string v6, "return gg.getRanges()"

    invoke-static {v1, v6}, Lorg/vekendian/nexus/modules/NexusHost;->scriptLuaLong(Landroid/content/Context;Ljava/lang/String;)J

    move-result-wide v16

    .line 2031
    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->primaryIntervals(Landroid/content/Context;)Ljava/util/List;

    move-result-object v6

    .line 2032
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v7
    :try_end_98
    .catchall {:try_start_8a .. :try_end_98} :catchall_129

    if-eqz v7, :cond_a7

    .line 2033
    :try_start_9a
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 2034
    new-array v7, v3, [J

    fill-array-data v7, :array_180

    invoke-interface {v6, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_a7
    .catchall {:try_start_9a .. :try_end_a7} :catchall_88

    .line 2036
    :cond_a7
    :try_start_a7
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v7

    invoke-static {v6, v7}, Lorg/vekendian/nexus/modules/NexusHost;->shardIntervals(Ljava/util/List;I)Ljava/util/List;

    move-result-object v6

    .line 2039
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v7

    const/16 v8, 0x8

    invoke-static {v7, v8}, Ljava/lang/Math;->min(II)I

    move-result v7

    .line 2038
    invoke-static {v7}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    move-result-object v7

    .line 2040
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V
    :try_end_c2
    .catchall {:try_start_a7 .. :try_end_c2} :catchall_129

    const/4 v9, 0x0

    const/16 v19, 0x2

    .line 2042
    :goto_c5
    :try_start_c5
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    if-ge v9, v3, :cond_f5

    .line 2043
    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;

    .line 2044
    invoke-interface {v6, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v20

    check-cast v20, Ljava/util/List;

    move-object/from16 v21, v7

    .line 2051
    new-instance v7, Lorg/vekendian/nexus/modules/NexusHost$25;
    :try_end_db
    .catchall {:try_start_c5 .. :try_end_db} :catchall_127

    move-object v4, v8

    move-object v8, v3

    move-object/from16 v3, v21

    move/from16 v21, v9

    move-object/from16 v9, v20

    const/16 v20, 0x0

    :try_start_e5
    invoke-direct/range {v7 .. v17}, Lorg/vekendian/nexus/modules/NexusHost$25;-><init>(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/util/List;Ljava/lang/String;IZIJJ)V

    invoke-interface {v3, v7}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object v7

    invoke-interface {v4, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v21, 0x1

    move-object v7, v3

    move-object v8, v4

    const/4 v4, 0x0

    goto :goto_c5

    :cond_f5
    move-object v3, v7

    move-object v4, v8

    const/16 v20, 0x0

    .line 2059
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0
    :try_end_fd
    .catchall {:try_start_e5 .. :try_end_fd} :catchall_125

    const/4 v4, 0x0

    :catchall_fe
    :goto_fe
    :try_start_fe
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_116

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/concurrent/Future;
    :try_end_10a
    .catchall {:try_start_fe .. :try_end_10a} :catchall_123

    .line 2061
    :try_start_10a
    invoke-interface {v6}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Collection;

    invoke-virtual {v2, v6}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z
    :try_end_113
    .catchall {:try_start_10a .. :try_end_113} :catchall_fe

    add-int/lit8 v4, v4, 0x1

    goto :goto_fe

    .line 2067
    :cond_116
    :try_start_116
    invoke-interface {v3}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    .line 2068
    invoke-virtual {v2}, Ljava/util/TreeSet;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_14d

    .line 2069
    invoke-static {v1, v2, v11}, Lorg/vekendian/nexus/modules/NexusHost;->loadHitsIntoPrimary(Landroid/content/Context;Ljava/util/TreeSet;I)V
    :try_end_122
    .catchall {:try_start_116 .. :try_end_122} :catchall_123

    goto :goto_14d

    :catchall_123
    move-exception v0

    goto :goto_138

    :catchall_125
    move-exception v0

    goto :goto_12e

    :catchall_127
    move-exception v0

    goto :goto_12c

    :catchall_129
    move-exception v0

    const/16 v19, 0x2

    :goto_12c
    const/16 v20, 0x0

    :goto_12e
    const/4 v4, 0x0

    goto :goto_138

    :catchall_130
    move-exception v0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/4 v4, 0x0

    const/16 v18, 0x0

    .line 2072
    :goto_138
    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v5

    .line 2073
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "parallel search failed: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_14d
    :goto_14d
    move/from16 v0, v18

    const/4 v3, 0x1

    if-eqz v5, :cond_153

    goto :goto_174

    .line 2080
    :cond_153
    invoke-virtual {v2}, Ljava/util/TreeSet;->size()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    .line 2081
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/4 v7, 0x3

    new-array v7, v7, [Ljava/lang/Object;

    aput-object v2, v7, v20

    aput-object v5, v7, v3

    aput-object v6, v7, v19

    .line 2079
    const-string v2, "nexus_str_search_parallel_done"

    const-string v5, "%1$d hits \u00b7 %2$d/%3$d workers"

    invoke-static {v1, v2, v5, v7}, Lorg/vekendian/nexus/modules/NexusHost;->formatted(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    :goto_174
    if-ne v4, v0, :cond_177

    goto :goto_178

    :cond_177
    const/4 v3, 0x2

    .line 2083
    :goto_178
    invoke-static {v1, v5, v3}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    .line 2085
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->switchToSearchTab()V

    return-void

    nop

    :array_180
    .array-data 8
        0x0
        0x7fffffffffffL
    .end array-data
.end method

.method private static runWorkerSlices(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/util/List;Ljava/lang/String;IZIJJ)Ljava/util/TreeSet;
    .registers 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;",
            "Ljava/util/List<",
            "[J>;",
            "Ljava/lang/String;",
            "IZIJJ)",
            "Ljava/util/TreeSet<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    move-object/from16 v1, p0

    .line 2091
    const-string v0, ","

    .line 0
    const-string v2, "gg.clearResults()\ngg.setRanges("

    .line 2091
    new-instance v3, Ljava/util/TreeSet;

    invoke-direct {v3}, Ljava/util/TreeSet;-><init>()V

    .line 2093
    :try_start_b
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-wide/from16 v5, p8

    invoke-virtual {v4, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, ")\n"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 2095
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "return true"

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/16 v4, 0x7530

    invoke-static {v1, v2, v4}, Lorg/vekendian/nexus/modules/NexusHost;->postRun(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/lang/String;I)Ljava/lang/String;
    :try_end_34
    .catchall {:try_start_b .. :try_end_34} :catchall_127

    .line 2102
    :try_start_34
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_38
    :goto_38
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_105

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [J

    .line 2103
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "local ok,err=gg.searchNumber("

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2104
    invoke-static/range {p2 .. p2}, Lorg/vekendian/nexus/modules/NexusHost;->luaString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v7, p3

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v8, p4

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v9, p5

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v10, 0x0

    aget-wide v11, v5, v10

    invoke-virtual {v6, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v11, 0x1

    aget-wide v11, v5, v11

    invoke-virtual {v6, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v11, p6

    invoke-virtual {v6, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v5, ")\nif ok~=true then return \'ERR\' end\nreturn gg.getResultsCount()"

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const v6, 0x1fbd0

    .line 2108
    invoke-static {v1, v5, v6}, Lorg/vekendian/nexus/modules/NexusHost;->postRun(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_38

    .line 2109
    const-string v6, "ERR"

    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_a6

    goto :goto_38

    :cond_a6
    const-wide/16 v13, 0x0

    .line 2112
    invoke-static {v5, v13, v14}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v5

    move-wide v10, v13

    :goto_ad
    cmp-long v12, v10, v5

    if-gez v12, :cond_101

    .line 2114
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v15, "local r=gg.getResults(1000,"

    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v15, ")\nlocal o={}\nfor i=1,#r do o[#o+1]=r[i].address end\nreturn table.concat(o,\',\')"

    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    .line 2118
    invoke-static {v1, v12, v4}, Lorg/vekendian/nexus/modules/NexusHost;->postRun(Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v12

    if-nez v12, :cond_ce

    goto :goto_101

    .line 2122
    :cond_ce
    invoke-virtual {v12, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v12

    array-length v15, v12

    const/4 v4, 0x0

    :goto_d4
    if-ge v4, v15, :cond_f5

    move-wide/from16 v16, v13

    aget-object v13, v12, v4

    move-wide/from16 v18, v5

    move v6, v4

    const-wide/16 v4, -0x1

    .line 2123
    invoke-static {v13, v4, v5}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide v4

    cmp-long v13, v4, v16

    if-ltz v13, :cond_ee

    .line 2125
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z
    :try_end_ee
    .catchall {:try_start_34 .. :try_end_ee} :catchall_106

    :cond_ee
    add-int/lit8 v4, v6, 0x1

    move-wide/from16 v13, v16

    move-wide/from16 v5, v18

    goto :goto_d4

    :cond_f5
    move-wide/from16 v18, v5

    move-wide/from16 v16, v13

    const-wide/16 v4, 0x3e8

    add-long/2addr v10, v4

    move-wide/from16 v5, v18

    const/16 v4, 0x7530

    goto :goto_ad

    :cond_101
    :goto_101
    const/16 v4, 0x7530

    goto/16 :goto_38

    :cond_105
    return-object v3

    :catchall_106
    move-exception v0

    .line 2131
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "worker "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, Lorg/vekendian/nexus/modules/NexusHost$FleetWorker;->pkg:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " failed: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-object v3

    :catchall_127
    move-exception v0

    .line 2099
    new-instance v1, Ljava/io/IOException;

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method private static scriptLuaLong(Landroid/content/Context;Ljava/lang/String;)J
    .registers 4

    .line 2280
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->scriptLuaString(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-wide/16 v0, 0x0

    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->parseLongOr(Ljava/lang/String;J)J

    move-result-wide p0

    return-wide p0
.end method

.method private static scriptLuaString(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .registers 8

    const/4 p0, 0x0

    .line 2269
    :try_start_1
    const-string v0, "android.ext.Script"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "lua"

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/Class;

    const-class v4, Ljava/lang/String;

    const/4 v5, 0x0

    aput-object v4, v3, v5

    .line 2270
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 2271
    new-array v1, v2, [Ljava/lang/Object;

    aput-object p1, v1, v5

    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_22

    .line 2272
    const-string p0, ""

    return-object p0

    :cond_22
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0
    :try_end_26
    .catchall {:try_start_1 .. :try_end_26} :catchall_27

    return-object p0

    :catchall_27
    move-exception p1

    .line 2274
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "scriptLua failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    return-object p0
.end method

.method private static settingsValueFor(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;
    .registers 14

    .line 1709
    const-string v0, "nexus_row_link_server"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "On"

    const-string v2, "Off"

    const-string v3, "nexus_str_on"

    const-string v4, "nexus_str_off"

    if-eqz v0, :cond_21

    .line 1710
    invoke-static {}, Lorg/vekendian/nexus/link/LinkHost;->running()Z

    move-result p1

    if-eqz p1, :cond_17

    goto :goto_18

    :cond_17
    move-object v3, v4

    :goto_18
    if-eqz p1, :cond_1b

    goto :goto_1c

    :cond_1b
    move-object v1, v2

    .line 1711
    :goto_1c
    invoke-static {p0, v3, v1}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1714
    :cond_21
    const-string v0, "nexus_row_link_activity"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v5, ""

    if-nez v0, :cond_100

    const-string v0, "nexus_row_permissions"

    .line 1715
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_35

    goto/16 :goto_100

    .line 1719
    :cond_35
    :try_start_35
    const-string p1, "android.ext.Config"

    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    .line 1720
    const-string v0, "b"

    const/4 v6, 0x1

    new-array v7, v6, [Ljava/lang/Class;

    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v9, 0x0

    aput-object v8, v7, v9

    invoke-virtual {p1, v0, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    .line 1721
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    new-array v0, v6, [Ljava/lang/Object;

    aput-object p2, v0, v9

    const/4 p2, 0x0

    invoke-virtual {p1, p2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_59

    return-object v5

    .line 1725
    :cond_59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v6, "a"

    new-array v7, v9, [Ljava/lang/Class;

    invoke-virtual {v0, v6, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_6c

    return-object v5

    .line 1729
    :cond_6c
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    .line 1731
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_a2

    invoke-virtual {p2, p3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_a2

    .line 1732
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p3

    invoke-virtual {p2, p3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    const/4 p3, 0x0

    .line 1734
    :goto_85
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-ge p3, v0, :cond_9a

    const-string v0, " :-"

    invoke-virtual {p2, p3}, Ljava/lang/String;->charAt(I)C

    move-result v6

    invoke-virtual {v0, v6}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    if-ltz v0, :cond_9a

    add-int/lit8 p3, p3, 0x1

    goto :goto_85

    .line 1737
    :cond_9a
    invoke-virtual {p2, p3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p2

    .line 1739
    :cond_a2
    const-string p3, "g"

    invoke-static {p1, p3}, Lorg/vekendian/nexus/modules/NexusHost;->readBooleanField(Ljava/lang/Object;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_df

    .line 1740
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p1

    sget-object p3, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p1, p3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    .line 1741
    const-string p3, "0"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_da

    const-string p3, "false"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_c5

    goto :goto_da

    .line 1744
    :cond_c5
    const-string p3, "1"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_d5

    const-string p3, "true"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_df

    .line 1745
    :cond_d5
    invoke-static {p0, v3, v1}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1742
    :cond_da
    :goto_da
    invoke-static {p0, v4, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1748
    :cond_df
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p0

    const/16 p1, 0x30

    if-le p0, p1, :cond_ff

    .line 1749
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    const/16 p1, 0x2f

    invoke-virtual {p2, v9, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\u2026"

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_fe
    .catchall {:try_start_35 .. :try_end_fe} :catchall_100

    return-object p0

    :cond_ff
    return-object p2

    :catchall_100
    :cond_100
    :goto_100
    return-object v5
.end method

.method private static shardIntervals(Ljava/util/List;I)Ljava/util/List;
    .registers 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[J>;I)",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "[J>;>;"
        }
    .end annotation

    move/from16 v0, p1

    .line 2196
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_9
    if-ge v3, v0, :cond_16

    .line 2198
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_16
    if-gtz v0, :cond_1a

    goto/16 :goto_a0

    .line 2204
    :cond_1a
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const-wide/16 v6, 0x0

    :goto_20
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const/4 v9, 0x1

    if-eqz v8, :cond_34

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [J

    .line 2205
    aget-wide v9, v8, v9

    aget-wide v11, v8, v2

    sub-long/2addr v9, v11

    add-long/2addr v6, v9

    goto :goto_20

    :cond_34
    int-to-long v10, v0

    add-long/2addr v6, v10

    const-wide/16 v12, 0x1

    sub-long/2addr v6, v12

    .line 2207
    div-long/2addr v6, v10

    .line 2211
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const/4 v8, 0x0

    const-wide/16 v10, 0x0

    :goto_41
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_a0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, [J

    .line 2212
    aget-wide v13, v12, v2

    .line 2213
    :goto_4f
    aget-wide v15, v12, v9

    cmp-long v17, v13, v15

    if-gez v17, :cond_92

    if-ge v8, v0, :cond_92

    move-object/from16 p0, v3

    const/16 v17, 0x0

    sub-long v2, v6, v10

    sub-long v4, v15, v13

    move-wide/from16 v18, v10

    const/4 v15, 0x1

    const-wide/16 v9, 0x1000

    .line 2215
    invoke-static {v2, v3, v9, v10}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v2

    add-long v4, v13, v2

    .line 2217
    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/List;

    const/4 v10, 0x2

    new-array v10, v10, [J

    aput-wide v13, v10, v17

    aput-wide v4, v10, v15

    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-long v10, v18, v2

    cmp-long v2, v10, v6

    if-ltz v2, :cond_8c

    add-int/lit8 v2, v0, -0x1

    if-ge v8, v2, :cond_8c

    add-int/lit8 v8, v8, 0x1

    const-wide/16 v10, 0x0

    :cond_8c
    move-object/from16 v3, p0

    move-wide v13, v4

    const/4 v2, 0x0

    const/4 v9, 0x1

    goto :goto_4f

    :cond_92
    move-object/from16 p0, v3

    move-wide/from16 v18, v10

    const/4 v15, 0x1

    const/16 v17, 0x0

    move-object/from16 v3, p0

    move-wide/from16 v10, v18

    const/4 v2, 0x0

    const/4 v9, 0x1

    goto :goto_41

    :cond_a0
    :goto_a0
    return-object v1
.end method

.method private static showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V
    .registers 10

    if-eqz p0, :cond_a5

    if-nez p1, :cond_6

    goto/16 :goto_a5

    .line 526
    :cond_6
    invoke-virtual {p1}, Landroid/app/AlertDialog;->getWindow()Landroid/view/Window;

    move-result-object v0

    .line 527
    const-string v1, "drawable"

    if-eqz v0, :cond_41

    .line 528
    const-string v2, "nexus_bg_dialog"

    invoke-static {p0, v2, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_19

    .line 530
    invoke-virtual {v0, v2}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 533
    :cond_19
    :try_start_19
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1a

    if-lt v2, v3, :cond_25

    const/16 v2, 0x7f6

    .line 534
    invoke-virtual {v0, v2}, Landroid/view/Window;->setType(I)V

    goto :goto_41

    :cond_25
    const/16 v2, 0x7d2

    .line 536
    invoke-virtual {v0, v2}, Landroid/view/Window;->setType(I)V
    :try_end_2a
    .catchall {:try_start_19 .. :try_end_2a} :catchall_2b

    goto :goto_41

    :catchall_2b
    move-exception v0

    .line 539
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "dialog overlay type failed: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    .line 543
    :cond_41
    :goto_41
    :try_start_41
    invoke-virtual {p1}, Landroid/app/AlertDialog;->show()V
    :try_end_44
    .catchall {:try_start_41 .. :try_end_44} :catchall_8f

    const/4 v0, -0x1

    .line 548
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object v0

    const/4 v2, -0x2

    .line 549
    invoke-virtual {p1, v2}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object v2

    const/4 v3, -0x3

    .line 550
    invoke-virtual {p1, v3}, Landroid/app/AlertDialog;->getButton(I)Landroid/widget/Button;

    move-result-object p1

    const/16 v3, 0xc

    .line 551
    invoke-static {p0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v3

    const v4, -0xe5e5e4

    .line 552
    const-string v5, "nexus_on_orange"

    const/4 v6, 0x0

    if-eqz v0, :cond_76

    .line 553
    const-string v7, "nexus_bg_primary"

    invoke-static {p0, v7, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    if-eqz v1, :cond_6c

    .line 555
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setBackgroundResource(I)V

    .line 557
    :cond_6c
    invoke-static {p0, v5, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setTextColor(I)V

    .line 558
    invoke-virtual {v0, v3, v6, v3, v6}, Landroid/widget/Button;->setPadding(IIII)V

    :cond_76
    if-eqz v2, :cond_82

    .line 564
    invoke-static {p0, v5, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v2, v0}, Landroid/widget/Button;->setTextColor(I)V

    .line 565
    invoke-virtual {v2, v3, v6, v3, v6}, Landroid/widget/Button;->setPadding(IIII)V

    :cond_82
    if-eqz p1, :cond_a5

    .line 568
    invoke-static {p0, v5, v4}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    invoke-virtual {p1, p0}, Landroid/widget/Button;->setTextColor(I)V

    .line 569
    invoke-virtual {p1, v3, v6, v3, v6}, Landroid/widget/Button;->setPadding(IIII)V

    goto :goto_a5

    :catchall_8f
    move-exception p0

    .line 545
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "dialog show failed: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_a5
    :goto_a5
    return-void
.end method

.method private static showModuleDetail(Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 16

    .line 1254
    invoke-static {}, Lorg/vekendian/nexus/modules/NexusHost;->dialogContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_345

    if-nez p0, :cond_a

    goto/16 :goto_345

    :cond_a
    const/4 v7, 0x1

    .line 1259
    :try_start_b
    new-array v8, v7, [Landroid/app/AlertDialog;

    .line 1260
    new-instance v9, Landroid/widget/LinearLayout;

    invoke-direct {v9, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 1261
    invoke-virtual {v9, v7}, Landroid/widget/LinearLayout;->setOrientation(I)V

    const/16 v1, 0x14

    .line 1262
    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    const/16 v3, 0x8

    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-static {v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v1

    const/4 v10, 0x4

    invoke-static {v0, v10}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-virtual {v9, v2, v3, v1, v4}, Landroid/widget/LinearLayout;->setPadding(IIII)V

    .line 1264
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v1

    sget-object v2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    const/4 v11, 0x0

    if-eq v1, v2, :cond_41

    .line 1265
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v1

    sget-object v2, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v1, v2, :cond_3f

    goto :goto_41

    :cond_3f
    const/4 v12, 0x0

    goto :goto_42

    :cond_41
    :goto_41
    const/4 v12, 0x1

    .line 1266
    :goto_42
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->ids:[I

    if-eqz v1, :cond_4b

    .line 1268
    invoke-static {v0, v1, p0}, Lorg/vekendian/nexus/modules/NexusHost;->statusWord(Landroid/content/Context;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;

    move-result-object v1

    goto :goto_53

    .line 1269
    :cond_4b
    const-string v1, "nexus_str_extension_idle"

    const-string v2, "Idle"

    invoke-static {v0, v1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 1270
    :goto_53
    const-string v3, "nexus_text"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v2, 0xd

    const/4 v4, -0x1

    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1273
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 1274
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v2

    sget-object v3, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v2, v3, :cond_77

    .line 1275
    const-string v2, "nexus_str_extension_jar"

    const-string v3, "JAR Module"

    invoke-static {v0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_90

    .line 1276
    :cond_77
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v2

    sget-object v3, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v2, v3, :cond_88

    .line 1277
    const-string v2, "nexus_str_extension_dex"

    const-string v3, "DEX Module"

    invoke-static {v0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    goto :goto_90

    .line 1278
    :cond_88
    const-string v2, "nexus_str_extension_lua"

    const-string v3, "Lua Module"

    invoke-static {v0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1274
    :goto_90
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1279
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->version()I

    move-result v2

    if-lez v2, :cond_a5

    .line 1280
    const-string v2, " \u00b7 v"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->version()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1282
    :cond_a5
    const-string v2, " \u00b7 "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v3, "%.1f KB"

    .line 1283
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->size()J

    move-result-wide v4

    long-to-double v4, v4

    const-wide/high16 v13, 0x4090000000000000L    # 1024.0

    div-double/2addr v4, v13

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    new-array v5, v7, [Ljava/lang/Object;

    aput-object v4, v5, v11

    .line 1282
    invoke-static {v2, v3, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1284
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "nexus_text2"

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/16 v2, 0xc

    const v4, -0x575750

    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1286
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "nexus_text2"

    const/4 v5, 0x1

    const/4 v6, 0x1

    const/16 v2, 0xc

    const v4, -0x575750

    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1288
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v1

    const-string v3, "nexus_text2"

    const/4 v5, 0x1

    const/4 v6, 0x1

    const/16 v2, 0xb

    const v4, -0x575750

    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1290
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_127

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_127

    .line 1291
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->description()Ljava/lang/String;

    move-result-object v1

    const-string v3, "nexus_text"

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/16 v2, 0xd

    const/4 v4, -0x1

    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1294
    :cond_127
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result v1

    if-ne v1, v10, :cond_147

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->message()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_147

    .line 1295
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->message()Ljava/lang/String;

    move-result-object v1

    const-string v3, "nexus_bad"

    const/4 v5, 0x1

    const/4 v6, 0x1

    const/16 v2, 0xc

    const v4, -0xa3a4

    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    .line 1299
    :cond_147
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->dependsOn()[Ljava/lang/String;

    move-result-object v1
    :try_end_14b
    .catchall {:try_start_b .. :try_end_14b} :catchall_32e

    .line 1300
    const-string v10, "\n"

    if-eqz v1, :cond_1c1

    :try_start_14f
    array-length v2, v1

    if-lez v2, :cond_1c1

    .line 1301
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 1302
    sget-object v3, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    if-eqz v3, :cond_183

    invoke-interface {v3}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v3

    if-eqz v3, :cond_183

    .line 1303
    sget-object v3, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-interface {v3}, Lorg/vekendian/nexus/api/NexusExecutor;->modules()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_16b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_183

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lorg/vekendian/nexus/api/ModuleInfo;

    .line 1304
    invoke-virtual {v4}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    goto :goto_16b

    .line 1307
    :cond_183
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "nexus_str_module_dependencies"

    const-string v5, "Dependencies"

    .line 1308
    invoke-static {v0, v4, v5}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1309
    array-length v4, v1

    const/4 v5, 0x0

    :goto_192
    if-ge v5, v4, :cond_1ad

    aget-object v6, v1, v5

    .line 1310
    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v2, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_1a2

    .line 1311
    const-string v13, "\u2713 "

    goto :goto_1a4

    :cond_1a2
    const-string v13, "\u2717 "

    .line 1310
    :goto_1a4
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1311
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v5, v5, 0x1

    goto :goto_192

    .line 1313
    :cond_1ad
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "nexus_text2"

    const/4 v5, 0x1

    const/4 v6, 0x0

    const/16 v2, 0xc

    const v4, -0x575750

    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V

    :cond_1c1
    if-eqz v12, :cond_210

    .line 1317
    sget-object v1, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;
    :try_end_1c5
    .catchall {:try_start_14f .. :try_end_1c5} :catchall_32e

    if-eqz v1, :cond_210

    .line 1319
    :try_start_1c7
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Lorg/vekendian/nexus/api/NexusExecutor;->jarSpec(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_210

    .line 1320
    array-length v2, v1

    if-lez v2, :cond_210

    .line 1321
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "nexus_str_module_exports"

    const-string v4, "Exports"

    .line 1322
    invoke-static {v0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1323
    array-length v3, v1

    const/4 v4, 0x0

    :goto_1e7
    if-ge v4, v3, :cond_1fc

    aget-object v5, v1, v4

    .line 1324
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, "\t"

    const-string v13, "  "

    invoke-virtual {v5, v6, v13}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_1e7

    .line 1326
    :cond_1fc
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "nexus_text2"

    const/4 v5, 0x1

    const/4 v6, 0x1

    const/16 v2, 0xc

    const v4, -0x575750

    invoke-static/range {v0 .. v6}, Lorg/vekendian/nexus/modules/NexusHost;->detailLine(Landroid/content/Context;Ljava/lang/String;ILjava/lang/String;IZZ)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v9, v1}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;)V
    :try_end_210
    .catchall {:try_start_1c7 .. :try_end_210} :catchall_210

    .line 1334
    :catchall_210
    :cond_210
    :try_start_210
    invoke-static {v0, v9}, Lorg/vekendian/nexus/modules/NexusHost;->actionRow(Landroid/content/Context;Landroid/widget/LinearLayout;)Landroid/widget/LinearLayout;

    move-result-object v1

    if-nez v12, :cond_248

    .line 1336
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result v2

    if-ne v2, v7, :cond_21e

    const/4 v2, 0x1

    goto :goto_21f

    :cond_21e
    const/4 v2, 0x0

    :goto_21f
    if-eqz v2, :cond_224

    .line 1338
    const-string v3, "nexus_str_module_stop"

    goto :goto_226

    :cond_224
    const-string v3, "nexus_str_module_run"

    :goto_226
    if-eqz v2, :cond_22b

    .line 1339
    const-string v4, "Stop"

    goto :goto_22d

    :cond_22b
    const-string v4, "Run"

    .line 1337
    :goto_22d
    invoke-static {v0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v3

    .line 1340
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v4

    .line 1341
    new-instance v5, Lorg/vekendian/nexus/modules/NexusHost$13;

    invoke-direct {v5, v2, v4, v8}, Lorg/vekendian/nexus/modules/NexusHost$13;-><init>(ZLjava/lang/String;[Landroid/app/AlertDialog;)V

    invoke-virtual {v3, v5}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1360
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v2

    invoke-virtual {v1, v3, v2}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1362
    :cond_248
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "nexus_str_extension_autostart"

    const-string v4, "autostart"

    invoke-static {v0, v3, v4}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1364
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->autostart()Z

    move-result v3

    if-eqz v3, :cond_266

    const-string v3, "On"

    goto :goto_268

    :cond_266
    const-string v3, "Off"

    :goto_268
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 1362
    invoke-static {v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1365
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$14;

    invoke-direct {v3, p0, v8}, Lorg/vekendian/nexus/modules/NexusHost$14;-><init>(Lorg/vekendian/nexus/api/ModuleInfo;[Landroid/app/AlertDialog;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1380
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1382
    invoke-static {v0, v9}, Lorg/vekendian/nexus/modules/NexusHost;->actionRow(Landroid/content/Context;Landroid/widget/LinearLayout;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 1383
    const-string v2, "nexus_str_module_copy_id"

    const-string v3, "Copy id"

    .line 1384
    invoke-static {v0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1383
    invoke-static {v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1385
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$15;

    invoke-direct {v3, v0, p0}, Lorg/vekendian/nexus/modules/NexusHost$15;-><init>(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1399
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    if-nez v12, :cond_2be

    .line 1401
    const-string v2, "nexus_str_module_view_source"

    const-string v3, "View source"

    .line 1402
    invoke-static {v0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1401
    invoke-static {v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1403
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$16;

    invoke-direct {v3, v0, p0}, Lorg/vekendian/nexus/modules/NexusHost$16;-><init>(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1408
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1411
    :cond_2be
    invoke-static {v0, v9}, Lorg/vekendian/nexus/modules/NexusHost;->actionRow(Landroid/content/Context;Landroid/widget/LinearLayout;)Landroid/widget/LinearLayout;

    move-result-object v1

    .line 1412
    const-string v2, "nexus_str_module_remove"

    const-string v3, "Remove"

    .line 1413
    invoke-static {v0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1412
    invoke-static {v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1414
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$17;

    invoke-direct {v3, v8, p0}, Lorg/vekendian/nexus/modules/NexusHost$17;-><init>([Landroid/app/AlertDialog;Lorg/vekendian/nexus/api/ModuleInfo;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1420
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1421
    const-string v2, "nexus_str_perm_close"

    const-string v3, "Close"

    .line 1422
    invoke-static {v0, v2, v3}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 1421
    invoke-static {v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->detailButton(Landroid/content/Context;Ljava/lang/String;)Landroid/widget/Button;

    move-result-object v2

    .line 1423
    new-instance v3, Lorg/vekendian/nexus/modules/NexusHost$18;

    invoke-direct {v3, v8}, Lorg/vekendian/nexus/modules/NexusHost$18;-><init>([Landroid/app/AlertDialog;)V

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1428
    invoke-static {v0}, Lorg/vekendian/nexus/modules/NexusHost;->footerParams(Landroid/content/Context;)Landroid/widget/LinearLayout$LayoutParams;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/widget/LinearLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 1430
    new-instance v1, Landroid/widget/ScrollView;

    invoke-direct {v1, v0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 1431
    invoke-virtual {v1, v9}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 1432
    new-instance v2, Landroid/app/AlertDialog$Builder;

    invoke-direct {v2, v0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 1433
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_314

    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    goto :goto_318

    :cond_314
    invoke-virtual {p0}, Lorg/vekendian/nexus/api/ModuleInfo;->name()Ljava/lang/String;

    move-result-object p0

    :goto_318
    invoke-virtual {v2, p0}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 1434
    invoke-virtual {p0, v1}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 1435
    invoke-virtual {p0, v7}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    move-result-object p0

    .line 1436
    invoke-virtual {p0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p0

    aput-object p0, v8, v11

    .line 1437
    invoke-static {v0, p0}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V
    :try_end_32d
    .catchall {:try_start_210 .. :try_end_32d} :catchall_32e

    goto :goto_345

    :catchall_32e
    move-exception v0

    move-object p0, v0

    .line 1439
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "module detail failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_345
    :goto_345
    return-void
.end method

.method private static showModuleSource(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)V
    .registers 7

    .line 1452
    const-string v0, ""

    const/4 v1, 0x0

    .line 1454
    :try_start_3
    sget-object v2, Lorg/vekendian/nexus/modules/NexusHost;->executor:Lorg/vekendian/nexus/api/NexusExecutor;

    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Lorg/vekendian/nexus/api/NexusExecutor;->luaSource(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1d

    .line 1455
    array-length v3, v2

    if-lez v3, :cond_1d

    aget-object v2, v2, v1
    :try_end_18
    .catchall {:try_start_3 .. :try_end_18} :catchall_1c

    if-eqz v2, :cond_1d

    move-object v0, v2

    goto :goto_1d

    :catchall_1c
    nop

    .line 1460
    :cond_1d
    :goto_1d
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    const/16 v3, 0x7d00

    if-le v2, v3, :cond_3a

    .line 1461
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\n\u2026 (truncated)"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 1463
    :cond_3a
    new-instance v1, Landroid/widget/TextView;

    invoke-direct {v1, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 1464
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_47

    const-string v0, "-"

    :cond_47
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/high16 v0, 0x41400000    # 12.0f

    .line 1465
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextSize(F)V

    .line 1466
    sget-object v0, Landroid/graphics/Typeface;->MONOSPACE:Landroid/graphics/Typeface;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 1467
    const-string v0, "nexus_text"

    const/4 v2, -0x1

    invoke-static {p0, v0, v2}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 v0, 0x1

    .line 1468
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    const/16 v0, 0x14

    .line 1469
    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v2

    const/16 v3, 0x8

    invoke-static {p0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v4

    invoke-static {p0, v0}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v0

    invoke-static {p0, v3}, Lorg/vekendian/nexus/modules/NexusHost;->dp(Landroid/content/Context;I)I

    move-result v3

    invoke-virtual {v1, v2, v4, v0, v3}, Landroid/widget/TextView;->setPadding(IIII)V

    .line 1470
    new-instance v0, Landroid/widget/ScrollView;

    invoke-direct {v0, p0}, Landroid/widget/ScrollView;-><init>(Landroid/content/Context;)V

    .line 1471
    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->addView(Landroid/view/View;)V

    .line 1472
    new-instance v1, Landroid/app/AlertDialog$Builder;

    invoke-direct {v1, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 1473
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->path()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lorg/vekendian/nexus/modules/NexusHost;->idOfPath(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 1474
    invoke-virtual {p1, v0}, Landroid/app/AlertDialog$Builder;->setView(Landroid/view/View;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    const/high16 v0, 0x1040000

    const/4 v1, 0x0

    .line 1475
    invoke-virtual {p1, v0, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    move-result-object p1

    .line 1476
    invoke-virtual {p1}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object p1

    .line 1477
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->showDialog(Landroid/content/Context;Landroid/app/AlertDialog;)V

    return-void
.end method

.method private static spinnerSelected(Landroid/view/View;Ljava/lang/String;)I
    .registers 5

    .line 2328
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    const/4 p1, 0x0

    if-nez p0, :cond_8

    return p1

    .line 2333
    :cond_8
    :try_start_8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    const-string v1, "getSelected"

    new-array v2, p1, [Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    .line 2334
    invoke-virtual {v0, p0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    .line 2335
    instance-of v0, p0, Ljava/lang/Number;

    if-eqz v0, :cond_24

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result p0
    :try_end_23
    .catchall {:try_start_8 .. :try_end_23} :catchall_24

    return p0

    :catchall_24
    :cond_24
    return p1
.end method

.method private static startParallelSearch(Ljava/lang/Object;)V
    .registers 3

    .line 1984
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lorg/vekendian/nexus/modules/NexusHost$24;

    invoke-direct {v1, p0}, Lorg/vekendian/nexus/modules/NexusHost$24;-><init>(Ljava/lang/Object;)V

    const-string p0, "NexusSearch:parallel"

    invoke-direct {v0, v1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    const/4 p0, 0x1

    .line 1989
    invoke-virtual {v0, p0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 1990
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method static statusColor(Landroid/content/Context;Lorg/vekendian/nexus/api/ModuleInfo;)I
    .registers 6

    .line 1069
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v1, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    const v2, -0xb52180

    const-string v3, "nexus_ok"

    if-eq v0, v1, :cond_44

    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v1, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v0, v1, :cond_16

    goto :goto_44

    .line 1072
    :cond_16
    invoke-virtual {p1}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_3f

    const/4 v0, 0x2

    if-eq p1, v0, :cond_37

    const/4 v0, 0x4

    if-eq p1, v0, :cond_2d

    .line 1080
    const-string p1, "nexus_text2"

    const v0, -0x575750

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0

    .line 1076
    :cond_2d
    const-string p1, "nexus_bad"

    const v0, -0xa3a4

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0

    .line 1078
    :cond_37
    const-string p1, "nexus_text"

    const/4 v0, -0x1

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0

    .line 1074
    :cond_3f
    invoke-static {p0, v3, v2}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0

    .line 1070
    :cond_44
    :goto_44
    invoke-static {p0, v3, v2}, Lorg/vekendian/nexus/modules/NexusHost;->colorValue(Landroid/content/Context;Ljava/lang/String;I)I

    move-result p0

    return p0
.end method

.method private static statusWord(Landroid/content/Context;[ILorg/vekendian/nexus/api/ModuleInfo;)Ljava/lang/String;
    .registers 5

    .line 1104
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v1, Lorg/vekendian/nexus/api/ModuleInfo$Type;->JAR:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-eq v0, v1, :cond_4e

    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->type()Lorg/vekendian/nexus/api/ModuleInfo$Type;

    move-result-object v0

    sget-object v1, Lorg/vekendian/nexus/api/ModuleInfo$Type;->DEX:Lorg/vekendian/nexus/api/ModuleInfo$Type;

    if-ne v0, v1, :cond_11

    goto :goto_4e

    .line 1107
    :cond_11
    invoke-virtual {p2}, Lorg/vekendian/nexus/api/ModuleInfo;->state()I

    move-result p2

    const/4 v0, 0x1

    if-eq p2, v0, :cond_45

    const/4 v0, 0x2

    if-eq p2, v0, :cond_3c

    const/4 v0, 0x3

    if-eq p2, v0, :cond_33

    const/4 v0, 0x4

    if-eq p2, v0, :cond_2a

    const/16 p2, 0x9

    .line 1118
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 1115
    :cond_2a
    const-string p1, "nexus_str_extension_error_word"

    const-string p2, "Failed"

    invoke-static {p0, p1, p2}, Lorg/vekendian/nexus/modules/NexusHost;->text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_33
    const/16 p2, 0xc

    .line 1113
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_3c
    const/16 p2, 0xb

    .line 1111
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_45
    const/16 p2, 0xa

    .line 1109
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_4e
    :goto_4e
    const/16 p2, 0x8

    .line 1105
    aget p1, p1, p2

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static switchToSearchTab()V
    .registers 7

    .line 2256
    :try_start_0
    const-string v0, "android.ext.MainService"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 2257
    const-string v1, "instance"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    const/4 v1, 0x0

    .line 2258
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_30

    .line 2260
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const-string v2, "U0"

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    sget-object v5, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    invoke-virtual {v1, v2, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    .line 2261
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    new-array v3, v3, [Ljava/lang/Object;

    aput-object v2, v3, v6

    invoke-virtual {v1, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_30
    .catchall {:try_start_0 .. :try_end_30} :catchall_30

    :catchall_30
    :cond_30
    return-void
.end method

.method private static syncPermissionButtons(Landroid/content/Context;[Ljava/lang/String;[Landroid/widget/Button;[Landroid/widget/Button;)V
    .registers 9

    .line 688
    const-string v0, "nexus_ic_check"

    const-string v1, "drawable"

    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    const/4 v0, 0x0

    .line 689
    :goto_9
    array-length v1, p1

    if-ge v0, v1, :cond_3c

    .line 690
    aget-object v1, p1, v0

    invoke-static {v1}, Lorg/vekendian/nexus/modules/LuaBridge;->global(Ljava/lang/String;)Z

    move-result v1

    .line 691
    aget-object v2, p2, v0

    const/4 v3, 0x1

    if-eqz v2, :cond_24

    .line 692
    invoke-virtual {v2, v1}, Landroid/widget/Button;->setSelected(Z)V

    .line 693
    aget-object v2, p2, v0

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setEnabled(Z)V

    .line 694
    aget-object v2, p2, v0

    invoke-static {v2, v1, p0}, Lorg/vekendian/nexus/modules/NexusHost;->markChosen(Landroid/widget/Button;ZI)V

    .line 696
    :cond_24
    aget-object v2, p3, v0

    if-eqz v2, :cond_39

    xor-int/lit8 v4, v1, 0x1

    .line 697
    invoke-virtual {v2, v4}, Landroid/widget/Button;->setSelected(Z)V

    .line 698
    aget-object v2, p3, v0

    invoke-virtual {v2, v3}, Landroid/widget/Button;->setEnabled(Z)V

    .line 699
    aget-object v2, p3, v0

    xor-int/lit8 v1, v1, 0x1

    invoke-static {v2, v1, p0}, Lorg/vekendian/nexus/modules/NexusHost;->markChosen(Landroid/widget/Button;ZI)V

    :cond_39
    add-int/lit8 v0, v0, 0x1

    goto :goto_9

    :cond_3c
    return-void
.end method

.method private static text(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .registers 4

    .line 590
    const-string v0, "string"

    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    if-nez p1, :cond_9

    return-object p2

    .line 595
    :cond_9
    :try_start_9
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0
    :try_end_d
    .catchall {:try_start_9 .. :try_end_d} :catchall_e

    return-object p0

    :catchall_e
    return-object p2
.end method

.method private static textViewByName(Landroid/view/View;Ljava/lang/String;)Landroid/widget/TextView;
    .registers 2

    .line 2314
    invoke-static {p0, p1}, Lorg/vekendian/nexus/modules/NexusHost;->findByName(Landroid/view/View;Ljava/lang/String;)Landroid/view/View;

    move-result-object p0

    .line 2315
    instance-of p1, p0, Landroid/widget/TextView;

    if-eqz p1, :cond_b

    check-cast p0, Landroid/widget/TextView;

    return-object p0

    :cond_b
    const/4 p0, 0x0

    return-object p0
.end method

.method private static themedContext(Landroid/content/Context;)Landroid/content/Context;
    .registers 3

    .line 483
    const-string v0, "NexusDialog"

    const-string v1, "style"

    invoke-static {p0, v0, v1}, Lorg/vekendian/nexus/modules/NexusHost;->resourceId(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_d

    const v0, 0x1030226

    .line 487
    :cond_d
    new-instance v1, Landroid/view/ContextThemeWrapper;

    invoke-direct {v1, p0, v0}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    return-object v1
.end method

.method private static toast(Landroid/content/Context;Ljava/lang/String;)V
    .registers 3

    const/4 v0, 0x0

    .line 240
    invoke-static {p0, p1, v0}, Lorg/vekendian/nexus/modules/NexusToast;->show(Landroid/content/Context;Ljava/lang/String;I)V

    return-void
.end method

.method public static tryRunParallelSearch(Ljava/lang/Object;I)Z
    .registers 5

    const/4 v0, 0x0

    const/4 v1, -0x1

    if-ne p1, v1, :cond_4b

    .line 1869
    :try_start_4
    sget-boolean p1, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    if-eqz p1, :cond_4b

    if-nez p0, :cond_b

    goto :goto_4b

    .line 1872
    :cond_b
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    const-string v2, "j"

    invoke-static {p1, v2}, Lorg/vekendian/nexus/modules/NexusHost;->findField(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object p1

    if-nez p1, :cond_18

    return v0

    :cond_18
    const/4 v2, 0x1

    .line 1876
    invoke-virtual {p1, v2}, Ljava/lang/reflect/Field;->setAccessible(Z)V

    .line 1877
    invoke-virtual {p1, p0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_34

    .line 1878
    sget-object p1, Lorg/vekendian/nexus/modules/NexusHost;->parallelSearcher:Ljava/lang/Object;

    if-eq p0, p1, :cond_27

    goto :goto_34

    .line 1881
    :cond_27
    const-string p1, "F"

    invoke-static {p0, p1, v1}, Lorg/vekendian/nexus/modules/NexusHost;->readIntField(Ljava/lang/Object;Ljava/lang/String;I)I

    move-result p1

    if-eqz p1, :cond_30

    return v0

    .line 1886
    :cond_30
    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->startParallelSearch(Ljava/lang/Object;)V
    :try_end_33
    .catchall {:try_start_4 .. :try_end_33} :catchall_35

    return v2

    :cond_34
    :goto_34
    return v0

    :catchall_35
    move-exception p0

    .line 1889
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "tryRunParallelSearch failed: "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lorg/vekendian/nexus/modules/ModuleLoader;->describe(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lorg/vekendian/nexus/modules/NexusHost;->log(Ljava/lang/String;)V

    :cond_4b
    :goto_4b
    return v0
.end method

.method private static updateModeButtons()V
    .registers 4

    .line 1852
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    const/high16 v1, 0x3f800000    # 1.0f

    const v2, 0x3f0ccccd    # 0.55f

    if-eqz v0, :cond_21

    .line 1853
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    sget-boolean v3, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    xor-int/lit8 v3, v3, 0x1

    invoke-virtual {v0, v3}, Landroid/view/View;->setSelected(Z)V

    .line 1854
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchSingleButton:Landroid/view/View;

    sget-boolean v3, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    if-eqz v3, :cond_1c

    const v3, 0x3f0ccccd    # 0.55f

    goto :goto_1e

    :cond_1c
    const/high16 v3, 0x3f800000    # 1.0f

    :goto_1e
    invoke-virtual {v0, v3}, Landroid/view/View;->setAlpha(F)V

    .line 1856
    :cond_21
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    if-eqz v0, :cond_39

    .line 1857
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    sget-boolean v3, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    invoke-virtual {v0, v3}, Landroid/view/View;->setSelected(Z)V

    .line 1858
    sget-object v0, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelButton:Landroid/view/View;

    sget-boolean v3, Lorg/vekendian/nexus/modules/NexusHost;->searchParallelOn:Z

    if-eqz v3, :cond_33

    goto :goto_36

    :cond_33
    const v1, 0x3f0ccccd    # 0.55f

    :goto_36
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    :cond_39
    return-void
.end method
